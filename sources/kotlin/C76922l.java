package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnimationState.kt */
@Metadata(m122959d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u001am\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00028\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00018\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f\u001a[\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u0003*\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u00032\b\b\u0002\u0010\u0004\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011\u001aI\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u00032\u0006\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015\u001ak\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00012\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00162\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0019\u001a5\u0010\u001a\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00162\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"T", "Lv/q;", "V", "Lv/k;", "value", "velocityVector", "", "lastFrameTimeNanos", "finishedTimeNanos", "", "isRunning", PhoneLaunchActivity.TAG, "(Lv/k;Ljava/lang/Object;Lv/q;JJZ)Lv/k;", "", "Lv/m;", "velocity", "e", "(Lv/k;FFJJZ)Lv/k;", "initialValue", "initialVelocity", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FFJJZ)Lv/k;", "Lv/z1;", "typeConverter", "b", "(Lv/z1;Ljava/lang/Object;Ljava/lang/Object;JJZ)Lv/k;", "i", "(Lv/z1;Ljava/lang/Object;)Lv/q;", "animation-core_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v.l */
/* loaded from: classes.dex */
public final class C76922l {
    @NotNull
    /* renamed from: a */
    public static final AnimationState<Float, C76926m> m241012a(float f14, float f15, long j14, long j15, boolean z14) {
        return new AnimationState<>(C76885b2.m240862e(FloatCompanionObject.f160314a), Float.valueOf(f14), C76946r.m241081a(f15), j14, j15, z14);
    }

    @NotNull
    /* renamed from: b */
    public static final <T, V extends AbstractC76942q> AnimationState<T, V> m241013b(@NotNull InterfaceC76972z1<T, V> interfaceC76972z1, T t14, T t15, long j14, long j15, boolean z14) {
        return new AnimationState<>(interfaceC76972z1, t14, interfaceC76972z1.mo240839a().invoke(t15), j14, j15, z14);
    }

    /* renamed from: c */
    public static /* synthetic */ AnimationState m241014c(float f14, float f15, long j14, long j15, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            f15 = 0.0f;
        }
        if ((i14 & 4) != 0) {
            j14 = Long.MIN_VALUE;
        }
        if ((i14 & 8) != 0) {
            j15 = Long.MIN_VALUE;
        }
        if ((i14 & 16) != 0) {
            z14 = false;
        }
        return m241012a(f14, f15, j14, j15, z14);
    }

    /* renamed from: d */
    public static /* synthetic */ AnimationState m241015d(InterfaceC76972z1 interfaceC76972z1, Object obj, Object obj2, long j14, long j15, boolean z14, int i14, Object obj3) {
        if ((i14 & 8) != 0) {
            j14 = Long.MIN_VALUE;
        }
        if ((i14 & 16) != 0) {
            j15 = Long.MIN_VALUE;
        }
        if ((i14 & 32) != 0) {
            z14 = false;
        }
        return m241013b(interfaceC76972z1, obj, obj2, j14, j15, z14);
    }

    @NotNull
    /* renamed from: e */
    public static final AnimationState<Float, C76926m> m241016e(@NotNull AnimationState<Float, C76926m> c76918k, float f14, float f15, long j14, long j15, boolean z14) {
        return new AnimationState<>(c76918k.m240993s(), Float.valueOf(f14), C76946r.m241081a(f15), j14, j15, z14);
    }

    @NotNull
    /* renamed from: f */
    public static final <T, V extends AbstractC76942q> AnimationState<T, V> m241017f(@NotNull AnimationState<T, V> c76918k, T t14, V v14, long j14, long j15, boolean z14) {
        return new AnimationState<>(c76918k.m240993s(), t14, v14, j14, j15, z14);
    }

    /* renamed from: g */
    public static /* synthetic */ AnimationState m241018g(AnimationState c76918k, float f14, float f15, long j14, long j15, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = ((Number) c76918k.getValue()).floatValue();
        }
        if ((i14 & 2) != 0) {
            f15 = ((C76926m) c76918k.m240995y()).getValue();
        }
        if ((i14 & 4) != 0) {
            j14 = c76918k.getLastFrameTimeNanos();
        }
        if ((i14 & 8) != 0) {
            j15 = c76918k.getFinishedTimeNanos();
        }
        if ((i14 & 16) != 0) {
            z14 = c76918k.getIsRunning();
        }
        boolean z15 = z14;
        long j16 = j15;
        return m241016e(c76918k, f14, f15, j14, j16, z15);
    }

    /* renamed from: h */
    public static /* synthetic */ AnimationState m241019h(AnimationState c76918k, Object obj, AbstractC76942q abstractC76942q, long j14, long j15, boolean z14, int i14, Object obj2) {
        if ((i14 & 1) != 0) {
            obj = c76918k.getValue();
        }
        if ((i14 & 2) != 0) {
            abstractC76942q = C76946r.m241085e(c76918k.m240995y());
        }
        if ((i14 & 4) != 0) {
            j14 = c76918k.getLastFrameTimeNanos();
        }
        if ((i14 & 8) != 0) {
            j15 = c76918k.getFinishedTimeNanos();
        }
        if ((i14 & 16) != 0) {
            z14 = c76918k.getIsRunning();
        }
        boolean z15 = z14;
        long j16 = j15;
        return m241017f(c76918k, obj, abstractC76942q, j14, j16, z15);
    }

    @NotNull
    /* renamed from: i */
    public static final <T, V extends AbstractC76942q> V m241020i(@NotNull InterfaceC76972z1<T, V> interfaceC76972z1, T t14) {
        V vInvoke = interfaceC76972z1.mo240839a().invoke(t14);
        vInvoke.mo241035d();
        return vInvoke;
    }
}
