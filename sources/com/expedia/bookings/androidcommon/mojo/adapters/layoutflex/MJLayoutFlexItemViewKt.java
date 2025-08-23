package com.expedia.bookings.androidcommon.mojo.adapters.layoutflex;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.mojo.MJRootViewKt;
import com.expedia.bookings.androidcommon.mojo.adapters.layoutflex.MJLayoutFlexItemViewKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexItemElement;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: MJLayoutFlexItemView.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a-\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expediagroup/ui/platform/mojo/protocol/model/LayoutFlexItemElement;", "model", "Lkotlin/Function1;", "", "", "onAction", "MJLayoutFlexItemView", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/LayoutFlexItemElement;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class MJLayoutFlexItemViewKt {
    public static final void MJLayoutFlexItemView(@NotNull final LayoutFlexItemElement model, final Function1<Object, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(model, "model");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-79531158);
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
                interfaceC3048aMo12172C.mo12271u(1149345729);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: z53.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MJLayoutFlexItemViewKt.MJLayoutFlexItemView$lambda$1$lambda$0(obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            Function1<Object, Unit> function12 = function1;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-79531158, i16, -1, "com.expedia.bookings.androidcommon.mojo.adapters.layoutflex.MJLayoutFlexItemView (MJLayoutFlexItemView.kt:7)");
            }
            List<Element> children = model.getChildren();
            Intrinsics.checkNotNullExpressionValue(children, "getChildren(...)");
            MJRootViewKt.MJRootView(children, null, function12, interfaceC3048aMo12172C, (i16 << 3) & 896, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function1 = function12;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: z53.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MJLayoutFlexItemViewKt.MJLayoutFlexItemView$lambda$2(model, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJLayoutFlexItemView$lambda$1$lambda$0(Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJLayoutFlexItemView$lambda$2(LayoutFlexItemElement layoutFlexItemElement, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        MJLayoutFlexItemView(layoutFlexItemElement, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
