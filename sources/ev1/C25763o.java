package ev1;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2749h3;
import androidx.compose.material.C2821u2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18467w0;
import com.expediagroup.egds.tokens.C18518c;
import dt1.EnumC23119b;
import du3.C23268a;
import dv1.C23281e;
import dv1.C23284h;
import dv1.C23288l;
import ev1.C25763o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.UiLinkAction;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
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
import nu1.TextInputFieldState;
import org.jetbrains.annotations.NotNull;
import p163d.C21020d;
import p658v0.C76975c;
import p662v4.C77246a;
import p699wb.CreditCardApplicationConfirmIdentityScreenQuery;
import pu1.ConfirmIdentityState;
import pu1.InterfaceC61003c;
import qv1.C63242b;
import re.CreditCardApplicationEarlyExitDialog;
import re.CreditCardCtaButton;
import re.CreditCardPlainText;
import sb3.EnumC68193r;
import su1.C69759i;
import su1.C69767k1;
import su1.C69807y;
import xv3.InterfaceC84103o0;

/* compiled from: ConfirmIdentityScreen.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a=\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e²\u0006\f\u0010\r\u001a\u00020\f8\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lwb/q$c;", "data", "Lkotlin/Function1;", "Lke/s3;", "", "onLinkClick", "Lqv1/b;", "viewModel", "e", "(Landroidx/compose/ui/Modifier;Lwb/q$c;Lkotlin/jvm/functions/Function1;Lqv1/b;Landroidx/compose/runtime/a;II)V", "Lpu1/b;", "uiState", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ev1.o */
/* loaded from: classes18.dex */
public final class C25763o {

    /* compiled from: ConfirmIdentityScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.creditcard.presentation.composables.prefill.confirmidentity.ConfirmIdentityScreenKt$ConfirmIdentityScreen$1$1", m123675f = "ConfirmIdentityScreen.kt", m123676l = {54}, m123677m = "invokeSuspend")
    /* renamed from: ev1.o$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f93138d;

        /* renamed from: e */
        public final /* synthetic */ CreditCardApplicationConfirmIdentityScreenQuery.CreditCardApplicationConfirmIdentityScreen f93139e;

        /* renamed from: f */
        public final /* synthetic */ C63242b f93140f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53426d3<ConfirmIdentityState> f93141g;

        /* renamed from: h */
        public final /* synthetic */ C2749h3 f93142h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(CreditCardApplicationConfirmIdentityScreenQuery.CreditCardApplicationConfirmIdentityScreen creditCardApplicationConfirmIdentityScreen, C63242b c63242b, InterfaceC53426d3<ConfirmIdentityState> interfaceC53426d3, C2749h3 c2749h3, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f93139e = creditCardApplicationConfirmIdentityScreen;
            this.f93140f = c63242b;
            this.f93141g = interfaceC53426d3;
            this.f93142h = c2749h3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f93139e, this.f93140f, this.f93141g, this.f93142h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            a aVar;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f93138d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (C25763o.m76486f(this.f93141g).getIsToastVisible()) {
                    CreditCardApplicationConfirmIdentityScreenQuery.SecurityCodeRequestToast securityCodeRequestToast = this.f93139e.getSecurityCodeRequestToast();
                    if (securityCodeRequestToast != null) {
                        C2749h3 c2749h3 = this.f93142h;
                        String text = securityCodeRequestToast.getEgdsToast().getText();
                        this.f93138d = 1;
                        aVar = this;
                        obj = C2749h3.m10859e(c2749h3, text, null, null, aVar, 6, null);
                        if (obj == objM68194g) {
                            return objM68194g;
                        }
                    } else {
                        aVar = this;
                        aVar.f93140f.m196656R3(false);
                    }
                }
                return Unit.f159932a;
            }
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            aVar = this;
            aVar.f93140f.m196656R3(false);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ConfirmIdentityScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ev1.o$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CreditCardApplicationConfirmIdentityScreenQuery.CreditCardApplicationConfirmIdentityScreen f93143d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f93144e;

        public b(CreditCardApplicationConfirmIdentityScreenQuery.CreditCardApplicationConfirmIdentityScreen creditCardApplicationConfirmIdentityScreen, Function0<Unit> function0) {
            this.f93143d = creditCardApplicationConfirmIdentityScreen;
            this.f93144e = function0;
        }

        /* renamed from: a */
        public final void m76492a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-484577157, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.prefill.confirmidentity.ConfirmIdentityScreen.<anonymous> (ConfirmIdentityScreen.kt:81)");
            }
            C69759i.m217826b(C3519q2.m15206a(Modifier.INSTANCE, "confirmIdentityToolbar"), EnumC54971t.f217476f, this.f93143d.getToolbarTitle(), this.f93144e, interfaceC3048a, 54, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m76492a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ConfirmIdentityScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ev1.o$c */
    public static final class c implements Function3<C2749h3, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2749h3 f93145d;

        public c(C2749h3 c2749h3) {
            this.f93145d = c2749h3;
        }

        /* renamed from: a */
        public final void m76493a(C2749h3 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1243649903, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.prefill.confirmidentity.ConfirmIdentityScreen.<anonymous> (ConfirmIdentityScreen.kt:89)");
            }
            C18467w0.m46480b(C3519q2.m15206a(Modifier.INSTANCE, "confirmIdentitySnackBar"), this.f93145d, EnumC68193r.f272842d, interfaceC3048a, 438, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C2749h3 c2749h3, InterfaceC3048a interfaceC3048a, Integer num) {
            m76493a(c2749h3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ConfirmIdentityScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ev1.o$d */
    public static final class d implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CreditCardApplicationConfirmIdentityScreenQuery.CreditCardApplicationConfirmIdentityScreen f93146d;

        /* renamed from: e */
        public final /* synthetic */ Function1<UiLinkAction, Unit> f93147e;

        /* renamed from: f */
        public final /* synthetic */ C63242b f93148f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53426d3<ConfirmIdentityState> f93149g;

        /* JADX WARN: Multi-variable type inference failed */
        public d(CreditCardApplicationConfirmIdentityScreenQuery.CreditCardApplicationConfirmIdentityScreen creditCardApplicationConfirmIdentityScreen, Function1<? super UiLinkAction, Unit> function1, C63242b c63242b, InterfaceC53426d3<ConfirmIdentityState> interfaceC53426d3) {
            this.f93146d = creditCardApplicationConfirmIdentityScreen;
            this.f93147e = function1;
            this.f93148f = c63242b;
            this.f93149g = interfaceC53426d3;
        }

        /* renamed from: k */
        public static final Unit m76497k(C63242b c63242b) {
            c63242b.m191100x3(EnumC23119b.f80537k);
            c63242b.m191099w3(InterfaceC61003c.a.f242757a);
            return Unit.f159932a;
        }

        /* renamed from: m */
        public static final Unit m76498m(C63242b c63242b, CreditCardCtaButton.Action action) {
            c63242b.m191100x3(EnumC23119b.f80540n);
            c63242b.m191099w3(InterfaceC61003c.b.f242758a);
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m76499n(C63242b c63242b, CreditCardCtaButton.Action action) {
            c63242b.m191100x3(EnumC23119b.f80539m);
            c63242b.m191098v3();
            return Unit.f159932a;
        }

        /* renamed from: i */
        public final void m76500i(InterfaceC2006f1 paddingValues, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
            int i15 = (i14 & 6) == 0 ? i14 | (interfaceC3048a.mo12268t(paddingValues) ? 4 : 2) : i14;
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1852761204, i15, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.prefill.confirmidentity.ConfirmIdentityScreen.<anonymous> (ConfirmIdentityScreen.kt:96)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM6667f = ScrollKt.m6667f(C1998d1.m7347j(C2043r1.m7571f(companion, 0.0f, 1, null), paddingValues), ScrollKt.m6664c(0, interfaceC3048a, 0, 1), false, null, false, 14, null);
            CreditCardApplicationConfirmIdentityScreenQuery.CreditCardApplicationConfirmIdentityScreen creditCardApplicationConfirmIdentityScreen = this.f93146d;
            Function1<UiLinkAction, Unit> function1 = this.f93147e;
            final C63242b c63242b = this.f93148f;
            InterfaceC53426d3<ConfirmIdentityState> interfaceC53426d3 = this.f93149g;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM6667f);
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
            C23281e.m68225b(null, creditCardApplicationConfirmIdentityScreen.getHeader().getCreditCardApplicationFormHeader(), function1, interfaceC3048a, 0, 1);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C23284h.m68229c(C1998d1.m7352o(C1998d1.m7350m(companion, c18518c.m48144E5(interfaceC3048a, i16), 0.0f, 2, null), 0.0f, c18518c.m48144E5(interfaceC3048a, i16), 0.0f, 0.0f, 13, null), C25763o.m76486f(interfaceC53426d3).getUiBanner(), null, interfaceC3048a, 0, 4);
            Modifier modifierM7348k = C1998d1.m7348k(companion, c18518c.m48144E5(interfaceC3048a, i16));
            String title = creditCardApplicationConfirmIdentityScreen.getTitle();
            TextInputFieldState securityCodeInputState = C25763o.m76486f(interfaceC53426d3).getSecurityCodeInputState();
            List<CreditCardApplicationConfirmIdentityScreenQuery.Description> listM248948b = creditCardApplicationConfirmIdentityScreen.m248948b();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM248948b, 10));
            for (CreditCardApplicationConfirmIdentityScreenQuery.Description description : listM248948b) {
                arrayList.add(new CreditCardPlainTextData(description.getCreditCardPlainText().getText(), description.getCreditCardPlainText().getAccessibility()));
            }
            C25754f.m76472b(modifierM7348k, title, arrayList, securityCodeInputState, interfaceC3048a, 0, 0);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            C18518c c18518c2 = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7348k2 = C1998d1.m7348k(companion3, c18518c2.m48144E5(interfaceC3048a, i17));
            CreditCardPlainText creditCardPlainText = creditCardApplicationConfirmIdentityScreen.getSecurityCodeNotReceived().getCreditCardPlainText();
            CreditCardCtaButton creditCardCtaButton = creditCardApplicationConfirmIdentityScreen.getRequestNewSecurityCode().getCreditCardCtaButton();
            interfaceC3048a.mo12271u(1649303028);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(c63242b);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ev1.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C25763o.d.m76497k(c63242b);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C25758j.m76477d(modifierM7348k2, creditCardPlainText, creditCardCtaButton, null, (Function0) objMo12199O, interfaceC3048a, 0, 8);
            Modifier modifierM7348k3 = C1998d1.m7348k(C3519q2.m15206a(companion3, "confirmIdentityButtons"), c18518c2.m48144E5(interfaceC3048a, i17));
            List<CreditCardApplicationConfirmIdentityScreenQuery.Button> listM248947a = creditCardApplicationConfirmIdentityScreen.m248947a();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM248947a, 10));
            Iterator<T> it = listM248947a.iterator();
            while (it.hasNext()) {
                arrayList2.add(((CreditCardApplicationConfirmIdentityScreenQuery.Button) it.next()).getCreditCardCtaButton());
            }
            interfaceC3048a.mo12271u(1649319055);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(c63242b);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ev1.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C25763o.d.m76498m(c63242b, (CreditCardCtaButton.Action) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            Function1 function12 = (Function1) objMo12199O2;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1649326259);
            boolean zMo12203Q3 = interfaceC3048a.mo12203Q(c63242b);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: ev1.r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C25763o.d.m76499n(c63242b, (CreditCardCtaButton.Action) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C69807y.m217890b(modifierM7348k3, null, arrayList2, function12, (Function1) objMo12199O3, false, interfaceC3048a, 0, 34);
            C25752d.m76468c(C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b)), creditCardApplicationConfirmIdentityScreen.getFooter(), interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C25763o.m76486f(this.f93149g).getIsLoading()) {
                C23288l.m68236b(interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m76500i(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: e */
    public static final void m76485e(Modifier modifier, @NotNull final CreditCardApplicationConfirmIdentityScreenQuery.CreditCardApplicationConfirmIdentityScreen data, @NotNull final Function1<? super UiLinkAction, Unit> onLinkClick, @NotNull final C63242b viewModel, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        Function0 function0;
        boolean z14;
        Modifier modifier3;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-455347274);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onLinkClick) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-455347274, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.prefill.confirmidentity.ConfirmIdentityScreen (ConfirmIdentityScreen.kt:42)");
            }
            interfaceC3048aMo12172C.mo12271u(1324491579);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C2749h3();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C2749h3 c2749h3 = (C2749h3) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(viewModel.m196649I3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            interfaceC3048aMo12172C.mo12271u(1324496139);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(viewModel);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: ev1.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C25763o.m76487g(viewModel);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function0 function02 = (Function0) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Boolean boolValueOf = Boolean.valueOf(m76486f(interfaceC53426d3M242495c).getIsToastVisible());
            interfaceC3048aMo12172C.mo12271u(1324501290);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M242495c) | interfaceC3048aMo12172C.mo12203Q(data) | interfaceC3048aMo12172C.mo12203Q(viewModel);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O3 == companion.m12453a()) {
                a aVar = new a(data, viewModel, interfaceC53426d3M242495c, c2749h3, null);
                interfaceC3048aMo12172C.mo12187I(aVar);
                objMo12199O3 = aVar;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(boolValueOf, (Function2) objMo12199O3, interfaceC3048aMo12172C, 0);
            C21020d.m61607a(!m76486f(interfaceC53426d3M242495c).getIsEarlyExitDialogVisible(), function02, interfaceC3048aMo12172C, 0, 0);
            interfaceC3048aMo12172C.mo12271u(1324512967);
            if (m76486f(interfaceC53426d3M242495c).getIsEarlyExitDialogVisible()) {
                CreditCardApplicationEarlyExitDialog creditCardApplicationEarlyExitDialog = data.getEarlyExitDialog().getCreditCardApplicationEarlyExitDialog();
                interfaceC3048aMo12172C.mo12271u(1324519513);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(viewModel);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: ev1.l
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C25763o.m76488h(viewModel, (CreditCardCtaButton.Action) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                Function1 function1 = (Function1) objMo12199O4;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1324522871);
                boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(viewModel);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q3 || objMo12199O5 == companion.m12453a()) {
                    objMo12199O5 = new Function1() { // from class: ev1.m
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C25763o.m76489i(viewModel, (CreditCardCtaButton.Action) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                interfaceC3048aMo12172C.mo12262r();
                modifier3 = modifier4;
                function0 = function02;
                z14 = true;
                C69767k1.m217839f(creditCardApplicationEarlyExitDialog, false, function1, (Function1) objMo12199O5, null, interfaceC3048aMo12172C, 48, 16);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            } else {
                function0 = function02;
                z14 = true;
                modifier3 = modifier4;
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
            C2821u2.m11207a(C3519q2.m15206a(modifier3, "confirmIdentityScreen"), null, C76975c.m241308e(-484577157, z14, new b(data, function0), interfaceC3048aMo12172C, 54), null, C76975c.m241308e(1243649903, z14, new c(c2749h3), interfaceC3048aMo12172C, 54), null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C76975c.m241308e(1852761204, z14, new d(data, onLinkClick, viewModel, interfaceC53426d3M242495c), interfaceC3048aMo12172C, 54), interfaceC3048a2, 24960, 12582912, 131050);
            interfaceC3048aMo12172C = interfaceC3048a2;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final Modifier modifier5 = modifier2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ev1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25763o.m76490j(modifier5, data, onLinkClick, viewModel, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final ConfirmIdentityState m76486f(InterfaceC53426d3<ConfirmIdentityState> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: g */
    public static final Unit m76487g(C63242b c63242b) {
        c63242b.m191100x3(EnumC23119b.f80534h);
        c63242b.m196653N3();
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m76488h(C63242b c63242b, CreditCardCtaButton.Action action) {
        c63242b.m191096t3();
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m76489i(C63242b c63242b, CreditCardCtaButton.Action action) {
        c63242b.m191100x3(EnumC23119b.f80538l);
        c63242b.mo191097u3();
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m76490j(Modifier modifier, CreditCardApplicationConfirmIdentityScreenQuery.CreditCardApplicationConfirmIdentityScreen creditCardApplicationConfirmIdentityScreen, Function1 function1, C63242b c63242b, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m76485e(modifier, creditCardApplicationConfirmIdentityScreen, function1, c63242b, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
