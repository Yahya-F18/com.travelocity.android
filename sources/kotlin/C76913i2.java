package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC76942q;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DecayAnimationSpec.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\f\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0010\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u001f\u0010\u0011\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017R\u0016\u0010\u0019\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010\u0017R\u0016\u0010\u001a\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u001a\u0010\u001e\u001a\u00020\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u001c\u001a\u0004\b\u0013\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lv/i2;", "Lv/q;", "V", "Lv/e2;", "Lv/p0;", "floatDecaySpec", "<init>", "(Lv/p0;)V", "", "playTimeNanos", "initialValue", "initialVelocity", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(JLv/q;Lv/q;)Lv/q;", "b", "(Lv/q;Lv/q;)J", "e", "d", "(Lv/q;Lv/q;)Lv/q;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv/p0;", "getFloatDecaySpec", "()Lv/p0;", "Lv/q;", "valueVector", "velocityVector", "targetVector", "", "F", "()F", "absVelocityThreshold", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v.i2 */
/* loaded from: classes.dex */
public final class C76913i2<V extends AbstractC76942q> implements InterfaceC76897e2<V> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76939p0 floatDecaySpec;

    /* renamed from: b, reason: from kotlin metadata */
    public V valueVector;

    /* renamed from: c, reason: from kotlin metadata */
    public V velocityVector;

    /* renamed from: d, reason: from kotlin metadata */
    public V targetVector;

    /* renamed from: e, reason: from kotlin metadata */
    public final float absVelocityThreshold;

    public C76913i2(@NotNull InterfaceC76939p0 interfaceC76939p0) {
        this.floatDecaySpec = interfaceC76939p0;
        this.absVelocityThreshold = interfaceC76939p0.getAbsVelocityThreshold();
    }

    @Override // kotlin.InterfaceC76897e2
    /* renamed from: a, reason: from getter */
    public float getAbsVelocityThreshold() {
        return this.absVelocityThreshold;
    }

    @Override // kotlin.InterfaceC76897e2
    /* renamed from: b */
    public long mo240926b(@NotNull V initialValue, @NotNull V initialVelocity) {
        if (this.velocityVector == null) {
            this.velocityVector = (V) C76946r.m241087g(initialValue);
        }
        V v14 = this.velocityVector;
        if (v14 == null) {
            Intrinsics.m123828w("velocityVector");
            v14 = null;
        }
        int size = v14.getSize();
        long jMax = 0;
        for (int i14 = 0; i14 < size; i14++) {
            jMax = Math.max(jMax, this.floatDecaySpec.mo6626c(initialValue.mo241032a(i14), initialVelocity.mo241032a(i14)));
        }
        return jMax;
    }

    @Override // kotlin.InterfaceC76897e2
    @NotNull
    /* renamed from: c */
    public V mo240927c(long playTimeNanos, @NotNull V initialValue, @NotNull V initialVelocity) {
        if (this.valueVector == null) {
            this.valueVector = (V) C76946r.m241087g(initialValue);
        }
        V v14 = this.valueVector;
        if (v14 == null) {
            Intrinsics.m123828w("valueVector");
            v14 = null;
        }
        int size = v14.getSize();
        for (int i14 = 0; i14 < size; i14++) {
            V v15 = this.valueVector;
            if (v15 == null) {
                Intrinsics.m123828w("valueVector");
                v15 = null;
            }
            v15.mo241036e(i14, this.floatDecaySpec.mo6628e(playTimeNanos, initialValue.mo241032a(i14), initialVelocity.mo241032a(i14)));
        }
        V v16 = this.valueVector;
        if (v16 != null) {
            return v16;
        }
        Intrinsics.m123828w("valueVector");
        return null;
    }

    @Override // kotlin.InterfaceC76897e2
    @NotNull
    /* renamed from: d */
    public V mo240928d(@NotNull V initialValue, @NotNull V initialVelocity) {
        if (this.targetVector == null) {
            this.targetVector = (V) C76946r.m241087g(initialValue);
        }
        V v14 = this.targetVector;
        if (v14 == null) {
            Intrinsics.m123828w("targetVector");
            v14 = null;
        }
        int size = v14.getSize();
        for (int i14 = 0; i14 < size; i14++) {
            V v15 = this.targetVector;
            if (v15 == null) {
                Intrinsics.m123828w("targetVector");
                v15 = null;
            }
            v15.mo241036e(i14, this.floatDecaySpec.mo6627d(initialValue.mo241032a(i14), initialVelocity.mo241032a(i14)));
        }
        V v16 = this.targetVector;
        if (v16 != null) {
            return v16;
        }
        Intrinsics.m123828w("targetVector");
        return null;
    }

    @Override // kotlin.InterfaceC76897e2
    @NotNull
    /* renamed from: e */
    public V mo240929e(long playTimeNanos, @NotNull V initialValue, @NotNull V initialVelocity) {
        if (this.velocityVector == null) {
            this.velocityVector = (V) C76946r.m241087g(initialValue);
        }
        V v14 = this.velocityVector;
        if (v14 == null) {
            Intrinsics.m123828w("velocityVector");
            v14 = null;
        }
        int size = v14.getSize();
        for (int i14 = 0; i14 < size; i14++) {
            V v15 = this.velocityVector;
            if (v15 == null) {
                Intrinsics.m123828w("velocityVector");
                v15 = null;
            }
            v15.mo241036e(i14, this.floatDecaySpec.mo6625b(playTimeNanos, initialValue.mo241032a(i14), initialVelocity.mo241032a(i14)));
        }
        V v16 = this.velocityVector;
        if (v16 != null) {
            return v16;
        }
        Intrinsics.m123828w("velocityVector");
        return null;
    }
}
