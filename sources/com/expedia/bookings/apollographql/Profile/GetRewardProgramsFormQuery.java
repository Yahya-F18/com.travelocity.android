package com.expedia.bookings.apollographql.Profile;

import com.expedia.bookings.apollographql.Profile.adapter.GetRewardProgramsFormQuery_ResponseAdapter;
import com.expedia.bookings.apollographql.Profile.adapter.GetRewardProgramsFormQuery_VariablesAdapter;
import com.expedia.bookings.apollographql.Profile.selections.GetRewardProgramsFormQuerySelections;
import com.expedia.bookings.apollographql.fragment.ProfileAccountFormComponent;
import com.expedia.bookings.apollographql.type.ContextInput;
import com.expedia.bookings.apollographql.type.Query;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: GetRewardProgramsFormQuery.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0086\b\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000301/B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J,\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005HÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b#\u0010\u000bJ\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020\u00122\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010+\u001a\u0004\b,\u0010\u001eR\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b.\u0010 ¨\u00062"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Profile/GetRewardProgramsFormQuery;", "Lma/y0;", "Lcom/expedia/bookings/apollographql/Profile/GetRewardProgramsFormQuery$Data;", "Lcom/expedia/bookings/apollographql/type/ContextInput;", "context", "Lma/w0;", "", "formContext", "<init>", "(Lcom/expedia/bookings/apollographql/type/ContextInput;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "component1", "()Lcom/expedia/bookings/apollographql/type/ContextInput;", "component2", "()Lma/w0;", "copy", "(Lcom/expedia/bookings/apollographql/type/ContextInput;Lma/w0;)Lcom/expedia/bookings/apollographql/Profile/GetRewardProgramsFormQuery;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/type/ContextInput;", "getContext", "Lma/w0;", "getFormContext", "Companion", "Data", "RewardProgramsForm", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class GetRewardProgramsFormQuery implements InterfaceC46510y0<Data> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String OPERATION_ID = "fe05df27967fcfaa180784396d2121a64530be1164478aa8dba63fbdd0190ad1";

    @NotNull
    public static final String OPERATION_NAME = "getRewardProgramsForm";

    @NotNull
    private final ContextInput context;

    @NotNull
    private final AbstractC46506w0<String> formContext;

    /* compiled from: GetRewardProgramsFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Profile/GetRewardProgramsFormQuery$Companion;", "", "<init>", "()V", "OPERATION_ID", "", "OPERATION_DOCUMENT", "getOPERATION_DOCUMENT", "()Ljava/lang/String;", "OPERATION_NAME", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getOPERATION_DOCUMENT() {
            return "query getRewardProgramsForm($context: ContextInput!, $formContext: String) { rewardProgramsForm(context: $context, formContext: $formContext) { __typename ...profileAccountFormComponent } }  fragment formTextInput on ProfileTextField { textLabel: label value placeholder egdsElementId inputRequired: required errorMessage readOnly }  fragment formSubmitAction on ProfileFormSubmitAction { analytics { linkName referrerId } accessibility actionContext inputIds }  fragment clientAnalytics on ClientSideAnalytics { linkName referrerId }  fragment linkAction on UILinkAction { resource { value } target analytics { __typename ...clientAnalytics } }  fragment reloadAction on ProfileReloadAction { accessibility analytics { linkName referrerId } }  fragment accountFormSubmitAction on ProfileAccountFormSubmitAction { analytics { linkName referrerId } accessibility actionContext inputIds }  fragment rewardProgramAction on ProfileRewardProgramFormAction { analytics { linkName referrerId } accessibility actionContext }  fragment primaryButton on UIPrimaryButton { primary accessibility action { __typename ...formSubmitAction ...linkAction ...reloadAction ...accountFormSubmitAction ...rewardProgramAction } }  fragment paragraph on EGDSParagraph { style text }  fragment illustration on Illustration { url description id }  fragment tertiaryButton on UITertiaryButton { primary disabled accessibility action { __typename ...formSubmitAction ...linkAction } }  fragment egdsSectionContainer on ProfileEGDSSectionContainer { heading theme elements { __typename ...formTextInput ...primaryButton ...paragraph ...illustration ...tertiaryButton } }  fragment emptyState on UIEmptyState { heading body primaryButton { __typename ...primaryButton } }  fragment errorSummary on EGDSErrorSummary { errorSummaryHeading: heading errorSummaryBody: body { text } analytics { linkName referrerId } impressionAnalytics { event referrerId } }  fragment basicSelect on EGDSBasicSelect { options { label value selected } required readOnly disabled errorMessage label egdsElementId }  fragment icon on Icon { id token description }  fragment typeaheadInfo on TypeaheadInfo { client isDestination lineOfBusiness maxNumberOfResults packageType personalize regionType typeaheadFeatures }  fragment typeaheadInputField on EGDSTypeaheadInputField { egdsElementId errorMessage instructions label leftIcon { __typename ...icon } placeholder typeaheadPlaceholder renderType required rightIcon { __typename ...icon } typeaheadInfo { __typename ...typeaheadInfo } value }  fragment passportFormAction on ProfilePassportFormAction { analytics { __typename ...clientAnalytics } accessibility actionContext }  fragment slimCard on ProfileSlimCard { slimCardPrimary secondaries tertiaries impressionTracking { referrerId event } icon { description id } action { __typename ...rewardProgramAction } profileAction { __typename ...passportFormAction } alertMessages }  fragment formNumberInput on ProfileNumberField { numberLabel: label value placeholder isRequired: required hasError errorMessage readOnly egdsElementId }  fragment formPhoneNumberInput on ProfilePhoneNumberField { phoneLabel: label value placeholder phoneRequired: required hasError errorMessage egdsElementId }  fragment ProfileRadioButton on ProfileRadioButton { value label submitAnalytics { linkName referrerId } }  fragment radioButtonGroup on ProfileRadioButtonGroup { options { __typename ...ProfileRadioButton } selected egdsElementId }  fragment formSelectInput on ProfileSelectField { options { label value isSelected: selected } selectLabel: label hasError egdsElementId }  fragment horizontalContainer on ProfileFormHorizontalContainer { elements { __typename ...formTextInput ...formNumberInput ...formPhoneNumberInput ...radioButtonGroup ...formSelectInput } errorMessage }  fragment textInputField on EGDSTextInputField { egdsElementId label value required errorMessage readOnly placeholder }  fragment profileLink on ProfileAccountLink { linkAction: action { __typename ...passportFormAction } text size }  fragment egdsPlainTextAPI on EGDSPlainText { text }  fragment egdsInlineLinkAPI on EGDSInlineLink { text action { __typename ...linkAction } size disabled }  fragment egdsSpannableTextAPI on EGDSSpannableText { contents { __typename ...egdsPlainTextAPI ...egdsInlineLinkAPI } }  fragment profileBulletedListAPI on ProfileBulletedList { listItems { __typename ...egdsPlainTextAPI ...egdsSpannableTextAPI } }  fragment formSection on ProfileFormSection { sectionHeading: heading { headingType text } subheading requiredText: requiredTextWithA11Label { text accessibility } elements { __typename ...horizontalContainer ...formTextInput ...formNumberInput ...formPhoneNumberInput ...radioButtonGroup ...basicSelect ...textInputField ...formSelectInput ...slimCard ...profileLink ...profileBulletedListAPI } }  fragment heading on EGDSHeading { headingType text }  fragment messagingCard on UIMessagingCard { primary secondaries graphic { __typename ...icon } }  fragment egdsBasicCheckBoxAPI on EGDSBasicCheckBox { checkBoxDescription: description egdsElementId enabled errorMessage checkBoxLabel: label { text } name isRequired: required state checkedAnalytics { __typename ...clientAnalytics } uncheckedAnalytics { __typename ...clientAnalytics } }  fragment egdsCheckBoxGroupAPI on EGDSCheckBoxGroup { errorMessage options { __typename ...egdsBasicCheckBoxAPI } }  fragment egdsToast on EGDSToast { text }  fragment secondaryButton on UISecondaryButton { primary accessibility action { __typename ...formSubmitAction ...rewardProgramAction ...accountFormSubmitAction } }  fragment profileExitFlowAPIAction on ProfileExitFlowAction { accessibility clientAnalytics: analytics { __typename ...clientAnalytics } }  fragment clientSideAnalytics on ClientSideAnalytics { referrerId linkName }  fragment profileExitFlowAndSignOutAPIAction on ProfileExitFlowAndSignOutAction { accessibility clientAnalytics: analytics { __typename ...clientSideAnalytics } }  fragment profileButton on ProfileButton { __typename button { __typename ...primaryButton ...secondaryButton ...tertiaryButton } action { __typename ...passportFormAction ...accountFormSubmitAction ...profileExitFlowAPIAction ...profileExitFlowAndSignOutAPIAction } }  fragment profileFormVerticalComponent on ProfileAccountFormVerticalComponent { elements { __typename ...egdsSectionContainer ...primaryButton ...emptyState ...errorSummary ...paragraph ...basicSelect ...typeaheadInputField ...slimCard ...formSection ...heading ...messagingCard ...egdsCheckBoxGroupAPI } impressionAnalytics { event referrerId } toast { __typename ...egdsToast } anchoredButtons { __typename ...profileButton } anchoredButton { __typename ...profileButton } anchoredButtonsLayout }  fragment profileFormBottomSheet on ProfileAccountFormBottomSheetComponent { bottomSheetElements { __typename ...heading ...errorSummary ...basicSelect ...textInputField ...primaryButton ...secondaryButton } impressionAnalytics { event referrerId } }  fragment profilePushUI on ProfilePushUI { title content { __typename ...profileFormVerticalComponent ...profileFormBottomSheet } }  fragment profileActionDialogAPIComponent on ProfileActionDialogComponent { heading dialogContent: content { __typename ... on EGDSPlainText { text } } actionButtons { __typename ...profileButton } actionButtonLayout disableBackground impressionAnalytics { event referrerId } }  fragment profilePresentUI on ProfilePresentUI { content { __typename ...profileFormVerticalComponent ...profileFormBottomSheet ...profileActionDialogAPIComponent } }  fragment profilePopUIToRoot on ProfilePopUIToRoot { content { __typename ...profileFormVerticalComponent ...profileFormBottomSheet } }  fragment profileAccountFormComponent on ProfileAccountFormComponent { __typename ...profileFormVerticalComponent ...profileFormBottomSheet ...profilePushUI ...profilePresentUI ...profilePopUIToRoot }";
        }

        private Companion() {
        }
    }

    /* compiled from: GetRewardProgramsFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Profile/GetRewardProgramsFormQuery$Data;", "Lma/y0$a;", "Lcom/expedia/bookings/apollographql/Profile/GetRewardProgramsFormQuery$RewardProgramsForm;", "rewardProgramsForm", "<init>", "(Lcom/expedia/bookings/apollographql/Profile/GetRewardProgramsFormQuery$RewardProgramsForm;)V", "component1", "()Lcom/expedia/bookings/apollographql/Profile/GetRewardProgramsFormQuery$RewardProgramsForm;", "copy", "(Lcom/expedia/bookings/apollographql/Profile/GetRewardProgramsFormQuery$RewardProgramsForm;)Lcom/expedia/bookings/apollographql/Profile/GetRewardProgramsFormQuery$Data;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/Profile/GetRewardProgramsFormQuery$RewardProgramsForm;", GetRewardProgramsFormQuery.OPERATION_NAME, "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        @NotNull
        private final RewardProgramsForm rewardProgramsForm;

        public Data(@NotNull RewardProgramsForm rewardProgramsForm) {
            Intrinsics.checkNotNullParameter(rewardProgramsForm, "rewardProgramsForm");
            this.rewardProgramsForm = rewardProgramsForm;
        }

        public static /* synthetic */ Data copy$default(Data data, RewardProgramsForm rewardProgramsForm, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                rewardProgramsForm = data.rewardProgramsForm;
            }
            return data.copy(rewardProgramsForm);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final RewardProgramsForm getRewardProgramsForm() {
            return this.rewardProgramsForm;
        }

        @NotNull
        public final Data copy(@NotNull RewardProgramsForm rewardProgramsForm) {
            Intrinsics.checkNotNullParameter(rewardProgramsForm, "rewardProgramsForm");
            return new Data(rewardProgramsForm);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.rewardProgramsForm, ((Data) other).rewardProgramsForm);
        }

        @NotNull
        public final RewardProgramsForm getRewardProgramsForm() {
            return this.rewardProgramsForm;
        }

        public int hashCode() {
            return this.rewardProgramsForm.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(rewardProgramsForm=" + this.rewardProgramsForm + ")";
        }
    }

    /* compiled from: GetRewardProgramsFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Profile/GetRewardProgramsFormQuery$RewardProgramsForm;", "", "__typename", "", "profileAccountFormComponent", "Lcom/expedia/bookings/apollographql/fragment/ProfileAccountFormComponent;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/ProfileAccountFormComponent;)V", "get__typename", "()Ljava/lang/String;", "getProfileAccountFormComponent", "()Lcom/expedia/bookings/apollographql/fragment/ProfileAccountFormComponent;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class RewardProgramsForm {

        @NotNull
        private final String __typename;

        @NotNull
        private final ProfileAccountFormComponent profileAccountFormComponent;

        public RewardProgramsForm(@NotNull String __typename, @NotNull ProfileAccountFormComponent profileAccountFormComponent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(profileAccountFormComponent, "profileAccountFormComponent");
            this.__typename = __typename;
            this.profileAccountFormComponent = profileAccountFormComponent;
        }

        public static /* synthetic */ RewardProgramsForm copy$default(RewardProgramsForm rewardProgramsForm, String str, ProfileAccountFormComponent profileAccountFormComponent, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = rewardProgramsForm.__typename;
            }
            if ((i14 & 2) != 0) {
                profileAccountFormComponent = rewardProgramsForm.profileAccountFormComponent;
            }
            return rewardProgramsForm.copy(str, profileAccountFormComponent);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final ProfileAccountFormComponent getProfileAccountFormComponent() {
            return this.profileAccountFormComponent;
        }

        @NotNull
        public final RewardProgramsForm copy(@NotNull String __typename, @NotNull ProfileAccountFormComponent profileAccountFormComponent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(profileAccountFormComponent, "profileAccountFormComponent");
            return new RewardProgramsForm(__typename, profileAccountFormComponent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RewardProgramsForm)) {
                return false;
            }
            RewardProgramsForm rewardProgramsForm = (RewardProgramsForm) other;
            return Intrinsics.m123810e(this.__typename, rewardProgramsForm.__typename) && Intrinsics.m123810e(this.profileAccountFormComponent, rewardProgramsForm.profileAccountFormComponent);
        }

        @NotNull
        public final ProfileAccountFormComponent getProfileAccountFormComponent() {
            return this.profileAccountFormComponent;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.profileAccountFormComponent.hashCode();
        }

        @NotNull
        public String toString() {
            return "RewardProgramsForm(__typename=" + this.__typename + ", profileAccountFormComponent=" + this.profileAccountFormComponent + ")";
        }
    }

    public GetRewardProgramsFormQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<String> formContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(formContext, "formContext");
        this.context = context;
        this.formContext = formContext;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetRewardProgramsFormQuery copy$default(GetRewardProgramsFormQuery getRewardProgramsFormQuery, ContextInput contextInput, AbstractC46506w0 abstractC46506w0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            contextInput = getRewardProgramsFormQuery.context;
        }
        if ((i14 & 2) != 0) {
            abstractC46506w0 = getRewardProgramsFormQuery.formContext;
        }
        return getRewardProgramsFormQuery.copy(contextInput, abstractC46506w0);
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(GetRewardProgramsFormQuery_ResponseAdapter.Data.INSTANCE, false, 1, null);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    public final AbstractC46506w0<String> component2() {
        return this.formContext;
    }

    @NotNull
    public final GetRewardProgramsFormQuery copy(@NotNull ContextInput context, @NotNull AbstractC46506w0<String> formContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(formContext, "formContext");
        return new GetRewardProgramsFormQuery(context, formContext);
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.getOPERATION_DOCUMENT();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetRewardProgramsFormQuery)) {
            return false;
        }
        GetRewardProgramsFormQuery getRewardProgramsFormQuery = (GetRewardProgramsFormQuery) other;
        return Intrinsics.m123810e(this.context, getRewardProgramsFormQuery.context) && Intrinsics.m123810e(this.formContext, getRewardProgramsFormQuery.formContext);
    }

    @NotNull
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    public final AbstractC46506w0<String> getFormContext() {
        return this.formContext;
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.formContext.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return OPERATION_ID;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return OPERATION_NAME;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", Query.INSTANCE.getType()).m146486e(GetRewardProgramsFormQuerySelections.INSTANCE.get__root()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        GetRewardProgramsFormQuery_VariablesAdapter.INSTANCE.serializeVariables(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "GetRewardProgramsFormQuery(context=" + this.context + ", formContext=" + this.formContext + ")";
    }

    public /* synthetic */ GetRewardProgramsFormQuery(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0);
    }
}
