package o21;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: AdditionalContext.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0001\u0015B)\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006\""}, m122960d2 = {"Lo21/a;", "", "", "Lo21/f;", "imageList", "Lo21/e;", "imageGallery", "Lo21/m;", "userInterface", "<init>", "([Lo21/f;Lo21/e;Lo21/m;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "[Lo21/f;", "getImageList", "()[Lo21/f;", "setImageList", "([Lo21/f;)V", "b", "Lo21/e;", "getImageGallery", "()Lo21/e;", "setImageGallery", "(Lo21/e;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: o21.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class AdditionalContext {

    /* renamed from: d */
    public static final int f225157d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("image_list")
    @NotNull
    public ImageListItem[] imageList;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("image_gallery")
    @NotNull
    public ImageGallery imageGallery;

    public AdditionalContext(@NotNull ImageListItem[] imageList, @NotNull ImageGallery imageGallery, C56849m c56849m) {
        Intrinsics.checkNotNullParameter(imageList, "imageList");
        Intrinsics.checkNotNullParameter(imageGallery, "imageGallery");
        this.imageList = imageList;
        this.imageGallery = imageGallery;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdditionalContext)) {
            return false;
        }
        AdditionalContext additionalContext = (AdditionalContext) other;
        return Intrinsics.m123810e(this.imageList, additionalContext.imageList) && Intrinsics.m123810e(this.imageGallery, additionalContext.imageGallery) && Intrinsics.m123810e(null, null);
    }

    public int hashCode() {
        return ((Arrays.hashCode(this.imageList) * 31) + this.imageGallery.hashCode()) * 31;
    }

    @NotNull
    public String toString() {
        return "AdditionalContext(imageList=" + Arrays.toString(this.imageList) + ", imageGallery=" + this.imageGallery + ", userInterface=" + ((Object) null) + ")";
    }

    public /* synthetic */ AdditionalContext(ImageListItem[] imageListItemArr, ImageGallery imageGallery, C56849m c56849m, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(imageListItemArr, imageGallery, (i14 & 4) != 0 ? null : c56849m);
    }
}
