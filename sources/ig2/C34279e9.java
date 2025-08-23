package ig2;

import androidx.compose.foundation.layout.C1998d1;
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
import cl2.C8376d;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import dl2.C22334h1;
import dl2.PriceDetailsData;
import ig2.C34279e9;
import java.util.List;
import kotlin.C20520z;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.FullScreenDialogData;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ob2.C57258h;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingDialogToolbar;
import p497oy.LodgingEnrichedMessage;
import p587rx.PricePresentationDialog;
import p607t1.C71327f;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.C77036u;
import p659v1.InterfaceC77038w;
import sy.Offer;
import sy.PriceSummary;
import sy.PropertyUnit;
import sy.RatePlan;
import tz2.InterfaceC74590v;

/* compiled from: UnitCategorizationPriceDialog.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a?\u0010\n\u001a\u00020\b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a)\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a;\u0010\u0016\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lsy/mp$q;", "ratePlan", "", "trackingEntryPoint", "", "isLoyaltyActive", "Lkotlin/Function1;", "Lig2/x6;", "", "reserveButtonHandler", "k", "(Lsy/mp$q;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ltz2/v;", "tracking", "dialogLocation", "isDismiss", "q", "(Ltz2/v;Ljava/lang/String;Z)V", "Lsy/qt;", "roomRateDetail", "Lkotlin/Function0;", "reserveDismissDialog", "h", "(Lsy/qt;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ig2.e9 */
/* loaded from: classes19.dex */
public final class C34279e9 {

    /* compiled from: UnitCategorizationPriceDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ig2.e9$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC74590v f130291d;

        /* renamed from: e */
        public final /* synthetic */ PriceDetailsData f130292e;

        /* renamed from: f */
        public final /* synthetic */ boolean f130293f;

        /* renamed from: g */
        public final /* synthetic */ RatePlan f130294g;

        /* renamed from: h */
        public final /* synthetic */ Function1<AbstractC34493x6, Unit> f130295h;

        /* renamed from: i */
        public final /* synthetic */ String f130296i;

        /* renamed from: j */
        public final /* synthetic */ C20520z f130297j;

        /* compiled from: UnitCategorizationPriceDialog.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: ig2.e9$a$a, reason: collision with other inner class name */
        public static final class C89798a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ RatePlan f130298d;

            /* renamed from: e */
            public final /* synthetic */ Function1<AbstractC34493x6, Unit> f130299e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC74590v f130300f;

            /* renamed from: g */
            public final /* synthetic */ String f130301g;

            /* renamed from: h */
            public final /* synthetic */ C20520z f130302h;

            /* JADX WARN: Multi-variable type inference failed */
            public C89798a(RatePlan ratePlan, Function1<? super AbstractC34493x6, Unit> function1, InterfaceC74590v interfaceC74590v, String str, C20520z c20520z) {
                this.f130298d = ratePlan;
                this.f130299e = function1;
                this.f130300f = interfaceC74590v;
                this.f130301g = str;
                this.f130302h = c20520z;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: i */
            public static final Unit m102015i(InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C77036u.m241678a(semantics, true);
                return Unit.f159932a;
            }

            /* renamed from: k */
            public static final Unit m102016k(InterfaceC74590v interfaceC74590v, String str, C20520z c20520z) {
                C34279e9.m102011r(interfaceC74590v, str, false, 4, null);
                c20520z.m59847g();
                return Unit.f159932a;
            }

            /* renamed from: h */
            public final void m102017h(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(527016408, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.UnitCategorizationPriceDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (UnitCategorizationPriceDialog.kt:80)");
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048a.mo12271u(197564742);
                Object objMo12199O = interfaceC3048a.mo12199O();
                InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion2.m12453a()) {
                    objMo12199O = new Function1() { // from class: ig2.c9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C34279e9.a.C89798a.m102015i((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), "PropertyReserveButton");
                C2008g.m mVarM7420a = C2008g.f10113a.m7420a();
                InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
                RatePlan ratePlan = this.f130298d;
                Function1<AbstractC34493x6, Unit> function1 = this.f130299e;
                final InterfaceC74590v interfaceC74590v = this.f130300f;
                final String str = this.f130301g;
                final C20520z c20520z = this.f130302h;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7420a, bVarM12804g, interfaceC3048a, 54);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
                InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                C2044s c2044s = C2044s.f10280a;
                interfaceC3048a.mo12271u(-298490449);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC74590v) | interfaceC3048a.mo12268t(str) | interfaceC3048a.mo12203Q(c20520z);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: ig2.d9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C34279e9.a.C89798a.m102016k(interfaceC74590v, str, c20520z);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C34372m6.m102278x(ratePlan, null, null, true, false, function1, (Function0) objMo12199O2, interfaceC3048a, 3072, 22);
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m102017h(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC74590v interfaceC74590v, PriceDetailsData priceDetailsData, boolean z14, RatePlan ratePlan, Function1<? super AbstractC34493x6, Unit> function1, String str, C20520z c20520z) {
            this.f130291d = interfaceC74590v;
            this.f130292e = priceDetailsData;
            this.f130293f = z14;
            this.f130294g = ratePlan;
            this.f130295h = function1;
            this.f130296i = str;
            this.f130297j = c20520z;
        }

        /* renamed from: a */
        public final void m102012a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2051089488, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.UnitCategorizationPriceDialog.<anonymous>.<anonymous>.<anonymous> (UnitCategorizationPriceDialog.kt:75)");
            }
            C57258h.f227247a.m178519a(this.f130291d);
            C22334h1.m65278A(this.f130292e, this.f130293f, false, 0.0f, 0.0f, false, false, null, null, C76975c.m241308e(527016408, true, new C89798a(this.f130294g, this.f130295h, this.f130291d, this.f130296i, this.f130297j), interfaceC3048a, 54), interfaceC3048a, PriceDetailsData.f77313i | 805306368, 508);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m102012a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: UnitCategorizationPriceDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ig2.e9$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RatePlan f130303d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC34493x6, Unit> f130304e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f130305f;

        /* renamed from: g */
        public final /* synthetic */ String f130306g;

        /* renamed from: h */
        public final /* synthetic */ C20520z f130307h;

        /* JADX WARN: Multi-variable type inference failed */
        public b(RatePlan ratePlan, Function1<? super AbstractC34493x6, Unit> function1, InterfaceC74590v interfaceC74590v, String str, C20520z c20520z) {
            this.f130303d = ratePlan;
            this.f130304e = function1;
            this.f130305f = interfaceC74590v;
            this.f130306g = str;
            this.f130307h = c20520z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m102019h(InterfaceC74590v interfaceC74590v, String str, C20520z c20520z) {
            C34279e9.m102011r(interfaceC74590v, str, false, 4, null);
            c20520z.m59847g();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m102020g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1559901113, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.UnitCategorizationPriceDialog.<anonymous>.<anonymous>.<anonymous> (UnitCategorizationPriceDialog.kt:110)");
            }
            RatePlan ratePlan = this.f130303d;
            Function1<AbstractC34493x6, Unit> function1 = this.f130304e;
            interfaceC3048a.mo12271u(1362941093);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f130305f) | interfaceC3048a.mo12268t(this.f130306g) | interfaceC3048a.mo12203Q(this.f130307h);
            final InterfaceC74590v interfaceC74590v = this.f130305f;
            final String str = this.f130306g;
            final C20520z c20520z = this.f130307h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ig2.f9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C34279e9.b.m102019h(interfaceC74590v, str, c20520z);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C34279e9.m102001h(ratePlan, function1, (Function0) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m102020g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: h */
    public static final void m102001h(RatePlan ratePlan, @NotNull Function1<? super AbstractC34493x6, Unit> reserveButtonHandler, @NotNull final Function0<Unit> reserveDismissDialog, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final RatePlan ratePlan2;
        final Function1<? super AbstractC34493x6, Unit> function1;
        List<RatePlan.PriceDetail> listM221648q;
        RatePlan.PriceDetail priceDetail;
        Intrinsics.checkNotNullParameter(reserveButtonHandler, "reserveButtonHandler");
        Intrinsics.checkNotNullParameter(reserveDismissDialog, "reserveDismissDialog");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-99257204);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(ratePlan) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(reserveButtonHandler) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(reserveDismissDialog) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            ratePlan2 = ratePlan;
            function1 = reserveButtonHandler;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-99257204, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.PriceBreakDownDialogContent (UnitCategorizationPriceDialog.kt:173)");
            }
            Offer offer = (ratePlan == null || (listM221648q = ratePlan.m221648q()) == null || (priceDetail = (RatePlan.PriceDetail) CollectionsKt.m123365x0(listM221648q, 0)) == null) ? null : priceDetail.getOffer();
            C8376d.m34253d(offer != null ? offer.getPriceBreakDownSummary() : null, interfaceC3048aMo12172C, 0);
            Modifier modifierM7569d = C2043r1.m7569d(C1998d1.m7349l(Modifier.INSTANCE, C71327f.m223050a(C18515R.dimen.dialog__full_screen__spacing_outer_horiz, interfaceC3048aMo12172C, 0), C71327f.m223050a(C18515R.dimen.dialog__full_screen__spacing_outer_horiz, interfaceC3048aMo12172C, 0)), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7420a(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7569d);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(592688013);
            boolean z14 = (i15 & 896) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ig2.v8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C34279e9.m102002i(reserveDismissDialog);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            ratePlan2 = ratePlan;
            function1 = reserveButtonHandler;
            C34372m6.m102278x(ratePlan2, null, null, true, false, function1, (Function0) objMo12199O, interfaceC3048aMo12172C, (i15 & 14) | 3072 | ((i15 << 12) & 458752), 22);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ig2.w8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34279e9.m102003j(ratePlan2, function1, reserveDismissDialog, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m102002i(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m102003j(RatePlan ratePlan, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m102001h(ratePlan, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0151  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102004k(final sy.PropertyUnit.RatePlan r26, @org.jetbrains.annotations.NotNull final java.lang.String r27, boolean r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ig2.AbstractC34493x6, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34279e9.m102004k(sy.mp$q, java.lang.String, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m102005l(final InterfaceC74590v interfaceC74590v, final String str, Offer offer, RatePlan ratePlan, PriceDetailsData priceDetailsData, C20520z c20520z, Offer.PriceBreakDownSummary priceBreakDownSummary, boolean z14, Function1 function1) {
        PriceSummary priceSummary;
        PriceSummary.PriceSummaryHeading priceSummaryHeading;
        LodgingEnrichedMessage lodgingEnrichedMessage;
        PricePresentationDialog pricePresentationDialog;
        PricePresentationDialog.Toolbar toolbar;
        LodgingDialogToolbar lodgingDialogToolbar;
        LodgingDialogToolbar.Icon icon;
        Icon icon2;
        m102010q(interfaceC74590v, str, false);
        String value = null;
        C34504y6.m102764f(interfaceC74590v, offer != null ? offer.getRoomTypeId() : null, ratePlan != null ? ratePlan.getId() : null, null, null, null, 28, null);
        if (priceDetailsData != null) {
            String priceLinkTitle = priceDetailsData.getPriceLinkTitle();
            Offer.PricePresentationDialog pricePresentationDialog2 = offer.getPricePresentationDialog();
            if (pricePresentationDialog2 != null && (pricePresentationDialog = pricePresentationDialog2.getPricePresentationDialog()) != null && (toolbar = pricePresentationDialog.getToolbar()) != null && (lodgingDialogToolbar = toolbar.getLodgingDialogToolbar()) != null && (icon = lodgingDialogToolbar.getIcon()) != null && (icon2 = icon.getIcon()) != null) {
                value = icon2.getDescription();
            }
            c20520z.m59848h(new FullScreenDialogData(priceLinkTitle, null, null, null, null, new Function0() { // from class: ig2.a9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C34279e9.m102006m(interfaceC74590v, str);
                }
            }, C76975c.m241306c(-2051089488, true, new a(interfaceC74590v, priceDetailsData, z14, ratePlan, function1, str, c20520z)), 0, value, 158, null));
        } else {
            if (priceBreakDownSummary != null && (priceSummary = priceBreakDownSummary.getPriceSummary()) != null && (priceSummaryHeading = priceSummary.getPriceSummaryHeading()) != null && (lodgingEnrichedMessage = priceSummaryHeading.getLodgingEnrichedMessage()) != null) {
                value = lodgingEnrichedMessage.getValue();
            }
            c20520z.m59848h(new FullScreenDialogData(value, null, null, null, null, new Function0() { // from class: ig2.b9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C34279e9.m102007n(interfaceC74590v, str);
                }
            }, C76975c.m241306c(-1559901113, true, new b(ratePlan, function1, interfaceC74590v, str, c20520z)), 0, null, 414, null));
        }
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m102006m(InterfaceC74590v interfaceC74590v, String str) {
        m102011r(interfaceC74590v, str, false, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m102007n(InterfaceC74590v interfaceC74590v, String str) {
        m102011r(interfaceC74590v, str, false, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m102008o(String str, String str2, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (str == null) {
            str = str2;
        }
        C77035t.m241632d0(semantics, str);
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        C77035t.m241640h0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m102009p(PropertyUnit.RatePlan ratePlan, String str, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102004k(ratePlan, str, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m102010q(@NotNull InterfaceC74590v tracking, @NotNull String dialogLocation, boolean z14) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(dialogLocation, "dialogLocation");
        InterfaceC74590v.a.m234672f(tracking, TypeaheadConstants.DOT_VALUE + dialogLocation + TypeaheadConstants.DOT_VALUE + (z14 ? "PriceDetailDialog.Close" : "PriceDetailDialog"), "price.breakdown.details", null, null, 12, null);
    }

    /* renamed from: r */
    public static /* synthetic */ void m102011r(InterfaceC74590v interfaceC74590v, String str, boolean z14, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = true;
        }
        m102010q(interfaceC74590v, str, z14);
    }
}
