package com.expedia.bookings.androidcommon.mojo.adapters.tabs;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bb3.C6305f;
import com.expedia.bookings.androidcommon.action.MojoAction;
import com.expedia.bookings.androidcommon.mojo.MJRootViewKt;
import com.expedia.bookings.androidcommon.mojo.adapters.localstate.ILocalStateContext;
import com.expedia.bookings.androidcommon.mojo.adapters.tabs.MJTabsViewKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Action;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleRequest;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TabElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TabsElement;
import java.util.List;
import kd3.AbstractC40124b;
import kd3.EGDSTab;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MJTabsView.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a-\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001aK\u0010\u0011\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a/\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a'\u0010 \u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u0016H\u0002¢\u0006\u0004\b \u0010!\u001a\u001f\u0010\"\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\"\u0010\u001e\u001a\u001f\u0010#\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u0016H\u0002¢\u0006\u0004\b#\u0010\u001e¨\u0006$"}, m122960d2 = {"Lcom/expediagroup/ui/platform/mojo/protocol/model/TabsElement;", "model", "Lkotlin/Function1;", "", "", "onAction", "MJTabsView", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/TabsElement;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "Lcom/expediagroup/ui/platform/mojo/protocol/model/TabElement;", "tabs", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Ln0/f1;", "tabIndex", "Lcom/expedia/bookings/androidcommon/mojo/adapters/localstate/ILocalStateContext;", ModuleRequest.JSON_PROPERTY_LOCAL_STATE, "handleTabSelection", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;ILn0/f1;Lcom/expedia/bookings/androidcommon/mojo/adapters/localstate/ILocalStateContext;)V", "", "type", "backgroundColor", "", TabsElement.JSON_PROPERTY_DIVIDER, "alignment", "Lkd3/b;", "getTabStyle", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Lkd3/b;", "isSecondary", "getNaturalTabStyle", "(ZZ)Lkd3/b;", "isCentered", "getEqualWidthTabStyle", "(ZZZ)Lkd3/b;", "getSecondaryEqualWidthTabStyle", "getPrimaryEqualWidthTabStyle", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class MJTabsViewKt {

    /* compiled from: MJTabsView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.androidcommon.mojo.adapters.tabs.MJTabsViewKt$MJTabsView$2 */
    public static final class C104262 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ ILocalStateContext $localState;
        final /* synthetic */ Function1<Object, Unit> $onAction;
        final /* synthetic */ AbstractC40124b $style;
        final /* synthetic */ List<TabElement> $tabElements;
        final /* synthetic */ InterfaceC53434f1 $tabIndex;
        final /* synthetic */ List<EGDSTab> $tabsLabels;

        /* JADX WARN: Multi-variable type inference failed */
        public C104262(InterfaceC53434f1 interfaceC53434f1, AbstractC40124b abstractC40124b, List<EGDSTab> list, List<? extends TabElement> list2, Function1<Object, Unit> function1, ILocalStateContext iLocalStateContext) {
            this.$tabIndex = interfaceC53434f1;
            this.$style = abstractC40124b;
            this.$tabsLabels = list;
            this.$tabElements = list2;
            this.$onAction = function1;
            this.$localState = iLocalStateContext;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$1$lambda$0(List list, Function1 function1, InterfaceC53434f1 interfaceC53434f1, ILocalStateContext iLocalStateContext, int i14) {
            MJTabsViewKt.handleTabSelection(list, function1, i14, interfaceC53434f1, iLocalStateContext);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1516148053, i14, -1, "com.expedia.bookings.androidcommon.mojo.adapters.tabs.MJTabsView.<anonymous> (MJTabsView.kt:40)");
            }
            final InterfaceC53434f1 interfaceC53434f1 = this.$tabIndex;
            AbstractC40124b abstractC40124b = this.$style;
            List<EGDSTab> list = this.$tabsLabels;
            final List<TabElement> list2 = this.$tabElements;
            final Function1<Object, Unit> function1 = this.$onAction;
            final ILocalStateContext iLocalStateContext = this.$localState;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            int intValue = interfaceC53434f1.getIntValue();
            interfaceC3048a.mo12271u(1833885679);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(list2) | interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12203Q(iLocalStateContext);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.bookings.androidcommon.mojo.adapters.tabs.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MJTabsViewKt.C104262.invoke$lambda$3$lambda$1$lambda$0(list2, function1, interfaceC53434f1, iLocalStateContext, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C6305f.m27639c(abstractC40124b, list, intValue, null, 0.0f, (Function1) objMo12199O, interfaceC3048a, AbstractC40124b.f156101e, 24);
            interfaceC3048a.mo12271u(1833889809);
            List<Element> children = list2.get(interfaceC53434f1.getIntValue()).getChildren();
            Intrinsics.checkNotNullExpressionValue(children, "getChildren(...)");
            MJRootViewKt.MJRootView(children, null, function1, interfaceC3048a, 0, 2);
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010b A[EDGE_INSN: B:96:0x010b->B:65:0x010b BREAK  A[LOOP:1: B:59:0x00ec->B:64:0x0104], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0136 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void MJTabsView(@org.jetbrains.annotations.NotNull final com.expediagroup.p150ui.platform.mojo.protocol.model.TabsElement r21, kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.androidcommon.mojo.adapters.tabs.MJTabsViewKt.MJTabsView(com.expediagroup.ui.platform.mojo.protocol.model.TabsElement, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJTabsView$lambda$1$lambda$0(Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJTabsView$lambda$5(TabsElement tabsElement, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        MJTabsView(tabsElement, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    private static final AbstractC40124b getEqualWidthTabStyle(boolean z14, boolean z15, boolean z16) {
        return z14 ? getSecondaryEqualWidthTabStyle(z15, z16) : getPrimaryEqualWidthTabStyle(z15, z16);
    }

    private static final AbstractC40124b getNaturalTabStyle(boolean z14, boolean z15) {
        return (z14 && z15) ? AbstractC40124b.k.f156139f : (!z14 || z15) ? (z14 || !z15) ? AbstractC40124b.f.f156122f : AbstractC40124b.e.f156120f : AbstractC40124b.l.f156141f;
    }

    private static final AbstractC40124b getPrimaryEqualWidthTabStyle(boolean z14, boolean z15) {
        return (z15 && z14) ? AbstractC40124b.a.f156106f : (!z15 || z14) ? (z15 || !z14) ? AbstractC40124b.d.f156116f : AbstractC40124b.c.f156113f : AbstractC40124b.b.f156109f;
    }

    private static final AbstractC40124b getSecondaryEqualWidthTabStyle(boolean z14, boolean z15) {
        return (z15 && z14) ? AbstractC40124b.g.f156125f : (!z15 || z14) ? (z15 || !z14) ? AbstractC40124b.j.f156135f : AbstractC40124b.i.f156132f : AbstractC40124b.h.f156128f;
    }

    private static final AbstractC40124b getTabStyle(String str, String str2, boolean z14, String str3) {
        boolean zM123810e = Intrinsics.m123810e(str, "natural_width");
        boolean zM123810e2 = Intrinsics.m123810e(str2, "secondary");
        return zM123810e ? getNaturalTabStyle(zM123810e2, z14) : getEqualWidthTabStyle(zM123810e2, z14, Intrinsics.m123810e(str3, "centered"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleTabSelection(List<? extends TabElement> list, Function1<Object, Unit> function1, int i14, InterfaceC53434f1 interfaceC53434f1, ILocalStateContext iLocalStateContext) {
        Action onSelected = list.get(i14).getOnSelected();
        if (onSelected != null) {
            function1.invoke(new MojoAction(onSelected, null, null, iLocalStateContext, 6, null));
        }
        interfaceC53434f1.setIntValue(i14);
    }

    public static /* synthetic */ void handleTabSelection$default(List list, Function1 function1, int i14, InterfaceC53434f1 interfaceC53434f1, ILocalStateContext iLocalStateContext, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            function1 = new Function1() { // from class: com.expedia.bookings.androidcommon.mojo.adapters.tabs.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return MJTabsViewKt.handleTabSelection$lambda$6(obj2);
                }
            };
        }
        handleTabSelection(list, function1, i14, interfaceC53434f1, iLocalStateContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleTabSelection$lambda$6(Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }
}
