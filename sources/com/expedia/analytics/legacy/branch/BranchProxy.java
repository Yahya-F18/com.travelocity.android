package com.expedia.analytics.legacy.branch;

import com.expedia.analytics.legacy.branch.data.BranchSessionInitData;
import com.expedia.analytics.legacy.branch.data.BranchSessionInitResponseData;
import io.branch.referral.C35122c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: BranchProxy.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\fH&¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/analytics/legacy/branch/BranchProxy;", "", "Lio/branch/referral/c;", "branch", "Lcom/expedia/analytics/legacy/branch/data/BranchSessionInitData;", "branchSessionInitData", "", "branchSessionInit", "(Lio/branch/referral/c;Lcom/expedia/analytics/legacy/branch/data/BranchSessionInitData;)V", "Lkotlin/Function1;", "Lcom/expedia/analytics/legacy/branch/data/BranchSessionInitResponseData;", "successHandler", "Lkotlin/Function0;", "errorHandler", "Lio/branch/referral/c$f;", "getBranchInitListener", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Lio/branch/referral/c$f;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface BranchProxy {
    void branchSessionInit(@NotNull C35122c branch, @NotNull BranchSessionInitData branchSessionInitData);

    @NotNull
    C35122c.f getBranchInitListener(@NotNull Function1<? super BranchSessionInitResponseData, Unit> successHandler, @NotNull Function0<Unit> errorHandler);
}
