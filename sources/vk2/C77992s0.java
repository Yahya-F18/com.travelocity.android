package vk2;

import android.content.res.Resources;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.packages.C9330R;
import dd3.EnumC21639b;
import dd3.EnumC21643f;
import du3.C23268a;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p307i2.C33520k;
import p607t1.C71323b;
import p607t1.C71330i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p699wb.PackagePriceSummaryQuery;
import p755xw.MishopUIDialogTrigger;
import p755xw.MishopUIFullscreenDialog2;
import p755xw.MishopUINonFullscreenDialog;
import p755xw.MishopUIText;
import pc3.EnumC59867a;
import rz2.C66903q;
import s72.C68037m;
import s72.C68038n;
import s72.C68042r;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;

/* compiled from: PackagePriceSummary.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a{\u0010\u0012\u001a\u00020\r2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\b2!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\r0\bH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0085\u0001\u0010\u0018\u001a\u00020\r2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\b2!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\r0\bH\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u000f\u0010\u001a\u001a\u00020\rH\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u000f\u0010\u001c\u001a\u00020\rH\u0003¢\u0006\u0004\b\u001c\u0010\u001b\u001a:\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u001d2!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\bH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0019\u0010\"\u001a\u00020\r2\b\u0010!\u001a\u0004\u0018\u00010 H\u0003¢\u0006\u0004\b\"\u0010#\u001a<\u0010'\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010 2!\u0010&\u001a\u001d\u0012\u0013\u0012\u00110$¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\r0\bH\u0003¢\u0006\u0004\b'\u0010(\u001aK\u0010.\u001a\u00020\r2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010+\u001a\u0004\u0018\u00010)2\b\u0010,\u001a\u0004\u0018\u00010$2\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0-H\u0003¢\u0006\u0004\b.\u0010/\u001a\u0015\u00101\u001a\u0004\u0018\u000100*\u00020\tH\u0002¢\u0006\u0004\b1\u00102¨\u00066²\u0006\u000e\u00103\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0016\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0017\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002²\u0006\u0010\u00104\u001a\u0004\u0018\u00010\u00148\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00105\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lwb/s0$g;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "", "enableCheckoutButton", "Lkotlin/Function1;", "Lxw/z0;", "Lkotlin/ParameterName;", "name", "dialogData", "", "showPriceDetails", "Lwb/s0$b;", "checkoutDetailsData", "onCheckoutClick", "F", "(Ln0/d3;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lwb/s0$n;", "data", "isLoading", "isError", "S", "(Landroidx/compose/ui/Modifier;Lwb/s0$n;ZZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "l0", "(Landroidx/compose/runtime/a;I)V", "c0", "Lwb/s0$r;", "W", "(Lwb/s0$r;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lxw/w1;", "strikeThroughPriceData", "n0", "(Lxw/w1;Landroidx/compose/runtime/a;I)V", "Lke/l;", "analytics", "onDismiss", "g0", "(Lxw/w1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "checkoutButtonLabel", "checkoutButtonAccessibility", "clickAnalytics", "Lkotlin/Function0;", "B", "(Ljava/lang/String;Ljava/lang/String;Lke/l;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lxw/a0$f;", "y0", "(Lxw/z0;)Lxw/a0$f;", "shouldEnableCheckoutButton", "priceData", "showDialog", "packages_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vk2.s0 */
/* loaded from: classes2.dex */
public final class C77992s0 {

    /* compiled from: PackagePriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.packages.udp.priceSummary.PackagePriceSummaryKt$PackagePriceSummary$1$1", m123675f = "PackagePriceSummary.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: vk2.s0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f319344d;

        /* renamed from: e */
        public final /* synthetic */ boolean f319345e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f319346f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z14, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f319345e = z14;
            this.f319346f = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f319345e, this.f319346f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f319344d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C77992s0.m245073N(this.f319346f, this.f319345e);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PackagePriceSummary.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vk2.s0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f319347d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f319348e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<PackagePriceSummaryQuery.OnMishopUIPriceDetailViewSuccess> f319349f;

        public b(InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, InterfaceC53449i1<PackagePriceSummaryQuery.OnMishopUIPriceDetailViewSuccess> interfaceC53449i13) {
            this.f319347d = interfaceC53449i1;
            this.f319348e = interfaceC53449i12;
            this.f319349f = interfaceC53449i13;
        }

        /* renamed from: a */
        public final void m245137a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1964951281, i14, -1, "com.eg.shareduicomponents.packages.udp.priceSummary.PackagePriceSummary.<anonymous> (PackagePriceSummary.kt:110)");
            }
            C77992s0.m245075P(this.f319347d, true);
            C77992s0.m245077R(this.f319348e, false);
            C77992s0.m245068I(this.f319349f, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m245137a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PackagePriceSummary.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vk2.s0$c */
    public static final class c implements Function3<PackagePriceSummaryQuery.OnMishopUIPriceDetailViewFailure, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f319350d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f319351e;

        public c(InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12) {
            this.f319350d = interfaceC53449i1;
            this.f319351e = interfaceC53449i12;
        }

        /* renamed from: a */
        public final void m245138a(PackagePriceSummaryQuery.OnMishopUIPriceDetailViewFailure onMishopUIPriceDetailViewFailure, InterfaceC3048a interfaceC3048a, int i14) {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-633678848, i14, -1, "com.eg.shareduicomponents.packages.udp.priceSummary.PackagePriceSummary.<anonymous> (PackagePriceSummary.kt:119)");
            }
            C77992s0.m245075P(this.f319350d, false);
            C77992s0.m245077R(this.f319351e, true);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(PackagePriceSummaryQuery.OnMishopUIPriceDetailViewFailure onMishopUIPriceDetailViewFailure, InterfaceC3048a interfaceC3048a, Integer num) {
            m245138a(onMishopUIPriceDetailViewFailure, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PackagePriceSummary.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vk2.s0$d */
    public static final class d implements Function3<PackagePriceSummaryQuery.OnMishopUIPriceDetailViewSuccess, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f319352d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<PackagePriceSummaryQuery.OnMishopUIPriceDetailViewSuccess> f319353e;

        public d(InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<PackagePriceSummaryQuery.OnMishopUIPriceDetailViewSuccess> interfaceC53449i12) {
            this.f319352d = interfaceC53449i1;
            this.f319353e = interfaceC53449i12;
        }

        /* renamed from: a */
        public final void m245139a(PackagePriceSummaryQuery.OnMishopUIPriceDetailViewSuccess data, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(data, "data");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1927105816, i14, -1, "com.eg.shareduicomponents.packages.udp.priceSummary.PackagePriceSummary.<anonymous> (PackagePriceSummary.kt:115)");
            }
            C77992s0.m245075P(this.f319352d, false);
            C77992s0.m245068I(this.f319353e, data);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(PackagePriceSummaryQuery.OnMishopUIPriceDetailViewSuccess onMishopUIPriceDetailViewSuccess, InterfaceC3048a interfaceC3048a, Integer num) {
            m245139a(onMishopUIPriceDetailViewSuccess, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: B */
    public static final void m245061B(final String str, final String str2, final ClientSideAnalytics clientSideAnalytics, final boolean z14, final boolean z15, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1835296632);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1835296632, i15, -1, "com.eg.shareduicomponents.packages.udp.priceSummary.CheckoutButton (PackagePriceSummary.kt:372)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            final String strM223057b = C71330i.m223057b(C9330R.string.pb_details_price_summary_cta_button, interfaceC3048aMo12172C, 0);
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340254h), AbstractC82436f.d.f340245d, str == null ? strM223057b : str, false, !z14 && z15, false, null, 104, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(461015519);
            boolean zMo12268t = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12268t(strM223057b);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: vk2.p0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C77992s0.m245062C(str2, strM223057b, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), "PriceSummaryReserveButton");
            interfaceC3048aMo12172C.mo12271u(461019990);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics) | ((i15 & 458752) == 131072);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: vk2.q0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C77992s0.m245063D(tracking, clientSideAnalytics, function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O2, modifierM15206a, null, interfaceC3048aMo12172C, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vk2.r0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77992s0.m245064E(str, str2, clientSideAnalytics, z14, z15, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m245062C(String str, String str2, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (str == null) {
            str = str2;
        }
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m245063D(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, Function0 function0) {
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m245064E(String str, String str2, ClientSideAnalytics clientSideAnalytics, boolean z14, boolean z15, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m245061B(str, str2, clientSideAnalytics, z14, z15, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x023c  */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m245065F(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p699wb.PackagePriceSummaryQuery.Data>> r22, androidx.compose.p019ui.Modifier r23, final boolean r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super p755xw.MishopUIFullscreenDialog2, kotlin.Unit> r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super p699wb.PackagePriceSummaryQuery.CheckoutButtonPrimer, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 601
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vk2.C77992s0.m245065F(n0.d3, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: G */
    public static final boolean m245066G(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: H */
    public static final PackagePriceSummaryQuery.OnMishopUIPriceDetailViewSuccess m245067H(InterfaceC53449i1<PackagePriceSummaryQuery.OnMishopUIPriceDetailViewSuccess> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: I */
    public static final void m245068I(InterfaceC53449i1<PackagePriceSummaryQuery.OnMishopUIPriceDetailViewSuccess> interfaceC53449i1, PackagePriceSummaryQuery.OnMishopUIPriceDetailViewSuccess onMishopUIPriceDetailViewSuccess) {
        interfaceC53449i1.setValue(onMishopUIPriceDetailViewSuccess);
    }

    /* renamed from: J */
    public static final PackagePriceSummaryQuery.OnMishopUIPriceDetailViewSuccess m245069J(AbstractC76863d.Success PackagesEGResultHandler) {
        Intrinsics.checkNotNullParameter(PackagesEGResultHandler, "$this$PackagesEGResultHandler");
        return ((PackagePriceSummaryQuery.Data) PackagesEGResultHandler.mo240752a()).getPackageDetails().getPriceDetails().getOnMishopUIPriceDetailViewSuccess();
    }

    /* renamed from: K */
    public static final PackagePriceSummaryQuery.OnMishopUIPriceDetailViewFailure m245070K(AbstractC76863d.Error PackagesEGResultHandler) {
        PackagePriceSummaryQuery.PackageDetails packageDetails;
        PackagePriceSummaryQuery.PriceDetails priceDetails;
        Intrinsics.checkNotNullParameter(PackagesEGResultHandler, "$this$PackagesEGResultHandler");
        PackagePriceSummaryQuery.Data data = (PackagePriceSummaryQuery.Data) PackagesEGResultHandler.mo240752a();
        if (data == null || (packageDetails = data.getPackageDetails()) == null || (priceDetails = packageDetails.getPriceDetails()) == null) {
            return null;
        }
        return priceDetails.getOnMishopUIPriceDetailViewFailure();
    }

    /* renamed from: L */
    public static final List m245071L(PackagePriceSummaryQuery.OnMishopUIPriceDetailViewSuccess PackagesEGResultHandler) {
        Intrinsics.checkNotNullParameter(PackagesEGResultHandler, "$this$PackagesEGResultHandler");
        return C41062e.m123518e(Unit.f159932a);
    }

    /* renamed from: M */
    public static final Unit m245072M(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, boolean z14, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m245065F(interfaceC53426d3, modifier, z14, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m245073N(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: O */
    public static final boolean m245074O(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: P */
    public static final void m245075P(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: Q */
    public static final boolean m245076Q(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: R */
    public static final void m245077R(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0120  */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m245078S(androidx.compose.p019ui.Modifier r25, final p699wb.PackagePriceSummaryQuery.OnMishopUIPriceDetailViewSuccess r26, boolean r27, boolean r28, final boolean r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super p755xw.MishopUIFullscreenDialog2, kotlin.Unit> r30, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super p699wb.PackagePriceSummaryQuery.CheckoutButtonPrimer, kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 855
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vk2.C77992s0.m245078S(androidx.compose.ui.Modifier, wb.s0$n, boolean, boolean, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: T */
    public static final Unit m245079T(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m245080U(PackagePriceSummaryQuery.CheckoutButtonPrimer checkoutButtonPrimer, Function1 function1) {
        if (checkoutButtonPrimer != null) {
            function1.invoke(checkoutButtonPrimer);
        }
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m245081V(Modifier modifier, PackagePriceSummaryQuery.OnMishopUIPriceDetailViewSuccess onMishopUIPriceDetailViewSuccess, boolean z14, boolean z15, boolean z16, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m245078S(modifier, onMishopUIPriceDetailViewSuccess, z14, z15, z16, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final void m245082W(final PackagePriceSummaryQuery.PricePresentationAndSummary pricePresentationAndSummary, final Function1<? super MishopUIFullscreenDialog2, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1474924216);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(pricePresentationAndSummary) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1474924216, i16, -1, "com.eg.shareduicomponents.packages.udp.priceSummary.PriceBreakup (PackagePriceSummary.kt:234)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            final PackagePriceSummaryQuery.PriceSummary priceSummary = pricePresentationAndSummary.getPriceSummary();
            final String text = priceSummary.getTitle().getMishopUIText().getText();
            MishopUIText mishopUIText = priceSummary.getDisplayPrice().getMishopUIText();
            PackagePriceSummaryQuery.StrikeThroughPriceDialog strikeThroughPriceDialog = priceSummary.getStrikeThroughPriceDialog();
            MishopUINonFullscreenDialog mishopUINonFullscreenDialog = strikeThroughPriceDialog != null ? strikeThroughPriceDialog.getMishopUINonFullscreenDialog() : null;
            final MishopUIFullscreenDialog2 mishopUIFullscreenDialog2 = pricePresentationAndSummary.getPricePresentationDialog().getMishopUIFullscreenDialog2();
            AbstractC52073a.b bVar = new AbstractC52073a.b(null, null, 0, null, 15, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-2018798050);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(text);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: vk2.s
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C77992s0.m245083X(text, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            MishopUINonFullscreenDialog mishopUINonFullscreenDialog2 = mishopUINonFullscreenDialog;
            C18465v0.m46468a(text, bVar, C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), "PriceSummaryComponentTitle"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
            Modifier modifierM15206a = C3519q2.m15206a(companion, "PriceSummaryPriceBreakupRoot");
            interfaceC3048aMo12172C.mo12271u(-2018790703);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(priceSummary);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: vk2.t
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C77992s0.m245084Y(priceSummary, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM15206a, (Function1) objMo12199O2);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), companion2.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241495c);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C18465v0.m46468a(mishopUIText.getText(), new AbstractC52073a.e(C68038n.m213519a(mishopUIText.getWeight()), C68037m.m213518a(mishopUIText.getTheme()), 0, null, 12, null), C2038p1.f10238a.mo7513c(C1998d1.m7352o(companion, 0.0f, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null), companion2.m12806i()), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.e.f208129f << 3, 56);
            m245113n0(mishopUINonFullscreenDialog2, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            final MishopUIDialogTrigger.OnMishopUIDialogLinkTrigger onMishopUIDialogLinkTriggerM245135y0 = m245135y0(mishopUIFullscreenDialog2);
            if (onMishopUIDialogLinkTriggerM245135y0 != null) {
                AbstractC72106j.c cVar = new AbstractC72106j.c(onMishopUIDialogLinkTriggerM245135y0.getLabel(), EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null);
                interfaceC3048aMo12172C.mo12271u(847907685);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(onMishopUIDialogLinkTriggerM245135y0);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: vk2.u
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C77992s0.m245085Z(onMishopUIDialogLinkTriggerM245135y0, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM15206a2 = C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O3, 1, null), "PriceSummaryPriceDetailsLink");
                interfaceC3048aMo12172C.mo12271u(847901530);
                boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(onMishopUIDialogLinkTriggerM245135y0) | ((i16 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(mishopUIFullscreenDialog2);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q3 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: vk2.v
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C77992s0.m245087a0(tracking, onMishopUIDialogLinkTriggerM245135y0, function1, mishopUIFullscreenDialog2);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18409b0.m45711a(cVar, modifierM15206a2, (Function0) objMo12199O4, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 8);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vk2.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77992s0.m245089b0(pricePresentationAndSummary, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: X */
    public static final Unit m245083X(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m245084Y(PackagePriceSummaryQuery.PriceSummary priceSummary, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        String accessibility = priceSummary.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(clearAndSetSemantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m245085Z(MishopUIDialogTrigger.OnMishopUIDialogLinkTrigger onMishopUIDialogLinkTrigger, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        onMishopUIDialogLinkTrigger.getLabel();
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m245087a0(InterfaceC74590v interfaceC74590v, MishopUIDialogTrigger.OnMishopUIDialogLinkTrigger onMishopUIDialogLinkTrigger, Function1 function1, MishopUIFullscreenDialog2 mishopUIFullscreenDialog2) {
        C68042r.m213549l(interfaceC74590v, onMishopUIDialogLinkTrigger.getAnalytics().getClientSideAnalytics());
        function1.invoke(mishopUIFullscreenDialog2);
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m245089b0(PackagePriceSummaryQuery.PricePresentationAndSummary pricePresentationAndSummary, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m245082W(pricePresentationAndSummary, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final void m245091c0(InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1949406689);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1949406689, i14, -1, "com.eg.shareduicomponents.packages.udp.priceSummary.PriceBreakupError (PackagePriceSummary.kt:200)");
            }
            final String strM223057b = C71330i.m223057b(C9330R.string.pb_details_price_summary_error_text, interfaceC3048aMo12172C, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "PriceSummaryPriceBreakupErrorRoot");
            interfaceC3048aMo12172C.mo12271u(1799657042);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(strM223057b);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: vk2.x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C77992s0.m245093d0(strM223057b, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM15206a, (Function1) objMo12199O);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7559C = C2043r1.m7559C(modifierM241495c, 0.0f, c18518c.m48199L4(interfaceC3048aMo12172C, i15), 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i15)), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7559C);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            int i16 = C18515R.drawable.icon__info_outline;
            long jM223039a = C71323b.m223039a(C18515R.color.card__icon__fill_color, interfaceC3048aMo12172C, 0);
            EnumC59867a enumC59867a = EnumC59867a.f237975f;
            Modifier modifierM15206a2 = C3519q2.m15206a(companion, "PriceSummaryPriceLookupTrigger");
            interfaceC3048aMo12172C.mo12271u(1387278645);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: vk2.y
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C77992s0.m245095e0();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18470y.m46503d(i16, enumC59867a, C2258n.m8471d(modifierM15206a2, false, null, null, (Function0) objMo12199O2, 6, null), null, jM223039a, interfaceC3048aMo12172C, 48, 8);
            C18465v0.m46468a(strM223057b, new AbstractC52073a.b(null, null, 0, null, 15, null), c2038p1.mo7514d(C1998d1.m7352o(companion, 0.0f, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i15), 0.0f, 11, null)), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vk2.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77992s0.m245097f0(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d0 */
    public static final Unit m245093d0(String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, str);
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final Unit m245095e0() {
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final Unit m245097f0(int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m245091c0(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0156  */
    /* renamed from: g0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m245099g0(final p755xw.MishopUINonFullscreenDialog r21, final kotlin.jvm.functions.Function1<? super ke.ClientSideAnalytics, kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vk2.C77992s0.m245099g0(xw.w1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: h0 */
    public static final Unit m245101h0(MishopUINonFullscreenDialog mishopUINonFullscreenDialog, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m245099g0(mishopUINonFullscreenDialog, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final Unit m245103i0(ClientSideAnalytics clientSideAnalytics, Function1 function1) {
        if (clientSideAnalytics != null) {
            function1.invoke(clientSideAnalytics);
        }
        return Unit.f159932a;
    }

    /* renamed from: j0 */
    public static final Unit m245105j0(ClientSideAnalytics clientSideAnalytics, Function1 function1) {
        if (clientSideAnalytics != null) {
            function1.invoke(clientSideAnalytics);
        }
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final Unit m245107k0(MishopUINonFullscreenDialog mishopUINonFullscreenDialog, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m245099g0(mishopUINonFullscreenDialog, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final void m245109l0(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1327777764);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1327777764, i14, -1, "com.eg.shareduicomponents.packages.udp.priceSummary.PriceLoader (PackagePriceSummary.kt:186)");
            }
            EnumC21643f enumC21643f = EnumC21643f.f74847e;
            EnumC21639b enumC21639b = EnumC21639b.f74831e;
            C18449p0.m46231a(enumC21643f, enumC21639b, null, interfaceC3048aMo12172C, 54, 4);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7587v(companion, c18518c.m48517z5(interfaceC3048aMo12172C, i15)), interfaceC3048aMo12172C, 0);
            C18449p0.m46231a(EnumC21643f.f74846d, enumC21639b, null, interfaceC3048aMo12172C, 54, 4);
            C2049t1.m7612a(C2043r1.m7587v(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i15)), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vk2.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77992s0.m245111m0(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m0 */
    public static final Unit m245111m0(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m245109l0(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n0 */
    public static final void m245113n0(final MishopUINonFullscreenDialog mishopUINonFullscreenDialog, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        MishopUIDialogTrigger.PriceLockup priceLockup;
        MishopUIDialogTrigger.Analytics2 analytics;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-774823272);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(mishopUINonFullscreenDialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-774823272, i15, -1, "com.eg.shareduicomponents.packages.udp.priceSummary.StrikethroughPrice (PackagePriceSummary.kt:292)");
            }
            if (mishopUINonFullscreenDialog == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vk2.b0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C77992s0.m245115o0(mishopUINonFullscreenDialog, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            MishopUIDialogTrigger.OnMishopUIDialogPriceLockupTrigger onMishopUIDialogPriceLockupTrigger = mishopUINonFullscreenDialog.getTrigger().getMishopUIDialogTrigger().getOnMishopUIDialogPriceLockupTrigger();
            interfaceC3048aMo12172C.mo12271u(178265115);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            String strikeThroughPrice = null;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(178266648);
            if (m245117p0(interfaceC53449i1)) {
                C68042r.m213549l(tracking, (onMishopUIDialogPriceLockupTrigger == null || (analytics = onMishopUIDialogPriceLockupTrigger.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
                interfaceC3048aMo12172C.mo12271u(178270982);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(mishopUINonFullscreenDialog);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: vk2.d0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C77992s0.m245121r0(tracking, mishopUINonFullscreenDialog, interfaceC53449i1, (ClientSideAnalytics) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                m245099g0(mishopUINonFullscreenDialog, (Function1) objMo12199O2, interfaceC3048aMo12172C, i15 & 14);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion2, "PriceSummaryPriceStrikeThroughRoot");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7434o(C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            int i16 = C18515R.drawable.icon__info_outline;
            long jM223039a = C71323b.m223039a(C18515R.color.card__icon__fill_color, interfaceC3048aMo12172C, 0);
            EnumC59867a enumC59867a = EnumC59867a.f237975f;
            Modifier modifierM15206a2 = C3519q2.m15206a(FocusableKt.m6657c(companion2, false, null, 3, null), "PriceSummaryPriceLookupTrigger");
            interfaceC3048aMo12172C.mo12271u(51244017);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: vk2.e0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C77992s0.m245123s0(interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18470y.m46503d(i16, enumC59867a, C2258n.m8471d(modifierM15206a2, false, null, null, (Function0) objMo12199O3, 7, null), null, jM223039a, interfaceC3048aMo12172C, 48, 8);
            if (onMishopUIDialogPriceLockupTrigger != null && (priceLockup = onMishopUIDialogPriceLockupTrigger.getPriceLockup()) != null) {
                strikeThroughPrice = priceLockup.getStrikeThroughPrice();
            }
            if (strikeThroughPrice == null) {
                strikeThroughPrice = "";
            }
            C18465v0.m46468a(strikeThroughPrice, new AbstractC52073a.b(null, null, 0, C33520k.INSTANCE.m99539b(), 7, null), c2038p1.mo7514d(companion2), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: vk2.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77992s0.m245125t0(mishopUINonFullscreenDialog, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o0 */
    public static final Unit m245115o0(MishopUINonFullscreenDialog mishopUINonFullscreenDialog, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m245113n0(mishopUINonFullscreenDialog, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p0 */
    public static final boolean m245117p0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: q0 */
    public static final void m245119q0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: r0 */
    public static final Unit m245121r0(InterfaceC74590v interfaceC74590v, MishopUINonFullscreenDialog mishopUINonFullscreenDialog, InterfaceC53449i1 interfaceC53449i1, ClientSideAnalytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        m245119q0(interfaceC53449i1, false);
        C68042r.m213549l(interfaceC74590v, mishopUINonFullscreenDialog.getCloseAnalytics().getClientSideAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: s0 */
    public static final Unit m245123s0(InterfaceC53449i1 interfaceC53449i1) {
        m245119q0(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: t0 */
    public static final Unit m245125t0(MishopUINonFullscreenDialog mishopUINonFullscreenDialog, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m245113n0(mishopUINonFullscreenDialog, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y0 */
    public static final MishopUIDialogTrigger.OnMishopUIDialogLinkTrigger m245135y0(MishopUIFullscreenDialog2 mishopUIFullscreenDialog2) {
        return mishopUIFullscreenDialog2.getTrigger().getMishopUIDialogTrigger().getOnMishopUIDialogLinkTrigger();
    }
}
