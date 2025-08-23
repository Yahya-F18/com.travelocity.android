package l62;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsClientSideAnalyticsFragment;

/* compiled from: OneClickFareUpgradeLoadedDataHelper.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0081\b\u0018\u00002\u00020\u0001B1\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018¨\u0006\u001c"}, m122960d2 = {"Ll62/g;", "", "", "Ll62/f;", "sectionList", "Ll62/f1;", "title", "Lwr/m5;", "displayAnalytics", "<init>", "(Ljava/util/List;Ll62/f1;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "Ll62/f1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ll62/f1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l62.g, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsOneClickFareUpgradeSelectedFareSection {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final List<FlightsOneClickFareUpgradeSectionItem> sectionList;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final OneClickFareUpgradeTitle title;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final List<FlightsClientSideAnalyticsFragment> displayAnalytics;

    public FlightsOneClickFareUpgradeSelectedFareSection(List<FlightsOneClickFareUpgradeSectionItem> list, OneClickFareUpgradeTitle oneClickFareUpgradeTitle, List<FlightsClientSideAnalyticsFragment> list2) {
        this.sectionList = list;
        this.title = oneClickFareUpgradeTitle;
        this.displayAnalytics = list2;
    }

    /* renamed from: a */
    public final List<FlightsClientSideAnalyticsFragment> m135856a() {
        return this.displayAnalytics;
    }

    /* renamed from: b */
    public final List<FlightsOneClickFareUpgradeSectionItem> m135857b() {
        return this.sectionList;
    }

    /* renamed from: c, reason: from getter */
    public final OneClickFareUpgradeTitle getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsOneClickFareUpgradeSelectedFareSection)) {
            return false;
        }
        FlightsOneClickFareUpgradeSelectedFareSection flightsOneClickFareUpgradeSelectedFareSection = (FlightsOneClickFareUpgradeSelectedFareSection) other;
        return Intrinsics.m123810e(this.sectionList, flightsOneClickFareUpgradeSelectedFareSection.sectionList) && Intrinsics.m123810e(this.title, flightsOneClickFareUpgradeSelectedFareSection.title) && Intrinsics.m123810e(this.displayAnalytics, flightsOneClickFareUpgradeSelectedFareSection.displayAnalytics);
    }

    public int hashCode() {
        List<FlightsOneClickFareUpgradeSectionItem> list = this.sectionList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        OneClickFareUpgradeTitle oneClickFareUpgradeTitle = this.title;
        int iHashCode2 = (iHashCode + (oneClickFareUpgradeTitle == null ? 0 : oneClickFareUpgradeTitle.hashCode())) * 31;
        List<FlightsClientSideAnalyticsFragment> list2 = this.displayAnalytics;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsOneClickFareUpgradeSelectedFareSection(sectionList=" + this.sectionList + ", title=" + this.title + ", displayAnalytics=" + this.displayAnalytics + ")";
    }
}
