package com.expedia.packages.error.dagger;

import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.packages.error.tracking.PackagesErrorScreenExtensionProviderImpl;
import com.expedia.packages.error.tracking.PackagesErrorTracking;
import com.expedia.packages.error.tracking.PackagesErrorTrackingImpl;
import com.expedia.packages.tracking.PackagesPageIdentityProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesErrorModule.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/packages/error/dagger/PackagesErrorModule;", "", "<init>", "()V", "providePackagesErrorTrackingImpl", "Lcom/expedia/packages/error/tracking/PackagesErrorTracking;", "uisPrimeTracking", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "extensionProvider", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "packagesPageIdentityProvider", "Lcom/expedia/packages/tracking/PackagesPageIdentityProvider;", "parentViewProvider", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "providePackagesErrorScreenExtensionProvider", "impl", "Lcom/expedia/packages/error/tracking/PackagesErrorScreenExtensionProviderImpl;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesErrorModule {
    public static final int $stable = 0;

    @PackagesErrorScope
    @NotNull
    public final ExtensionProvider providePackagesErrorScreenExtensionProvider(@NotNull PackagesErrorScreenExtensionProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesErrorScope
    @NotNull
    public final PackagesErrorTracking providePackagesErrorTrackingImpl(@NotNull UISPrimeTracking uisPrimeTracking, @NotNull ExtensionProvider extensionProvider, @NotNull PackagesPageIdentityProvider packagesPageIdentityProvider, @NotNull ParentViewProvider parentViewProvider) {
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(extensionProvider, "extensionProvider");
        Intrinsics.checkNotNullParameter(packagesPageIdentityProvider, "packagesPageIdentityProvider");
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        return new PackagesErrorTrackingImpl(uisPrimeTracking, extensionProvider, packagesPageIdentityProvider, parentViewProvider);
    }
}
