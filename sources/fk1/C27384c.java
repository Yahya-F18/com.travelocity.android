package fk1;

import androidx.compose.foundation.C2258n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import qr1.C62963h;
import re.IconFragment;
import re.UiGraphicFragment;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: AffiliateButtons.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lre/se0;", "iconData", "Lkotlin/Function0;", "", "onClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lre/se0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fk1.c */
/* loaded from: classes18.dex */
public final class C27384c {
    /* renamed from: c */
    public static final void m81572c(@NotNull final UiGraphicFragment iconData, @NotNull final Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String description;
        IconFragment iconFragment;
        IconFragment iconFragment2;
        Intrinsics.checkNotNullParameter(iconData, "iconData");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1989225591);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(iconData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1989225591, i15, -1, "com.eg.shareduicomponents.affiliate.common.ui.AffiliatesIconSwitch (AffiliateButtons.kt:18)");
            }
            UiGraphicFragment.OnIcon onIcon = iconData.getOnIcon();
            String id4 = (onIcon == null || (iconFragment2 = onIcon.getIconFragment()) == null) ? null : iconFragment2.getId();
            interfaceC3048aMo12172C.mo12271u(1599437540);
            Integer numM195972m = id4 == null ? null : C62963h.m195972m(id4, "icon__", interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12262r();
            if (numM195972m != null) {
                Integer num = numM195972m;
                AbstractC82441k.Tertiary tertiary = new AbstractC82441k.Tertiary(EnumC82438h.f340257k, null, 2, null);
                int iIntValue = num.intValue();
                UiGraphicFragment.OnIcon onIcon2 = iconData.getOnIcon();
                if (onIcon2 == null || (iconFragment = onIcon2.getIconFragment()) == null || (description = iconFragment.getDescription()) == null) {
                    description = "";
                }
                AbstractC82436f.IconOnly iconOnly = new AbstractC82436f.IconOnly(iIntValue, description);
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(1407969996);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: fk1.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C27384c.m81573d();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSButtonKt.m45618g(tertiary, onClick, C2258n.m8471d(companion, false, null, null, (Function0) objMo12199O, 6, null), iconOnly, null, null, false, false, false, null, interfaceC3048aMo12172C, (i15 & 112) | 6, 1008);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fk1.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27384c.m81574e(iconData, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m81573d() {
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m81574e(UiGraphicFragment uiGraphicFragment, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m81572c(uiGraphicFragment, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
