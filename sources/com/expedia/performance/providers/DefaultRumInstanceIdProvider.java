package com.expedia.performance.providers;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RumInstanceIdProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0016J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0016R(\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00058\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0007\u0010\u0003\u001a\u0004\b\b\u0010\t¨\u0006\r"}, m122960d2 = {"Lcom/expedia/performance/providers/DefaultRumInstanceIdProvider;", "Lcom/expedia/performance/providers/RumInstanceIdProvider;", "<init>", "()V", "rumInstanceIdsByView", "Ljava/util/concurrent/ConcurrentHashMap;", "", "getRumInstanceIdsByView$PerformanceTracker_release$annotations", "getRumInstanceIdsByView$PerformanceTracker_release", "()Ljava/util/concurrent/ConcurrentHashMap;", "getRumInstanceId", "viewId", "refreshRumInstanceId", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class DefaultRumInstanceIdProvider implements RumInstanceIdProvider {

    @NotNull
    private final ConcurrentHashMap<String, String> rumInstanceIdsByView = new ConcurrentHashMap<>();

    @Override // com.expedia.performance.providers.RumInstanceIdProvider
    @NotNull
    public String getRumInstanceId(@NotNull String viewId) {
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        String str = this.rumInstanceIdsByView.get(viewId);
        if (str != null) {
            return str;
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.rumInstanceIdsByView.put(viewId, string);
        return string;
    }

    @NotNull
    public final ConcurrentHashMap<String, String> getRumInstanceIdsByView$PerformanceTracker_release() {
        return this.rumInstanceIdsByView;
    }

    @Override // com.expedia.performance.providers.RumInstanceIdProvider
    @NotNull
    public String refreshRumInstanceId(@NotNull String viewId) {
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.rumInstanceIdsByView.put(viewId, string);
        return string;
    }

    public static /* synthetic */ void getRumInstanceIdsByView$PerformanceTracker_release$annotations() {
    }
}
