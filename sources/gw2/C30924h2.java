package gw2;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsHeading;
import gw2.C30924h2;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.Illustration;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.um0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qq1.C62931l;
import rb0.ManageExternalItemsEntryPointLinkEmailAction;
import rb0.ManageExternalItemsEntryPointOnboardingAction;
import rb0.ManageExternalItemsLearnMoreAction;
import rt2.C65974h;
import t50.TripsUIPrimaryButton;
import t50.TripsUISheetToolbar;
import t50.TripsUITertiaryButton;
import xb3.EnumC82438h;

/* compiled from: OnboardingSheet.kt */
@Metadata(m122959d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\u001aO\u0010\f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\f\u0010\r\u001aU\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u00030\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a[\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001aE\u0010 \u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u00030\u00072\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b \u0010!\u001aC\u0010'\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0014\u0010&\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u00030\u00072\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b'\u0010(\u001a%\u0010-\u001a\u00020\u00032\u0006\u0010*\u001a\u00020)2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020)0+H\u0003¢\u0006\u0004\b-\u0010.\u001a'\u00101\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\f\u00100\u001a\b\u0012\u0004\u0012\u00020/0+H\u0003¢\u0006\u0004\b1\u00102\u001a\u0017\u00105\u001a\u00020\u00032\u0006\u00104\u001a\u000203H\u0003¢\u0006\u0004\b5\u00106\"\u0018\u0010:\u001a\u000207*\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u00109\"\u0018\u0010>\u001a\u00020;*\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=\"\u0018\u0010B\u001a\u00020?*\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010A\"\u0018\u0010>\u001a\u00020\u0011*\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u0010D\"\u0018\u0010G\u001a\u00020\b*\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bE\u0010F\"\u0018\u0010*\u001a\u00020)*\u00020/8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bH\u0010I\"\u001e\u0010,\u001a\b\u0012\u0004\u0012\u00020)0+*\u00020/8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010K\"\u0018\u0010\u0001\u001a\u000203*\u00020/8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bL\u0010M\"\u0018\u0010G\u001a\u00020\b*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bN\u0010O¨\u0006Q²\u0006\f\u0010\u0016\u001a\u00020\u00158\nX\u008a\u0084\u0002²\u0006\u000e\u0010P\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lrb0/c1;", "content", "Lkotlin/Function0;", "", "onDismiss", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lke/l;", "trackEvent", "Lgw2/y0;", "viewModel", "K", "(Lrb0/c1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lgw2/y0;Landroidx/compose/runtime/a;II)V", "Lcd3/d$e;", "mainContentEGDSToolbar", "onDismissMainContent", "Lrb0/t1;", "learnMoreAction", Defaults.ABLY_VERSION_PARAM, "(Lcd3/d$e;Lkotlin/jvm/functions/Function0;Lrb0/t1;Lkotlin/jvm/functions/Function1;Lgw2/y0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "", "isLearnMorePage", "learnMoreContent", "onDismissLearnMore", "Lt50/g4;", "learnMoreContentToolbar", "handleBackPressStateUpdate", "Lcd3/d;", "V", "(Lcd3/d$e;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lt50/g4;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)Lcd3/d;", "navigateToLearnMorePage", "N", "(Landroidx/compose/ui/Modifier;Lrb0/c1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lrb0/c1$d;", "linkEmailButton", "Lrb0/c1$c;", "learnMoreButton", "trackAnalytics", "q", "(Lrb0/c1$d;Lrb0/c1$c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "primary", "", "secondaries", "D", "(Ljava/lang/String;Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Lrb0/c1$b;", "illustrations", "I", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Landroidx/compose/runtime/a;II)V", "Lke/a2;", "illustration", "F", "(Lke/a2;Landroidx/compose/runtime/a;I)V", "Lt50/c4;", "Y", "(Lrb0/c1$d;)Lt50/c4;", "primaryButton", "Lrb0/q0;", "Q", "(Lrb0/c1$d;)Lrb0/q0;", "action", "Lt50/p4;", "a0", "(Lrb0/c1$c;)Lt50/p4;", "tertiaryButton", "R", "(Lrb0/c1$c;)Lrb0/t1;", "T", "(Lrb0/t1;)Lke/l;", "closeAnalytics", "X", "(Lrb0/c1$b;)Ljava/lang/String;", "Z", "(Lrb0/c1$b;)Ljava/util/List;", "U", "(Lrb0/c1$b;)Lke/a2;", "S", "(Lrb0/c1;)Lke/l;", "hasExecutedBackPress", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gw2.h2 */
/* loaded from: classes2.dex */
public final class C30924h2 {

    /* compiled from: OnboardingSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gw2.h2$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ManageExternalItemsLearnMoreAction f115661d;

        public a(ManageExternalItemsLearnMoreAction manageExternalItemsLearnMoreAction) {
            this.f115661d = manageExternalItemsLearnMoreAction;
        }

        /* renamed from: a */
        public final void m92160a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1089578578, i14, -1, "com.eg.shareduicomponents.trips.tripItems.external.FullScreenSheetWithLearnMorePage.<anonymous> (OnboardingSheet.kt:111)");
            }
            C30972x0.m92318c(this.f115661d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m92160a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OnboardingSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gw2.h2$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ManageExternalItemsEntryPointOnboardingAction f115662d;

        /* renamed from: e */
        public final /* synthetic */ Function1<ClientSideAnalytics, Unit> f115663e;

        /* renamed from: f */
        public final /* synthetic */ C30975y0 f115664f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(ManageExternalItemsEntryPointOnboardingAction manageExternalItemsEntryPointOnboardingAction, Function1<? super ClientSideAnalytics, Unit> function1, C30975y0 c30975y0) {
            this.f115662d = manageExternalItemsEntryPointOnboardingAction;
            this.f115663e = function1;
            this.f115664f = c30975y0;
        }

        /* renamed from: h */
        public static final Unit m92162h(C30975y0 c30975y0) {
            c30975y0.m92333q3(true);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m92163g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(3067879, i14, -1, "com.eg.shareduicomponents.trips.tripItems.external.OnboardingSheet.<anonymous> (OnboardingSheet.kt:72)");
            }
            ManageExternalItemsEntryPointOnboardingAction manageExternalItemsEntryPointOnboardingAction = this.f115662d;
            Function1<ClientSideAnalytics, Unit> function1 = this.f115663e;
            interfaceC3048a.mo12271u(-448080888);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f115664f);
            final C30975y0 c30975y0 = this.f115664f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: gw2.i2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C30924h2.b.m92162h(c30975y0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C30924h2.m92120N(null, manageExternalItemsEntryPointOnboardingAction, function1, (Function0) objMo12199O, interfaceC3048a, 0, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m92163g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final boolean m92107A(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: B */
    public static final void m92108B(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: C */
    public static final Unit m92109C(C30975y0 c30975y0, Function1 function1, ManageExternalItemsLearnMoreAction manageExternalItemsLearnMoreAction) {
        c30975y0.m92333q3(false);
        function1.invoke(m92126T(manageExternalItemsLearnMoreAction));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m92110D(final String str, final List<String> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1883108207);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1883108207, i15, -1, "com.eg.shareduicomponents.trips.tripItems.external.HeaderSection (OnboardingSheet.kt:232)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            float f14 = 0.0f;
            int i16 = 1;
            Object obj = null;
            C18465v0.m46468a(str, new AbstractC52073a.g(EnumC52076d.f208149f, null, C33519j.INSTANCE.m99525a(), null, 10, null), C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "onboarding-header-tag"), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | 384 | (AbstractC52073a.g.f208131f << 3), 56);
            C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                C18465v0.m46468a((String) it.next(), new AbstractC52073a.c(null, null, C33519j.INSTANCE.m99525a(), null, 11, null), C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, f14, i16, obj), "onboarding-secondary-tag"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
                i16 = i16;
                obj = obj;
                f14 = f14;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gw2.u1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C30924h2.m92111E(str, list, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m92111E(String str, List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m92110D(str, list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m92112F(final Illustration illustration, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1788337776);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(illustration) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1788337776, i15, -1, "com.eg.shareduicomponents.trips.tripItems.external.Illustration (OnboardingSheet.kt:297)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "onboarding-illustration-tag");
            interfaceC3048aMo12172C.mo12271u(753648053);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: gw2.w1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C30924h2.m92113G((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM15206a, (Function1) objMo12199O);
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(illustration.getUrl(), false, null, false, 12, null);
            EnumC62201c enumC62201c = EnumC62201c.f247586d;
            EnumC62199a enumC62199a = EnumC62199a.f247572i;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(remote, modifierM241495c, null, new AbstractC62205g.SizeValue(c18518c.m48444q4(interfaceC3048aMo12172C, i16), c18518c.m48444q4(interfaceC3048aMo12172C, i16), null), enumC62199a, null, enumC62201c, 0, false, null, null, null, null, interfaceC3048a2, 1597440, 0, 8100);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gw2.x1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30924h2.m92114H(illustration, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m92113G(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241675z(clearAndSetSemantics);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m92114H(Illustration illustration, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m92112F(illustration, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m92115I(Modifier modifier, final List<ManageExternalItemsEntryPointOnboardingAction.Illustration> list, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(68250408);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(68250408, i16, -1, "com.eg.shareduicomponents.trips.tripItems.external.IllustrationSection (OnboardingSheet.kt:259)");
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ManageExternalItemsEntryPointOnboardingAction.Illustration illustration = (ManageExternalItemsEntryPointOnboardingAction.Illustration) it.next();
                Modifier modifierM7573h = C2043r1.m7573h(modifier3, 0.0f, 1, null);
                InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
                InterfaceC3070c.c cVarM12806i = companion.m12806i();
                C2008g c2008g = C2008g.f10113a;
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
                m92112F(m92127U(illustration), interfaceC3048aMo12172C, 0);
                Modifier.Companion companion3 = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i18 = C18518c.f60318b;
                C2049t1.m7612a(C2043r1.m7587v(companion3, c18518c.m48144E5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                C2044s c2044s = C2044s.f10280a;
                um0 um0Var = um0.f202305l;
                EgdsHeading egdsHeading = new EgdsHeading(m92130X(illustration), um0Var);
                Iterator it4 = it;
                int i19 = 0;
                C62931l.m195906b(C3519q2.m15206a(C2043r1.m7573h(companion3, 0.0f, 1, null), "onboarding-illustration-text-tag"), egdsHeading, null, um0Var, 0, interfaceC3048aMo12172C, 3078, 20);
                C2049t1.m7612a(C2043r1.m7574i(companion3, c18518c.m48517z5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12271u(514733168);
                Iterator<T> it5 = m92132Z(illustration).iterator();
                while (it5.hasNext()) {
                    InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                    C18465v0.m46468a((String) it5.next(), new AbstractC52073a.c(null, null, 0, null, 15, null), C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0, 0, null, interfaceC3048a2, (AbstractC52073a.c.f208127f << 3) | 384, 56);
                    interfaceC3048aMo12172C = interfaceC3048a2;
                    i19 = i19;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12244l();
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, i19);
                it = it4;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gw2.f2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30924h2.m92116J(modifier3, list, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m92116J(Modifier modifier, List list, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92115I(modifier, list, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0146  */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m92117K(@org.jetbrains.annotations.NotNull final rb0.ManageExternalItemsEntryPointOnboardingAction r27, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r28, androidx.compose.p019ui.Modifier r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ke.ClientSideAnalytics, kotlin.Unit> r30, gw2.C30975y0 r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gw2.C30924h2.m92117K(rb0.c1, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, gw2.y0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: L */
    public static final Unit m92118L(Function0 function0, Function1 function1, ManageExternalItemsEntryPointOnboardingAction manageExternalItemsEntryPointOnboardingAction) {
        function0.invoke();
        function1.invoke(m92125S(manageExternalItemsEntryPointOnboardingAction));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m92119M(ManageExternalItemsEntryPointOnboardingAction manageExternalItemsEntryPointOnboardingAction, Function0 function0, Modifier modifier, Function1 function1, C30975y0 c30975y0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92117K(manageExternalItemsEntryPointOnboardingAction, function0, modifier, function1, c30975y0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m92120N(androidx.compose.p019ui.Modifier r23, rb0.ManageExternalItemsEntryPointOnboardingAction r24, final kotlin.jvm.functions.Function1<? super ke.ClientSideAnalytics, kotlin.Unit> r25, final kotlin.jvm.functions.Function0<kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gw2.C30924h2.m92120N(androidx.compose.ui.Modifier, rb0.c1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: O */
    public static final Unit m92121O(Modifier modifier, ManageExternalItemsEntryPointOnboardingAction manageExternalItemsEntryPointOnboardingAction, Function1 function1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92120N(modifier, manageExternalItemsEntryPointOnboardingAction, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final ManageExternalItemsEntryPointLinkEmailAction m92123Q(ManageExternalItemsEntryPointOnboardingAction.LinkEmailButton linkEmailButton) {
        return linkEmailButton.getManageExternalItemsLinkEmailActionButton().getAction().getManageExternalItemsEntryPointLinkEmailAction();
    }

    /* renamed from: R */
    public static final ManageExternalItemsLearnMoreAction m92124R(ManageExternalItemsEntryPointOnboardingAction.LearnMoreButton learnMoreButton) {
        return learnMoreButton.getManageExternalItemsLearnMoreActionButton().getAction().getManageExternalItemsLearnMoreAction();
    }

    /* renamed from: S */
    public static final ClientSideAnalytics m92125S(ManageExternalItemsEntryPointOnboardingAction manageExternalItemsEntryPointOnboardingAction) {
        return manageExternalItemsEntryPointOnboardingAction.getToolbar().getTripsUISheetToolbar().getCloseAnalytics().getClientSideAnalytics();
    }

    /* renamed from: T */
    public static final ClientSideAnalytics m92126T(ManageExternalItemsLearnMoreAction manageExternalItemsLearnMoreAction) {
        return manageExternalItemsLearnMoreAction.getToolbar().getTripsUISheetToolbar().getCloseAnalytics().getClientSideAnalytics();
    }

    /* renamed from: U */
    public static final Illustration m92127U(ManageExternalItemsEntryPointOnboardingAction.Illustration illustration) {
        return illustration.getIllustratedContent().getIllustration().getIllustration();
    }

    /* renamed from: V */
    public static final AbstractC7990d m92128V(AbstractC7990d.e eVar, boolean z14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function0<Unit> function0, TripsUISheetToolbar tripsUISheetToolbar, Function0<Unit> function02, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Function0<Unit> function03;
        interfaceC3048a.mo12271u(1047503332);
        boolean z15 = (i15 & 2) != 0 ? false : z14;
        Function2<? super InterfaceC3048a, ? super Integer, Unit> function2M92013a = (i15 & 4) != 0 ? C30893a.f115517a.m92013a() : function2;
        if ((i15 & 8) != 0) {
            interfaceC3048a.mo12271u(-2058687787);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: gw2.e2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C30924h2.m92129W();
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            function03 = (Function0) objMo12199O;
        } else {
            function03 = function0;
        }
        TripsUISheetToolbar tripsUISheetToolbar2 = (i15 & 16) != 0 ? null : tripsUISheetToolbar;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1047503332, i14, -1, "com.eg.shareduicomponents.trips.tripItems.external.getFullScreenSheetStyle (OnboardingSheet.kt:149)");
        }
        if (z15) {
            String title = tripsUISheetToolbar2 != null ? tripsUISheetToolbar2.getTitle() : null;
            String str = title == null ? "" : title;
            String closeAccessibility = tripsUISheetToolbar2 != null ? tripsUISheetToolbar2.getCloseAccessibility() : null;
            eVar = new AbstractC7990d.e(str, function03, closeAccessibility == null ? "" : closeAccessibility, null, null, null, false, function2M92013a, 56, null);
        } else {
            function02.invoke();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eVar;
    }

    /* renamed from: W */
    public static final Unit m92129W() {
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final String m92130X(ManageExternalItemsEntryPointOnboardingAction.Illustration illustration) {
        return illustration.getIllustratedContent().getPrimary();
    }

    /* renamed from: Y */
    public static final TripsUIPrimaryButton m92131Y(ManageExternalItemsEntryPointOnboardingAction.LinkEmailButton linkEmailButton) {
        return linkEmailButton.getManageExternalItemsLinkEmailActionButton().getButton().getTripsUIPrimaryButton();
    }

    /* renamed from: Z */
    public static final List<String> m92132Z(ManageExternalItemsEntryPointOnboardingAction.Illustration illustration) {
        return illustration.getIllustratedContent().m199013c();
    }

    /* renamed from: a0 */
    public static final TripsUITertiaryButton m92134a0(ManageExternalItemsEntryPointOnboardingAction.LearnMoreButton learnMoreButton) {
        return learnMoreButton.getManageExternalItemsLearnMoreActionButton().getButton().getTripsUITertiaryButton();
    }

    /* renamed from: q */
    public static final void m92150q(@NotNull final ManageExternalItemsEntryPointOnboardingAction.LinkEmailButton linkEmailButton, @NotNull final ManageExternalItemsEntryPointOnboardingAction.LearnMoreButton learnMoreButton, @NotNull final Function1<? super ClientSideAnalytics, Unit> trackAnalytics, @NotNull final Function0<Unit> navigateToLearnMorePage, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(linkEmailButton, "linkEmailButton");
        Intrinsics.checkNotNullParameter(learnMoreButton, "learnMoreButton");
        Intrinsics.checkNotNullParameter(trackAnalytics, "trackAnalytics");
        Intrinsics.checkNotNullParameter(navigateToLearnMorePage, "navigateToLearnMorePage");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1382314049);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(linkEmailButton) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(learnMoreButton) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(trackAnalytics) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(navigateToLearnMorePage) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1382314049, i15, -1, "com.eg.shareduicomponents.trips.tripItems.external.ButtonSection (OnboardingSheet.kt:201)");
            }
            interfaceC3048aMo12172C.mo12271u(-2061042763);
            final C20475j c20475j = new C20475j();
            c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            TripsUIPrimaryButton tripsUIPrimaryButtonM92131Y = m92131Y(linkEmailButton);
            EnumC82438h enumC82438h = EnumC82438h.f340254h;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "onboarding-link-email-button-tag");
            interfaceC3048aMo12172C.mo12271u(1400388853);
            int i16 = i15 & 896;
            boolean zMo12203Q = (i16 == 256) | interfaceC3048aMo12172C.mo12203Q(linkEmailButton) | interfaceC3048aMo12172C.mo12203Q(c20475j);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: gw2.g2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C30924h2.m92151r(trackAnalytics, linkEmailButton, c20475j, (UisPrimeClientSideAnalytics) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i17 = i15;
            C65974h.m207026i(tripsUIPrimaryButtonM92131Y, modifierM15206a, enumC82438h, null, (Function1) objMo12199O, interfaceC3048aMo12172C, 432, 4);
            TripsUITertiaryButton tripsUITertiaryButtonM92134a0 = m92134a0(learnMoreButton);
            Modifier modifierM15206a2 = C3519q2.m15206a(companion, "onboarding-learn-more-button-tag");
            interfaceC3048aMo12172C.mo12271u(1400405892);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(learnMoreButton) | (i16 == 256) | ((i17 & 7168) == 2048);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: gw2.s1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C30924h2.m92153t(trackAnalytics, learnMoreButton, navigateToLearnMorePage, (UisPrimeClientSideAnalytics) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C65974h.m207028k(tripsUITertiaryButtonM92134a0, modifierM15206a2, enumC82438h, null, null, (Function1) objMo12199O2, interfaceC3048aMo12172C, 432, 12);
            InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
            interfaceC3048a3.mo12244l();
            interfaceC3048a2 = interfaceC3048a3;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
                interfaceC3048a2 = interfaceC3048a3;
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gw2.t1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30924h2.m92154u(linkEmailButton, learnMoreButton, trackAnalytics, navigateToLearnMorePage, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m92151r(final Function1 function1, ManageExternalItemsEntryPointOnboardingAction.LinkEmailButton linkEmailButton, C20475j c20475j, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        function1.invoke(m92123Q(linkEmailButton).getAnalytics().getClientSideAnalytics());
        C30914f0.m92056h0(null, c20475j, m92123Q(linkEmailButton), new Function1() { // from class: gw2.v1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C30924h2.m92152s(function1, (ClientSideAnalytics) obj);
            }
        }, 1, null);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m92152s(Function1 function1, ClientSideAnalytics it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m92153t(Function1 function1, ManageExternalItemsEntryPointOnboardingAction.LearnMoreButton learnMoreButton, Function0 function0, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        function1.invoke(m92124R(learnMoreButton).getAnalytics().getClientSideAnalytics());
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m92154u(ManageExternalItemsEntryPointOnboardingAction.LinkEmailButton linkEmailButton, ManageExternalItemsEntryPointOnboardingAction.LearnMoreButton learnMoreButton, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m92150q(linkEmailButton, learnMoreButton, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01b6  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m92155v(@org.jetbrains.annotations.NotNull final cd3.AbstractC7990d.e r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r25, @org.jetbrains.annotations.NotNull final rb0.ManageExternalItemsLearnMoreAction r26, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ke.ClientSideAnalytics, kotlin.Unit> r27, @org.jetbrains.annotations.NotNull final gw2.C30975y0 r28, androidx.compose.p019ui.Modifier r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gw2.C30924h2.m92155v(cd3.d$e, kotlin.jvm.functions.Function0, rb0.t1, kotlin.jvm.functions.Function1, gw2.y0, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w */
    public static final Unit m92156w(InterfaceC53449i1 interfaceC53449i1) {
        m92108B(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m92157x(C30975y0 c30975y0, Function0 function0, Function0 function02, InterfaceC53449i1 interfaceC53449i1) {
        if (m92107A(interfaceC53449i1)) {
            c30975y0.m92331o3(function0, function02);
        }
        m92108B(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m92158y(AbstractC7990d.e eVar, Function0 function0, ManageExternalItemsLearnMoreAction manageExternalItemsLearnMoreAction, Function1 function1, C30975y0 c30975y0, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92155v(eVar, function0, manageExternalItemsLearnMoreAction, function1, c30975y0, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final boolean m92159z(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }
}
