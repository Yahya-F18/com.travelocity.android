package com.expedia.bookings.storefront.mojo.adapterpreviews;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.mojo.adapters.localstate.ILocalStateContextKt;
import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import com.expediagroup.p150ui.platform.mojo.protocol.model.BottomSheetElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ButtonElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStateScopeElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStateUpdateAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.StackElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.StateProperty;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: MJBottomSheetElementPreview.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"", "MJBottomSheetElementPreview", "(Landroidx/compose/runtime/a;I)V", "Lcom/expediagroup/ui/platform/mojo/protocol/model/StackElement;", "stack", "Lcom/expediagroup/ui/platform/mojo/protocol/model/BottomSheetElement;", "getBottomSheet", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/StackElement;)Lcom/expediagroup/ui/platform/mojo/protocol/model/BottomSheetElement;", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class MJBottomSheetElementPreviewKt {
    @NoTestCoverageGenerated
    public static final void MJBottomSheetElementPreview(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(316772472);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(316772472, i14, -1, "com.expedia.bookings.storefront.mojo.adapterpreviews.MJBottomSheetElementPreview (MJBottomSheetElementPreview.kt:21)");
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
            StackElement stackElement = new StackElement();
            stackElement.setDir("vert");
            stackElement.setAlignment("leading");
            stackElement.setChildren(C41063f.m123530q(textElement, textElement, textElement, textElement, textElement));
            LocalStateScopeElement localStateScopeElement = new LocalStateScopeElement();
            StateProperty stateProperty = new StateProperty();
            stateProperty.setName("greeting");
            stateProperty.setType("string");
            stateProperty.setValue("hello");
            localStateScopeElement.setProperties(C41062e.m123518e(stateProperty));
            localStateScopeElement.setChildren(C41062e.m123518e(getBottomSheet(stackElement)));
            ILocalStateContextKt.MJLocalStateScopeView(localStateScopeElement, null, ComposableSingletons$MJBottomSheetElementPreviewKt.INSTANCE.m279923getLambda1$project_travelocityRelease(), interfaceC3048aMo12172C, 384, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.storefront.mojo.adapterpreviews.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MJBottomSheetElementPreviewKt.MJBottomSheetElementPreview$lambda$5(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJBottomSheetElementPreview$lambda$5(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        MJBottomSheetElementPreview(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NoTestCoverageGenerated
    @NotNull
    public static final BottomSheetElement getBottomSheet(@NotNull StackElement stack) {
        Intrinsics.checkNotNullParameter(stack, "stack");
        BottomSheetElement bottomSheetElement = new BottomSheetElement();
        bottomSheetElement.setStyle("closeHorizontal");
        Condition condition = new Condition();
        condition.setOperation("EQUALS");
        ConditionArgument conditionArgument = new ConditionArgument();
        conditionArgument.setIdentifier("greeting");
        conditionArgument.setSource("FIXED");
        conditionArgument.setValue("bye");
        Unit unit = Unit.f159932a;
        ConditionArgument conditionArgument2 = new ConditionArgument();
        conditionArgument2.setSource("LOCAL_STATE");
        conditionArgument2.setIdentifier("greeting");
        condition.setArguments(C41063f.m123530q(conditionArgument, conditionArgument2));
        bottomSheetElement.setDisplayCondition(condition);
        ButtonElement buttonElement = new ButtonElement();
        buttonElement.setType("primary");
        buttonElement.setSize("medium");
        LocalStateUpdateAction localStateUpdateAction = new LocalStateUpdateAction();
        LocalStatePropertyMutation localStatePropertyMutation = new LocalStatePropertyMutation();
        localStatePropertyMutation.setOperation("SET");
        localStatePropertyMutation.setValue("bye");
        localStatePropertyMutation.setName("greeting");
        localStateUpdateAction.setProperties(C41062e.m123518e(localStatePropertyMutation));
        buttonElement.setAction(localStateUpdateAction);
        TextNodeElement textNodeElement = new TextNodeElement();
        textNodeElement.setText("Show");
        buttonElement.setChildren(C41062e.m123518e(textNodeElement));
        bottomSheetElement.setChildren(C41063f.m123530q(buttonElement, stack));
        return bottomSheetElement;
    }
}
