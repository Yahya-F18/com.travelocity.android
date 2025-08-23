package com.expedia.packages.search.viewModel;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.legacy.search.p123vm.PackageSearchViewModel;
import com.expedia.packages.shared.PackagesSharedViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88527q;

/* compiled from: PackagesSearchFragmentViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR\u001a\u0010\u0011\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/packages/search/viewModel/PackagesSearchFragmentViewModelImpl;", "Landroidx/lifecycle/d1;", "Lcom/expedia/packages/search/viewModel/PackagesSearchFragmentViewModel;", "Lcom/expedia/legacy/search/vm/PackageSearchViewModel;", "packageSearchViewModel", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "packagesSharedViewModel", "<init>", "(Lcom/expedia/legacy/search/vm/PackageSearchViewModel;Lcom/expedia/packages/shared/PackagesSharedViewModel;)V", "", "onCleared", "()V", "Lcom/expedia/legacy/search/vm/PackageSearchViewModel;", "getPackageSearchViewModel", "()Lcom/expedia/legacy/search/vm/PackageSearchViewModel;", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public class PackagesSearchFragmentViewModelImpl extends AbstractC4086d1 implements PackagesSearchFragmentViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final PackageSearchViewModel packageSearchViewModel;

    @NotNull
    private final PackagesSharedViewModel packagesSharedViewModel;

    public PackagesSearchFragmentViewModelImpl(@NotNull PackageSearchViewModel packageSearchViewModel, @NotNull PackagesSharedViewModel packagesSharedViewModel) {
        Intrinsics.checkNotNullParameter(packageSearchViewModel, "packageSearchViewModel");
        Intrinsics.checkNotNullParameter(packagesSharedViewModel, "packagesSharedViewModel");
        this.packageSearchViewModel = packageSearchViewModel;
        this.packagesSharedViewModel = packagesSharedViewModel;
        this.compositeDisposable = new C83961b();
        InterfaceC83962c interfaceC83962cSubscribe = packagesSharedViewModel.getFlightSearchSuccessfulResultSubscription().filter(new InterfaceC88527q() { // from class: com.expedia.packages.search.viewModel.PackagesSearchFragmentViewModelImpl.1
            @Override // zs3.InterfaceC88527q
            public final boolean test(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.booleanValue();
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.search.viewModel.PackagesSearchFragmentViewModelImpl.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                PackagesSearchFragmentViewModelImpl.this.getPackageSearchViewModel().getSearchResultsSuccessObservable().onNext(PackagesSearchFragmentViewModelImpl.this.packagesSharedViewModel.getPackageSearchParams());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
    }

    @Override // com.expedia.packages.search.viewModel.PackagesSearchFragmentViewModel
    @NotNull
    public C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @Override // com.expedia.packages.search.viewModel.PackagesSearchFragmentViewModel
    @NotNull
    public PackageSearchViewModel getPackageSearchViewModel() {
        return this.packageSearchViewModel;
    }

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        super.onCleared();
        getCompositeDisposable().dispose();
    }
}
