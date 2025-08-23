package com.expedia.profile.dagger;

import android.content.Context;
import com.expedia.bookings.androidcommon.utils.NotificationManagerCompatProvider;
import com.expedia.profile.dashboard.UniversalProfileContextProvider;
import com.expedia.profile.dashboard.UniversalProfileContextProviderImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UPContextModule.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0012\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0007¨\u0006\f"}, m122960d2 = {"Lcom/expedia/profile/dagger/UPContextModule;", "", "<init>", "()V", "provideUniversalProfileContextProvider", "Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "universalProfileContextProvider", "Lcom/expedia/profile/dashboard/UniversalProfileContextProviderImpl;", "provideUniversalProfileNotification", "Lcom/expedia/bookings/androidcommon/utils/NotificationManagerCompatProvider;", "context", "Landroid/content/Context;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class UPContextModule {
    public static final int $stable = 0;

    @NotNull
    public final UniversalProfileContextProvider provideUniversalProfileContextProvider(@NotNull UniversalProfileContextProviderImpl universalProfileContextProvider) {
        Intrinsics.checkNotNullParameter(universalProfileContextProvider, "universalProfileContextProvider");
        return universalProfileContextProvider;
    }

    @NotNull
    public final NotificationManagerCompatProvider provideUniversalProfileNotification(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new NotificationManagerCompatProvider(context);
    }
}
