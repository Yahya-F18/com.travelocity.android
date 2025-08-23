package i72;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.foundation.layout.C1998d1;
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
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.universalloginv2.navigation.ULScreensKt;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import java.util.Iterator;
import java.util.List;
import ke.UiPrimaryButton;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lt.ContactUsFormError;
import lt.PhoneNumberList;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p358jt.ContactUsSpeakToAgentQuery;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import uz2.AbstractC76863d;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: ContactUsSpeakToAgent.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a9\u0010\t\u001a\u00020\u00072\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a/\u0010\r\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0014\u0010\u0012\u001a\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Ljt/g$c;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "onBackClick", "o", "(Ln0/d3;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Ljt/g$f;", "data", "q", "(Ljt/g$f;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "heading", "h", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "subheading", "j", "Llt/c3;", ULScreensKt.PHONE, "l", "(Llt/c3;Landroidx/compose/runtime/a;I)V", "help-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i72.q0 */
/* loaded from: classes19.dex */
public final class C33796q0 {
    /* renamed from: h */
    public static final void m100486h(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-582909832);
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
                C3049b.m12472S(-582909832, i15, -1, "com.eg.shareduicomponents.helpcenter.contactus.ContactUsAgentHeading (ContactUsSpeakToAgent.kt:91)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18400a1.m45685a(C3519q2.m15206a(Modifier.INSTANCE, "Contact Us Speak to Agent Header"), new EGDSTypographyAttributes(str, null, false, null, null, 0, 62, null), AbstractC52077e.f.f208203b, interfaceC3048a2, (EGDSTypographyAttributes.f58720g << 3) | 6 | (AbstractC52077e.f.f208212k << 6), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i72.p0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33796q0.m100487i(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m100487i(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m100486h(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m100488j(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(954131822);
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
                C3049b.m12472S(954131822, i15, -1, "com.eg.shareduicomponents.helpcenter.contactus.ContactUsAgentSubheading (ContactUsSpeakToAgent.kt:100)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18400a1.m45685a(C3519q2.m15206a(Modifier.INSTANCE, "Contact Us Speak to Agent Subheading"), new EGDSTypographyAttributes(str, null, false, null, null, 0, 62, null), AbstractC52077e.u.f208350b, interfaceC3048a2, (EGDSTypographyAttributes.f58720g << 3) | 6 | (AbstractC52077e.u.f208359k << 6), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i72.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33796q0.m100489k(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m100489k(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m100488j(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m100490l(final PhoneNumberList phoneNumberList, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        UiPrimaryButton uiPrimaryButton;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1721926818);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(phoneNumberList) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1721926818, i15, -1, "com.eg.shareduicomponents.helpcenter.contactus.ContactUsPhoneNumberList (ContactUsSpeakToAgent.kt:109)");
            }
            String phoneType = phoneNumberList.getPhoneType();
            final String phoneNumber = phoneNumberList.getPhoneNumber();
            PhoneNumberList.Call call = phoneNumberList.getCall();
            String primary = (call == null || (uiPrimaryButton = call.getUiPrimaryButton()) == null) ? null : uiPrimaryButton.getPrimary();
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "Contact Us Speak to Agent Phone Contact");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            AbstractC52073a.d dVar = new AbstractC52073a.d(null, null, 0, null, 15, null);
            int i16 = AbstractC52073a.d.f208128f;
            C18465v0.m46468a(phoneType, dVar, null, 0, 0, null, interfaceC3048aMo12172C, i16 << 3, 60);
            C2049t1.m7612a(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), interfaceC3048aMo12172C, 0);
            C18465v0.m46468a(phoneNumber, new AbstractC52073a.d(EnumC52076d.f208150g, null, 0, null, 14, null), C1998d1.m7352o(companion, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null), 0, 0, null, interfaceC3048aMo12172C, i16 << 3, 56);
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340252f), null, primary, false, false, false, null, 122, null);
            interfaceC3048aMo12172C.mo12271u(-1197520429);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(phoneNumber) | interfaceC3048aMo12172C.mo12203Q(context);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: i72.n0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C33796q0.m100491m(phoneNumber, context);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, null, null, interfaceC3048aMo12172C, 0, 12);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i72.o0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33796q0.m100492n(phoneNumberList, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m100491m(String str, Context context) {
        context.startActivity(new Intent("android.intent.action.DIAL", Uri.parse("tel: " + str)));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m100492n(PhoneNumberList phoneNumberList, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m100490l(phoneNumberList, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m100493o(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<ContactUsSpeakToAgentQuery.Data>> state, @NotNull final Modifier modifier, @NotNull final Function0<Unit> onBackClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ContactUsSpeakToAgentQuery.ContactUsOptions contactUsOptions;
        ContactUsSpeakToAgentQuery.SpeakNextAvailableAgentSheetView speakNextAvailableAgentSheetView;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onBackClick, "onBackClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1426499690);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onBackClick) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1426499690, i15, -1, "com.eg.shareduicomponents.helpcenter.contactus.ContactUsSpeakToAgent (ContactUsSpeakToAgent.kt:41)");
            }
            AbstractC76863d<ContactUsSpeakToAgentQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(1606375024);
                m100495q(((ContactUsSpeakToAgentQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getContactUsOptions().getSpeakNextAvailableAgentSheetView(), modifier, onBackClick, interfaceC3048aMo12172C, i15 & 1008);
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(1606627302);
                C33810y.m100563b(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048aMo12172C.mo12271u(1021648182);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(1606706786);
                ContactUsSpeakToAgentQuery.Data data = (ContactUsSpeakToAgentQuery.Data) ((AbstractC76863d.Error) value).mo240752a();
                ContactUsFormError contactUsFormError = (data == null || (contactUsOptions = data.getContactUsOptions()) == null || (speakNextAvailableAgentSheetView = contactUsOptions.getSpeakNextAvailableAgentSheetView()) == null) ? null : speakNextAvailableAgentSheetView.getContactUsFormError();
                if (contactUsFormError != null) {
                    C33771e.m100443b(contactUsFormError, interfaceC3048aMo12172C, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i72.j0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33796q0.m100494p(state, modifier, onBackClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m100494p(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m100493o(interfaceC53426d3, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m100495q(final ContactUsSpeakToAgentQuery.SpeakNextAvailableAgentSheetView speakNextAvailableAgentSheetView, @NotNull final Modifier modifier, @NotNull final Function0<Unit> onBackClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ContactUsSpeakToAgentQuery.OnSpeakNextAvailableAgentSheet onSpeakNextAvailableAgentSheet;
        ContactUsSpeakToAgentQuery.OnSpeakNextAvailableAgentSheet onSpeakNextAvailableAgentSheet2;
        ContactUsSpeakToAgentQuery.OnSpeakNextAvailableAgentSheet onSpeakNextAvailableAgentSheet3;
        ContactUsSpeakToAgentQuery.OnSpeakNextAvailableAgentSheet onSpeakNextAvailableAgentSheet4;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onBackClick, "onBackClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1624916701);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(speakNextAvailableAgentSheetView) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onBackClick) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1624916701, i15, -1, "com.eg.shareduicomponents.helpcenter.contactus.ContactUsSpeakToAgentView (ContactUsSpeakToAgent.kt:65)");
            }
            List<ContactUsSpeakToAgentQuery.PhoneNumberList> listM113873c = null;
            String back = (speakNextAvailableAgentSheetView == null || (onSpeakNextAvailableAgentSheet4 = speakNextAvailableAgentSheetView.getOnSpeakNextAvailableAgentSheet()) == null) ? null : onSpeakNextAvailableAgentSheet4.getBack();
            String heading = (speakNextAvailableAgentSheetView == null || (onSpeakNextAvailableAgentSheet3 = speakNextAvailableAgentSheetView.getOnSpeakNextAvailableAgentSheet()) == null) ? null : onSpeakNextAvailableAgentSheet3.getHeading();
            String subheading = (speakNextAvailableAgentSheetView == null || (onSpeakNextAvailableAgentSheet2 = speakNextAvailableAgentSheetView.getOnSpeakNextAvailableAgentSheet()) == null) ? null : onSpeakNextAvailableAgentSheet2.getSubheading();
            if (speakNextAvailableAgentSheetView != null && (onSpeakNextAvailableAgentSheet = speakNextAvailableAgentSheetView.getOnSpeakNextAvailableAgentSheet()) != null) {
                listM113873c = onSpeakNextAvailableAgentSheet.m113873c();
            }
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            if (back == null) {
                back = "";
            }
            AbstractC72106j.c cVar = new AbstractC72106j.c(back, EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Help Articles Standard Link");
            interfaceC3048aMo12172C.mo12271u(-717533245);
            boolean z14 = (i15 & 896) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: i72.k0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C33796q0.m100496r(onBackClick);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(cVar, modifierM15206a, (Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k | 48, 8);
            interfaceC3048aMo12172C.mo12271u(-717529177);
            if (heading != null) {
                m100486h(heading, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-717526157);
            if (subheading != null) {
                m100488j(subheading, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-717522230);
            if (listM113873c != null) {
                Iterator<T> it = listM113873c.iterator();
                while (it.hasNext()) {
                    m100490l(((ContactUsSpeakToAgentQuery.PhoneNumberList) it.next()).getPhoneNumberList(), interfaceC3048aMo12172C, 0);
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i72.l0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33796q0.m100497s(speakNextAvailableAgentSheetView, modifier, onBackClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m100496r(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m100497s(ContactUsSpeakToAgentQuery.SpeakNextAvailableAgentSheetView speakNextAvailableAgentSheetView, Modifier modifier, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m100495q(speakNextAvailableAgentSheetView, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
