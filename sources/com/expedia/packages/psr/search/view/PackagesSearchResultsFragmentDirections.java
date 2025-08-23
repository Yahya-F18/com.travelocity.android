package com.expedia.packages.psr.search.view;

import android.os.Bundle;
import android.os.Parcelable;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.PackageNavigationControllerDirections;
import com.expedia.bookings.data.hotels.HotelFeeType;
import com.expedia.bookings.data.hotels.HotelTrackingInfo;
import com.expedia.packages.data.PackagesConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import java.io.Serializable;
import kotlin.ActionOnlyNavDirections;
import kotlin.InterfaceC33754w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesSearchResultsFragmentDirections.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00062\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/packages/psr/search/view/PackagesSearchResultsFragmentDirections;", "", "<init>", "()V", "ActionPackageSearchResultsToPackagesHotelDetailsFragment", "ActionPackageSearchResultsToPackagesWebCheckoutFragment", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesSearchResultsFragmentDirections {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: PackagesSearchResultsFragmentDirections.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u000fR\u001a\u0010!\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0015R\u0014\u0010'\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, m122960d2 = {"Lcom/expedia/packages/psr/search/view/PackagesSearchResultsFragmentDirections$ActionPackageSearchResultsToPackagesHotelDetailsFragment;", "Li7/w;", "", "hotelId", "Lcom/expedia/bookings/data/hotels/HotelFeeType;", "hotelFeeType", "Lcom/expedia/bookings/data/hotels/HotelTrackingInfo;", "TravelAdTrackingInfo", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/hotels/HotelFeeType;Lcom/expedia/bookings/data/hotels/HotelTrackingInfo;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/bookings/data/hotels/HotelFeeType;", "component3", "()Lcom/expedia/bookings/data/hotels/HotelTrackingInfo;", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/data/hotels/HotelFeeType;Lcom/expedia/bookings/data/hotels/HotelTrackingInfo;)Lcom/expedia/packages/psr/search/view/PackagesSearchResultsFragmentDirections$ActionPackageSearchResultsToPackagesHotelDetailsFragment;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getHotelId", "Lcom/expedia/bookings/data/hotels/HotelFeeType;", "getHotelFeeType", "Lcom/expedia/bookings/data/hotels/HotelTrackingInfo;", "getTravelAdTrackingInfo", "actionId", "I", "getActionId", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", Condition.JSON_PROPERTY_ARGUMENTS, "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ActionPackageSearchResultsToPackagesHotelDetailsFragment implements InterfaceC33754w {

        @NotNull
        private final HotelTrackingInfo TravelAdTrackingInfo;
        private final int actionId;

        @NotNull
        private final HotelFeeType hotelFeeType;

        @NotNull
        private final String hotelId;

        public ActionPackageSearchResultsToPackagesHotelDetailsFragment(@NotNull String hotelId, @NotNull HotelFeeType hotelFeeType, @NotNull HotelTrackingInfo TravelAdTrackingInfo) {
            Intrinsics.checkNotNullParameter(hotelId, "hotelId");
            Intrinsics.checkNotNullParameter(hotelFeeType, "hotelFeeType");
            Intrinsics.checkNotNullParameter(TravelAdTrackingInfo, "TravelAdTrackingInfo");
            this.hotelId = hotelId;
            this.hotelFeeType = hotelFeeType;
            this.TravelAdTrackingInfo = TravelAdTrackingInfo;
            this.actionId = C9869R.id.action_packageSearchResults_to_packagesHotelDetailsFragment;
        }

        public static /* synthetic */ ActionPackageSearchResultsToPackagesHotelDetailsFragment copy$default(ActionPackageSearchResultsToPackagesHotelDetailsFragment actionPackageSearchResultsToPackagesHotelDetailsFragment, String str, HotelFeeType hotelFeeType, HotelTrackingInfo hotelTrackingInfo, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = actionPackageSearchResultsToPackagesHotelDetailsFragment.hotelId;
            }
            if ((i14 & 2) != 0) {
                hotelFeeType = actionPackageSearchResultsToPackagesHotelDetailsFragment.hotelFeeType;
            }
            if ((i14 & 4) != 0) {
                hotelTrackingInfo = actionPackageSearchResultsToPackagesHotelDetailsFragment.TravelAdTrackingInfo;
            }
            return actionPackageSearchResultsToPackagesHotelDetailsFragment.copy(str, hotelFeeType, hotelTrackingInfo);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getHotelId() {
            return this.hotelId;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final HotelFeeType getHotelFeeType() {
            return this.hotelFeeType;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final HotelTrackingInfo getTravelAdTrackingInfo() {
            return this.TravelAdTrackingInfo;
        }

        @NotNull
        public final ActionPackageSearchResultsToPackagesHotelDetailsFragment copy(@NotNull String hotelId, @NotNull HotelFeeType hotelFeeType, @NotNull HotelTrackingInfo TravelAdTrackingInfo) {
            Intrinsics.checkNotNullParameter(hotelId, "hotelId");
            Intrinsics.checkNotNullParameter(hotelFeeType, "hotelFeeType");
            Intrinsics.checkNotNullParameter(TravelAdTrackingInfo, "TravelAdTrackingInfo");
            return new ActionPackageSearchResultsToPackagesHotelDetailsFragment(hotelId, hotelFeeType, TravelAdTrackingInfo);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionPackageSearchResultsToPackagesHotelDetailsFragment)) {
                return false;
            }
            ActionPackageSearchResultsToPackagesHotelDetailsFragment actionPackageSearchResultsToPackagesHotelDetailsFragment = (ActionPackageSearchResultsToPackagesHotelDetailsFragment) other;
            return Intrinsics.m123810e(this.hotelId, actionPackageSearchResultsToPackagesHotelDetailsFragment.hotelId) && this.hotelFeeType == actionPackageSearchResultsToPackagesHotelDetailsFragment.hotelFeeType && Intrinsics.m123810e(this.TravelAdTrackingInfo, actionPackageSearchResultsToPackagesHotelDetailsFragment.TravelAdTrackingInfo);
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
            bundle.putString("hotelId", this.hotelId);
            if (Parcelable.class.isAssignableFrom(HotelFeeType.class)) {
                Object obj = this.hotelFeeType;
                Intrinsics.m123813h(obj, "null cannot be cast to non-null type android.os.Parcelable");
                bundle.putParcelable("hotelFeeType", (Parcelable) obj);
            } else {
                if (!Serializable.class.isAssignableFrom(HotelFeeType.class)) {
                    throw new UnsupportedOperationException(HotelFeeType.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                }
                HotelFeeType hotelFeeType = this.hotelFeeType;
                Intrinsics.m123813h(hotelFeeType, "null cannot be cast to non-null type java.io.Serializable");
                bundle.putSerializable("hotelFeeType", hotelFeeType);
            }
            if (Parcelable.class.isAssignableFrom(HotelTrackingInfo.class)) {
                Object obj2 = this.TravelAdTrackingInfo;
                Intrinsics.m123813h(obj2, "null cannot be cast to non-null type android.os.Parcelable");
                bundle.putParcelable("TravelAdTrackingInfo", (Parcelable) obj2);
                return bundle;
            }
            if (Serializable.class.isAssignableFrom(HotelTrackingInfo.class)) {
                HotelTrackingInfo hotelTrackingInfo = this.TravelAdTrackingInfo;
                Intrinsics.m123813h(hotelTrackingInfo, "null cannot be cast to non-null type java.io.Serializable");
                bundle.putSerializable("TravelAdTrackingInfo", hotelTrackingInfo);
                return bundle;
            }
            throw new UnsupportedOperationException(HotelTrackingInfo.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }

        @NotNull
        public final HotelFeeType getHotelFeeType() {
            return this.hotelFeeType;
        }

        @NotNull
        public final String getHotelId() {
            return this.hotelId;
        }

        @NotNull
        public final HotelTrackingInfo getTravelAdTrackingInfo() {
            return this.TravelAdTrackingInfo;
        }

        public int hashCode() {
            return (((this.hotelId.hashCode() * 31) + this.hotelFeeType.hashCode()) * 31) + this.TravelAdTrackingInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActionPackageSearchResultsToPackagesHotelDetailsFragment(hotelId=" + this.hotelId + ", hotelFeeType=" + this.hotelFeeType + ", TravelAdTrackingInfo=" + this.TravelAdTrackingInfo + ")";
        }
    }

    /* compiled from: PackagesSearchResultsFragmentDirections.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007R\u001a\u0010\u0015\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0014\u0010\u001b\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/packages/psr/search/view/PackagesSearchResultsFragmentDirections$ActionPackageSearchResultsToPackagesWebCheckoutFragment;", "Li7/w;", "", PackagesConstants.PACKAGES_CHECKOUT_URL, "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/expedia/packages/psr/search/view/PackagesSearchResultsFragmentDirections$ActionPackageSearchResultsToPackagesWebCheckoutFragment;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCheckoutUrl", "actionId", "I", "getActionId", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", Condition.JSON_PROPERTY_ARGUMENTS, "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ActionPackageSearchResultsToPackagesWebCheckoutFragment implements InterfaceC33754w {
        private final int actionId;

        @NotNull
        private final String checkoutUrl;

        public ActionPackageSearchResultsToPackagesWebCheckoutFragment(@NotNull String checkoutUrl) {
            Intrinsics.checkNotNullParameter(checkoutUrl, "checkoutUrl");
            this.checkoutUrl = checkoutUrl;
            this.actionId = C9869R.id.action_packageSearchResults_to_packagesWebCheckoutFragment;
        }

        public static /* synthetic */ ActionPackageSearchResultsToPackagesWebCheckoutFragment copy$default(ActionPackageSearchResultsToPackagesWebCheckoutFragment actionPackageSearchResultsToPackagesWebCheckoutFragment, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = actionPackageSearchResultsToPackagesWebCheckoutFragment.checkoutUrl;
            }
            return actionPackageSearchResultsToPackagesWebCheckoutFragment.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getCheckoutUrl() {
            return this.checkoutUrl;
        }

        @NotNull
        public final ActionPackageSearchResultsToPackagesWebCheckoutFragment copy(@NotNull String checkoutUrl) {
            Intrinsics.checkNotNullParameter(checkoutUrl, "checkoutUrl");
            return new ActionPackageSearchResultsToPackagesWebCheckoutFragment(checkoutUrl);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActionPackageSearchResultsToPackagesWebCheckoutFragment) && Intrinsics.m123810e(this.checkoutUrl, ((ActionPackageSearchResultsToPackagesWebCheckoutFragment) other).checkoutUrl);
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
            bundle.putString(PackagesConstants.PACKAGES_CHECKOUT_URL, this.checkoutUrl);
            return bundle;
        }

        @NotNull
        public final String getCheckoutUrl() {
            return this.checkoutUrl;
        }

        public int hashCode() {
            return this.checkoutUrl.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActionPackageSearchResultsToPackagesWebCheckoutFragment(checkoutUrl=" + this.checkoutUrl + ")";
        }
    }

    /* compiled from: PackagesSearchResultsFragmentDirections.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0006J\u0015\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0011¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/packages/psr/search/view/PackagesSearchResultsFragmentDirections$Companion;", "", "<init>", "()V", "Li7/w;", "actionPackageSearchResultsToPackagesHotelResultsFragment", "()Li7/w;", "", "hotelId", "Lcom/expedia/bookings/data/hotels/HotelFeeType;", "hotelFeeType", "Lcom/expedia/bookings/data/hotels/HotelTrackingInfo;", "TravelAdTrackingInfo", "actionPackageSearchResultsToPackagesHotelDetailsFragment", "(Ljava/lang/String;Lcom/expedia/bookings/data/hotels/HotelFeeType;Lcom/expedia/bookings/data/hotels/HotelTrackingInfo;)Li7/w;", PackagesConstants.PACKAGES_CHECKOUT_URL, "actionPackageSearchResultsToPackagesWebCheckoutFragment", "(Ljava/lang/String;)Li7/w;", "actionPackageSearchResultsToPackagesFlightResultsFragment", "actionPackagesCarResultsToPackagesWebCheckoutFragment", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InterfaceC33754w actionPackageSearchResultsToPackagesFlightResultsFragment() {
            return new ActionOnlyNavDirections(C9869R.id.action_packageSearchResults_to_packagesFlightResultsFragment);
        }

        @NotNull
        public final InterfaceC33754w actionPackageSearchResultsToPackagesHotelDetailsFragment(@NotNull String hotelId, @NotNull HotelFeeType hotelFeeType, @NotNull HotelTrackingInfo TravelAdTrackingInfo) {
            Intrinsics.checkNotNullParameter(hotelId, "hotelId");
            Intrinsics.checkNotNullParameter(hotelFeeType, "hotelFeeType");
            Intrinsics.checkNotNullParameter(TravelAdTrackingInfo, "TravelAdTrackingInfo");
            return new ActionPackageSearchResultsToPackagesHotelDetailsFragment(hotelId, hotelFeeType, TravelAdTrackingInfo);
        }

        @NotNull
        public final InterfaceC33754w actionPackageSearchResultsToPackagesHotelResultsFragment() {
            return new ActionOnlyNavDirections(C9869R.id.action_packageSearchResults_to_packagesHotelResultsFragment);
        }

        @NotNull
        public final InterfaceC33754w actionPackageSearchResultsToPackagesWebCheckoutFragment(@NotNull String checkoutUrl) {
            Intrinsics.checkNotNullParameter(checkoutUrl, "checkoutUrl");
            return new ActionPackageSearchResultsToPackagesWebCheckoutFragment(checkoutUrl);
        }

        @NotNull
        public final InterfaceC33754w actionPackagesCarResultsToPackagesWebCheckoutFragment(@NotNull String checkoutUrl) {
            Intrinsics.checkNotNullParameter(checkoutUrl, "checkoutUrl");
            return PackageNavigationControllerDirections.INSTANCE.actionPackagesCarResultsToPackagesWebCheckoutFragment(checkoutUrl);
        }

        private Companion() {
        }
    }

    private PackagesSearchResultsFragmentDirections() {
    }
}
