package p211ej;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p415lq.EGUisMicroMessage;

/* compiled from: ClientSideAnalyticsListFragment.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0018B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\rR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0016\u0010!¨\u0006\""}, m122960d2 = {"Lej/x;", "Lma/m0;", "Lmd0/vr0;", ProductTemplateFailureEventKeys.EVENT_TYPE, "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "", "Lej/x$a;", "uisPrimeMessages", "<init>", "(Lmd0/vr0;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmd0/vr0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/vr0;", "e", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "b", "g", "Ljava/util/List;", "()Ljava/util/List;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ej.x, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ClientSideAnalyticsListFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final vr0 eventType;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String referrerId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String linkName;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<UisPrimeMessage> uisPrimeMessages;

    /* compiled from: ClientSideAnalyticsListFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lej/x$a;", "", "", "__typename", "Llq/z0;", "eGUisMicroMessage", "<init>", "(Ljava/lang/String;Llq/z0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/z0;", "()Llq/z0;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ej.x$a, reason: from toString */
    public static final /* data */ class UisPrimeMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGUisMicroMessage eGUisMicroMessage;

        public UisPrimeMessage(@NotNull String __typename, @NotNull EGUisMicroMessage eGUisMicroMessage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGUisMicroMessage, "eGUisMicroMessage");
            this.__typename = __typename;
            this.eGUisMicroMessage = eGUisMicroMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGUisMicroMessage getEGUisMicroMessage() {
            return this.eGUisMicroMessage;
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
            if (!(other instanceof UisPrimeMessage)) {
                return false;
            }
            UisPrimeMessage uisPrimeMessage = (UisPrimeMessage) other;
            return Intrinsics.m123810e(this.__typename, uisPrimeMessage.__typename) && Intrinsics.m123810e(this.eGUisMicroMessage, uisPrimeMessage.eGUisMicroMessage);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGUisMicroMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "UisPrimeMessage(__typename=" + this.__typename + ", eGUisMicroMessage=" + this.eGUisMicroMessage + ")";
        }
    }

    public ClientSideAnalyticsListFragment(vr0 vr0Var, @NotNull String referrerId, @NotNull String linkName, @NotNull List<UisPrimeMessage> uisPrimeMessages) {
        Intrinsics.checkNotNullParameter(referrerId, "referrerId");
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        Intrinsics.checkNotNullParameter(uisPrimeMessages, "uisPrimeMessages");
        this.eventType = vr0Var;
        this.referrerId = referrerId;
        this.linkName = linkName;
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
    public final List<UisPrimeMessage> m74017d() {
        return this.uisPrimeMessages;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClientSideAnalyticsListFragment)) {
            return false;
        }
        ClientSideAnalyticsListFragment clientSideAnalyticsListFragment = (ClientSideAnalyticsListFragment) other;
        return this.eventType == clientSideAnalyticsListFragment.eventType && Intrinsics.m123810e(this.referrerId, clientSideAnalyticsListFragment.referrerId) && Intrinsics.m123810e(this.linkName, clientSideAnalyticsListFragment.linkName) && Intrinsics.m123810e(this.uisPrimeMessages, clientSideAnalyticsListFragment.uisPrimeMessages);
    }

    public int hashCode() {
        vr0 vr0Var = this.eventType;
        return ((((((vr0Var == null ? 0 : vr0Var.hashCode()) * 31) + this.referrerId.hashCode()) * 31) + this.linkName.hashCode()) * 31) + this.uisPrimeMessages.hashCode();
    }

    @NotNull
    public String toString() {
        return "ClientSideAnalyticsListFragment(eventType=" + this.eventType + ", referrerId=" + this.referrerId + ", linkName=" + this.linkName + ", uisPrimeMessages=" + this.uisPrimeMessages + ")";
    }
}
