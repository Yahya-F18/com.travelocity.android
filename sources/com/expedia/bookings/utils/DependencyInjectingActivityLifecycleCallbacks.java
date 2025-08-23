package com.expedia.bookings.utils;

import android.app.Activity;
import android.os.Bundle;
import com.expedia.bookings.androidcommon.dagger.NoopActivityLifecycleCallbacks;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: DependencyInjectingActivityLifecycleCallbacks.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u0007J\u001d\u0010\t\u001a\u00020\n2\u0010\u0010\f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\r¢\u0006\u0002\u0010\u000eJ\u001a\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016R:\u0010\u0004\u001a.\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0005j\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/utils/DependencyInjectingActivityLifecycleCallbacks;", "Lcom/expedia/bookings/androidcommon/dagger/NoopActivityLifecycleCallbacks;", "<init>", "()V", "dependencyResolver", "Ljava/util/HashMap;", "Ljava/lang/Class;", "Lcom/expedia/bookings/utils/DependencyResolver;", "Lkotlin/collections/HashMap;", "register", "", "resolver", "resolvers", "", "([Lcom/expedia/bookings/utils/DependencyResolver;)V", "onActivityCreated", "activity", "Landroid/app/Activity;", "savedInstanceState", "Landroid/os/Bundle;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class DependencyInjectingActivityLifecycleCallbacks extends NoopActivityLifecycleCallbacks {
    public static final int $stable = 8;

    @NotNull
    private final HashMap<Class<?>, DependencyResolver<?>> dependencyResolver = new HashMap<>();

    @Override // com.expedia.bookings.androidcommon.dagger.NoopActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity activity, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        DependencyResolver<?> dependencyResolver = this.dependencyResolver.get(activity.getClass());
        if (dependencyResolver != null) {
            dependencyResolver.resolveDependencies(activity);
        }
    }

    public final void register(@NotNull DependencyResolver<?> resolver) {
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        this.dependencyResolver.put(resolver.getActivityClass(), resolver);
    }

    public final void register(@NotNull DependencyResolver<?>[] resolvers) {
        Intrinsics.checkNotNullParameter(resolvers, "resolvers");
        for (DependencyResolver<?> dependencyResolver : resolvers) {
            register(dependencyResolver);
        }
    }
}
