package l22;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import gb3.C29275d;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import nd3.EGDSToolBarAttributes;
import nd3.EGDSToolBarNavigationItem;
import nd3.EGDSToolBarTitleItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightAncillaryPage.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0007\u001a\u00020\u0006*\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Ll22/s;", "toolbarData", "", "b", "(Ll22/s;Landroidx/compose/runtime/a;I)V", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "Lnd3/t;", "d", "(Lcom/bex/graphqlmodels/egds/fragment/Icon;)Lnd3/t;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l22.r */
/* loaded from: classes19.dex */
public final class C42805r {
    /* renamed from: b */
    public static final void m135018b(@NotNull final FlightAncillaryToolbarData toolbarData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String strName;
        Intrinsics.checkNotNullParameter(toolbarData, "toolbarData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-453762072);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(toolbarData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-453762072, i15, -1, "com.eg.shareduicomponents.flights.ancillary.FlightAncillaryToolbar (FlightAncillaryPage.kt:44)");
            }
            EnumC54975x enumC54975x = EnumC54975x.f217496e;
            EGDSToolBarTitleItem eGDSToolBarTitleItem = new EGDSToolBarTitleItem(toolbarData.getHeaderTitle(), null, null, 6, null);
            EnumC54971t enumC54971tM135020d = m135020d(toolbarData.getIcon());
            Icon icon = toolbarData.getIcon();
            if (icon == null || (strName = icon.getDescription()) == null) {
                strName = m135020d(toolbarData.getIcon()).name();
            }
            C29275d.m87111b(new EGDSToolBarAttributes(enumC54975x, new EGDSToolBarNavigationItem(enumC54971tM135020d, null, true, strName, toolbarData.m135024d(), 2, null), eGDSToolBarTitleItem, C41063f.m123527n()), C3519q2.m15206a(Modifier.INSTANCE, "Ancillary Toolbar"), null, interfaceC3048aMo12172C, 48, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l22.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42805r.m135019c(toolbarData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m135019c(FlightAncillaryToolbarData flightAncillaryToolbarData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m135018b(flightAncillaryToolbarData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @NotNull
    /* renamed from: d */
    public static final EnumC54971t m135020d(Icon icon) {
        String id4 = icon != null ? icon.getId() : null;
        if (id4 != null) {
            switch (id4.hashCode()) {
                case -1730123939:
                    if (id4.equals("arrow_back")) {
                        return EnumC54971t.f217475e;
                    }
                    break;
                case -437679074:
                    if (id4.equals("expand_less")) {
                        return EnumC54971t.f217477g;
                    }
                    break;
                case -437639718:
                    if (id4.equals("expand_more")) {
                        return EnumC54971t.f217478h;
                    }
                    break;
                case 94756344:
                    if (id4.equals("close")) {
                        return EnumC54971t.f217476f;
                    }
                    break;
            }
        }
        return EnumC54971t.f217476f;
    }
}
