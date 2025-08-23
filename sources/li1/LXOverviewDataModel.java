package li1;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsHeading;
import java.util.List;
import jh1.LXBadgeRating;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXOverviewDataModel.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b&\u0010,\u001a\u0004\b$\u0010-R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\"\u0010.\u001a\u0004\b\u001d\u0010/R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b(\u00102¨\u00063"}, m122960d2 = {"Lli1/f;", "", "Lge/g4;", "heading", "", "Lli1/j;", "subHeading", "Lli1/h;", AppsFlyerConstants.PRICE, "Lli1/a;", Navigation.NAV_CUSTOMER_RECOMMENDATION, "Lli1/g;", "location", "Lli1/c;", "contents", "Ljh1/d;", "lxReviewRating", "<init>", "(Lge/g4;Ljava/util/List;Lli1/h;Lli1/a;Lli1/g;Lli1/c;Ljh1/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lge/g4;", "b", "()Lge/g4;", "Ljava/util/List;", PhoneLaunchActivity.TAG, "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lli1/h;", "e", "()Lli1/h;", "d", "Lli1/a;", "getReview", "()Lli1/a;", "Lli1/g;", "()Lli1/g;", "Lli1/c;", "()Lli1/c;", "g", "Ljh1/d;", "()Ljh1/d;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: li1.f, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class LXOverviewDataModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EgdsHeading heading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List<LXOverviewSubHeading> subHeading;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final LXOverviewPriceModel price;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final LXActivityReview review;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final LXOverviewLocation location;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final LXOverviewContent contents;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final LXBadgeRating lxReviewRating;

    public LXOverviewDataModel(EgdsHeading egdsHeading, List<LXOverviewSubHeading> list, @NotNull LXOverviewPriceModel price, LXActivityReview lXActivityReview, @NotNull LXOverviewLocation location, LXOverviewContent lXOverviewContent, LXBadgeRating lXBadgeRating) {
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(location, "location");
        this.heading = egdsHeading;
        this.subHeading = list;
        this.price = price;
        this.review = lXActivityReview;
        this.location = location;
        this.contents = lXOverviewContent;
        this.lxReviewRating = lXBadgeRating;
    }

    /* renamed from: a, reason: from getter */
    public final LXOverviewContent getContents() {
        return this.contents;
    }

    /* renamed from: b, reason: from getter */
    public final EgdsHeading getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final LXOverviewLocation getLocation() {
        return this.location;
    }

    /* renamed from: d, reason: from getter */
    public final LXBadgeRating getLxReviewRating() {
        return this.lxReviewRating;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final LXOverviewPriceModel getPrice() {
        return this.price;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LXOverviewDataModel)) {
            return false;
        }
        LXOverviewDataModel lXOverviewDataModel = (LXOverviewDataModel) other;
        return Intrinsics.m123810e(this.heading, lXOverviewDataModel.heading) && Intrinsics.m123810e(this.subHeading, lXOverviewDataModel.subHeading) && Intrinsics.m123810e(this.price, lXOverviewDataModel.price) && Intrinsics.m123810e(this.review, lXOverviewDataModel.review) && Intrinsics.m123810e(this.location, lXOverviewDataModel.location) && Intrinsics.m123810e(this.contents, lXOverviewDataModel.contents) && Intrinsics.m123810e(this.lxReviewRating, lXOverviewDataModel.lxReviewRating);
    }

    /* renamed from: f */
    public final List<LXOverviewSubHeading> m138448f() {
        return this.subHeading;
    }

    public int hashCode() {
        EgdsHeading egdsHeading = this.heading;
        int iHashCode = (egdsHeading == null ? 0 : egdsHeading.hashCode()) * 31;
        List<LXOverviewSubHeading> list = this.subHeading;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.price.hashCode()) * 31;
        LXActivityReview lXActivityReview = this.review;
        int iHashCode3 = (((iHashCode2 + (lXActivityReview == null ? 0 : lXActivityReview.hashCode())) * 31) + this.location.hashCode()) * 31;
        LXOverviewContent lXOverviewContent = this.contents;
        int iHashCode4 = (iHashCode3 + (lXOverviewContent == null ? 0 : lXOverviewContent.hashCode())) * 31;
        LXBadgeRating lXBadgeRating = this.lxReviewRating;
        return iHashCode4 + (lXBadgeRating != null ? lXBadgeRating.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LXOverviewDataModel(heading=" + this.heading + ", subHeading=" + this.subHeading + ", price=" + this.price + ", review=" + this.review + ", location=" + this.location + ", contents=" + this.contents + ", lxReviewRating=" + this.lxReviewRating + ")";
    }
}
