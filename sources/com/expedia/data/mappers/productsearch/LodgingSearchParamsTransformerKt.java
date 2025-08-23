package com.expedia.data.mappers.productsearch;

import com.expedia.android.maps.api.Bounds;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.bookings.extensions.LocalDateGraphQLExtensionKt;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.Navigation;
import com.expedia.data.SelectedValue;
import com.expedia.data.UniversalFilterParams;
import com.expedia.data.UniversalSearchParams;
import com.expedia.data.UniversalSearchParamsKt;
import com.expedia.data.lodging.LodgingSearchParams;
import com.expedia.data.mappers.UniversalParamsMapperKt;
import com.expedia.p125lx.common.MapConstants;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.Coordinates;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.FilterCategoryValue;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.FilterValue;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.FlexibleDates;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.LodgingSRPParams;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.RegionNames;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41404j;
import ma.AbstractC46506w0;
import md0.ChildInput;
import md0.CoordinatesInput;
import md0.DestinationInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.PropertyDateRangeInput;
import md0.RoomInput;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: LodgingSearchParamsTransformer.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a!\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\u000b\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u001b\u0010\r\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\f\u001a!\u0010\u0010\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\f\u001a\u0011\u0010\u0015\u001a\u00020\u0014*\u00020\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0017*\u00020\u0001H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001b\u001a\u00020\u001a*\u00020\u0001H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0013\u0010\u001f\u001a\u00020\u001e*\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u0019\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!*\u00020\u0001H\u0002¢\u0006\u0004\b#\u0010$\u001a\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020&0!2\u0006\u0010%\u001a\u00020\u0000H\u0002¢\u0006\u0004\b'\u0010(\u001a\u001b\u0010*\u001a\u00020\u0001*\u00020\u00012\b\u0010)\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b*\u0010+\u001a'\u00101\u001a\u00020,2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102\u001a\u0013\u00104\u001a\u000203*\u00020,H\u0002¢\u0006\u0004\b4\u00105¨\u00066"}, m122960d2 = {"Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;", "Lcom/expedia/data/lodging/LodgingSearchParams;", "toLodgingSearchParams", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;)Lcom/expedia/data/lodging/LodgingSearchParams;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "destination", "Lcom/expedia/data/lodging/LodgingSearchParams$Builder;", "builder", "", "applyDestinationData", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Lcom/expedia/data/lodging/LodgingSearchParams$Builder;)V", "applyDateRange", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;Lcom/expedia/data/lodging/LodgingSearchParams$Builder;)V", "applyGuests", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FlexibleDates;", "flexibleDates", "applyFlexibleDates", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FlexibleDates;Lcom/expedia/data/lodging/LodgingSearchParams$Builder;)V", Navigation.CAR_SEARCH_PARAMS, "applyFilterSelections", "Lmd0/lw2;", "toPrimaryPropertyCriteriaInput", "(Lcom/expedia/data/lodging/LodgingSearchParams;)Lmd0/lw2;", "Lmd0/k03;", "toDateRange", "(Lcom/expedia/data/lodging/LodgingSearchParams;)Lmd0/k03;", "Lmd0/af0;", "toDestinationInput", "(Lcom/expedia/data/lodging/LodgingSearchParams;)Lmd0/af0;", "Lcom/expedia/android/maps/api/EGLatLng;", "Lmd0/m50;", "toCoordinatesInput", "(Lcom/expedia/android/maps/api/EGLatLng;)Lmd0/m50;", "", "Lmd0/y63;", "toRooms", "(Lcom/expedia/data/lodging/LodgingSearchParams;)Ljava/util/List;", "lodgingSRPParams", "Lcom/expedia/data/SelectedValue;", "createFilterSelections", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;)Ljava/util/List;", "currentSearchParams", "withMergedFiltersFrom", "(Lcom/expedia/data/lodging/LodgingSearchParams;Lcom/expedia/data/lodging/LodgingSearchParams;)Lcom/expedia/data/lodging/LodgingSearchParams;", "Lcom/expedia/data/UniversalFilterParams;", "newFilters", "oldFilters", "Lcom/expedia/data/UniversalSearchParams;", "searchParams", "mergeFilterSelections", "(Lcom/expedia/data/UniversalFilterParams;Lcom/expedia/data/UniversalFilterParams;Lcom/expedia/data/UniversalSearchParams;)Lcom/expedia/data/UniversalFilterParams;", "", "hasPetFilterSelected", "(Lcom/expedia/data/UniversalFilterParams;)Z", "shopping-store_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LodgingSearchParamsTransformerKt {
    private static final void applyDateRange(LodgingSRPParams lodgingSRPParams, LodgingSearchParams.Builder builder) {
        LocalDate localDate;
        LocalDate localDate2;
        java.time.LocalDate checkIn = lodgingSRPParams.getCheckIn();
        if (checkIn != null && (localDate2 = UniversalSearchParamsKt.toLocalDate(checkIn)) != null) {
            builder.start(localDate2);
        }
        java.time.LocalDate checkOut = lodgingSRPParams.getCheckOut();
        if (checkOut == null || (localDate = UniversalSearchParamsKt.toLocalDate(checkOut)) == null) {
            return;
        }
        builder.end(localDate);
    }

    private static final void applyDestinationData(SuggestionV4 suggestionV4, LodgingSearchParams.Builder builder) {
        String cityId;
        Coordinates coordinates;
        String hotelId;
        String gaiaId;
        RegionNames regionNames;
        String anyDetailedRegionName;
        if (suggestionV4 != null && (regionNames = suggestionV4.getRegionNames()) != null && (anyDetailedRegionName = regionNames.getAnyDetailedRegionName()) != null) {
            builder.destination(C41062e.m123518e(anyDetailedRegionName));
            builder.destinationDisplayNames(C41062e.m123518e(anyDetailedRegionName));
        }
        if ((suggestionV4 == null || (gaiaId = suggestionV4.getGaiaId()) == null || builder.regionId(gaiaId) == null) && suggestionV4 != null && (cityId = suggestionV4.getCityId()) != null) {
            builder.regionId(cityId);
        }
        if (suggestionV4 == null || (hotelId = suggestionV4.getHotelId()) == null || builder.selectedHotelId(hotelId) == null) {
            builder.selectedHotelId("");
        }
        if (suggestionV4 == null || (coordinates = suggestionV4.getCoordinates()) == null) {
            return;
        }
        Double dM130396m = C41404j.m130396m(coordinates.getLat());
        double dDoubleValue = MapConstants.DEFAULT_COORDINATE;
        double dDoubleValue2 = dM130396m != null ? dM130396m.doubleValue() : 0.0d;
        Double dM130396m2 = C41404j.m130396m(coordinates.getLong());
        if (dM130396m2 != null) {
            dDoubleValue = dM130396m2.doubleValue();
        }
        builder.coordinates(new LodgingSearchParams.LatLng(dDoubleValue2, dDoubleValue));
    }

    private static final void applyFilterSelections(LodgingSRPParams lodgingSRPParams, LodgingSearchParams.Builder builder) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(createFilterSelections(lodgingSRPParams));
        if (Intrinsics.m123810e(lodgingSRPParams.isPetsChecked(), Boolean.TRUE)) {
            arrayList.addAll(UniversalParamsMapperKt.getPetAllowedSelectedValue());
        }
        builder.universalFilterParams(new UniversalFilterParams(null, null, null, arrayList, 7, null));
    }

    private static final void applyFlexibleDates(FlexibleDates flexibleDates, LodgingSearchParams.Builder builder) {
        if (flexibleDates != null) {
            String selectedFlexibleValue = flexibleDates.getSelectedFlexibleValue();
            Boolean mustIncludeWeekend = flexibleDates.getMustIncludeWeekend();
            builder.lodgingFlexibleSearchData(new LodgingSearchParams.LodgingFlexibleSearchData(selectedFlexibleValue, Boolean.valueOf(mustIncludeWeekend != null ? mustIncludeWeekend.booleanValue() : false), flexibleDates.getSearchRanges()));
        }
    }

    private static final void applyGuests(LodgingSRPParams lodgingSRPParams, LodgingSearchParams.Builder builder) {
        builder.adultsRoomMap(lodgingSRPParams.getMultiRoomAdults());
        builder.childrenRoomsMap(lodgingSRPParams.getMultiRoomChildren());
        builder.adultCount(CollectionsKt.m123334h1(lodgingSRPParams.getMultiRoomAdults().values()));
        builder.childCount(C41064g.m123538A(lodgingSRPParams.getMultiRoomChildren().values()));
    }

    private static final List<SelectedValue> createFilterSelections(LodgingSRPParams lodgingSRPParams) {
        ArrayList arrayList = new ArrayList();
        FilterValue filterValue = lodgingSRPParams.getFilterValue();
        if (filterValue != null) {
            if (filterValue.getLegacyId().length() > 0 && filterValue.getLegacyValue().length() > 0) {
                arrayList.add(new SelectedValue(filterValue.getLegacyId(), filterValue.getLegacyValue()));
                return arrayList;
            }
            List<String> refinementGroupSet = filterValue.getRefinementGroupSet();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : refinementGroupSet) {
                if (!Intrinsics.m123810e((String) obj, FilterCategoryValue.POPULAR_FILTER.getId())) {
                    arrayList2.add(obj);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(new SelectedValue((String) it.next(), filterValue.getExternalId()));
            }
        }
        return arrayList;
    }

    private static final boolean hasPetFilterSelected(UniversalFilterParams universalFilterParams) {
        List<SelectedValue> selections = universalFilterParams.getSelections();
        if ((selections instanceof Collection) && selections.isEmpty()) {
            return false;
        }
        for (SelectedValue selectedValue : selections) {
            if (Intrinsics.m123810e(selectedValue.getId(), "house_rules_group") && Intrinsics.m123810e(selectedValue.getValue(), "pets_allowed")) {
                return true;
            }
        }
        return false;
    }

    private static final UniversalFilterParams mergeFilterSelections(UniversalFilterParams universalFilterParams, UniversalFilterParams universalFilterParams2, UniversalSearchParams universalSearchParams) {
        List<SelectedValue> selections = universalFilterParams2.getSelections();
        ArrayList arrayList = new ArrayList();
        for (Object obj : selections) {
            SelectedValue selectedValue = (SelectedValue) obj;
            if (Intrinsics.m123810e(selectedValue.getId(), "regionId")) {
                String value = selectedValue.getValue();
                LodgingSearchParams lodgingSearchParams = universalSearchParams instanceof LodgingSearchParams ? (LodgingSearchParams) universalSearchParams : null;
                if (Intrinsics.m123810e(value, lodgingSearchParams != null ? lodgingSearchParams.getRegionId() : null)) {
                }
            }
            if (!Intrinsics.m123810e(selectedValue.getId(), "house_rules_group") || !Intrinsics.m123810e(selectedValue.getValue(), "pets_allowed")) {
                if (!Intrinsics.m123810e(selectedValue.getId(), Constants.HOTEL_FILTER_AMENITIES_KEY) || !Intrinsics.m123810e(selectedValue.getValue(), "PETS")) {
                    arrayList.add(obj);
                }
            }
        }
        List listM123516c = C41062e.m123516c();
        listM123516c.addAll(arrayList);
        listM123516c.addAll(universalFilterParams.getSelections());
        if (hasPetFilterSelected(universalFilterParams)) {
            listM123516c.addAll(UniversalParamsMapperKt.getPetAllowedSelectedValue());
        }
        List listM123514a = C41062e.m123514a(listM123516c);
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listM123514a) {
            SelectedValue selectedValue2 = (SelectedValue) obj2;
            if (hashSet.add(selectedValue2.getId() + ":" + selectedValue2.getValue())) {
                arrayList2.add(obj2);
            }
        }
        return UniversalFilterParams.copy$default(universalFilterParams, null, null, null, arrayList2, 7, null);
    }

    private static final CoordinatesInput toCoordinatesInput(EGLatLng eGLatLng) {
        return new CoordinatesInput(eGLatLng.getLatitude(), eGLatLng.getLongitude());
    }

    private static final PropertyDateRangeInput toDateRange(LodgingSearchParams lodgingSearchParams) {
        if (lodgingSearchParams.getStartDate() == null || lodgingSearchParams.getEndDate() == null) {
            return null;
        }
        return new PropertyDateRangeInput(LocalDateGraphQLExtensionKt.toBexDateInput(lodgingSearchParams.getStartDate()), LocalDateGraphQLExtensionKt.toBexDateInput(lodgingSearchParams.getEndDate()));
    }

    private static final DestinationInput toDestinationInput(LodgingSearchParams lodgingSearchParams) {
        EGLatLng northeast;
        EGLatLng southwest;
        String selectedHotelId = lodgingSearchParams.getSelectedHotelId();
        CoordinatesInput coordinatesInput = null;
        if (selectedHotelId == null || selectedHotelId.length() <= 0) {
            selectedHotelId = null;
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        LodgingSearchParams.LatLng coordinates = lodgingSearchParams.getCoordinates();
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(coordinates != null ? new CoordinatesInput(coordinates.getLat(), coordinates.getLong()) : null);
        Bounds bounds = lodgingSearchParams.getBounds();
        CoordinatesInput coordinatesInput2 = (bounds == null || (southwest = bounds.getSouthwest()) == null) ? null : toCoordinatesInput(southwest);
        Bounds bounds2 = lodgingSearchParams.getBounds();
        if (bounds2 != null && (northeast = bounds2.getNortheast()) != null) {
            coordinatesInput = toCoordinatesInput(northeast);
        }
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(C41063f.m123532s(coordinatesInput2, coordinatesInput));
        AbstractC46506w0 abstractC46506w0M146519c3 = companion.m146519c(lodgingSearchParams.getRegionId());
        AbstractC46506w0 abstractC46506w0M146519c4 = companion.m146519c(selectedHotelId);
        String str = (String) CollectionsKt.firstOrNull(lodgingSearchParams.getDestination());
        if (str == null) {
            str = "";
        }
        return new DestinationInput(abstractC46506w0M146519c, null, abstractC46506w0M146519c2, abstractC46506w0M146519c4, null, abstractC46506w0M146519c3, companion.m146519c(str), 18, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final LodgingSearchParams toLodgingSearchParams(@NotNull LodgingSRPParams lodgingSRPParams) {
        Intrinsics.checkNotNullParameter(lodgingSRPParams, "<this>");
        LodgingSearchParams.Builder builder = new LodgingSearchParams.Builder(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        applyDestinationData(lodgingSRPParams.getDestination(), builder);
        applyDateRange(lodgingSRPParams, builder);
        applyGuests(lodgingSRPParams, builder);
        applyFlexibleDates(lodgingSRPParams.getFlexibleDates(), builder);
        applyFilterSelections(lodgingSRPParams, builder);
        return builder.build();
    }

    @NotNull
    public static final PrimaryPropertyCriteriaInput toPrimaryPropertyCriteriaInput(@NotNull LodgingSearchParams lodgingSearchParams) {
        Intrinsics.checkNotNullParameter(lodgingSearchParams, "<this>");
        return new PrimaryPropertyCriteriaInput(AbstractC46506w0.INSTANCE.m146519c(toDateRange(lodgingSearchParams)), toDestinationInput(lodgingSearchParams), FlexibleSearchMappersKt.toFlexibleSearchInput(lodgingSearchParams), toRooms(lodgingSearchParams));
    }

    private static final List<RoomInput> toRooms(LodgingSearchParams lodgingSearchParams) {
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        if (lodgingSearchParams.getAdultRoomsMap().isEmpty()) {
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            List<Integer> children = lodgingSearchParams.getChildren();
            ArrayList arrayList3 = new ArrayList(C41064g.m123540y(children, 10));
            Iterator<T> it = children.iterator();
            while (it.hasNext()) {
                arrayList3.add(new ChildInput(((Number) it.next()).intValue()));
            }
            arrayList2.add(new RoomInput(lodgingSearchParams.getAdults(), companion.m146519c(arrayList3)));
            return arrayList2;
        }
        for (Map.Entry entry : C41076s.m123586h(lodgingSearchParams.getAdultRoomsMap()).entrySet()) {
            Integer num = (Integer) entry.getKey();
            Integer num2 = (Integer) entry.getValue();
            List<Integer> list = lodgingSearchParams.getChildrenRoomsMap().get(num);
            if (list != null) {
                List<Integer> list2 = list;
                arrayList = new ArrayList(C41064g.m123540y(list2, 10));
                Iterator<T> it4 = list2.iterator();
                while (it4.hasNext()) {
                    arrayList.add(new ChildInput(((Number) it4.next()).intValue()));
                }
            } else {
                arrayList = null;
            }
            Intrinsics.m123812g(num2);
            arrayList2.add(new RoomInput(num2.intValue(), AbstractC46506w0.INSTANCE.m146519c(arrayList)));
        }
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.expedia.data.lodging.LodgingSearchParams withMergedFiltersFrom(@org.jetbrains.annotations.NotNull com.expedia.data.lodging.LodgingSearchParams r27, com.expedia.data.lodging.LodgingSearchParams r28) {
        /*
            r1 = r27
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r0 = 0
            if (r28 == 0) goto Lf
            java.util.List r2 = r28.getDestination()
            goto L10
        Lf:
            r2 = r0
        L10:
            if (r2 == 0) goto L23
            java.util.List r2 = r28.getDestination()
            java.util.List r3 = r1.getDestination()
            boolean r2 = kotlin.jvm.internal.Intrinsics.m123810e(r2, r3)
            if (r2 != 0) goto L21
            goto L23
        L21:
            r2 = 0
            goto L24
        L23:
            r2 = 1
        L24:
            if (r28 == 0) goto L31
            com.expedia.data.UniversalFilterParams r3 = r28.getFilterParams()
            if (r3 == 0) goto L31
            if (r2 != 0) goto L2f
            r0 = r3
        L2f:
            if (r0 != 0) goto L3e
        L31:
            com.expedia.data.UniversalFilterParams r2 = new com.expedia.data.UniversalFilterParams
            r7 = 15
            r8 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r0 = r2
        L3e:
            com.expedia.data.UniversalFilterParams r2 = r1.getFilterParams()
            com.expedia.data.UniversalFilterParams r9 = mergeFilterSelections(r2, r0, r1)
            r25 = 8388479(0x7fff7f, float:1.1754763E-38)
            r26 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            com.expedia.data.lodging.LodgingSearchParams r0 = com.expedia.data.lodging.LodgingSearchParams.copy$default(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.data.mappers.productsearch.LodgingSearchParamsTransformerKt.withMergedFiltersFrom(com.expedia.data.lodging.LodgingSearchParams, com.expedia.data.lodging.LodgingSearchParams):com.expedia.data.lodging.LodgingSearchParams");
    }
}
