package w82;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.Scopes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p191dw.UserDetailsAndConsentSubmitSuccessResponse;
import x82.RedirectionContext;

/* compiled from: UserDetailsScreenAction.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m122960d2 = {"Lw82/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Lw82/f$a;", "Lw82/f$b;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w82.f */
/* loaded from: classes19.dex */
public interface InterfaceC78995f {

    /* compiled from: UserDetailsScreenAction.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lw82/f$a;", "Lw82/f;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w82.f$a */
    public static final /* data */ class a implements InterfaceC78995f {

        /* renamed from: a */
        @NotNull
        public static final a f324185a = new a();

        public boolean equals(Object other) {
            return this == other || (other instanceof a);
        }

        public int hashCode() {
            return 159022083;
        }

        @NotNull
        public String toString() {
            return "Back";
        }
    }

    /* compiled from: UserDetailsScreenAction.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001a\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0017\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"¨\u0006#"}, m122960d2 = {"Lw82/f$b;", "Lw82/f;", "", "migrationContext", "migrationStepIdentifier", "Ldw/u9$b;", "loyaltyMembershipInfo", "Ldw/u9$d;", Scopes.PROFILE, "Lx82/a;", "redirectionContext", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ldw/u9$b;Ldw/u9$d;Lx82/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ldw/u9$b;", "()Ldw/u9$b;", "d", "Ldw/u9$d;", "()Ldw/u9$d;", "e", "Lx82/a;", "()Lx82/a;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w82.f$b, reason: from toString */
    public static final /* data */ class Redirection implements InterfaceC78995f {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String migrationContext;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String migrationStepIdentifier;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final UserDetailsAndConsentSubmitSuccessResponse.LoyaltyMembershipInfo loyaltyMembershipInfo;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final UserDetailsAndConsentSubmitSuccessResponse.Profile profile;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final RedirectionContext redirectionContext;

        public Redirection(String str, String str2, UserDetailsAndConsentSubmitSuccessResponse.LoyaltyMembershipInfo loyaltyMembershipInfo, UserDetailsAndConsentSubmitSuccessResponse.Profile profile, @NotNull RedirectionContext redirectionContext) {
            Intrinsics.checkNotNullParameter(redirectionContext, "redirectionContext");
            this.migrationContext = str;
            this.migrationStepIdentifier = str2;
            this.loyaltyMembershipInfo = loyaltyMembershipInfo;
            this.profile = profile;
            this.redirectionContext = redirectionContext;
        }

        /* renamed from: a, reason: from getter */
        public final UserDetailsAndConsentSubmitSuccessResponse.LoyaltyMembershipInfo getLoyaltyMembershipInfo() {
            return this.loyaltyMembershipInfo;
        }

        /* renamed from: b, reason: from getter */
        public final String getMigrationContext() {
            return this.migrationContext;
        }

        /* renamed from: c, reason: from getter */
        public final String getMigrationStepIdentifier() {
            return this.migrationStepIdentifier;
        }

        /* renamed from: d, reason: from getter */
        public final UserDetailsAndConsentSubmitSuccessResponse.Profile getProfile() {
            return this.profile;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final RedirectionContext getRedirectionContext() {
            return this.redirectionContext;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Redirection)) {
                return false;
            }
            Redirection redirection = (Redirection) other;
            return Intrinsics.m123810e(this.migrationContext, redirection.migrationContext) && Intrinsics.m123810e(this.migrationStepIdentifier, redirection.migrationStepIdentifier) && Intrinsics.m123810e(this.loyaltyMembershipInfo, redirection.loyaltyMembershipInfo) && Intrinsics.m123810e(this.profile, redirection.profile) && Intrinsics.m123810e(this.redirectionContext, redirection.redirectionContext);
        }

        public int hashCode() {
            String str = this.migrationContext;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.migrationStepIdentifier;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            UserDetailsAndConsentSubmitSuccessResponse.LoyaltyMembershipInfo loyaltyMembershipInfo = this.loyaltyMembershipInfo;
            int iHashCode3 = (iHashCode2 + (loyaltyMembershipInfo == null ? 0 : loyaltyMembershipInfo.hashCode())) * 31;
            UserDetailsAndConsentSubmitSuccessResponse.Profile profile = this.profile;
            return ((iHashCode3 + (profile != null ? profile.hashCode() : 0)) * 31) + this.redirectionContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "Redirection(migrationContext=" + this.migrationContext + ", migrationStepIdentifier=" + this.migrationStepIdentifier + ", loyaltyMembershipInfo=" + this.loyaltyMembershipInfo + ", profile=" + this.profile + ", redirectionContext=" + this.redirectionContext + ")";
        }
    }
}
