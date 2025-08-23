package lw1;

import android.content.res.Resources;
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
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import hw1.AbstractC33191e;
import hw1.C33192f;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C88642a1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tm.UniversalProfilePhoneField;

/* compiled from: MobileNumberFormSection.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0001\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m122960d2 = {"Llw1/u;", "Llw1/q;", "Llw1/e0;", "Ltm/bb;", "section", "Lhw1/f;", "fieldFactory", "<init>", "(Ltm/bb;Lhw1/f;)V", "u", "()Llw1/e0;", "", "enabled", "", "b", "(ZLandroidx/compose/runtime/a;I)V", "m", "()V", "n", "h", "Ltm/bb;", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lw1.u */
/* loaded from: classes18.dex */
public final class C45511u extends AbstractC45507q<PhoneNumberSectionValue> {

    /* renamed from: j */
    public static final int f182838j = 8;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final UniversalProfilePhoneField section;

    /* JADX WARN: Illegal instructions before constructor call */
    public C45511u(@NotNull UniversalProfilePhoneField section, @NotNull C33192f fieldFactory) {
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(fieldFactory, "fieldFactory");
        AbstractC33191e abstractC33191eM98334b = C33192f.m98334b(fieldFactory, "countryCodeField", section.getCountryCode().getUniversalProfileBasicSelect(), 0, false, false, null, 44, null);
        AbstractC33191e abstractC33191eM98334b2 = C33192f.m98334b(fieldFactory, "phoneNumberField", section.getNumber().getUniversalProfileNumberInputField(), 0, false, false, null, 36, null);
        UniversalProfilePhoneField.SmsInfo smsInfo = section.getSmsInfo();
        super(C41063f.m123532s(abstractC33191eM98334b, abstractC33191eM98334b2, C33192f.m98334b(fieldFactory, "universal-profile-field-phone", smsInfo != null ? smsInfo.getUniversalProfileBasicCheckBox() : null, 0, false, true, null, 44, null)), null, 2, null);
        this.section = section;
    }

    @Override // lw1.AbstractC45507q
    /* renamed from: b */
    public void mo143318b(boolean z14, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(-2019338609);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2019338609, i14, -1, "com.eg.shareduicomponents.customerprofile.forms.sections.MobileNumberFormSection.Content (MobileNumberFormSection.kt:47)");
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "UniversalProfileMobileNumberSection");
        C2008g c2008g = C2008g.f10113a;
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48120B5(interfaceC3048a, i15));
        InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, companion2.m12808k(), interfaceC3048a, 0);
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
        interfaceC3048a.mo12271u(-516536288);
        for (int i16 = 0; i16 < 2; i16++) {
            m143380e().get(i16).mo98311c(z14, InterfaceC2035o1.m7538e(c2038p1, C3519q2.m15206a(Modifier.INSTANCE, m143380e().get(i16).getIdentifier()), 1.0f, false, 2, null), interfaceC3048a, i14 & 14);
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12244l();
        m143380e().get(2).mo98311c(z14, C3519q2.m15206a(Modifier.INSTANCE, m143380e().get(2).getIdentifier()), interfaceC3048a, i14 & 14);
        interfaceC3048a.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // lw1.AbstractC45507q
    /* renamed from: m */
    public void mo143385m() {
        AbstractC33191e abstractC33191e = m143379d().get("universal-profile-field-phone");
        if (Boolean.parseBoolean(abstractC33191e != null ? abstractC33191e.m98321h() : null)) {
            AbstractC33191e abstractC33191e2 = m143379d().get("universal-profile-field-phone");
            if (abstractC33191e2 != null) {
                abstractC33191e2.m98325m(m143381f());
                return;
            }
            return;
        }
        AbstractC33191e abstractC33191e3 = m143379d().get("phoneNumberField");
        if (abstractC33191e3 == null || !abstractC33191e3.m98319f()) {
            return;
        }
        m143387o("");
    }

    @Override // lw1.AbstractC45507q
    /* renamed from: n */
    public void mo143386n() {
        AbstractC33191e abstractC33191e = m143379d().get("universal-profile-field-phone");
        if (Boolean.parseBoolean(abstractC33191e != null ? abstractC33191e.m98321h() : null)) {
            AbstractC33191e abstractC33191e2 = m143379d().get("phoneNumberField");
            if (abstractC33191e2 != null) {
                abstractC33191e2.m98329q(true);
            }
            AbstractC33191e abstractC33191e3 = m143379d().get("phoneNumberField");
            if (abstractC33191e3 != null) {
                abstractC33191e3.m98328p(true);
            }
            AbstractC33191e abstractC33191e4 = m143379d().get("phoneNumberField");
            if (abstractC33191e4 != null) {
                abstractC33191e4.m98330r(false);
                return;
            }
            return;
        }
        AbstractC33191e abstractC33191e5 = m143379d().get("phoneNumberField");
        if (abstractC33191e5 != null) {
            abstractC33191e5.m98328p(false);
        }
        AbstractC33191e abstractC33191e6 = m143379d().get("phoneNumberField");
        String strM98321h = abstractC33191e6 != null ? abstractC33191e6.m98321h() : null;
        if (strM98321h == null || strM98321h.length() == 0) {
            AbstractC33191e abstractC33191e7 = m143379d().get("phoneNumberField");
            if (abstractC33191e7 != null) {
                abstractC33191e7.m98329q(false);
                return;
            }
            return;
        }
        AbstractC33191e abstractC33191e8 = m143379d().get("phoneNumberField");
        if (abstractC33191e8 != null) {
            abstractC33191e8.m98329q(true);
        }
        AbstractC33191e abstractC33191e9 = m143379d().get("phoneNumberField");
        if (abstractC33191e9 != null) {
            abstractC33191e9.m98330r(true);
        }
    }

    @Override // lw1.AbstractC45507q
    @NotNull
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public PhoneNumberSectionValue mo143319i() {
        String strM98321h;
        String strM98321h2;
        AbstractC33191e abstractC33191e = m143379d().get("countryCodeField");
        String str = "";
        if (abstractC33191e == null || (strM98321h = abstractC33191e.m98321h()) == null) {
            strM98321h = "";
        }
        AbstractC33191e abstractC33191e2 = m143379d().get("phoneNumberField");
        if (abstractC33191e2 != null && (strM98321h2 = abstractC33191e2.m98321h()) != null) {
            str = strM98321h2;
        }
        AbstractC33191e abstractC33191e3 = m143379d().get("universal-profile-field-phone");
        return new PhoneNumberSectionValue(strM98321h, str, Boolean.valueOf(Boolean.parseBoolean(abstractC33191e3 != null ? abstractC33191e3.m98321h() : null)));
    }
}
