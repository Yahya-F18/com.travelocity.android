package l62;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsTextWrapper;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsEgdsStylizedText;
import p714wr.FlightsClientSideAnalyticsFragment;

/* compiled from: OneClickFareUpgradeLoadedDataHelper.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0081\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010!\u001a\u0004\b\u0017\u0010\"¨\u0006#"}, m122960d2 = {"Ll62/d;", "", "Lge/sa;", "primaryText", "secondaryText", "", "tertiaryText", "Llq/m5;", "tertiaryContent", "", "Lwr/m5;", "displayAnalytics", "<init>", "(Lge/sa;Lge/sa;Ljava/lang/String;Llq/m5;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lge/sa;", "b", "()Lge/sa;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "e", "d", "Llq/m5;", "()Llq/m5;", "Ljava/util/List;", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l62.d, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsOneClickFareUpgradeListItem {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EgdsTextWrapper primaryText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EgdsTextWrapper secondaryText;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String tertiaryText;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final FlightsEgdsStylizedText tertiaryContent;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<FlightsClientSideAnalyticsFragment> displayAnalytics;

    public FlightsOneClickFareUpgradeListItem(@NotNull EgdsTextWrapper primaryText, EgdsTextWrapper egdsTextWrapper, String str, FlightsEgdsStylizedText flightsEgdsStylizedText, List<FlightsClientSideAnalyticsFragment> list) {
        Intrinsics.checkNotNullParameter(primaryText, "primaryText");
        this.primaryText = primaryText;
        this.secondaryText = egdsTextWrapper;
        this.tertiaryText = str;
        this.tertiaryContent = flightsEgdsStylizedText;
        this.displayAnalytics = list;
    }

    /* renamed from: a */
    public final List<FlightsClientSideAnalyticsFragment> m135824a() {
        return this.displayAnalytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EgdsTextWrapper getPrimaryText() {
        return this.primaryText;
    }

    /* renamed from: c, reason: from getter */
    public final EgdsTextWrapper getSecondaryText() {
        return this.secondaryText;
    }

    /* renamed from: d, reason: from getter */
    public final FlightsEgdsStylizedText getTertiaryContent() {
        return this.tertiaryContent;
    }

    /* renamed from: e, reason: from getter */
    public final String getTertiaryText() {
        return this.tertiaryText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsOneClickFareUpgradeListItem)) {
            return false;
        }
        FlightsOneClickFareUpgradeListItem flightsOneClickFareUpgradeListItem = (FlightsOneClickFareUpgradeListItem) other;
        return Intrinsics.m123810e(this.primaryText, flightsOneClickFareUpgradeListItem.primaryText) && Intrinsics.m123810e(this.secondaryText, flightsOneClickFareUpgradeListItem.secondaryText) && Intrinsics.m123810e(this.tertiaryText, flightsOneClickFareUpgradeListItem.tertiaryText) && Intrinsics.m123810e(this.tertiaryContent, flightsOneClickFareUpgradeListItem.tertiaryContent) && Intrinsics.m123810e(this.displayAnalytics, flightsOneClickFareUpgradeListItem.displayAnalytics);
    }

    public int hashCode() {
        int iHashCode = this.primaryText.hashCode() * 31;
        EgdsTextWrapper egdsTextWrapper = this.secondaryText;
        int iHashCode2 = (iHashCode + (egdsTextWrapper == null ? 0 : egdsTextWrapper.hashCode())) * 31;
        String str = this.tertiaryText;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        FlightsEgdsStylizedText flightsEgdsStylizedText = this.tertiaryContent;
        int iHashCode4 = (iHashCode3 + (flightsEgdsStylizedText == null ? 0 : flightsEgdsStylizedText.hashCode())) * 31;
        List<FlightsClientSideAnalyticsFragment> list = this.displayAnalytics;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsOneClickFareUpgradeListItem(primaryText=" + this.primaryText + ", secondaryText=" + this.secondaryText + ", tertiaryText=" + this.tertiaryText + ", tertiaryContent=" + this.tertiaryContent + ", displayAnalytics=" + this.displayAnalytics + ")";
    }
}
