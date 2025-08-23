package jh1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.ActivityDateRangeInput;
import md0.ActivityDestinationInput;
import md0.ActivityOfferNaturalKeyInput;
import md0.ActivitySearchFiltersInput;
import md0.ActivityXsellTravelerInfoInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXCarouselDataHelper.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001Bw\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010(\u001a\u0004\b \u0010)R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b&\u0010*\u001a\u0004\b+\u0010,R\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b+\u0010*\u001a\u0004\b-\u0010,R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b-\u0010\u001f\u001a\u0004\b.\u0010\u0016R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b$\u00100R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b1\u00103¨\u00064"}, m122960d2 = {"Ljh1/f;", "", "", "activityId", "Lmd0/d1;", "dateRange", "Lmd0/e1;", "destination", "Lmd0/m4;", "activitySearchFiltersInput", "", "pinnedActivityIds", "Lmd0/d3;", "selectedOffers", "shoppingPath", "Ljh1/j;", CarouselElement.JSON_PROPERTY_CAROUSEL_TYPE, "Lmd0/m5;", "travelers", "<init>", "(Ljava/lang/String;Lmd0/d1;Lmd0/e1;Lmd0/m4;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljh1/j;Lmd0/m5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/d1;", "d", "()Lmd0/d1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/e1;", "e", "()Lmd0/e1;", "Lmd0/m4;", "()Lmd0/m4;", "Ljava/util/List;", PhoneLaunchActivity.TAG, "()Ljava/util/List;", "g", "h", "Ljh1/j;", "()Ljh1/j;", "i", "Lmd0/m5;", "()Lmd0/m5;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jh1.f, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class LXCarouselDataHelper {

    /* renamed from: j */
    public static final int f140733j = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String activityId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ActivityDateRangeInput dateRange;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ActivityDestinationInput destination;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ActivitySearchFiltersInput activitySearchFiltersInput;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<String> pinnedActivityIds;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<ActivityOfferNaturalKeyInput> selectedOffers;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String shoppingPath;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC36643j carouselType;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final ActivityXsellTravelerInfoInput travelers;

    public LXCarouselDataHelper(String str, ActivityDateRangeInput activityDateRangeInput, ActivityDestinationInput activityDestinationInput, ActivitySearchFiltersInput activitySearchFiltersInput, List<String> list, List<ActivityOfferNaturalKeyInput> list2, String str2, @NotNull EnumC36643j carouselType, ActivityXsellTravelerInfoInput activityXsellTravelerInfoInput) {
        Intrinsics.checkNotNullParameter(carouselType, "carouselType");
        this.activityId = str;
        this.dateRange = activityDateRangeInput;
        this.destination = activityDestinationInput;
        this.activitySearchFiltersInput = activitySearchFiltersInput;
        this.pinnedActivityIds = list;
        this.selectedOffers = list2;
        this.shoppingPath = str2;
        this.carouselType = carouselType;
        this.travelers = activityXsellTravelerInfoInput;
    }

    /* renamed from: a, reason: from getter */
    public final String getActivityId() {
        return this.activityId;
    }

    /* renamed from: b, reason: from getter */
    public final ActivitySearchFiltersInput getActivitySearchFiltersInput() {
        return this.activitySearchFiltersInput;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC36643j getCarouselType() {
        return this.carouselType;
    }

    /* renamed from: d, reason: from getter */
    public final ActivityDateRangeInput getDateRange() {
        return this.dateRange;
    }

    /* renamed from: e, reason: from getter */
    public final ActivityDestinationInput getDestination() {
        return this.destination;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LXCarouselDataHelper)) {
            return false;
        }
        LXCarouselDataHelper lXCarouselDataHelper = (LXCarouselDataHelper) other;
        return Intrinsics.m123810e(this.activityId, lXCarouselDataHelper.activityId) && Intrinsics.m123810e(this.dateRange, lXCarouselDataHelper.dateRange) && Intrinsics.m123810e(this.destination, lXCarouselDataHelper.destination) && Intrinsics.m123810e(this.activitySearchFiltersInput, lXCarouselDataHelper.activitySearchFiltersInput) && Intrinsics.m123810e(this.pinnedActivityIds, lXCarouselDataHelper.pinnedActivityIds) && Intrinsics.m123810e(this.selectedOffers, lXCarouselDataHelper.selectedOffers) && Intrinsics.m123810e(this.shoppingPath, lXCarouselDataHelper.shoppingPath) && this.carouselType == lXCarouselDataHelper.carouselType && Intrinsics.m123810e(this.travelers, lXCarouselDataHelper.travelers);
    }

    /* renamed from: f */
    public final List<String> m109516f() {
        return this.pinnedActivityIds;
    }

    /* renamed from: g */
    public final List<ActivityOfferNaturalKeyInput> m109517g() {
        return this.selectedOffers;
    }

    /* renamed from: h, reason: from getter */
    public final String getShoppingPath() {
        return this.shoppingPath;
    }

    public int hashCode() {
        String str = this.activityId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ActivityDateRangeInput activityDateRangeInput = this.dateRange;
        int iHashCode2 = (iHashCode + (activityDateRangeInput == null ? 0 : activityDateRangeInput.hashCode())) * 31;
        ActivityDestinationInput activityDestinationInput = this.destination;
        int iHashCode3 = (iHashCode2 + (activityDestinationInput == null ? 0 : activityDestinationInput.hashCode())) * 31;
        ActivitySearchFiltersInput activitySearchFiltersInput = this.activitySearchFiltersInput;
        int iHashCode4 = (iHashCode3 + (activitySearchFiltersInput == null ? 0 : activitySearchFiltersInput.hashCode())) * 31;
        List<String> list = this.pinnedActivityIds;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<ActivityOfferNaturalKeyInput> list2 = this.selectedOffers;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str2 = this.shoppingPath;
        int iHashCode7 = (((iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.carouselType.hashCode()) * 31;
        ActivityXsellTravelerInfoInput activityXsellTravelerInfoInput = this.travelers;
        return iHashCode7 + (activityXsellTravelerInfoInput != null ? activityXsellTravelerInfoInput.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final ActivityXsellTravelerInfoInput getTravelers() {
        return this.travelers;
    }

    @NotNull
    public String toString() {
        return "LXCarouselDataHelper(activityId=" + this.activityId + ", dateRange=" + this.dateRange + ", destination=" + this.destination + ", activitySearchFiltersInput=" + this.activitySearchFiltersInput + ", pinnedActivityIds=" + this.pinnedActivityIds + ", selectedOffers=" + this.selectedOffers + ", shoppingPath=" + this.shoppingPath + ", carouselType=" + this.carouselType + ", travelers=" + this.travelers + ")";
    }

    public /* synthetic */ LXCarouselDataHelper(String str, ActivityDateRangeInput activityDateRangeInput, ActivityDestinationInput activityDestinationInput, ActivitySearchFiltersInput activitySearchFiltersInput, List list, List list2, String str2, EnumC36643j enumC36643j, ActivityXsellTravelerInfoInput activityXsellTravelerInfoInput, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, activityDateRangeInput, activityDestinationInput, (i14 & 8) != 0 ? null : activitySearchFiltersInput, (i14 & 16) != 0 ? null : list, (i14 & 32) != 0 ? null : list2, (i14 & 64) != 0 ? null : str2, enumC36643j, (i14 & 256) != 0 ? null : activityXsellTravelerInfoInput);
    }
}
