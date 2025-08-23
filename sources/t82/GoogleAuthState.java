package t82;

import b82.SocialAuthStateInputs;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GoogleAuthProvider.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ2\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lt82/f;", "", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Lb82/p0;", "googleAuth", "Lt82/j;", "error", "<init>", "(Ljava/lang/String;Lb82/p0;Lt82/j;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lb82/p0;Lt82/j;)Lt82/f;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "e", "b", "Lb82/p0;", "d", "()Lb82/p0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lt82/j;", "()Lt82/j;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t82.f, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class GoogleAuthState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String identifier;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final SocialAuthStateInputs googleAuth;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final SocialError error;

    public GoogleAuthState(@NotNull String identifier, SocialAuthStateInputs socialAuthStateInputs, SocialError socialError) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        this.identifier = identifier;
        this.googleAuth = socialAuthStateInputs;
        this.error = socialError;
    }

    /* renamed from: b */
    public static /* synthetic */ GoogleAuthState m224382b(GoogleAuthState googleAuthState, String str, SocialAuthStateInputs socialAuthStateInputs, SocialError socialError, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = googleAuthState.identifier;
        }
        if ((i14 & 2) != 0) {
            socialAuthStateInputs = googleAuthState.googleAuth;
        }
        if ((i14 & 4) != 0) {
            socialError = googleAuthState.error;
        }
        return googleAuthState.m224383a(str, socialAuthStateInputs, socialError);
    }

    @NotNull
    /* renamed from: a */
    public final GoogleAuthState m224383a(@NotNull String identifier, SocialAuthStateInputs googleAuth, SocialError error) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        return new GoogleAuthState(identifier, googleAuth, error);
    }

    /* renamed from: c, reason: from getter */
    public final SocialError getError() {
        return this.error;
    }

    /* renamed from: d, reason: from getter */
    public final SocialAuthStateInputs getGoogleAuth() {
        return this.googleAuth;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GoogleAuthState)) {
            return false;
        }
        GoogleAuthState googleAuthState = (GoogleAuthState) other;
        return Intrinsics.m123810e(this.identifier, googleAuthState.identifier) && Intrinsics.m123810e(this.googleAuth, googleAuthState.googleAuth) && Intrinsics.m123810e(this.error, googleAuthState.error);
    }

    public int hashCode() {
        int iHashCode = this.identifier.hashCode() * 31;
        SocialAuthStateInputs socialAuthStateInputs = this.googleAuth;
        int iHashCode2 = (iHashCode + (socialAuthStateInputs == null ? 0 : socialAuthStateInputs.hashCode())) * 31;
        SocialError socialError = this.error;
        return iHashCode2 + (socialError != null ? socialError.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GoogleAuthState(identifier=" + this.identifier + ", googleAuth=" + this.googleAuth + ", error=" + this.error + ")";
    }

    public /* synthetic */ GoogleAuthState(String str, SocialAuthStateInputs socialAuthStateInputs, SocialError socialError, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : socialAuthStateInputs, (i14 & 4) != 0 ? null : socialError);
    }
}
