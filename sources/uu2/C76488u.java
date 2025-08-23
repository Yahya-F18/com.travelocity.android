package uu2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3352y;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import gb3.C29279h;
import ge.EgdsHeading;
import h70.TripBookingConfirmationSheetResponse;
import h70.TripsUIInformationSheet;
import in0.BookingConfirmationViewed;
import in0.Event;
import java.util.Iterator;
import java.util.List;
import kb3.EnumC39133a;
import ke.Illustration;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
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
import md0.um0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import nd3.AbstractC54976y;
import nd3.EnumC54971t;
import nd3.EnumC54973v;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qc3.EnumC62203e;
import qq1.C62931l;
import re.EgdsStylizedTextFragment;
import rt2.C65974h;
import rz2.C66903q;
import s72.C68042r;
import t50.TripsEgClickStreamAnalytics;
import t50.TripsEgClickStreamEvent;
import t50.TripsUIButton;
import t50.TripsUIPrimaryButton;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uu2.C76488u;
import xb3.EnumC82438h;
import xv2.C84037a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import za3.C87004d;

/* compiled from: TripBookingConfirmationSheet.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a=\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\b\u0010\t\u001a=\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\n\u0010\t\u001a\u001f\u0010\u000f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a!\u0010\u0017\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a!\u0010\u001b\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0019H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a#\u0010\u001f\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0003¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lh70/a;", "tripBookingConfirmationSheetResponse", "Lkotlin/Function0;", "", "onClose", "onPrimaryButtonClick", "C", "(Landroidx/compose/ui/Modifier;Lh70/a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "F", "Lh70/d;", "tripsUIInformationSheet", "Ltz2/v;", "tracking", "q", "(Lh70/d;Ltz2/v;Landroidx/compose/runtime/a;I)V", "Lh70/d$h;", "tripsUISheetToolbar", "o", "(Lh70/d$h;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lre/fu;", "egdsStylizedTextFragment", "w", "(Landroidx/compose/ui/Modifier;Lre/fu;Landroidx/compose/runtime/a;II)V", "Lh70/d$b;", "description", "t", "(Landroidx/compose/ui/Modifier;Lh70/d$b;Landroidx/compose/runtime/a;II)V", "Lh70/d$c;", "graphic", "z", "(Landroidx/compose/ui/Modifier;Lh70/d$c;Landroidx/compose/runtime/a;II)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uu2.u */
/* loaded from: classes2.dex */
public final class C76488u {

    /* compiled from: TripBookingConfirmationSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: uu2.u$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f310238d;

        /* renamed from: e */
        public final /* synthetic */ TripBookingConfirmationSheetResponse f310239e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f310240f;

        /* renamed from: g */
        public final /* synthetic */ C2738f2 f310241g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f310242h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f310243i;

        /* compiled from: TripBookingConfirmationSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.itemdetails.tripsBookingConfirmation.TripBookingConfirmationSheetKt$TripBookingConfirmationSheet$1$2$1$1", m123675f = "TripBookingConfirmationSheet.kt", m123676l = {98}, m123677m = "invokeSuspend")
        /* renamed from: uu2.u$a$a, reason: collision with other inner class name */
        public static final class C90198a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f310244d;

            /* renamed from: e */
            public final /* synthetic */ C2738f2 f310245e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90198a(C2738f2 c2738f2, Continuation<? super C90198a> continuation) {
                super(2, continuation);
                this.f310245e = c2738f2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C90198a(this.f310245e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f310244d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C2738f2 c2738f2 = this.f310245e;
                    this.f310244d = 1;
                    if (c2738f2.m10810j(this) == objM68194g) {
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
                return ((C90198a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: TripBookingConfirmationSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.itemdetails.tripsBookingConfirmation.TripBookingConfirmationSheetKt$TripBookingConfirmationSheet$1$3$1$1", m123675f = "TripBookingConfirmationSheet.kt", m123676l = {104}, m123677m = "invokeSuspend")
        /* renamed from: uu2.u$a$b */
        public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f310246d;

            /* renamed from: e */
            public final /* synthetic */ C2738f2 f310247e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C2738f2 c2738f2, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f310247e = c2738f2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f310247e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f310246d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C2738f2 c2738f2 = this.f310247e;
                    this.f310246d = 1;
                    if (c2738f2.m10810j(this) == objM68194g) {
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
                return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public a(Modifier modifier, TripBookingConfirmationSheetResponse tripBookingConfirmationSheetResponse, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, Function0<Unit> function0, Function0<Unit> function02) {
            this.f310238d = modifier;
            this.f310239e = tripBookingConfirmationSheetResponse;
            this.f310240f = interfaceC84103o0;
            this.f310241g = c2738f2;
            this.f310242h = function0;
            this.f310243i = function02;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public static final Unit m239650k(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241645k(semantics);
            return Unit.f159932a;
        }

        /* renamed from: m */
        public static final Unit m239651m(InterfaceC84103o0 interfaceC84103o0, Function0 function0, C2738f2 c2738f2) {
            C84086k.m264625d(interfaceC84103o0, null, null, new C90198a(c2738f2, null), 3, null);
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m239652n(InterfaceC84103o0 interfaceC84103o0, Function0 function0, C2738f2 c2738f2) {
            C84086k.m264625d(interfaceC84103o0, null, null, new b(c2738f2, null), 3, null);
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: i */
        public final void m239653i(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(844870408, i14, -1, "com.eg.shareduicomponents.trips.itemdetails.tripsBookingConfirmation.TripBookingConfirmationSheet.<anonymous> (TripBookingConfirmationSheet.kt:90)");
            }
            Modifier modifier = this.f310238d;
            interfaceC3048a.mo12271u(1652979632);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function1() { // from class: uu2.r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C76488u.a.m239650k((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(modifier, false, (Function1) objMo12199O, 1, null), "TripBookingConfirmationSheetView");
            TripBookingConfirmationSheetResponse tripBookingConfirmationSheetResponse = this.f310239e;
            interfaceC3048a.mo12271u(1652986067);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f310240f) | interfaceC3048a.mo12203Q(this.f310241g) | interfaceC3048a.mo12268t(this.f310242h);
            final InterfaceC84103o0 interfaceC84103o0 = this.f310240f;
            final Function0<Unit> function0 = this.f310242h;
            final C2738f2 c2738f2 = this.f310241g;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: uu2.s
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C76488u.a.m239651m(interfaceC84103o0, function0, c2738f2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            Function0 function02 = (Function0) objMo12199O2;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1652992992);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f310240f) | interfaceC3048a.mo12203Q(this.f310241g) | interfaceC3048a.mo12268t(this.f310243i);
            final InterfaceC84103o0 interfaceC84103o02 = this.f310240f;
            final Function0<Unit> function03 = this.f310243i;
            final C2738f2 c2738f22 = this.f310241g;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: uu2.t
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C76488u.a.m239652n(interfaceC84103o02, function03, c2738f22);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C76488u.m239616F(modifierM15206a, tripBookingConfirmationSheetResponse, function02, (Function0) objMo12199O3, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m239653i(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m239611A(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m239612B(Modifier modifier, TripsUIInformationSheet.Graphic graphic, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m239646z(modifier, graphic, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m239613C(Modifier modifier, @NotNull final TripBookingConfirmationSheetResponse tripBookingConfirmationSheetResponse, @NotNull final Function0<Unit> onClose, @NotNull final Function0<Unit> onPrimaryButtonClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(tripBookingConfirmationSheetResponse, "tripBookingConfirmationSheetResponse");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(onPrimaryButtonClick, "onPrimaryButtonClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2083025437);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(tripBookingConfirmationSheetResponse) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClose) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onPrimaryButtonClick) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(2083025437, i16, -1, "com.eg.shareduicomponents.trips.itemdetails.tripsBookingConfirmation.TripBookingConfirmationSheet (TripBookingConfirmationSheet.kt:73)");
            }
            EnumC2743g2 enumC2743g2 = EnumC2743g2.Expanded;
            interfaceC3048aMo12172C.mo12271u(-2140286363);
            boolean z14 = (i16 & 896) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: uu2.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C76488u.m239614D(onClose, (EnumC2743g2) obj));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2738f2 c2738f2M10779j = C2733e2.m10779j(enumC2743g2, null, (Function1) objMo12199O, false, interfaceC3048aMo12172C, 3078, 2);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O2 = c53498u;
            }
            C87004d.m273024e(new AbstractC7990d.c(false, C76975c.m241308e(844870408, true, new a(modifier3, tripBookingConfirmationSheetResponse, ((C53498u) objMo12199O2).getCoroutineScope(), c2738f2M10779j, onClose, onPrimaryButtonClick), interfaceC3048aMo12172C, 54)), null, c2738f2M10779j, false, false, false, C76468a.f310182a.m239606a(), interfaceC3048aMo12172C, 1597440 | AbstractC7990d.c.f41033d | (C2738f2.f14586e << 6), 42);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uu2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76488u.m239615E(modifier3, tripBookingConfirmationSheetResponse, onClose, onPrimaryButtonClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final boolean m239614D(Function0 function0, EnumC2743g2 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it != EnumC2743g2.Hidden) {
            return false;
        }
        function0.invoke();
        return true;
    }

    /* renamed from: E */
    public static final Unit m239615E(Modifier modifier, TripBookingConfirmationSheetResponse tripBookingConfirmationSheetResponse, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m239613C(modifier, tripBookingConfirmationSheetResponse, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m239616F(Modifier modifier, TripBookingConfirmationSheetResponse tripBookingConfirmationSheetResponse, final Function0<Unit> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        TripBookingConfirmationSheetResponse tripBookingConfirmationSheetResponse2;
        Modifier modifier3;
        int i17;
        TripsUIButton tripsUIButton;
        final Modifier modifier4;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-931854740);
        int i18 = i15 & 1;
        if (i18 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
            tripBookingConfirmationSheetResponse2 = tripBookingConfirmationSheetResponse;
        } else {
            tripBookingConfirmationSheetResponse2 = tripBookingConfirmationSheetResponse;
            if ((i14 & 48) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12203Q(tripBookingConfirmationSheetResponse2) ? 32 : 16;
            }
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier4 = modifier2;
        } else {
            Modifier modifier5 = i18 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-931854740, i16, -1, "com.eg.shareduicomponents.trips.itemdetails.tripsBookingConfirmation.TripBookingConfirmationSheetContent (TripBookingConfirmationSheet.kt:121)");
            }
            final TripsUIInformationSheet tripsUIInformationSheet = tripBookingConfirmationSheetResponse2.getSheet().getTripsUIInformationSheet();
            if (tripsUIInformationSheet == null) {
                modifier3 = modifier5;
            } else {
                final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
                TripsUIPrimaryButton tripsUIPrimaryButton = tripsUIInformationSheet.getPrimaryButton().getTripsUIPrimaryButton();
                final TripsUIButton.ClickAnalytics clickAnalytics = (tripsUIPrimaryButton == null || (tripsUIButton = tripsUIPrimaryButton.getTripsUIButton()) == null) ? null : tripsUIButton.getClickAnalytics();
                m239637q(tripsUIInformationSheet, tracking, interfaceC3048aMo12172C, 0);
                Modifier modifierM7561E = C2043r1.m7561E(C2043r1.m7573h(modifier5, 0.0f, 1, null), null, false, 3, null);
                C2008g c2008g = C2008g.f10113a;
                C2008g.m mVarM7427h = c2008g.m7427h();
                InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7561E);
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
                modifier3 = modifier5;
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2044s c2044s = C2044s.f10280a;
                TripsUIInformationSheet.Toolbar toolbar = tripsUIInformationSheet.getToolbar();
                interfaceC3048aMo12172C.mo12271u(-1535485395);
                boolean zMo12203Q = ((i16 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(tripsUIInformationSheet);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: uu2.j
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C76488u.m239618H(function0, tracking, tripsUIInformationSheet);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                m239635o(toolbar, (Function0) objMo12199O, interfaceC3048aMo12172C, 0);
                Modifier modifierM7348k = C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48136D5(interfaceC3048aMo12172C, C18518c.f60318b));
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion.m12804g(), interfaceC3048aMo12172C, 48);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
                Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                m239646z(null, tripsUIInformationSheet.getGraphic(), interfaceC3048aMo12172C, 0, 1);
                TripsUIInformationSheet.Heading heading = tripsUIInformationSheet.getHeading();
                EgdsStylizedTextFragment egdsStylizedTextFragment = heading != null ? heading.getEgdsStylizedTextFragment() : null;
                interfaceC3048aMo12172C.mo12271u(-1033016550);
                if (egdsStylizedTextFragment != null) {
                    m239643w(null, egdsStylizedTextFragment, interfaceC3048aMo12172C, 0, 1);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                List<TripsUIInformationSheet.Description> listM93634b = tripsUIInformationSheet.m93634b();
                interfaceC3048aMo12172C.mo12271u(-1033009798);
                if (listM93634b == null) {
                    i17 = 0;
                } else {
                    Iterator<T> it = listM93634b.iterator();
                    while (it.hasNext()) {
                        m239640t(null, (TripsUIInformationSheet.Description) it.next(), interfaceC3048aMo12172C, 0, 1);
                    }
                    i17 = 0;
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier.Companion companion3 = Modifier.INSTANCE;
                C2049t1.m7612a(C2043r1.m7574i(companion3, C18518c.f60317a.m48136D5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, i17);
                TripsUIPrimaryButton tripsUIPrimaryButton2 = tripsUIInformationSheet.getPrimaryButton().getTripsUIPrimaryButton();
                interfaceC3048aMo12172C.mo12271u(-1033001945);
                if (tripsUIPrimaryButton2 != null) {
                    Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion3, 0.0f, 1, null), "TripBookingConfirmationSheetViewPrimaryButton");
                    EnumC82438h enumC82438h = EnumC82438h.f340254h;
                    interfaceC3048aMo12172C.mo12271u(-1032994151);
                    if ((i16 & 7168) == 2048) {
                        i17 = 1;
                    }
                    int i19 = (interfaceC3048aMo12172C.mo12203Q(clickAnalytics) ? 1 : 0) | i17 | (interfaceC3048aMo12172C.mo12203Q(tracking) ? 1 : 0);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (i19 != 0 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: uu2.k
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C76488u.m239617G(function02, clickAnalytics, tracking, (UisPrimeClientSideAnalytics) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C65974h.m207026i(tripsUIPrimaryButton2, modifierM15206a, enumC82438h, null, (Function1) objMo12199O2, interfaceC3048aMo12172C, 432, 4);
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier4 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final TripBookingConfirmationSheetResponse tripBookingConfirmationSheetResponse3 = tripBookingConfirmationSheetResponse2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uu2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76488u.m239619I(modifier4, tripBookingConfirmationSheetResponse3, function0, function02, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m239617G(Function0 function0, TripsUIButton.ClickAnalytics clickAnalytics, InterfaceC74590v interfaceC74590v, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        function0.invoke();
        C84037a.m264407d(interfaceC74590v, clickAnalytics != null ? clickAnalytics.getUisPrimeClientSideAnalytics() : null, null, null, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m239618H(Function0 function0, InterfaceC74590v interfaceC74590v, TripsUIInformationSheet tripsUIInformationSheet) {
        function0.invoke();
        C68042r.m213549l(interfaceC74590v, tripsUIInformationSheet.getToolbar().getTripsUISheetToolbar().getCloseAnalytics().getClientSideAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m239619I(Modifier modifier, TripBookingConfirmationSheetResponse tripBookingConfirmationSheetResponse, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m239616F(modifier, tripBookingConfirmationSheetResponse, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m239635o(final TripsUIInformationSheet.Toolbar toolbar, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1764917763);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12203Q(toolbar) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1764917763, i15, -1, "com.eg.shareduicomponents.trips.itemdetails.tripsBookingConfirmation.BookingConfirmationToolBar (TripBookingConfirmationSheet.kt:202)");
            }
            C29279h.m87161b(new AbstractC54976y.a(EnumC54973v.f217488e), EnumC54971t.f217476f, function0, C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "TripBookingConfirmationSheetToolbar"), 0.0f, 1, null), toolbar.getTripsUISheetToolbar().getTitle(), null, null, false, toolbar.getTripsUISheetToolbar().getCloseAccessibility(), null, null, null, null, interfaceC3048aMo12172C, AbstractC54976y.a.f217507d | 3120 | ((i15 << 3) & 896), 0, 7904);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uu2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76488u.m239636p(toolbar, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m239636p(TripsUIInformationSheet.Toolbar toolbar, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m239635o(toolbar, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m239637q(final TripsUIInformationSheet tripsUIInformationSheet, final InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1556962289);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIInformationSheet) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1556962289, i15, -1, "com.eg.shareduicomponents.trips.itemdetails.tripsBookingConfirmation.FireClickStreamAndImpressionAnalytics (TripBookingConfirmationSheet.kt:177)");
            }
            interfaceC3048aMo12172C.mo12271u(-2000478005);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12203Q(tripsUIInformationSheet);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: uu2.q
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C76488u.m239638r(interfaceC74590v, tripsUIInformationSheet);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167429i((Function0) objMo12199O, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uu2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76488u.m239639s(tripsUIInformationSheet, interfaceC74590v, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m239638r(InterfaceC74590v interfaceC74590v, TripsUIInformationSheet tripsUIInformationSheet) {
        TripsEgClickStreamAnalytics.Event event;
        TripsEgClickStreamEvent tripsEgClickStreamEvent;
        C84037a.m264406c(interfaceC74590v, tripsUIInformationSheet.getImpressionAnalytics().getClientSideImpressionEventAnalytics(), null, 2, null);
        TripsUIInformationSheet.ClickStreamAnalytics clickStreamAnalytics = tripsUIInformationSheet.getClickStreamAnalytics();
        TripsEgClickStreamAnalytics tripsEgClickStreamAnalytics = clickStreamAnalytics != null ? clickStreamAnalytics.getTripsEgClickStreamAnalytics() : null;
        if (tripsEgClickStreamAnalytics != null && (event = tripsEgClickStreamAnalytics.getEvent()) != null && (tripsEgClickStreamEvent = event.getTripsEgClickStreamEvent()) != null) {
            interfaceC74590v.track(new BookingConfirmationViewed(new Event(tripsEgClickStreamEvent.getEventType(), tripsEgClickStreamEvent.getEventCategory(), tripsEgClickStreamEvent.getEventName(), tripsEgClickStreamEvent.getEventVersion(), tripsEgClickStreamEvent.getActionLocation(), null, null, null, 224, null)), tripsUIInformationSheet.getClickStreamAnalytics().getTripsEgClickStreamAnalytics().getPayload());
        }
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m239639s(TripsUIInformationSheet tripsUIInformationSheet, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m239637q(tripsUIInformationSheet, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m239640t(Modifier modifier, final TripsUIInformationSheet.Description description, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1122749337);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(description) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1122749337, i16, -1, "com.eg.shareduicomponents.trips.itemdetails.tripsBookingConfirmation.SheetDescription (TripBookingConfirmationSheet.kt:237)");
            }
            final String accessibility = description.getEgdsStylizedTextFragment().getAccessibility();
            if (accessibility == null) {
                accessibility = description.getEgdsStylizedTextFragment().getText();
            }
            String text = description.getEgdsStylizedTextFragment().getText();
            AbstractC52073a.d dVar = new AbstractC52073a.d(EnumC52076d.f208148e, null, C33519j.INSTANCE.m99525a(), null, 10, null);
            Modifier modifierM15206a = C3519q2.m15206a(modifier3, "TripBookingConfirmationSheetViewDescription");
            interfaceC3048aMo12172C.mo12271u(-1643815251);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(accessibility);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: uu2.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C76488u.m239641u(accessibility, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(text, dVar, C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.d.f208128f << 3, 56);
            C2049t1.m7612a(C2043r1.m7574i(modifier3, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uu2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76488u.m239642v(modifier3, description, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m239641u(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m239642v(Modifier modifier, TripsUIInformationSheet.Description description, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m239640t(modifier, description, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m239643w(final Modifier modifier, final EgdsStylizedTextFragment egdsStylizedTextFragment, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(898348813);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(egdsStylizedTextFragment) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(898348813, i16, -1, "com.eg.shareduicomponents.trips.itemdetails.tripsBookingConfirmation.SheetHeading (TripBookingConfirmationSheet.kt:219)");
            }
            final String accessibility = egdsStylizedTextFragment.getAccessibility();
            if (accessibility == null) {
                accessibility = egdsStylizedTextFragment.getText();
            }
            EgdsHeading egdsHeading = new EgdsHeading(egdsStylizedTextFragment.getText(), um0.f202304k);
            EnumC39133a enumC39133a = EnumC39133a.f151750h;
            Modifier modifierM15206a = C3519q2.m15206a(C3352y.m14165b(modifier, "TripBookingConfirmationSheetViewHeading"), "TripBookingConfirmationSheetViewHeading");
            interfaceC3048aMo12172C.mo12271u(-1209346893);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(accessibility);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: uu2.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C76488u.m239644x(accessibility, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C62931l.m195906b(C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), egdsHeading, enumC39133a, null, 0, interfaceC3048aMo12172C, 384, 24);
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uu2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76488u.m239645y(modifier, egdsStylizedTextFragment, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m239644x(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m239645y(Modifier modifier, EgdsStylizedTextFragment egdsStylizedTextFragment, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m239643w(modifier, egdsStylizedTextFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m239646z(Modifier modifier, final TripsUIInformationSheet.Graphic graphic, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        final Modifier modifier2;
        int i16;
        Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1716493676);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = i14 | (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2);
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(graphic) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1716493676, i16, -1, "com.eg.shareduicomponents.trips.itemdetails.tripsBookingConfirmation.SheetIcon (TripBookingConfirmationSheet.kt:255)");
            }
            Illustration illustration = graphic != null ? graphic.getIllustration() : null;
            if (illustration == null) {
                modifier3 = modifier4;
            } else {
                C18518c c18518c = C18518c.f60317a;
                int i18 = C18518c.f60318b;
                Modifier modifierM15206a = C3519q2.m15206a(C3352y.m14165b(C2043r1.m7574i(C2043r1.m7557A(modifier4, c18518c.m48151F4(interfaceC3048aMo12172C, i18)), c18518c.m48151F4(interfaceC3048aMo12172C, i18)), "TripBookingConfirmationSheetViewIcon"), "TripBookingConfirmationSheetViewIcon");
                interfaceC3048aMo12172C.mo12271u(-1007383395);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: uu2.o
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C76488u.m239611A((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                modifier3 = modifier4;
                C18399a0.m45666b(new AbstractC62206h.Remote(illustration.getUrl(), false, null, false, 12, null), C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), null, new AbstractC62205g.FillMaxHeight(0.0f, 1, null), EnumC62199a.f247575l, new EGDSImageRoundCorner(EnumC62203e.f247604e, null, 2, null), EnumC62201c.f247586d, 0, false, null, null, null, null, interfaceC3048aMo12172C, 1794048, 0, 8068);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, c18518c.m48120B5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uu2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76488u.m239612B(modifier2, graphic, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
