package sq1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import z20.AdTransparencyButton;

/* compiled from: FeaturedBadgeData.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0017\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lsq1/a;", "", "Lz20/a;", "adTransparencyButton", "Lsq1/h;", "sheetData", "Lke/l;", "clickAnalytics", "<init>", "(Lz20/a;Lsq1/h;Lke/l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lz20/a;", "()Lz20/a;", "b", "Lsq1/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lsq1/h;", "Lke/l;", "()Lke/l;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sq1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class FeaturedBadgeData {

    /* renamed from: d */
    public static final int f278783d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AdTransparencyButton adTransparencyButton;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final FeaturedBadgeSheetData sheetData;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics clickAnalytics;

    public FeaturedBadgeData(@NotNull AdTransparencyButton adTransparencyButton, FeaturedBadgeSheetData featuredBadgeSheetData, ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(adTransparencyButton, "adTransparencyButton");
        this.adTransparencyButton = adTransparencyButton;
        this.sheetData = featuredBadgeSheetData;
        this.clickAnalytics = clientSideAnalytics;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AdTransparencyButton getAdTransparencyButton() {
        return this.adTransparencyButton;
    }

    /* renamed from: b, reason: from getter */
    public final ClientSideAnalytics getClickAnalytics() {
        return this.clickAnalytics;
    }

    /* renamed from: c, reason: from getter */
    public final FeaturedBadgeSheetData getSheetData() {
        return this.sheetData;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeaturedBadgeData)) {
            return false;
        }
        FeaturedBadgeData featuredBadgeData = (FeaturedBadgeData) other;
        return Intrinsics.m123810e(this.adTransparencyButton, featuredBadgeData.adTransparencyButton) && Intrinsics.m123810e(this.sheetData, featuredBadgeData.sheetData) && Intrinsics.m123810e(this.clickAnalytics, featuredBadgeData.clickAnalytics);
    }

    public int hashCode() {
        int iHashCode = this.adTransparencyButton.hashCode() * 31;
        FeaturedBadgeSheetData featuredBadgeSheetData = this.sheetData;
        int iHashCode2 = (iHashCode + (featuredBadgeSheetData == null ? 0 : featuredBadgeSheetData.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.clickAnalytics;
        return iHashCode2 + (clientSideAnalytics != null ? clientSideAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FeaturedBadgeData(adTransparencyButton=" + this.adTransparencyButton + ", sheetData=" + this.sheetData + ", clickAnalytics=" + this.clickAnalytics + ")";
    }
}
