package com.expedia.bookings.extensions;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.hotels.HotelFilterOptions;
import com.expedia.bookings.data.hotels.HotelFlexibleSearchData;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.BooleanValueInput;
import md0.ChildInput;
import md0.DateInput;
import md0.DatePeriodInput;
import md0.DateRangeInput;
import md0.DateTimeInput;
import md0.FlexibleSearchCriteriaInput;
import md0.GroundTransfersJourneyCriteriaInput;
import md0.GroundTransfersLocationInput;
import md0.GroundTransfersNaturalKeyInput;
import md0.GroundTransfersTravelerDetailsInput;
import md0.NotificationOptionalContextJourneyCriteriaInput;
import md0.NotificationOptionalContextJourneyCriteriaLocationInput;
import md0.NumberValueInput;
import md0.OptionalDateTimeRangeInput;
import md0.PaginationInput;
import md0.PrimaryGroundTransfersCriteriaInput;
import md0.PrimaryProductShoppingCriteriaInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.ProductShoppingCriteriaInput;
import md0.PropertyDateRangeInput;
import md0.PropertyMarketingInfoInput;
import md0.PropertySearchCriteriaInput;
import md0.PropertyShopOptionsInput;
import md0.RangeValueInput;
import md0.RoomInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import md0.gf1;
import md0.jc0;
import md0.jc3;
import md0.k10;
import md0.lr2;
import md0.mf1;
import md0.we1;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelSearchParamsGraphQLExtensions.kt */
@Metadata(m122959d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\"\n\u0002\b\n\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\t\u001a\u00020\b*\u00020\u0000¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\u000e\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0019\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010*\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a-\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0010*\u00020\u00002\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0010*\u00020\u0000¢\u0006\u0004\b\u001c\u0010\u0013\u001a\u001f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b \u0010!\u001a\u001f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00042\b\u0010\"\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b#\u0010$\u001a#\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u00042\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0004H\u0002¢\u0006\u0004\b'\u0010(\u001a\u0019\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0\u0010*\u00020\u0000¢\u0006\u0004\b*\u0010\u0013\u001a\u0011\u0010,\u001a\u00020+*\u00020\u0000¢\u0006\u0004\b,\u0010-\u001a#\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0\u0010*\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b/\u00100\u001aC\u00106\u001a\u0004\u0018\u000105*\u00020\u00002\u0006\u00102\u001a\u0002012\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u001d2\u0010\b\u0002\u00104\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0004¢\u0006\u0004\b6\u00107\u001a\u0019\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0\u0010*\u00020\u0000¢\u0006\u0004\b/\u0010\u0013\u001a\u001d\u00109\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002080\u00040\u0010*\u00020\u0000¢\u0006\u0004\b9\u0010\u0013\u001a\u0013\u0010:\u001a\u00020\u000b*\u00020\u000bH\u0002¢\u0006\u0004\b:\u0010;\u001a\u0013\u0010<\u001a\u00020\u000b*\u00020\u000bH\u0002¢\u0006\u0004\b<\u0010;\u001a-\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0\u00040\u0010*\u00020\u00002\u000e\u00104\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0004¢\u0006\u0004\b>\u0010?\u001a\u001d\u0010A\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020@0\u00040\u0010*\u00020\u0000¢\u0006\u0004\bA\u0010\u0013\u001a\u001f\u0010A\u001a\u00020.*\u00020\u00002\f\u0010B\u001a\b\u0012\u0004\u0012\u00020.0\u0010¢\u0006\u0004\bA\u0010C\u001a\u0013\u0010D\u001a\u0004\u0018\u00010.*\u00020\u0000¢\u0006\u0004\bD\u0010E\u001a\u0013\u0010F\u001a\u0004\u0018\u00010.*\u00020\u0000¢\u0006\u0004\bF\u0010E\u001a%\u0010I\u001a\u0004\u0018\u00010.*\u00020\u00002\u0006\u0010G\u001a\u00020@2\b\b\u0002\u0010H\u001a\u00020\u0016¢\u0006\u0004\bI\u0010J\u001a\u0013\u0010K\u001a\u0004\u0018\u00010.*\u00020\u0000¢\u0006\u0004\bK\u0010E\u001a\u0019\u0010M\u001a\b\u0012\u0004\u0012\u00020@0L*\u00020\u0000H\u0002¢\u0006\u0004\bM\u0010N\u001a\u0013\u0010O\u001a\u00020@*\u00020\u0000H\u0002¢\u0006\u0004\bO\u0010P\u001a\u0013\u0010Q\u001a\u00020@*\u00020\u0000H\u0002¢\u0006\u0004\bQ\u0010P\u001a!\u0010R\u001a\n\u0012\u0004\u0012\u00020@\u0018\u00010\u0004*\b\u0012\u0004\u0012\u00020\u000b0\u0004H\u0002¢\u0006\u0004\bR\u0010(\"\u0014\u0010S\u001a\u00020\u001d8\u0006X\u0086T¢\u0006\u0006\n\u0004\bS\u0010T\"\u0014\u0010U\u001a\u00020\u001d8\u0002X\u0082T¢\u0006\u0006\n\u0004\bU\u0010T¨\u0006V"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "Lmd0/h33;", "toPropertyShopOptions", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;)Lmd0/h33;", "", "Lmd0/y63;", "toRoomInput", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;)Ljava/util/List;", "Lmd0/gf2;", "getJourneyCriteria", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;)Lmd0/gf2;", "", "adults", "children", "createRoom", "(ILjava/util/List;)Lmd0/y63;", "Lma/w0;", "Lmd0/k03;", "toDateInput", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;)Lma/w0;", "Lmd0/fm2;", "paginationInput", "", "forceAddRegionName", "Lmd0/w23;", "toCriteria", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;Lmd0/fm2;Z)Lma/w0;", "Lmd0/qx0;", "toFlexSearchCriteria", "", "selectedFlexibleValue", "Lmd0/ic0;", "getFlexibility", "(Ljava/lang/String;)Ljava/util/List;", "mustIncludeWeekend", "getFlexibleSearchRequirement", "(Ljava/lang/Boolean;)Ljava/util/List;", "rawRanges", "Lmd0/lc0;", "getFlexibleSearchRange", "(Ljava/util/List;)Ljava/util/List;", "Lmd0/q13;", "toMarketing", "Lmd0/lw2;", "toPrimaryCriteria", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;)Lmd0/lw2;", "Lmd0/ge3;", "toSecondaryCriteria", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;Lmd0/fm2;)Lma/w0;", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", CarConstants.KEY_LINE_OF_BUSINESS, "propertyID", "selectedGTOffers", "Lmd0/ty2;", "toProductShoppingCriteriaInput", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;Lcom/expedia/bookings/platformfeatures/LineOfBusiness;Lmd0/fm2;Ljava/lang/String;Ljava/util/List;)Lmd0/ty2;", "Lmd0/i43;", "getRanges", "roundToNext100", "(I)I", "roundToPrevious100", "Lmd0/kf1;", "toGTNaturalKeyInput", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;Ljava/util/List;)Lma/w0;", "Lmd0/t93;", "updateSelections", "addedSecondaryCriteria", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;Lma/w0;)Lmd0/ge3;", "removeNeighbourhoodCriteria", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;)Lmd0/ge3;", "removeUpsellToastCriteria", "newCategorySelection", "shouldAddSelectedCategory", "applyThematicSearchCriteria", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;Lmd0/t93;Z)Lmd0/ge3;", "removeThematicSearchCriteria", "", "getSelectionForDeeplinkFilters", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;)Ljava/util/Set;", "getSelectionForDeeplinkSortOption", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;)Lmd0/t93;", "getSelectionForRewards", "toStarRangeDeeplinkSelection", "INCLUDE_WEEKEND_REQUIREMENT", "Ljava/lang/String;", "DEFAULT_DATE_FORMAT", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class HotelSearchParamsGraphQLExtensionsKt {

    @NotNull
    private static final String DEFAULT_DATE_FORMAT = "yyyy-MM-dd";

    @NotNull
    public static final String INCLUDE_WEEKEND_REQUIREMENT = "INCLUDE_WEEKEND";

    public static final ShoppingSearchCriteriaInput applyThematicSearchCriteria(@NotNull HotelSearchParams hotelSearchParams, @NotNull SelectedValueInput newCategorySelection, boolean z14) {
        List arrayList;
        Object next;
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
        List<SelectedValueInput> listM146515a;
        Intrinsics.checkNotNullParameter(hotelSearchParams, "<this>");
        Intrinsics.checkNotNullParameter(newCategorySelection, "newCategorySelection");
        ShoppingSearchCriteriaInput filterCriteria = hotelSearchParams.getFilterCriteria();
        if (filterCriteria == null || (abstractC46506w0M150482g = filterCriteria.m150482g()) == null || (listM146515a = abstractC46506w0M150482g.m146515a()) == null || (arrayList = CollectionsKt.m123358t1(listM146515a)) == null) {
            arrayList = new ArrayList();
        }
        List list = arrayList;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            SelectedValueInput selectedValueInput = (SelectedValueInput) next;
            if (Intrinsics.m123810e(newCategorySelection.getId(), Constants.HOTEL_FILTER_THEMATIC_SEARCH) && Intrinsics.m123810e(selectedValueInput.getValue(), newCategorySelection.getValue()) && Intrinsics.m123810e(selectedValueInput.getId(), newCategorySelection.getId()) && !z14) {
                break;
            }
        }
        SelectedValueInput selectedValueInput2 = (SelectedValueInput) next;
        if (selectedValueInput2 == null) {
            final Function1 function1 = new Function1() { // from class: com.expedia.bookings.extensions.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(HotelSearchParamsGraphQLExtensionsKt.applyThematicSearchCriteria$lambda$39$lambda$37((SelectedValueInput) obj));
                }
            };
            arrayList.removeIf(new Predicate() { // from class: com.expedia.bookings.extensions.i
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return HotelSearchParamsGraphQLExtensionsKt.applyThematicSearchCriteria$lambda$39$lambda$38(function1, obj);
                }
            });
            arrayList.add(newCategorySelection);
            ShoppingSearchCriteriaInput filterCriteria2 = hotelSearchParams.getFilterCriteria();
            if (filterCriteria2 != null) {
                return ShoppingSearchCriteriaInput.m150476b(filterCriteria2, null, null, null, null, AbstractC46506w0.INSTANCE.m146519c(arrayList), 15, null);
            }
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.m123810e(((SelectedValueInput) obj).getId(), selectedValueInput2 != null ? selectedValueInput2.getId() : null)) {
                arrayList2.add(obj);
            }
        }
        ShoppingSearchCriteriaInput filterCriteria3 = hotelSearchParams.getFilterCriteria();
        if (filterCriteria3 != null) {
            return ShoppingSearchCriteriaInput.m150476b(filterCriteria3, null, null, null, null, AbstractC46506w0.INSTANCE.m146519c(arrayList2), 15, null);
        }
        return null;
    }

    public static /* synthetic */ ShoppingSearchCriteriaInput applyThematicSearchCriteria$default(HotelSearchParams hotelSearchParams, SelectedValueInput selectedValueInput, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return applyThematicSearchCriteria(hotelSearchParams, selectedValueInput, z14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean applyThematicSearchCriteria$lambda$39$lambda$37(SelectedValueInput it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.m123810e(it.getId(), Constants.HOTEL_FILTER_THEMATIC_SEARCH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean applyThematicSearchCriteria$lambda$39$lambda$38(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    private static final RoomInput createRoom(int i14, List<Integer> list) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        List<Integer> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new ChildInput(((Number) it.next()).intValue()));
        }
        return new RoomInput(i14, companion.m146519c(arrayList));
    }

    private static final List<DatePeriodInput> getFlexibility(String str) throws NumberFormatException {
        AbstractC46506w0 abstractC46506w0M146517a;
        if (str == null || str.length() == 0) {
            return C41063f.m123527n();
        }
        try {
            List listSplit$default = StringsKt.split$default(str, new String[]{","}, false, 0, 6, null);
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listSplit$default, 10));
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                arrayList.add(StringsKt.m130352t1((String) it.next()).toString());
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                List listSplit$default2 = StringsKt.split$default((String) it4.next(), new String[]{"_"}, false, 0, 6, null);
                int size = listSplit$default2.size();
                DatePeriodInput datePeriodInput = null;
                if (size == 2 || size == 3) {
                    int i14 = Integer.parseInt((String) listSplit$default2.get(0));
                    jc0.Companion companion = jc0.INSTANCE;
                    String str2 = (String) listSplit$default2.get(1);
                    Locale locale = Locale.ROOT;
                    String upperCase = str2.toUpperCase(locale);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    jc0 jc0VarM152092b = companion.m152092b(upperCase);
                    if (jc0VarM152092b != jc0.f193590k && i14 > 0) {
                        if (listSplit$default2.size() == 3) {
                            AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
                            k10.Companion companion3 = k10.INSTANCE;
                            String upperCase2 = ((String) listSplit$default2.get(2)).toUpperCase(locale);
                            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                            abstractC46506w0M146517a = companion2.m146518b(companion3.m152482b(upperCase2));
                        } else {
                            abstractC46506w0M146517a = AbstractC46506w0.INSTANCE.m146517a();
                        }
                        datePeriodInput = new DatePeriodInput(abstractC46506w0M146517a, i14, jc0VarM152092b);
                    }
                }
                if (datePeriodInput != null) {
                    arrayList2.add(datePeriodInput);
                }
            }
            return arrayList2;
        } catch (NumberFormatException unused) {
            return C41063f.m123527n();
        }
    }

    private static final List<DateRangeInput> getFlexibleSearchRange(List<String> list) {
        List<String> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            List listSplit$default = StringsKt.split$default((String) it.next(), new String[]{"_"}, false, 0, 6, null);
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listSplit$default, 10));
            Iterator it4 = listSplit$default.iterator();
            while (it4.hasNext()) {
                arrayList2.add(StringsKt.m130352t1((String) it4.next()).toString());
            }
            arrayList.add(arrayList2);
        }
        ArrayList<List> arrayList3 = new ArrayList();
        for (Object obj : arrayList) {
            if (((List) obj).size() == 2) {
                arrayList3.add(obj);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (List list3 : arrayList3) {
            DateRangeInput dateRangeInput = null;
            try {
                ArrayList<LocalDate> arrayList5 = new ArrayList(C41064g.m123540y(list3, 10));
                Iterator it5 = list3.iterator();
                while (it5.hasNext()) {
                    arrayList5.add(LocalDate.parse((String) it5.next(), DateTimeFormatter.ofPattern("yyyy-MM-dd")));
                }
                ArrayList arrayList6 = new ArrayList(C41064g.m123540y(arrayList5, 10));
                for (LocalDate localDate : arrayList5) {
                    arrayList6.add(new DateInput(localDate.getDayOfMonth(), localDate.getMonthValue(), localDate.getYear()));
                }
                dateRangeInput = new DateRangeInput((DateInput) arrayList6.get(1), (DateInput) arrayList6.get(0));
            } catch (IllegalArgumentException | DateTimeParseException unused) {
            }
            if (dateRangeInput != null) {
                arrayList4.add(dateRangeInput);
            }
        }
        return arrayList4;
    }

    private static final List<String> getFlexibleSearchRequirement(Boolean bool) {
        ArrayList arrayList = new ArrayList();
        if (Intrinsics.m123810e(bool, Boolean.TRUE)) {
            arrayList.add("INCLUDE_WEEKEND");
        }
        return arrayList;
    }

    @NotNull
    public static final NotificationOptionalContextJourneyCriteriaInput getJourneyCriteria(@NotNull HotelSearchParams hotelSearchParams) {
        DateRangeInput dateRangeInput;
        Intrinsics.checkNotNullParameter(hotelSearchParams, "<this>");
        String str = hotelSearchParams.getSuggestion().gaiaId;
        if (str == null) {
            str = hotelSearchParams.getSuggestion().cityId;
        }
        org.joda.time.LocalDate checkIn = hotelSearchParams.getCheckIn();
        org.joda.time.LocalDate checkOut = hotelSearchParams.getCheckOut();
        if (checkIn == null || checkOut == null) {
            dateRangeInput = null;
        } else {
            dateRangeInput = new DateRangeInput(LocalDateGraphQLExtensionKt.toDateInput(checkOut), LocalDateGraphQLExtensionKt.toDateInput(checkIn));
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0 = null;
        AbstractC46506w0 abstractC46506w02 = null;
        return new NotificationOptionalContextJourneyCriteriaInput(null, companion.m146519c(dateRangeInput), companion.m146519c(new NotificationOptionalContextJourneyCriteriaLocationInput(null, null, companion.m146519c(str), 3, null)), abstractC46506w0, abstractC46506w02, null, null, null, null, 505, null);
    }

    @NotNull
    public static final AbstractC46506w0<List<RangeValueInput>> getRanges(@NotNull HotelSearchParams hotelSearchParams) {
        Set linkedHashSet;
        String pricingGroup;
        List<String> priceRange;
        AbstractC46506w0<List<RangeValueInput>> abstractC46506w0M150481f;
        List<RangeValueInput> listM146515a;
        Intrinsics.checkNotNullParameter(hotelSearchParams, "<this>");
        ShoppingSearchCriteriaInput filterCriteria = hotelSearchParams.getFilterCriteria();
        if (filterCriteria == null || (abstractC46506w0M150481f = filterCriteria.m150481f()) == null || (listM146515a = abstractC46506w0M150481f.m146515a()) == null || (linkedHashSet = CollectionsKt.m123360u1(listM146515a)) == null) {
            linkedHashSet = new LinkedHashSet();
        }
        HotelFilterOptions filterOptions = hotelSearchParams.getFilterOptions();
        if (filterOptions == null || (pricingGroup = filterOptions.getPricingGroup()) == null) {
            pricingGroup = AppsFlyerConstants.PRICE;
        }
        HotelFilterOptions filterOptions2 = hotelSearchParams.getFilterOptions();
        if (filterOptions2 != null && (priceRange = filterOptions2.getPriceRange()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = priceRange.iterator();
            while (it.hasNext()) {
                Integer intOrNull = StringsKt.toIntOrNull((String) it.next());
                if (intOrNull != null) {
                    arrayList.add(intOrNull);
                }
            }
            Integer num = (Integer) CollectionsKt.m123312O0(arrayList);
            Integer num2 = (Integer) CollectionsKt.m123308K0(arrayList);
            if (num != null && num.intValue() >= 0 && num2 != null) {
                linkedHashSet.add(new RangeValueInput(pricingGroup, roundToNext100(num2.intValue()), roundToPrevious100(num.intValue())));
            }
        }
        return AbstractC46506w0.INSTANCE.m146519c(CollectionsKt.m123352q1(linkedHashSet));
    }

    private static final Set<SelectedValueInput> getSelectionForDeeplinkFilters(HotelSearchParams hotelSearchParams) {
        HashSet<String> hashSet;
        String str;
        List<SelectedValueInput> list;
        String str2;
        List<String> list2;
        String str3;
        List<String> list3;
        String str4;
        List<String> list4;
        List<String> list5;
        List<Integer> filterStarRatings;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        HotelFilterOptions filterOptions = hotelSearchParams.getFilterOptions();
        HashSet<String> amenities = filterOptions != null ? filterOptions.getAmenities() : null;
        HotelFilterOptions filterOptions2 = hotelSearchParams.getFilterOptions();
        List<SelectedValueInput> starRangeDeeplinkSelection = (filterOptions2 == null || (filterStarRatings = filterOptions2.getFilterStarRatings()) == null) ? null : toStarRangeDeeplinkSelection(filterStarRatings);
        HotelFilterOptions filterOptions3 = hotelSearchParams.getFilterOptions();
        Boolean boolValueOf = filterOptions3 != null ? Boolean.valueOf(filterOptions3.getFilterVipOnly()) : null;
        HotelFilterOptions filterOptions4 = hotelSearchParams.getFilterOptions();
        String hotelName = filterOptions4 != null ? filterOptions4.getHotelName() : null;
        HotelFilterOptions filterOptions5 = hotelSearchParams.getFilterOptions();
        String chainId = filterOptions5 != null ? filterOptions5.getChainId() : null;
        HotelFilterOptions filterOptions6 = hotelSearchParams.getFilterOptions();
        List<String> lodgingTypes = filterOptions6 != null ? filterOptions6.getLodgingTypes() : null;
        HotelFilterOptions filterOptions7 = hotelSearchParams.getFilterOptions();
        List<String> propertyTypeGroup = filterOptions7 != null ? filterOptions7.getPropertyTypeGroup() : null;
        HotelFilterOptions filterOptions8 = hotelSearchParams.getFilterOptions();
        List<String> roomsSpacesGroup = filterOptions8 != null ? filterOptions8.getRoomsSpacesGroup() : null;
        HotelFilterOptions filterOptions9 = hotelSearchParams.getFilterOptions();
        List<String> freeCancellationGroup = filterOptions9 != null ? filterOptions9.getFreeCancellationGroup() : null;
        HotelFilterOptions filterOptions10 = hotelSearchParams.getFilterOptions();
        List<String> amenitiesFacilitiesGroup = filterOptions10 != null ? filterOptions10.getAmenitiesFacilitiesGroup() : null;
        HotelFilterOptions filterOptions11 = hotelSearchParams.getFilterOptions();
        List<String> propertyReviewsGroup = filterOptions11 != null ? filterOptions11.getPropertyReviewsGroup() : null;
        HotelFilterOptions filterOptions12 = hotelSearchParams.getFilterOptions();
        List<String> houseRulesGroup = filterOptions12 != null ? filterOptions12.getHouseRulesGroup() : null;
        HotelFilterOptions filterOptions13 = hotelSearchParams.getFilterOptions();
        List<String> propertiesGoodForGroup = filterOptions13 != null ? filterOptions13.getPropertiesGoodForGroup() : null;
        HotelFilterOptions filterOptions14 = hotelSearchParams.getFilterOptions();
        List<String> neighborhoodGroup = filterOptions14 != null ? filterOptions14.getNeighborhoodGroup() : null;
        HotelFilterOptions filterOptions15 = hotelSearchParams.getFilterOptions();
        List<String> locationGroup = filterOptions15 != null ? filterOptions15.getLocationGroup() : null;
        HotelFilterOptions filterOptions16 = hotelSearchParams.getFilterOptions();
        List<String> nearbyActivitiesGroup = filterOptions16 != null ? filterOptions16.getNearbyActivitiesGroup() : null;
        HotelFilterOptions filterOptions17 = hotelSearchParams.getFilterOptions();
        List<String> premierHostGroup = filterOptions17 != null ? filterOptions17.getPremierHostGroup() : null;
        HotelFilterOptions filterOptions18 = hotelSearchParams.getFilterOptions();
        List<String> safetyGroup = filterOptions18 != null ? filterOptions18.getSafetyGroup() : null;
        HotelFilterOptions filterOptions19 = hotelSearchParams.getFilterOptions();
        List<String> accessibilityFeaturesGroup = filterOptions19 != null ? filterOptions19.getAccessibilityFeaturesGroup() : null;
        HotelFilterOptions filterOptions20 = hotelSearchParams.getFilterOptions();
        List<String> bookingOptionsGroup = filterOptions20 != null ? filterOptions20.getBookingOptionsGroup() : null;
        HotelFilterOptions filterOptions21 = hotelSearchParams.getFilterOptions();
        List<String> discountsGroup = filterOptions21 != null ? filterOptions21.getDiscountsGroup() : null;
        HotelFilterOptions filterOptions22 = hotelSearchParams.getFilterOptions();
        List<String> virtualTourGroup = filterOptions22 != null ? filterOptions22.getVirtualTourGroup() : null;
        HotelFilterOptions filterOptions23 = hotelSearchParams.getFilterOptions();
        String pricingGroup = filterOptions23 != null ? filterOptions23.getPricingGroup() : null;
        HotelFilterOptions filterOptions24 = hotelSearchParams.getFilterOptions();
        if (filterOptions24 != null) {
            String bedroomCountGt = filterOptions24.getBedroomCountGt();
            hashSet = amenities;
            str = bedroomCountGt;
        } else {
            hashSet = amenities;
            str = null;
        }
        HotelFilterOptions filterOptions25 = hotelSearchParams.getFilterOptions();
        if (filterOptions25 != null) {
            String usBathroomCountGt = filterOptions25.getUsBathroomCountGt();
            list = starRangeDeeplinkSelection;
            str2 = usBathroomCountGt;
        } else {
            list = starRangeDeeplinkSelection;
            str2 = null;
        }
        HotelFilterOptions filterOptions26 = hotelSearchParams.getFilterOptions();
        List<String> mealPlan = filterOptions26 != null ? filterOptions26.getMealPlan() : null;
        HotelFilterOptions filterOptions27 = hotelSearchParams.getFilterOptions();
        if (filterOptions27 != null) {
            String guestRating = filterOptions27.getGuestRating();
            list2 = lodgingTypes;
            str3 = guestRating;
        } else {
            list2 = lodgingTypes;
            str3 = null;
        }
        HotelFilterOptions filterOptions28 = hotelSearchParams.getFilterOptions();
        List<String> paymentType = filterOptions28 != null ? filterOptions28.getPaymentType() : null;
        HotelFilterOptions filterOptions29 = hotelSearchParams.getFilterOptions();
        if (filterOptions29 != null) {
            String stayOptionsGroup = filterOptions29.getStayOptionsGroup();
            list3 = propertyTypeGroup;
            str4 = stayOptionsGroup;
        } else {
            list3 = propertyTypeGroup;
            str4 = null;
        }
        HotelFilterOptions filterOptions30 = hotelSearchParams.getFilterOptions();
        List<String> rewards = filterOptions30 != null ? filterOptions30.getRewards() : null;
        HotelFilterOptions filterOptions31 = hotelSearchParams.getFilterOptions();
        List<String> accessibility = filterOptions31 != null ? filterOptions31.getAccessibility() : null;
        HotelFilterOptions filterOptions32 = hotelSearchParams.getFilterOptions();
        List<String> travelerType = filterOptions32 != null ? filterOptions32.getTravelerType() : null;
        HotelFilterOptions filterOptions33 = hotelSearchParams.getFilterOptions();
        List<String> hotelBrand = filterOptions33 != null ? filterOptions33.getHotelBrand() : null;
        HotelFilterOptions filterOptions34 = hotelSearchParams.getFilterOptions();
        List<String> bedroomFilter = filterOptions34 != null ? filterOptions34.getBedroomFilter() : null;
        List<String> list6 = roomsSpacesGroup;
        if (Intrinsics.m123810e(boolValueOf, Boolean.TRUE)) {
            list4 = freeCancellationGroup;
            linkedHashSet.add(new SelectedValueInput("rewards", Constants.HOTEL_FILTER_VIP_VALUE));
        } else {
            list4 = freeCancellationGroup;
        }
        if (list != null) {
            linkedHashSet.addAll(list);
        }
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(new SelectedValueInput(Constants.HOTEL_FILTER_AMENITIES_KEY, (String) it.next()));
                it = it;
                amenitiesFacilitiesGroup = amenitiesFacilitiesGroup;
            }
            list5 = amenitiesFacilitiesGroup;
            Unit unit = Unit.f159932a;
        } else {
            list5 = amenitiesFacilitiesGroup;
        }
        if (hotelName != null) {
            linkedHashSet.add(new SelectedValueInput(Constants.HOTEL_FILTER_HOTEL_NAME, hotelName));
        }
        if (chainId != null) {
            linkedHashSet.add(new SelectedValueInput(Constants.HOTEL_FILTER_CHAIN, chainId));
        }
        if (list2 != null) {
            List<String> list7 = list2;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list7, 10));
            Iterator<T> it4 = list7.iterator();
            while (it4.hasNext()) {
                arrayList.add(Boolean.valueOf(linkedHashSet.add(new SelectedValueInput("lodging", (String) it4.next()))));
            }
        }
        if (list3 != null) {
            List<String> list8 = list3;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list8, 10));
            Iterator<T> it5 = list8.iterator();
            while (it5.hasNext()) {
                arrayList2.add(Boolean.valueOf(linkedHashSet.add(new SelectedValueInput(Constants.HOTEL_FILTER_PROPERTY_TYPE_GROUP, (String) it5.next()))));
            }
        }
        if (list6 != null) {
            List<String> list9 = list6;
            ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list9, 10));
            Iterator<T> it6 = list9.iterator();
            while (it6.hasNext()) {
                arrayList3.add(Boolean.valueOf(linkedHashSet.add(new SelectedValueInput(Constants.HOTEL_FILTER_ROOMS_SPACES_GROUP, (String) it6.next()))));
            }
        }
        if (list4 != null) {
            List<String> list10 = list4;
            ArrayList arrayList4 = new ArrayList(C41064g.m123540y(list10, 10));
            Iterator<T> it7 = list10.iterator();
            while (it7.hasNext()) {
                arrayList4.add(Boolean.valueOf(linkedHashSet.add(new SelectedValueInput(Constants.HOTEL_FILTER_FREE_CANCELLATION_GROUP_KEY, (String) it7.next()))));
            }
        }
        if (list5 != null) {
            List<String> list11 = list5;
            ArrayList arrayList5 = new ArrayList(C41064g.m123540y(list11, 10));
            Iterator<T> it8 = list11.iterator();
            while (it8.hasNext()) {
                arrayList5.add(Boolean.valueOf(linkedHashSet.add(new SelectedValueInput(Constants.HOTEL_FILTER_AMENITIES_FACILITIES_GROUP, (String) it8.next()))));
            }
        }
        if (propertyReviewsGroup != null) {
            List<String> list12 = propertyReviewsGroup;
            ArrayList arrayList6 = new ArrayList(C41064g.m123540y(list12, 10));
            Iterator<T> it9 = list12.iterator();
            while (it9.hasNext()) {
                arrayList6.add(Boolean.valueOf(linkedHashSet.add(new SelectedValueInput(Constants.HOTEL_FILTER_PROPERTY_REVIEWS_GROUP, (String) it9.next()))));
            }
        }
        if (houseRulesGroup != null) {
            List<String> list13 = houseRulesGroup;
            ArrayList arrayList7 = new ArrayList(C41064g.m123540y(list13, 10));
            Iterator<T> it10 = list13.iterator();
            while (it10.hasNext()) {
                arrayList7.add(Boolean.valueOf(linkedHashSet.add(new SelectedValueInput("house_rules_group", (String) it10.next()))));
            }
        }
        if (propertiesGoodForGroup != null) {
            List<String> list14 = propertiesGoodForGroup;
            ArrayList arrayList8 = new ArrayList(C41064g.m123540y(list14, 10));
            Iterator<T> it11 = list14.iterator();
            while (it11.hasNext()) {
                arrayList8.add(Boolean.valueOf(linkedHashSet.add(new SelectedValueInput(Constants.HOTEL_FILTER_PROPERTIES_GOOD_FOR_GROUP, (String) it11.next()))));
            }
        }
        if (neighborhoodGroup != null) {
            List<String> list15 = neighborhoodGroup;
            ArrayList arrayList9 = new ArrayList(C41064g.m123540y(list15, 10));
            Iterator<T> it12 = list15.iterator();
            while (it12.hasNext()) {
                arrayList9.add(Boolean.valueOf(linkedHashSet.add(new SelectedValueInput(Constants.HOTEL_FILTER_NEIGHBORHOOD_GROUP, (String) it12.next()))));
            }
        }
        if (locationGroup != null) {
            List<String> list16 = locationGroup;
            ArrayList arrayList10 = new ArrayList(C41064g.m123540y(list16, 10));
            Iterator<T> it13 = list16.iterator();
            while (it13.hasNext()) {
                arrayList10.add(Boolean.valueOf(linkedHashSet.add(new SelectedValueInput(Constants.HOTEL_FILTER_LOCATION_GROUP, (String) it13.next()))));
            }
        }
        if (nearbyActivitiesGroup != null) {
            List<String> list17 = nearbyActivitiesGroup;
            ArrayList arrayList11 = new ArrayList(C41064g.m123540y(list17, 10));
            Iterator<T> it14 = list17.iterator();
            while (it14.hasNext()) {
                arrayList11.add(Boolean.valueOf(linkedHashSet.add(new SelectedValueInput(Constants.HOTEL_FILTER_NEARBY_ACTIVITIES_GROUP, (String) it14.next()))));
            }
        }
        if (premierHostGroup != null) {
            List<String> list18 = premierHostGroup;
            ArrayList arrayList12 = new ArrayList(C41064g.m123540y(list18, 10));
            Iterator<T> it15 = list18.iterator();
            while (it15.hasNext()) {
                arrayList12.add(Boolean.valueOf(linkedHashSet.add(new SelectedValueInput(Constants.HOTEL_FILTER_PREMIER_HOST_GROUP, (String) it15.next()))));
            }
        }
        if (safetyGroup != null) {
            List<String> list19 = safetyGroup;
            ArrayList arrayList13 = new ArrayList(C41064g.m123540y(list19, 10));
            Iterator<T> it16 = list19.iterator();
            while (it16.hasNext()) {
                arrayList13.add(Boolean.valueOf(linkedHashSet.add(new SelectedValueInput(Constants.HOTEL_FILTER_SAFETY_GROUP, (String) it16.next()))));
            }
        }
        if (accessibilityFeaturesGroup != null) {
            List<String> list20 = accessibilityFeaturesGroup;
            ArrayList arrayList14 = new ArrayList(C41064g.m123540y(list20, 10));
            Iterator<T> it17 = list20.iterator();
            while (it17.hasNext()) {
                arrayList14.add(Boolean.valueOf(linkedHashSet.add(new SelectedValueInput(Constants.HOTEL_FILTER_ACCESSIBILITY_FEATURE_GROUP, (String) it17.next()))));
            }
        }
        if (bookingOptionsGroup != null) {
            List<String> list21 = bookingOptionsGroup;
            ArrayList arrayList15 = new ArrayList(C41064g.m123540y(list21, 10));
            Iterator<T> it18 = list21.iterator();
            while (it18.hasNext()) {
                arrayList15.add(Boolean.valueOf(linkedHashSet.add(new SelectedValueInput(Constants.HOTEL_FILTER_BOOKING_OPTIONS_GROUP, (String) it18.next()))));
            }
        }
        if (discountsGroup != null) {
            List<String> list22 = discountsGroup;
            ArrayList arrayList16 = new ArrayList(C41064g.m123540y(list22, 10));
            Iterator<T> it19 = list22.iterator();
            while (it19.hasNext()) {
                arrayList16.add(Boolean.valueOf(linkedHashSet.add(new SelectedValueInput(Constants.HOTEL_FILTER_DISCOUNTS_GROUP, (String) it19.next()))));
            }
        }
        if (virtualTourGroup != null) {
            List<String> list23 = virtualTourGroup;
            ArrayList arrayList17 = new ArrayList(C41064g.m123540y(list23, 10));
            Iterator<T> it20 = list23.iterator();
            while (it20.hasNext()) {
                arrayList17.add(Boolean.valueOf(linkedHashSet.add(new SelectedValueInput(Constants.HOTEL_FILTER_VIRTUAL_TOUR_GROUP, (String) it20.next()))));
            }
        }
        if (pricingGroup != null) {
            linkedHashSet.add(new SelectedValueInput(Constants.HOTEL_FILTER_PRICING_GROUP, pricingGroup));
        }
        if (str != null) {
            linkedHashSet.add(new SelectedValueInput(Constants.HOTEL_FILTER_BEDROOM_COUNT, str));
        }
        if (str2 != null) {
            linkedHashSet.add(new SelectedValueInput(Constants.HOTEL_FILTER_US_BATHROOM_COUNT, str2));
        }
        if (mealPlan != null) {
            Iterator<T> it21 = mealPlan.iterator();
            while (it21.hasNext()) {
                linkedHashSet.add(new SelectedValueInput(Constants.HOTEL_FILTER_MEAL_PLAN_KEY, (String) it21.next()));
            }
            Unit unit2 = Unit.f159932a;
        }
        if (str3 != null) {
            linkedHashSet.add(new SelectedValueInput("guestRating", str3));
        }
        if (paymentType != null) {
            Iterator<T> it22 = paymentType.iterator();
            while (it22.hasNext()) {
                linkedHashSet.add(new SelectedValueInput(Constants.HOTEL_FILTER_PAYMENT_TYPE_KEY, (String) it22.next()));
            }
            Unit unit3 = Unit.f159932a;
        }
        if (str4 != null) {
            linkedHashSet.add(new SelectedValueInput(Constants.HOTEL_FILTER_STAY_OPTIONS_GROUP, str4));
        }
        if (rewards != null) {
            Iterator<T> it23 = rewards.iterator();
            while (it23.hasNext()) {
                linkedHashSet.add(new SelectedValueInput("rewards", (String) it23.next()));
            }
            Unit unit4 = Unit.f159932a;
        }
        if (accessibility != null) {
            Iterator<T> it24 = accessibility.iterator();
            while (it24.hasNext()) {
                linkedHashSet.add(new SelectedValueInput(Constants.HOTEL_FILTER_ACCESSIBILITY, (String) it24.next()));
            }
            Unit unit5 = Unit.f159932a;
        }
        if (travelerType != null) {
            Iterator<T> it25 = travelerType.iterator();
            while (it25.hasNext()) {
                linkedHashSet.add(new SelectedValueInput(Constants.HOTEL_FILTER_TRAVELER_TYPE, (String) it25.next()));
            }
            Unit unit6 = Unit.f159932a;
        }
        if (hotelBrand != null) {
            Iterator<T> it26 = hotelBrand.iterator();
            while (it26.hasNext()) {
                linkedHashSet.add(new SelectedValueInput(Constants.HOTEL_FILTER_HOTEL_BRAND, (String) it26.next()));
            }
            Unit unit7 = Unit.f159932a;
        }
        if (bedroomFilter != null) {
            Iterator<T> it27 = bedroomFilter.iterator();
            while (it27.hasNext()) {
                linkedHashSet.add(new SelectedValueInput(Constants.HOTEL_FILTER_BEDROOM, (String) it27.next()));
            }
            Unit unit8 = Unit.f159932a;
        }
        return linkedHashSet;
    }

    private static final SelectedValueInput getSelectionForDeeplinkSortOption(HotelSearchParams hotelSearchParams) {
        String strName;
        HotelFilterOptions filterOptions = hotelSearchParams.getFilterOptions();
        if (filterOptions == null || (strName = filterOptions.getSort()) == null) {
            strName = HotelGraphQLSearchExtensionsKt.toPropertySort(hotelSearchParams.getSortOrder()).name();
        }
        return new SelectedValueInput(Constants.HOTEL_FILTER_SORT_KEY, strName);
    }

    private static final SelectedValueInput getSelectionForRewards(HotelSearchParams hotelSearchParams) {
        return new SelectedValueInput("useRewards", hotelSearchParams.getShopWithPoints() ? Constants.SHOP_WITH_POINTS : Constants.SHOP_WITHOUT_POINTS);
    }

    public static final ShoppingSearchCriteriaInput removeNeighbourhoodCriteria(@NotNull HotelSearchParams hotelSearchParams) {
        List listT1;
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
        List<SelectedValueInput> listM146515a;
        Intrinsics.checkNotNullParameter(hotelSearchParams, "<this>");
        ShoppingSearchCriteriaInput filterCriteria = hotelSearchParams.getFilterCriteria();
        if (filterCriteria == null || (abstractC46506w0M150482g = filterCriteria.m150482g()) == null || (listM146515a = abstractC46506w0M150482g.m146515a()) == null) {
            listT1 = null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM146515a) {
                if (!Intrinsics.m123810e(((SelectedValueInput) obj).getId(), Constants.HOTEL_FILTER_EXPLORE_REGION_ID)) {
                    arrayList.add(obj);
                }
            }
            listT1 = CollectionsKt.m123358t1(arrayList);
        }
        ShoppingSearchCriteriaInput filterCriteria2 = hotelSearchParams.getFilterCriteria();
        if (filterCriteria2 != null) {
            return ShoppingSearchCriteriaInput.m150476b(filterCriteria2, null, null, null, null, AbstractC46506w0.INSTANCE.m146519c(listT1), 15, null);
        }
        return null;
    }

    public static final ShoppingSearchCriteriaInput removeThematicSearchCriteria(@NotNull HotelSearchParams hotelSearchParams) {
        ArrayList arrayList;
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
        List<SelectedValueInput> listM146515a;
        Intrinsics.checkNotNullParameter(hotelSearchParams, "<this>");
        ShoppingSearchCriteriaInput filterCriteria = hotelSearchParams.getFilterCriteria();
        if (filterCriteria == null || (abstractC46506w0M150482g = filterCriteria.m150482g()) == null || (listM146515a = abstractC46506w0M150482g.m146515a()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : listM146515a) {
                if (!Intrinsics.m123810e(((SelectedValueInput) obj).getId(), Constants.HOTEL_FILTER_THEMATIC_SEARCH)) {
                    arrayList.add(obj);
                }
            }
        }
        ShoppingSearchCriteriaInput filterCriteria2 = hotelSearchParams.getFilterCriteria();
        if (filterCriteria2 != null) {
            return ShoppingSearchCriteriaInput.m150476b(filterCriteria2, null, null, null, null, AbstractC46506w0.INSTANCE.m146519c(arrayList), 15, null);
        }
        return null;
    }

    public static final ShoppingSearchCriteriaInput removeUpsellToastCriteria(@NotNull HotelSearchParams hotelSearchParams) {
        List listT1;
        List listT12;
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
        List<SelectedValueInput> listM146515a;
        AbstractC46506w0<List<NumberValueInput>> abstractC46506w0M150479d;
        List<NumberValueInput> listM146515a2;
        Intrinsics.checkNotNullParameter(hotelSearchParams, "<this>");
        ShoppingSearchCriteriaInput filterCriteria = hotelSearchParams.getFilterCriteria();
        if (filterCriteria == null || (abstractC46506w0M150479d = filterCriteria.m150479d()) == null || (listM146515a2 = abstractC46506w0M150479d.m146515a()) == null) {
            listT1 = null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM146515a2) {
                if (!Intrinsics.m123810e(((NumberValueInput) obj).getId(), Constants.UPSELL_NUM_NIGHTS_PARAM)) {
                    arrayList.add(obj);
                }
            }
            listT1 = CollectionsKt.m123358t1(arrayList);
        }
        ShoppingSearchCriteriaInput filterCriteria2 = hotelSearchParams.getFilterCriteria();
        if (filterCriteria2 == null || (abstractC46506w0M150482g = filterCriteria2.m150482g()) == null || (listM146515a = abstractC46506w0M150482g.m146515a()) == null) {
            listT12 = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listM146515a) {
                if (!Intrinsics.m123810e(((SelectedValueInput) obj2).getId(), Constants.UPSELL_DISCOUNT_TYPE_PARAM)) {
                    arrayList2.add(obj2);
                }
            }
            listT12 = CollectionsKt.m123358t1(arrayList2);
        }
        ShoppingSearchCriteriaInput filterCriteria3 = hotelSearchParams.getFilterCriteria();
        if (filterCriteria3 == null) {
            return null;
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return ShoppingSearchCriteriaInput.m150476b(filterCriteria3, null, companion.m146519c(listT1), null, null, companion.m146519c(listT12), 13, null);
    }

    private static final int roundToNext100(int i14) {
        return roundToPrevious100(i14 + 99);
    }

    private static final int roundToPrevious100(int i14) {
        return (i14 / 100) * 100;
    }

    @NotNull
    public static final AbstractC46506w0<PropertySearchCriteriaInput> toCriteria(@NotNull HotelSearchParams hotelSearchParams, PaginationInput paginationInput, boolean z14) {
        Intrinsics.checkNotNullParameter(hotelSearchParams, "<this>");
        return AbstractC46506w0.INSTANCE.m146519c(new PropertySearchCriteriaInput(new PrimaryPropertyCriteriaInput(toDateInput(hotelSearchParams), HotelGraphQLSearchExtensionsKt.toDestinationInput(hotelSearchParams.getSuggestion(), z14), toFlexSearchCriteria(hotelSearchParams), toRoomInput(hotelSearchParams)), paginationInput == null ? toSecondaryCriteria(hotelSearchParams) : toSecondaryCriteria(hotelSearchParams, paginationInput)));
    }

    public static /* synthetic */ AbstractC46506w0 toCriteria$default(HotelSearchParams hotelSearchParams, PaginationInput paginationInput, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            paginationInput = null;
        }
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return toCriteria(hotelSearchParams, paginationInput, z14);
    }

    @NotNull
    public static final AbstractC46506w0<PropertyDateRangeInput> toDateInput(@NotNull HotelSearchParams hotelSearchParams) {
        Intrinsics.checkNotNullParameter(hotelSearchParams, "<this>");
        org.joda.time.LocalDate checkIn = hotelSearchParams.getCheckIn();
        org.joda.time.LocalDate checkOut = hotelSearchParams.getCheckOut();
        return AbstractC46506w0.INSTANCE.m146519c((checkIn == null || checkOut == null) ? null : new PropertyDateRangeInput(LocalDateGraphQLExtensionKt.toBexDateInput(checkIn), LocalDateGraphQLExtensionKt.toBexDateInput(checkOut)));
    }

    @NotNull
    public static final AbstractC46506w0<FlexibleSearchCriteriaInput> toFlexSearchCriteria(@NotNull HotelSearchParams hotelSearchParams) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(hotelSearchParams, "<this>");
        HotelFlexibleSearchData hotelFlexibleSearchData = hotelSearchParams.getHotelFlexibleSearchData();
        if (hotelFlexibleSearchData == null) {
            return AbstractC46506w0.INSTANCE.m146517a();
        }
        List<DatePeriodInput> flexibility = getFlexibility(hotelFlexibleSearchData.getSelectedFlexibleValue());
        List<String> flexibleSearchRequirement = getFlexibleSearchRequirement(hotelFlexibleSearchData.getMustIncludeWeekend());
        List<DateRangeInput> flexibleSearchRange = getFlexibleSearchRange(hotelFlexibleSearchData.getSearchRanges());
        if (flexibility.isEmpty() && flexibleSearchRequirement.isEmpty() && flexibleSearchRange.isEmpty()) {
            return AbstractC46506w0.INSTANCE.m146517a();
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return companion.m146518b(new FlexibleSearchCriteriaInput(flexibility.isEmpty() ? companion.m146517a() : companion.m146518b(flexibility), null, flexibleSearchRequirement.isEmpty() ? companion.m146517a() : companion.m146518b(flexibleSearchRequirement), null, null, flexibleSearchRange.isEmpty() ? companion.m146517a() : companion.m146518b(flexibleSearchRange), 26, null));
    }

    @NotNull
    public static final AbstractC46506w0<List<GroundTransfersNaturalKeyInput>> toGTNaturalKeyInput(@NotNull HotelSearchParams hotelSearchParams, List<String> list) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(hotelSearchParams, "<this>");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        if (list != null) {
            List<String> list2 = list;
            arrayList = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(new GroundTransfersNaturalKeyInput((String) it.next()));
            }
        } else {
            arrayList = null;
        }
        return companion.m146519c(arrayList);
    }

    @NotNull
    public static final AbstractC46506w0<PropertyMarketingInfoInput> toMarketing(@NotNull HotelSearchParams hotelSearchParams) {
        Intrinsics.checkNotNullParameter(hotelSearchParams, "<this>");
        return AbstractC46506w0.INSTANCE.m146519c(hotelSearchParams.getMarketingChannelTypeCode() != null ? new PropertyMarketingInfoInput(null, null, null, null, null, null, null, null, null, null, null, null, null, null, AbstractC46506w0.INSTANCE.m146519c(hotelSearchParams.getMarketingChannelTypeCode()), null, null, null, null, null, null, null, 4177919, null) : null);
    }

    @NotNull
    public static final PrimaryPropertyCriteriaInput toPrimaryCriteria(@NotNull HotelSearchParams hotelSearchParams) {
        Intrinsics.checkNotNullParameter(hotelSearchParams, "<this>");
        return new PrimaryPropertyCriteriaInput(toDateInput(hotelSearchParams), HotelGraphQLSearchExtensionsKt.toDestinationInput$default(hotelSearchParams.getSuggestion(), false, 1, null), toFlexSearchCriteria(hotelSearchParams), toRoomInput(hotelSearchParams));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final ProductShoppingCriteriaInput toProductShoppingCriteriaInput(@NotNull HotelSearchParams hotelSearchParams, @NotNull LineOfBusiness lineOfBusiness, PaginationInput paginationInput, String str, List<String> list) {
        SuggestionV4.Airport airport;
        Intrinsics.checkNotNullParameter(hotelSearchParams, "<this>");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        if (lineOfBusiness != LineOfBusiness.GROUND_TRANSFER && lineOfBusiness != LineOfBusiness.PACKAGES) {
            return null;
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(null);
        SuggestionV4.HierarchyInfo hierarchyInfo = hotelSearchParams.getSuggestion().hierarchyInfo;
        GroundTransfersLocationInput groundTransfersLocationInput = new GroundTransfersLocationInput(abstractC46506w0M146519c, companion.m146519c((hierarchyInfo == null || (airport = hierarchyInfo.airport) == null) ? null : airport.airportCode), companion.m146519c(null), we1.f205387g);
        GroundTransfersLocationInput groundTransfersLocationInput2 = new GroundTransfersLocationInput(companion.m146519c(null), companion.m146519c(str == null ? hotelSearchParams.getSuggestion().hotelId : str), companion.m146519c(hotelSearchParams.getSuggestion().regionNames.fullName), we1.f205389i);
        OptionalDateTimeRangeInput optionalDateTimeRangeInput = new OptionalDateTimeRangeInput(companion.m146519c(null), companion.m146519c(null));
        gf1 gf1Var = gf1.f191666h;
        org.joda.time.LocalDate checkIn = hotelSearchParams.getCheckIn();
        Intrinsics.m123812g(checkIn);
        int dayOfMonth = checkIn.getDayOfMonth();
        org.joda.time.LocalDate checkIn2 = hotelSearchParams.getCheckIn();
        Intrinsics.m123812g(checkIn2);
        int monthOfYear = checkIn2.getMonthOfYear();
        org.joda.time.LocalDate checkIn3 = hotelSearchParams.getCheckIn();
        Intrinsics.m123812g(checkIn3);
        GroundTransfersJourneyCriteriaInput groundTransfersJourneyCriteriaInput = new GroundTransfersJourneyCriteriaInput(new DateTimeInput(dayOfMonth, 0, 0, monthOfYear, 0, checkIn3.getYear()), groundTransfersLocationInput2, groundTransfersLocationInput);
        org.joda.time.LocalDate checkOut = hotelSearchParams.getCheckOut();
        Intrinsics.m123812g(checkOut);
        int dayOfMonth2 = checkOut.getDayOfMonth();
        org.joda.time.LocalDate checkOut2 = hotelSearchParams.getCheckOut();
        Intrinsics.m123812g(checkOut2);
        int monthOfYear2 = checkOut2.getMonthOfYear();
        org.joda.time.LocalDate checkOut3 = hotelSearchParams.getCheckOut();
        Intrinsics.m123812g(checkOut3);
        return new ProductShoppingCriteriaInput(new PrimaryProductShoppingCriteriaInput(null, null, null, companion.m146519c(new PrimaryGroundTransfersCriteriaInput(optionalDateTimeRangeInput, gf1Var, companion.m146519c(C41063f.m123530q(groundTransfersJourneyCriteriaInput, new GroundTransfersJourneyCriteriaInput(new DateTimeInput(dayOfMonth2, 0, 0, monthOfYear2, 0, checkOut3.getYear()), groundTransfersLocationInput, groundTransfersLocationInput2))), C41063f.m123527n(), null, null, toGTNaturalKeyInput(hotelSearchParams, list), companion.m146519c(lineOfBusiness == LineOfBusiness.PACKAGES ? jc3.f193601h : jc3.f193602i), C41062e.m123518e(new GroundTransfersTravelerDetailsInput(hotelSearchParams.getAdults(), mf1.f195706g)), 48, null)), null, 23, 0 == true ? 1 : 0), toSecondaryCriteria(hotelSearchParams, paginationInput));
    }

    public static /* synthetic */ ProductShoppingCriteriaInput toProductShoppingCriteriaInput$default(HotelSearchParams hotelSearchParams, LineOfBusiness lineOfBusiness, PaginationInput paginationInput, String str, List list, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str = null;
        }
        if ((i14 & 8) != 0) {
            list = null;
        }
        return toProductShoppingCriteriaInput(hotelSearchParams, lineOfBusiness, paginationInput, str, list);
    }

    @NotNull
    public static final PropertyShopOptionsInput toPropertyShopOptions(@NotNull HotelSearchParams hotelSearchParams) {
        Intrinsics.checkNotNullParameter(hotelSearchParams, "<this>");
        return hotelSearchParams.getShopWithPoints() ? new PropertyShopOptionsInput(null, null, AbstractC46506w0.INSTANCE.m146519c(lr2.f195198h), null, 11, null) : new PropertyShopOptionsInput(null, null, AbstractC46506w0.INSTANCE.m146519c(lr2.f195197g), null, 11, null);
    }

    @NotNull
    public static final List<RoomInput> toRoomInput(@NotNull HotelSearchParams hotelSearchParams) {
        Intrinsics.checkNotNullParameter(hotelSearchParams, "<this>");
        if (hotelSearchParams.getMultiRoomAdults().isEmpty()) {
            return C41062e.m123518e(createRoom(hotelSearchParams.getAdults(), hotelSearchParams.getChildren()));
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : C41076s.m123586h(hotelSearchParams.getMultiRoomAdults()).entrySet()) {
            Integer num = (Integer) entry.getKey();
            Integer num2 = (Integer) entry.getValue();
            List<Integer> listM123527n = hotelSearchParams.getMultiRoomChildren().get(num);
            if (listM123527n == null) {
                listM123527n = C41063f.m123527n();
            }
            Intrinsics.m123812g(num2);
            arrayList.add(createRoom(num2.intValue(), listM123527n));
        }
        return arrayList;
    }

    @NotNull
    public static final AbstractC46506w0<ShoppingSearchCriteriaInput> toSecondaryCriteria(@NotNull HotelSearchParams hotelSearchParams, PaginationInput paginationInput) {
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput;
        AbstractC46506w0<List<NumberValueInput>> abstractC46506w0M150479d;
        List<NumberValueInput> listM146515a;
        Object next;
        AbstractC46506w0<Integer> abstractC46506w0M150056a;
        Integer numM146515a;
        AbstractC46506w0<Integer> abstractC46506w0M150057b;
        Integer numM146515a2;
        Intrinsics.checkNotNullParameter(hotelSearchParams, "<this>");
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0UpdateSelections = updateSelections(hotelSearchParams);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Constants.HOTEL_RESULTS_STARTING_INDEX_PARAM, Integer.valueOf((paginationInput == null || (abstractC46506w0M150057b = paginationInput.m150057b()) == null || (numM146515a2 = abstractC46506w0M150057b.m146515a()) == null) ? 0 : numM146515a2.intValue()));
        linkedHashMap.put(Constants.HOTEL_RESULTS_SIZE_PARAM, Integer.valueOf((paginationInput == null || (abstractC46506w0M150056a = paginationInput.m150056a()) == null || (numM146515a = abstractC46506w0M150056a.m146515a()) == null) ? 100 : numM146515a.intValue()));
        ShoppingSearchCriteriaInput filterCriteria = hotelSearchParams.getFilterCriteria();
        if (filterCriteria != null && (abstractC46506w0M150479d = filterCriteria.m150479d()) != null && (listM146515a = abstractC46506w0M150479d.m146515a()) != null) {
            Iterator<T> it = listM146515a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((NumberValueInput) next).getId(), Constants.UPSELL_NUM_NIGHTS_PARAM)) {
                    break;
                }
            }
            NumberValueInput numberValueInput = (NumberValueInput) next;
            if (numberValueInput != null) {
                linkedHashMap.put(Constants.UPSELL_NUM_NIGHTS_PARAM, Integer.valueOf(numberValueInput.getValue()));
            }
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(new NumberValueInput((String) entry.getKey(), ((Number) entry.getValue()).intValue()));
        }
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(arrayList);
        ArrayList arrayList2 = new ArrayList();
        if (hotelSearchParams.getShowFilterNotification()) {
            arrayList2.add(new BooleanValueInput(Constants.HOTEL_SEARCH_FLAG_SHOW_FILTER_NOTIFICATION, true));
        }
        AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c2 = companion2.m146519c(arrayList2);
        if (hotelSearchParams.getFilterCriteria() != null) {
            ShoppingSearchCriteriaInput filterCriteria2 = hotelSearchParams.getFilterCriteria();
            shoppingSearchCriteriaInput = filterCriteria2 != null ? ShoppingSearchCriteriaInput.m150476b(filterCriteria2, abstractC46506w0M146519c2, abstractC46506w0M146519c, null, getRanges(hotelSearchParams), abstractC46506w0UpdateSelections, 4, null) : null;
        } else {
            shoppingSearchCriteriaInput = new ShoppingSearchCriteriaInput(abstractC46506w0M146519c2, abstractC46506w0M146519c, null, getRanges(hotelSearchParams), abstractC46506w0UpdateSelections, 4, null);
        }
        return companion2.m146519c(shoppingSearchCriteriaInput);
    }

    private static final List<SelectedValueInput> toStarRangeDeeplinkSelection(List<Integer> list) {
        if (list.isEmpty()) {
            return null;
        }
        Iterator<T> it = list.iterator();
        int i14 = Integer.MAX_VALUE;
        int i15 = Integer.MIN_VALUE;
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (iIntValue > i15) {
                i15 = iIntValue;
            }
            if (iIntValue < i14) {
                i14 = iIntValue;
            }
        }
        ArrayList arrayList = new ArrayList();
        int iM123689c = ProgressionUtilKt.m123689c(i14, i15, 10);
        if (i14 <= iM123689c) {
            while (true) {
                arrayList.add(new SelectedValueInput(Constants.HOTEL_FILTER_RATING_KEY, String.valueOf(i14)));
                if (i14 == iM123689c) {
                    break;
                }
                i14 += 10;
            }
        }
        return arrayList;
    }

    @NotNull
    public static final AbstractC46506w0<List<SelectedValueInput>> updateSelections(@NotNull HotelSearchParams hotelSearchParams) {
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
        List<SelectedValueInput> listM146515a;
        Intrinsics.checkNotNullParameter(hotelSearchParams, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ShoppingSearchCriteriaInput filterCriteria = hotelSearchParams.getFilterCriteria();
        if (filterCriteria != null && (abstractC46506w0M150482g = filterCriteria.m150482g()) != null && (listM146515a = abstractC46506w0M150482g.m146515a()) != null) {
            for (SelectedValueInput selectedValueInput : listM146515a) {
                linkedHashSet.add(new SelectedValueInput(selectedValueInput.getId(), selectedValueInput.getValue()));
            }
        }
        final Function1 function1 = new Function1() { // from class: com.expedia.bookings.extensions.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(HotelSearchParamsGraphQLExtensionsKt.updateSelections$lambda$17((SelectedValueInput) obj));
            }
        };
        linkedHashSet.removeIf(new Predicate() { // from class: com.expedia.bookings.extensions.e
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return HotelSearchParamsGraphQLExtensionsKt.updateSelections$lambda$18(function1, obj);
            }
        });
        linkedHashSet.add(getSelectionForRewards(hotelSearchParams));
        if (hotelSearchParams.getFilterCriteria() == null && hotelSearchParams.getFilterOptions() != null) {
            linkedHashSet.add(getSelectionForDeeplinkSortOption(hotelSearchParams));
            linkedHashSet.addAll(getSelectionForDeeplinkFilters(hotelSearchParams));
        }
        String searchId = hotelSearchParams.getSearchId();
        if (searchId != null) {
            final Function1 function12 = new Function1() { // from class: com.expedia.bookings.extensions.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(HotelSearchParamsGraphQLExtensionsKt.updateSelections$lambda$21$lambda$19((SelectedValueInput) obj));
                }
            };
            linkedHashSet.removeIf(new Predicate() { // from class: com.expedia.bookings.extensions.g
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return HotelSearchParamsGraphQLExtensionsKt.updateSelections$lambda$21$lambda$20(function12, obj);
                }
            });
            linkedHashSet.add(new SelectedValueInput("searchId", searchId));
        }
        String searchEngineMarketingCodeId = hotelSearchParams.getSearchEngineMarketingCodeId();
        if (searchEngineMarketingCodeId != null) {
            linkedHashSet.add(new SelectedValueInput("semcid", searchEngineMarketingCodeId));
        }
        String searchEngineMarketingDetail = hotelSearchParams.getSearchEngineMarketingDetail();
        if (searchEngineMarketingDetail != null) {
            linkedHashSet.add(new SelectedValueInput("semdtl", searchEngineMarketingDetail));
        }
        return AbstractC46506w0.INSTANCE.m146519c(CollectionsKt.m123352q1(linkedHashSet));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateSelections$lambda$17(SelectedValueInput it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.m123810e(it.getId(), "useRewards");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateSelections$lambda$18(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateSelections$lambda$21$lambda$19(SelectedValueInput it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.m123810e(it.getId(), "searchId");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateSelections$lambda$21$lambda$20(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateSelections$lambda$25(SelectedValueInput it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.m123810e(it.getId(), "useRewards");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateSelections$lambda$26(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateSelections$lambda$27(SelectedValueInput it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.m123810e(it.getId(), "regionId");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateSelections$lambda$28(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateSelections$lambda$29(SelectedValueInput it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.m123810e(it.getId(), Constants.HOTEL_FILTER_EXPLORE_REGION_ID);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateSelections$lambda$30(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    @NotNull
    public static final ShoppingSearchCriteriaInput updateSelections(@NotNull HotelSearchParams hotelSearchParams, @NotNull AbstractC46506w0<ShoppingSearchCriteriaInput> addedSecondaryCriteria) {
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM150476b;
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
        List<SelectedValueInput> listM146515a;
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g2;
        List<SelectedValueInput> listM146515a2;
        Intrinsics.checkNotNullParameter(hotelSearchParams, "<this>");
        Intrinsics.checkNotNullParameter(addedSecondaryCriteria, "addedSecondaryCriteria");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ShoppingSearchCriteriaInput filterCriteria = hotelSearchParams.getFilterCriteria();
        if (filterCriteria != null && (abstractC46506w0M150482g2 = filterCriteria.m150482g()) != null && (listM146515a2 = abstractC46506w0M150482g2.m146515a()) != null) {
            for (SelectedValueInput selectedValueInput : listM146515a2) {
                linkedHashSet.add(new SelectedValueInput(selectedValueInput.getId(), selectedValueInput.getValue()));
            }
        }
        final Function1 function1 = new Function1() { // from class: com.expedia.bookings.extensions.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(HotelSearchParamsGraphQLExtensionsKt.updateSelections$lambda$25((SelectedValueInput) obj));
            }
        };
        linkedHashSet.removeIf(new Predicate() { // from class: com.expedia.bookings.extensions.k
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return HotelSearchParamsGraphQLExtensionsKt.updateSelections$lambda$26(function1, obj);
            }
        });
        linkedHashSet.add(getSelectionForRewards(hotelSearchParams));
        final Function1 function12 = new Function1() { // from class: com.expedia.bookings.extensions.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(HotelSearchParamsGraphQLExtensionsKt.updateSelections$lambda$27((SelectedValueInput) obj));
            }
        };
        linkedHashSet.removeIf(new Predicate() { // from class: com.expedia.bookings.extensions.m
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return HotelSearchParamsGraphQLExtensionsKt.updateSelections$lambda$28(function12, obj);
            }
        });
        final Function1 function13 = new Function1() { // from class: com.expedia.bookings.extensions.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(HotelSearchParamsGraphQLExtensionsKt.updateSelections$lambda$29((SelectedValueInput) obj));
            }
        };
        linkedHashSet.removeIf(new Predicate() { // from class: com.expedia.bookings.extensions.d
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return HotelSearchParamsGraphQLExtensionsKt.updateSelections$lambda$30(function13, obj);
            }
        });
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a = addedSecondaryCriteria.m146515a();
        if (shoppingSearchCriteriaInputM146515a != null && (abstractC46506w0M150482g = shoppingSearchCriteriaInputM146515a.m150482g()) != null && (listM146515a = abstractC46506w0M150482g.m146515a()) != null) {
            for (SelectedValueInput selectedValueInput2 : listM146515a) {
                linkedHashSet.add(new SelectedValueInput(selectedValueInput2.getId(), selectedValueInput2.getValue()));
            }
        }
        if (hotelSearchParams.getFilterCriteria() == null && hotelSearchParams.getFilterOptions() != null) {
            linkedHashSet.add(getSelectionForDeeplinkSortOption(hotelSearchParams));
            linkedHashSet.addAll(getSelectionForDeeplinkFilters(hotelSearchParams));
        }
        ShoppingSearchCriteriaInput filterCriteria2 = hotelSearchParams.getFilterCriteria();
        return (filterCriteria2 == null || (shoppingSearchCriteriaInputM150476b = ShoppingSearchCriteriaInput.m150476b(filterCriteria2, null, null, null, null, AbstractC46506w0.INSTANCE.m146519c(CollectionsKt.m123352q1(linkedHashSet)), 15, null)) == null) ? new ShoppingSearchCriteriaInput(null, null, null, null, AbstractC46506w0.INSTANCE.m146519c(CollectionsKt.m123352q1(linkedHashSet)), 15, null) : shoppingSearchCriteriaInputM150476b;
    }

    @NotNull
    public static final AbstractC46506w0<ShoppingSearchCriteriaInput> toSecondaryCriteria(@NotNull HotelSearchParams hotelSearchParams) {
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput;
        Intrinsics.checkNotNullParameter(hotelSearchParams, "<this>");
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0UpdateSelections = updateSelections(hotelSearchParams);
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        if (hotelSearchParams.getFilterCriteria() != null) {
            ShoppingSearchCriteriaInput filterCriteria = hotelSearchParams.getFilterCriteria();
            shoppingSearchCriteriaInput = filterCriteria != null ? ShoppingSearchCriteriaInput.m150476b(filterCriteria, null, null, null, getRanges(hotelSearchParams), abstractC46506w0UpdateSelections, 7, null) : null;
        } else {
            shoppingSearchCriteriaInput = new ShoppingSearchCriteriaInput(null, null, null, getRanges(hotelSearchParams), abstractC46506w0UpdateSelections, 7, null);
        }
        return companion.m146519c(shoppingSearchCriteriaInput);
    }
}
