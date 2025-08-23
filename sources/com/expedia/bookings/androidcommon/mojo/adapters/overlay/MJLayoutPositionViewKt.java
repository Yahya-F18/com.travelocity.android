package com.expedia.bookings.androidcommon.mojo.adapters.overlay;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.mojo.MJRootViewKt;
import com.expedia.bookings.androidcommon.mojo.adapters.overlay.MJLayoutPositionViewKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutPositionElement;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: MJLayoutPositionView.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expediagroup/ui/platform/mojo/protocol/model/LayoutPositionElement;", "model", "Lkotlin/Function1;", "", "", "onAction", "MJLayoutPositionView", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/LayoutPositionElement;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/c;", "getAlignment", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/LayoutPositionElement;)Landroidx/compose/ui/c;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class MJLayoutPositionViewKt {
    public static final void MJLayoutPositionView(@NotNull final LayoutPositionElement model, final Function1<Object, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(model, "model");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1093604160);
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
                interfaceC3048aMo12172C.mo12271u(1618099129);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: d63.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MJLayoutPositionViewKt.MJLayoutPositionView$lambda$1$lambda$0(obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            Function1<Object, Unit> function12 = function1;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1093604160, i16, -1, "com.expedia.bookings.androidcommon.mojo.adapters.overlay.MJLayoutPositionView (MJLayoutPositionView.kt:13)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            InterfaceC3070c alignment = getAlignment(model);
            Integer blockAxisOffset = model.getBlockAxisOffset();
            int iIntValue = blockAxisOffset != null ? blockAxisOffset.intValue() : 0;
            Modifier modifierM7643d = C2066z0.m7643d(c2024l.mo7508d(companion, alignment), C42759h.m134762p(model.getInlineAxisOffset() != null ? r7.intValue() : 0), C42759h.m134762p(iIntValue));
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7643d);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            List<Element> children = model.getChildren();
            Intrinsics.checkNotNullExpressionValue(children, "getChildren(...)");
            MJRootViewKt.MJRootView(children, null, function12, interfaceC3048aMo12172C, (i16 << 3) & 896, 2);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function1 = function12;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: d63.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MJLayoutPositionViewKt.MJLayoutPositionView$lambda$4(model, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJLayoutPositionView$lambda$1$lambda$0(Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJLayoutPositionView$lambda$4(LayoutPositionElement layoutPositionElement, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        MJLayoutPositionView(layoutPositionElement, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    private static final InterfaceC3070c getAlignment(LayoutPositionElement layoutPositionElement) {
        String blockAxisAlignment = layoutPositionElement.getBlockAxisAlignment();
        if (blockAxisAlignment != null) {
            int iHashCode = blockAxisAlignment.hashCode();
            if (iHashCode != -1364013995) {
                if (iHashCode != 100571) {
                    if (iHashCode == 109757538 && blockAxisAlignment.equals("start")) {
                        String inlineAxisAlignment = layoutPositionElement.getInlineAxisAlignment();
                        if (inlineAxisAlignment != null) {
                            int iHashCode2 = inlineAxisAlignment.hashCode();
                            if (iHashCode2 != -1364013995) {
                                if (iHashCode2 != 100571) {
                                    if (iHashCode2 == 109757538 && inlineAxisAlignment.equals("start")) {
                                        return InterfaceC3070c.INSTANCE.m12812o();
                                    }
                                } else if (inlineAxisAlignment.equals("end")) {
                                    return InterfaceC3070c.INSTANCE.m12811n();
                                }
                            } else if (inlineAxisAlignment.equals("center")) {
                                return InterfaceC3070c.INSTANCE.m12810m();
                            }
                        }
                        return InterfaceC3070c.INSTANCE.m12812o();
                    }
                } else if (blockAxisAlignment.equals("end")) {
                    String inlineAxisAlignment2 = layoutPositionElement.getInlineAxisAlignment();
                    if (inlineAxisAlignment2 != null) {
                        int iHashCode3 = inlineAxisAlignment2.hashCode();
                        if (iHashCode3 != -1364013995) {
                            if (iHashCode3 != 100571) {
                                if (iHashCode3 == 109757538 && inlineAxisAlignment2.equals("start")) {
                                    return InterfaceC3070c.INSTANCE.m12801d();
                                }
                            } else if (inlineAxisAlignment2.equals("end")) {
                                return InterfaceC3070c.INSTANCE.m12800c();
                            }
                        } else if (inlineAxisAlignment2.equals("center")) {
                            return InterfaceC3070c.INSTANCE.m12799b();
                        }
                    }
                    return InterfaceC3070c.INSTANCE.m12801d();
                }
            } else if (blockAxisAlignment.equals("center")) {
                String inlineAxisAlignment3 = layoutPositionElement.getInlineAxisAlignment();
                if (inlineAxisAlignment3 != null) {
                    int iHashCode4 = inlineAxisAlignment3.hashCode();
                    if (iHashCode4 != -1364013995) {
                        if (iHashCode4 != 100571) {
                            if (iHashCode4 == 109757538 && inlineAxisAlignment3.equals("start")) {
                                return InterfaceC3070c.INSTANCE.m12805h();
                            }
                        } else if (inlineAxisAlignment3.equals("end")) {
                            return InterfaceC3070c.INSTANCE.m12803f();
                        }
                    } else if (inlineAxisAlignment3.equals("center")) {
                        return InterfaceC3070c.INSTANCE.m12802e();
                    }
                }
                return InterfaceC3070c.INSTANCE.m12805h();
            }
        }
        return InterfaceC3070c.INSTANCE.m12812o();
    }
}
