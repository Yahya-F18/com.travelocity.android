package wz1;

import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3067R;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.AbstractC7318s;
import cd3.AbstractC7990d;
import du3.C23268a;
import jo.DemandSurgeDetailedContentFragment;
import kotlin.C20475j;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C76878a;
import kotlin.C76882b;
import kotlin.C76914j;
import kotlin.C76919k0;
import kotlin.C76926m;
import kotlin.C76969y1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import za3.C87004d;

/* compiled from: DemandSurgeBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aA\u0010\n\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcq1/j;", "bottomSheetDialogHelper", "Ljo/m0$b;", "sheetContent", "Lkotlin/Function1;", "Lc02/s;", "", "interaction", "Lkotlin/Function0;", "content", "d", "(Lcq1/j;Ljo/m0$b;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wz1.w */
/* loaded from: classes19.dex */
public final class C81206w {

    /* compiled from: DemandSurgeBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.discovery.attach.DemandSurgeBottomSheetKt$DemandSurgeBottomSheet$1$1", m123675f = "DemandSurgeBottomSheet.kt", m123676l = {42, 43}, m123677m = "invokeSuspend")
    /* renamed from: wz1.w$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f335322d;

        /* renamed from: e */
        public final /* synthetic */ C76878a<Float, C76926m> f335323e;

        /* renamed from: f */
        public final /* synthetic */ C2738f2 f335324f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C76878a<Float, C76926m> c76878a, C2738f2 c2738f2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f335323e = c76878a;
            this.f335324f = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f335323e, this.f335324f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0043, code lost:
        
            if (r11.m10814n(r8) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r11.f335322d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r12)
                goto L46
            L12:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1a:
                kotlin.ResultKt.m122984b(r12)
                r8 = r11
                goto L3b
            L1f:
                kotlin.ResultKt.m122984b(r12)
                r12 = r3
                v.a<java.lang.Float, v.m> r3 = r11.f335323e
                r1 = 1065353216(0x3f800000, float:1.0)
                java.lang.Float r4 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r1)
                r11.f335322d = r12
                r5 = 0
                r6 = 0
                r7 = 0
                r9 = 14
                r10 = 0
                r8 = r11
                java.lang.Object r11 = kotlin.C76878a.m240813g(r3, r4, r5, r6, r7, r8, r9, r10)
                if (r11 != r0) goto L3b
                goto L45
            L3b:
                androidx.compose.material.f2 r11 = r8.f335324f
                r8.f335322d = r2
                java.lang.Object r11 = r11.m10814n(r8)
                if (r11 != r0) goto L46
            L45:
                return r0
            L46:
                kotlin.Unit r11 = kotlin.Unit.f159932a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: wz1.C81206w.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DemandSurgeBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.discovery.attach.DemandSurgeBottomSheetKt$DemandSurgeBottomSheet$2$1$1", m123675f = "DemandSurgeBottomSheet.kt", m123676l = {56, 60}, m123677m = "invokeSuspend")
    /* renamed from: wz1.w$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f335325d;

        /* renamed from: e */
        public final /* synthetic */ C76878a<Float, C76926m> f335326e;

        /* renamed from: f */
        public final /* synthetic */ C2738f2 f335327f;

        /* renamed from: g */
        public final /* synthetic */ C20475j f335328g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C76878a<Float, C76926m> c76878a, C2738f2 c2738f2, C20475j c20475j, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f335326e = c76878a;
            this.f335327f = c2738f2;
            this.f335328g = c20475j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f335326e, this.f335327f, this.f335328g, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
        
            if (r12.m10810j(r9) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r12.f335325d
                r2 = 1
                r3 = 2
                if (r1 == 0) goto L20
                if (r1 == r2) goto L1b
                if (r1 != r3) goto L13
                kotlin.ResultKt.m122984b(r13)
                r9 = r12
                goto L50
            L13:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L1b:
                kotlin.ResultKt.m122984b(r13)
                r9 = r12
                goto L45
            L20:
                kotlin.ResultKt.m122984b(r13)
                v.a<java.lang.Float, v.m> r4 = r12.f335326e
                r13 = 0
                java.lang.Float r5 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r13)
                v.d0 r13 = kotlin.C76919k0.m241008m()
                r1 = 0
                r6 = 300(0x12c, float:4.2E-43)
                r7 = 0
                v.y1 r6 = kotlin.C76914j.m240974n(r6, r7, r13, r3, r1)
                r12.f335325d = r2
                r7 = 0
                r8 = 0
                r10 = 12
                r11 = 0
                r9 = r12
                java.lang.Object r12 = kotlin.C76878a.m240813g(r4, r5, r6, r7, r8, r9, r10, r11)
                if (r12 != r0) goto L45
                goto L4f
            L45:
                androidx.compose.material.f2 r12 = r9.f335327f
                r9.f335325d = r3
                java.lang.Object r12 = r12.m10810j(r9)
                if (r12 != r0) goto L50
            L4f:
                return r0
            L50:
                cq1.j r12 = r9.f335328g
                r12.m59708g()
                kotlin.Unit r12 = kotlin.Unit.f159932a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: wz1.C81206w.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DemandSurgeBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.discovery.attach.DemandSurgeBottomSheetKt$DemandSurgeBottomSheet$4$1", m123675f = "DemandSurgeBottomSheet.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: wz1.w$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f335329d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f335330e;

        /* renamed from: f */
        public final /* synthetic */ C76878a<Float, C76926m> f335331f;

        /* renamed from: g */
        public final /* synthetic */ C20475j f335332g;

        /* compiled from: DemandSurgeBottomSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.discovery.attach.DemandSurgeBottomSheetKt$DemandSurgeBottomSheet$4$1$1", m123675f = "DemandSurgeBottomSheet.kt", m123676l = {82}, m123677m = "invokeSuspend")
        /* renamed from: wz1.w$c$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f335333d;

            /* renamed from: e */
            public final /* synthetic */ C76878a<Float, C76926m> f335334e;

            /* renamed from: f */
            public final /* synthetic */ C20475j f335335f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C76878a<Float, C76926m> c76878a, C20475j c20475j, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f335334e = c76878a;
                this.f335335f = c20475j;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f335334e, this.f335335f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                a aVar;
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f335333d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C76878a<Float, C76926m> c76878a = this.f335334e;
                    Float fM123671c = Boxing.m123671c(0.0f);
                    C76969y1 c76969y1M240974n = C76914j.m240974n(300, 0, C76919k0.m241008m(), 2, null);
                    this.f335333d = 1;
                    aVar = this;
                    if (C76878a.m240813g(c76878a, fM123671c, c76969y1M240974n, null, null, aVar, 12, null) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    aVar = this;
                }
                aVar.f335335f.m59708g();
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC84103o0 interfaceC84103o0, C76878a<Float, C76926m> c76878a, C20475j c20475j, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f335330e = interfaceC84103o0;
            this.f335331f = c76878a;
            this.f335332g = c20475j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f335330e, this.f335331f, this.f335332g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f335329d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C84086k.m264625d(this.f335330e, null, null, new a(this.f335331f, this.f335332g, null), 3, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: d */
    public static final void m256749d(@NotNull final C20475j bottomSheetDialogHelper, @NotNull final DemandSurgeDetailedContentFragment.Sheet sheetContent, @NotNull final Function1<? super AbstractC7318s, Unit> interaction, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        C20475j c20475j;
        Object obj;
        C2738f2 c2738f2;
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        Intrinsics.checkNotNullParameter(sheetContent, "sheetContent");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-201537858);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(bottomSheetDialogHelper) : interfaceC3048aMo12172C.mo12203Q(bottomSheetDialogHelper) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(sheetContent) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(content) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c20475j = bottomSheetDialogHelper;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-201537858, i15, -1, "com.eg.shareduicomponents.discovery.attach.DemandSurgeBottomSheet (DemandSurgeBottomSheet.kt:32)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            interfaceC3048aMo12172C.mo12271u(-842562025);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C76882b.m240842b(0.0f, 0.0f, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final C76878a c76878a = (C76878a) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            final C2738f2 c2738f2M10779j = C2733e2.m10779j(EnumC2743g2.Expanded, null, null, true, interfaceC3048aMo12172C, 3078, 6);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            Boolean bool = Boolean.TRUE;
            interfaceC3048a2.mo12271u(-842555251);
            boolean zMo12203Q = interfaceC3048a2.mo12203Q(c76878a) | interfaceC3048a2.mo12203Q(c2738f2M10779j);
            Object objMo12199O3 = interfaceC3048a2.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new a(c76878a, c2738f2M10779j, null);
                interfaceC3048a2.mo12187I(objMo12199O3);
            }
            interfaceC3048a2.mo12262r();
            C90423g0.m167427g(bool, (Function2) objMo12199O3, interfaceC3048a2, 6);
            boolean z14 = false;
            if (c2738f2M10779j.m10805e() != EnumC2743g2.Hidden) {
                interfaceC3048a2.mo12271u(-349212184);
                String closeText = sheetContent.getDemandSurgeSheetFragment().getCloseText();
                interfaceC3048a2.mo12271u(-842544025);
                if (closeText == null) {
                    closeText = C71330i.m223057b(C3067R.string.close_sheet, interfaceC3048a2, 0);
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12271u(-842537850);
                boolean zMo12203Q2 = ((i15 & 14) == 4 || ((i15 & 8) != 0 && interfaceC3048a2.mo12203Q(bottomSheetDialogHelper))) | interfaceC3048a2.mo12203Q(coroutineScope) | interfaceC3048a2.mo12203Q(c76878a) | interfaceC3048a2.mo12203Q(c2738f2M10779j) | ((i15 & 896) == 256) | interfaceC3048a2.mo12203Q(sheetContent);
                Object objMo12199O4 = interfaceC3048a2.mo12199O();
                if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
                    obj = null;
                    Function0 function0 = new Function0() { // from class: wz1.t
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C81206w.m256750e(coroutineScope, interaction, sheetContent, c76878a, c2738f2M10779j, bottomSheetDialogHelper);
                        }
                    };
                    c2738f2 = c2738f2M10779j;
                    interfaceC3048a2.mo12187I(function0);
                    objMo12199O4 = function0;
                } else {
                    c2738f2 = c2738f2M10779j;
                    obj = null;
                }
                interfaceC3048a2.mo12262r();
                String str = closeText;
                c20475j = bottomSheetDialogHelper;
                AbstractC7990d.f fVar = new AbstractC7990d.f("", (Function0) objMo12199O4, str, null, null, null, false, content, 56, null);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                interfaceC3048a2.mo12271u(-842514296);
                Object objMo12199O5 = interfaceC3048a2.mo12199O();
                if (objMo12199O5 == companion.m12453a()) {
                    objMo12199O5 = new Function1() { // from class: wz1.u
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C81206w.m256751f((InterfaceC77038w) obj2);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O5);
                }
                interfaceC3048a2.mo12262r();
                C87004d.m273024e(fVar, C3519q2.m15206a(C77028m.m241498f(companion2, false, (Function1) objMo12199O5, 1, obj), "DemandSurgeBottomSheet"), c2738f2, false, false, false, C81165g.f335147a.m256582a(), interfaceC3048a2, 1794048 | AbstractC7990d.f.f41048q | (C2738f2.f14586e << 6), 8);
                interfaceC3048a2.mo12262r();
            } else {
                c20475j = bottomSheetDialogHelper;
                interfaceC3048a2.mo12271u(-347907146);
                Unit unit = Unit.f159932a;
                interfaceC3048a2.mo12271u(-842505849);
                boolean zMo12203Q3 = interfaceC3048a2.mo12203Q(coroutineScope) | interfaceC3048a2.mo12203Q(c76878a);
                if ((i15 & 14) == 4 || ((i15 & 8) != 0 && interfaceC3048a2.mo12203Q(c20475j))) {
                    z14 = true;
                }
                boolean z15 = zMo12203Q3 | z14;
                Object objMo12199O6 = interfaceC3048a2.mo12199O();
                if (z15 || objMo12199O6 == companion.m12453a()) {
                    objMo12199O6 = new c(coroutineScope, c76878a, c20475j, null);
                    interfaceC3048a2.mo12187I(objMo12199O6);
                }
                interfaceC3048a2.mo12262r();
                C90423g0.m167427g(unit, (Function2) objMo12199O6, interfaceC3048a2, 6);
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final C20475j c20475j2 = c20475j;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wz1.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C81206w.m256752g(c20475j2, sheetContent, interaction, content, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m256750e(InterfaceC84103o0 interfaceC84103o0, Function1 function1, DemandSurgeDetailedContentFragment.Sheet sheet, C76878a c76878a, C2738f2 c2738f2, C20475j c20475j) {
        C84086k.m264625d(interfaceC84103o0, null, null, new b(c76878a, c2738f2, c20475j, null), 3, null);
        function1.invoke(new AbstractC7318s.d(sheet.getDemandSurgeSheetFragment().getCloseAnalytics().getDiscoveryClientSideAnalytics()));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m256751f(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241645k(semantics);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m256752g(C20475j c20475j, DemandSurgeDetailedContentFragment.Sheet sheet, Function1 function1, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256749d(c20475j, sheet, function1, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
