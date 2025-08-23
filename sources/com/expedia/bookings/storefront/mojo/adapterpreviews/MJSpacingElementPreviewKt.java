package com.expedia.bookings.storefront.mojo.adapterpreviews;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.mojo.adapters.spacing.MJSpacingViewKt;
import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import com.expediagroup.p150ui.platform.mojo.protocol.model.SpacingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.StackElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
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

/* compiled from: MJSpacingElementPreview.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m122960d2 = {"", "MJSpacingElementPreview", "(Landroidx/compose/runtime/a;I)V", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class MJSpacingElementPreviewKt {
    @NoTestCoverageGenerated
    public static final void MJSpacingElementPreview(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(992460314);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(992460314, i14, -1, "com.expedia.bookings.storefront.mojo.adapterpreviews.MJSpacingElementPreview (MJSpacingElementPreview.kt:16)");
            }
            TextElement textElement = new TextElement();
            textElement.setWeight("bold");
            textElement.setColor("defaultTheme");
            textElement.setAlign("left");
            textElement.setSize("four");
            textElement.setDecoration(DevicePublicKeyStringDef.NONE);
            textElement.setMaxLines(1);
            TextNodeElement textNodeElement = new TextNodeElement();
            textNodeElement.setText("I'm an MJText in a column");
            textElement.setChildren(C41062e.m123518e(textNodeElement));
            TextElement textElement2 = new TextElement();
            textElement2.setWeight("bold");
            textElement2.setColor("defaultTheme");
            textElement2.setAlign("left");
            textElement2.setSize("four");
            textElement2.setDecoration(DevicePublicKeyStringDef.NONE);
            textElement2.setMaxLines(1);
            TextNodeElement textNodeElement2 = new TextNodeElement();
            textNodeElement2.setText("I'm an MJText in a column");
            textElement2.setChildren(C41062e.m123518e(textNodeElement2));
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
            SpacingElement spacingElement = new SpacingElement();
            spacingElement.setPadding(C41077t.m123592l(TuplesKt.m122991a("blockStart", "sizing__15x"), TuplesKt.m122991a("blockEnd", "sizing__0x"), TuplesKt.m122991a("inlineStart", "sizing__9x"), TuplesKt.m122991a("inlineEnd", "sizing__5x")));
            spacingElement.setChildren(C41062e.m123518e(stackElement));
            MJSpacingViewKt.MJSpacingView(spacingElement, null, interfaceC3048aMo12172C, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.storefront.mojo.adapterpreviews.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MJSpacingElementPreviewKt.MJSpacingElementPreview$lambda$8(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJSpacingElementPreview$lambda$8(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        MJSpacingElementPreview(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
