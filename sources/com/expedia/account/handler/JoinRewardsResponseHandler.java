package com.expedia.account.handler;

import com.expedia.account.AccountService;
import com.expedia.account.data.JoinRewardsResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.InterfaceC80856x;

/* compiled from: JoinRewardsResponseHandler.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/account/handler/JoinRewardsResponseHandler;", "", "Lcom/expedia/account/AccountService;", "accountService", "<init>", "(Lcom/expedia/account/AccountService;)V", "Lws3/x;", "Lcom/expedia/account/data/JoinRewardsResponse;", "joinRewardsListener", "", "joinRewards", "(Lws3/x;)V", "Lcom/expedia/account/AccountService;", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class JoinRewardsResponseHandler {
    public static final int $stable = 8;

    @NotNull
    private final AccountService accountService;

    public JoinRewardsResponseHandler(@NotNull AccountService accountService) {
        Intrinsics.checkNotNullParameter(accountService, "accountService");
        this.accountService = accountService;
    }

    public final void joinRewards(@NotNull InterfaceC80856x<JoinRewardsResponse> joinRewardsListener) {
        Intrinsics.checkNotNullParameter(joinRewardsListener, "joinRewardsListener");
        this.accountService.joinRewards().subscribe(joinRewardsListener);
    }
}
