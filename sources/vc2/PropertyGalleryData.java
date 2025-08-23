package vc2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nq1.CarouselImageTrackingData;
import nq1.ImageCarouselData;
import org.jetbrains.annotations.NotNull;
import sy.C70663lj;

/* compiled from: PropertyGalleryData.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0019R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b)\u0010(\u001a\u0004\b'\u0010*R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b+\u0010$\u001a\u0004\b,\u0010&R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b+\u0010/R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b-\u0010\u0019R\u001f\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b0\u0010$\u001a\u0004\b#\u0010&R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b1\u00103R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b4\u00102\u001a\u0004\b0\u00103R\u0017\u0010\u0013\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b \u0010\u001b¨\u00067"}, m122960d2 = {"Lvc2/c;", "", "", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "", "Lnq1/b;", "propertyImageList", "Lvc2/a;", "dialogTriggerData", "dialogToolbarData", "groupedImages", "Lke/l;", "navAnalytics", "propertyId", "Lnq1/a;", "carouselImageTrackingDataList", "", "roomTypeCode", "ratePlanCode", "cardIndex", "Lsy/lj;", "reserveButtonData", "<init>", "(Ljava/lang/String;Ljava/util/List;Lvc2/a;Lvc2/a;Ljava/util/List;Lke/l;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;ILsy/lj;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getAccessibilityLabel", "b", "Ljava/util/List;", "g", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lvc2/a;", "d", "()Lvc2/a;", "e", "getGroupedImages", PhoneLaunchActivity.TAG, "Lke/l;", "()Lke/l;", "h", "i", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "j", "k", "I", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vc2.c, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PropertyGalleryData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String accessibilityLabel;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List<ImageCarouselData> propertyImageList;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final GalleryTriggerData dialogTriggerData;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final GalleryTriggerData dialogToolbarData;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<Object> groupedImages;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics navAnalytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String propertyId;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<CarouselImageTrackingData> carouselImageTrackingDataList;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Integer roomTypeCode;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final Integer ratePlanCode;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final int cardIndex;

    public PropertyGalleryData(String str, List<ImageCarouselData> list, GalleryTriggerData galleryTriggerData, GalleryTriggerData galleryTriggerData2, List<Object> list2, ClientSideAnalytics clientSideAnalytics, @NotNull String propertyId, List<CarouselImageTrackingData> list3, Integer num, Integer num2, int i14, C70663lj c70663lj) {
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        this.accessibilityLabel = str;
        this.propertyImageList = list;
        this.dialogTriggerData = galleryTriggerData;
        this.dialogToolbarData = galleryTriggerData2;
        this.groupedImages = list2;
        this.navAnalytics = clientSideAnalytics;
        this.propertyId = propertyId;
        this.carouselImageTrackingDataList = list3;
        this.roomTypeCode = num;
        this.ratePlanCode = num2;
        this.cardIndex = i14;
    }

    /* renamed from: a, reason: from getter */
    public final int getCardIndex() {
        return this.cardIndex;
    }

    /* renamed from: b */
    public final List<CarouselImageTrackingData> m243520b() {
        return this.carouselImageTrackingDataList;
    }

    /* renamed from: c, reason: from getter */
    public final GalleryTriggerData getDialogToolbarData() {
        return this.dialogToolbarData;
    }

    /* renamed from: d, reason: from getter */
    public final GalleryTriggerData getDialogTriggerData() {
        return this.dialogTriggerData;
    }

    /* renamed from: e, reason: from getter */
    public final ClientSideAnalytics getNavAnalytics() {
        return this.navAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyGalleryData)) {
            return false;
        }
        PropertyGalleryData propertyGalleryData = (PropertyGalleryData) other;
        return Intrinsics.m123810e(this.accessibilityLabel, propertyGalleryData.accessibilityLabel) && Intrinsics.m123810e(this.propertyImageList, propertyGalleryData.propertyImageList) && Intrinsics.m123810e(this.dialogTriggerData, propertyGalleryData.dialogTriggerData) && Intrinsics.m123810e(this.dialogToolbarData, propertyGalleryData.dialogToolbarData) && Intrinsics.m123810e(this.groupedImages, propertyGalleryData.groupedImages) && Intrinsics.m123810e(this.navAnalytics, propertyGalleryData.navAnalytics) && Intrinsics.m123810e(this.propertyId, propertyGalleryData.propertyId) && Intrinsics.m123810e(this.carouselImageTrackingDataList, propertyGalleryData.carouselImageTrackingDataList) && Intrinsics.m123810e(this.roomTypeCode, propertyGalleryData.roomTypeCode) && Intrinsics.m123810e(this.ratePlanCode, propertyGalleryData.ratePlanCode) && this.cardIndex == propertyGalleryData.cardIndex && Intrinsics.m123810e(null, null);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getPropertyId() {
        return this.propertyId;
    }

    /* renamed from: g */
    public final List<ImageCarouselData> m243525g() {
        return this.propertyImageList;
    }

    /* renamed from: h, reason: from getter */
    public final Integer getRatePlanCode() {
        return this.ratePlanCode;
    }

    public int hashCode() {
        String str = this.accessibilityLabel;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<ImageCarouselData> list = this.propertyImageList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        GalleryTriggerData galleryTriggerData = this.dialogTriggerData;
        int iHashCode3 = (iHashCode2 + (galleryTriggerData == null ? 0 : galleryTriggerData.hashCode())) * 31;
        GalleryTriggerData galleryTriggerData2 = this.dialogToolbarData;
        int iHashCode4 = (iHashCode3 + (galleryTriggerData2 == null ? 0 : galleryTriggerData2.hashCode())) * 31;
        List<Object> list2 = this.groupedImages;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.navAnalytics;
        int iHashCode6 = (((iHashCode5 + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31) + this.propertyId.hashCode()) * 31;
        List<CarouselImageTrackingData> list3 = this.carouselImageTrackingDataList;
        int iHashCode7 = (iHashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Integer num = this.roomTypeCode;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.ratePlanCode;
        return (((iHashCode8 + (num2 != null ? num2.hashCode() : 0)) * 31) + Integer.hashCode(this.cardIndex)) * 31;
    }

    /* renamed from: i, reason: from getter */
    public final Integer getRoomTypeCode() {
        return this.roomTypeCode;
    }

    @NotNull
    public String toString() {
        return "PropertyGalleryData(accessibilityLabel=" + this.accessibilityLabel + ", propertyImageList=" + this.propertyImageList + ", dialogTriggerData=" + this.dialogTriggerData + ", dialogToolbarData=" + this.dialogToolbarData + ", groupedImages=" + this.groupedImages + ", navAnalytics=" + this.navAnalytics + ", propertyId=" + this.propertyId + ", carouselImageTrackingDataList=" + this.carouselImageTrackingDataList + ", roomTypeCode=" + this.roomTypeCode + ", ratePlanCode=" + this.ratePlanCode + ", cardIndex=" + this.cardIndex + ", reserveButtonData=" + ((Object) null) + ")";
    }

    public /* synthetic */ PropertyGalleryData(String str, List list, GalleryTriggerData galleryTriggerData, GalleryTriggerData galleryTriggerData2, List list2, ClientSideAnalytics clientSideAnalytics, String str2, List list3, Integer num, Integer num2, int i14, C70663lj c70663lj, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, galleryTriggerData, galleryTriggerData2, (i15 & 16) != 0 ? null : list2, (i15 & 32) != 0 ? null : clientSideAnalytics, (i15 & 64) != 0 ? "" : str2, (i15 & 128) != 0 ? null : list3, (i15 & 256) != 0 ? null : num, (i15 & 512) != 0 ? null : num2, (i15 & 1024) != 0 ? -1 : i14, (i15 & 2048) != 0 ? null : c70663lj);
    }
}
