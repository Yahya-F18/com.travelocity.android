package com.expedia.bookings.itin.tripstore.utils;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ut3.C76443a;
import ws3.AbstractC80857y;

/* compiled from: TripFixedThreadPoolSchedulerFactoryImpl.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\fR\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\nR\u001a\u0010\u0011\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/utils/TripFixedThreadPoolSchedulerFactoryImpl;", "Lcom/expedia/bookings/itin/tripstore/utils/TripFixedThreadPoolSchedulerFactory;", "", "numberOfThreads", "", "keepAliveTime", "<init>", "(IJ)V", "Ljava/util/concurrent/ThreadPoolExecutor;", "getThreadPoolExecutorInstance", "()Ljava/util/concurrent/ThreadPoolExecutor;", "I", "J", "executor", "Ljava/util/concurrent/ThreadPoolExecutor;", "getExecutor", "Lws3/y;", "scheduler", "Lws3/y;", "getScheduler", "()Lws3/y;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripFixedThreadPoolSchedulerFactoryImpl implements TripFixedThreadPoolSchedulerFactory {
    public static final int $stable = 8;

    @NotNull
    private final ThreadPoolExecutor executor;
    private final long keepAliveTime;
    private final int numberOfThreads;

    @NotNull
    private final AbstractC80857y scheduler;

    public TripFixedThreadPoolSchedulerFactoryImpl(int i14, long j14) {
        this.numberOfThreads = i14;
        this.keepAliveTime = j14;
        ThreadPoolExecutor threadPoolExecutorInstance = getThreadPoolExecutorInstance();
        this.executor = threadPoolExecutorInstance;
        AbstractC80857y abstractC80857yM239498b = C76443a.m239498b(threadPoolExecutorInstance);
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239498b, "from(...)");
        this.scheduler = abstractC80857yM239498b;
    }

    private final ThreadPoolExecutor getThreadPoolExecutorInstance() {
        int i14 = this.numberOfThreads;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i14, i14, this.keepAliveTime, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    @NotNull
    public final ThreadPoolExecutor getExecutor() {
        return this.executor;
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.TripFixedThreadPoolSchedulerFactory
    @NotNull
    public AbstractC80857y getScheduler() {
        return this.scheduler;
    }
}
