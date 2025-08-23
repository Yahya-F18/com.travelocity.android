package lw1;

import android.content.res.Resources;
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
import com.expediagroup.egds.tokens.C18518c;
import hw1.AbstractC33191e;
import hw1.C33192f;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C88642a1;
import kotlin.C88699t1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.fv4;
import org.jetbrains.annotations.NotNull;
import tm.UniversalProfileAddressField;
import tm.UniversalProfileCountryStateFieldFragment;
import tm.UniversalProfileDependsOnFieldIdentificationCriteriaFragment;

/* compiled from: AddressFormSection.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0001\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0018B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, m122960d2 = {"Llw1/e;", "Llw1/q;", "Llw1/f;", "Ltm/j1;", "section", "Lhw1/f;", "fieldFactory", "<init>", "(Ltm/j1;Lhw1/f;)V", Defaults.ABLY_VERSION_PARAM, "()Llw1/f;", "", "enabled", "", "b", "(ZLandroidx/compose/runtime/a;I)V", "", "u", "()Ljava/lang/String;", "h", "Ltm/j1;", "i", "Lhw1/f;", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lw1.e */
/* loaded from: classes18.dex */
public final class C45493e extends AbstractC45507q<AddressSectionValue> {

    /* renamed from: k */
    public static final int f182788k = 8;

    /* renamed from: l */
    @NotNull
    public static String f182789l = "";

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final UniversalProfileAddressField section;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C33192f fieldFactory;

    public C45493e(@NotNull UniversalProfileAddressField section, @NotNull C33192f fieldFactory) {
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(fieldFactory, "fieldFactory");
        List listM123533t = C41063f.m123533t(C33192f.m98334b(fieldFactory, "country", section.getCountry().getUniversalProfileBasicSelect(), 0, false, false, null, 60, null), C33192f.m98334b(fieldFactory, "addressLine1", section.getAddressLine1().getUniversalProfileTextInputField(), 0, false, false, null, 60, null), C33192f.m98334b(fieldFactory, "addressLine2", section.getAddressLine2().getUniversalProfileTextInputField(), 0, false, false, null, 60, null), C33192f.m98334b(fieldFactory, "city", section.getCity().getUniversalProfileTextInputField(), 0, false, false, null, 60, null));
        List<UniversalProfileCountryStateFieldFragment.Field> listM231936c = section.getState().getUniversalProfileCountryStateFieldFragment().m231936c();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM231936c, 10));
        Iterator<T> it = listM231936c.iterator();
        while (true) {
            AbstractC33191e abstractC33191eM98334b = null;
            if (!it.hasNext()) {
                listM123533t.addAll(arrayList);
                listM123533t.add(C33192f.m98334b(fieldFactory, "zipCode", section.getZipCode().getUniversalProfileTextInputField(), 0, false, false, null, 60, null));
                super(CollectionsKt.m123355s0(listM123533t), null, 2, null);
                this.section = section;
                this.fieldFactory = fieldFactory;
                return;
            }
            UniversalProfileCountryStateFieldFragment.Field field = (UniversalProfileCountryStateFieldFragment.Field) it.next();
            if (field.getOnUniversalProfileBasicSelect() != null) {
                abstractC33191eM98334b = C33192f.m98334b(fieldFactory, "stateField" + field.getOnUniversalProfileBasicSelect().getUniversalProfileBasicSelect().getUniversalProfileIdentifier(), field.getOnUniversalProfileBasicSelect().getUniversalProfileBasicSelect(), 0, false, false, section.getState().getUniversalProfileCountryStateFieldFragment().getValue(), 28, null);
            } else if (field.getOnUniversalProfileTextInputField() != null) {
                abstractC33191eM98334b = C33192f.m98334b(fieldFactory, "stateField" + field.getOnUniversalProfileTextInputField().getUniversalProfileTextInputField().getUniversalProfileIdentifier(), field.getOnUniversalProfileTextInputField().getUniversalProfileTextInputField(), 0, false, false, null, 60, null);
            }
            arrayList.add(abstractC33191eM98334b);
        }
    }

    @Override // lw1.AbstractC45507q
    /* renamed from: b */
    public void mo143318b(boolean z14, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(-927432873);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-927432873, i14, -1, "com.eg.shareduicomponents.customerprofile.forms.sections.AddressFormSection.Content (AddressFormSection.kt:87)");
        }
        Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "UniversalProfileAddressSection");
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
        InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
        C2044s c2044s = C2044s.f10280a;
        C88642a1.m278523b(this.section.getHeading().getUniversalProfileContentHeading(), interfaceC3048a, 0);
        String strM143347u = m143347u();
        interfaceC3048a.mo12271u(1888179066);
        for (AbstractC33191e abstractC33191e : m143380e()) {
            if (StringsKt.m130301U(abstractC33191e.getIdentifier(), "stateField", false, 2, null)) {
                if (Intrinsics.m123810e(abstractC33191e.getIdentifier(), "stateField" + strM143347u)) {
                    interfaceC3048a.mo12271u(-1595678244);
                    abstractC33191e.mo98311c(z14, C3519q2.m15206a(Modifier.INSTANCE, abstractC33191e.getIdentifier()), interfaceC3048a, i14 & 14);
                    f182789l = abstractC33191e.getIdentifier();
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(-1595446643);
                    interfaceC3048a.mo12262r();
                }
            } else {
                interfaceC3048a.mo12271u(1888181988);
                abstractC33191e.mo98311c(z14, C3519q2.m15206a(Modifier.INSTANCE, abstractC33191e.getIdentifier()), interfaceC3048a, i14 & 14);
                interfaceC3048a.mo12262r();
            }
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    /* renamed from: u */
    public final String m143347u() {
        UniversalProfileCountryStateFieldFragment universalProfileCountryStateFieldFragment = this.section.getState().getUniversalProfileCountryStateFieldFragment();
        AbstractC33191e abstractC33191e = m143379d().get("country");
        String strM98321h = abstractC33191e != null ? abstractC33191e.m98321h() : null;
        List<UniversalProfileCountryStateFieldFragment.FieldIdentificationCriterium> listM231935b = universalProfileCountryStateFieldFragment.m231935b();
        if (listM231935b != null && !listM231935b.isEmpty()) {
            Iterator<UniversalProfileCountryStateFieldFragment.FieldIdentificationCriterium> it = universalProfileCountryStateFieldFragment.m231935b().iterator();
            while (it.hasNext()) {
                UniversalProfileDependsOnFieldIdentificationCriteriaFragment universalProfileDependsOnFieldIdentificationCriteriaFragment = it.next().getUniversalProfileDependsOnFieldIdentificationCriteriaFragment();
                fv4 operator = universalProfileDependsOnFieldIdentificationCriteriaFragment != null ? universalProfileDependsOnFieldIdentificationCriteriaFragment.getOperator() : null;
                List<String> listM231951b = universalProfileDependsOnFieldIdentificationCriteriaFragment != null ? universalProfileDependsOnFieldIdentificationCriteriaFragment.m231951b() : null;
                if (operator == fv4.f191314h) {
                    if (listM231951b != null && CollectionsKt.m123339k0(listM231951b, strM98321h)) {
                        return universalProfileDependsOnFieldIdentificationCriteriaFragment.getFieldIdentifier();
                    }
                } else if (operator == fv4.f191313g && listM231951b != null && !CollectionsKt.m123339k0(listM231951b, strM98321h)) {
                    return universalProfileDependsOnFieldIdentificationCriteriaFragment.getFieldIdentifier();
                }
            }
        }
        return universalProfileCountryStateFieldFragment.getDefaultFieldIdentifier();
    }

    @Override // lw1.AbstractC45507q
    @NotNull
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public AddressSectionValue mo143319i() {
        AbstractC33191e abstractC33191e = m143379d().get("country");
        String strM278657a = C88699t1.m278657a(abstractC33191e != null ? abstractC33191e.m98321h() : null);
        AbstractC33191e abstractC33191e2 = m143379d().get("addressLine1");
        String strM278657a2 = C88699t1.m278657a(abstractC33191e2 != null ? abstractC33191e2.m98321h() : null);
        AbstractC33191e abstractC33191e3 = m143379d().get("addressLine2");
        String strM278657a3 = C88699t1.m278657a(abstractC33191e3 != null ? abstractC33191e3.m98321h() : null);
        AbstractC33191e abstractC33191e4 = m143379d().get("city");
        String strM278657a4 = C88699t1.m278657a(abstractC33191e4 != null ? abstractC33191e4.m98321h() : null);
        AbstractC33191e abstractC33191e5 = m143379d().get(f182789l);
        String strM278657a5 = C88699t1.m278657a(abstractC33191e5 != null ? abstractC33191e5.m98321h() : null);
        AbstractC33191e abstractC33191e6 = m143379d().get("zipCode");
        return new AddressSectionValue(strM278657a, strM278657a2, strM278657a3, strM278657a4, strM278657a5, C88699t1.m278657a(abstractC33191e6 != null ? abstractC33191e6.m98321h() : null));
    }
}
