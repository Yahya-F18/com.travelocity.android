package com.expedia.bookings.notification.notificationtest;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: TestNotificationContentSF.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/notification/notificationtest/TestNotificationSalesForceResponse;", "", "tokenId", "", "<init>", "(Ljava/lang/String;)V", "getTokenId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TestNotificationSalesForceResponse {
    public static final int $stable = 0;

    @InterfaceC55851c("tokenId")
    private final String tokenId;

    /* JADX WARN: Multi-variable type inference failed */
    public TestNotificationSalesForceResponse() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ TestNotificationSalesForceResponse copy$default(TestNotificationSalesForceResponse testNotificationSalesForceResponse, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = testNotificationSalesForceResponse.tokenId;
        }
        return testNotificationSalesForceResponse.copy(str);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTokenId() {
        return this.tokenId;
    }

    @NotNull
    public final TestNotificationSalesForceResponse copy(String tokenId) {
        return new TestNotificationSalesForceResponse(tokenId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TestNotificationSalesForceResponse) && Intrinsics.m123810e(this.tokenId, ((TestNotificationSalesForceResponse) other).tokenId);
    }

    public final String getTokenId() {
        return this.tokenId;
    }

    public int hashCode() {
        String str = this.tokenId;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @NotNull
    public String toString() {
        return "TestNotificationSalesForceResponse(tokenId=" + this.tokenId + ")";
    }

    public TestNotificationSalesForceResponse(String str) {
        this.tokenId = str;
    }

    public /* synthetic */ TestNotificationSalesForceResponse(String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str);
    }
}
