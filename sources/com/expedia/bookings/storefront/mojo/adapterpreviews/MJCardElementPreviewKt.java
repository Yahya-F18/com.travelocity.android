package com.expedia.bookings.storefront.mojo.adapterpreviews;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.mojo.adapters.theme.MJThemeViewKt;
import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CardContentSectionElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CardElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LinkElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.SpacingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.StackElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ThemeElement;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MJCardElementPreview.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m122960d2 = {"", "MJCardElementPreview", "(Landroidx/compose/runtime/a;I)V", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class MJCardElementPreviewKt {
    @NoTestCoverageGenerated
    public static final void MJCardElementPreview(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1832168372);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1832168372, i14, -1, "com.expedia.bookings.storefront.mojo.adapterpreviews.MJCardElementPreview (MJCardElementPreview.kt:22)");
            }
            CardElement cardElement = new CardElement();
            cardElement.setBackgroundTheme("primary");
            cardElement.setBorder(Boolean.TRUE);
            SpacingElement spacingElement = new SpacingElement();
            spacingElement.setPadding(C41077t.m123594n(TuplesKt.m122991a("blockend", "spacing__3x"), TuplesKt.m122991a("blockstart", "spacing__3x"), TuplesKt.m122991a("inlinestart", "spacing__3x"), TuplesKt.m122991a("inlineend", "spacing__3x")));
            StackElement stackElement = new StackElement();
            stackElement.setDir("horiz");
            stackElement.setSpacing("spacing__6x");
            stackElement.setAlignment("center");
            CardContentSectionElement cardContentSectionElement = new CardContentSectionElement();
            IconElement iconElement = new IconElement();
            iconElement.setSize("sizing__12x");
            iconElement.setIcon("icon__lob_hotels");
            cardContentSectionElement.setChildren(C41062e.m123518e(iconElement));
            Unit unit = Unit.f159932a;
            CardContentSectionElement cardContentSectionElement2 = new CardContentSectionElement();
            TextElement textElement = new TextElement();
            textElement.setSize("font__size__500");
            textElement.setWeight("bold");
            TextNodeElement textNodeElement = new TextNodeElement();
            textNodeElement.setText("SO Paris Hotel");
            textElement.setChildren(C41062e.m123518e(textNodeElement));
            TextElement textElement2 = new TextElement();
            textElement2.setSize("font__size__400");
            TextNodeElement textNodeElement2 = new TextNodeElement();
            textNodeElement2.setText("Mon, 9 Nov - Wed, 11 Nov");
            textElement2.setChildren(C41062e.m123518e(textNodeElement2));
            LinkElement linkElement = new LinkElement();
            linkElement.setSize("medium");
            TextNodeElement textNodeElement3 = new TextNodeElement();
            textNodeElement3.setText("Book now");
            IconElement iconElement2 = new IconElement();
            iconElement2.setIcon("icon__arrow_forward");
            linkElement.setChildren(C41063f.m123530q(textNodeElement3, iconElement2));
            cardContentSectionElement2.setChildren(C41063f.m123530q(textElement, textElement2, linkElement));
            stackElement.setChildren(C41063f.m123530q(cardContentSectionElement, cardContentSectionElement2));
            spacingElement.setChildren(C41062e.m123518e(stackElement));
            cardElement.setChildren(C41062e.m123518e(spacingElement));
            ThemeElement themeElement = new ThemeElement();
            themeElement.setLight("loyalty-extra-high-bright");
            themeElement.setDark("loyalty-extra-high-bright");
            themeElement.setChildren(C41062e.m123518e(cardElement));
            MJThemeViewKt.MJThemeView(themeElement, null, interfaceC3048aMo12172C, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.storefront.mojo.adapterpreviews.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MJCardElementPreviewKt.MJCardElementPreview$lambda$14(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJCardElementPreview$lambda$14(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        MJCardElementPreview(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
