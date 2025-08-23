package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC76942q;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Animation.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004BG\b\u0000\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\u0006\u0010\n\u001a\u00028\u0000\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b\f\u0010\rBG\b\u0016\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\u0006\u0010\n\u001a\u00028\u0000\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b\f\u0010\u000fJ\u0017\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00028\u00012\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R*\u0010(\u001a\u00028\u00002\u0006\u0010!\u001a\u00028\u00008\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R*\u0010+\u001a\u00028\u00002\u0006\u0010!\u001a\u00028\u00008\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010#\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R\u0016\u0010-\u001a\u00028\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010,R\u0016\u0010/\u001a\u00028\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010,R\u0014\u0010\u000b\u001a\u00028\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010,R\u0016\u00102\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00104\u001a\u0004\u0018\u00018\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010,R\u0011\u0010\t\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\b3\u0010%R\u0014\u0010\n\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010%R\u0014\u00107\u001a\u0002058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u00106R\u0014\u00109\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u00108R\u0014\u0010;\u001a\u00028\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u0010:¨\u0006<"}, m122960d2 = {"Lv/u1;", "T", "Lv/q;", "V", "Lv/d;", "Lv/c2;", "animationSpec", "Lv/z1;", "typeConverter", "initialValue", "targetValue", "initialVelocityVector", "<init>", "(Lv/c2;Lv/z1;Ljava/lang/Object;Ljava/lang/Object;Lv/q;)V", "Lv/i;", "(Lv/i;Lv/z1;Ljava/lang/Object;Ljava/lang/Object;Lv/q;)V", "", "playTimeNanos", "e", "(J)Ljava/lang/Object;", "g", "(J)Lv/q;", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv/c2;", "getAnimationSpec$animation_core_release", "()Lv/c2;", "b", "Lv/z1;", "d", "()Lv/z1;", "value", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Object;", "getMutableTargetValue$animation_core_release", "()Ljava/lang/Object;", "setMutableTargetValue$animation_core_release", "(Ljava/lang/Object;)V", "mutableTargetValue", "getMutableInitialValue$animation_core_release", "setMutableInitialValue$animation_core_release", "mutableInitialValue", "Lv/q;", "initialValueVector", PhoneLaunchActivity.TAG, "targetValueVector", "h", "J", "_durationNanos", "i", "_endVelocity", "", "()Z", "isInfinite", "()J", "durationNanos", "()Lv/q;", "endVelocity", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v.u1 */
/* loaded from: classes.dex */
public final class C76957u1<T, V extends AbstractC76942q> implements InterfaceC76890d<T, V> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76889c2<V> animationSpec;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76972z1<T, V> typeConverter;

    /* renamed from: c, reason: from kotlin metadata */
    public T mutableTargetValue;

    /* renamed from: d, reason: from kotlin metadata */
    public T mutableInitialValue;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public V initialValueVector;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public V targetValueVector;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final V initialVelocityVector;

    /* renamed from: h, reason: from kotlin metadata */
    public long _durationNanos;

    /* renamed from: i, reason: from kotlin metadata */
    public V _endVelocity;

    public C76957u1(@NotNull InterfaceC76889c2<V> interfaceC76889c2, @NotNull InterfaceC76972z1<T, V> interfaceC76972z1, T t14, T t15, V v14) {
        V v15;
        this.animationSpec = interfaceC76889c2;
        this.typeConverter = interfaceC76972z1;
        this.mutableTargetValue = t15;
        this.mutableInitialValue = t14;
        this.initialValueVector = mo240912d().mo240839a().invoke(t14);
        this.targetValueVector = mo240912d().mo240839a().invoke(t15);
        this.initialVelocityVector = (v14 == null || (v15 = (V) C76946r.m241085e(v14)) == null) ? (V) C76946r.m241087g(mo240912d().mo240839a().invoke(t14)) : v15;
        this._durationNanos = -1L;
    }

    @Override // kotlin.InterfaceC76890d
    /* renamed from: a */
    public boolean mo240909a() {
        return this.animationSpec.mo240904a();
    }

    @Override // kotlin.InterfaceC76890d
    /* renamed from: c */
    public long mo240911c() {
        if (this._durationNanos < 0) {
            this._durationNanos = this.animationSpec.mo240905b(this.initialValueVector, this.targetValueVector, this.initialVelocityVector);
        }
        return this._durationNanos;
    }

    @Override // kotlin.InterfaceC76890d
    @NotNull
    /* renamed from: d */
    public InterfaceC76972z1<T, V> mo240912d() {
        return this.typeConverter;
    }

    @Override // kotlin.InterfaceC76890d
    /* renamed from: e */
    public T mo240913e(long playTimeNanos) {
        if (m240910b(playTimeNanos)) {
            return mo240914f();
        }
        AbstractC76942q abstractC76942qMo240906c = this.animationSpec.mo240906c(playTimeNanos, this.initialValueVector, this.targetValueVector, this.initialVelocityVector);
        int size = abstractC76942qMo240906c.getSize();
        for (int i14 = 0; i14 < size; i14++) {
            if (Float.isNaN(abstractC76942qMo240906c.mo241032a(i14))) {
                C76904g1.m240945b("AnimationVector cannot contain a NaN. " + abstractC76942qMo240906c + ". Animation: " + this + ", playTimeNanos: " + playTimeNanos);
            }
        }
        return (T) mo240912d().mo240840b().invoke(abstractC76942qMo240906c);
    }

    @Override // kotlin.InterfaceC76890d
    /* renamed from: f */
    public T mo240914f() {
        return this.mutableTargetValue;
    }

    @Override // kotlin.InterfaceC76890d
    @NotNull
    /* renamed from: g */
    public V mo240915g(long playTimeNanos) {
        return !m240910b(playTimeNanos) ? (V) this.animationSpec.mo240907d(playTimeNanos, this.initialValueVector, this.targetValueVector, this.initialVelocityVector) : (V) m241146h();
    }

    /* renamed from: h */
    public final V m241146h() {
        V v14 = this._endVelocity;
        if (v14 != null) {
            return v14;
        }
        V v15 = (V) this.animationSpec.mo240908e(this.initialValueVector, this.targetValueVector, this.initialVelocityVector);
        this._endVelocity = v15;
        return v15;
    }

    /* renamed from: i */
    public final T m241147i() {
        return this.mutableInitialValue;
    }

    @NotNull
    public String toString() {
        return "TargetBasedAnimation: " + m241147i() + " -> " + mo240914f() + ",initial velocity: " + this.initialVelocityVector + ", duration: " + C76898f.m240931b(this) + " ms,animationSpec: " + this.animationSpec;
    }

    public /* synthetic */ C76957u1(InterfaceC76910i interfaceC76910i, InterfaceC76972z1 interfaceC76972z1, Object obj, Object obj2, AbstractC76942q abstractC76942q, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((InterfaceC76910i<Object>) interfaceC76910i, (InterfaceC76972z1<Object, AbstractC76942q>) interfaceC76972z1, obj, obj2, (i14 & 16) != 0 ? null : abstractC76942q);
    }

    public C76957u1(@NotNull InterfaceC76910i<T> interfaceC76910i, @NotNull InterfaceC76972z1<T, V> interfaceC76972z1, T t14, T t15, V v14) {
        this(interfaceC76910i.mo240896a(interfaceC76972z1), interfaceC76972z1, t14, t15, v14);
    }
}
