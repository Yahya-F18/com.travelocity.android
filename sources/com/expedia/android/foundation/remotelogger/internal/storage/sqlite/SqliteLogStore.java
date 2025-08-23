package com.expedia.android.foundation.remotelogger.internal.storage.sqlite;

import android.content.Context;
import androidx.room.AbstractC4758x;
import androidx.room.C4757w;
import com.expedia.android.foundation.remotelogger.internal.p069di.CoroutineDispatchers;
import com.expedia.android.foundation.remotelogger.internal.p069di.CoroutineDispatchersProvider;
import com.expedia.android.foundation.remotelogger.internal.p069di.InternalLogger;
import com.expedia.android.foundation.remotelogger.internal.storage.LogStore;
import com.expedia.android.foundation.remotelogger.model.Configuration;
import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.android.foundation.remotelogger.serialization.LogSerializer;
import du3.C23268a;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84061e2;
import xv3.C84086k;
import xv3.InterfaceC84091l0;
import xv3.InterfaceC84103o0;

/* compiled from: SqliteLogStore.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 .2\u00020\u00012\u00020\u0002:\u0001.B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0017\u001a\u00020\u00112\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0014H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001d\u001a\u00020\u001cH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010!R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\"R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006/"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/internal/storage/sqlite/SqliteLogStore;", "Lcom/expedia/android/foundation/remotelogger/internal/storage/LogStore;", "Lxv3/o0;", "Landroid/content/Context;", "context", "Lcom/expedia/android/foundation/remotelogger/model/Configuration;", "configuration", "Lcom/expedia/android/foundation/remotelogger/internal/storage/sqlite/LogDatabase;", "db", "Lcom/expedia/android/foundation/remotelogger/internal/di/InternalLogger;", "internalLogger", "Lcom/expedia/android/foundation/remotelogger/internal/di/CoroutineDispatchers;", "coroutineDispatchers", "<init>", "(Landroid/content/Context;Lcom/expedia/android/foundation/remotelogger/model/Configuration;Lcom/expedia/android/foundation/remotelogger/internal/storage/sqlite/LogDatabase;Lcom/expedia/android/foundation/remotelogger/internal/di/InternalLogger;Lcom/expedia/android/foundation/remotelogger/internal/di/CoroutineDispatchers;)V", "Lcom/expedia/android/foundation/remotelogger/model/Log;", "log", "", "storeLog", "(Lcom/expedia/android/foundation/remotelogger/model/Log;)V", "", "", "logIds", "purgeLogs", "(Ljava/util/List;)V", "Lcom/expedia/android/foundation/remotelogger/internal/model/LogBatch;", "getLogBatches", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getLogCount", "Lcom/expedia/android/foundation/remotelogger/model/Configuration;", "getConfiguration", "()Lcom/expedia/android/foundation/remotelogger/model/Configuration;", "Lcom/expedia/android/foundation/remotelogger/internal/storage/sqlite/LogDatabase;", "Lcom/expedia/android/foundation/remotelogger/internal/di/InternalLogger;", "Lcom/expedia/android/foundation/remotelogger/internal/di/CoroutineDispatchers;", "Lcom/expedia/android/foundation/remotelogger/internal/storage/sqlite/LogDao;", "logDao", "Lcom/expedia/android/foundation/remotelogger/internal/storage/sqlite/LogDao;", "Lcom/expedia/android/foundation/remotelogger/serialization/LogSerializer;", "logSerializer", "Lcom/expedia/android/foundation/remotelogger/serialization/LogSerializer;", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Companion", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SqliteLogStore implements LogStore, InterfaceC84103o0 {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int LOG_SCHEMA_VERSION = 1;

    @NotNull
    private final Configuration configuration;

    @NotNull
    private final CoroutineDispatchers coroutineDispatchers;

    @NotNull
    private final LogDatabase db;

    @NotNull
    private final InternalLogger internalLogger;

    @NotNull
    private final LogDao logDao;

    @NotNull
    private final LogSerializer logSerializer;

    /* compiled from: SqliteLogStore.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/internal/storage/sqlite/SqliteLogStore$Companion;", "", "()V", "LOG_SCHEMA_VERSION", "", "buildDb", "Lcom/expedia/android/foundation/remotelogger/internal/storage/sqlite/LogDatabase;", "context", "Landroid/content/Context;", "configuration", "Lcom/expedia/android/foundation/remotelogger/model/Configuration;", "buildDbName", "", "prefix", "environment", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final LogDatabase buildDb(Context context, Configuration configuration) {
            String loggerName = configuration.getLoggerName();
            String lowerCase = configuration.getEnvironment().name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            AbstractC4758x abstractC4758xM22803d = C4757w.m22797a(context, LogDatabase.class, buildDbName(loggerName, lowerCase)).m22803d();
            Intrinsics.checkNotNullExpressionValue(abstractC4758xM22803d, "databaseBuilder(\n       …())\n            ).build()");
            return (LogDatabase) abstractC4758xM22803d;
        }

        private final String buildDbName(String prefix, String environment) {
            return prefix + '-' + environment + "-db";
        }

        private Companion() {
        }
    }

    /* compiled from: SqliteLogStore.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.android.foundation.remotelogger.internal.storage.sqlite.SqliteLogStore", m123675f = "SqliteLogStore.kt", m123676l = {92}, m123677m = "getLogBatches")
    /* renamed from: com.expedia.android.foundation.remotelogger.internal.storage.sqlite.SqliteLogStore$getLogBatches$1 */
    public static final class C97581 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C97581(Continuation<? super C97581> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SqliteLogStore.this.getLogBatches(this);
        }
    }

    /* compiled from: SqliteLogStore.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.android.foundation.remotelogger.internal.storage.sqlite.SqliteLogStore", m123675f = "SqliteLogStore.kt", m123676l = {109}, m123677m = "getLogCount")
    /* renamed from: com.expedia.android.foundation.remotelogger.internal.storage.sqlite.SqliteLogStore$getLogCount$1 */
    public static final class C97591 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C97591(Continuation<? super C97591> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SqliteLogStore.this.getLogCount(this);
        }
    }

    /* compiled from: SqliteLogStore.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 6, 0})
    @DebugMetadata(m123674c = "com.expedia.android.foundation.remotelogger.internal.storage.sqlite.SqliteLogStore$purgeLogs$1", m123675f = "SqliteLogStore.kt", m123676l = {86}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.android.foundation.remotelogger.internal.storage.sqlite.SqliteLogStore$purgeLogs$1 */
    public static final class C97601 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<Long> $logIds;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ SqliteLogStore this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C97601(List<Long> list, SqliteLogStore sqliteLogStore, Continuation<? super C97601> continuation) {
            super(2, continuation);
            this.$logIds = list;
            this.this$0 = sqliteLogStore;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new C97601(this.$logIds, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            SqliteLogStore sqliteLogStore;
            Iterator it;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                List<Long> list = this.$logIds;
                sqliteLogStore = this.this$0;
                it = list.iterator();
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) this.L$1;
                sqliteLogStore = (SqliteLogStore) this.L$0;
                ResultKt.m122984b(obj);
            }
            while (it.hasNext()) {
                long jLongValue = ((Number) it.next()).longValue();
                LogDao logDao = sqliteLogStore.logDao;
                this.L$0 = sqliteLogStore;
                this.L$1 = it;
                this.label = 1;
                if (logDao.deleteById(jLongValue, this) == objM68194g) {
                    return objM68194g;
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C97601) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SqliteLogStore.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 6, 0})
    @DebugMetadata(m123674c = "com.expedia.android.foundation.remotelogger.internal.storage.sqlite.SqliteLogStore$storeLog$1", m123675f = "SqliteLogStore.kt", m123676l = {68}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.android.foundation.remotelogger.internal.storage.sqlite.SqliteLogStore$storeLog$1 */
    public static final class C97611 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Log $log;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C97611(Log log, Continuation<? super C97611> continuation) {
            super(2, continuation);
            this.$log = log;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return SqliteLogStore.this.new C97611(this.$log, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                LogDao logDao = SqliteLogStore.this.logDao;
                com.expedia.android.foundation.remotelogger.internal.storage.sqlite.entity.Log log = new com.expedia.android.foundation.remotelogger.internal.storage.sqlite.entity.Log(1, this.$log.getTimestamp().m133393b(), SqliteLogStore.storeLog$serializeLog(SqliteLogStore.this, this.$log));
                this.label = 1;
                if (logDao.insert(log, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C97611) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public SqliteLogStore(@NotNull Context context, @NotNull Configuration configuration, @NotNull LogDatabase db4, @NotNull InternalLogger internalLogger, @NotNull CoroutineDispatchers coroutineDispatchers) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(db4, "db");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        Intrinsics.checkNotNullParameter(coroutineDispatchers, "coroutineDispatchers");
        this.configuration = configuration;
        this.db = db4;
        this.internalLogger = internalLogger;
        this.coroutineDispatchers = coroutineDispatchers;
        this.logDao = db4.logDao();
        this.logSerializer = new LogSerializer(configuration.getLogPropertiesSerializer(), configuration.getThrowableSerializer());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String storeLog$serializeLog(SqliteLogStore sqliteLogStore, Log log) {
        String string = sqliteLogStore.logSerializer.serialize(log).toString();
        Intrinsics.checkNotNullExpressionValue(string, "logSerializer.serialize(log).toString()");
        return string;
    }

    @NotNull
    public final Configuration getConfiguration() {
        return this.configuration;
    }

    @Override // xv3.InterfaceC84103o0
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return C84061e2.m264499b(null, 1, null).plus(this.coroutineDispatchers.ioDispatcher());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.android.foundation.remotelogger.internal.storage.LogStore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getLogBatches(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.List<com.expedia.android.foundation.remotelogger.internal.model.LogBatch>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.expedia.android.foundation.remotelogger.internal.storage.sqlite.SqliteLogStore.C97581
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.android.foundation.remotelogger.internal.storage.sqlite.SqliteLogStore$getLogBatches$1 r0 = (com.expedia.android.foundation.remotelogger.internal.storage.sqlite.SqliteLogStore.C97581) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.android.foundation.remotelogger.internal.storage.sqlite.SqliteLogStore$getLogBatches$1 r0 = new com.expedia.android.foundation.remotelogger.internal.storage.sqlite.SqliteLogStore$getLogBatches$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.L$0
            com.expedia.android.foundation.remotelogger.internal.storage.sqlite.SqliteLogStore r5 = (com.expedia.android.foundation.remotelogger.internal.storage.sqlite.SqliteLogStore) r5
            kotlin.ResultKt.m122984b(r6)
            goto L47
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.m122984b(r6)
            com.expedia.android.foundation.remotelogger.internal.storage.sqlite.LogDao r6 = r5.logDao
            r0.L$0 = r5
            r0.label = r3
            r2 = 0
            r4 = 0
            java.lang.Object r6 = com.expedia.android.foundation.remotelogger.internal.storage.sqlite.LogDao.DefaultImpls.getAll$default(r6, r2, r0, r3, r4)
            if (r6 != r1) goto L47
            return r1
        L47:
            java.util.List r6 = (java.util.List) r6
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            com.expedia.android.foundation.remotelogger.model.Configuration r5 = r5.getConfiguration()
            int r5 = r5.getMaxLogBatchSize()
            java.util.List r5 = kotlin.collections.CollectionsKt.m123335i0(r6, r5)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L62:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto La3
            java.lang.Object r6 = r5.next()
            java.util.List r6 = (java.util.List) r6
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L79:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L9a
            java.lang.Object r2 = r6.next()
            com.expedia.android.foundation.remotelogger.internal.storage.sqlite.entity.Log r2 = (com.expedia.android.foundation.remotelogger.internal.storage.sqlite.entity.Log) r2
            long r3 = r2.getId()
            java.lang.Long r3 = kotlin.coroutines.jvm.internal.Boxing.m123673e(r3)
            org.json.JSONObject r4 = new org.json.JSONObject
            java.lang.String r2 = r2.getData()
            r4.<init>(r2)
            r1.put(r3, r4)
            goto L79
        L9a:
            com.expedia.android.foundation.remotelogger.internal.model.LogBatch r6 = new com.expedia.android.foundation.remotelogger.internal.model.LogBatch
            r6.<init>(r1)
            r0.add(r6)
            goto L62
        La3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.android.foundation.remotelogger.internal.storage.sqlite.SqliteLogStore.getLogBatches(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.android.foundation.remotelogger.internal.storage.LogStore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getLogCount(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Integer> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.expedia.android.foundation.remotelogger.internal.storage.sqlite.SqliteLogStore.C97591
            if (r0 == 0) goto L13
            r0 = r5
            com.expedia.android.foundation.remotelogger.internal.storage.sqlite.SqliteLogStore$getLogCount$1 r0 = (com.expedia.android.foundation.remotelogger.internal.storage.sqlite.SqliteLogStore.C97591) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.android.foundation.remotelogger.internal.storage.sqlite.SqliteLogStore$getLogCount$1 r0 = new com.expedia.android.foundation.remotelogger.internal.storage.sqlite.SqliteLogStore$getLogCount$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r4 = r0.L$0
            com.expedia.android.foundation.remotelogger.internal.storage.sqlite.SqliteLogStore r4 = (com.expedia.android.foundation.remotelogger.internal.storage.sqlite.SqliteLogStore) r4
            kotlin.ResultKt.m122984b(r5)     // Catch: java.lang.Exception -> L2d
            goto L47
        L2d:
            r5 = move-exception
            goto L4e
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.m122984b(r5)
            com.expedia.android.foundation.remotelogger.internal.storage.sqlite.LogDao r5 = r4.logDao     // Catch: java.lang.Exception -> L2d
            r0.L$0 = r4     // Catch: java.lang.Exception -> L2d
            r0.label = r3     // Catch: java.lang.Exception -> L2d
            java.lang.Object r5 = r5.getCount(r0)     // Catch: java.lang.Exception -> L2d
            if (r5 != r1) goto L47
            return r1
        L47:
            java.lang.Number r5 = (java.lang.Number) r5     // Catch: java.lang.Exception -> L2d
            int r4 = r5.intValue()     // Catch: java.lang.Exception -> L2d
            goto L6d
        L4e:
            com.expedia.android.foundation.remotelogger.internal.di.InternalLogger r4 = r4.internalLogger
            boolean r4 = r4.getLogToConsole()
            if (r4 != 0) goto L57
            goto L6c
        L57:
            java.lang.String r4 = "Log count could be fetched due to exception: "
            java.lang.String r5 = r5.getMessage()
            java.lang.String r4 = kotlin.jvm.internal.Intrinsics.m123821p(r4, r5)
            java.lang.String r5 = "RemoteLogger: "
            java.lang.String r4 = kotlin.jvm.internal.Intrinsics.m123821p(r5, r4)
            java.io.PrintStream r5 = java.lang.System.out
            r5.println(r4)
        L6c:
            r4 = 0
        L6d:
            java.lang.Integer r4 = kotlin.coroutines.jvm.internal.Boxing.m123672d(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.android.foundation.remotelogger.internal.storage.sqlite.SqliteLogStore.getLogCount(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.expedia.android.foundation.remotelogger.internal.storage.LogStore
    public void purgeLogs(@NotNull List<Long> logIds) {
        Intrinsics.checkNotNullParameter(logIds, "logIds");
        C84086k.m264625d(this, new SqliteLogStore$purgeLogs$$inlined$CoroutineExceptionHandler$1(InterfaceC84091l0.INSTANCE, this), null, new C97601(logIds, this, null), 2, null);
    }

    @Override // com.expedia.android.foundation.remotelogger.internal.storage.LogStore
    public void storeLog(@NotNull Log log) {
        Intrinsics.checkNotNullParameter(log, "log");
        C84086k.m264625d(this, new SqliteLogStore$storeLog$$inlined$CoroutineExceptionHandler$1(InterfaceC84091l0.INSTANCE, this), null, new C97611(log, null), 2, null);
    }

    public /* synthetic */ SqliteLogStore(Context context, Configuration configuration, LogDatabase logDatabase, InternalLogger internalLogger, CoroutineDispatchers coroutineDispatchers, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, configuration, (i14 & 4) != 0 ? INSTANCE.buildDb(context, configuration) : logDatabase, (i14 & 8) != 0 ? new InternalLogger(configuration.getWriteDebugInfoToConsole()) : internalLogger, (i14 & 16) != 0 ? CoroutineDispatchersProvider.INSTANCE.getCoroutineDispatchers() : coroutineDispatchers);
    }
}
