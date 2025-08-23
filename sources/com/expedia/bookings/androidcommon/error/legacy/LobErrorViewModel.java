package com.expedia.bookings.androidcommon.error.legacy;

import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.ApiError;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;
import ws3.InterfaceC80856x;

/* compiled from: LobErrorViewModel.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\b'\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH$¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH$¢\u0006\u0004\b\u000e\u0010\rJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH$¢\u0006\u0004\b\u000f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R%\u0010\u0018\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u000b0\u000b0\u00168\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR%\u0010\u001c\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u000b0\u000b0\u00168\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR%\u0010\u001e\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u000b0\u000b0\u00168\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR%\u0010\"\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010!0!0 8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R%\u0010&\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010!0!0 8\u0006¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b'\u0010%R%\u0010(\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010!0!0 8\u0006¢\u0006\f\n\u0004\b(\u0010#\u001a\u0004\b)\u0010%R%\u0010*\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010!0!0 8\u0006¢\u0006\f\n\u0004\b*\u0010#\u001a\u0004\b+\u0010%R%\u0010,\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010!0!0 8\u0006¢\u0006\f\n\u0004\b,\u0010#\u001a\u0004\b-\u0010%R%\u0010.\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010!0!0 8\u0006¢\u0006\f\n\u0004\b.\u0010#\u001a\u0004\b/\u0010%R%\u00100\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010!0!0 8\u0006¢\u0006\f\n\u0004\b0\u0010#\u001a\u0004\b1\u0010%¨\u00062"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/error/legacy/LobErrorViewModel;", "Lcom/expedia/bookings/androidcommon/error/legacy/BaseErrorViewModel;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "brandNameSource", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "fetchResources", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;)V", "Lws3/x;", "Lcom/expedia/bookings/data/ApiError;", "searchErrorHandler", "()Lws3/x;", "createTripErrorHandler", "checkoutApiErrorHandler", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "getBrandNameSource", "()Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "Lvt3/b;", "kotlin.jvm.PlatformType", "searchApiErrorObserver", "Lvt3/b;", "getSearchApiErrorObserver", "()Lvt3/b;", "checkoutApiErrorObserver", "getCheckoutApiErrorObserver", "createTripErrorObserverable", "getCreateTripErrorObserverable", "Lvt3/a;", "", "checkoutCardErrorObservable", "Lvt3/a;", "getCheckoutCardErrorObservable", "()Lvt3/a;", "checkoutTravelerErrorObservable", "getCheckoutTravelerErrorObservable", "checkoutUnknownErrorObservable", "getCheckoutUnknownErrorObservable", "checkoutAlreadyBookedObservable", "getCheckoutAlreadyBookedObservable", "sessionTimeOutObservable", "getSessionTimeOutObservable", "createTripUnknownErrorObservable", "getCreateTripUnknownErrorObservable", "filterNoResultsObservable", "getFilterNoResultsObservable", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class LobErrorViewModel extends BaseErrorViewModel {
    public static final int $stable = 8;

    @NotNull
    private final BrandNameSource brandNameSource;

    @NotNull
    private final C78331a<Unit> checkoutAlreadyBookedObservable;

    @NotNull
    private final C78332b<ApiError> checkoutApiErrorObserver;

    @NotNull
    private final C78331a<Unit> checkoutCardErrorObservable;

    @NotNull
    private final C78331a<Unit> checkoutTravelerErrorObservable;

    @NotNull
    private final C78331a<Unit> checkoutUnknownErrorObservable;

    @NotNull
    private final C78332b<ApiError> createTripErrorObserverable;

    @NotNull
    private final C78331a<Unit> createTripUnknownErrorObservable;

    @NotNull
    private final C78331a<Unit> filterNoResultsObservable;

    @NotNull
    private final C78332b<ApiError> searchApiErrorObserver;

    @NotNull
    private final C78331a<Unit> sessionTimeOutObservable;

    @NotNull
    private final StringSource stringSource;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LobErrorViewModel(@NotNull StringSource stringSource, @NotNull BrandNameSource brandNameSource, @NotNull IFetchResources fetchResources) {
        super(stringSource, brandNameSource, fetchResources);
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(brandNameSource, "brandNameSource");
        Intrinsics.checkNotNullParameter(fetchResources, "fetchResources");
        this.stringSource = stringSource;
        this.brandNameSource = brandNameSource;
        C78332b<ApiError> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.searchApiErrorObserver = c78332bM246056c;
        C78332b<ApiError> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.checkoutApiErrorObserver = c78332bM246056c2;
        C78332b<ApiError> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.createTripErrorObserverable = c78332bM246056c3;
        C78331a<Unit> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.checkoutCardErrorObservable = c78331aM246046c;
        C78331a<Unit> c78331aM246046c2 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c2, "create(...)");
        this.checkoutTravelerErrorObservable = c78331aM246046c2;
        C78331a<Unit> c78331aM246046c3 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c3, "create(...)");
        this.checkoutUnknownErrorObservable = c78331aM246046c3;
        C78331a<Unit> c78331aM246046c4 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c4, "create(...)");
        this.checkoutAlreadyBookedObservable = c78331aM246046c4;
        C78331a<Unit> c78331aM246046c5 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c5, "create(...)");
        this.sessionTimeOutObservable = c78331aM246046c5;
        C78331a<Unit> c78331aM246046c6 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c6, "create(...)");
        this.createTripUnknownErrorObservable = c78331aM246046c6;
        C78331a<Unit> c78331aM246046c7 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c7, "create(...)");
        this.filterNoResultsObservable = c78331aM246046c7;
        c78332bM246056c2.subscribe(checkoutApiErrorHandler());
        c78332bM246056c3.subscribe(createTripErrorHandler());
        c78332bM246056c.subscribe(searchErrorHandler());
    }

    @NotNull
    public abstract InterfaceC80856x<ApiError> checkoutApiErrorHandler();

    @NotNull
    public abstract InterfaceC80856x<ApiError> createTripErrorHandler();

    @NotNull
    public final BrandNameSource getBrandNameSource() {
        return this.brandNameSource;
    }

    @NotNull
    public final C78331a<Unit> getCheckoutAlreadyBookedObservable() {
        return this.checkoutAlreadyBookedObservable;
    }

    @NotNull
    public final C78332b<ApiError> getCheckoutApiErrorObserver() {
        return this.checkoutApiErrorObserver;
    }

    @NotNull
    public final C78331a<Unit> getCheckoutCardErrorObservable() {
        return this.checkoutCardErrorObservable;
    }

    @NotNull
    public final C78331a<Unit> getCheckoutTravelerErrorObservable() {
        return this.checkoutTravelerErrorObservable;
    }

    @NotNull
    public final C78331a<Unit> getCheckoutUnknownErrorObservable() {
        return this.checkoutUnknownErrorObservable;
    }

    @NotNull
    public final C78332b<ApiError> getCreateTripErrorObserverable() {
        return this.createTripErrorObserverable;
    }

    @NotNull
    public final C78331a<Unit> getCreateTripUnknownErrorObservable() {
        return this.createTripUnknownErrorObservable;
    }

    @NotNull
    public final C78331a<Unit> getFilterNoResultsObservable() {
        return this.filterNoResultsObservable;
    }

    @NotNull
    public final C78332b<ApiError> getSearchApiErrorObserver() {
        return this.searchApiErrorObserver;
    }

    @NotNull
    public final C78331a<Unit> getSessionTimeOutObservable() {
        return this.sessionTimeOutObservable;
    }

    @NotNull
    public final StringSource getStringSource() {
        return this.stringSource;
    }

    @NotNull
    public abstract InterfaceC80856x<ApiError> searchErrorHandler();
}
