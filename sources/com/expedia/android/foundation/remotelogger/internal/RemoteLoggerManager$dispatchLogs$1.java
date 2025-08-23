package com.expedia.android.foundation.remotelogger.internal;

import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: RemoteLoggerManager.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 6, 0})
@DebugMetadata(m123674c = "com.expedia.android.foundation.remotelogger.internal.RemoteLoggerManager$dispatchLogs$1", m123675f = "RemoteLoggerManager.kt", m123676l = {141}, m123677m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class RemoteLoggerManager$dispatchLogs$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $delay;
    int label;
    final /* synthetic */ RemoteLoggerManager this$0;

    /* compiled from: RemoteLoggerManager.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 6, 0})
    @DebugMetadata(m123674c = "com.expedia.android.foundation.remotelogger.internal.RemoteLoggerManager$dispatchLogs$1$1", m123675f = "RemoteLoggerManager.kt", m123676l = {144, 151, 165}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.android.foundation.remotelogger.internal.RemoteLoggerManager$dispatchLogs$1$1 */
    public static final class C97451 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $delay;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ RemoteLoggerManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C97451(RemoteLoggerManager remoteLoggerManager, long j14, Continuation<? super C97451> continuation) {
            super(2, continuation);
            this.this$0 = remoteLoggerManager;
            this.$delay = j14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new C97451(this.this$0, this.$delay, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:52:0x0122, code lost:
        
            if (r9 == r0) goto L53;
         */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00c8  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00e5  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x0100  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x010b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0122 -> B:54:0x0125). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
            /*
                Method dump skipped, instructions count: 458
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.android.foundation.remotelogger.internal.RemoteLoggerManager$dispatchLogs$1.C97451.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C97451) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteLoggerManager$dispatchLogs$1(RemoteLoggerManager remoteLoggerManager, long j14, Continuation<? super RemoteLoggerManager$dispatchLogs$1> continuation) {
        super(2, continuation);
        this.this$0 = remoteLoggerManager;
        this.$delay = j14;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
        return new RemoteLoggerManager$dispatchLogs$1(this.this$0, this.$delay, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            AbstractC84087k0 abstractC84087k0IoDispatcher = this.this$0.coroutineDispatchers.ioDispatcher();
            C97451 c97451 = new C97451(this.this$0, this.$delay, null);
            this.label = 1;
            if (C84078i.m264606g(abstractC84087k0IoDispatcher, c97451, this) == objM68194g) {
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
        return ((RemoteLoggerManager$dispatchLogs$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
