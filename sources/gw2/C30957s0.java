package gw2;

import android.content.Context;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.material.C2738f2;
import androidx.compose.material.C2749h3;
import androidx.compose.material.EnumC2739f3;
import androidx.compose.material.EnumC2754i3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import ge.EgdsStandardBadge;
import gw2.C30957s0;
import io.ably.lib.transport.Defaults;
import iq1.C35325f;
import java.util.List;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import p307i2.C33519j;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import rb0.ManageExternalItemsForwardEmailAction;
import rz2.C66903q;
import t50.TripsUIButton;
import t50.TripsUISheetToolbar;
import t50.TripsUIToast;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xv2.C84037a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ForwardEmailSheet.kt */
@Metadata(m122959d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001aA\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a9\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a!\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a/\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00130\u00192\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a;\u0010\"\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001d2\u0018\u0010!\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u001f2\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\"\u0010#\u001a5\u0010&\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b&\u0010'\"\u0018\u0010+\u001a\u00020(*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*\"\u0018\u0010/\u001a\u00020,*\u00020\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.\"\u0018\u00103\u001a\u000200*\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u00102\"\u0018\u00106\u001a\u00020$*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00068²\u0006\f\u00107\u001a\u00020\r8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lrb0/j1;", "content", "Landroidx/compose/material/f2;", "state", "Lkotlin/Function0;", "", "onDismiss", "Landroidx/compose/ui/Modifier;", "modifier", "Lgw2/t0;", "viewModel", "n", "(Lrb0/j1;Landroidx/compose/material/f2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lgw2/t0;Landroidx/compose/runtime/a;II)V", "", "showSnackBar", "Landroidx/compose/material/h3;", "snackBarHostState", "t", "(Lrb0/j1;ZLgw2/t0;Landroidx/compose/ui/Modifier;Landroidx/compose/material/h3;Landroidx/compose/runtime/a;II)V", "", "primary", "Lge/r7;", "badge", "r", "(Ljava/lang/String;Lge/r7;Landroidx/compose/runtime/a;I)V", "", "secondaries", "l", "(Ljava/lang/String;Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lrb0/j1$d;", "copyEmailButton", "Lkotlin/Function2;", "Landroid/content/Context;", "copyToClipboard", "i", "(Lrb0/j1$d;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lt50/r4;", "toast", Defaults.ABLY_VERSION_PARAM, "(ZLt50/r4;Landroidx/compose/material/h3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lt50/g4;", "C", "(Lrb0/j1;)Lt50/g4;", "toolbar", "Lt50/c1;", "A", "(Lrb0/j1$d;)Lt50/c1;", "button", "Lke/n;", "B", "(Lt50/r4;)Lke/n;", "toastAnalytics", "D", "(Lrb0/j1;)Lt50/r4;", "tripsUIToast", "snackBar", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gw2.s0 */
/* loaded from: classes2.dex */
public final class C30957s0 {

    /* compiled from: ForwardEmailSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gw2.s0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f115820d;

        /* renamed from: e */
        public final /* synthetic */ String f115821e;

        /* renamed from: f */
        public final /* synthetic */ List<String> f115822f;

        public a(Modifier modifier, String str, List<String> list) {
            this.f115820d = modifier;
            this.f115821e = str;
            this.f115822f = list;
        }

        /* renamed from: i */
        public static final Unit m92308i(String str, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, str);
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m92309k(String str, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, str);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m92310h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1809422444, i14, -1, "com.eg.shareduicomponents.trips.tripItems.external.CardSection.<anonymous> (ForwardEmailSheet.kt:189)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(this.f115820d, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(modifierM7573h, c18518c.m48120B5(interfaceC3048a, i15));
            final String str = this.f115821e;
            List<String> list = this.f115822f;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7348k);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            AbstractC52073a.d dVar = new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-90090045);
            boolean zMo12268t = interfaceC3048a.mo12268t(str);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: gw2.q0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C30957s0.a.m92308i(str, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18465v0.m46468a(str, dVar, C77028m.m241498f(companion2, false, (Function1) objMo12199O, 1, null), 0, 0, null, interfaceC3048a, AbstractC52073a.d.f208128f << 3, 56);
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48517z5(interfaceC3048a, i15)), interfaceC3048a, 0);
            interfaceC3048a.mo12271u(-90084393);
            for (final String str2 : list) {
                AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
                Modifier.Companion companion3 = Modifier.INSTANCE;
                interfaceC3048a.mo12271u(1448412548);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(str2);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: gw2.r0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C30957s0.a.m92309k(str2, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C18465v0.m46468a(str2, cVar, C77028m.m241498f(companion3, false, (Function1) objMo12199O2, 1, null), 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 56);
                interfaceC3048a.mo12271u(-90077192);
                if (!Intrinsics.m123810e(str2, CollectionsKt.m123304G0(list))) {
                    C2049t1.m7612a(C2043r1.m7574i(companion3, C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
                }
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m92310h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ForwardEmailSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gw2.s0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ManageExternalItemsForwardEmailAction f115823d;

        /* renamed from: e */
        public final /* synthetic */ C30960t0 f115824e;

        /* renamed from: f */
        public final /* synthetic */ C2749h3 f115825f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f115826g;

        public b(ManageExternalItemsForwardEmailAction manageExternalItemsForwardEmailAction, C30960t0 c30960t0, C2749h3 c2749h3, InterfaceC53426d3<Boolean> interfaceC53426d3) {
            this.f115823d = manageExternalItemsForwardEmailAction;
            this.f115824e = c30960t0;
            this.f115825f = c2749h3;
            this.f115826g = interfaceC53426d3;
        }

        /* renamed from: a */
        public final void m92311a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1179038615, i14, -1, "com.eg.shareduicomponents.trips.tripItems.external.ForwardEmailSheet.<anonymous>.<anonymous> (ForwardEmailSheet.kt:86)");
            }
            C30957s0.m92299t(this.f115823d, C30957s0.m92294o(this.f115826g), this.f115824e, null, this.f115825f, interfaceC3048a, 24576, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m92311a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ForwardEmailSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gw2.s0$c */
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function2<Context, String, Unit> {
        public c(Object obj) {
            super(2, obj, C30960t0.class, "copyToClipboard", "copyToClipboard(Landroid/content/Context;Ljava/lang/String;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Context context, String str) {
            m92312r(context, str);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m92312r(Context p04, String p14) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            Intrinsics.checkNotNullParameter(p14, "p1");
            ((C30960t0) this.receiver).m92313o3(p04, p14);
        }
    }

    /* compiled from: ForwardEmailSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gw2.s0$d */
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function0<Unit> {
        public d(Object obj) {
            super(0, obj, C30960t0.class, "onSnackBarDismissed", "onSnackBarDismissed()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((C30960t0) this.receiver).m92315q3();
        }
    }

    /* compiled from: ForwardEmailSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItems.external.ForwardEmailSheetKt$ShowCopyEmailSnackBar$1$1", m123675f = "ForwardEmailSheet.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: gw2.s0$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f115827d;

        /* renamed from: e */
        public final /* synthetic */ boolean f115828e;

        /* renamed from: f */
        public final /* synthetic */ TripsUIToast f115829f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f115830g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f115831h;

        /* renamed from: i */
        public final /* synthetic */ C2749h3 f115832i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f115833j;

        /* compiled from: ForwardEmailSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItems.external.ForwardEmailSheetKt$ShowCopyEmailSnackBar$1$1$1$1", m123675f = "ForwardEmailSheet.kt", m123676l = {261}, m123677m = "invokeSuspend")
        /* renamed from: gw2.s0$e$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f115834d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC74590v f115835e;

            /* renamed from: f */
            public final /* synthetic */ TripsUIToast f115836f;

            /* renamed from: g */
            public final /* synthetic */ C2749h3 f115837g;

            /* renamed from: h */
            public final /* synthetic */ Function0<Unit> f115838h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC74590v interfaceC74590v, TripsUIToast tripsUIToast, C2749h3 c2749h3, Function0<Unit> function0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f115835e = interfaceC74590v;
                this.f115836f = tripsUIToast;
                this.f115837g = c2749h3;
                this.f115838h = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f115835e, this.f115836f, this.f115837g, this.f115838h, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                a aVar;
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f115834d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C84037a.m264406c(this.f115835e, C30957s0.m92277B(this.f115836f), null, 2, null);
                    C2749h3 c2749h3 = this.f115837g;
                    String text = this.f115836f.getText();
                    EnumC2739f3 enumC2739f3 = EnumC2739f3.Short;
                    this.f115834d = 1;
                    aVar = this;
                    obj = C2749h3.m10859e(c2749h3, text, null, enumC2739f3, aVar, 2, null);
                    if (obj == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    aVar = this;
                }
                if (((EnumC2754i3) obj) == EnumC2754i3.Dismissed) {
                    aVar.f115838h.invoke();
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z14, TripsUIToast tripsUIToast, InterfaceC84103o0 interfaceC84103o0, InterfaceC74590v interfaceC74590v, C2749h3 c2749h3, Function0<Unit> function0, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f115828e = z14;
            this.f115829f = tripsUIToast;
            this.f115830g = interfaceC84103o0;
            this.f115831h = interfaceC74590v;
            this.f115832i = c2749h3;
            this.f115833j = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f115828e, this.f115829f, this.f115830g, this.f115831h, this.f115832i, this.f115833j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f115827d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f115828e) {
                C84086k.m264625d(this.f115830g, null, null, new a(this.f115831h, this.f115829f, this.f115832i, this.f115833j, null), 3, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final TripsUIButton m92276A(ManageExternalItemsForwardEmailAction.CopyEmailButton copyEmailButton) {
        return copyEmailButton.getCopyTextToClipboardButton().getButton().getTripsUIButton();
    }

    /* renamed from: B */
    public static final ClientSideImpressionEventAnalytics m92277B(TripsUIToast tripsUIToast) {
        return tripsUIToast.getAnalytics().getClientSideImpressionEventAnalytics();
    }

    /* renamed from: C */
    public static final TripsUISheetToolbar m92278C(ManageExternalItemsForwardEmailAction manageExternalItemsForwardEmailAction) {
        return manageExternalItemsForwardEmailAction.getToolbarWrapper().getForwardEmailSheetToolbarWrapper().getToolbar().getTripsUISheetToolbar();
    }

    /* renamed from: D */
    public static final TripsUIToast m92279D(ManageExternalItemsForwardEmailAction manageExternalItemsForwardEmailAction) {
        return manageExternalItemsForwardEmailAction.getToast().getTripsUIToast();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m92288i(final rb0.ManageExternalItemsForwardEmailAction.CopyEmailButton r24, final kotlin.jvm.functions.Function2<? super android.content.Context, ? super java.lang.String, kotlin.Unit> r25, androidx.compose.p019ui.Modifier r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gw2.C30957s0.m92288i(rb0.j1$d, kotlin.jvm.functions.Function2, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m92289j(Function2 function2, Context context, ManageExternalItemsForwardEmailAction.CopyEmailButton copyEmailButton) {
        function2.invoke(context, copyEmailButton.getCopyTextToClipboardButton().getContent());
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m92290k(ManageExternalItemsForwardEmailAction.CopyEmailButton copyEmailButton, Function2 function2, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92288i(copyEmailButton, function2, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m92291l(final java.lang.String r22, final java.util.List<java.lang.String> r23, androidx.compose.p019ui.Modifier r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gw2.C30957s0.m92291l(java.lang.String, java.util.List, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m92292m(String str, List list, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92291l(str, list, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0179  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m92293n(@org.jetbrains.annotations.NotNull final rb0.ManageExternalItemsForwardEmailAction r30, @org.jetbrains.annotations.NotNull final androidx.compose.material.C2738f2 r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r32, androidx.compose.p019ui.Modifier r33, gw2.C30960t0 r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 689
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gw2.C30957s0.m92293n(rb0.j1, androidx.compose.material.f2, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, gw2.t0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o */
    public static final boolean m92294o(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: p */
    public static final Unit m92295p(Function0 function0, C30960t0 c30960t0) {
        function0.invoke();
        c30960t0.m92315q3();
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m92296q(ManageExternalItemsForwardEmailAction manageExternalItemsForwardEmailAction, C2738f2 c2738f2, Function0 function0, Modifier modifier, C30960t0 c30960t0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92293n(manageExternalItemsForwardEmailAction, c2738f2, function0, modifier, c30960t0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m92297r(String str, final EgdsStandardBadge egdsStandardBadge, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(576896714);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(egdsStandardBadge) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(576896714, i15, -1, "com.eg.shareduicomponents.trips.tripItems.external.HeaderSection (ForwardEmailSheet.kt:153)");
            }
            interfaceC3048aMo12172C.mo12271u(1406204203);
            if (egdsStandardBadge != null) {
                C35325f.m105605c(C3519q2.m15206a(Modifier.INSTANCE, "forward-email-badge-tag"), egdsStandardBadge, null, interfaceC3048aMo12172C, (i15 & 112) | 6, 4);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion = Modifier.INSTANCE;
            C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            str2 = str;
            C18465v0.m46468a(str2, new AbstractC52073a.g(EnumC52076d.f208149f, null, C33519j.INSTANCE.m99530f(), null, 10, null), C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "forward-email-header-tag"), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | 384 | (AbstractC52073a.g.f208131f << 3), 56);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gw2.n0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30957s0.m92298s(str2, egdsStandardBadge, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m92298s(String str, EgdsStandardBadge egdsStandardBadge, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m92297r(str, egdsStandardBadge, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0249  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m92299t(final rb0.ManageExternalItemsForwardEmailAction r19, final boolean r20, final gw2.C30960t0 r21, androidx.compose.p019ui.Modifier r22, final androidx.compose.material.C2749h3 r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 712
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gw2.C30957s0.m92299t(rb0.j1, boolean, gw2.t0, androidx.compose.ui.Modifier, androidx.compose.material.h3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: u */
    public static final Unit m92300u(ManageExternalItemsForwardEmailAction manageExternalItemsForwardEmailAction, boolean z14, C30960t0 c30960t0, Modifier modifier, C2749h3 c2749h3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92299t(manageExternalItemsForwardEmailAction, z14, c30960t0, modifier, c2749h3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m92301v(final boolean z14, final TripsUIToast tripsUIToast, final C2749h3 c2749h3, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        boolean z15;
        int i15;
        C2749h3 c2749h32;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-901579066);
        if ((i14 & 6) == 0) {
            z15 = z14;
            i15 = (interfaceC3048aMo12172C.mo12274v(z15) ? 4 : 2) | i14;
        } else {
            z15 = z14;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tripsUIToast) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            c2749h32 = c2749h3;
            i15 |= interfaceC3048aMo12172C.mo12268t(c2749h32) ? 256 : 128;
        } else {
            c2749h32 = c2749h3;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-901579066, i15, -1, "com.eg.shareduicomponents.trips.tripItems.external.ShowCopyEmailSnackBar (ForwardEmailSheet.kt:251)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            Boolean boolValueOf = Boolean.valueOf(z15);
            interfaceC3048aMo12172C.mo12271u(1009110281);
            int i16 = i15 & 14;
            boolean zMo12203Q = (i16 == 4) | interfaceC3048aMo12172C.mo12203Q(tripsUIToast) | interfaceC3048aMo12172C.mo12203Q(coroutineScope) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i15 & 896) == 256) | ((i15 & 7168) == 2048);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                e eVar = new e(z15, tripsUIToast, coroutineScope, tracking, c2749h32, function0, null);
                interfaceC3048aMo12172C.mo12187I(eVar);
                objMo12199O2 = eVar;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(boolValueOf, (Function2) objMo12199O2, interfaceC3048aMo12172C, i16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gw2.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30957s0.m92302w(z14, tripsUIToast, c2749h3, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m92302w(boolean z14, TripsUIToast tripsUIToast, C2749h3 c2749h3, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m92301v(z14, tripsUIToast, c2749h3, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
