package com.expedia.android.foundation.remotelogger.internal.storage;

import com.expedia.android.foundation.remotelogger.internal.model.LogBatch;
import com.expedia.android.foundation.remotelogger.model.Log;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: LogStore.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0005J\u0011\u0010\u0006\u001a\u00020\u0007H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0005J\u0016\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0003H&J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH&\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/internal/storage/LogStore;", "", "getLogBatches", "", "Lcom/expedia/android/foundation/remotelogger/internal/model/LogBatch;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLogCount", "", "purgeLogs", "", "logIds", "", "storeLog", "log", "Lcom/expedia/android/foundation/remotelogger/model/Log;", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface LogStore {
    Object getLogBatches(@NotNull Continuation<? super List<LogBatch>> continuation);

    Object getLogCount(@NotNull Continuation<? super Integer> continuation);

    void purgeLogs(@NotNull List<Long> logIds);

    void storeLog(@NotNull Log log);
}
