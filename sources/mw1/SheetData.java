package mw1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tm.UniversalProfileAnalyticEvent;

/* compiled from: HelpFeedback.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001a\u001a\u0004\b\u0017\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lmw1/y;", "", "", "title", "Ltm/u1;", "closeSheetAnalytics", "", "Lmw1/x;", "linksList", "<init>", "(Ljava/lang/String;Ltm/u1;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ltm/u1;", "()Ltm/u1;", "Ljava/util/List;", "()Ljava/util/List;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mw1.y, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class SheetData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final UniversalProfileAnalyticEvent closeSheetAnalytics;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<LinkData> linksList;

    public SheetData(@NotNull String title, UniversalProfileAnalyticEvent universalProfileAnalyticEvent, @NotNull List<LinkData> linksList) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(linksList, "linksList");
        this.title = title;
        this.closeSheetAnalytics = universalProfileAnalyticEvent;
        this.linksList = linksList;
    }

    /* renamed from: a, reason: from getter */
    public final UniversalProfileAnalyticEvent getCloseSheetAnalytics() {
        return this.closeSheetAnalytics;
    }

    @NotNull
    /* renamed from: b */
    public final List<LinkData> m167139b() {
        return this.linksList;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SheetData)) {
            return false;
        }
        SheetData sheetData = (SheetData) other;
        return Intrinsics.m123810e(this.title, sheetData.title) && Intrinsics.m123810e(this.closeSheetAnalytics, sheetData.closeSheetAnalytics) && Intrinsics.m123810e(this.linksList, sheetData.linksList);
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        UniversalProfileAnalyticEvent universalProfileAnalyticEvent = this.closeSheetAnalytics;
        return ((iHashCode + (universalProfileAnalyticEvent == null ? 0 : universalProfileAnalyticEvent.hashCode())) * 31) + this.linksList.hashCode();
    }

    @NotNull
    public String toString() {
        return "SheetData(title=" + this.title + ", closeSheetAnalytics=" + this.closeSheetAnalytics + ", linksList=" + this.linksList + ")";
    }
}
