package io.branch.referral;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReferringUrlUtility.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0017\u0010\u0018R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u000e\"\u0004\b\u001b\u0010\u0018R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0019\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010&\u001a\u0004\b\u001c\u0010'\"\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Lio/branch/referral/q;", "", "", "name", "value", "Ljava/util/Date;", "timestamp", "", "isDeepLink", "", "validityWindow", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;ZJ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "g", "(Ljava/lang/String;)V", "b", "d", "j", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/Date;", "()Ljava/util/Date;", "h", "(Ljava/util/Date;)V", "Z", "e", "()Z", PhoneLaunchActivity.TAG, "(Z)V", "J", "()J", "i", "(J)V", "Branch-SDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: io.branch.referral.q, reason: from toString */
/* loaded from: classes11.dex */
public final /* data */ class BranchUrlQueryParameter {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public String name;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public String value;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public Date timestamp;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public boolean isDeepLink;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public long validityWindow;

    public BranchUrlQueryParameter() {
        this(null, null, null, false, 0L, 31, null);
    }

    /* renamed from: a, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: b, reason: from getter */
    public final Date getTimestamp() {
        return this.timestamp;
    }

    /* renamed from: c, reason: from getter */
    public final long getValidityWindow() {
        return this.validityWindow;
    }

    /* renamed from: d, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsDeepLink() {
        return this.isDeepLink;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BranchUrlQueryParameter)) {
            return false;
        }
        BranchUrlQueryParameter branchUrlQueryParameter = (BranchUrlQueryParameter) other;
        return Intrinsics.m123810e(this.name, branchUrlQueryParameter.name) && Intrinsics.m123810e(this.value, branchUrlQueryParameter.value) && Intrinsics.m123810e(this.timestamp, branchUrlQueryParameter.timestamp) && this.isDeepLink == branchUrlQueryParameter.isDeepLink && this.validityWindow == branchUrlQueryParameter.validityWindow;
    }

    /* renamed from: f */
    public final void m105213f(boolean z14) {
        this.isDeepLink = z14;
    }

    /* renamed from: g */
    public final void m105214g(String str) {
        this.name = str;
    }

    /* renamed from: h */
    public final void m105215h(Date date) {
        this.timestamp = date;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.value;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Date date = this.timestamp;
        int iHashCode3 = (iHashCode2 + (date != null ? date.hashCode() : 0)) * 31;
        boolean z14 = this.isDeepLink;
        int i14 = z14;
        if (z14 != 0) {
            i14 = 1;
        }
        return ((iHashCode3 + i14) * 31) + Long.hashCode(this.validityWindow);
    }

    /* renamed from: i */
    public final void m105216i(long j14) {
        this.validityWindow = j14;
    }

    /* renamed from: j */
    public final void m105217j(String str) {
        this.value = str;
    }

    @NotNull
    public String toString() {
        return "BranchUrlQueryParameter(name=" + this.name + ", value=" + this.value + ", timestamp=" + this.timestamp + ", isDeepLink=" + this.isDeepLink + ", validityWindow=" + this.validityWindow + ')';
    }

    public BranchUrlQueryParameter(String str, String str2, Date date, boolean z14, long j14) {
        this.name = str;
        this.value = str2;
        this.timestamp = date;
        this.isDeepLink = z14;
        this.validityWindow = j14;
    }

    public /* synthetic */ BranchUrlQueryParameter(String str, String str2, Date date, boolean z14, long j14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : date, (i14 & 8) != 0 ? false : z14, (i14 & 16) != 0 ? 0L : j14);
    }
}
