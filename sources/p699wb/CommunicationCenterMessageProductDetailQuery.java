package p699wb;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge.EgdsGraphicText;
import ge.EgdsHeading;
import ge.EgdsInlineLink;
import ge.EgdsPlainText;
import ge.EgdsStandardBadge;
import ge.EgdsStandardLink;
import ge.EgdsStylizedText;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p706wj.C79522i;
import p734xb.C82076i1;
import p734xb.C82215p1;
import qa.InterfaceC62145g;
import re.CommunicationCenterButton;

/* compiled from: CommunicationCenterMessageProductDetailQuery.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0087\b\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000b*$'+,-./01)B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\nJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001c\u0010\nJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u00112\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010\n¨\u00062"}, m122960d2 = {"Lwb/i;", "Lma/y0;", "Lwb/i$e;", "Lmd0/u40;", "context", "", "messageId", "<init>", "(Lmd0/u40;Ljava/lang/String;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", PhoneLaunchActivity.TAG, "g", "d", "h", "i", "j", "k", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wb.i, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class CommunicationCenterMessageProductDetailQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f324916d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String messageId;

    /* compiled from: CommunicationCenterMessageProductDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0015"}, m122960d2 = {"Lwb/i$a;", "", "Lwb/i$b;", "communicationCenterMessageProductDetail", "<init>", "(Lwb/i$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/i$b;", "()Lwb/i$b;", "getCommunicationCenterMessageProductDetail$annotations", "()V", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.i$a, reason: from toString */
    public static final /* data */ class CommunicationCenter {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final CommunicationCenterMessageProductDetail communicationCenterMessageProductDetail;

        public CommunicationCenter(@NotNull CommunicationCenterMessageProductDetail communicationCenterMessageProductDetail) {
            Intrinsics.checkNotNullParameter(communicationCenterMessageProductDetail, "communicationCenterMessageProductDetail");
            this.communicationCenterMessageProductDetail = communicationCenterMessageProductDetail;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CommunicationCenterMessageProductDetail getCommunicationCenterMessageProductDetail() {
            return this.communicationCenterMessageProductDetail;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CommunicationCenter) && Intrinsics.m123810e(this.communicationCenterMessageProductDetail, ((CommunicationCenter) other).communicationCenterMessageProductDetail);
        }

        public int hashCode() {
            return this.communicationCenterMessageProductDetail.hashCode();
        }

        @NotNull
        public String toString() {
            return "CommunicationCenter(communicationCenterMessageProductDetail=" + this.communicationCenterMessageProductDetail + ")";
        }
    }

    /* compiled from: CommunicationCenterMessageProductDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001d\u0010\"R \u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010\u001b\u0012\u0004\b$\u0010%\u001a\u0004\b \u0010\u0012R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b#\u0010(R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b&\u0010+R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u001c\u0010,\u001a\u0004\b)\u0010-¨\u0006."}, m122960d2 = {"Lwb/i$b;", "", "", "__typename", "Lwb/i$f;", "entityName", "Lwb/i$g;", "entityOwner", "messageId", "Lwb/i$i;", "navigationIcon", "Lwb/i$j;", "status", "Lwb/i$k;", "viewDetailButton", "<init>", "(Ljava/lang/String;Lwb/i$f;Lwb/i$g;Ljava/lang/String;Lwb/i$i;Lwb/i$j;Lwb/i$k;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "g", "b", "Lwb/i$f;", "()Lwb/i$f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwb/i$g;", "()Lwb/i$g;", "d", "getMessageId$annotations", "()V", "e", "Lwb/i$i;", "()Lwb/i$i;", PhoneLaunchActivity.TAG, "Lwb/i$j;", "()Lwb/i$j;", "Lwb/i$k;", "()Lwb/i$k;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.i$b, reason: from toString */
    public static final /* data */ class CommunicationCenterMessageProductDetail {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EntityName entityName;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final EntityOwner entityOwner;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String messageId;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final NavigationIcon navigationIcon;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final Status status;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final ViewDetailButton viewDetailButton;

        public CommunicationCenterMessageProductDetail(@NotNull String __typename, EntityName entityName, EntityOwner entityOwner, @NotNull String messageId, NavigationIcon navigationIcon, Status status, ViewDetailButton viewDetailButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            this.__typename = __typename;
            this.entityName = entityName;
            this.entityOwner = entityOwner;
            this.messageId = messageId;
            this.navigationIcon = navigationIcon;
            this.status = status;
            this.viewDetailButton = viewDetailButton;
        }

        /* renamed from: a, reason: from getter */
        public final EntityName getEntityName() {
            return this.entityName;
        }

        /* renamed from: b, reason: from getter */
        public final EntityOwner getEntityOwner() {
            return this.entityOwner;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getMessageId() {
            return this.messageId;
        }

        /* renamed from: d, reason: from getter */
        public final NavigationIcon getNavigationIcon() {
            return this.navigationIcon;
        }

        /* renamed from: e, reason: from getter */
        public final Status getStatus() {
            return this.status;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CommunicationCenterMessageProductDetail)) {
                return false;
            }
            CommunicationCenterMessageProductDetail communicationCenterMessageProductDetail = (CommunicationCenterMessageProductDetail) other;
            return Intrinsics.m123810e(this.__typename, communicationCenterMessageProductDetail.__typename) && Intrinsics.m123810e(this.entityName, communicationCenterMessageProductDetail.entityName) && Intrinsics.m123810e(this.entityOwner, communicationCenterMessageProductDetail.entityOwner) && Intrinsics.m123810e(this.messageId, communicationCenterMessageProductDetail.messageId) && Intrinsics.m123810e(this.navigationIcon, communicationCenterMessageProductDetail.navigationIcon) && Intrinsics.m123810e(this.status, communicationCenterMessageProductDetail.status) && Intrinsics.m123810e(this.viewDetailButton, communicationCenterMessageProductDetail.viewDetailButton);
        }

        /* renamed from: f, reason: from getter */
        public final ViewDetailButton getViewDetailButton() {
            return this.viewDetailButton;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EntityName entityName = this.entityName;
            int iHashCode2 = (iHashCode + (entityName == null ? 0 : entityName.hashCode())) * 31;
            EntityOwner entityOwner = this.entityOwner;
            int iHashCode3 = (((iHashCode2 + (entityOwner == null ? 0 : entityOwner.hashCode())) * 31) + this.messageId.hashCode()) * 31;
            NavigationIcon navigationIcon = this.navigationIcon;
            int iHashCode4 = (iHashCode3 + (navigationIcon == null ? 0 : navigationIcon.hashCode())) * 31;
            Status status = this.status;
            int iHashCode5 = (iHashCode4 + (status == null ? 0 : status.hashCode())) * 31;
            ViewDetailButton viewDetailButton = this.viewDetailButton;
            return iHashCode5 + (viewDetailButton != null ? viewDetailButton.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CommunicationCenterMessageProductDetail(__typename=" + this.__typename + ", entityName=" + this.entityName + ", entityOwner=" + this.entityOwner + ", messageId=" + this.messageId + ", navigationIcon=" + this.navigationIcon + ", status=" + this.status + ", viewDetailButton=" + this.viewDetailButton + ")";
        }
    }

    /* compiled from: CommunicationCenterMessageProductDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwb/i$c;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.i$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m248579a() {
            return "query communicationCenterMessageProductDetailQuery($context: ContextInput!, $messageId: String!) { communicationCenter(context: $context) { communicationCenterMessageProductDetail(messageId: $messageId) { __typename entityName { __typename ...egdsStylizedText } entityOwner { __typename text contents { __typename ...egdsStylizedText } inlineContent { __typename ...egdsPlainText ...egdsInlineLink ...egdsHeading ...egdsGraphicText ...egdsStandardLink ...egdsStylizedText } } messageId navigationIcon { __typename ...icon } status { __typename ...egdsStandardBadge } viewDetailButton { __typename ...communicationCenterButton } } } }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment icon on Icon { id description size token theme title spotLight }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment communicationCenterUiLinkAction on UILinkAction { accessibility resource { value } target analytics { __typename ...clientSideAnalytics } }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment communicationCenterButton on CommunicationCenterButton { action { __typename ...communicationCenterUiLinkAction } button { __typename ...egdsButton } }";
        }

        public Companion() {
        }
    }

    /* compiled from: CommunicationCenterMessageProductDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/i$d;", "", "", "__typename", "Lge/c9;", "egdsStylizedText", "<init>", "(Ljava/lang/String;Lge/c9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/c9;", "()Lge/c9;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.i$d, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsStylizedText egdsStylizedText;

        public Content(@NotNull String __typename, EgdsStylizedText egdsStylizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsStylizedText = egdsStylizedText;
        }

        /* renamed from: a, reason: from getter */
        public final EgdsStylizedText getEgdsStylizedText() {
            return this.egdsStylizedText;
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
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.egdsStylizedText, content.egdsStylizedText);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsStylizedText egdsStylizedText = this.egdsStylizedText;
            return iHashCode + (egdsStylizedText == null ? 0 : egdsStylizedText.hashCode());
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", egdsStylizedText=" + this.egdsStylizedText + ")";
        }
    }

    /* compiled from: CommunicationCenterMessageProductDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwb/i$e;", "Lma/y0$a;", "Lwb/i$a;", "communicationCenter", "<init>", "(Lwb/i$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwb/i$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwb/i$a;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.i$e, reason: from toString */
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

    /* compiled from: CommunicationCenterMessageProductDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/i$f;", "", "", "__typename", "Lge/c9;", "egdsStylizedText", "<init>", "(Ljava/lang/String;Lge/c9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/c9;", "()Lge/c9;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.i$f, reason: from toString */
    public static final /* data */ class EntityName {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStylizedText egdsStylizedText;

        public EntityName(@NotNull String __typename, @NotNull EgdsStylizedText egdsStylizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStylizedText, "egdsStylizedText");
            this.__typename = __typename;
            this.egdsStylizedText = egdsStylizedText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStylizedText getEgdsStylizedText() {
            return this.egdsStylizedText;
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
            if (!(other instanceof EntityName)) {
                return false;
            }
            EntityName entityName = (EntityName) other;
            return Intrinsics.m123810e(this.__typename, entityName.__typename) && Intrinsics.m123810e(this.egdsStylizedText, entityName.egdsStylizedText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStylizedText.hashCode();
        }

        @NotNull
        public String toString() {
            return "EntityName(__typename=" + this.__typename + ", egdsStylizedText=" + this.egdsStylizedText + ")";
        }
    }

    /* compiled from: CommunicationCenterMessageProductDetailQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\rR&\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0015\u0010\u001bR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u0018\u0010\u001b¨\u0006\u001e"}, m122960d2 = {"Lwb/i$g;", "", "", "__typename", TextNodeElement.JSON_PROPERTY_TEXT, "", "Lwb/i$d;", "contents", "Lwb/i$h;", "inlineContent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "getContents$annotations", "()V", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.i$g, reason: from toString */
    public static final /* data */ class EntityOwner {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Content> contents;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<InlineContent> inlineContent;

        public EntityOwner(@NotNull String __typename, @NotNull String text, @NotNull List<Content> contents, @NotNull List<InlineContent> inlineContent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(contents, "contents");
            Intrinsics.checkNotNullParameter(inlineContent, "inlineContent");
            this.__typename = __typename;
            this.text = text;
            this.contents = contents;
            this.inlineContent = inlineContent;
        }

        @NotNull
        /* renamed from: a */
        public final List<Content> m248585a() {
            return this.contents;
        }

        @NotNull
        /* renamed from: b */
        public final List<InlineContent> m248586b() {
            return this.inlineContent;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EntityOwner)) {
                return false;
            }
            EntityOwner entityOwner = (EntityOwner) other;
            return Intrinsics.m123810e(this.__typename, entityOwner.__typename) && Intrinsics.m123810e(this.text, entityOwner.text) && Intrinsics.m123810e(this.contents, entityOwner.contents) && Intrinsics.m123810e(this.inlineContent, entityOwner.inlineContent);
        }

        public int hashCode() {
            return (((((this.__typename.hashCode() * 31) + this.text.hashCode()) * 31) + this.contents.hashCode()) * 31) + this.inlineContent.hashCode();
        }

        @NotNull
        public String toString() {
            return "EntityOwner(__typename=" + this.__typename + ", text=" + this.text + ", contents=" + this.contents + ", inlineContent=" + this.inlineContent + ")";
        }
    }

    /* compiled from: CommunicationCenterMessageProductDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010%\u001a\u0004\b\u001e\u0010&R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001b\u0010)R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b'\u0010,R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u001d\u0010-\u001a\u0004\b*\u0010.¨\u0006/"}, m122960d2 = {"Lwb/i$h;", "", "", "__typename", "Lge/p6;", "egdsPlainText", "Lge/y4;", "egdsInlineLink", "Lge/g4;", "egdsHeading", "Lge/c4;", "egdsGraphicText", "Lge/x7;", "egdsStandardLink", "Lge/c9;", "egdsStylizedText", "<init>", "(Ljava/lang/String;Lge/p6;Lge/y4;Lge/g4;Lge/c4;Lge/x7;Lge/c9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "g", "b", "Lge/p6;", "d", "()Lge/p6;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lge/y4;", "()Lge/y4;", "Lge/g4;", "()Lge/g4;", "e", "Lge/c4;", "()Lge/c4;", PhoneLaunchActivity.TAG, "Lge/x7;", "()Lge/x7;", "Lge/c9;", "()Lge/c9;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.i$h, reason: from toString */
    public static final /* data */ class InlineContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsPlainText egdsPlainText;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final EgdsInlineLink egdsInlineLink;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final EgdsHeading egdsHeading;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final EgdsGraphicText egdsGraphicText;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final EgdsStandardLink egdsStandardLink;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final EgdsStylizedText egdsStylizedText;

        public InlineContent(@NotNull String __typename, EgdsPlainText egdsPlainText, EgdsInlineLink egdsInlineLink, EgdsHeading egdsHeading, EgdsGraphicText egdsGraphicText, EgdsStandardLink egdsStandardLink, EgdsStylizedText egdsStylizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsPlainText = egdsPlainText;
            this.egdsInlineLink = egdsInlineLink;
            this.egdsHeading = egdsHeading;
            this.egdsGraphicText = egdsGraphicText;
            this.egdsStandardLink = egdsStandardLink;
            this.egdsStylizedText = egdsStylizedText;
        }

        /* renamed from: a, reason: from getter */
        public final EgdsGraphicText getEgdsGraphicText() {
            return this.egdsGraphicText;
        }

        /* renamed from: b, reason: from getter */
        public final EgdsHeading getEgdsHeading() {
            return this.egdsHeading;
        }

        /* renamed from: c, reason: from getter */
        public final EgdsInlineLink getEgdsInlineLink() {
            return this.egdsInlineLink;
        }

        /* renamed from: d, reason: from getter */
        public final EgdsPlainText getEgdsPlainText() {
            return this.egdsPlainText;
        }

        /* renamed from: e, reason: from getter */
        public final EgdsStandardLink getEgdsStandardLink() {
            return this.egdsStandardLink;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InlineContent)) {
                return false;
            }
            InlineContent inlineContent = (InlineContent) other;
            return Intrinsics.m123810e(this.__typename, inlineContent.__typename) && Intrinsics.m123810e(this.egdsPlainText, inlineContent.egdsPlainText) && Intrinsics.m123810e(this.egdsInlineLink, inlineContent.egdsInlineLink) && Intrinsics.m123810e(this.egdsHeading, inlineContent.egdsHeading) && Intrinsics.m123810e(this.egdsGraphicText, inlineContent.egdsGraphicText) && Intrinsics.m123810e(this.egdsStandardLink, inlineContent.egdsStandardLink) && Intrinsics.m123810e(this.egdsStylizedText, inlineContent.egdsStylizedText);
        }

        /* renamed from: f, reason: from getter */
        public final EgdsStylizedText getEgdsStylizedText() {
            return this.egdsStylizedText;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsPlainText egdsPlainText = this.egdsPlainText;
            int iHashCode2 = (iHashCode + (egdsPlainText == null ? 0 : egdsPlainText.hashCode())) * 31;
            EgdsInlineLink egdsInlineLink = this.egdsInlineLink;
            int iHashCode3 = (iHashCode2 + (egdsInlineLink == null ? 0 : egdsInlineLink.hashCode())) * 31;
            EgdsHeading egdsHeading = this.egdsHeading;
            int iHashCode4 = (iHashCode3 + (egdsHeading == null ? 0 : egdsHeading.hashCode())) * 31;
            EgdsGraphicText egdsGraphicText = this.egdsGraphicText;
            int iHashCode5 = (iHashCode4 + (egdsGraphicText == null ? 0 : egdsGraphicText.hashCode())) * 31;
            EgdsStandardLink egdsStandardLink = this.egdsStandardLink;
            int iHashCode6 = (iHashCode5 + (egdsStandardLink == null ? 0 : egdsStandardLink.hashCode())) * 31;
            EgdsStylizedText egdsStylizedText = this.egdsStylizedText;
            return iHashCode6 + (egdsStylizedText != null ? egdsStylizedText.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "InlineContent(__typename=" + this.__typename + ", egdsPlainText=" + this.egdsPlainText + ", egdsInlineLink=" + this.egdsInlineLink + ", egdsHeading=" + this.egdsHeading + ", egdsGraphicText=" + this.egdsGraphicText + ", egdsStandardLink=" + this.egdsStandardLink + ", egdsStylizedText=" + this.egdsStylizedText + ")";
        }
    }

    /* compiled from: CommunicationCenterMessageProductDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/i$i;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.i$i, reason: from toString */
    public static final /* data */ class NavigationIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        public NavigationIcon(@NotNull String __typename, @NotNull Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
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
            if (!(other instanceof NavigationIcon)) {
                return false;
            }
            NavigationIcon navigationIcon = (NavigationIcon) other;
            return Intrinsics.m123810e(this.__typename, navigationIcon.__typename) && Intrinsics.m123810e(this.icon, navigationIcon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavigationIcon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: CommunicationCenterMessageProductDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/i$j;", "", "", "__typename", "Lge/r7;", "egdsStandardBadge", "<init>", "(Ljava/lang/String;Lge/r7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/r7;", "()Lge/r7;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.i$j, reason: from toString */
    public static final /* data */ class Status {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStandardBadge egdsStandardBadge;

        public Status(@NotNull String __typename, @NotNull EgdsStandardBadge egdsStandardBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStandardBadge, "egdsStandardBadge");
            this.__typename = __typename;
            this.egdsStandardBadge = egdsStandardBadge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStandardBadge getEgdsStandardBadge() {
            return this.egdsStandardBadge;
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
            if (!(other instanceof Status)) {
                return false;
            }
            Status status = (Status) other;
            return Intrinsics.m123810e(this.__typename, status.__typename) && Intrinsics.m123810e(this.egdsStandardBadge, status.egdsStandardBadge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStandardBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "Status(__typename=" + this.__typename + ", egdsStandardBadge=" + this.egdsStandardBadge + ")";
        }
    }

    /* compiled from: CommunicationCenterMessageProductDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/i$k;", "", "", "__typename", "Lre/rg;", "communicationCenterButton", "<init>", "(Ljava/lang/String;Lre/rg;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/rg;", "()Lre/rg;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.i$k, reason: from toString */
    public static final /* data */ class ViewDetailButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CommunicationCenterButton communicationCenterButton;

        public ViewDetailButton(@NotNull String __typename, @NotNull CommunicationCenterButton communicationCenterButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(communicationCenterButton, "communicationCenterButton");
            this.__typename = __typename;
            this.communicationCenterButton = communicationCenterButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CommunicationCenterButton getCommunicationCenterButton() {
            return this.communicationCenterButton;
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
            if (!(other instanceof ViewDetailButton)) {
                return false;
            }
            ViewDetailButton viewDetailButton = (ViewDetailButton) other;
            return Intrinsics.m123810e(this.__typename, viewDetailButton.__typename) && Intrinsics.m123810e(this.communicationCenterButton, viewDetailButton.communicationCenterButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.communicationCenterButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "ViewDetailButton(__typename=" + this.__typename + ", communicationCenterButton=" + this.communicationCenterButton + ")";
        }
    }

    public CommunicationCenterMessageProductDetailQuery(@NotNull ContextInput context, @NotNull String messageId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        this.context = context;
        this.messageId = messageId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C82076i1.f339229a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getMessageId() {
        return this.messageId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m248579a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommunicationCenterMessageProductDetailQuery)) {
            return false;
        }
        CommunicationCenterMessageProductDetailQuery communicationCenterMessageProductDetailQuery = (CommunicationCenterMessageProductDetailQuery) other;
        return Intrinsics.m123810e(this.context, communicationCenterMessageProductDetailQuery.context) && Intrinsics.m123810e(this.messageId, communicationCenterMessageProductDetailQuery.messageId);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.messageId.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "b157834bc2af3a86fdf61d4fedb3ef71cd9c257eac0f05ff39dc8344c3eccd54";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "communicationCenterMessageProductDetailQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C79522i.f327985a.m250698a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C82215p1.f339614a.m259977a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "CommunicationCenterMessageProductDetailQuery(context=" + this.context + ", messageId=" + this.messageId + ")";
    }
}
