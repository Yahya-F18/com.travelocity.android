package com.expedia.bookings.storefront.mojo.adapterpreviews;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.mojo.adapters.icon.MJIconViewKt;
import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: MJIconElementPreview.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0003\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0002¨\u0006\u0004"}, m122960d2 = {"", "MJIconElementPreview", "(Landroidx/compose/runtime/a;I)V", "MJIconElementUnspecifiedColorPreview", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class MJIconElementPreviewKt {
    @NoTestCoverageGenerated
    public static final void MJIconElementPreview(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1768593452);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1768593452, i14, -1, "com.expedia.bookings.storefront.mojo.adapterpreviews.MJIconElementPreview (MJIconElementPreview.kt:13)");
            }
            IconElement iconElement = new IconElement();
            iconElement.setIcon("icon__fingerprint");
            iconElement.setSize("sizing__4x");
            iconElement.setColor("icon__spotlight__info__icon__fill_color");
            iconElement.setSpotlightColor("icon__spotlight__info__background_color");
            MJIconViewKt.MJIconView(iconElement, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.storefront.mojo.adapterpreviews.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MJIconElementPreviewKt.MJIconElementPreview$lambda$1(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJIconElementPreview$lambda$1(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        MJIconElementPreview(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NoTestCoverageGenerated
    public static final void MJIconElementUnspecifiedColorPreview(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(575101472);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(575101472, i14, -1, "com.expedia.bookings.storefront.mojo.adapterpreviews.MJIconElementUnspecifiedColorPreview (MJIconElementPreview.kt:31)");
            }
            IconElement iconElement = new IconElement();
            iconElement.setIcon("icon__fingerprint");
            iconElement.setSize("sizing__4x");
            iconElement.setSpotlightColor("icon__spotlight__info__background_color");
            MJIconViewKt.MJIconView(iconElement, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.storefront.mojo.adapterpreviews.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MJIconElementPreviewKt.MJIconElementUnspecifiedColorPreview$lambda$3(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJIconElementUnspecifiedColorPreview$lambda$3(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        MJIconElementUnspecifiedColorPreview(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
