package qd2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ed2.LodgingBadgeData;
import kb2.TripsSaveItemVM;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ns2.TravelAdsVideoContainer;
import org.jetbrains.annotations.NotNull;
import ve2.SaveItemData;
import z20.AdTransparencyTrigger;

/* compiled from: LodgingGalleryData.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001a\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b%\u0010'\u001a\u0004\b\u001e\u0010(R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+¨\u0006,"}, m122960d2 = {"Lqd2/a0;", "", "Lqd2/a;", "gallery", "Led2/a;", "badge", "Lve2/c;", "saveItemData", "Lkb2/s1;", "saveTripItem", "Lz20/d;", "button", "Lns2/c;", "travelAdsVideoContainer", "<init>", "(Lqd2/a;Led2/a;Lve2/c;Lkb2/s1;Lz20/d;Lns2/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lqd2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lqd2/a;", "b", "Led2/a;", "()Led2/a;", "Lve2/c;", "d", "()Lve2/c;", "Lkb2/s1;", "e", "()Lkb2/s1;", "Lz20/d;", "()Lz20/d;", PhoneLaunchActivity.TAG, "Lns2/c;", "()Lns2/c;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qd2.a0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class MediaSectionData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final GalleryData gallery;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final LodgingBadgeData badge;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final SaveItemData saveItemData;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final TripsSaveItemVM saveTripItem;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final AdTransparencyTrigger button;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final TravelAdsVideoContainer travelAdsVideoContainer;

    public MediaSectionData(@NotNull GalleryData gallery, LodgingBadgeData lodgingBadgeData, SaveItemData c77723c, TripsSaveItemVM tripsSaveItemVM, AdTransparencyTrigger adTransparencyTrigger, TravelAdsVideoContainer travelAdsVideoContainer) {
        Intrinsics.checkNotNullParameter(gallery, "gallery");
        this.gallery = gallery;
        this.badge = lodgingBadgeData;
        this.saveItemData = c77723c;
        this.saveTripItem = tripsSaveItemVM;
        this.button = adTransparencyTrigger;
        this.travelAdsVideoContainer = travelAdsVideoContainer;
    }

    /* renamed from: a, reason: from getter */
    public final LodgingBadgeData getBadge() {
        return this.badge;
    }

    /* renamed from: b, reason: from getter */
    public final AdTransparencyTrigger getButton() {
        return this.button;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final GalleryData getGallery() {
        return this.gallery;
    }

    /* renamed from: d, reason: from getter */
    public final SaveItemData getSaveItemData() {
        return this.saveItemData;
    }

    /* renamed from: e, reason: from getter */
    public final TripsSaveItemVM getSaveTripItem() {
        return this.saveTripItem;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaSectionData)) {
            return false;
        }
        MediaSectionData mediaSectionData = (MediaSectionData) other;
        return Intrinsics.m123810e(this.gallery, mediaSectionData.gallery) && Intrinsics.m123810e(this.badge, mediaSectionData.badge) && Intrinsics.m123810e(this.saveItemData, mediaSectionData.saveItemData) && Intrinsics.m123810e(this.saveTripItem, mediaSectionData.saveTripItem) && Intrinsics.m123810e(this.button, mediaSectionData.button) && Intrinsics.m123810e(this.travelAdsVideoContainer, mediaSectionData.travelAdsVideoContainer);
    }

    /* renamed from: f, reason: from getter */
    public final TravelAdsVideoContainer getTravelAdsVideoContainer() {
        return this.travelAdsVideoContainer;
    }

    public int hashCode() {
        int iHashCode = this.gallery.hashCode() * 31;
        LodgingBadgeData lodgingBadgeData = this.badge;
        int iHashCode2 = (iHashCode + (lodgingBadgeData == null ? 0 : lodgingBadgeData.hashCode())) * 31;
        SaveItemData c77723c = this.saveItemData;
        int iHashCode3 = (iHashCode2 + (c77723c == null ? 0 : c77723c.hashCode())) * 31;
        TripsSaveItemVM tripsSaveItemVM = this.saveTripItem;
        int iHashCode4 = (iHashCode3 + (tripsSaveItemVM == null ? 0 : tripsSaveItemVM.hashCode())) * 31;
        AdTransparencyTrigger adTransparencyTrigger = this.button;
        int iHashCode5 = (iHashCode4 + (adTransparencyTrigger == null ? 0 : adTransparencyTrigger.hashCode())) * 31;
        TravelAdsVideoContainer travelAdsVideoContainer = this.travelAdsVideoContainer;
        return iHashCode5 + (travelAdsVideoContainer != null ? travelAdsVideoContainer.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MediaSectionData(gallery=" + this.gallery + ", badge=" + this.badge + ", saveItemData=" + this.saveItemData + ", saveTripItem=" + this.saveTripItem + ", button=" + this.button + ", travelAdsVideoContainer=" + this.travelAdsVideoContainer + ")";
    }
}
