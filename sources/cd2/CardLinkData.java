package cd2;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingPropertyListingCardLinkData.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001b\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u000eR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0016\u0010#¨\u0006$"}, m122960d2 = {"Lcd2/d;", "", "Lcd2/o1;", "resource", "", "target", Constants.HOTEL_FILTER_ACCESSIBILITY, "", "urls", "Lke/m4;", "intersectionAnalytics", "<init>", "(Lcd2/o1;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lke/m4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcd2/o1;", "b", "()Lcd2/o1;", "Ljava/lang/String;", "getTarget", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getAccessibility", "d", "Ljava/util/List;", "()Ljava/util/List;", "e", "Lke/m4;", "()Lke/m4;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cd2.d, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class CardLinkData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Resource resource;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String target;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<String> urls;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final UisPrimeClientSideAnalytics intersectionAnalytics;

    public CardLinkData(@NotNull Resource resource, @NotNull String target, String str, List<String> list, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(target, "target");
        this.resource = resource;
        this.target = target;
        this.accessibility = str;
        this.urls = list;
        this.intersectionAnalytics = uisPrimeClientSideAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final UisPrimeClientSideAnalytics getIntersectionAnalytics() {
        return this.intersectionAnalytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Resource getResource() {
        return this.resource;
    }

    /* renamed from: c */
    public final List<String> m32364c() {
        return this.urls;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardLinkData)) {
            return false;
        }
        CardLinkData cardLinkData = (CardLinkData) other;
        return Intrinsics.m123810e(this.resource, cardLinkData.resource) && Intrinsics.m123810e(this.target, cardLinkData.target) && Intrinsics.m123810e(this.accessibility, cardLinkData.accessibility) && Intrinsics.m123810e(this.urls, cardLinkData.urls) && Intrinsics.m123810e(this.intersectionAnalytics, cardLinkData.intersectionAnalytics);
    }

    public int hashCode() {
        int iHashCode = ((this.resource.hashCode() * 31) + this.target.hashCode()) * 31;
        String str = this.accessibility;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.urls;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics = this.intersectionAnalytics;
        return iHashCode3 + (uisPrimeClientSideAnalytics != null ? uisPrimeClientSideAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CardLinkData(resource=" + this.resource + ", target=" + this.target + ", accessibility=" + this.accessibility + ", urls=" + this.urls + ", intersectionAnalytics=" + this.intersectionAnalytics + ")";
    }
}
