package com.expedia.bookings.launch.homeUtils;

import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogLevel;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import du3.C23268a;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import mr3.InterfaceC53109a;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: LogUtil.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ=\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/launch/homeUtils/LogUtil;", "", "Lxv3/o0;", "ioScope", "Lmr3/a;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "<init>", "(Lxv3/o0;Lmr3/a;)V", "", "eventName", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "eventLevel", "", "error", "", "data", "", "logSystemEvent", "(Ljava/lang/String;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;Ljava/lang/Throwable;Ljava/util/Map;)V", "Lxv3/o0;", "Lmr3/a;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LogUtil {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC84103o0 ioScope;

    @NotNull
    private final InterfaceC53109a<SystemEventLogger> systemEventLogger;

    /* compiled from: LogUtil.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.homeUtils.LogUtil$logSystemEvent$1", m123675f = "LogUtil.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.homeUtils.LogUtil$logSystemEvent$1 */
    public static final class C117431 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Map<String, String> $data;
        final /* synthetic */ Throwable $error;
        final /* synthetic */ SystemEventLogLevel $eventLevel;
        final /* synthetic */ String $eventName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C117431(Map<String, String> map, Throwable th4, String str, SystemEventLogLevel systemEventLogLevel, Continuation<? super C117431> continuation) {
            super(2, continuation);
            this.$data = map;
            this.$error = th4;
            this.$eventName = str;
            this.$eventLevel = systemEventLogLevel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LogUtil.this.new C117431(this.$data, this.$error, this.$eventName, this.$eventLevel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ((SystemEventLogger) LogUtil.this.systemEventLogger.get()).log(new SystemEvent(this.$eventName, this.$eventLevel) { // from class: com.expedia.bookings.launch.homeUtils.LogUtil.logSystemEvent.1.1
                private final SystemEventLogLevel level;
                private final String name;

                {
                    this.name = str;
                    this.level = systemEventLogLevel;
                }

                @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
                public SystemEventLogLevel getLevel() {
                    return this.level;
                }

                @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
                public String getName() {
                    return this.name;
                }
            }, this.$data, this.$error);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C117431) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public LogUtil(@NotNull InterfaceC84103o0 ioScope, @NotNull InterfaceC53109a<SystemEventLogger> systemEventLogger) {
        Intrinsics.checkNotNullParameter(ioScope, "ioScope");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        this.ioScope = ioScope;
        this.systemEventLogger = systemEventLogger;
    }

    public static /* synthetic */ void logSystemEvent$default(LogUtil logUtil, String str, SystemEventLogLevel systemEventLogLevel, Throwable th4, Map map, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            th4 = null;
        }
        logUtil.logSystemEvent(str, systemEventLogLevel, th4, map);
    }

    public final void logSystemEvent(@NotNull String eventName, @NotNull SystemEventLogLevel eventLevel, Throwable error, @NotNull Map<String, String> data) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventLevel, "eventLevel");
        Intrinsics.checkNotNullParameter(data, "data");
        C84086k.m264625d(this.ioScope, null, null, new C117431(data, error, eventName, eventLevel, null), 3, null);
    }
}
