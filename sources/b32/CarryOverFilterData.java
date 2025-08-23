package b32;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsActionLinkFragment;
import p714wr.FlightsCarryOverFiltersCard;

/* compiled from: FlightCarryOverFilterUtils.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u0016\u0010\u001eR\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001f\u001a\u0004\b\u0019\u0010 ¨\u0006!"}, m122960d2 = {"Lb32/a;", "", "", GrowthMobileProviderImpl.MESSAGE, "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "Llq/d2;", "action", "", "Lwr/k4$b;", "displayAnalytics", "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;Llq/d2;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "Llq/d2;", "()Llq/d2;", "Ljava/util/List;", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b32.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class CarryOverFilterData {

    /* renamed from: e */
    public static final int f31230e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String message;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Icon icon;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final FlightsActionLinkFragment action;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<FlightsCarryOverFiltersCard.DisplayAnalytic> displayAnalytics;

    public CarryOverFilterData(@NotNull String message, Icon icon, FlightsActionLinkFragment flightsActionLinkFragment, List<FlightsCarryOverFiltersCard.DisplayAnalytic> list) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.message = message;
        this.icon = icon;
        this.action = flightsActionLinkFragment;
        this.displayAnalytics = list;
    }

    /* renamed from: a, reason: from getter */
    public final FlightsActionLinkFragment getAction() {
        return this.action;
    }

    /* renamed from: b */
    public final List<FlightsCarryOverFiltersCard.DisplayAnalytic> m26681b() {
        return this.displayAnalytics;
    }

    /* renamed from: c, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarryOverFilterData)) {
            return false;
        }
        CarryOverFilterData carryOverFilterData = (CarryOverFilterData) other;
        return Intrinsics.m123810e(this.message, carryOverFilterData.message) && Intrinsics.m123810e(this.icon, carryOverFilterData.icon) && Intrinsics.m123810e(this.action, carryOverFilterData.action) && Intrinsics.m123810e(this.displayAnalytics, carryOverFilterData.displayAnalytics);
    }

    public int hashCode() {
        int iHashCode = this.message.hashCode() * 31;
        Icon icon = this.icon;
        int iHashCode2 = (iHashCode + (icon == null ? 0 : icon.hashCode())) * 31;
        FlightsActionLinkFragment flightsActionLinkFragment = this.action;
        int iHashCode3 = (iHashCode2 + (flightsActionLinkFragment == null ? 0 : flightsActionLinkFragment.hashCode())) * 31;
        List<FlightsCarryOverFiltersCard.DisplayAnalytic> list = this.displayAnalytics;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CarryOverFilterData(message=" + this.message + ", icon=" + this.icon + ", action=" + this.action + ", displayAnalytics=" + this.displayAnalytics + ")";
    }
}
