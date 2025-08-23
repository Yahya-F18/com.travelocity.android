package com.expedia.bookings.deeplink;

import com.expedia.bookings.utils.BranchConstants;
import kotlin.Metadata;

/* compiled from: ForceBucketDeepLink.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/ForceBucketAndAbovDeepLink;", "Lcom/expedia/bookings/deeplink/DeepLink;", "<init>", "()V", "forceBucket", "", "getForceBucket", "()Ljava/lang/String;", "setForceBucket", "(Ljava/lang/String;)V", BranchConstants.ABOV, "getAbov", "setAbov", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ForceBucketAndAbovDeepLink implements DeepLink {
    private String abov;
    private String forceBucket;

    public final String getAbov() {
        return this.abov;
    }

    public final String getForceBucket() {
        return this.forceBucket;
    }

    public final void setAbov(String str) {
        this.abov = str;
    }

    public final void setForceBucket(String str) {
        this.forceBucket = str;
    }
}
