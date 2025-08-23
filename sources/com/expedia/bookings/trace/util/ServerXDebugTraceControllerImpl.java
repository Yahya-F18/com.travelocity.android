package com.expedia.bookings.trace.util;

import com.expedia.bookings.androidcommon.utils.ServerXDebugTraceController;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* compiled from: ServerXDebugTraceControllerImpl.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0004\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u0005j\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006`\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\n\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/trace/util/ServerXDebugTraceControllerImpl;", "Lcom/expedia/bookings/androidcommon/utils/ServerXDebugTraceController;", "<init>", "()V", "getXDebugTraceData", "Ljava/util/ArrayList;", "Lkotlin/Pair;", "", "Lkotlin/collections/ArrayList;", "isXDebugTracingAvailable", "", "getXDebugTokenAndRefreshIfNeeded", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ServerXDebugTraceControllerImpl implements ServerXDebugTraceController {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.androidcommon.utils.ServerXDebugTraceController
    public String getXDebugTokenAndRefreshIfNeeded() {
        return ServerDebugTraceUtil.INSTANCE.getDebugTokenAndRefreshIfNeeded();
    }

    @Override // com.expedia.bookings.androidcommon.utils.ServerXDebugTraceController
    @NotNull
    public ArrayList<Pair<String, String>> getXDebugTraceData() {
        return ServerDebugTraceUtil.debugTraceData;
    }

    @Override // com.expedia.bookings.androidcommon.utils.ServerXDebugTraceController
    public boolean isXDebugTracingAvailable() {
        return ServerDebugTraceUtil.INSTANCE.isDebugTracingAvailable();
    }
}
