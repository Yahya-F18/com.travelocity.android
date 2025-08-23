package com.expedia.bookings.utils;

import android.app.Activity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DependencyResolver.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b'\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00028\u0000H&¢\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002R\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/utils/DependencyResolver;", "T", "Landroid/app/Activity;", "", "<init>", "()V", "activityClass", "Ljava/lang/Class;", "getActivityClass", "()Ljava/lang/Class;", "resolveDependenciesFor", "", "activity", "(Landroid/app/Activity;)V", "resolveDependencies", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class DependencyResolver<T extends Activity> {
    public static final int $stable = 0;

    @NotNull
    public abstract Class<T> getActivityClass();

    public final void resolveDependencies(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        T tCast = getActivityClass().cast(activity);
        Intrinsics.m123812g(tCast);
        resolveDependenciesFor(tCast);
    }

    public abstract void resolveDependenciesFor(@NotNull T activity);
}
