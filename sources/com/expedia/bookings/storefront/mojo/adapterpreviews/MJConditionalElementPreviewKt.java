package com.expedia.bookings.storefront.mojo.adapterpreviews;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.mojo.adapters.localstate.ILocalStateContextKt;
import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ButtonElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionalElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStateScopeElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStateUpdateAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.StackElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.StateProperty;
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
import org.jetbrains.annotations.NotNull;

/* compiled from: MJConditionalElementPreview.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u000f\u0010\u0006\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0005¨\u0006\u0007"}, m122960d2 = {"", "MJConditionalElementPreview", "(Landroidx/compose/runtime/a;I)V", "Lcom/expediagroup/ui/platform/mojo/protocol/model/ConditionalElement;", "generateValidConditionalElement", "()Lcom/expediagroup/ui/platform/mojo/protocol/model/ConditionalElement;", "generateInvalidConditionalElement", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class MJConditionalElementPreviewKt {
    @NoTestCoverageGenerated
    public static final void MJConditionalElementPreview(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1537178668);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1537178668, i14, -1, "com.expedia.bookings.storefront.mojo.adapterpreviews.MJConditionalElementPreview (MJConditionalElementPreview.kt:21)");
            }
            ConditionalElement conditionalElementGenerateValidConditionalElement = generateValidConditionalElement();
            ConditionalElement conditionalElementGenerateInvalidConditionalElement = generateInvalidConditionalElement();
            StackElement stackElement = new StackElement();
            stackElement.setDir("vert");
            ButtonElement buttonElement = new ButtonElement();
            buttonElement.setType("primary");
            LocalStateUpdateAction localStateUpdateAction = new LocalStateUpdateAction();
            LocalStatePropertyMutation localStatePropertyMutation = new LocalStatePropertyMutation();
            localStatePropertyMutation.setName("hey");
            localStatePropertyMutation.setType("string");
            localStatePropertyMutation.setValue("here");
            localStatePropertyMutation.setOperation("SET");
            localStateUpdateAction.setProperties(C41062e.m123518e(localStatePropertyMutation));
            buttonElement.setAction(localStateUpdateAction);
            TextNodeElement textNodeElement = new TextNodeElement();
            textNodeElement.setText("testText");
            buttonElement.setChildren(C41062e.m123518e(textNodeElement));
            Unit unit = Unit.f159932a;
            stackElement.setChildren(C41063f.m123530q(buttonElement, conditionalElementGenerateValidConditionalElement, conditionalElementGenerateInvalidConditionalElement));
            LocalStateScopeElement localStateScopeElement = new LocalStateScopeElement();
            StateProperty stateProperty = new StateProperty();
            stateProperty.setName("hey");
            stateProperty.setType("string");
            stateProperty.setValue("there");
            localStateScopeElement.setProperties(C41062e.m123518e(stateProperty));
            localStateScopeElement.setChildren(C41062e.m123518e(stackElement));
            ILocalStateContextKt.MJLocalStateScopeView(localStateScopeElement, null, null, interfaceC3048aMo12172C, 0, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.storefront.mojo.adapterpreviews.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MJConditionalElementPreviewKt.MJConditionalElementPreview$lambda$7(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJConditionalElementPreview$lambda$7(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        MJConditionalElementPreview(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NoTestCoverageGenerated
    @NotNull
    public static final ConditionalElement generateInvalidConditionalElement() {
        ConditionalElement conditionalElement = new ConditionalElement();
        Condition condition = new Condition();
        ConditionArgument conditionArgument = new ConditionArgument();
        conditionArgument.setIdentifier("hey");
        conditionArgument.setSource("LOCAL_STATE");
        Unit unit = Unit.f159932a;
        ConditionArgument conditionArgument2 = new ConditionArgument();
        conditionArgument2.setIdentifier("hey");
        conditionArgument2.setSource("FIXED");
        conditionArgument2.setValue("here");
        condition.setArguments(C41063f.m123530q(conditionArgument, conditionArgument2));
        condition.setOperation("EQUALS");
        conditionalElement.setCondition(condition);
        TextElement textElement = new TextElement();
        TextNodeElement textNodeElement = new TextNodeElement();
        textNodeElement.setText("I'm a conditional Text that is not shown");
        textElement.setChildren(C41062e.m123518e(textNodeElement));
        textElement.setWeight("bold");
        conditionalElement.setChildren(C41062e.m123518e(textElement));
        return conditionalElement;
    }

    @NoTestCoverageGenerated
    @NotNull
    public static final ConditionalElement generateValidConditionalElement() {
        ConditionalElement conditionalElement = new ConditionalElement();
        Condition condition = new Condition();
        ConditionArgument conditionArgument = new ConditionArgument();
        conditionArgument.setIdentifier("hey");
        conditionArgument.setSource("LOCAL_STATE");
        Unit unit = Unit.f159932a;
        ConditionArgument conditionArgument2 = new ConditionArgument();
        conditionArgument2.setIdentifier("hey");
        conditionArgument2.setSource("FIXED");
        conditionArgument2.setValue("there");
        condition.setArguments(C41063f.m123530q(conditionArgument, conditionArgument2));
        condition.setOperation("EQUALS");
        conditionalElement.setCondition(condition);
        TextElement textElement = new TextElement();
        TextNodeElement textNodeElement = new TextNodeElement();
        textNodeElement.setText("I'm a conditional Text");
        textElement.setChildren(C41062e.m123518e(textNodeElement));
        textElement.setWeight("bold");
        conditionalElement.setChildren(C41062e.m123518e(textElement));
        return conditionalElement;
    }
}
