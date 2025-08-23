package com.expedia.packages.hotels.details;

import android.os.Bundle;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.PackageNavigationControllerDirections;
import com.expedia.packages.data.PackagesConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import kotlin.ActionOnlyNavDirections;
import kotlin.InterfaceC33754w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesHotelDetailsFragmentDirections.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00062\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/packages/hotels/details/PackagesHotelDetailsFragmentDirections;", "", "<init>", "()V", "ActionPackagesHotelDetailsFragmentToErrorFragment", "ActionPackagesHotelDetailsFragmentToErrorFragmentNoInclusive", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesHotelDetailsFragmentDirections {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: PackagesHotelDetailsFragmentDirections.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0003\u0010\u0007R\u001a\u0010\u0015\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000fR\u0014\u0010\u001b\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/packages/hotels/details/PackagesHotelDetailsFragmentDirections$ActionPackagesHotelDetailsFragmentToErrorFragment;", "Li7/w;", "", PackagesConstants.IS_FLIGHTS_FLOATING_LOADER, "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lcom/expedia/packages/hotels/details/PackagesHotelDetailsFragmentDirections$ActionPackagesHotelDetailsFragmentToErrorFragment;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "actionId", "I", "getActionId", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", Condition.JSON_PROPERTY_ARGUMENTS, "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ActionPackagesHotelDetailsFragmentToErrorFragment implements InterfaceC33754w {
        private final int actionId;
        private final boolean isFlightsFloatingLoader;

        public ActionPackagesHotelDetailsFragmentToErrorFragment() {
            this(false, 1, null);
        }

        public static /* synthetic */ ActionPackagesHotelDetailsFragmentToErrorFragment copy$default(ActionPackagesHotelDetailsFragmentToErrorFragment actionPackagesHotelDetailsFragmentToErrorFragment, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = actionPackagesHotelDetailsFragmentToErrorFragment.isFlightsFloatingLoader;
            }
            return actionPackagesHotelDetailsFragmentToErrorFragment.copy(z14);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsFlightsFloatingLoader() {
            return this.isFlightsFloatingLoader;
        }

        @NotNull
        public final ActionPackagesHotelDetailsFragmentToErrorFragment copy(boolean isFlightsFloatingLoader) {
            return new ActionPackagesHotelDetailsFragmentToErrorFragment(isFlightsFloatingLoader);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActionPackagesHotelDetailsFragmentToErrorFragment) && this.isFlightsFloatingLoader == ((ActionPackagesHotelDetailsFragmentToErrorFragment) other).isFlightsFloatingLoader;
        }

        @Override // kotlin.InterfaceC33754w
        public int getActionId() {
            return this.actionId;
        }

        @Override // kotlin.InterfaceC33754w
        @NotNull
        /* renamed from: getArguments */
        public Bundle getCom.expediagroup.ui.platform.mojo.protocol.model.Condition.JSON_PROPERTY_ARGUMENTS java.lang.String() {
            Bundle bundle = new Bundle();
            bundle.putBoolean(PackagesConstants.IS_FLIGHTS_FLOATING_LOADER, this.isFlightsFloatingLoader);
            return bundle;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isFlightsFloatingLoader);
        }

        public final boolean isFlightsFloatingLoader() {
            return this.isFlightsFloatingLoader;
        }

        @NotNull
        public String toString() {
            return "ActionPackagesHotelDetailsFragmentToErrorFragment(isFlightsFloatingLoader=" + this.isFlightsFloatingLoader + ")";
        }

        public ActionPackagesHotelDetailsFragmentToErrorFragment(boolean z14) {
            this.isFlightsFloatingLoader = z14;
            this.actionId = C9869R.id.action_packagesHotelDetailsFragment_to_errorFragment;
        }

        public /* synthetic */ ActionPackagesHotelDetailsFragmentToErrorFragment(boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? false : z14);
        }
    }

    /* compiled from: PackagesHotelDetailsFragmentDirections.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0003\u0010\u0007R\u001a\u0010\u0015\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000fR\u0014\u0010\u001b\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/packages/hotels/details/PackagesHotelDetailsFragmentDirections$ActionPackagesHotelDetailsFragmentToErrorFragmentNoInclusive;", "Li7/w;", "", PackagesConstants.IS_FLIGHTS_FLOATING_LOADER, "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lcom/expedia/packages/hotels/details/PackagesHotelDetailsFragmentDirections$ActionPackagesHotelDetailsFragmentToErrorFragmentNoInclusive;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "actionId", "I", "getActionId", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", Condition.JSON_PROPERTY_ARGUMENTS, "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ActionPackagesHotelDetailsFragmentToErrorFragmentNoInclusive implements InterfaceC33754w {
        private final int actionId;
        private final boolean isFlightsFloatingLoader;

        public ActionPackagesHotelDetailsFragmentToErrorFragmentNoInclusive() {
            this(false, 1, null);
        }

        public static /* synthetic */ ActionPackagesHotelDetailsFragmentToErrorFragmentNoInclusive copy$default(ActionPackagesHotelDetailsFragmentToErrorFragmentNoInclusive actionPackagesHotelDetailsFragmentToErrorFragmentNoInclusive, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = actionPackagesHotelDetailsFragmentToErrorFragmentNoInclusive.isFlightsFloatingLoader;
            }
            return actionPackagesHotelDetailsFragmentToErrorFragmentNoInclusive.copy(z14);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsFlightsFloatingLoader() {
            return this.isFlightsFloatingLoader;
        }

        @NotNull
        public final ActionPackagesHotelDetailsFragmentToErrorFragmentNoInclusive copy(boolean isFlightsFloatingLoader) {
            return new ActionPackagesHotelDetailsFragmentToErrorFragmentNoInclusive(isFlightsFloatingLoader);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActionPackagesHotelDetailsFragmentToErrorFragmentNoInclusive) && this.isFlightsFloatingLoader == ((ActionPackagesHotelDetailsFragmentToErrorFragmentNoInclusive) other).isFlightsFloatingLoader;
        }

        @Override // kotlin.InterfaceC33754w
        public int getActionId() {
            return this.actionId;
        }

        @Override // kotlin.InterfaceC33754w
        @NotNull
        /* renamed from: getArguments */
        public Bundle getCom.expediagroup.ui.platform.mojo.protocol.model.Condition.JSON_PROPERTY_ARGUMENTS java.lang.String() {
            Bundle bundle = new Bundle();
            bundle.putBoolean(PackagesConstants.IS_FLIGHTS_FLOATING_LOADER, this.isFlightsFloatingLoader);
            return bundle;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isFlightsFloatingLoader);
        }

        public final boolean isFlightsFloatingLoader() {
            return this.isFlightsFloatingLoader;
        }

        @NotNull
        public String toString() {
            return "ActionPackagesHotelDetailsFragmentToErrorFragmentNoInclusive(isFlightsFloatingLoader=" + this.isFlightsFloatingLoader + ")";
        }

        public ActionPackagesHotelDetailsFragmentToErrorFragmentNoInclusive(boolean z14) {
            this.isFlightsFloatingLoader = z14;
            this.actionId = C9869R.id.f46947x6fb8baee;
        }

        public /* synthetic */ ActionPackagesHotelDetailsFragmentToErrorFragmentNoInclusive(boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? false : z14);
        }
    }

    /* compiled from: PackagesHotelDetailsFragmentDirections.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/packages/hotels/details/PackagesHotelDetailsFragmentDirections$Companion;", "", "<init>", "()V", "Li7/w;", "actionPackagesHotelDetailsFragmentToFlightsModuleNavigation", "()Li7/w;", "", PackagesConstants.IS_FLIGHTS_FLOATING_LOADER, "actionPackagesHotelDetailsFragmentToErrorFragment", "(Z)Li7/w;", "actionPackagesHotelDetailsFragmentToErrorFragmentNoInclusive", "", PackagesConstants.PACKAGES_CHECKOUT_URL, "actionPackagesCarResultsToPackagesWebCheckoutFragment", "(Ljava/lang/String;)Li7/w;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ InterfaceC33754w actionPackagesHotelDetailsFragmentToErrorFragment$default(Companion companion, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = false;
            }
            return companion.actionPackagesHotelDetailsFragmentToErrorFragment(z14);
        }

        /* renamed from: actionPackagesHotelDetailsFragmentToErrorFragmentNoInclusive$default */
        public static /* synthetic */ InterfaceC33754w m44357x2ae10aec(Companion companion, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = false;
            }
            return companion.actionPackagesHotelDetailsFragmentToErrorFragmentNoInclusive(z14);
        }

        @NotNull
        public final InterfaceC33754w actionPackagesCarResultsToPackagesWebCheckoutFragment(@NotNull String checkoutUrl) {
            Intrinsics.checkNotNullParameter(checkoutUrl, "checkoutUrl");
            return PackageNavigationControllerDirections.INSTANCE.actionPackagesCarResultsToPackagesWebCheckoutFragment(checkoutUrl);
        }

        @NotNull
        public final InterfaceC33754w actionPackagesHotelDetailsFragmentToErrorFragment(boolean isFlightsFloatingLoader) {
            return new ActionPackagesHotelDetailsFragmentToErrorFragment(isFlightsFloatingLoader);
        }

        @NotNull
        public final InterfaceC33754w actionPackagesHotelDetailsFragmentToErrorFragmentNoInclusive(boolean isFlightsFloatingLoader) {
            return new ActionPackagesHotelDetailsFragmentToErrorFragmentNoInclusive(isFlightsFloatingLoader);
        }

        @NotNull
        public final InterfaceC33754w actionPackagesHotelDetailsFragmentToFlightsModuleNavigation() {
            return new ActionOnlyNavDirections(C9869R.id.action_packagesHotelDetailsFragment_to_flights_module_navigation);
        }

        private Companion() {
        }
    }

    private PackagesHotelDetailsFragmentDirections() {
    }
}
