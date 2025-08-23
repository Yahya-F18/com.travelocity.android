package com.expedia.bookings.dagger;

import com.expedia.analytics.legacy.analyticsDebug.AnalyticsDebugger;
import com.expedia.analytics.legacy.analyticsDebug.AnalyticsDebuggerNoOp;
import com.expedia.bookings.egtnl.ExperimentMetadataRepository;
import com.expedia.bookings.egtnl.ExperimentMetadataRepositoryNoOp;
import com.expedia.bookings.interceptors.customheader.CustomHeaderData;
import com.expedia.bookings.interceptors.customheader.KeyValueDataSource;
import com.expedia.bookings.interceptors.customheader.NoOpKeyValueDataSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DebugModule.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\bJ\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u000bH\u0001¢\u0006\u0002\b\fJ\u001b\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0006\u001a\u00020\u0010H\u0001¢\u0006\u0002\b\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/dagger/DebugModule;", "", "<init>", "()V", "provideAnalyticsDebugger", "Lcom/expedia/analytics/legacy/analyticsDebug/AnalyticsDebugger;", "impl", "Lcom/expedia/analytics/legacy/analyticsDebug/AnalyticsDebuggerNoOp;", "provideAnalyticsDebugger$project_travelocityRelease", "provideExperimentMetadataRepository", "Lcom/expedia/bookings/egtnl/ExperimentMetadataRepository;", "Lcom/expedia/bookings/egtnl/ExperimentMetadataRepositoryNoOp;", "provideExperimentMetadataRepository$project_travelocityRelease", "providesCustomHeaderDataSource", "Lcom/expedia/bookings/interceptors/customheader/KeyValueDataSource;", "Lcom/expedia/bookings/interceptors/customheader/CustomHeaderData;", "Lcom/expedia/bookings/interceptors/customheader/NoOpKeyValueDataSource;", "providesCustomHeaderDataSource$project_travelocityRelease", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class DebugModule {
    public static final int $stable = 0;

    @NotNull
    public final AnalyticsDebugger provideAnalyticsDebugger$project_travelocityRelease(@NotNull AnalyticsDebuggerNoOp impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final ExperimentMetadataRepository provideExperimentMetadataRepository$project_travelocityRelease(@NotNull ExperimentMetadataRepositoryNoOp impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final KeyValueDataSource<CustomHeaderData> providesCustomHeaderDataSource$project_travelocityRelease(@NotNull NoOpKeyValueDataSource impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
