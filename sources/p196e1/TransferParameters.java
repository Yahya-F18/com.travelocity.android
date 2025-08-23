package p196e1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p125lx.common.MapConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: TransferParameters.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0004\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0005\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0006\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0007\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\b\u0010\u0018R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\t\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Le1/y;", "", "", "gamma", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "<init>", "(DDDDDDD)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "D", "g", "()D", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: e1.y, reason: from toString */
/* loaded from: classes.dex */
public final /* data */ class TransferParameters {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final double gamma;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final double a;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final double b;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final double c;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final double d;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final double e;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final double f;

    public TransferParameters(double d14, double d15, double d16, double d17, double d18, double d19, double d24) {
        this.gamma = d14;
        this.a = d15;
        this.b = d16;
        this.c = d17;
        this.d = d18;
        this.e = d19;
        this.f = d24;
        if (Double.isNaN(d15) || Double.isNaN(d16) || Double.isNaN(d17) || Double.isNaN(d18) || Double.isNaN(d19) || Double.isNaN(d24) || Double.isNaN(d14)) {
            throw new IllegalArgumentException("Parameters cannot be NaN");
        }
        if (d18 < MapConstants.DEFAULT_COORDINATE || d18 > 1.0d) {
            throw new IllegalArgumentException("Parameter d must be in the range [0..1], was " + d18);
        }
        if (d18 == MapConstants.DEFAULT_COORDINATE && (d15 == MapConstants.DEFAULT_COORDINATE || d14 == MapConstants.DEFAULT_COORDINATE)) {
            throw new IllegalArgumentException("Parameter a or g is zero, the transfer function is constant");
        }
        if (d18 >= 1.0d && d17 == MapConstants.DEFAULT_COORDINATE) {
            throw new IllegalArgumentException("Parameter c is zero, the transfer function is constant");
        }
        if ((d15 == MapConstants.DEFAULT_COORDINATE || d14 == MapConstants.DEFAULT_COORDINATE) && d17 == MapConstants.DEFAULT_COORDINATE) {
            throw new IllegalArgumentException("Parameter a or g is zero, and c is zero, the transfer function is constant");
        }
        if (d17 < MapConstants.DEFAULT_COORDINATE) {
            throw new IllegalArgumentException("The transfer function must be increasing");
        }
        if (d15 < MapConstants.DEFAULT_COORDINATE || d14 < MapConstants.DEFAULT_COORDINATE) {
            throw new IllegalArgumentException("The transfer function must be positive or increasing");
        }
    }

    /* renamed from: a, reason: from getter */
    public final double getA() {
        return this.a;
    }

    /* renamed from: b, reason: from getter */
    public final double getB() {
        return this.b;
    }

    /* renamed from: c, reason: from getter */
    public final double getC() {
        return this.c;
    }

    /* renamed from: d, reason: from getter */
    public final double getD() {
        return this.d;
    }

    /* renamed from: e, reason: from getter */
    public final double getE() {
        return this.e;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransferParameters)) {
            return false;
        }
        TransferParameters transferParameters = (TransferParameters) other;
        return Double.compare(this.gamma, transferParameters.gamma) == 0 && Double.compare(this.a, transferParameters.a) == 0 && Double.compare(this.b, transferParameters.b) == 0 && Double.compare(this.c, transferParameters.c) == 0 && Double.compare(this.d, transferParameters.d) == 0 && Double.compare(this.e, transferParameters.e) == 0 && Double.compare(this.f, transferParameters.f) == 0;
    }

    /* renamed from: f, reason: from getter */
    public final double getF() {
        return this.f;
    }

    /* renamed from: g, reason: from getter */
    public final double getGamma() {
        return this.gamma;
    }

    public int hashCode() {
        return (((((((((((Double.hashCode(this.gamma) * 31) + Double.hashCode(this.a)) * 31) + Double.hashCode(this.b)) * 31) + Double.hashCode(this.c)) * 31) + Double.hashCode(this.d)) * 31) + Double.hashCode(this.e)) * 31) + Double.hashCode(this.f);
    }

    @NotNull
    public String toString() {
        return "TransferParameters(gamma=" + this.gamma + ", a=" + this.a + ", b=" + this.b + ", c=" + this.c + ", d=" + this.d + ", e=" + this.e + ", f=" + this.f + ')';
    }

    public /* synthetic */ TransferParameters(double d14, double d15, double d16, double d17, double d18, double d19, double d24, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(d14, d15, d16, d17, d18, (i14 & 32) != 0 ? 0.0d : d19, (i14 & 64) != 0 ? 0.0d : d24);
    }
}
