package com.expedia.bookings.notification.notificationtest;

import io.ably.lib.realtime.Presence;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: TestNotificationContentSF.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/notification/notificationtest/TestNotificationSalesforceBearRequest;", "", Presence.GET_CLIENTID, "", "clientSecret", "grantType", "accountId", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "getClientId", "()Ljava/lang/String;", "getClientSecret", "getGrantType", "getAccountId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/expedia/bookings/notification/notificationtest/TestNotificationSalesforceBearRequest;", "equals", "", "other", "hashCode", "", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TestNotificationSalesforceBearRequest {
    public static final int $stable = 0;

    @InterfaceC55851c("account_id")
    private final Long accountId;

    @InterfaceC55851c("client_id")
    private final String clientId;

    @InterfaceC55851c("client_secret")
    private final String clientSecret;

    @InterfaceC55851c("grant_type")
    private final String grantType;

    public TestNotificationSalesforceBearRequest() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ TestNotificationSalesforceBearRequest copy$default(TestNotificationSalesforceBearRequest testNotificationSalesforceBearRequest, String str, String str2, String str3, Long l14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = testNotificationSalesforceBearRequest.clientId;
        }
        if ((i14 & 2) != 0) {
            str2 = testNotificationSalesforceBearRequest.clientSecret;
        }
        if ((i14 & 4) != 0) {
            str3 = testNotificationSalesforceBearRequest.grantType;
        }
        if ((i14 & 8) != 0) {
            l14 = testNotificationSalesforceBearRequest.accountId;
        }
        return testNotificationSalesforceBearRequest.copy(str, str2, str3, l14);
    }

    /* renamed from: component1, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getClientSecret() {
        return this.clientSecret;
    }

    /* renamed from: component3, reason: from getter */
    public final String getGrantType() {
        return this.grantType;
    }

    /* renamed from: component4, reason: from getter */
    public final Long getAccountId() {
        return this.accountId;
    }

    @NotNull
    public final TestNotificationSalesforceBearRequest copy(String clientId, String clientSecret, String grantType, Long accountId) {
        return new TestNotificationSalesforceBearRequest(clientId, clientSecret, grantType, accountId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TestNotificationSalesforceBearRequest)) {
            return false;
        }
        TestNotificationSalesforceBearRequest testNotificationSalesforceBearRequest = (TestNotificationSalesforceBearRequest) other;
        return Intrinsics.m123810e(this.clientId, testNotificationSalesforceBearRequest.clientId) && Intrinsics.m123810e(this.clientSecret, testNotificationSalesforceBearRequest.clientSecret) && Intrinsics.m123810e(this.grantType, testNotificationSalesforceBearRequest.grantType) && Intrinsics.m123810e(this.accountId, testNotificationSalesforceBearRequest.accountId);
    }

    public final Long getAccountId() {
        return this.accountId;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getClientSecret() {
        return this.clientSecret;
    }

    public final String getGrantType() {
        return this.grantType;
    }

    public int hashCode() {
        String str = this.clientId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.clientSecret;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.grantType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l14 = this.accountId;
        return iHashCode3 + (l14 != null ? l14.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TestNotificationSalesforceBearRequest(clientId=" + this.clientId + ", clientSecret=" + this.clientSecret + ", grantType=" + this.grantType + ", accountId=" + this.accountId + ")";
    }

    public TestNotificationSalesforceBearRequest(String str, String str2, String str3, Long l14) {
        this.clientId = str;
        this.clientSecret = str2;
        this.grantType = str3;
        this.accountId = l14;
    }

    public /* synthetic */ TestNotificationSalesforceBearRequest(String str, String str2, String str3, Long l14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "93fj218ip355p03wmdf74bek" : str, (i14 & 2) != 0 ? "nZACTH7fnq0PtSfPLMvKGQmf" : str2, (i14 & 4) != 0 ? "client_credentials" : str3, (i14 & 8) != 0 ? 534008169L : l14);
    }
}
