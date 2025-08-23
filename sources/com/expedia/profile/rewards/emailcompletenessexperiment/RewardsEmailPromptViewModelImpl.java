package com.expedia.profile.rewards.emailcompletenessexperiment;

import androidx.view.AbstractC4086d1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5625s0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qw1.InterfaceC63274u;

/* compiled from: RewardsEmailPromptViewModelImpl.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/profile/rewards/emailcompletenessexperiment/RewardsEmailPromptViewModelImpl;", "Landroidx/lifecycle/d1;", "Lcom/expedia/profile/rewards/emailcompletenessexperiment/RewardsEmailPromptViewModel;", "Lqw1/u;", "profileCompletenessViewModel", "Lcom/expedia/profile/rewards/emailcompletenessexperiment/EmailPromptPosition;", "emailPromptPosition", "<init>", "(Lqw1/u;Lcom/expedia/profile/rewards/emailcompletenessexperiment/EmailPromptPosition;)V", "Law3/e0;", "_emailPromptPosition", "Law3/e0;", "Law3/s0;", "Law3/s0;", "getEmailPromptPosition", "()Law3/s0;", "Law3/i0;", "", "emailPromptToastMessages", "Law3/i0;", "getEmailPromptToastMessages", "()Law3/i0;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class RewardsEmailPromptViewModelImpl extends AbstractC4086d1 implements RewardsEmailPromptViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<EmailPromptPosition> _emailPromptPosition;

    @NotNull
    private final InterfaceC5625s0<EmailPromptPosition> emailPromptPosition;

    @NotNull
    private final InterfaceC5605i0<String> emailPromptToastMessages;

    public RewardsEmailPromptViewModelImpl(@NotNull InterfaceC63274u profileCompletenessViewModel, @NotNull EmailPromptPosition emailPromptPosition) {
        Intrinsics.checkNotNullParameter(profileCompletenessViewModel, "profileCompletenessViewModel");
        Intrinsics.checkNotNullParameter(emailPromptPosition, "emailPromptPosition");
        InterfaceC5597e0<EmailPromptPosition> interfaceC5597e0M25784a = C5629u0.m25784a(emailPromptPosition);
        this._emailPromptPosition = interfaceC5597e0M25784a;
        this.emailPromptPosition = interfaceC5597e0M25784a;
        this.emailPromptToastMessages = profileCompletenessViewModel.mo196743w1();
    }

    @Override // com.expedia.profile.rewards.emailcompletenessexperiment.RewardsEmailPromptViewModel
    @NotNull
    public InterfaceC5625s0<EmailPromptPosition> getEmailPromptPosition() {
        return this.emailPromptPosition;
    }

    @Override // com.expedia.profile.rewards.emailcompletenessexperiment.RewardsEmailPromptViewModel
    @NotNull
    public InterfaceC5605i0<String> getEmailPromptToastMessages() {
        return this.emailPromptToastMessages;
    }
}
