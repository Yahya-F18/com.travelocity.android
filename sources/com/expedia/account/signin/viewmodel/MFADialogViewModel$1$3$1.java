package com.expedia.account.signin.viewmodel;

import com.expedia.account.C9510R;
import com.expedia.account.data.EscalateResponse;
import com.expedia.account.signin.MFAExit;
import com.expedia.account.signin.MFAFailure;
import com.expedia.account.signin.MFASuccess;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.cars.utils.ReqResponseLog;
import io.reactivex.rxjava3.observers.AbstractC35180d;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* compiled from: MFADialogViewModel.kt */
@Metadata(m122959d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"com/expedia/account/signin/viewmodel/MFADialogViewModel$1$3$1", "Lio/reactivex/rxjava3/observers/d;", "Lretrofit2/Response;", "Lcom/expedia/account/data/EscalateResponse;", ReqResponseLog.KEY_RESPONSE, "", "onSuccess", "(Lretrofit2/Response;)V", "", "e", "onError", "(Ljava/lang/Throwable;)V", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class MFADialogViewModel$1$3$1 extends AbstractC35180d<Response<EscalateResponse>> {
    final /* synthetic */ MFADialogViewModel this$0;

    public MFADialogViewModel$1$3$1(MFADialogViewModel mFADialogViewModel) {
        this.this$0 = mFADialogViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onSuccess$lambda$0(MFADialogViewModel mFADialogViewModel) {
        mFADialogViewModel.getMfaExitSubject().onNext(new MFAExit(3144, mFADialogViewModel.intentFactory.create()));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onSuccess$lambda$1(MFADialogViewModel mFADialogViewModel) {
        mFADialogViewModel.getMfaExitSubject().onNext(new MFAExit(3144, mFADialogViewModel.intentFactory.create()));
        return Unit.f159932a;
    }

    @Override // ws3.InterfaceC80832a0
    public void onError(Throwable e14) {
        Intrinsics.checkNotNullParameter(e14, "e");
        MFADialogViewModel mFADialogViewModel = this.this$0;
        MFADialogViewModel.createDialogAndShow$default(mFADialogViewModel, mFADialogViewModel.stringSource.fetch(C9510R.string.acct__something_wrong), null, 2, null);
        SystemEventLogger.DefaultImpls.log$default(this.this$0.systemEventLogger, MFAFailure.INSTANCE, C41076s.m123584f(TuplesKt.m122991a("Escalate", "Failed")), null, 4, null);
        this.this$0.tracking.escalateFailed();
    }

    @Override // ws3.InterfaceC80832a0
    public void onSuccess(Response<EscalateResponse> response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.isSuccessful()) {
            SystemEventLogger.DefaultImpls.log$default(this.this$0.systemEventLogger, MFASuccess.INSTANCE, C41076s.m123584f(TuplesKt.m122991a("Escalate", "Success")), null, 4, null);
            MFADialogViewModel mFADialogViewModel = this.this$0;
            String strFetch = mFADialogViewModel.stringSource.fetch(C9510R.string.acct__inconvenience);
            final MFADialogViewModel mFADialogViewModel2 = this.this$0;
            mFADialogViewModel.createDialogAndShow(strFetch, new Function0() { // from class: com.expedia.account.signin.viewmodel.f
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MFADialogViewModel$1$3$1.onSuccess$lambda$0(mFADialogViewModel2);
                }
            });
            this.this$0.tracking.escalateSuccess();
            return;
        }
        this.this$0.tracking.escalateFailed();
        SystemEventLogger.DefaultImpls.log$default(this.this$0.systemEventLogger, MFAFailure.INSTANCE, C41076s.m123584f(TuplesKt.m122991a("Escalate", "Failed")), null, 4, null);
        MFADialogViewModel mFADialogViewModel3 = this.this$0;
        String strFetch2 = mFADialogViewModel3.stringSource.fetch(C9510R.string.acct__something_wrong);
        final MFADialogViewModel mFADialogViewModel4 = this.this$0;
        mFADialogViewModel3.createDialogAndShow(strFetch2, new Function0() { // from class: com.expedia.account.signin.viewmodel.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MFADialogViewModel$1$3$1.onSuccess$lambda$1(mFADialogViewModel4);
            }
        });
    }
}
