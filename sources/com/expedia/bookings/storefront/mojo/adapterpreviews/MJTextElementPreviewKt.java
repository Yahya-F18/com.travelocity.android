package com.expedia.bookings.storefront.mojo.adapterpreviews;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.mojo.adapters.text.MJTextViewKt;
import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MJTextElementPreview.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m122960d2 = {"", "MJTextElementPreview", "(Landroidx/compose/runtime/a;I)V", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class MJTextElementPreviewKt {
    @NoTestCoverageGenerated
    public static final void MJTextElementPreview(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1865493076);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1865493076, i14, -1, "com.expedia.bookings.storefront.mojo.adapterpreviews.MJTextElementPreview (MJTextElementPreview.kt:13)");
            }
            TextElement textElement = new TextElement();
            textElement.setWeight("regular");
            textElement.setColor("color__accent__6__900");
            textElement.setAlign("");
            textElement.setSize("font__size__300");
            textElement.setDecoration("");
            TextNodeElement textNodeElement = new TextNodeElement();
            textNodeElement.setText("Hello Mojo Bojo ");
            Unit unit = Unit.f159932a;
            TextNodeElement textNodeElement2 = new TextNodeElement();
            textNodeElement2.setText("oui");
            TextElement textElement2 = new TextElement();
            TextNodeElement textNodeElement3 = new TextNodeElement();
            textNodeElement3.setText(" allo");
            textElement2.setChildren(C41062e.m123518e(textNodeElement3));
            textElement2.setWeight("bold");
            IconElement iconElement = new IconElement();
            iconElement.setIcon("icon__add_a_photo");
            TextNodeElement textNodeElement4 = new TextNodeElement();
            textNodeElement4.setText(" oui lskjnfkjns skjdfkjsnf skjdfnkjn");
            textElement.children(C41063f.m123530q(textNodeElement, textNodeElement2, textElement2, iconElement, textNodeElement4));
            MJTextViewKt.MJTextView(textElement, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.storefront.mojo.adapterpreviews.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MJTextElementPreviewKt.MJTextElementPreview$lambda$7(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJTextElementPreview$lambda$7(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        MJTextElementPreview(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
