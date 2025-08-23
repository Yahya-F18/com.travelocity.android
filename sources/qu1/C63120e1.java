package qu1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lt1.C45271d;
import p658v0.C76975c;
import qt1.InterfaceC63068a;
import qu1.C63120e1;
import re.CreditCardApplicationEarlyExitDialog;
import re.CreditCardCtaButton;
import re.CreditCardInactivityAndTimeout;
import su1.C69759i;
import tu1.C74142c;
import tu1.C74147h;

/* compiled from: SessionScreen.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001aº\u0001\u0010\u0016\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\b2'\u0010\u0012\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\t0\b¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\t0\u000e2\u0014\u0010\u0014\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0004\u0012\u00020\t0\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u001f²\u0006\u000e\u0010\u0019\u001a\u0004\u0018\u00010\u00188\nX\u008a\u0084\u0002²\u0006\f\u0010\u001a\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u001c\u001a\u00020\u001b8\nX\u008a\u0084\u0002²\u0006\f\u0010\u001d\u001a\u00020\u001b8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001e\u001a\u00020\u001b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001e\u001a\u00020\u001b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lqt1/a;", "sessionTimeoutHandler", "", "toolbarTitle", "Lre/vk;", "earlyExitDialog", "Lkotlin/Function0;", "", "onInactivityPrimaryButtonClicked", "onInactivityTertiaryButtonClicked", "onSessionTimeoutPrimaryButtonClicked", "onSessionTimeoutTertiaryButtonClicked", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "onEarlyExit", "defaultScreen", "Lre/mn$a;", "onEarlyExitConfirm", "onSessionTimeoutBackAction", "h", "(Landroidx/compose/ui/Modifier;Lqt1/a;Ljava/lang/String;Lre/vk;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "Lre/oo;", "inactivityAndTimeoutData", "timer", "", "showTimeoutWarning", "showInactivityWarning", "showEarlyExitDialog", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qu1.e1 */
/* loaded from: classes18.dex */
public final class C63120e1 {

    /* compiled from: SessionScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: qu1.e1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f251787d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f251788e;

        public a(String str, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f251787d = str;
            this.f251788e = interfaceC53449i1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m196422h(InterfaceC53449i1 interfaceC53449i1) {
            C63120e1.m196416t(interfaceC53449i1, true);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m196423g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1881970877, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.applicationform.SessionScreen.<anonymous>.<anonymous>.<anonymous> (SessionScreen.kt:85)");
            }
            String str = this.f251787d;
            interfaceC3048a.mo12271u(1875015856);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f251788e);
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f251788e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: qu1.d1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C63120e1.a.m196422h(interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C69759i.m217826b(null, null, str, (Function0) objMo12199O, interfaceC3048a, 0, 3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m196423g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SessionScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: qu1.e1$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CreditCardInactivityAndTimeout.InactivityWarningScreen f251789d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f251790e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f251791f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53426d3<CreditCardInactivityAndTimeout> f251792g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53426d3<String> f251793h;

        /* compiled from: SessionScreen.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: qu1.e1$b$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53426d3<CreditCardInactivityAndTimeout> f251794d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53426d3<String> f251795e;

            public a(InterfaceC53426d3<CreditCardInactivityAndTimeout> interfaceC53426d3, InterfaceC53426d3<String> interfaceC53426d32) {
                this.f251794d = interfaceC53426d3;
                this.f251795e = interfaceC53426d32;
            }

            /* renamed from: a */
            public final void m196425a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-257699631, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.applicationform.SessionScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SessionScreen.kt:103)");
                }
                Icon iconM142986a = C45271d.m142986a(C63120e1.m196405i(this.f251794d));
                if (iconM142986a != null) {
                    C74142c.m233775b(C63120e1.m196406j(this.f251795e), iconM142986a, interfaceC3048a, 0);
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m196425a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public b(CreditCardInactivityAndTimeout.InactivityWarningScreen inactivityWarningScreen, Function0<Unit> function0, Function0<Unit> function02, InterfaceC53426d3<CreditCardInactivityAndTimeout> interfaceC53426d3, InterfaceC53426d3<String> interfaceC53426d32) {
            this.f251789d = inactivityWarningScreen;
            this.f251790e = function0;
            this.f251791f = function02;
            this.f251792g = interfaceC53426d3;
            this.f251793h = interfaceC53426d32;
        }

        /* renamed from: a */
        public final void m196424a(InterfaceC2006f1 paddingValues, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(paddingValues) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(314581558, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.applicationform.SessionScreen.<anonymous>.<anonymous>.<anonymous> (SessionScreen.kt:93)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7347j(Modifier.INSTANCE, paddingValues), "sessionTimeoutWarningScreen");
            String title = this.f251789d.getTitle();
            String content = this.f251789d.getContent();
            List<CreditCardInactivityAndTimeout.Button> listM202158a = this.f251789d.m202158a();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM202158a, 10));
            Iterator<T> it = listM202158a.iterator();
            while (it.hasNext()) {
                arrayList.add(((CreditCardInactivityAndTimeout.Button) it.next()).getCreditCardCtaButton());
            }
            C74147h.m233781e(modifierM15206a, title, content, arrayList, this.f251790e, this.f251791f, C76975c.m241308e(-257699631, true, new a(this.f251792g, this.f251793h), interfaceC3048a, 54), interfaceC3048a, 1572864, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m196424a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:219:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0128  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m196404h(androidx.compose.p019ui.Modifier r41, @org.jetbrains.annotations.NotNull final qt1.InterfaceC63068a r42, final java.lang.String r43, final re.CreditCardApplicationEarlyExitDialog r44, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r45, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r46, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r47, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r48, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super kotlin.jvm.functions.Function0<kotlin.Unit>, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r49, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super re.CreditCardCtaButton.Action, kotlin.Unit> r50, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r51, androidx.compose.runtime.InterfaceC3048a r52, final int r53, final int r54, final int r55) {
        /*
            Method dump skipped, instructions count: 1198
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qu1.C63120e1.m196404h(androidx.compose.ui.Modifier, qt1.a, java.lang.String, re.vk, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: i */
    public static final CreditCardInactivityAndTimeout m196405i(InterfaceC53426d3<CreditCardInactivityAndTimeout> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: j */
    public static final String m196406j(InterfaceC53426d3<String> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: k */
    public static final Unit m196407k(InterfaceC53449i1 interfaceC53449i1, CreditCardCtaButton.Action action) {
        m196416t(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final boolean m196408l(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: m */
    public static final Unit m196409m(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m196410n(InterfaceC53449i1 interfaceC53449i1) {
        m196416t(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m196411o(InterfaceC53449i1 interfaceC53449i1) {
        m196416t(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m196412p(Modifier modifier, InterfaceC63068a interfaceC63068a, String str, CreditCardApplicationEarlyExitDialog creditCardApplicationEarlyExitDialog, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function3 function3, Function1 function1, Function0 function05, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m196404h(modifier, interfaceC63068a, str, creditCardApplicationEarlyExitDialog, function0, function02, function03, function04, function3, function1, function05, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final boolean m196413q(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: r */
    public static final InterfaceC53449i1 m196414r() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: s */
    public static final boolean m196415s(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: t */
    public static final void m196416t(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: u */
    public static final Unit m196417u(Function1 function1, InterfaceC53449i1 interfaceC53449i1, CreditCardCtaButton.Action action) {
        m196416t(interfaceC53449i1, false);
        function1.invoke(action);
        return Unit.f159932a;
    }
}
