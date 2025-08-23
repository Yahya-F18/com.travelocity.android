package ez1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationRecommendationAnalytics;

/* compiled from: WishListEntryPointData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0015\u0010\n¨\u0006\u0019"}, m122960d2 = {"Lez1/d;", "", "Ldn/k2;", "bottomMenuAnalytics", "", "bottomMenuIcon", "bottomMenuText", "<init>", "(Ldn/k2;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ldn/k2;", "()Ldn/k2;", "b", "Ljava/lang/String;", "getBottomMenuIcon", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ez1.d, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class MenuItemContent {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final DestinationRecommendationAnalytics bottomMenuAnalytics;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String bottomMenuIcon;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String bottomMenuText;

    public MenuItemContent(DestinationRecommendationAnalytics destinationRecommendationAnalytics, String str, String str2) {
        this.bottomMenuAnalytics = destinationRecommendationAnalytics;
        this.bottomMenuIcon = str;
        this.bottomMenuText = str2;
    }

    /* renamed from: a, reason: from getter */
    public final DestinationRecommendationAnalytics getBottomMenuAnalytics() {
        return this.bottomMenuAnalytics;
    }

    /* renamed from: b, reason: from getter */
    public final String getBottomMenuText() {
        return this.bottomMenuText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MenuItemContent)) {
            return false;
        }
        MenuItemContent menuItemContent = (MenuItemContent) other;
        return Intrinsics.m123810e(this.bottomMenuAnalytics, menuItemContent.bottomMenuAnalytics) && Intrinsics.m123810e(this.bottomMenuIcon, menuItemContent.bottomMenuIcon) && Intrinsics.m123810e(this.bottomMenuText, menuItemContent.bottomMenuText);
    }

    public int hashCode() {
        DestinationRecommendationAnalytics destinationRecommendationAnalytics = this.bottomMenuAnalytics;
        int iHashCode = (destinationRecommendationAnalytics == null ? 0 : destinationRecommendationAnalytics.hashCode()) * 31;
        String str = this.bottomMenuIcon;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bottomMenuText;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MenuItemContent(bottomMenuAnalytics=" + this.bottomMenuAnalytics + ", bottomMenuIcon=" + this.bottomMenuIcon + ", bottomMenuText=" + this.bottomMenuText + ")";
    }
}
