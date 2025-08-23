package com.expedia.analytics.legacy.branch.data;

import com.expedia.bookings.utils.BranchConstants;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BranchSessionData.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012(\b\u0002\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J)\u0010\u0018\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\bHÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jm\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052(\b\u0002\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0010R1\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000f¨\u0006\""}, m122960d2 = {"Lcom/expedia/analytics/legacy/branch/data/BranchSessionInitResponseData;", "", "canonicalURL", "", "isBranchLinkClicked", "", "cgpMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "customerPlacement", "forceBucket", BranchConstants.ABOV, "<init>", "(Ljava/lang/String;ZLjava/util/HashMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCanonicalURL", "()Ljava/lang/String;", "()Z", "getCgpMap", "()Ljava/util/HashMap;", "getCustomerPlacement", "getForceBucket", "getAbov", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class BranchSessionInitResponseData {
    private final String abov;
    private final String canonicalURL;
    private final HashMap<String, String> cgpMap;
    private final String customerPlacement;
    private final String forceBucket;
    private final boolean isBranchLinkClicked;

    public BranchSessionInitResponseData(String str, boolean z14, HashMap<String, String> map, String str2, String str3, String str4) {
        this.canonicalURL = str;
        this.isBranchLinkClicked = z14;
        this.cgpMap = map;
        this.customerPlacement = str2;
        this.forceBucket = str3;
        this.abov = str4;
    }

    public static /* synthetic */ BranchSessionInitResponseData copy$default(BranchSessionInitResponseData branchSessionInitResponseData, String str, boolean z14, HashMap map, String str2, String str3, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = branchSessionInitResponseData.canonicalURL;
        }
        if ((i14 & 2) != 0) {
            z14 = branchSessionInitResponseData.isBranchLinkClicked;
        }
        if ((i14 & 4) != 0) {
            map = branchSessionInitResponseData.cgpMap;
        }
        if ((i14 & 8) != 0) {
            str2 = branchSessionInitResponseData.customerPlacement;
        }
        if ((i14 & 16) != 0) {
            str3 = branchSessionInitResponseData.forceBucket;
        }
        if ((i14 & 32) != 0) {
            str4 = branchSessionInitResponseData.abov;
        }
        String str5 = str3;
        String str6 = str4;
        return branchSessionInitResponseData.copy(str, z14, map, str2, str5, str6);
    }

    /* renamed from: component1, reason: from getter */
    public final String getCanonicalURL() {
        return this.canonicalURL;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsBranchLinkClicked() {
        return this.isBranchLinkClicked;
    }

    public final HashMap<String, String> component3() {
        return this.cgpMap;
    }

    /* renamed from: component4, reason: from getter */
    public final String getCustomerPlacement() {
        return this.customerPlacement;
    }

    /* renamed from: component5, reason: from getter */
    public final String getForceBucket() {
        return this.forceBucket;
    }

    /* renamed from: component6, reason: from getter */
    public final String getAbov() {
        return this.abov;
    }

    @NotNull
    public final BranchSessionInitResponseData copy(String canonicalURL, boolean isBranchLinkClicked, HashMap<String, String> cgpMap, String customerPlacement, String forceBucket, String abov) {
        return new BranchSessionInitResponseData(canonicalURL, isBranchLinkClicked, cgpMap, customerPlacement, forceBucket, abov);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BranchSessionInitResponseData)) {
            return false;
        }
        BranchSessionInitResponseData branchSessionInitResponseData = (BranchSessionInitResponseData) other;
        return Intrinsics.m123810e(this.canonicalURL, branchSessionInitResponseData.canonicalURL) && this.isBranchLinkClicked == branchSessionInitResponseData.isBranchLinkClicked && Intrinsics.m123810e(this.cgpMap, branchSessionInitResponseData.cgpMap) && Intrinsics.m123810e(this.customerPlacement, branchSessionInitResponseData.customerPlacement) && Intrinsics.m123810e(this.forceBucket, branchSessionInitResponseData.forceBucket) && Intrinsics.m123810e(this.abov, branchSessionInitResponseData.abov);
    }

    public final String getAbov() {
        return this.abov;
    }

    public final String getCanonicalURL() {
        return this.canonicalURL;
    }

    public final HashMap<String, String> getCgpMap() {
        return this.cgpMap;
    }

    public final String getCustomerPlacement() {
        return this.customerPlacement;
    }

    public final String getForceBucket() {
        return this.forceBucket;
    }

    public int hashCode() {
        String str = this.canonicalURL;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.isBranchLinkClicked)) * 31;
        HashMap<String, String> map = this.cgpMap;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        String str2 = this.customerPlacement;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.forceBucket;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.abov;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final boolean isBranchLinkClicked() {
        return this.isBranchLinkClicked;
    }

    @NotNull
    public String toString() {
        return "BranchSessionInitResponseData(canonicalURL=" + this.canonicalURL + ", isBranchLinkClicked=" + this.isBranchLinkClicked + ", cgpMap=" + this.cgpMap + ", customerPlacement=" + this.customerPlacement + ", forceBucket=" + this.forceBucket + ", abov=" + this.abov + ")";
    }

    public /* synthetic */ BranchSessionInitResponseData(String str, boolean z14, HashMap map, String str2, String str3, String str4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z14, (i14 & 4) != 0 ? null : map, (i14 & 8) != 0 ? null : str2, (i14 & 16) != 0 ? null : str3, (i14 & 32) != 0 ? null : str4);
    }
}
