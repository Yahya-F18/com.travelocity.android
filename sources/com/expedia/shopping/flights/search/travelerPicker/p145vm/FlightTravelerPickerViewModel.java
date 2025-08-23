package com.expedia.shopping.flights.search.travelerPicker.p145vm;

import com.expedia.bookings.androidcommon.search.travelerpicker.BaseTravelerPickerViewModel;
import com.expedia.bookings.androidcommon.search.travelerpicker.TravelerPickerErrorViewModel;
import com.expedia.bookings.androidcommon.utils.TravelerPickerUtilKt;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.TravelerCounts;
import com.expedia.bookings.data.TravelerParams;
import com.expedia.bookings.data.TravelerState;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.shopping.flights.tracking.FlightsTracking;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: FlightTravelerPickerViewModel.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 ]2\u00020\u0001:\u0001]B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\bR%\u0010\u0015\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u00060\u00060\u00138\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R%\u0010\u0019\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u00060\u00060\u00138\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R%\u0010\u001c\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\r0\r0\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR%\u0010 \u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\t0\t0\u00138\u0006¢\u0006\f\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\u0018R%\u0010\"\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\t0\t0\u00138\u0006¢\u0006\f\n\u0004\b\"\u0010\u0016\u001a\u0004\b#\u0010\u0018R%\u0010$\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\r0\r0\u00138\u0006¢\u0006\f\n\u0004\b$\u0010\u0016\u001a\u0004\b%\u0010\u0018R%\u0010&\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\r0\r0\u00138\u0006¢\u0006\f\n\u0004\b&\u0010\u0016\u001a\u0004\b'\u0010\u0018R%\u0010(\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\r0\r0\u00138\u0006¢\u0006\f\n\u0004\b(\u0010\u0016\u001a\u0004\b)\u0010\u0018R%\u0010*\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\r0\r0\u00138\u0006¢\u0006\f\n\u0004\b*\u0010\u0016\u001a\u0004\b+\u0010\u0018R\"\u0010,\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00102\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010-\u001a\u0004\b2\u0010/\"\u0004\b3\u00101R%\u00105\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u000104040\u001b8\u0006¢\u0006\f\n\u0004\b5\u0010\u001d\u001a\u0004\b6\u0010\u001fR%\u00107\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\r0\r0\u001b8\u0006¢\u0006\f\n\u0004\b7\u0010\u001d\u001a\u0004\b8\u0010\u001fR%\u00109\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\r0\r0\u001b8\u0006¢\u0006\f\n\u0004\b9\u0010\u001d\u001a\u0004\b:\u0010\u001fR%\u0010;\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u00060\u00060\u001b8\u0006¢\u0006\f\n\u0004\b;\u0010\u001d\u001a\u0004\b<\u0010\u001fR%\u0010=\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u00060\u00060\u001b8\u0006¢\u0006\f\n\u0004\b=\u0010\u001d\u001a\u0004\b>\u0010\u001fR%\u0010?\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u00060\u00060\u001b8\u0006¢\u0006\f\n\u0004\b?\u0010\u001d\u001a\u0004\b@\u0010\u001fR%\u0010A\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u00060\u00060\u001b8\u0006¢\u0006\f\n\u0004\bA\u0010\u001d\u001a\u0004\bB\u0010\u001fR%\u0010C\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u00060\u00060\u001b8\u0006¢\u0006\f\n\u0004\bC\u0010\u001d\u001a\u0004\bD\u0010\u001fR%\u0010E\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u00060\u00060\u001b8\u0006¢\u0006\f\n\u0004\bE\u0010\u001d\u001a\u0004\bF\u0010\u001fR%\u0010G\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u00060\u00060\u001b8\u0006¢\u0006\f\n\u0004\bG\u0010\u001d\u001a\u0004\bH\u0010\u001fR%\u0010I\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u00060\u00060\u001b8\u0006¢\u0006\f\n\u0004\bI\u0010\u001d\u001a\u0004\bJ\u0010\u001fR%\u0010L\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010K0K0\u00138\u0006¢\u0006\f\n\u0004\bL\u0010\u0016\u001a\u0004\bM\u0010\u0018R%\u0010O\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010N0N0\u00138\u0006¢\u0006\f\n\u0004\bO\u0010\u0016\u001a\u0004\bP\u0010\u0018R%\u0010Q\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010N0N0\u00138\u0006¢\u0006\f\n\u0004\bQ\u0010\u0016\u001a\u0004\bR\u0010\u0018R%\u0010S\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010N0N0\u00138\u0006¢\u0006\f\n\u0004\bS\u0010\u0016\u001a\u0004\bT\u0010\u0018R%\u0010U\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010N0N0\u00138\u0006¢\u0006\f\n\u0004\bU\u0010\u0016\u001a\u0004\bV\u0010\u0018R\u001b\u0010\\\u001a\u00020W8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[¨\u0006^"}, m122960d2 = {"Lcom/expedia/shopping/flights/search/travelerPicker/vm/FlightTravelerPickerViewModel;", "Lcom/expedia/bookings/androidcommon/search/travelerpicker/BaseTravelerPickerViewModel;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "", "validateInfants", "()V", "", "actionLabel", "trackTravelerPickerClick", "(Ljava/lang/String;)V", "", "isInLap", "Lcom/expedia/bookings/data/TravelerState;", "getTravellersState", "(Z)Lcom/expedia/bookings/data/TravelerState;", "updateIsTravelerChanged", "Lvt3/a;", "kotlin.jvm.PlatformType", "youthTravelerCountChangeObservable", "Lvt3/a;", "getYouthTravelerCountChangeObservable", "()Lvt3/a;", "infantTravelerCountChangeObservable", "getInfantTravelerCountChangeObservable", "Lvt3/b;", "moreThanOneInfantObservable", "Lvt3/b;", "getMoreThanOneInfantObservable", "()Lvt3/b;", "youthTextObservable", "getYouthTextObservable", "infantTextObservable", "getInfantTextObservable", "enableYouthIncrementStream", "getEnableYouthIncrementStream", "enableYouthDecrementStream", "getEnableYouthDecrementStream", "enableInfantIncrementStream", "getEnableInfantIncrementStream", "enableInfantDecrementStream", "getEnableInfantDecrementStream", "oldInfantPreferenceInLap", "Z", "getOldInfantPreferenceInLap", "()Z", "setOldInfantPreferenceInLap", "(Z)V", "isTravellerChanged", "setTravellerChanged", "Lcom/expedia/bookings/data/TravelerCounts;", "travelersCounts", "getTravelersCounts", "doneButtonClicked", "getDoneButtonClicked", "validateTravelerObserver", "getValidateTravelerObserver", "incrementAdultsObserver", "getIncrementAdultsObserver", "decrementAdultsObserver", "getDecrementAdultsObserver", "incrementYouthObserver", "getIncrementYouthObserver", "decrementYouthObserver", "getDecrementYouthObserver", "incrementChildrenObserver", "getIncrementChildrenObserver", "decrementChildrenObserver", "getDecrementChildrenObserver", "incrementInfantObserver", "getIncrementInfantObserver", "decrementInfantObserver", "getDecrementInfantObserver", "Lcom/expedia/bookings/data/TravelerParams;", "previousTravelerParamsObservable", "getPreviousTravelerParamsObservable", "", "adultCountObservable", "getAdultCountObservable", "childCountObservable", "getChildCountObservable", "youthCountObservable", "getYouthCountObservable", "infantCountObservable", "getInfantCountObservable", "Lcom/expedia/bookings/androidcommon/search/travelerpicker/TravelerPickerErrorViewModel;", "errorSummaryViewModel$delegate", "Lkotlin/Lazy;", "getErrorSummaryViewModel", "()Lcom/expedia/bookings/androidcommon/search/travelerpicker/TravelerPickerErrorViewModel;", "errorSummaryViewModel", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class FlightTravelerPickerViewModel extends BaseTravelerPickerViewModel {
    private static final int MIN_CHILDREN = 0;

    @NotNull
    private final C78331a<Integer> adultCountObservable;

    @NotNull
    private final C78331a<Integer> childCountObservable;

    @NotNull
    private final C78332b<Unit> decrementAdultsObserver;

    @NotNull
    private final C78332b<Unit> decrementChildrenObserver;

    @NotNull
    private final C78332b<Unit> decrementInfantObserver;

    @NotNull
    private final C78332b<Unit> decrementYouthObserver;

    @NotNull
    private final C78332b<Boolean> doneButtonClicked;

    @NotNull
    private final C78331a<Boolean> enableInfantDecrementStream;

    @NotNull
    private final C78331a<Boolean> enableInfantIncrementStream;

    @NotNull
    private final C78331a<Boolean> enableYouthDecrementStream;

    @NotNull
    private final C78331a<Boolean> enableYouthIncrementStream;

    /* renamed from: errorSummaryViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy errorSummaryViewModel;

    @NotNull
    private final C78332b<Unit> incrementAdultsObserver;

    @NotNull
    private final C78332b<Unit> incrementChildrenObserver;

    @NotNull
    private final C78332b<Unit> incrementInfantObserver;

    @NotNull
    private final C78332b<Unit> incrementYouthObserver;

    @NotNull
    private final C78331a<Integer> infantCountObservable;

    @NotNull
    private final C78331a<String> infantTextObservable;

    @NotNull
    private final C78331a<Unit> infantTravelerCountChangeObservable;
    private boolean isTravellerChanged;

    @NotNull
    private final C78332b<Boolean> moreThanOneInfantObservable;
    private boolean oldInfantPreferenceInLap;

    @NotNull
    private final C78331a<TravelerParams> previousTravelerParamsObservable;

    @NotNull
    private final C78332b<TravelerCounts> travelersCounts;

    @NotNull
    private final C78332b<Boolean> validateTravelerObserver;

    @NotNull
    private final C78331a<Integer> youthCountObservable;

    @NotNull
    private final C78331a<String> youthTextObservable;

    @NotNull
    private final C78331a<Unit> youthTravelerCountChangeObservable;
    public static final int $stable = 8;
    private static final int MIN_ADULTS = 1;
    private static final int MAX_CHILDREN = 4;
    private static final int DEFAULT_YOUTH_AGE = 16;
    private static final int DEFAULT_CHILD_AGE = 10;
    private static final int DEFAULT_INFANT_AGE = 1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightTravelerPickerViewModel(@NotNull final StringSource stringSource) {
        super(stringSource);
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        C78331a<Unit> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.youthTravelerCountChangeObservable = c78331aM246046c;
        C78331a<Unit> c78331aM246046c2 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c2, "create(...)");
        this.infantTravelerCountChangeObservable = c78331aM246046c2;
        C78332b<Boolean> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.moreThanOneInfantObservable = c78332bM246056c;
        C78331a<String> c78331aM246046c3 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c3, "create(...)");
        this.youthTextObservable = c78331aM246046c3;
        C78331a<String> c78331aM246046c4 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c4, "create(...)");
        this.infantTextObservable = c78331aM246046c4;
        C78331a<Boolean> c78331aM246046c5 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c5, "create(...)");
        this.enableYouthIncrementStream = c78331aM246046c5;
        C78331a<Boolean> c78331aM246046c6 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c6, "create(...)");
        this.enableYouthDecrementStream = c78331aM246046c6;
        C78331a<Boolean> c78331aM246046c7 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c7, "create(...)");
        this.enableInfantIncrementStream = c78331aM246046c7;
        C78331a<Boolean> c78331aM246046c8 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c8, "create(...)");
        this.enableInfantDecrementStream = c78331aM246046c8;
        this.oldInfantPreferenceInLap = true;
        C78332b<TravelerCounts> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.travelersCounts = c78332bM246056c2;
        C78332b<Boolean> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.doneButtonClicked = c78332bM246056c3;
        C78332b<Boolean> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.validateTravelerObserver = c78332bM246056c4;
        C78332b<Unit> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.incrementAdultsObserver = c78332bM246056c5;
        C78332b<Unit> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.decrementAdultsObserver = c78332bM246056c6;
        C78332b<Unit> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.incrementYouthObserver = c78332bM246056c7;
        C78332b<Unit> c78332bM246056c8 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c8, "create(...)");
        this.decrementYouthObserver = c78332bM246056c8;
        C78332b<Unit> c78332bM246056c9 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c9, "create(...)");
        this.incrementChildrenObserver = c78332bM246056c9;
        C78332b<Unit> c78332bM246056c10 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c10, "create(...)");
        this.decrementChildrenObserver = c78332bM246056c10;
        C78332b<Unit> c78332bM246056c11 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c11, "create(...)");
        this.incrementInfantObserver = c78332bM246056c11;
        C78332b<Unit> c78332bM246056c12 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c12, "create(...)");
        this.decrementInfantObserver = c78332bM246056c12;
        C78331a<TravelerParams> c78331aM246046c9 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c9, "create(...)");
        this.previousTravelerParamsObservable = c78331aM246046c9;
        C78331a<Integer> c78331aM246046c10 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c10, "create(...)");
        this.adultCountObservable = c78331aM246046c10;
        C78331a<Integer> c78331aM246046c11 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c11, "create(...)");
        this.childCountObservable = c78331aM246046c11;
        C78331a<Integer> c78331aM246046c12 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c12, "create(...)");
        this.youthCountObservable = c78331aM246046c12;
        C78331a<Integer> c78331aM246046c13 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c13, "create(...)");
        this.infantCountObservable = c78331aM246046c13;
        this.errorSummaryViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.shopping.flights.search.travelerPicker.vm.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightTravelerPickerViewModel.errorSummaryViewModel_delegate$lambda$0(stringSource);
            }
        });
        setLob(LineOfBusiness.FLIGHTS);
        TravelerParams travelerParamsM246049e = getTravelerParamsObservable().m246049e();
        Intrinsics.m123812g(travelerParamsM246049e);
        c78331aM246046c9.onNext(travelerParamsM246049e);
        getTravelerParamsObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.vm.FlightTravelerPickerViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(TravelerParams travelerParams) {
                int i14;
                int i15;
                int i16;
                FlightTravelerPickerViewModel flightTravelerPickerViewModel = FlightTravelerPickerViewModel.this;
                Intrinsics.m123812g(travelerParams);
                flightTravelerPickerViewModel.makeTravelerText(travelerParams);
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
                List<Integer> childrenAges2 = travelerParams.getChildrenAges();
                if ((childrenAges2 instanceof Collection) && childrenAges2.isEmpty()) {
                    i15 = 0;
                } else {
                    Iterator<T> it4 = childrenAges2.iterator();
                    i15 = 0;
                    while (it4.hasNext()) {
                        int iIntValue = ((Number) it4.next()).intValue();
                        if (2 <= iIntValue && iIntValue < 12 && (i15 = i15 + 1) < 0) {
                            C41063f.m123536w();
                        }
                    }
                }
                List<Integer> childrenAges3 = travelerParams.getChildrenAges();
                if ((childrenAges3 instanceof Collection) && childrenAges3.isEmpty()) {
                    i16 = 0;
                } else {
                    Iterator<T> it5 = childrenAges3.iterator();
                    i16 = 0;
                    while (it5.hasNext()) {
                        int iIntValue2 = ((Number) it5.next()).intValue();
                        if (12 <= iIntValue2 && iIntValue2 < 18 && (i16 = i16 + 1) < 0) {
                            C41063f.m123536w();
                        }
                    }
                }
                FlightTravelerPickerViewModel.this.getAdultTextObservable().onNext(String.valueOf(travelerParams.getNumberOfAdults()));
                FlightTravelerPickerViewModel.this.getChildTextObservable().onNext(String.valueOf(i15));
                FlightTravelerPickerViewModel.this.getYouthTextObservable().onNext(String.valueOf(i16));
                FlightTravelerPickerViewModel.this.getInfantTextObservable().onNext(String.valueOf(i14));
                boolean z14 = travelerParams.getTravelerCount() < 6;
                FlightTravelerPickerViewModel.this.getEnableAdultIncrementStream().onNext(Boolean.valueOf(z14 && travelerParams.getNumberOfAdults() < 6));
                FlightTravelerPickerViewModel.this.getEnableYouthIncrementStream().onNext(Boolean.valueOf(z14 && i16 < FlightTravelerPickerViewModel.MAX_CHILDREN));
                FlightTravelerPickerViewModel.this.getEnableChildIncrementStream().onNext(Boolean.valueOf(z14 && i15 < FlightTravelerPickerViewModel.MAX_CHILDREN));
                FlightTravelerPickerViewModel.this.getEnableInfantIncrementStream().onNext(Boolean.valueOf(z14 && i14 < FlightTravelerPickerViewModel.MAX_CHILDREN));
                FlightTravelerPickerViewModel.this.validateInfants();
                FlightTravelerPickerViewModel.this.getEnableAdultDecrementStream().onNext(Boolean.valueOf(travelerParams.getNumberOfAdults() > FlightTravelerPickerViewModel.MIN_ADULTS));
                FlightTravelerPickerViewModel.this.getEnableYouthDecrementStream().onNext(Boolean.valueOf(i16 > FlightTravelerPickerViewModel.MIN_CHILDREN));
                FlightTravelerPickerViewModel.this.getEnableChildDecrementStream().onNext(Boolean.valueOf(i15 > FlightTravelerPickerViewModel.MIN_CHILDREN));
                FlightTravelerPickerViewModel.this.getEnableInfantDecrementStream().onNext(Boolean.valueOf(i14 > FlightTravelerPickerViewModel.MIN_CHILDREN));
            }
        });
        c78332bM246056c5.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.vm.FlightTravelerPickerViewModel.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                TravelerParams travelerParamsM246049e2 = FlightTravelerPickerViewModel.this.getTravelerParamsObservable().m246049e();
                Intrinsics.m123812g(travelerParamsM246049e2);
                TravelerParams travelerParams = travelerParamsM246049e2;
                FlightTravelerPickerViewModel.this.getTravelerParamsObservable().onNext(new TravelerParams(travelerParams.getNumberOfAdults() + 1, travelerParams.getChildrenAges(), C41063f.m123527n(), C41063f.m123527n()));
                FlightTravelerPickerViewModel.this.trackTravelerPickerClick("Add.Adult");
                FlightTravelerPickerViewModel.this.getAdultTravelerCountChangeObservable().onNext(Unit.f159932a);
            }
        });
        c78332bM246056c6.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.vm.FlightTravelerPickerViewModel.3
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                TravelerParams travelerParamsM246049e2 = FlightTravelerPickerViewModel.this.getTravelerParamsObservable().m246049e();
                Intrinsics.m123812g(travelerParamsM246049e2);
                FlightTravelerPickerViewModel.this.getTravelerParamsObservable().onNext(new TravelerParams(r6.getNumberOfAdults() - 1, travelerParamsM246049e2.getChildrenAges(), C41063f.m123527n(), C41063f.m123527n()));
                FlightTravelerPickerViewModel.this.trackTravelerPickerClick("Remove.Adult");
                FlightTravelerPickerViewModel.this.getAdultTravelerCountChangeObservable().onNext(Unit.f159932a);
            }
        });
        c78332bM246056c7.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.vm.FlightTravelerPickerViewModel.4
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                TravelerParams travelerParamsM246049e2 = FlightTravelerPickerViewModel.this.getTravelerParamsObservable().m246049e();
                Intrinsics.m123812g(travelerParamsM246049e2);
                TravelerParams travelerParams = travelerParamsM246049e2;
                FlightTravelerPickerViewModel.this.getTravelerParamsObservable().onNext(new TravelerParams(travelerParams.getNumberOfAdults(), CollectionsKt.m123320W0(travelerParams.getChildrenAges(), Integer.valueOf(FlightTravelerPickerViewModel.DEFAULT_YOUTH_AGE)), C41063f.m123527n(), C41063f.m123527n()));
                FlightTravelerPickerViewModel.this.trackTravelerPickerClick("Add.Youth");
                FlightTravelerPickerViewModel.this.getYouthTravelerCountChangeObservable().onNext(Unit.f159932a);
            }
        });
        c78332bM246056c8.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.vm.FlightTravelerPickerViewModel.5
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                TravelerParams travelerParamsM246049e2 = FlightTravelerPickerViewModel.this.getTravelerParamsObservable().m246049e();
                Intrinsics.m123812g(travelerParamsM246049e2);
                TravelerParams travelerParams = travelerParamsM246049e2;
                FlightTravelerPickerViewModel.this.getTravelerParamsObservable().onNext(new TravelerParams(travelerParams.getNumberOfAdults(), CollectionsKt.m123316S0(travelerParams.getChildrenAges(), Integer.valueOf(FlightTravelerPickerViewModel.DEFAULT_YOUTH_AGE)), C41063f.m123527n(), C41063f.m123527n()));
                FlightTravelerPickerViewModel.this.trackTravelerPickerClick("Remove.Youth");
                FlightTravelerPickerViewModel.this.getYouthTravelerCountChangeObservable().onNext(Unit.f159932a);
            }
        });
        c78332bM246056c9.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.vm.FlightTravelerPickerViewModel.6
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                TravelerParams travelerParamsM246049e2 = FlightTravelerPickerViewModel.this.getTravelerParamsObservable().m246049e();
                Intrinsics.m123812g(travelerParamsM246049e2);
                TravelerParams travelerParams = travelerParamsM246049e2;
                FlightTravelerPickerViewModel.this.getTravelerParamsObservable().onNext(new TravelerParams(travelerParams.getNumberOfAdults(), CollectionsKt.m123320W0(travelerParams.getChildrenAges(), Integer.valueOf(FlightTravelerPickerViewModel.DEFAULT_CHILD_AGE)), C41063f.m123527n(), C41063f.m123527n()));
                FlightTravelerPickerViewModel.this.trackTravelerPickerClick("Add.Child");
                FlightTravelerPickerViewModel.this.getChildTravelerCountChangeObservable().onNext(Unit.f159932a);
            }
        });
        c78332bM246056c10.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.vm.FlightTravelerPickerViewModel.7
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                TravelerParams travelerParamsM246049e2 = FlightTravelerPickerViewModel.this.getTravelerParamsObservable().m246049e();
                Intrinsics.m123812g(travelerParamsM246049e2);
                TravelerParams travelerParams = travelerParamsM246049e2;
                FlightTravelerPickerViewModel.this.getTravelerParamsObservable().onNext(new TravelerParams(travelerParams.getNumberOfAdults(), CollectionsKt.m123316S0(travelerParams.getChildrenAges(), Integer.valueOf(FlightTravelerPickerViewModel.DEFAULT_CHILD_AGE)), C41063f.m123527n(), C41063f.m123527n()));
                FlightTravelerPickerViewModel.this.trackTravelerPickerClick("Remove.Child");
                FlightTravelerPickerViewModel.this.getChildTravelerCountChangeObservable().onNext(Unit.f159932a);
            }
        });
        c78332bM246056c11.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.vm.FlightTravelerPickerViewModel.8
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                TravelerParams travelerParamsM246049e2 = FlightTravelerPickerViewModel.this.getTravelerParamsObservable().m246049e();
                Intrinsics.m123812g(travelerParamsM246049e2);
                TravelerParams travelerParams = travelerParamsM246049e2;
                List<Integer> childrenAges = travelerParams.getChildrenAges();
                int i14 = 0;
                if (!(childrenAges instanceof Collection) || !childrenAges.isEmpty()) {
                    Iterator<T> it = childrenAges.iterator();
                    while (it.hasNext()) {
                        if (((Number) it.next()).intValue() <= 1 && (i14 = i14 + 1) < 0) {
                            C41063f.m123536w();
                        }
                    }
                }
                if (i14 == 0) {
                    FlightTravelerPickerViewModel.this.getMoreThanOneInfantObservable().onNext(Boolean.FALSE);
                }
                FlightTravelerPickerViewModel.this.getTravelerParamsObservable().onNext(new TravelerParams(travelerParams.getNumberOfAdults(), CollectionsKt.m123320W0(travelerParams.getChildrenAges(), Integer.valueOf(FlightTravelerPickerViewModel.DEFAULT_INFANT_AGE)), C41063f.m123527n(), C41063f.m123527n()));
                FlightTravelerPickerViewModel.this.trackTravelerPickerClick("Add.Infant");
                FlightTravelerPickerViewModel.this.getInfantTravelerCountChangeObservable().onNext(Unit.f159932a);
            }
        });
        c78332bM246056c12.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.travelerPicker.vm.FlightTravelerPickerViewModel.9
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                TravelerParams travelerParamsM246049e2 = FlightTravelerPickerViewModel.this.getTravelerParamsObservable().m246049e();
                Intrinsics.m123812g(travelerParamsM246049e2);
                TravelerParams travelerParams = travelerParamsM246049e2;
                List<Integer> childrenAges = travelerParams.getChildrenAges();
                int i14 = 0;
                if (!(childrenAges instanceof Collection) || !childrenAges.isEmpty()) {
                    Iterator<T> it = childrenAges.iterator();
                    while (it.hasNext()) {
                        if (((Number) it.next()).intValue() <= 1 && (i14 = i14 + 1) < 0) {
                            C41063f.m123536w();
                        }
                    }
                }
                if (i14 == 1) {
                    FlightTravelerPickerViewModel.this.getMoreThanOneInfantObservable().onNext(Boolean.TRUE);
                }
                FlightTravelerPickerViewModel.this.getTravelerParamsObservable().onNext(new TravelerParams(travelerParams.getNumberOfAdults(), CollectionsKt.m123316S0(travelerParams.getChildrenAges(), Integer.valueOf(FlightTravelerPickerViewModel.DEFAULT_INFANT_AGE)), C41063f.m123527n(), C41063f.m123527n()));
                FlightTravelerPickerViewModel.this.trackTravelerPickerClick("Remove.Infant");
                FlightTravelerPickerViewModel.this.getInfantTravelerCountChangeObservable().onNext(Unit.f159932a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TravelerPickerErrorViewModel errorSummaryViewModel_delegate$lambda$0(StringSource stringSource) {
        return new TravelerPickerErrorViewModel(stringSource);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackTravelerPickerClick(String actionLabel) {
        FlightsTracking.INSTANCE.trackTravelerPickerClick(actionLabel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void validateInfants() {
        int i14;
        TravelerParams travelerParamsM246049e = getTravelerParamsObservable().m246049e();
        Intrinsics.m123812g(travelerParamsM246049e);
        TravelerParams travelerParams = travelerParamsM246049e;
        List<Integer> childrenAges = travelerParams.getChildrenAges();
        int i15 = 0;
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
        List<Integer> childrenAges2 = travelerParams.getChildrenAges();
        if (!(childrenAges2 instanceof Collection) || !childrenAges2.isEmpty()) {
            Iterator<T> it4 = childrenAges2.iterator();
            while (it4.hasNext()) {
                int iIntValue = ((Number) it4.next()).intValue();
                if (12 <= iIntValue && iIntValue < 18 && (i15 = i15 + 1) < 0) {
                    C41063f.m123536w();
                }
            }
        }
        this.travelersCounts.onNext(new TravelerCounts(travelerParams.getNumberOfAdults(), i15, i14));
    }

    @NotNull
    public final C78331a<Integer> getAdultCountObservable() {
        return this.adultCountObservable;
    }

    @NotNull
    public final C78331a<Integer> getChildCountObservable() {
        return this.childCountObservable;
    }

    @NotNull
    public final C78332b<Unit> getDecrementAdultsObserver() {
        return this.decrementAdultsObserver;
    }

    @NotNull
    public final C78332b<Unit> getDecrementChildrenObserver() {
        return this.decrementChildrenObserver;
    }

    @NotNull
    public final C78332b<Unit> getDecrementInfantObserver() {
        return this.decrementInfantObserver;
    }

    @NotNull
    public final C78332b<Unit> getDecrementYouthObserver() {
        return this.decrementYouthObserver;
    }

    @NotNull
    public final C78332b<Boolean> getDoneButtonClicked() {
        return this.doneButtonClicked;
    }

    @NotNull
    public final C78331a<Boolean> getEnableInfantDecrementStream() {
        return this.enableInfantDecrementStream;
    }

    @NotNull
    public final C78331a<Boolean> getEnableInfantIncrementStream() {
        return this.enableInfantIncrementStream;
    }

    @NotNull
    public final C78331a<Boolean> getEnableYouthDecrementStream() {
        return this.enableYouthDecrementStream;
    }

    @NotNull
    public final C78331a<Boolean> getEnableYouthIncrementStream() {
        return this.enableYouthIncrementStream;
    }

    @NotNull
    public final TravelerPickerErrorViewModel getErrorSummaryViewModel() {
        return (TravelerPickerErrorViewModel) this.errorSummaryViewModel.getValue();
    }

    @NotNull
    public final C78332b<Unit> getIncrementAdultsObserver() {
        return this.incrementAdultsObserver;
    }

    @NotNull
    public final C78332b<Unit> getIncrementChildrenObserver() {
        return this.incrementChildrenObserver;
    }

    @NotNull
    public final C78332b<Unit> getIncrementInfantObserver() {
        return this.incrementInfantObserver;
    }

    @NotNull
    public final C78332b<Unit> getIncrementYouthObserver() {
        return this.incrementYouthObserver;
    }

    @NotNull
    public final C78331a<Integer> getInfantCountObservable() {
        return this.infantCountObservable;
    }

    @NotNull
    public final C78331a<String> getInfantTextObservable() {
        return this.infantTextObservable;
    }

    @NotNull
    public final C78331a<Unit> getInfantTravelerCountChangeObservable() {
        return this.infantTravelerCountChangeObservable;
    }

    @NotNull
    public final C78332b<Boolean> getMoreThanOneInfantObservable() {
        return this.moreThanOneInfantObservable;
    }

    public final boolean getOldInfantPreferenceInLap() {
        return this.oldInfantPreferenceInLap;
    }

    @NotNull
    public final C78331a<TravelerParams> getPreviousTravelerParamsObservable() {
        return this.previousTravelerParamsObservable;
    }

    @NotNull
    public final C78332b<TravelerCounts> getTravelersCounts() {
        return this.travelersCounts;
    }

    @NotNull
    public final TravelerState getTravellersState(boolean isInLap) {
        int i14;
        int i15;
        TravelerParams travelerParamsM246049e = getTravelerParamsObservable().m246049e();
        Intrinsics.m123812g(travelerParamsM246049e);
        TravelerParams travelerParams = travelerParamsM246049e;
        int numberOfAdults = travelerParams.getNumberOfAdults();
        List<Integer> childrenAges = travelerParams.getChildrenAges();
        int i16 = 0;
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
        boolean z14 = TravelerPickerUtilKt.tooManyTravellers(numberOfAdults, travelerParams.getChildrenAges().size());
        boolean z15 = TravelerPickerUtilKt.tooManyInLap(isInLap, i14, numberOfAdults, i15);
        boolean z16 = TravelerPickerUtilKt.tooManyInSeat(isInLap, i14, numberOfAdults, i15);
        List<Integer> childrenAges3 = travelerParams.getChildrenAges();
        if (!(childrenAges3 instanceof Collection) || !childrenAges3.isEmpty()) {
            Iterator<T> it5 = childrenAges3.iterator();
            while (it5.hasNext()) {
                int iIntValue2 = ((Number) it5.next()).intValue();
                if (2 <= iIntValue2 && iIntValue2 < 12 && (i16 = i16 + 1) < 0) {
                    C41063f.m123536w();
                }
            }
        }
        return new TravelerState(z14, z15, z16, TravelerPickerUtilKt.tooManyUnder18Travellers(i14, i15, i16), true);
    }

    @NotNull
    public final C78332b<Boolean> getValidateTravelerObserver() {
        return this.validateTravelerObserver;
    }

    @NotNull
    public final C78331a<Integer> getYouthCountObservable() {
        return this.youthCountObservable;
    }

    @NotNull
    public final C78331a<String> getYouthTextObservable() {
        return this.youthTextObservable;
    }

    @NotNull
    public final C78331a<Unit> getYouthTravelerCountChangeObservable() {
        return this.youthTravelerCountChangeObservable;
    }

    /* renamed from: isTravellerChanged, reason: from getter */
    public final boolean getIsTravellerChanged() {
        return this.isTravellerChanged;
    }

    public final void setOldInfantPreferenceInLap(boolean z14) {
        this.oldInfantPreferenceInLap = z14;
    }

    public final void setTravellerChanged(boolean z14) {
        this.isTravellerChanged = z14;
    }

    public final void updateIsTravelerChanged() {
        TravelerParams travelerParamsM246049e = this.previousTravelerParamsObservable.m246049e();
        TravelerParams travelerParamsM246049e2 = getTravelerParamsObservable().m246049e();
        if (travelerParamsM246049e == null || travelerParamsM246049e2 == null) {
            this.isTravellerChanged = false;
        } else {
            this.isTravellerChanged = !travelerParamsM246049e2.equalParams(travelerParamsM246049e);
        }
    }
}
