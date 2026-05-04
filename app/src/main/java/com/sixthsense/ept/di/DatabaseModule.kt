package com.sixthsense.ept.di

import android.content.Context
import androidx.room.Room
import com.sixthsense.ept.data.dao.AttendanceDao
import com.sixthsense.ept.data.dao.EmployeeDao
import com.sixthsense.ept.data.dao.GoalDao
import com.sixthsense.ept.data.dao.PerformanceDao
import com.sixthsense.ept.data.dao.TaskDao
import com.sixthsense.ept.data.dao.UserDao
import com.sixthsense.ept.data.database.DatabaseSeeder
import com.sixthsense.ept.data.database.EPTDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): EPTDatabase {
        val db = Room.databaseBuilder(
            context,
            EPTDatabase::class.java,
            "ept_database"
        )
            .fallbackToDestructiveMigration()
            .build()

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val userCount = db.userDao().getUserCount()
                if (userCount == 0) {
                    seedDatabase(db)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        return db
    }

    private suspend fun seedDatabase(db: EPTDatabase) {
        DatabaseSeeder.getEmployees().forEach { db.employeeDao().insert(it) }
        DatabaseSeeder.getUsers().forEach { db.userDao().insert(it) }
        DatabaseSeeder.getTasks().forEach { db.taskDao().insert(it) }
        DatabaseSeeder.getPerformanceRecords().forEach { db.performanceDao().insert(it) }
        DatabaseSeeder.getAttendanceRecords().forEach { db.attendanceDao().insert(it) }
        DatabaseSeeder.getGoals().forEach { db.goalDao().insert(it) }
    }

    @Provides
    fun provideEmployeeDao(db: EPTDatabase): EmployeeDao = db.employeeDao()
    @Provides
    fun provideTaskDao(db: EPTDatabase): TaskDao = db.taskDao()
    @Provides
    fun providePerformanceDao(db: EPTDatabase): PerformanceDao = db.performanceDao()
    @Provides
    fun provideAttendanceDao(db: EPTDatabase): AttendanceDao = db.attendanceDao()
    @Provides
    fun provideUserDao(db: EPTDatabase): UserDao = db.userDao()
    @Provides
    fun provideGoalDao(db: EPTDatabase): GoalDao = db.goalDao()
}
