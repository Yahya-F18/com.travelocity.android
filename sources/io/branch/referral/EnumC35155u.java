package io.branch.referral;

import com.expedia.bookings.utils.BranchConstants;

/* compiled from: Defines.java */
/* renamed from: io.branch.referral.u */
/* loaded from: classes11.dex */
public enum EnumC35155u {
    BranchData("branch_data"),
    ForceNewBranchSession(BranchConstants.BRANCH_FORCE_NEW_SESSION),
    BranchLinkUsed("branch_used"),
    BranchURI("branch"),
    AutoDeepLinked("io.branch.sdk.auto_linked");


    /* renamed from: d */
    public final String f133890d;

    EnumC35155u(String str) {
        this.f133890d = str;
    }

    /* renamed from: b */
    public String m105229b() {
        return this.f133890d;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f133890d;
    }
}
