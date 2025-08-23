package com.expedia.bookings.profile;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.bookings.androidcommon.udsCommonActivity.UDSFullScreenDialogActivity;
import com.expedia.bookings.androidcommon.udsCommonActivity.UDSFullScreenDialogDisplayState;
import com.expedia.bookings.utils.intent.IntentFactory;
import com.expedia.profile.activity.ProfileActivity;
import com.expedia.profile.activity.ProfileMainActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileAccountSettingsUtil.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/profile/ProfileAccountSettingsUtilImpl;", "Lcom/expedia/bookings/profile/ProfileAccountSettingsUtil;", "intentfactory", "Lcom/expedia/bookings/utils/intent/IntentFactory;", "<init>", "(Lcom/expedia/bookings/utils/intent/IntentFactory;)V", "openFlightPreferencesPage", "", "activity", "Landroidx/fragment/app/FragmentActivity;", "openFFM", "openPassport", "openDeleteAccount", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ProfileAccountSettingsUtilImpl implements ProfileAccountSettingsUtil {
    public static final int $stable = 8;

    @NotNull
    private final IntentFactory intentfactory;

    public ProfileAccountSettingsUtilImpl(@NotNull IntentFactory intentfactory) {
        Intrinsics.checkNotNullParameter(intentfactory, "intentfactory");
        this.intentfactory = intentfactory;
    }

    @Override // com.expedia.bookings.profile.ProfileAccountSettingsUtil
    public void openDeleteAccount(@NotNull FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        OmnitureTracking.trackAccountDeleteAction();
        Intent intentCreateIntent = this.intentfactory.createIntent(ProfileMainActivity.class);
        intentCreateIntent.putExtra("COMPONENT_EXTRA", ProfileIdentifier.DELETE_ACCOUNT.getId());
        intentCreateIntent.putExtra(UDSFullScreenDialogActivity.DISPLAY_STATE, UDSFullScreenDialogDisplayState.LIGHT_WITH_TOOLBAR);
        intentCreateIntent.setFlags(67108864);
        activity.startActivity(intentCreateIntent);
    }

    @Override // com.expedia.bookings.profile.ProfileAccountSettingsUtil
    public void openFFM(@NotNull FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intentCreateIntent = this.intentfactory.createIntent(ProfileMainActivity.class);
        intentCreateIntent.putExtra("COMPONENT_EXTRA", ProfileIdentifier.FFM.getId());
        intentCreateIntent.putExtra(UDSFullScreenDialogActivity.DISPLAY_STATE, UDSFullScreenDialogDisplayState.LIGHT_WITH_TOOLBAR);
        intentCreateIntent.setFlags(67108864);
        activity.startActivity(intentCreateIntent);
    }

    @Override // com.expedia.bookings.profile.ProfileAccountSettingsUtil
    public void openFlightPreferencesPage(@NotNull FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intentCreateIntent = this.intentfactory.createIntent(ProfileActivity.class);
        intentCreateIntent.putExtra("COMPONENT_EXTRA", ProfileIdentifier.FLIGHT_PREFERENCES.getId());
        intentCreateIntent.putExtra(UDSFullScreenDialogActivity.DISPLAY_STATE, UDSFullScreenDialogDisplayState.LIGHT_WITH_TOOLBAR);
        intentCreateIntent.setFlags(67108864);
        activity.startActivity(intentCreateIntent);
    }

    @Override // com.expedia.bookings.profile.ProfileAccountSettingsUtil
    public void openPassport(@NotNull FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intentCreateIntent = this.intentfactory.createIntent(ProfileMainActivity.class);
        intentCreateIntent.putExtra("COMPONENT_EXTRA", ProfileIdentifier.PASSPORT.getId());
        intentCreateIntent.putExtra(UDSFullScreenDialogActivity.DISPLAY_STATE, UDSFullScreenDialogDisplayState.LIGHT_WITH_TOOLBAR);
        intentCreateIntent.setFlags(67108864);
        activity.startActivity(intentCreateIntent);
    }
}
