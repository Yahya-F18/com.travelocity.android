package com.expedia.android.foundation.remotelogger.internal.storage.inmemory;

import com.expedia.android.foundation.remotelogger.internal.model.LogBatch;
import com.expedia.android.foundation.remotelogger.internal.p069di.InternalLogger;
import com.expedia.android.foundation.remotelogger.internal.storage.LogStore;
import com.expedia.android.foundation.remotelogger.model.Configuration;
import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.android.foundation.remotelogger.serialization.LogSerializer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InMemoryLogStore.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0011J\u0011\u0010\u0012\u001a\u00020\u0013H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u000fH\u0016J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/internal/storage/inmemory/InMemoryLogStore;", "Lcom/expedia/android/foundation/remotelogger/internal/storage/LogStore;", "config", "Lcom/expedia/android/foundation/remotelogger/model/Configuration;", "internalLogger", "Lcom/expedia/android/foundation/remotelogger/internal/di/InternalLogger;", "(Lcom/expedia/android/foundation/remotelogger/model/Configuration;Lcom/expedia/android/foundation/remotelogger/internal/di/InternalLogger;)V", "logSerializer", "Lcom/expedia/android/foundation/remotelogger/serialization/LogSerializer;", "storedLogs", "", "Lcom/expedia/android/foundation/remotelogger/model/Log;", "getStoredLogs", "()Ljava/util/List;", "getLogBatches", "", "Lcom/expedia/android/foundation/remotelogger/internal/model/LogBatch;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLogCount", "", "purgeLogs", "", "logIds", "", "storeLog", "log", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class InMemoryLogStore implements LogStore {

    @NotNull
    private final Configuration config;

    @NotNull
    private final InternalLogger internalLogger;

    @NotNull
    private final LogSerializer logSerializer;

    @NotNull
    private final List<Log> storedLogs;

    public InMemoryLogStore(@NotNull Configuration config, @NotNull InternalLogger internalLogger) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        this.config = config;
        this.internalLogger = internalLogger;
        this.storedLogs = new ArrayList();
        this.logSerializer = new LogSerializer(config.getLogPropertiesSerializer(), config.getThrowableSerializer());
    }

    @Override // com.expedia.android.foundation.remotelogger.internal.storage.LogStore
    public Object getLogBatches(@NotNull Continuation<? super List<LogBatch>> continuation) {
        ArrayList arrayList = new ArrayList();
        for (List<Log> list : CollectionsKt.m123335i0(getStoredLogs(), this.config.getMaxLogBatchSize())) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Log log : list) {
                linkedHashMap.put(Boxing.m123673e(log.getId()), this.logSerializer.serialize(log));
            }
            arrayList.add(new LogBatch(linkedHashMap));
        }
        return arrayList;
    }

    @Override // com.expedia.android.foundation.remotelogger.internal.storage.LogStore
    public Object getLogCount(@NotNull Continuation<? super Integer> continuation) {
        return Boxing.m123672d(getStoredLogs().size());
    }

    @NotNull
    public final List<Log> getStoredLogs() {
        return this.storedLogs;
    }

    @Override // com.expedia.android.foundation.remotelogger.internal.storage.LogStore
    public void purgeLogs(@NotNull List<Long> logIds) {
        Intrinsics.checkNotNullParameter(logIds, "logIds");
        Iterator<T> it = logIds.iterator();
        while (it.hasNext()) {
            final long jLongValue = ((Number) it.next()).longValue();
            C41068k.m123551L(getStoredLogs(), new Function1<Log, Boolean>() { // from class: com.expedia.android.foundation.remotelogger.internal.storage.inmemory.InMemoryLogStore$purgeLogs$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Boolean invoke(@NotNull Log it4) {
                    Intrinsics.checkNotNullParameter(it4, "it");
                    return Boolean.valueOf(it4.getId() == jLongValue);
                }
            });
        }
        if (this.internalLogger.getLogToConsole()) {
            System.out.println((Object) Intrinsics.m123821p("RemoteLogger: ", logIds.size() + " logs purged. Unsent logs: " + getStoredLogs().size()));
        }
    }

    @Override // com.expedia.android.foundation.remotelogger.internal.storage.LogStore
    public void storeLog(@NotNull Log log) {
        Intrinsics.checkNotNullParameter(log, "log");
        this.storedLogs.add(log);
        if (this.internalLogger.getLogToConsole()) {
            System.out.println((Object) Intrinsics.m123821p("RemoteLogger: ", Intrinsics.m123821p("Log stored. Unsent logs: ", Integer.valueOf(getStoredLogs().size()))));
        }
    }

    public /* synthetic */ InMemoryLogStore(Configuration configuration, InternalLogger internalLogger, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(configuration, (i14 & 2) != 0 ? new InternalLogger(configuration.getWriteDebugInfoToConsole()) : internalLogger);
    }
}
