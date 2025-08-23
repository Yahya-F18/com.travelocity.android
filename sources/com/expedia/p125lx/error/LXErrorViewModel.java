package com.expedia.p125lx.error;

import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.error.legacy.LobErrorViewModel;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.ApiError;
import com.expedia.bookings.utils.RxKt;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.tracking.LXResultsTrackingSource;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import ws3.InterfaceC80856x;

/* compiled from: LXErrorViewModel.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013H\u0014¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0019\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR%\u0010\u001e\u001a\u0010\u0012\f\u0012\n \u001d*\u0004\u0018\u00010\f0\f0\u001c8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R%\u0010\"\u001a\u0010\u0012\f\u0012\n \u001d*\u0004\u0018\u00010\f0\f0\u001c8\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!R%\u0010$\u001a\u0010\u0012\f\u0012\n \u001d*\u0004\u0018\u00010\f0\f0\u001c8\u0006¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!R%\u0010&\u001a\u0010\u0012\f\u0012\n \u001d*\u0004\u0018\u00010\f0\f0\u001c8\u0006¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b'\u0010!R%\u0010(\u001a\u0010\u0012\f\u0012\n \u001d*\u0004\u0018\u00010\f0\f0\u001c8\u0006¢\u0006\f\n\u0004\b(\u0010\u001f\u001a\u0004\b)\u0010!R%\u0010*\u001a\u0010\u0012\f\u0012\n \u001d*\u0004\u0018\u00010\f0\f0\u001c8\u0006¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b+\u0010!¨\u0006,"}, m122960d2 = {"Lcom/expedia/lx/error/LXErrorViewModel;", "Lcom/expedia/bookings/androidcommon/error/legacy/LobErrorViewModel;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/lx/tracking/LXResultsTrackingSource;", "lxResultsTracking", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "brandNameSource", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "fetchResources", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/lx/tracking/LXResultsTrackingSource;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;)V", "", "showDefaultErrorScreen", "()V", "Lcom/expedia/bookings/data/ApiError;", "error", "offerErrorHandler", "(Lcom/expedia/bookings/data/ApiError;)V", "Lws3/x;", "searchErrorHandler", "()Lws3/x;", "checkoutApiErrorHandler", "createTripErrorHandler", "", "defaultErrorDrawable", "()I", "Lcom/expedia/lx/tracking/LXResultsTrackingSource;", "Lvt3/b;", "kotlin.jvm.PlatformType", "showNoInternetDialog", "Lvt3/b;", "getShowNoInternetDialog", "()Lvt3/b;", "showModifySearchScreen", "getShowModifySearchScreen", "retryButtonClicked", "getRetryButtonClicked", "showErrorScreen", "getShowErrorScreen", "handlePaginationError", "getHandlePaginationError", "resetView", "getResetView", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final class LXErrorViewModel extends LobErrorViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Unit> handlePaginationError;

    @NotNull
    private final LXResultsTrackingSource lxResultsTracking;

    @NotNull
    private final C78332b<Unit> resetView;

    @NotNull
    private final C78332b<Unit> retryButtonClicked;

    @NotNull
    private final C78332b<Unit> showErrorScreen;

    @NotNull
    private final C78332b<Unit> showModifySearchScreen;

    @NotNull
    private final C78332b<Unit> showNoInternetDialog;

    /* compiled from: LXErrorViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ApiError.Code.values().length];
            try {
                iArr[ApiError.Code.LX_PAGINATION_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ApiError.Code.LX_SEARCH_NO_RESULTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ApiError.Code.GRAHPQL_SEARCH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ApiError.Code.CURRENT_LOCATION_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ApiError.Code.NO_INTERNET.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LXErrorViewModel(@NotNull StringSource stringSource, @NotNull LXResultsTrackingSource lxResultsTracking, @NotNull BrandNameSource brandNameSource, @NotNull IFetchResources fetchResources) {
        super(stringSource, brandNameSource, fetchResources);
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(lxResultsTracking, "lxResultsTracking");
        Intrinsics.checkNotNullParameter(brandNameSource, "brandNameSource");
        Intrinsics.checkNotNullParameter(fetchResources, "fetchResources");
        this.lxResultsTracking = lxResultsTracking;
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.showNoInternetDialog = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.showModifySearchScreen = c78332bM246056c2;
        C78332b<Unit> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.retryButtonClicked = c78332bM246056c3;
        C78332b<Unit> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.showErrorScreen = c78332bM246056c4;
        C78332b<Unit> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.handlePaginationError = c78332bM246056c5;
        C78332b<Unit> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.resetView = c78332bM246056c6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit checkoutApiErrorHandler$lambda$1(ApiError it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createTripErrorHandler$lambda$2(ApiError it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit searchErrorHandler$lambda$0(LXErrorViewModel lXErrorViewModel, ApiError apiError) {
        Intrinsics.checkNotNullParameter(apiError, "apiError");
        C78332b<Unit> c78332b = lXErrorViewModel.resetView;
        Unit unit = Unit.f159932a;
        c78332b.onNext(unit);
        ApiError.Code errorCode = apiError.getErrorCode();
        int i14 = errorCode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[errorCode.ordinal()];
        if (i14 == 1) {
            lXErrorViewModel.handlePaginationError.onNext(unit);
        } else if (i14 == 2) {
            lXErrorViewModel.getImageObservable().onNext(Integer.valueOf(C18515R.drawable.icon__search));
            lXErrorViewModel.getErrorMessageObservable().onNext(lXErrorViewModel.getStringSource().fetch(C10001R.string.error_no_result_message));
            lXErrorViewModel.getButtonOneTextObservable().onNext(lXErrorViewModel.getStringSource().fetch(C10001R.string.edit_search));
            lXErrorViewModel.subscribeActionToButtonPress(lXErrorViewModel.showModifySearchScreen);
            lXErrorViewModel.showErrorScreen.onNext(unit);
        } else if (i14 == 3) {
            lXErrorViewModel.showDefaultErrorScreen();
        } else if (i14 == 4) {
            lXErrorViewModel.showModifySearchScreen.onNext(unit);
        } else if (i14 != 5) {
            lXErrorViewModel.showDefaultErrorScreen();
        } else {
            lXErrorViewModel.showNoInternetDialog.onNext(unit);
        }
        lXErrorViewModel.lxResultsTracking.trackNoSearchResults(apiError);
        return unit;
    }

    private final void showDefaultErrorScreen() {
        makeDefaultError();
        subscribeActionToButtonPress(this.retryButtonClicked);
        this.showErrorScreen.onNext(Unit.f159932a);
    }

    @Override // com.expedia.bookings.androidcommon.error.legacy.LobErrorViewModel
    @NotNull
    public InterfaceC80856x<ApiError> checkoutApiErrorHandler() {
        return RxKt.endlessObserver(new Function1() { // from class: com.expedia.lx.error.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LXErrorViewModel.checkoutApiErrorHandler$lambda$1((ApiError) obj);
            }
        });
    }

    @Override // com.expedia.bookings.androidcommon.error.legacy.LobErrorViewModel
    @NotNull
    public InterfaceC80856x<ApiError> createTripErrorHandler() {
        return RxKt.endlessObserver(new Function1() { // from class: com.expedia.lx.error.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LXErrorViewModel.createTripErrorHandler$lambda$2((ApiError) obj);
            }
        });
    }

    @Override // com.expedia.bookings.androidcommon.error.legacy.BaseErrorViewModel
    public int defaultErrorDrawable() {
        return C18515R.drawable.icon__error;
    }

    @NotNull
    public final C78332b<Unit> getHandlePaginationError() {
        return this.handlePaginationError;
    }

    @NotNull
    public final C78332b<Unit> getResetView() {
        return this.resetView;
    }

    @NotNull
    public final C78332b<Unit> getRetryButtonClicked() {
        return this.retryButtonClicked;
    }

    @NotNull
    public final C78332b<Unit> getShowErrorScreen() {
        return this.showErrorScreen;
    }

    @NotNull
    public final C78332b<Unit> getShowModifySearchScreen() {
        return this.showModifySearchScreen;
    }

    @NotNull
    public final C78332b<Unit> getShowNoInternetDialog() {
        return this.showNoInternetDialog;
    }

    public final void offerErrorHandler(@NotNull ApiError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.resetView.onNext(Unit.f159932a);
        if (error.getErrorCode() == ApiError.Code.NO_INTERNET) {
            getTitleObservable().onNext(getStringSource().fetch(C16007R.string.error_title_no_internet));
            getSubTitleObservable().onNext(getStringSource().fetch(C10001R.string.error_no_internet));
            getButtonOneTextObservable().onNext(getStringSource().fetch(C10001R.string.retry));
            subscribeActionToButtonPress(this.retryButtonClicked);
            return;
        }
        getImageObservable().onNext(Integer.valueOf(C18515R.drawable.icon__error));
        getSubTitleObservable().onNext(getStringSource().fetch(C16007R.string.lx_error_details));
        getButtonOneTextObservable().onNext(getStringSource().fetch(C10001R.string.retry));
        subscribeActionToButtonPress(this.retryButtonClicked);
    }

    @Override // com.expedia.bookings.androidcommon.error.legacy.LobErrorViewModel
    @NotNull
    public InterfaceC80856x<ApiError> searchErrorHandler() {
        return RxKt.endlessObserver(new Function1() { // from class: com.expedia.lx.error.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LXErrorViewModel.searchErrorHandler$lambda$0(this.f53185d, (ApiError) obj);
            }
        });
    }
}
