package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import io.ably.lib.transport.Defaults;
import kotlin.AbstractC76942q;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnimationState.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b'\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0004BM\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00028\u0000\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00018\u0001\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R+\u0010\u001e\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u00008V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR*\u0010%\u001a\u00028\u00012\u0006\u0010\u0017\u001a\u00028\u00018\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R*\u0010\n\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t8F@@X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R*\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t8F@@X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010'\u001a\u0004\b-\u0010)\"\u0004\b.\u0010+R*\u0010\r\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\f8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0011\u00106\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\b5\u0010\u001b¨\u00067"}, m122960d2 = {"Lv/k;", "T", "Lv/q;", "V", "Ln0/d3;", "Lv/z1;", "typeConverter", "initialValue", "initialVelocityVector", "", "lastFrameTimeNanos", "finishedTimeNanos", "", "isRunning", "<init>", "(Lv/z1;Ljava/lang/Object;Lv/q;JJZ)V", "", "toString", "()Ljava/lang/String;", "d", "Lv/z1;", "s", "()Lv/z1;", "<set-?>", "e", "Ln0/i1;", "getValue", "()Ljava/lang/Object;", "E", "(Ljava/lang/Object;)V", "value", PhoneLaunchActivity.TAG, "Lv/q;", "y", "()Lv/q;", "F", "(Lv/q;)V", "velocityVector", "g", "J", "m", "()J", "C", "(J)V", "h", "l", "B", "i", "Z", "A", "()Z", "D", "(Z)V", Defaults.ABLY_VERSION_PARAM, "velocity", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v.k, reason: from toString */
/* loaded from: classes.dex */
public final class AnimationState<T, V extends AbstractC76942q> implements InterfaceC53426d3<T> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76972z1<T, V> typeConverter;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 value;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public V velocityVector;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public long lastFrameTimeNanos;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public long finishedTimeNanos;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public boolean isRunning;

    public AnimationState(@NotNull InterfaceC76972z1<T, V> interfaceC76972z1, T t14, V v14, long j14, long j15, boolean z14) {
        V v15;
        this.typeConverter = interfaceC76972z1;
        this.value = C53513x2.m167685f(t14, null, 2, null);
        this.velocityVector = (v14 == null || (v15 = (V) C76946r.m241085e(v14)) == null) ? (V) C76922l.m241020i(interfaceC76972z1, t14) : v15;
        this.lastFrameTimeNanos = j14;
        this.finishedTimeNanos = j15;
        this.isRunning = z14;
    }

    /* renamed from: A, reason: from getter */
    public final boolean getIsRunning() {
        return this.isRunning;
    }

    /* renamed from: B */
    public final void m240986B(long j14) {
        this.finishedTimeNanos = j14;
    }

    /* renamed from: C */
    public final void m240987C(long j14) {
        this.lastFrameTimeNanos = j14;
    }

    /* renamed from: D */
    public final void m240988D(boolean z14) {
        this.isRunning = z14;
    }

    /* renamed from: E */
    public void m240989E(T t14) {
        this.value.setValue(t14);
    }

    /* renamed from: F */
    public final void m240990F(@NotNull V v14) {
        this.velocityVector = v14;
    }

    @Override // kotlin.InterfaceC53426d3
    public T getValue() {
        return this.value.getValue();
    }

    /* renamed from: l, reason: from getter */
    public final long getFinishedTimeNanos() {
        return this.finishedTimeNanos;
    }

    /* renamed from: m, reason: from getter */
    public final long getLastFrameTimeNanos() {
        return this.lastFrameTimeNanos;
    }

    @NotNull
    /* renamed from: s */
    public final InterfaceC76972z1<T, V> m240993s() {
        return this.typeConverter;
    }

    @NotNull
    public String toString() {
        return "AnimationState(value=" + getValue() + ", velocity=" + m240994v() + ", isRunning=" + this.isRunning + ", lastFrameTimeNanos=" + this.lastFrameTimeNanos + ", finishedTimeNanos=" + this.finishedTimeNanos + ')';
    }

    /* renamed from: v */
    public final T m240994v() {
        return this.typeConverter.mo240840b().invoke(this.velocityVector);
    }

    @NotNull
    /* renamed from: y */
    public final V m240995y() {
        return this.velocityVector;
    }

    public /* synthetic */ AnimationState(InterfaceC76972z1 interfaceC76972z1, Object obj, AbstractC76942q abstractC76942q, long j14, long j15, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC76972z1, obj, (i14 & 4) != 0 ? null : abstractC76942q, (i14 & 8) != 0 ? Long.MIN_VALUE : j14, (i14 & 16) != 0 ? Long.MIN_VALUE : j15, (i14 & 32) != 0 ? false : z14);
    }
}
