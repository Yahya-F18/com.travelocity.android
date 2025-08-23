package com.expedia.bookings.storefront.mojo.adapterpreviews;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.mojo.adapters.list.MJListElementKt;
import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListItemElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: MJListElementPreview.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0003\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0002\u001a\u000f\u0010\u0005\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0002\u001a\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expediagroup/ui/platform/mojo/protocol/model/ListElement;", "createBulletedList", "()Lcom/expediagroup/ui/platform/mojo/protocol/model/ListElement;", "createOrderedList", "createNestedList", "createNumberedList", "", "MJListElementPreview", "(Landroidx/compose/runtime/a;I)V", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class MJListElementPreviewKt {
    @NoTestCoverageGenerated
    public static final void MJListElementPreview(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1821974668);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1821974668, i14, -1, "com.expedia.bookings.storefront.mojo.adapterpreviews.MJListElementPreview (MJListElementPreview.kt:156)");
            }
            ListElement listElementCreateBulletedList = createBulletedList();
            ListElement listElementCreateOrderedList = createOrderedList();
            ListElement listElementCreateNestedList = createNestedList();
            ListElement listElementCreateNumberedList = createNumberedList();
            Modifier modifierM6778d = C1882e.m6778d(Modifier.INSTANCE, Color.INSTANCE.m13139i(), null, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C42759h.m134762p(20)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6778d);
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
            MJListElementKt.MJListElement(listElementCreateBulletedList, null, interfaceC3048aMo12172C, 0, 2);
            MJListElementKt.MJListElement(listElementCreateOrderedList, null, interfaceC3048aMo12172C, 0, 2);
            MJListElementKt.MJListElement(listElementCreateNestedList, null, interfaceC3048aMo12172C, 0, 2);
            MJListElementKt.MJListElement(listElementCreateNumberedList, null, interfaceC3048aMo12172C, 0, 2);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.storefront.mojo.adapterpreviews.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MJListElementPreviewKt.MJListElementPreview$lambda$42(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJListElementPreview$lambda$42(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        MJListElementPreview(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NoTestCoverageGenerated
    @NotNull
    public static final ListElement createBulletedList() {
        ListElement listElement = new ListElement();
        ListItemElement listItemElement = new ListItemElement();
        TextElement textElement = new TextElement();
        TextNodeElement textNodeElement = new TextNodeElement();
        textNodeElement.setText("Item 1");
        textElement.setChildren(C41062e.m123518e(textNodeElement));
        textElement.setWeight("bold");
        listItemElement.setChildren(C41062e.m123518e(textElement));
        Unit unit = Unit.f159932a;
        ListItemElement listItemElement2 = new ListItemElement();
        TextElement textElement2 = new TextElement();
        TextNodeElement textNodeElement2 = new TextNodeElement();
        textNodeElement2.setText("Item 2");
        textElement2.setChildren(C41062e.m123518e(textNodeElement2));
        textElement2.setWeight("bold");
        listItemElement2.setChildren(C41062e.m123518e(textElement2));
        ListItemElement listItemElement3 = new ListItemElement();
        TextElement textElement3 = new TextElement();
        TextNodeElement textNodeElement3 = new TextNodeElement();
        textNodeElement3.setText("Item 3");
        textElement3.setChildren(C41062e.m123518e(textNodeElement3));
        textElement3.setWeight("bold");
        listItemElement3.setChildren(C41062e.m123518e(textElement3));
        listElement.setChildren(C41063f.m123530q(listItemElement, listItemElement2, listItemElement3));
        return listElement;
    }

    @NoTestCoverageGenerated
    @NotNull
    public static final ListElement createNestedList() {
        ListElement listElement = new ListElement();
        ListItemElement listItemElement = new ListItemElement();
        TextElement textElement = new TextElement();
        TextNodeElement textNodeElement = new TextNodeElement();
        textNodeElement.setText("Item 1");
        textElement.setChildren(C41062e.m123518e(textNodeElement));
        textElement.setWeight("bold");
        listItemElement.setChildren(C41062e.m123518e(textElement));
        Unit unit = Unit.f159932a;
        ListElement listElement2 = new ListElement();
        listElement2.setType("no-bullet");
        ListItemElement listItemElement2 = new ListItemElement();
        TextElement textElement2 = new TextElement();
        TextNodeElement textNodeElement2 = new TextNodeElement();
        textNodeElement2.setText("Item 2");
        textElement2.setChildren(C41062e.m123518e(textNodeElement2));
        textElement2.setWeight("bold");
        listItemElement2.setChildren(C41062e.m123518e(textElement2));
        ListItemElement listItemElement3 = new ListItemElement();
        TextElement textElement3 = new TextElement();
        TextNodeElement textNodeElement3 = new TextNodeElement();
        textNodeElement3.setText("Item 3");
        textElement3.setChildren(C41062e.m123518e(textNodeElement3));
        textElement3.setWeight("bold");
        listItemElement3.setChildren(C41062e.m123518e(textElement3));
        listElement2.setChildren(C41063f.m123530q(listItemElement2, listItemElement3));
        listElement.setChildren(C41063f.m123530q(listItemElement, listElement2));
        return listElement;
    }

    @NoTestCoverageGenerated
    @NotNull
    public static final ListElement createNumberedList() {
        ListElement listElement = new ListElement();
        listElement.setType("tiered-number");
        ListItemElement listItemElement = new ListItemElement();
        TextElement textElement = new TextElement();
        TextNodeElement textNodeElement = new TextNodeElement();
        textNodeElement.setText("Item 1");
        textElement.setChildren(C41062e.m123518e(textNodeElement));
        textElement.setWeight("bold");
        listItemElement.setChildren(C41062e.m123518e(textElement));
        Unit unit = Unit.f159932a;
        ListItemElement listItemElement2 = new ListItemElement();
        TextElement textElement2 = new TextElement();
        TextNodeElement textNodeElement2 = new TextNodeElement();
        textNodeElement2.setText("Item 2");
        textElement2.setChildren(C41062e.m123518e(textNodeElement2));
        textElement2.setWeight("bold");
        listItemElement2.setChildren(C41062e.m123518e(textElement2));
        ListItemElement listItemElement3 = new ListItemElement();
        TextElement textElement3 = new TextElement();
        TextNodeElement textNodeElement3 = new TextNodeElement();
        textNodeElement3.setText("Item 3");
        textElement3.setChildren(C41062e.m123518e(textNodeElement3));
        textElement3.setWeight("bold");
        listItemElement3.setChildren(C41062e.m123518e(textElement3));
        listElement.setChildren(C41063f.m123530q(listItemElement, listItemElement2, listItemElement3));
        return listElement;
    }

    @NoTestCoverageGenerated
    @NotNull
    public static final ListElement createOrderedList() {
        ListElement listElement = new ListElement();
        listElement.setType("ordered");
        ListItemElement listItemElement = new ListItemElement();
        TextElement textElement = new TextElement();
        TextNodeElement textNodeElement = new TextNodeElement();
        textNodeElement.setText("Item 1");
        textElement.setChildren(C41062e.m123518e(textNodeElement));
        textElement.setWeight("bold");
        listItemElement.setChildren(C41062e.m123518e(textElement));
        Unit unit = Unit.f159932a;
        ListItemElement listItemElement2 = new ListItemElement();
        TextElement textElement2 = new TextElement();
        TextNodeElement textNodeElement2 = new TextNodeElement();
        textNodeElement2.setText("Item 2");
        textElement2.setChildren(C41062e.m123518e(textNodeElement2));
        textElement2.setWeight("bold");
        listItemElement2.setChildren(C41062e.m123518e(textElement2));
        ListItemElement listItemElement3 = new ListItemElement();
        TextElement textElement3 = new TextElement();
        TextNodeElement textNodeElement3 = new TextNodeElement();
        textNodeElement3.setText("Item 3");
        textElement3.setChildren(C41062e.m123518e(textNodeElement3));
        textElement3.setWeight("bold");
        listItemElement3.setChildren(C41062e.m123518e(textElement3));
        listElement.setChildren(C41063f.m123530q(listItemElement, listItemElement2, listItemElement3));
        return listElement;
    }
}
