package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;

/* compiled from: SpringSimulation.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0005R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0017R\u0016\u0010\u001e\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017R\u0016\u0010 \u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0017R*\u0010\"\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u0010\u0010\u0013\"\u0004\b\u001c\u0010\u0005R$\u0010#\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u001f\u0010\u0005\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006$"}, m122960d2 = {"Lv/m1;", "", "", "finalPosition", "<init>", "(F)V", "lastDisplacement", "lastVelocity", "", "timeElapsed", "Lv/b1;", "g", "(FFJ)J", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "getFinalPosition", "()F", "e", "", "b", "D", "naturalFreq", "", "Z", "initialized", "d", "gammaPlus", "gammaMinus", PhoneLaunchActivity.TAG, "dampedFreq", "value", "dampingRatio", "stiffness", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v.m1 */
/* loaded from: classes.dex */
public final class C76928m1 {

    /* renamed from: a, reason: from kotlin metadata */
    public float finalPosition;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean initialized;

    /* renamed from: d, reason: from kotlin metadata */
    public double gammaPlus;

    /* renamed from: e, reason: from kotlin metadata */
    public double gammaMinus;

    /* renamed from: f, reason: from kotlin metadata */
    public double dampedFreq;

    /* renamed from: b, reason: from kotlin metadata */
    public double naturalFreq = Math.sqrt(50.0d);

    /* renamed from: g, reason: from kotlin metadata */
    public float dampingRatio = 1.0f;

    public C76928m1(float f14) {
        this.finalPosition = f14;
    }

    /* renamed from: a, reason: from getter */
    public final float getDampingRatio() {
        return this.dampingRatio;
    }

    /* renamed from: b */
    public final float m241046b() {
        double d14 = this.naturalFreq;
        return (float) (d14 * d14);
    }

    /* renamed from: c */
    public final void m241047c() {
        if (this.initialized) {
            return;
        }
        if (this.finalPosition == C76932n1.m241058b()) {
            throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
        }
        float f14 = this.dampingRatio;
        double d14 = f14 * f14;
        if (f14 > 1.0f) {
            double d15 = this.naturalFreq;
            double d16 = d14 - 1;
            this.gammaPlus = ((-f14) * d15) + (d15 * Math.sqrt(d16));
            double d17 = -this.dampingRatio;
            double d18 = this.naturalFreq;
            this.gammaMinus = (d17 * d18) - (d18 * Math.sqrt(d16));
        } else if (f14 >= 0.0f && f14 < 1.0f) {
            this.dampedFreq = this.naturalFreq * Math.sqrt(1 - d14);
        }
        this.initialized = true;
    }

    /* renamed from: d */
    public final void m241048d(float f14) {
        if (f14 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.dampingRatio = f14;
        this.initialized = false;
    }

    /* renamed from: e */
    public final void m241049e(float f14) {
        this.finalPosition = f14;
    }

    /* renamed from: f */
    public final void m241050f(float f14) {
        if (m241046b() <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.naturalFreq = Math.sqrt(f14);
        this.initialized = false;
    }

    /* renamed from: g */
    public final long m241051g(float lastDisplacement, float lastVelocity, long timeElapsed) {
        double dCos;
        double dExp;
        m241047c();
        float f14 = lastDisplacement - this.finalPosition;
        double d14 = timeElapsed / 1000.0d;
        float f15 = this.dampingRatio;
        if (f15 > 1.0f) {
            double d15 = f14;
            double d16 = this.gammaMinus;
            double d17 = lastVelocity;
            double d18 = this.gammaPlus;
            double d19 = d15 - (((d16 * d15) - d17) / (d16 - d18));
            double d24 = ((d15 * d16) - d17) / (d16 - d18);
            dExp = (Math.exp(d16 * d14) * d19) + (Math.exp(this.gammaPlus * d14) * d24);
            double d25 = this.gammaMinus;
            double dExp2 = d19 * d25 * Math.exp(d25 * d14);
            double d26 = this.gammaPlus;
            dCos = dExp2 + (d24 * d26 * Math.exp(d26 * d14));
        } else if (f15 == 1.0f) {
            double d27 = this.naturalFreq;
            double d28 = f14;
            double d29 = lastVelocity + (d27 * d28);
            double d34 = d28 + (d29 * d14);
            double dExp3 = Math.exp((-d27) * d14) * d34;
            double dExp4 = d34 * Math.exp((-this.naturalFreq) * d14);
            double d35 = this.naturalFreq;
            dCos = (dExp4 * (-d35)) + (d29 * Math.exp((-d35) * d14));
            dExp = dExp3;
        } else {
            double d36 = 1 / this.dampedFreq;
            double d37 = this.naturalFreq;
            double d38 = f14;
            double d39 = d36 * ((f15 * d37 * d38) + lastVelocity);
            double dExp5 = Math.exp((-f15) * d37 * d14) * ((Math.cos(this.dampedFreq * d14) * d38) + (Math.sin(this.dampedFreq * d14) * d39));
            double d44 = this.naturalFreq;
            double d45 = (-d44) * dExp5 * this.dampingRatio;
            double dExp6 = Math.exp((-r5) * d44 * d14);
            double d46 = this.dampedFreq;
            double dSin = (-d46) * d38 * Math.sin(d46 * d14);
            double d47 = this.dampedFreq;
            dCos = d45 + (dExp6 * (dSin + (d39 * d47 * Math.cos(d47 * d14))));
            dExp = dExp5;
        }
        return C76932n1.m241057a((float) (dExp + this.finalPosition), (float) dCos);
    }
}
