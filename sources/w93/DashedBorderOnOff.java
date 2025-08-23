package w93;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: DashedBorderCheckout.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0015"}, m122960d2 = {"Lw93/c;", "", "Ll2/h;", "on", "off", "<init>", "(FFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "b", "()F", "checkout_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: w93.c, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class DashedBorderOnOff {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float on;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float off;

    public /* synthetic */ DashedBorderOnOff(float f14, float f15, DefaultConstructorMarker defaultConstructorMarker) {
        this(f14, f15);
    }

    /* renamed from: a, reason: from getter */
    public final float getOff() {
        return this.off;
    }

    /* renamed from: b, reason: from getter */
    public final float getOn() {
        return this.on;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DashedBorderOnOff)) {
            return false;
        }
        DashedBorderOnOff dashedBorderOnOff = (DashedBorderOnOff) other;
        return C42759h.m134764r(this.on, dashedBorderOnOff.on) && C42759h.m134764r(this.off, dashedBorderOnOff.off);
    }

    public int hashCode() {
        return (C42759h.m134765t(this.on) * 31) + C42759h.m134765t(this.off);
    }

    @NotNull
    public String toString() {
        return "DashedBorderOnOff(on=" + C42759h.m134766u(this.on) + ", off=" + C42759h.m134766u(this.off) + ")";
    }

    public DashedBorderOnOff(float f14, float f15) {
        this.on = f14;
        this.off = f15;
    }
}
