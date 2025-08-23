package com.expedia.bookings.androidcommon.dagger;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ComponentInjector.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0006J\u001d\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\bH&¢\u0006\u0002\u0010\tJ\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0006J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\rH&¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/dagger/ComponentInjector;", "Activity", "", "inject", "", "activity", "(Ljava/lang/Object;)V", PhoneLaunchActivity.TAG, "Landroidx/fragment/app/Fragment;", "(Ljava/lang/Object;Landroidx/fragment/app/Fragment;)V", "unRegisterLifeCycleCallBacks", "getActivityCallback", "Lcom/expedia/bookings/androidcommon/dagger/NoopActivityLifecycleCallbacks;", "Landroid/app/Activity;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface ComponentInjector<Activity> {
    @NotNull
    NoopActivityLifecycleCallbacks getActivityCallback(@NotNull Activity activity);

    void inject(Activity activity);

    void inject(Activity activity, @NotNull Fragment f14);

    void unRegisterLifeCycleCallBacks(Activity activity);
}
