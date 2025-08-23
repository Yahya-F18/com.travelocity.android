package com.expedia.mobile.egtnl.bucket.android;

import com.expedia.mobile.egtnl.bucket.EvaluationData;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ExposuresCache.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/mobile/egtnl/bucket/android/ExposuresCache;", "", "()V", "loggedInstances", "", "", "exposureLogged", "", "evaluationData", "Lcom/expedia/mobile/egtnl/bucket/EvaluationData;", "isLoggedAlready", "", "egtnl-bucket-android_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ExposuresCache {

    @NotNull
    private final Set<Long> loggedInstances;

    public ExposuresCache() {
        ConcurrentHashMap.KeySetView keySetViewNewKeySet = ConcurrentHashMap.newKeySet();
        Intrinsics.checkNotNullExpressionValue(keySetViewNewKeySet, "newKeySet()");
        this.loggedInstances = keySetViewNewKeySet;
    }

    public final void exposureLogged(@NotNull EvaluationData evaluationData) {
        Intrinsics.checkNotNullParameter(evaluationData, "evaluationData");
        this.loggedInstances.add(Long.valueOf(evaluationData.getInstanceId()));
    }

    public final boolean isLoggedAlready(@NotNull EvaluationData evaluationData) {
        Intrinsics.checkNotNullParameter(evaluationData, "evaluationData");
        return this.loggedInstances.contains(Long.valueOf(evaluationData.getInstanceId()));
    }
}
