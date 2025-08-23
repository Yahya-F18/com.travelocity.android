package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC76942q;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnimationState.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b(\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004B[\b\u0000\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0006\u0010\b\u001a\u00028\u0001\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00028\u0000\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u000b\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010!R+\u0010'\u001a\u00028\u00002\u0006\u0010\"\u001a\u00028\u00008F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b#\u0010\u001c\"\u0004\b%\u0010&R*\u0010.\u001a\u00028\u00012\u0006\u0010\"\u001a\u00028\u00018\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R*\u0010\n\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\t8F@@X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010\u001e\u001a\u0004\b\u001d\u0010 \"\u0004\b/\u00100R*\u00103\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\t8F@@X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010\u001e\u001a\u0004\b\u0019\u0010 \"\u0004\b2\u00100R+\u0010\u000e\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\r8F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b2\u0010$\u001a\u0004\b1\u00104\"\u0004\b5\u00106R\u0011\u00107\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\b(\u0010\u001c¨\u00068"}, m122960d2 = {"Lv/h;", "T", "Lv/q;", "V", "", "initialValue", "Lv/z1;", "typeConverter", "initialVelocityVector", "", "lastFrameTimeNanos", "targetValue", "startTimeNanos", "", "isRunning", "Lkotlin/Function0;", "", "onCancel", "<init>", "(Ljava/lang/Object;Lv/z1;Lv/q;JLjava/lang/Object;JZLkotlin/jvm/functions/Function0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "Lv/z1;", "getTypeConverter", "()Lv/z1;", "b", "Ljava/lang/Object;", "getTargetValue", "()Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "J", "d", "()J", "Lkotlin/jvm/functions/Function0;", "<set-?>", "e", "Ln0/i1;", "l", "(Ljava/lang/Object;)V", "value", PhoneLaunchActivity.TAG, "Lv/q;", "g", "()Lv/q;", "m", "(Lv/q;)V", "velocityVector", "j", "(J)V", "h", "i", "finishedTimeNanos", "()Z", "k", "(Z)V", "velocity", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v.h */
/* loaded from: classes.dex */
public final class C76906h<T, V extends AbstractC76942q> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76972z1<T, V> typeConverter;

    /* renamed from: b, reason: from kotlin metadata */
    public final T targetValue;

    /* renamed from: c, reason: from kotlin metadata */
    public final long startTimeNanos;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onCancel;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 value;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public V velocityVector;

    /* renamed from: g, reason: from kotlin metadata */
    public long lastFrameTimeNanos;

    /* renamed from: h, reason: from kotlin metadata */
    public long finishedTimeNanos = Long.MIN_VALUE;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 isRunning;

    public C76906h(T t14, @NotNull InterfaceC76972z1<T, V> interfaceC76972z1, @NotNull V v14, long j14, T t15, long j15, boolean z14, @NotNull Function0<Unit> function0) {
        this.typeConverter = interfaceC76972z1;
        this.targetValue = t15;
        this.startTimeNanos = j15;
        this.onCancel = function0;
        this.value = C53513x2.m167685f(t14, null, 2, null);
        this.velocityVector = (V) C76946r.m241085e(v14);
        this.lastFrameTimeNanos = j14;
        this.isRunning = C53513x2.m167685f(Boolean.valueOf(z14), null, 2, null);
    }

    /* renamed from: a */
    public final void m240946a() {
        m240956k(false);
        this.onCancel.invoke();
    }

    /* renamed from: b, reason: from getter */
    public final long getFinishedTimeNanos() {
        return this.finishedTimeNanos;
    }

    /* renamed from: c, reason: from getter */
    public final long getLastFrameTimeNanos() {
        return this.lastFrameTimeNanos;
    }

    /* renamed from: d, reason: from getter */
    public final long getStartTimeNanos() {
        return this.startTimeNanos;
    }

    /* renamed from: e */
    public final T m240950e() {
        return this.value.getValue();
    }

    /* renamed from: f */
    public final T m240951f() {
        return this.typeConverter.mo240840b().invoke(this.velocityVector);
    }

    @NotNull
    /* renamed from: g */
    public final V m240952g() {
        return this.velocityVector;
    }

    /* renamed from: h */
    public final boolean m240953h() {
        return ((Boolean) this.isRunning.getValue()).booleanValue();
    }

    /* renamed from: i */
    public final void m240954i(long j14) {
        this.finishedTimeNanos = j14;
    }

    /* renamed from: j */
    public final void m240955j(long j14) {
        this.lastFrameTimeNanos = j14;
    }

    /* renamed from: k */
    public final void m240956k(boolean z14) {
        this.isRunning.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: l */
    public final void m240957l(T t14) {
        this.value.setValue(t14);
    }

    /* renamed from: m */
    public final void m240958m(@NotNull V v14) {
        this.velocityVector = v14;
    }
}
