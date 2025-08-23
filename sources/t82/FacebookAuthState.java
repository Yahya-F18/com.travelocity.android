package t82;

import b82.SocialAuthStateInputs;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.facebook.AccessToken;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FacebookAuthProvider.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ>\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"¨\u0006#"}, m122960d2 = {"Lt82/d;", "", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Lcom/facebook/AccessToken;", "accessToken", "Lb82/p0;", "facebookAuth", "Lt82/j;", "error", "<init>", "(Ljava/lang/String;Lcom/facebook/AccessToken;Lb82/p0;Lt82/j;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lcom/facebook/AccessToken;Lb82/p0;Lt82/j;)Lt82/d;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", "Lcom/facebook/AccessToken;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lcom/facebook/AccessToken;", "Lb82/p0;", "e", "()Lb82/p0;", "d", "Lt82/j;", "()Lt82/j;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t82.d, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FacebookAuthState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String identifier;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final AccessToken accessToken;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final SocialAuthStateInputs facebookAuth;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final SocialError error;

    public FacebookAuthState(@NotNull String identifier, AccessToken accessToken, SocialAuthStateInputs socialAuthStateInputs, SocialError socialError) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        this.identifier = identifier;
        this.accessToken = accessToken;
        this.facebookAuth = socialAuthStateInputs;
        this.error = socialError;
    }

    /* renamed from: b */
    public static /* synthetic */ FacebookAuthState m224371b(FacebookAuthState facebookAuthState, String str, AccessToken accessToken, SocialAuthStateInputs socialAuthStateInputs, SocialError socialError, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = facebookAuthState.identifier;
        }
        if ((i14 & 2) != 0) {
            accessToken = facebookAuthState.accessToken;
        }
        if ((i14 & 4) != 0) {
            socialAuthStateInputs = facebookAuthState.facebookAuth;
        }
        if ((i14 & 8) != 0) {
            socialError = facebookAuthState.error;
        }
        return facebookAuthState.m224372a(str, accessToken, socialAuthStateInputs, socialError);
    }

    @NotNull
    /* renamed from: a */
    public final FacebookAuthState m224372a(@NotNull String identifier, AccessToken accessToken, SocialAuthStateInputs facebookAuth, SocialError error) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        return new FacebookAuthState(identifier, accessToken, facebookAuth, error);
    }

    /* renamed from: c, reason: from getter */
    public final AccessToken getAccessToken() {
        return this.accessToken;
    }

    /* renamed from: d, reason: from getter */
    public final SocialError getError() {
        return this.error;
    }

    /* renamed from: e, reason: from getter */
    public final SocialAuthStateInputs getFacebookAuth() {
        return this.facebookAuth;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacebookAuthState)) {
            return false;
        }
        FacebookAuthState facebookAuthState = (FacebookAuthState) other;
        return Intrinsics.m123810e(this.identifier, facebookAuthState.identifier) && Intrinsics.m123810e(this.accessToken, facebookAuthState.accessToken) && Intrinsics.m123810e(this.facebookAuth, facebookAuthState.facebookAuth) && Intrinsics.m123810e(this.error, facebookAuthState.error);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    public int hashCode() {
        int iHashCode = this.identifier.hashCode() * 31;
        AccessToken accessToken = this.accessToken;
        int iHashCode2 = (iHashCode + (accessToken == null ? 0 : accessToken.hashCode())) * 31;
        SocialAuthStateInputs socialAuthStateInputs = this.facebookAuth;
        int iHashCode3 = (iHashCode2 + (socialAuthStateInputs == null ? 0 : socialAuthStateInputs.hashCode())) * 31;
        SocialError socialError = this.error;
        return iHashCode3 + (socialError != null ? socialError.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FacebookAuthState(identifier=" + this.identifier + ", accessToken=" + this.accessToken + ", facebookAuth=" + this.facebookAuth + ", error=" + this.error + ")";
    }

    public /* synthetic */ FacebookAuthState(String str, AccessToken accessToken, SocialAuthStateInputs socialAuthStateInputs, SocialError socialError, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : accessToken, (i14 & 4) != 0 ? null : socialAuthStateInputs, (i14 & 8) != 0 ? null : socialError);
    }
}
