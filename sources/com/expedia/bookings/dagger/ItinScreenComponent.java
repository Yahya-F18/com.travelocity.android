package com.expedia.bookings.dagger;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.expedia.android.design.component.dialog.UDSDialog;
import com.expedia.bookings.androidcommon.chatbot.AbstractChatBotUrlDialogFragment;
import com.expedia.bookings.androidcommon.trips.AbstractTripsShareDialogFragment;
import com.expedia.bookings.dagger.tags.DeepLinkRouterScope;
import com.expedia.bookings.fragment.FragmentInjectingLifecycleCallbacks;
import com.expedia.bookings.itin.car.pricingRewards.CarItinPricingAdditionalInfoActivity;
import com.expedia.bookings.itin.car.pricingRewards.CarItinPricingRewardsActivity;
import com.expedia.bookings.itin.common.pricing.rewards.activity.FlightItinPricingRewardsActivity;
import com.expedia.bookings.itin.flight.pricingRewards.additionalInfo.ItinPricingRewardsAdditionalInfoDialogFragment;
import com.expedia.bookings.itin.hotel.pricingRewards.HotelItinPricingAdditionalInfoActivity;
import com.expedia.bookings.itin.hotel.pricingRewards.HotelItinPricingRewardsActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinScreenComponent.kt */
@TripScreenScope
@DeepLinkRouterScope
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0013J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0006H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\bH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\tH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0010H&J\b\u0010\u0011\u001a\u00020\u0012H'¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/dagger/ItinScreenComponent;", "", "inject", "", "itinActivity", "Lcom/expedia/bookings/itin/car/pricingRewards/CarItinPricingRewardsActivity;", "Lcom/expedia/bookings/itin/car/pricingRewards/CarItinPricingAdditionalInfoActivity;", "Lcom/expedia/bookings/itin/hotel/pricingRewards/HotelItinPricingAdditionalInfoActivity;", "Lcom/expedia/bookings/itin/hotel/pricingRewards/HotelItinPricingRewardsActivity;", "Lcom/expedia/bookings/itin/common/pricing/rewards/activity/FlightItinPricingRewardsActivity;", "consentFragment", "Lcom/expedia/android/design/component/dialog/UDSDialog;", "itinFragment", "Lcom/expedia/bookings/itin/flight/pricingRewards/additionalInfo/ItinPricingRewardsAdditionalInfoDialogFragment;", "fragment", "Lcom/expedia/bookings/androidcommon/chatbot/AbstractChatBotUrlDialogFragment;", "Lcom/expedia/bookings/androidcommon/trips/AbstractTripsShareDialogFragment;", "itinScreenActivityInjectingCallbacks", "Lcom/expedia/bookings/fragment/FragmentInjectingLifecycleCallbacks;", "Factory", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ItinScreenComponent {

    /* compiled from: ItinScreenComponent.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH&¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/dagger/ItinScreenComponent$Factory;", "", "create", "Lcom/expedia/bookings/dagger/ItinScreenComponent;", "appCompatActivity", "Landroidx/appcompat/app/AppCompatActivity;", CancelUrlParams.intent, "Landroid/content/Intent;", "context", "Landroid/content/Context;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Factory {
        @NotNull
        ItinScreenComponent create(@NotNull AppCompatActivity appCompatActivity, @NotNull Intent intent, @NotNull Context context);
    }

    void inject(@NotNull UDSDialog consentFragment);

    void inject(@NotNull AbstractChatBotUrlDialogFragment fragment);

    void inject(@NotNull AbstractTripsShareDialogFragment fragment);

    void inject(@NotNull CarItinPricingAdditionalInfoActivity itinActivity);

    void inject(@NotNull CarItinPricingRewardsActivity itinActivity);

    void inject(@NotNull FlightItinPricingRewardsActivity itinActivity);

    void inject(@NotNull ItinPricingRewardsAdditionalInfoDialogFragment itinFragment);

    void inject(@NotNull HotelItinPricingAdditionalInfoActivity itinActivity);

    void inject(@NotNull HotelItinPricingRewardsActivity itinActivity);

    @NotNull
    FragmentInjectingLifecycleCallbacks itinScreenActivityInjectingCallbacks();
}
