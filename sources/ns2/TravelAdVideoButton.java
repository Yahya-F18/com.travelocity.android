package ns2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelAdsVideoData.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\u0018\u001a\u0004\b+\u0010\u0010¨\u0006,"}, m122960d2 = {"Lns2/b;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lke/l;", "analytics", "", "analyticsUrl", "", "disabled", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "primary", "<init>", "(Ljava/lang/String;Lke/l;Ljava/util/List;Ljava/lang/Boolean;Lcom/bex/graphqlmodels/egds/fragment/Icon;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getAccessibility", "b", "Lke/l;", "getAnalytics", "()Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "getAnalyticsUrl", "()Ljava/util/List;", "d", "Ljava/lang/Boolean;", "getDisabled", "()Ljava/lang/Boolean;", "e", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "getIcon", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", PhoneLaunchActivity.TAG, "getPrimary", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ns2.b, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TravelAdVideoButton {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibility;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics analytics;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> analyticsUrl;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Boolean disabled;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Icon icon;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String primary;

    public TravelAdVideoButton(@NotNull String accessibility, ClientSideAnalytics clientSideAnalytics, @NotNull List<String> analyticsUrl, Boolean bool, Icon icon, @NotNull String primary) {
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(analyticsUrl, "analyticsUrl");
        Intrinsics.checkNotNullParameter(primary, "primary");
        this.accessibility = accessibility;
        this.analytics = clientSideAnalytics;
        this.analyticsUrl = analyticsUrl;
        this.disabled = bool;
        this.icon = icon;
        this.primary = primary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelAdVideoButton)) {
            return false;
        }
        TravelAdVideoButton travelAdVideoButton = (TravelAdVideoButton) other;
        return Intrinsics.m123810e(this.accessibility, travelAdVideoButton.accessibility) && Intrinsics.m123810e(this.analytics, travelAdVideoButton.analytics) && Intrinsics.m123810e(this.analyticsUrl, travelAdVideoButton.analyticsUrl) && Intrinsics.m123810e(this.disabled, travelAdVideoButton.disabled) && Intrinsics.m123810e(this.icon, travelAdVideoButton.icon) && Intrinsics.m123810e(this.primary, travelAdVideoButton.primary);
    }

    public int hashCode() {
        int iHashCode = this.accessibility.hashCode() * 31;
        ClientSideAnalytics clientSideAnalytics = this.analytics;
        int iHashCode2 = (((iHashCode + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31) + this.analyticsUrl.hashCode()) * 31;
        Boolean bool = this.disabled;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Icon icon = this.icon;
        return ((iHashCode3 + (icon != null ? icon.hashCode() : 0)) * 31) + this.primary.hashCode();
    }

    @NotNull
    public String toString() {
        return "TravelAdVideoButton(accessibility=" + this.accessibility + ", analytics=" + this.analytics + ", analyticsUrl=" + this.analyticsUrl + ", disabled=" + this.disabled + ", icon=" + this.icon + ", primary=" + this.primary + ")";
    }
}
