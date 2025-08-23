package y22;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import java.util.Iterator;
import java.util.List;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p415lq.ClientActionFragment;
import p415lq.FlightsActionButtonFragment;
import p658v0.C76975c;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import y22.C84727g;
import za3.C87004d;

/* compiled from: LegendBottomSheet.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aC\u0010\t\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a/\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0001¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"", "bottomSheetState", "Ly22/r;", "data", "Lkotlin/Function1;", "", "closeSheet", "Lkotlin/Function0;", "otherContent", PhoneLaunchActivity.TAG, "(ZLy22/r;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Lxv3/o0;", "coroutineScope", "Landroidx/compose/material/f2;", "bottomSheetDialogState", "m", "(Lxv3/o0;Landroidx/compose/material/f2;)V", "Ly22/o;", "Landroidx/compose/ui/Modifier;", "modifier", "openLegendDetails", "i", "(Ly22/o;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y22.g */
/* loaded from: classes19.dex */
public final class C84727g {

    /* compiled from: LegendBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: y22.g$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ SeatLegendBottomSheetModel f348974d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f348975e;

        /* renamed from: f */
        public final /* synthetic */ C2738f2 f348976f;

        /* renamed from: g */
        public final /* synthetic */ Function1<Boolean, Unit> f348977g;

        /* renamed from: h */
        public final /* synthetic */ boolean f348978h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74590v f348979i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(SeatLegendBottomSheetModel seatLegendBottomSheetModel, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, Function1<? super Boolean, Unit> function1, boolean z14, InterfaceC74590v interfaceC74590v) {
            this.f348974d = seatLegendBottomSheetModel;
            this.f348975e = interfaceC84103o0;
            this.f348976f = c2738f2;
            this.f348977g = function1;
            this.f348978h = z14;
            this.f348979i = interfaceC74590v;
        }

        /* renamed from: h */
        public static final Unit m266727h(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, Function1 function1, boolean z14, SeatLegendBottomSheetModel seatLegendBottomSheetModel, InterfaceC74590v interfaceC74590v) {
            FlightsActionButtonFragment.ClientAction closeAction;
            ClientActionFragment clientActionFragment;
            List<ClientActionFragment.AnalyticsList> listM140951b;
            C84727g.m266725m(interfaceC84103o0, c2738f2);
            function1.invoke(Boolean.valueOf(!z14));
            if (seatLegendBottomSheetModel != null && (closeAction = seatLegendBottomSheetModel.getCloseAction()) != null && (clientActionFragment = closeAction.getClientActionFragment()) != null && (listM140951b = clientActionFragment.m140951b()) != null) {
                Iterator<T> it = listM140951b.iterator();
                while (it.hasNext()) {
                    C68042r.m213549l(interfaceC74590v, ((ClientActionFragment.AnalyticsList) it.next()).getClientSideAnalytics());
                }
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m266728g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1718610561, i14, -1, "com.eg.shareduicomponents.flights.ancillary.seats.legend.LegendDetailBottomSheetContent.<anonymous> (LegendBottomSheet.kt:50)");
            }
            SeatLegendBottomSheetModel seatLegendBottomSheetModel = this.f348974d;
            Modifier modifierM7561E = C2043r1.m7561E(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7561E, c18518c.m48493w5(interfaceC3048a, i15), 0.0f, c18518c.m48493w5(interfaceC3048a, i15), 0.0f, 10, null);
            interfaceC3048a.mo12271u(135583405);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f348975e) | interfaceC3048a.mo12203Q(this.f348976f) | interfaceC3048a.mo12268t(this.f348977g) | interfaceC3048a.mo12274v(this.f348978h) | interfaceC3048a.mo12203Q(this.f348974d) | interfaceC3048a.mo12203Q(this.f348979i);
            final InterfaceC84103o0 interfaceC84103o0 = this.f348975e;
            final C2738f2 c2738f2 = this.f348976f;
            final Function1<Boolean, Unit> function1 = this.f348977g;
            final boolean z14 = this.f348978h;
            final SeatLegendBottomSheetModel seatLegendBottomSheetModel2 = this.f348974d;
            final InterfaceC74590v interfaceC74590v = this.f348979i;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Function0 function0 = new Function0() { // from class: y22.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C84727g.a.m266727h(interfaceC84103o0, c2738f2, function1, z14, seatLegendBottomSheetModel2, interfaceC74590v);
                    }
                };
                interfaceC3048a.mo12187I(function0);
                objMo12199O = function0;
            }
            interfaceC3048a.mo12262r();
            C84734n.m266742j(seatLegendBottomSheetModel, modifierM7352o, (Function0) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m266728g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LegendBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.seats.legend.LegendBottomSheetKt$LegendDetailBottomSheetContent$2$1", m123675f = "LegendBottomSheet.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: y22.g$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f348980d;

        /* renamed from: e */
        public final /* synthetic */ boolean f348981e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f348982f;

        /* renamed from: g */
        public final /* synthetic */ C2738f2 f348983g;

        /* compiled from: LegendBottomSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.seats.legend.LegendBottomSheetKt$LegendDetailBottomSheetContent$2$1$1", m123675f = "LegendBottomSheet.kt", m123676l = {77}, m123677m = "invokeSuspend")
        /* renamed from: y22.g$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f348984d;

            /* renamed from: e */
            public final /* synthetic */ C2738f2 f348985e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2738f2 c2738f2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f348985e = c2738f2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f348985e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f348984d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C2738f2 c2738f2 = this.f348985e;
                    this.f348984d = 1;
                    if (c2738f2.m10814n(this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z14, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f348981e = z14;
            this.f348982f = interfaceC84103o0;
            this.f348983g = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f348981e, this.f348982f, this.f348983g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f348980d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f348981e) {
                C84086k.m264625d(this.f348982f, null, null, new a(this.f348983g, null), 3, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LegendBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.seats.legend.LegendBottomSheetKt$collapseBottomSheet$1", m123675f = "LegendBottomSheet.kt", m123676l = {89, 91}, m123677m = "invokeSuspend")
    /* renamed from: y22.g$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f348986d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f348987e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C2738f2 c2738f2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f348987e = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f348987e, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
        
            if (r5.m10810j(r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
        
            if (r5.m10814n(r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r4.f348986d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                kotlin.ResultKt.m122984b(r5)
                goto L3c
            L1b:
                kotlin.ResultKt.m122984b(r5)
                androidx.compose.material.f2 r5 = r4.f348987e
                boolean r5 = r5.m10812l()
                if (r5 == 0) goto L31
                androidx.compose.material.f2 r5 = r4.f348987e
                r4.f348986d = r3
                java.lang.Object r4 = r5.m10810j(r4)
                if (r4 != r0) goto L3c
                goto L3b
            L31:
                androidx.compose.material.f2 r5 = r4.f348987e
                r4.f348986d = r2
                java.lang.Object r4 = r5.m10814n(r4)
                if (r4 != r0) goto L3c
            L3b:
                return r0
            L3c:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: y22.C84727g.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: f */
    public static final void m266718f(final boolean z14, final SeatLegendBottomSheetModel seatLegendBottomSheetModel, @NotNull final Function1<? super Boolean, Unit> closeSheet, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> otherContent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        SeatLegendBottomSheetModel seatLegendBottomSheetModel2;
        boolean z15;
        Intrinsics.checkNotNullParameter(closeSheet, "closeSheet");
        Intrinsics.checkNotNullParameter(otherContent, "otherContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1542279764);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            seatLegendBottomSheetModel2 = seatLegendBottomSheetModel;
            i15 |= interfaceC3048aMo12172C.mo12203Q(seatLegendBottomSheetModel2) ? 32 : 16;
        } else {
            seatLegendBottomSheetModel2 = seatLegendBottomSheetModel;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(closeSheet) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(otherContent) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z15 = z14;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1542279764, i15, -1, "com.eg.shareduicomponents.flights.ancillary.seats.legend.LegendDetailBottomSheetContent (LegendBottomSheet.kt:34)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            EnumC2743g2 enumC2743g2 = EnumC2743g2.Hidden;
            interfaceC3048aMo12172C.mo12271u(760458542);
            int i16 = i15 & 14;
            boolean z16 = ((i15 & 896) == 256) | (i16 == 4);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: y22.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C84727g.m266719g(closeSheet, z14, (EnumC2743g2) obj));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2738f2 c2738f2M10779j = C2733e2.m10779j(enumC2743g2, null, (Function1) objMo12199O2, true, interfaceC3048aMo12172C, 3078, 2);
            z15 = z14;
            C87004d.m273023d(new AbstractC7990d.c(false, C76975c.m241308e(-1718610561, true, new a(seatLegendBottomSheetModel2, coroutineScope, c2738f2M10779j, closeSheet, z14, ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking()), interfaceC3048aMo12172C, 54)), null, c2738f2M10779j, false, otherContent, interfaceC3048aMo12172C, AbstractC7990d.c.f41033d | (C2738f2.f14586e << 6) | ((i15 << 3) & 57344), 10);
            Boolean boolValueOf = Boolean.valueOf(z15);
            interfaceC3048aMo12172C.mo12271u(760496859);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(coroutineScope) | (i16 == 4) | interfaceC3048aMo12172C.mo12203Q(c2738f2M10779j);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new b(z15, coroutineScope, c2738f2M10779j, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(boolValueOf, (Function2) objMo12199O3, interfaceC3048aMo12172C, i16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final boolean z17 = z15;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: y22.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84727g.m266720h(z17, seatLegendBottomSheetModel, closeSheet, otherContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final boolean m266719g(Function1 function1, boolean z14, EnumC2743g2 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it == EnumC2743g2.Hidden) {
            function1.invoke(Boolean.valueOf(!z14));
        }
        return true;
    }

    /* renamed from: h */
    public static final Unit m266720h(boolean z14, SeatLegendBottomSheetModel seatLegendBottomSheetModel, Function1 function1, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m266718f(z14, seatLegendBottomSheetModel, function1, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m266721i(@org.jetbrains.annotations.NotNull final y22.LegendFloatingButton r19, androidx.compose.p019ui.Modifier r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y22.C84727g.m266721i(y22.o, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m266722j(LegendFloatingButton legendFloatingButton, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = legendFloatingButton.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m266723k(Function0 function0, InterfaceC74590v interfaceC74590v, LegendFloatingButton legendFloatingButton) {
        function0.invoke();
        C68042r.m213549l(interfaceC74590v, legendFloatingButton.getTracking());
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m266724l(LegendFloatingButton legendFloatingButton, Modifier modifier, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m266721i(legendFloatingButton, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m266725m(@NotNull InterfaceC84103o0 coroutineScope, @NotNull C2738f2 bottomSheetDialogState) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(bottomSheetDialogState, "bottomSheetDialogState");
        C84086k.m264625d(coroutineScope, null, null, new c(bottomSheetDialogState, null), 3, null);
    }
}
