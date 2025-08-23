package com.expedia.p125lx.checkout;

import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.checkout.BaseCreateTripViewModel;
import com.expedia.bookings.androidcommon.data.C10185Db;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.ApiError;
import com.expedia.bookings.data.p075lx.ErrorDetailInfo;
import com.expedia.bookings.data.p075lx.ErrorInfo;
import com.expedia.bookings.data.p075lx.LXCreateTripRequestParams;
import com.expedia.bookings.data.p075lx.LXCreateTripResponse;
import com.expedia.bookings.services.ILXServices;
import com.expedia.bookings.utils.RetrofitUtils;
import com.expedia.bookings.utils.Strings;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.dependency.LXDependencySource;
import com.expedia.p125lx.tracking.LXInfositeTrackingSource;
import com.google.gson.C19435m;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88513c;
import zs3.InterfaceC88517g;

/* compiled from: LXCreateTripViewModel.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR=\u0010\u000b\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012 \u0013*\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00100\u00100\u000f8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R%\u0010\u0018\u001a\u0010\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\u00170\u00170\u000f8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016R%\u0010\u001b\u001a\u0010\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\u001a0\u001a0\u000f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\u0016R%\u0010\u001d\u001a\u0010\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\u00120\u00120\u000f8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u001e\u0010\u0016R\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-¨\u0006."}, m122960d2 = {"Lcom/expedia/lx/checkout/LXCreateTripViewModel;", "Lcom/expedia/bookings/androidcommon/checkout/BaseCreateTripViewModel;", "Lcom/expedia/lx/dependency/LXDependencySource;", "lxDependencySource", "<init>", "(Lcom/expedia/lx/dependency/LXDependencySource;)V", "Lcom/expedia/bookings/data/ApiError$Code;", "errorCode", "", "errorMessage", "", "displayErrorAlert", "(Lcom/expedia/bookings/data/ApiError$Code;I)V", "cancelCreateTripCall", "()V", "Lvt3/b;", "Lkotlin/Pair;", "Lcom/expedia/bookings/data/ApiError;", "", "kotlin.jvm.PlatformType", "Lvt3/b;", "getDisplayErrorAlert", "()Lvt3/b;", "Lcom/expedia/bookings/data/lx/LXCreateTripRequestParams;", "createTripRequestStream", "getCreateTripRequestStream", "Lcom/google/gson/m;", "createTripObjectStream", "getCreateTripObjectStream", "createTripIdStream", "getCreateTripIdStream", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lxs3/c;", "createTripApiDisposable", "Lxs3/c;", "Lcom/expedia/lx/tracking/LXInfositeTrackingSource;", "infositeTracking", "Lcom/expedia/lx/tracking/LXInfositeTrackingSource;", "Lio/reactivex/rxjava3/observers/c;", "Lcom/expedia/bookings/data/lx/LXCreateTripResponse;", "createTripRespObserver", "Lio/reactivex/rxjava3/observers/c;", "getCreateTripRespObserver", "()Lio/reactivex/rxjava3/observers/c;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class LXCreateTripViewModel extends BaseCreateTripViewModel {
    public static final int $stable = 8;
    private InterfaceC83962c createTripApiDisposable;

    @NotNull
    private final C78332b<String> createTripIdStream;

    @NotNull
    private final C78332b<C19435m> createTripObjectStream;

    @NotNull
    private final C78332b<LXCreateTripRequestParams> createTripRequestStream;

    @NotNull
    private final AbstractC35179c<LXCreateTripResponse> createTripRespObserver;

    @NotNull
    private final C78332b<Pair<ApiError, String>> displayErrorAlert;

    @NotNull
    private final LXInfositeTrackingSource infositeTracking;

    @NotNull
    private final StringSource stringSource;

    public LXCreateTripViewModel(@NotNull final LXDependencySource lxDependencySource) {
        Intrinsics.checkNotNullParameter(lxDependencySource, "lxDependencySource");
        C78332b<Pair<ApiError, String>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.displayErrorAlert = c78332bM246056c;
        C78332b<LXCreateTripRequestParams> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.createTripRequestStream = c78332bM246056c2;
        C78332b<C19435m> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.createTripObjectStream = c78332bM246056c3;
        C78332b<String> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.createTripIdStream = c78332bM246056c4;
        this.stringSource = lxDependencySource.getStringSource();
        this.infositeTracking = lxDependencySource.getLxInfositeTracking();
        this.createTripRespObserver = new AbstractC35179c<LXCreateTripResponse>() { // from class: com.expedia.lx.checkout.LXCreateTripViewModel$createTripRespObserver$1
            @Override // ws3.InterfaceC80856x
            public void onError(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                Log.m40556e("CreateTrip", "Error: " + throwable.getMessage());
                if (RetrofitUtils.isNetworkError(throwable)) {
                    this.this$0.getNoNetworkObservable().onNext(Unit.f159932a);
                }
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(LXCreateTripResponse response) {
                String description;
                ErrorInfo errorInfo;
                List<ErrorDetailInfo> errors;
                Intrinsics.checkNotNullParameter(response, "response");
                Log.m40556e("CreateTrip", "Success: " + response.getTripid());
                C10185Db.getTripBucket().clearLX();
                List<ErrorInfo> errors2 = response.getErrors();
                ErrorDetailInfo errorDetailInfo = (errors2 == null || (errorInfo = (ErrorInfo) CollectionsKt.firstOrNull(errors2)) == null || (errors = errorInfo.getErrors()) == null) ? null : (ErrorDetailInfo) CollectionsKt.firstOrNull(errors);
                if (Strings.isNotEmpty(response.getTripid())) {
                    C78332b<String> createTripIdStream = this.this$0.getCreateTripIdStream();
                    String tripid = response.getTripid();
                    if (tripid == null) {
                        tripid = "";
                    }
                    createTripIdStream.onNext(tripid);
                    return;
                }
                boolean zU = false;
                if (errorDetailInfo != null && (description = errorDetailInfo.getDescription()) != null) {
                    zU = StringsKt.m130301U(description, "9003 Unable to create product due to lack of inventory", false, 2, null);
                }
                if (zU) {
                    this.this$0.displayErrorAlert(ApiError.Code.LIMITED_INVENTORY, C16007R.string.lx_create_trip_availability_error_fallback);
                } else {
                    this.this$0.displayErrorAlert(ApiError.Code.UNKNOWN_ERROR, C10001R.string.create_trip_error_fallback);
                }
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        };
        getPerformCreateTrip().withLatestFrom(c78332bM246056c2, (InterfaceC88513c<? super Unit, ? super U, ? extends R>) new InterfaceC88513c() { // from class: com.expedia.lx.checkout.LXCreateTripViewModel.1
            @Override // zs3.InterfaceC88513c
            public final LXCreateTripRequestParams apply(Unit unit, LXCreateTripRequestParams lXCreateTripRequestParams) {
                return lXCreateTripRequestParams;
            }
        }).subscribe((InterfaceC88517g<? super R>) new InterfaceC88517g() { // from class: com.expedia.lx.checkout.LXCreateTripViewModel.2
            @Override // zs3.InterfaceC88517g
            public final void accept(LXCreateTripRequestParams lXCreateTripRequestParams) {
                LXCreateTripViewModel lXCreateTripViewModel = LXCreateTripViewModel.this;
                ILXServices lxServices = lxDependencySource.getLxServices();
                Intrinsics.m123812g(lXCreateTripRequestParams);
                lXCreateTripViewModel.createTripApiDisposable = lxServices.createTrip(lXCreateTripRequestParams, LXCreateTripViewModel.this.getCreateTripRespObserver());
            }
        });
        getPerformCreateTripV1().withLatestFrom(c78332bM246056c3, (InterfaceC88513c<? super Unit, ? super U, ? extends R>) new InterfaceC88513c() { // from class: com.expedia.lx.checkout.LXCreateTripViewModel.3
            @Override // zs3.InterfaceC88513c
            public final C19435m apply(Unit unit, C19435m c19435m) {
                return c19435m;
            }
        }).subscribe((InterfaceC88517g<? super R>) new InterfaceC88517g() { // from class: com.expedia.lx.checkout.LXCreateTripViewModel.4
            @Override // zs3.InterfaceC88517g
            public final void accept(C19435m c19435m) {
                LXCreateTripViewModel lXCreateTripViewModel = LXCreateTripViewModel.this;
                ILXServices lxServices = lxDependencySource.getLxServices();
                Intrinsics.m123812g(c19435m);
                lXCreateTripViewModel.createTripApiDisposable = lxServices.createTrip(c19435m, LXCreateTripViewModel.this.getCreateTripRespObserver());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void displayErrorAlert(ApiError.Code errorCode, int errorMessage) {
        this.displayErrorAlert.onNext(new Pair<>(new ApiError(errorCode), this.stringSource.fetch(errorMessage)));
        this.infositeTracking.trackAppLXCreateTripFail(errorCode.name());
    }

    public final void cancelCreateTripCall() {
        InterfaceC83962c interfaceC83962c = this.createTripApiDisposable;
        if (interfaceC83962c == null || interfaceC83962c.isDisposed()) {
            return;
        }
        InterfaceC83962c interfaceC83962c2 = this.createTripApiDisposable;
        if (interfaceC83962c2 != null) {
            interfaceC83962c2.dispose();
        }
        this.createTripApiDisposable = null;
    }

    @NotNull
    public final C78332b<String> getCreateTripIdStream() {
        return this.createTripIdStream;
    }

    @NotNull
    public final C78332b<C19435m> getCreateTripObjectStream() {
        return this.createTripObjectStream;
    }

    @NotNull
    public final C78332b<LXCreateTripRequestParams> getCreateTripRequestStream() {
        return this.createTripRequestStream;
    }

    @NotNull
    public final AbstractC35179c<LXCreateTripResponse> getCreateTripRespObserver() {
        return this.createTripRespObserver;
    }

    @NotNull
    public final C78332b<Pair<ApiError, String>> getDisplayErrorAlert() {
        return this.displayErrorAlert;
    }
}
