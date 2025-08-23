package com.expedia.bookings.androidcommon.mojo.adapters.list;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.mojo.MJRootViewKt;
import com.expediagroup.egds.components.core.composables.C18412c0;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListItemElement;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import uc3.AbstractC75457i;
import uc3.AbstractC75458j;
import uc3.EGDSListAttributes;
import uc3.EGDSListItemComposable;

/* compiled from: MJListElement.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\t\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expediagroup/ui/platform/mojo/protocol/model/ListElement;", "model", "Lkotlin/Function1;", "", "", "onAction", "Luc3/j;", "getListStyle", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/ListElement;Lkotlin/jvm/functions/Function1;)Luc3/j;", "MJListElement", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/ListElement;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class MJListElementKt {
    public static final void MJListElement(@NotNull final ListElement model, final Function1<Object, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(model, "model");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1431496223);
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
                interfaceC3048aMo12172C.mo12271u(778484919);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.bookings.androidcommon.mojo.adapters.list.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MJListElementKt.MJListElement$lambda$2$lambda$1(obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1431496223, i16, -1, "com.expedia.bookings.androidcommon.mojo.adapters.list.MJListElement (MJListElement.kt:40)");
            }
            C18412c0.m45797c(new EGDSListAttributes(new AbstractC75457i.List2(false, 1, null), getListStyle(model, function1)), null, interfaceC3048aMo12172C, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.mojo.adapters.list.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MJListElementKt.MJListElement$lambda$3(model, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJListElement$lambda$2$lambda$1(Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJListElement$lambda$3(ListElement listElement, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        MJListElement(listElement, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    public static final AbstractC75458j getListStyle(@NotNull ListElement model, @NotNull final Function1<Object, Unit> onAction) {
        EGDSListItemComposable eGDSListItemComposable;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        List<Element> children = model.getChildren();
        Intrinsics.checkNotNullExpressionValue(children, "getChildren(...)");
        ArrayList arrayList = new ArrayList();
        for (final Element element : children) {
            if (element instanceof ListItemElement) {
                Boolean indent = model.getIndent();
                eGDSListItemComposable = new EGDSListItemComposable(indent != null ? indent.booleanValue() : true, C76975c.m241306c(-2071638705, true, new Function3<Float, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.mojo.adapters.list.MJListElementKt$getListStyle$items$1$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Float f14, InterfaceC3048a interfaceC3048a, Integer num) {
                        invoke(f14.floatValue(), interfaceC3048a, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(float f14, InterfaceC3048a interfaceC3048a, int i14) {
                        if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                            interfaceC3048a.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-2071638705, i14, -1, "com.expedia.bookings.androidcommon.mojo.adapters.list.getListStyle.<anonymous>.<anonymous> (MJListElement.kt:19)");
                        }
                        List<Element> children2 = ((ListItemElement) element).getChildren();
                        Intrinsics.checkNotNullExpressionValue(children2, "getChildren(...)");
                        MJRootViewKt.MJRootView(children2, null, onAction, interfaceC3048a, 0, 2);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }));
            } else {
                eGDSListItemComposable = null;
            }
            if (eGDSListItemComposable != null) {
                arrayList.add(eGDSListItemComposable);
            }
        }
        return !Intrinsics.m123810e(model.getBullet(), "no-bullet") ? new AbstractC75458j.a(arrayList) : Intrinsics.m123810e(model.getType(), "ordered") ? new AbstractC75458j.c(arrayList) : new AbstractC75458j.d(arrayList);
    }
}
