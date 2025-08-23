package yc3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSPaymentTypeAttributes.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\r¨\u0006\u0019"}, m122960d2 = {"Lyc3/b;", "", "", "contentDescription", "Lyc3/a;", "imageType", "", "imageId", "<init>", "(Ljava/lang/String;Lyc3/a;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lyc3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lyc3/a;", "I", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: yc3.b, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSPaymentTypeAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String contentDescription;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC85217a imageType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int imageId;

    public EGDSPaymentTypeAttributes(String str, @NotNull AbstractC85217a imageType, int i14) {
        Intrinsics.checkNotNullParameter(imageType, "imageType");
        this.contentDescription = str;
        this.imageType = imageType;
        this.imageId = i14;
    }

    /* renamed from: a, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    /* renamed from: b, reason: from getter */
    public final int getImageId() {
        return this.imageId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AbstractC85217a getImageType() {
        return this.imageType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSPaymentTypeAttributes)) {
            return false;
        }
        EGDSPaymentTypeAttributes eGDSPaymentTypeAttributes = (EGDSPaymentTypeAttributes) other;
        return Intrinsics.m123810e(this.contentDescription, eGDSPaymentTypeAttributes.contentDescription) && Intrinsics.m123810e(this.imageType, eGDSPaymentTypeAttributes.imageType) && this.imageId == eGDSPaymentTypeAttributes.imageId;
    }

    public int hashCode() {
        String str = this.contentDescription;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.imageType.hashCode()) * 31) + Integer.hashCode(this.imageId);
    }

    @NotNull
    public String toString() {
        return "EGDSPaymentTypeAttributes(contentDescription=" + this.contentDescription + ", imageType=" + this.imageType + ", imageId=" + this.imageId + ")";
    }
}
