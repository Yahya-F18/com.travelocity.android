package com.expedia.packages.udp.priceSummary;

import com.expedia.bookings.PackageNavigationControllerDirections;
import com.expedia.packages.data.PackagesConstants;
import kotlin.InterfaceC33754w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesPriceSummaryFragmentDirections.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/packages/udp/priceSummary/PackagesPriceSummaryFragmentDirections;", "", "<init>", "()V", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesPriceSummaryFragmentDirections {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: PackagesPriceSummaryFragmentDirections.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/packages/udp/priceSummary/PackagesPriceSummaryFragmentDirections$Companion;", "", "<init>", "()V", "", PackagesConstants.PACKAGES_CHECKOUT_URL, "Li7/w;", "actionPackagesCarResultsToPackagesWebCheckoutFragment", "(Ljava/lang/String;)Li7/w;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InterfaceC33754w actionPackagesCarResultsToPackagesWebCheckoutFragment(@NotNull String checkoutUrl) {
            Intrinsics.checkNotNullParameter(checkoutUrl, "checkoutUrl");
            return PackageNavigationControllerDirections.INSTANCE.actionPackagesCarResultsToPackagesWebCheckoutFragment(checkoutUrl);
        }

        private Companion() {
        }
    }

    private PackagesPriceSummaryFragmentDirections() {
    }
}
