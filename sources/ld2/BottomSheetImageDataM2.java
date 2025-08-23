package ld2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qd2.ImageMediaItem;

/* compiled from: BottomSheetStateM2.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lld2/b;", "", "", "inList", "Lqd2/b;", "imgData", "<init>", "(ZLqd2/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "b", "()Z", "Lqd2/b;", "()Lqd2/b;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ld2.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class BottomSheetImageDataM2 {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean inList;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ImageMediaItem imgData;

    public BottomSheetImageDataM2(boolean z14, ImageMediaItem imageMediaItem) {
        this.inList = z14;
        this.imgData = imageMediaItem;
    }

    /* renamed from: a, reason: from getter */
    public final ImageMediaItem getImgData() {
        return this.imgData;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getInList() {
        return this.inList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BottomSheetImageDataM2)) {
            return false;
        }
        BottomSheetImageDataM2 bottomSheetImageDataM2 = (BottomSheetImageDataM2) other;
        return this.inList == bottomSheetImageDataM2.inList && Intrinsics.m123810e(this.imgData, bottomSheetImageDataM2.imgData);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.inList) * 31;
        ImageMediaItem imageMediaItem = this.imgData;
        return iHashCode + (imageMediaItem == null ? 0 : imageMediaItem.hashCode());
    }

    @NotNull
    public String toString() {
        return "BottomSheetImageDataM2(inList=" + this.inList + ", imgData=" + this.imgData + ")";
    }
}
