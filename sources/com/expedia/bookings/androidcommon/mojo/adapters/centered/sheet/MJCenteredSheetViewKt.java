package com.expedia.bookings.androidcommon.mojo.adapters.centered.sheet;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import cd3.EnumC7989c;
import com.expedia.bookings.androidcommon.mojo.MJRootViewKt;
import com.expedia.bookings.androidcommon.mojo.adapters.conditional.MJConditionalViewKt;
import com.expedia.bookings.androidcommon.mojo.adapters.localstate.ILocalStateContext;
import com.expedia.bookings.androidcommon.mojo.adapters.localstate.ILocalStateContextKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Action;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CenteredSheetElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStateUpdateAction;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import za3.C87005e;

/* compiled from: MJCenteredSheetView.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a-\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expediagroup/ui/platform/mojo/protocol/model/CenteredSheetElement;", "model", "Lkotlin/Function1;", "", "", "onAction", "MJCenteredSheetView", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/CenteredSheetElement;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class MJCenteredSheetViewKt {
    public static final void MJCenteredSheetView(@NotNull final CenteredSheetElement model, final Function1<Object, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(model, "model");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-102658101);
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
                interfaceC3048aMo12172C.mo12271u(660271024);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.bookings.androidcommon.mojo.adapters.centered.sheet.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MJCenteredSheetViewKt.MJCenteredSheetView$lambda$1$lambda$0(obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-102658101, i16, -1, "com.expedia.bookings.androidcommon.mojo.adapters.centered.sheet.MJCenteredSheetView (MJCenteredSheetView.kt:16)");
            }
            final ILocalStateContext iLocalStateContext = (ILocalStateContext) interfaceC3048aMo12172C.mo12231e(ILocalStateContextKt.getLocalStateContext());
            Condition displayCondition = model.getDisplayCondition();
            boolean z14 = displayCondition != null && MJConditionalViewKt.useCondition(displayCondition, iLocalStateContext.getProperties());
            interfaceC3048aMo12172C.mo12271u(660278731);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(new AbstractC7990d.c(false, C76975c.m241306c(-1358727220, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.mojo.adapters.centered.sheet.MJCenteredSheetViewKt$MJCenteredSheetView$style$1$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i18) {
                        if ((i18 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-1358727220, i18, -1, "com.expedia.bookings.androidcommon.mojo.adapters.centered.sheet.MJCenteredSheetView.<anonymous>.<anonymous> (MJCenteredSheetView.kt:27)");
                        }
                        List<Element> children = model.getChildren();
                        Intrinsics.checkNotNullExpressionValue(children, "getChildren(...)");
                        MJRootViewKt.MJRootView(children, null, function1, interfaceC3048a2, 0, 2);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                })), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            if (z14) {
                EnumC7989c enumC7989c = EnumC7989c.f41017g;
                AbstractC7990d.c cVar = (AbstractC7990d.c) interfaceC53449i1.getValue();
                interfaceC3048aMo12172C.mo12271u(660290425);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(model) | interfaceC3048aMo12172C.mo12203Q(iLocalStateContext);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: com.expedia.bookings.androidcommon.mojo.adapters.centered.sheet.b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MJCenteredSheetViewKt.MJCenteredSheetView$lambda$5$lambda$4(model, iLocalStateContext);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C87005e.m273033a(cVar, null, false, enumC7989c, (Function0) objMo12199O3, interfaceC3048aMo12172C, AbstractC7990d.c.f41033d | 3072, 6);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.mojo.adapters.centered.sheet.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MJCenteredSheetViewKt.MJCenteredSheetView$lambda$6(model, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJCenteredSheetView$lambda$1$lambda$0(Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJCenteredSheetView$lambda$5$lambda$4(CenteredSheetElement centeredSheetElement, ILocalStateContext iLocalStateContext) {
        LocalStatePropertyMutation localStatePropertyMutation;
        if (centeredSheetElement.getDismissAction() != null) {
            Function1<List<? extends LocalStatePropertyMutation>, Unit> update = iLocalStateContext.getUpdate();
            Action dismissAction = centeredSheetElement.getDismissAction();
            Intrinsics.m123813h(dismissAction, "null cannot be cast to non-null type com.expediagroup.ui.platform.mojo.protocol.model.LocalStateUpdateAction");
            List<LocalStatePropertyMutation> properties = ((LocalStateUpdateAction) dismissAction).getProperties();
            if (properties == null || (localStatePropertyMutation = properties.get(0)) == null) {
                localStatePropertyMutation = new LocalStatePropertyMutation();
            }
            update.invoke(C41062e.m123518e(localStatePropertyMutation));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJCenteredSheetView$lambda$6(CenteredSheetElement centeredSheetElement, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        MJCenteredSheetView(centeredSheetElement, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
