package com.expedia.packages.checkout.dagger;

import com.expedia.hotels.dagger.HotelScope;
import com.expedia.packages.checkout.PackagesWebCheckoutFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesCheckoutComponent.kt */
@PackagesCheckoutScope
@HotelScope
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/packages/checkout/dagger/PackagesCheckoutComponent;", "", "inject", "", "packagesWebCheckoutFragment", "Lcom/expedia/packages/checkout/PackagesWebCheckoutFragment;", "Builder", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PackagesCheckoutComponent {

    /* compiled from: PackagesCheckoutComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/packages/checkout/dagger/PackagesCheckoutComponent$Builder;", "", "packagesCheckoutModule", "module", "Lcom/expedia/packages/checkout/dagger/PackagesCheckoutModule;", "build", "Lcom/expedia/packages/checkout/dagger/PackagesCheckoutComponent;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Builder {
        @NotNull
        PackagesCheckoutComponent build();

        @NotNull
        Builder packagesCheckoutModule(@NotNull PackagesCheckoutModule module);
    }

    void inject(@NotNull PackagesWebCheckoutFragment packagesWebCheckoutFragment);
}
