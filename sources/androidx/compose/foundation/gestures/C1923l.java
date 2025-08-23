package androidx.compose.foundation.gestures;

import androidx.compose.p019ui.InterfaceC3250i;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.concurrent.CancellationException;
import kotlin.AnimationState;
import kotlin.C76906h;
import kotlin.C76922l;
import kotlin.C76926m;
import kotlin.C76954t1;
import kotlin.InterfaceC76970z;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: Scrollable.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\u000b\u001a\u00020\u0003*\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u000b\u0010\fR(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\"\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Landroidx/compose/foundation/gestures/l;", "Landroidx/compose/foundation/gestures/z;", "Lv/z;", "", "flingDecay", "Landroidx/compose/ui/i;", "motionDurationScale", "<init>", "(Lv/z;Landroidx/compose/ui/i;)V", "Landroidx/compose/foundation/gestures/h0;", "initialVelocity", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/gestures/h0;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lv/z;", "d", "()Lv/z;", PhoneLaunchActivity.TAG, "(Lv/z;)V", "b", "Landroidx/compose/ui/i;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "e", "()I", "g", "(I)V", "lastAnimationCycleCount", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.gestures.l */
/* loaded from: classes.dex */
public final class C1923l implements InterfaceC1951z {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public InterfaceC76970z<Float> flingDecay;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3250i motionDurationScale;

    /* renamed from: c, reason: from kotlin metadata */
    public int lastAnimationCycleCount;

    /* compiled from: Scrollable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)F"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2", m123675f = "Scrollable.kt", m123676l = {893}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.l$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Float>, Object> {

        /* renamed from: d */
        public Object f9396d;

        /* renamed from: e */
        public Object f9397e;

        /* renamed from: f */
        public int f9398f;

        /* renamed from: g */
        public final /* synthetic */ float f9399g;

        /* renamed from: h */
        public final /* synthetic */ C1923l f9400h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC1916h0 f9401i;

        /* compiled from: Scrollable.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lv/h;", "", "Lv/m;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/h;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.gestures.l$a$a, reason: collision with other inner class name */
        public static final class C89076a extends Lambda implements Function1<C76906h<Float, C76926m>, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Ref.FloatRef f9402d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC1916h0 f9403e;

            /* renamed from: f */
            public final /* synthetic */ Ref.FloatRef f9404f;

            /* renamed from: g */
            public final /* synthetic */ C1923l f9405g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89076a(Ref.FloatRef floatRef, InterfaceC1916h0 interfaceC1916h0, Ref.FloatRef floatRef2, C1923l c1923l) {
                super(1);
                this.f9402d = floatRef;
                this.f9403e = interfaceC1916h0;
                this.f9404f = floatRef2;
                this.f9405g = c1923l;
            }

            /* renamed from: a */
            public final void m6947a(@NotNull C76906h<Float, C76926m> c76906h) {
                float fFloatValue = c76906h.m240950e().floatValue() - this.f9402d.f160325d;
                float fMo6809a = this.f9403e.mo6809a(fFloatValue);
                this.f9402d.f160325d = c76906h.m240950e().floatValue();
                this.f9404f.f160325d = c76906h.m240951f().floatValue();
                if (Math.abs(fFloatValue - fMo6809a) > 0.5f) {
                    c76906h.m240946a();
                }
                C1923l c1923l = this.f9405g;
                c1923l.m6946g(c1923l.getLastAnimationCycleCount() + 1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C76906h<Float, C76926m> c76906h) {
                m6947a(c76906h);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f14, C1923l c1923l, InterfaceC1916h0 interfaceC1916h0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f9399g = f14;
            this.f9400h = c1923l;
            this.f9401i = interfaceC1916h0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new a(this.f9399g, this.f9400h, this.f9401i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            float f14;
            AnimationState animationState;
            Ref.FloatRef floatRef;
            InterfaceC76970z<Float> interfaceC76970zM6943d;
            C89076a c89076a;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9398f;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (Math.abs(this.f9399g) > 1.0f) {
                    Ref.FloatRef floatRef2 = new Ref.FloatRef();
                    floatRef2.f160325d = this.f9399g;
                    Ref.FloatRef floatRef3 = new Ref.FloatRef();
                    AnimationState animationStateM241014c = C76922l.m241014c(0.0f, this.f9399g, 0L, 0L, false, 28, null);
                    try {
                        interfaceC76970zM6943d = this.f9400h.m6943d();
                        c89076a = new C89076a(floatRef3, this.f9401i, floatRef2, this.f9400h);
                        this.f9396d = floatRef2;
                        this.f9397e = animationStateM241014c;
                        this.f9398f = 1;
                        animationState = animationStateM241014c;
                        try {
                        } catch (CancellationException unused) {
                            floatRef = floatRef2;
                            floatRef.f160325d = ((Number) animationState.m240994v()).floatValue();
                            f14 = floatRef.f160325d;
                            return Boxing.m123671c(f14);
                        }
                    } catch (CancellationException unused2) {
                        animationState = animationStateM241014c;
                    }
                    if (C76954t1.m241111h(animationState, interfaceC76970zM6943d, false, c89076a, this, 2, null) == objM68194g) {
                        return objM68194g;
                    }
                    floatRef = floatRef2;
                    f14 = floatRef.f160325d;
                } else {
                    f14 = this.f9399g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                animationState = (AnimationState) this.f9397e;
                floatRef = (Ref.FloatRef) this.f9396d;
                try {
                    ResultKt.m122984b(obj);
                } catch (CancellationException unused3) {
                    floatRef.f160325d = ((Number) animationState.m240994v()).floatValue();
                    f14 = floatRef.f160325d;
                    return Boxing.m123671c(f14);
                }
                f14 = floatRef.f160325d;
            }
            return Boxing.m123671c(f14);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Float> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C1923l(@NotNull InterfaceC76970z<Float> interfaceC76970z, @NotNull InterfaceC3250i interfaceC3250i) {
        this.flingDecay = interfaceC76970z;
        this.motionDurationScale = interfaceC3250i;
    }

    @Override // androidx.compose.foundation.gestures.InterfaceC1951z
    /* renamed from: a */
    public Object mo6942a(@NotNull InterfaceC1916h0 interfaceC1916h0, float f14, @NotNull Continuation<? super Float> continuation) {
        this.lastAnimationCycleCount = 0;
        return C84078i.m264606g(this.motionDurationScale, new a(f14, this, interfaceC1916h0, null), continuation);
    }

    @NotNull
    /* renamed from: d */
    public final InterfaceC76970z<Float> m6943d() {
        return this.flingDecay;
    }

    /* renamed from: e, reason: from getter */
    public final int getLastAnimationCycleCount() {
        return this.lastAnimationCycleCount;
    }

    /* renamed from: f */
    public final void m6945f(@NotNull InterfaceC76970z<Float> interfaceC76970z) {
        this.flingDecay = interfaceC76970z;
    }

    /* renamed from: g */
    public final void m6946g(int i14) {
        this.lastAnimationCycleCount = i14;
    }

    public /* synthetic */ C1923l(InterfaceC76970z interfaceC76970z, InterfaceC3250i interfaceC3250i, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC76970z, (i14 & 2) != 0 ? C1922k0.m6933e() : interfaceC3250i);
    }
}
