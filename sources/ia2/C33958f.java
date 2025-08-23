package ia2;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import ia2.C33958f;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l92.C43319j;
import ma2.C46530o;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import nu.InsurtechClickstreamAnalytics;
import p390ku.InsurtechButtonFragment;
import p390ku.InsurtechGraphicStylizedText;
import p390ku.InsurtechPrimaryButtonFragment;
import p390ku.InsurtechProductSelectAction;
import p390ku.InsurtechSelectionFooter;
import p390ku.InsurtechSelectionSection;
import qq1.C62919e0;
import re.EgdsButtonFragment;
import re.UiPrimaryButtonFragment;
import t92.C71932b;
import tz2.InterfaceC74590v;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import y82.C85037m0;

/* compiled from: PostPurchaseBenefitDialogFooter.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u001aN\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a!\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0013²\u0006\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00028\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lku/x7;", "selectionFooter", "", "selectedInsuranceProductId", "Ltz2/v;", "tracking", "Lkotlin/Function1;", "Lku/t5;", "Lkotlin/ParameterName;", "name", "action", "", "onButtonClick", "b", "(Lku/x7;Ljava/lang/String;Ltz2/v;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "updateProductSelectionAction", "i", "(Lku/t5;Ltz2/v;)V", "updatedProductId", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ia2.f */
/* loaded from: classes19.dex */
public final class C33958f {

    /* compiled from: PostPurchaseBenefitDialogFooter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ia2.f$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InsurtechSelectionSection f128816d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<String> f128817e;

        /* renamed from: f */
        public final /* synthetic */ InsurtechProductSelectAction f128818f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f128819g;

        /* renamed from: h */
        public final /* synthetic */ Function1<InsurtechProductSelectAction, Unit> f128820h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InsurtechSelectionSection insurtechSelectionSection, InterfaceC53449i1<String> interfaceC53449i1, InsurtechProductSelectAction insurtechProductSelectAction, InterfaceC74590v interfaceC74590v, Function1<? super InsurtechProductSelectAction, Unit> function1) {
            this.f128816d = insurtechSelectionSection;
            this.f128817e = interfaceC53449i1;
            this.f128818f = insurtechProductSelectAction;
            this.f128819g = interfaceC74590v;
            this.f128820h = function1;
        }

        /* renamed from: h */
        public static final Unit m101047h(InsurtechProductSelectAction insurtechProductSelectAction, InterfaceC74590v interfaceC74590v, Function1 function1, InterfaceC53449i1 interfaceC53449i1) {
            C33958f.m101040d(interfaceC53449i1, insurtechProductSelectAction != null ? insurtechProductSelectAction.getId() : null);
            if (interfaceC74590v != null) {
                C33958f.m101045i(insurtechProductSelectAction, interfaceC74590v);
            }
            if (insurtechProductSelectAction != null) {
                function1.invoke(insurtechProductSelectAction);
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m101048g(InterfaceC3048a interfaceC3048a, int i14) {
            InsurtechPrimaryButtonFragment.Button button;
            UiPrimaryButtonFragment uiPrimaryButtonFragment;
            UiPrimaryButtonFragment.OnEGDSButton onEGDSButton;
            EgdsButtonFragment egdsButtonFragment;
            InterfaceC3048a interfaceC3048a2;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1167922694, i14, -1, "com.eg.shareduicomponents.insurtech.postPurchase.ui.dialogs.PostPurchaseBenefitDialogFooter.<anonymous> (PostPurchaseBenefitDialogFooter.kt:55)");
            }
            C2008g c2008g = C2008g.f10113a;
            C2008g.f fVarM7424e = c2008g.m7424e();
            InsurtechSelectionSection insurtechSelectionSection = this.f128816d;
            final InterfaceC53449i1<String> interfaceC53449i1 = this.f128817e;
            final InsurtechProductSelectAction insurtechProductSelectAction = this.f128818f;
            final InterfaceC74590v interfaceC74590v = this.f128819g;
            final Function1<InsurtechProductSelectAction, Unit> function1 = this.f128820h;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7424e, companion2.m12809l(), interfaceC3048a, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C85037m0.m267430b(insurtechSelectionSection.getPrice().getInsurancePricePresentation(), new AbstractC52073a.e(EnumC52076d.f208150g, EnumC52075c.f208135f, 0, null, 12, null), new AbstractC52073a.b(null, null, 0, null, 15, null), null, true, interfaceC3048a, (AbstractC52073a.e.f208129f << 3) | 24576 | (AbstractC52073a.b.f208126f << 6), 8);
            C2049t1.m7612a(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), interfaceC3048a, 0);
            String primary = null;
            if (C33958f.m101039c(interfaceC53449i1) != null) {
                interfaceC3048a.mo12271u(-86780970);
                InsurtechSelectionSection.SelectedText selectedText = insurtechSelectionSection.getSelectedText();
                InsurtechGraphicStylizedText insurtechGraphicStylizedText = selectedText != null ? selectedText.getInsurtechGraphicStylizedText() : null;
                if (insurtechGraphicStylizedText == null) {
                    interfaceC3048a2 = interfaceC3048a;
                } else {
                    InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7434o(C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b)), companion2.m12809l(), interfaceC3048a, 0);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion);
                    Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
                    if (interfaceC3048a.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a.mo12250n();
                    if (interfaceC3048a.getInserting()) {
                        interfaceC3048a.mo12213V(function0M14357a2);
                    } else {
                        interfaceC3048a.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b2, companion3.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                    if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                        interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                        interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                    C71932b.m224511b(insurtechGraphicStylizedText.getGrapic().getInsurtechUIGraphic(), null, interfaceC3048a, 0, 2);
                    interfaceC3048a2 = interfaceC3048a;
                    C62919e0.m195855b(null, insurtechGraphicStylizedText.getStylizedText().getEgdsStylizedText(), 0, 0, 0, interfaceC3048a2, 0, 29);
                    interfaceC3048a2.mo12244l();
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-86287822);
                InsurtechButtonFragment insurtechButtonFragment = insurtechSelectionSection.getClickableElement().getInsurtechButtonFragment();
                if (insurtechButtonFragment != null) {
                    AbstractC82441k.Primary primary2 = new AbstractC82441k.Primary(EnumC82438h.f340253g);
                    InsurtechPrimaryButtonFragment insurtechPrimaryButtonFragment = insurtechButtonFragment.getInsurtechPrimaryButtonFragment();
                    if (insurtechPrimaryButtonFragment != null && (button = insurtechPrimaryButtonFragment.getButton()) != null && (uiPrimaryButtonFragment = button.getUiPrimaryButtonFragment()) != null && (onEGDSButton = uiPrimaryButtonFragment.getOnEGDSButton()) != null && (egdsButtonFragment = onEGDSButton.getEgdsButtonFragment()) != null) {
                        primary = egdsButtonFragment.getPrimary();
                    }
                    EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(primary2, null, primary, false, false, false, null, 122, null);
                    Modifier modifierM15206a = C3519q2.m15206a(companion, "BenefitDialogSelectButton");
                    interfaceC3048a.mo12271u(-1482905072);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(insurtechProductSelectAction) | interfaceC3048a.mo12203Q(interfaceC74590v) | interfaceC3048a.mo12268t(function1);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: ia2.e
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C33958f.a.m101047h(insurtechProductSelectAction, interfaceC74590v, function1, interfaceC53449i1);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048a, 384, 8);
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m101048g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0118  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m101038b(@org.jetbrains.annotations.NotNull final p390ku.InsurtechSelectionFooter r16, final java.lang.String r17, final tz2.InterfaceC74590v r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super p390ku.InsurtechProductSelectAction, kotlin.Unit> r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ia2.C33958f.m101038b(ku.x7, java.lang.String, tz2.v, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: c */
    public static final String m101039c(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: d */
    public static final void m101040d(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: e */
    public static final Unit m101041e(InsurtechSelectionFooter insurtechSelectionFooter, String str, InterfaceC74590v interfaceC74590v, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m101038b(insurtechSelectionFooter, str, interfaceC74590v, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m101045i(InsurtechProductSelectAction insurtechProductSelectAction, InterfaceC74590v interfaceC74590v) {
        InsurtechProductSelectAction.ClickAnalytics clickAnalytics;
        InsurtechProductSelectAction.OnInsurtechAnalyticsData onInsurtechAnalyticsData;
        InsurtechClickstreamAnalytics insurtechClickstreamAnalytics;
        List<InsurtechClickstreamAnalytics.EgClickstreamAnalyticsDatum> listM175139a;
        InsurtechProductSelectAction.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        if (insurtechProductSelectAction != null && (analytics = insurtechProductSelectAction.getAnalytics()) != null && (clientSideAnalytics = analytics.getClientSideAnalytics()) != null) {
            C43319j.m136619c(clientSideAnalytics, interfaceC74590v, null, 2, null);
        }
        if (insurtechProductSelectAction == null || (clickAnalytics = insurtechProductSelectAction.getClickAnalytics()) == null || (onInsurtechAnalyticsData = clickAnalytics.getOnInsurtechAnalyticsData()) == null || (insurtechClickstreamAnalytics = onInsurtechAnalyticsData.getInsurtechClickstreamAnalytics()) == null || (listM175139a = insurtechClickstreamAnalytics.m175139a()) == null) {
            return;
        }
        for (InsurtechClickstreamAnalytics.EgClickstreamAnalyticsDatum egClickstreamAnalyticsDatum : listM175139a) {
            if (Intrinsics.m123810e(egClickstreamAnalyticsDatum.getInsurtechClickstreamAnalyticsData().getEventName(), "insurance_option.selected")) {
                C46530o.m146554a(interfaceC74590v, "insurance_option.selected", egClickstreamAnalyticsDatum.getInsurtechClickstreamAnalyticsData().getPayload());
            }
        }
    }
}
