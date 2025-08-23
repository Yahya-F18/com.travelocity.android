package t03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.Scopes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ULRefreshResult.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0014\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lt03/r;", "", "Lt03/q;", "refreshAction", "Lt03/p;", Scopes.PROFILE, "Lt03/l;", "membershipInfo", "<init>", "(Lt03/q;Lt03/p;Lt03/l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lt03/q;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lt03/q;", "b", "Lt03/p;", "()Lt03/p;", "Lt03/l;", "()Lt03/l;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: t03.r, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class ULRefreshResult {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC71315q refreshAction;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ULProfile profile;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ULLoyaltyMembershipInfo membershipInfo;

    public ULRefreshResult(@NotNull EnumC71315q refreshAction, ULProfile uLProfile, ULLoyaltyMembershipInfo uLLoyaltyMembershipInfo) {
        Intrinsics.checkNotNullParameter(refreshAction, "refreshAction");
        this.refreshAction = refreshAction;
        this.profile = uLProfile;
        this.membershipInfo = uLLoyaltyMembershipInfo;
    }

    /* renamed from: a, reason: from getter */
    public final ULLoyaltyMembershipInfo getMembershipInfo() {
        return this.membershipInfo;
    }

    /* renamed from: b, reason: from getter */
    public final ULProfile getProfile() {
        return this.profile;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC71315q getRefreshAction() {
        return this.refreshAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ULRefreshResult)) {
            return false;
        }
        ULRefreshResult uLRefreshResult = (ULRefreshResult) other;
        return this.refreshAction == uLRefreshResult.refreshAction && Intrinsics.m123810e(this.profile, uLRefreshResult.profile) && Intrinsics.m123810e(this.membershipInfo, uLRefreshResult.membershipInfo);
    }

    public int hashCode() {
        int iHashCode = this.refreshAction.hashCode() * 31;
        ULProfile uLProfile = this.profile;
        int iHashCode2 = (iHashCode + (uLProfile == null ? 0 : uLProfile.hashCode())) * 31;
        ULLoyaltyMembershipInfo uLLoyaltyMembershipInfo = this.membershipInfo;
        return iHashCode2 + (uLLoyaltyMembershipInfo != null ? uLLoyaltyMembershipInfo.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ULRefreshResult(refreshAction=" + this.refreshAction + ", profile=" + this.profile + ", membershipInfo=" + this.membershipInfo + ")";
    }
}
