package com.expedia.bookings.dagger;

import com.expedia.android.design.component.dialog.UDSDialog;
import com.expedia.bookings.androidcommon.dagger.ActivityScope;
import com.expedia.bookings.androidcommon.typeahead.TypeAheadFragment;
import com.expedia.profile.activity.ProfileActivity;
import com.expedia.profile.personalinfo.ProfileErrorDialogViewModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileComponent.kt */
@ActivityScope
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u0000 \u000e2\u00020\u0001:\u0002\u000e\u000fJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&R\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/dagger/ProfileComponent;", "", "inject", "", "udsDialog", "Lcom/expedia/android/design/component/dialog/UDSDialog;", "profileActivity", "Lcom/expedia/profile/activity/ProfileActivity;", "fragment", "Lcom/expedia/bookings/androidcommon/typeahead/TypeAheadFragment;", "profileErrorDialogViewModel", "Lcom/expedia/profile/personalinfo/ProfileErrorDialogViewModel;", "getProfileErrorDialogViewModel", "()Lcom/expedia/profile/personalinfo/ProfileErrorDialogViewModel;", "Companion", "Factory", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ProfileComponent {

    @NotNull
    public static final String COMPONENT_EXTRA = "COMPONENT_EXTRA";

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* compiled from: ProfileComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/dagger/ProfileComponent$Companion;", "", "<init>", "()V", "COMPONENT_EXTRA", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String COMPONENT_EXTRA = "COMPONENT_EXTRA";

        private Companion() {
        }
    }

    /* compiled from: ProfileComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/bookings/dagger/ProfileComponent$Factory;", "", "create", "Lcom/expedia/bookings/dagger/ProfileComponent;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Factory {
        @NotNull
        ProfileComponent create();
    }

    @NotNull
    ProfileErrorDialogViewModel getProfileErrorDialogViewModel();

    void inject(@NotNull UDSDialog udsDialog);

    void inject(@NotNull TypeAheadFragment fragment);

    void inject(@NotNull ProfileActivity profileActivity);
}
