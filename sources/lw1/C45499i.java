package lw1;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C2008g;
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
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import hw1.AbstractC33191e;
import hw1.C33192f;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C88642a1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import org.jetbrains.annotations.NotNull;
import p166d2.C21173r;
import tm.UniversalProfileDateOfBirthField;
import tm.UniversalProfileNumberInputField;
import tm.UniversalProfileValidationRule;

/* compiled from: DateOfBirthFormSection.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R1\u0010\u001f\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00140\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001c\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006$"}, m122960d2 = {"Llw1/i;", "Llw1/q;", "Llw1/j;", "Ltm/s5;", "section", "Lhw1/f;", "fieldFactory", "<init>", "(Ltm/s5;Lhw1/f;)V", "Ltm/se;", "rule", "", "t", "(Ltm/se;)V", "z", "()Llw1/j;", "", "enabled", "b", "(ZLandroidx/compose/runtime/a;I)V", "", "A", "(Ltm/se;)Ljava/lang/String;", "h", "Ltm/s5;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "input", "i", "Lkotlin/jvm/functions/Function1;", "inputToString", "x", "()Ljava/lang/String;", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lw1.i */
/* loaded from: classes18.dex */
public final class C45499i extends AbstractC45507q<DobSectionValue> {

    /* renamed from: k */
    public static final int f182802k = 8;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final UniversalProfileDateOfBirthField section;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public Function1<? super DobSectionValue, String> inputToString;

    public C45499i(@NotNull UniversalProfileDateOfBirthField section, @NotNull C33192f fieldFactory) {
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(fieldFactory, "fieldFactory");
        UniversalProfileNumberInputField universalProfileNumberInputField = section.getMonth().getUniversalProfileNumberInputField();
        C21173r.Companion companion = C21173r.INSTANCE;
        List listM123532s = C41063f.m123532s(C33192f.m98334b(fieldFactory, "dobMonth", universalProfileNumberInputField, companion.m62155d(), false, false, null, 48, null), C33192f.m98334b(fieldFactory, "dobDay", section.getDay().getUniversalProfileNumberInputField(), companion.m62155d(), false, false, null, 48, null), C33192f.m98334b(fieldFactory, "dobYear", section.getYear().getUniversalProfileNumberInputField(), companion.m62155d(), false, false, null, 48, null));
        List<UniversalProfileDateOfBirthField.Validation> listM231840d = section.m231840d();
        List<UniversalProfileDateOfBirthField.Validation> listM123527n = listM231840d == null ? C41063f.m123527n() : listM231840d;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM123527n, 10));
        Iterator<T> it = listM123527n.iterator();
        while (it.hasNext()) {
            arrayList.add(((UniversalProfileDateOfBirthField.Validation) it.next()).getUniversalProfileValidationRule());
        }
        super(listM123532s, arrayList);
        this.section = section;
        this.inputToString = new Function1() { // from class: lw1.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C45499i.m143361y((DobSectionValue) obj);
            }
        };
        m143388p("universal-profile-field-dob");
        this.inputToString = new Function1() { // from class: lw1.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C45499i.m143360w((DobSectionValue) obj);
            }
        };
    }

    /* renamed from: w */
    public static final String m143360w(DobSectionValue it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String strX0 = StringsKt.m130359x0(String.valueOf(it.getDay()), 2, '0');
        String strX02 = StringsKt.m130359x0(String.valueOf(it.getMonth()), 2, '0');
        if (it.getMonth() == null && it.getDay() == null && it.getYear() == null) {
            return "";
        }
        return strX02 + AgentHeaderCreator.AGENT_DIVIDER + strX0 + AgentHeaderCreator.AGENT_DIVIDER + it.getYear();
    }

    /* renamed from: y */
    public static final String m143361y(DobSectionValue it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "";
    }

    /* renamed from: A */
    public final String m143362A(UniversalProfileValidationRule rule) {
        return this.inputToString.invoke(mo143319i()).length() == 0 ? "" : getValidationEngine().m278643b(rule, m143364x());
    }

    @Override // lw1.AbstractC45507q
    /* renamed from: b */
    public void mo143318b(boolean z14, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        InterfaceC3048a interfaceC3048a2;
        interfaceC3048a.mo12271u(-1315158377);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1315158377, i14, -1, "com.eg.shareduicomponents.customerprofile.forms.sections.DateOfBirthFormSection.Content (DateOfBirthFormSection.kt:100)");
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "UniversalProfileDateOfBirthSection");
        C2008g c2008g = C2008g.f10113a;
        C2008g.m mVarM7427h = c2008g.m7427h();
        InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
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
        C88642a1.m278523b(this.section.getHeading().getUniversalProfileContentHeading(), interfaceC3048a, 0);
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48120B5(interfaceC3048a, i15)), interfaceC3048a, 0);
        InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7434o(c18518c.m48120B5(interfaceC3048a, i15)), companion2.m12809l(), interfaceC3048a, 0);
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
        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
        if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
            interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
            interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
        }
        C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
        C2038p1 c2038p1 = C2038p1.f10238a;
        interfaceC3048a.mo12271u(723444553);
        for (AbstractC33191e abstractC33191e : m143380e()) {
            abstractC33191e.mo98311c(z14, InterfaceC2035o1.m7538e(c2038p1, C3519q2.m15206a(Modifier.INSTANCE, abstractC33191e.getIdentifier()), 1.0f, false, 2, null), interfaceC3048a, i14 & 14);
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12244l();
        interfaceC3048a.mo12271u(-1848765797);
        if (m143381f().length() > 0) {
            interfaceC3048a2 = interfaceC3048a;
            C18465v0.m46468a(m143381f(), new AbstractC52073a.c(null, EnumC52075c.f208137h, 0, null, 13, null), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.c.f208127f << 3, 60);
        } else {
            interfaceC3048a2 = interfaceC3048a;
        }
        interfaceC3048a2.mo12262r();
        interfaceC3048a2.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a2.mo12262r();
    }

    @Override // lw1.AbstractC45507q
    /* renamed from: t */
    public void mo143363t(@NotNull UniversalProfileValidationRule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        m143384k(m143362A(rule));
    }

    /* renamed from: x */
    public final String m143364x() {
        return this.inputToString.invoke(mo143319i());
    }

    @Override // lw1.AbstractC45507q
    @NotNull
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public DobSectionValue mo143319i() {
        AbstractC33191e abstractC33191e;
        String strM98321h;
        String string;
        AbstractC33191e abstractC33191e2;
        String strM98321h2;
        String string2;
        AbstractC33191e abstractC33191e3;
        String strM98321h3;
        String string3;
        String strM98321h4;
        String strM98321h5;
        String strM98321h6;
        try {
            AbstractC33191e abstractC33191e4 = m143379d().get("dobMonth");
            Integer numValueOf = null;
            Integer numValueOf2 = ((abstractC33191e4 != null && (strM98321h6 = abstractC33191e4.m98321h()) != null && strM98321h6.length() == 0) || (abstractC33191e = m143379d().get("dobMonth")) == null || (strM98321h = abstractC33191e.m98321h()) == null || (string = StringsKt.m130352t1(strM98321h).toString()) == null) ? null : Integer.valueOf(Integer.parseInt(string));
            AbstractC33191e abstractC33191e5 = m143379d().get("dobDay");
            Integer numValueOf3 = ((abstractC33191e5 != null && (strM98321h5 = abstractC33191e5.m98321h()) != null && strM98321h5.length() == 0) || (abstractC33191e2 = m143379d().get("dobDay")) == null || (strM98321h2 = abstractC33191e2.m98321h()) == null || (string2 = StringsKt.m130352t1(strM98321h2).toString()) == null) ? null : Integer.valueOf(Integer.parseInt(string2));
            AbstractC33191e abstractC33191e6 = m143379d().get("dobYear");
            if ((abstractC33191e6 == null || (strM98321h4 = abstractC33191e6.m98321h()) == null || strM98321h4.length() != 0) && (abstractC33191e3 = m143379d().get("dobYear")) != null && (strM98321h3 = abstractC33191e3.m98321h()) != null && (string3 = StringsKt.m130352t1(strM98321h3).toString()) != null) {
                numValueOf = Integer.valueOf(Integer.parseInt(string3));
            }
            return new DobSectionValue(numValueOf2, numValueOf3, numValueOf);
        } catch (NumberFormatException unused) {
            return new DobSectionValue(-1, -1, -1);
        }
    }
}
