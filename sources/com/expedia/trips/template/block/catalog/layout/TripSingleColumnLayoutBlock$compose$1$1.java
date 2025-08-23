package com.expedia.trips.template.block.catalog.layout;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.trips.template.block.TripsTemplateBlockType;
import com.expedia.trips.template.block.catalog.TripAttachSavingsCollapsibleBannerBlockKt;
import com.expedia.trips.template.block.catalog.TripBookingConfirmationSheetBlock;
import com.expedia.trips.template.block.catalog.TripFloatingMapButtonBlockKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TripSingleColumnLayoutBlock.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripSingleColumnLayoutBlock$compose$1$1 implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ List<TemplateComponent> $mainContent;

    public TripSingleColumnLayoutBlock$compose$1$1(List<TemplateComponent> list) {
        this.$mainContent = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invoke$lambda$1$lambda$0(TemplateComponent templateComponent) {
        Intrinsics.checkNotNullParameter(templateComponent, "templateComponent");
        return Intrinsics.m123810e(templateComponent.getType(), TripsTemplateBlockType.TRIP_FLOATING_MAP_BUTTON_BLOCK.getType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invoke$lambda$3$lambda$2(TemplateComponent templateComponent) {
        Intrinsics.checkNotNullParameter(templateComponent, "templateComponent");
        return Intrinsics.m123810e(templateComponent.getType(), TripsTemplateBlockType.TRIP_ATTACH_SAVINGS_COLLAPSIBLE_BANNER.getType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invoke$lambda$5$lambda$4(TemplateComponent templateComponent) {
        Intrinsics.checkNotNullParameter(templateComponent, "templateComponent");
        return Intrinsics.m123810e(templateComponent.getType(), TripsTemplateBlockType.TRIP_BOOKING_CONFIRMATION_SHEET.getType());
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
        invoke(interfaceC2006f1, interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
        Object obj;
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
            interfaceC3048a.mo12256p();
            return;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1871526195, i14, -1, "com.expedia.trips.template.block.catalog.layout.TripSingleColumnLayoutBlock.compose.<anonymous>.<anonymous> (TripSingleColumnLayoutBlock.kt:74)");
        }
        interfaceC3048a.mo12271u(-1870435131);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.trips.template.block.catalog.layout.k
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(TripSingleColumnLayoutBlock$compose$1$1.invoke$lambda$1$lambda$0((TemplateComponent) obj2));
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function1 function1 = (Function1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-1870428275);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new Function1() { // from class: com.expedia.trips.template.block.catalog.layout.l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(TripSingleColumnLayoutBlock$compose$1$1.invoke$lambda$3$lambda$2((TemplateComponent) obj2));
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        Function1 function12 = (Function1) objMo12199O2;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-1870420986);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (objMo12199O3 == companion.m12453a()) {
            objMo12199O3 = new Function1() { // from class: com.expedia.trips.template.block.catalog.layout.m
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(TripSingleColumnLayoutBlock$compose$1$1.invoke$lambda$5$lambda$4((TemplateComponent) obj2));
                }
            };
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        Function1 function13 = (Function1) objMo12199O3;
        interfaceC3048a.mo12262r();
        Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "SingleColumnLayoutWithFloatingToolbar");
        List<TemplateComponent> list = this.$mainContent;
        InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
        int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
        C2024l c2024l = C2024l.f10204a;
        TripSingleColumnLayoutBlock tripSingleColumnLayoutBlock = TripSingleColumnLayoutBlock.INSTANCE;
        List<TemplateComponent> list2 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list2) {
            TemplateComponent templateComponent = (TemplateComponent) obj2;
            if (!((Boolean) function1.invoke(templateComponent)).booleanValue() && !((Boolean) function12.invoke(templateComponent)).booleanValue() && !((Boolean) function13.invoke(templateComponent)).booleanValue()) {
                arrayList.add(obj2);
            }
        }
        tripSingleColumnLayoutBlock.SingleColumnLayoutContent(arrayList, interfaceC3048a, 48);
        TripBookingConfirmationSheetBlock tripBookingConfirmationSheetBlock = TripBookingConfirmationSheetBlock.INSTANCE;
        Iterator<T> it4 = list2.iterator();
        while (true) {
            obj = null;
            if (it4.hasNext()) {
                next = it4.next();
                if (((Boolean) function13.invoke(next)).booleanValue()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        tripBookingConfirmationSheetBlock.TripBookingConfirmationSheetBlock(c2024l, (TemplateComponent) next, interfaceC3048a, 390);
        Iterator<T> it5 = list2.iterator();
        while (true) {
            if (it5.hasNext()) {
                next2 = it5.next();
                if (((Boolean) function1.invoke(next2)).booleanValue()) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        TripFloatingMapButtonBlockKt.FloatingMapButtonBlock(c2024l, (TemplateComponent) next2, interfaceC3048a, 6);
        Iterator<T> it6 = list2.iterator();
        while (true) {
            if (!it6.hasNext()) {
                break;
            }
            Object next3 = it6.next();
            if (((Boolean) function12.invoke(next3)).booleanValue()) {
                obj = next3;
                break;
            }
        }
        TripAttachSavingsCollapsibleBannerBlockKt.FloatingTripAttachSavingsCollapsibleBannerBlock(c2024l, (TemplateComponent) obj, interfaceC3048a, 6);
        TripSingleColumnLayoutBlock.INSTANCE.ShowLoadingSpinnerItineraryTab(interfaceC3048a, 6);
        interfaceC3048a.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
