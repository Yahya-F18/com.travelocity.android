package com.expedia.android.foundation.remotelogger.internal.storage.sqlite;

import com.expedia.android.foundation.remotelogger.internal.storage.sqlite.entity.Log;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: LogDao.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH§@ø\u0001\u0000¢\u0006\u0002\u0010\nJ!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\b\b\u0002\u0010\r\u001a\u00020\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u0011\u0010\u000f\u001a\u00020\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/internal/storage/sqlite/LogDao;", "", "delete", "", "log", "Lcom/expedia/android/foundation/remotelogger/internal/storage/sqlite/entity/Log;", "(Lcom/expedia/android/foundation/remotelogger/internal/storage/sqlite/entity/Log;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteById", "id", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAll", "", "limit", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCount", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insert", "", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface LogDao {

    /* compiled from: LogDao.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object getAll$default(LogDao logDao, int i14, Continuation continuation, int i15, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAll");
            }
            if ((i15 & 1) != 0) {
                i14 = Integer.MAX_VALUE;
            }
            return logDao.getAll(i14, continuation);
        }
    }

    Object delete(@NotNull Log log, @NotNull Continuation<? super Integer> continuation);

    Object deleteById(long j14, @NotNull Continuation<? super Integer> continuation);

    Object getAll(int i14, @NotNull Continuation<? super List<Log>> continuation);

    Object getCount(@NotNull Continuation<? super Integer> continuation);

    Object insert(@NotNull Log log, @NotNull Continuation<? super Unit> continuation);
}
