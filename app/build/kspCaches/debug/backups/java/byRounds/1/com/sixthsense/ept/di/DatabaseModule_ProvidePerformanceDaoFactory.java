package com.sixthsense.ept.di;

import com.sixthsense.ept.data.dao.PerformanceDao;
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
public final class DatabaseModule_ProvidePerformanceDaoFactory implements Factory<PerformanceDao> {
  private final Provider<EPTDatabase> dbProvider;

  public DatabaseModule_ProvidePerformanceDaoFactory(Provider<EPTDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public PerformanceDao get() {
    return providePerformanceDao(dbProvider.get());
  }

  public static DatabaseModule_ProvidePerformanceDaoFactory create(
      Provider<EPTDatabase> dbProvider) {
    return new DatabaseModule_ProvidePerformanceDaoFactory(dbProvider);
  }

  public static PerformanceDao providePerformanceDao(EPTDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.providePerformanceDao(db));
  }
}
