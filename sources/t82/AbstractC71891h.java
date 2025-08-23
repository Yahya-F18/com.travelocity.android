package t82;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ODPSAuthProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m122960d2 = {"Lt82/h;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lt82/h$a;", "Lt82/h$b;", "Lt82/h$c;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t82.h */
/* loaded from: classes19.dex */
public abstract class AbstractC71891h {

    /* compiled from: ODPSAuthProvider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lt82/h$a;", "Lt82/h;", "<init>", "()V", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t82.h$a */
    public static final class a extends AbstractC71891h {

        /* renamed from: a */
        @NotNull
        public static final a f288250a = new a();

        public a() {
            super(null);
        }
    }

    /* compiled from: ODPSAuthProvider.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0016\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0015\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lt82/h$b;", "Lt82/h;", "", "email", "password", "Lt82/j;", "error", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lt82/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lt82/j;", "()Lt82/j;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t82.h$b, reason: from toString */
    public static final /* data */ class SignInWithCredentialAuthState extends AbstractC71891h {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String email;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String password;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final SocialError error;

        public SignInWithCredentialAuthState() {
            this(null, null, null, 7, null);
        }

        /* renamed from: a, reason: from getter */
        public final String getEmail() {
            return this.email;
        }

        /* renamed from: b, reason: from getter */
        public final SocialError getError() {
            return this.error;
        }

        /* renamed from: c, reason: from getter */
        public final String getPassword() {
            return this.password;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SignInWithCredentialAuthState)) {
                return false;
            }
            SignInWithCredentialAuthState signInWithCredentialAuthState = (SignInWithCredentialAuthState) other;
            return Intrinsics.m123810e(this.email, signInWithCredentialAuthState.email) && Intrinsics.m123810e(this.password, signInWithCredentialAuthState.password) && Intrinsics.m123810e(this.error, signInWithCredentialAuthState.error);
        }

        public int hashCode() {
            String str = this.email;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.password;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            SocialError socialError = this.error;
            return iHashCode2 + (socialError != null ? socialError.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SignInWithCredentialAuthState(email=" + this.email + ", password=" + this.password + ", error=" + this.error + ")";
        }

        public /* synthetic */ SignInWithCredentialAuthState(String str, String str2, SocialError socialError, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : socialError);
        }

        public SignInWithCredentialAuthState(String str, String str2, SocialError socialError) {
            super(null);
            this.email = str;
            this.password = str2;
            this.error = socialError;
        }
    }

    /* compiled from: ODPSAuthProvider.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lt82/h$c;", "Lt82/h;", "", "idToken", "Lt82/j;", "error", "<init>", "(Ljava/lang/String;Lt82/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt82/j;", "()Lt82/j;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t82.h$c, reason: from toString */
    public static final /* data */ class SignInWithSocialAuthState extends AbstractC71891h {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String idToken;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final SocialError error;

        /* JADX WARN: Multi-variable type inference failed */
        public SignInWithSocialAuthState() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* renamed from: a, reason: from getter */
        public final SocialError getError() {
            return this.error;
        }

        /* renamed from: b, reason: from getter */
        public final String getIdToken() {
            return this.idToken;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SignInWithSocialAuthState)) {
                return false;
            }
            SignInWithSocialAuthState signInWithSocialAuthState = (SignInWithSocialAuthState) other;
            return Intrinsics.m123810e(this.idToken, signInWithSocialAuthState.idToken) && Intrinsics.m123810e(this.error, signInWithSocialAuthState.error);
        }

        public int hashCode() {
            String str = this.idToken;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            SocialError socialError = this.error;
            return iHashCode + (socialError != null ? socialError.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SignInWithSocialAuthState(idToken=" + this.idToken + ", error=" + this.error + ")";
        }

        public /* synthetic */ SignInWithSocialAuthState(String str, SocialError socialError, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : socialError);
        }

        public SignInWithSocialAuthState(String str, SocialError socialError) {
            super(null);
            this.idToken = str;
            this.error = socialError;
        }
    }

    public /* synthetic */ AbstractC71891h(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC71891h() {
    }
}
