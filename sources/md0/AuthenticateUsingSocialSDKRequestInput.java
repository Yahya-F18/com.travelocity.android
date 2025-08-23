package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: AuthenticateUsingSocialSDKRequestInput.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0002\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R%\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001d\u0010\u001cR\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001e\u0010\u001cR\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b\u001f\u0010\u001cR\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b \u0010\u001cR\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b!\u0010\u001cR\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001b\u001a\u0004\b\"\u0010\u001c¨\u0006#"}, m122960d2 = {"Lmd0/hm;", "", "Lma/w0;", "", "Lmd0/yh1;", "atoInputs", "", "firstName", "lastName", "nonce", "Lmd0/ol1;", "socialType", "token", "Lmd0/nl1;", "tokenType", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "g", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.hm, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class AuthenticateUsingSocialSDKRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<IdentityAccountTakeOverInput>> atoInputs;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> firstName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> lastName;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> nonce;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ol1> socialType;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> token;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<nl1> tokenType;

    public AuthenticateUsingSocialSDKRequestInput() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<List<IdentityAccountTakeOverInput>> m151127a() {
        return this.atoInputs;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m151128b() {
        return this.firstName;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m151129c() {
        return this.lastName;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m151130d() {
        return this.nonce;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<ol1> m151131e() {
        return this.socialType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthenticateUsingSocialSDKRequestInput)) {
            return false;
        }
        AuthenticateUsingSocialSDKRequestInput authenticateUsingSocialSDKRequestInput = (AuthenticateUsingSocialSDKRequestInput) other;
        return Intrinsics.m123810e(this.atoInputs, authenticateUsingSocialSDKRequestInput.atoInputs) && Intrinsics.m123810e(this.firstName, authenticateUsingSocialSDKRequestInput.firstName) && Intrinsics.m123810e(this.lastName, authenticateUsingSocialSDKRequestInput.lastName) && Intrinsics.m123810e(this.nonce, authenticateUsingSocialSDKRequestInput.nonce) && Intrinsics.m123810e(this.socialType, authenticateUsingSocialSDKRequestInput.socialType) && Intrinsics.m123810e(this.token, authenticateUsingSocialSDKRequestInput.token) && Intrinsics.m123810e(this.tokenType, authenticateUsingSocialSDKRequestInput.tokenType);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<String> m151132f() {
        return this.token;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<nl1> m151133g() {
        return this.tokenType;
    }

    public int hashCode() {
        return (((((((((((this.atoInputs.hashCode() * 31) + this.firstName.hashCode()) * 31) + this.lastName.hashCode()) * 31) + this.nonce.hashCode()) * 31) + this.socialType.hashCode()) * 31) + this.token.hashCode()) * 31) + this.tokenType.hashCode();
    }

    @NotNull
    public String toString() {
        return "AuthenticateUsingSocialSDKRequestInput(atoInputs=" + this.atoInputs + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", nonce=" + this.nonce + ", socialType=" + this.socialType + ", token=" + this.token + ", tokenType=" + this.tokenType + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AuthenticateUsingSocialSDKRequestInput(@NotNull AbstractC46506w0<? extends List<IdentityAccountTakeOverInput>> atoInputs, @NotNull AbstractC46506w0<String> firstName, @NotNull AbstractC46506w0<String> lastName, @NotNull AbstractC46506w0<String> nonce, @NotNull AbstractC46506w0<? extends ol1> socialType, @NotNull AbstractC46506w0<String> token, @NotNull AbstractC46506w0<? extends nl1> tokenType) {
        Intrinsics.checkNotNullParameter(atoInputs, "atoInputs");
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(socialType, "socialType");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(tokenType, "tokenType");
        this.atoInputs = atoInputs;
        this.firstName = firstName;
        this.lastName = lastName;
        this.nonce = nonce;
        this.socialType = socialType;
        this.token = token;
        this.tokenType = tokenType;
    }

    public /* synthetic */ AuthenticateUsingSocialSDKRequestInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w07);
    }
}
