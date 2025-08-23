package f13;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FacebookAccount.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0012\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lf13/a;", "", "", "email", "firstName", "lastName", "accessToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getEmail", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "social_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: f13.a, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class FacebookAccount {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String email;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String firstName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String lastName;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessToken;

    public FacebookAccount(@NotNull String email, @NotNull String firstName, @NotNull String lastName, @NotNull String accessToken) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.accessToken = accessToken;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacebookAccount)) {
            return false;
        }
        FacebookAccount facebookAccount = (FacebookAccount) other;
        return Intrinsics.m123810e(this.email, facebookAccount.email) && Intrinsics.m123810e(this.firstName, facebookAccount.firstName) && Intrinsics.m123810e(this.lastName, facebookAccount.lastName) && Intrinsics.m123810e(this.accessToken, facebookAccount.accessToken);
    }

    public int hashCode() {
        return (((((this.email.hashCode() * 31) + this.firstName.hashCode()) * 31) + this.lastName.hashCode()) * 31) + this.accessToken.hashCode();
    }

    @NotNull
    public String toString() {
        return "FacebookAccount(email=" + this.email + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", accessToken=" + this.accessToken + ")";
    }
}
