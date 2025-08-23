package com.expedia.trips.template.block.catalog;

import androidx.compose.p019ui.Modifier;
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
import com.expedia.trips.template.block.TripsTemplateBlock;
import com.expedia.trips.template.block.TripsTemplateBlockType;
import com.expedia.trips.template.block.TripsTemplateConfigExtensionsKt;
import com.expedia.trips.template.block.TripsTemplateContainerScope;
import hv2.C33153c;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.TripsNotAuthorizedInput;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import vq1.C78237t;

/* compiled from: TripNotAuthorizedBlock.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\nH\u0017¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/TripNotAuthorizedBlock;", "Lcom/expedia/trips/template/block/TripsTemplateBlock;", "<init>", "()V", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "Lmd0/ky3;", "toTripsNotAuthorizedInput", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;)Lmd0/ky3;", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "Lcom/expedia/trips/template/block/TripsTemplateContainerScope;", "", "scope", "", "compose", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/trips/template/block/TripsTemplateContainerScope;Landroidx/compose/runtime/a;I)V", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripNotAuthorizedBlock extends TripsTemplateBlock {
    public static final int $stable = 0;

    @NotNull
    public static final TripNotAuthorizedBlock INSTANCE = new TripNotAuthorizedBlock();

    private TripNotAuthorizedBlock() {
        super(TripsTemplateBlockType.TRIP_NOT_AUTHORIZED_BLOCK.getType());
    }

    private final TripsNotAuthorizedInput toTripsNotAuthorizedInput(TripsViewArgs tripsViewArgs) {
        if (tripsViewArgs instanceof TripsViewArgs.Overview) {
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            TripsViewArgs.Overview overview = (TripsViewArgs.Overview) tripsViewArgs;
            return new TripsNotAuthorizedInput(null, companion.m146519c(overview.getInviteId()), null, null, null, companion.m146518b(overview.getTripViewId()), 29, null);
        }
        if (!(tripsViewArgs instanceof TripsViewArgs.ItemDetails)) {
            return new TripsNotAuthorizedInput(null, null, null, null, null, null, 63, null);
        }
        AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
        TripsViewArgs.ItemDetails itemDetails = (TripsViewArgs.ItemDetails) tripsViewArgs;
        return new TripsNotAuthorizedInput(null, null, null, null, companion2.m146519c(itemDetails.getItemId()), companion2.m146518b(itemDetails.getTripViewId()), 15, null);
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void compose(@NotNull final TemplateComponent component, @NotNull TripsTemplateContainerScope<? extends Object> scope, InterfaceC3048a interfaceC3048a, int i14) {
        Object next;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(scope, "scope");
        interfaceC3048a.mo12271u(647727775);
        if (C3049b.m12463J()) {
            C3049b.m12472S(647727775, i14, -1, "com.expedia.trips.template.block.catalog.TripNotAuthorizedBlock.compose (TripNotAuthorizedBlock.kt:23)");
        }
        interfaceC3048a.mo12271u(1725836851);
        Iterator<T> it = ((TripsTemplateBlockInputProvider) interfaceC3048a.mo12231e(TripsTemplateBlockInputProviderKt.getLocalTripsTemplateBlockInputProvider())).getInputs().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (next instanceof TripsViewArgs) {
                    break;
                }
            }
        }
        TripsViewArgs tripsViewArgs = (TripsViewArgs) (next instanceof TripsViewArgs ? next : null);
        if (tripsViewArgs == null) {
            throw new IllegalArgumentException(("No input of type " + Reflection.m123839c(TripsViewArgs.class) + " found.").toString());
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-2036584590);
        boolean zMo12268t = interfaceC3048a.mo12268t(tripsViewArgs);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = INSTANCE.toTripsNotAuthorizedInput(tripsViewArgs);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        final Function3<Boolean, String, TemplateComponent, Unit> onError = ((TripsTemplateErrorBoundaryProvider) interfaceC3048a.mo12231e(TripsTemplateErrorBoundaryProviderKt.getLocalTripsTemplateErrorBoundaryProvider())).getOnError();
        C33153c.m98271b(null, (TripsNotAuthorizedInput) objMo12199O, null, null, null, false, C76975c.m241308e(-1314190296, true, new Function3<Throwable, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.trips.template.block.catalog.TripNotAuthorizedBlock.compose.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a2, Integer num) {
                invoke(th4, interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(Throwable unused$var$, InterfaceC3048a interfaceC3048a2, int i15) {
                Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1314190296, i15, -1, "com.expedia.trips.template.block.catalog.TripNotAuthorizedBlock.compose.<anonymous> (TripNotAuthorizedBlock.kt:35)");
                }
                onError.invoke(Boolean.valueOf(TripsTemplateConfigExtensionsKt.getRequired(component.getConfig())), TripNotAuthorizedBlock.INSTANCE.getBlockId(), component);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }, interfaceC3048a, 54), null, null, C3519q2.m15206a(C78237t.m245749c(Modifier.INSTANCE), "TripsNotAuthorized"), interfaceC3048a, 1572864, 445);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
