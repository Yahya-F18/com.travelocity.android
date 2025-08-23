package p244fn;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.destination.navigation.ScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import gn.C30391b;
import gn.C30397h;
import hn.DestinationHeadingExpandoPeek;
import hn.DestinationHeadingGallery;
import hn.DestinationUiSecondaryButton;
import java.io.IOException;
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
import md0.t40;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationLabels;
import p183dn.DestinationRecommendationAnalytics;
import p354jn.C37325a;
import qa.InterfaceC62145g;

/* compiled from: DestinationGuideHeadingQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00020\u0001:\b*1(.234+B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b!\u0010\u000fJ\u0010\u0010\"\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u00162\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u000fR\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00058\u0006¢\u0006\f\n\u0004\b*\u0010,\u001a\u0004\b.\u0010-R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b(\u00100¨\u00065"}, m122960d2 = {"Lfn/a;", "Lma/y0;", "Lfn/a$c;", "", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "Lma/w0;", "", "imageLimit", "Lmd0/t40;", "source", "Lmd0/u40;", "context", "<init>", "(Ljava/lang/String;Lma/w0;Lma/w0;Lmd0/u40;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lma/w0;", "()Lma/w0;", "d", "Lmd0/u40;", "()Lmd0/u40;", "e", PhoneLaunchActivity.TAG, "g", "h", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fn.a, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class DestinationGuideHeadingQuery implements InterfaceC46510y0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f101802f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String placeId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Integer> imageLimit;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<t40> source;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* compiled from: DestinationGuideHeadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfn/a$a;", "", "", "__typename", "Lhn/t;", "destinationUiSecondaryButton", "<init>", "(Ljava/lang/String;Lhn/t;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lhn/t;", "()Lhn/t;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fn.a$a, reason: from toString */
    public static final /* data */ class Button {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DestinationUiSecondaryButton destinationUiSecondaryButton;

        public Button(@NotNull String __typename, @NotNull DestinationUiSecondaryButton destinationUiSecondaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(destinationUiSecondaryButton, "destinationUiSecondaryButton");
            this.__typename = __typename;
            this.destinationUiSecondaryButton = destinationUiSecondaryButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DestinationUiSecondaryButton getDestinationUiSecondaryButton() {
            return this.destinationUiSecondaryButton;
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
            if (!(other instanceof Button)) {
                return false;
            }
            Button button = (Button) other;
            return Intrinsics.m123810e(this.__typename, button.__typename) && Intrinsics.m123810e(this.destinationUiSecondaryButton, button.destinationUiSecondaryButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.destinationUiSecondaryButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "Button(__typename=" + this.__typename + ", destinationUiSecondaryButton=" + this.destinationUiSecondaryButton + ")";
        }
    }

    /* compiled from: DestinationGuideHeadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lfn/a$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fn.a$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m82133a() {
            return "query DestinationGuideHeading($placeId: String!, $imageLimit: Int, $source: ContentSource, $context: ContextInput!) { destinationHeading(headingCriteria: { imageLimit: $imageLimit placeId: $placeId source: $source } , context: $context) { button { __typename ...destinationUiSecondaryButton } title description subtitle destinationBadges { __typename ...destinationLabels } expandoPeek { __typename ...destinationHeadingExpandoPeek } gallery { __typename ...destinationHeadingGallery } impression { __typename ...destinationRecommendationAnalytics } } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment icon on Icon { id description size token theme title spotLight }  fragment destinationUiSecondaryButton on UISecondaryButton { action { __typename ...uiLinkAction } accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment destinationLabels on DestinationBadges { accessibility badges { accessibility impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } text } }  fragment destinationRecommendationAnalytics on ClientSideAnalytics { linkName referrerId eventType uisPrimeMessages { schemaName messageContent } }  fragment destinationHeadingExpandoPeek on EGDSExpandoPeek { collapsedLabel expanded expandedLabel expandAnalytics { __typename ...destinationRecommendationAnalytics } collapseAnalytics { __typename ...destinationRecommendationAnalytics } }  fragment destinationHeadingImage on Image { description url }  fragment destinationHeadingAttribution on EGDSSpannableText { text contents { __typename text ... on EGDSStandardLink { action { accessibility target resource { value } } } } }  fragment destinationHeadingGallery on DestinationGallery { items { __typename ... on DestinationImageGalleryItem { impression { __typename ...destinationRecommendationAnalytics } image { __typename ...destinationHeadingImage } attribution { __typename ...destinationHeadingAttribution } } } }";
        }

        public Companion() {
        }
    }

    /* compiled from: DestinationGuideHeadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lfn/a$c;", "Lma/y0$a;", "Lfn/a$e;", "destinationHeading", "<init>", "(Lfn/a$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lfn/a$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lfn/a$e;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fn.a$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final DestinationHeading destinationHeading;

        public Data(DestinationHeading destinationHeading) {
            this.destinationHeading = destinationHeading;
        }

        /* renamed from: a, reason: from getter */
        public final DestinationHeading getDestinationHeading() {
            return this.destinationHeading;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.destinationHeading, ((Data) other).destinationHeading);
        }

        public int hashCode() {
            DestinationHeading destinationHeading = this.destinationHeading;
            if (destinationHeading == null) {
                return 0;
            }
            return destinationHeading.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(destinationHeading=" + this.destinationHeading + ")";
        }
    }

    /* compiled from: DestinationGuideHeadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfn/a$d;", "", "", "__typename", "Ldn/z1;", "destinationLabels", "<init>", "(Ljava/lang/String;Ldn/z1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldn/z1;", "()Ldn/z1;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fn.a$d, reason: from toString */
    public static final /* data */ class DestinationBadges {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DestinationLabels destinationLabels;

        public DestinationBadges(@NotNull String __typename, @NotNull DestinationLabels destinationLabels) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(destinationLabels, "destinationLabels");
            this.__typename = __typename;
            this.destinationLabels = destinationLabels;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DestinationLabels getDestinationLabels() {
            return this.destinationLabels;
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
            if (!(other instanceof DestinationBadges)) {
                return false;
            }
            DestinationBadges destinationBadges = (DestinationBadges) other;
            return Intrinsics.m123810e(this.__typename, destinationBadges.__typename) && Intrinsics.m123810e(this.destinationLabels, destinationBadges.destinationLabels);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.destinationLabels.hashCode();
        }

        @NotNull
        public String toString() {
            return "DestinationBadges(__typename=" + this.__typename + ", destinationLabels=" + this.destinationLabels + ")";
        }
    }

    /* compiled from: DestinationGuideHeadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0013R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\u001e\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010\u0013R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b!\u0010&R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\"\u0010)R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b#\u0010*\u001a\u0004\b$\u0010+R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b \u0010,\u001a\u0004\b'\u0010-¨\u0006."}, m122960d2 = {"Lfn/a$e;", "", "Lfn/a$a;", "button", "", "title", "description", NotificationMessage.NOTIF_KEY_SUB_TITLE, "Lfn/a$d;", "destinationBadges", "Lfn/a$f;", "expandoPeek", "Lfn/a$g;", "gallery", "Lfn/a$h;", "impression", "<init>", "(Lfn/a$a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfn/a$d;Lfn/a$f;Lfn/a$g;Lfn/a$h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lfn/a$a;", "()Lfn/a$a;", "b", "Ljava/lang/String;", "h", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "g", "e", "Lfn/a$d;", "()Lfn/a$d;", PhoneLaunchActivity.TAG, "Lfn/a$f;", "()Lfn/a$f;", "Lfn/a$g;", "()Lfn/a$g;", "Lfn/a$h;", "()Lfn/a$h;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fn.a$e, reason: from toString */
    public static final /* data */ class DestinationHeading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Button button;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String description;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String subtitle;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final DestinationBadges destinationBadges;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final ExpandoPeek expandoPeek;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final Gallery gallery;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final Impression impression;

        public DestinationHeading(Button button, @NotNull String title, String str, String str2, @NotNull DestinationBadges destinationBadges, ExpandoPeek expandoPeek, @NotNull Gallery gallery, @NotNull Impression impression) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(destinationBadges, "destinationBadges");
            Intrinsics.checkNotNullParameter(gallery, "gallery");
            Intrinsics.checkNotNullParameter(impression, "impression");
            this.button = button;
            this.title = title;
            this.description = str;
            this.subtitle = str2;
            this.destinationBadges = destinationBadges;
            this.expandoPeek = expandoPeek;
            this.gallery = gallery;
            this.impression = impression;
        }

        /* renamed from: a, reason: from getter */
        public final Button getButton() {
            return this.button;
        }

        /* renamed from: b, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final DestinationBadges getDestinationBadges() {
            return this.destinationBadges;
        }

        /* renamed from: d, reason: from getter */
        public final ExpandoPeek getExpandoPeek() {
            return this.expandoPeek;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final Gallery getGallery() {
            return this.gallery;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DestinationHeading)) {
                return false;
            }
            DestinationHeading destinationHeading = (DestinationHeading) other;
            return Intrinsics.m123810e(this.button, destinationHeading.button) && Intrinsics.m123810e(this.title, destinationHeading.title) && Intrinsics.m123810e(this.description, destinationHeading.description) && Intrinsics.m123810e(this.subtitle, destinationHeading.subtitle) && Intrinsics.m123810e(this.destinationBadges, destinationHeading.destinationBadges) && Intrinsics.m123810e(this.expandoPeek, destinationHeading.expandoPeek) && Intrinsics.m123810e(this.gallery, destinationHeading.gallery) && Intrinsics.m123810e(this.impression, destinationHeading.impression);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final Impression getImpression() {
            return this.impression;
        }

        /* renamed from: g, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        @NotNull
        /* renamed from: h, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            Button button = this.button;
            int iHashCode = (((button == null ? 0 : button.hashCode()) * 31) + this.title.hashCode()) * 31;
            String str = this.description;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.subtitle;
            int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.destinationBadges.hashCode()) * 31;
            ExpandoPeek expandoPeek = this.expandoPeek;
            return ((((iHashCode3 + (expandoPeek != null ? expandoPeek.hashCode() : 0)) * 31) + this.gallery.hashCode()) * 31) + this.impression.hashCode();
        }

        @NotNull
        public String toString() {
            return "DestinationHeading(button=" + this.button + ", title=" + this.title + ", description=" + this.description + ", subtitle=" + this.subtitle + ", destinationBadges=" + this.destinationBadges + ", expandoPeek=" + this.expandoPeek + ", gallery=" + this.gallery + ", impression=" + this.impression + ")";
        }
    }

    /* compiled from: DestinationGuideHeadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfn/a$f;", "", "", "__typename", "Lhn/g;", "destinationHeadingExpandoPeek", "<init>", "(Ljava/lang/String;Lhn/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lhn/g;", "()Lhn/g;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fn.a$f, reason: from toString */
    public static final /* data */ class ExpandoPeek {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DestinationHeadingExpandoPeek destinationHeadingExpandoPeek;

        public ExpandoPeek(@NotNull String __typename, @NotNull DestinationHeadingExpandoPeek destinationHeadingExpandoPeek) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(destinationHeadingExpandoPeek, "destinationHeadingExpandoPeek");
            this.__typename = __typename;
            this.destinationHeadingExpandoPeek = destinationHeadingExpandoPeek;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DestinationHeadingExpandoPeek getDestinationHeadingExpandoPeek() {
            return this.destinationHeadingExpandoPeek;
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
            if (!(other instanceof ExpandoPeek)) {
                return false;
            }
            ExpandoPeek expandoPeek = (ExpandoPeek) other;
            return Intrinsics.m123810e(this.__typename, expandoPeek.__typename) && Intrinsics.m123810e(this.destinationHeadingExpandoPeek, expandoPeek.destinationHeadingExpandoPeek);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.destinationHeadingExpandoPeek.hashCode();
        }

        @NotNull
        public String toString() {
            return "ExpandoPeek(__typename=" + this.__typename + ", destinationHeadingExpandoPeek=" + this.destinationHeadingExpandoPeek + ")";
        }
    }

    /* compiled from: DestinationGuideHeadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfn/a$g;", "", "", "__typename", "Lhn/k;", "destinationHeadingGallery", "<init>", "(Ljava/lang/String;Lhn/k;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lhn/k;", "()Lhn/k;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fn.a$g, reason: from toString */
    public static final /* data */ class Gallery {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DestinationHeadingGallery destinationHeadingGallery;

        public Gallery(@NotNull String __typename, @NotNull DestinationHeadingGallery destinationHeadingGallery) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(destinationHeadingGallery, "destinationHeadingGallery");
            this.__typename = __typename;
            this.destinationHeadingGallery = destinationHeadingGallery;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DestinationHeadingGallery getDestinationHeadingGallery() {
            return this.destinationHeadingGallery;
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
            if (!(other instanceof Gallery)) {
                return false;
            }
            Gallery gallery = (Gallery) other;
            return Intrinsics.m123810e(this.__typename, gallery.__typename) && Intrinsics.m123810e(this.destinationHeadingGallery, gallery.destinationHeadingGallery);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.destinationHeadingGallery.hashCode();
        }

        @NotNull
        public String toString() {
            return "Gallery(__typename=" + this.__typename + ", destinationHeadingGallery=" + this.destinationHeadingGallery + ")";
        }
    }

    /* compiled from: DestinationGuideHeadingQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfn/a$h;", "", "", "__typename", "Ldn/k2;", "destinationRecommendationAnalytics", "<init>", "(Ljava/lang/String;Ldn/k2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldn/k2;", "()Ldn/k2;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fn.a$h, reason: from toString */
    public static final /* data */ class Impression {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DestinationRecommendationAnalytics destinationRecommendationAnalytics;

        public Impression(@NotNull String __typename, @NotNull DestinationRecommendationAnalytics destinationRecommendationAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(destinationRecommendationAnalytics, "destinationRecommendationAnalytics");
            this.__typename = __typename;
            this.destinationRecommendationAnalytics = destinationRecommendationAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DestinationRecommendationAnalytics getDestinationRecommendationAnalytics() {
            return this.destinationRecommendationAnalytics;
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
            if (!(other instanceof Impression)) {
                return false;
            }
            Impression impression = (Impression) other;
            return Intrinsics.m123810e(this.__typename, impression.__typename) && Intrinsics.m123810e(this.destinationRecommendationAnalytics, impression.destinationRecommendationAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.destinationRecommendationAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Impression(__typename=" + this.__typename + ", destinationRecommendationAnalytics=" + this.destinationRecommendationAnalytics + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DestinationGuideHeadingQuery(@NotNull String placeId, @NotNull AbstractC46506w0<Integer> imageLimit, @NotNull AbstractC46506w0<? extends t40> source, @NotNull ContextInput context) {
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        Intrinsics.checkNotNullParameter(imageLimit, "imageLimit");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(context, "context");
        this.placeId = placeId;
        this.imageLimit = imageLimit;
        this.source = source;
        this.context = context;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C30391b.f113676a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<Integer> m82128b() {
        return this.imageLimit;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getPlaceId() {
        return this.placeId;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<t40> m82130d() {
        return this.source;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m82133a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DestinationGuideHeadingQuery)) {
            return false;
        }
        DestinationGuideHeadingQuery destinationGuideHeadingQuery = (DestinationGuideHeadingQuery) other;
        return Intrinsics.m123810e(this.placeId, destinationGuideHeadingQuery.placeId) && Intrinsics.m123810e(this.imageLimit, destinationGuideHeadingQuery.imageLimit) && Intrinsics.m123810e(this.source, destinationGuideHeadingQuery.source) && Intrinsics.m123810e(this.context, destinationGuideHeadingQuery.context);
    }

    public int hashCode() {
        return (((((this.placeId.hashCode() * 31) + this.imageLimit.hashCode()) * 31) + this.source.hashCode()) * 31) + this.context.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "368807687edd11b2d88b54a3fd99dd1a570eddbbe47231a450074a1c4b8f4194";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "DestinationGuideHeading";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C37325a.f143338a.m111565a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C30397h.f113694a.m90780a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "DestinationGuideHeadingQuery(placeId=" + this.placeId + ", imageLimit=" + this.imageLimit + ", source=" + this.source + ", context=" + this.context + ")";
    }
}
