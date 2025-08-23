package com.expedia.bookings.storefront.mojo.adapterpreviews;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.mojo.adapters.heading.MJHeadingScopeElementViewKt;
import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingScopeElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MJHeadingElementPreview.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m122960d2 = {"", "MJHeadingElementPreview", "(Landroidx/compose/runtime/a;I)V", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class MJHeadingElementPreviewKt {
    @NoTestCoverageGenerated
    public static final void MJHeadingElementPreview(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-340188452);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-340188452, i14, -1, "com.expedia.bookings.storefront.mojo.adapterpreviews.MJHeadingElementPreview (MJHeadingElementPreview.kt:13)");
            }
            HeadingScopeElement headingScopeElement = new HeadingScopeElement();
            headingScopeElement.setOverrideHeadingLevel(2);
            HeadingElement headingElement = new HeadingElement();
            TextNodeElement textNodeElement = new TextNodeElement();
            textNodeElement.setText("First heading");
            headingElement.setChildren(C41062e.m123518e(textNodeElement));
            Unit unit = Unit.f159932a;
            HeadingScopeElement headingScopeElement2 = new HeadingScopeElement();
            HeadingElement headingElement2 = new HeadingElement();
            TextNodeElement textNodeElement2 = new TextNodeElement();
            textNodeElement2.setText("Second heading");
            headingElement2.setChildren(C41062e.m123518e(textNodeElement2));
            HeadingScopeElement headingScopeElement3 = new HeadingScopeElement();
            HeadingElement headingElement3 = new HeadingElement();
            TextNodeElement textNodeElement3 = new TextNodeElement();
            textNodeElement3.setText("Third heading");
            headingElement3.setChildren(C41062e.m123518e(textNodeElement3));
            headingScopeElement3.setChildren(C41062e.m123518e(headingElement3));
            headingScopeElement2.setChildren(C41063f.m123530q(headingElement2, headingScopeElement3));
            headingScopeElement.setChildren(C41063f.m123530q(headingElement, headingScopeElement2));
            MJHeadingScopeElementViewKt.MJHeadingScopeElementView(headingScopeElement, null, interfaceC3048aMo12172C, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.storefront.mojo.adapterpreviews.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MJHeadingElementPreviewKt.MJHeadingElementPreview$lambda$9(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJHeadingElementPreview$lambda$9(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        MJHeadingElementPreview(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
