package kotlin;

import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material.C2801r1;
import androidx.compose.material.C2811s2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3088p;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18522g;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C76878a;
import kotlin.C76882b;
import kotlin.C76926m;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ob3.C57260b;
import org.jetbrains.annotations.NotNull;
import p002a0.C0015k;
import p002a0.C0019o;
import p002a0.InterfaceC0016l;
import p275h1.AbstractC31158c;
import p396l2.C42759h;
import p607t1.C71330i;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: EGDSTextInputSwapper.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aM\u0010\t\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u00052\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\u0007¢\u0006\u0004\b\t\u0010\n\u001a-\u0010\r\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a7\u0010\u0015\u001a\u00020\u0003*\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00102\u0006\u0010\u0014\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u000f\u0010\u0018\u001a\u00020\u0017H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a9\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001a2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00102\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e²\u0006\f\u0010\u0014\u001a\u00020\u00008\nX\u008a\u0084\u0002²\u0006\f\u0010\u0014\u001a\u00020\u00008\nX\u008a\u0084\u0002"}, m122960d2 = {"", "verticalOrientation", "Lkotlin/Function0;", "", "onSwapperClick", "Lkotlin/Function1;", "Landroidx/compose/ui/Modifier;", "firstInput", "secondInput", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "modifier", "onClick", "b", "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/foundation/layout/k;", "Lv/a;", "", "Lv/m;", "rotation", "pressed", "d", "(Landroidx/compose/foundation/layout/k;ZLv/a;ZLandroidx/compose/runtime/a;I)V", "Landroidx/compose/foundation/shape/d;", "i", "(Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/shape/d;", "Lxv3/o0;", "scope", "h", "(Lxv3/o0;Lv/a;Lkotlin/jvm/functions/Function0;)V", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ua3.d */
/* loaded from: classes7.dex */
public final class C75357d {

    /* compiled from: EGDSTextInputSwapper.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.d$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f305053d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f305054e;

        /* renamed from: f */
        public final /* synthetic */ Function3<Modifier, InterfaceC3048a, Integer, Unit> f305055f;

        /* renamed from: g */
        public final /* synthetic */ Function3<Modifier, InterfaceC3048a, Integer, Unit> f305056g;

        /* renamed from: h */
        public final /* synthetic */ int f305057h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(boolean z14, Function0<Unit> function0, Function3<? super Modifier, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function3<? super Modifier, ? super InterfaceC3048a, ? super Integer, Unit> function32, int i14) {
            super(2);
            this.f305053d = z14;
            this.f305054e = function0;
            this.f305055f = function3;
            this.f305056g = function32;
            this.f305057h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75357d.m236329a(this.f305053d, this.f305054e, this.f305055f, this.f305056g, interfaceC3048a, C53512x1.m167679a(this.f305057h | 1));
        }
    }

    /* compiled from: EGDSTextInputSwapper.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.d$b */
    public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final b f305058d = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        }
    }

    /* compiled from: EGDSTextInputSwapper.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.d$c */
    public static final class c extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC84103o0 f305059d;

        /* renamed from: e */
        public final /* synthetic */ C76878a<Float, C76926m> f305060e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f305061f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC84103o0 interfaceC84103o0, C76878a<Float, C76926m> c76878a, Function0<Unit> function0) {
            super(0);
            this.f305059d = interfaceC84103o0;
            this.f305060e = c76878a;
            this.f305061f = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C75357d.m236336h(this.f305059d, this.f305060e, this.f305061f);
        }
    }

    /* compiled from: EGDSTextInputSwapper.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.d$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f305062d;

        /* renamed from: e */
        public final /* synthetic */ boolean f305063e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f305064f;

        /* renamed from: g */
        public final /* synthetic */ int f305065g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Modifier modifier, boolean z14, Function0<Unit> function0, int i14) {
            super(2);
            this.f305062d = modifier;
            this.f305063e = z14;
            this.f305064f = function0;
            this.f305065g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75357d.m236330b(this.f305062d, this.f305063e, this.f305064f, interfaceC3048a, C53512x1.m167679a(this.f305065g | 1));
        }
    }

    /* compiled from: EGDSTextInputSwapper.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.d$e */
    public static final class e extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final e f305066d = new e();

        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, "EGDSTextInputSwapperIcon");
            C77035t.m241654o0(semantics, C77024i.INSTANCE.m241448d());
        }
    }

    /* compiled from: EGDSTextInputSwapper.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.d$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2021k f305067d;

        /* renamed from: e */
        public final /* synthetic */ boolean f305068e;

        /* renamed from: f */
        public final /* synthetic */ C76878a<Float, C76926m> f305069f;

        /* renamed from: g */
        public final /* synthetic */ boolean f305070g;

        /* renamed from: h */
        public final /* synthetic */ int f305071h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC2021k interfaceC2021k, boolean z14, C76878a<Float, C76926m> c76878a, boolean z15, int i14) {
            super(2);
            this.f305067d = interfaceC2021k;
            this.f305068e = z14;
            this.f305069f = c76878a;
            this.f305070g = z15;
            this.f305071h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75357d.m236332d(this.f305067d, this.f305068e, this.f305069f, this.f305070g, interfaceC3048a, C53512x1.m167679a(this.f305071h | 1));
        }
    }

    /* compiled from: EGDSTextInputSwapper.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.input.EGDSTextInputSwapperKt$onSwapperClick$1", m123675f = "EGDSTextInputSwapper.kt", m123676l = {358, 362}, m123677m = "invokeSuspend")
    /* renamed from: ua3.d$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f305072d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f305073e;

        /* renamed from: f */
        public final /* synthetic */ C76878a<Float, C76926m> f305074f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Function0<Unit> function0, C76878a<Float, C76926m> c76878a, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f305073e = function0;
            this.f305074f = c76878a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new g(this.f305073e, this.f305074f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0057, code lost:
        
            if (r12.m240829u(r13, r9) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r12.f305072d
                r2 = 1
                r3 = 2
                if (r1 == 0) goto L1f
                if (r1 == r2) goto L1a
                if (r1 != r3) goto L12
                kotlin.ResultKt.m122984b(r13)
                goto L5a
            L12:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L1a:
                kotlin.ResultKt.m122984b(r13)
                r9 = r12
                goto L4a
            L1f:
                kotlin.ResultKt.m122984b(r13)
                kotlin.jvm.functions.Function0<kotlin.Unit> r13 = r12.f305073e
                r13.invoke()
                v.a<java.lang.Float, v.m> r4 = r12.f305074f
                r13 = 1127481344(0x43340000, float:180.0)
                java.lang.Float r5 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r13)
                v.d0 r13 = kotlin.C76927m0.m241043e()
                r1 = 0
                r6 = 200(0xc8, float:2.8E-43)
                r7 = 0
                v.y1 r6 = kotlin.C76914j.m240974n(r6, r7, r13, r3, r1)
                r12.f305072d = r2
                r7 = 0
                r8 = 0
                r10 = 12
                r11 = 0
                r9 = r12
                java.lang.Object r12 = kotlin.C76878a.m240813g(r4, r5, r6, r7, r8, r9, r10, r11)
                if (r12 != r0) goto L4a
                goto L59
            L4a:
                v.a<java.lang.Float, v.m> r12 = r9.f305074f
                r13 = 0
                java.lang.Float r13 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r13)
                r9.f305072d = r3
                java.lang.Object r12 = r12.m240829u(r13, r9)
                if (r12 != r0) goto L5a
            L59:
                return r0
            L5a:
                kotlin.Unit r12 = kotlin.Unit.f159932a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C75357d.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: a */
    public static final void m236329a(boolean z14, @NotNull Function0<Unit> onSwapperClick, @NotNull Function3<? super Modifier, ? super InterfaceC3048a, ? super Integer, Unit> firstInput, @NotNull Function3<? super Modifier, ? super InterfaceC3048a, ? super Integer, Unit> secondInput, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(onSwapperClick, "onSwapperClick");
        Intrinsics.checkNotNullParameter(firstInput, "firstInput");
        Intrinsics.checkNotNullParameter(secondInput, "secondInput");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(570988872);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onSwapperClick) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(firstInput) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(secondInput) ? 2048 : 1024;
        }
        if ((i15 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(570988872, i15, -1, "com.expediagroup.egds.components.core.composables.input.EGDSTextInputSwapper (EGDSTextInputSwapper.kt:75)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-293041044);
                Modifier.Companion companion = Modifier.INSTANCE;
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
                InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                C2024l c2024l = C2024l.f10204a;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion);
                Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C2044s c2044s = C2044s.f10280a;
                firstInput.invoke(companion, interfaceC3048aMo12172C, Integer.valueOf(((i15 >> 3) & 112) | 6));
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
                secondInput.invoke(companion, interfaceC3048aMo12172C, Integer.valueOf(((i15 >> 6) & 112) | 6));
                interfaceC3048aMo12172C.mo12244l();
                m236330b(C1998d1.m7352o(c2024l.mo7508d(companion, companion2.m12803f()), 0.0f, 0.0f, c18518c.m48223O4(interfaceC3048aMo12172C, i16), 0.0f, 11, null), true, onSwapperClick, interfaceC3048aMo12172C, ((i15 << 3) & 896) | 48);
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-292542874);
                Modifier.Companion companion4 = Modifier.INSTANCE;
                InterfaceC3070c.Companion companion5 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion5.m12812o(), false);
                int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, companion4);
                InterfaceC3377c.Companion companion6 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a3 = companion6.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a3);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7207h2, companion6.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion6.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion6.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion6.m14362f());
                C2024l c2024l2 = C2024l.f10204a;
                C2008g.f fVarM7424e = C2008g.f10113a.m7424e();
                Modifier modifierM7573h = C2043r1.m7573h(companion4, 0.0f, 1, null);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7424e, companion5.m12809l(), interfaceC3048aMo12172C, 6);
                int iM167445a4 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
                Function0<InterfaceC3377c> function0M14357a4 = companion6.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a4);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7537b, companion6.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion6.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion6.m14358b();
                if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                    interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                    interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
                }
                C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion6.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                firstInput.invoke(InterfaceC2035o1.m7538e(c2038p1, companion4, 0.5f, false, 2, null), interfaceC3048aMo12172C, Integer.valueOf((i15 >> 3) & 112));
                C2049t1.m7612a(C2043r1.m7557A(companion4, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                secondInput.invoke(InterfaceC2035o1.m7538e(c2038p1, companion4, 0.5f, false, 2, null), interfaceC3048aMo12172C, Integer.valueOf((i15 >> 6) & 112));
                interfaceC3048aMo12172C.mo12244l();
                m236330b(c2024l2.mo7508d(companion4, companion5.m12802e()), false, onSwapperClick, interfaceC3048aMo12172C, ((i15 << 3) & 896) | 48);
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(z14, onSwapperClick, firstInput, secondInput, i14));
        }
    }

    /* renamed from: b */
    public static final void m236330b(Modifier modifier, boolean z14, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        boolean z15 = z14;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1381039119);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1381039119, i15, -1, "com.expediagroup.egds.components.core.composables.input.SwapperButton (EGDSTextInputSwapper.kt:254)");
            }
            interfaceC3048aMo12172C.mo12271u(102786521);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C0015k.m16a();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC0016l interfaceC0016l = (InterfaceC0016l) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(102788397);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C76882b.m240842b(0.0f, 0.0f, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            C76878a c76878a = (C76878a) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O3 = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O3).getCoroutineScope();
            interfaceC3048aMo12172C.mo12271u(102791216);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                interfaceC3048aMo12172C.mo12187I(interfaceC0016l);
                objMo12199O4 = interfaceC0016l;
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC53426d3<Boolean> interfaceC53426d3M23a = C0019o.m23a((InterfaceC0016l) objMo12199O4, interfaceC3048aMo12172C, 6);
            C75358e c75358e = C75358e.f305075a;
            long jM236350m = c75358e.m236350m(m236331c(interfaceC53426d3M23a), interfaceC3048aMo12172C, 48);
            RoundedCornerShape roundedCornerShapeM236337i = m236337i(interfaceC3048aMo12172C, 0);
            Modifier modifierM241498f = C77028m.m241498f(modifier, false, b.f305058d, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            int i17 = i15;
            Modifier modifierM8469b = C2258n.m8469b(C3519q2.m15206a(C1882e.m6777c(BorderKt.m6645g(C2043r1.m7587v(modifierM241498f, C42759h.m134762p(c18518c.m48309Z4(interfaceC3048aMo12172C, i16) * C57260b.m178530c(interfaceC3048aMo12172C, 0))), c18518c.m48442q2(interfaceC3048aMo12172C, i16), c75358e.m236351n(m236331c(interfaceC53426d3M23a), interfaceC3048aMo12172C, 48), roundedCornerShapeM236337i), jM236350m, roundedCornerShapeM236337i), "EGDSTextInputSwapper"), interfaceC0016l, C2811s2.m11178e(true, c18518c.m48412m4(interfaceC3048aMo12172C, i16), jM236350m), false, C71330i.m223057b(C18376R.string.input_swapper_onclick_label, interfaceC3048aMo12172C, 0), null, new c(coroutineScope, c76878a, function0), 20, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM8469b);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            z15 = z14;
            m236332d(C2024l.f10204a, z15, c76878a, m236331c(interfaceC53426d3M23a), interfaceC3048aMo12172C, (C76878a.f312035o << 6) | 6 | (i17 & 112));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(modifier, z15, function0, i14));
        }
    }

    /* renamed from: c */
    public static final boolean m236331c(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: d */
    public static final void m236332d(InterfaceC2021k interfaceC2021k, boolean z14, C76878a<Float, C76926m> c76878a, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        AbstractC31158c abstractC31158cM48547P;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-583968688);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC2021k) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c76878a) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 2048 : 1024;
        }
        if ((i15 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-583968688, i15, -1, "com.expediagroup.egds.components.core.composables.input.SwapperIcon (EGDSTextInputSwapper.kt:331)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(1703704389);
                abstractC31158cM48547P = C18522g.f60324a.m48548Q(interfaceC3048aMo12172C, C18522g.f60325b);
            } else {
                interfaceC3048aMo12172C.mo12271u(1703705286);
                abstractC31158cM48547P = C18522g.f60324a.m48547P(interfaceC3048aMo12172C, C18522g.f60325b);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2801r1.m11139a(abstractC31158cM48547P, C71330i.m223057b(C18376R.string.input_swapper_content_description, interfaceC3048aMo12172C, 0), C3088p.m12868a(C77028m.m241498f(C2043r1.m7587v(interfaceC2021k.mo7508d(Modifier.INSTANCE, InterfaceC3070c.INSTANCE.m12802e()), C42759h.m134762p(C18518c.f60317a.m48247R4(interfaceC3048aMo12172C, C18518c.f60318b) * C57260b.m178530c(interfaceC3048aMo12172C, 0))), false, e.f305066d, 1, null), c76878a.m240822n().floatValue()), C75358e.f305075a.m236352o(z15, interfaceC3048aMo12172C, ((i15 >> 9) & 14) | 48), interfaceC3048aMo12172C, 8, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new f(interfaceC2021k, z14, c76878a, z15, i14));
        }
    }

    /* renamed from: h */
    public static final void m236336h(InterfaceC84103o0 interfaceC84103o0, C76878a<Float, C76926m> c76878a, Function0<Unit> function0) {
        C84086k.m264625d(interfaceC84103o0, null, null, new g(function0, c76878a, null), 3, null);
    }

    /* renamed from: i */
    public static final RoundedCornerShape m236337i(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1001532350);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1001532350, i14, -1, "com.expediagroup.egds.components.core.composables.input.swapperShape (EGDSTextInputSwapper.kt:348)");
        }
        RoundedCornerShape roundedCornerShapeM8720d = C2329e.m8720d(C18518c.f60317a.m48450r2(interfaceC3048a, C18518c.f60318b));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return roundedCornerShapeM8720d;
    }
}
