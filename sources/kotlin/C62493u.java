package kotlin;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C36723b4;
import kotlin.C53512x1;
import kotlin.C75356c;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesCreateTagForm;
import re.EgdsTextInputField;
import sb3.EnumC68191p;

/* compiled from: AffiliateTagInputArea.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a1\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lkc/l9;", "affiliatesCreateTagForm", "", "errorInput", "tagValue", "Ljj1/b4;", "affiliateViewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkc/l9;Ljava/lang/String;Ljava/lang/String;Ljj1/b4;Landroidx/compose/runtime/a;I)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qj1.u */
/* loaded from: classes18.dex */
public final class C62493u {
    /* renamed from: c */
    public static final void m194649c(@NotNull final AffiliatesCreateTagForm affiliatesCreateTagForm, @NotNull final String errorInput, final String str, @NotNull final C36723b4 affiliateViewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str2;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(affiliatesCreateTagForm, "affiliatesCreateTagForm");
        Intrinsics.checkNotNullParameter(errorInput, "errorInput");
        Intrinsics.checkNotNullParameter(affiliateViewModel, "affiliateViewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(327194513);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(affiliatesCreateTagForm) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(errorInput) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            str2 = str;
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        } else {
            str2 = str;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliateViewModel) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(327194513, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateCreateTag.AffiliateTagTextInput (AffiliateTagInputArea.kt:18)");
            }
            EgdsTextInputField egdsTextInputField = affiliatesCreateTagForm.getTagHandle().getAffiliatesTextInputField().getHandle().getEgdsTextInputField();
            int i16 = i15;
            String placeholder = egdsTextInputField.getPlaceholder();
            String label = egdsTextInputField.getLabel();
            EnumC68191p enumC68191p = EnumC68191p.f272817e;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "input_area_test_tag");
            interfaceC3048aMo12172C.mo12271u(-14212446);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(affiliateViewModel) | interfaceC3048aMo12172C.mo12203Q(affiliatesCreateTagForm);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: qj1.s
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C62493u.m194650d(affiliateViewModel, affiliatesCreateTagForm, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C75356c.m236281d(label, modifierM15206a, enumC68191p, str2, placeholder, errorInput, null, null, null, false, false, false, 0, null, null, null, null, (Function1) objMo12199O, interfaceC3048a2, ((i16 << 3) & 7168) | 432 | ((i16 << 12) & 458752), 0, 131008);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qj1.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62493u.m194651e(affiliatesCreateTagForm, errorInput, str, affiliateViewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m194650d(C36723b4 c36723b4, AffiliatesCreateTagForm affiliatesCreateTagForm, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c36723b4.m109762F4(it);
        c36723b4.m109780W3(affiliatesCreateTagForm);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m194651e(AffiliatesCreateTagForm affiliatesCreateTagForm, String str, String str2, C36723b4 c36723b4, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m194649c(affiliatesCreateTagForm, str, str2, c36723b4, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
