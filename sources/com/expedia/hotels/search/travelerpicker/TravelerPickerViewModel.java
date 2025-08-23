package com.expedia.hotels.search.travelerpicker;

import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.search.travelerpicker.BaseTravelerPickerViewModel;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.TravelerParams;
import com.expedia.bookings.utils.RxKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;
import ws3.InterfaceC80856x;
import zs3.InterfaceC88517g;

/* compiled from: TravelerPickerViewModel.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 ?2\u00020\u0001:\u0001?B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012R&\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\u0013j\b\u0012\u0004\u0012\u00020\u000e`\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\"\u0010\u001a\u001a\r\u0012\t\u0012\u00070\u0018¢\u0006\u0002\b\u00190\u00178\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR*\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R*\u0010%\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R1\u0010+\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u000e **\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010)0)0(8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R%\u0010/\u001a\u0010\u0012\f\u0012\n **\u0004\u0018\u00010\u00060\u00060(8\u0006¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b0\u0010.R\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020\b018\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001d\u00106\u001a\b\u0012\u0004\u0012\u00020\b018\u0006¢\u0006\f\n\u0004\b6\u00103\u001a\u0004\b7\u00105R\u001d\u00108\u001a\b\u0012\u0004\u0012\u00020\b018\u0006¢\u0006\f\n\u0004\b8\u00103\u001a\u0004\b9\u00105R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u00020\b018\u0006¢\u0006\f\n\u0004\b:\u00103\u001a\u0004\b;\u00105R)\u0010=\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0<018\u0006¢\u0006\f\n\u0004\b=\u00103\u001a\u0004\b>\u00105¨\u0006@"}, m122960d2 = {"Lcom/expedia/hotels/search/travelerpicker/TravelerPickerViewModel;", "Lcom/expedia/bookings/androidcommon/search/travelerpicker/BaseTravelerPickerViewModel;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "", "actionLabel", "", "trackTravelerPickerClick", "(Ljava/lang/String;)V", "", "areChildAgesValid", "()Z", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "age", "updateChildAge", "(II)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "childAges", "Ljava/util/ArrayList;", "Lvt3/a;", "Lcom/expedia/bookings/data/TravelerParams;", "Lkotlin/jvm/internal/EnhancedNullability;", "initialTravelerParamsObservable", "Lvt3/a;", "getInitialTravelerParamsObservable", "()Lvt3/a;", "value", "maxAdultCount", "I", "getMaxAdultCount", "()I", "setMaxAdultCount", "(I)V", "maxChildrenCount", "getMaxChildrenCount", "setMaxChildrenCount", "Lvt3/b;", "", "kotlin.jvm.PlatformType", "validateChildSpinners", "Lvt3/b;", "getValidateChildSpinners", "()Lvt3/b;", "changeInTravelerTrackingSubject", "getChangeInTravelerTrackingSubject", "Lws3/x;", "incrementAdultsObserver", "Lws3/x;", "getIncrementAdultsObserver", "()Lws3/x;", "decrementAdultsObserver", "getDecrementAdultsObserver", "incrementChildrenObserver", "getIncrementChildrenObserver", "decrementChildrenObserver", "getDecrementChildrenObserver", "Lkotlin/Pair;", "childAgeSelectedObserver", "getChildAgeSelectedObserver", "Companion", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class TravelerPickerViewModel extends BaseTravelerPickerViewModel {

    @NotNull
    private final C78332b<String> changeInTravelerTrackingSubject;

    @NotNull
    private final InterfaceC80856x<Pair<Integer, Integer>> childAgeSelectedObserver;

    @NotNull
    private ArrayList<Integer> childAges;

    @NotNull
    private final InterfaceC80856x<Unit> decrementAdultsObserver;

    @NotNull
    private final InterfaceC80856x<Unit> decrementChildrenObserver;

    @NotNull
    private final InterfaceC80856x<Unit> incrementAdultsObserver;

    @NotNull
    private final InterfaceC80856x<Unit> incrementChildrenObserver;

    @NotNull
    private final C78331a<TravelerParams> initialTravelerParamsObservable;
    private int maxAdultCount;
    private int maxChildrenCount;

    @NotNull
    private final C78332b<List<Integer>> validateChildSpinners;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final int INVALID_CHILD_AGE = 99999;

    /* compiled from: TravelerPickerViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/hotels/search/travelerpicker/TravelerPickerViewModel$Companion;", "", "<init>", "()V", "INVALID_CHILD_AGE", "", "getINVALID_CHILD_AGE", "()I", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getINVALID_CHILD_AGE() {
            return TravelerPickerViewModel.INVALID_CHILD_AGE;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TravelerPickerViewModel(@NotNull final StringSource stringSource) {
        super(stringSource);
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        int i14 = INVALID_CHILD_AGE;
        this.childAges = C41063f.m123521h(Integer.valueOf(i14), Integer.valueOf(i14), Integer.valueOf(i14), Integer.valueOf(i14), Integer.valueOf(i14), Integer.valueOf(i14));
        C78331a<TravelerParams> c78331aM246047d = C78331a.m246047d(new TravelerParams(1, C41063f.m123527n(), C41063f.m123527n(), C41063f.m123527n()));
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d, "createDefault(...)");
        this.initialTravelerParamsObservable = c78331aM246047d;
        this.maxAdultCount = 14;
        this.maxChildrenCount = 6;
        C78332b<List<Integer>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.validateChildSpinners = c78332bM246056c;
        C78332b<String> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.changeInTravelerTrackingSubject = c78332bM246056c2;
        getTravelerParamsObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.search.travelerpicker.TravelerPickerViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(TravelerParams travelerParams) {
                TravelerPickerViewModel travelerPickerViewModel = TravelerPickerViewModel.this;
                Intrinsics.m123812g(travelerParams);
                travelerPickerViewModel.makeTravelerText(travelerParams);
                TravelerPickerViewModel.this.getEnableAdultIncrementStream().onNext(Boolean.valueOf(travelerParams.getNumberOfAdults() < TravelerPickerViewModel.this.getMaxAdultCount()));
                TravelerPickerViewModel.this.getEnableChildIncrementStream().onNext(Boolean.valueOf(travelerParams.getChildrenAges().size() < TravelerPickerViewModel.this.getMaxChildrenCount()));
                TravelerPickerViewModel.this.getEnableAdultDecrementStream().onNext(Boolean.valueOf(travelerParams.getNumberOfAdults() > 1));
                TravelerPickerViewModel.this.getEnableChildDecrementStream().onNext(Boolean.valueOf(travelerParams.getChildrenAges().size() > 0));
            }
        });
        this.incrementAdultsObserver = RxKt.endlessObserver(new Function1() { // from class: com.expedia.hotels.search.travelerpicker.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TravelerPickerViewModel.incrementAdultsObserver$lambda$0(this.f52717d, (Unit) obj);
            }
        });
        this.decrementAdultsObserver = RxKt.endlessObserver(new Function1() { // from class: com.expedia.hotels.search.travelerpicker.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TravelerPickerViewModel.decrementAdultsObserver$lambda$1(this.f52718d, (Unit) obj);
            }
        });
        this.incrementChildrenObserver = RxKt.endlessObserver(new Function1() { // from class: com.expedia.hotels.search.travelerpicker.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TravelerPickerViewModel.incrementChildrenObserver$lambda$2(this.f52719d, stringSource, (Unit) obj);
            }
        });
        this.decrementChildrenObserver = RxKt.endlessObserver(new Function1() { // from class: com.expedia.hotels.search.travelerpicker.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TravelerPickerViewModel.decrementChildrenObserver$lambda$3(this.f52721d, (Unit) obj);
            }
        });
        this.childAgeSelectedObserver = RxKt.endlessObserver(new Function1() { // from class: com.expedia.hotels.search.travelerpicker.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TravelerPickerViewModel.childAgeSelectedObserver$lambda$4(this.f52722d, (Pair) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit childAgeSelectedObserver$lambda$4(TravelerPickerViewModel travelerPickerViewModel, Pair p14) {
        Intrinsics.checkNotNullParameter(p14, "p");
        int iIntValue = ((Number) p14.m122967a()).intValue();
        travelerPickerViewModel.childAges.set(iIntValue, Integer.valueOf(((Number) p14.m122968b()).intValue()));
        TravelerParams travelerParamsM246049e = travelerPickerViewModel.getTravelerParamsObservable().m246049e();
        Intrinsics.m123812g(travelerParamsM246049e);
        TravelerParams travelerParams = travelerParamsM246049e;
        int[] iArrP1 = CollectionsKt.m123350p1(travelerParams.getChildrenAges());
        if (iArrP1.length > iIntValue) {
            Integer num = travelerPickerViewModel.childAges.get(iIntValue);
            Intrinsics.checkNotNullExpressionValue(num, "get(...)");
            iArrP1[iIntValue] = num.intValue();
        }
        travelerPickerViewModel.getTravelerParamsObservable().onNext(new TravelerParams(travelerParams.getNumberOfAdults(), ArraysKt___ArraysKt.m123246a1(iArrP1), C41063f.m123527n(), C41063f.m123527n()));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit decrementAdultsObserver$lambda$1(TravelerPickerViewModel travelerPickerViewModel, Unit it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.m123810e(travelerPickerViewModel.getEnableAdultDecrementStream().m246049e(), Boolean.TRUE)) {
            TravelerParams travelerParamsM246049e = travelerPickerViewModel.getTravelerParamsObservable().m246049e();
            Intrinsics.m123812g(travelerParamsM246049e);
            travelerPickerViewModel.getTravelerParamsObservable().onNext(new TravelerParams(r6.getNumberOfAdults() - 1, travelerParamsM246049e.getChildrenAges(), C41063f.m123527n(), C41063f.m123527n()));
            travelerPickerViewModel.trackTravelerPickerClick("Remove.Adult");
        }
        C78331a<Unit> adultTravelerCountChangeObservable = travelerPickerViewModel.getAdultTravelerCountChangeObservable();
        Unit unit = Unit.f159932a;
        adultTravelerCountChangeObservable.onNext(unit);
        return unit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit decrementChildrenObserver$lambda$3(TravelerPickerViewModel travelerPickerViewModel, Unit it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.m123810e(travelerPickerViewModel.getEnableChildDecrementStream().m246049e(), Boolean.TRUE)) {
            TravelerParams travelerParamsM246049e = travelerPickerViewModel.getTravelerParamsObservable().m246049e();
            Intrinsics.m123812g(travelerParamsM246049e);
            TravelerParams travelerParams = travelerParamsM246049e;
            travelerPickerViewModel.getTravelerParamsObservable().onNext(new TravelerParams(travelerParams.getNumberOfAdults(), travelerParams.getChildrenAges().subList(0, travelerParams.getChildrenAges().size() - 1), C41063f.m123527n(), C41063f.m123527n()));
            C78332b<String> childMinusButtonContentDescription = travelerPickerViewModel.getChildMinusButtonContentDescription();
            String strM246049e = travelerPickerViewModel.getChildTextObservable().m246049e();
            Intrinsics.m123812g(strM246049e);
            childMinusButtonContentDescription.onNext(strM246049e);
            travelerPickerViewModel.trackTravelerPickerClick("Remove.Child");
        }
        C78331a<Unit> childTravelerCountChangeObservable = travelerPickerViewModel.getChildTravelerCountChangeObservable();
        Unit unit = Unit.f159932a;
        childTravelerCountChangeObservable.onNext(unit);
        return unit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit incrementAdultsObserver$lambda$0(TravelerPickerViewModel travelerPickerViewModel, Unit it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.m123810e(travelerPickerViewModel.getEnableAdultIncrementStream().m246049e(), Boolean.TRUE)) {
            TravelerParams travelerParamsM246049e = travelerPickerViewModel.getTravelerParamsObservable().m246049e();
            Intrinsics.m123812g(travelerParamsM246049e);
            TravelerParams travelerParams = travelerParamsM246049e;
            travelerPickerViewModel.getTravelerParamsObservable().onNext(new TravelerParams(travelerParams.getNumberOfAdults() + 1, travelerParams.getChildrenAges(), C41063f.m123527n(), C41063f.m123527n()));
            travelerPickerViewModel.trackTravelerPickerClick("Add.Adult");
        }
        C78331a<Unit> adultTravelerCountChangeObservable = travelerPickerViewModel.getAdultTravelerCountChangeObservable();
        Unit unit = Unit.f159932a;
        adultTravelerCountChangeObservable.onNext(unit);
        return unit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit incrementChildrenObserver$lambda$2(TravelerPickerViewModel travelerPickerViewModel, StringSource stringSource, Unit it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.m123810e(travelerPickerViewModel.getEnableChildIncrementStream().m246049e(), Boolean.TRUE)) {
            TravelerParams travelerParamsM246049e = travelerPickerViewModel.getTravelerParamsObservable().m246049e();
            Intrinsics.m123812g(travelerParamsM246049e);
            TravelerParams travelerParams = travelerParamsM246049e;
            travelerPickerViewModel.getTravelerParamsObservable().onNext(new TravelerParams(travelerParams.getNumberOfAdults(), CollectionsKt.m123320W0(travelerParams.getChildrenAges(), travelerPickerViewModel.childAges.get(travelerParams.getChildrenAges().size())), C41063f.m123527n(), C41063f.m123527n()));
            TravelerParams travelerParamsM246049e2 = travelerPickerViewModel.getTravelerParamsObservable().m246049e();
            Intrinsics.m123812g(travelerParamsM246049e2);
            int size = travelerParamsM246049e2.getChildrenAges().size();
            travelerPickerViewModel.getChildPlusButtonContentDescription().onNext(stringSource.fetchQuantityString(C10001R.plurals.add_child_button_cont_desc_TEMPLATE, size, Integer.valueOf(size)));
            travelerPickerViewModel.trackTravelerPickerClick("Add.Child");
        }
        C78331a<Unit> childTravelerCountChangeObservable = travelerPickerViewModel.getChildTravelerCountChangeObservable();
        Unit unit = Unit.f159932a;
        childTravelerCountChangeObservable.onNext(unit);
        return unit;
    }

    private final void trackTravelerPickerClick(String actionLabel) {
        this.changeInTravelerTrackingSubject.onNext(actionLabel);
    }

    public final boolean areChildAgesValid() {
        TravelerParams travelerParamsM246049e = getTravelerParamsObservable().m246049e();
        Intrinsics.m123812g(travelerParamsM246049e);
        ArrayList arrayList = new ArrayList();
        int i14 = 0;
        for (Object obj : travelerParamsM246049e.getChildrenAges()) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            if (((Number) obj).intValue() == INVALID_CHILD_AGE) {
                arrayList.add(Integer.valueOf(i14));
            }
            i14 = i15;
        }
        if (arrayList.size() <= 0) {
            return true;
        }
        this.validateChildSpinners.onNext(arrayList);
        return false;
    }

    @NotNull
    public final C78332b<String> getChangeInTravelerTrackingSubject() {
        return this.changeInTravelerTrackingSubject;
    }

    @NotNull
    public final InterfaceC80856x<Pair<Integer, Integer>> getChildAgeSelectedObserver() {
        return this.childAgeSelectedObserver;
    }

    @NotNull
    public final InterfaceC80856x<Unit> getDecrementAdultsObserver() {
        return this.decrementAdultsObserver;
    }

    @NotNull
    public final InterfaceC80856x<Unit> getDecrementChildrenObserver() {
        return this.decrementChildrenObserver;
    }

    @NotNull
    public final InterfaceC80856x<Unit> getIncrementAdultsObserver() {
        return this.incrementAdultsObserver;
    }

    @NotNull
    public final InterfaceC80856x<Unit> getIncrementChildrenObserver() {
        return this.incrementChildrenObserver;
    }

    @NotNull
    public final C78331a<TravelerParams> getInitialTravelerParamsObservable() {
        return this.initialTravelerParamsObservable;
    }

    public final int getMaxAdultCount() {
        return this.maxAdultCount;
    }

    public final int getMaxChildrenCount() {
        return this.maxChildrenCount;
    }

    @NotNull
    public final C78332b<List<Integer>> getValidateChildSpinners() {
        return this.validateChildSpinners;
    }

    public final void setMaxAdultCount(int i14) {
        this.maxAdultCount = i14;
    }

    public final void setMaxChildrenCount(int i14) {
        this.maxChildrenCount = i14;
    }

    public final void updateChildAge(int index, int age) {
        this.childAges.set(index, Integer.valueOf(age));
    }
}
