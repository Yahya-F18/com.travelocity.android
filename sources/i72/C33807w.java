package i72;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsBasicOption;
import ge.EgdsBasicSelect;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C75354a;
import kotlin.C75356c;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import l72.InterfaceC43220i;
import lt.ContactUsForm;
import lt.ContactUsFormError;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p358jt.ContactUsFormQuery;
import re.EgdsButtonFragment;
import re.EgdsRegexInputValidation;
import re.EgdsTextInputField;
import sb3.Option;
import uz2.AbstractC76863d;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: ContactUsForm.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a3\u0010\t\u001a\u00020\b2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a5\u0010\u0010\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\rH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0017\u0010\u0015\u001aY\u0010!\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0005\u001a\u00020\u000426\u0010 \u001a2\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\b0\u001aH\u0003¢\u0006\u0004\b!\u0010\"\u001a?\u0010'\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010%\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\b0\rH\u0003¢\u0006\u0004\b'\u0010(\u001a/\u0010-\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010\u00122\u0006\u0010*\u001a\u00020\u001e2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\b0+H\u0003¢\u0006\u0004\b-\u0010.\u001a/\u00104\u001a\u00020\u001e2\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u001e2\u0006\u00103\u001a\u00020\u001eH\u0002¢\u0006\u0004\b4\u00105¨\u00069²\u0006\u0010\u00101\u001a\u0004\u0018\u00010\u000e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00101\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00102\u001a\u00020\u001e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00103\u001a\u00020\u001e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00106\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002²\u0006\u0010\u00108\u001a\u0004\u0018\u0001078\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Ljt/e$d;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Ll72/i;", "actionHandler", "", "q", "(Ln0/d3;Landroidx/compose/ui/Modifier;Ll72/i;Landroidx/compose/runtime/a;I)V", "Ljt/e$c;", "contactUsFormQueryData", "Lkotlin/Function1;", "Li72/f;", "onSubmit", "D", "(Ljt/e$c;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "heading", "Q", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "subheading", "S", "Lre/tu;", "textInputField", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "textInput", "", "validationPassed", "onValueChange", "U", "(Lre/tu;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Lge/v0;", "selection", "required", "onSelect", Defaults.ABLY_VERSION_PARAM, "(Lge/v0;Ljava/lang/Boolean;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "buttonLabel", "isEnabled", "Lkotlin/Function0;", "onClick", "A", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Llt/v0$b;", "customerFormContent", "formData", "phoneValidation", "itineraryValidation", "Z", "(Llt/v0$b;Li72/f;ZZ)Z", "error", "Lsb3/t;", "selectedOption", "help-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i72.w */
/* loaded from: classes19.dex */
public final class C33807w {
    /* renamed from: A */
    public static final void m100506A(final String str, boolean z14, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final boolean z15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1221817247);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z15 = z14;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1221817247, i16, -1, "com.eg.shareduicomponents.helpcenter.contactus.ContactUsButton (ContactUsForm.kt:247)");
            }
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340253g), null, str, false, z14, false, null, 106, null);
            z15 = z14;
            interfaceC3048aMo12172C.mo12271u(1370976245);
            boolean z16 = (i16 & 896) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: i72.v
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C33807w.m100507B(function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, C3519q2.m15206a(Modifier.INSTANCE, "See contact options button"), null, interfaceC3048a2, 384, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i72.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33807w.m100508C(str, z15, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m100507B(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m100508C(String str, boolean z14, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m100506A(str, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m100509D(final ContactUsFormQuery.ContactUsSheetView contactUsSheetView, @NotNull final Modifier modifier, @NotNull final Function1<? super ContactUsFormData, Unit> onSubmit, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ContactUsForm.SeeContactUsOptions seeContactUsOptions;
        EgdsButtonFragment egdsButtonFragment;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onSubmit, "onSubmit");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-174907466);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(contactUsSheetView) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onSubmit) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-174907466, i16, -1, "com.eg.shareduicomponents.helpcenter.contactus.ContactUsForm (ContactUsForm.kt:88)");
            }
            interfaceC3048aMo12172C.mo12271u(669106890);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(new ContactUsFormData(null, null, null, null, 15, null), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(669109308);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(669111420);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            final InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            ContactUsForm contactUsForm = contactUsSheetView != null ? contactUsSheetView.getContactUsForm() : null;
            String heading = contactUsForm != null ? contactUsForm.getHeading() : null;
            String subheading = contactUsForm != null ? contactUsForm.getSubheading() : null;
            String primary = (contactUsForm == null || (seeContactUsOptions = contactUsForm.getSeeContactUsOptions()) == null || (egdsButtonFragment = seeContactUsOptions.getEgdsButtonFragment()) == null) ? null : egdsButtonFragment.getPrimary();
            interfaceC3048aMo12172C.mo12271u(669122363);
            ContactUsForm.CustomerFormContent customerFormContent = contactUsForm != null ? contactUsForm.getCustomerFormContent() : null;
            ContactUsForm.PhoneNumber phoneNumber = customerFormContent != null ? customerFormContent.getPhoneNumber() : null;
            ContactUsForm.ItineraryNumber itineraryNumber = customerFormContent != null ? customerFormContent.getItineraryNumber() : null;
            ContactUsForm.CategorySelect categorySelect = customerFormContent != null ? customerFormContent.getCategorySelect() : null;
            ContactUsForm.IntentSelect intentSelect = customerFormContent != null ? customerFormContent.getIntentSelect() : null;
            C2008g c2008g = C2008g.f10113a;
            ContactUsForm.PhoneNumber phoneNumber2 = phoneNumber;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            String str = primary;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-1850798921);
            if (heading != null) {
                m100522Q(heading, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2008g.f fVarM7434o = c2008g.m7434o(C18518c.f60317a.m48215N4(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier.Companion companion4 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(fVarM7434o, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion4);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            interfaceC3048aMo12172C.mo12271u(-976502038);
            if (subheading != null) {
                m100524S(subheading, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            EgdsTextInputField egdsTextInputField = phoneNumber2 != null ? phoneNumber2.getEgdsTextInputField() : null;
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "Contact Us Form Mobile Phone");
            interfaceC3048aMo12172C.mo12271u(-976490083);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function2() { // from class: i72.o
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C33807w.m100515J(interfaceC53449i1, interfaceC53449i12, (String) obj, ((Boolean) obj2).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            m100526U(egdsTextInputField, modifierM15206a, (Function2) objMo12199O4, interfaceC3048aMo12172C, 384);
            EgdsTextInputField egdsTextInputField2 = itineraryNumber != null ? itineraryNumber.getEgdsTextInputField() : null;
            Modifier modifierM15206a2 = C3519q2.m15206a(modifier, "Contact Us Form Itinerary");
            interfaceC3048aMo12172C.mo12271u(-976474587);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function2() { // from class: i72.p
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C33807w.m100516K(interfaceC53449i1, interfaceC53449i13, (String) obj, ((Boolean) obj2).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            m100526U(egdsTextInputField2, modifierM15206a2, (Function2) objMo12199O5, interfaceC3048aMo12172C, 384);
            EgdsBasicSelect egdsBasicSelect = categorySelect != null ? categorySelect.getEgdsBasicSelect() : null;
            Boolean required = categorySelect != null ? categorySelect.getRequired() : null;
            Modifier modifierM15206a3 = C3519q2.m15206a(modifier, "Contact Us Form Booking Type");
            interfaceC3048aMo12172C.mo12271u(-976457503);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new Function1() { // from class: i72.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C33807w.m100517L(interfaceC53449i1, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            interfaceC3048aMo12172C.mo12262r();
            m100553v(egdsBasicSelect, required, modifierM15206a3, (Function1) objMo12199O6, interfaceC3048aMo12172C, 3072);
            EgdsBasicSelect egdsBasicSelect2 = intentSelect != null ? intentSelect.getEgdsBasicSelect() : null;
            Boolean required2 = intentSelect != null ? intentSelect.getRequired() : null;
            Modifier modifierM15206a4 = C3519q2.m15206a(modifier, "Contact Us Form Intent Select");
            interfaceC3048aMo12172C.mo12271u(-976445601);
            Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O7 == companion.m12453a()) {
                objMo12199O7 = new Function1() { // from class: i72.r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C33807w.m100518M(interfaceC53449i1, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O7);
            }
            interfaceC3048aMo12172C.mo12262r();
            m100553v(egdsBasicSelect2, required2, modifierM15206a4, (Function1) objMo12199O7, interfaceC3048aMo12172C, 3072);
            Boolean boolValueOf = customerFormContent != null ? Boolean.valueOf(m100531Z(customerFormContent, m100521P(interfaceC53449i1), m100511F(interfaceC53449i12), m100513H(interfaceC53449i13))) : null;
            interfaceC3048aMo12172C.mo12271u(-976438740);
            if (boolValueOf != null) {
                boolean zBooleanValue = boolValueOf.booleanValue();
                interfaceC3048aMo12172C.mo12271u(1270817579);
                boolean z14 = (i16 & 896) == 256;
                Object objMo12199O8 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O8 == companion.m12453a()) {
                    objMo12199O8 = new Function0() { // from class: i72.s
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C33807w.m100519N(onSubmit, interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O8);
                }
                interfaceC3048aMo12172C.mo12262r();
                m100506A(str, zBooleanValue, (Function0) objMo12199O8, interfaceC3048aMo12172C, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            Unit unit2 = Unit.f159932a;
            interfaceC3048aMo12172C.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i72.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33807w.m100520O(contactUsSheetView, modifier, onSubmit, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final void m100510E(InterfaceC53449i1<ContactUsFormData> interfaceC53449i1, ContactUsFormData contactUsFormData) {
        interfaceC53449i1.setValue(contactUsFormData);
    }

    /* renamed from: F */
    public static final boolean m100511F(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: G */
    public static final void m100512G(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: H */
    public static final boolean m100513H(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: I */
    public static final void m100514I(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: J */
    public static final Unit m100515J(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, String textInput, boolean z14) {
        Intrinsics.checkNotNullParameter(textInput, "textInput");
        m100510E(interfaceC53449i1, ContactUsFormData.m100445b(m100521P(interfaceC53449i1), textInput, null, null, null, 14, null));
        m100512G(interfaceC53449i12, z14);
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m100516K(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, String textInput, boolean z14) {
        Intrinsics.checkNotNullParameter(textInput, "textInput");
        m100510E(interfaceC53449i1, ContactUsFormData.m100445b(m100521P(interfaceC53449i1), null, textInput, null, null, 13, null));
        m100514I(interfaceC53449i12, z14);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m100517L(InterfaceC53449i1 interfaceC53449i1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m100510E(interfaceC53449i1, ContactUsFormData.m100445b(m100521P(interfaceC53449i1), null, null, it, null, 11, null));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m100518M(InterfaceC53449i1 interfaceC53449i1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m100510E(interfaceC53449i1, ContactUsFormData.m100445b(m100521P(interfaceC53449i1), null, null, null, it, 7, null));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m100519N(Function1 function1, InterfaceC53449i1 interfaceC53449i1) {
        function1.invoke(m100521P(interfaceC53449i1));
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m100520O(ContactUsFormQuery.ContactUsSheetView contactUsSheetView, Modifier modifier, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m100509D(contactUsSheetView, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final ContactUsFormData m100521P(InterfaceC53449i1<ContactUsFormData> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: Q */
    public static final void m100522Q(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-202268985);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-202268985, i15, -1, "com.eg.shareduicomponents.helpcenter.contactus.ContactUsHeading (ContactUsForm.kt:156)");
            }
            EGDSTypographyAttributes eGDSTypographyAttributes = new EGDSTypographyAttributes(str, null, false, null, null, 0, 62, null);
            AbstractC52077e.e eVar = AbstractC52077e.e.f208193b;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18400a1.m45685a(C3519q2.m15206a(Modifier.INSTANCE, "Contact Us Form Header"), eGDSTypographyAttributes, eVar, interfaceC3048a2, (AbstractC52077e.e.f208202k << 6) | (EGDSTypographyAttributes.f58720g << 3) | 6, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i72.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33807w.m100523R(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: R */
    public static final Unit m100523R(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m100522Q(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final void m100524S(String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str2;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-92871961);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-92871961, i15, -1, "com.eg.shareduicomponents.helpcenter.contactus.ContactUsSubheading (ContactUsForm.kt:165)");
            }
            EGDSTypographyAttributes eGDSTypographyAttributes = new EGDSTypographyAttributes(str, null, false, null, null, 0, 62, null);
            str2 = str;
            AbstractC52077e.u uVar = AbstractC52077e.u.f208350b;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18400a1.m45685a(C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "Contact Us Form SubHeading"), 0.0f, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), eGDSTypographyAttributes, uVar, interfaceC3048a2, (AbstractC52077e.u.f208359k << 6) | (EGDSTypographyAttributes.f58720g << 3), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i72.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33807w.m100525T(str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: T */
    public static final Unit m100525T(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m100524S(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final void m100526U(final EgdsTextInputField egdsTextInputField, final Modifier modifier, final Function2<? super String, ? super Boolean, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(980397064);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsTextInputField) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(980397064, i15, -1, "com.eg.shareduicomponents.helpcenter.contactus.ContactUsTextInputField (ContactUsForm.kt:180)");
            }
            interfaceC3048aMo12172C.mo12271u(298006418);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f("", null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            if (egdsTextInputField == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                String label = egdsTextInputField.getLabel();
                Boolean required = egdsTextInputField.getRequired();
                boolean zBooleanValue = required != null ? required.booleanValue() : false;
                boolean readOnly = egdsTextInputField.getReadOnly();
                Modifier modifierM15206a = C3519q2.m15206a(modifier, "test");
                String strM100527V = m100527V(interfaceC53449i1);
                interfaceC3048aMo12172C.mo12271u(22040557);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(egdsTextInputField) | ((i15 & 896) == 256);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: i72.k
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C33807w.m100529X(egdsTextInputField, function2, interfaceC53449i1, (String) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C75356c.m236279c(label, modifierM15206a, null, null, null, strM100527V, null, null, null, false, zBooleanValue, readOnly, 0, null, null, null, (Function1) objMo12199O2, interfaceC3048a2, 0, 0, 62428);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i72.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33807w.m100530Y(egdsTextInputField, modifier, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: V */
    public static final String m100527V(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: W */
    public static final void m100528W(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: X */
    public static final Unit m100529X(EgdsTextInputField egdsTextInputField, Function2 function2, InterfaceC53449i1 interfaceC53449i1, String it) {
        String pattern;
        Intrinsics.checkNotNullParameter(it, "it");
        List<EgdsTextInputField.Validation> listM203100k = egdsTextInputField.m203100k();
        if (listM203100k == null) {
            listM203100k = C41063f.m123527n();
        }
        Iterator<EgdsTextInputField.Validation> it4 = listM203100k.iterator();
        boolean z14 = false;
        boolean z15 = false;
        while (true) {
            if (!it4.hasNext()) {
                z14 = z15;
                break;
            }
            EgdsTextInputField.Validation next = it4.next();
            EgdsRegexInputValidation egdsRegexInputValidation = next.getEgdsRegexInputValidation();
            Regex regex = (egdsRegexInputValidation == null || (pattern = egdsRegexInputValidation.getPattern()) == null) ? null : new Regex(pattern);
            if (regex == null || regex.m130253h(it)) {
                m100528W(interfaceC53449i1, "");
                z15 = true;
            } else {
                EgdsRegexInputValidation egdsRegexInputValidation2 = next.getEgdsRegexInputValidation();
                String errorMessage = egdsRegexInputValidation2 != null ? egdsRegexInputValidation2.getErrorMessage() : null;
                m100528W(interfaceC53449i1, errorMessage != null ? errorMessage : "");
            }
        }
        function2.invoke(it, Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m100530Y(EgdsTextInputField egdsTextInputField, Modifier modifier, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m100526U(egdsTextInputField, modifier, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final boolean m100531Z(ContactUsForm.CustomerFormContent customerFormContent, ContactUsFormData contactUsFormData, boolean z14, boolean z15) {
        Boolean required = customerFormContent.getPhoneNumber().getEgdsTextInputField().getRequired();
        Boolean required2 = customerFormContent.getItineraryNumber().getEgdsTextInputField().getRequired();
        Boolean bool = Boolean.FALSE;
        if ((!Intrinsics.m123810e(required, bool) || !StringsKt.m130339n0(contactUsFormData.getPhoneNumber())) && !z14) {
            return false;
        }
        if ((!Intrinsics.m123810e(required2, bool) || !StringsKt.m130339n0(contactUsFormData.getItineraryNumber())) && !z15) {
            return false;
        }
        Boolean required3 = customerFormContent.getCategorySelect().getRequired();
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.m123810e(required3, bool2) && StringsKt.m130339n0(contactUsFormData.getCategory())) {
            return false;
        }
        return (Intrinsics.m123810e(customerFormContent.getIntentSelect().getRequired(), bool2) && StringsKt.m130339n0(contactUsFormData.getIntent())) ? false : true;
    }

    /* renamed from: q */
    public static final void m100548q(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<ContactUsFormQuery.Data>> state, @NotNull final Modifier modifier, @NotNull final InterfaceC43220i actionHandler, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ContactUsFormQuery.ContactUsOptions contactUsOptions;
        ContactUsFormQuery.ContactUsSheetView contactUsSheetView;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-685389060);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(actionHandler) : interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-685389060, i15, -1, "com.eg.shareduicomponents.helpcenter.contactus.ContactUs (ContactUsForm.kt:39)");
            }
            interfaceC3048aMo12172C.mo12271u(898805815);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            ContactUsFormError contactUsFormError = null;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            AbstractC76863d<ContactUsFormQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(2093300925);
                if (m100549r(interfaceC53449i1) == null) {
                    interfaceC3048aMo12172C.mo12271u(2093321385);
                    ContactUsFormQuery.ContactUsSheetView contactUsSheetView2 = ((ContactUsFormQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getContactUsOptions().getContactUsSheetView();
                    interfaceC3048aMo12172C.mo12271u(898816595);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O2 == companion.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: i72.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C33807w.m100551t(interfaceC53449i1, (ContactUsFormData) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    m100509D(contactUsSheetView2, modifier, (Function1) objMo12199O2, interfaceC3048aMo12172C, (i15 & 112) | 384);
                    interfaceC3048aMo12172C.mo12262r();
                    Unit unit = Unit.f159932a;
                } else {
                    interfaceC3048aMo12172C.mo12271u(2093620628);
                    ContactUsFormData contactUsFormDataM100549r = m100549r(interfaceC53449i1);
                    if (contactUsFormDataM100549r != null) {
                        C33804u0.m100503b(null, contactUsFormDataM100549r.getPhoneNumber(), contactUsFormDataM100549r.getItineraryNumber(), contactUsFormDataM100549r.getCategory(), contactUsFormDataM100549r.getIntent(), null, null, null, false, null, null, null, modifier, actionHandler, interfaceC3048aMo12172C, 0, (i15 << 3) & 8064, 4065);
                        Unit unit2 = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(2094086558);
                C33810y.m100563b(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048aMo12172C.mo12271u(898808123);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(2094165608);
                ContactUsFormQuery.Data data = (ContactUsFormQuery.Data) ((AbstractC76863d.Error) value).mo240752a();
                if (data != null && (contactUsOptions = data.getContactUsOptions()) != null && (contactUsSheetView = contactUsOptions.getContactUsSheetView()) != null) {
                    contactUsFormError = contactUsSheetView.getContactUsFormError();
                }
                if (contactUsFormError != null) {
                    C33771e.m100443b(contactUsFormError, interfaceC3048aMo12172C, 0);
                    Unit unit3 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i72.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33807w.m100552u(state, modifier, actionHandler, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final ContactUsFormData m100549r(InterfaceC53449i1<ContactUsFormData> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: s */
    public static final void m100550s(InterfaceC53449i1<ContactUsFormData> interfaceC53449i1, ContactUsFormData contactUsFormData) {
        interfaceC53449i1.setValue(contactUsFormData);
    }

    /* renamed from: t */
    public static final Unit m100551t(InterfaceC53449i1 interfaceC53449i1, ContactUsFormData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m100550s(interfaceC53449i1, it);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m100552u(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, InterfaceC43220i interfaceC43220i, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m100548q(interfaceC53426d3, modifier, interfaceC43220i, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m100553v(final EgdsBasicSelect egdsBasicSelect, final Boolean bool, final Modifier modifier, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        ArrayList arrayList;
        InterfaceC3048a interfaceC3048a2;
        Boolean selected;
        List<EgdsBasicSelect.Option> listM88343g;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1512706441);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(egdsBasicSelect) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(bool) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            int i16 = -1;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1512706441, i15, -1, "com.eg.shareduicomponents.helpcenter.contactus.ContactUsBasicSelect (ContactUsForm.kt:214)");
            }
            if (egdsBasicSelect == null || (listM88343g = egdsBasicSelect.m88343g()) == null) {
                arrayList = null;
            } else {
                List<EgdsBasicSelect.Option> list = listM88343g;
                arrayList = new ArrayList(C41064g.m123540y(list, 10));
                for (EgdsBasicSelect.Option option : list) {
                    EgdsBasicOption egdsBasicOption = option.getEgdsBasicOption();
                    String label = egdsBasicOption != null ? egdsBasicOption.getLabel() : null;
                    if (label == null) {
                        label = "";
                    }
                    EgdsBasicOption egdsBasicOption2 = option.getEgdsBasicOption();
                    String value = egdsBasicOption2 != null ? egdsBasicOption2.getValue() : null;
                    if (value == null) {
                        value = "";
                    }
                    arrayList.add(new Option(label, value));
                }
            }
            if (arrayList != null) {
                Iterator<EgdsBasicSelect.Option> it = egdsBasicSelect.m88343g().iterator();
                int i17 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    EgdsBasicOption egdsBasicOption3 = it.next().getEgdsBasicOption();
                    if ((egdsBasicOption3 == null || (selected = egdsBasicOption3.getSelected()) == null) ? false : selected.booleanValue()) {
                        i16 = i17;
                        break;
                    }
                    i17++;
                }
                interfaceC3048aMo12172C.mo12271u(-1734037212);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = C53513x2.m167685f(i16 >= 0 ? (Option) CollectionsKt.m123365x0(arrayList, i16) : null, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                ArrayList arrayList2 = arrayList;
                String label2 = egdsBasicSelect.getLabel();
                Option optionM100554w = m100554w(interfaceC53449i1);
                InterfaceC53449i1 interfaceC53449i1M167685f = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                interfaceC3048aMo12172C.mo12271u(-1734027461);
                boolean z14 = (i15 & 7168) == 2048;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: i72.i
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C33807w.m100556y(function1, interfaceC53449i1, (Option) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C75354a.m236218b(arrayList2, optionM100554w, (Function1) objMo12199O2, interfaceC53449i1M167685f, modifier, null, label2, null, null, zBooleanValue, null, false, false, null, interfaceC3048a2, (i15 << 6) & 57344, 0, 15776);
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i72.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33807w.m100557z(egdsBasicSelect, bool, modifier, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Option m100554w(InterfaceC53449i1<Option> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: x */
    public static final void m100555x(InterfaceC53449i1<Option> interfaceC53449i1, Option option) {
        interfaceC53449i1.setValue(option);
    }

    /* renamed from: y */
    public static final Unit m100556y(Function1 function1, InterfaceC53449i1 interfaceC53449i1, Option option) {
        Intrinsics.checkNotNullParameter(option, "option");
        m100555x(interfaceC53449i1, option);
        function1.invoke(option.getLabel());
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m100557z(EgdsBasicSelect egdsBasicSelect, Boolean bool, Modifier modifier, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m100553v(egdsBasicSelect, bool, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
