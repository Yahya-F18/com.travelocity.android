package com.expedia.bookings.androidcommon.search.travelerpicker;

import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.extensions.ObservableOld;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import ws3.AbstractC80849q;

/* compiled from: TravelerPickerErrorViewModel.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R%\u0010\t\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR%\u0010\r\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\fR%\u0010\u000f\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\fR%\u0010\u0011\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u0012\u0010\fR%\u0010\u0013\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\n\u001a\u0004\b\u0014\u0010\fR\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR)\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u001b0\u00158\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001a¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/search/travelerpicker/TravelerPickerErrorViewModel;", "", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "Lvt3/b;", "", "kotlin.jvm.PlatformType", "tooManyInfantsInLap", "Lvt3/b;", "getTooManyInfantsInLap", "()Lvt3/b;", "tooManyInfantsInSeat", "getTooManyInfantsInSeat", "tooManyTravelers", "getTooManyTravelers", "tooManyUnder18Travelers", "getTooManyUnder18Travelers", "invalidChildAges", "getInvalidChildAges", "Lws3/q;", "", "showErrorMessage", "Lws3/q;", "getShowErrorMessage", "()Lws3/q;", "Lkotlin/Pair;", "showErrorSummary", "getShowErrorSummary", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TravelerPickerErrorViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Boolean> invalidChildAges;

    @NotNull
    private final AbstractC80849q<String> showErrorMessage;

    @NotNull
    private final AbstractC80849q<Pair<String, String>> showErrorSummary;

    @NotNull
    private final C78332b<Boolean> tooManyInfantsInLap;

    @NotNull
    private final C78332b<Boolean> tooManyInfantsInSeat;

    @NotNull
    private final C78332b<Boolean> tooManyTravelers;

    @NotNull
    private final C78332b<Boolean> tooManyUnder18Travelers;

    public TravelerPickerErrorViewModel(@NotNull final StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        C78332b<Boolean> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.tooManyInfantsInLap = c78332bM246056c;
        C78332b<Boolean> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.tooManyInfantsInSeat = c78332bM246056c2;
        C78332b<Boolean> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.tooManyTravelers = c78332bM246056c3;
        C78332b<Boolean> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.tooManyUnder18Travelers = c78332bM246056c4;
        C78332b<Boolean> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.invalidChildAges = c78332bM246056c5;
        ObservableOld observableOld = ObservableOld.INSTANCE;
        Boolean bool = Boolean.FALSE;
        AbstractC80849q<Boolean> abstractC80849qStartWithItem = c78332bM246056c.startWithItem(bool);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qStartWithItem, "startWithItem(...)");
        AbstractC80849q<Boolean> abstractC80849qStartWithItem2 = c78332bM246056c2.startWithItem(bool);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qStartWithItem2, "startWithItem(...)");
        AbstractC80849q<Boolean> abstractC80849qStartWithItem3 = c78332bM246056c3.startWithItem(bool);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qStartWithItem3, "startWithItem(...)");
        AbstractC80849q<Boolean> abstractC80849qStartWithItem4 = c78332bM246056c4.startWithItem(bool);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qStartWithItem4, "startWithItem(...)");
        this.showErrorMessage = observableOld.combineLatest(abstractC80849qStartWithItem, abstractC80849qStartWithItem2, abstractC80849qStartWithItem3, abstractC80849qStartWithItem4, new Function4() { // from class: com.expedia.bookings.androidcommon.search.travelerpicker.a
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return TravelerPickerErrorViewModel.showErrorMessage$lambda$0(stringSource, (Boolean) obj, (Boolean) obj2, (Boolean) obj3, (Boolean) obj4);
            }
        });
        AbstractC80849q<Boolean> abstractC80849qStartWithItem5 = c78332bM246056c.startWithItem(bool);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qStartWithItem5, "startWithItem(...)");
        AbstractC80849q<Boolean> abstractC80849qStartWithItem6 = c78332bM246056c2.startWithItem(bool);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qStartWithItem6, "startWithItem(...)");
        AbstractC80849q<Boolean> abstractC80849qStartWithItem7 = c78332bM246056c3.startWithItem(bool);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qStartWithItem7, "startWithItem(...)");
        AbstractC80849q<Boolean> abstractC80849qStartWithItem8 = c78332bM246056c5.startWithItem(bool);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qStartWithItem8, "startWithItem(...)");
        AbstractC80849q<Boolean> abstractC80849qStartWithItem9 = c78332bM246056c4.startWithItem(bool);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qStartWithItem9, "startWithItem(...)");
        this.showErrorSummary = observableOld.combineLatest(abstractC80849qStartWithItem5, abstractC80849qStartWithItem6, abstractC80849qStartWithItem7, abstractC80849qStartWithItem8, abstractC80849qStartWithItem9, new Function5() { // from class: com.expedia.bookings.androidcommon.search.travelerpicker.b
            @Override // kotlin.jvm.functions.Function5
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                return TravelerPickerErrorViewModel.showErrorSummary$lambda$1(stringSource, (Boolean) obj, (Boolean) obj2, (Boolean) obj3, (Boolean) obj4, (Boolean) obj5);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String showErrorMessage$lambda$0(StringSource stringSource, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
        return bool3.booleanValue() ? stringSource.template(C10001R.plurals.max_travelers_exceeded_label, 6).put("maximum", 6).format().toString() : bool.booleanValue() ? stringSource.fetch(C10001R.string.max_one_infant_per_lap) : bool2.booleanValue() ? stringSource.fetch(C10001R.string.max_two_infants_seated_per_adult) : bool4.booleanValue() ? stringSource.template(C10001R.plurals.new_max_travelers_under18_exceeded_text_TEMPLATE, 4).put("maximum", 4).format().toString() : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair showErrorSummary$lambda$1(StringSource stringSource, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5) {
        return bool3.booleanValue() ? new Pair(stringSource.fetch(C10001R.string.new_max_travelers_exceeded_label), stringSource.template(C10001R.plurals.new_max_travelers_exceeded_text_TEMPLATE, 6).put("maximum", 6).format().toString()) : bool.booleanValue() ? new Pair(stringSource.fetch(C10001R.string.new_max_one_infant_per_lap_label), stringSource.fetch(C10001R.string.new_max_one_infant_per_lap_text)) : bool2.booleanValue() ? new Pair(stringSource.fetch(C10001R.string.new_max_two_infants_seated_per_adult_label), stringSource.fetch(C10001R.string.new_max_two_infants_seated_per_adult_text)) : bool4.booleanValue() ? new Pair(stringSource.fetch(C10001R.string.age_selection_required), stringSource.fetch(C10001R.string.add_ages_to_continue)) : bool5.booleanValue() ? new Pair(stringSource.fetch(C10001R.string.new_max_travelers_exceeded_label), stringSource.template(C10001R.plurals.new_max_travelers_under18_exceeded_text_TEMPLATE, 4).put("maximum", 4).format().toString()) : new Pair("", "");
    }

    @NotNull
    public final C78332b<Boolean> getInvalidChildAges() {
        return this.invalidChildAges;
    }

    @NotNull
    public final AbstractC80849q<String> getShowErrorMessage() {
        return this.showErrorMessage;
    }

    @NotNull
    public final AbstractC80849q<Pair<String, String>> getShowErrorSummary() {
        return this.showErrorSummary;
    }

    @NotNull
    public final C78332b<Boolean> getTooManyInfantsInLap() {
        return this.tooManyInfantsInLap;
    }

    @NotNull
    public final C78332b<Boolean> getTooManyInfantsInSeat() {
        return this.tooManyInfantsInSeat;
    }

    @NotNull
    public final C78332b<Boolean> getTooManyTravelers() {
        return this.tooManyTravelers;
    }

    @NotNull
    public final C78332b<Boolean> getTooManyUnder18Travelers() {
        return this.tooManyUnder18Travelers;
    }
}
