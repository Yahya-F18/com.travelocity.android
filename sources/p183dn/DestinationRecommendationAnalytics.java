package p183dn;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeMicroMessage;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.vr0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DestinationRecommendationAnalytics.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001dB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0016\u0010!¨\u0006\""}, m122960d2 = {"Ldn/k2;", "Lma/m0;", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "Lmd0/vr0;", ProductTemplateFailureEventKeys.EVENT_TYPE, "", "Ldn/k2$a;", "uisPrimeMessages", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/vr0;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "Lmd0/vr0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/vr0;", "g", "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dn.k2, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class DestinationRecommendationAnalytics implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String linkName;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String referrerId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final vr0 eventType;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<UisPrimeMessage> uisPrimeMessages;

    /* compiled from: DestinationRecommendationAnalytics.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Ldn/k2$a;", "", "", UisPrimeMicroMessage.JSON_PROPERTY_SCHEMA_NAME, UisPrimeMicroMessage.JSON_PROPERTY_MESSAGE_CONTENT, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dn.k2$a, reason: from toString */
    public static final /* data */ class UisPrimeMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String schemaName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String messageContent;

        public UisPrimeMessage(@NotNull String schemaName, @NotNull String messageContent) {
            Intrinsics.checkNotNullParameter(schemaName, "schemaName");
            Intrinsics.checkNotNullParameter(messageContent, "messageContent");
            this.schemaName = schemaName;
            this.messageContent = messageContent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getMessageContent() {
            return this.messageContent;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getSchemaName() {
            return this.schemaName;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UisPrimeMessage)) {
                return false;
            }
            UisPrimeMessage uisPrimeMessage = (UisPrimeMessage) other;
            return Intrinsics.m123810e(this.schemaName, uisPrimeMessage.schemaName) && Intrinsics.m123810e(this.messageContent, uisPrimeMessage.messageContent);
        }

        public int hashCode() {
            return (this.schemaName.hashCode() * 31) + this.messageContent.hashCode();
        }

        @NotNull
        public String toString() {
            return "UisPrimeMessage(schemaName=" + this.schemaName + ", messageContent=" + this.messageContent + ")";
        }
    }

    public DestinationRecommendationAnalytics(@NotNull String linkName, @NotNull String referrerId, vr0 vr0Var, @NotNull List<UisPrimeMessage> uisPrimeMessages) {
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        Intrinsics.checkNotNullParameter(referrerId, "referrerId");
        Intrinsics.checkNotNullParameter(uisPrimeMessages, "uisPrimeMessages");
        this.linkName = linkName;
        this.referrerId = referrerId;
        this.eventType = vr0Var;
        this.uisPrimeMessages = uisPrimeMessages;
    }

    /* renamed from: a, reason: from getter */
    public final vr0 getEventType() {
        return this.eventType;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getLinkName() {
        return this.linkName;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getReferrerId() {
        return this.referrerId;
    }

    @NotNull
    /* renamed from: d */
    public final List<UisPrimeMessage> m66101d() {
        return this.uisPrimeMessages;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DestinationRecommendationAnalytics)) {
            return false;
        }
        DestinationRecommendationAnalytics destinationRecommendationAnalytics = (DestinationRecommendationAnalytics) other;
        return Intrinsics.m123810e(this.linkName, destinationRecommendationAnalytics.linkName) && Intrinsics.m123810e(this.referrerId, destinationRecommendationAnalytics.referrerId) && this.eventType == destinationRecommendationAnalytics.eventType && Intrinsics.m123810e(this.uisPrimeMessages, destinationRecommendationAnalytics.uisPrimeMessages);
    }

    public int hashCode() {
        int iHashCode = ((this.linkName.hashCode() * 31) + this.referrerId.hashCode()) * 31;
        vr0 vr0Var = this.eventType;
        return ((iHashCode + (vr0Var == null ? 0 : vr0Var.hashCode())) * 31) + this.uisPrimeMessages.hashCode();
    }

    @NotNull
    public String toString() {
        return "DestinationRecommendationAnalytics(linkName=" + this.linkName + ", referrerId=" + this.referrerId + ", eventType=" + this.eventType + ", uisPrimeMessages=" + this.uisPrimeMessages + ")";
    }
}
