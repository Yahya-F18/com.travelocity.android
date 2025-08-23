package kotlin;

import android.graphics.Bitmap;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelerProfileAvatarFormData.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0014\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lpw1/v1;", "", "Landroidx/compose/ui/layout/w;", "layoutCoordinates", "", "scale", "Landroid/graphics/Bitmap;", "bitmap", "<init>", "(Landroidx/compose/ui/layout/w;FLandroid/graphics/Bitmap;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/layout/w;", "b", "()Landroidx/compose/ui/layout/w;", "F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()F", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pw1.v1, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class CroppedImageData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC3348w layoutCoordinates;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float scale;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Bitmap bitmap;

    public CroppedImageData(@NotNull InterfaceC3348w layoutCoordinates, float f14, @NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.layoutCoordinates = layoutCoordinates;
        this.scale = f14;
        this.bitmap = bitmap;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final InterfaceC3348w getLayoutCoordinates() {
        return this.layoutCoordinates;
    }

    /* renamed from: c, reason: from getter */
    public final float getScale() {
        return this.scale;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CroppedImageData)) {
            return false;
        }
        CroppedImageData croppedImageData = (CroppedImageData) other;
        return Intrinsics.m123810e(this.layoutCoordinates, croppedImageData.layoutCoordinates) && Float.compare(this.scale, croppedImageData.scale) == 0 && Intrinsics.m123810e(this.bitmap, croppedImageData.bitmap);
    }

    public int hashCode() {
        return (((this.layoutCoordinates.hashCode() * 31) + Float.hashCode(this.scale)) * 31) + this.bitmap.hashCode();
    }

    @NotNull
    public String toString() {
        return "CroppedImageData(layoutCoordinates=" + this.layoutCoordinates + ", scale=" + this.scale + ", bitmap=" + this.bitmap + ")";
    }
}
