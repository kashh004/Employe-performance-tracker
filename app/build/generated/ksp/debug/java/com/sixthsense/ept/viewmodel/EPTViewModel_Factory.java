package com.sixthsense.ept.viewmodel;

import com.sixthsense.ept.data.repository.EPTRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class EPTViewModel_Factory implements Factory<EPTViewModel> {
  private final Provider<EPTRepository> repositoryProvider;

  public EPTViewModel_Factory(Provider<EPTRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public EPTViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static EPTViewModel_Factory create(Provider<EPTRepository> repositoryProvider) {
    return new EPTViewModel_Factory(repositoryProvider);
  }

  public static EPTViewModel newInstance(EPTRepository repository) {
    return new EPTViewModel(repository);
  }
}
