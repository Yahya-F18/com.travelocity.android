package com.expedia.packages.psr.dagger;

import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.bookings.tnl.TnLSdkAdapter;
import com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsFragmentViewModel;
import com.expedia.packages.psr.search.view.PackagesSearchResultsFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import xt3.InterfaceC83974a;

/* compiled from: PackagesSearchResultsFragmentComponent.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001:\u0001\u0011J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/packages/psr/dagger/PackagesSearchResultsFragmentComponent;", "", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "viewModelFactory", "()Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "Lxt3/a;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsFragmentViewModel;", "packagesSearchResultsViewModel", "()Lxt3/a;", "Lcom/expedia/bookings/tnl/TnLSdkAdapter;", "provideTnLSDKAdapter", "()Lcom/expedia/bookings/tnl/TnLSdkAdapter;", "Lcom/expedia/packages/psr/search/view/PackagesSearchResultsFragment;", "packagesSearchResultsFragment", "", "inject", "(Lcom/expedia/packages/psr/search/view/PackagesSearchResultsFragment;)V", "Builder", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@PackagesSearchResultsScope
/* loaded from: classes6.dex */
public interface PackagesSearchResultsFragmentComponent {

    /* compiled from: PackagesSearchResultsFragmentComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/packages/psr/dagger/PackagesSearchResultsFragmentComponent$Builder;", "", "packagesSearchResultsFragmentModule", "module", "Lcom/expedia/packages/psr/dagger/PackagesSearchResultsFragmentModule;", "build", "Lcom/expedia/packages/psr/dagger/PackagesSearchResultsFragmentComponent;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Builder {
        @NotNull
        PackagesSearchResultsFragmentComponent build();

        @NotNull
        Builder packagesSearchResultsFragmentModule(@NotNull PackagesSearchResultsFragmentModule module);
    }

    void inject(@NotNull PackagesSearchResultsFragment packagesSearchResultsFragment);

    @NotNull
    InterfaceC83974a<PackagesSearchResultsFragmentViewModel> packagesSearchResultsViewModel();

    @NotNull
    TnLSdkAdapter provideTnLSDKAdapter();

    @NotNull
    ViewModelFactory viewModelFactory();
}
