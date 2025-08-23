package l62;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsHeading;
import ge.EgdsTextList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsClientSideAnalyticsFragment;

/* compiled from: FlightsSplitTicketMessaging.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0017\u0010\u000fR\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010!\u001a\u0004\b\u001f\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010#\u001a\u0004\b\u001b\u0010$¨\u0006%"}, m122960d2 = {"Ll62/l1;", "", "Lge/g4;", "heading", "Lge/ha;", "textList", "", "closeAccessibility", "", "Lwr/m5;", "displayAnalytics", "closeAnalytics", "<init>", "(Lge/g4;Lge/ha;Ljava/lang/String;Ljava/util/List;Lwr/m5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lge/g4;", "d", "()Lge/g4;", "b", "Lge/ha;", "e", "()Lge/ha;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "Ljava/util/List;", "()Ljava/util/List;", "Lwr/m5;", "()Lwr/m5;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l62.l1, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SheetContent {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EgdsHeading heading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EgdsTextList textList;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String closeAccessibility;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<FlightsClientSideAnalyticsFragment> displayAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final FlightsClientSideAnalyticsFragment closeAnalytics;

    public SheetContent(@NotNull EgdsHeading heading, @NotNull EgdsTextList textList, String str, List<FlightsClientSideAnalyticsFragment> list, FlightsClientSideAnalyticsFragment flightsClientSideAnalyticsFragment) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(textList, "textList");
        this.heading = heading;
        this.textList = textList;
        this.closeAccessibility = str;
        this.displayAnalytics = list;
        this.closeAnalytics = flightsClientSideAnalyticsFragment;
    }

    /* renamed from: a, reason: from getter */
    public final String getCloseAccessibility() {
        return this.closeAccessibility;
    }

    /* renamed from: b, reason: from getter */
    public final FlightsClientSideAnalyticsFragment getCloseAnalytics() {
        return this.closeAnalytics;
    }

    /* renamed from: c */
    public final List<FlightsClientSideAnalyticsFragment> m135917c() {
        return this.displayAnalytics;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final EgdsHeading getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final EgdsTextList getTextList() {
        return this.textList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SheetContent)) {
            return false;
        }
        SheetContent sheetContent = (SheetContent) other;
        return Intrinsics.m123810e(this.heading, sheetContent.heading) && Intrinsics.m123810e(this.textList, sheetContent.textList) && Intrinsics.m123810e(this.closeAccessibility, sheetContent.closeAccessibility) && Intrinsics.m123810e(this.displayAnalytics, sheetContent.displayAnalytics) && Intrinsics.m123810e(this.closeAnalytics, sheetContent.closeAnalytics);
    }

    public int hashCode() {
        int iHashCode = ((this.heading.hashCode() * 31) + this.textList.hashCode()) * 31;
        String str = this.closeAccessibility;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<FlightsClientSideAnalyticsFragment> list = this.displayAnalytics;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        FlightsClientSideAnalyticsFragment flightsClientSideAnalyticsFragment = this.closeAnalytics;
        return iHashCode3 + (flightsClientSideAnalyticsFragment != null ? flightsClientSideAnalyticsFragment.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SheetContent(heading=" + this.heading + ", textList=" + this.textList + ", closeAccessibility=" + this.closeAccessibility + ", displayAnalytics=" + this.displayAnalytics + ", closeAnalytics=" + this.closeAnalytics + ")";
    }
}
