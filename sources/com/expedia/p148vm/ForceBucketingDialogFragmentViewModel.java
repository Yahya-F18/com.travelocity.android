package com.expedia.p148vm;

import com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementEvent;
import com.expedia.bookings.androidcommon.cookiemanagement.util.ABOVCookieUtil;
import com.expedia.bookings.androidcommon.utils.AppExposureInputs;
import com.expedia.bookings.androidcommon.utils.BexApiExposureInputsImpl;
import com.expedia.util.ServerSideABTestBucketingUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ForceBucketingDialogFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/vm/ForceBucketingDialogFragmentViewModel;", "", "serverSideABTestBucketingUtil", "Lcom/expedia/util/ServerSideABTestBucketingUtil;", "<init>", "(Lcom/expedia/util/ServerSideABTestBucketingUtil;)V", "getForceBucketingCookieValue", "", "setForceBucketingCookie", "", CookieManagementEvent.COOKIE_VALUE, "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ForceBucketingDialogFragmentViewModel {
    public static final int $stable = (ABOVCookieUtil.$stable | BexApiExposureInputsImpl.$stable) | AppExposureInputs.$stable;

    @NotNull
    private final ServerSideABTestBucketingUtil serverSideABTestBucketingUtil;

    public ForceBucketingDialogFragmentViewModel(@NotNull ServerSideABTestBucketingUtil serverSideABTestBucketingUtil) {
        Intrinsics.checkNotNullParameter(serverSideABTestBucketingUtil, "serverSideABTestBucketingUtil");
        this.serverSideABTestBucketingUtil = serverSideABTestBucketingUtil;
    }

    public final String getForceBucketingCookieValue() {
        return this.serverSideABTestBucketingUtil.getValue();
    }

    public final void setForceBucketingCookie(@NotNull String cookieValue) {
        Intrinsics.checkNotNullParameter(cookieValue, "cookieValue");
        this.serverSideABTestBucketingUtil.setValue(cookieValue);
    }
}
