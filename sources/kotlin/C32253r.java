package kotlin;

import ai.EgLabsTripCollaborationOnboardingScreenQuery;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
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
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21575f;
import db3.C21585p;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ke.ClientSideAnalytics;
import kotlin.C20513v1;
import kotlin.C32253r;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import md0.vr0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p607t1.C71326e;
import p658v0.C76975c;
import pc3.EnumC59867a;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qr1.C62963h;
import rz2.C66903q;
import s72.C68038n;
import s72.C68042r;
import sy2.C71231j;
import tc3.AbstractC72106j;
import tc3.EGDSInlineLinkModel;
import tc3.EGDSInlineLinks;
import tc3.EnumC72105i;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: OnBoardingScreen.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a?\u0010\b\u001a\u00020\u00052\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\f\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u000e\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u000e\u0010\r\u001a\u0019\u0010\u000f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0019\u0010\u0016\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u0016\u0010\u0010\u001a\u0019\u0010\u0017\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u0017\u0010\u0010\u001a\u0019\u0010\u0018\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u0018\u0010\u0010¨\u0006\u0019"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lai/a$e;", "state", "Lkotlin/Function0;", "", "onClose", "onContinue", Defaults.ABLY_VERSION_PARAM, "(Ln0/d3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lai/a$g;", "egLabsTripCollaborationOnboardingScreen", "k", "(Lkotlin/jvm/functions/Function0;Lai/a$g;Landroidx/compose/runtime/a;I)V", "q", "t", "(Lai/a$g;Landroidx/compose/runtime/a;I)V", "Lhj2/u;", "spannableText", "Ltc3/b;", "A", "(Lhj2/u;Landroidx/compose/runtime/a;I)Ltc3/b;", "y", "o", "m", "one-graph-experience_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hj2.r */
/* loaded from: classes2.dex */
public final class C32253r {

    /* compiled from: OnBoardingScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hj2.r$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Pair<Boolean, String>> f121228d;

        public a(InterfaceC53449i1<Pair<Boolean, String>> interfaceC53449i1) {
            this.f121228d = interfaceC53449i1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m95518h(InterfaceC53449i1 interfaceC53449i1) {
            interfaceC53449i1.setValue(new Pair(Boolean.FALSE, ""));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m95519g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1564484205, i14, -1, "com.eg.shareduicomponents.oneGraphExperience.multiParticipantChat.onboarding.getFooterTextAndLink.<anonymous> (OnBoardingScreen.kt:251)");
            }
            boolean zBooleanValue = this.f121228d.getValue().m122970e().booleanValue();
            String strM122971f = this.f121228d.getValue().m122971f();
            interfaceC3048a.mo12271u(314539471);
            final InterfaceC53449i1<Pair<Boolean, String>> interfaceC53449i1 = this.f121228d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: hj2.q
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C32253r.a.m95518h(interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C20513v1.m59823i(zBooleanValue, strM122971f, (Function0) objMo12199O, interfaceC3048a, 384);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m95519g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: A */
    public static final EGDSInlineLinks m95489A(@NotNull SpannableText spannableText, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(spannableText, "spannableText");
        interfaceC3048a.mo12271u(275181357);
        if (C3049b.m12463J()) {
            C3049b.m12472S(275181357, i14, -1, "com.eg.shareduicomponents.oneGraphExperience.multiParticipantChat.onboarding.getFooterTextAndLink (OnBoardingScreen.kt:226)");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (EgLabsTripCollaborationOnboardingScreenQuery.ResourceLink resourceLink : spannableText.m95524a()) {
            if (!StringsKt.m130339n0(resourceLink.getResourceUrl()) && !StringsKt.m130339n0(resourceLink.getResourceName())) {
                linkedHashMap.put(resourceLink.getResourceName(), resourceLink.getResourceUrl());
                spannableText.m95526c(C41405k.m130407J(spannableText.getText(), resourceLink.getResourceName(), "%@", false, 4, null));
            }
        }
        ArrayList arrayList = new ArrayList();
        interfaceC3048a.mo12271u(-1143108942);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C53513x2.m167685f(new Pair(Boolean.FALSE, ""), null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-1143106905);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            final String str2 = (String) entry.getValue();
            interfaceC3048a.mo12271u(314527402);
            boolean zMo12268t = interfaceC3048a.mo12268t(str2);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: hj2.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C32253r.m95490B(interfaceC53449i1, str2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            arrayList.add(new EGDSInlineLinkModel(str, (Function0) objMo12199O2));
        }
        interfaceC3048a.mo12262r();
        C53482q.m167585a(C21585p.m63423d().m167645d(C21575f.m63406e(interfaceC3048a, 0)), C76975c.m241308e(1564484205, true, new a(interfaceC53449i1), interfaceC3048a, 54), interfaceC3048a, C53504v1.f214261i | 48);
        EGDSInlineLinks eGDSInlineLinks = new EGDSInlineLinks(spannableText.getText(), "%@", arrayList);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSInlineLinks;
    }

    /* renamed from: B */
    public static final Unit m95490B(InterfaceC53449i1 interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(new Pair(Boolean.TRUE, str));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m95501k(@NotNull Function0<Unit> onContinue, final EgLabsTripCollaborationOnboardingScreenQuery.EgLabsTripCollaborationOnboardingScreen egLabsTripCollaborationOnboardingScreen, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Modifier.Companion companion;
        int i16;
        int i17;
        int i18;
        final Function0<Unit> function0;
        EgLabsTripCollaborationOnboardingScreenQuery.Image image;
        Intrinsics.checkNotNullParameter(onContinue, "onContinue");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1106687813);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12203Q(onContinue) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(egLabsTripCollaborationOnboardingScreen) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function0 = onContinue;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1106687813, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.multiParticipantChat.onboarding.ContentOnBoardingScreen (OnBoardingScreen.kt:124)");
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7349l(companion2, c18518c.m48144E5(interfaceC3048aMo12172C, i19), c18518c.m48136D5(interfaceC3048aMo12172C, i19)), "ContentColumnTestTag");
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion3.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            int i24 = (i15 >> 3) & 14;
            m95503m(egLabsTripCollaborationOnboardingScreen, interfaceC3048aMo12172C, i24);
            C2049t1.m7612a(C1998d1.m7352o(companion2, 0.0f, 0.0f, 0.0f, c18518c.m48183J4(interfaceC3048aMo12172C, i19), 7, null), interfaceC3048aMo12172C, 0);
            String url = (egLabsTripCollaborationOnboardingScreen == null || (image = egLabsTripCollaborationOnboardingScreen.getImage()) == null) ? null : image.getUrl();
            interfaceC3048aMo12172C.mo12271u(360191315);
            if (url == null) {
                i16 = i15;
                i18 = i19;
                companion = companion2;
                i17 = 0;
            } else {
                companion = companion2;
                i16 = i15;
                i17 = 0;
                i18 = i19;
                C18399a0.m45666b(new AbstractC62206h.Remote(url, false, null, false, 12, null), C3519q2.m15206a(c2044s.mo7548c(companion2, companion3.m12804g()), "ContentImageTag"), null, new AbstractC62205g.SizeValue(C42759h.m134762p(200), C42759h.m134762p(254), null), EnumC62199a.f247569f, null, EnumC62201c.f247586d, 0, false, null, null, null, null, interfaceC3048aMo12172C, 1597440, 0, 8100);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion5 = companion;
            C2049t1.m7612a(C1998d1.m7352o(companion5, 0.0f, c18518c.m48295X4(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, i17);
            m95505o(egLabsTripCollaborationOnboardingScreen, interfaceC3048aMo12172C, i24);
            C2049t1.m7612a(C1998d1.m7352o(companion5, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, i17);
            m95515y(egLabsTripCollaborationOnboardingScreen, interfaceC3048aMo12172C, i24);
            C2049t1.m7612a(C1998d1.m7352o(companion5, 0.0f, c18518c.m48295X4(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, i17);
            Modifier modifierM15206a2 = C3519q2.m15206a(C2043r1.m7569d(companion5, 0.0f, 1, null), "TermsAndConditionColumnTag");
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7420a(), companion3.m12808k(), interfaceC3048aMo12172C, 6);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, i17);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a2);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            function0 = onContinue;
            m95507q(function0, egLabsTripCollaborationOnboardingScreen, interfaceC3048aMo12172C, i16 & WebSocketProtocol.PAYLOAD_SHORT);
            C2049t1.m7612a(C1998d1.m7352o(companion5, 0.0f, c18518c.m48295X4(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, i17);
            m95510t(egLabsTripCollaborationOnboardingScreen, interfaceC3048aMo12172C, i24);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hj2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32253r.m95502l(function0, egLabsTripCollaborationOnboardingScreen, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m95502l(Function0 function0, EgLabsTripCollaborationOnboardingScreenQuery.EgLabsTripCollaborationOnboardingScreen egLabsTripCollaborationOnboardingScreen, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95501k(function0, egLabsTripCollaborationOnboardingScreen, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m95503m(final EgLabsTripCollaborationOnboardingScreenQuery.EgLabsTripCollaborationOnboardingScreen egLabsTripCollaborationOnboardingScreen, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2135740677);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egLabsTripCollaborationOnboardingScreen) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2135740677, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.multiParticipantChat.onboarding.HeaderOfBody (OnBoardingScreen.kt:363)");
            }
            String headerText = egLabsTripCollaborationOnboardingScreen != null ? egLabsTripCollaborationOnboardingScreen.getHeaderText() : null;
            interfaceC3048aMo12172C.mo12271u(-494047642);
            if (headerText != null) {
                C18465v0.m46468a(headerText, new AbstractC52073a.f(EnumC52076d.f208149f, null, 0, null, 14, null), C3519q2.m15206a(Modifier.INSTANCE, "centerHeaderText"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.f.f208130f << 3) | 384, 56);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48143E4(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hj2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32253r.m95504n(egLabsTripCollaborationOnboardingScreen, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m95504n(EgLabsTripCollaborationOnboardingScreenQuery.EgLabsTripCollaborationOnboardingScreen egLabsTripCollaborationOnboardingScreen, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95503m(egLabsTripCollaborationOnboardingScreen, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m95505o(final EgLabsTripCollaborationOnboardingScreenQuery.EgLabsTripCollaborationOnboardingScreen egLabsTripCollaborationOnboardingScreen, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EgLabsTripCollaborationOnboardingScreenQuery.InspirationSection inspirationSection;
        EgLabsTripCollaborationOnboardingScreenQuery.InspirationSection inspirationSection2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(580070480);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12203Q(egLabsTripCollaborationOnboardingScreen) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(580070480, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.multiParticipantChat.onboarding.InspirationSection (OnBoardingScreen.kt:311)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "InspirationSectionRow");
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048aMo12172C, 0);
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
            Modifier modifierMo7513c = c2038p1.mo7513c(companion, companion2.m12809l());
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierMo7513c, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null);
            float f14 = 22;
            C18399a0.m45666b(new AbstractC62206h.Remote(C2654u.m10476a(interfaceC3048aMo12172C, 0) ? "https://a.travel-assets.com/travel-assets-manager/romie/Romie-Icon_white-1.png" : "https://a.travel-assets.com/travel-assets-manager/romie/Romie-Icon-1.png", false, null, false, 12, null), modifierM7352o, null, new AbstractC62205g.SizeValue(C42759h.m134762p(f14), C42759h.m134762p(f14), null), EnumC62199a.f247572i, null, null, 0, false, null, null, null, null, interfaceC3048aMo12172C, 100687872, 0, 7908);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            C2049t1.m7612a(C1998d1.m7352o(companion, 0.0f, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 0.0f, 11, null), interfaceC3048aMo12172C, 0);
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7538e);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String primaryText = (egLabsTripCollaborationOnboardingScreen == null || (inspirationSection2 = egLabsTripCollaborationOnboardingScreen.getInspirationSection()) == null) ? null : inspirationSection2.getPrimaryText();
            interfaceC3048aMo12172C.mo12271u(-1125007120);
            if (primaryText != null) {
                C18465v0.m46468a(primaryText, new AbstractC52073a.d(C68038n.m213519a(egLabsTripCollaborationOnboardingScreen.getInspirationSection().getPrimaryTextWeight()), null, 0, null, 14, null), C3519q2.m15206a(companion, "onBoardingScreenPrimaryText"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.d.f208128f << 3) | 384, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            String secondaryText = (egLabsTripCollaborationOnboardingScreen == null || (inspirationSection = egLabsTripCollaborationOnboardingScreen.getInspirationSection()) == null) ? null : inspirationSection.getSecondaryText();
            interfaceC3048aMo12172C.mo12271u(-1124988236);
            if (secondaryText != null) {
                C18465v0.m46468a(secondaryText, new AbstractC52073a.c(C68038n.m213519a(egLabsTripCollaborationOnboardingScreen.getInspirationSection().getSecondaryTextWeight()), null, 0, null, 14, null), C3519q2.m15206a(companion, "onBoardingScreenSecondaryText"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hj2.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32253r.m95506p(egLabsTripCollaborationOnboardingScreen, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m95506p(EgLabsTripCollaborationOnboardingScreenQuery.EgLabsTripCollaborationOnboardingScreen egLabsTripCollaborationOnboardingScreen, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95505o(egLabsTripCollaborationOnboardingScreen, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m95507q(@NotNull final Function0<Unit> onContinue, final EgLabsTripCollaborationOnboardingScreenQuery.EgLabsTripCollaborationOnboardingScreen egLabsTripCollaborationOnboardingScreen, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String primary;
        EgLabsTripCollaborationOnboardingScreenQuery.GetStartedButton getStartedButton;
        Intrinsics.checkNotNullParameter(onContinue, "onContinue");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(996153855);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onContinue) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(egLabsTripCollaborationOnboardingScreen) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(996153855, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.multiParticipantChat.onboarding.LetsStartButton (OnBoardingScreen.kt:172)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "LetsStartButtonTag");
            if (egLabsTripCollaborationOnboardingScreen == null || (getStartedButton = egLabsTripCollaborationOnboardingScreen.getGetStartedButton()) == null || (primary = getStartedButton.getPrimary()) == null) {
                primary = "Let's start!";
            }
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340254h), null, primary, false, false, false, null, 122, null);
            interfaceC3048aMo12172C.mo12271u(1067877101);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(egLabsTripCollaborationOnboardingScreen) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | ((i15 & 14) == 4);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: hj2.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C32253r.m95508r(egLabsTripCollaborationOnboardingScreen, onContinue, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048aMo12172C, 384, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hj2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32253r.m95509s(onContinue, egLabsTripCollaborationOnboardingScreen, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m95508r(EgLabsTripCollaborationOnboardingScreenQuery.EgLabsTripCollaborationOnboardingScreen egLabsTripCollaborationOnboardingScreen, Function0 function0, InterfaceC74590v interfaceC74590v) {
        EgLabsTripCollaborationOnboardingScreenQuery.GetStartedButton getStartedButton;
        EgLabsTripCollaborationOnboardingScreenQuery.Analytics analytics = (egLabsTripCollaborationOnboardingScreen == null || (getStartedButton = egLabsTripCollaborationOnboardingScreen.getGetStartedButton()) == null) ? null : getStartedButton.getAnalytics();
        if (analytics != null) {
            C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(analytics.getLinkName(), analytics.getReferrerId(), vr0.f205000g));
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m95509s(Function0 function0, EgLabsTripCollaborationOnboardingScreenQuery.EgLabsTripCollaborationOnboardingScreen egLabsTripCollaborationOnboardingScreen, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95507q(function0, egLabsTripCollaborationOnboardingScreen, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m95510t(final EgLabsTripCollaborationOnboardingScreenQuery.EgLabsTripCollaborationOnboardingScreen egLabsTripCollaborationOnboardingScreen, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EgLabsTripCollaborationOnboardingScreenQuery.DisclaimerSection disclaimerSection;
        List<EgLabsTripCollaborationOnboardingScreenQuery.ResourceLink> listM3125b;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1843669602);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egLabsTripCollaborationOnboardingScreen) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1843669602, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.multiParticipantChat.onboarding.LoadTermsAndCondition (OnBoardingScreen.kt:203)");
            }
            SpannableText spannableText = (egLabsTripCollaborationOnboardingScreen == null || (disclaimerSection = egLabsTripCollaborationOnboardingScreen.getDisclaimerSection()) == null || (listM3125b = disclaimerSection.m3125b()) == null) ? null : new SpannableText(egLabsTripCollaborationOnboardingScreen.getDisclaimerSection().getPrimaryText(), listM3125b);
            interfaceC3048aMo12172C.mo12271u(1149643282);
            EGDSInlineLinks eGDSInlineLinksM95489A = spannableText == null ? null : m95489A(spannableText, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12262r();
            AbstractC72106j.a aVar = eGDSInlineLinksM95489A != null ? new AbstractC72106j.a(eGDSInlineLinksM95489A, 0, EnumC72105i.f289075f, false, (CharSequence) null, 26, (DefaultConstructorMarker) null) : null;
            if (aVar != null) {
                C18409b0.m45711a(aVar, C3519q2.m15206a(Modifier.INSTANCE, "disclaimerSectionText"), null, false, interfaceC3048aMo12172C, AbstractC72106j.a.f289092m | 48, 12);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hj2.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32253r.m95511u(egLabsTripCollaborationOnboardingScreen, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m95511u(EgLabsTripCollaborationOnboardingScreenQuery.EgLabsTripCollaborationOnboardingScreen egLabsTripCollaborationOnboardingScreen, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95510t(egLabsTripCollaborationOnboardingScreen, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m95512v(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<EgLabsTripCollaborationOnboardingScreenQuery.Data>> state, @NotNull final Function0<Unit> onClose, @NotNull final Function0<Unit> onContinue, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(onContinue, "onContinue");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(235950714);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClose) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onContinue) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(235950714, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.multiParticipantChat.onboarding.OnBoardingScreen (OnBoardingScreen.kt:84)");
            }
            AbstractC76863d<EgLabsTripCollaborationOnboardingScreenQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(1449514141);
                C32241f.m95487b(null, interfaceC3048aMo12172C, 0, 1);
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(1449609652);
                AbstractC76863d.Success success = (AbstractC76863d.Success) value;
                EgLabsTripCollaborationOnboardingScreenQuery.EgLabsTripCollaborationOnboardingScreen egLabsTripCollaborationOnboardingScreen = ((EgLabsTripCollaborationOnboardingScreenQuery.Data) success.mo240752a()).getEgLabsTripCollaborationOnboardingScreen();
                ScrollState scrollStateM6664c = ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1);
                Modifier.Companion companion = Modifier.INSTANCE;
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                C2024l c2024l = C2024l.f10204a;
                Modifier modifierM15206a = C3519q2.m15206a(ScrollKt.m6667f(C2043r1.m7571f(companion, 0.0f, 1, null), scrollStateM6664c, false, null, false, 14, null), "OnBoardingScreenColumn");
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
                Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C2044s c2044s = C2044s.f10280a;
                C90410d.m95483c(onClose, ((EgLabsTripCollaborationOnboardingScreenQuery.Data) success.mo240752a()).getEgLabsTripCollaborationOnboardingScreen(), interfaceC3048aMo12172C, (i15 >> 3) & 14);
                m95501k(onContinue, egLabsTripCollaborationOnboardingScreen, interfaceC3048aMo12172C, (i15 >> 6) & 14);
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1450328449);
                interfaceC3048aMo12172C.mo12271u(462430450);
                boolean z14 = (i15 & 112) == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: hj2.g
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C32253r.m95513w(onClose);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C71231j.m222856f("info", null, (Function0) objMo12199O, interfaceC3048aMo12172C, 6, 2);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hj2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32253r.m95514x(state, onClose, onContinue, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m95513w(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m95514x(InterfaceC53426d3 interfaceC53426d3, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95512v(interfaceC53426d3, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m95515y(final EgLabsTripCollaborationOnboardingScreenQuery.EgLabsTripCollaborationOnboardingScreen egLabsTripCollaborationOnboardingScreen, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        EgLabsTripCollaborationOnboardingScreenQuery.TravelingWithGroupSection travelingWithGroupSection;
        EgLabsTripCollaborationOnboardingScreenQuery.TravelingWithGroupSection travelingWithGroupSection2;
        EgLabsTripCollaborationOnboardingScreenQuery.TravelingWithGroupSection travelingWithGroupSection3;
        EgLabsTripCollaborationOnboardingScreenQuery.Icon1 icon;
        Icon icon2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1593628557);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egLabsTripCollaborationOnboardingScreen) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1593628557, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.multiParticipantChat.onboarding.TravelingWithGroupSection (OnBoardingScreen.kt:271)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "travelingWithGroupSectionRow");
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048aMo12172C, 0);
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
            String secondaryText = null;
            String token = (egLabsTripCollaborationOnboardingScreen == null || (travelingWithGroupSection3 = egLabsTripCollaborationOnboardingScreen.getTravelingWithGroupSection()) == null || (icon = travelingWithGroupSection3.getIcon()) == null || (icon2 = icon.getIcon()) == null) ? null : icon2.getToken();
            interfaceC3048aMo12172C.mo12271u(1939009369);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18470y.m46501b(C71326e.m223049c(numM195972m != null ? numM195972m.intValue() : C18515R.drawable.icon__people, interfaceC3048aMo12172C, 0), EnumC59867a.f237977h, null, null, null, interfaceC3048a2, 48, 28);
            C2049t1.m7612a(C1998d1.m7352o(companion, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048a2, C18518c.f60318b), 0.0f, 11, null), interfaceC3048a2, 0);
            Modifier modifierM15206a2 = C3519q2.m15206a(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), "TravelingWithGroupSectionColumn");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a2, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM15206a2);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String primaryText = (egLabsTripCollaborationOnboardingScreen == null || (travelingWithGroupSection2 = egLabsTripCollaborationOnboardingScreen.getTravelingWithGroupSection()) == null) ? null : travelingWithGroupSection2.getPrimaryText();
            interfaceC3048a2.mo12271u(-1573667629);
            if (primaryText != null) {
                C18465v0.m46468a(primaryText, new AbstractC52073a.d(C68038n.m213519a(egLabsTripCollaborationOnboardingScreen.getTravelingWithGroupSection().getPrimaryTextWeight()), null, 0, null, 14, null), C3519q2.m15206a(companion, "travelingWithGroupSectionPrimaryText"), 0, 0, null, interfaceC3048a2, (AbstractC52073a.d.f208128f << 3) | 384, 56);
                interfaceC3048a2 = interfaceC3048a2;
            }
            interfaceC3048a2.mo12262r();
            if (egLabsTripCollaborationOnboardingScreen != null && (travelingWithGroupSection = egLabsTripCollaborationOnboardingScreen.getTravelingWithGroupSection()) != null) {
                secondaryText = travelingWithGroupSection.getSecondaryText();
            }
            String str = secondaryText;
            interfaceC3048a2.mo12271u(-1573649613);
            if (str != null) {
                InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                C18465v0.m46468a(str, new AbstractC52073a.c(C68038n.m213519a(egLabsTripCollaborationOnboardingScreen.getTravelingWithGroupSection().getSecondaryTextWeight()), null, 0, null, 14, null), C3519q2.m15206a(companion, "travelingWithGroupSectionSecondaryText"), 0, 0, null, interfaceC3048a3, (AbstractC52073a.c.f208127f << 3) | 384, 56);
                interfaceC3048a2 = interfaceC3048a3;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hj2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32253r.m95516z(egLabsTripCollaborationOnboardingScreen, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m95516z(EgLabsTripCollaborationOnboardingScreenQuery.EgLabsTripCollaborationOnboardingScreen egLabsTripCollaborationOnboardingScreen, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95515y(egLabsTripCollaborationOnboardingScreen, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
