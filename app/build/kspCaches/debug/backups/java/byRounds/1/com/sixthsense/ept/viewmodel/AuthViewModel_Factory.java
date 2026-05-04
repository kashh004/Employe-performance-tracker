package com.sixthsense.ept.viewmodel;

import android.content.Context;
import com.sixthsense.ept.data.repository.EPTRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class AuthViewModel_Factory implements Factory<AuthViewModel> {
  private final Provider<EPTRepository> repositoryProvider;

  private final Provider<Context> contextProvider;

  public AuthViewModel_Factory(Provider<EPTRepository> repositoryProvider,
      Provider<Context> contextProvider) {
    this.repositoryProvider = repositoryProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public AuthViewModel get() {
    return newInstance(repositoryProvider.get(), contextProvider.get());
  }

  public static AuthViewModel_Factory create(Provider<EPTRepository> repositoryProvider,
      Provider<Context> contextProvider) {
    return new AuthViewModel_Factory(repositoryProvider, contextProvider);
  }

  public static AuthViewModel newInstance(EPTRepository repository, Context context) {
    return new AuthViewModel(repository, context);
  }
}
