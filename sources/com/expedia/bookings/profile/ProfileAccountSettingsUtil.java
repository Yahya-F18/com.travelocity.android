package com.expedia.bookings.profile;

import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileAccountSettingsUtil.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/profile/ProfileAccountSettingsUtil;", "", "openFlightPreferencesPage", "", "activity", "Landroidx/fragment/app/FragmentActivity;", "openFFM", "openPassport", "openDeleteAccount", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ProfileAccountSettingsUtil {
    void openDeleteAccount(@NotNull FragmentActivity activity);

    void openFFM(@NotNull FragmentActivity activity);

    void openFlightPreferencesPage(@NotNull FragmentActivity activity);

    void openPassport(@NotNull FragmentActivity activity);
}
