package lw1;

import android.content.res.Resources;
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
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import iw1.InterfaceC35679c;
import iw1.InterfaceC35680d;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C88643b;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import rz2.C66903q;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tm.UniversalProfileDefaultAttribute;
import tm.UniversalProfileEmailView;
import tm.UniversalProfileRedirectAction;
import tm.UniversalProfileStandardLink;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: EmailFormSection.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0001\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, m122960d2 = {"Llw1/l;", "Llw1/q;", "Llw1/m;", "Ltm/e7;", "section", "Liw1/d;", "formActionHandler", "<init>", "(Ltm/e7;Liw1/d;)V", "", "enabled", "", "b", "(ZLandroidx/compose/runtime/a;I)V", "w", "()Llw1/m;", "h", "Ltm/e7;", "i", "Liw1/d;", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lw1.l */
/* loaded from: classes18.dex */
public final class C45502l extends AbstractC45507q<C45503m> {

    /* renamed from: k */
    public static final int f182812k = 8;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final UniversalProfileEmailView section;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC35680d formActionHandler;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C45502l(@NotNull UniversalProfileEmailView section, @NotNull InterfaceC35680d formActionHandler) {
        super(C41063f.m123527n(), null, 2, null);
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(formActionHandler, "formActionHandler");
        this.section = section;
        this.formActionHandler = formActionHandler;
    }

    /* renamed from: v */
    public static final Unit m143370v(UniversalProfileStandardLink universalProfileStandardLink, InterfaceC74590v interfaceC74590v, C45502l c45502l) {
        UniversalProfileRedirectAction universalProfileRedirectAction = universalProfileStandardLink.getAction().getUniversalProfileRedirectAction();
        if (universalProfileRedirectAction != null) {
            UniversalProfileRedirectAction.Analytic analytic = (UniversalProfileRedirectAction.Analytic) CollectionsKt.firstOrNull(universalProfileRedirectAction.m231911a());
            C88643b.m278525a(analytic != null ? analytic.getUniversalProfileAnalyticEvent() : null, interfaceC74590v);
            c45502l.formActionHandler.handle(new InterfaceC35679c.RedirectAction(universalProfileRedirectAction.getLink()));
        }
        return Unit.f159932a;
    }

    @Override // lw1.AbstractC45507q
    /* renamed from: b */
    public void mo143318b(boolean z14, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        final InterfaceC74590v interfaceC74590v;
        int i15;
        InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
        interfaceC3048a2.mo12271u(583984663);
        if (C3049b.m12463J()) {
            C3049b.m12472S(583984663, i14, -1, "com.eg.shareduicomponents.customerprofile.forms.sections.EmailFormSection.Content (EmailFormSection.kt:37)");
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "UniversalProfileEmailSection");
        C2008g c2008g = C2008g.f10113a;
        C18518c c18518c = C18518c.f60317a;
        int i16 = C18518c.f60318b;
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7434o(c18518c.m48461s5(interfaceC3048a2, i16)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a2, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM15206a);
        InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
        if (interfaceC3048a2.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048a2.mo12250n();
        if (interfaceC3048a2.getInserting()) {
            interfaceC3048a2.mo12213V(function0M14357a);
        } else {
            interfaceC3048a2.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
        C2044s c2044s = C2044s.f10280a;
        InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a2.mo12231e(C66903q.m209722U())).getTracking();
        UniversalProfileDefaultAttribute universalProfileDefaultAttribute = this.section.getEmail().getUniversalProfileDefaultAttribute();
        String attribute = universalProfileDefaultAttribute != null ? universalProfileDefaultAttribute.getAttribute() : null;
        interfaceC3048a2.mo12271u(1374539040);
        if (attribute == null) {
            interfaceC74590v = tracking;
            i15 = i16;
        } else {
            interfaceC3048a2.mo12271u(1374539708);
            if (attribute.length() > 0) {
                interfaceC74590v = tracking;
                i15 = i16;
                C18400a1.m45686b(attribute, AbstractC52077e.i.f208233b, C3519q2.m15206a(companion, "UniversalProfileContentHeadingTitle"), null, false, null, null, 0, interfaceC3048a, (AbstractC52077e.i.f208242k << 3) | 384, 248);
                interfaceC3048a2 = interfaceC3048a;
            } else {
                interfaceC74590v = tracking;
                i15 = i16;
            }
            interfaceC3048a2.mo12262r();
        }
        interfaceC3048a2.mo12262r();
        String value = universalProfileDefaultAttribute != null ? universalProfileDefaultAttribute.getValue() : null;
        interfaceC3048a2.mo12271u(1374550504);
        if (value != null) {
            interfaceC3048a2.mo12271u(1374551172);
            if (value.length() > 0) {
                C18465v0.m46468a(value, new AbstractC52073a.d(null, null, 0, null, 15, null), C1998d1.m7352o(C3519q2.m15206a(companion, "emailValue"), 0.0f, c18518c.m48517z5(interfaceC3048a2, i15), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048a2, AbstractC52073a.d.f208128f << 3, 56);
            }
            interfaceC3048a2.mo12262r();
        }
        interfaceC3048a2.mo12262r();
        interfaceC3048a2.mo12271u(1374561937);
        String hint = this.section.getHint();
        if (hint != null && hint.length() != 0) {
            C18465v0.m46468a(this.section.getHint(), new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(companion, "hint"), 0, 0, null, interfaceC3048a2, (AbstractC52073a.c.f208127f << 3) | 384, 56);
        }
        interfaceC3048a2.mo12262r();
        UniversalProfileDefaultAttribute.UpdateAttribute updateAttribute = universalProfileDefaultAttribute != null ? universalProfileDefaultAttribute.getUpdateAttribute() : null;
        interfaceC3048a2.mo12271u(1374572931);
        if (updateAttribute != null) {
            final UniversalProfileStandardLink universalProfileStandardLink = updateAttribute.getUniversalProfileStandardLink();
            AbstractC72106j.c cVar = new AbstractC72106j.c(universalProfileStandardLink.getText(), EnumC72105i.f289076g, false, !universalProfileStandardLink.getDisabled(), 0.0f, 0, null, 116, null);
            Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(companion, "editEmail"), 0.0f, c18518c.m48112A5(interfaceC3048a2, i15), 0.0f, 0.0f, 13, null);
            interfaceC3048a2.mo12271u(-1768533502);
            boolean zMo12203Q = interfaceC3048a2.mo12203Q(universalProfileStandardLink) | interfaceC3048a2.mo12203Q(interfaceC74590v) | interfaceC3048a2.mo12203Q(this);
            Object objMo12199O = interfaceC3048a2.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: lw1.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C45502l.m143370v(universalProfileStandardLink, interfaceC74590v, this);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O);
            }
            interfaceC3048a2.mo12262r();
            C18409b0.m45711a(cVar, modifierM7352o, (Function0) objMo12199O, false, interfaceC3048a2, AbstractC72106j.c.f289105k, 8);
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // lw1.AbstractC45507q
    @NotNull
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public C45503m mo143319i() {
        return C45503m.f182815a;
    }
}
