package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: FloatAnimationSpec.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\r\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u000f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ'\u0010\u0010\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0012\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lv/r0;", "Lv/o0;", "", "dampingRatio", "stiffness", "visibilityThreshold", "<init>", "(FFF)V", "", "playTimeNanos", "initialValue", "targetValue", "initialVelocity", "e", "(JFFF)F", "b", "d", "(FFF)F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(FFF)J", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "getDampingRatio", "()F", "getStiffness", "Lv/m1;", "Lv/m1;", "spring", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v.r0 */
/* loaded from: classes.dex */
public final class C76947r0 implements InterfaceC76935o0 {

    /* renamed from: a, reason: from kotlin metadata */
    public final float dampingRatio;

    /* renamed from: b, reason: from kotlin metadata */
    public final float stiffness;

    /* renamed from: c, reason: from kotlin metadata */
    public final float visibilityThreshold;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C76928m1 spring;

    public C76947r0() {
        this(0.0f, 0.0f, 0.0f, 7, null);
    }

    @Override // kotlin.InterfaceC76935o0
    /* renamed from: b */
    public float mo241060b(long playTimeNanos, float initialValue, float targetValue, float initialVelocity) {
        this.spring.m241049e(targetValue);
        return C76884b1.m240857c(this.spring.m241051g(initialValue, initialVelocity, playTimeNanos / 1000000));
    }

    @Override // kotlin.InterfaceC76935o0
    /* renamed from: c */
    public long mo241061c(float initialValue, float targetValue, float initialVelocity) {
        float fM241046b = this.spring.m241046b();
        float dampingRatio = this.spring.getDampingRatio();
        float f14 = this.visibilityThreshold;
        return C76924l1.m241022b(fM241046b, dampingRatio, initialVelocity / f14, (initialValue - targetValue) / f14, 1.0f) * 1000000;
    }

    @Override // kotlin.InterfaceC76935o0
    /* renamed from: d */
    public float mo241062d(float initialValue, float targetValue, float initialVelocity) {
        return 0.0f;
    }

    @Override // kotlin.InterfaceC76935o0
    /* renamed from: e */
    public float mo241063e(long playTimeNanos, float initialValue, float targetValue, float initialVelocity) {
        this.spring.m241049e(targetValue);
        return C76884b1.m240856b(this.spring.m241051g(initialValue, initialVelocity, playTimeNanos / 1000000));
    }

    public C76947r0(float f14, float f15, float f16) {
        this.dampingRatio = f14;
        this.stiffness = f15;
        this.visibilityThreshold = f16;
        C76928m1 c76928m1 = new C76928m1(1.0f);
        c76928m1.m241048d(f14);
        c76928m1.m241050f(f15);
        this.spring = c76928m1;
    }

    public /* synthetic */ C76947r0(float f14, float f15, float f16, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? 1.0f : f14, (i14 & 2) != 0 ? 1500.0f : f15, (i14 & 4) != 0 ? 0.01f : f16);
    }
}
