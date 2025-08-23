package com.expedia.bookings.utils;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.androidcommon.utils.AppLifecycleMutator;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppLifecycleMutatorImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\n\u001a\u00020\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/utils/AppLifecycleMutatorImpl;", "Lcom/expedia/bookings/androidcommon/utils/AppLifecycleMutator;", "context", "Landroid/content/Context;", "uniquePersistenceProvider", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "<init>", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;)V", "getContext", "()Landroid/content/Context;", "restartApp", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class AppLifecycleMutatorImpl implements AppLifecycleMutator {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final PersistenceProvider uniquePersistenceProvider;

    public AppLifecycleMutatorImpl(@NotNull Context context, @NotNull PersistenceProvider uniquePersistenceProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uniquePersistenceProvider, "uniquePersistenceProvider");
        this.context = context;
        this.uniquePersistenceProvider = uniquePersistenceProvider;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Override // com.expedia.bookings.androidcommon.utils.AppLifecycleMutator
    public void restartApp() {
        this.uniquePersistenceProvider.close();
        Intent launchIntentForPackage = this.context.getPackageManager().getLaunchIntentForPackage(this.context.getPackageName());
        this.context.startActivity(Intent.makeRestartActivityTask(launchIntentForPackage != null ? launchIntentForPackage.getComponent() : null));
        Runtime.getRuntime().exit(0);
    }
}
