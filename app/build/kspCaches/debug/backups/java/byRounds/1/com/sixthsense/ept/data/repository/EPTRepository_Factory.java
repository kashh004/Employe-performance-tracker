package com.sixthsense.ept.data.repository;

import com.sixthsense.ept.data.dao.AttendanceDao;
import com.sixthsense.ept.data.dao.EmployeeDao;
import com.sixthsense.ept.data.dao.GoalDao;
import com.sixthsense.ept.data.dao.PerformanceDao;
import com.sixthsense.ept.data.dao.TaskDao;
import com.sixthsense.ept.data.dao.UserDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class EPTRepository_Factory implements Factory<EPTRepository> {
  private final Provider<EmployeeDao> employeeDaoProvider;

  private final Provider<TaskDao> taskDaoProvider;

  private final Provider<PerformanceDao> performanceDaoProvider;

  private final Provider<AttendanceDao> attendanceDaoProvider;

  private final Provider<UserDao> userDaoProvider;

  private final Provider<GoalDao> goalDaoProvider;

  public EPTRepository_Factory(Provider<EmployeeDao> employeeDaoProvider,
      Provider<TaskDao> taskDaoProvider, Provider<PerformanceDao> performanceDaoProvider,
      Provider<AttendanceDao> attendanceDaoProvider, Provider<UserDao> userDaoProvider,
      Provider<GoalDao> goalDaoProvider) {
    this.employeeDaoProvider = employeeDaoProvider;
    this.taskDaoProvider = taskDaoProvider;
    this.performanceDaoProvider = performanceDaoProvider;
    this.attendanceDaoProvider = attendanceDaoProvider;
    this.userDaoProvider = userDaoProvider;
    this.goalDaoProvider = goalDaoProvider;
  }

  @Override
  public EPTRepository get() {
    return newInstance(employeeDaoProvider.get(), taskDaoProvider.get(), performanceDaoProvider.get(), attendanceDaoProvider.get(), userDaoProvider.get(), goalDaoProvider.get());
  }

  public static EPTRepository_Factory create(Provider<EmployeeDao> employeeDaoProvider,
      Provider<TaskDao> taskDaoProvider, Provider<PerformanceDao> performanceDaoProvider,
      Provider<AttendanceDao> attendanceDaoProvider, Provider<UserDao> userDaoProvider,
      Provider<GoalDao> goalDaoProvider) {
    return new EPTRepository_Factory(employeeDaoProvider, taskDaoProvider, performanceDaoProvider, attendanceDaoProvider, userDaoProvider, goalDaoProvider);
  }

  public static EPTRepository newInstance(EmployeeDao employeeDao, TaskDao taskDao,
      PerformanceDao performanceDao, AttendanceDao attendanceDao, UserDao userDao,
      GoalDao goalDao) {
    return new EPTRepository(employeeDao, taskDao, performanceDao, attendanceDao, userDao, goalDao);
  }
}
