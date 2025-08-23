package com.expedia.trips.template.block.catalog;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.C3274k;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.trips.provider.TripsTemplateBlockInputProvider;
import com.expedia.trips.provider.TripsTemplateBlockInputProviderKt;
import com.expedia.trips.provider.TripsTemplateErrorBoundaryProvider;
import com.expedia.trips.provider.TripsTemplateErrorBoundaryProviderKt;
import com.expedia.trips.provider.TripsTemplateLoadingStateProvider;
import com.expedia.trips.provider.TripsTemplateLoadingStateProviderKt;
import com.expedia.trips.template.block.TripsTemplateBlock;
import com.expedia.trips.template.block.TripsTemplateBlockType;
import com.expedia.trips.template.block.TripsTemplateContainerScope;
import com.expedia.trips.template.block.TripsTemplateContentKt;
import java.util.Iterator;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;
import uu2.C76493z;

/* compiled from: TripBookingConfirmationSheetBlock.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\nH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\u00020\r*\u00020\u00122\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/TripBookingConfirmationSheetBlock;", "Lcom/expedia/trips/template/block/TripsTemplateBlock;", "<init>", "()V", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ItemDetails;", "", "viewModelKey", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ItemDetails;)Ljava/lang/String;", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "Lcom/expedia/trips/template/block/TripsTemplateContainerScope;", "", "scope", "", "compose", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/trips/template/block/TripsTemplateContainerScope;Landroidx/compose/runtime/a;I)V", "prefetch", "(Lcom/expedia/bookings/data/template/TemplateComponent;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/foundation/layout/k;", "TripBookingConfirmationSheetBlock", "(Landroidx/compose/foundation/layout/k;Lcom/expedia/bookings/data/template/TemplateComponent;Landroidx/compose/runtime/a;I)V", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripBookingConfirmationSheetBlock extends TripsTemplateBlock {
    public static final int $stable = 0;

    @NotNull
    public static final TripBookingConfirmationSheetBlock INSTANCE = new TripBookingConfirmationSheetBlock();

    private TripBookingConfirmationSheetBlock() {
        super(TripsTemplateBlockType.TRIP_BOOKING_CONFIRMATION_SHEET.getType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TripBookingConfirmationSheetBlock$lambda$17(TripBookingConfirmationSheetBlock tripBookingConfirmationSheetBlock, InterfaceC2021k interfaceC2021k, TemplateComponent templateComponent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        tripBookingConfirmationSheetBlock.TripBookingConfirmationSheetBlock(interfaceC2021k, templateComponent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prefetch$lambda$10$lambda$9(Function2 function2, String str, TemplateComponent templateComponent) {
        function2.invoke(str, templateComponent);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prefetch$lambda$14$lambda$13(Function3 function3, String str, TemplateComponent templateComponent) {
        function3.invoke(Boolean.FALSE, str, templateComponent);
        return Unit.f159932a;
    }

    private final String viewModelKey(TripsViewArgs.ItemDetails itemDetails) {
        return getBlockId() + "_" + itemDetails.getTripViewId() + "_" + itemDetails.getItemId();
    }

    public final void TripBookingConfirmationSheetBlock(@NotNull final InterfaceC2021k interfaceC2021k, final TemplateComponent templateComponent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(interfaceC2021k, "<this>");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-789474024);
        if ((i14 & 48) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(templateComponent) ? 32 : 16) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 17) == 16 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-789474024, i15, -1, "com.expedia.trips.template.block.catalog.TripBookingConfirmationSheetBlock.TripBookingConfirmationSheetBlock (TripBookingConfirmationSheetBlock.kt:76)");
            }
            if (templateComponent != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2024l c2024l = C2024l.f10204a;
                TripsTemplateContentKt.TripsTemplateBlockContent(templateComponent, (TripsTemplateContainerScope<? extends Object>) null, interfaceC3048aMo12172C, (i15 >> 3) & 14, 2);
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.trips.template.block.catalog.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TripBookingConfirmationSheetBlock.TripBookingConfirmationSheetBlock$lambda$17(this.f55457d, interfaceC2021k, templateComponent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void compose(@NotNull TemplateComponent component, @NotNull TripsTemplateContainerScope<? extends Object> scope, InterfaceC3048a interfaceC3048a, int i14) {
        ?? next;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(scope, "scope");
        interfaceC3048a.mo12271u(-1086462005);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1086462005, i14, -1, "com.expedia.trips.template.block.catalog.TripBookingConfirmationSheetBlock.compose (TripBookingConfirmationSheetBlock.kt:28)");
        }
        interfaceC3048a.mo12271u(1725836851);
        Iterator it = ((TripsTemplateBlockInputProvider) interfaceC3048a.mo12231e(TripsTemplateBlockInputProviderKt.getLocalTripsTemplateBlockInputProvider())).getInputs().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = 0;
                break;
            } else {
                next = it.next();
                if (next instanceof TripsViewArgs.ItemDetails) {
                    break;
                }
            }
        }
        TripsViewArgs.ItemDetails itemDetails = next instanceof TripsViewArgs.ItemDetails ? next : null;
        if (itemDetails == null) {
            throw new IllegalArgumentException(("No input of type " + Reflection.m123839c(TripsViewArgs.ItemDetails.class) + " found.").toString());
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-1357363278);
        boolean zMo12268t = interfaceC3048a.mo12268t(itemDetails);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = INSTANCE.viewModelKey(itemDetails);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        String str = (String) objMo12199O;
        interfaceC3048a.mo12262r();
        Modifier modifierM15206a = C3519q2.m15206a(C3274k.m13892a(Modifier.INSTANCE, 1.0f), viewModelKey(itemDetails));
        InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
        int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
        InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
        C2024l c2024l = C2024l.f10204a;
        interfaceC3048a.mo12271u(-1725249095);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
        if (objMo12199O2 == companion2.m12453a()) {
            objMo12199O2 = new Function0() { // from class: com.expedia.trips.template.block.catalog.z
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.f159932a;
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        Function0 function0 = (Function0) objMo12199O2;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-1725247719);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (objMo12199O3 == companion2.m12453a()) {
            objMo12199O3 = new Function0() { // from class: com.expedia.trips.template.block.catalog.a0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.f159932a;
                }
            };
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        interfaceC3048a.mo12262r();
        C76493z.m239658e(null, str, null, function0, (Function0) objMo12199O3, interfaceC3048a, 27648, 5);
        interfaceC3048a.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void prefetch(@NotNull final TemplateComponent component, InterfaceC3048a interfaceC3048a, int i14) {
        Object next;
        Intrinsics.checkNotNullParameter(component, "component");
        interfaceC3048a.mo12271u(1440083997);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1440083997, i14, -1, "com.expedia.trips.template.block.catalog.TripBookingConfirmationSheetBlock.prefetch (TripBookingConfirmationSheetBlock.kt:46)");
        }
        interfaceC3048a.mo12271u(1725836851);
        Iterator<T> it = ((TripsTemplateBlockInputProvider) interfaceC3048a.mo12231e(TripsTemplateBlockInputProviderKt.getLocalTripsTemplateBlockInputProvider())).getInputs().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (next instanceof TripsViewArgs.ItemDetails) {
                    break;
                }
            }
        }
        TripsViewArgs.ItemDetails itemDetails = (TripsViewArgs.ItemDetails) (next instanceof TripsViewArgs.ItemDetails ? next : null);
        if (itemDetails == null) {
            throw new IllegalArgumentException(("No input of type " + Reflection.m123839c(TripsViewArgs.ItemDetails.class) + " found.").toString());
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-145181049);
        boolean zMo12268t = interfaceC3048a.mo12268t(itemDetails);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = itemDetails.getTripViewId();
            interfaceC3048a.mo12187I(objMo12199O);
        }
        String str = (String) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-145178589);
        boolean zMo12268t2 = interfaceC3048a.mo12268t(itemDetails);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = itemDetails.getItemId();
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        String str2 = (String) objMo12199O2;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-145176053);
        boolean zMo12268t3 = interfaceC3048a.mo12268t(itemDetails);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O3 = INSTANCE.viewModelKey(itemDetails);
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        final String str3 = (String) objMo12199O3;
        interfaceC3048a.mo12262r();
        ((TripsTemplateLoadingStateProvider) interfaceC3048a.mo12231e(TripsTemplateLoadingStateProviderKt.getLocalTripsTemplateLoadingStateProvider())).getLoadingStart().invoke(str3);
        final Function3<Boolean, String, TemplateComponent, Unit> onError = ((TripsTemplateErrorBoundaryProvider) interfaceC3048a.mo12231e(TripsTemplateErrorBoundaryProviderKt.getLocalTripsTemplateErrorBoundaryProvider())).getOnError();
        final Function2<String, TemplateComponent, Unit> onLoadingComplete = ((TripsTemplateLoadingStateProvider) interfaceC3048a.mo12231e(TripsTemplateLoadingStateProviderKt.getLocalTripsTemplateLoadingStateProvider())).getOnLoadingComplete();
        AbstractC46506w0 abstractC46506w0M146519c = AbstractC46506w0.INSTANCE.m146519c(str2);
        interfaceC3048a.mo12271u(-145159425);
        boolean zMo12268t4 = interfaceC3048a.mo12268t(onLoadingComplete) | interfaceC3048a.mo12268t(str3) | interfaceC3048a.mo12203Q(component);
        Object objMo12199O4 = interfaceC3048a.mo12199O();
        if (zMo12268t4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O4 = new Function0() { // from class: com.expedia.trips.template.block.catalog.v
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TripBookingConfirmationSheetBlock.prefetch$lambda$10$lambda$9(onLoadingComplete, str3, component);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O4);
        }
        Function0 function0 = (Function0) objMo12199O4;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-145157229);
        Object objMo12199O5 = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O5 == companion.m12453a()) {
            objMo12199O5 = new Function0() { // from class: com.expedia.trips.template.block.catalog.w
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.f159932a;
                }
            };
            interfaceC3048a.mo12187I(objMo12199O5);
        }
        Function0 function02 = (Function0) objMo12199O5;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-145156356);
        boolean zMo12268t5 = interfaceC3048a.mo12268t(onError) | interfaceC3048a.mo12268t(str3) | interfaceC3048a.mo12203Q(component);
        Object objMo12199O6 = interfaceC3048a.mo12199O();
        if (zMo12268t5 || objMo12199O6 == companion.m12453a()) {
            objMo12199O6 = new Function0() { // from class: com.expedia.trips.template.block.catalog.x
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TripBookingConfirmationSheetBlock.prefetch$lambda$14$lambda$13(onError, str3, component);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O6);
        }
        interfaceC3048a.mo12262r();
        C76493z.m239659f(null, str, abstractC46506w0M146519c, null, null, null, str3, function0, function02, (Function0) objMo12199O6, interfaceC3048a, 100663296, 57);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
