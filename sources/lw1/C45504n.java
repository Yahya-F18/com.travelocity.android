package lw1;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import hw1.AbstractC33191e;
import hw1.C33192f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C88642a1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import org.jetbrains.annotations.NotNull;
import tm.UniversalProfileEmergencyContactField;

/* compiled from: EmergencyContactFormSection.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\r\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018¨\u0006\u001e"}, m122960d2 = {"Llw1/n;", "Llw1/q;", "Llw1/o;", "Ltm/h7;", "section", "Lhw1/f;", "fieldFactory", "<init>", "(Ltm/h7;Lhw1/f;)V", "u", "()Llw1/o;", "", "enabled", "", "b", "(ZLandroidx/compose/runtime/a;I)V", "", "", "errorFieldMap", "l", "(Ljava/util/Map;)V", "h", "Ltm/h7;", "i", "Ljava/lang/String;", "contactName", "j", "countryCodeField", "k", "phoneNumberField", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lw1.n */
/* loaded from: classes18.dex */
public final class C45504n extends AbstractC45507q<EmergencyContactSectionValue> {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final UniversalProfileEmergencyContactField section;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String contactName;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String countryCodeField;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final String phoneNumberField;

    public C45504n(@NotNull UniversalProfileEmergencyContactField section, @NotNull C33192f fieldFactory) {
        List arrayList;
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(fieldFactory, "fieldFactory");
        String universalProfileIdentifier = section.getContactName().getUniversalProfileTextInputField().getUniversalProfileIdentifier();
        AbstractC33191e abstractC33191eM98334b = C33192f.m98334b(fieldFactory, universalProfileIdentifier == null ? "" : universalProfileIdentifier, section.getContactName().getUniversalProfileTextInputField(), 0, false, false, null, 60, null);
        String universalProfileIdentifier2 = section.getPhone().getUniversalProfilePhoneField().getCountryCode().getUniversalProfileBasicSelect().getUniversalProfileIdentifier();
        AbstractC33191e abstractC33191eM98334b2 = C33192f.m98334b(fieldFactory, universalProfileIdentifier2 == null ? "" : universalProfileIdentifier2, section.getPhone().getUniversalProfilePhoneField().getCountryCode().getUniversalProfileBasicSelect(), 0, false, false, null, 60, null);
        String universalProfileIdentifier3 = section.getPhone().getUniversalProfilePhoneField().getNumber().getUniversalProfileNumberInputField().getUniversalProfileIdentifier();
        List listM123532s = C41063f.m123532s(abstractC33191eM98334b, abstractC33191eM98334b2, C33192f.m98334b(fieldFactory, universalProfileIdentifier3 == null ? "" : universalProfileIdentifier3, section.getPhone().getUniversalProfilePhoneField().getNumber().getUniversalProfileNumberInputField(), 0, false, false, null, 60, null));
        List<UniversalProfileEmergencyContactField.Validation> listM231279e = section.m231279e();
        if (listM231279e != null) {
            List<UniversalProfileEmergencyContactField.Validation> list = listM231279e;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((UniversalProfileEmergencyContactField.Validation) it.next()).getUniversalProfileValidationRule());
            }
        } else {
            arrayList = null;
        }
        super(listM123532s, arrayList == null ? C41063f.m123527n() : arrayList);
        this.section = section;
        String universalProfileIdentifier4 = section.getUniversalProfileIdentifier();
        m143388p(universalProfileIdentifier4 == null ? "" : universalProfileIdentifier4);
        String universalProfileIdentifier5 = section.getContactName().getUniversalProfileTextInputField().getUniversalProfileIdentifier();
        this.contactName = universalProfileIdentifier5 == null ? "" : universalProfileIdentifier5;
        String universalProfileIdentifier6 = section.getPhone().getUniversalProfilePhoneField().getCountryCode().getUniversalProfileBasicSelect().getUniversalProfileIdentifier();
        this.countryCodeField = universalProfileIdentifier6 == null ? "" : universalProfileIdentifier6;
        String universalProfileIdentifier7 = section.getPhone().getUniversalProfilePhoneField().getNumber().getUniversalProfileNumberInputField().getUniversalProfileIdentifier();
        this.phoneNumberField = universalProfileIdentifier7 != null ? universalProfileIdentifier7 : "";
    }

    @Override // lw1.AbstractC45507q
    /* renamed from: b */
    public void mo143318b(boolean z14, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(-2077485289);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2077485289, i14, -1, "com.eg.shareduicomponents.customerprofile.forms.sections.EmergencyContactFormSection.Content (EmergencyContactFormSection.kt:68)");
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "UniversalProfileEmergencyContactSection");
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
        AbstractC33191e abstractC33191e = m143380e().get(0);
        Modifier modifierM15206a2 = C3519q2.m15206a(companion, m143380e().get(0).getIdentifier());
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        int i16 = i14 & 14;
        abstractC33191e.mo98311c(z14, C1998d1.m7352o(modifierM15206a2, 0.0f, c18518c.m48128C5(interfaceC3048a, i15), 0.0f, 0.0f, 13, null), interfaceC3048a, i16);
        InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7434o(c18518c.m48517z5(interfaceC3048a, i15)), companion2.m12808k(), interfaceC3048a, 0);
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
        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
        if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
            interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
            interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
        }
        C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
        InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7434o(c18518c.m48120B5(interfaceC3048a, i15)), companion2.m12809l(), interfaceC3048a, 0);
        int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
        InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
        Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, companion);
        Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
        if (interfaceC3048a.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048a.mo12250n();
        if (interfaceC3048a.getInserting()) {
            interfaceC3048a.mo12213V(function0M14357a3);
        } else {
            interfaceC3048a.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a);
        C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b, companion3.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
        if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
            interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
            interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
        }
        C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
        C2038p1 c2038p1 = C2038p1.f10238a;
        interfaceC3048a.mo12271u(-491577466);
        int size = m143380e().size();
        for (int i17 = 1; i17 < size; i17++) {
            m143380e().get(i17).mo98311c(z14, C1998d1.m7352o(InterfaceC2035o1.m7538e(c2038p1, C3519q2.m15206a(Modifier.INSTANCE, m143380e().get(i17).getIdentifier()), 1.0f, false, 2, null), 0.0f, C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null), interfaceC3048a, i16);
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12244l();
        interfaceC3048a.mo12271u(-1859144124);
        if (m143381f().length() > 0) {
            C18465v0.m46468a(m143381f(), new AbstractC52073a.c(null, EnumC52075c.f208137h, 0, null, 13, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 60);
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12244l();
        interfaceC3048a.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // lw1.AbstractC45507q
    /* renamed from: l */
    public void mo143372l(@NotNull Map<String, String> errorFieldMap) {
        Intrinsics.checkNotNullParameter(errorFieldMap, "errorFieldMap");
        super.mo143372l(errorFieldMap);
        String universalProfileIdentifier = this.section.getPhone().getUniversalProfilePhoneField().getUniversalProfileIdentifier();
        if (universalProfileIdentifier == null) {
            universalProfileIdentifier = "";
        }
        String str = errorFieldMap.get(universalProfileIdentifier);
        if (str != null) {
            m143387o(str);
            AbstractC33191e abstractC33191e = m143379d().get(this.phoneNumberField);
            if (abstractC33191e != null) {
                abstractC33191e.m98324k();
            }
            AbstractC33191e abstractC33191e2 = m143379d().get(this.countryCodeField);
            if (abstractC33191e2 != null) {
                abstractC33191e2.m98324k();
            }
        }
    }

    @Override // lw1.AbstractC45507q
    @NotNull
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public EmergencyContactSectionValue mo143319i() {
        String strM98321h;
        String strM98321h2;
        String strM98321h3;
        AbstractC33191e abstractC33191e = m143379d().get(this.contactName);
        String str = "";
        if (abstractC33191e == null || (strM98321h = abstractC33191e.m98321h()) == null) {
            strM98321h = "";
        }
        AbstractC33191e abstractC33191e2 = m143379d().get(this.countryCodeField);
        if (abstractC33191e2 == null || (strM98321h2 = abstractC33191e2.m98321h()) == null) {
            strM98321h2 = "";
        }
        AbstractC33191e abstractC33191e3 = m143379d().get(this.phoneNumberField);
        if (abstractC33191e3 != null && (strM98321h3 = abstractC33191e3.m98321h()) != null) {
            str = strM98321h3;
        }
        return new EmergencyContactSectionValue(strM98321h, new PhoneNumberSectionValue(strM98321h2, str, Boolean.FALSE));
    }
}
