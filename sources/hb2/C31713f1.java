package hb2;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18461t0;
import com.expediagroup.egds.tokens.C18516a;
import du3.C23268a;
import hb2.C31713f1;
import kb2.TripsPriceAlertSwitchCardVM;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p396l2.C42759h;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import s72.C68042r;
import tz2.InterfaceC74590v;
import xv3.InterfaceC84103o0;

/* compiled from: TripsPriceAlertSwitchCard.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a5\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lkb2/k1;", "viewModel", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "", "", "onNotificationsToggleChanged", "b", "(Lkb2/k1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hb2.f1 */
/* loaded from: classes19.dex */
public final class C31713f1 {

    /* compiled from: TripsPriceAlertSwitchCard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.legacy.trips.composables.TripsPriceAlertSwitchCardKt$TripsPriceAlertSwitchCard$1$1$1", m123675f = "TripsPriceAlertSwitchCard.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: hb2.f1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f119218d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f119219e;

        /* renamed from: f */
        public final /* synthetic */ ClientSideAnalytics f119220f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f119219e = interfaceC74590v;
            this.f119220f = clientSideAnalytics;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f119219e, this.f119220f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f119218d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C68042r.m213549l(this.f119219e, this.f119220f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsPriceAlertSwitchCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hb2.f1$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsPriceAlertSwitchCardVM f119221d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Boolean, Unit> f119222e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f119223f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f119224g;

        /* JADX WARN: Multi-variable type inference failed */
        public b(TripsPriceAlertSwitchCardVM tripsPriceAlertSwitchCardVM, Function1<? super Boolean, Unit> function1, InterfaceC74590v interfaceC74590v, Modifier modifier) {
            this.f119221d = tripsPriceAlertSwitchCardVM;
            this.f119222e = function1;
            this.f119223f = interfaceC74590v;
            this.f119224g = modifier;
        }

        /* renamed from: i */
        public static final Unit m94165i(TripsPriceAlertSwitchCardVM tripsPriceAlertSwitchCardVM, Function1 function1, InterfaceC74590v interfaceC74590v, boolean z14) {
            tripsPriceAlertSwitchCardVM.m116725a();
            function1.invoke(Boolean.valueOf(z14));
            C68042r.m213549l(interfaceC74590v, tripsPriceAlertSwitchCardVM.m116727c());
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m94166k(TripsPriceAlertSwitchCardVM tripsPriceAlertSwitchCardVM, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, tripsPriceAlertSwitchCardVM.m116728d());
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m94167h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1702866399, i14, -1, "com.eg.shareduicomponents.legacy.trips.composables.TripsPriceAlertSwitchCard.<anonymous> (TripsPriceAlertSwitchCard.kt:53)");
            }
            String strM116731g = this.f119221d.m116731g();
            interfaceC3048a.mo12271u(-289632071);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f119221d) | interfaceC3048a.mo12268t(this.f119222e) | interfaceC3048a.mo12203Q(this.f119223f);
            final TripsPriceAlertSwitchCardVM tripsPriceAlertSwitchCardVM = this.f119221d;
            final Function1<Boolean, Unit> function1 = this.f119222e;
            final InterfaceC74590v interfaceC74590v = this.f119223f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: hb2.g1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C31713f1.b.m94165i(tripsPriceAlertSwitchCardVM, function1, interfaceC74590v, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function12 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            Modifier modifierM7348k = C1998d1.m7348k(C2043r1.m7573h(this.f119224g, 0.0f, 1, null), C42759h.m134762p(12));
            interfaceC3048a.mo12271u(-289622960);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f119221d);
            final TripsPriceAlertSwitchCardVM tripsPriceAlertSwitchCardVM2 = this.f119221d;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: hb2.h1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C31713f1.b.m94166k(tripsPriceAlertSwitchCardVM2, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C18461t0.m46410a(strM116731g, function12, C3519q2.m15206a(C1882e.m6778d(C77028m.m241498f(modifierM7348k, false, (Function1) objMo12199O2, 1, null), C18516a.f60310a.m46891G0(interfaceC3048a, C18516a.f60311b), null, 2, null), "priceAlertSwitchCard"), this.f119221d.m116732h(), null, this.f119221d.getIsEnabled(), null, interfaceC3048a, 0, 80);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m94167h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m94161b(@org.jetbrains.annotations.NotNull final kb2.TripsPriceAlertSwitchCardVM r17, androidx.compose.p019ui.Modifier r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hb2.C31713f1.m94161b(kb2.k1, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m94162c(TripsPriceAlertSwitchCardVM tripsPriceAlertSwitchCardVM, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m94161b(tripsPriceAlertSwitchCardVM, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
