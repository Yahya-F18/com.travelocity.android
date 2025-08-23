package jg1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import kg1.C40429e0;
import kg1.C40431f0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.OptionalContextInput;
import md0.v33;
import ng1.C55063f;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: CommunicationCenterQuery.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004-&),B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001e\u0010\fJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+¨\u0006."}, m122960d2 = {"Ljg1/e;", "Lma/y0;", "Ljg1/e$d;", "Lmd0/u40;", "contextInput", "Lma/w0;", "Lmd0/cj2;", "optionalContextInput", "<init>", "(Lmd0/u40;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jg1.e, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class CommunicationCenterQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f140459d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput contextInput;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<OptionalContextInput> optionalContextInput;

    /* compiled from: CommunicationCenterQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ljg1/e$a;", "", "Ljg1/e$b;", "communicationCenterNotifications", "<init>", "(Ljg1/e$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljg1/e$b;", "()Ljg1/e$b;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jg1.e$a, reason: from toString */
    public static final /* data */ class CommunicationCenter {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final CommunicationCenterNotifications communicationCenterNotifications;

        public CommunicationCenter(@NotNull CommunicationCenterNotifications communicationCenterNotifications) {
            Intrinsics.checkNotNullParameter(communicationCenterNotifications, "communicationCenterNotifications");
            this.communicationCenterNotifications = communicationCenterNotifications;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CommunicationCenterNotifications getCommunicationCenterNotifications() {
            return this.communicationCenterNotifications;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CommunicationCenter) && Intrinsics.m123810e(this.communicationCenterNotifications, ((CommunicationCenter) other).communicationCenterNotifications);
        }

        public int hashCode() {
            return this.communicationCenterNotifications.hashCode();
        }

        @NotNull
        public String toString() {
            return "CommunicationCenter(communicationCenterNotifications=" + this.communicationCenterNotifications + ")";
        }
    }

    /* compiled from: CommunicationCenterQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljg1/e$b;", "", "", "__typename", "Llg1/x2;", "communicationCenterNotifications", "<init>", "(Ljava/lang/String;Llg1/x2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llg1/x2;", "()Llg1/x2;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jg1.e$b, reason: from toString */
    public static final /* data */ class CommunicationCenterNotifications {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final lg1.CommunicationCenterNotifications communicationCenterNotifications;

        public CommunicationCenterNotifications(@NotNull String __typename, @NotNull lg1.CommunicationCenterNotifications communicationCenterNotifications) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(communicationCenterNotifications, "communicationCenterNotifications");
            this.__typename = __typename;
            this.communicationCenterNotifications = communicationCenterNotifications;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final lg1.CommunicationCenterNotifications getCommunicationCenterNotifications() {
            return this.communicationCenterNotifications;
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
            if (!(other instanceof CommunicationCenterNotifications)) {
                return false;
            }
            CommunicationCenterNotifications communicationCenterNotifications = (CommunicationCenterNotifications) other;
            return Intrinsics.m123810e(this.__typename, communicationCenterNotifications.__typename) && Intrinsics.m123810e(this.communicationCenterNotifications, communicationCenterNotifications.communicationCenterNotifications);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.communicationCenterNotifications.hashCode();
        }

        @NotNull
        public String toString() {
            return "CommunicationCenterNotifications(__typename=" + this.__typename + ", communicationCenterNotifications=" + this.communicationCenterNotifications + ")";
        }
    }

    /* compiled from: CommunicationCenterQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ljg1/e$c;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jg1.e$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m109351a() {
            return "query CommunicationCenterQuery($contextInput: ContextInput!, $optionalContextInput: OptionalContextInput) { communicationCenter(context: $contextInput) { communicationCenterNotifications(optionalContext: $optionalContextInput) { __typename ...communicationCenterNotifications } } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment communicationCenterUiLinkAction on UILinkAction { accessibility resource { value } target analytics { __typename ...clientSideAnalytics } }  fragment icon on Icon { id description size token theme title spotLight }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment communicationCenterButton on CommunicationCenterButton { action { __typename ...communicationCenterUiLinkAction } button { __typename ...egdsButton } }  fragment egdsText on EGDSText { text }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment emptyState on CommunicationCenterEmptyState { actions { __typename ...communicationCenterButton } body { __typename ...egdsText } image { __typename ...image } title { __typename ...egdsStylizedText } emptyStateType impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment communicationCenterNotificationUserAction on CommunicationCenterNotificationUserAction { icon { __typename ...icon } revealActions { __typename ...clientSideAnalytics } secondaryText { __typename ...egdsStylizedText } text { __typename ...egdsStylizedText } type }  fragment communicationCenterNotificationMoreMenu on CommunicationCenterNotificationMoreMenu { accessibilityLabel userActions { __typename ...communicationCenterNotificationUserAction } }  fragment communicationCenterNotificationCard on CommunicationCenterNotificationCard { backgroundImage { __typename ...image } body { __typename ...egdsStylizedText } cardId icon { __typename ...icon } links { __typename ...egdsStandardLink } revealActions { __typename ...clientSideAnalytics } state timeStamp { __typename ...egdsStylizedText } title { __typename ...egdsStylizedText } type userActions { __typename ...communicationCenterNotificationUserAction } moreMenuButton { __typename ...communicationCenterNotificationMoreMenu } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment communicationCenterImage on CommunicationCenterImage { image { __typename ...image } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment communicationCenterLink on CommunicationCenterLink { action { __typename ...uiLinkAction } text }  fragment bookingConfirmationViewReceiptCard on BookingConfirmationViewReceiptCard { icon { __typename ...icon } link { __typename ...communicationCenterLink } message theme }  fragment communicationCenterBookingConfirmationNotificationCard on BookingConfirmationNotificationCard { backgroundImage { __typename ...image } body { __typename ...egdsStylizedText } cardId deeplink { __typename ...egdsStandardLink } icon { __typename ...icon } image { __typename ...communicationCenterImage } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } moreMenuButton { __typename ...communicationCenterNotificationMoreMenu } revealActions { __typename ...clientSideAnalytics } state timeStamp { __typename ...egdsStylizedText } title { __typename ...egdsStylizedText } userActions { __typename ...communicationCenterNotificationUserAction } viewReceiptCard { __typename ...bookingConfirmationViewReceiptCard } }  fragment banner on CommunicationCenterBanner { action { __typename ...communicationCenterButton } icon { __typename ...icon } theme title impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment actionCards on CommunicationCenterActionCard { image { __typename ...image } heading { __typename ...egdsStylizedText } body { __typename ...egdsStylizedText } links { __typename ...egdsStandardLink } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment communicationCenterNotifications on CommunicationCenterNotifications { emptyState { __typename ...emptyState } heading { __typename ...egdsStylizedText } notifications { __typename ...communicationCenterNotificationCard } genericNotifications { __typename ...communicationCenterNotificationCard ...communicationCenterBookingConfirmationNotificationCard } redirectPath showAllButton { __typename ...egdsButton } banner { __typename ...banner } actionCards { __typename ...actionCards } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } revealActions { __typename ...clientSideAnalytics } }";
        }

        public Companion() {
        }
    }

    /* compiled from: CommunicationCenterQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ljg1/e$d;", "Lma/y0$a;", "Ljg1/e$a;", "communicationCenter", "<init>", "(Ljg1/e$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljg1/e$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljg1/e$a;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jg1.e$d, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final CommunicationCenter communicationCenter;

        public Data(@NotNull CommunicationCenter communicationCenter) {
            Intrinsics.checkNotNullParameter(communicationCenter, "communicationCenter");
            this.communicationCenter = communicationCenter;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CommunicationCenter getCommunicationCenter() {
            return this.communicationCenter;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.communicationCenter, ((Data) other).communicationCenter);
        }

        public int hashCode() {
            return this.communicationCenter.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(communicationCenter=" + this.communicationCenter + ")";
        }
    }

    public CommunicationCenterQuery(@NotNull ContextInput contextInput, @NotNull AbstractC46506w0<OptionalContextInput> optionalContextInput) {
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(optionalContextInput, "optionalContextInput");
        this.contextInput = contextInput;
        this.optionalContextInput = optionalContextInput;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContextInput() {
        return this.contextInput;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C40429e0.f157288a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<OptionalContextInput> m109347b() {
        return this.optionalContextInput;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m109351a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommunicationCenterQuery)) {
            return false;
        }
        CommunicationCenterQuery communicationCenterQuery = (CommunicationCenterQuery) other;
        return Intrinsics.m123810e(this.contextInput, communicationCenterQuery.contextInput) && Intrinsics.m123810e(this.optionalContextInput, communicationCenterQuery.optionalContextInput);
    }

    public int hashCode() {
        return (this.contextInput.hashCode() * 31) + this.optionalContextInput.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "69f7a42f1e351cbe0a4aefb76ce1c75d31b493f4a4b1dccfa3bed2a942085488";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "CommunicationCenterQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C55063f.f217869a.m171308a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C40431f0.f157294a.m121423a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "CommunicationCenterQuery(contextInput=" + this.contextInput + ", optionalContextInput=" + this.optionalContextInput + ")";
    }

    public /* synthetic */ CommunicationCenterQuery(ContextInput u40Var, AbstractC46506w0 abstractC46506w0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(u40Var, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0);
    }
}
