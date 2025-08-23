package yh1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXGalleryDataModel.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lyh1/f;", "", "Lyh1/d;", "carousal", "Lyh1/i;", "thumbnailDialog", "<init>", "(Lyh1/d;Lyh1/i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lyh1/d;", "()Lyh1/d;", "b", "Lyh1/i;", "()Lyh1/i;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yh1.f, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class LXGalleryDataModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final GalleryCarousal carousal;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ThumbnailDialog thumbnailDialog;

    public LXGalleryDataModel(@NotNull GalleryCarousal carousal, ThumbnailDialog thumbnailDialog) {
        Intrinsics.checkNotNullParameter(carousal, "carousal");
        this.carousal = carousal;
        this.thumbnailDialog = thumbnailDialog;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final GalleryCarousal getCarousal() {
        return this.carousal;
    }

    /* renamed from: b, reason: from getter */
    public final ThumbnailDialog getThumbnailDialog() {
        return this.thumbnailDialog;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LXGalleryDataModel)) {
            return false;
        }
        LXGalleryDataModel lXGalleryDataModel = (LXGalleryDataModel) other;
        return Intrinsics.m123810e(this.carousal, lXGalleryDataModel.carousal) && Intrinsics.m123810e(this.thumbnailDialog, lXGalleryDataModel.thumbnailDialog);
    }

    public int hashCode() {
        int iHashCode = this.carousal.hashCode() * 31;
        ThumbnailDialog thumbnailDialog = this.thumbnailDialog;
        return iHashCode + (thumbnailDialog == null ? 0 : thumbnailDialog.hashCode());
    }

    @NotNull
    public String toString() {
        return "LXGalleryDataModel(carousal=" + this.carousal + ", thumbnailDialog=" + this.thumbnailDialog + ")";
    }
}
