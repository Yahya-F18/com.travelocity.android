package ke;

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

/* compiled from: ClientSideIncludeUISPrimeAnalytics.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0019B?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u000eR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001b\u0010\"R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00078\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b\u0017\u0010\"¨\u0006$"}, m122960d2 = {"Lke/p;", "Lma/m0;", "Lmd0/vr0;", ProductTemplateFailureEventKeys.EVENT_TYPE, "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "", "urls", "Lke/p$a;", "uisPrimeMessages", "<init>", "(Lmd0/vr0;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmd0/vr0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/vr0;", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "Ljava/util/List;", "()Ljava/util/List;", "h", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ke.p, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class ClientSideIncludeUISPrimeAnalytics implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final vr0 eventType;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String linkName;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String referrerId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<String> urls;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<UisPrimeMessage> uisPrimeMessages;

    /* compiled from: ClientSideIncludeUISPrimeAnalytics.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lke/p$a;", "", "", UisPrimeMicroMessage.JSON_PROPERTY_MESSAGE_CONTENT, UisPrimeMicroMessage.JSON_PROPERTY_SCHEMA_NAME, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke.p$a, reason: from toString */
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

    public ClientSideIncludeUISPrimeAnalytics(vr0 vr0Var, @NotNull String linkName, @NotNull String referrerId, List<String> list, @NotNull List<UisPrimeMessage> uisPrimeMessages) {
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        Intrinsics.checkNotNullParameter(referrerId, "referrerId");
        Intrinsics.checkNotNullParameter(uisPrimeMessages, "uisPrimeMessages");
        this.eventType = vr0Var;
        this.linkName = linkName;
        this.referrerId = referrerId;
        this.urls = list;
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
    public final List<UisPrimeMessage> m120841d() {
        return this.uisPrimeMessages;
    }

    /* renamed from: e */
    public final List<String> m120842e() {
        return this.urls;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClientSideIncludeUISPrimeAnalytics)) {
            return false;
        }
        ClientSideIncludeUISPrimeAnalytics clientSideIncludeUISPrimeAnalytics = (ClientSideIncludeUISPrimeAnalytics) other;
        return this.eventType == clientSideIncludeUISPrimeAnalytics.eventType && Intrinsics.m123810e(this.linkName, clientSideIncludeUISPrimeAnalytics.linkName) && Intrinsics.m123810e(this.referrerId, clientSideIncludeUISPrimeAnalytics.referrerId) && Intrinsics.m123810e(this.urls, clientSideIncludeUISPrimeAnalytics.urls) && Intrinsics.m123810e(this.uisPrimeMessages, clientSideIncludeUISPrimeAnalytics.uisPrimeMessages);
    }

    public int hashCode() {
        vr0 vr0Var = this.eventType;
        int iHashCode = (((((vr0Var == null ? 0 : vr0Var.hashCode()) * 31) + this.linkName.hashCode()) * 31) + this.referrerId.hashCode()) * 31;
        List<String> list = this.urls;
        return ((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + this.uisPrimeMessages.hashCode();
    }

    @NotNull
    public String toString() {
        return "ClientSideIncludeUISPrimeAnalytics(eventType=" + this.eventType + ", linkName=" + this.linkName + ", referrerId=" + this.referrerId + ", urls=" + this.urls + ", uisPrimeMessages=" + this.uisPrimeMessages + ")";
    }
}
