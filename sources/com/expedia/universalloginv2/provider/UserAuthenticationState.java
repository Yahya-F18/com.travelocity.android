package com.expedia.universalloginv2.provider;

import com.google.android.gms.common.Scopes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p251fw.IdentityLoyaltyMembershipInfo;
import p251fw.IdentityProfile;

/* compiled from: UserAuthenticationState.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/universalloginv2/provider/UserAuthenticationState;", "", "<init>", "()V", "AuthenticateUser", "SignOut", "Lcom/expedia/universalloginv2/provider/UserAuthenticationState$AuthenticateUser;", "Lcom/expedia/universalloginv2/provider/UserAuthenticationState$SignOut;", "universalloginv2_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class UserAuthenticationState {
    public static final int $stable = 0;

    /* compiled from: UserAuthenticationState.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JL\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\"R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b#\u0010\r\"\u0004\b$\u0010\"R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b%\u0010\r\"\u0004\b&\u0010\"R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010'\u001a\u0004\b(\u0010\u0011\"\u0004\b)\u0010*R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010+\u001a\u0004\b,\u0010\u0013\"\u0004\b-\u0010.¨\u0006/"}, m122960d2 = {"Lcom/expedia/universalloginv2/provider/UserAuthenticationState$AuthenticateUser;", "Lcom/expedia/universalloginv2/provider/UserAuthenticationState;", "", "successType", "loginScenarioType", "destinationUri", "Lfw/u4;", Scopes.PROFILE, "Lfw/x3;", "membershipInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfw/u4;Lfw/x3;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lfw/u4;", "component5", "()Lfw/x3;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfw/u4;Lfw/x3;)Lcom/expedia/universalloginv2/provider/UserAuthenticationState$AuthenticateUser;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSuccessType", "setSuccessType", "(Ljava/lang/String;)V", "getLoginScenarioType", "setLoginScenarioType", "getDestinationUri", "setDestinationUri", "Lfw/u4;", "getProfile", "setProfile", "(Lfw/u4;)V", "Lfw/x3;", "getMembershipInfo", "setMembershipInfo", "(Lfw/x3;)V", "universalloginv2_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class AuthenticateUser extends UserAuthenticationState {
        public static final int $stable = 8;
        private String destinationUri;
        private String loginScenarioType;
        private IdentityLoyaltyMembershipInfo membershipInfo;
        private IdentityProfile profile;
        private String successType;

        public AuthenticateUser() {
            this(null, null, null, null, null, 31, null);
        }

        public static /* synthetic */ AuthenticateUser copy$default(AuthenticateUser authenticateUser, String str, String str2, String str3, IdentityProfile c28339u4, IdentityLoyaltyMembershipInfo c28371x3, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = authenticateUser.successType;
            }
            if ((i14 & 2) != 0) {
                str2 = authenticateUser.loginScenarioType;
            }
            if ((i14 & 4) != 0) {
                str3 = authenticateUser.destinationUri;
            }
            if ((i14 & 8) != 0) {
                c28339u4 = authenticateUser.profile;
            }
            if ((i14 & 16) != 0) {
                c28371x3 = authenticateUser.membershipInfo;
            }
            IdentityLoyaltyMembershipInfo c28371x32 = c28371x3;
            String str4 = str3;
            return authenticateUser.copy(str, str2, str4, c28339u4, c28371x32);
        }

        /* renamed from: component1, reason: from getter */
        public final String getSuccessType() {
            return this.successType;
        }

        /* renamed from: component2, reason: from getter */
        public final String getLoginScenarioType() {
            return this.loginScenarioType;
        }

        /* renamed from: component3, reason: from getter */
        public final String getDestinationUri() {
            return this.destinationUri;
        }

        /* renamed from: component4, reason: from getter */
        public final IdentityProfile getProfile() {
            return this.profile;
        }

        /* renamed from: component5, reason: from getter */
        public final IdentityLoyaltyMembershipInfo getMembershipInfo() {
            return this.membershipInfo;
        }

        @NotNull
        public final AuthenticateUser copy(String successType, String loginScenarioType, String destinationUri, IdentityProfile profile, IdentityLoyaltyMembershipInfo membershipInfo) {
            return new AuthenticateUser(successType, loginScenarioType, destinationUri, profile, membershipInfo);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AuthenticateUser)) {
                return false;
            }
            AuthenticateUser authenticateUser = (AuthenticateUser) other;
            return Intrinsics.m123810e(this.successType, authenticateUser.successType) && Intrinsics.m123810e(this.loginScenarioType, authenticateUser.loginScenarioType) && Intrinsics.m123810e(this.destinationUri, authenticateUser.destinationUri) && Intrinsics.m123810e(this.profile, authenticateUser.profile) && Intrinsics.m123810e(this.membershipInfo, authenticateUser.membershipInfo);
        }

        public final String getDestinationUri() {
            return this.destinationUri;
        }

        public final String getLoginScenarioType() {
            return this.loginScenarioType;
        }

        public final IdentityLoyaltyMembershipInfo getMembershipInfo() {
            return this.membershipInfo;
        }

        public final IdentityProfile getProfile() {
            return this.profile;
        }

        public final String getSuccessType() {
            return this.successType;
        }

        public int hashCode() {
            String str = this.successType;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.loginScenarioType;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.destinationUri;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            IdentityProfile c28339u4 = this.profile;
            int iHashCode4 = (iHashCode3 + (c28339u4 == null ? 0 : c28339u4.hashCode())) * 31;
            IdentityLoyaltyMembershipInfo c28371x3 = this.membershipInfo;
            return iHashCode4 + (c28371x3 != null ? c28371x3.hashCode() : 0);
        }

        public final void setDestinationUri(String str) {
            this.destinationUri = str;
        }

        public final void setLoginScenarioType(String str) {
            this.loginScenarioType = str;
        }

        public final void setMembershipInfo(IdentityLoyaltyMembershipInfo c28371x3) {
            this.membershipInfo = c28371x3;
        }

        public final void setProfile(IdentityProfile c28339u4) {
            this.profile = c28339u4;
        }

        public final void setSuccessType(String str) {
            this.successType = str;
        }

        @NotNull
        public String toString() {
            return "AuthenticateUser(successType=" + this.successType + ", loginScenarioType=" + this.loginScenarioType + ", destinationUri=" + this.destinationUri + ", profile=" + this.profile + ", membershipInfo=" + this.membershipInfo + ")";
        }

        public /* synthetic */ AuthenticateUser(String str, String str2, String str3, IdentityProfile c28339u4, IdentityLoyaltyMembershipInfo c28371x3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : c28339u4, (i14 & 16) != 0 ? null : c28371x3);
        }

        public AuthenticateUser(String str, String str2, String str3, IdentityProfile c28339u4, IdentityLoyaltyMembershipInfo c28371x3) {
            super(null);
            this.successType = str;
            this.loginScenarioType = str2;
            this.destinationUri = str3;
            this.profile = c28339u4;
            this.membershipInfo = c28371x3;
        }
    }

    /* compiled from: UserAuthenticationState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/universalloginv2/provider/UserAuthenticationState$SignOut;", "Lcom/expedia/universalloginv2/provider/UserAuthenticationState;", "<init>", "()V", "universalloginv2_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class SignOut extends UserAuthenticationState {
        public static final int $stable = 0;

        @NotNull
        public static final SignOut INSTANCE = new SignOut();

        private SignOut() {
            super(null);
        }
    }

    public /* synthetic */ UserAuthenticationState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private UserAuthenticationState() {
    }
}
