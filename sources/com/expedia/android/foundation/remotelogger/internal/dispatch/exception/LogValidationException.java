package com.expedia.android.foundation.remotelogger.internal.dispatch.exception;

import com.expedia.android.foundation.remotelogger.internal.model.LogBatch;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LogValidationException.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/internal/dispatch/exception/LogValidationException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "batch", "Lcom/expedia/android/foundation/remotelogger/internal/model/LogBatch;", "(Lcom/expedia/android/foundation/remotelogger/internal/model/LogBatch;)V", "getBatch", "()Lcom/expedia/android/foundation/remotelogger/internal/model/LogBatch;", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class LogValidationException extends Exception {

    @NotNull
    private final LogBatch batch;

    public LogValidationException(@NotNull LogBatch batch) {
        Intrinsics.checkNotNullParameter(batch, "batch");
        this.batch = batch;
    }

    @NotNull
    public final LogBatch getBatch() {
        return this.batch;
    }
}
