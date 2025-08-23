package com.expedia.android.foundation.remotelogger.internal.storage.sqlite;

import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84091l0;

/* compiled from: CoroutineExceptionHandler.kt */
@Metadata(m122959d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"com/expedia/android/foundation/remotelogger/internal/storage/sqlite/SqliteLogStore$purgeLogs$$inlined$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lxv3/l0;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SqliteLogStore$purgeLogs$$inlined$CoroutineExceptionHandler$1 extends AbstractCoroutineContextElement implements InterfaceC84091l0 {
    final /* synthetic */ SqliteLogStore this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SqliteLogStore$purgeLogs$$inlined$CoroutineExceptionHandler$1(InterfaceC84091l0.Companion companion, SqliteLogStore sqliteLogStore) {
        super(companion);
        this.this$0 = sqliteLogStore;
    }

    @Override // xv3.InterfaceC84091l0
    public void handleException(@NotNull CoroutineContext context, @NotNull Throwable exception) {
        if (this.this$0.internalLogger.getLogToConsole()) {
            System.out.println((Object) Intrinsics.m123821p("RemoteLogger: ", Intrinsics.m123821p("Log could not be purged due to exception: ", exception.getMessage())));
        }
    }
}
