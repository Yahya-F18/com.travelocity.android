package com.expedia.bookings.dagger;

import androidx.fragment.app.FragmentActivity;
import com.expedia.bookings.activity.RouterActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: RouterActivityComponent.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/dagger/RouterActivityComponent;", "", "inject", "", "routerActivity", "Lcom/expedia/bookings/activity/RouterActivity;", "Factory", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface RouterActivityComponent {

    /* compiled from: RouterActivityComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/dagger/RouterActivityComponent$Factory;", "", "create", "Lcom/expedia/bookings/dagger/RouterActivityComponent;", "activity", "Landroidx/fragment/app/FragmentActivity;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Factory {
        @NotNull
        RouterActivityComponent create(@NotNull FragmentActivity activity);
    }

    void inject(@NotNull RouterActivity routerActivity);
}
