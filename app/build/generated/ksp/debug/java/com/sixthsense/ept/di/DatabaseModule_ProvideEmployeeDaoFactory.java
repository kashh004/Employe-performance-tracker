package com.sixthsense.ept.di;

import com.sixthsense.ept.data.dao.EmployeeDao;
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
public final class DatabaseModule_ProvideEmployeeDaoFactory implements Factory<EmployeeDao> {
  private final Provider<EPTDatabase> dbProvider;

  public DatabaseModule_ProvideEmployeeDaoFactory(Provider<EPTDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public EmployeeDao get() {
    return provideEmployeeDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideEmployeeDaoFactory create(Provider<EPTDatabase> dbProvider) {
    return new DatabaseModule_ProvideEmployeeDaoFactory(dbProvider);
  }

  public static EmployeeDao provideEmployeeDao(EPTDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideEmployeeDao(db));
  }
}
