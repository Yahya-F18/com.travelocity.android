package j21;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: ImageGallery.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u0011B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\f\"\u0004\b\u0019\u0010\u001aR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001c\u0010\n\"\u0004\b\u001d\u0010\u0015¨\u0006\u001f"}, m122960d2 = {"Lj21/e;", "", "", "galleryName", "", "galleryMaxPosition", "galleryType", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getGalleryName", "setGalleryName", "(Ljava/lang/String;)V", "b", "I", "getGalleryMaxPosition", "setGalleryMaxPosition", "(I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getGalleryType", "setGalleryType", "d", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j21.e, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class ImageGallery {

    /* renamed from: e */
    public static final int f137939e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("gallery_name")
    @NotNull
    public String galleryName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("gallery_max_position")
    public int galleryMaxPosition;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("gallery_type")
    public String galleryType;

    public ImageGallery(@NotNull String galleryName, int i14, String str) {
        Intrinsics.checkNotNullParameter(galleryName, "galleryName");
        this.galleryName = galleryName;
        this.galleryMaxPosition = i14;
        this.galleryType = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageGallery)) {
            return false;
        }
        ImageGallery imageGallery = (ImageGallery) other;
        return Intrinsics.m123810e(this.galleryName, imageGallery.galleryName) && this.galleryMaxPosition == imageGallery.galleryMaxPosition && Intrinsics.m123810e(this.galleryType, imageGallery.galleryType);
    }

    public int hashCode() {
        int iHashCode = ((this.galleryName.hashCode() * 31) + Integer.hashCode(this.galleryMaxPosition)) * 31;
        String str = this.galleryType;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "ImageGallery(galleryName=" + this.galleryName + ", galleryMaxPosition=" + this.galleryMaxPosition + ", galleryType=" + this.galleryType + ")";
    }
}
