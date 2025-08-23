package com.expedia.bookings.dagger;

import android.os.Bundle;
import com.expedia.bookings.androidcommon.dagger.ActivityScope;
import com.expedia.profile.fragment.ProfileFragmentType;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeleteAccountComponent.kt */
@ActivityScope
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m122960d2 = {"Lcom/expedia/bookings/dagger/DeleteAccountComponent;", "Lcom/expedia/bookings/dagger/ProfileFragmentComponent;", "Factory", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface DeleteAccountComponent extends ProfileFragmentComponent {

    /* compiled from: DeleteAccountComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/dagger/DeleteAccountComponent$Factory;", "", "create", "Lcom/expedia/bookings/dagger/DeleteAccountComponent;", "type", "Lcom/expedia/profile/fragment/ProfileFragmentType;", "args", "Landroid/os/Bundle;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Factory {
        @NotNull
        DeleteAccountComponent create(@NotNull ProfileFragmentType type, Bundle args);
    }
}
