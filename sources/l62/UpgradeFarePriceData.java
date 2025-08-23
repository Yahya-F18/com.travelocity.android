package l62;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsTextWrapper;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsClientSideAnalyticsFragment;

/* compiled from: OneClickFareUpgradeLoadedDataHelper.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0081\b\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u0015\u0010\u001b¨\u0006\u001f"}, m122960d2 = {"Ll62/m1;", "", "Lge/sa;", "primaryText", "", "secondaryText", "", "accessibilityInfo", "Lwr/m5;", "displayAnalytics", "<init>", "(Lge/sa;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lge/sa;", "b", "()Lge/sa;", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "Ljava/lang/String;", "getAccessibilityInfo", "d", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l62.m1, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class UpgradeFarePriceData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EgdsTextWrapper primaryText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List<EgdsTextWrapper> secondaryText;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String accessibilityInfo;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<FlightsClientSideAnalyticsFragment> displayAnalytics;

    public UpgradeFarePriceData(EgdsTextWrapper egdsTextWrapper, List<EgdsTextWrapper> list, String str, List<FlightsClientSideAnalyticsFragment> list2) {
        this.primaryText = egdsTextWrapper;
        this.secondaryText = list;
        this.accessibilityInfo = str;
        this.displayAnalytics = list2;
    }

    /* renamed from: a */
    public final List<FlightsClientSideAnalyticsFragment> m135920a() {
        return this.displayAnalytics;
    }

    /* renamed from: b, reason: from getter */
    public final EgdsTextWrapper getPrimaryText() {
        return this.primaryText;
    }

    /* renamed from: c */
    public final List<EgdsTextWrapper> m135922c() {
        return this.secondaryText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpgradeFarePriceData)) {
            return false;
        }
        UpgradeFarePriceData upgradeFarePriceData = (UpgradeFarePriceData) other;
        return Intrinsics.m123810e(this.primaryText, upgradeFarePriceData.primaryText) && Intrinsics.m123810e(this.secondaryText, upgradeFarePriceData.secondaryText) && Intrinsics.m123810e(this.accessibilityInfo, upgradeFarePriceData.accessibilityInfo) && Intrinsics.m123810e(this.displayAnalytics, upgradeFarePriceData.displayAnalytics);
    }

    public int hashCode() {
        EgdsTextWrapper egdsTextWrapper = this.primaryText;
        int iHashCode = (egdsTextWrapper == null ? 0 : egdsTextWrapper.hashCode()) * 31;
        List<EgdsTextWrapper> list = this.secondaryText;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.accessibilityInfo;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<FlightsClientSideAnalyticsFragment> list2 = this.displayAnalytics;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UpgradeFarePriceData(primaryText=" + this.primaryText + ", secondaryText=" + this.secondaryText + ", accessibilityInfo=" + this.accessibilityInfo + ", displayAnalytics=" + this.displayAnalytics + ")";
    }

    public /* synthetic */ UpgradeFarePriceData(EgdsTextWrapper egdsTextWrapper, List list, String str, List list2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(egdsTextWrapper, list, str, (i14 & 8) != 0 ? null : list2);
    }
}
