package com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice;

import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ak2;
import org.jetbrains.annotations.NotNull;
import z10.EGUisMicroMessageFragment;

/* compiled from: TypeAheadResponse.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000e\n\u0002\b+\b\u0087\b\u0018\u00002\u00020\u0001B§\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t\u0012\u001a\b\u0002\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\f0\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u001c\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tHÆ\u0003¢\u0006\u0004\b!\u0010\"J\"\u0010#\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\f0\tHÆ\u0003¢\u0006\u0004\b#\u0010\"J\u0012\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\b,\u0010-J\u0012\u0010.\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b.\u0010\u001bJ¸\u0001\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t2\u001a\b\u0002\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\f0\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b/\u00100J\u0010\u00102\u001a\u000201HÖ\u0001¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b4\u00105J\u001a\u00107\u001a\u00020\u00072\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b7\u00108R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00109\u001a\u0004\b:\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010;\u001a\u0004\b<\u0010\u001dR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010;\u001a\u0004\b=\u0010\u001d\"\u0004\b>\u0010?R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010@\u001a\u0004\bA\u0010 \"\u0004\bB\u0010CR.\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010D\u001a\u0004\bE\u0010\"\"\u0004\bF\u0010GR4\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\f0\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010D\u001a\u0004\bH\u0010\"\"\u0004\bI\u0010GR$\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010J\u001a\u0004\b\u000e\u0010%\"\u0004\bK\u0010LR$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010M\u001a\u0004\bN\u0010'\"\u0004\bO\u0010PR$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010Q\u001a\u0004\bR\u0010)\"\u0004\bS\u0010TR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010U\u001a\u0004\bV\u0010+\"\u0004\bW\u0010XR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010Y\u001a\u0004\bZ\u0010-R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u00109\u001a\u0004\b[\u0010\u001b¨\u0006\\"}, m122960d2 = {"Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;", "", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "destination", "Ljava/time/LocalDate;", "checkIn", "checkOut", "", ShoppingDeeplinkValues.PARAMS_SHOP_WITH_POINTS, "", "", "multiRoomAdults", "", "multiRoomChildren", "isPetsChecked", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FlexibleDates;", "flexibleDates", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FilterValue;", "filterValue", "Lz10/l;", "adaptExSuccessEventDatePrefill", "Lmd0/ak2;", "packageType", "origin", "<init>", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Ljava/time/LocalDate;Ljava/time/LocalDate;ZLjava/util/Map;Ljava/util/Map;Ljava/lang/Boolean;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FlexibleDates;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FilterValue;Lz10/l;Lmd0/ak2;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;)V", "component1", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "component2", "()Ljava/time/LocalDate;", "component3", "component4", "()Z", "component5", "()Ljava/util/Map;", "component6", "component7", "()Ljava/lang/Boolean;", "component8", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FlexibleDates;", "component9", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FilterValue;", "component10", "()Lz10/l;", "component11", "()Lmd0/ak2;", "component12", "copy", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Ljava/time/LocalDate;Ljava/time/LocalDate;ZLjava/util/Map;Ljava/util/Map;Ljava/lang/Boolean;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FlexibleDates;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FilterValue;Lz10/l;Lmd0/ak2;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;)Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "getDestination", "Ljava/time/LocalDate;", "getCheckIn", "getCheckOut", "setCheckOut", "(Ljava/time/LocalDate;)V", "Z", "getShopWithPoints", "setShopWithPoints", "(Z)V", "Ljava/util/Map;", "getMultiRoomAdults", "setMultiRoomAdults", "(Ljava/util/Map;)V", "getMultiRoomChildren", "setMultiRoomChildren", "Ljava/lang/Boolean;", "setPetsChecked", "(Ljava/lang/Boolean;)V", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FlexibleDates;", "getFlexibleDates", "setFlexibleDates", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FlexibleDates;)V", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FilterValue;", "getFilterValue", "setFilterValue", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FilterValue;)V", "Lz10/l;", "getAdaptExSuccessEventDatePrefill", "setAdaptExSuccessEventDatePrefill", "(Lz10/l;)V", "Lmd0/ak2;", "getPackageType", "getOrigin", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class LodgingSRPParams {
    public static final int $stable = 8;
    private EGUisMicroMessageFragment adaptExSuccessEventDatePrefill;
    private final LocalDate checkIn;
    private LocalDate checkOut;
    private final SuggestionV4 destination;
    private FilterValue filterValue;
    private FlexibleDates flexibleDates;
    private Boolean isPetsChecked;

    @NotNull
    private Map<Integer, Integer> multiRoomAdults;

    @NotNull
    private Map<Integer, ? extends List<Integer>> multiRoomChildren;
    private final SuggestionV4 origin;
    private final ak2 packageType;
    private boolean shopWithPoints;

    public LodgingSRPParams(SuggestionV4 suggestionV4, LocalDate localDate, LocalDate localDate2, boolean z14, @NotNull Map<Integer, Integer> multiRoomAdults, @NotNull Map<Integer, ? extends List<Integer>> multiRoomChildren, Boolean bool, FlexibleDates flexibleDates, FilterValue filterValue, EGUisMicroMessageFragment eGUisMicroMessageFragment, ak2 ak2Var, SuggestionV4 suggestionV42) {
        Intrinsics.checkNotNullParameter(multiRoomAdults, "multiRoomAdults");
        Intrinsics.checkNotNullParameter(multiRoomChildren, "multiRoomChildren");
        this.destination = suggestionV4;
        this.checkIn = localDate;
        this.checkOut = localDate2;
        this.shopWithPoints = z14;
        this.multiRoomAdults = multiRoomAdults;
        this.multiRoomChildren = multiRoomChildren;
        this.isPetsChecked = bool;
        this.flexibleDates = flexibleDates;
        this.filterValue = filterValue;
        this.adaptExSuccessEventDatePrefill = eGUisMicroMessageFragment;
        this.packageType = ak2Var;
        this.origin = suggestionV42;
    }

    public static /* synthetic */ LodgingSRPParams copy$default(LodgingSRPParams lodgingSRPParams, SuggestionV4 suggestionV4, LocalDate localDate, LocalDate localDate2, boolean z14, Map map, Map map2, Boolean bool, FlexibleDates flexibleDates, FilterValue filterValue, EGUisMicroMessageFragment eGUisMicroMessageFragment, ak2 ak2Var, SuggestionV4 suggestionV42, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            suggestionV4 = lodgingSRPParams.destination;
        }
        if ((i14 & 2) != 0) {
            localDate = lodgingSRPParams.checkIn;
        }
        if ((i14 & 4) != 0) {
            localDate2 = lodgingSRPParams.checkOut;
        }
        if ((i14 & 8) != 0) {
            z14 = lodgingSRPParams.shopWithPoints;
        }
        if ((i14 & 16) != 0) {
            map = lodgingSRPParams.multiRoomAdults;
        }
        if ((i14 & 32) != 0) {
            map2 = lodgingSRPParams.multiRoomChildren;
        }
        if ((i14 & 64) != 0) {
            bool = lodgingSRPParams.isPetsChecked;
        }
        if ((i14 & 128) != 0) {
            flexibleDates = lodgingSRPParams.flexibleDates;
        }
        if ((i14 & 256) != 0) {
            filterValue = lodgingSRPParams.filterValue;
        }
        if ((i14 & 512) != 0) {
            eGUisMicroMessageFragment = lodgingSRPParams.adaptExSuccessEventDatePrefill;
        }
        if ((i14 & 1024) != 0) {
            ak2Var = lodgingSRPParams.packageType;
        }
        if ((i14 & 2048) != 0) {
            suggestionV42 = lodgingSRPParams.origin;
        }
        ak2 ak2Var2 = ak2Var;
        SuggestionV4 suggestionV43 = suggestionV42;
        FilterValue filterValue2 = filterValue;
        EGUisMicroMessageFragment eGUisMicroMessageFragment2 = eGUisMicroMessageFragment;
        Boolean bool2 = bool;
        FlexibleDates flexibleDates2 = flexibleDates;
        Map map3 = map;
        Map map4 = map2;
        return lodgingSRPParams.copy(suggestionV4, localDate, localDate2, z14, map3, map4, bool2, flexibleDates2, filterValue2, eGUisMicroMessageFragment2, ak2Var2, suggestionV43);
    }

    /* renamed from: component1, reason: from getter */
    public final SuggestionV4 getDestination() {
        return this.destination;
    }

    /* renamed from: component10, reason: from getter */
    public final EGUisMicroMessageFragment getAdaptExSuccessEventDatePrefill() {
        return this.adaptExSuccessEventDatePrefill;
    }

    /* renamed from: component11, reason: from getter */
    public final ak2 getPackageType() {
        return this.packageType;
    }

    /* renamed from: component12, reason: from getter */
    public final SuggestionV4 getOrigin() {
        return this.origin;
    }

    /* renamed from: component2, reason: from getter */
    public final LocalDate getCheckIn() {
        return this.checkIn;
    }

    /* renamed from: component3, reason: from getter */
    public final LocalDate getCheckOut() {
        return this.checkOut;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getShopWithPoints() {
        return this.shopWithPoints;
    }

    @NotNull
    public final Map<Integer, Integer> component5() {
        return this.multiRoomAdults;
    }

    @NotNull
    public final Map<Integer, List<Integer>> component6() {
        return this.multiRoomChildren;
    }

    /* renamed from: component7, reason: from getter */
    public final Boolean getIsPetsChecked() {
        return this.isPetsChecked;
    }

    /* renamed from: component8, reason: from getter */
    public final FlexibleDates getFlexibleDates() {
        return this.flexibleDates;
    }

    /* renamed from: component9, reason: from getter */
    public final FilterValue getFilterValue() {
        return this.filterValue;
    }

    @NotNull
    public final LodgingSRPParams copy(SuggestionV4 destination, LocalDate checkIn, LocalDate checkOut, boolean shopWithPoints, @NotNull Map<Integer, Integer> multiRoomAdults, @NotNull Map<Integer, ? extends List<Integer>> multiRoomChildren, Boolean isPetsChecked, FlexibleDates flexibleDates, FilterValue filterValue, EGUisMicroMessageFragment adaptExSuccessEventDatePrefill, ak2 packageType, SuggestionV4 origin) {
        Intrinsics.checkNotNullParameter(multiRoomAdults, "multiRoomAdults");
        Intrinsics.checkNotNullParameter(multiRoomChildren, "multiRoomChildren");
        return new LodgingSRPParams(destination, checkIn, checkOut, shopWithPoints, multiRoomAdults, multiRoomChildren, isPetsChecked, flexibleDates, filterValue, adaptExSuccessEventDatePrefill, packageType, origin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingSRPParams)) {
            return false;
        }
        LodgingSRPParams lodgingSRPParams = (LodgingSRPParams) other;
        return Intrinsics.m123810e(this.destination, lodgingSRPParams.destination) && Intrinsics.m123810e(this.checkIn, lodgingSRPParams.checkIn) && Intrinsics.m123810e(this.checkOut, lodgingSRPParams.checkOut) && this.shopWithPoints == lodgingSRPParams.shopWithPoints && Intrinsics.m123810e(this.multiRoomAdults, lodgingSRPParams.multiRoomAdults) && Intrinsics.m123810e(this.multiRoomChildren, lodgingSRPParams.multiRoomChildren) && Intrinsics.m123810e(this.isPetsChecked, lodgingSRPParams.isPetsChecked) && Intrinsics.m123810e(this.flexibleDates, lodgingSRPParams.flexibleDates) && Intrinsics.m123810e(this.filterValue, lodgingSRPParams.filterValue) && Intrinsics.m123810e(this.adaptExSuccessEventDatePrefill, lodgingSRPParams.adaptExSuccessEventDatePrefill) && this.packageType == lodgingSRPParams.packageType && Intrinsics.m123810e(this.origin, lodgingSRPParams.origin);
    }

    public final EGUisMicroMessageFragment getAdaptExSuccessEventDatePrefill() {
        return this.adaptExSuccessEventDatePrefill;
    }

    public final LocalDate getCheckIn() {
        return this.checkIn;
    }

    public final LocalDate getCheckOut() {
        return this.checkOut;
    }

    public final SuggestionV4 getDestination() {
        return this.destination;
    }

    public final FilterValue getFilterValue() {
        return this.filterValue;
    }

    public final FlexibleDates getFlexibleDates() {
        return this.flexibleDates;
    }

    @NotNull
    public final Map<Integer, Integer> getMultiRoomAdults() {
        return this.multiRoomAdults;
    }

    @NotNull
    public final Map<Integer, List<Integer>> getMultiRoomChildren() {
        return this.multiRoomChildren;
    }

    public final SuggestionV4 getOrigin() {
        return this.origin;
    }

    public final ak2 getPackageType() {
        return this.packageType;
    }

    public final boolean getShopWithPoints() {
        return this.shopWithPoints;
    }

    public int hashCode() {
        SuggestionV4 suggestionV4 = this.destination;
        int iHashCode = (suggestionV4 == null ? 0 : suggestionV4.hashCode()) * 31;
        LocalDate localDate = this.checkIn;
        int iHashCode2 = (iHashCode + (localDate == null ? 0 : localDate.hashCode())) * 31;
        LocalDate localDate2 = this.checkOut;
        int iHashCode3 = (((((((iHashCode2 + (localDate2 == null ? 0 : localDate2.hashCode())) * 31) + Boolean.hashCode(this.shopWithPoints)) * 31) + this.multiRoomAdults.hashCode()) * 31) + this.multiRoomChildren.hashCode()) * 31;
        Boolean bool = this.isPetsChecked;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        FlexibleDates flexibleDates = this.flexibleDates;
        int iHashCode5 = (iHashCode4 + (flexibleDates == null ? 0 : flexibleDates.hashCode())) * 31;
        FilterValue filterValue = this.filterValue;
        int iHashCode6 = (iHashCode5 + (filterValue == null ? 0 : filterValue.hashCode())) * 31;
        EGUisMicroMessageFragment eGUisMicroMessageFragment = this.adaptExSuccessEventDatePrefill;
        int iHashCode7 = (iHashCode6 + (eGUisMicroMessageFragment == null ? 0 : eGUisMicroMessageFragment.hashCode())) * 31;
        ak2 ak2Var = this.packageType;
        int iHashCode8 = (iHashCode7 + (ak2Var == null ? 0 : ak2Var.hashCode())) * 31;
        SuggestionV4 suggestionV42 = this.origin;
        return iHashCode8 + (suggestionV42 != null ? suggestionV42.hashCode() : 0);
    }

    public final Boolean isPetsChecked() {
        return this.isPetsChecked;
    }

    public final void setAdaptExSuccessEventDatePrefill(EGUisMicroMessageFragment eGUisMicroMessageFragment) {
        this.adaptExSuccessEventDatePrefill = eGUisMicroMessageFragment;
    }

    public final void setCheckOut(LocalDate localDate) {
        this.checkOut = localDate;
    }

    public final void setFilterValue(FilterValue filterValue) {
        this.filterValue = filterValue;
    }

    public final void setFlexibleDates(FlexibleDates flexibleDates) {
        this.flexibleDates = flexibleDates;
    }

    public final void setMultiRoomAdults(@NotNull Map<Integer, Integer> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.multiRoomAdults = map;
    }

    public final void setMultiRoomChildren(@NotNull Map<Integer, ? extends List<Integer>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.multiRoomChildren = map;
    }

    public final void setPetsChecked(Boolean bool) {
        this.isPetsChecked = bool;
    }

    public final void setShopWithPoints(boolean z14) {
        this.shopWithPoints = z14;
    }

    @NotNull
    public String toString() {
        return "LodgingSRPParams(destination=" + this.destination + ", checkIn=" + this.checkIn + ", checkOut=" + this.checkOut + ", shopWithPoints=" + this.shopWithPoints + ", multiRoomAdults=" + this.multiRoomAdults + ", multiRoomChildren=" + this.multiRoomChildren + ", isPetsChecked=" + this.isPetsChecked + ", flexibleDates=" + this.flexibleDates + ", filterValue=" + this.filterValue + ", adaptExSuccessEventDatePrefill=" + this.adaptExSuccessEventDatePrefill + ", packageType=" + this.packageType + ", origin=" + this.origin + ")";
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ LodgingSRPParams(com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4 r16, java.time.LocalDate r17, java.time.LocalDate r18, boolean r19, java.util.Map r20, java.util.Map r21, java.lang.Boolean r22, com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.FlexibleDates r23, com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.FilterValue r24, z10.EGUisMicroMessageFragment r25, md0.ak2 r26, com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4 r27, int r28, kotlin.jvm.internal.DefaultConstructorMarker r29) {
        /*
            r15 = this;
            r0 = r28
            r1 = r0 & 16
            if (r1 == 0) goto Lc
            java.util.Map r1 = kotlin.collections.C41077t.m123590j()
            r7 = r1
            goto Le
        Lc:
            r7 = r20
        Le:
            r1 = r0 & 32
            if (r1 == 0) goto L18
            java.util.Map r1 = kotlin.collections.C41077t.m123590j()
            r8 = r1
            goto L1a
        L18:
            r8 = r21
        L1a:
            r1 = r0 & 64
            r2 = 0
            if (r1 == 0) goto L21
            r9 = r2
            goto L23
        L21:
            r9 = r22
        L23:
            r1 = r0 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L29
            r10 = r2
            goto L2b
        L29:
            r10 = r23
        L2b:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L31
            r11 = r2
            goto L33
        L31:
            r11 = r24
        L33:
            r1 = r0 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L39
            r12 = r2
            goto L3b
        L39:
            r12 = r25
        L3b:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L41
            r13 = r2
            goto L43
        L41:
            r13 = r26
        L43:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L52
            r14 = r2
            r3 = r16
            r4 = r17
            r5 = r18
            r6 = r19
            r2 = r15
            goto L5d
        L52:
            r14 = r27
            r2 = r15
            r3 = r16
            r4 = r17
            r5 = r18
            r6 = r19
        L5d:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.LodgingSRPParams.<init>(com.eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4, java.time.LocalDate, java.time.LocalDate, boolean, java.util.Map, java.util.Map, java.lang.Boolean, com.eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.FlexibleDates, com.eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.FilterValue, z10.l, md0.ak2, com.eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
