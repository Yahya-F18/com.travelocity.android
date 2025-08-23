package com.expedia.bookings.storefront.mojo.adapterpreviews;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.mojo.adapters.layoutgrid.MJLayoutGridViewKt;
import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import com.expediagroup.p150ui.platform.mojo.protocol.model.BadgeElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ButtonElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridItemElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridSpan;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridTrack;
import com.expediagroup.p150ui.platform.mojo.protocol.model.SpacingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.StackElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MJLayoutGridViewPreview.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m122960d2 = {"", "LayoutGridPreview", "(Landroidx/compose/runtime/a;I)V", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class MJLayoutGridViewPreviewKt {
    @NoTestCoverageGenerated
    public static final void LayoutGridPreview(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(766639792);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(766639792, i14, -1, "com.expedia.bookings.storefront.mojo.adapterpreviews.LayoutGridPreview (MJLayoutGridViewPreview.kt:23)");
            }
            LayoutGridElement layoutGridElement = new LayoutGridElement();
            LayoutGridTrack layoutGridTrack = new LayoutGridTrack();
            layoutGridTrack.setCount(1);
            Unit unit = Unit.f159932a;
            Pair pairM122991a = TuplesKt.m122991a("small", layoutGridTrack);
            LayoutGridTrack layoutGridTrack2 = new LayoutGridTrack();
            layoutGridTrack2.setCount(1);
            Pair pairM122991a2 = TuplesKt.m122991a("medium", layoutGridTrack2);
            LayoutGridTrack layoutGridTrack3 = new LayoutGridTrack();
            layoutGridTrack3.setCount(1);
            Pair pairM122991a3 = TuplesKt.m122991a("large", layoutGridTrack3);
            LayoutGridTrack layoutGridTrack4 = new LayoutGridTrack();
            layoutGridTrack4.setCount(1);
            layoutGridElement.setColumns(C41077t.m123594n(pairM122991a, pairM122991a2, pairM122991a3, TuplesKt.m122991a("extra_large", layoutGridTrack4)));
            layoutGridElement.setSpacing("spacing__2x");
            LayoutGridItemElement layoutGridItemElement = new LayoutGridItemElement();
            LayoutGridSpan layoutGridSpan = new LayoutGridSpan();
            layoutGridSpan.setCount(1);
            Pair pairM122991a4 = TuplesKt.m122991a("small", layoutGridSpan);
            LayoutGridSpan layoutGridSpan2 = new LayoutGridSpan();
            layoutGridSpan2.setCount(1);
            Pair pairM122991a5 = TuplesKt.m122991a("medium", layoutGridSpan2);
            LayoutGridSpan layoutGridSpan3 = new LayoutGridSpan();
            layoutGridSpan3.setCount(1);
            Pair pairM122991a6 = TuplesKt.m122991a("large", layoutGridSpan3);
            LayoutGridSpan layoutGridSpan4 = new LayoutGridSpan();
            layoutGridSpan4.setCount(1);
            layoutGridItemElement.setColSpan(C41077t.m123594n(pairM122991a4, pairM122991a5, pairM122991a6, TuplesKt.m122991a("extra_large", layoutGridSpan4)));
            StackElement stackElement = new StackElement();
            BadgeElement badgeElement = new BadgeElement();
            badgeElement.setBackgroundColor("badge__positive__background_color");
            badgeElement.setSize("large");
            TextElement textElement = new TextElement();
            textElement.setColor("color__neutral__white");
            textElement.setSize("font__size__200");
            TextNodeElement textNodeElement = new TextNodeElement();
            textNodeElement.setText("123 days to go");
            textElement.setChildren(C41062e.m123518e(textNodeElement));
            badgeElement.setChildren(C41062e.m123518e(textElement));
            stackElement.setChildren(C41062e.m123518e(badgeElement));
            layoutGridItemElement.setChildren(C41062e.m123518e(stackElement));
            LayoutGridItemElement layoutGridItemElement2 = new LayoutGridItemElement();
            LayoutGridSpan layoutGridSpan5 = new LayoutGridSpan();
            layoutGridSpan5.setCount(1);
            Pair pairM122991a7 = TuplesKt.m122991a("small", layoutGridSpan5);
            LayoutGridSpan layoutGridSpan6 = new LayoutGridSpan();
            layoutGridSpan6.setCount(1);
            Pair pairM122991a8 = TuplesKt.m122991a("medium", layoutGridSpan6);
            LayoutGridSpan layoutGridSpan7 = new LayoutGridSpan();
            layoutGridSpan7.setCount(1);
            Pair pairM122991a9 = TuplesKt.m122991a("large", layoutGridSpan7);
            LayoutGridSpan layoutGridSpan8 = new LayoutGridSpan();
            layoutGridSpan8.setCount(1);
            layoutGridItemElement2.setColSpan(C41077t.m123594n(pairM122991a7, pairM122991a8, pairM122991a9, TuplesKt.m122991a("extra_large", layoutGridSpan8)));
            TextElement textElement2 = new TextElement();
            textElement2.setAlign("");
            textElement2.setSize("font__size__600");
            textElement2.setWeight("medium");
            TextNodeElement textNodeElement2 = new TextNodeElement();
            textNodeElement2.setText("Patatos");
            textElement2.setChildren(C41062e.m123518e(textNodeElement2));
            layoutGridItemElement2.setChildren(C41062e.m123518e(textElement2));
            LayoutGridItemElement layoutGridItemElement3 = new LayoutGridItemElement();
            LayoutGridSpan layoutGridSpan9 = new LayoutGridSpan();
            layoutGridSpan9.setCount(1);
            Pair pairM122991a10 = TuplesKt.m122991a("small", layoutGridSpan9);
            LayoutGridSpan layoutGridSpan10 = new LayoutGridSpan();
            layoutGridSpan10.setCount(1);
            Pair pairM122991a11 = TuplesKt.m122991a("medium", layoutGridSpan10);
            LayoutGridSpan layoutGridSpan11 = new LayoutGridSpan();
            layoutGridSpan11.setCount(1);
            Pair pairM122991a12 = TuplesKt.m122991a("large", layoutGridSpan11);
            LayoutGridSpan layoutGridSpan12 = new LayoutGridSpan();
            layoutGridSpan12.setCount(1);
            layoutGridItemElement3.setColSpan(C41077t.m123594n(pairM122991a10, pairM122991a11, pairM122991a12, TuplesKt.m122991a("extra_large", layoutGridSpan12)));
            TextElement textElement3 = new TextElement();
            textElement3.setAlign("");
            textElement3.setSize("font__size__400");
            TextNodeElement textNodeElement3 = new TextNodeElement();
            textNodeElement3.setText("Sat, May 27th - Sun, Jun 11");
            textElement3.setChildren(C41062e.m123518e(textNodeElement3));
            layoutGridItemElement3.setChildren(C41062e.m123518e(textElement3));
            LayoutGridItemElement layoutGridItemElement4 = new LayoutGridItemElement();
            LayoutGridSpan layoutGridSpan13 = new LayoutGridSpan();
            layoutGridSpan13.setCount(1);
            Pair pairM122991a13 = TuplesKt.m122991a("small", layoutGridSpan13);
            LayoutGridSpan layoutGridSpan14 = new LayoutGridSpan();
            layoutGridSpan14.setCount(1);
            Pair pairM122991a14 = TuplesKt.m122991a("medium", layoutGridSpan14);
            LayoutGridSpan layoutGridSpan15 = new LayoutGridSpan();
            layoutGridSpan15.setCount(1);
            Pair pairM122991a15 = TuplesKt.m122991a("large", layoutGridSpan15);
            LayoutGridSpan layoutGridSpan16 = new LayoutGridSpan();
            layoutGridSpan16.setCount(1);
            layoutGridItemElement4.setColSpan(C41077t.m123594n(pairM122991a13, pairM122991a14, pairM122991a15, TuplesKt.m122991a("extra_large", layoutGridSpan16)));
            StackElement stackElement2 = new StackElement();
            stackElement2.setDir("horiz");
            stackElement2.setSpacing("spacing__3x");
            StackElement stackElement3 = new StackElement();
            stackElement3.setDir("horiz");
            stackElement3.setSpacing("spacing__1x");
            stackElement3.setAlignment("center");
            IconElement iconElement = new IconElement();
            iconElement.setIcon("icon__lob_hotels");
            iconElement.setSize("sizing__6x");
            TextElement textElement4 = new TextElement();
            textElement4.setAlign("");
            textElement4.setSize("font__size__200");
            TextNodeElement textNodeElement4 = new TextNodeElement();
            textNodeElement4.setText("1 booking");
            textElement4.setChildren(C41062e.m123518e(textNodeElement4));
            stackElement3.setChildren(C41063f.m123530q(iconElement, textElement4));
            StackElement stackElement4 = new StackElement();
            stackElement4.setDir("horiz");
            stackElement4.setSpacing("spacing__1x");
            stackElement4.setAlignment("center");
            IconElement iconElement2 = new IconElement();
            iconElement2.setIcon("icon__favorite");
            iconElement2.setSize("sizing__6x");
            TextElement textElement5 = new TextElement();
            textElement5.setAlign("");
            textElement5.setSize("font__size__200");
            TextNodeElement textNodeElement5 = new TextNodeElement();
            textNodeElement5.setText("2 saves");
            textElement5.setChildren(C41062e.m123518e(textNodeElement5));
            stackElement4.setChildren(C41063f.m123530q(iconElement2, textElement5));
            stackElement2.setChildren(C41063f.m123530q(stackElement3, stackElement4));
            layoutGridItemElement4.setChildren(C41062e.m123518e(stackElement2));
            LayoutGridItemElement layoutGridItemElement5 = new LayoutGridItemElement();
            LayoutGridSpan layoutGridSpan17 = new LayoutGridSpan();
            layoutGridSpan17.setCount(0);
            Pair pairM122991a16 = TuplesKt.m122991a("small", layoutGridSpan17);
            LayoutGridSpan layoutGridSpan18 = new LayoutGridSpan();
            layoutGridSpan18.setCount(0);
            Pair pairM122991a17 = TuplesKt.m122991a("medium", layoutGridSpan18);
            LayoutGridSpan layoutGridSpan19 = new LayoutGridSpan();
            layoutGridSpan19.setCount(1);
            Pair pairM122991a18 = TuplesKt.m122991a("large", layoutGridSpan19);
            LayoutGridSpan layoutGridSpan20 = new LayoutGridSpan();
            layoutGridSpan20.setCount(1);
            layoutGridItemElement5.setColSpan(C41077t.m123594n(pairM122991a16, pairM122991a17, pairM122991a18, TuplesKt.m122991a("extra_large", layoutGridSpan20)));
            ButtonElement buttonElement = new ButtonElement();
            buttonElement.setType("secondary");
            buttonElement.setSize("medium");
            TextNodeElement textNodeElement6 = new TextNodeElement();
            textNodeElement6.setText("See trip details");
            buttonElement.setChildren(C41062e.m123518e(textNodeElement6));
            layoutGridItemElement5.setChildren(C41062e.m123518e(buttonElement));
            layoutGridElement.setChildren(C41063f.m123530q(layoutGridItemElement, layoutGridItemElement2, layoutGridItemElement3, layoutGridItemElement4, layoutGridItemElement5));
            LayoutGridElement layoutGridElement2 = new LayoutGridElement();
            LayoutGridTrack layoutGridTrack5 = new LayoutGridTrack();
            layoutGridTrack5.setCount(1);
            Pair pairM122991a19 = TuplesKt.m122991a("small", layoutGridTrack5);
            LayoutGridTrack layoutGridTrack6 = new LayoutGridTrack();
            layoutGridTrack6.setCount(1);
            Pair pairM122991a20 = TuplesKt.m122991a("medium", layoutGridTrack6);
            LayoutGridTrack layoutGridTrack7 = new LayoutGridTrack();
            layoutGridTrack7.setCount(6);
            Pair pairM122991a21 = TuplesKt.m122991a("large", layoutGridTrack7);
            LayoutGridTrack layoutGridTrack8 = new LayoutGridTrack();
            layoutGridTrack8.setCount(6);
            layoutGridElement2.setColumns(C41077t.m123594n(pairM122991a19, pairM122991a20, pairM122991a21, TuplesKt.m122991a("extra_large", layoutGridTrack8)));
            LayoutGridItemElement layoutGridItemElement6 = new LayoutGridItemElement();
            LayoutGridSpan layoutGridSpan21 = new LayoutGridSpan();
            layoutGridSpan21.setCount(1);
            Pair pairM122991a22 = TuplesKt.m122991a("small", layoutGridSpan21);
            LayoutGridSpan layoutGridSpan22 = new LayoutGridSpan();
            layoutGridSpan22.setCount(4);
            Pair pairM122991a23 = TuplesKt.m122991a("large", layoutGridSpan22);
            LayoutGridSpan layoutGridSpan23 = new LayoutGridSpan();
            layoutGridSpan23.setCount(1);
            Pair pairM122991a24 = TuplesKt.m122991a("medium", layoutGridSpan23);
            LayoutGridSpan layoutGridSpan24 = new LayoutGridSpan();
            layoutGridSpan24.setCount(4);
            layoutGridItemElement6.setColSpan(C41077t.m123594n(pairM122991a22, pairM122991a23, pairM122991a24, TuplesKt.m122991a("extra_large", layoutGridSpan24)));
            ImageElement imageElement = new ImageElement();
            imageElement.setSrc("https://a.travel-assets.com/findyours-php/viewfinder/images/res70/90000/90838-London.jpg?impolicy=fcrop&w=800&h=450&p=1&q=high");
            imageElement.setAspectRatio("ratio21x9");
            layoutGridItemElement6.setChildren(C41062e.m123518e(imageElement));
            LayoutGridItemElement layoutGridItemElement7 = new LayoutGridItemElement();
            LayoutGridSpan layoutGridSpan25 = new LayoutGridSpan();
            layoutGridSpan25.setCount(1);
            Pair pairM122991a25 = TuplesKt.m122991a("small", layoutGridSpan25);
            LayoutGridSpan layoutGridSpan26 = new LayoutGridSpan();
            layoutGridSpan26.setCount(2);
            Pair pairM122991a26 = TuplesKt.m122991a("large", layoutGridSpan26);
            LayoutGridSpan layoutGridSpan27 = new LayoutGridSpan();
            layoutGridSpan27.setCount(1);
            Pair pairM122991a27 = TuplesKt.m122991a("medium", layoutGridSpan27);
            LayoutGridSpan layoutGridSpan28 = new LayoutGridSpan();
            layoutGridSpan28.setCount(2);
            layoutGridItemElement7.setColSpan(C41077t.m123594n(pairM122991a25, pairM122991a26, pairM122991a27, TuplesKt.m122991a("extra_large", layoutGridSpan28)));
            layoutGridItemElement7.setAlign("center");
            SpacingElement spacingElement = new SpacingElement();
            spacingElement.setPadding(C41077t.m123594n(TuplesKt.m122991a("inlinestart", "spacing__3x"), TuplesKt.m122991a("inlineend", "spacing__3x"), TuplesKt.m122991a("blockstart", "spacing__3x"), TuplesKt.m122991a("blockend", "spacing__3x")));
            spacingElement.setChildren(C41062e.m123518e(layoutGridElement));
            layoutGridItemElement7.setChildren(C41062e.m123518e(spacingElement));
            layoutGridElement2.setChildren(C41063f.m123530q(layoutGridItemElement6, layoutGridItemElement7));
            interfaceC3048a2 = interfaceC3048aMo12172C;
            MJLayoutGridViewKt.MJLayoutGridView(layoutGridElement2, null, interfaceC3048a2, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.storefront.mojo.adapterpreviews.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MJLayoutGridViewPreviewKt.LayoutGridPreview$lambda$66(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LayoutGridPreview$lambda$66(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        LayoutGridPreview(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
