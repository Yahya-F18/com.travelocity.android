package fv1;

import android.view.Choreographer;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import dt1.EnumC23119b;
import du3.C23268a;
import dv1.C23281e;
import dv1.C23284h;
import dv1.C23288l;
import fv1.C28076p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.UiBanner;
import ke.UiLinkAction;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lv1.CreditCardPlainTextData;
import nd3.EnumC54971t;
import p699wb.CreditCardApplicationPrefillScreenQuery;
import pu1.ApplicationPrefillState;
import pu1.InterfaceC61003c;
import re.CreditCardCtaButton;
import rv1.C66082b;
import su1.C69759i;
import su1.C69807y;
import vq1.C78233p;
import xv3.InterfaceC84103o0;

/* compiled from: ApplicationPrefillScreen.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aG\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u0012²\u0006\f\u0010\u000f\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0011\u001a\u00020\u00108\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "uniqueKeyName", "Lwb/s$c;", "data", "Lkotlin/Function1;", "Lke/s3;", "", "onLinkClick", "Lrv1/b;", "viewModel", "e", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lwb/s$c;Lkotlin/jvm/functions/Function1;Lrv1/b;Landroidx/compose/runtime/a;II)V", "Lpu1/a;", "uiState", "", "isRendered", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fv1.p */
/* loaded from: classes18.dex */
public final class C28076p {

    /* compiled from: ApplicationPrefillScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.creditcard.presentation.composables.prefill.savetime.ApplicationPrefillScreenKt$ApplicationPrefillScreen$1$1", m123675f = "ApplicationPrefillScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: fv1.p$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f104132d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f104133e;

        /* renamed from: f */
        public final /* synthetic */ C3143y f104134f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53449i1<Boolean> interfaceC53449i1, C3143y c3143y, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f104133e = interfaceC53449i1;
            this.f104134f = c3143y;
        }

        /* renamed from: n */
        public static final void m83612n(C3143y c3143y, long j14) {
            c3143y.m13095g();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f104133e, this.f104134f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f104132d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (C28076p.m83604i(this.f104133e)) {
                Choreographer choreographer = Choreographer.getInstance();
                final C3143y c3143y = this.f104134f;
                choreographer.postFrameCallback(new Choreographer.FrameCallback() { // from class: fv1.o
                    @Override // android.view.Choreographer.FrameCallback
                    public final void doFrame(long j14) {
                        C28076p.a.m83612n(c3143y, j14);
                    }
                });
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ApplicationPrefillScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fv1.p$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CreditCardApplicationPrefillScreenQuery.CreditCardApplicationPrefillScreen f104135d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f104136e;

        public b(CreditCardApplicationPrefillScreenQuery.CreditCardApplicationPrefillScreen creditCardApplicationPrefillScreen, Function0<Unit> function0) {
            this.f104135d = creditCardApplicationPrefillScreen;
            this.f104136e = function0;
        }

        /* renamed from: a */
        public final void m83613a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1191898580, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.prefill.savetime.ApplicationPrefillScreen.<anonymous> (ApplicationPrefillScreen.kt:88)");
            }
            C69759i.m217826b(C3519q2.m15206a(Modifier.INSTANCE, "applicationPrefillToolbar"), EnumC54971t.f217476f, this.f104135d.getToolbarTitle(), this.f104136e, interfaceC3048a, 54, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m83613a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ApplicationPrefillScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fv1.p$c */
    public static final class c implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f104137d;

        /* renamed from: e */
        public final /* synthetic */ C66082b f104138e;

        /* renamed from: f */
        public final /* synthetic */ CreditCardApplicationPrefillScreenQuery.CreditCardApplicationPrefillScreen f104139f;

        /* renamed from: g */
        public final /* synthetic */ Function1<UiLinkAction, Unit> f104140g;

        /* renamed from: h */
        public final /* synthetic */ C3143y f104141h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f104142i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53426d3<ApplicationPrefillState> f104143j;

        /* JADX WARN: Multi-variable type inference failed */
        public c(String str, C66082b c66082b, CreditCardApplicationPrefillScreenQuery.CreditCardApplicationPrefillScreen creditCardApplicationPrefillScreen, Function1<? super UiLinkAction, Unit> function1, C3143y c3143y, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53426d3<ApplicationPrefillState> interfaceC53426d3) {
            this.f104137d = str;
            this.f104138e = c66082b;
            this.f104139f = creditCardApplicationPrefillScreen;
            this.f104140g = function1;
            this.f104141h = c3143y;
            this.f104142i = interfaceC53449i1;
            this.f104143j = interfaceC53426d3;
        }

        /* renamed from: n */
        public static final Unit m83619n(C66082b c66082b) {
            c66082b.m191100x3(EnumC23119b.f80532f);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public static final Unit m83620r(C66082b c66082b, CreditCardCtaButton.Action action) {
            c66082b.m191100x3(EnumC23119b.f80539m);
            c66082b.m191098v3();
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final Unit m83621v(InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (!C28076p.m83604i(interfaceC53449i1)) {
                C28076p.m83605j(interfaceC53449i1, true);
            }
            return Unit.f159932a;
        }

        /* renamed from: w */
        public static final Unit m83622w(C66082b c66082b, UiLinkAction it) {
            Intrinsics.checkNotNullParameter(it, "it");
            c66082b.m207295N3();
            return Unit.f159932a;
        }

        /* renamed from: x */
        public static final Unit m83623x(C66082b c66082b, InterfaceC53449i1 interfaceC53449i1, CreditCardCtaButton.Action action) {
            c66082b.m191100x3(EnumC23119b.f80531e);
            c66082b.m191099w3(InterfaceC61003c.b.f242758a);
            C28076p.m83605j(interfaceC53449i1, false);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m83624m(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: m */
        public final void m83624m(InterfaceC2006f1 paddingValues, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(paddingValues) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1277629467, i15, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.prefill.savetime.ApplicationPrefillScreen.<anonymous> (ApplicationPrefillScreen.kt:96)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM6667f = ScrollKt.m6667f(C1998d1.m7347j(C2043r1.m7571f(companion, 0.0f, 1, null), paddingValues), ScrollKt.m6664c(0, interfaceC3048a, 0, 1), false, null, false, 14, null);
            String str = this.f104137d;
            interfaceC3048a.mo12271u(1848969594);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f104138e);
            final C66082b c66082b = this.f104138e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: fv1.q
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C28076p.c.m83619n(c66082b);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM245735z = C78233p.m245735z(modifierM6667f, str, null, false, false, false, null, (Function0) objMo12199O, 62, null);
            CreditCardApplicationPrefillScreenQuery.CreditCardApplicationPrefillScreen creditCardApplicationPrefillScreen = this.f104139f;
            Function1<UiLinkAction, Unit> function1 = this.f104140g;
            C3143y c3143y = this.f104141h;
            final C66082b c66082b2 = this.f104138e;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f104142i;
            InterfaceC53426d3<ApplicationPrefillState> interfaceC53426d3 = this.f104143j;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM245735z);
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
            C23281e.m68225b(null, creditCardApplicationPrefillScreen.getHeader().getCreditCardApplicationFormHeader(), function1, interfaceC3048a, 0, 1);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM6657c = FocusableKt.m6657c(C3144z.m13102a(C1998d1.m7352o(C1998d1.m7350m(companion, c18518c.m48144E5(interfaceC3048a, i16), 0.0f, 2, null), 0.0f, c18518c.m48144E5(interfaceC3048a, i16), 0.0f, 0.0f, 13, null), c3143y), false, null, 3, null);
            interfaceC3048a.mo12271u(1710244687);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = new Function1() { // from class: fv1.r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C28076p.c.m83621v(interfaceC53449i1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifierM6657c, (Function1) objMo12199O2);
            UiBanner uiBanner = C28076p.m83601f(interfaceC53426d3).getUiBanner();
            interfaceC3048a.mo12271u(1710251476);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(c66082b2);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion3.m12453a()) {
                objMo12199O3 = new Function1() { // from class: fv1.s
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C28076p.c.m83622w(c66082b2, (UiLinkAction) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C23284h.m68229c(modifierM14150a, uiBanner, (Function1) objMo12199O3, interfaceC3048a, 0, 0);
            Modifier modifierM7352o = C1998d1.m7352o(C1998d1.m7350m(companion, c18518c.m48144E5(interfaceC3048a, i16), 0.0f, 2, null), 0.0f, c18518c.m48128C5(interfaceC3048a, i16), 0.0f, c18518c.m48144E5(interfaceC3048a, i16), 5, null);
            String title = creditCardApplicationPrefillScreen.getTitle();
            List<String> listM249135j = creditCardApplicationPrefillScreen.m249135j();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM249135j, 10));
            Iterator<T> it = listM249135j.iterator();
            while (it.hasNext()) {
                arrayList.add(new CreditCardPlainTextData((String) it.next(), null, 2, null));
            }
            C28070j.m83578j(modifierM7352o, title, arrayList, creditCardApplicationPrefillScreen.getPhoneNumberDescriptionExpando(), C28076p.m83601f(interfaceC53426d3).getPhoneNumberInputState(), C28076p.m83601f(interfaceC53426d3).getSsnLastFourInputState(), function1, c66082b2, interfaceC3048a, 0, 0);
            Modifier modifierM7348k = C1998d1.m7348k(C3519q2.m15206a(Modifier.INSTANCE, "applicationPrefillButtons"), C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b));
            List<CreditCardApplicationPrefillScreenQuery.Button> listM249127b = creditCardApplicationPrefillScreen.m249127b();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM249127b, 10));
            Iterator<T> it4 = listM249127b.iterator();
            while (it4.hasNext()) {
                arrayList2.add(((CreditCardApplicationPrefillScreenQuery.Button) it4.next()).getCreditCardCtaButton());
            }
            interfaceC3048a.mo12271u(1710284458);
            boolean zMo12203Q3 = interfaceC3048a.mo12203Q(c66082b2);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12203Q3 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new Function1() { // from class: fv1.t
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C28076p.c.m83623x(c66082b2, interfaceC53449i1, (CreditCardCtaButton.Action) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            Function1 function12 = (Function1) objMo12199O4;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1710293119);
            boolean zMo12203Q4 = interfaceC3048a.mo12203Q(c66082b2);
            Object objMo12199O5 = interfaceC3048a.mo12199O();
            if (zMo12203Q4 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O5 = new Function1() { // from class: fv1.u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C28076p.c.m83620r(c66082b2, (CreditCardCtaButton.Action) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O5);
            }
            interfaceC3048a.mo12262r();
            C69807y.m217890b(modifierM7348k, null, arrayList2, function12, (Function1) objMo12199O5, false, interfaceC3048a, 0, 34);
            interfaceC3048a.mo12244l();
            if (C28076p.m83601f(this.f104143j).getIsLoading()) {
                C23288l.m68236b(interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0241  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m83600e(androidx.compose.p019ui.Modifier r37, java.lang.String r38, @org.jetbrains.annotations.NotNull final p699wb.CreditCardApplicationPrefillScreenQuery.CreditCardApplicationPrefillScreen r39, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ke.UiLinkAction, kotlin.Unit> r40, @org.jetbrains.annotations.NotNull final rv1.C66082b r41, androidx.compose.runtime.InterfaceC3048a r42, final int r43, final int r44) {
        /*
            Method dump skipped, instructions count: 608
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fv1.C28076p.m83600e(androidx.compose.ui.Modifier, java.lang.String, wb.s$c, kotlin.jvm.functions.Function1, rv1.b, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final ApplicationPrefillState m83601f(InterfaceC53426d3<ApplicationPrefillState> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: g */
    public static final Unit m83602g(C66082b c66082b, CreditCardCtaButton.Action action) {
        c66082b.m191100x3(EnumC23119b.f80538l);
        c66082b.mo191097u3();
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m83603h(Modifier modifier, String str, CreditCardApplicationPrefillScreenQuery.CreditCardApplicationPrefillScreen creditCardApplicationPrefillScreen, Function1 function1, C66082b c66082b, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m83600e(modifier, str, creditCardApplicationPrefillScreen, function1, c66082b, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final boolean m83604i(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: j */
    public static final void m83605j(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: k */
    public static final Unit m83606k(C66082b c66082b) {
        c66082b.m191100x3(EnumC23119b.f80534h);
        c66082b.m207296O3();
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m83607l(C66082b c66082b, CreditCardCtaButton.Action action) {
        c66082b.m191096t3();
        return Unit.f159932a;
    }
}
