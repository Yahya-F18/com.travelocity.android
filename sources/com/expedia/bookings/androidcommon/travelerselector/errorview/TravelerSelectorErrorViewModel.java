package com.expedia.bookings.androidcommon.travelerselector.errorview;

import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.extensions.ObservableOld;
import kotlin.Metadata;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import ws3.AbstractC80849q;

/* compiled from: TravelerSelectorErrorViewModel.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\rR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000eR\u0016\u0010\b\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R%\u0010\u0014\u001a\u0010\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\t0\t0\u00128\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R%\u0010\u0018\u001a\u0010\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\t0\t0\u00128\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R%\u0010\u001a\u001a\u0010\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\t0\t0\u00128\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017R%\u0010\u001c\u001a\u0010\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\t0\t0\u00128\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\u0017R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/errorview/TravelerSelectorErrorViewModel;", "", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "", "maxTravelersCount", "", "tooManyTravelersErrorMessage", "invalidChildAgesErrorMessage", "", "shouldShowSDUISearchFormNewDesign", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;ILjava/lang/String;Ljava/lang/String;Z)V", "I", "Ljava/lang/String;", "Z", "getShouldShowSDUISearchFormNewDesign", "()Z", "Lvt3/b;", "kotlin.jvm.PlatformType", "tooManyInfantsInLap", "Lvt3/b;", "getTooManyInfantsInLap", "()Lvt3/b;", "tooManyInfantsInSeat", "getTooManyInfantsInSeat", "tooManyTravelers", "getTooManyTravelers", "invalidChildAges", "getInvalidChildAges", "Lws3/q;", "errorMessage", "Lws3/q;", "getErrorMessage", "()Lws3/q;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TravelerSelectorErrorViewModel {
    public static final int $stable = 8;

    @NotNull
    private final AbstractC80849q<String> errorMessage;

    @NotNull
    private final C78332b<Boolean> invalidChildAges;
    private final String invalidChildAgesErrorMessage;
    private final int maxTravelersCount;
    private final boolean shouldShowSDUISearchFormNewDesign;

    @NotNull
    private final C78332b<Boolean> tooManyInfantsInLap;

    @NotNull
    private final C78332b<Boolean> tooManyInfantsInSeat;

    @NotNull
    private final C78332b<Boolean> tooManyTravelers;
    private final String tooManyTravelersErrorMessage;

    public TravelerSelectorErrorViewModel(@NotNull final StringSource stringSource, int i14, String str, String str2, boolean z14) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.maxTravelersCount = i14;
        this.tooManyTravelersErrorMessage = str;
        this.invalidChildAgesErrorMessage = str2;
        this.shouldShowSDUISearchFormNewDesign = z14;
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
        this.invalidChildAges = c78332bM246056c4;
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
        this.errorMessage = observableOld.combineLatest(abstractC80849qStartWithItem, abstractC80849qStartWithItem2, abstractC80849qStartWithItem3, abstractC80849qStartWithItem4, new Function4() { // from class: com.expedia.bookings.androidcommon.travelerselector.errorview.a
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return TravelerSelectorErrorViewModel.errorMessage$lambda$0(this.f48062d, stringSource, (Boolean) obj, (Boolean) obj2, (Boolean) obj3, (Boolean) obj4);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String errorMessage$lambda$0(TravelerSelectorErrorViewModel travelerSelectorErrorViewModel, StringSource stringSource, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
        if (bool3.booleanValue()) {
            if (!travelerSelectorErrorViewModel.shouldShowSDUISearchFormNewDesign) {
                return stringSource.template(C10001R.plurals.max_traveler_reached_TEMPLATE, travelerSelectorErrorViewModel.maxTravelersCount).put("maximum", travelerSelectorErrorViewModel.maxTravelersCount).format().toString();
            }
            String str = travelerSelectorErrorViewModel.tooManyTravelersErrorMessage;
            return (str == null || StringsKt.m130339n0(str)) ? stringSource.fetch(C10001R.string.max_traveler_error) : travelerSelectorErrorViewModel.tooManyTravelersErrorMessage;
        }
        if (bool.booleanValue()) {
            return stringSource.fetch(C10001R.string.max_infant_per_lap);
        }
        if (bool2.booleanValue()) {
            return stringSource.fetch(C10001R.string.max_infant_per_adult);
        }
        if (!bool4.booleanValue()) {
            return "";
        }
        if (!travelerSelectorErrorViewModel.shouldShowSDUISearchFormNewDesign) {
            return stringSource.fetch(C10001R.string.invalid_child_age_error);
        }
        String str2 = travelerSelectorErrorViewModel.invalidChildAgesErrorMessage;
        return (str2 == null || StringsKt.m130339n0(str2)) ? stringSource.fetch(C10001R.string.invalid_child_age_error_sdui_design) : travelerSelectorErrorViewModel.invalidChildAgesErrorMessage;
    }

    @NotNull
    public final AbstractC80849q<String> getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    public final C78332b<Boolean> getInvalidChildAges() {
        return this.invalidChildAges;
    }

    public final boolean getShouldShowSDUISearchFormNewDesign() {
        return this.shouldShowSDUISearchFormNewDesign;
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

    public /* synthetic */ TravelerSelectorErrorViewModel(StringSource stringSource, int i14, String str, String str2, boolean z14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(stringSource, i14, (i15 & 4) != 0 ? null : str, (i15 & 8) != 0 ? null : str2, (i15 & 16) != 0 ? false : z14);
    }
}
