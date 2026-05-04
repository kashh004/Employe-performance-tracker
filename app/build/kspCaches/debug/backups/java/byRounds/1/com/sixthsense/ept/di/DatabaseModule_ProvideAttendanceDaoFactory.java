package com.sixthsense.ept.di;

import com.sixthsense.ept.data.dao.AttendanceDao;
import com.sixthsense.ept.data.database.EPTDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class DatabaseModule_ProvideAttendanceDaoFactory implements Factory<AttendanceDao> {
  private final Provider<EPTDatabase> dbProvider;

  public DatabaseModule_ProvideAttendanceDaoFactory(Provider<EPTDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public AttendanceDao get() {
    return provideAttendanceDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideAttendanceDaoFactory create(
      Provider<EPTDatabase> dbProvider) {
    return new DatabaseModule_ProvideAttendanceDaoFactory(dbProvider);
  }

  public static AttendanceDao provideAttendanceDao(EPTDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideAttendanceDao(db));
  }
}
