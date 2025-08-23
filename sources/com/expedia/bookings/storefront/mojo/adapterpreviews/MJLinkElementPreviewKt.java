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
import com.expedia.bookings.androidcommon.mojo.adapters.link.MJLinkElementKt;
import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LinkElement;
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

/* compiled from: MJLinkElementPreview.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m122960d2 = {"", "MJLinkElementPreview", "(Landroidx/compose/runtime/a;I)V", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class MJLinkElementPreviewKt {
    @NoTestCoverageGenerated
    public static final void MJLinkElementPreview(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1671983372);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1671983372, i14, -1, "com.expedia.bookings.storefront.mojo.adapterpreviews.MJLinkElementPreview (MJLinkElementPreview.kt:17)");
            }
            LinkElement linkElement = new LinkElement();
            linkElement.setSize("medium");
            TextNodeElement textNodeElement = new TextNodeElement();
            textNodeElement.setText("See more trips");
            Unit unit = Unit.f159932a;
            IconElement iconElement = new IconElement();
            iconElement.setIcon("icon__arrow_forward");
            linkElement.setChildren(C41063f.m123530q(textNodeElement, iconElement));
            LinkElement linkElement2 = new LinkElement();
            linkElement2.setSize("medium");
            IconElement iconElement2 = new IconElement();
            iconElement2.setIcon("icon__arrow_forward");
            TextNodeElement textNodeElement2 = new TextNodeElement();
            textNodeElement2.setText("See more trips");
            linkElement2.setChildren(C41063f.m123530q(iconElement2, textNodeElement2));
            LinkElement linkElement3 = new LinkElement();
            linkElement3.setSize("medium");
            IconElement iconElement3 = new IconElement();
            iconElement3.setIcon("icon__arrow_forward");
            linkElement3.setChildren(C41062e.m123518e(iconElement3));
            LinkElement linkElement4 = new LinkElement();
            linkElement4.setSize("medium");
            TextNodeElement textNodeElement3 = new TextNodeElement();
            textNodeElement3.setText("See more trips");
            linkElement4.setChildren(C41062e.m123518e(textNodeElement3));
            Modifier modifierM6778d = C1882e.m6778d(Modifier.INSTANCE, Color.INSTANCE.m13139i(), null, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            MJLinkElementKt.MJLinkElement(linkElement, null, interfaceC3048aMo12172C, 0, 2);
            MJLinkElementKt.MJLinkElement(linkElement2, null, interfaceC3048aMo12172C, 0, 2);
            MJLinkElementKt.MJLinkElement(linkElement3, null, interfaceC3048aMo12172C, 0, 2);
            MJLinkElementKt.MJLinkElement(linkElement4, null, interfaceC3048aMo12172C, 0, 2);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.storefront.mojo.adapterpreviews.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MJLinkElementPreviewKt.MJLinkElementPreview$lambda$11(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJLinkElementPreview$lambda$11(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        MJLinkElementPreview(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
