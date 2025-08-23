package ax1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DealGroupNavigationButtonData.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\fR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001c\u0010\fR\u001a\u0010\u001f\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001e\u0010\fR\u001a\u0010$\u001a\u00020 8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0015\u0010#¨\u0006%"}, m122960d2 = {"Lax1/e;", "Lax1/s;", "", "buttonLabel", "actionUrl", "", "Lke/l;", "onClickAnalytics", Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljava/util/List;", "d", "()Ljava/util/List;", "getAccessibility", "e", "getId", "id", "Lax1/m;", PhoneLaunchActivity.TAG, "Lax1/m;", "()Lax1/m;", "itemType", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ax1.e, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DealGroupNavigationButtonData implements InterfaceC5670s {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String buttonLabel;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String actionUrl;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ClientSideAnalytics> onClickAnalytics;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String id;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final EnumC5664m itemType;

    public DealGroupNavigationButtonData(@NotNull String buttonLabel, @NotNull String actionUrl, @NotNull List<ClientSideAnalytics> onClickAnalytics, String str) {
        Intrinsics.checkNotNullParameter(buttonLabel, "buttonLabel");
        Intrinsics.checkNotNullParameter(actionUrl, "actionUrl");
        Intrinsics.checkNotNullParameter(onClickAnalytics, "onClickAnalytics");
        this.buttonLabel = buttonLabel;
        this.actionUrl = actionUrl;
        this.onClickAnalytics = onClickAnalytics;
        this.accessibility = str;
        this.id = "see_all_deals";
        this.itemType = EnumC5664m.f30171h;
    }

    @Override // ax1.InterfaceC5666o
    @NotNull
    /* renamed from: a, reason: from getter */
    public EnumC5664m getItemType() {
        return this.itemType;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getActionUrl() {
        return this.actionUrl;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public String getButtonLabel() {
        return this.buttonLabel;
    }

    @NotNull
    /* renamed from: d */
    public final List<ClientSideAnalytics> m25859d() {
        return this.onClickAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DealGroupNavigationButtonData)) {
            return false;
        }
        DealGroupNavigationButtonData dealGroupNavigationButtonData = (DealGroupNavigationButtonData) other;
        return Intrinsics.m123810e(this.buttonLabel, dealGroupNavigationButtonData.buttonLabel) && Intrinsics.m123810e(this.actionUrl, dealGroupNavigationButtonData.actionUrl) && Intrinsics.m123810e(this.onClickAnalytics, dealGroupNavigationButtonData.onClickAnalytics) && Intrinsics.m123810e(this.accessibility, dealGroupNavigationButtonData.accessibility);
    }

    public int hashCode() {
        int iHashCode = ((((this.buttonLabel.hashCode() * 31) + this.actionUrl.hashCode()) * 31) + this.onClickAnalytics.hashCode()) * 31;
        String str = this.accessibility;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "DealGroupNavigationButtonData(buttonLabel=" + this.buttonLabel + ", actionUrl=" + this.actionUrl + ", onClickAnalytics=" + this.onClickAnalytics + ", accessibility=" + this.accessibility + ")";
    }
}
