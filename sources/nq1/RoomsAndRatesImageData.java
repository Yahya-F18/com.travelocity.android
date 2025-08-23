package nq1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vc2.PropertyGalleryAnalyticsData;

/* compiled from: ImageCarouselData.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001B}\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0015R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u001f\u0010\u0015R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b#\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b\u001c\u0010\u0017R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b-\u0010!\u001a\u0004\b-\u0010\"R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b.\u0010!\u001a\u0004\b+\u0010\"R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u001d\u001a\u0004\b.\u0010\u0015R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u001f\u0010/\u001a\u0004\b'\u00100¨\u00061"}, m122960d2 = {"Lnq1/j0;", "", "", "imageId", "trackingId", "", "imageIndex", "imageListSize", "Lke/n;", "impressionAnalytics", "Lke/l;", "thumbnailClickAnalytics", "cardIndex", "roomTypeCode", "ratePlanCode", "swipeDirection", "Lvc2/b$a;", "interaction", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lke/n;Lke/l;ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lvc2/b$a;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "k", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "d", "e", "Lke/n;", "()Lke/n;", PhoneLaunchActivity.TAG, "Lke/l;", "j", "()Lke/l;", "g", "I", "h", "i", "Lvc2/b$a;", "()Lvc2/b$a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nq1.j0, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class RoomsAndRatesImageData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String imageId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String trackingId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Integer imageIndex;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Integer imageListSize;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ClientSideImpressionEventAnalytics impressionAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics thumbnailClickAnalytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final int cardIndex;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Integer roomTypeCode;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Integer ratePlanCode;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String swipeDirection;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final PropertyGalleryAnalyticsData.a interaction;

    public RoomsAndRatesImageData(String str, String str2, Integer num, Integer num2, ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics, ClientSideAnalytics clientSideAnalytics, int i14, Integer num3, Integer num4, @NotNull String swipeDirection, @NotNull PropertyGalleryAnalyticsData.a interaction) {
        Intrinsics.checkNotNullParameter(swipeDirection, "swipeDirection");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        this.imageId = str;
        this.trackingId = str2;
        this.imageIndex = num;
        this.imageListSize = num2;
        this.impressionAnalytics = clientSideImpressionEventAnalytics;
        this.thumbnailClickAnalytics = clientSideAnalytics;
        this.cardIndex = i14;
        this.roomTypeCode = num3;
        this.ratePlanCode = num4;
        this.swipeDirection = swipeDirection;
        this.interaction = interaction;
    }

    /* renamed from: a, reason: from getter */
    public final int getCardIndex() {
        return this.cardIndex;
    }

    /* renamed from: b, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    /* renamed from: c, reason: from getter */
    public final Integer getImageIndex() {
        return this.imageIndex;
    }

    /* renamed from: d, reason: from getter */
    public final Integer getImageListSize() {
        return this.imageListSize;
    }

    /* renamed from: e, reason: from getter */
    public final ClientSideImpressionEventAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoomsAndRatesImageData)) {
            return false;
        }
        RoomsAndRatesImageData roomsAndRatesImageData = (RoomsAndRatesImageData) other;
        return Intrinsics.m123810e(this.imageId, roomsAndRatesImageData.imageId) && Intrinsics.m123810e(this.trackingId, roomsAndRatesImageData.trackingId) && Intrinsics.m123810e(this.imageIndex, roomsAndRatesImageData.imageIndex) && Intrinsics.m123810e(this.imageListSize, roomsAndRatesImageData.imageListSize) && Intrinsics.m123810e(this.impressionAnalytics, roomsAndRatesImageData.impressionAnalytics) && Intrinsics.m123810e(this.thumbnailClickAnalytics, roomsAndRatesImageData.thumbnailClickAnalytics) && this.cardIndex == roomsAndRatesImageData.cardIndex && Intrinsics.m123810e(this.roomTypeCode, roomsAndRatesImageData.roomTypeCode) && Intrinsics.m123810e(this.ratePlanCode, roomsAndRatesImageData.ratePlanCode) && Intrinsics.m123810e(this.swipeDirection, roomsAndRatesImageData.swipeDirection) && this.interaction == roomsAndRatesImageData.interaction;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final PropertyGalleryAnalyticsData.a getInteraction() {
        return this.interaction;
    }

    /* renamed from: g, reason: from getter */
    public final Integer getRatePlanCode() {
        return this.ratePlanCode;
    }

    /* renamed from: h, reason: from getter */
    public final Integer getRoomTypeCode() {
        return this.roomTypeCode;
    }

    public int hashCode() {
        String str = this.imageId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.trackingId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.imageIndex;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.imageListSize;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics = this.impressionAnalytics;
        int iHashCode5 = (iHashCode4 + (clientSideImpressionEventAnalytics == null ? 0 : clientSideImpressionEventAnalytics.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.thumbnailClickAnalytics;
        int iHashCode6 = (((iHashCode5 + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31) + Integer.hashCode(this.cardIndex)) * 31;
        Integer num3 = this.roomTypeCode;
        int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.ratePlanCode;
        return ((((iHashCode7 + (num4 != null ? num4.hashCode() : 0)) * 31) + this.swipeDirection.hashCode()) * 31) + this.interaction.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getSwipeDirection() {
        return this.swipeDirection;
    }

    /* renamed from: j, reason: from getter */
    public final ClientSideAnalytics getThumbnailClickAnalytics() {
        return this.thumbnailClickAnalytics;
    }

    /* renamed from: k, reason: from getter */
    public final String getTrackingId() {
        return this.trackingId;
    }

    @NotNull
    public String toString() {
        return "RoomsAndRatesImageData(imageId=" + this.imageId + ", trackingId=" + this.trackingId + ", imageIndex=" + this.imageIndex + ", imageListSize=" + this.imageListSize + ", impressionAnalytics=" + this.impressionAnalytics + ", thumbnailClickAnalytics=" + this.thumbnailClickAnalytics + ", cardIndex=" + this.cardIndex + ", roomTypeCode=" + this.roomTypeCode + ", ratePlanCode=" + this.ratePlanCode + ", swipeDirection=" + this.swipeDirection + ", interaction=" + this.interaction + ")";
    }
}
