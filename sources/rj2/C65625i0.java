package rj2;

import android.content.Context;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expediagroup.egds.components.core.composables.C18450q;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.p063eg.shareduicomponents.packages.C9330R;
import ge.EgdsActionDialog;
import ge.EgdsButton;
import ge.EgdsStandardBadge;
import java.util.List;
import jr3.C37921a;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.PackageSearchCardPriceSection;
import kotlin.PriceSummary;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p307i2.C33520k;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p755xw.PackageUIDisclaimerDialog;
import rj2.C65625i0;
import vq1.C78228k;
import zj2.AbstractC87886a;

/* compiled from: PriceSection.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a<\u0010\b\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002H\u0007¢\u0006\u0004\b\b\u0010\t\u001a:\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00070\u0002H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a-\u0010\u0017\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001b²\u0006\u000e\u0010\u0019\u001a\u0004\u0018\u00010\u00008\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001a\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ldh1/t;", "packageSearchCardPriceSection", "Lkotlin/Function1;", "Lzj2/a;", "Lkotlin/ParameterName;", "name", "interaction", "", "o", "(Ldh1/t;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lxw/l2;", "disclaimerDialogData", "Lke/l;", "analytics", "onDismiss", "A", "(Lxw/l2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "iconData", "Landroidx/compose/ui/Modifier;", "modifier", "", "withTrailingSpace", "m", "(Lcom/bex/graphqlmodels/egds/fragment/Icon;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)V", "priceSectionData", "showDialog", "packages_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rj2.i0 */
/* loaded from: classes2.dex */
public final class C65625i0 {

    /* compiled from: PriceSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: rj2.i0$a */
    public static final class a implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PriceSummary f262871d;

        /* renamed from: e */
        public final /* synthetic */ PackageUIDisclaimerDialog f262872e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC87886a, Unit> f262873f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f262874g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(PriceSummary priceSummary, PackageUIDisclaimerDialog packageUIDisclaimerDialog, Function1<? super AbstractC87886a, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f262871d = priceSummary;
            this.f262872e = packageUIDisclaimerDialog;
            this.f262873f = function1;
            this.f262874g = interfaceC53449i1;
        }

        /* renamed from: n */
        public static final Modifier m205235n(final Context context, final String str, Modifier conditional) {
            Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
            return C77028m.m241495c(conditional, new Function1() { // from class: rj2.g0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C65625i0.a.m205236r(context, str, (InterfaceC77038w) obj);
                }
            });
        }

        /* renamed from: r */
        public static final Unit m205236r(Context context, String str, InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241632d0(clearAndSetSemantics, C37921a.m113651c(context, C9330R.string.accessibility_cont_desc_price_TEMPLATE).m113662l(AppsFlyerConstants.PRICE, str).m113657b().toString());
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final Unit m205237v(PackageUIDisclaimerDialog packageUIDisclaimerDialog, InterfaceC53449i1 interfaceC53449i1, Function1 function1) {
            PackageUIDisclaimerDialog.Analytics analytics;
            ClientSideAnalytics clientSideAnalytics;
            if (!C65625i0.m205227x(interfaceC53449i1)) {
                C65625i0.m205228y(interfaceC53449i1, true);
            }
            if (packageUIDisclaimerDialog != null && (analytics = packageUIDisclaimerDialog.getAnalytics()) != null && (clientSideAnalytics = analytics.getClientSideAnalytics()) != null) {
                function1.invoke(new AbstractC87886a.d(clientSideAnalytics));
            }
            return Unit.f159932a;
        }

        /* renamed from: w */
        public static final Modifier m205238w(final Context context, final String str, Modifier conditional) {
            Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
            return C77028m.m241495c(conditional, new Function1() { // from class: rj2.h0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C65625i0.a.m205239x(context, str, (InterfaceC77038w) obj);
                }
            });
        }

        /* renamed from: x */
        public static final Unit m205239x(Context context, String str, InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241632d0(clearAndSetSemantics, C37921a.m113651c(context, C9330R.string.accessibility_cont_desc_strike_price_TEMPLATE).m113662l("strikeprice", str).m113657b().toString());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m205240m(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: m */
        public final void m205240m(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            String accessibility;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a2.mo12268t(FlowRow) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(948514975, i15, -1, "com.eg.shareduicomponents.packages.packageSearch.card.PriceSection.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PriceSection.kt:144)");
            }
            final Context context = (Context) interfaceC3048a2.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            PackageUIDisclaimerDialog disclaimer = this.f262871d.getDisclaimer();
            interfaceC3048a2.mo12271u(-256833723);
            if (disclaimer != null) {
                final PackageUIDisclaimerDialog packageUIDisclaimerDialog = this.f262872e;
                final Function1<AbstractC87886a, Unit> function1 = this.f262873f;
                final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f262874g;
                Icon icon = disclaimer.getGraphic().getIcon();
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048a2.mo12271u(243022365);
                boolean zMo12203Q = interfaceC3048a2.mo12203Q(packageUIDisclaimerDialog) | interfaceC3048a2.mo12268t(function1);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: rj2.d0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C65625i0.a.m205237v(packageUIDisclaimerDialog, interfaceC53449i1, function1);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                interfaceC3048a2.mo12262r();
                C65625i0.m205216m(icon, C3519q2.m15206a(FlowRow.mo7513c(C2258n.m8471d(companion, false, null, null, (Function0) objMo12199O, 7, null), InterfaceC3070c.INSTANCE.m12806i()), "PackageSearchCardDisclaimerIcon"), false, interfaceC3048a2, 384, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            final String strikeThroughPrice = this.f262871d.getStrikeThroughPrice();
            interfaceC3048a2.mo12271u(-256799484);
            InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
            if (strikeThroughPrice != null) {
                PriceSummary priceSummary = this.f262871d;
                AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, C33520k.INSTANCE.m99539b(), 7, null);
                Modifier modifierMo7513c = FlowRow.mo7513c(C3519q2.m15206a(Modifier.INSTANCE, "PackageSearchCardStrikePrice"), InterfaceC3070c.INSTANCE.m12806i());
                String accessibility2 = priceSummary.getAccessibility();
                boolean z14 = accessibility2 != null && accessibility2.length() == 0;
                interfaceC3048a2.mo12271u(243067218);
                boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(context) | interfaceC3048a2.mo12268t(strikeThroughPrice);
                Object objMo12199O2 = interfaceC3048a2.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: rj2.e0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C65625i0.a.m205238w(context, strikeThroughPrice, (Modifier) obj);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O2);
                }
                interfaceC3048a2.mo12262r();
                C18465v0.m46468a(strikeThroughPrice, cVar, C78228k.m245701d(modifierMo7513c, z14, (Function1) objMo12199O2), 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 56);
                interfaceC3048a3 = interfaceC3048a;
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a3.mo12262r();
            String mainPrice = this.f262871d.getMainPrice();
            if (mainPrice != null) {
                PriceSummary priceSummary2 = this.f262871d;
                final String mainPrice2 = priceSummary2.getMainPrice();
                AbstractC52073a.e eVar = new AbstractC52073a.e(EnumC52076d.f208150g, null, C33519j.INSTANCE.m99526b(), null, 10, null);
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "PackageSearchCardMainPrice");
                String strikeThroughPrice2 = priceSummary2.getStrikeThroughPrice();
                boolean z15 = strikeThroughPrice2 != null && strikeThroughPrice2.length() > 0 && (accessibility = priceSummary2.getAccessibility()) != null && accessibility.length() == 0;
                interfaceC3048a3.mo12271u(243114705);
                boolean zMo12203Q3 = interfaceC3048a3.mo12203Q(context) | interfaceC3048a3.mo12268t(mainPrice2);
                Object objMo12199O3 = interfaceC3048a3.mo12199O();
                if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: rj2.f0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C65625i0.a.m205235n(context, mainPrice2, (Modifier) obj);
                        }
                    };
                    interfaceC3048a3.mo12187I(objMo12199O3);
                }
                interfaceC3048a3.mo12262r();
                C18465v0.m46468a(mainPrice, eVar, C78228k.m245701d(modifierM15206a, z15, (Function1) objMo12199O3), 0, 0, null, interfaceC3048a, AbstractC52073a.e.f208129f << 3, 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* renamed from: A */
    public static final void m205198A(@NotNull final PackageUIDisclaimerDialog disclaimerDialogData, @NotNull final Function1<? super ClientSideAnalytics, Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EgdsButton egdsButton;
        Intrinsics.checkNotNullParameter(disclaimerDialogData, "disclaimerDialogData");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1990623169);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(disclaimerDialogData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1990623169, i15, -1, "com.eg.shareduicomponents.packages.packageSearch.card.ShowPriceInfoDialog (PriceSection.kt:242)");
            }
            EgdsActionDialog egdsActionDialog = disclaimerDialogData.getDialog().getEgdsActionDialog();
            List<EgdsActionDialog.Button> listM87943a = egdsActionDialog.getFooter().m87943a();
            EgdsActionDialog.CloseAnalytics closeAnalytics = egdsActionDialog.getCloseAnalytics();
            EGDSDialogButtonAttributes eGDSDialogButtonAttributes = null;
            final ClientSideAnalytics clientSideAnalytics = closeAnalytics != null ? closeAnalytics.getClientSideAnalytics() : null;
            EgdsActionDialog.Button button = (EgdsActionDialog.Button) CollectionsKt.firstOrNull(listM87943a);
            String primary = (button == null || (egdsButton = button.getEgdsButton()) == null) ? null : egdsButton.getPrimary();
            interfaceC3048aMo12172C.mo12271u(-869908543);
            if (primary != null) {
                interfaceC3048aMo12172C.mo12271u(-1495092723);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics) | ((i15 & 112) == 32);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: rj2.b0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C65625i0.m205199B(clientSideAnalytics, onDismiss);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                eGDSDialogButtonAttributes = new EGDSDialogButtonAttributes(primary, false, (Function0) objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (eGDSDialogButtonAttributes != null) {
                String text = disclaimerDialogData.getText();
                EnumC46643c enumC46643c = EnumC46643c.f187443d;
                EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = {eGDSDialogButtonAttributes};
                interfaceC3048aMo12172C.mo12271u(-1495083763);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics) | ((i15 & 112) == 32);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: rj2.c0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C65625i0.m205200C(clientSideAnalytics, onDismiss);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18450q.m46268e(text, enumC46643c, eGDSDialogButtonAttributesArr, (Function0) objMo12199O2, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 6) | 48);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj2.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65625i0.m205201D(disclaimerDialogData, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m205199B(ClientSideAnalytics clientSideAnalytics, Function1 function1) {
        if (clientSideAnalytics != null) {
            function1.invoke(clientSideAnalytics);
        }
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m205200C(ClientSideAnalytics clientSideAnalytics, Function1 function1) {
        if (clientSideAnalytics != null) {
            function1.invoke(clientSideAnalytics);
        }
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m205201D(PackageUIDisclaimerDialog packageUIDisclaimerDialog, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m205198A(packageUIDisclaimerDialog, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m205216m(final com.bex.graphqlmodels.egds.fragment.Icon r14, androidx.compose.p019ui.Modifier r15, boolean r16, androidx.compose.runtime.InterfaceC3048a r17, final int r18, final int r19) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rj2.C65625i0.m205216m(com.bex.graphqlmodels.egds.fragment.Icon, androidx.compose.ui.Modifier, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m205217n(Icon icon, Modifier modifier, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m205216m(icon, modifier, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0207  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m205218o(final kotlin.PackageSearchCardPriceSection r32, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super zj2.AbstractC87886a, kotlin.Unit> r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35) {
        /*
            Method dump skipped, instructions count: 1202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rj2.C65625i0.m205218o(dh1.t, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: p */
    public static final PackageSearchCardPriceSection m205219p(InterfaceC53449i1<PackageSearchCardPriceSection> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: q */
    public static final Modifier m205220q(final EgdsStandardBadge egdsStandardBadge, Modifier conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        C77028m.m241497e(conditional, true, new Function1() { // from class: rj2.z
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C65625i0.m205221r((InterfaceC77038w) obj);
            }
        });
        return C77028m.m241495c(conditional, new Function1() { // from class: rj2.a0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C65625i0.m205222s(egdsStandardBadge, (InterfaceC77038w) obj);
            }
        });
    }

    /* renamed from: r */
    public static final Unit m205221r(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m205222s(EgdsStandardBadge egdsStandardBadge, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, String.valueOf(egdsStandardBadge != null ? egdsStandardBadge.getText() : null));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Modifier m205223t(final InterfaceC53449i1 interfaceC53449i1, Modifier conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        C77028m.m241497e(conditional, true, new Function1() { // from class: rj2.x
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C65625i0.m205224u((InterfaceC77038w) obj);
            }
        });
        return C77028m.m241495c(conditional, new Function1() { // from class: rj2.y
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C65625i0.m205225v(interfaceC53449i1, (InterfaceC77038w) obj);
            }
        });
    }

    /* renamed from: u */
    public static final Unit m205224u(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m205225v(InterfaceC53449i1 interfaceC53449i1, InterfaceC77038w clearAndSetSemantics) {
        PriceSummary priceSummary;
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        PackageSearchCardPriceSection packageSearchCardPriceSectionM205219p = m205219p(interfaceC53449i1);
        C77035t.m241632d0(clearAndSetSemantics, String.valueOf((packageSearchCardPriceSectionM205219p == null || (priceSummary = packageSearchCardPriceSectionM205219p.getPriceSummary()) == null) ? null : priceSummary.getAccessibility()));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m205226w(PackageSearchCardPriceSection packageSearchCardPriceSection, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m205218o(packageSearchCardPriceSection, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final boolean m205227x(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: y */
    public static final void m205228y(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: z */
    public static final Unit m205229z(Function1 function1, InterfaceC53449i1 interfaceC53449i1, ClientSideAnalytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        m205228y(interfaceC53449i1, false);
        function1.invoke(new AbstractC87886a.d(analytics));
        return Unit.f159932a;
    }
}
