package com.expedia.profile.account;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: AccountFragmentSharedViewModel.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\u0003R\u001c\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0019\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/profile/account/AccountFragmentSharedViewModel;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Lxv3/b2;", "forceAccountRefresh", "()Lxv3/b2;", "", "consumed", "Law3/e0;", "", "_refreshAccountPage", "Law3/e0;", "Law3/s0;", "getRefreshStateFlow", "()Law3/s0;", "refreshStateFlow", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class AccountFragmentSharedViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<Boolean> _refreshAccountPage = C5629u0.m25784a(Boolean.FALSE);

    /* compiled from: AccountFragmentSharedViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.account.AccountFragmentSharedViewModel$forceAccountRefresh$1", m123675f = "AccountFragmentSharedViewModel.kt", m123676l = {16}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.account.AccountFragmentSharedViewModel$forceAccountRefresh$1 */
    public static final class C175011 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C175011(Continuation<? super C175011> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AccountFragmentSharedViewModel.this.new C175011(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0 interfaceC5597e0 = AccountFragmentSharedViewModel.this._refreshAccountPage;
                Boolean boolM123669a = Boxing.m123669a(true);
                this.label = 1;
                if (interfaceC5597e0.emit(boolM123669a, this) == objM68194g) {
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
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C175011) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public final void consumed() {
        this._refreshAccountPage.setValue(null);
    }

    @NotNull
    public final InterfaceC84046b2 forceAccountRefresh() {
        return C84086k.m264625d(C4089e1.m18680a(this), null, null, new C175011(null), 3, null);
    }

    @NotNull
    public final InterfaceC5625s0<Boolean> getRefreshStateFlow() {
        return this._refreshAccountPage;
    }
}
