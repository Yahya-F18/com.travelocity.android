package sj2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18430g0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import ke.HttpURI;
import ke.Mark;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.uh1;
import md0.wh1;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p415lq.UIGraphicFragment;
import p607t1.C71326e;
import pc3.EnumC59867a;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qr1.C62963h;
import s72.C68031g;
import s72.C68032h;

/* compiled from: BundleSectionHeader.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, m122960d2 = {"Llq/fi;", "uiGraphFragment", "", "h", "(Llq/fi;Landroidx/compose/runtime/a;I)V", PhoneLaunchActivity.TAG, "d", "packages_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sj2.d */
/* loaded from: classes2.dex */
public final class C68897d {
    /* renamed from: d */
    public static final void m215251d(@NotNull final UIGraphicFragment uiGraphFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EnumC59867a enumC59867aM213507b;
        Icon icon;
        Icon icon2;
        Icon icon3;
        uh1 size;
        Icon icon4;
        Intrinsics.checkNotNullParameter(uiGraphFragment, "uiGraphFragment");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1931432236);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(uiGraphFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1931432236, i15, -1, "com.eg.shareduicomponents.packages.packageSearch.card.bundle.GraphicAsIcon (BundleSectionHeader.kt:62)");
            }
            UIGraphicFragment.OnIcon onIcon = uiGraphFragment.getOnIcon();
            wh1 theme = null;
            String token = (onIcon == null || (icon4 = onIcon.getIcon()) == null) ? null : icon4.getToken();
            interfaceC3048aMo12172C.mo12271u(837603538);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12262r();
            if (numM195972m != null) {
                int iIntValue = numM195972m.intValue();
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "IconGraphic");
                AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(iIntValue, interfaceC3048aMo12172C, 0);
                UIGraphicFragment.OnIcon onIcon2 = uiGraphFragment.getOnIcon();
                if (onIcon2 == null || (icon3 = onIcon2.getIcon()) == null || (size = icon3.getSize()) == null || (enumC59867aM213507b = C68031g.m213507b(size)) == null) {
                    enumC59867aM213507b = EnumC59867a.f237975f;
                }
                EnumC59867a enumC59867a = enumC59867aM213507b;
                UIGraphicFragment.OnIcon onIcon3 = uiGraphFragment.getOnIcon();
                String description = (onIcon3 == null || (icon2 = onIcon3.getIcon()) == null) ? null : icon2.getDescription();
                if (description == null) {
                    description = "";
                }
                String str = description;
                UIGraphicFragment.OnIcon onIcon4 = uiGraphFragment.getOnIcon();
                if (onIcon4 != null && (icon = onIcon4.getIcon()) != null) {
                    theme = icon.getTheme();
                }
                C18470y.m46501b(abstractC31158cM223049c, enumC59867a, modifierM15206a, str, C68032h.m213511b(theme), interfaceC3048aMo12172C, 384, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sj2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68897d.m215252e(uiGraphFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m215252e(UIGraphicFragment uIGraphicFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m215251d(uIGraphicFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m215253f(@NotNull final UIGraphicFragment uiGraphFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(uiGraphFragment, "uiGraphFragment");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1630918525);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(uiGraphFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1630918525, i15, -1, "com.eg.shareduicomponents.packages.packageSearch.card.bundle.GraphicAsIllustration (BundleSectionHeader.kt:48)");
            }
            UIGraphicFragment.OnIllustration onIllustration = uiGraphFragment.getOnIllustration();
            if (onIllustration == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                AbstractC62206h.Remote remote = new AbstractC62206h.Remote(onIllustration.getLink(), false, null, false, 14, null);
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "IllustrationGraphic");
                String description = onIllustration.getDescription();
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18399a0.m45666b(remote, modifierM15206a, description, new AbstractC62205g.SizeValue(c18518c.m48314a2(interfaceC3048aMo12172C, i16), c18518c.m48314a2(interfaceC3048aMo12172C, i16), null), EnumC62199a.f247572i, null, null, 0, false, null, null, null, null, interfaceC3048a2, 24624, 0, 8160);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sj2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68897d.m215254g(uiGraphFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m215254g(UIGraphicFragment uIGraphicFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m215253f(uIGraphicFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m215255h(@NotNull final UIGraphicFragment uiGraphFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Mark mark;
        Mark mark2;
        Mark.Url url;
        HttpURI httpURI;
        Mark mark3;
        Mark mark4;
        Intrinsics.checkNotNullParameter(uiGraphFragment, "uiGraphFragment");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(847624576);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(uiGraphFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(847624576, i15, -1, "com.eg.shareduicomponents.packages.packageSearch.card.bundle.GraphicAsMark (BundleSectionHeader.kt:23)");
            }
            UIGraphicFragment.OnMark onMark = uiGraphFragment.getOnMark();
            String description = null;
            String token = (onMark == null || (mark4 = onMark.getMark()) == null) ? null : mark4.getToken();
            interfaceC3048aMo12172C.mo12271u(950307622);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12262r();
            if (numM195972m == null || numM195972m.intValue() == 0) {
                interfaceC3048aMo12172C.mo12271u(-604956532);
                UIGraphicFragment.OnMark onMark2 = uiGraphFragment.getOnMark();
                String value = (onMark2 == null || (mark2 = onMark2.getMark()) == null || (url = mark2.getUrl()) == null || (httpURI = url.getHttpURI()) == null) ? null : httpURI.getValue();
                if (value != null) {
                    UIGraphicFragment.OnMark onMark3 = uiGraphFragment.getOnMark();
                    String description2 = (onMark3 == null || (mark = onMark3.getMark()) == null) ? null : mark.getDescription();
                    interfaceC3048aMo12172C.mo12271u(950320581);
                    if (description2 != null) {
                        AbstractC62206h.Remote remote = new AbstractC62206h.Remote(value, false, null, false, 14, null);
                        Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "MarkUrlGraphic");
                        C18518c c18518c = C18518c.f60317a;
                        int i16 = C18518c.f60318b;
                        C18399a0.m45666b(remote, modifierM15206a, description2, new AbstractC62205g.SizeValue(c18518c.m48314a2(interfaceC3048aMo12172C, i16), c18518c.m48314a2(interfaceC3048aMo12172C, i16), null), EnumC62199a.f247572i, null, null, 0, false, null, null, null, null, interfaceC3048aMo12172C, 24624, 0, 8160);
                        interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                        Unit unit = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-605171517);
                Modifier modifierM15206a2 = C3519q2.m15206a(Modifier.INSTANCE, "MarkGraphic");
                UIGraphicFragment.OnMark onMark4 = uiGraphFragment.getOnMark();
                if (onMark4 != null && (mark3 = onMark4.getMark()) != null) {
                    description = mark3.getDescription();
                }
                C18430g0.m45932a(numM195972m.intValue(), modifierM15206a2, description, interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sj2.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68897d.m215256i(uiGraphFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m215256i(UIGraphicFragment uIGraphicFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m215255h(uIGraphicFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
