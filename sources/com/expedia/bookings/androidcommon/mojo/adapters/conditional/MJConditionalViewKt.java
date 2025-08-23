package com.expedia.bookings.androidcommon.mojo.adapters.conditional;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.mojo.MJRootViewKt;
import com.expedia.bookings.androidcommon.mojo.adapters.conditional.MJConditionalViewKt;
import com.expedia.bookings.androidcommon.mojo.adapters.localstate.ILocalStateContext;
import com.expedia.bookings.androidcommon.mojo.adapters.localstate.ILocalStateContextKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionalElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleRequest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: MJConditionalView.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a)\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a-\u0010\u0012\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expediagroup/ui/platform/mojo/protocol/model/ConditionArgument;", "argument", "", "", ModuleRequest.JSON_PROPERTY_LOCAL_STATE, "evaluateArgument", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/ConditionArgument;Ljava/util/Map;)Ljava/lang/String;", "Lcom/expediagroup/ui/platform/mojo/protocol/model/Condition;", ConditionalElement.JSON_PROPERTY_CONDITION, "", "useCondition", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/Condition;Ljava/util/Map;)Z", "Lcom/expediagroup/ui/platform/mojo/protocol/model/ConditionalElement;", "model", "Lkotlin/Function1;", "", "", "onAction", "MJConditionalView", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/ConditionalElement;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class MJConditionalViewKt {
    public static final void MJConditionalView(@NotNull final ConditionalElement model, final Function1<Object, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(model, "model");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1308392869);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(model) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(191953508);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: w53.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MJConditionalViewKt.MJConditionalView$lambda$2$lambda$1(obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            final Function1<Object, Unit> function12 = function1;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1308392869, i16, -1, "com.expedia.bookings.androidcommon.mojo.adapters.conditional.MJConditionalView (MJConditionalView.kt:34)");
            }
            ILocalStateContext iLocalStateContext = (ILocalStateContext) interfaceC3048aMo12172C.mo12231e(ILocalStateContextKt.getLocalStateContext());
            Condition condition = model.getCondition();
            if (condition != null ? useCondition(condition, iLocalStateContext.getProperties()) : false) {
                List<Element> children = model.getChildren();
                Intrinsics.checkNotNullExpressionValue(children, "getChildren(...)");
                MJRootViewKt.MJRootView(children, null, function12, interfaceC3048aMo12172C, (i16 << 3) & 896, 2);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: w53.b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MJConditionalViewKt.MJConditionalView$lambda$4(model, function12, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function1 = function12;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: w53.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MJConditionalViewKt.MJConditionalView$lambda$5(model, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJConditionalView$lambda$2$lambda$1(Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJConditionalView$lambda$4(ConditionalElement conditionalElement, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        MJConditionalView(conditionalElement, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJConditionalView$lambda$5(ConditionalElement conditionalElement, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        MJConditionalView(conditionalElement, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    public static final String evaluateArgument(@NotNull ConditionArgument argument, @NotNull Map<String, String> localState) {
        String value;
        Intrinsics.checkNotNullParameter(argument, "argument");
        Intrinsics.checkNotNullParameter(localState, "localState");
        String source = argument.getSource();
        int iHashCode = source.hashCode();
        if (iHashCode == 66907988) {
            return (source.equals("FIXED") && (value = argument.getValue()) != null) ? value : "";
        }
        if (iHashCode == 533934717 && source.equals("LOCAL_STATE")) {
            String identifier = argument.getIdentifier();
            if (identifier == null) {
                identifier = "";
            }
            String str = localState.get(identifier);
            return str == null ? "" : str;
        }
        return "";
    }

    public static final boolean useCondition(@NotNull Condition condition, @NotNull Map<String, String> localState) {
        List<ConditionArgument> arguments;
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(localState, "localState");
        String operation = condition.getOperation();
        if (operation != null && !StringsKt.m130339n0(operation) && (arguments = condition.getArguments()) != null && !arguments.isEmpty()) {
            List<ConditionArgument> arguments2 = condition.getArguments();
            Intrinsics.m123812g(arguments2);
            List<ConditionArgument> list = arguments2;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (ConditionArgument conditionArgument : list) {
                Intrinsics.m123812g(conditionArgument);
                arrayList.add(evaluateArgument(conditionArgument, localState));
            }
            String operation2 = condition.getOperation();
            if (operation2 != null && operation2.hashCode() == 2052813759 && operation2.equals("EQUALS") && arrayList.size() == 2) {
                return Intrinsics.m123810e(arrayList.get(0), arrayList.get(1));
            }
        }
        return false;
    }
}
