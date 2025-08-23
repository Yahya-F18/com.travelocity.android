package com.expedia.packages.checkout;

import androidx.view.AbstractC4086d1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zs3.InterfaceC88517g;

/* compiled from: PackagesWebCheckoutFragmentViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/packages/checkout/PackagesWebCheckoutFragmentViewModelImpl;", "Lcom/expedia/packages/checkout/PackagesWebCheckoutFragmentViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/packages/checkout/PackagesWebCheckoutViewViewModel;", "webCkoViewVM", "<init>", "(Lcom/expedia/packages/checkout/PackagesWebCheckoutViewViewModel;)V", "getPackagesWebCheckoutViewViewModel", "()Lcom/expedia/packages/checkout/PackagesWebCheckoutViewViewModel;", "Lcom/expedia/packages/checkout/PackagesWebCheckoutViewViewModel;", "getWebCkoViewVM", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesWebCheckoutFragmentViewModelImpl extends AbstractC4086d1 implements PackagesWebCheckoutFragmentViewModel {
    public static final int $stable = 0;

    @NotNull
    private final PackagesWebCheckoutViewViewModel webCkoViewVM;

    public PackagesWebCheckoutFragmentViewModelImpl(@NotNull PackagesWebCheckoutViewViewModel webCkoViewVM) {
        Intrinsics.checkNotNullParameter(webCkoViewVM, "webCkoViewVM");
        this.webCkoViewVM = webCkoViewVM;
    }

    @Override // com.expedia.packages.checkout.PackagesWebCheckoutFragmentViewModel
    @NotNull
    public PackagesWebCheckoutViewViewModel getPackagesWebCheckoutViewViewModel() {
        final PackagesWebCheckoutViewViewModel packagesWebCheckoutViewViewModel = this.webCkoViewVM;
        packagesWebCheckoutViewViewModel.setup();
        packagesWebCheckoutViewViewModel.getFetchItinObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.checkout.PackagesWebCheckoutFragmentViewModelImpl$getPackagesWebCheckoutViewViewModel$1$1
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                if (packagesWebCheckoutViewViewModel.getWebViewConfirmationUtils().getWebConfirmationShown()) {
                    return;
                }
                packagesWebCheckoutViewViewModel.getItinCheckoutObservable().onNext(str);
            }
        });
        return packagesWebCheckoutViewViewModel;
    }

    @NotNull
    public final PackagesWebCheckoutViewViewModel getWebCkoViewVM() {
        return this.webCkoViewVM;
    }
}
