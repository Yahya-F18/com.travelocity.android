package x03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: IdentitySocialInput.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lx03/b2;", "", "", "nonce", "Lx03/f2;", "socialType", "token", "Lx03/e2;", "tokenType", "<init>", "(Ljava/lang/String;Lx03/f2;Ljava/lang/String;Lx03/e2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lx03/f2;", "()Lx03/f2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lx03/e2;", "()Lx03/e2;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: x03.b2, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class IdentitySocialInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String nonce;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC81292f2 socialType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String token;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC81287e2 tokenType;

    public IdentitySocialInput(@NotNull String nonce, @NotNull EnumC81292f2 socialType, @NotNull String token, @NotNull EnumC81287e2 tokenType) {
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(socialType, "socialType");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(tokenType, "tokenType");
        this.nonce = nonce;
        this.socialType = socialType;
        this.token = token;
        this.tokenType = tokenType;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getNonce() {
        return this.nonce;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC81292f2 getSocialType() {
        return this.socialType;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final EnumC81287e2 getTokenType() {
        return this.tokenType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentitySocialInput)) {
            return false;
        }
        IdentitySocialInput identitySocialInput = (IdentitySocialInput) other;
        return Intrinsics.m123810e(this.nonce, identitySocialInput.nonce) && this.socialType == identitySocialInput.socialType && Intrinsics.m123810e(this.token, identitySocialInput.token) && this.tokenType == identitySocialInput.tokenType;
    }

    public int hashCode() {
        return (((((this.nonce.hashCode() * 31) + this.socialType.hashCode()) * 31) + this.token.hashCode()) * 31) + this.tokenType.hashCode();
    }

    @NotNull
    public String toString() {
        return "IdentitySocialInput(nonce=" + this.nonce + ", socialType=" + this.socialType + ", token=" + this.token + ", tokenType=" + this.tokenType + ")";
    }
}
