package com.expedia.trips.template.block.catalog;

import a03.InterfaceC0087n;
import androidx.compose.p019ui.Modifier;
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
import dt2.C23138o;
import java.util.Iterator;
import k40.SharedUIAndroid_TripsMultiItemPurchaseQuery;
import kotlin.C53493s2;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vq1.C78237t;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;

/* compiled from: TripAttachSavingsCollapsibleBannerBlock.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006H\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\f\u0010\rR\u0018\u0010\u0012\u001a\u00020\u000f*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/TripAttachSavingsCollapsibleBannerBlock;", "Lcom/expedia/trips/template/block/TripsTemplateBlock;", "<init>", "()V", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "Lcom/expedia/trips/template/block/TripsTemplateContainerScope;", "", "scope", "", "compose", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/trips/template/block/TripsTemplateContainerScope;Landroidx/compose/runtime/a;I)V", "prefetch", "(Lcom/expedia/bookings/data/template/TemplateComponent;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Overview;", "", "getViewModelKey", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Overview;)Ljava/lang/String;", "viewModelKey", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripAttachSavingsCollapsibleBannerBlock extends TripsTemplateBlock {
    public static final int $stable = 0;

    @NotNull
    public static final TripAttachSavingsCollapsibleBannerBlock INSTANCE = new TripAttachSavingsCollapsibleBannerBlock();

    private TripAttachSavingsCollapsibleBannerBlock() {
        super(TripsTemplateBlockType.TRIP_ATTACH_SAVINGS_COLLAPSIBLE_BANNER.getType());
    }

    private final String getViewModelKey(TripsViewArgs.Overview overview) {
        return getBlockId() + "_" + overview.getTripViewId();
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void compose(@NotNull TemplateComponent component, @NotNull TripsTemplateContainerScope<? extends Object> scope, InterfaceC3048a interfaceC3048a, int i14) {
        Object next;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(scope, "scope");
        interfaceC3048a.mo12271u(-899874707);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-899874707, i14, -1, "com.expedia.trips.template.block.catalog.TripAttachSavingsCollapsibleBannerBlock.compose (TripAttachSavingsCollapsibleBannerBlock.kt:36)");
        }
        interfaceC3048a.mo12271u(1725836851);
        Iterator<T> it = ((TripsTemplateBlockInputProvider) interfaceC3048a.mo12231e(TripsTemplateBlockInputProviderKt.getLocalTripsTemplateBlockInputProvider())).getInputs().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (next instanceof TripsViewArgs.Overview) {
                    break;
                }
            }
        }
        if (!(next instanceof TripsViewArgs.Overview)) {
            next = null;
        }
        TripsViewArgs.Overview overview = (TripsViewArgs.Overview) next;
        if (overview == null) {
            throw new IllegalArgumentException(("No input of type " + Reflection.m123839c(TripsViewArgs.Overview.class) + " found.").toString());
        }
        interfaceC3048a.mo12262r();
        String viewModelKey = getViewModelKey(overview);
        Function3<Boolean, String, TemplateComponent, Unit> onError = ((TripsTemplateErrorBoundaryProvider) interfaceC3048a.mo12231e(TripsTemplateErrorBoundaryProviderKt.getLocalTripsTemplateErrorBoundaryProvider())).getOnError();
        InterfaceC0087n<SharedUIAndroid_TripsMultiItemPurchaseQuery.Data> interfaceC0087nM67801n = C23138o.m67801n(viewModelKey, TripsTemplateConfigExtensionsKt.getBatching(component.getConfig()), interfaceC3048a, AbstractC78634e.f322198a << 3, 0);
        InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(interfaceC0087nM67801n.getState(), null, interfaceC3048a, 0, 1);
        if (interfaceC53426d3M167615b.getValue() instanceof AbstractC76863d.Error) {
            onError.invoke(Boolean.valueOf(TripsTemplateConfigExtensionsKt.getRequired(component.getConfig())), viewModelKey, component);
        }
        if (interfaceC53426d3M167615b.getValue() instanceof AbstractC76863d.Success) {
            C23138o.m67796i(C78237t.m245749c(Modifier.INSTANCE), interfaceC0087nM67801n, C23138o.m67800m(null, overview.getTripViewId(), interfaceC3048a, 0, 1), EnumC81214a.f335356f, EnumC76865f.f311916h, interfaceC3048a, (SharedUIAndroid_TripsMultiItemPurchaseQuery.f149594d << 6) | 27648, 0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object] */
    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void prefetch(@NotNull TemplateComponent component, InterfaceC3048a interfaceC3048a, int i14) {
        ?? next;
        Intrinsics.checkNotNullParameter(component, "component");
        interfaceC3048a.mo12271u(-1155457601);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1155457601, i14, -1, "com.expedia.trips.template.block.catalog.TripAttachSavingsCollapsibleBannerBlock.prefetch (TripAttachSavingsCollapsibleBannerBlock.kt:64)");
        }
        interfaceC3048a.mo12271u(1725836851);
        Iterator it = ((TripsTemplateBlockInputProvider) interfaceC3048a.mo12231e(TripsTemplateBlockInputProviderKt.getLocalTripsTemplateBlockInputProvider())).getInputs().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = 0;
                break;
            } else {
                next = it.next();
                if (next instanceof TripsViewArgs.Overview) {
                    break;
                }
            }
        }
        TripsViewArgs.Overview overview = next instanceof TripsViewArgs.Overview ? next : null;
        if (overview != null) {
            interfaceC3048a.mo12262r();
            C23138o.m67798k(null, overview.getTripViewId(), EnumC81214a.f335356f, EnumC76865f.f311916h, TripsTemplateConfigExtensionsKt.getBatching(component.getConfig()), getViewModelKey(overview), interfaceC3048a, (AbstractC78634e.f322198a << 12) | 3456, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return;
        }
        throw new IllegalArgumentException(("No input of type " + Reflection.m123839c(TripsViewArgs.Overview.class) + " found.").toString());
    }
}
