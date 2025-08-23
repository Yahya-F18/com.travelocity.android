package i81;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: ImageGallery.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u0011B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\u0015R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0012\u001a\u0004\b\u001d\u0010\n\"\u0004\b\u001e\u0010\u0015¨\u0006 "}, m122960d2 = {"Li81/g;", "", "", "galleryName", "", "galleryMaxPosition", "galleryType", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getGalleryName", "setGalleryName", "(Ljava/lang/String;)V", "b", "Ljava/lang/Integer;", "getGalleryMaxPosition", "()Ljava/lang/Integer;", "setGalleryMaxPosition", "(Ljava/lang/Integer;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getGalleryType", "setGalleryType", "d", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i81.g, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class ImageGallery {

    /* renamed from: e */
    public static final int f128108e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("gallery_name")
    public String galleryName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("gallery_max_position")
    public Integer galleryMaxPosition;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("gallery_type")
    public String galleryType;

    public ImageGallery() {
        this(null, null, null, 7, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageGallery)) {
            return false;
        }
        ImageGallery imageGallery = (ImageGallery) other;
        return Intrinsics.m123810e(this.galleryName, imageGallery.galleryName) && Intrinsics.m123810e(this.galleryMaxPosition, imageGallery.galleryMaxPosition) && Intrinsics.m123810e(this.galleryType, imageGallery.galleryType);
    }

    public int hashCode() {
        String str = this.galleryName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.galleryMaxPosition;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.galleryType;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ImageGallery(galleryName=" + this.galleryName + ", galleryMaxPosition=" + this.galleryMaxPosition + ", galleryType=" + this.galleryType + ")";
    }

    public ImageGallery(String str, Integer num, String str2) {
        this.galleryName = str;
        this.galleryMaxPosition = num;
        this.galleryType = str2;
    }

    public /* synthetic */ ImageGallery(String str, Integer num, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : num, (i14 & 4) != 0 ? null : str2);
    }
}
