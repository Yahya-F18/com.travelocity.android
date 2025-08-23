package com.expedia.hotels.searchresults.performance;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.performance.KeyComponentValidator;
import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import com.expedia.hotels.searchresults.performance.LodgingSRPKeyComponents;
import com.expedia.performance.tracker.model.KeyComponent;
import com.expedia.performance.tracker.model.ScreenId;
import com.expedia.search.performance.SearchComponentId;
import com.expedia.search.performance.SearchOperation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import ma.InterfaceC46502u0;
import md0.MultiItemContextInput;
import md0.ProductShoppingCriteriaInput;
import md0.ShoppingContextInput;
import md0.ak2;
import org.jetbrains.annotations.NotNull;
import p325iv.PropertySearchQuery;
import p325iv.PropertySearchUniversalFiltersQuery;

/* compiled from: LodgingSRPKeyComponents.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/performance/LodgingSRPKeyComponents;", "", "productFlavourFeatureConfig", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "<init>", "(Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;)V", "getComponentsIds", "", "", "getComponents", "", "Lcom/expedia/bookings/androidcommon/performance/ScreenKeyComponent;", "Companion", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LodgingSRPKeyComponents {

    @NotNull
    private final ProductFlavourFeatureConfig productFlavourFeatureConfig;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: LodgingSRPKeyComponents.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/performance/LodgingSRPKeyComponents$Companion;", "", "<init>", "()V", "Lmd0/ty2;", "criteriaInput", "", "isLodgingProperty", "(Lmd0/ty2;)Z", "Lmd0/ak2;", "packageType", "isPackageHotel", "(Lmd0/ak2;)Z", "Lcom/expedia/performance/tracker/model/ScreenId;", "screenId", "", "Lcom/expedia/bookings/androidcommon/performance/ScreenKeyComponent;", "createSrpKeyComponents", "(Lcom/expedia/performance/tracker/model/ScreenId;)Ljava/util/Set;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Set<ScreenKeyComponent> createSrpKeyComponents(@NotNull ScreenId screenId) {
            Intrinsics.checkNotNullParameter(screenId, "screenId");
            return C41081x.m123634j(new KeyComponent(screenId, LodgingSRPComponentId.PROPERTY_RESULTS_LIST, C41062e.m123518e("PropertySearchQuery"), new KeyComponentValidator() { // from class: com.expedia.hotels.searchresults.performance.LodgingSRPKeyComponents$Companion$createSrpKeyComponents$1
                @Override // com.expedia.bookings.androidcommon.performance.KeyComponentValidator
                public <D extends InterfaceC46502u0.a> boolean isValid(InterfaceC46502u0<D> operation) {
                    AbstractC46506w0<MultiItemContextInput> abstractC46506w0M148775a;
                    MultiItemContextInput multiItemContextInputM146515a;
                    if (operation instanceof PropertySearchQuery) {
                        LodgingSRPKeyComponents.Companion companion = LodgingSRPKeyComponents.INSTANCE;
                        PropertySearchQuery propertySearchQuery = (PropertySearchQuery) operation;
                        if (companion.isLodgingProperty(propertySearchQuery.m106511j().m146515a())) {
                            ShoppingContextInput shoppingContextInputM146515a = propertySearchQuery.m106515n().m146515a();
                            if (!companion.isPackageHotel((shoppingContextInputM146515a == null || (abstractC46506w0M148775a = shoppingContextInputM146515a.m148775a()) == null || (multiItemContextInputM146515a = abstractC46506w0M148775a.m146515a()) == null) ? null : multiItemContextInputM146515a.getPackageType())) {
                                return true;
                            }
                        }
                    }
                    return false;
                }
            }), new KeyComponent(screenId, LodgingSRPComponentId.PROPERTY_FILTERS_PILL, C41062e.m123518e("PropertySearchUniversalFiltersQuery"), new KeyComponentValidator() { // from class: com.expedia.hotels.searchresults.performance.LodgingSRPKeyComponents$Companion$createSrpKeyComponents$2
                @Override // com.expedia.bookings.androidcommon.performance.KeyComponentValidator
                public <D extends InterfaceC46502u0.a> boolean isValid(InterfaceC46502u0<D> operation) {
                    AbstractC46506w0<MultiItemContextInput> abstractC46506w0M148775a;
                    MultiItemContextInput multiItemContextInputM146515a;
                    if (operation instanceof PropertySearchUniversalFiltersQuery) {
                        LodgingSRPKeyComponents.Companion companion = LodgingSRPKeyComponents.INSTANCE;
                        PropertySearchUniversalFiltersQuery propertySearchUniversalFiltersQuery = (PropertySearchUniversalFiltersQuery) operation;
                        if (companion.isLodgingProperty(propertySearchUniversalFiltersQuery.m106639j().m146515a())) {
                            ShoppingContextInput shoppingContextInputM146515a = propertySearchUniversalFiltersQuery.m106642m().m146515a();
                            if (!companion.isPackageHotel((shoppingContextInputM146515a == null || (abstractC46506w0M148775a = shoppingContextInputM146515a.m148775a()) == null || (multiItemContextInputM146515a = abstractC46506w0M148775a.m146515a()) == null) ? null : multiItemContextInputM146515a.getPackageType())) {
                                return true;
                            }
                        }
                    }
                    return false;
                }
            }), new KeyComponent(screenId, SearchComponentId.LODGING_SEARCH_PLAYBACK, C41062e.m123518e(SearchOperation.LODGING_SEARCH.getOperation()), null, 8, null));
        }

        public final boolean isLodgingProperty(ProductShoppingCriteriaInput criteriaInput) {
            return criteriaInput == null || criteriaInput.getPrimarySearchCriteria().m152379e().m146515a() != null;
        }

        public final boolean isPackageHotel(ak2 packageType) {
            List<ak2> listM147294a = ak2.INSTANCE.m147294a();
            if ((listM147294a instanceof Collection) && listM147294a.isEmpty()) {
                return false;
            }
            Iterator<T> it = listM147294a.iterator();
            while (it.hasNext()) {
                if (((ak2) it.next()) == packageType) {
                    return true;
                }
            }
            return false;
        }

        private Companion() {
        }
    }

    public LodgingSRPKeyComponents(@NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
    }

    @NotNull
    public final Set<ScreenKeyComponent> getComponents() {
        return this.productFlavourFeatureConfig.getSrpKeyComponents(false);
    }

    @NotNull
    public final List<String> getComponentsIds() {
        Set<ScreenKeyComponent> components = getComponents();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(components, 10));
        Iterator<T> it = components.iterator();
        while (it.hasNext()) {
            arrayList.add(((ScreenKeyComponent) it.next()).getComponentId().getId());
        }
        return arrayList;
    }
}
