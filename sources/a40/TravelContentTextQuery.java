package a40;

import b40.C5975d;
import b40.C5987p;
import c40.EMImageFragment;
import c40.RichText;
import c40.TextClickActions;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import e40.C23934a;
import ge.EgdsHeading;
import ge.EgdsSpannableText;
import java.io.IOException;
import java.util.List;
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
import md0.UriContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: TravelContentTextQuery.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0087\b\u0018\u0000 72\b\u0012\u0004\u0012\u00020\u00020\u0001:\u001058209:7;6<=>?4+-Bg\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0007\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0012J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b#\u0010\u0012J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020\u000b2\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b-\u0010/\u001a\u0004\b+\u0010\u0012R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b4\u0010/\u001a\u0004\b4\u0010\u0012R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00078\u0006¢\u0006\f\n\u0004\b5\u00101\u001a\u0004\b5\u00103R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00078\u0006¢\u0006\f\n\u0004\b6\u00101\u001a\u0004\b6\u00103R\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00078\u0006¢\u0006\f\n\u0004\b2\u00101\u001a\u0004\b0\u00103¨\u0006@"}, m122960d2 = {"La40/a;", "Lma/y0;", "La40/a$e;", "Lmd0/u40;", "context", "", "contentTopic", "Lma/w0;", "Lmd0/iz4;", "uriContext", "experienceType", "", "preview", "requestDate", "egPlatformURL", "<init>", "(Lmd0/u40;Ljava/lang/String;Lma/w0;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "g", "()Lma/w0;", "d", "e", PhoneLaunchActivity.TAG, "h", "p", "m", "o", "n", "k", "i", "j", "l", "travel-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a40.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TravelContentTextQuery implements InterfaceC46510y0<Data> {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i */
    public static final int f996i = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String contentTopic;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<UriContextInput> uriContext;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String experienceType;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> preview;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> requestDate;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> egPlatformURL;

    /* compiled from: TravelContentTextQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"La40/a$a;", "", "", "__typename", "Lc40/f;", "textClickActions", "<init>", "(Ljava/lang/String;Lc40/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lc40/f;", "()Lc40/f;", "travel-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a40.a$a, reason: from toString */
    public static final /* data */ class ClickAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TextClickActions textClickActions;

        public ClickAction(@NotNull String __typename, @NotNull TextClickActions textClickActions) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(textClickActions, "textClickActions");
            this.__typename = __typename;
            this.textClickActions = textClickActions;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TextClickActions getTextClickActions() {
            return this.textClickActions;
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
            if (!(other instanceof ClickAction)) {
                return false;
            }
            ClickAction clickAction = (ClickAction) other;
            return Intrinsics.m123810e(this.__typename, clickAction.__typename) && Intrinsics.m123810e(this.textClickActions, clickAction.textClickActions);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.textClickActions.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClickAction(__typename=" + this.__typename + ", textClickActions=" + this.textClickActions + ")";
        }
    }

    /* compiled from: TravelContentTextQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"La40/a$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "travel-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a40.a$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m635a() {
            return "query TravelContentText($context: ContextInput!, $contentTopic: String!, $uriContext: UriContextInput, $experienceType: String!, $preview: Boolean, $requestDate: String, $egPlatformURL: String) { travelExperienceManagerContent(context: $context, uriContext: $uriContext, contentTopic: $contentTopic, experienceType: $experienceType, preview: $preview, requestDate: $requestDate, egPlatformURL: $egPlatformURL) { editorialComponent { content { __typename ... on EMRichTextMediaActions { textComponents { header { __typename ...egdsHeading } subHeader { __typename ...egdsHeading } description { __typename ...egdsHeading ...egdsSpannableText ...richText } serializedDescription } mediaAssets { items { id mediaAssetType media { __typename ... on EMImage { __typename ...EMImageFragment } } } } contentMetadata { contentId } clickActions { __typename ...textClickActions } } } } } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment icon on Icon { id description size token theme title spotLight }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment richText on RichText { value }  fragment EMImageFragment on EMImage { url description sourceSet { src: url aspectRatio size } }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment uiSecondaryButton on UISecondaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment uITertiaryButton on UITertiaryButton { accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment textClickActions on EMClickAction { action { __typename ...uiLinkAction } clickActionType { __typename ...egdsStandardLink ...uiPrimaryButton ...uiSecondaryButton ...uITertiaryButton } description }";
        }

        public Companion() {
        }
    }

    /* compiled from: TravelContentTextQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"La40/a$c;", "", "", "__typename", "La40/a$m;", "onEMRichTextMediaActions", "<init>", "(Ljava/lang/String;La40/a$m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "La40/a$m;", "()La40/a$m;", "travel-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a40.a$c, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnEMRichTextMediaActions onEMRichTextMediaActions;

        public Content(@NotNull String __typename, OnEMRichTextMediaActions onEMRichTextMediaActions) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onEMRichTextMediaActions = onEMRichTextMediaActions;
        }

        /* renamed from: a, reason: from getter */
        public final OnEMRichTextMediaActions getOnEMRichTextMediaActions() {
            return this.onEMRichTextMediaActions;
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
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.onEMRichTextMediaActions, content.onEMRichTextMediaActions);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnEMRichTextMediaActions onEMRichTextMediaActions = this.onEMRichTextMediaActions;
            return iHashCode + (onEMRichTextMediaActions == null ? 0 : onEMRichTextMediaActions.hashCode());
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", onEMRichTextMediaActions=" + this.onEMRichTextMediaActions + ")";
        }
    }

    /* compiled from: TravelContentTextQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"La40/a$d;", "", "", "contentId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "travel-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a40.a$d, reason: from toString */
    public static final /* data */ class ContentMetadata {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String contentId;

        public ContentMetadata(@NotNull String contentId) {
            Intrinsics.checkNotNullParameter(contentId, "contentId");
            this.contentId = contentId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getContentId() {
            return this.contentId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ContentMetadata) && Intrinsics.m123810e(this.contentId, ((ContentMetadata) other).contentId);
        }

        public int hashCode() {
            return this.contentId.hashCode();
        }

        @NotNull
        public String toString() {
            return "ContentMetadata(contentId=" + this.contentId + ")";
        }
    }

    /* compiled from: TravelContentTextQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"La40/a$e;", "Lma/y0$a;", "La40/a$p;", "travelExperienceManagerContent", "<init>", "(La40/a$p;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "La40/a$p;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()La40/a$p;", "travel-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a40.a$e, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final TravelExperienceManagerContent travelExperienceManagerContent;

        public Data(@NotNull TravelExperienceManagerContent travelExperienceManagerContent) {
            Intrinsics.checkNotNullParameter(travelExperienceManagerContent, "travelExperienceManagerContent");
            this.travelExperienceManagerContent = travelExperienceManagerContent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TravelExperienceManagerContent getTravelExperienceManagerContent() {
            return this.travelExperienceManagerContent;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.travelExperienceManagerContent, ((Data) other).travelExperienceManagerContent);
        }

        public int hashCode() {
            return this.travelExperienceManagerContent.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(travelExperienceManagerContent=" + this.travelExperienceManagerContent + ")";
        }
    }

    /* compiled from: TravelContentTextQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0018\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u001b\u0010\u001f¨\u0006 "}, m122960d2 = {"La40/a$f;", "", "", "__typename", "Lge/g4;", "egdsHeading", "Lge/n7;", "egdsSpannableText", "Lc40/d;", "richText", "<init>", "(Ljava/lang/String;Lge/g4;Lge/n7;Lc40/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lge/g4;", "()Lge/g4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lge/n7;", "()Lge/n7;", "Lc40/d;", "()Lc40/d;", "travel-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a40.a$f, reason: from toString */
    public static final /* data */ class Description {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsHeading egdsHeading;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final EgdsSpannableText egdsSpannableText;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final RichText richText;

        public Description(@NotNull String __typename, EgdsHeading egdsHeading, EgdsSpannableText egdsSpannableText, RichText richText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsHeading = egdsHeading;
            this.egdsSpannableText = egdsSpannableText;
            this.richText = richText;
        }

        /* renamed from: a, reason: from getter */
        public final EgdsHeading getEgdsHeading() {
            return this.egdsHeading;
        }

        /* renamed from: b, reason: from getter */
        public final EgdsSpannableText getEgdsSpannableText() {
            return this.egdsSpannableText;
        }

        /* renamed from: c, reason: from getter */
        public final RichText getRichText() {
            return this.richText;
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
            if (!(other instanceof Description)) {
                return false;
            }
            Description description = (Description) other;
            return Intrinsics.m123810e(this.__typename, description.__typename) && Intrinsics.m123810e(this.egdsHeading, description.egdsHeading) && Intrinsics.m123810e(this.egdsSpannableText, description.egdsSpannableText) && Intrinsics.m123810e(this.richText, description.richText);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsHeading egdsHeading = this.egdsHeading;
            int iHashCode2 = (iHashCode + (egdsHeading == null ? 0 : egdsHeading.hashCode())) * 31;
            EgdsSpannableText egdsSpannableText = this.egdsSpannableText;
            int iHashCode3 = (iHashCode2 + (egdsSpannableText == null ? 0 : egdsSpannableText.hashCode())) * 31;
            RichText richText = this.richText;
            return iHashCode3 + (richText != null ? richText.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Description(__typename=" + this.__typename + ", egdsHeading=" + this.egdsHeading + ", egdsSpannableText=" + this.egdsSpannableText + ", richText=" + this.richText + ")";
        }
    }

    /* compiled from: TravelContentTextQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"La40/a$g;", "", "La40/a$c;", "content", "<init>", "(La40/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "La40/a$c;", "()La40/a$c;", "travel-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a40.a$g, reason: from toString */
    public static final /* data */ class EditorialComponent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Content content;

        public EditorialComponent(@NotNull Content content) {
            Intrinsics.checkNotNullParameter(content, "content");
            this.content = content;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Content getContent() {
            return this.content;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EditorialComponent) && Intrinsics.m123810e(this.content, ((EditorialComponent) other).content);
        }

        public int hashCode() {
            return this.content.hashCode();
        }

        @NotNull
        public String toString() {
            return "EditorialComponent(content=" + this.content + ")";
        }
    }

    /* compiled from: TravelContentTextQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"La40/a$h;", "", "", "__typename", "Lge/g4;", "egdsHeading", "<init>", "(Ljava/lang/String;Lge/g4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/g4;", "()Lge/g4;", "travel-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a40.a$h, reason: from toString */
    public static final /* data */ class Header {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsHeading egdsHeading;

        public Header(@NotNull String __typename, @NotNull EgdsHeading egdsHeading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsHeading, "egdsHeading");
            this.__typename = __typename;
            this.egdsHeading = egdsHeading;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsHeading getEgdsHeading() {
            return this.egdsHeading;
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
            if (!(other instanceof Header)) {
                return false;
            }
            Header header = (Header) other;
            return Intrinsics.m123810e(this.__typename, header.__typename) && Intrinsics.m123810e(this.egdsHeading, header.egdsHeading);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsHeading.hashCode();
        }

        @NotNull
        public String toString() {
            return "Header(__typename=" + this.__typename + ", egdsHeading=" + this.egdsHeading + ")";
        }
    }

    /* compiled from: TravelContentTextQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0014\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"La40/a$i;", "", "", "id", "mediaAssetType", "La40/a$j;", "media", "<init>", "(Ljava/lang/String;Ljava/lang/String;La40/a$j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "La40/a$j;", "()La40/a$j;", "travel-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a40.a$i, reason: from toString */
    public static final /* data */ class Item {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String mediaAssetType;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Media media;

        public Item(@NotNull String id4, String str, @NotNull Media media) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(media, "media");
            this.id = id4;
            this.mediaAssetType = str;
            this.media = media;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Media getMedia() {
            return this.media;
        }

        /* renamed from: c, reason: from getter */
        public final String getMediaAssetType() {
            return this.mediaAssetType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.m123810e(this.id, item.id) && Intrinsics.m123810e(this.mediaAssetType, item.mediaAssetType) && Intrinsics.m123810e(this.media, item.media);
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            String str = this.mediaAssetType;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.media.hashCode();
        }

        @NotNull
        public String toString() {
            return "Item(id=" + this.id + ", mediaAssetType=" + this.mediaAssetType + ", media=" + this.media + ")";
        }
    }

    /* compiled from: TravelContentTextQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"La40/a$j;", "", "", "__typename", "La40/a$l;", "onEMImage", "<init>", "(Ljava/lang/String;La40/a$l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "La40/a$l;", "()La40/a$l;", "travel-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a40.a$j, reason: from toString */
    public static final /* data */ class Media {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnEMImage onEMImage;

        public Media(@NotNull String __typename, OnEMImage onEMImage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onEMImage = onEMImage;
        }

        /* renamed from: a, reason: from getter */
        public final OnEMImage getOnEMImage() {
            return this.onEMImage;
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
            if (!(other instanceof Media)) {
                return false;
            }
            Media media = (Media) other;
            return Intrinsics.m123810e(this.__typename, media.__typename) && Intrinsics.m123810e(this.onEMImage, media.onEMImage);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnEMImage onEMImage = this.onEMImage;
            return iHashCode + (onEMImage == null ? 0 : onEMImage.hashCode());
        }

        @NotNull
        public String toString() {
            return "Media(__typename=" + this.__typename + ", onEMImage=" + this.onEMImage + ")";
        }
    }

    /* compiled from: TravelContentTextQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R!\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"La40/a$k;", "", "", "La40/a$i;", "items", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "travel-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a40.a$k, reason: from toString */
    public static final /* data */ class MediaAssets {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Item> items;

        public MediaAssets(List<Item> list) {
            this.items = list;
        }

        /* renamed from: a */
        public final List<Item> m652a() {
            return this.items;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MediaAssets) && Intrinsics.m123810e(this.items, ((MediaAssets) other).items);
        }

        public int hashCode() {
            List<Item> list = this.items;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        @NotNull
        public String toString() {
            return "MediaAssets(items=" + this.items + ")";
        }
    }

    /* compiled from: TravelContentTextQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"La40/a$l;", "", "", "__typename", "Lc40/a;", "eMImageFragment", "<init>", "(Ljava/lang/String;Lc40/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lc40/a;", "()Lc40/a;", "travel-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a40.a$l, reason: from toString */
    public static final /* data */ class OnEMImage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EMImageFragment eMImageFragment;

        public OnEMImage(@NotNull String __typename, @NotNull EMImageFragment eMImageFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eMImageFragment, "eMImageFragment");
            this.__typename = __typename;
            this.eMImageFragment = eMImageFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EMImageFragment getEMImageFragment() {
            return this.eMImageFragment;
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
            if (!(other instanceof OnEMImage)) {
                return false;
            }
            OnEMImage onEMImage = (OnEMImage) other;
            return Intrinsics.m123810e(this.__typename, onEMImage.__typename) && Intrinsics.m123810e(this.eMImageFragment, onEMImage.eMImageFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eMImageFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEMImage(__typename=" + this.__typename + ", eMImageFragment=" + this.eMImageFragment + ")";
        }
    }

    /* compiled from: TravelContentTextQuery.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0010\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJF\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0012\b\u0002\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R!\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010$\u001a\u0004\b \u0010%¨\u0006&"}, m122960d2 = {"La40/a$m;", "", "La40/a$o;", "textComponents", "La40/a$k;", "mediaAssets", "La40/a$d;", "contentMetadata", "", "La40/a$a;", "clickActions", "<init>", "(La40/a$o;La40/a$k;La40/a$d;Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(La40/a$o;La40/a$k;La40/a$d;Ljava/util/List;)La40/a$m;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "La40/a$o;", PhoneLaunchActivity.TAG, "()La40/a$o;", "b", "La40/a$k;", "e", "()La40/a$k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "La40/a$d;", "d", "()La40/a$d;", "Ljava/util/List;", "()Ljava/util/List;", "travel-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a40.a$m, reason: from toString */
    public static final /* data */ class OnEMRichTextMediaActions {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final TextComponents textComponents;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final MediaAssets mediaAssets;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final ContentMetadata contentMetadata;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final List<ClickAction> clickActions;

        public OnEMRichTextMediaActions(@NotNull TextComponents textComponents, MediaAssets mediaAssets, ContentMetadata contentMetadata, List<ClickAction> list) {
            Intrinsics.checkNotNullParameter(textComponents, "textComponents");
            this.textComponents = textComponents;
            this.mediaAssets = mediaAssets;
            this.contentMetadata = contentMetadata;
            this.clickActions = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public static /* synthetic */ OnEMRichTextMediaActions m655b(OnEMRichTextMediaActions onEMRichTextMediaActions, TextComponents textComponents, MediaAssets mediaAssets, ContentMetadata contentMetadata, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                textComponents = onEMRichTextMediaActions.textComponents;
            }
            if ((i14 & 2) != 0) {
                mediaAssets = onEMRichTextMediaActions.mediaAssets;
            }
            if ((i14 & 4) != 0) {
                contentMetadata = onEMRichTextMediaActions.contentMetadata;
            }
            if ((i14 & 8) != 0) {
                list = onEMRichTextMediaActions.clickActions;
            }
            return onEMRichTextMediaActions.m656a(textComponents, mediaAssets, contentMetadata, list);
        }

        @NotNull
        /* renamed from: a */
        public final OnEMRichTextMediaActions m656a(@NotNull TextComponents textComponents, MediaAssets mediaAssets, ContentMetadata contentMetadata, List<ClickAction> clickActions) {
            Intrinsics.checkNotNullParameter(textComponents, "textComponents");
            return new OnEMRichTextMediaActions(textComponents, mediaAssets, contentMetadata, clickActions);
        }

        /* renamed from: c */
        public final List<ClickAction> m657c() {
            return this.clickActions;
        }

        /* renamed from: d, reason: from getter */
        public final ContentMetadata getContentMetadata() {
            return this.contentMetadata;
        }

        /* renamed from: e, reason: from getter */
        public final MediaAssets getMediaAssets() {
            return this.mediaAssets;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnEMRichTextMediaActions)) {
                return false;
            }
            OnEMRichTextMediaActions onEMRichTextMediaActions = (OnEMRichTextMediaActions) other;
            return Intrinsics.m123810e(this.textComponents, onEMRichTextMediaActions.textComponents) && Intrinsics.m123810e(this.mediaAssets, onEMRichTextMediaActions.mediaAssets) && Intrinsics.m123810e(this.contentMetadata, onEMRichTextMediaActions.contentMetadata) && Intrinsics.m123810e(this.clickActions, onEMRichTextMediaActions.clickActions);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final TextComponents getTextComponents() {
            return this.textComponents;
        }

        public int hashCode() {
            int iHashCode = this.textComponents.hashCode() * 31;
            MediaAssets mediaAssets = this.mediaAssets;
            int iHashCode2 = (iHashCode + (mediaAssets == null ? 0 : mediaAssets.hashCode())) * 31;
            ContentMetadata contentMetadata = this.contentMetadata;
            int iHashCode3 = (iHashCode2 + (contentMetadata == null ? 0 : contentMetadata.hashCode())) * 31;
            List<ClickAction> list = this.clickActions;
            return iHashCode3 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnEMRichTextMediaActions(textComponents=" + this.textComponents + ", mediaAssets=" + this.mediaAssets + ", contentMetadata=" + this.contentMetadata + ", clickActions=" + this.clickActions + ")";
        }
    }

    /* compiled from: TravelContentTextQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"La40/a$n;", "", "", "__typename", "Lge/g4;", "egdsHeading", "<init>", "(Ljava/lang/String;Lge/g4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/g4;", "()Lge/g4;", "travel-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a40.a$n, reason: from toString */
    public static final /* data */ class SubHeader {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsHeading egdsHeading;

        public SubHeader(@NotNull String __typename, @NotNull EgdsHeading egdsHeading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsHeading, "egdsHeading");
            this.__typename = __typename;
            this.egdsHeading = egdsHeading;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsHeading getEgdsHeading() {
            return this.egdsHeading;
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
            if (!(other instanceof SubHeader)) {
                return false;
            }
            SubHeader subHeader = (SubHeader) other;
            return Intrinsics.m123810e(this.__typename, subHeader.__typename) && Intrinsics.m123810e(this.egdsHeading, subHeader.egdsHeading);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsHeading.hashCode();
        }

        @NotNull
        public String toString() {
            return "SubHeader(__typename=" + this.__typename + ", egdsHeading=" + this.egdsHeading + ")";
        }
    }

    /* compiled from: TravelContentTextQuery.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJD\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\"\u001a\u0004\b#\u0010\u0010¨\u0006$"}, m122960d2 = {"La40/a$o;", "", "La40/a$h;", "header", "La40/a$n;", "subHeader", "", "La40/a$f;", "description", "", "serializedDescription", "<init>", "(La40/a$h;La40/a$n;Ljava/util/List;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(La40/a$h;La40/a$n;Ljava/util/List;Ljava/lang/String;)La40/a$o;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "La40/a$h;", "d", "()La40/a$h;", "b", "La40/a$n;", PhoneLaunchActivity.TAG, "()La40/a$n;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "Ljava/lang/String;", "e", "travel-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a40.a$o, reason: from toString */
    public static final /* data */ class TextComponents {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Header header;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final SubHeader subHeader;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Description> description;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String serializedDescription;

        public TextComponents(Header header, SubHeader subHeader, @NotNull List<Description> description, String str) {
            Intrinsics.checkNotNullParameter(description, "description");
            this.header = header;
            this.subHeader = subHeader;
            this.description = description;
            this.serializedDescription = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public static /* synthetic */ TextComponents m663b(TextComponents textComponents, Header header, SubHeader subHeader, List list, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                header = textComponents.header;
            }
            if ((i14 & 2) != 0) {
                subHeader = textComponents.subHeader;
            }
            if ((i14 & 4) != 0) {
                list = textComponents.description;
            }
            if ((i14 & 8) != 0) {
                str = textComponents.serializedDescription;
            }
            return textComponents.m664a(header, subHeader, list, str);
        }

        @NotNull
        /* renamed from: a */
        public final TextComponents m664a(Header header, SubHeader subHeader, @NotNull List<Description> description, String serializedDescription) {
            Intrinsics.checkNotNullParameter(description, "description");
            return new TextComponents(header, subHeader, description, serializedDescription);
        }

        @NotNull
        /* renamed from: c */
        public final List<Description> m665c() {
            return this.description;
        }

        /* renamed from: d, reason: from getter */
        public final Header getHeader() {
            return this.header;
        }

        /* renamed from: e, reason: from getter */
        public final String getSerializedDescription() {
            return this.serializedDescription;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TextComponents)) {
                return false;
            }
            TextComponents textComponents = (TextComponents) other;
            return Intrinsics.m123810e(this.header, textComponents.header) && Intrinsics.m123810e(this.subHeader, textComponents.subHeader) && Intrinsics.m123810e(this.description, textComponents.description) && Intrinsics.m123810e(this.serializedDescription, textComponents.serializedDescription);
        }

        /* renamed from: f, reason: from getter */
        public final SubHeader getSubHeader() {
            return this.subHeader;
        }

        public int hashCode() {
            Header header = this.header;
            int iHashCode = (header == null ? 0 : header.hashCode()) * 31;
            SubHeader subHeader = this.subHeader;
            int iHashCode2 = (((iHashCode + (subHeader == null ? 0 : subHeader.hashCode())) * 31) + this.description.hashCode()) * 31;
            String str = this.serializedDescription;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TextComponents(header=" + this.header + ", subHeader=" + this.subHeader + ", description=" + this.description + ", serializedDescription=" + this.serializedDescription + ")";
        }
    }

    /* compiled from: TravelContentTextQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"La40/a$p;", "", "La40/a$g;", "editorialComponent", "<init>", "(La40/a$g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "La40/a$g;", "()La40/a$g;", "travel-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a40.a$p, reason: from toString */
    public static final /* data */ class TravelExperienceManagerContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final EditorialComponent editorialComponent;

        public TravelExperienceManagerContent(EditorialComponent editorialComponent) {
            this.editorialComponent = editorialComponent;
        }

        /* renamed from: a, reason: from getter */
        public final EditorialComponent getEditorialComponent() {
            return this.editorialComponent;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TravelExperienceManagerContent) && Intrinsics.m123810e(this.editorialComponent, ((TravelExperienceManagerContent) other).editorialComponent);
        }

        public int hashCode() {
            EditorialComponent editorialComponent = this.editorialComponent;
            if (editorialComponent == null) {
                return 0;
            }
            return editorialComponent.hashCode();
        }

        @NotNull
        public String toString() {
            return "TravelExperienceManagerContent(editorialComponent=" + this.editorialComponent + ")";
        }
    }

    public TravelContentTextQuery(@NotNull ContextInput context, @NotNull String contentTopic, @NotNull AbstractC46506w0<UriContextInput> uriContext, @NotNull String experienceType, @NotNull AbstractC46506w0<Boolean> preview, @NotNull AbstractC46506w0<String> requestDate, @NotNull AbstractC46506w0<String> egPlatformURL) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contentTopic, "contentTopic");
        Intrinsics.checkNotNullParameter(uriContext, "uriContext");
        Intrinsics.checkNotNullParameter(experienceType, "experienceType");
        Intrinsics.checkNotNullParameter(preview, "preview");
        Intrinsics.checkNotNullParameter(requestDate, "requestDate");
        Intrinsics.checkNotNullParameter(egPlatformURL, "egPlatformURL");
        this.context = context;
        this.contentTopic = contentTopic;
        this.uriContext = uriContext;
        this.experienceType = experienceType;
        this.preview = preview;
        this.requestDate = requestDate;
        this.egPlatformURL = egPlatformURL;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getContentTopic() {
        return this.contentTopic;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C5975d.f31300a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m628c() {
        return this.egPlatformURL;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getExperienceType() {
        return this.experienceType;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m635a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<Boolean> m630e() {
        return this.preview;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelContentTextQuery)) {
            return false;
        }
        TravelContentTextQuery travelContentTextQuery = (TravelContentTextQuery) other;
        return Intrinsics.m123810e(this.context, travelContentTextQuery.context) && Intrinsics.m123810e(this.contentTopic, travelContentTextQuery.contentTopic) && Intrinsics.m123810e(this.uriContext, travelContentTextQuery.uriContext) && Intrinsics.m123810e(this.experienceType, travelContentTextQuery.experienceType) && Intrinsics.m123810e(this.preview, travelContentTextQuery.preview) && Intrinsics.m123810e(this.requestDate, travelContentTextQuery.requestDate) && Intrinsics.m123810e(this.egPlatformURL, travelContentTextQuery.egPlatformURL);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<String> m631f() {
        return this.requestDate;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<UriContextInput> m632g() {
        return this.uriContext;
    }

    public int hashCode() {
        return (((((((((((this.context.hashCode() * 31) + this.contentTopic.hashCode()) * 31) + this.uriContext.hashCode()) * 31) + this.experienceType.hashCode()) * 31) + this.preview.hashCode()) * 31) + this.requestDate.hashCode()) * 31) + this.egPlatformURL.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "f28416b114c6aaa2434952db5fc6bc64ca3024053f7610d3432438119b2b2e53";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "TravelContentText";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C23934a.f84068a.m70408a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C5987p.f31336a.m26753a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "TravelContentTextQuery(context=" + this.context + ", contentTopic=" + this.contentTopic + ", uriContext=" + this.uriContext + ", experienceType=" + this.experienceType + ", preview=" + this.preview + ", requestDate=" + this.requestDate + ", egPlatformURL=" + this.egPlatformURL + ")";
    }

    public /* synthetic */ TravelContentTextQuery(ContextInput contextInput, String str, AbstractC46506w0 abstractC46506w0, String str2, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, str, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, str2, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04);
    }
}
