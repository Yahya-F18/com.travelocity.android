package com.expedia.p148vm;

import aw3.InterfaceC5606j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: RouterActivityViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/j;", "", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.vm.RouterActivityViewModelImpl$isLoadSignInView$1", m123675f = "RouterActivityViewModelImpl.kt", m123676l = {178, 182}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class RouterActivityViewModelImpl$isLoadSignInView$1 extends SuspendLambda implements Function2<InterfaceC5606j<? super Boolean>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RouterActivityViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RouterActivityViewModelImpl$isLoadSignInView$1(RouterActivityViewModelImpl routerActivityViewModelImpl, Continuation<? super RouterActivityViewModelImpl$isLoadSignInView$1> continuation) {
        super(2, continuation);
        this.this$0 = routerActivityViewModelImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RouterActivityViewModelImpl$isLoadSignInView$1 routerActivityViewModelImpl$isLoadSignInView$1 = new RouterActivityViewModelImpl$isLoadSignInView$1(this.this$0, continuation);
        routerActivityViewModelImpl$isLoadSignInView$1.L$0 = obj;
        return routerActivityViewModelImpl$isLoadSignInView$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC5606j<? super Boolean> interfaceC5606j, Continuation<? super Unit> continuation) {
        return ((RouterActivityViewModelImpl$isLoadSignInView$1) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0047, code lost:
    
        if (r7 == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0063, code lost:
    
        if (r1.emit(r7, r6) != r0) goto L25;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
        /*
            r6 = this;
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r6.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L29
            if (r1 == r4) goto L1b
            if (r1 != r3) goto L13
            kotlin.ResultKt.m122984b(r7)
            goto L66
        L13:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1b:
            java.lang.Object r1 = r6.L$0
            aw3.j r1 = (aw3.InterfaceC5606j) r1
            kotlin.ResultKt.m122984b(r7)
            kotlin.Result r7 = (kotlin.Result) r7
            java.lang.Object r7 = r7.getValue()
            goto L4a
        L29:
            kotlin.ResultKt.m122984b(r7)
            java.lang.Object r7 = r6.L$0
            r1 = r7
            aw3.j r1 = (aw3.InterfaceC5606j) r1
            com.expedia.vm.RouterActivityViewModelImpl r7 = r6.this$0
            com.expedia.account.user.IUserStateManager r7 = com.expedia.p148vm.RouterActivityViewModelImpl.access$getUserStateManager$p(r7)
            boolean r7 = r7.isUserAuthenticated()
            if (r7 == 0) goto L57
            com.expedia.vm.RouterActivityViewModelImpl r7 = r6.this$0
            r6.L$0 = r1
            r6.label = r4
            java.lang.Object r7 = com.expedia.p148vm.RouterActivityViewModelImpl.m280074access$authRefreshIoAF18A(r7, r6)
            if (r7 != r0) goto L4a
            goto L65
        L4a:
            boolean r5 = kotlin.Result.m122979g(r7)
            if (r5 == 0) goto L51
            r7 = r2
        L51:
            com.expedia.vm.AuthRefreshResult r5 = com.expedia.p148vm.AuthRefreshResult.USER_AUTHENTICATED
            if (r7 == r5) goto L56
            goto L57
        L56:
            r4 = 0
        L57:
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r4)
            r6.L$0 = r2
            r6.label = r3
            java.lang.Object r6 = r1.emit(r7, r6)
            if (r6 != r0) goto L66
        L65:
            return r0
        L66:
            kotlin.Unit r6 = kotlin.Unit.f159932a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.p148vm.RouterActivityViewModelImpl$isLoadSignInView$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
