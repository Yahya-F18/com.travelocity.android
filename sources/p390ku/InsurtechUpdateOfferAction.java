package p390ku;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import nu.InsurtechClickstreamAnalyticsData;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurtechUpdateOfferAction.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001bBA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000eR \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u0018\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001b\u0010\u000eR \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u0018\u0012\u0004\b\u001f\u0010\u001d\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0018\u001a\u0004\b\u001e\u0010\u000eR\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u0018\u001a\u0004\b\u0017\u0010\u000e¨\u0006&"}, m122960d2 = {"Lku/kb;", "Lma/m0;", "", "failedMessage", "addInsurtechOfferConfirmationMessage", "removeInsurtechOfferConfirmationMessage", "successMessage", "", "Lku/kb$a;", "egClickStreamAnalytics", "insuranceOfferToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "getAddInsurtechOfferConfirmationMessage$annotations", "()V", PhoneLaunchActivity.TAG, "getRemoveInsurtechOfferConfirmationMessage$annotations", "g", "h", "Ljava/util/List;", "b", "()Ljava/util/List;", "i", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ku.kb, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class InsurtechUpdateOfferAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String failedMessage;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String addInsurtechOfferConfirmationMessage;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String removeInsurtechOfferConfirmationMessage;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String successMessage;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<EgClickStreamAnalytic> egClickStreamAnalytics;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String insuranceOfferToken;

    /* compiled from: InsurtechUpdateOfferAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lku/kb$a;", "", "", "__typename", "Lnu/r;", "insurtechClickstreamAnalyticsData", "<init>", "(Ljava/lang/String;Lnu/r;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lnu/r;", "()Lnu/r;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ku.kb$a, reason: from toString */
    public static final /* data */ class EgClickStreamAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechClickstreamAnalyticsData insurtechClickstreamAnalyticsData;

        public EgClickStreamAnalytic(@NotNull String __typename, @NotNull InsurtechClickstreamAnalyticsData insurtechClickstreamAnalyticsData) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechClickstreamAnalyticsData, "insurtechClickstreamAnalyticsData");
            this.__typename = __typename;
            this.insurtechClickstreamAnalyticsData = insurtechClickstreamAnalyticsData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechClickstreamAnalyticsData getInsurtechClickstreamAnalyticsData() {
            return this.insurtechClickstreamAnalyticsData;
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
            if (!(other instanceof EgClickStreamAnalytic)) {
                return false;
            }
            EgClickStreamAnalytic egClickStreamAnalytic = (EgClickStreamAnalytic) other;
            return Intrinsics.m123810e(this.__typename, egClickStreamAnalytic.__typename) && Intrinsics.m123810e(this.insurtechClickstreamAnalyticsData, egClickStreamAnalytic.insurtechClickstreamAnalyticsData);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechClickstreamAnalyticsData.hashCode();
        }

        @NotNull
        public String toString() {
            return "EgClickStreamAnalytic(__typename=" + this.__typename + ", insurtechClickstreamAnalyticsData=" + this.insurtechClickstreamAnalyticsData + ")";
        }
    }

    public InsurtechUpdateOfferAction(@NotNull String failedMessage, @NotNull String addInsurtechOfferConfirmationMessage, @NotNull String removeInsurtechOfferConfirmationMessage, @NotNull String successMessage, List<EgClickStreamAnalytic> list, String str) {
        Intrinsics.checkNotNullParameter(failedMessage, "failedMessage");
        Intrinsics.checkNotNullParameter(addInsurtechOfferConfirmationMessage, "addInsurtechOfferConfirmationMessage");
        Intrinsics.checkNotNullParameter(removeInsurtechOfferConfirmationMessage, "removeInsurtechOfferConfirmationMessage");
        Intrinsics.checkNotNullParameter(successMessage, "successMessage");
        this.failedMessage = failedMessage;
        this.addInsurtechOfferConfirmationMessage = addInsurtechOfferConfirmationMessage;
        this.removeInsurtechOfferConfirmationMessage = removeInsurtechOfferConfirmationMessage;
        this.successMessage = successMessage;
        this.egClickStreamAnalytics = list;
        this.insuranceOfferToken = str;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAddInsurtechOfferConfirmationMessage() {
        return this.addInsurtechOfferConfirmationMessage;
    }

    /* renamed from: b */
    public final List<EgClickStreamAnalytic> m132253b() {
        return this.egClickStreamAnalytics;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getFailedMessage() {
        return this.failedMessage;
    }

    /* renamed from: d, reason: from getter */
    public final String getInsuranceOfferToken() {
        return this.insuranceOfferToken;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getRemoveInsurtechOfferConfirmationMessage() {
        return this.removeInsurtechOfferConfirmationMessage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsurtechUpdateOfferAction)) {
            return false;
        }
        InsurtechUpdateOfferAction insurtechUpdateOfferAction = (InsurtechUpdateOfferAction) other;
        return Intrinsics.m123810e(this.failedMessage, insurtechUpdateOfferAction.failedMessage) && Intrinsics.m123810e(this.addInsurtechOfferConfirmationMessage, insurtechUpdateOfferAction.addInsurtechOfferConfirmationMessage) && Intrinsics.m123810e(this.removeInsurtechOfferConfirmationMessage, insurtechUpdateOfferAction.removeInsurtechOfferConfirmationMessage) && Intrinsics.m123810e(this.successMessage, insurtechUpdateOfferAction.successMessage) && Intrinsics.m123810e(this.egClickStreamAnalytics, insurtechUpdateOfferAction.egClickStreamAnalytics) && Intrinsics.m123810e(this.insuranceOfferToken, insurtechUpdateOfferAction.insuranceOfferToken);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getSuccessMessage() {
        return this.successMessage;
    }

    public int hashCode() {
        int iHashCode = ((((((this.failedMessage.hashCode() * 31) + this.addInsurtechOfferConfirmationMessage.hashCode()) * 31) + this.removeInsurtechOfferConfirmationMessage.hashCode()) * 31) + this.successMessage.hashCode()) * 31;
        List<EgClickStreamAnalytic> list = this.egClickStreamAnalytics;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.insuranceOfferToken;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "InsurtechUpdateOfferAction(failedMessage=" + this.failedMessage + ", addInsurtechOfferConfirmationMessage=" + this.addInsurtechOfferConfirmationMessage + ", removeInsurtechOfferConfirmationMessage=" + this.removeInsurtechOfferConfirmationMessage + ", successMessage=" + this.successMessage + ", egClickStreamAnalytics=" + this.egClickStreamAnalytics + ", insuranceOfferToken=" + this.insuranceOfferToken + ")";
    }
}
