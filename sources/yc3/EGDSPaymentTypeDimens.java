package yc3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSPaymentTypeAttributes.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\f¨\u0006\u0015"}, m122960d2 = {"Lyc3/c;", "", "", OTUXParamsKeys.OT_UX_HEIGHT, OTUXParamsKeys.OT_UX_WIDTH, "cornerRadius", "<init>", "(III)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: yc3.c, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSPaymentTypeDimens {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int height;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int width;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int cornerRadius;

    public EGDSPaymentTypeDimens(int i14, int i15, int i16) {
        this.height = i14;
        this.width = i15;
        this.cornerRadius = i16;
    }

    /* renamed from: a, reason: from getter */
    public final int getCornerRadius() {
        return this.cornerRadius;
    }

    /* renamed from: b, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    /* renamed from: c, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSPaymentTypeDimens)) {
            return false;
        }
        EGDSPaymentTypeDimens eGDSPaymentTypeDimens = (EGDSPaymentTypeDimens) other;
        return this.height == eGDSPaymentTypeDimens.height && this.width == eGDSPaymentTypeDimens.width && this.cornerRadius == eGDSPaymentTypeDimens.cornerRadius;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.height) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.cornerRadius);
    }

    @NotNull
    public String toString() {
        return "EGDSPaymentTypeDimens(height=" + this.height + ", width=" + this.width + ", cornerRadius=" + this.cornerRadius + ")";
    }
}
