package n20;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.DimensionsInput;
import md0.SocialShareContextInput;
import md0.v33;
import o20.C56832b;
import o20.C56836f;
import org.jetbrains.annotations.NotNull;
import p20.AppGrowthSheetAnalytics;
import p20.AppGrowthSheetContent;
import p20.EgdsAppGrowthSheet;
import qa.InterfaceC62145g;
import r20.C63585a;

/* compiled from: AppGrowthSheetQuery.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0086\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0006,'012*B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b,\u0010.\u001a\u0004\b*\u0010/¨\u00063"}, m122960d2 = {"Ln20/a;", "Lma/y0;", "Ln20/a$c;", "Lmd0/u40;", "context", "Lmd0/qk3;", "socialShareContext", "Lmd0/eg0;", "dimensions", "<init>", "(Lmd0/u40;Lmd0/qk3;Lmd0/eg0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/qk3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/qk3;", "Lmd0/eg0;", "()Lmd0/eg0;", "d", "e", PhoneLaunchActivity.TAG, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n20.a, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class AppGrowthSheetQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final SocialShareContextInput socialShareContext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final DimensionsInput dimensions;

    /* compiled from: AppGrowthSheetQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0018\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u001b\u0010\u001f¨\u0006 "}, m122960d2 = {"Ln20/a$a;", "", "", "__typename", "Ln20/a$d;", "sheet", "Ln20/a$e;", "sheetAnalytics", "Ln20/a$f;", "sheetContent", "<init>", "(Ljava/lang/String;Ln20/a$d;Ln20/a$e;Ln20/a$f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Ln20/a$d;", "()Ln20/a$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ln20/a$e;", "()Ln20/a$e;", "Ln20/a$f;", "()Ln20/a$f;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: n20.a$a, reason: from toString */
    public static final /* data */ class AppGrowthSheet {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Sheet sheet;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final SheetAnalytics sheetAnalytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final SheetContent sheetContent;

        public AppGrowthSheet(@NotNull String __typename, Sheet sheet, SheetAnalytics sheetAnalytics, SheetContent sheetContent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.sheet = sheet;
            this.sheetAnalytics = sheetAnalytics;
            this.sheetContent = sheetContent;
        }

        /* renamed from: a, reason: from getter */
        public final Sheet getSheet() {
            return this.sheet;
        }

        /* renamed from: b, reason: from getter */
        public final SheetAnalytics getSheetAnalytics() {
            return this.sheetAnalytics;
        }

        /* renamed from: c, reason: from getter */
        public final SheetContent getSheetContent() {
            return this.sheetContent;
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
            if (!(other instanceof AppGrowthSheet)) {
                return false;
            }
            AppGrowthSheet appGrowthSheet = (AppGrowthSheet) other;
            return Intrinsics.m123810e(this.__typename, appGrowthSheet.__typename) && Intrinsics.m123810e(this.sheet, appGrowthSheet.sheet) && Intrinsics.m123810e(this.sheetAnalytics, appGrowthSheet.sheetAnalytics) && Intrinsics.m123810e(this.sheetContent, appGrowthSheet.sheetContent);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            Sheet sheet = this.sheet;
            int iHashCode2 = (iHashCode + (sheet == null ? 0 : sheet.hashCode())) * 31;
            SheetAnalytics sheetAnalytics = this.sheetAnalytics;
            int iHashCode3 = (iHashCode2 + (sheetAnalytics == null ? 0 : sheetAnalytics.hashCode())) * 31;
            SheetContent sheetContent = this.sheetContent;
            return iHashCode3 + (sheetContent != null ? sheetContent.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AppGrowthSheet(__typename=" + this.__typename + ", sheet=" + this.sheet + ", sheetAnalytics=" + this.sheetAnalytics + ", sheetContent=" + this.sheetContent + ")";
        }
    }

    /* compiled from: AppGrowthSheetQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ln20/a$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: n20.a$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m168082a() {
            return "query appGrowthSheet($context: ContextInput!, $socialShareContext: SocialShareContextInput!, $dimensions: DimensionsInput!) { appGrowthSheet(context: $context, socialShareContext: $socialShareContext) { __typename sheet { __typename ...egdsAppGrowthSheet } sheetAnalytics { __typename ...appGrowthSheetAnalytics } sheetContent { __typename ...appGrowthSheetContent } } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment icon on Icon { id description size token theme title spotLight }  fragment egdsOverlayButton on EGDSOverlayButton { accessibility action { __typename ...uiLinkAction } analytics { __typename ...clientSideAnalytics } disabled egdsElementId icon { __typename ...icon } primary }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment egdsLoyaltyBadge on EGDSLoyaltyBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } }  fragment egdsBadge on EGDSBadge { __typename ...egdsStandardBadge ...egdsLoyaltyBadge }  fragment egdsSheetTypePerViewSize on EGDSSheetTypePerViewSize { __typename sheetType viewSize }  fragment egdsAppGrowthSheet on EGDSSheet { __typename actions { __typename ...egdsOverlayButton ...egdsBadge } closeAccessibility closeAnalytics { __typename ...clientSideAnalytics } closeText icon { __typename ...icon } sheetTypes { __typename ...egdsSheetTypePerViewSize } }  fragment appGrowthSheetAnalytics on AppGrowthSheetAnalytics { __typename closeAnalytics impressionAnalytics }  fragment socialShareUIiPrimaryButton on UIPrimaryButton { primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment socialShareUISecondaryButton on UISecondaryButton { primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment uITertiaryButton on UITertiaryButton { accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment socialShareButtonFragment on SocialShareButton { __typename button { __typename ... on EGDSOverlayButton { __typename ...egdsOverlayButton } ... on UIPrimaryButton { __typename ...socialShareUIiPrimaryButton } ... on UISecondaryButton { __typename ...socialShareUISecondaryButton } ... on UITertiaryButton { __typename ...uITertiaryButton } } clickAnalytics impressionAnalytics }  fragment appGrowthSheetActions on AppGrowthSheetActions { __typename primaryCTA { __typename ...socialShareButtonFragment } secondaryCTA { __typename ...socialShareButtonFragment } }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment egdsNestedLevelOneStandardListItem on EGDSNestedLevelOneStandardListItem { text style }  fragment egdsNestedLevelOneIconListItem on EGDSNestedLevelOneIconListItem { text style icon { __typename ...icon } }  fragment egdsNestedLevelOneList on EGDSNestedLevelOneList { size type items { __typename ...egdsNestedLevelOneStandardListItem ...egdsNestedLevelOneIconListItem } }  fragment egdsTextStandardListItem on EGDSTextStandardListItem { text subText style nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment homeTextLinkListItem on HomeTextLinkListItem { text subText action { __typename ...uiLinkAction } }  fragment egdsTextIconListItem on EGDSTextIconListItem { text style icon { __typename ...icon } nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment egdsTextIconLinkListItem on EGDSTextIconLinkListItem { action { accessibility analytics { __typename ...clientSideAnalytics } resource { __typename ...uri } target } icon { __typename ...icon } text }  fragment egdsUnorderedList on EGDSUnorderedList { size listItems { __typename ...egdsTextStandardListItem ...homeTextLinkListItem ...egdsTextIconListItem ...egdsTextIconLinkListItem } __typename }  fragment egdsBulletedList on EGDSBulletedList { egdsElementId size listItems { __typename ...egdsTextStandardListItem } __typename }  fragment egdsTextIconsList on EGDSTextIconList { listItems { __typename ...egdsTextIconListItem } size __typename }  fragment egdsTextList on EGDSTextList { __typename ...egdsUnorderedList ...egdsBulletedList ...egdsTextIconsList }  fragment appGrowthSheetBody on AppGrowthSheetBody { __typename subTitle { __typename ...egdsStylizedText } textList { __typename ...egdsTextList } title { __typename ...egdsStylizedText } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment appGrowthSheetFooter on AppGrowthSheetFooter { __typename text { __typename ...egdsSpannableText } }  fragment imageWithDimensions on Image { __typename aspectRatio description url(dimensions: $dimensions) thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment video on Video { __typename description urlVideo: url { __typename ...uri } playPauseAnalytics { __typename ...clientSideAnalytics } thumbnail { __typename ...uri } thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment shareMedia on ShareMedia { __typename ... on HttpURI { __typename ...httpURI } ... on Image { __typename ...imageWithDimensions } ... on Video { __typename ...video } }  fragment appGrowthSheetHeaderMedia on AppGrowthSheetHeaderMedia { __typename darkModeResource { __typename ...shareMedia } defaultResource { __typename ...shareMedia } }  fragment appGrowthSheetHeader on AppGrowthSheetHeader { __typename badge { __typename ...egdsBadge } media { __typename ...appGrowthSheetHeaderMedia } }  fragment appGrowthSheetContent on AppGrowthSheetContent { __typename actions { __typename ...appGrowthSheetActions } body { __typename ...appGrowthSheetBody } footer { __typename ...appGrowthSheetFooter } header { __typename ...appGrowthSheetHeader } }";
        }

        public Companion() {
        }
    }

    /* compiled from: AppGrowthSheetQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ln20/a$c;", "Lma/y0$a;", "Ln20/a$a;", "appGrowthSheet", "<init>", "(Ln20/a$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ln20/a$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ln20/a$a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: n20.a$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final AppGrowthSheet appGrowthSheet;

        public Data(@NotNull AppGrowthSheet appGrowthSheet) {
            Intrinsics.checkNotNullParameter(appGrowthSheet, "appGrowthSheet");
            this.appGrowthSheet = appGrowthSheet;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AppGrowthSheet getAppGrowthSheet() {
            return this.appGrowthSheet;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.appGrowthSheet, ((Data) other).appGrowthSheet);
        }

        public int hashCode() {
            return this.appGrowthSheet.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(appGrowthSheet=" + this.appGrowthSheet + ")";
        }
    }

    /* compiled from: AppGrowthSheetQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ln20/a$d;", "", "", "__typename", "Lp20/c0;", "egdsAppGrowthSheet", "<init>", "(Ljava/lang/String;Lp20/c0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lp20/c0;", "()Lp20/c0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: n20.a$d, reason: from toString */
    public static final /* data */ class Sheet {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsAppGrowthSheet egdsAppGrowthSheet;

        public Sheet(@NotNull String __typename, @NotNull EgdsAppGrowthSheet egdsAppGrowthSheet) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsAppGrowthSheet, "egdsAppGrowthSheet");
            this.__typename = __typename;
            this.egdsAppGrowthSheet = egdsAppGrowthSheet;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsAppGrowthSheet getEgdsAppGrowthSheet() {
            return this.egdsAppGrowthSheet;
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
            if (!(other instanceof Sheet)) {
                return false;
            }
            Sheet sheet = (Sheet) other;
            return Intrinsics.m123810e(this.__typename, sheet.__typename) && Intrinsics.m123810e(this.egdsAppGrowthSheet, sheet.egdsAppGrowthSheet);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsAppGrowthSheet.hashCode();
        }

        @NotNull
        public String toString() {
            return "Sheet(__typename=" + this.__typename + ", egdsAppGrowthSheet=" + this.egdsAppGrowthSheet + ")";
        }
    }

    /* compiled from: AppGrowthSheetQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ln20/a$e;", "", "", "__typename", "Lp20/e;", "appGrowthSheetAnalytics", "<init>", "(Ljava/lang/String;Lp20/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lp20/e;", "()Lp20/e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: n20.a$e, reason: from toString */
    public static final /* data */ class SheetAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AppGrowthSheetAnalytics appGrowthSheetAnalytics;

        public SheetAnalytics(@NotNull String __typename, @NotNull AppGrowthSheetAnalytics appGrowthSheetAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(appGrowthSheetAnalytics, "appGrowthSheetAnalytics");
            this.__typename = __typename;
            this.appGrowthSheetAnalytics = appGrowthSheetAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AppGrowthSheetAnalytics getAppGrowthSheetAnalytics() {
            return this.appGrowthSheetAnalytics;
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
            if (!(other instanceof SheetAnalytics)) {
                return false;
            }
            SheetAnalytics sheetAnalytics = (SheetAnalytics) other;
            return Intrinsics.m123810e(this.__typename, sheetAnalytics.__typename) && Intrinsics.m123810e(this.appGrowthSheetAnalytics, sheetAnalytics.appGrowthSheetAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.appGrowthSheetAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "SheetAnalytics(__typename=" + this.__typename + ", appGrowthSheetAnalytics=" + this.appGrowthSheetAnalytics + ")";
        }
    }

    /* compiled from: AppGrowthSheetQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ln20/a$f;", "", "", "__typename", "Lp20/l;", "appGrowthSheetContent", "<init>", "(Ljava/lang/String;Lp20/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lp20/l;", "()Lp20/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: n20.a$f, reason: from toString */
    public static final /* data */ class SheetContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AppGrowthSheetContent appGrowthSheetContent;

        public SheetContent(@NotNull String __typename, @NotNull AppGrowthSheetContent appGrowthSheetContent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(appGrowthSheetContent, "appGrowthSheetContent");
            this.__typename = __typename;
            this.appGrowthSheetContent = appGrowthSheetContent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AppGrowthSheetContent getAppGrowthSheetContent() {
            return this.appGrowthSheetContent;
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
            if (!(other instanceof SheetContent)) {
                return false;
            }
            SheetContent sheetContent = (SheetContent) other;
            return Intrinsics.m123810e(this.__typename, sheetContent.__typename) && Intrinsics.m123810e(this.appGrowthSheetContent, sheetContent.appGrowthSheetContent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.appGrowthSheetContent.hashCode();
        }

        @NotNull
        public String toString() {
            return "SheetContent(__typename=" + this.__typename + ", appGrowthSheetContent=" + this.appGrowthSheetContent + ")";
        }
    }

    public AppGrowthSheetQuery(@NotNull ContextInput context, @NotNull SocialShareContextInput socialShareContext, @NotNull DimensionsInput dimensions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(socialShareContext, "socialShareContext");
        Intrinsics.checkNotNullParameter(dimensions, "dimensions");
        this.context = context;
        this.socialShareContext = socialShareContext;
        this.dimensions = dimensions;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C56832b.f225147a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final DimensionsInput getDimensions() {
        return this.dimensions;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final SocialShareContextInput getSocialShareContext() {
        return this.socialShareContext;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m168082a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppGrowthSheetQuery)) {
            return false;
        }
        AppGrowthSheetQuery appGrowthSheetQuery = (AppGrowthSheetQuery) other;
        return Intrinsics.m123810e(this.context, appGrowthSheetQuery.context) && Intrinsics.m123810e(this.socialShareContext, appGrowthSheetQuery.socialShareContext) && Intrinsics.m123810e(this.dimensions, appGrowthSheetQuery.dimensions);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.socialShareContext.hashCode()) * 31) + this.dimensions.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "da0af4e161084d3935cdae0af69ed1649496ccb8a2e28df25a22e68746c7ffac";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "appGrowthSheet";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C63585a.f253700a.m198014a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C56836f.f225155a.m177267a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AppGrowthSheetQuery(context=" + this.context + ", socialShareContext=" + this.socialShareContext + ", dimensions=" + this.dimensions + ")";
    }
}
