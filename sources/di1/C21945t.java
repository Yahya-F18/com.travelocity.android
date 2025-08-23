package di1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ci1.OfferTripAction;
import ci1.Offers;
import ci1.Selection;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import di1.C21945t;
import fi1.AbstractC27318b;
import fi1.EnumC27317a;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ActivityOfferFilterInput;
import md0.jc3;
import p396l2.C42759h;
import p707wk.Offers;
import pq1.C60875j;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;

/* compiled from: LXOfferCardNew.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001aO\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u009d\u0001\u0010\u001d\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062!\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\n0\b2\u001a\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\n0\u00162)\u0010\u001c\u001a%\u0012\u0004\u0012\u00020\u001a\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\n0\u0016H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a3\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00022\u001a\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\n0\u0016H\u0007¢\u0006\u0004\b\u001f\u0010 \u001a\u000f\u0010!\u001a\u00020\nH\u0007¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lci1/p;", "offerData", "Luz2/d;", "lazyOfferState", "Lmd0/jc3;", "shoppingPathType", "Lkotlin/Function1;", "Lfi1/b;", "", "onOfferCardInteractions", "m", "(Landroidx/compose/ui/Modifier;Lci1/p;Luz2/d;Lmd0/jc3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "isLoaderVisible", "offerState", "", "Lkotlin/ParameterName;", "name", "createTrip", "onResult", "Lkotlin/Function2;", "Lfi1/a;", "Lci1/o;", "tripAction", "Lmd0/z2;", "offerId", "callLazyQuery", "k", "(Landroidx/compose/ui/Modifier;ZLci1/p;Lmd0/jc3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "t", "(Lci1/p;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "r", "(Landroidx/compose/runtime/a;I)V", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: di1.t */
/* loaded from: classes18.dex */
public final class C21945t {

    /* compiled from: LXOfferCardNew.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: di1.t$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f75913d;

        /* renamed from: e */
        public final /* synthetic */ Offers f75914e;

        /* renamed from: f */
        public final /* synthetic */ Function2<ActivityOfferFilterInput, String, Unit> f75915f;

        /* renamed from: g */
        public final /* synthetic */ jc3 f75916g;

        /* renamed from: h */
        public final /* synthetic */ Function1<String, Unit> f75917h;

        /* renamed from: i */
        public final /* synthetic */ Function2<EnumC27317a, OfferTripAction, Unit> f75918i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(boolean z14, Offers offers, Function2<? super ActivityOfferFilterInput, ? super String, Unit> function2, jc3 jc3Var, Function1<? super String, Unit> function1, Function2<? super EnumC27317a, ? super OfferTripAction, Unit> function22) {
            this.f75913d = z14;
            this.f75914e = offers;
            this.f75915f = function2;
            this.f75916g = jc3Var;
            this.f75917h = function1;
            this.f75918i = function22;
        }

        /* renamed from: i */
        public static final Unit m64453i(Function2 function2, Offers offers, ActivityOfferFilterInput it) {
            Intrinsics.checkNotNullParameter(it, "it");
            function2.invoke(it, offers.getOfferId());
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m64454k(InterfaceC74590v interfaceC74590v, Offers offers, Function1 function1) {
            C68042r.m213549l(interfaceC74590v, offers.getCreateTripAction().getClientSideAnalytics().getClientSideAnalytics());
            function1.invoke(offers.getCreateTripAction().getCreateTripRequestBody());
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m64455h(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Offers.List list;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(561459830, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.DetailCardContent.<anonymous>.<anonymous> (LXOfferCardNew.kt:94)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(companion, c18518c.m48120B5(interfaceC3048a, i15));
            boolean z14 = this.f75913d;
            final ci1.Offers offers = this.f75914e;
            final Function2<ActivityOfferFilterInput, String, Unit> function2 = this.f75915f;
            jc3 jc3Var = this.f75916g;
            final Function1<String, Unit> function1 = this.f75917h;
            Function2<EnumC27317a, OfferTripAction, Unit> function22 = this.f75918i;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7348k);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            if (z14) {
                interfaceC3048a.mo12271u(-1792517075);
                C21945t.m64444r(interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1792403770);
                String heading = offers.getHeading();
                Offers.Features features = offers.getFeatures();
                List<Offers.ListItem> listM251088a = (features == null || (list = features.getList()) == null) ? null : list.m251088a();
                Offers.Description description = offers.getDescription();
                C21957x.m64478d(heading, listM251088a, description != null ? description.getText() : null, interfaceC3048a, 0);
                List<Selection> listM33685k = offers.m33685k();
                interfaceC3048a.mo12271u(496380336);
                boolean zMo12268t = interfaceC3048a.mo12268t(function2) | interfaceC3048a.mo12203Q(offers);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: di1.r
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C21945t.a.m64453i(function2, offers, (ActivityOfferFilterInput) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C21944s1.m64394a0(listM33685k, (Function1) objMo12199O, interfaceC3048a, 0);
                C21928n0.m64357w(offers.getPriceDetails(), interfaceC3048a, 0);
                C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48144E5(interfaceC3048a, i15)), interfaceC3048a, 0);
                interfaceC3048a.mo12271u(496389640);
                if (jc3Var != jc3.f193601h) {
                    EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(AbstractC82441k.d.f340283b, null, offers.getBookButton().getPrimary(), false, false, false, null, 122, null);
                    interfaceC3048a.mo12271u(496401030);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(tracking) | interfaceC3048a.mo12203Q(offers) | interfaceC3048a.mo12268t(function1);
                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function0() { // from class: di1.s
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C21945t.a.m64454k(tracking, offers, function1);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O2);
                    }
                    interfaceC3048a.mo12262r();
                    EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O2, null, null, interfaceC3048a, 0, 12);
                }
                interfaceC3048a.mo12262r();
                C21945t.m64446t(offers, function22, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m64455h(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x017c  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m64437k(androidx.compose.p019ui.Modifier r24, final boolean r25, @org.jetbrains.annotations.NotNull final ci1.Offers r26, final md0.jc3 r27, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super fi1.EnumC27317a, ? super ci1.OfferTripAction, kotlin.Unit> r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super md0.ActivityOfferFilterInput, ? super java.lang.String, kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: di1.C21945t.m64437k(androidx.compose.ui.Modifier, boolean, ci1.p, md0.jc3, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m64438l(Modifier modifier, boolean z14, ci1.Offers offers, jc3 jc3Var, Function1 function1, Function2 function2, Function2 function22, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m64437k(modifier, z14, offers, jc3Var, function1, function2, function22, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0177  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m64439m(androidx.compose.p019ui.Modifier r16, @org.jetbrains.annotations.NotNull final ci1.Offers r17, @org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<ci1.Offers> r18, final md0.jc3 r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super fi1.AbstractC27318b, kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: di1.C21945t.m64439m(androidx.compose.ui.Modifier, ci1.p, uz2.d, md0.jc3, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m64440n(Function1 function1, String createTrip) {
        Intrinsics.checkNotNullParameter(createTrip, "createTrip");
        function1.invoke(new AbstractC27318b.d(createTrip));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m64441o(Function1 function1, EnumC27317a actionType, OfferTripAction offerTripAction) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        function1.invoke(new AbstractC27318b.e(TuplesKt.m122991a(actionType, offerTripAction)));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m64442p(InterfaceC53449i1 interfaceC53449i1, Function1 function1, ActivityOfferFilterInput filter, String str) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        interfaceC53449i1.setValue(Boolean.TRUE);
        function1.invoke(new AbstractC27318b.c(TuplesKt.m122991a(filter, str)));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m64443q(Modifier modifier, ci1.Offers offers, AbstractC76863d abstractC76863d, jc3 jc3Var, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m64439m(modifier, offers, abstractC76863d, jc3Var, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m64444r(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1486636206);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1486636206, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.OfferCardLoading (LXOfferCardNew.kt:196)");
            }
            C60875j.m190236l(C3519q2.m15206a(C2043r1.m7574i(Modifier.INSTANCE, C42759h.m134762p(300)), "offer_card_skeleton"), null, null, null, 0.0f, 0.0f, false, null, interfaceC3048aMo12172C, 6, 254);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: di1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21945t.m64445s(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m64445s(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64444r(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01e0  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m64446t(@org.jetbrains.annotations.NotNull final ci1.Offers r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super fi1.EnumC27317a, ? super ci1.OfferTripAction, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31) {
        /*
            Method dump skipped, instructions count: 528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: di1.C21945t.m64446t(ci1.p, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: u */
    public static final Unit m64447u(Function2 function2, OfferTripAction offerTripAction, InterfaceC74590v interfaceC74590v) {
        function2.invoke(EnumC27317a.f100432d, offerTripAction);
        C68042r.m213549l(interfaceC74590v, offerTripAction != null ? offerTripAction.getClientSideAnalytics() : null);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m64448v(Function2 function2, OfferTripAction offerTripAction, InterfaceC74590v interfaceC74590v) {
        function2.invoke(EnumC27317a.f100434f, offerTripAction);
        C68042r.m213549l(interfaceC74590v, offerTripAction != null ? offerTripAction.getClientSideAnalytics() : null);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m64449w(Function2 function2, OfferTripAction offerTripAction, InterfaceC74590v interfaceC74590v) {
        function2.invoke(EnumC27317a.f100433e, offerTripAction);
        C68042r.m213549l(interfaceC74590v, offerTripAction != null ? offerTripAction.getClientSideAnalytics() : null);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m64450x(ci1.Offers offers, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64446t(offers, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
