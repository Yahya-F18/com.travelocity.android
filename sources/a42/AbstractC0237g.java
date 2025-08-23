package a42;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import h42.FlightsInfoSiteErrorModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mp.FlightsClickStreamAnalyticsFragment;
import org.jetbrains.annotations.NotNull;
import p714wr.EGDSStandardMessagingCardFragment;

/* compiled from: BagsSizeAndWeightRowData.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\t\rB\u001f\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\t\u0010\u000f\u0082\u0001\u0002\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"La42/g;", "", "", "contentId", "", "Lmp/s4;", "egcsAnalytics", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getContentId", "()Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "La42/g$a;", "La42/g$b;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a42.g */
/* loaded from: classes19.dex */
public abstract class AbstractC0237g {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String contentId;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<FlightsClickStreamAnalyticsFragment> egcsAnalytics;

    /* compiled from: BagsSizeAndWeightRowData.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001b¨\u0006\u001e"}, m122960d2 = {"La42/g$a;", "La42/g;", "", "id", "", "Lh42/c;", "errorMessagePresentation", "Lmp/s4;", "analytics", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "getId", "d", "Ljava/util/List;", "b", "()Ljava/util/List;", "e", "getAnalytics", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a42.g$a, reason: from toString */
    public static final /* data */ class FlightsMessageContentFailureFragment extends AbstractC0237g {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<FlightsInfoSiteErrorModel> errorMessagePresentation;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<FlightsClickStreamAnalyticsFragment> analytics;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FlightsMessageContentFailureFragment(@NotNull String id4, @NotNull List<FlightsInfoSiteErrorModel> errorMessagePresentation, @NotNull List<FlightsClickStreamAnalyticsFragment> analytics) {
            super(id4, analytics, null);
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(errorMessagePresentation, "errorMessagePresentation");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.id = id4;
            this.errorMessagePresentation = errorMessagePresentation;
            this.analytics = analytics;
        }

        @NotNull
        /* renamed from: b */
        public final List<FlightsInfoSiteErrorModel> m700b() {
            return this.errorMessagePresentation;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightsMessageContentFailureFragment)) {
                return false;
            }
            FlightsMessageContentFailureFragment flightsMessageContentFailureFragment = (FlightsMessageContentFailureFragment) other;
            return Intrinsics.m123810e(this.id, flightsMessageContentFailureFragment.id) && Intrinsics.m123810e(this.errorMessagePresentation, flightsMessageContentFailureFragment.errorMessagePresentation) && Intrinsics.m123810e(this.analytics, flightsMessageContentFailureFragment.analytics);
        }

        public int hashCode() {
            return (((this.id.hashCode() * 31) + this.errorMessagePresentation.hashCode()) * 31) + this.analytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsMessageContentFailureFragment(id=" + this.id + ", errorMessagePresentation=" + this.errorMessagePresentation + ", analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: BagsSizeAndWeightRowData.kt */
    @Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u001eR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\u0019\u0010\u001eR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001e¨\u0006$"}, m122960d2 = {"La42/g$b;", "La42/g;", "", "id", "", "La42/d;", "sizeAndWeightDimensionCards", "La42/c;", "additionInformation", "Lwr/x0;", "messagingCard", "Lmp/s4;", "analytics", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "getId", "d", "Ljava/util/List;", "()Ljava/util/List;", "e", "b", PhoneLaunchActivity.TAG, "g", "getAnalytics", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a42.g$b, reason: from toString */
    public static final /* data */ class FlightsMessageContentSuccessFragment extends AbstractC0237g {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<FlightsMessageContentCardContentData> sizeAndWeightDimensionCards;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<FlightsMessageContentAdditionalInformation> additionInformation;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<EGDSStandardMessagingCardFragment> messagingCard;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<FlightsClickStreamAnalyticsFragment> analytics;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FlightsMessageContentSuccessFragment(@NotNull String id4, @NotNull List<FlightsMessageContentCardContentData> sizeAndWeightDimensionCards, @NotNull List<FlightsMessageContentAdditionalInformation> additionInformation, @NotNull List<EGDSStandardMessagingCardFragment> messagingCard, @NotNull List<FlightsClickStreamAnalyticsFragment> analytics) {
            super(id4, analytics, null);
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(sizeAndWeightDimensionCards, "sizeAndWeightDimensionCards");
            Intrinsics.checkNotNullParameter(additionInformation, "additionInformation");
            Intrinsics.checkNotNullParameter(messagingCard, "messagingCard");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.id = id4;
            this.sizeAndWeightDimensionCards = sizeAndWeightDimensionCards;
            this.additionInformation = additionInformation;
            this.messagingCard = messagingCard;
            this.analytics = analytics;
        }

        @NotNull
        /* renamed from: b */
        public final List<FlightsMessageContentAdditionalInformation> m701b() {
            return this.additionInformation;
        }

        @NotNull
        /* renamed from: c */
        public final List<EGDSStandardMessagingCardFragment> m702c() {
            return this.messagingCard;
        }

        @NotNull
        /* renamed from: d */
        public final List<FlightsMessageContentCardContentData> m703d() {
            return this.sizeAndWeightDimensionCards;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightsMessageContentSuccessFragment)) {
                return false;
            }
            FlightsMessageContentSuccessFragment flightsMessageContentSuccessFragment = (FlightsMessageContentSuccessFragment) other;
            return Intrinsics.m123810e(this.id, flightsMessageContentSuccessFragment.id) && Intrinsics.m123810e(this.sizeAndWeightDimensionCards, flightsMessageContentSuccessFragment.sizeAndWeightDimensionCards) && Intrinsics.m123810e(this.additionInformation, flightsMessageContentSuccessFragment.additionInformation) && Intrinsics.m123810e(this.messagingCard, flightsMessageContentSuccessFragment.messagingCard) && Intrinsics.m123810e(this.analytics, flightsMessageContentSuccessFragment.analytics);
        }

        public int hashCode() {
            return (((((((this.id.hashCode() * 31) + this.sizeAndWeightDimensionCards.hashCode()) * 31) + this.additionInformation.hashCode()) * 31) + this.messagingCard.hashCode()) * 31) + this.analytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsMessageContentSuccessFragment(id=" + this.id + ", sizeAndWeightDimensionCards=" + this.sizeAndWeightDimensionCards + ", additionInformation=" + this.additionInformation + ", messagingCard=" + this.messagingCard + ", analytics=" + this.analytics + ")";
        }
    }

    public /* synthetic */ AbstractC0237g(String str, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list);
    }

    @NotNull
    /* renamed from: a */
    public final List<FlightsClickStreamAnalyticsFragment> m699a() {
        return this.egcsAnalytics;
    }

    public AbstractC0237g(String str, List<FlightsClickStreamAnalyticsFragment> list) {
        this.contentId = str;
        this.egcsAnalytics = list;
    }
}
