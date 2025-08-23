package com.expedia.bookings.itin.common.pricing.bundle;

import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.tripstore.data.FlightType;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinFlight;
import com.expedia.bookings.itin.tripstore.data.ItinPackage;
import com.expedia.bookings.itin.tripstore.data.ItinProduct;
import com.expedia.bookings.itin.tripstore.data.TripProducts;
import com.expedia.bookings.itin.tripstore.data.extensions.HasProducts;
import com.expedia.bookings.itin.tripstore.data.extensions.TripExtensionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: ItinPricingBundleDescriptionViewModelImpl.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u00162\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\u0006\u0010\u0019\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u00162\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001dR \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R \u0010#\u001a\b\u0012\u0004\u0012\u00020\n0\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R \u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010 \u001a\u0004\b'\u0010\"¨\u0006("}, m122960d2 = {"Lcom/expedia/bookings/itin/common/pricing/bundle/ItinPricingBundleDescriptionViewModelImpl;", "Lcom/expedia/bookings/itin/common/pricing/bundle/ItinPricingBundleDescriptionViewModel;", "Lvt3/a;", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "itinSubject", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringProvider", "<init>", "(Lvt3/a;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "", "", "bundleProductList", "", "setBundleContentsLabel", "(Ljava/util/List;)V", "Lcom/expedia/bookings/itin/tripstore/data/extensions/HasProducts;", "productsContainer", "getProductsDescriptionString", "(Lcom/expedia/bookings/itin/tripstore/data/extensions/HasProducts;)Ljava/util/List;", "product", "buildBundleProductString", "(Ljava/lang/String;)Ljava/lang/String;", "", "Lcom/expedia/bookings/itin/tripstore/data/ItinProduct;", "itinProductList", "description", "buildLobStrings", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "buildFlightStrings", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lvt3/b;", "bundleContainerResetSubject", "Lvt3/b;", "getBundleContainerResetSubject", "()Lvt3/b;", "bundleProductDescriptionSubject", "getBundleProductDescriptionSubject", "", "bundleContainerViewVisibilitySubject", "getBundleContainerViewVisibilitySubject", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ItinPricingBundleDescriptionViewModelImpl implements ItinPricingBundleDescriptionViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Unit> bundleContainerResetSubject;

    @NotNull
    private final C78332b<Boolean> bundleContainerViewVisibilitySubject;

    @NotNull
    private final C78332b<String> bundleProductDescriptionSubject;

    @NotNull
    private final StringSource stringProvider;

    /* compiled from: ItinPricingBundleDescriptionViewModelImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[TripProducts.values().length];
            try {
                iArr[TripProducts.HOTEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TripProducts.FLIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TripProducts.CAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TripProducts.f48576LX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TripProducts.RAIL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TripProducts.CRUISE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[FlightType.values().length];
            try {
                iArr2[FlightType.ROUND_TRIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[FlightType.ONE_WAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[FlightType.MULTI_DESTINATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public ItinPricingBundleDescriptionViewModelImpl(@NotNull C78331a<Itin> itinSubject, @NotNull StringSource stringProvider) {
        Intrinsics.checkNotNullParameter(itinSubject, "itinSubject");
        Intrinsics.checkNotNullParameter(stringProvider, "stringProvider");
        this.stringProvider = stringProvider;
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.bundleContainerResetSubject = c78332bM246056c;
        C78332b<String> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.bundleProductDescriptionSubject = c78332bM246056c2;
        C78332b<Boolean> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.bundleContainerViewVisibilitySubject = c78332bM246056c3;
        itinSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.common.pricing.bundle.ItinPricingBundleDescriptionViewModelImpl.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Itin itin) {
                ItinPackage itinPackage;
                Intrinsics.m123812g(itin);
                if (!TripExtensionsKt.isPackage(itin)) {
                    if (!TripExtensionsKt.isMultiItemCheckout(itin)) {
                        ItinPricingBundleDescriptionViewModelImpl.this.getBundleContainerViewVisibilitySubject().onNext(Boolean.FALSE);
                        return;
                    }
                    ItinPricingBundleDescriptionViewModelImpl.this.getBundleContainerViewVisibilitySubject().onNext(Boolean.TRUE);
                    ItinPricingBundleDescriptionViewModelImpl.this.getBundleContainerResetSubject().onNext(Unit.f159932a);
                    ItinPricingBundleDescriptionViewModelImpl itinPricingBundleDescriptionViewModelImpl = ItinPricingBundleDescriptionViewModelImpl.this;
                    itinPricingBundleDescriptionViewModelImpl.setBundleContentsLabel(itinPricingBundleDescriptionViewModelImpl.getProductsDescriptionString(itin));
                    return;
                }
                ItinPricingBundleDescriptionViewModelImpl.this.getBundleContainerViewVisibilitySubject().onNext(Boolean.TRUE);
                ItinPricingBundleDescriptionViewModelImpl.this.getBundleContainerResetSubject().onNext(Unit.f159932a);
                List<ItinPackage> packages = itin.getPackages();
                if (packages == null || (itinPackage = (ItinPackage) CollectionsKt.firstOrNull(packages)) == null) {
                    return;
                }
                ItinPricingBundleDescriptionViewModelImpl itinPricingBundleDescriptionViewModelImpl2 = ItinPricingBundleDescriptionViewModelImpl.this;
                itinPricingBundleDescriptionViewModelImpl2.setBundleContentsLabel(itinPricingBundleDescriptionViewModelImpl2.getProductsDescriptionString(itinPackage));
            }
        });
    }

    private final String buildBundleProductString(String product) {
        return this.stringProvider.fetchWithPhrase(C9867R.string.itin_hotel_details_price_summary_bundle_product_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("product", product)));
    }

    private final List<String> buildFlightStrings(HasProducts productsContainer) {
        ArrayList arrayList = new ArrayList();
        List<ItinFlight> flights = productsContainer.getFlights();
        if (flights != null) {
            Iterator<T> it = flights.iterator();
            while (it.hasNext()) {
                FlightType flightType = ((ItinFlight) it.next()).getFlightType();
                if (flightType != null) {
                    int i14 = WhenMappings.$EnumSwitchMapping$1[flightType.ordinal()];
                    if (i14 == 1) {
                        arrayList.add(buildBundleProductString(this.stringProvider.fetch(C9867R.string.itin_flight_type_roundtrip)));
                    } else if (i14 == 2) {
                        arrayList.add(buildBundleProductString(this.stringProvider.fetch(C9867R.string.itin_flight_type_one_way)));
                    } else {
                        if (i14 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        arrayList.add(buildBundleProductString(this.stringProvider.fetch(C9867R.string.itin_flight_type_multi_destination)));
                    }
                } else {
                    arrayList.add(buildBundleProductString(this.stringProvider.fetch(C9867R.string.Flight)));
                }
            }
        }
        return arrayList;
    }

    private final List<String> buildLobStrings(List<? extends ItinProduct> itinProductList, String description) {
        ArrayList arrayList = new ArrayList();
        if (itinProductList != null) {
            for (ItinProduct itinProduct : itinProductList) {
                arrayList.add(buildBundleProductString(description));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<String> getProductsDescriptionString(HasProducts productsContainer) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = productsContainer.listOfTripProducts().iterator();
        while (it.hasNext()) {
            switch (WhenMappings.$EnumSwitchMapping$0[((TripProducts) it.next()).ordinal()]) {
                case 1:
                    arrayList.addAll(buildLobStrings(productsContainer.getHotels(), this.stringProvider.fetch(C9867R.string.Hotel)));
                    break;
                case 2:
                    arrayList.addAll(buildFlightStrings(productsContainer));
                    break;
                case 3:
                    arrayList.addAll(buildLobStrings(productsContainer.getCars(), this.stringProvider.fetch(C9867R.string.Car)));
                    break;
                case 4:
                    arrayList.addAll(buildLobStrings(productsContainer.getActivities(), this.stringProvider.fetch(C9867R.string.Activity)));
                    break;
                case 5:
                    arrayList.addAll(buildLobStrings(productsContainer.getRails(), this.stringProvider.fetch(C9867R.string.Rail)));
                    break;
                case 6:
                    arrayList.addAll(buildLobStrings(productsContainer.getCruises(), this.stringProvider.fetch(C9867R.string.Cruise)));
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBundleContentsLabel(List<String> bundleProductList) {
        getBundleProductDescriptionSubject().onNext(this.stringProvider.fetch(C9867R.string.itin_hotel_details_price_summary_bundle_description));
        Iterator<T> it = bundleProductList.iterator();
        while (it.hasNext()) {
            getBundleProductDescriptionSubject().onNext((String) it.next());
        }
    }

    @Override // com.expedia.bookings.itin.common.pricing.bundle.ItinPricingBundleDescriptionViewModel
    @NotNull
    public C78332b<Unit> getBundleContainerResetSubject() {
        return this.bundleContainerResetSubject;
    }

    @Override // com.expedia.bookings.itin.common.pricing.bundle.ItinPricingBundleDescriptionViewModel
    @NotNull
    public C78332b<Boolean> getBundleContainerViewVisibilitySubject() {
        return this.bundleContainerViewVisibilitySubject;
    }

    @Override // com.expedia.bookings.itin.common.pricing.bundle.ItinPricingBundleDescriptionViewModel
    @NotNull
    public C78332b<String> getBundleProductDescriptionSubject() {
        return this.bundleProductDescriptionSubject;
    }
}
