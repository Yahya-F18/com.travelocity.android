package com.expedia.hotels.error;

import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.error.legacy.LobErrorViewModel;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.ApiError;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.utils.RxKt;
import com.expedia.bookings.utils.StrUtils;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.tracking.HotelErrorTracking;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import vt3.C78331a;
import vt3.C78332b;
import ws3.InterfaceC80856x;
import zs3.InterfaceC88517g;

/* compiled from: HotelErrorViewModel.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0014¢\u0006\u0004\b\u0017\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0014¢\u0006\u0004\b\u0018\u0010\u0016J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001dR%\u0010!\u001a\u0010\u0012\f\u0012\n  *\u0004\u0018\u00010\u001f0\u001f0\u001e8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R%\u0010%\u001a\u0010\u0012\f\u0012\n  *\u0004\u0018\u00010\u00190\u00190\u001e8\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b&\u0010$R%\u0010(\u001a\u0010\u0012\f\u0012\n  *\u0004\u0018\u00010\u00190\u00190'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R+\u00103\u001a\u00020\u00142\u0006\u0010,\u001a\u00020\u00148B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u00064"}, m122960d2 = {"Lcom/expedia/hotels/error/HotelErrorViewModel;", "Lcom/expedia/bookings/androidcommon/error/legacy/LobErrorViewModel;", "Lcom/expedia/hotels/tracking/HotelErrorTracking;", "errorTracking", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "brandNameSource", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "fetchResources", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "<init>", "(Lcom/expedia/hotels/tracking/HotelErrorTracking;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;)V", "Lorg/joda/time/LocalDate;", "date", "", "formatDateByLocal", "(Lorg/joda/time/LocalDate;)Ljava/lang/String;", "Lws3/x;", "Lcom/expedia/bookings/data/ApiError;", "searchErrorHandler", "()Lws3/x;", "createTripErrorHandler", "checkoutApiErrorHandler", "", "handleCheckoutErrors", "()V", "Lcom/expedia/hotels/tracking/HotelErrorTracking;", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "Lvt3/a;", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "kotlin.jvm.PlatformType", "paramsSubject", "Lvt3/a;", "getParamsSubject", "()Lvt3/a;", "searchErrorObservable", "getSearchErrorObservable", "Lvt3/b;", "pinnedNotFoundToNearByHotelObservable", "Lvt3/b;", "getPinnedNotFoundToNearByHotelObservable", "()Lvt3/b;", "<set-?>", "error$delegate", "Lkotlin/properties/ReadWriteProperty;", "getError", "()Lcom/expedia/bookings/data/ApiError;", "setError", "(Lcom/expedia/bookings/data/ApiError;)V", "error", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelErrorViewModel extends LobErrorViewModel {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(HotelErrorViewModel.class, "error", "getError()Lcom/expedia/bookings/data/ApiError;", 0))};
    public static final int $stable = 8;

    @NotNull
    private final BuildConfigProvider buildConfigProvider;

    /* renamed from: error$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty error;

    @NotNull
    private final HotelErrorTracking errorTracking;

    @NotNull
    private final C78331a<HotelSearchParams> paramsSubject;

    @NotNull
    private final C78332b<Unit> pinnedNotFoundToNearByHotelObservable;

    @NotNull
    private final C78331a<Unit> searchErrorObservable;

    /* compiled from: HotelErrorViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ApiError.Code.values().length];
            try {
                iArr[ApiError.Code.INVALID_INPUT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ApiError.Code.HOTEL_SEARCH_NO_RESULTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ApiError.Code.HOTEL_MAP_SEARCH_NO_RESULTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ApiError.Code.HOTEL_FILTER_NO_RESULTS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ApiError.Code.HOTEL_PINNED_NOT_FOUND.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelErrorViewModel(@NotNull HotelErrorTracking errorTracking, @NotNull final StringSource stringSource, @NotNull BrandNameSource brandNameSource, @NotNull IFetchResources fetchResources, @NotNull BuildConfigProvider buildConfigProvider) {
        super(stringSource, brandNameSource, fetchResources);
        Intrinsics.checkNotNullParameter(errorTracking, "errorTracking");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(brandNameSource, "brandNameSource");
        Intrinsics.checkNotNullParameter(fetchResources, "fetchResources");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        this.errorTracking = errorTracking;
        this.buildConfigProvider = buildConfigProvider;
        C78331a<HotelSearchParams> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.paramsSubject = c78331aM246046c;
        C78331a<Unit> c78331aM246046c2 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c2, "create(...)");
        this.searchErrorObservable = c78331aM246046c2;
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.pinnedNotFoundToNearByHotelObservable = c78332bM246056c;
        this.error = Delegates.f160366a.m123904a();
        getErrorButtonClickedObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.error.HotelErrorViewModel.1

            /* compiled from: HotelErrorViewModel.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: com.expedia.hotels.error.HotelErrorViewModel$1$WhenMappings */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[ApiError.Code.values().length];
                    try {
                        iArr[ApiError.Code.HOTEL_SEARCH_NO_RESULTS.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[ApiError.Code.HOTEL_MAP_SEARCH_NO_RESULTS.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[ApiError.Code.HOTEL_FILTER_NO_RESULTS.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[ApiError.Code.HOTEL_PINNED_NOT_FOUND.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                ApiError.Code errorCode = HotelErrorViewModel.this.getError().getErrorCode();
                int i14 = errorCode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[errorCode.ordinal()];
                if (i14 == 1) {
                    HotelErrorViewModel.this.getSearchErrorObservable().onNext(Unit.f159932a);
                    return;
                }
                if (i14 == 2) {
                    HotelErrorViewModel.this.getSearchErrorObservable().onNext(Unit.f159932a);
                    return;
                }
                if (i14 == 3) {
                    HotelErrorViewModel.this.getFilterNoResultsObservable().onNext(Unit.f159932a);
                } else if (i14 != 4) {
                    HotelErrorViewModel.this.getDefaultErrorObservable().onNext(Unit.f159932a);
                } else {
                    HotelErrorViewModel.this.getPinnedNotFoundToNearByHotelObservable().onNext(Unit.f159932a);
                }
            }
        });
        c78331aM246046c.subscribe(RxKt.endlessObserver(new Function1() { // from class: com.expedia.hotels.error.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HotelErrorViewModel._init_$lambda$0(this.f52448d, stringSource, (HotelSearchParams) obj);
            }
        }));
        getClickBack().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.error.HotelErrorViewModel.3
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                HotelErrorViewModel.this.handleCheckoutErrors();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(HotelErrorViewModel hotelErrorViewModel, StringSource stringSource, HotelSearchParams hotelSearchParams) {
        String str;
        C78331a<String> titleObservable = hotelErrorViewModel.getTitleObservable();
        SuggestionV4.RegionNames regionNames = hotelSearchParams.getSuggestion().regionNames;
        if ((regionNames == null || (str = regionNames.shortName) == null) && (str = hotelSearchParams.getSuggestion().regionNames.fullName) == null) {
            str = "";
        }
        titleObservable.onNext(str);
        LocalDate checkIn = hotelSearchParams.getCheckIn();
        LocalDate checkOut = hotelSearchParams.getCheckOut();
        if (checkIn == null || checkOut == null) {
            hotelErrorViewModel.getSubTitleObservable().onNext(StrUtils.formatGuestString(stringSource, hotelSearchParams.getGuests()));
        } else {
            hotelErrorViewModel.getSubTitleObservable().onNext(stringSource.template(C15181R.string.start_dash_end_date_range_with_guests_TEMPLATE).put("startdate", hotelErrorViewModel.formatDateByLocal(checkIn)).put("enddate", hotelErrorViewModel.formatDateByLocal(checkOut)).put("guests", StrUtils.formatGuestString(stringSource, hotelSearchParams.getGuests())).format().toString());
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit checkoutApiErrorHandler$lambda$3(ApiError it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createTripErrorHandler$lambda$2(ApiError it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ApiError getError() {
        return (ApiError) this.error.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit searchErrorHandler$lambda$1(HotelErrorViewModel hotelErrorViewModel, ApiError it) {
        String strName;
        Intrinsics.checkNotNullParameter(it, "it");
        hotelErrorViewModel.setError(it);
        ApiError.Code errorCode = hotelErrorViewModel.getError().getErrorCode();
        int i14 = errorCode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[errorCode.ordinal()];
        if (i14 == 1) {
            hotelErrorViewModel.getImageObservable().onNext(Integer.valueOf(C15181R.drawable.error_search));
            hotelErrorViewModel.getErrorMessageObservable().onNext(hotelErrorViewModel.getStringSource().fetch(C10001R.string.error_no_result_message));
            hotelErrorViewModel.getButtonOneTextObservable().onNext(hotelErrorViewModel.getStringSource().fetch(C10001R.string.edit_search));
            ApiError.Code errorCode2 = hotelErrorViewModel.getError().getErrorCode();
            Intrinsics.m123812g(errorCode2);
            String strName2 = errorCode2.name();
            ApiError.ErrorInfo errorInfo = hotelErrorViewModel.getError().errorInfo;
            String str = errorInfo != null ? errorInfo.field : null;
            if (str == null) {
                str = "";
            }
            hotelErrorViewModel.errorTracking.trackHotelsNoResult(strName2 + ":" + str);
        } else if (i14 == 2) {
            hotelErrorViewModel.getImageObservable().onNext(Integer.valueOf(C15181R.drawable.error_search));
            hotelErrorViewModel.getErrorMessageObservable().onNext(hotelErrorViewModel.getStringSource().fetch(C10001R.string.error_no_result_message));
            hotelErrorViewModel.getButtonOneTextObservable().onNext(hotelErrorViewModel.getStringSource().fetch(C10001R.string.edit_search));
            HotelErrorTracking hotelErrorTracking = hotelErrorViewModel.errorTracking;
            ApiError.Code errorCode3 = hotelErrorViewModel.getError().getErrorCode();
            Intrinsics.m123812g(errorCode3);
            hotelErrorTracking.trackHotelsNoResult(errorCode3.name());
        } else if (i14 == 3) {
            hotelErrorViewModel.getImageObservable().onNext(Integer.valueOf(C15181R.drawable.error_search));
            hotelErrorViewModel.getErrorMessageObservable().onNext(hotelErrorViewModel.getStringSource().fetch(C10001R.string.error_no_result_message));
            hotelErrorViewModel.getButtonOneTextObservable().onNext(hotelErrorViewModel.getStringSource().fetch(C10001R.string.edit_search));
            hotelErrorViewModel.getTitleObservable().onNext(hotelErrorViewModel.getStringSource().fetch(C15181R.string.visible_map_area));
            HotelErrorTracking hotelErrorTracking2 = hotelErrorViewModel.errorTracking;
            ApiError.Code errorCode4 = hotelErrorViewModel.getError().getErrorCode();
            Intrinsics.m123812g(errorCode4);
            hotelErrorTracking2.trackHotelsNoResult(errorCode4.name());
        } else if (i14 == 4) {
            hotelErrorViewModel.getImageObservable().onNext(Integer.valueOf(C15181R.drawable.error_search));
            hotelErrorViewModel.getErrorMessageObservable().onNext(hotelErrorViewModel.getStringSource().fetch(C10001R.string.error_no_filter_result_message));
            hotelErrorViewModel.getButtonOneTextObservable().onNext(hotelErrorViewModel.getStringSource().fetch(C10001R.string.reset_filter));
            HotelErrorTracking hotelErrorTracking3 = hotelErrorViewModel.errorTracking;
            ApiError.Code errorCode5 = hotelErrorViewModel.getError().getErrorCode();
            Intrinsics.m123812g(errorCode5);
            hotelErrorTracking3.trackHotelsNoResult(errorCode5.name());
        } else if (i14 != 5) {
            hotelErrorViewModel.makeDefaultError();
            ApiError.Code errorCode6 = hotelErrorViewModel.getError().getErrorCode();
            if (errorCode6 == null || (strName = errorCode6.name()) == null) {
                strName = "UNMAPPED_ERROR";
            }
            hotelErrorViewModel.errorTracking.trackHotelsNoResult(strName);
        } else {
            hotelErrorViewModel.getImageObservable().onNext(Integer.valueOf(C15181R.drawable.error_search));
            hotelErrorViewModel.getErrorMessageObservable().onNext(hotelErrorViewModel.getStringSource().fetch(C10001R.string.error_no_pinned_result_message));
            hotelErrorViewModel.getButtonOneTextObservable().onNext(hotelErrorViewModel.getStringSource().fetch(C10001R.string.nearby_results));
            hotelErrorViewModel.errorTracking.trackHotelsNoPinnedResult("Selected hotel not returned in position 0");
        }
        return Unit.f159932a;
    }

    private final void setError(ApiError apiError) {
        this.error.setValue(this, $$delegatedProperties[0], apiError);
    }

    @Override // com.expedia.bookings.androidcommon.error.legacy.LobErrorViewModel
    @NotNull
    public InterfaceC80856x<ApiError> checkoutApiErrorHandler() {
        return RxKt.endlessObserver(new Function1() { // from class: com.expedia.hotels.error.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HotelErrorViewModel.checkoutApiErrorHandler$lambda$3((ApiError) obj);
            }
        });
    }

    @Override // com.expedia.bookings.androidcommon.error.legacy.LobErrorViewModel
    @NotNull
    public InterfaceC80856x<ApiError> createTripErrorHandler() {
        return RxKt.endlessObserver(new Function1() { // from class: com.expedia.hotels.error.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HotelErrorViewModel.createTripErrorHandler$lambda$2((ApiError) obj);
            }
        });
    }

    @NotNull
    public final String formatDateByLocal(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return Intrinsics.m123810e(this.buildConfigProvider.getFlavor(), "hcom") ? LocaleBasedDateFormatUtils.formatLocalDateTodMMM(date) : LocaleBasedDateFormatUtils.localDateToMMMd(date);
    }

    @NotNull
    public final C78331a<HotelSearchParams> getParamsSubject() {
        return this.paramsSubject;
    }

    @NotNull
    public final C78332b<Unit> getPinnedNotFoundToNearByHotelObservable() {
        return this.pinnedNotFoundToNearByHotelObservable;
    }

    @NotNull
    public final C78331a<Unit> getSearchErrorObservable() {
        return this.searchErrorObservable;
    }

    public final void handleCheckoutErrors() {
        getDefaultErrorObservable().onNext(Unit.f159932a);
    }

    @Override // com.expedia.bookings.androidcommon.error.legacy.LobErrorViewModel
    @NotNull
    public InterfaceC80856x<ApiError> searchErrorHandler() {
        return RxKt.endlessObserver(new Function1() { // from class: com.expedia.hotels.error.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HotelErrorViewModel.searchErrorHandler$lambda$1(this.f52450d, (ApiError) obj);
            }
        });
    }
}
