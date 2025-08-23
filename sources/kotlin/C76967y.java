package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC76942q;
import kotlin.Metadata;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: Animation.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004B9\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\u0006\u0010\n\u001a\u00028\u0001¢\u0006\u0004\b\u000b\u0010\fB;\b\u0016\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\u0006\u0010\n\u001a\u00028\u0001¢\u0006\u0004\b\u000b\u0010\u000eJ\u0017\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00028\u00012\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\t\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00028\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001fR\u0017\u0010\n\u001a\u00028\u00018\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001f\u001a\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00028\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001fR\u001a\u0010%\u001a\u00028\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u001c\u001a\u0004\b#\u0010\u001eR\u001a\u0010)\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001b\u0010(R\u001a\u0010.\u001a\u00020*8\u0016X\u0096D¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b\u0015\u0010-¨\u0006/"}, m122960d2 = {"Lv/y;", "T", "Lv/q;", "V", "Lv/d;", "Lv/e2;", "animationSpec", "Lv/z1;", "typeConverter", "initialValue", "initialVelocityVector", "<init>", "(Lv/e2;Lv/z1;Ljava/lang/Object;Lv/q;)V", "Lv/z;", "(Lv/z;Lv/z1;Ljava/lang/Object;Lv/q;)V", "", "playTimeNanos", "e", "(J)Ljava/lang/Object;", "g", "(J)Lv/q;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv/e2;", "b", "Lv/z1;", "d", "()Lv/z1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Object;", "getInitialValue", "()Ljava/lang/Object;", "Lv/q;", "initialValueVector", "getInitialVelocityVector", "()Lv/q;", PhoneLaunchActivity.TAG, "endVelocity", "targetValue", "h", "J", "()J", "durationNanos", "", "i", "Z", "()Z", "isInfinite", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v.y */
/* loaded from: classes.dex */
public final class C76967y<T, V extends AbstractC76942q> implements InterfaceC76890d<T, V> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76897e2<V> animationSpec;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76972z1<T, V> typeConverter;

    /* renamed from: c, reason: from kotlin metadata */
    public final T initialValue;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final V initialValueVector;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final V initialVelocityVector;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final V endVelocity;

    /* renamed from: g, reason: from kotlin metadata */
    public final T targetValue;

    /* renamed from: h, reason: from kotlin metadata */
    public final long durationNanos;

    /* renamed from: i, reason: from kotlin metadata */
    public final boolean isInfinite;

    public C76967y(@NotNull InterfaceC76897e2<V> interfaceC76897e2, @NotNull InterfaceC76972z1<T, V> interfaceC76972z1, T t14, @NotNull V v14) {
        this.animationSpec = interfaceC76897e2;
        this.typeConverter = interfaceC76972z1;
        this.initialValue = t14;
        V vInvoke = mo240912d().mo240839a().invoke(t14);
        this.initialValueVector = vInvoke;
        this.initialVelocityVector = (V) C76946r.m241085e(v14);
        this.targetValue = (T) mo240912d().mo240840b().invoke(interfaceC76897e2.mo240928d(vInvoke, v14));
        this.durationNanos = interfaceC76897e2.mo240926b(vInvoke, v14);
        V v15 = (V) C76946r.m241085e(interfaceC76897e2.mo240929e(getDurationNanos(), vInvoke, v14));
        this.endVelocity = v15;
        int size = v15.getSize();
        for (int i14 = 0; i14 < size; i14++) {
            V v16 = this.endVelocity;
            v16.mo241036e(i14, C41123b.m123978p(v16.mo241032a(i14), -this.animationSpec.getAbsVelocityThreshold(), this.animationSpec.getAbsVelocityThreshold()));
        }
    }

    @Override // kotlin.InterfaceC76890d
    /* renamed from: a, reason: from getter */
    public boolean getIsInfinite() {
        return this.isInfinite;
    }

    @Override // kotlin.InterfaceC76890d
    /* renamed from: c, reason: from getter */
    public long getDurationNanos() {
        return this.durationNanos;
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
        return !m240910b(playTimeNanos) ? (T) mo240912d().mo240840b().invoke(this.animationSpec.mo240927c(playTimeNanos, this.initialValueVector, this.initialVelocityVector)) : mo240914f();
    }

    @Override // kotlin.InterfaceC76890d
    /* renamed from: f */
    public T mo240914f() {
        return this.targetValue;
    }

    @Override // kotlin.InterfaceC76890d
    @NotNull
    /* renamed from: g */
    public V mo240915g(long playTimeNanos) {
        return !m240910b(playTimeNanos) ? (V) this.animationSpec.mo240929e(playTimeNanos, this.initialValueVector, this.initialVelocityVector) : this.endVelocity;
    }

    public C76967y(@NotNull InterfaceC76970z<T> interfaceC76970z, @NotNull InterfaceC76972z1<T, V> interfaceC76972z1, T t14, @NotNull V v14) {
        this(interfaceC76970z.mo240833a(interfaceC76972z1), interfaceC76972z1, t14, v14);
    }
}
