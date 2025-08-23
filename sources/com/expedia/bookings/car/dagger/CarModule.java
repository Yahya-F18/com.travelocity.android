package com.expedia.bookings.car.dagger;

import android.content.Context;
import android.location.Location;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterSearchSuggestionViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.NoOpFilterSearchSuggestionViewModel;
import com.expedia.bookings.androidcommon.location.CurrentLocationObservable;
import com.expedia.bookings.car.p072vm.NativeCarsWebRouterImpl;
import com.expedia.cars.map.NavigateToMaps;
import com.expedia.cars.map.NavigateToMapsImpl;
import com.expedia.cars.search.tracking.FareFinderTracking;
import com.expedia.cars.search.tracking.FareFinderTrackingImpl;
import com.expedia.cars.webView.NativeCarsWebRouter;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;

/* compiled from: CarModule.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH'J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH'¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/car/dagger/CarModule;", "", "<init>", "()V", "provideNativeWebRouter", "Lcom/expedia/cars/webView/NativeCarsWebRouter;", "nativeCarsRouter", "Lcom/expedia/bookings/car/vm/NativeCarsWebRouterImpl;", "provideFareFinderTracking", "Lcom/expedia/cars/search/tracking/FareFinderTracking;", "fareFinderTrackingImpl", "Lcom/expedia/cars/search/tracking/FareFinderTrackingImpl;", "provideNavigateMapsRouter", "Lcom/expedia/cars/map/NavigateToMaps;", "nativeMapRouter", "Lcom/expedia/cars/map/NavigateToMapsImpl;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class CarModule {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: CarModule.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/car/dagger/CarModule$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lws3/q;", "Landroid/location/Location;", "provideLocationObservable$project_travelocityRelease", "(Landroid/content/Context;)Lws3/q;", "provideLocationObservable", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterSearchSuggestionViewModel;", "provideFilterSearchSuggestionViewModel", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterSearchSuggestionViewModel;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FilterSearchSuggestionViewModel provideFilterSearchSuggestionViewModel() {
            return new NoOpFilterSearchSuggestionViewModel();
        }

        @NotNull
        public final AbstractC80849q<Location> provideLocationObservable$project_travelocityRelease(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            AbstractC80849q<Location> abstractC80849qCreate = CurrentLocationObservable.create(context);
            Intrinsics.checkNotNullExpressionValue(abstractC80849qCreate, "create(...)");
            return abstractC80849qCreate;
        }

        private Companion() {
        }
    }

    @NotNull
    public abstract FareFinderTracking provideFareFinderTracking(@NotNull FareFinderTrackingImpl fareFinderTrackingImpl);

    @NotNull
    public abstract NativeCarsWebRouter provideNativeWebRouter(@NotNull NativeCarsWebRouterImpl nativeCarsRouter);

    @NotNull
    public abstract NavigateToMaps provideNavigateMapsRouter(@NotNull NavigateToMapsImpl nativeMapRouter);
}
