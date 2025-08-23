package p804z9;

import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.InterfaceC3048a;
import com.airbnb.lottie.C8619h;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p315ia.C33944h;
import xv3.InterfaceC84103o0;

/* compiled from: animateLottieCompositionAsState.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001au\u0010\u0011\u001a\u00020\u00102\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/airbnb/lottie/h;", "composition", "", "isPlaying", "restartOnPlay", "reverseOnRepeat", "Lz9/h;", "clipSpec", "", "speed", "", "iterations", "Lz9/g;", "cancellationBehavior", "ignoreSystemAnimatorScale", "useCompositionFrameRate", "Lz9/f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcom/airbnb/lottie/h;ZZZLz9/h;FILz9/g;ZZLandroidx/compose/runtime/a;II)Lz9/f;", "lottie-compose_release"}, m122961k = 2, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: z9.a */
/* loaded from: classes12.dex */
public final class C86932a {

    /* compiled from: animateLottieCompositionAsState.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.airbnb.lottie.compose.AnimateLottieCompositionAsStateKt$animateLottieCompositionAsState$3", m123675f = "animateLottieCompositionAsState.kt", m123676l = {73, 78}, m123677m = "invokeSuspend")
    /* renamed from: z9.a$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f358946d;

        /* renamed from: e */
        public final /* synthetic */ boolean f358947e;

        /* renamed from: f */
        public final /* synthetic */ boolean f358948f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC86933b f358949g;

        /* renamed from: h */
        public final /* synthetic */ C8619h f358950h;

        /* renamed from: i */
        public final /* synthetic */ int f358951i;

        /* renamed from: j */
        public final /* synthetic */ boolean f358952j;

        /* renamed from: k */
        public final /* synthetic */ float f358953k;

        /* renamed from: l */
        public final /* synthetic */ AbstractC86939h f358954l;

        /* renamed from: m */
        public final /* synthetic */ EnumC86938g f358955m;

        /* renamed from: n */
        public final /* synthetic */ boolean f358956n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f358957o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z14, boolean z15, InterfaceC86933b interfaceC86933b, C8619h c8619h, int i14, boolean z16, float f14, AbstractC86939h abstractC86939h, EnumC86938g enumC86938g, boolean z17, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f358947e = z14;
            this.f358948f = z15;
            this.f358949g = interfaceC86933b;
            this.f358950h = c8619h;
            this.f358951i = i14;
            this.f358952j = z16;
            this.f358953k = f14;
            this.f358954l = abstractC86939h;
            this.f358955m = enumC86938g;
            this.f358956n = z17;
            this.f358957o = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new a(this.f358947e, this.f358948f, this.f358949g, this.f358950h, this.f358951i, this.f358952j, this.f358953k, this.f358954l, this.f358955m, this.f358956n, this.f358957o, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x006d, code lost:
        
            if (p804z9.InterfaceC86933b.a.m272783a(r0, r2, 0, r3, r4, r5, r6, r7, false, r9, false, r11, r16, 514, null) == r15) goto L25;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r17) {
            /*
                r16 = this;
                r12 = r16
                java.lang.Object r15 = du3.C23268a.m68194g()
                int r0 = r12.f358946d
                r1 = 2
                r2 = 1
                if (r0 == 0) goto L20
                if (r0 == r2) goto L1c
                if (r0 != r1) goto L14
                kotlin.ResultKt.m122984b(r17)
                goto L70
            L14:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L1c:
                kotlin.ResultKt.m122984b(r17)
                goto L3e
            L20:
                kotlin.ResultKt.m122984b(r17)
                boolean r0 = r12.f358947e
                if (r0 == 0) goto L3e
                n0.i1<java.lang.Boolean> r0 = r12.f358957o
                boolean r0 = p804z9.C86932a.m272776a(r0)
                if (r0 != 0) goto L3e
                boolean r0 = r12.f358948f
                if (r0 == 0) goto L3e
                z9.b r0 = r12.f358949g
                r12.f358946d = r2
                java.lang.Object r0 = p804z9.C86935d.m272832e(r0, r12)
                if (r0 != r15) goto L3e
                goto L6f
            L3e:
                n0.i1<java.lang.Boolean> r0 = r12.f358957o
                boolean r2 = r12.f358947e
                p804z9.C86932a.m272777b(r0, r2)
                boolean r0 = r12.f358947e
                if (r0 != 0) goto L4c
                kotlin.Unit r0 = kotlin.Unit.f159932a
                return r0
            L4c:
                z9.b r0 = r12.f358949g
                com.airbnb.lottie.h r2 = r12.f358950h
                int r3 = r12.f358951i
                boolean r4 = r12.f358952j
                float r5 = r12.f358953k
                z9.h r6 = r12.f358954l
                float r7 = r0.mo272821n()
                z9.g r9 = r12.f358955m
                boolean r11 = r12.f358956n
                r12.f358946d = r1
                r1 = r2
                r2 = 0
                r8 = 0
                r10 = 0
                r13 = 514(0x202, float:7.2E-43)
                r14 = 0
                java.lang.Object r0 = p804z9.InterfaceC86933b.a.m272783a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
                if (r0 != r15) goto L70
            L6f:
                return r15
            L70:
                kotlin.Unit r0 = kotlin.Unit.f159932a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: p804z9.C86932a.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    @NotNull
    /* renamed from: c */
    public static final InterfaceC86937f m272778c(C8619h c8619h, boolean z14, boolean z15, boolean z16, AbstractC86939h abstractC86939h, float f14, int i14, EnumC86938g enumC86938g, boolean z17, boolean z18, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        interfaceC3048a.mo12197N(-180607681);
        boolean z19 = (i16 & 2) != 0 ? true : z14;
        boolean z24 = (i16 & 4) != 0 ? true : z15;
        boolean z25 = (i16 & 8) != 0 ? false : z16;
        AbstractC86939h abstractC86939h2 = (i16 & 16) != 0 ? null : abstractC86939h;
        float fM101009f = (i16 & 32) != 0 ? 1.0f : f14;
        int i17 = (i16 & 64) != 0 ? 1 : i14;
        EnumC86938g enumC86938g2 = (i16 & 128) != 0 ? EnumC86938g.Immediately : enumC86938g;
        boolean z26 = (i16 & 256) != 0 ? false : z17;
        boolean z27 = (i16 & 512) != 0 ? false : z18;
        if (i17 <= 0) {
            throw new IllegalArgumentException(("Iterations must be a positive number (" + i17 + ").").toString());
        }
        if (Float.isInfinite(fM101009f) || Float.isNaN(fM101009f)) {
            throw new IllegalArgumentException(("Speed must be a finite number. It is " + fM101009f + '.').toString());
        }
        InterfaceC86933b interfaceC86933bM272831d = C86935d.m272831d(interfaceC3048a, 0);
        interfaceC3048a.mo12197N(-3687241);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C53513x2.m167685f(Boolean.valueOf(z19), null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12221Z();
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12197N(-180606834);
        if (!z26) {
            fM101009f /= C33944h.m101009f((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
        }
        float f15 = fM101009f;
        interfaceC3048a.mo12221Z();
        C90423g0.m167428h(new Object[]{c8619h, Boolean.valueOf(z19), abstractC86939h2, Float.valueOf(f15), Integer.valueOf(i17)}, new a(z19, z24, interfaceC86933bM272831d, c8619h, i17, z25, f15, abstractC86939h2, enumC86938g2, z27, interfaceC53449i1, null), interfaceC3048a, 8);
        interfaceC3048a.mo12221Z();
        return interfaceC86933bM272831d;
    }

    /* renamed from: d */
    public static final boolean m272779d(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: e */
    public static final void m272780e(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }
}
