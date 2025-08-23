package com.expedia.android.foundation.remotelogger.internal.dispatch;

import com.expedia.android.foundation.remotelogger.internal.p069di.InternalLogger;
import com.expedia.android.foundation.remotelogger.model.Configuration;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MockLogDispatcher.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/internal/dispatch/MockLogDispatcher;", "Lcom/expedia/android/foundation/remotelogger/internal/dispatch/LogDispatcher;", "config", "Lcom/expedia/android/foundation/remotelogger/model/Configuration;", "internalLogger", "Lcom/expedia/android/foundation/remotelogger/internal/di/InternalLogger;", "(Lcom/expedia/android/foundation/remotelogger/model/Configuration;Lcom/expedia/android/foundation/remotelogger/internal/di/InternalLogger;)V", "dispatchLogBatch", "Lcom/expedia/android/foundation/remotelogger/internal/dispatch/LogDispatcher$Result;", "batch", "Lcom/expedia/android/foundation/remotelogger/internal/model/LogBatch;", "(Lcom/expedia/android/foundation/remotelogger/internal/model/LogBatch;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class MockLogDispatcher implements LogDispatcher {

    @NotNull
    private final InternalLogger internalLogger;

    /* compiled from: MockLogDispatcher.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.android.foundation.remotelogger.internal.dispatch.MockLogDispatcher", m123675f = "MockLogDispatcher.kt", m123676l = {15}, m123677m = "dispatchLogBatch")
    /* renamed from: com.expedia.android.foundation.remotelogger.internal.dispatch.MockLogDispatcher$dispatchLogBatch$1 */
    public static final class C97481 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C97481(Continuation<? super C97481> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MockLogDispatcher.this.dispatchLogBatch(null, this);
        }
    }

    public MockLogDispatcher(@NotNull Configuration config, @NotNull InternalLogger internalLogger) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        this.internalLogger = internalLogger;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.android.foundation.remotelogger.internal.dispatch.LogDispatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object dispatchLogBatch(@org.jetbrains.annotations.NotNull com.expedia.android.foundation.remotelogger.internal.model.LogBatch r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.expedia.android.foundation.remotelogger.internal.dispatch.LogDispatcher.Result> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.expedia.android.foundation.remotelogger.internal.dispatch.MockLogDispatcher.C97481
            if (r0 == 0) goto L13
            r0 = r8
            com.expedia.android.foundation.remotelogger.internal.dispatch.MockLogDispatcher$dispatchLogBatch$1 r0 = (com.expedia.android.foundation.remotelogger.internal.dispatch.MockLogDispatcher.C97481) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.android.foundation.remotelogger.internal.dispatch.MockLogDispatcher$dispatchLogBatch$1 r0 = new com.expedia.android.foundation.remotelogger.internal.dispatch.MockLogDispatcher$dispatchLogBatch$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            java.lang.String r3 = "RemoteLogger: "
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 != r4) goto L34
            java.lang.Object r6 = r0.L$1
            r7 = r6
            com.expedia.android.foundation.remotelogger.internal.model.LogBatch r7 = (com.expedia.android.foundation.remotelogger.internal.model.LogBatch) r7
            java.lang.Object r6 = r0.L$0
            com.expedia.android.foundation.remotelogger.internal.dispatch.MockLogDispatcher r6 = (com.expedia.android.foundation.remotelogger.internal.dispatch.MockLogDispatcher) r6
            kotlin.ResultKt.m122984b(r8)
            goto L62
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3c:
            kotlin.ResultKt.m122984b(r8)
            com.expedia.android.foundation.remotelogger.internal.di.InternalLogger r8 = r6.internalLogger
            boolean r8 = r8.getLogToConsole()
            if (r8 != 0) goto L48
            goto L53
        L48:
            java.lang.String r8 = "Entering delay..."
            java.lang.String r8 = kotlin.jvm.internal.Intrinsics.m123821p(r3, r8)
            java.io.PrintStream r2 = java.lang.System.out
            r2.println(r8)
        L53:
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r4
            r4 = 2000(0x7d0, double:9.88E-321)
            java.lang.Object r8 = xv3.C84143y0.m264760b(r4, r0)
            if (r8 != r1) goto L62
            return r1
        L62:
            com.expedia.android.foundation.remotelogger.internal.di.InternalLogger r6 = r6.internalLogger
            boolean r6 = r6.getLogToConsole()
            if (r6 != 0) goto L6b
            goto L76
        L6b:
            java.lang.String r6 = "Delay elapsed"
            java.lang.String r6 = kotlin.jvm.internal.Intrinsics.m123821p(r3, r6)
            java.io.PrintStream r8 = java.lang.System.out
            r8.println(r6)
        L76:
            com.expedia.android.foundation.remotelogger.internal.dispatch.LogDispatcher$Result$Success r6 = new com.expedia.android.foundation.remotelogger.internal.dispatch.LogDispatcher$Result$Success
            r6.<init>(r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.android.foundation.remotelogger.internal.dispatch.MockLogDispatcher.dispatchLogBatch(com.expedia.android.foundation.remotelogger.internal.model.LogBatch, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public /* synthetic */ MockLogDispatcher(Configuration configuration, InternalLogger internalLogger, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(configuration, (i14 & 2) != 0 ? new InternalLogger(configuration.getWriteDebugInfoToConsole()) : internalLogger);
    }
}
