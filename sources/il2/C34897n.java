package il2;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import dl2.C22334h1;
import dl2.C22370s;
import dl2.PriceDetailsData;
import il2.C34897n;
import io.ably.lib.transport.Defaults;
import java.util.Map;
import kotlin.C20520z;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.FullScreenDialogData;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingDialogToolbar;
import p587rx.PricePresentationDialog;
import p658v0.C76975c;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import rz2.C66903q;
import sy.Offer;
import sy.RatePlan;
import tc3.AbstractC72106j;
import tc3.EGDSInlineLinkModel;
import tc3.EGDSInlineLinks;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: PriceSummaryExtended.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\u0007\u001aq\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a;\u0010\u0012\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001aS\u0010\u001b\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\fH\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a-\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00022\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\u001dH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a%\u0010!\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00022\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\u001dH\u0003¢\u0006\u0004\b!\u0010\"\u001a;\u0010%\u001a\u00020\r2\u0006\u0010#\u001a\u00020\u00072\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\f2\u000e\b\u0002\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0\u001dH\u0007¢\u0006\u0004\b%\u0010&\u001a3\u0010*\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u00022\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020(H\u0002¢\u0006\u0004\b*\u0010+\u001a)\u0010-\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00022\b\b\u0002\u0010,\u001a\u00020\tH\u0002¢\u0006\u0004\b-\u0010.¨\u0006/"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "totalPriceLabel", "totalPriceAmount", "triggerSecondary", "triggerLabel", "Lsy/qt;", "ratePlan", "", "isLoyaltyActive", "isDateless", "Lkotlin/Function1;", "", "reserveButtonHandler", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lsy/qt;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "linkText", "r", "(Lsy/qt;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ldl2/r;", "priceDetails", "Ltz2/v;", "tracking", "dialogLocation", "Lcq1/z;", "dialogHelper", "m", "(Lsy/qt;Ldl2/r;ZLtz2/v;Ljava/lang/String;Lcq1/z;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lkotlin/Function0;", "priceDetailsDialogClickHandler", "o", "(Ltz2/v;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "C", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "roomRateDetail", "reserveDismissDialog", "x", "(Lsy/qt;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "eventName", "", "properties", "I", "(Ltz2/v;Ljava/lang/String;Ljava/util/Map;)V", "isDismiss", "G", "(Ltz2/v;Ljava/lang/String;Z)V", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: il2.n */
/* loaded from: classes2.dex */
public final class C34897n {

    /* compiled from: PriceSummaryExtended.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: il2.n$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RatePlan f133010d;

        /* renamed from: e */
        public final /* synthetic */ Function1<RatePlan, Unit> f133011e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f133012f;

        /* renamed from: g */
        public final /* synthetic */ String f133013g;

        /* renamed from: h */
        public final /* synthetic */ C20520z f133014h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(RatePlan ratePlan, Function1<? super RatePlan, Unit> function1, InterfaceC74590v interfaceC74590v, String str, C20520z c20520z) {
            this.f133010d = ratePlan;
            this.f133011e = function1;
            this.f133012f = interfaceC74590v;
            this.f133013g = str;
            this.f133014h = c20520z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m104389h(InterfaceC74590v interfaceC74590v, String str, C20520z c20520z) {
            C34897n.m104360H(interfaceC74590v, str, false, 4, null);
            C34897n.m104361I(interfaceC74590v, "purchase_button.selected", C41076s.m123584f(TuplesKt.m122991a("event.action_location", "Price Details")));
            c20520z.m59847g();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m104390g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-12623557, i14, -1, "com.eg.shareduicomponents.priceextended.DialogContent.<anonymous> (PriceSummaryExtended.kt:243)");
            }
            Modifier modifierM7563G = C2043r1.m7563G(Modifier.INSTANCE, null, false, 3, null);
            C2008g.m mVarM7420a = C2008g.f10113a.m7420a();
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            RatePlan ratePlan = this.f133010d;
            Function1<RatePlan, Unit> function1 = this.f133011e;
            final InterfaceC74590v interfaceC74590v = this.f133012f;
            final String str = this.f133013g;
            final C20520z c20520z = this.f133014h;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7420a, bVarM12804g, interfaceC3048a, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7563G);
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
            interfaceC3048a.mo12271u(-334050482);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC74590v) | interfaceC3048a.mo12268t(str) | interfaceC3048a.mo12203Q(c20520z);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: il2.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C34897n.a.m104389h(interfaceC74590v, str, c20520z);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C34897n.m104385x(ratePlan, function1, (Function0) objMo12199O, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m104390g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PriceSummaryExtended.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: il2.n$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RatePlan f133015d;

        /* renamed from: e */
        public final /* synthetic */ PriceDetailsData f133016e;

        /* renamed from: f */
        public final /* synthetic */ boolean f133017f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f133018g;

        /* renamed from: h */
        public final /* synthetic */ String f133019h;

        /* renamed from: i */
        public final /* synthetic */ C20520z f133020i;

        /* renamed from: j */
        public final /* synthetic */ Function1<RatePlan, Unit> f133021j;

        /* JADX WARN: Multi-variable type inference failed */
        public b(RatePlan ratePlan, PriceDetailsData priceDetailsData, boolean z14, InterfaceC74590v interfaceC74590v, String str, C20520z c20520z, Function1<? super RatePlan, Unit> function1) {
            this.f133015d = ratePlan;
            this.f133016e = priceDetailsData;
            this.f133017f = z14;
            this.f133018g = interfaceC74590v;
            this.f133019h = str;
            this.f133020i = c20520z;
            this.f133021j = function1;
        }

        /* renamed from: a */
        public final void m104391a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-776076970, i14, -1, "com.eg.shareduicomponents.priceextended.PriceDetailsModalDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PriceSummaryExtended.kt:208)");
            }
            C34897n.m104374m(this.f133015d, this.f133016e, this.f133017f, this.f133018g, this.f133019h, this.f133020i, this.f133021j, interfaceC3048a, (C20520z.f70476c << 15) | 24576);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m104391a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m104353A(Function1 function1, RatePlan ratePlan, Function0 function0) {
        function1.invoke(ratePlan);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m104354B(RatePlan ratePlan, Function1 function1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m104385x(ratePlan, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m104355C(String str, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str2;
        final Function0<Unit> function02;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-773767476);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
            function02 = function0;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-773767476, i16, -1, "com.eg.shareduicomponents.priceextended.RedesignLink (PriceSummaryExtended.kt:298)");
            }
            str2 = str;
            function02 = function0;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18409b0.m45711a(new AbstractC72106j.c(str, EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null), FocusableKt.m6657c(C3519q2.m15206a(Modifier.INSTANCE, "price details modal dialog link"), false, null, 3, null), function02, false, interfaceC3048a2, AbstractC72106j.c.f289105k | 48 | ((i16 << 3) & 896), 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: il2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34897n.m104356D(str2, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m104356D(String str, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m104355C(str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m104359G(InterfaceC74590v interfaceC74590v, String str, boolean z14) {
        InterfaceC74590v.a.m234672f(interfaceC74590v, TypeaheadConstants.DOT_VALUE + str + TypeaheadConstants.DOT_VALUE + (z14 ? "PriceDetailDialog.Close" : "PriceDetailDialog"), "price.breakdown.details", null, null, 12, null);
    }

    /* renamed from: H */
    public static /* synthetic */ void m104360H(InterfaceC74590v interfaceC74590v, String str, boolean z14, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = true;
        }
        m104359G(interfaceC74590v, str, z14);
    }

    /* renamed from: I */
    public static final void m104361I(InterfaceC74590v interfaceC74590v, String str, Map<String, String> map) {
        InterfaceC74590v.a.m234672f(interfaceC74590v, str, null, null, map, 6, null);
    }

    /* renamed from: m */
    public static final void m104374m(final RatePlan ratePlan, final PriceDetailsData priceDetailsData, final boolean z14, final InterfaceC74590v interfaceC74590v, final String str, final C20520z c20520z, final Function1<? super RatePlan, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        RatePlan ratePlan2;
        int i15;
        InterfaceC74590v interfaceC74590v2;
        String str2;
        Function1<? super RatePlan, Unit> function12;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-907185389);
        if ((i14 & 6) == 0) {
            ratePlan2 = ratePlan;
            i15 = (interfaceC3048aMo12172C.mo12203Q(ratePlan2) ? 4 : 2) | i14;
        } else {
            ratePlan2 = ratePlan;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(priceDetailsData) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            interfaceC74590v2 = interfaceC74590v;
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v2) ? 2048 : 1024;
        } else {
            interfaceC74590v2 = interfaceC74590v;
        }
        if ((i14 & 24576) == 0) {
            str2 = str;
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            str2 = str;
        }
        if ((196608 & i14) == 0) {
            i15 |= (262144 & i14) == 0 ? interfaceC3048aMo12172C.mo12268t(c20520z) : interfaceC3048aMo12172C.mo12203Q(c20520z) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            function12 = function1;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        } else {
            function12 = function1;
        }
        int i16 = i15;
        if ((599187 & i16) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-907185389, i16, -1, "com.eg.shareduicomponents.priceextended.DialogContent (PriceSummaryExtended.kt:238)");
            }
            int i17 = i16 >> 3;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C22334h1.m65278A(priceDetailsData, z14, false, 0.0f, 0.0f, false, false, null, null, C76975c.m241308e(-12623557, true, new a(ratePlan2, function12, interfaceC74590v2, str2, c20520z), interfaceC3048aMo12172C, 54), interfaceC3048a2, (i17 & 14) | 805306368 | (i17 & 112), 508);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: il2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34897n.m104375n(ratePlan, priceDetailsData, z14, interfaceC74590v, str, c20520z, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m104375n(RatePlan ratePlan, PriceDetailsData priceDetailsData, boolean z14, InterfaceC74590v interfaceC74590v, String str, C20520z c20520z, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m104374m(ratePlan, priceDetailsData, z14, interfaceC74590v, str, c20520z, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m104376o(final InterfaceC74590v interfaceC74590v, final String str, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1166558822);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1166558822, i15, -1, "com.eg.shareduicomponents.priceextended.DialogLink (PriceSummaryExtended.kt:272)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "price details modal dialog link");
            EnumC72105i enumC72105i = EnumC72105i.f289076g;
            interfaceC3048aMo12172C.mo12271u(720067036);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | ((i15 & 896) == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: il2.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C34897n.m104377p(interfaceC74590v, function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(new AbstractC72106j.a(new EGDSInlineLinks("", "", C41062e.m123518e(new EGDSInlineLinkModel(str, (Function0) objMo12199O))), 0, enumC72105i, false, (CharSequence) null, 26, (DefaultConstructorMarker) null), modifierM15206a, null, false, interfaceC3048aMo12172C, AbstractC72106j.a.f289092m | 48, 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: il2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34897n.m104378q(interfaceC74590v, str, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m104377p(InterfaceC74590v interfaceC74590v, Function0 function0) {
        InterfaceC74590v.a.m234672f(interfaceC74590v, "price_details.selected", null, null, C41076s.m123584f(TuplesKt.m122991a("event.action_location", "PDP Price Block")), 6, null);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m104378q(InterfaceC74590v interfaceC74590v, String str, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m104376o(interfaceC74590v, str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m104379r(@NotNull final RatePlan ratePlan, @NotNull final String linkText, final boolean z14, @NotNull final Function1<? super RatePlan, Unit> reserveButtonHandler, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Offer.PricePresentationDialog pricePresentationDialog;
        PricePresentationDialog pricePresentationDialog2;
        PricePresentationDialog.Toolbar toolbar;
        LodgingDialogToolbar lodgingDialogToolbar;
        LodgingDialogToolbar.Icon icon;
        Icon icon2;
        Offer.PricePresentation pricePresentation;
        Intrinsics.checkNotNullParameter(ratePlan, "ratePlan");
        Intrinsics.checkNotNullParameter(linkText, "linkText");
        Intrinsics.checkNotNullParameter(reserveButtonHandler, "reserveButtonHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1140043107);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(ratePlan) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(linkText) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(reserveButtonHandler) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1140043107, i16, -1, "com.eg.shareduicomponents.priceextended.PriceDetailsModalDialog (PriceSummaryExtended.kt:181)");
            }
            interfaceC3048aMo12172C.mo12271u(39879202);
            final C20520z c20520z = new C20520z();
            c20520z.m59846d(interfaceC3048aMo12172C, C20520z.f70476c);
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            RatePlan.PriceDetail priceDetail = (RatePlan.PriceDetail) CollectionsKt.m123365x0(ratePlan.m221648q(), 0);
            String description = null;
            Offer offer = priceDetail != null ? priceDetail.getOffer() : null;
            PriceDetailsData priceDetailsDataM65456s = (offer == null || (pricePresentation = offer.getPricePresentation()) == null) ? null : C22370s.m65456s(pricePresentation, offer.getPricePresentationDialog(), ratePlan.getFreeCancellation());
            if (offer != null && (pricePresentationDialog = offer.getPricePresentationDialog()) != null && (pricePresentationDialog2 = pricePresentationDialog.getPricePresentationDialog()) != null && (toolbar = pricePresentationDialog2.getToolbar()) != null && (lodgingDialogToolbar = toolbar.getLodgingDialogToolbar()) != null && (icon = lodgingDialogToolbar.getIcon()) != null && (icon2 = icon.getIcon()) != null) {
                description = icon2.getDescription();
            }
            interfaceC3048aMo12172C.mo12271u(39898716);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(priceDetailsDataM65456s) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(c20520z) | interfaceC3048aMo12172C.mo12203Q(ratePlan) | ((i16 & 896) == 256) | ((i16 & 7168) == 2048) | interfaceC3048aMo12172C.mo12268t(description);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                final String str = "RoomsAndRates";
                final String str2 = description;
                final PriceDetailsData priceDetailsData = priceDetailsDataM65456s;
                Object obj = new Function0() { // from class: il2.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C34897n.m104380s(priceDetailsData, tracking, str, c20520z, str2, ratePlan, z14, reserveButtonHandler);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(obj);
                objMo12199O = obj;
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            if (C34899p.m104395d(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(1237989900);
                m104355C(linkText, function0, interfaceC3048aMo12172C, (i16 >> 3) & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1238065540);
                m104376o(tracking, linkText, function0, interfaceC3048aMo12172C, i16 & 112);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: il2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C34897n.m104382u(ratePlan, linkText, z14, reserveButtonHandler, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m104380s(PriceDetailsData priceDetailsData, final InterfaceC74590v interfaceC74590v, final String str, C20520z c20520z, String str2, RatePlan ratePlan, boolean z14, Function1 function1) {
        if (priceDetailsData != null) {
            m104359G(interfaceC74590v, str, false);
            m104361I(interfaceC74590v, "price_details.presented", C41076s.m123584f(TuplesKt.m122991a("event.action_location", "PDP Price Block")));
            c20520z.m59848h(new FullScreenDialogData(priceDetailsData.getPriceLinkTitle(), null, null, null, null, new Function0() { // from class: il2.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C34897n.m104381t(interfaceC74590v, str);
                }
            }, C76975c.m241306c(-776076970, true, new b(ratePlan, priceDetailsData, z14, interfaceC74590v, str, c20520z, function1)), 0, str2, 158, null));
        }
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m104381t(InterfaceC74590v interfaceC74590v, String str) {
        m104360H(interfaceC74590v, str, false, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m104382u(RatePlan ratePlan, String str, boolean z14, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m104379r(ratePlan, str, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:190:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f7  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m104383v(androidx.compose.p019ui.Modifier r33, final java.lang.String r34, final java.lang.String r35, final java.lang.String r36, @org.jetbrains.annotations.NotNull final java.lang.String r37, final sy.RatePlan r38, boolean r39, boolean r40, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super sy.RatePlan, kotlin.Unit> r41, androidx.compose.runtime.InterfaceC3048a r42, final int r43, final int r44) {
        /*
            Method dump skipped, instructions count: 1188
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: il2.C34897n.m104383v(androidx.compose.ui.Modifier, java.lang.String, java.lang.String, java.lang.String, java.lang.String, sy.qt, boolean, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w */
    public static final Unit m104384w(Modifier modifier, String str, String str2, String str3, String str4, RatePlan ratePlan, boolean z14, boolean z15, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m104383v(modifier, str, str2, str3, str4, ratePlan, z14, z15, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0194  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m104385x(@org.jetbrains.annotations.NotNull final sy.RatePlan r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super sy.RatePlan, kotlin.Unit> r24, kotlin.jvm.functions.Function0<kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: il2.C34897n.m104385x(sy.qt, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: y */
    public static final Unit m104386y() {
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m104387z(String str, String str2, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        if (str == null) {
            str = str2;
        }
        C77035t.m241632d0(clearAndSetSemantics, str);
        C77035t.m241640h0(clearAndSetSemantics, true);
        return Unit.f159932a;
    }
}
