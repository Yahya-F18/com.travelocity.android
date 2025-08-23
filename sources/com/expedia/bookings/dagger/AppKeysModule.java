package com.expedia.bookings.dagger;

import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.p085di.AppKey;
import com.expedia.bookings.platformfeatures.p085di.AppKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppKeysModule.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/dagger/AppKeysModule;", "", "<init>", "()V", "providesBranchKey", "", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "providesAppsFlyerKey", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AppKeysModule {
    public static final int $stable = 0;

    @NotNull
    public static final AppKeysModule INSTANCE = new AppKeysModule();

    private AppKeysModule() {
    }

    @AppKey(AppKeys.APPSFLYER)
    @NotNull
    public final String providesAppsFlyerKey(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        return stringSource.fetch(C9869R.string.appsflyer_key);
    }

    @AppKey(AppKeys.BRANCH)
    @NotNull
    public final String providesBranchKey(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        return stringSource.fetch(C9869R.string.branch_sdk_key);
    }
}
