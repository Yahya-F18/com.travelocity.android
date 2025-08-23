package b82;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.realtime.Presence;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.hk1;
import md0.nl1;
import md0.ol1;
import org.jetbrains.annotations.NotNull;

/* compiled from: SocialButtonProvider.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0094\u0001\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u0010HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001f\u001a\u0004\b \u0010\u0017R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\u0017\"\u0004\b#\u0010$R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001f\u001a\u0004\b&\u0010\u0017R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001f\u001a\u0004\b%\u0010\u0017\"\u0004\b'\u0010$R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001f\u001a\u0004\b(\u0010\u0017R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001f\u001a\u0004\b*\u0010\u0017\"\u0004\b+\u0010$R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010\u001f\u001a\u0004\b)\u0010\u0017R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001f\u001a\u0004\b,\u0010\u0017R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\"\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b3\u0010\u001f\u001a\u0004\b5\u0010\u0017R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b*\u00106\u001a\u0004\b7\u00108¨\u00069"}, m122960d2 = {"Lb82/p0;", "", "", "nonce", "redirectUri", Presence.GET_CLIENTID, "authorizationCode", "codeVerifier", "state", "Lmd0/hk1;", "loginType", "firstName", "lastName", "Lmd0/ol1;", "socialType", "token", "Lmd0/nl1;", "tokenType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/hk1;Ljava/lang/String;Ljava/lang/String;Lmd0/ol1;Ljava/lang/String;Lmd0/nl1;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/hk1;Ljava/lang/String;Ljava/lang/String;Lmd0/ol1;Ljava/lang/String;Lmd0/nl1;)Lb82/p0;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "i", "b", "j", "setRedirectUri", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "o", "e", PhoneLaunchActivity.TAG, "l", "setState", "g", "Lmd0/hk1;", "h", "()Lmd0/hk1;", "p", "(Lmd0/hk1;)V", "Lmd0/ol1;", "k", "()Lmd0/ol1;", "m", "Lmd0/nl1;", "n", "()Lmd0/nl1;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b82.p0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SocialAuthStateInputs {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String nonce;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public String redirectUri;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String clientId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public String authorizationCode;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String codeVerifier;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public String state;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public hk1 loginType;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String firstName;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String lastName;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final ol1 socialType;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final String token;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final nl1 tokenType;

    public SocialAuthStateInputs() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    /* renamed from: b */
    public static /* synthetic */ SocialAuthStateInputs m27401b(SocialAuthStateInputs socialAuthStateInputs, String str, String str2, String str3, String str4, String str5, String str6, hk1 hk1Var, String str7, String str8, ol1 ol1Var, String str9, nl1 nl1Var, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = socialAuthStateInputs.nonce;
        }
        if ((i14 & 2) != 0) {
            str2 = socialAuthStateInputs.redirectUri;
        }
        if ((i14 & 4) != 0) {
            str3 = socialAuthStateInputs.clientId;
        }
        if ((i14 & 8) != 0) {
            str4 = socialAuthStateInputs.authorizationCode;
        }
        if ((i14 & 16) != 0) {
            str5 = socialAuthStateInputs.codeVerifier;
        }
        if ((i14 & 32) != 0) {
            str6 = socialAuthStateInputs.state;
        }
        if ((i14 & 64) != 0) {
            hk1Var = socialAuthStateInputs.loginType;
        }
        if ((i14 & 128) != 0) {
            str7 = socialAuthStateInputs.firstName;
        }
        if ((i14 & 256) != 0) {
            str8 = socialAuthStateInputs.lastName;
        }
        if ((i14 & 512) != 0) {
            ol1Var = socialAuthStateInputs.socialType;
        }
        if ((i14 & 1024) != 0) {
            str9 = socialAuthStateInputs.token;
        }
        if ((i14 & 2048) != 0) {
            nl1Var = socialAuthStateInputs.tokenType;
        }
        String str10 = str9;
        nl1 nl1Var2 = nl1Var;
        String str11 = str8;
        ol1 ol1Var2 = ol1Var;
        hk1 hk1Var2 = hk1Var;
        String str12 = str7;
        String str13 = str5;
        String str14 = str6;
        return socialAuthStateInputs.m27402a(str, str2, str3, str4, str13, str14, hk1Var2, str12, str11, ol1Var2, str10, nl1Var2);
    }

    @NotNull
    /* renamed from: a */
    public final SocialAuthStateInputs m27402a(String nonce, String redirectUri, String clientId, String authorizationCode, String codeVerifier, String state, @NotNull hk1 loginType, @NotNull String firstName, @NotNull String lastName, @NotNull ol1 socialType, @NotNull String token, @NotNull nl1 tokenType) {
        Intrinsics.checkNotNullParameter(loginType, "loginType");
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(socialType, "socialType");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(tokenType, "tokenType");
        return new SocialAuthStateInputs(nonce, redirectUri, clientId, authorizationCode, codeVerifier, state, loginType, firstName, lastName, socialType, token, tokenType);
    }

    /* renamed from: c, reason: from getter */
    public final String getAuthorizationCode() {
        return this.authorizationCode;
    }

    /* renamed from: d, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* renamed from: e, reason: from getter */
    public final String getCodeVerifier() {
        return this.codeVerifier;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialAuthStateInputs)) {
            return false;
        }
        SocialAuthStateInputs socialAuthStateInputs = (SocialAuthStateInputs) other;
        return Intrinsics.m123810e(this.nonce, socialAuthStateInputs.nonce) && Intrinsics.m123810e(this.redirectUri, socialAuthStateInputs.redirectUri) && Intrinsics.m123810e(this.clientId, socialAuthStateInputs.clientId) && Intrinsics.m123810e(this.authorizationCode, socialAuthStateInputs.authorizationCode) && Intrinsics.m123810e(this.codeVerifier, socialAuthStateInputs.codeVerifier) && Intrinsics.m123810e(this.state, socialAuthStateInputs.state) && this.loginType == socialAuthStateInputs.loginType && Intrinsics.m123810e(this.firstName, socialAuthStateInputs.firstName) && Intrinsics.m123810e(this.lastName, socialAuthStateInputs.lastName) && this.socialType == socialAuthStateInputs.socialType && Intrinsics.m123810e(this.token, socialAuthStateInputs.token) && this.tokenType == socialAuthStateInputs.tokenType;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final hk1 getLoginType() {
        return this.loginType;
    }

    public int hashCode() {
        String str = this.nonce;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.redirectUri;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.clientId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.authorizationCode;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.codeVerifier;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.state;
        return ((((((((((((iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.loginType.hashCode()) * 31) + this.firstName.hashCode()) * 31) + this.lastName.hashCode()) * 31) + this.socialType.hashCode()) * 31) + this.token.hashCode()) * 31) + this.tokenType.hashCode();
    }

    /* renamed from: i, reason: from getter */
    public final String getNonce() {
        return this.nonce;
    }

    /* renamed from: j, reason: from getter */
    public final String getRedirectUri() {
        return this.redirectUri;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final ol1 getSocialType() {
        return this.socialType;
    }

    /* renamed from: l, reason: from getter */
    public final String getState() {
        return this.state;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final nl1 getTokenType() {
        return this.tokenType;
    }

    /* renamed from: o */
    public final void m27415o(String str) {
        this.authorizationCode = str;
    }

    /* renamed from: p */
    public final void m27416p(@NotNull hk1 hk1Var) {
        Intrinsics.checkNotNullParameter(hk1Var, "<set-?>");
        this.loginType = hk1Var;
    }

    @NotNull
    public String toString() {
        return "SocialAuthStateInputs(nonce=" + this.nonce + ", redirectUri=" + this.redirectUri + ", clientId=" + this.clientId + ", authorizationCode=" + this.authorizationCode + ", codeVerifier=" + this.codeVerifier + ", state=" + this.state + ", loginType=" + this.loginType + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", socialType=" + this.socialType + ", token=" + this.token + ", tokenType=" + this.tokenType + ")";
    }

    public SocialAuthStateInputs(String str, String str2, String str3, String str4, String str5, String str6, @NotNull hk1 loginType, @NotNull String firstName, @NotNull String lastName, @NotNull ol1 socialType, @NotNull String token, @NotNull nl1 tokenType) {
        Intrinsics.checkNotNullParameter(loginType, "loginType");
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(socialType, "socialType");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(tokenType, "tokenType");
        this.nonce = str;
        this.redirectUri = str2;
        this.clientId = str3;
        this.authorizationCode = str4;
        this.codeVerifier = str5;
        this.state = str6;
        this.loginType = loginType;
        this.firstName = firstName;
        this.lastName = lastName;
        this.socialType = socialType;
        this.token = token;
        this.tokenType = tokenType;
    }

    public /* synthetic */ SocialAuthStateInputs(String str, String str2, String str3, String str4, String str5, String str6, hk1 hk1Var, String str7, String str8, ol1 ol1Var, String str9, nl1 nl1Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4, (i14 & 16) != 0 ? null : str5, (i14 & 32) != 0 ? null : str6, (i14 & 64) != 0 ? hk1.f192324j : hk1Var, (i14 & 128) != 0 ? "" : str7, (i14 & 256) != 0 ? "" : str8, (i14 & 512) != 0 ? ol1.f197119i : ol1Var, (i14 & 1024) != 0 ? "" : str9, (i14 & 2048) != 0 ? nl1.f196442i : nl1Var);
    }
}
