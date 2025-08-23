package com.expedia.android.foundation.remotelogger.internal;

import android.content.Context;
import com.expedia.android.foundation.remotelogger.internal.dispatch.DispatchDelayProvider;
import com.expedia.android.foundation.remotelogger.internal.dispatch.HttpLogDispatcher;
import com.expedia.android.foundation.remotelogger.internal.dispatch.LogDispatcher;
import com.expedia.android.foundation.remotelogger.internal.model.CompositeProperties;
import com.expedia.android.foundation.remotelogger.internal.model.LogBatch;
import com.expedia.android.foundation.remotelogger.internal.p069di.CoroutineDispatchers;
import com.expedia.android.foundation.remotelogger.internal.p069di.InternalLogger;
import com.expedia.android.foundation.remotelogger.internal.storage.LogStore;
import com.expedia.android.foundation.remotelogger.internal.storage.inmemory.InMemoryLogStore;
import com.expedia.android.foundation.remotelogger.internal.storage.sqlite.SqliteLogStore;
import com.expedia.android.foundation.remotelogger.model.Configuration;
import com.expedia.android.foundation.remotelogger.model.GlobalProperties;
import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.android.foundation.remotelogger.validation.framework.ValidationResult;
import com.expedia.android.foundation.remotelogger.validation.framework.ValidatorChain;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import xv3.C84061e2;
import xv3.C84078i;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: RemoteLoggerManager.kt */
@Metadata(m122959d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 O2\u00020\u0001:\u0001OBG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0019H\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001c0\"H\u0082@ø\u0001\u0000¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b(\u0010\u001bJ\u0019\u0010-\u001a\u00020\u00192\b\b\u0002\u0010*\u001a\u00020)H\u0000¢\u0006\u0004\b+\u0010,J\u0015\u0010.\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\u0006¢\u0006\u0004\b0\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00102R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00103R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u00104R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00105R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00106R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00107R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00108R\u0018\u00109\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\"\u0010<\u001a\u00020;8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0014\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010F\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010I\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010N\u001a\u00020K8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010M\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006P"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/internal/RemoteLoggerManager;", "Lxv3/o0;", "Landroid/content/Context;", "context", "Lcom/expedia/android/foundation/remotelogger/model/Configuration;", "config", "Lcom/expedia/android/foundation/remotelogger/model/GlobalProperties;", "globalProperties", "Lcom/expedia/android/foundation/remotelogger/internal/di/InternalLogger;", "internalLogger", "Lcom/expedia/android/foundation/remotelogger/internal/storage/LogStore;", "logStore", "Lcom/expedia/android/foundation/remotelogger/internal/dispatch/LogDispatcher;", "logDispatcher", "Lcom/expedia/android/foundation/remotelogger/internal/di/CoroutineDispatchers;", "coroutineDispatchers", "<init>", "(Landroid/content/Context;Lcom/expedia/android/foundation/remotelogger/model/Configuration;Lcom/expedia/android/foundation/remotelogger/model/GlobalProperties;Lcom/expedia/android/foundation/remotelogger/internal/di/InternalLogger;Lcom/expedia/android/foundation/remotelogger/internal/storage/LogStore;Lcom/expedia/android/foundation/remotelogger/internal/dispatch/LogDispatcher;Lcom/expedia/android/foundation/remotelogger/internal/di/CoroutineDispatchers;)V", "Lcom/expedia/android/foundation/remotelogger/model/Log;", "log", "Lcom/expedia/android/foundation/remotelogger/validation/framework/ValidationResult;", "validateLog", "(Lcom/expedia/android/foundation/remotelogger/model/Log;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enrichLog", "(Lcom/expedia/android/foundation/remotelogger/model/Log;)Lcom/expedia/android/foundation/remotelogger/model/Log;", "", "storeLog", "(Lcom/expedia/android/foundation/remotelogger/model/Log;)V", "Lcom/expedia/android/foundation/remotelogger/internal/model/LogBatch;", "logBatch", "performPostDispatchTasks", "(Lcom/expedia/android/foundation/remotelogger/internal/model/LogBatch;)V", "cancelPendingDispatch", "()V", "", "getUnsentLogBatches", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lorg/json/JSONObject;", "serializeGlobalProperties", "(Lcom/expedia/android/foundation/remotelogger/model/GlobalProperties;)Lorg/json/JSONObject;", "ingestLog", "", "delay", "dispatchLogs$remote_logger_release", "(J)V", "dispatchLogs", "updateGlobalProperties", "(Lcom/expedia/android/foundation/remotelogger/model/GlobalProperties;)V", "getGlobalProperties", "()Lcom/expedia/android/foundation/remotelogger/model/GlobalProperties;", "Landroid/content/Context;", "Lcom/expedia/android/foundation/remotelogger/model/Configuration;", "Lcom/expedia/android/foundation/remotelogger/model/GlobalProperties;", "Lcom/expedia/android/foundation/remotelogger/internal/di/InternalLogger;", "Lcom/expedia/android/foundation/remotelogger/internal/storage/LogStore;", "Lcom/expedia/android/foundation/remotelogger/internal/dispatch/LogDispatcher;", "Lcom/expedia/android/foundation/remotelogger/internal/di/CoroutineDispatchers;", "jsonGlobalProperties", "Lorg/json/JSONObject;", "", "enableLogging", "Z", "getEnableLogging", "()Z", "setEnableLogging", "(Z)V", "Lcom/expedia/android/foundation/remotelogger/validation/framework/ValidatorChain;", "validatorChain", "Lcom/expedia/android/foundation/remotelogger/validation/framework/ValidatorChain;", "Lcom/expedia/android/foundation/remotelogger/internal/dispatch/DispatchDelayProvider;", "delayProvider", "Lcom/expedia/android/foundation/remotelogger/internal/dispatch/DispatchDelayProvider;", "Lxv3/b2;", "dispatchLogJob", "Lxv3/b2;", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Companion", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class RemoteLoggerManager implements InterfaceC84103o0 {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final Configuration config;

    @NotNull
    private final Context context;

    @NotNull
    private final CoroutineDispatchers coroutineDispatchers;

    @NotNull
    private final DispatchDelayProvider delayProvider;
    private InterfaceC84046b2 dispatchLogJob;
    private boolean enableLogging;

    @NotNull
    private GlobalProperties globalProperties;

    @NotNull
    private final InternalLogger internalLogger;
    private JSONObject jsonGlobalProperties;

    @NotNull
    private final LogDispatcher logDispatcher;

    @NotNull
    private final LogStore logStore;

    @NotNull
    private final ValidatorChain validatorChain;

    /* compiled from: RemoteLoggerManager.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\r"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/internal/RemoteLoggerManager$Companion;", "", "()V", "getLogDispatcher", "Lcom/expedia/android/foundation/remotelogger/internal/dispatch/LogDispatcher;", "config", "Lcom/expedia/android/foundation/remotelogger/model/Configuration;", "internalLogger", "Lcom/expedia/android/foundation/remotelogger/internal/di/InternalLogger;", "getLogStore", "Lcom/expedia/android/foundation/remotelogger/internal/storage/LogStore;", "context", "Landroid/content/Context;", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final LogDispatcher getLogDispatcher(@NotNull Configuration config, @NotNull InternalLogger internalLogger) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
            return new HttpLogDispatcher(config, internalLogger);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public final LogStore getLogStore(@NotNull Context context, @NotNull Configuration config, @NotNull InternalLogger internalLogger) {
            Configuration configuration;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
            try {
                configuration = config;
            } catch (Exception e14) {
                e = e14;
                configuration = config;
            }
            try {
                return new SqliteLogStore(context, configuration, null, null, null, 28, null);
            } catch (Exception e15) {
                e = e15;
                Exception exc = e;
                if (internalLogger.getLogToConsole()) {
                    System.out.println((Object) Intrinsics.m123821p("RemoteLogger: ", Intrinsics.m123821p("SqliteLogStore initialization failed with exception: ", exc.getMessage())));
                }
                return new InMemoryLogStore(configuration, null, 2, 0 == true ? 1 : 0);
            }
        }

        private Companion() {
        }
    }

    /* compiled from: RemoteLoggerManager.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 6, 0})
    @DebugMetadata(m123674c = "com.expedia.android.foundation.remotelogger.internal.RemoteLoggerManager$ingestLog$2", m123675f = "RemoteLoggerManager.kt", m123676l = {79, 102}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.android.foundation.remotelogger.internal.RemoteLoggerManager$ingestLog$2 */
    public static final class C97462 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Log $log;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C97462(Log log, Continuation<? super C97462> continuation) {
            super(2, continuation);
            this.$log = log;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return RemoteLoggerManager.this.new C97462(this.$log, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:44:0x00ea, code lost:
        
            if (r6 == r0) goto L45;
         */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0137  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
            /*
                Method dump skipped, instructions count: 325
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.android.foundation.remotelogger.internal.RemoteLoggerManager.C97462.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C97462) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RemoteLoggerManager.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lcom/expedia/android/foundation/remotelogger/validation/framework/ValidationResult;", "<anonymous>", "(Lxv3/o0;)Lcom/expedia/android/foundation/remotelogger/validation/framework/ValidationResult;"}, m122961k = 3, m122962mv = {1, 6, 0})
    @DebugMetadata(m123674c = "com.expedia.android.foundation.remotelogger.internal.RemoteLoggerManager$validateLog$2", m123675f = "RemoteLoggerManager.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.android.foundation.remotelogger.internal.RemoteLoggerManager$validateLog$2 */
    public static final class C97472 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super ValidationResult>, Object> {
        final /* synthetic */ Log $log;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C97472(Log log, Continuation<? super C97472> continuation) {
            super(2, continuation);
            this.$log = log;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return RemoteLoggerManager.this.new C97472(this.$log, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return RemoteLoggerManager.this.validatorChain.execute(this.$log);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super ValidationResult> continuation) {
            return ((C97472) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public RemoteLoggerManager(@NotNull Context context, @NotNull Configuration config, @NotNull GlobalProperties globalProperties, @NotNull InternalLogger internalLogger, @NotNull LogStore logStore, @NotNull LogDispatcher logDispatcher, @NotNull CoroutineDispatchers coroutineDispatchers) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(globalProperties, "globalProperties");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        Intrinsics.checkNotNullParameter(logStore, "logStore");
        Intrinsics.checkNotNullParameter(logDispatcher, "logDispatcher");
        Intrinsics.checkNotNullParameter(coroutineDispatchers, "coroutineDispatchers");
        this.context = context;
        this.config = config;
        this.globalProperties = globalProperties;
        this.internalLogger = internalLogger;
        this.logStore = logStore;
        this.logDispatcher = logDispatcher;
        this.coroutineDispatchers = coroutineDispatchers;
        this.enableLogging = !config.getStartDisabled();
        this.validatorChain = config.getValidatorChain();
        this.delayProvider = new DispatchDelayProvider(config.getDispatchDelayInMillis());
        this.jsonGlobalProperties = serializeGlobalProperties(this.globalProperties);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cancelPendingDispatch() {
        InterfaceC84046b2 interfaceC84046b2 = this.dispatchLogJob;
        if (interfaceC84046b2 != null && interfaceC84046b2.mo264413a()) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
            if (this.internalLogger.getLogToConsole()) {
                System.out.println((Object) Intrinsics.m123821p("RemoteLogger: ", "Pending dispatch cancelled"));
            }
        }
    }

    public static /* synthetic */ void dispatchLogs$remote_logger_release$default(RemoteLoggerManager remoteLoggerManager, long j14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            j14 = 0;
        }
        remoteLoggerManager.dispatchLogs$remote_logger_release(j14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Log enrichLog(Log log) {
        return Log.copy$default(log, null, null, null, null, new CompositeProperties(this.jsonGlobalProperties, log.getProperties()), 15, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getUnsentLogBatches(Continuation<? super List<LogBatch>> continuation) {
        return this.logStore.getLogBatches(continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void performPostDispatchTasks(LogBatch logBatch) {
        this.logStore.purgeLogs(logBatch.getLogIds());
        this.delayProvider.setBackOffEnabled(false);
    }

    private final JSONObject serializeGlobalProperties(GlobalProperties globalProperties) {
        return this.config.getGlobalPropertiesSerializer().serialize(globalProperties);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void storeLog(Log log) {
        this.logStore.storeLog(log);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object validateLog(Log log, Continuation<? super ValidationResult> continuation) {
        return C84078i.m264606g(this.coroutineDispatchers.defaultDispatcher(), new C97472(log, null), continuation);
    }

    public final void dispatchLogs$remote_logger_release(long delay) {
        if (this.enableLogging) {
            this.dispatchLogJob = C84086k.m264625d(this, null, null, new RemoteLoggerManager$dispatchLogs$1(this, delay, null), 3, null);
        }
    }

    @Override // xv3.InterfaceC84103o0
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return C84061e2.m264499b(null, 1, null).plus(this.coroutineDispatchers.mainDispatcher());
    }

    public final boolean getEnableLogging() {
        return this.enableLogging;
    }

    @NotNull
    public final GlobalProperties getGlobalProperties() {
        return this.globalProperties;
    }

    public final void ingestLog(@NotNull Log log) {
        Intrinsics.checkNotNullParameter(log, "log");
        if (this.enableLogging) {
            if (this.internalLogger.getLogToConsole()) {
                System.out.println((Object) Intrinsics.m123821p("RemoteLogger: ", log));
            }
            C84086k.m264625d(this, null, null, new C97462(log, null), 3, null);
        }
    }

    public final void setEnableLogging(boolean z14) {
        this.enableLogging = z14;
    }

    public final void updateGlobalProperties(@NotNull GlobalProperties globalProperties) {
        Intrinsics.checkNotNullParameter(globalProperties, "globalProperties");
        this.globalProperties = globalProperties;
        this.jsonGlobalProperties = serializeGlobalProperties(globalProperties);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ RemoteLoggerManager(android.content.Context r9, com.expedia.android.foundation.remotelogger.model.Configuration r10, com.expedia.android.foundation.remotelogger.model.GlobalProperties r11, com.expedia.android.foundation.remotelogger.internal.p069di.InternalLogger r12, com.expedia.android.foundation.remotelogger.internal.storage.LogStore r13, com.expedia.android.foundation.remotelogger.internal.dispatch.LogDispatcher r14, com.expedia.android.foundation.remotelogger.internal.p069di.CoroutineDispatchers r15, int r16, kotlin.jvm.internal.DefaultConstructorMarker r17) {
        /*
            r8 = this;
            r0 = r16 & 8
            if (r0 == 0) goto Lf
            com.expedia.android.foundation.remotelogger.internal.di.InternalLogger r0 = new com.expedia.android.foundation.remotelogger.internal.di.InternalLogger
            boolean r1 = r10.getWriteDebugInfoToConsole()
            r0.<init>(r1)
            r4 = r0
            goto L10
        Lf:
            r4 = r12
        L10:
            r0 = r16 & 16
            if (r0 == 0) goto L1c
            com.expedia.android.foundation.remotelogger.internal.RemoteLoggerManager$Companion r0 = com.expedia.android.foundation.remotelogger.internal.RemoteLoggerManager.INSTANCE
            com.expedia.android.foundation.remotelogger.internal.storage.LogStore r0 = r0.getLogStore(r9, r10, r4)
            r5 = r0
            goto L1d
        L1c:
            r5 = r13
        L1d:
            r0 = r16 & 32
            if (r0 == 0) goto L29
            com.expedia.android.foundation.remotelogger.internal.RemoteLoggerManager$Companion r0 = com.expedia.android.foundation.remotelogger.internal.RemoteLoggerManager.INSTANCE
            com.expedia.android.foundation.remotelogger.internal.dispatch.LogDispatcher r0 = r0.getLogDispatcher(r10, r4)
            r6 = r0
            goto L2a
        L29:
            r6 = r14
        L2a:
            r0 = r16 & 64
            if (r0 == 0) goto L3a
            com.expedia.android.foundation.remotelogger.internal.di.CoroutineDispatchersProvider r0 = com.expedia.android.foundation.remotelogger.internal.p069di.CoroutineDispatchersProvider.INSTANCE
            com.expedia.android.foundation.remotelogger.internal.di.CoroutineDispatchers r0 = r0.getCoroutineDispatchers()
            r7 = r0
            r1 = r9
            r2 = r10
            r3 = r11
            r0 = r8
            goto L3f
        L3a:
            r7 = r15
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
        L3f:
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.android.foundation.remotelogger.internal.RemoteLoggerManager.<init>(android.content.Context, com.expedia.android.foundation.remotelogger.model.Configuration, com.expedia.android.foundation.remotelogger.model.GlobalProperties, com.expedia.android.foundation.remotelogger.internal.di.InternalLogger, com.expedia.android.foundation.remotelogger.internal.storage.LogStore, com.expedia.android.foundation.remotelogger.internal.dispatch.LogDispatcher, com.expedia.android.foundation.remotelogger.internal.di.CoroutineDispatchers, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
