package com.expedia.bookings.storefront.mojo.adapterpreviews;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.mojo.adapters.stack.MJStackViewKt;
import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import com.expediagroup.p150ui.platform.mojo.protocol.model.StackElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MJStackElementPreview.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m122960d2 = {"", "MJStackElementPreview", "(Landroidx/compose/runtime/a;I)V", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class MJStackElementPreviewKt {
    @NoTestCoverageGenerated
    public static final void MJStackElementPreview(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1960414800);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1960414800, i14, -1, "com.expedia.bookings.storefront.mojo.adapterpreviews.MJStackElementPreview (MJStackElementPreview.kt:15)");
            }
            TextElement textElement = new TextElement();
            TextNodeElement textNodeElement = new TextNodeElement();
            textNodeElement.setText("I'm an MJText in a column");
            textElement.setChildren(C41062e.m123518e(textNodeElement));
            textElement.setWeight("bold");
            textElement.setColor("defaultTheme");
            textElement.setAlign("left");
            textElement.setSize("four");
            textElement.setDecoration(DevicePublicKeyStringDef.NONE);
            textElement.setMaxLines(1);
            TextElement textElement2 = new TextElement();
            TextNodeElement textNodeElement2 = new TextNodeElement();
            textNodeElement2.setText("I'm an MJText in a column");
            textElement2.setChildren(C41062e.m123518e(textNodeElement2));
            textElement2.setWeight("bold");
            textElement2.setColor("defaultTheme");
            textElement2.setAlign("left");
            textElement2.setSize("four");
            textElement2.setDecoration(DevicePublicKeyStringDef.NONE);
            textElement2.setMaxLines(1);
            TextElement textElement3 = new TextElement();
            textElement3.setWeight("bold");
            textElement3.setColor("defaultTheme");
            textElement3.setAlign("left");
            textElement3.setSize("four");
            textElement3.setDecoration(DevicePublicKeyStringDef.NONE);
            textElement3.setMaxLines(1);
            TextNodeElement textNodeElement3 = new TextNodeElement();
            textNodeElement3.setText("I'm an MJText in a column");
            textElement3.setChildren(C41062e.m123518e(textNodeElement3));
            StackElement stackElement = new StackElement();
            stackElement.setDir("vert");
            stackElement.setAlignment("leading");
            stackElement.setChildren(C41063f.m123530q(textElement, textElement2, textElement3));
            MJStackViewKt.MJStackView(stackElement, null, interfaceC3048aMo12172C, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.storefront.mojo.adapterpreviews.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MJStackElementPreviewKt.MJStackElementPreview$lambda$7(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJStackElementPreview$lambda$7(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        MJStackElementPreview(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
