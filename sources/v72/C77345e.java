package v72;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import b82.InterfaceC6184c;
import b82.InterfaceC6206n;
import b82.InterfaceC6219t0;
import b82.InterfaceC6226x;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.identity.common.C9300p0;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p191dw.InitialAuthFormSuccessResponse;
import x72.C81767f0;
import x72.C81782r;
import x72.C81783s;
import x72.DialogState;

/* compiled from: LegalConsentPopupContent.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\t\u0010\b\u001a\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Ldw/k7;", "initialAuthFormData", "Lx72/f0;", "initialAuthViewModel", "", "i", "(Ldw/k7;Lx72/f0;Landroidx/compose/runtime/a;I)V", "e", "(Lx72/f0;Landroidx/compose/runtime/a;I)V", "g", "Ldw/k7$e;", "legalConsentPopup", "k", "(Ldw/k7$e;Lx72/f0;Landroidx/compose/runtime/a;I)V", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v72.e */
/* loaded from: classes19.dex */
public final class C77345e {
    /* renamed from: e */
    public static final void m242665e(final C81767f0 c81767f0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-211764427);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c81767f0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-211764427, i15, -1, "com.eg.shareduicomponents.identity.customcomponents.initialauth.BottomContent (LegalConsentPopupContent.kt:46)");
            }
            C81782r initialAuthLegalPopupSource = c81767f0.getInitialAuthLegalPopupSource();
            InterfaceC6184c legalPopupContinueButtonProvider = initialAuthLegalPopupSource != null ? initialAuthLegalPopupSource.getLegalPopupContinueButtonProvider() : null;
            interfaceC3048aMo12172C.mo12271u(1062589527);
            if (legalPopupContinueButtonProvider != null) {
                C9300p0.m36473N(C3519q2.m15206a(C1998d1.m7350m(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48191K4(interfaceC3048aMo12172C, C18518c.f60318b), 1, null), "legalPopupContinueButton"), legalPopupContinueButtonProvider, c81767f0, interfaceC3048aMo12172C, (i15 << 6) & 896);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C81782r initialAuthLegalPopupSource2 = c81767f0.getInitialAuthLegalPopupSource();
            InterfaceC6184c legalPopupCancelButtonProvider = initialAuthLegalPopupSource2 != null ? initialAuthLegalPopupSource2.getLegalPopupCancelButtonProvider() : null;
            if (legalPopupCancelButtonProvider != null) {
                C9300p0.m36479Q(C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48191K4(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "legalPopupCancelButton"), legalPopupCancelButtonProvider, c81767f0, interfaceC3048aMo12172C, (i15 << 6) & 896);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: v72.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77345e.m242666f(c81767f0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m242666f(C81767f0 c81767f0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m242665e(c81767f0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m242667g(final C81767f0 c81767f0, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1052350253);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(c81767f0) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1052350253, i15, -1, "com.eg.shareduicomponents.identity.customcomponents.initialauth.CheckBoxContent (LegalConsentPopupContent.kt:72)");
            }
            C81782r initialAuthLegalPopupSource = c81767f0.getInitialAuthLegalPopupSource();
            InterfaceC6226x rootCheckBoxProvider = initialAuthLegalPopupSource != null ? initialAuthLegalPopupSource.getRootCheckBoxProvider() : null;
            interfaceC3048aMo12172C.mo12271u(-1089529044);
            if (rootCheckBoxProvider != null) {
                C9300p0.m36491W(C3519q2.m15206a(Modifier.INSTANCE, "legalPopupRootCheckBox"), rootCheckBoxProvider, c81767f0, interfaceC3048aMo12172C, ((i15 << 6) & 896) | 6);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C81782r initialAuthLegalPopupSource2 = c81767f0.getInitialAuthLegalPopupSource();
            List<InterfaceC6226x> listM259037d = initialAuthLegalPopupSource2 != null ? initialAuthLegalPopupSource2.m259037d() : null;
            if (listM259037d != null) {
                int i16 = 0;
                for (Object obj : listM259037d) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        C41063f.m123537x();
                    }
                    C9300p0.m36491W(C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null), "legalPopupSubCheckBox" + i16), (InterfaceC6226x) obj, c81767f0, interfaceC3048aMo12172C, (i15 << 6) & 896);
                    i16 = i17;
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: v72.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C77345e.m242668h(c81767f0, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m242668h(C81767f0 c81767f0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m242667g(c81767f0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m242669i(final InitialAuthFormSuccessResponse initialAuthFormSuccessResponse, @NotNull final C81767f0 initialAuthViewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(initialAuthViewModel, "initialAuthViewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-109558631);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(initialAuthFormSuccessResponse) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(initialAuthViewModel) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-109558631, i15, -1, "com.eg.shareduicomponents.identity.customcomponents.initialauth.LegalConsentPopupContent (LegalConsentPopupContent.kt:27)");
            }
            initialAuthViewModel.m258957u4(initialAuthFormSuccessResponse != null ? initialAuthFormSuccessResponse.getLegalConsentPopup() : null);
            InitialAuthFormSuccessResponse.LegalConsentPopup legalConsentPopup = initialAuthFormSuccessResponse != null ? initialAuthFormSuccessResponse.getLegalConsentPopup() : null;
            if (legalConsentPopup != null) {
                Modifier modifierM7573h = C2043r1.m7573h(ScrollKt.m6667f(C3519q2.m15206a(Modifier.INSTANCE, "legalConsentSheet"), ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null), 0.0f, 1, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
                m242671k(legalConsentPopup, initialAuthViewModel, interfaceC3048aMo12172C, i15 & 112);
                int i16 = (i15 >> 3) & 14;
                m242667g(initialAuthViewModel, interfaceC3048aMo12172C, i16);
                m242665e(initialAuthViewModel, interfaceC3048aMo12172C, i16);
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: v72.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77345e.m242670j(initialAuthFormSuccessResponse, initialAuthViewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m242670j(InitialAuthFormSuccessResponse initialAuthFormSuccessResponse, C81767f0 c81767f0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m242669i(initialAuthFormSuccessResponse, c81767f0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m242671k(final InitialAuthFormSuccessResponse.LegalConsentPopup legalConsentPopup, C81767f0 c81767f0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final C81767f0 c81767f02;
        InterfaceC6206n legalPopupSheetProvider;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-168151900);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(legalConsentPopup) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c81767f0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c81767f02 = c81767f0;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-168151900, i15, -1, "com.eg.shareduicomponents.identity.customcomponents.initialauth.TopContent (LegalConsentPopupContent.kt:99)");
            }
            C81783s initialAuthSource = c81767f0.getInitialAuthSource();
            InterfaceC5625s0<DialogState> state = (initialAuthSource == null || (legalPopupSheetProvider = initialAuthSource.getLegalPopupSheetProvider()) == null) ? null : legalPopupSheetProvider.getState();
            interfaceC3048aMo12172C.mo12271u(-148994643);
            InterfaceC53426d3 interfaceC53426d3M167615b = state == null ? null : C53493s2.m167615b(state, null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12262r();
            DialogState dialogState = interfaceC53426d3M167615b != null ? (DialogState) interfaceC53426d3M167615b.getValue() : null;
            interfaceC3048aMo12172C.mo12271u(-148993309);
            if (Intrinsics.m123810e(dialogState != null ? dialogState.getIdentifier() : null, "InitialAuthSocialButtonFacebook")) {
                String googleDisclaimerText = legalConsentPopup.getIdentityLegalConsentPopup().getGoogleDisclaimerText();
                interfaceC3048aMo12172C.mo12271u(-148988638);
                if (googleDisclaimerText != null) {
                    C9300p0.m36484S0(googleDisclaimerText, C3519q2.m15206a(Modifier.INSTANCE, "legalPopupTitle"), interfaceC3048aMo12172C, 48);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                C2049t1.m7612a(C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            C81782r initialAuthLegalPopupSource = c81767f0.getInitialAuthLegalPopupSource();
            InterfaceC6219t0 termsConditionSpannableTextProvider = initialAuthLegalPopupSource != null ? initialAuthLegalPopupSource.getTermsConditionSpannableTextProvider() : null;
            if (termsConditionSpannableTextProvider != null) {
                c81767f02 = c81767f0;
                C9300p0.m36464I0(termsConditionSpannableTextProvider, C3519q2.m15206a(Modifier.INSTANCE, "legalPopupTermsConditionLink"), c81767f02, null, interfaceC3048aMo12172C, ((i15 << 3) & 896) | 48, 8);
            } else {
                c81767f02 = c81767f0;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: v72.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77345e.m242672l(legalConsentPopup, c81767f02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m242672l(InitialAuthFormSuccessResponse.LegalConsentPopup legalConsentPopup, C81767f0 c81767f0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m242671k(legalConsentPopup, c81767f0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
