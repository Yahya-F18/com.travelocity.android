package com.expedia.profile.utils;

import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5604i;
import com.expedia.bookings.androidcommon.dagger.ActivityScope;
import com.google.android.gms.common.ConnectionResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: PositionObserver.kt */
@ActivityScope
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/profile/utils/PositionObserver;", "", "Lxv3/o0;", "scope", "<init>", "(Lxv3/o0;)V", "Law3/i;", "", "get", "()Law3/i;", "position", "", "emit", "(I)V", "Lxv3/o0;", "Law3/d0;", "positionFlow", "Law3/d0;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PositionObserver {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5595d0<Integer> positionFlow;

    @NotNull
    private final InterfaceC84103o0 scope;

    /* compiled from: PositionObserver.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.utils.PositionObserver$emit$1", m123675f = "PositionObserver.kt", m123676l = {22, ConnectionResult.API_DISABLED}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.utils.PositionObserver$emit$1 */
    public static final class C178201 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $position;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C178201(int i14, Continuation<? super C178201> continuation) {
            super(2, continuation);
            this.$position = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PositionObserver.this.new C178201(this.$position, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
        
            if (r6.emit(r1, r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r6)
                goto L41
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                kotlin.ResultKt.m122984b(r6)
                goto L2c
            L1e:
                kotlin.ResultKt.m122984b(r6)
                r5.label = r3
                r3 = 250(0xfa, double:1.235E-321)
                java.lang.Object r6 = xv3.C84143y0.m264760b(r3, r5)
                if (r6 != r0) goto L2c
                goto L40
            L2c:
                com.expedia.profile.utils.PositionObserver r6 = com.expedia.profile.utils.PositionObserver.this
                aw3.d0 r6 = com.expedia.profile.utils.PositionObserver.access$getPositionFlow$p(r6)
                int r1 = r5.$position
                java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.m123672d(r1)
                r5.label = r2
                java.lang.Object r5 = r6.emit(r1, r5)
                if (r5 != r0) goto L41
            L40:
                return r0
            L41:
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.profile.utils.PositionObserver.C178201.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C178201) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public PositionObserver(@NotNull InterfaceC84103o0 scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.scope = scope;
        this.positionFlow = C5609k0.m25715b(0, 0, null, 7, null);
    }

    public final void emit(int position) {
        C84086k.m264625d(this.scope, null, null, new C178201(position, null), 3, null);
    }

    @NotNull
    public final InterfaceC5604i<Integer> get() {
        return this.positionFlow;
    }
}
