package p517pq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeMicroMessage;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsClientSideImpressionEventAnalytics.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0018B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\rR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0016\u0010\u001fR\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b\u0019\u0010\u001f¨\u0006!"}, m122960d2 = {"Lpq/p;", "Lma/m0;", "", "event", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "", "Lpq/p$a;", "uisPrimeMessages", "urls", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "Ljava/util/List;", "()Ljava/util/List;", "h", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pq.p, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsClientSideImpressionEventAnalytics implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String event;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String linkName;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String referrerId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<UisPrimeMessage> uisPrimeMessages;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<String> urls;

    /* compiled from: FlightsClientSideImpressionEventAnalytics.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lpq/p$a;", "", "", UisPrimeMicroMessage.JSON_PROPERTY_MESSAGE_CONTENT, UisPrimeMicroMessage.JSON_PROPERTY_SCHEMA_NAME, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pq.p$a, reason: from toString */
    public static final /* data */ class UisPrimeMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String messageContent;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String schemaName;

        public UisPrimeMessage(@NotNull String messageContent, @NotNull String schemaName) {
            Intrinsics.checkNotNullParameter(messageContent, "messageContent");
            Intrinsics.checkNotNullParameter(schemaName, "schemaName");
            this.messageContent = messageContent;
            this.schemaName = schemaName;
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
            return Intrinsics.m123810e(this.messageContent, uisPrimeMessage.messageContent) && Intrinsics.m123810e(this.schemaName, uisPrimeMessage.schemaName);
        }

        public int hashCode() {
            return (this.messageContent.hashCode() * 31) + this.schemaName.hashCode();
        }

        @NotNull
        public String toString() {
            return "UisPrimeMessage(messageContent=" + this.messageContent + ", schemaName=" + this.schemaName + ")";
        }
    }

    public FlightsClientSideImpressionEventAnalytics(@NotNull String event, String str, @NotNull String referrerId, @NotNull List<UisPrimeMessage> uisPrimeMessages, List<String> list) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(referrerId, "referrerId");
        Intrinsics.checkNotNullParameter(uisPrimeMessages, "uisPrimeMessages");
        this.event = event;
        this.linkName = str;
        this.referrerId = referrerId;
        this.uisPrimeMessages = uisPrimeMessages;
        this.urls = list;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getEvent() {
        return this.event;
    }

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
    public final List<UisPrimeMessage> m190117d() {
        return this.uisPrimeMessages;
    }

    /* renamed from: e */
    public final List<String> m190118e() {
        return this.urls;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsClientSideImpressionEventAnalytics)) {
            return false;
        }
        FlightsClientSideImpressionEventAnalytics flightsClientSideImpressionEventAnalytics = (FlightsClientSideImpressionEventAnalytics) other;
        return Intrinsics.m123810e(this.event, flightsClientSideImpressionEventAnalytics.event) && Intrinsics.m123810e(this.linkName, flightsClientSideImpressionEventAnalytics.linkName) && Intrinsics.m123810e(this.referrerId, flightsClientSideImpressionEventAnalytics.referrerId) && Intrinsics.m123810e(this.uisPrimeMessages, flightsClientSideImpressionEventAnalytics.uisPrimeMessages) && Intrinsics.m123810e(this.urls, flightsClientSideImpressionEventAnalytics.urls);
    }

    public int hashCode() {
        int iHashCode = this.event.hashCode() * 31;
        String str = this.linkName;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.referrerId.hashCode()) * 31) + this.uisPrimeMessages.hashCode()) * 31;
        List<String> list = this.urls;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsClientSideImpressionEventAnalytics(event=" + this.event + ", linkName=" + this.linkName + ", referrerId=" + this.referrerId + ", uisPrimeMessages=" + this.uisPrimeMessages + ", urls=" + this.urls + ")";
    }
}
