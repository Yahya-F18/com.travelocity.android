package com.expedia.hotels.search.multiroom.base;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.utils.TravelerPickerUtilKt;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.TravelerParams;
import com.expedia.bookings.data.TravelerState;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.hotels.search.travelerpicker.TravelerPickerViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import ws3.AbstractC80849q;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: BaseMultiRoomTravelerWidgetViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0011\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0011\u0010\u000fJ\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H$¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\rH$¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0015H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010 J'\u0010$\u001a\u00020\u001c2\u0018\u0010#\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\"0!¢\u0006\u0004\b$\u0010%R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010,\u001a\u0004\b-\u0010.R%\u00101\u001a\u0010\u0012\f\u0012\n 0*\u0004\u0018\u00010\r0\r0/8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R%\u00105\u001a\u0010\u0012\f\u0012\n 0*\u0004\u0018\u00010\u00150\u00150/8\u0006¢\u0006\f\n\u0004\b5\u00102\u001a\u0004\b6\u00104R=\u00108\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012 0*\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0018\u000107070/8\u0006¢\u0006\f\n\u0004\b8\u00102\u001a\u0004\b9\u00104R=\u0010;\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012 0*\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0018\u00010:0:0/8\u0006¢\u0006\f\n\u0004\b;\u00102\u001a\u0004\b<\u00104RI\u0010=\u001a4\u00120\u0012.\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\" 0*\u0016\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\"\u0018\u00010:0:0/8\u0006¢\u0006\f\n\u0004\b=\u00102\u001a\u0004\b>\u00104R1\u0010?\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u000b 0*\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\"0\"0/8\u0006¢\u0006\f\n\u0004\b?\u00102\u001a\u0004\b@\u00104R,\u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0A8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bB\u0010C\u0012\u0004\bF\u0010\u0019\u001a\u0004\bD\u0010ER(\u0010G\u001a\b\u0012\u0004\u0012\u00020\u000b0\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010C\u001a\u0004\bH\u0010E\"\u0004\bI\u0010JR#\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120!8\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR)\u0010#\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\"0!8\u0006¢\u0006\f\n\u0004\b#\u0010L\u001a\u0004\bO\u0010NR0\u0010P\u001a\u0010\u0012\f\u0012\n 0*\u0004\u0018\u00010\u001c0\u001c0/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u00102\u001a\u0004\bQ\u00104\"\u0004\bR\u0010SR$\u0010U\u001a\u0004\u0018\u00010T8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010Z¨\u0006["}, m122960d2 = {"Lcom/expedia/hotels/search/multiroom/base/BaseMultiRoomTravelerWidgetViewModel;", "", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "productFlavourFeatureConfig", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;)V", "Lws3/q;", "Lcom/expedia/bookings/data/TravelerParams;", "travelerStream", "", "addTravelerStream", "(Lws3/q;)V", "stream", "removeTravelerStream", "", ShareLogConstants.ROOMS, "travelers", "", "getRoomsAndTravelerText", "(II)Ljava/lang/String;", "resetTravelerStreams", "()V", "getTitle", "()Ljava/lang/String;", "", "isInLap", "Lcom/expedia/bookings/data/TravelerState;", "getTravellersState", "(Z)Lcom/expedia/bookings/data/TravelerState;", "", "", "childrenInRooms", "isChildCountIncreasesInLastRoom", "(Ljava/util/Map;)Z", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "getAbTestEvaluator", "()Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "getProductFlavourFeatureConfig", "()Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "Lvt3/b;", "kotlin.jvm.PlatformType", "updateOldTravelerParams", "Lvt3/b;", "getUpdateOldTravelerParams", "()Lvt3/b;", "roomsAndTravelerStringSubject", "getRoomsAndTravelerStringSubject", "Lkotlin/Pair;", "travelerAndRoomsCount", "getTravelerAndRoomsCount", "", "adultTravelersPerRoom", "getAdultTravelersPerRoom", "childTravelerAgesPerRoom", "getChildTravelerAgesPerRoom", "oldTravelerParams", "getOldTravelerParams", "", "travelerCountListObservables", "Ljava/util/List;", "getTravelerCountListObservables", "()Ljava/util/List;", "getTravelerCountListObservables$annotations", "currentTravelerParams", "getCurrentTravelerParams", "setCurrentTravelerParams", "(Ljava/util/List;)V", "adultsInRooms", "Ljava/util/Map;", "getAdultsInRooms", "()Ljava/util/Map;", "getChildrenInRooms", "childrenCountIncreases", "getChildrenCountIncreases", "setChildrenCountIncreases", "(Lvt3/b;)V", "Lxs3/c;", "disposable", "Lxs3/c;", "getDisposable", "()Lxs3/c;", "setDisposable", "(Lxs3/c;)V", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public abstract class BaseMultiRoomTravelerWidgetViewModel {
    public static final int $stable = 8;

    @NotNull
    private final ABTestEvaluator abTestEvaluator;

    @NotNull
    private final C78332b<Map<Integer, Integer>> adultTravelersPerRoom;

    @NotNull
    private final Map<Integer, Integer> adultsInRooms;

    @NotNull
    private final C78332b<Map<Integer, List<Integer>>> childTravelerAgesPerRoom;

    @NotNull
    private C78332b<Boolean> childrenCountIncreases;

    @NotNull
    private final Map<Integer, List<Integer>> childrenInRooms;

    @NotNull
    private List<TravelerParams> currentTravelerParams;
    private InterfaceC83962c disposable;

    @NotNull
    private final C78332b<List<TravelerParams>> oldTravelerParams;

    @NotNull
    private final ProductFlavourFeatureConfig productFlavourFeatureConfig;

    @NotNull
    private final C78332b<String> roomsAndTravelerStringSubject;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final C78332b<Pair<Integer, Integer>> travelerAndRoomsCount;

    @NotNull
    private final List<AbstractC80849q<TravelerParams>> travelerCountListObservables;

    @NotNull
    private final C78332b<Unit> updateOldTravelerParams;

    public BaseMultiRoomTravelerWidgetViewModel(@NotNull StringSource stringSource, @NotNull ABTestEvaluator abTestEvaluator, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        this.stringSource = stringSource;
        this.abTestEvaluator = abTestEvaluator;
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.updateOldTravelerParams = c78332bM246056c;
        C78332b<String> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.roomsAndTravelerStringSubject = c78332bM246056c2;
        C78332b<Pair<Integer, Integer>> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.travelerAndRoomsCount = c78332bM246056c3;
        C78332b<Map<Integer, Integer>> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.adultTravelersPerRoom = c78332bM246056c4;
        C78332b<Map<Integer, List<Integer>>> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.childTravelerAgesPerRoom = c78332bM246056c5;
        C78332b<List<TravelerParams>> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.oldTravelerParams = c78332bM246056c6;
        this.travelerCountListObservables = new ArrayList();
        this.currentTravelerParams = C41063f.m123527n();
        this.adultsInRooms = new LinkedHashMap();
        this.childrenInRooms = new LinkedHashMap();
        C78332b<Boolean> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.childrenCountIncreases = c78332bM246056c7;
        c78332bM246056c.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.search.multiroom.base.BaseMultiRoomTravelerWidgetViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                BaseMultiRoomTravelerWidgetViewModel.this.getOldTravelerParams().onNext(BaseMultiRoomTravelerWidgetViewModel.this.getCurrentTravelerParams());
            }
        });
        c78332bM246056c3.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.search.multiroom.base.BaseMultiRoomTravelerWidgetViewModel.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<Integer, Integer> pair) {
                int iIntValue = pair.m122967a().intValue();
                BaseMultiRoomTravelerWidgetViewModel.this.getRoomsAndTravelerStringSubject().onNext(BaseMultiRoomTravelerWidgetViewModel.this.getRoomsAndTravelerText(pair.m122968b().intValue(), iIntValue));
            }
        });
    }

    public final void addTravelerStream(@NotNull AbstractC80849q<TravelerParams> travelerStream) {
        Intrinsics.checkNotNullParameter(travelerStream, "travelerStream");
        this.travelerCountListObservables.add(travelerStream);
        resetTravelerStreams();
    }

    @NotNull
    public final ABTestEvaluator getAbTestEvaluator() {
        return this.abTestEvaluator;
    }

    @NotNull
    public final C78332b<Map<Integer, Integer>> getAdultTravelersPerRoom() {
        return this.adultTravelersPerRoom;
    }

    @NotNull
    public final Map<Integer, Integer> getAdultsInRooms() {
        return this.adultsInRooms;
    }

    @NotNull
    public final C78332b<Map<Integer, List<Integer>>> getChildTravelerAgesPerRoom() {
        return this.childTravelerAgesPerRoom;
    }

    @NotNull
    public final C78332b<Boolean> getChildrenCountIncreases() {
        return this.childrenCountIncreases;
    }

    @NotNull
    public final Map<Integer, List<Integer>> getChildrenInRooms() {
        return this.childrenInRooms;
    }

    @NotNull
    public final List<TravelerParams> getCurrentTravelerParams() {
        return this.currentTravelerParams;
    }

    public final InterfaceC83962c getDisposable() {
        return this.disposable;
    }

    @NotNull
    public final C78332b<List<TravelerParams>> getOldTravelerParams() {
        return this.oldTravelerParams;
    }

    @NotNull
    public final ProductFlavourFeatureConfig getProductFlavourFeatureConfig() {
        return this.productFlavourFeatureConfig;
    }

    @NotNull
    public final C78332b<String> getRoomsAndTravelerStringSubject() {
        return this.roomsAndTravelerStringSubject;
    }

    @NotNull
    public abstract String getRoomsAndTravelerText(int rooms, int travelers);

    @NotNull
    public final StringSource getStringSource() {
        return this.stringSource;
    }

    @NotNull
    public abstract String getTitle();

    @NotNull
    public final C78332b<Pair<Integer, Integer>> getTravelerAndRoomsCount() {
        return this.travelerAndRoomsCount;
    }

    @NotNull
    public final List<AbstractC80849q<TravelerParams>> getTravelerCountListObservables() {
        return this.travelerCountListObservables;
    }

    @NotNull
    public final TravelerState getTravellersState(boolean isInLap) {
        int i14;
        int i15;
        int numberOfAdults = 0;
        int size = 0;
        int i16 = 0;
        int i17 = 0;
        boolean z14 = false;
        for (TravelerParams travelerParams : this.currentTravelerParams) {
            numberOfAdults += travelerParams.getNumberOfAdults();
            size += travelerParams.getChildrenAges().size();
            List<Integer> childrenAges = travelerParams.getChildrenAges();
            if ((childrenAges instanceof Collection) && childrenAges.isEmpty()) {
                i14 = 0;
            } else {
                Iterator<T> it = childrenAges.iterator();
                i14 = 0;
                while (it.hasNext()) {
                    if (((Number) it.next()).intValue() <= 1 && (i14 = i14 + 1) < 0) {
                        C41063f.m123536w();
                    }
                }
            }
            i16 += i14;
            List<Integer> childrenAges2 = travelerParams.getChildrenAges();
            if ((childrenAges2 instanceof Collection) && childrenAges2.isEmpty()) {
                i15 = 0;
            } else {
                Iterator<T> it4 = childrenAges2.iterator();
                i15 = 0;
                while (it4.hasNext()) {
                    int iIntValue = ((Number) it4.next()).intValue();
                    if (12 <= iIntValue && iIntValue < 18 && (i15 = i15 + 1) < 0) {
                        C41063f.m123536w();
                    }
                }
            }
            i17 += i15;
            List<Integer> childrenAges3 = travelerParams.getChildrenAges();
            ArrayList arrayList = new ArrayList();
            for (Object obj : childrenAges3) {
                if (((Number) obj).intValue() == TravelerPickerViewModel.INSTANCE.getINVALID_CHILD_AGE()) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() > 0) {
                z14 = true;
            }
        }
        return new TravelerState(TravelerPickerUtilKt.tooManyTravellers(numberOfAdults, size), TravelerPickerUtilKt.tooManyInLap(isInLap, i16, numberOfAdults, i17), TravelerPickerUtilKt.tooManyInSeat(isInLap, i16, numberOfAdults, i17), TravelerPickerUtilKt.tooManyUnder18Travellers(i16, i17, size), z14);
    }

    @NotNull
    public final C78332b<Unit> getUpdateOldTravelerParams() {
        return this.updateOldTravelerParams;
    }

    public final boolean isChildCountIncreasesInLastRoom(@NotNull Map<Integer, List<Integer>> childrenInRooms) {
        Intrinsics.checkNotNullParameter(childrenInRooms, "childrenInRooms");
        if (this.currentTravelerParams.size() == childrenInRooms.size() && childrenInRooms.get(Integer.valueOf(childrenInRooms.size())) != null) {
            List<Integer> list = childrenInRooms.get(Integer.valueOf(childrenInRooms.size()));
            Intrinsics.m123813h(list, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Int>");
            int size = list.size();
            List<TravelerParams> list2 = this.currentTravelerParams;
            if (size > list2.get(list2.size() - 1).getChildrenAges().size()) {
                return true;
            }
        }
        return false;
    }

    public final void removeTravelerStream(@NotNull AbstractC80849q<TravelerParams> stream) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        this.travelerCountListObservables.remove(stream);
        resetTravelerStreams();
    }

    public abstract void resetTravelerStreams();

    public final void setChildrenCountIncreases(@NotNull C78332b<Boolean> c78332b) {
        Intrinsics.checkNotNullParameter(c78332b, "<set-?>");
        this.childrenCountIncreases = c78332b;
    }

    public final void setCurrentTravelerParams(@NotNull List<TravelerParams> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.currentTravelerParams = list;
    }

    public final void setDisposable(InterfaceC83962c interfaceC83962c) {
        this.disposable = interfaceC83962c;
    }

    public static /* synthetic */ void getTravelerCountListObservables$annotations() {
    }
}
