package com.expedia.packages.search.view;

import com.expedia.bookings.C9869R;
import com.expedia.bookings.PackageNavigationControllerDirections;
import com.expedia.packages.data.PackagesConstants;
import kotlin.ActionOnlyNavDirections;
import kotlin.InterfaceC33754w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesSearchFragmentDirections.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/packages/search/view/PackagesSearchFragmentDirections;", "", "<init>", "()V", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesSearchFragmentDirections {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: PackagesSearchFragmentDirections.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/packages/search/view/PackagesSearchFragmentDirections$Companion;", "", "<init>", "()V", "Li7/w;", "actionPackagesSearchFragmentToPackageHotelResultsFragment", "()Li7/w;", "actionPackagesSearchFragmentToFlightsModuleNavigation", "", PackagesConstants.PACKAGES_CHECKOUT_URL, "actionPackagesCarResultsToPackagesWebCheckoutFragment", "(Ljava/lang/String;)Li7/w;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InterfaceC33754w actionPackagesCarResultsToPackagesWebCheckoutFragment(@NotNull String checkoutUrl) {
            Intrinsics.checkNotNullParameter(checkoutUrl, "checkoutUrl");
            return PackageNavigationControllerDirections.INSTANCE.actionPackagesCarResultsToPackagesWebCheckoutFragment(checkoutUrl);
        }

        @NotNull
        public final InterfaceC33754w actionPackagesSearchFragmentToFlightsModuleNavigation() {
            return new ActionOnlyNavDirections(C9869R.id.action_packagesSearchFragment_to_flights_module_navigation);
        }

        @NotNull
        public final InterfaceC33754w actionPackagesSearchFragmentToPackageHotelResultsFragment() {
            return new ActionOnlyNavDirections(C9869R.id.action_packagesSearchFragment_to_packageHotelResultsFragment);
        }

        private Companion() {
        }
    }

    private PackagesSearchFragmentDirections() {
    }
}
