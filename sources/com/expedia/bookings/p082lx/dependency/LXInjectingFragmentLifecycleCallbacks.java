package com.expedia.bookings.p082lx.dependency;

import android.content.Context;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment;
import com.expedia.bookings.dagger.LXComponent;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p423m3.C46079q1;
import p423m3.C46084r2;

/* compiled from: LXInjectingFragmentLifecycleCallbacks.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/lx/dependency/LXInjectingFragmentLifecycleCallbacks;", "Landroidx/fragment/app/FragmentManager$l;", "Lcom/expedia/bookings/dagger/LXComponent;", "lxComponent", "<init>", "(Lcom/expedia/bookings/dagger/LXComponent;)V", "Landroidx/fragment/app/FragmentManager;", "fm", "Landroidx/fragment/app/Fragment;", "fragment", "Landroid/content/Context;", "context", "", "onFragmentPreAttached", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/content/Context;)V", "Lcom/expedia/bookings/dagger/LXComponent;", "getLxComponent", "()Lcom/expedia/bookings/dagger/LXComponent;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LXInjectingFragmentLifecycleCallbacks extends FragmentManager.AbstractC3984l {
    public static final int $stable = 8;

    @NotNull
    private final LXComponent lxComponent;

    public LXInjectingFragmentLifecycleCallbacks(@NotNull LXComponent lxComponent) {
        Intrinsics.checkNotNullParameter(lxComponent, "lxComponent");
        this.lxComponent = lxComponent;
    }

    @NotNull
    public final LXComponent getLxComponent() {
        return this.lxComponent;
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public void onFragmentPreAttached(@NotNull FragmentManager fm4, @NotNull Fragment fragment, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(fm4, "fm");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(context, "context");
        super.onFragmentPreAttached(fm4, fragment, context);
        if (fragment instanceof SortAndFilterFragment) {
            SortAndFilterFragment sortAndFilterFragment = (SortAndFilterFragment) fragment;
            FragmentActivity activity = sortAndFilterFragment.getActivity();
            if (activity != null) {
                C46079q1.m145380b(activity.getWindow(), true);
                Window window = activity.getWindow();
                if (window != null) {
                    window.setStatusBarColor(activity.getColor(C18515R.color.canvas__neutral__background_color));
                }
                new C46084r2(activity.getWindow(), activity.getWindow().getDecorView()).m145425e(!((activity.getResources().getConfiguration().uiMode & 48) == 32));
            }
            this.lxComponent.inject(sortAndFilterFragment);
        }
    }
}
