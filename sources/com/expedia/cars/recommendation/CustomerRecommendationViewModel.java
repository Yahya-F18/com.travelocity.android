package com.expedia.cars.recommendation;

import aw3.InterfaceC5604i;
import aw3.InterfaceC5625s0;
import com.expedia.cars.analytics.CarsTracking;
import com.expedia.cars.shared.SharedDetailViewState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import tl.CarAnalytics;

/* compiled from: CustomerRecommendationViewModel.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J3\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R \u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\b0\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Lcom/expedia/cars/recommendation/CustomerRecommendationViewModel;", "", "", "url", "feedback", "referrer", "Ltl/j;", "carAnalytics", "", "submitFeedback", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ltl/j;)V", "trackAnalytics", "(Ltl/j;)V", "Lcom/expedia/cars/analytics/CarsTracking;", "getCarsTracking", "()Lcom/expedia/cars/analytics/CarsTracking;", "carsTracking", "Law3/s0;", "Lcom/expedia/cars/shared/SharedDetailViewState;", "getState", "()Law3/s0;", "state", "Lkotlin/Function1;", "Lcom/expedia/cars/recommendation/CustomerRecommendationViewEvent;", "getAction", "()Lkotlin/jvm/functions/Function1;", "action", "Law3/i;", "Lcom/expedia/cars/recommendation/CustomerRecommendationViewEffect;", "getEffect", "()Law3/i;", "effect", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CustomerRecommendationViewModel {
    @NotNull
    Function1<CustomerRecommendationViewEvent, Unit> getAction();

    @NotNull
    CarsTracking getCarsTracking();

    @NotNull
    InterfaceC5604i<CustomerRecommendationViewEffect> getEffect();

    @NotNull
    InterfaceC5625s0<SharedDetailViewState> getState();

    void submitFeedback(@NotNull String url, @NotNull String feedback, String referrer, CarAnalytics carAnalytics);

    void trackAnalytics(CarAnalytics carAnalytics);
}
