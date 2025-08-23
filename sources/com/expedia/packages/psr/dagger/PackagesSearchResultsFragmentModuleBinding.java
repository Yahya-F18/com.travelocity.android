package com.expedia.packages.psr.dagger;

import com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsFragmentViewModel;
import com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsFragmentViewModelImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesSearchResultsFragmentModule.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'¨\u0006\b"}, m122960d2 = {"Lcom/expedia/packages/psr/dagger/PackagesSearchResultsFragmentModuleBinding;", "", "<init>", "()V", "bindPackagesSearchResultsFragmentViewModel", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsFragmentViewModel;", "viewModel", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsFragmentViewModelImpl;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class PackagesSearchResultsFragmentModuleBinding {
    public static final int $stable = 0;

    @PackagesSearchResultsScope
    @NotNull
    public abstract PackagesSearchResultsFragmentViewModel bindPackagesSearchResultsFragmentViewModel(@NotNull PackagesSearchResultsFragmentViewModelImpl viewModel);
}
