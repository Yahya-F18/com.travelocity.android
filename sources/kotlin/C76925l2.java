package kotlin;

import androidx.collection.AbstractC1765m;
import androidx.collection.AbstractC1769o;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.AbstractC76942q;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: VectorizedAnimationSpec.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003BE\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010 J'\u0010$\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\tH\u0002¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R \u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010,\u001a\u0004\b-\u0010.R\u001a\u0010\u000b\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010,\u001a\u0004\b/\u0010.R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001a\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b/\u0010,R\u0016\u00104\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u00103R\u0016\u00107\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u00106R\u0016\u00109\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u00108R\u0016\u0010:\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u00108R\u0016\u0010;\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u00108R\u0016\u0010=\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u00108R\u0016\u0010?\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u00106R\u0016\u0010A\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u00106R\u0016\u0010E\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010D\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006F"}, m122960d2 = {"Lv/l2;", "Lv/q;", "V", "Lv/f2;", "Landroidx/collection/m;", "timestamps", "Landroidx/collection/o;", "Lv/k2;", "keyframes", "", "durationMillis", "delayMillis", "Lv/d0;", "defaultEasing", "Lv/t;", "initialArcMode", "<init>", "(Landroidx/collection/m;Landroidx/collection/o;IILv/d0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "playTimeNanos", "initialValue", "targetValue", "initialVelocity", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(JLv/q;Lv/q;Lv/q;)Lv/q;", "d", "", "k", "(Lv/q;Lv/q;Lv/q;)V", "timeMillis", "", "i", "(I)F", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "asFraction", "j", "(IIZ)F", "h", "(I)I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/collection/m;", "b", "Landroidx/collection/o;", "I", "g", "()I", PhoneLaunchActivity.TAG, "e", "Lv/d0;", "", "[I", "modes", "", "[F", "times", "Lv/q;", "valueVector", "velocityVector", "lastInitialValue", "l", "lastTargetValue", "m", "posArray", "n", "slopeArray", "Lv/u;", "o", "Lv/u;", "arcSpline", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v.l2 */
/* loaded from: classes.dex */
public final class C76925l2<V extends AbstractC76942q> implements InterfaceC76901f2<V> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC1765m timestamps;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC1769o<VectorizedKeyframeSpecElementInfo<V>> keyframes;

    /* renamed from: c, reason: from kotlin metadata */
    public final int durationMillis;

    /* renamed from: d, reason: from kotlin metadata */
    public final int delayMillis;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76891d0 defaultEasing;

    /* renamed from: f, reason: from kotlin metadata */
    public final int initialArcMode;

    /* renamed from: g, reason: from kotlin metadata */
    public int[] modes;

    /* renamed from: h, reason: from kotlin metadata */
    public float[] times;

    /* renamed from: i, reason: from kotlin metadata */
    public V valueVector;

    /* renamed from: j, reason: from kotlin metadata */
    public V velocityVector;

    /* renamed from: k, reason: from kotlin metadata */
    public V lastInitialValue;

    /* renamed from: l, reason: from kotlin metadata */
    public V lastTargetValue;

    /* renamed from: m, reason: from kotlin metadata */
    public float[] posArray;

    /* renamed from: n, reason: from kotlin metadata */
    public float[] slopeArray;

    /* renamed from: o, reason: from kotlin metadata */
    public C76955u arcSpline;

    public /* synthetic */ C76925l2(AbstractC1765m abstractC1765m, AbstractC1769o abstractC1769o, int i14, int i15, InterfaceC76891d0 interfaceC76891d0, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC1765m, abstractC1769o, i14, i15, interfaceC76891d0, i16);
    }

    @Override // kotlin.InterfaceC76889c2
    @NotNull
    /* renamed from: c */
    public V mo240906c(long playTimeNanos, @NotNull V initialValue, @NotNull V targetValue, @NotNull V initialVelocity) {
        int iM240918b = (int) C76893d2.m240918b(this, playTimeNanos / 1000000);
        if (this.keyframes.m6178a(iM240918b)) {
            VectorizedKeyframeSpecElementInfo<V> vectorizedKeyframeSpecElementInfoM6180c = this.keyframes.m6180c(iM240918b);
            Intrinsics.m123812g(vectorizedKeyframeSpecElementInfoM6180c);
            return (V) vectorizedKeyframeSpecElementInfoM6180c.m241011c();
        }
        if (iM240918b >= getDurationMillis()) {
            return targetValue;
        }
        if (iM240918b <= 0) {
            return initialValue;
        }
        m241031k(initialValue, targetValue, initialVelocity);
        int i14 = 0;
        if (this.arcSpline == null) {
            int iM241028h = m241028h(iM240918b);
            float fM241030j = m241030j(iM241028h, iM240918b, true);
            int iM6150a = this.timestamps.m6150a(iM241028h);
            if (this.keyframes.m6178a(iM6150a)) {
                VectorizedKeyframeSpecElementInfo<V> vectorizedKeyframeSpecElementInfoM6180c2 = this.keyframes.m6180c(iM6150a);
                Intrinsics.m123812g(vectorizedKeyframeSpecElementInfoM6180c2);
                initialValue = (V) vectorizedKeyframeSpecElementInfoM6180c2.m241011c();
            }
            int iM6150a2 = this.timestamps.m6150a(iM241028h + 1);
            if (this.keyframes.m6178a(iM6150a2)) {
                VectorizedKeyframeSpecElementInfo<V> vectorizedKeyframeSpecElementInfoM6180c3 = this.keyframes.m6180c(iM6150a2);
                Intrinsics.m123812g(vectorizedKeyframeSpecElementInfoM6180c3);
                targetValue = (V) vectorizedKeyframeSpecElementInfoM6180c3.m241011c();
            }
            V v14 = this.valueVector;
            if (v14 == null) {
                Intrinsics.m123828w("valueVector");
                v14 = null;
            }
            int size = v14.getSize();
            while (i14 < size) {
                V v15 = this.valueVector;
                if (v15 == null) {
                    Intrinsics.m123828w("valueVector");
                    v15 = null;
                }
                v15.mo241036e(i14, C76885b2.m240868k(initialValue.mo241032a(i14), targetValue.mo241032a(i14), fM241030j));
                i14++;
            }
            V v16 = this.valueVector;
            if (v16 != null) {
                return v16;
            }
            Intrinsics.m123828w("valueVector");
            return null;
        }
        float fM241029i = m241029i(iM240918b);
        C76955u c76955u = this.arcSpline;
        if (c76955u == null) {
            Intrinsics.m123828w("arcSpline");
            c76955u = null;
        }
        float[] fArr = this.posArray;
        if (fArr == null) {
            Intrinsics.m123828w("posArray");
            fArr = null;
        }
        c76955u.m241126a(fM241029i, fArr);
        float[] fArr2 = this.posArray;
        if (fArr2 == null) {
            Intrinsics.m123828w("posArray");
            fArr2 = null;
        }
        int length = fArr2.length;
        while (i14 < length) {
            V v17 = this.valueVector;
            if (v17 == null) {
                Intrinsics.m123828w("valueVector");
                v17 = null;
            }
            float[] fArr3 = this.posArray;
            if (fArr3 == null) {
                Intrinsics.m123828w("posArray");
                fArr3 = null;
            }
            v17.mo241036e(i14, fArr3[i14]);
            i14++;
        }
        V v18 = this.valueVector;
        if (v18 != null) {
            return v18;
        }
        Intrinsics.m123828w("valueVector");
        return null;
    }

    @Override // kotlin.InterfaceC76889c2
    @NotNull
    /* renamed from: d */
    public V mo240907d(long playTimeNanos, @NotNull V initialValue, @NotNull V targetValue, @NotNull V initialVelocity) {
        long jM240918b = C76893d2.m240918b(this, playTimeNanos / 1000000);
        if (jM240918b < 0) {
            return initialVelocity;
        }
        m241031k(initialValue, targetValue, initialVelocity);
        int i14 = 0;
        if (this.arcSpline == null) {
            AbstractC76942q abstractC76942qM240920d = C76893d2.m240920d(this, jM240918b - 1, initialValue, targetValue, initialVelocity);
            AbstractC76942q abstractC76942qM240920d2 = C76893d2.m240920d(this, jM240918b, initialValue, targetValue, initialVelocity);
            int size = abstractC76942qM240920d.getSize();
            while (i14 < size) {
                V v14 = this.velocityVector;
                if (v14 == null) {
                    Intrinsics.m123828w("velocityVector");
                    v14 = null;
                }
                v14.mo241036e(i14, (abstractC76942qM240920d.mo241032a(i14) - abstractC76942qM240920d2.mo241032a(i14)) * 1000.0f);
                i14++;
            }
            V v15 = this.velocityVector;
            if (v15 != null) {
                return v15;
            }
            Intrinsics.m123828w("velocityVector");
            return null;
        }
        float fM241029i = m241029i((int) jM240918b);
        C76955u c76955u = this.arcSpline;
        if (c76955u == null) {
            Intrinsics.m123828w("arcSpline");
            c76955u = null;
        }
        float[] fArr = this.slopeArray;
        if (fArr == null) {
            Intrinsics.m123828w("slopeArray");
            fArr = null;
        }
        c76955u.m241127b(fM241029i, fArr);
        float[] fArr2 = this.slopeArray;
        if (fArr2 == null) {
            Intrinsics.m123828w("slopeArray");
            fArr2 = null;
        }
        int length = fArr2.length;
        while (i14 < length) {
            V v16 = this.velocityVector;
            if (v16 == null) {
                Intrinsics.m123828w("velocityVector");
                v16 = null;
            }
            float[] fArr3 = this.slopeArray;
            if (fArr3 == null) {
                Intrinsics.m123828w("slopeArray");
                fArr3 = null;
            }
            v16.mo241036e(i14, fArr3[i14]);
            i14++;
        }
        V v17 = this.velocityVector;
        if (v17 != null) {
            return v17;
        }
        Intrinsics.m123828w("velocityVector");
        return null;
    }

    @Override // kotlin.InterfaceC76901f2
    /* renamed from: f, reason: from getter */
    public int getDelayMillis() {
        return this.delayMillis;
    }

    @Override // kotlin.InterfaceC76901f2
    /* renamed from: g, reason: from getter */
    public int getDurationMillis() {
        return this.durationMillis;
    }

    /* renamed from: h */
    public final int m241028h(int timeMillis) {
        int iM241274b = C76965x0.m241274b(this.timestamps, timeMillis, 0, 0, 6, null);
        return iM241274b < -1 ? -(iM241274b + 2) : iM241274b;
    }

    /* renamed from: i */
    public final float m241029i(int timeMillis) {
        return m241030j(m241028h(timeMillis), timeMillis, false);
    }

    /* renamed from: j */
    public final float m241030j(int index, int timeMillis, boolean asFraction) {
        InterfaceC76891d0 easing;
        float f14;
        AbstractC1765m abstractC1765m = this.timestamps;
        if (index >= abstractC1765m._size - 1) {
            f14 = timeMillis;
        } else {
            int iM6150a = abstractC1765m.m6150a(index);
            int iM6150a2 = this.timestamps.m6150a(index + 1);
            if (timeMillis != iM6150a) {
                int i14 = iM6150a2 - iM6150a;
                VectorizedKeyframeSpecElementInfo<V> vectorizedKeyframeSpecElementInfoM6180c = this.keyframes.m6180c(iM6150a);
                if (vectorizedKeyframeSpecElementInfoM6180c == null || (easing = vectorizedKeyframeSpecElementInfoM6180c.getEasing()) == null) {
                    easing = this.defaultEasing;
                }
                float f15 = i14;
                float fMo27573a = easing.mo27573a((timeMillis - iM6150a) / f15);
                return asFraction ? fMo27573a : ((f15 * fMo27573a) + iM6150a) / 1000;
            }
            f14 = iM6150a;
        }
        return f14 / 1000;
    }

    /* renamed from: k */
    public final void m241031k(V initialValue, V targetValue, V initialVelocity) {
        float[] fArr;
        float[] fArr2;
        boolean z14 = this.arcSpline != null;
        if (this.valueVector == null) {
            this.valueVector = (V) C76946r.m241087g(initialValue);
            this.velocityVector = (V) C76946r.m241087g(initialVelocity);
            int i14 = this.timestamps.get_size();
            float[] fArr3 = new float[i14];
            for (int i15 = 0; i15 < i14; i15++) {
                fArr3[i15] = this.timestamps.m6150a(i15) / 1000;
            }
            this.times = fArr3;
            int i16 = this.timestamps.get_size();
            int[] iArr = new int[i16];
            for (int i17 = 0; i17 < i16; i17++) {
                VectorizedKeyframeSpecElementInfo<V> vectorizedKeyframeSpecElementInfoM6180c = this.keyframes.m6180c(this.timestamps.m6150a(i17));
                int arcMode = vectorizedKeyframeSpecElementInfoM6180c != null ? vectorizedKeyframeSpecElementInfoM6180c.getArcMode() : this.initialArcMode;
                if (!C76952t.m241099c(arcMode, C76952t.INSTANCE.m241102a())) {
                    z14 = true;
                }
                iArr[i17] = arcMode;
            }
            this.modes = iArr;
        }
        if (z14) {
            float[] fArr4 = null;
            if (this.arcSpline != null) {
                V v14 = this.lastInitialValue;
                if (v14 == null) {
                    Intrinsics.m123828w("lastInitialValue");
                    v14 = null;
                }
                if (Intrinsics.m123810e(v14, initialValue)) {
                    V v15 = this.lastTargetValue;
                    if (v15 == null) {
                        Intrinsics.m123828w("lastTargetValue");
                        v15 = null;
                    }
                    if (Intrinsics.m123810e(v15, targetValue)) {
                        return;
                    }
                }
            }
            this.lastInitialValue = initialValue;
            this.lastTargetValue = targetValue;
            int size = (initialValue.getSize() % 2) + initialValue.getSize();
            this.posArray = new float[size];
            this.slopeArray = new float[size];
            int i18 = this.timestamps.get_size();
            float[][] fArr5 = new float[i18][];
            for (int i19 = 0; i19 < i18; i19++) {
                int iM6150a = this.timestamps.m6150a(i19);
                if (iM6150a != 0) {
                    if (iM6150a != getDurationMillis()) {
                        fArr = new float[size];
                        VectorizedKeyframeSpecElementInfo<V> vectorizedKeyframeSpecElementInfoM6180c2 = this.keyframes.m6180c(iM6150a);
                        Intrinsics.m123812g(vectorizedKeyframeSpecElementInfoM6180c2);
                        AbstractC76942q abstractC76942qM241011c = vectorizedKeyframeSpecElementInfoM6180c2.m241011c();
                        for (int i24 = 0; i24 < size; i24++) {
                            fArr[i24] = abstractC76942qM241011c.mo241032a(i24);
                        }
                    } else if (this.keyframes.m6178a(iM6150a)) {
                        fArr = new float[size];
                        VectorizedKeyframeSpecElementInfo<V> vectorizedKeyframeSpecElementInfoM6180c3 = this.keyframes.m6180c(iM6150a);
                        Intrinsics.m123812g(vectorizedKeyframeSpecElementInfoM6180c3);
                        AbstractC76942q abstractC76942qM241011c2 = vectorizedKeyframeSpecElementInfoM6180c3.m241011c();
                        for (int i25 = 0; i25 < size; i25++) {
                            fArr[i25] = abstractC76942qM241011c2.mo241032a(i25);
                        }
                    } else {
                        fArr2 = new float[size];
                        for (int i26 = 0; i26 < size; i26++) {
                            fArr2[i26] = targetValue.mo241032a(i26);
                        }
                    }
                    fArr2 = fArr;
                } else if (this.keyframes.m6178a(iM6150a)) {
                    fArr = new float[size];
                    VectorizedKeyframeSpecElementInfo<V> vectorizedKeyframeSpecElementInfoM6180c4 = this.keyframes.m6180c(iM6150a);
                    Intrinsics.m123812g(vectorizedKeyframeSpecElementInfoM6180c4);
                    AbstractC76942q abstractC76942qM241011c3 = vectorizedKeyframeSpecElementInfoM6180c4.m241011c();
                    for (int i27 = 0; i27 < size; i27++) {
                        fArr[i27] = abstractC76942qM241011c3.mo241032a(i27);
                    }
                    fArr2 = fArr;
                } else {
                    fArr2 = new float[size];
                    for (int i28 = 0; i28 < size; i28++) {
                        fArr2[i28] = initialValue.mo241032a(i28);
                    }
                }
                fArr5[i19] = fArr2;
            }
            int[] iArr2 = this.modes;
            if (iArr2 == null) {
                Intrinsics.m123828w("modes");
                iArr2 = null;
            }
            float[] fArr6 = this.times;
            if (fArr6 == null) {
                Intrinsics.m123828w("times");
            } else {
                fArr4 = fArr6;
            }
            this.arcSpline = new C76955u(iArr2, fArr4, fArr5);
        }
    }

    public C76925l2(AbstractC1765m abstractC1765m, AbstractC1769o<VectorizedKeyframeSpecElementInfo<V>> abstractC1769o, int i14, int i15, InterfaceC76891d0 interfaceC76891d0, int i16) {
        this.timestamps = abstractC1765m;
        this.keyframes = abstractC1769o;
        this.durationMillis = i14;
        this.delayMillis = i15;
        this.defaultEasing = interfaceC76891d0;
        this.initialArcMode = i16;
    }
}
