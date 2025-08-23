package com.expedia.bookings.fragment;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FragmentInjectingLifecycleCallbacks.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R@\u0010\u0014\u001a.\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0011j\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004`\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/fragment/FragmentInjectingLifecycleCallbacks;", "Landroidx/fragment/app/FragmentManager$l;", "<init>", "()V", "Lcom/expedia/bookings/fragment/FragmentDependencyInjector;", "injector", "", "registerInjector", "(Lcom/expedia/bookings/fragment/FragmentDependencyInjector;)V", "Landroidx/fragment/app/FragmentManager;", "fm", "Landroidx/fragment/app/Fragment;", PhoneLaunchActivity.TAG, "Landroid/content/Context;", "context", "onFragmentPreAttached", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/content/Context;)V", "Ljava/util/HashMap;", "Ljava/lang/Class;", "Lkotlin/collections/HashMap;", "injectors", "Ljava/util/HashMap;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class FragmentInjectingLifecycleCallbacks extends FragmentManager.AbstractC3984l {
    public static final int $stable = 8;

    @NotNull
    private final HashMap<Class<?>, FragmentDependencyInjector<?>> injectors = new HashMap<>();

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public void onFragmentPreAttached(@NotNull FragmentManager fm4, @NotNull Fragment f14, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(fm4, "fm");
        Intrinsics.checkNotNullParameter(f14, "f");
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentDependencyInjector<?> fragmentDependencyInjector = this.injectors.get(f14.getClass());
        if (fragmentDependencyInjector != null) {
            fragmentDependencyInjector.injectFragment(f14);
        }
    }

    public final void registerInjector(@NotNull FragmentDependencyInjector<?> injector) {
        Intrinsics.checkNotNullParameter(injector, "injector");
        this.injectors.put(injector.getFragmentClass(), injector);
    }
}
