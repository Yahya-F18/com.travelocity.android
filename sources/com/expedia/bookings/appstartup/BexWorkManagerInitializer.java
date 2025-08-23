package com.expedia.bookings.appstartup;

import androidx.work.AbstractC4905h0;
import com.expedia.bookings.androidcommon.util.Initializer;
import com.expedia.bookings.utils.PlayServicesPatchWorker;
import com.expedia.bookings.work.OneTimeWorkRequestBuilderSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BexWorkManagerInitializer.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/appstartup/BexWorkManagerInitializer;", "Lcom/expedia/bookings/androidcommon/util/Initializer;", "Landroidx/work/h0;", "workManager", "Lcom/expedia/bookings/work/OneTimeWorkRequestBuilderSource;", "oneTimeWorkRequestBuilder", "<init>", "(Landroidx/work/h0;Lcom/expedia/bookings/work/OneTimeWorkRequestBuilderSource;)V", "", "initialize", "()V", "Landroidx/work/h0;", "Lcom/expedia/bookings/work/OneTimeWorkRequestBuilderSource;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class BexWorkManagerInitializer implements Initializer {
    public static final int $stable = 8;

    @NotNull
    private final OneTimeWorkRequestBuilderSource oneTimeWorkRequestBuilder;

    @NotNull
    private final AbstractC4905h0 workManager;

    public BexWorkManagerInitializer(@NotNull AbstractC4905h0 workManager, @NotNull OneTimeWorkRequestBuilderSource oneTimeWorkRequestBuilder) {
        Intrinsics.checkNotNullParameter(workManager, "workManager");
        Intrinsics.checkNotNullParameter(oneTimeWorkRequestBuilder, "oneTimeWorkRequestBuilder");
        this.workManager = workManager;
        this.oneTimeWorkRequestBuilder = oneTimeWorkRequestBuilder;
    }

    @Override // com.expedia.bookings.androidcommon.util.Initializer
    public void initialize() {
        this.workManager.m23412e(this.oneTimeWorkRequestBuilder.builder(PlayServicesPatchWorker.class).m23426b());
    }
}
