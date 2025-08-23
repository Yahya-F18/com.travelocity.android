package l62;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.b21;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneClickFareUpgradeLoadedDataHelper.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0081\b\u0018\u00002\u00020\u0001BU\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000fR\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u0019R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u0019R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b%\u0010\u001b\u001a\u0004\b&\u0010\u000f¨\u0006'"}, m122960d2 = {"Ll62/f;", "", "", "Ll62/d;", "flightsOneClickFareUpgradeListItem", "", "heading", "additionalInfo", "footnote", "Lmd0/b21;", "category", "accessibilityMessage", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lmd0/b21;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/lang/String;", "getHeading", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getAdditionalInfo", "d", "getFootnote", "e", "Lmd0/b21;", "getCategory", "()Lmd0/b21;", PhoneLaunchActivity.TAG, "getAccessibilityMessage", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l62.f, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsOneClickFareUpgradeSectionItem {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final List<FlightsOneClickFareUpgradeListItem> flightsOneClickFareUpgradeListItem;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final List<String> additionalInfo;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<String> footnote;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final b21 category;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String accessibilityMessage;

    public FlightsOneClickFareUpgradeSectionItem(List<FlightsOneClickFareUpgradeListItem> list, String str, List<String> list2, List<String> list3, b21 b21Var, String str2) {
        this.flightsOneClickFareUpgradeListItem = list;
        this.heading = str;
        this.additionalInfo = list2;
        this.footnote = list3;
        this.category = b21Var;
        this.accessibilityMessage = str2;
    }

    /* renamed from: a */
    public final List<FlightsOneClickFareUpgradeListItem> m135852a() {
        return this.flightsOneClickFareUpgradeListItem;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsOneClickFareUpgradeSectionItem)) {
            return false;
        }
        FlightsOneClickFareUpgradeSectionItem flightsOneClickFareUpgradeSectionItem = (FlightsOneClickFareUpgradeSectionItem) other;
        return Intrinsics.m123810e(this.flightsOneClickFareUpgradeListItem, flightsOneClickFareUpgradeSectionItem.flightsOneClickFareUpgradeListItem) && Intrinsics.m123810e(this.heading, flightsOneClickFareUpgradeSectionItem.heading) && Intrinsics.m123810e(this.additionalInfo, flightsOneClickFareUpgradeSectionItem.additionalInfo) && Intrinsics.m123810e(this.footnote, flightsOneClickFareUpgradeSectionItem.footnote) && this.category == flightsOneClickFareUpgradeSectionItem.category && Intrinsics.m123810e(this.accessibilityMessage, flightsOneClickFareUpgradeSectionItem.accessibilityMessage);
    }

    public int hashCode() {
        List<FlightsOneClickFareUpgradeListItem> list = this.flightsOneClickFareUpgradeListItem;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.heading;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list2 = this.additionalInfo;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.footnote;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        b21 b21Var = this.category;
        int iHashCode5 = (iHashCode4 + (b21Var == null ? 0 : b21Var.hashCode())) * 31;
        String str2 = this.accessibilityMessage;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsOneClickFareUpgradeSectionItem(flightsOneClickFareUpgradeListItem=" + this.flightsOneClickFareUpgradeListItem + ", heading=" + this.heading + ", additionalInfo=" + this.additionalInfo + ", footnote=" + this.footnote + ", category=" + this.category + ", accessibilityMessage=" + this.accessibilityMessage + ")";
    }
}
