package com.expedia.bookings.androidcommon.service;

import android.app.Service;
import com.expedia.bookings.androidcommon.startup.DefaultEntryPointTracker;
import com.expedia.bookings.androidcommon.startup.EntryPoint;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseService.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0017¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/service/BaseService;", "Landroid/app/Service;", "<init>", "()V", "onCreate", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class BaseService extends Service {
    public static final int $stable = 0;

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        DefaultEntryPointTracker defaultEntryPointTracker = DefaultEntryPointTracker.INSTANCE;
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        defaultEntryPointTracker.record(new EntryPoint.Service(simpleName));
    }
}
