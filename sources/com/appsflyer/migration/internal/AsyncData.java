package com.appsflyer.migration.internal;

import com.appsflyer.AFLogger;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;

/* compiled from: MigrationDataProvider.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000f\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\nH\u0000¢\u0006\u0002\b\u0014R\u0012\u0010\u0005\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m122960d2 = {"Lcom/appsflyer/migration/internal/AsyncData;", "T", "", "<init>", "()V", "value", "Ljava/lang/Object;", "latch", "Ljava/util/concurrent/CountDownLatch;", "setData", "", "data", "setData$migration_helper_release", "(Ljava/lang/Object;)V", "waitForData", "timeoutMillis", "", "waitForData$migration_helper_release", "(J)Ljava/lang/Object;", "clear", "clear$migration_helper_release", "migration_helper_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class AsyncData<T> {
    private CountDownLatch latch;
    private T value;

    public final void clear$migration_helper_release() {
        this.value = null;
        this.latch = null;
    }

    public final void setData$migration_helper_release(T data) {
        synchronized (this) {
            this.value = data;
            CountDownLatch countDownLatch = this.latch;
            if (countDownLatch != null) {
                countDownLatch.countDown();
                Unit unit = Unit.f159932a;
            }
        }
    }

    public final T waitForData$migration_helper_release(long timeoutMillis) throws InterruptedException {
        if (timeoutMillis > 0) {
            synchronized (this) {
                T t14 = this.value;
                if (t14 != null) {
                    return t14;
                }
                CountDownLatch countDownLatch = new CountDownLatch(1);
                this.latch = countDownLatch;
                Unit unit = Unit.f159932a;
                boolean zAwait = countDownLatch.await(timeoutMillis, TimeUnit.MILLISECONDS);
                this.latch = null;
                if (!zAwait) {
                    AFLogger.afInfoLog("Timeout occurred while waiting for migration data");
                }
            }
        }
        return this.value;
    }
}
