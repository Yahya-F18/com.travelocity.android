package ez1;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationRecommendationAnalytics;

/* compiled from: WishListEntryPointData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0015\u0010\n¨\u0006\u0019"}, m122960d2 = {"Lez1/f;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Ldn/k2;", "analytics", "resource", "<init>", "(Ljava/lang/String;Ldn/k2;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getAccessibility", "b", "Ldn/k2;", "()Ldn/k2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ez1.f, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class PersonalWishlistAction {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final DestinationRecommendationAnalytics analytics;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String resource;

    public PersonalWishlistAction(String str, DestinationRecommendationAnalytics c22597k2, String str2) {
        this.accessibility = str;
        this.analytics = c22597k2;
        this.resource = str2;
    }

    /* renamed from: a, reason: from getter */
    public final DestinationRecommendationAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: b, reason: from getter */
    public final String getResource() {
        return this.resource;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersonalWishlistAction)) {
            return false;
        }
        PersonalWishlistAction personalWishlistAction = (PersonalWishlistAction) other;
        return Intrinsics.m123810e(this.accessibility, personalWishlistAction.accessibility) && Intrinsics.m123810e(this.analytics, personalWishlistAction.analytics) && Intrinsics.m123810e(this.resource, personalWishlistAction.resource);
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        DestinationRecommendationAnalytics c22597k2 = this.analytics;
        int iHashCode2 = (iHashCode + (c22597k2 == null ? 0 : c22597k2.hashCode())) * 31;
        String str2 = this.resource;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PersonalWishlistAction(accessibility=" + this.accessibility + ", analytics=" + this.analytics + ", resource=" + this.resource + ")";
    }
}
