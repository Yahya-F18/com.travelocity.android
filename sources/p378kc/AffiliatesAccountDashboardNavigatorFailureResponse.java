package p378kc;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.EnumC49815p7;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesAccountDashboardNavigatorFailureResponse.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0016\u001aB\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lkc/e1;", "Lma/m0;", "", "Lkc/e1$b;", "impressionAnalytics", "Lkc/e1$a;", "affiliatesCheckFailure", "<init>", "(Ljava/util/List;Lkc/e1$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", "b", "()Ljava/util/List;", "e", "Lkc/e1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkc/e1$a;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.e1, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliatesAccountDashboardNavigatorFailureResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ImpressionAnalytic> impressionAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final AffiliatesCheckFailure affiliatesCheckFailure;

    /* compiled from: AffiliatesAccountDashboardNavigatorFailureResponse.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lkc/e1$a;", "", "Lmd0/p7;", ProductTemplateFailureEventKeys.FAILURE_TYPE, "<init>", "(Lmd0/p7;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/p7;", "()Lmd0/p7;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.e1$a, reason: from toString */
    public static final /* data */ class AffiliatesCheckFailure {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC49815p7 failureType;

        public AffiliatesCheckFailure(@NotNull EnumC49815p7 failureType) {
            Intrinsics.checkNotNullParameter(failureType, "failureType");
            this.failureType = failureType;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EnumC49815p7 getFailureType() {
            return this.failureType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AffiliatesCheckFailure) && this.failureType == ((AffiliatesCheckFailure) other).failureType;
        }

        public int hashCode() {
            return this.failureType.hashCode();
        }

        @NotNull
        public String toString() {
            return "AffiliatesCheckFailure(failureType=" + this.failureType + ")";
        }
    }

    /* compiled from: AffiliatesAccountDashboardNavigatorFailureResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/e1$b;", "", "", "__typename", "Lkc/o2;", "affiliatesAnalyticEvent", "<init>", "(Ljava/lang/String;Lkc/o2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/o2;", "()Lkc/o2;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.e1$b, reason: from toString */
    public static final /* data */ class ImpressionAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesAnalyticEvent affiliatesAnalyticEvent;

        public ImpressionAnalytic(@NotNull String __typename, @NotNull AffiliatesAnalyticEvent affiliatesAnalyticEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesAnalyticEvent, "affiliatesAnalyticEvent");
            this.__typename = __typename;
            this.affiliatesAnalyticEvent = affiliatesAnalyticEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesAnalyticEvent getAffiliatesAnalyticEvent() {
            return this.affiliatesAnalyticEvent;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImpressionAnalytic)) {
                return false;
            }
            ImpressionAnalytic impressionAnalytic = (ImpressionAnalytic) other;
            return Intrinsics.m123810e(this.__typename, impressionAnalytic.__typename) && Intrinsics.m123810e(this.affiliatesAnalyticEvent, impressionAnalytic.affiliatesAnalyticEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesAnalyticEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytic(__typename=" + this.__typename + ", affiliatesAnalyticEvent=" + this.affiliatesAnalyticEvent + ")";
        }
    }

    public AffiliatesAccountDashboardNavigatorFailureResponse(@NotNull List<ImpressionAnalytic> impressionAnalytics, AffiliatesCheckFailure affiliatesCheckFailure) {
        Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
        this.impressionAnalytics = impressionAnalytics;
        this.affiliatesCheckFailure = affiliatesCheckFailure;
    }

    /* renamed from: a, reason: from getter */
    public final AffiliatesCheckFailure getAffiliatesCheckFailure() {
        return this.affiliatesCheckFailure;
    }

    @NotNull
    /* renamed from: b */
    public final List<ImpressionAnalytic> m117420b() {
        return this.impressionAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesAccountDashboardNavigatorFailureResponse)) {
            return false;
        }
        AffiliatesAccountDashboardNavigatorFailureResponse affiliatesAccountDashboardNavigatorFailureResponse = (AffiliatesAccountDashboardNavigatorFailureResponse) other;
        return Intrinsics.m123810e(this.impressionAnalytics, affiliatesAccountDashboardNavigatorFailureResponse.impressionAnalytics) && Intrinsics.m123810e(this.affiliatesCheckFailure, affiliatesAccountDashboardNavigatorFailureResponse.affiliatesCheckFailure);
    }

    public int hashCode() {
        int iHashCode = this.impressionAnalytics.hashCode() * 31;
        AffiliatesCheckFailure affiliatesCheckFailure = this.affiliatesCheckFailure;
        return iHashCode + (affiliatesCheckFailure == null ? 0 : affiliatesCheckFailure.hashCode());
    }

    @NotNull
    public String toString() {
        return "AffiliatesAccountDashboardNavigatorFailureResponse(impressionAnalytics=" + this.impressionAnalytics + ", affiliatesCheckFailure=" + this.affiliatesCheckFailure + ")";
    }
}
