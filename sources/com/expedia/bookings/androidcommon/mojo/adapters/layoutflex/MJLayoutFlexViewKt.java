package com.expedia.bookings.androidcommon.mojo.adapters.layoutflex;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.mojo.LayoutFlexConstants;
import com.expedia.bookings.androidcommon.mojo.MJRootViewKt;
import com.expedia.bookings.androidcommon.mojo.adapters.layoutflex.MJLayoutFlexViewKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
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

/* compiled from: MJLayoutFlexView.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expediagroup/ui/platform/mojo/protocol/model/LayoutFlexElement;", "model", "Lkotlin/Function1;", "", "", "onAction", "MJLayoutFlexView", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/LayoutFlexElement;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/c$b;", "getLayoutFlexHorizontalAlignment", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/LayoutFlexElement;)Landroidx/compose/ui/c$b;", "Landroidx/compose/ui/c$c;", "getLayoutFlexVerticalAlignment", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/LayoutFlexElement;)Landroidx/compose/ui/c$c;", "Landroidx/compose/foundation/layout/g$m;", "getLayoutFlexVerticalArrangement", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/LayoutFlexElement;)Landroidx/compose/foundation/layout/g$m;", "Landroidx/compose/foundation/layout/g$e;", "getLayoutFlexHorizontalArrangement", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/LayoutFlexElement;)Landroidx/compose/foundation/layout/g$e;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class MJLayoutFlexViewKt {
    public static final void MJLayoutFlexView(@NotNull final LayoutFlexElement model, final Function1<Object, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(model, "model");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1891546013);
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
                interfaceC3048aMo12172C.mo12271u(-79778002);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: z53.c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MJLayoutFlexViewKt.MJLayoutFlexView$lambda$1$lambda$0(obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1891546013, i16, -1, "com.expedia.bookings.androidcommon.mojo.adapters.layoutflex.MJLayoutFlexView (MJLayoutFlexView.kt:15)");
            }
            Modifier modifierM7569d = Intrinsics.m123810e(model.getBlockSize(), LayoutFlexConstants.BLOCK_SIZE_FULL) ? C2043r1.m7569d(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null) : C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            if (Intrinsics.m123810e(model.getDirection(), LayoutFlexConstants.DIR_VERTICAL)) {
                interfaceC3048aMo12172C.mo12271u(1822108520);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(getLayoutFlexVerticalArrangement(model), getLayoutFlexHorizontalAlignment(model), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7569d);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2044s c2044s = C2044s.f10280a;
                interfaceC3048aMo12172C.mo12271u(1592476608);
                for (Element element : model.getChildren()) {
                    Intrinsics.m123812g(element);
                    MJRootViewKt.MJElementView(element, function1, interfaceC3048aMo12172C, i16 & 112, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1822542272);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(getLayoutFlexHorizontalArrangement(model), getLayoutFlexVerticalAlignment(model), interfaceC3048aMo12172C, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7569d);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                interfaceC3048aMo12172C.mo12271u(1592491840);
                for (Element element2 : model.getChildren()) {
                    Intrinsics.m123812g(element2);
                    MJRootViewKt.MJElementView(element2, function1, interfaceC3048aMo12172C, i16 & 112, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: z53.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MJLayoutFlexViewKt.MJLayoutFlexView$lambda$4(model, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJLayoutFlexView$lambda$1$lambda$0(Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJLayoutFlexView$lambda$4(LayoutFlexElement layoutFlexElement, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        MJLayoutFlexView(layoutFlexElement, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    public static final InterfaceC3070c.b getLayoutFlexHorizontalAlignment(@NotNull LayoutFlexElement model) {
        Intrinsics.checkNotNullParameter(model, "model");
        String alignItems = model.getAlignItems();
        if (alignItems != null) {
            int iHashCode = alignItems.hashCode();
            if (iHashCode != -1364013995) {
                if (iHashCode == 100571 && alignItems.equals("end")) {
                    return InterfaceC3070c.INSTANCE.m12807j();
                }
            } else if (alignItems.equals("center")) {
                return InterfaceC3070c.INSTANCE.m12804g();
            }
        }
        return InterfaceC3070c.INSTANCE.m12808k();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @NotNull
    public static final C2008g.e getLayoutFlexHorizontalArrangement(@NotNull LayoutFlexElement model) {
        Intrinsics.checkNotNullParameter(model, "model");
        String justifyContent = model.getJustifyContent();
        if (justifyContent != null) {
            switch (justifyContent.hashCode()) {
                case -1364013995:
                    if (justifyContent.equals("center")) {
                        return C2008g.f10113a.m7421b();
                    }
                    break;
                case 100571:
                    if (justifyContent.equals("end")) {
                        return C2008g.f10113a.m7422c();
                    }
                    break;
                case 441309761:
                    if (justifyContent.equals(LayoutFlexConstants.ARRANGE_SPACE_BETWEEN)) {
                        return C2008g.f10113a.m7424e();
                    }
                    break;
                case 1937124468:
                    if (justifyContent.equals(LayoutFlexConstants.ARRANGE_SPACE_AROUND)) {
                        return C2008g.f10113a.m7423d();
                    }
                    break;
            }
        }
        return C2008g.f10113a.m7426g();
    }

    @NotNull
    public static final InterfaceC3070c.c getLayoutFlexVerticalAlignment(@NotNull LayoutFlexElement model) {
        Intrinsics.checkNotNullParameter(model, "model");
        String alignItems = model.getAlignItems();
        if (alignItems != null) {
            int iHashCode = alignItems.hashCode();
            if (iHashCode != -1364013995) {
                if (iHashCode == 100571 && alignItems.equals("end")) {
                    return InterfaceC3070c.INSTANCE.m12798a();
                }
            } else if (alignItems.equals("center")) {
                return InterfaceC3070c.INSTANCE.m12806i();
            }
        }
        return InterfaceC3070c.INSTANCE.m12809l();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @NotNull
    public static final C2008g.m getLayoutFlexVerticalArrangement(@NotNull LayoutFlexElement model) {
        Intrinsics.checkNotNullParameter(model, "model");
        String justifyContent = model.getJustifyContent();
        if (justifyContent != null) {
            switch (justifyContent.hashCode()) {
                case -1364013995:
                    if (justifyContent.equals("center")) {
                        return C2008g.f10113a.m7421b();
                    }
                    break;
                case 100571:
                    if (justifyContent.equals("end")) {
                        return C2008g.f10113a.m7420a();
                    }
                    break;
                case 441309761:
                    if (justifyContent.equals(LayoutFlexConstants.ARRANGE_SPACE_BETWEEN)) {
                        return C2008g.f10113a.m7424e();
                    }
                    break;
                case 1937124468:
                    if (justifyContent.equals(LayoutFlexConstants.ARRANGE_SPACE_AROUND)) {
                        return C2008g.f10113a.m7423d();
                    }
                    break;
            }
        }
        return C2008g.f10113a.m7427h();
    }
}
