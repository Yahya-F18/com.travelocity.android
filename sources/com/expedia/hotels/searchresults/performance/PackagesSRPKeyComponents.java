package com.expedia.hotels.searchresults.performance;

import com.expedia.bookings.androidcommon.performance.KeyComponentValidator;
import com.expedia.hotels.searchresults.performance.LodgingSRPKeyComponents;
import com.expedia.performance.tracker.model.KeyComponent;
import com.expedia.performance.tracker.model.ScreenId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import ma.InterfaceC46502u0;
import md0.MultiItemContextInput;
import md0.ShoppingContextInput;
import org.jetbrains.annotations.NotNull;
import p325iv.PropertySearchQuery;
import p325iv.PropertySearchUniversalFiltersQuery;

/* compiled from: PackagesSRPKeyComponents.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¨\u0006\n"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/performance/PackagesSRPKeyComponents;", "", "<init>", "()V", "getComponentsIds", "", "", "getComponents", "", "Lcom/expedia/performance/tracker/model/KeyComponent;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class PackagesSRPKeyComponents {
    public static final int $stable = 0;

    @NotNull
    public static final PackagesSRPKeyComponents INSTANCE = new PackagesSRPKeyComponents();

    private PackagesSRPKeyComponents() {
    }

    @NotNull
    public final Set<KeyComponent> getComponents() {
        ScreenId screenId = ScreenId.PACKAGES_SRP;
        return C41081x.m123634j(new KeyComponent(screenId, PackagesSRPComponentId.PACKAGES_RESULTS_LIST, C41062e.m123518e("PropertySearchQuery"), new KeyComponentValidator() { // from class: com.expedia.hotels.searchresults.performance.PackagesSRPKeyComponents.getComponents.1
            @Override // com.expedia.bookings.androidcommon.performance.KeyComponentValidator
            public <D extends InterfaceC46502u0.a> boolean isValid(InterfaceC46502u0<D> operation) {
                AbstractC46506w0<MultiItemContextInput> abstractC46506w0M148775a;
                MultiItemContextInput multiItemContextInputM146515a;
                if (operation instanceof PropertySearchQuery) {
                    LodgingSRPKeyComponents.Companion companion = LodgingSRPKeyComponents.INSTANCE;
                    PropertySearchQuery propertySearchQuery = (PropertySearchQuery) operation;
                    if (companion.isLodgingProperty(propertySearchQuery.m106511j().m146515a())) {
                        ShoppingContextInput shoppingContextInputM146515a = propertySearchQuery.m106515n().m146515a();
                        if (companion.isPackageHotel((shoppingContextInputM146515a == null || (abstractC46506w0M148775a = shoppingContextInputM146515a.m148775a()) == null || (multiItemContextInputM146515a = abstractC46506w0M148775a.m146515a()) == null) ? null : multiItemContextInputM146515a.getPackageType())) {
                            return true;
                        }
                    }
                }
                return false;
            }
        }), new KeyComponent(screenId, PackagesSRPComponentId.PACKAGES_FILTERS_PILL, C41062e.m123518e("PropertySearchUniversalFiltersQuery"), new KeyComponentValidator() { // from class: com.expedia.hotels.searchresults.performance.PackagesSRPKeyComponents.getComponents.2
            @Override // com.expedia.bookings.androidcommon.performance.KeyComponentValidator
            public <D extends InterfaceC46502u0.a> boolean isValid(InterfaceC46502u0<D> operation) {
                AbstractC46506w0<MultiItemContextInput> abstractC46506w0M148775a;
                MultiItemContextInput multiItemContextInputM146515a;
                if (operation instanceof PropertySearchUniversalFiltersQuery) {
                    LodgingSRPKeyComponents.Companion companion = LodgingSRPKeyComponents.INSTANCE;
                    PropertySearchUniversalFiltersQuery propertySearchUniversalFiltersQuery = (PropertySearchUniversalFiltersQuery) operation;
                    if (companion.isLodgingProperty(propertySearchUniversalFiltersQuery.m106639j().m146515a())) {
                        ShoppingContextInput shoppingContextInputM146515a = propertySearchUniversalFiltersQuery.m106642m().m146515a();
                        if (companion.isPackageHotel((shoppingContextInputM146515a == null || (abstractC46506w0M148775a = shoppingContextInputM146515a.m148775a()) == null || (multiItemContextInputM146515a = abstractC46506w0M148775a.m146515a()) == null) ? null : multiItemContextInputM146515a.getPackageType())) {
                            return true;
                        }
                    }
                }
                return false;
            }
        }), new KeyComponent(screenId, PackagesSRPComponentId.PACKAGES_STEP_INDICATOR, C41062e.m123518e("androidMultiItemStepIndicator"), null, 8, null));
    }

    @NotNull
    public final List<String> getComponentsIds() {
        Set<KeyComponent> components = getComponents();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(components, 10));
        Iterator<T> it = components.iterator();
        while (it.hasNext()) {
            arrayList.add(((KeyComponent) it.next()).getComponentId().getId());
        }
        return arrayList;
    }
}
