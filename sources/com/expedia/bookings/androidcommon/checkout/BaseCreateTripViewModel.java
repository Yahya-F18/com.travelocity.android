package com.expedia.bookings.androidcommon.checkout;

import android.app.Activity;
import android.content.Context;
import com.expedia.bookings.data.ApiError;
import com.expedia.bookings.data.TripResponse;
import com.expedia.util.Optional;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;

/* compiled from: BaseCreateTripViewModel.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR%\u0010\r\u001a\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\u00040\u00040\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R%\u0010\u0011\u001a\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\u00040\u00040\u000b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R1\u0010\u0016\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0015 \f*\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00140\u00140\u00138\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R%\u0010\u001b\u001a\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\u001a0\u001a0\u00138\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R%\u0010\u001d\u001a\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\b0\b0\u000b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u000e\u001a\u0004\b\u001e\u0010\u0010R%\u0010 \u001a\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\u001f0\u001f0\u000b8\u0006¢\u0006\f\n\u0004\b \u0010\u000e\u001a\u0004\b!\u0010\u0010R%\u0010\"\u001a\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\b0\b0\u000b8\u0006¢\u0006\f\n\u0004\b\"\u0010\u000e\u001a\u0004\b#\u0010\u0010R1\u0010$\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0015 \f*\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00140\u00140\u000b8\u0006¢\u0006\f\n\u0004\b$\u0010\u000e\u001a\u0004\b%\u0010\u0010R%\u0010&\u001a\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\u00040\u00040\u000b8\u0006¢\u0006\f\n\u0004\b&\u0010\u000e\u001a\u0004\b'\u0010\u0010R%\u0010(\u001a\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\u00150\u00150\u000b8\u0006¢\u0006\f\n\u0004\b(\u0010\u000e\u001a\u0004\b)\u0010\u0010¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/checkout/BaseCreateTripViewModel;", "", "<init>", "()V", "", "reset", "Landroid/content/Context;", "context", "", "isValidContext", "(Landroid/content/Context;)Z", "Lvt3/b;", "kotlin.jvm.PlatformType", "performCreateTrip", "Lvt3/b;", "getPerformCreateTrip", "()Lvt3/b;", "performCreateTripV1", "getPerformCreateTripV1", "Lvt3/a;", "Lcom/expedia/util/Optional;", "Lcom/expedia/bookings/data/TripResponse;", "createTripResponseObservable", "Lvt3/a;", "getCreateTripResponseObservable", "()Lvt3/a;", "", "bundleDatesObservable", "getBundleDatesObservable", "showCreateTripDialogObservable", "getShowCreateTripDialogObservable", "Lcom/expedia/bookings/data/ApiError;", "createTripErrorObservable", "getCreateTripErrorObservable", "showPriceChangeAlertObservable", "getShowPriceChangeAlertObservable", "priceChangeAlertPriceObservable", "getPriceChangeAlertPriceObservable", "noNetworkObservable", "getNoNetworkObservable", "updateOverviewUiObservable", "getUpdateOverviewUiObservable", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public class BaseCreateTripViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78331a<String> bundleDatesObservable;

    @NotNull
    private final C78332b<ApiError> createTripErrorObservable;

    @NotNull
    private final C78331a<Optional<TripResponse>> createTripResponseObservable;

    @NotNull
    private final C78332b<Unit> noNetworkObservable;

    @NotNull
    private final C78332b<Unit> performCreateTrip;

    @NotNull
    private final C78332b<Unit> performCreateTripV1;

    @NotNull
    private final C78332b<Optional<TripResponse>> priceChangeAlertPriceObservable;

    @NotNull
    private final C78332b<Boolean> showCreateTripDialogObservable;

    @NotNull
    private final C78332b<Boolean> showPriceChangeAlertObservable;

    @NotNull
    private final C78332b<TripResponse> updateOverviewUiObservable;

    public BaseCreateTripViewModel() {
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.performCreateTrip = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.performCreateTripV1 = c78332bM246056c2;
        C78331a<Optional<TripResponse>> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.createTripResponseObservable = c78331aM246046c;
        C78331a<String> c78331aM246046c2 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c2, "create(...)");
        this.bundleDatesObservable = c78331aM246046c2;
        C78332b<Boolean> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.showCreateTripDialogObservable = c78332bM246056c3;
        C78332b<ApiError> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.createTripErrorObservable = c78332bM246056c4;
        C78332b<Boolean> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.showPriceChangeAlertObservable = c78332bM246056c5;
        C78332b<Optional<TripResponse>> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.priceChangeAlertPriceObservable = c78332bM246056c6;
        C78332b<Unit> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.noNetworkObservable = c78332bM246056c7;
        C78332b<TripResponse> c78332bM246056c8 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c8, "create(...)");
        this.updateOverviewUiObservable = c78332bM246056c8;
    }

    @NotNull
    public final C78331a<String> getBundleDatesObservable() {
        return this.bundleDatesObservable;
    }

    @NotNull
    public final C78332b<ApiError> getCreateTripErrorObservable() {
        return this.createTripErrorObservable;
    }

    @NotNull
    public final C78331a<Optional<TripResponse>> getCreateTripResponseObservable() {
        return this.createTripResponseObservable;
    }

    @NotNull
    public final C78332b<Unit> getNoNetworkObservable() {
        return this.noNetworkObservable;
    }

    @NotNull
    public final C78332b<Unit> getPerformCreateTrip() {
        return this.performCreateTrip;
    }

    @NotNull
    public final C78332b<Unit> getPerformCreateTripV1() {
        return this.performCreateTripV1;
    }

    @NotNull
    public final C78332b<Optional<TripResponse>> getPriceChangeAlertPriceObservable() {
        return this.priceChangeAlertPriceObservable;
    }

    @NotNull
    public final C78332b<Boolean> getShowCreateTripDialogObservable() {
        return this.showCreateTripDialogObservable;
    }

    @NotNull
    public final C78332b<Boolean> getShowPriceChangeAlertObservable() {
        return this.showPriceChangeAlertObservable;
    }

    @NotNull
    public final C78332b<TripResponse> getUpdateOverviewUiObservable() {
        return this.updateOverviewUiObservable;
    }

    public final boolean isValidContext(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!(context instanceof Activity)) {
            return true;
        }
        Activity activity = (Activity) context;
        return (activity.isDestroyed() || activity.isFinishing()) ? false : true;
    }

    public final void reset() {
        this.createTripResponseObservable.onNext(new Optional<>(null));
    }
}
