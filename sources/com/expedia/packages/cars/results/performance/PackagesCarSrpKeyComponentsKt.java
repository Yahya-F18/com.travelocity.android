package com.expedia.packages.cars.results.performance;

import com.expedia.bookings.androidcommon.performance.KeyComponentValidator;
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
import md0.ak2;
import org.jetbrains.annotations.NotNull;
import p579rl.CarsSearchResultsQuery;

/* compiled from: PackagesCarSrpKeyComponents.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"", "", "packagesCarSrpKeyComponentIds", "()Ljava/util/List;", "", "Lcom/expedia/performance/tracker/model/KeyComponent;", "packagesCarSrpKeyComponents", "()Ljava/util/Set;", "Lmd0/ak2;", "packageType", "", "isPackageCars", "(Lmd0/ak2;)Z", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesCarSrpKeyComponentsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isPackageCars(ak2 ak2Var) {
        for (ak2 ak2Var2 : ak2.INSTANCE.m147296c()) {
            if (ak2Var2 == ak2Var) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public static final List<String> packagesCarSrpKeyComponentIds() {
        Set<KeyComponent> setPackagesCarSrpKeyComponents = packagesCarSrpKeyComponents();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(setPackagesCarSrpKeyComponents, 10));
        Iterator<T> it = setPackagesCarSrpKeyComponents.iterator();
        while (it.hasNext()) {
            arrayList.add(((KeyComponent) it.next()).getComponentId().getId());
        }
        return arrayList;
    }

    @NotNull
    public static final Set<KeyComponent> packagesCarSrpKeyComponents() {
        ScreenId screenId = ScreenId.PACKAGES_CARS_SRP;
        return C41081x.m123634j(new KeyComponent(screenId, PackagesCarSRPComponentId.PACKAGES_CAR_RESULTS_LIST, C41062e.m123518e("carsSearchResults"), new KeyComponentValidator() { // from class: com.expedia.packages.cars.results.performance.PackagesCarSrpKeyComponentsKt.packagesCarSrpKeyComponents.1
            @Override // com.expedia.bookings.androidcommon.performance.KeyComponentValidator
            public <D extends InterfaceC46502u0.a> boolean isValid(InterfaceC46502u0<D> operation) {
                AbstractC46506w0<MultiItemContextInput> abstractC46506w0M148775a;
                MultiItemContextInput multiItemContextInputM146515a;
                if (!(operation instanceof CarsSearchResultsQuery)) {
                    return false;
                }
                ShoppingContextInput shoppingContextInputM146515a = ((CarsSearchResultsQuery) operation).m205756g().m146515a();
                return PackagesCarSrpKeyComponentsKt.isPackageCars((shoppingContextInputM146515a == null || (abstractC46506w0M148775a = shoppingContextInputM146515a.m148775a()) == null || (multiItemContextInputM146515a = abstractC46506w0M148775a.m146515a()) == null) ? null : multiItemContextInputM146515a.getPackageType());
            }
        }), new KeyComponent(screenId, PackagesCarSRPComponentId.PACKAGES_STEP_INDICATOR, C41062e.m123518e("androidMultiItemStepIndicator"), null, 8, null));
    }
}
