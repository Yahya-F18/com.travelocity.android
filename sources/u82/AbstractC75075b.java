package u82;

import b82.SocialAuthStateInputs;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import t82.SocialError;

/* compiled from: NaverAuthProvider.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, m122960d2 = {"Lu82/b;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Lu82/b$a;", "Lu82/b$b;", "Lu82/b$c;", "Lu82/b$d;", "Lu82/b$e;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u82.b */
/* loaded from: classes19.dex */
public abstract class AbstractC75075b {

    /* compiled from: NaverAuthProvider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lu82/b$a;", "Lu82/b;", "<init>", "()V", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u82.b$a */
    public static final class a extends AbstractC75075b {

        /* renamed from: a */
        @NotNull
        public static final a f303122a = new a();

        public a() {
            super(null);
        }
    }

    /* compiled from: NaverAuthProvider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lu82/b$b;", "Lu82/b;", "<init>", "()V", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u82.b$b */
    public static final class b extends AbstractC75075b {

        /* renamed from: a */
        @NotNull
        public static final b f303123a = new b();

        public b() {
            super(null);
        }
    }

    /* compiled from: NaverAuthProvider.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lu82/b$c;", "Lu82/b;", "", "url", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u82.b$c, reason: from toString */
    public static final /* data */ class LaunchWebView extends AbstractC75075b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String url;

        public LaunchWebView(String str) {
            super(null);
            this.url = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LaunchWebView) && Intrinsics.m123810e(this.url, ((LaunchWebView) other).url);
        }

        public int hashCode() {
            String str = this.url;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "LaunchWebView(url=" + this.url + ")";
        }
    }

    /* compiled from: NaverAuthProvider.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lu82/b$d;", "Lu82/b;", "Lt82/j;", "error", "<init>", "(Lt82/j;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lt82/j;", "()Lt82/j;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u82.b$d, reason: from toString */
    public static final /* data */ class SignInError extends AbstractC75075b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final SocialError error;

        /* JADX WARN: Multi-variable type inference failed */
        public SignInError() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* renamed from: a, reason: from getter */
        public final SocialError getError() {
            return this.error;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SignInError) && Intrinsics.m123810e(this.error, ((SignInError) other).error);
        }

        public int hashCode() {
            SocialError socialError = this.error;
            if (socialError == null) {
                return 0;
            }
            return socialError.hashCode();
        }

        @NotNull
        public String toString() {
            return "SignInError(error=" + this.error + ")";
        }

        public /* synthetic */ SignInError(SocialError socialError, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : socialError);
        }

        public SignInError(SocialError socialError) {
            super(null);
            this.error = socialError;
        }
    }

    /* compiled from: NaverAuthProvider.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lu82/b$e;", "Lu82/b;", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Lb82/p0;", "naverAuth", "<init>", "(Ljava/lang/String;Lb82/p0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getIdentifier", "b", "Lb82/p0;", "()Lb82/p0;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u82.b$e, reason: from toString */
    public static final /* data */ class SignInWithWebViewResult extends AbstractC75075b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String identifier;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final SocialAuthStateInputs naverAuth;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SignInWithWebViewResult(@NotNull String identifier, SocialAuthStateInputs socialAuthStateInputs) {
            super(null);
            Intrinsics.checkNotNullParameter(identifier, "identifier");
            this.identifier = identifier;
            this.naverAuth = socialAuthStateInputs;
        }

        /* renamed from: a, reason: from getter */
        public final SocialAuthStateInputs getNaverAuth() {
            return this.naverAuth;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SignInWithWebViewResult)) {
                return false;
            }
            SignInWithWebViewResult signInWithWebViewResult = (SignInWithWebViewResult) other;
            return Intrinsics.m123810e(this.identifier, signInWithWebViewResult.identifier) && Intrinsics.m123810e(this.naverAuth, signInWithWebViewResult.naverAuth);
        }

        public int hashCode() {
            int iHashCode = this.identifier.hashCode() * 31;
            SocialAuthStateInputs socialAuthStateInputs = this.naverAuth;
            return iHashCode + (socialAuthStateInputs == null ? 0 : socialAuthStateInputs.hashCode());
        }

        @NotNull
        public String toString() {
            return "SignInWithWebViewResult(identifier=" + this.identifier + ", naverAuth=" + this.naverAuth + ")";
        }
    }

    public /* synthetic */ AbstractC75075b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC75075b() {
    }
}
