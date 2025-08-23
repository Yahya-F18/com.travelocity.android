package y72;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.Scopes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pw.IdentityMarkJourneyCompleteResponseFragment;

/* compiled from: AccountMergeScreenAction.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, m122960d2 = {"Ly72/h;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ly72/h$a;", "Ly72/h$b;", "Ly72/h$c;", "Ly72/h$d;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y72.h */
/* loaded from: classes19.dex */
public interface InterfaceC84932h {

    /* compiled from: AccountMergeScreenAction.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Ly72/h$a;", "Ly72/h;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: y72.h$a */
    public static final /* data */ class a implements InterfaceC84932h {

        /* renamed from: a */
        @NotNull
        public static final a f349776a = new a();

        public boolean equals(Object other) {
            return this == other || (other instanceof a);
        }

        public int hashCode() {
            return 353501913;
        }

        @NotNull
        public String toString() {
            return "Exit";
        }
    }

    /* compiled from: AccountMergeScreenAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Ly72/h$b;", "Ly72/h;", "", "link", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: y72.h$b, reason: from toString */
    public static final /* data */ class HandleInternalLink implements InterfaceC84932h {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String link;

        public HandleInternalLink(@NotNull String link) {
            Intrinsics.checkNotNullParameter(link, "link");
            this.link = link;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getLink() {
            return this.link;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HandleInternalLink) && Intrinsics.m123810e(this.link, ((HandleInternalLink) other).link);
        }

        public int hashCode() {
            return this.link.hashCode();
        }

        @NotNull
        public String toString() {
            return "HandleInternalLink(link=" + this.link + ")";
        }
    }

    /* compiled from: AccountMergeScreenAction.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001a\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0017\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b\u001e\u0010\"¨\u0006#"}, m122960d2 = {"Ly72/h$c;", "Ly72/h;", "", "migrationStepIdentifier", "migrationContext", "Lpw/a$c;", "redirectionContext", "Lpw/a$a;", "loyaltyMembershipInfo", "Lpw/a$b;", Scopes.PROFILE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lpw/a$c;Lpw/a$a;Lpw/a$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lpw/a$c;", "e", "()Lpw/a$c;", "d", "Lpw/a$a;", "()Lpw/a$a;", "Lpw/a$b;", "()Lpw/a$b;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: y72.h$c, reason: from toString */
    public static final /* data */ class HandleRedirection implements InterfaceC84932h {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String migrationStepIdentifier;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String migrationContext;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final IdentityMarkJourneyCompleteResponseFragment.RedirectionContext redirectionContext;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final IdentityMarkJourneyCompleteResponseFragment.LoyaltyMembershipInfo loyaltyMembershipInfo;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final IdentityMarkJourneyCompleteResponseFragment.Profile profile;

        public HandleRedirection(String str, String str2, IdentityMarkJourneyCompleteResponseFragment.RedirectionContext redirectionContext, IdentityMarkJourneyCompleteResponseFragment.LoyaltyMembershipInfo loyaltyMembershipInfo, IdentityMarkJourneyCompleteResponseFragment.Profile profile) {
            this.migrationStepIdentifier = str;
            this.migrationContext = str2;
            this.redirectionContext = redirectionContext;
            this.loyaltyMembershipInfo = loyaltyMembershipInfo;
            this.profile = profile;
        }

        /* renamed from: a, reason: from getter */
        public final IdentityMarkJourneyCompleteResponseFragment.LoyaltyMembershipInfo getLoyaltyMembershipInfo() {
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
        public final IdentityMarkJourneyCompleteResponseFragment.Profile getProfile() {
            return this.profile;
        }

        /* renamed from: e, reason: from getter */
        public final IdentityMarkJourneyCompleteResponseFragment.RedirectionContext getRedirectionContext() {
            return this.redirectionContext;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HandleRedirection)) {
                return false;
            }
            HandleRedirection handleRedirection = (HandleRedirection) other;
            return Intrinsics.m123810e(this.migrationStepIdentifier, handleRedirection.migrationStepIdentifier) && Intrinsics.m123810e(this.migrationContext, handleRedirection.migrationContext) && Intrinsics.m123810e(this.redirectionContext, handleRedirection.redirectionContext) && Intrinsics.m123810e(this.loyaltyMembershipInfo, handleRedirection.loyaltyMembershipInfo) && Intrinsics.m123810e(this.profile, handleRedirection.profile);
        }

        public int hashCode() {
            String str = this.migrationStepIdentifier;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.migrationContext;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            IdentityMarkJourneyCompleteResponseFragment.RedirectionContext redirectionContext = this.redirectionContext;
            int iHashCode3 = (iHashCode2 + (redirectionContext == null ? 0 : redirectionContext.hashCode())) * 31;
            IdentityMarkJourneyCompleteResponseFragment.LoyaltyMembershipInfo loyaltyMembershipInfo = this.loyaltyMembershipInfo;
            int iHashCode4 = (iHashCode3 + (loyaltyMembershipInfo == null ? 0 : loyaltyMembershipInfo.hashCode())) * 31;
            IdentityMarkJourneyCompleteResponseFragment.Profile profile = this.profile;
            return iHashCode4 + (profile != null ? profile.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HandleRedirection(migrationStepIdentifier=" + this.migrationStepIdentifier + ", migrationContext=" + this.migrationContext + ", redirectionContext=" + this.redirectionContext + ", loyaltyMembershipInfo=" + this.loyaltyMembershipInfo + ", profile=" + this.profile + ")";
        }
    }

    /* compiled from: AccountMergeScreenAction.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Ly72/h$d;", "Ly72/h;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: y72.h$d */
    public static final /* data */ class d implements InterfaceC84932h {

        /* renamed from: a */
        @NotNull
        public static final d f349783a = new d();

        public boolean equals(Object other) {
            return this == other || (other instanceof d);
        }

        public int hashCode() {
            return 1192693062;
        }

        @NotNull
        public String toString() {
            return "ScreenLoadComplete";
        }
    }
}
