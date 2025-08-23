package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.dagger.FragmentScope;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.profile.settings.SettingsActivity;
import com.expedia.profile.settings.SettingsFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SettingsBaseComponent.kt */
@FragmentScope
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\bJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/dagger/SettingsBaseComponent;", "", "inject", "", PhoneLaunchActivity.TAG, "Lcom/expedia/profile/settings/SettingsFragment;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/expedia/profile/settings/SettingsActivity;", "Factory", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface SettingsBaseComponent {

    /* compiled from: SettingsBaseComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/bookings/dagger/SettingsBaseComponent$Factory;", "", "create", "Lcom/expedia/bookings/dagger/SettingsBaseComponent;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Factory {
        @NotNull
        SettingsBaseComponent create();
    }

    void inject(@NotNull SettingsActivity a14);

    void inject(@NotNull SettingsFragment f14);
}
