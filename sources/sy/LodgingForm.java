package sy;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingAdaptExAnalyticsEvent;

/* compiled from: LodgingForm.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001:\u0006\u0014\u001c\u001d\u0018\u0016\u001aB\u001f\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, m122960d2 = {"Lsy/o6;", "Lma/m0;", "", "Lsy/o6$d;", "inputs", "Lsy/o6$f;", "submit", "<init>", "(Ljava/util/List;Lsy/o6$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Lsy/o6$f;", "b", "()Lsy/o6$f;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.o6, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class LodgingForm implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<Input> inputs;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Submit submit;

    /* compiled from: LodgingForm.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/o6$a;", "", "", "__typename", "Lsy/y0;", "adaptexCampaignTrackingDetail", "<init>", "(Ljava/lang/String;Lsy/y0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/y0;", "()Lsy/y0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.o6$a, reason: from toString */
    public static final /* data */ class AdaptExSuccessActionTracking {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AdaptexCampaignTrackingDetail adaptexCampaignTrackingDetail;

        public AdaptExSuccessActionTracking(@NotNull String __typename, @NotNull AdaptexCampaignTrackingDetail adaptexCampaignTrackingDetail) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(adaptexCampaignTrackingDetail, "adaptexCampaignTrackingDetail");
            this.__typename = __typename;
            this.adaptexCampaignTrackingDetail = adaptexCampaignTrackingDetail;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AdaptexCampaignTrackingDetail getAdaptexCampaignTrackingDetail() {
            return this.adaptexCampaignTrackingDetail;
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
            if (!(other instanceof AdaptExSuccessActionTracking)) {
                return false;
            }
            AdaptExSuccessActionTracking adaptExSuccessActionTracking = (AdaptExSuccessActionTracking) other;
            return Intrinsics.m123810e(this.__typename, adaptExSuccessActionTracking.__typename) && Intrinsics.m123810e(this.adaptexCampaignTrackingDetail, adaptExSuccessActionTracking.adaptexCampaignTrackingDetail);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.adaptexCampaignTrackingDetail.hashCode();
        }

        @NotNull
        public String toString() {
            return "AdaptExSuccessActionTracking(__typename=" + this.__typename + ", adaptexCampaignTrackingDetail=" + this.adaptexCampaignTrackingDetail + ")";
        }
    }

    /* compiled from: LodgingForm.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/o6$b;", "", "", "__typename", "Loy/t0;", "lodgingAdaptExAnalyticsEvent", "<init>", "(Ljava/lang/String;Loy/t0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/t0;", "()Loy/t0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.o6$b, reason: from toString */
    public static final /* data */ class AdaptExSuccessEvent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingAdaptExAnalyticsEvent lodgingAdaptExAnalyticsEvent;

        public AdaptExSuccessEvent(@NotNull String __typename, @NotNull LodgingAdaptExAnalyticsEvent lodgingAdaptExAnalyticsEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingAdaptExAnalyticsEvent, "lodgingAdaptExAnalyticsEvent");
            this.__typename = __typename;
            this.lodgingAdaptExAnalyticsEvent = lodgingAdaptExAnalyticsEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingAdaptExAnalyticsEvent getLodgingAdaptExAnalyticsEvent() {
            return this.lodgingAdaptExAnalyticsEvent;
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
            if (!(other instanceof AdaptExSuccessEvent)) {
                return false;
            }
            AdaptExSuccessEvent adaptExSuccessEvent = (AdaptExSuccessEvent) other;
            return Intrinsics.m123810e(this.__typename, adaptExSuccessEvent.__typename) && Intrinsics.m123810e(this.lodgingAdaptExAnalyticsEvent, adaptExSuccessEvent.lodgingAdaptExAnalyticsEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingAdaptExAnalyticsEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "AdaptExSuccessEvent(__typename=" + this.__typename + ", lodgingAdaptExAnalyticsEvent=" + this.lodgingAdaptExAnalyticsEvent + ")";
        }
    }

    /* compiled from: LodgingForm.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/o6$c;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.o6$c, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public Analytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, analytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: LodgingForm.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/o6$d;", "", "", "__typename", "Lsy/k9;", "lodgingTextInput", "<init>", "(Ljava/lang/String;Lsy/k9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/k9;", "()Lsy/k9;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.o6$d, reason: from toString */
    public static final /* data */ class Input {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final LodgingTextInput lodgingTextInput;

        public Input(@NotNull String __typename, LodgingTextInput lodgingTextInput) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.lodgingTextInput = lodgingTextInput;
        }

        /* renamed from: a, reason: from getter */
        public final LodgingTextInput getLodgingTextInput() {
            return this.lodgingTextInput;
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
            if (!(other instanceof Input)) {
                return false;
            }
            Input input = (Input) other;
            return Intrinsics.m123810e(this.__typename, input.__typename) && Intrinsics.m123810e(this.lodgingTextInput, input.lodgingTextInput);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            LodgingTextInput lodgingTextInput = this.lodgingTextInput;
            return iHashCode + (lodgingTextInput == null ? 0 : lodgingTextInput.hashCode());
        }

        @NotNull
        public String toString() {
            return "Input(__typename=" + this.__typename + ", lodgingTextInput=" + this.lodgingTextInput + ")";
        }
    }

    /* compiled from: LodgingForm.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lsy/o6$e;", "", "", "recommendationResponseId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.o6$e, reason: from toString */
    public static final /* data */ class LodgingRecommendationClickstreamEvent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String recommendationResponseId;

        public LodgingRecommendationClickstreamEvent(String str) {
            this.recommendationResponseId = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getRecommendationResponseId() {
            return this.recommendationResponseId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LodgingRecommendationClickstreamEvent) && Intrinsics.m123810e(this.recommendationResponseId, ((LodgingRecommendationClickstreamEvent) other).recommendationResponseId);
        }

        public int hashCode() {
            String str = this.recommendationResponseId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "LodgingRecommendationClickstreamEvent(recommendationResponseId=" + this.recommendationResponseId + ")";
        }
    }

    /* compiled from: LodgingForm.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u0019\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\"\u0010#R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\"\u0010$\u001a\u0004\b\u001c\u0010%R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t8\u0006¢\u0006\f\n\u0004\b\u001b\u0010$\u001a\u0004\b\u001d\u0010%¨\u0006&"}, m122960d2 = {"Lsy/o6$f;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "Lsy/o6$c;", "analytics", "Lsy/o6$e;", "lodgingRecommendationClickstreamEvent", "", "Lsy/o6$a;", "adaptExSuccessActionTracking", "Lsy/o6$b;", "adaptExSuccessEvents", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lsy/o6$c;Lsy/o6$e;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lsy/o6$c;", "d", "()Lsy/o6$c;", "Lsy/o6$e;", "e", "()Lsy/o6$e;", "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.o6$f, reason: from toString */
    public static final /* data */ class Submit {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String accessibilityLabel;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Analytics analytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final LodgingRecommendationClickstreamEvent lodgingRecommendationClickstreamEvent;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final List<AdaptExSuccessActionTracking> adaptExSuccessActionTracking;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<AdaptExSuccessEvent> adaptExSuccessEvents;

        public Submit(@NotNull String text, String str, Analytics analytics, LodgingRecommendationClickstreamEvent lodgingRecommendationClickstreamEvent, List<AdaptExSuccessActionTracking> list, @NotNull List<AdaptExSuccessEvent> adaptExSuccessEvents) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(adaptExSuccessEvents, "adaptExSuccessEvents");
            this.text = text;
            this.accessibilityLabel = str;
            this.analytics = analytics;
            this.lodgingRecommendationClickstreamEvent = lodgingRecommendationClickstreamEvent;
            this.adaptExSuccessActionTracking = list;
            this.adaptExSuccessEvents = adaptExSuccessEvents;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibilityLabel() {
            return this.accessibilityLabel;
        }

        /* renamed from: b */
        public final List<AdaptExSuccessActionTracking> m221287b() {
            return this.adaptExSuccessActionTracking;
        }

        @NotNull
        /* renamed from: c */
        public final List<AdaptExSuccessEvent> m221288c() {
            return this.adaptExSuccessEvents;
        }

        /* renamed from: d, reason: from getter */
        public final Analytics getAnalytics() {
            return this.analytics;
        }

        /* renamed from: e, reason: from getter */
        public final LodgingRecommendationClickstreamEvent getLodgingRecommendationClickstreamEvent() {
            return this.lodgingRecommendationClickstreamEvent;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Submit)) {
                return false;
            }
            Submit submit = (Submit) other;
            return Intrinsics.m123810e(this.text, submit.text) && Intrinsics.m123810e(this.accessibilityLabel, submit.accessibilityLabel) && Intrinsics.m123810e(this.analytics, submit.analytics) && Intrinsics.m123810e(this.lodgingRecommendationClickstreamEvent, submit.lodgingRecommendationClickstreamEvent) && Intrinsics.m123810e(this.adaptExSuccessActionTracking, submit.adaptExSuccessActionTracking) && Intrinsics.m123810e(this.adaptExSuccessEvents, submit.adaptExSuccessEvents);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            int iHashCode = this.text.hashCode() * 31;
            String str = this.accessibilityLabel;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Analytics analytics = this.analytics;
            int iHashCode3 = (iHashCode2 + (analytics == null ? 0 : analytics.hashCode())) * 31;
            LodgingRecommendationClickstreamEvent lodgingRecommendationClickstreamEvent = this.lodgingRecommendationClickstreamEvent;
            int iHashCode4 = (iHashCode3 + (lodgingRecommendationClickstreamEvent == null ? 0 : lodgingRecommendationClickstreamEvent.hashCode())) * 31;
            List<AdaptExSuccessActionTracking> list = this.adaptExSuccessActionTracking;
            return ((iHashCode4 + (list != null ? list.hashCode() : 0)) * 31) + this.adaptExSuccessEvents.hashCode();
        }

        @NotNull
        public String toString() {
            return "Submit(text=" + this.text + ", accessibilityLabel=" + this.accessibilityLabel + ", analytics=" + this.analytics + ", lodgingRecommendationClickstreamEvent=" + this.lodgingRecommendationClickstreamEvent + ", adaptExSuccessActionTracking=" + this.adaptExSuccessActionTracking + ", adaptExSuccessEvents=" + this.adaptExSuccessEvents + ")";
        }
    }

    public LodgingForm(List<Input> list, @NotNull Submit submit) {
        Intrinsics.checkNotNullParameter(submit, "submit");
        this.inputs = list;
        this.submit = submit;
    }

    /* renamed from: a */
    public final List<Input> m221275a() {
        return this.inputs;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Submit getSubmit() {
        return this.submit;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingForm)) {
            return false;
        }
        LodgingForm lodgingForm = (LodgingForm) other;
        return Intrinsics.m123810e(this.inputs, lodgingForm.inputs) && Intrinsics.m123810e(this.submit, lodgingForm.submit);
    }

    public int hashCode() {
        List<Input> list = this.inputs;
        return ((list == null ? 0 : list.hashCode()) * 31) + this.submit.hashCode();
    }

    @NotNull
    public String toString() {
        return "LodgingForm(inputs=" + this.inputs + ", submit=" + this.submit + ")";
    }
}
