package com.expedia.bookings.itin.scopes;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.expedia.bookings.androidcommon.dagger.NoopActivityLifecycleCallbacks;
import com.expedia.bookings.dagger.ItinComponentFactory;
import com.expedia.bookings.dagger.ItinConfirmationScreenComponent;
import com.expedia.bookings.dagger.ItinScreenComponent;
import com.expedia.bookings.itin.car.pricingRewards.CarItinPricingAdditionalInfoActivity;
import com.expedia.bookings.itin.car.pricingRewards.CarItinPricingRewardsActivity;
import com.expedia.bookings.itin.common.pricing.rewards.activity.FlightItinPricingRewardsActivity;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationActivity;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationRouterActivity;
import com.expedia.bookings.itin.hotel.pricingRewards.HotelItinPricingAdditionalInfoActivity;
import com.expedia.bookings.itin.hotel.pricingRewards.HotelItinPricingRewardsActivity;
import com.expedia.bookings.itin.utils.navigation.ItinActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinInjectingActivityLifecycleCallbacks.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/itin/scopes/ItinInjectingActivityLifecycleCallbacks;", "Lcom/expedia/bookings/androidcommon/dagger/NoopActivityLifecycleCallbacks;", "componentFactory", "Lcom/expedia/bookings/dagger/ItinComponentFactory;", "<init>", "(Lcom/expedia/bookings/dagger/ItinComponentFactory;)V", "onActivityCreated", "", "activity", "Landroid/app/Activity;", "savedInstanceState", "Landroid/os/Bundle;", "buildItinScreenComponent", "Lcom/expedia/bookings/dagger/ItinScreenComponent;", "Landroidx/appcompat/app/AppCompatActivity;", "buildItinConfirmationScreenComponent", "Lcom/expedia/bookings/dagger/ItinConfirmationScreenComponent;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinInjectingActivityLifecycleCallbacks extends NoopActivityLifecycleCallbacks {
    public static final int $stable = 8;

    @NotNull
    private final ItinComponentFactory componentFactory;

    public ItinInjectingActivityLifecycleCallbacks(@NotNull ItinComponentFactory componentFactory) {
        Intrinsics.checkNotNullParameter(componentFactory, "componentFactory");
        this.componentFactory = componentFactory;
    }

    private final ItinConfirmationScreenComponent buildItinConfirmationScreenComponent(AppCompatActivity activity) {
        return this.componentFactory.itinConfirmationScreenComponentFactory().create(activity, activity);
    }

    private final ItinScreenComponent buildItinScreenComponent(AppCompatActivity activity) {
        ItinScreenComponent.Factory factoryItinScreenComponentFactory = this.componentFactory.itinScreenComponentFactory();
        Intent intent = activity.getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        return factoryItinScreenComponentFactory.create(activity, intent, activity);
    }

    @Override // com.expedia.bookings.androidcommon.dagger.NoopActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity activity, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if ((activity instanceof ItinActivity) && (activity instanceof AppCompatActivity)) {
            AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
            ItinScreenComponent itinScreenComponentBuildItinScreenComponent = buildItinScreenComponent(appCompatActivity);
            if (activity instanceof CarItinPricingRewardsActivity) {
                itinScreenComponentBuildItinScreenComponent.inject((CarItinPricingRewardsActivity) activity);
            } else if (activity instanceof CarItinPricingAdditionalInfoActivity) {
                itinScreenComponentBuildItinScreenComponent.inject((CarItinPricingAdditionalInfoActivity) activity);
            } else if (activity instanceof HotelItinPricingAdditionalInfoActivity) {
                itinScreenComponentBuildItinScreenComponent.inject((HotelItinPricingAdditionalInfoActivity) activity);
            } else if (activity instanceof HotelItinPricingRewardsActivity) {
                itinScreenComponentBuildItinScreenComponent.inject((HotelItinPricingRewardsActivity) activity);
            } else if (activity instanceof FlightItinPricingRewardsActivity) {
                FlightItinPricingRewardsActivity flightItinPricingRewardsActivity = (FlightItinPricingRewardsActivity) activity;
                itinScreenComponentBuildItinScreenComponent.inject(flightItinPricingRewardsActivity);
                flightItinPricingRewardsActivity.getSupportFragmentManager().m18183q1(new ItinInjectingFragmentLifecycleCallbacks(itinScreenComponentBuildItinScreenComponent), true);
            } else if (activity instanceof ItinConfirmationActivity) {
                buildItinConfirmationScreenComponent(appCompatActivity).inject((ItinConfirmationActivity) activity);
            } else if (activity instanceof ItinConfirmationRouterActivity) {
                buildItinConfirmationScreenComponent(appCompatActivity).inject((ItinConfirmationRouterActivity) activity);
            }
            ((FragmentActivity) activity).getSupportFragmentManager().m18183q1(itinScreenComponentBuildItinScreenComponent.itinScreenActivityInjectingCallbacks(), true);
        }
    }
}
