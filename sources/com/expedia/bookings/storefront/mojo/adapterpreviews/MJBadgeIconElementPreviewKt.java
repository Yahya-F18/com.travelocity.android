package com.expedia.bookings.storefront.mojo.adapterpreviews;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.mojo.adapters.badge.MJBadgeViewKt;
import com.expedia.bookings.androidcommon.mojo.adapters.theme.MJThemeViewKt;
import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import com.expediagroup.p150ui.platform.mojo.protocol.model.BadgeElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ThemeElement;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MJBadgeIconElementPreview.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0003\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0002\u001a\u000f\u0010\u0005\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0002¨\u0006\u0006"}, m122960d2 = {"", "MJBadgeIconElementPreview", "(Landroidx/compose/runtime/a;I)V", "MJBadgeStandardPreview", "MJBadgeLoyaltyPreview", "MJBadgeProgramPreview", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class MJBadgeIconElementPreviewKt {
    @NoTestCoverageGenerated
    public static final void MJBadgeIconElementPreview(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(56513000);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(56513000, i14, -1, "com.expedia.bookings.storefront.mojo.adapterpreviews.MJBadgeIconElementPreview (MJBadgeIconElementPreview.kt:16)");
            }
            BadgeElement badgeElement = new BadgeElement();
            badgeElement.setBackgroundColor("color__accent__7");
            badgeElement.setDescription("hi");
            IconElement iconElement = new IconElement();
            iconElement.setIcon("icon__fingerprint");
            iconElement.setSize("sizing__4x");
            iconElement.setColor("color__accent__6__50");
            Unit unit = Unit.f159932a;
            TextElement textElement = new TextElement();
            textElement.setColor("color__accent__6__50");
            TextNodeElement textNodeElement = new TextNodeElement();
            textNodeElement.setText("Badge");
            textElement.setChildren(C41062e.m123518e(textNodeElement));
            badgeElement.setChildren(C41063f.m123530q(iconElement, textElement));
            MJBadgeViewKt.MJBadgeView(badgeElement, null, interfaceC3048aMo12172C, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.storefront.mojo.adapterpreviews.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MJBadgeIconElementPreviewKt.MJBadgeIconElementPreview$lambda$4(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJBadgeIconElementPreview$lambda$4(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        MJBadgeIconElementPreview(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NoTestCoverageGenerated
    public static final void MJBadgeLoyaltyPreview(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1858837);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1858837, i14, -1, "com.expedia.bookings.storefront.mojo.adapterpreviews.MJBadgeLoyaltyPreview (MJBadgeIconElementPreview.kt:71)");
            }
            BadgeElement badgeElement = new BadgeElement();
            badgeElement.setBackgroundTheme("emphasis");
            IconElement iconElement = new IconElement();
            TextElement textElement = new TextElement();
            TextNodeElement textNodeElement = new TextNodeElement();
            textNodeElement.setText("Badge");
            textElement.setChildren(C41062e.m123518e(textNodeElement));
            Unit unit = Unit.f159932a;
            badgeElement.setChildren(C41063f.m123530q(iconElement, textElement));
            ThemeElement themeElement = new ThemeElement();
            themeElement.setLight("bright-1");
            themeElement.setDark("bright-1");
            themeElement.setChildren(C41062e.m123518e(badgeElement));
            MJThemeViewKt.MJThemeView(themeElement, null, interfaceC3048aMo12172C, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.storefront.mojo.adapterpreviews.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MJBadgeIconElementPreviewKt.MJBadgeLoyaltyPreview$lambda$14(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJBadgeLoyaltyPreview$lambda$14(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        MJBadgeLoyaltyPreview(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NoTestCoverageGenerated
    public static final void MJBadgeProgramPreview(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(154695465);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(154695465, i14, -1, "com.expedia.bookings.storefront.mojo.adapterpreviews.MJBadgeProgramPreview (MJBadgeIconElementPreview.kt:99)");
            }
            BadgeElement badgeElement = new BadgeElement();
            badgeElement.setBackgroundTheme("deal");
            IconElement iconElement = new IconElement();
            TextElement textElement = new TextElement();
            TextNodeElement textNodeElement = new TextNodeElement();
            textNodeElement.setText("Badge");
            textElement.setChildren(C41062e.m123518e(textNodeElement));
            Unit unit = Unit.f159932a;
            badgeElement.setChildren(C41063f.m123530q(iconElement, textElement));
            ThemeElement themeElement = new ThemeElement();
            themeElement.setLight("bright-1");
            themeElement.setDark("bright-1");
            themeElement.setChildren(C41062e.m123518e(badgeElement));
            MJThemeViewKt.MJThemeView(themeElement, null, interfaceC3048aMo12172C, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.storefront.mojo.adapterpreviews.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MJBadgeIconElementPreviewKt.MJBadgeProgramPreview$lambda$19(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJBadgeProgramPreview$lambda$19(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        MJBadgeProgramPreview(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NoTestCoverageGenerated
    public static final void MJBadgeStandardPreview(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-781188846);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-781188846, i14, -1, "com.expedia.bookings.storefront.mojo.adapterpreviews.MJBadgeStandardPreview (MJBadgeIconElementPreview.kt:42)");
            }
            BadgeElement badgeElement = new BadgeElement();
            badgeElement.setBackgroundTheme("standard");
            IconElement iconElement = new IconElement();
            TextElement textElement = new TextElement();
            TextNodeElement textNodeElement = new TextNodeElement();
            textNodeElement.setText("Badge");
            textElement.setChildren(C41062e.m123518e(textNodeElement));
            Unit unit = Unit.f159932a;
            badgeElement.setChildren(C41063f.m123530q(iconElement, textElement));
            ThemeElement themeElement = new ThemeElement();
            themeElement.setLight("bright-1");
            themeElement.setDark("bright-1");
            themeElement.setChildren(C41062e.m123518e(badgeElement));
            MJThemeViewKt.MJThemeView(themeElement, null, interfaceC3048aMo12172C, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.storefront.mojo.adapterpreviews.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MJBadgeIconElementPreviewKt.MJBadgeStandardPreview$lambda$9(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJBadgeStandardPreview$lambda$9(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        MJBadgeStandardPreview(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
