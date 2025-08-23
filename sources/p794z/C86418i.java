package p794z;

import androidx.compose.animation.C1851z0;
import androidx.compose.foundation.gestures.InterfaceC1916h0;
import androidx.compose.foundation.gestures.InterfaceC1936r0;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import kotlin.C76906h;
import kotlin.C76914j;
import kotlin.C76926m;
import kotlin.InterfaceC76910i;
import kotlin.InterfaceC76970z;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;

/* compiled from: SnapFlingBehavior.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a1\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001ag\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u0018*\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00032\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u000f2!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00160\u0012H\u0082@¢\u0006\u0004\b\u0019\u0010\u001a\u001am\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u0018*\u00020\f2\u0006\u0010\u001b\u001a\u00020\u00032\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u001c2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00160\u0012H\u0082@¢\u0006\u0004\b\u001e\u0010\u001f\u001au\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u0018*\u00020\f2\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00032\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u001c2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00160\u0012H\u0082@¢\u0006\u0004\b\"\u0010#\u001a\u001b\u0010%\u001a\u00020\u0003*\u00020\u00032\u0006\u0010$\u001a\u00020\u0003H\u0002¢\u0006\u0004\b%\u0010&\u001a*\u0010+\u001a\u00020\u00032\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\b+\u0010,\"\u001a\u00102\u001a\u00020-8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00063"}, m122960d2 = {"Lz/j;", "snapLayoutInfoProvider", "Lv/z;", "", "decayAnimationSpec", "Lv/i;", "snapAnimationSpec", "Landroidx/compose/foundation/gestures/r0;", "o", "(Lz/j;Lv/z;Lv/i;)Landroidx/compose/foundation/gestures/r0;", "n", "(Lz/j;Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/gestures/r0;", "Landroidx/compose/foundation/gestures/h0;", "initialTargetOffset", "initialVelocity", "Lz/b;", "Lv/m;", DialogElement.JSON_PROPERTY_ANIMATION, "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "delta", "", "onAnimationStep", "Lz/a;", "i", "(Landroidx/compose/foundation/gestures/h0;FFLz/b;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "targetOffset", "Lv/k;", "animationState", PhoneLaunchActivity.TAG, "(Landroidx/compose/foundation/gestures/h0;FLv/k;Lv/z;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelOffset", "animationSpec", "h", "(Landroidx/compose/foundation/gestures/h0;FFLv/k;Lv/i;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "target", "l", "(FF)F", "Lz/d;", "snappingOffset", "lowerBound", "upperBound", "j", "(IFF)F", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "m", "()F", "MinFlingVelocityDp", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: z.i */
/* loaded from: classes.dex */
public final class C86418i {

    /* renamed from: a */
    public static final float f356641a = C42759h.m134762p(400);

    /* compiled from: SnapFlingBehavior.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt", m123675f = "SnapFlingBehavior.kt", m123676l = {334}, m123677m = "animateDecay")
    /* renamed from: z.i$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public float f356642d;

        /* renamed from: e */
        public Object f356643e;

        /* renamed from: f */
        public Object f356644f;

        /* renamed from: g */
        public /* synthetic */ Object f356645g;

        /* renamed from: h */
        public int f356646h;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f356645g = obj;
            this.f356646h |= Integer.MIN_VALUE;
            return C86418i.m271197f(null, 0.0f, null, null, null, this);
        }
    }

    /* compiled from: SnapFlingBehavior.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lv/h;", "", "Lv/m;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/h;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: z.i$b */
    public static final class b extends Lambda implements Function1<C76906h<Float, C76926m>, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f356647d;

        /* renamed from: e */
        public final /* synthetic */ Ref.FloatRef f356648e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC1916h0 f356649f;

        /* renamed from: g */
        public final /* synthetic */ Function1<Float, Unit> f356650g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(float f14, Ref.FloatRef floatRef, InterfaceC1916h0 interfaceC1916h0, Function1<? super Float, Unit> function1) {
            super(1);
            this.f356647d = f14;
            this.f356648e = floatRef;
            this.f356649f = interfaceC1916h0;
            this.f356650g = function1;
        }

        /* renamed from: a */
        public final void m271207a(@NotNull C76906h<Float, C76926m> c76906h) {
            if (Math.abs(c76906h.m240950e().floatValue()) < Math.abs(this.f356647d)) {
                C86418i.m271198g(c76906h, this.f356649f, this.f356650g, c76906h.m240950e().floatValue() - this.f356648e.f160325d);
                this.f356648e.f160325d = c76906h.m240950e().floatValue();
                return;
            }
            float fM271203l = C86418i.m271203l(c76906h.m240950e().floatValue(), this.f356647d);
            C86418i.m271198g(c76906h, this.f356649f, this.f356650g, fM271203l - this.f356648e.f160325d);
            c76906h.m240946a();
            this.f356648e.f160325d = fM271203l;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C76906h<Float, C76926m> c76906h) {
            m271207a(c76906h);
            return Unit.f159932a;
        }
    }

    /* compiled from: SnapFlingBehavior.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt", m123675f = "SnapFlingBehavior.kt", m123676l = {379}, m123677m = "animateWithTarget")
    /* renamed from: z.i$c */
    public static final class c extends ContinuationImpl {

        /* renamed from: d */
        public float f356651d;

        /* renamed from: e */
        public float f356652e;

        /* renamed from: f */
        public Object f356653f;

        /* renamed from: g */
        public Object f356654g;

        /* renamed from: h */
        public /* synthetic */ Object f356655h;

        /* renamed from: i */
        public int f356656i;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f356655h = obj;
            this.f356656i |= Integer.MIN_VALUE;
            return C86418i.m271199h(null, 0.0f, 0.0f, null, null, null, this);
        }
    }

    /* compiled from: SnapFlingBehavior.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lv/h;", "", "Lv/m;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/h;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: z.i$d */
    public static final class d extends Lambda implements Function1<C76906h<Float, C76926m>, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f356657d;

        /* renamed from: e */
        public final /* synthetic */ Ref.FloatRef f356658e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC1916h0 f356659f;

        /* renamed from: g */
        public final /* synthetic */ Function1<Float, Unit> f356660g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(float f14, Ref.FloatRef floatRef, InterfaceC1916h0 interfaceC1916h0, Function1<? super Float, Unit> function1) {
            super(1);
            this.f356657d = f14;
            this.f356658e = floatRef;
            this.f356659f = interfaceC1916h0;
            this.f356660g = function1;
        }

        /* renamed from: a */
        public final void m271208a(@NotNull C76906h<Float, C76926m> c76906h) {
            float fM271203l = C86418i.m271203l(c76906h.m240950e().floatValue(), this.f356657d);
            float f14 = fM271203l - this.f356658e.f160325d;
            float fMo6809a = this.f356659f.mo6809a(f14);
            this.f356660g.invoke(Float.valueOf(fMo6809a));
            if (Math.abs(f14 - fMo6809a) > 0.5f || fM271203l != c76906h.m240950e().floatValue()) {
                c76906h.m240946a();
            }
            this.f356658e.f160325d += fMo6809a;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C76906h<Float, C76926m> c76906h) {
            m271208a(c76906h);
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m271197f(androidx.compose.foundation.gestures.InterfaceC1916h0 r5, float r6, kotlin.AnimationState<java.lang.Float, kotlin.C76926m> r7, kotlin.InterfaceC76970z<java.lang.Float> r8, kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r9, kotlin.coroutines.Continuation<? super p794z.C86410a<java.lang.Float, kotlin.C76926m>> r10) {
        /*
            boolean r0 = r10 instanceof p794z.C86418i.a
            if (r0 == 0) goto L13
            r0 = r10
            z.i$a r0 = (p794z.C86418i.a) r0
            int r1 = r0.f356646h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f356646h = r1
            goto L18
        L13:
            z.i$a r0 = new z.i$a
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f356645g
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f356646h
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            float r6 = r0.f356642d
            java.lang.Object r5 = r0.f356644f
            kotlin.jvm.internal.Ref$FloatRef r5 = (kotlin.jvm.internal.Ref.FloatRef) r5
            java.lang.Object r7 = r0.f356643e
            v.k r7 = (kotlin.AnimationState) r7
            kotlin.ResultKt.m122984b(r10)
            goto L6b
        L33:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3b:
            kotlin.ResultKt.m122984b(r10)
            kotlin.jvm.internal.Ref$FloatRef r10 = new kotlin.jvm.internal.Ref$FloatRef
            r10.<init>()
            java.lang.Object r2 = r7.m240994v()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L54
            r2 = r3
            goto L55
        L54:
            r2 = 0
        L55:
            r2 = r2 ^ r3
            z.i$b r4 = new z.i$b
            r4.<init>(r6, r10, r5, r9)
            r0.f356643e = r7
            r0.f356644f = r10
            r0.f356642d = r6
            r0.f356646h = r3
            java.lang.Object r5 = kotlin.C76954t1.m241110g(r7, r8, r2, r4, r0)
            if (r5 != r1) goto L6a
            return r1
        L6a:
            r5 = r10
        L6b:
            z.a r8 = new z.a
            float r5 = r5.f160325d
            float r6 = r6 - r5
            java.lang.Float r5 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r6)
            r8.<init>(r5, r7)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p794z.C86418i.m271197f(androidx.compose.foundation.gestures.h0, float, v.k, v.z, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: g */
    public static final void m271198g(C76906h<Float, C76926m> c76906h, InterfaceC1916h0 interfaceC1916h0, Function1<? super Float, Unit> function1, float f14) {
        float fMo6809a = interfaceC1916h0.mo6809a(f14);
        function1.invoke(Float.valueOf(fMo6809a));
        if (Math.abs(f14 - fMo6809a) > 0.5f) {
            c76906h.m240946a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m271199h(androidx.compose.foundation.gestures.InterfaceC1916h0 r20, float r21, float r22, kotlin.AnimationState<java.lang.Float, kotlin.C76926m> r23, kotlin.InterfaceC76910i<java.lang.Float> r24, kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r25, kotlin.coroutines.Continuation<? super p794z.C86410a<java.lang.Float, kotlin.C76926m>> r26) {
        /*
            r0 = r26
            boolean r1 = r0 instanceof p794z.C86418i.c
            if (r1 == 0) goto L16
            r1 = r0
            z.i$c r1 = (p794z.C86418i.c) r1
            int r2 = r1.f356656i
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.f356656i = r2
        L14:
            r7 = r1
            goto L1c
        L16:
            z.i$c r1 = new z.i$c
            r1.<init>(r0)
            goto L14
        L1c:
            java.lang.Object r0 = r7.f356655h
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r7.f356656i
            r3 = 1
            if (r2 == 0) goto L43
            if (r2 != r3) goto L3b
            float r1 = r7.f356652e
            float r2 = r7.f356651d
            java.lang.Object r3 = r7.f356654g
            kotlin.jvm.internal.Ref$FloatRef r3 = (kotlin.jvm.internal.Ref.FloatRef) r3
            java.lang.Object r4 = r7.f356653f
            v.k r4 = (kotlin.AnimationState) r4
            kotlin.ResultKt.m122984b(r0)
            r9 = r2
            r10 = r4
            goto L95
        L3b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L43:
            kotlin.ResultKt.m122984b(r0)
            kotlin.jvm.internal.Ref$FloatRef r0 = new kotlin.jvm.internal.Ref$FloatRef
            r0.<init>()
            java.lang.Object r2 = r23.m240994v()
            java.lang.Number r2 = (java.lang.Number) r2
            float r8 = r2.floatValue()
            java.lang.Float r2 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r21)
            java.lang.Object r4 = r23.m240994v()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L6a
            r4 = r3
            goto L6b
        L6a:
            r4 = 0
        L6b:
            r5 = r4 ^ 1
            z.i$d r6 = new z.i$d
            r4 = r20
            r9 = r22
            r10 = r25
            r6.<init>(r9, r0, r4, r10)
            r4 = r23
            r7.f356653f = r4
            r7.f356654g = r0
            r9 = r21
            r7.f356651d = r9
            r7.f356652e = r8
            r7.f356656i = r3
            r3 = r2
            r2 = r4
            r4 = r24
            java.lang.Object r3 = kotlin.C76954t1.m241112i(r2, r3, r4, r5, r6, r7)
            if (r3 != r1) goto L91
            return r1
        L91:
            r10 = r23
            r3 = r0
            r1 = r8
        L95:
            java.lang.Object r0 = r10.m240994v()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r12 = m271203l(r0, r1)
            z.a r0 = new z.a
            float r1 = r3.f160325d
            float r9 = r9 - r1
            java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r9)
            r18 = 29
            r19 = 0
            r11 = 0
            r13 = 0
            r15 = 0
            r17 = 0
            v.k r2 = kotlin.C76922l.m241018g(r10, r11, r12, r13, r15, r17, r18, r19)
            r0.<init>(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p794z.C86418i.m271199h(androidx.compose.foundation.gestures.h0, float, float, v.k, v.i, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: i */
    public static final Object m271200i(InterfaceC1916h0 interfaceC1916h0, float f14, float f15, InterfaceC86411b<Float, C76926m> interfaceC86411b, Function1<? super Float, Unit> function1, Continuation<? super C86410a<Float, C76926m>> continuation) {
        return interfaceC86411b.mo271151a(interfaceC1916h0, Boxing.m123671c(f14), Boxing.m123671c(f15), function1, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final float m271201j(int r3, float r4, float r5) {
        /*
            z.d$a r0 = p794z.C86413d.INSTANCE
            int r1 = r0.m271158a()
            boolean r1 = p794z.C86413d.m271157e(r3, r1)
            r2 = 0
            if (r1 == 0) goto L1a
            float r3 = java.lang.Math.abs(r5)
            float r0 = java.lang.Math.abs(r4)
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 > 0) goto L32
            goto L24
        L1a:
            int r1 = r0.m271159b()
            boolean r1 = p794z.C86413d.m271157e(r3, r1)
            if (r1 == 0) goto L26
        L24:
            r4 = r5
            goto L32
        L26:
            int r5 = r0.m271160c()
            boolean r3 = p794z.C86413d.m271157e(r3, r5)
            if (r3 == 0) goto L31
            goto L32
        L31:
            r4 = r2
        L32:
            boolean r3 = m271202k(r4)
            if (r3 == 0) goto L39
            return r4
        L39:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p794z.C86418i.m271201j(int, float, float):float");
    }

    /* renamed from: k */
    public static final boolean m271202k(float f14) {
        return (f14 == Float.POSITIVE_INFINITY || f14 == Float.NEGATIVE_INFINITY) ? false : true;
    }

    /* renamed from: l */
    public static final float m271203l(float f14, float f15) {
        if (f15 == 0.0f) {
            return 0.0f;
        }
        return f15 > 0.0f ? C41123b.m123973k(f14, f15) : C41123b.m123968f(f14, f15);
    }

    /* renamed from: m */
    public static final float m271204m() {
        return f356641a;
    }

    @NotNull
    /* renamed from: n */
    public static final InterfaceC1936r0 m271205n(@NotNull InterfaceC86419j interfaceC86419j, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1921733134, i14, -1, "androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior (SnapFlingBehavior.kt:256)");
        }
        Object obj = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        InterfaceC76970z interfaceC76970zM6638b = C1851z0.m6638b(interfaceC3048a, 0);
        boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC76970zM6638b) | ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(interfaceC86419j)) || (i14 & 6) == 4) | interfaceC3048a.mo12268t(obj);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = m271206o(interfaceC86419j, interfaceC76970zM6638b, C76914j.m240972l(0.0f, 400.0f, null, 5, null));
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC1936r0 interfaceC1936r0 = (InterfaceC1936r0) objMo12199O;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC1936r0;
    }

    @NotNull
    /* renamed from: o */
    public static final InterfaceC1936r0 m271206o(@NotNull InterfaceC86419j interfaceC86419j, @NotNull InterfaceC76970z<Float> interfaceC76970z, @NotNull InterfaceC76910i<Float> interfaceC76910i) {
        return new C86417h(interfaceC86419j, interfaceC76970z, interfaceC76910i);
    }
}
