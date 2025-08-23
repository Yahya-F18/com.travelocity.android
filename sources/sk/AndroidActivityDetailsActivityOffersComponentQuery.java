package sk;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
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
import md0.ActivityDateRangeInput;
import md0.ActivityOfferNaturalKeyInput;
import md0.ContextInput;
import md0.DateInput;
import md0.EnumC47699f1;
import md0.jc3;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p779yk.C85658j;
import qa.InterfaceC62145g;
import tk.C72749b3;
import tk.C72769f3;

/* compiled from: AndroidActivityDetailsActivityOffersComponentQuery.kt */
@Metadata(m122959d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0086\b\u0018\u0000 <2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00065097;2B}\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\u0007\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0007\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0007\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n0\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0016J'\u0010 \u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b(\u0010\u0016J\u0010\u0010*\u001a\u00020)HÖ\u0001¢\u0006\u0004\b*\u0010+J\u001a\u0010.\u001a\u00020\u001d2\b\u0010-\u001a\u0004\u0018\u00010,HÖ\u0003¢\u0006\u0004\b.\u0010/R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b2\u00104\u001a\u0004\b0\u0010\u0016R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R%\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\u00078\u0006¢\u0006\f\n\u0004\b9\u00106\u001a\u0004\b9\u00108R\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00078\u0006¢\u0006\f\n\u0004\b7\u00106\u001a\u0004\b:\u00108R\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00078\u0006¢\u0006\f\n\u0004\b;\u00106\u001a\u0004\b5\u00108R%\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n0\u00078\u0006¢\u0006\f\n\u0004\b:\u00106\u001a\u0004\b;\u00108¨\u0006="}, m122960d2 = {"Lsk/j;", "Lma/y0;", "Lsk/j$c;", "Lmd0/u40;", "context", "", "activityId", "Lma/w0;", "Lmd0/fc0;", "selectedDate", "", "Lmd0/f1;", "detailsViewOptions", "Lmd0/jc3;", "shoppingPath", "Lmd0/d1;", "dateRange", "Lmd0/d3;", "selectedOffers", "<init>", "(Lmd0/u40;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "e", "()Lma/w0;", "d", "g", PhoneLaunchActivity.TAG, "h", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sk.j, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class AndroidActivityDetailsActivityOffersComponentQuery implements InterfaceC46510y0<Data> {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String activityId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<DateInput> selectedDate;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<EnumC47699f1>> detailsViewOptions;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<jc3> shoppingPath;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ActivityDateRangeInput> dateRange;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<ActivityOfferNaturalKeyInput>> selectedOffers;

    /* compiled from: AndroidActivityDetailsActivityOffersComponentQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lsk/j$a;", "", "Lsk/j$d;", "offersComponent", "Lsk/j$f;", "offersMessage", "<init>", "(Lsk/j$d;Lsk/j$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsk/j$d;", "()Lsk/j$d;", "b", "Lsk/j$f;", "()Lsk/j$f;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk.j$a, reason: from toString */
    public static final /* data */ class ActivityInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final OffersComponent offersComponent;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OffersMessage offersMessage;

        public ActivityInfo(OffersComponent offersComponent, OffersMessage offersMessage) {
            this.offersComponent = offersComponent;
            this.offersMessage = offersMessage;
        }

        /* renamed from: a, reason: from getter */
        public final OffersComponent getOffersComponent() {
            return this.offersComponent;
        }

        /* renamed from: b, reason: from getter */
        public final OffersMessage getOffersMessage() {
            return this.offersMessage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActivityInfo)) {
                return false;
            }
            ActivityInfo activityInfo = (ActivityInfo) other;
            return Intrinsics.m123810e(this.offersComponent, activityInfo.offersComponent) && Intrinsics.m123810e(this.offersMessage, activityInfo.offersMessage);
        }

        public int hashCode() {
            OffersComponent offersComponent = this.offersComponent;
            int iHashCode = (offersComponent == null ? 0 : offersComponent.hashCode()) * 31;
            OffersMessage offersMessage = this.offersMessage;
            return iHashCode + (offersMessage != null ? offersMessage.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ActivityInfo(offersComponent=" + this.offersComponent + ", offersMessage=" + this.offersMessage + ")";
        }
    }

    /* compiled from: AndroidActivityDetailsActivityOffersComponentQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lsk/j$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk.j$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m215597a() {
            return "query AndroidActivityDetailsActivityOffersComponent($context: ContextInput!, $activityId: String!, $selectedDate: DateInput, $detailsViewOptions: [ActivityDetailViewOptions!], $shoppingPath: ShoppingPathType, $dateRange: ActivityDateRangeInput, $selectedOffers: [ActivityOfferNaturalKeyInput!]) { activityInfo(context: $context, activityId: $activityId, detailsViewOptions: $detailsViewOptions, shoppingPath: $shoppingPath, dateRange: $dateRange, selectedOffers: $selectedOffers) { offersComponent(selectedDate: $selectedDate) { offersListComponent { __typename ...offersListComponent } } offersMessage { primary } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment egdsNestedLevelOneStandardListItem on EGDSNestedLevelOneStandardListItem { text style }  fragment egdsNestedLevelOneIconListItem on EGDSNestedLevelOneIconListItem { text style icon { __typename ...icon } }  fragment egdsNestedLevelOneList on EGDSNestedLevelOneList { size type items { __typename ...egdsNestedLevelOneStandardListItem ...egdsNestedLevelOneIconListItem } }  fragment egdsTextIconListItem on EGDSTextIconListItem { text style icon { __typename ...icon } nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment egdsDialogToolbar on EGDSDialogToolbar { closeText title }  fragment egdsFullScreenDialog on EGDSFullScreenDialog { closeAnalytics { __typename ...clientSideAnalytics } toolbar { __typename ...egdsDialogToolbar } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment egdsStepInputFields on EGDSStepInput { decreaseText increaseText key label max min step subLabel value }  fragment templateModel on TemplateModel { key source }  fragment egdsBasicLocalizedText on EGDSBasicLocalizedText { egdsElementId models { __typename ...templateModel } template text }  fragment cardinalTemplate on CardinalTemplate { category template }  fragment egdsCardinalLocalizedText on EGDSCardinalLocalizedText { egdsElementId models { __typename ...templateModel } templates { __typename ...cardinalTemplate } secondaryTemplates { __typename ...cardinalTemplate } accessibilityTemplates { __typename ...cardinalTemplate } text }  fragment compositeLocalizedTextModel on CompositeLocalizedTextModel { key localizedFragment { __typename ...egdsBasicLocalizedText ...egdsCardinalLocalizedText } }  fragment egdsCompositeLocalizedText on EGDSCompositeLocalizedText { egdsElementId models { __typename ...compositeLocalizedTextModel } template text }  fragment egdsLocalizedText on EGDSLocalizedText { __typename ...egdsBasicLocalizedText ...egdsCardinalLocalizedText ...egdsCompositeLocalizedText }  fragment egdsTravelerStepInput on EGDSTravelerStepInput { increaseTextTemplate { __typename ...egdsLocalizedText } increaseAnalytics { __typename ...clientSideAnalytics } decreaseTextTemplate { __typename ...egdsLocalizedText } decreaseAnalytics { __typename ...clientSideAnalytics } }  fragment egdsElement on EGDSElement { egdsElementId }  fragment egdsStepInput on EGDSStepInput { __typename ...egdsStepInputFields ...egdsTravelerStepInput ...egdsElement }  fragment activityFakeInputDialogTrigger on ActivityFakeInputDialogTrigger { value icon { __typename ...icon } analytics { __typename ...clientSideAnalytics } }  fragment egdsRadioButton on EGDSRadioButton { description disabled label labelSuffix value }  fragment egdsRadioGroup on EGDSRadioGroup { errorMessage groupName options { __typename ...egdsRadioButton } selected }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsActionDialog on EGDSActionDialog { closeAnalytics { __typename ...clientSideAnalytics } footer { buttons { __typename ...egdsButton } } }  fragment activityLinkDialogTrigger on ActivityLinkDialogTrigger { accessibility analytics { __typename ...clientSideAnalytics } linkGraphic: graphic { __typename ...icon } label }  fragment activityGraphicDialogTrigger on ActivityGraphicDialogTrigger { accessibility analytics { __typename ...clientSideAnalytics } graphic { __typename ...icon } }  fragment activityDisclaimerDialogObject on ActivityDisclaimerDialog { contents { __typename ...egdsHeading ...egdsParagraph ...egdsPlainText } dialog { __typename ...egdsActionDialog } trigger { __typename ...activityLinkDialogTrigger ...activityGraphicDialogTrigger } dialogActions { __typename ... on ActivityLinkClickAction { linkTagUrl } } }  fragment egdsPriceLockup on EGDSPriceLockup { leadingCaption lockupPrice lockupFormattedPoints strikeThroughPrice accessibilityPrice accessibilityStrikeThroughDialogTrigger priceSubtextFirst priceSubtextBold priceSubtextStandard isPointsFirst isStrikeThroughFirst }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment uITertiaryButton on UITertiaryButton { accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment activityAddToTripActionFragment on ActivityAddOfferToTripClickAction { accessibilityText clientSideAnalytics { __typename ...clientSideAnalytics } offerNaturalKey { offerProductNaturalKey } callbackMessages { failure success } }  fragment activityRemoveTripActionFragment on ActivityRemoveOffersFromTripClickAction { accessibilityText clientSideAnalytics { __typename ...clientSideAnalytics } offerNaturalKeys { offerProductNaturalKey } callbackMessages { failure success } }  fragment activityUpdateTripActionFragment on ActivityUpdateOfferInTripClickAction { accessibilityText clientSideAnalytics { __typename ...clientSideAnalytics } newOfferNaturalKey { offerProductNaturalKey } oldOfferNaturalKey { offerProductNaturalKey } callbackMessages { failure success } }  fragment offerTripUpdateButtonsFragment on ActivityTripUpdateButtons { addToTrip { __typename ...uiPrimaryButton } removeFromTrip { __typename ...uITertiaryButton } updateTrip { __typename ...uiPrimaryButton } addToTripAction { __typename ...activityAddToTripActionFragment } removeFromTripAction { __typename ...activityRemoveTripActionFragment } updateTripAction { __typename ...activityUpdateTripActionFragment } }  fragment offers on ActivityOfferDetailsCard { bookButton { __typename ...egdsButton } createTripAction { clientSideAnalytics { __typename ...clientSideAnalytics } createTripRequestBody } description { style text } elementId features { list { listItems { __typename ...egdsTextIconListItem } } } heading selections { __typename ... on ActivityTravelerSelectorDialog { dialog { __typename ...egdsFullScreenDialog } doneButton { __typename ...egdsButton } heading { __typename ...egdsHeading } ticketsStepInput { __typename ...egdsStepInput } trigger { __typename ...activityFakeInputDialogTrigger } } ... on ActivityRadioGroupDialog { dialog { __typename ...egdsFullScreenDialog } doneButton { __typename ...egdsButton } heading { __typename ...egdsHeading } radioGroup { __typename ...egdsRadioGroup } trigger { __typename ...activityFakeInputDialogTrigger } } ... on ActivityOfferSelectionGraphicText { graphicText { __typename ...egdsGraphicText } } } priceDetails { badge { __typename ...egdsStandardBadge } detailsTitle footer { __typename ...activityDisclaimerDialogObject ...egdsPlainText } lineItems { lockupPrice priceBreakdown strikeThroughPrice } priceDisplay { disclaimer { __typename ...activityDisclaimerDialogObject } priceLockup { __typename ...egdsPriceLockup } } totalTitle } tripUpdateButtons { __typename ...offerTripUpdateButtonsFragment } }  fragment date on Date { day month year }  fragment EGDSDateRangeResultFragment on EGDSDateRangeResult { accessibility date { __typename ...date } label theme selected analytics { __typename ...clientSideAnalytics } }  fragment EGDSDateRangeFragment on EGDSDateRange { results { __typename ...EGDSDateRangeResultFragment } }  fragment offersListComponent on ActivityOffersListComponent { heading offers { __typename ...offers } dateRange { __typename ...EGDSDateRangeFragment } }";
        }

        public Companion() {
        }
    }

    /* compiled from: AndroidActivityDetailsActivityOffersComponentQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lsk/j$c;", "Lma/y0$a;", "Lsk/j$a;", "activityInfo", "<init>", "(Lsk/j$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lsk/j$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lsk/j$a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk.j$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final ActivityInfo activityInfo;

        public Data(@NotNull ActivityInfo activityInfo) {
            Intrinsics.checkNotNullParameter(activityInfo, "activityInfo");
            this.activityInfo = activityInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ActivityInfo getActivityInfo() {
            return this.activityInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.activityInfo, ((Data) other).activityInfo);
        }

        public int hashCode() {
            return this.activityInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(activityInfo=" + this.activityInfo + ")";
        }
    }

    /* compiled from: AndroidActivityDetailsActivityOffersComponentQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lsk/j$d;", "", "Lsk/j$e;", "offersListComponent", "<init>", "(Lsk/j$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsk/j$e;", "()Lsk/j$e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk.j$d, reason: from toString */
    public static final /* data */ class OffersComponent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final OffersListComponent offersListComponent;

        public OffersComponent(OffersListComponent offersListComponent) {
            this.offersListComponent = offersListComponent;
        }

        /* renamed from: a, reason: from getter */
        public final OffersListComponent getOffersListComponent() {
            return this.offersListComponent;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OffersComponent) && Intrinsics.m123810e(this.offersListComponent, ((OffersComponent) other).offersListComponent);
        }

        public int hashCode() {
            OffersListComponent offersListComponent = this.offersListComponent;
            if (offersListComponent == null) {
                return 0;
            }
            return offersListComponent.hashCode();
        }

        @NotNull
        public String toString() {
            return "OffersComponent(offersListComponent=" + this.offersListComponent + ")";
        }
    }

    /* compiled from: AndroidActivityDetailsActivityOffersComponentQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsk/j$e;", "", "", "__typename", "Lwk/ic;", "offersListComponent", "<init>", "(Ljava/lang/String;Lwk/ic;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwk/ic;", "()Lwk/ic;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk.j$e, reason: from toString */
    public static final /* data */ class OffersListComponent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p707wk.OffersListComponent offersListComponent;

        public OffersListComponent(@NotNull String __typename, @NotNull p707wk.OffersListComponent offersListComponent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(offersListComponent, "offersListComponent");
            this.__typename = __typename;
            this.offersListComponent = offersListComponent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p707wk.OffersListComponent getOffersListComponent() {
            return this.offersListComponent;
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
            if (!(other instanceof OffersListComponent)) {
                return false;
            }
            OffersListComponent offersListComponent = (OffersListComponent) other;
            return Intrinsics.m123810e(this.__typename, offersListComponent.__typename) && Intrinsics.m123810e(this.offersListComponent, offersListComponent.offersListComponent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.offersListComponent.hashCode();
        }

        @NotNull
        public String toString() {
            return "OffersListComponent(__typename=" + this.__typename + ", offersListComponent=" + this.offersListComponent + ")";
        }
    }

    /* compiled from: AndroidActivityDetailsActivityOffersComponentQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lsk/j$f;", "", "", "primary", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk.j$f, reason: from toString */
    public static final /* data */ class OffersMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String primary;

        public OffersMessage(@NotNull String primary) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            this.primary = primary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OffersMessage) && Intrinsics.m123810e(this.primary, ((OffersMessage) other).primary);
        }

        public int hashCode() {
            return this.primary.hashCode();
        }

        @NotNull
        public String toString() {
            return "OffersMessage(primary=" + this.primary + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidActivityDetailsActivityOffersComponentQuery(@NotNull ContextInput context, @NotNull String activityId, @NotNull AbstractC46506w0<DateInput> selectedDate, @NotNull AbstractC46506w0<? extends List<? extends EnumC47699f1>> detailsViewOptions, @NotNull AbstractC46506w0<? extends jc3> shoppingPath, @NotNull AbstractC46506w0<ActivityDateRangeInput> dateRange, @NotNull AbstractC46506w0<? extends List<ActivityOfferNaturalKeyInput>> selectedOffers) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(selectedDate, "selectedDate");
        Intrinsics.checkNotNullParameter(detailsViewOptions, "detailsViewOptions");
        Intrinsics.checkNotNullParameter(shoppingPath, "shoppingPath");
        Intrinsics.checkNotNullParameter(dateRange, "dateRange");
        Intrinsics.checkNotNullParameter(selectedOffers, "selectedOffers");
        this.context = context;
        this.activityId = activityId;
        this.selectedDate = selectedDate;
        this.detailsViewOptions = detailsViewOptions;
        this.shoppingPath = shoppingPath;
        this.dateRange = dateRange;
        this.selectedOffers = selectedOffers;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getActivityId() {
        return this.activityId;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C72749b3.f293685a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<ActivityDateRangeInput> m215590c() {
        return this.dateRange;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<List<EnumC47699f1>> m215591d() {
        return this.detailsViewOptions;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m215597a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<DateInput> m215592e() {
        return this.selectedDate;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidActivityDetailsActivityOffersComponentQuery)) {
            return false;
        }
        AndroidActivityDetailsActivityOffersComponentQuery androidActivityDetailsActivityOffersComponentQuery = (AndroidActivityDetailsActivityOffersComponentQuery) other;
        return Intrinsics.m123810e(this.context, androidActivityDetailsActivityOffersComponentQuery.context) && Intrinsics.m123810e(this.activityId, androidActivityDetailsActivityOffersComponentQuery.activityId) && Intrinsics.m123810e(this.selectedDate, androidActivityDetailsActivityOffersComponentQuery.selectedDate) && Intrinsics.m123810e(this.detailsViewOptions, androidActivityDetailsActivityOffersComponentQuery.detailsViewOptions) && Intrinsics.m123810e(this.shoppingPath, androidActivityDetailsActivityOffersComponentQuery.shoppingPath) && Intrinsics.m123810e(this.dateRange, androidActivityDetailsActivityOffersComponentQuery.dateRange) && Intrinsics.m123810e(this.selectedOffers, androidActivityDetailsActivityOffersComponentQuery.selectedOffers);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<List<ActivityOfferNaturalKeyInput>> m215593f() {
        return this.selectedOffers;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<jc3> m215594g() {
        return this.shoppingPath;
    }

    public int hashCode() {
        return (((((((((((this.context.hashCode() * 31) + this.activityId.hashCode()) * 31) + this.selectedDate.hashCode()) * 31) + this.detailsViewOptions.hashCode()) * 31) + this.shoppingPath.hashCode()) * 31) + this.dateRange.hashCode()) * 31) + this.selectedOffers.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "93a7009a5c855febaf6fa1c215a0b53ad75054516da5826b4005b297d9909cf6";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "AndroidActivityDetailsActivityOffersComponent";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C85658j.f353380a.m269081a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C72769f3.f293732a.m229182a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AndroidActivityDetailsActivityOffersComponentQuery(context=" + this.context + ", activityId=" + this.activityId + ", selectedDate=" + this.selectedDate + ", detailsViewOptions=" + this.detailsViewOptions + ", shoppingPath=" + this.shoppingPath + ", dateRange=" + this.dateRange + ", selectedOffers=" + this.selectedOffers + ")";
    }

    public /* synthetic */ AndroidActivityDetailsActivityOffersComponentQuery(ContextInput contextInput, String str, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, str, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05);
    }
}
