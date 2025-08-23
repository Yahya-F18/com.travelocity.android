package com.expedia.account.presenter;

/* loaded from: classes3.dex */
public class RightToLeftTransition extends LeftToRightTransition {
    public RightToLeftTransition(Presenter presenter, String str, String str2) {
        super(presenter, str2, str);
    }

    @Override // com.expedia.account.presenter.LeftToRightTransition, com.expedia.account.presenter.Presenter.Transition
    public void endTransition(boolean z14) {
        super.endTransition(!z14);
    }

    @Override // com.expedia.account.presenter.LeftToRightTransition, com.expedia.account.presenter.Presenter.Transition
    public void finalizeTransition(boolean z14) {
        super.finalizeTransition(!z14);
    }

    @Override // com.expedia.account.presenter.LeftToRightTransition, com.expedia.account.presenter.Presenter.Transition
    public void startTransition(boolean z14) {
        super.startTransition(!z14);
    }

    @Override // com.expedia.account.presenter.LeftToRightTransition, com.expedia.account.presenter.Presenter.Transition
    public void updateTransition(float f14, boolean z14) {
        super.updateTransition(f14, !z14);
    }
}
