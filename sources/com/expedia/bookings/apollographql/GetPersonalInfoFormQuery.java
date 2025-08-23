package com.expedia.bookings.apollographql;

import com.expedia.bookings.apollographql.adapter.GetPersonalInfoFormQuery_ResponseAdapter;
import com.expedia.bookings.apollographql.adapter.GetPersonalInfoFormQuery_VariablesAdapter;
import com.expedia.bookings.apollographql.fragment.ProfileComponent;
import com.expedia.bookings.apollographql.selections.GetPersonalInfoFormQuerySelections;
import com.expedia.bookings.apollographql.type.ContextInput;
import com.expedia.bookings.apollographql.type.Query;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: GetPersonalInfoFormQuery.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0086\b\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003*+)B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001f\u0010\tJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00102\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b(\u0010\u001c¨\u0006,"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/GetPersonalInfoFormQuery;", "Lma/y0;", "Lcom/expedia/bookings/apollographql/GetPersonalInfoFormQuery$Data;", "Lcom/expedia/bookings/apollographql/type/ContextInput;", "context", "<init>", "(Lcom/expedia/bookings/apollographql/type/ContextInput;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "component1", "()Lcom/expedia/bookings/apollographql/type/ContextInput;", "copy", "(Lcom/expedia/bookings/apollographql/type/ContextInput;)Lcom/expedia/bookings/apollographql/GetPersonalInfoFormQuery;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/type/ContextInput;", "getContext", "Companion", "Data", "PersonalInfoForm", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class GetPersonalInfoFormQuery implements InterfaceC46510y0<Data> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String OPERATION_ID = "598359e26c113312dab6fbb2927469a2af1d813f8f595b5f934a54ee3f6212bd";

    @NotNull
    public static final String OPERATION_NAME = "getPersonalInfoForm";

    @NotNull
    private final ContextInput context;

    /* compiled from: GetPersonalInfoFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/GetPersonalInfoFormQuery$Companion;", "", "<init>", "()V", "OPERATION_ID", "", "OPERATION_DOCUMENT", "getOPERATION_DOCUMENT", "()Ljava/lang/String;", "OPERATION_NAME", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getOPERATION_DOCUMENT() {
            return "query getPersonalInfoForm($context: ContextInput!) { personalInfoForm(context: $context) { __typename ...profileComponent } }  fragment formTextInput on ProfileTextField { textLabel: label value placeholder egdsElementId inputRequired: required errorMessage readOnly }  fragment formSubmitAction on ProfileFormSubmitAction { analytics { linkName referrerId } accessibility actionContext inputIds }  fragment clientAnalytics on ClientSideAnalytics { linkName referrerId }  fragment linkAction on UILinkAction { resource { value } target analytics { __typename ...clientAnalytics } }  fragment reloadAction on ProfileReloadAction { accessibility analytics { linkName referrerId } }  fragment accountFormSubmitAction on ProfileAccountFormSubmitAction { analytics { linkName referrerId } accessibility actionContext inputIds }  fragment rewardProgramAction on ProfileRewardProgramFormAction { analytics { linkName referrerId } accessibility actionContext }  fragment primaryButton on UIPrimaryButton { primary accessibility action { __typename ...formSubmitAction ...linkAction ...reloadAction ...accountFormSubmitAction ...rewardProgramAction } }  fragment paragraph on EGDSParagraph { style text }  fragment illustration on Illustration { url description id }  fragment tertiaryButton on UITertiaryButton { primary disabled accessibility action { __typename ...formSubmitAction ...linkAction } }  fragment egdsSectionContainer on ProfileEGDSSectionContainer { heading theme elements { __typename ...formTextInput ...primaryButton ...paragraph ...illustration ...tertiaryButton } }  fragment emptyState on UIEmptyState { heading body primaryButton { __typename ...primaryButton } }  fragment formNumberInput on ProfileNumberField { numberLabel: label value placeholder isRequired: required hasError errorMessage readOnly egdsElementId }  fragment formPhoneNumberInput on ProfilePhoneNumberField { phoneLabel: label value placeholder phoneRequired: required hasError errorMessage egdsElementId }  fragment ProfileRadioButton on ProfileRadioButton { value label submitAnalytics { linkName referrerId } }  fragment radioButtonGroup on ProfileRadioButtonGroup { options { __typename ...ProfileRadioButton } selected egdsElementId }  fragment formSelectInput on ProfileSelectField { options { label value isSelected: selected } selectLabel: label hasError egdsElementId }  fragment horizontalContainer on ProfileFormHorizontalContainer { elements { __typename ...formTextInput ...formNumberInput ...formPhoneNumberInput ...radioButtonGroup ...formSelectInput } errorMessage }  fragment basicSelect on EGDSBasicSelect { options { label value selected } required readOnly disabled errorMessage label egdsElementId }  fragment textInputField on EGDSTextInputField { egdsElementId label value required errorMessage readOnly placeholder }  fragment passportFormAction on ProfilePassportFormAction { analytics { __typename ...clientAnalytics } accessibility actionContext }  fragment slimCard on ProfileSlimCard { slimCardPrimary secondaries tertiaries impressionTracking { referrerId event } icon { description id } action { __typename ...rewardProgramAction } profileAction { __typename ...passportFormAction } alertMessages }  fragment profileLink on ProfileAccountLink { linkAction: action { __typename ...passportFormAction } text size }  fragment egdsPlainTextAPI on EGDSPlainText { text }  fragment egdsInlineLinkAPI on EGDSInlineLink { text action { __typename ...linkAction } size disabled }  fragment egdsSpannableTextAPI on EGDSSpannableText { contents { __typename ...egdsPlainTextAPI ...egdsInlineLinkAPI } }  fragment profileBulletedListAPI on ProfileBulletedList { listItems { __typename ...egdsPlainTextAPI ...egdsSpannableTextAPI } }  fragment formSection on ProfileFormSection { sectionHeading: heading { headingType text } subheading requiredText: requiredTextWithA11Label { text accessibility } elements { __typename ...horizontalContainer ...formTextInput ...formNumberInput ...formPhoneNumberInput ...radioButtonGroup ...basicSelect ...textInputField ...formSelectInput ...slimCard ...profileLink ...profileBulletedListAPI } }  fragment errorSummary on EGDSErrorSummary { errorSummaryHeading: heading errorSummaryBody: body { text } analytics { linkName referrerId } impressionAnalytics { event referrerId } }  fragment egdsToast on EGDSToast { text }  fragment profileComponent on ProfileComponent { elements { __typename ...egdsSectionContainer ...emptyState ...horizontalContainer ...formSection ...errorSummary ...primaryButton } impressionAnalytics { event referrerId } toast { __typename ...egdsToast } }";
        }

        private Companion() {
        }
    }

    /* compiled from: GetPersonalInfoFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/GetPersonalInfoFormQuery$Data;", "Lma/y0$a;", "Lcom/expedia/bookings/apollographql/GetPersonalInfoFormQuery$PersonalInfoForm;", "personalInfoForm", "<init>", "(Lcom/expedia/bookings/apollographql/GetPersonalInfoFormQuery$PersonalInfoForm;)V", "component1", "()Lcom/expedia/bookings/apollographql/GetPersonalInfoFormQuery$PersonalInfoForm;", "copy", "(Lcom/expedia/bookings/apollographql/GetPersonalInfoFormQuery$PersonalInfoForm;)Lcom/expedia/bookings/apollographql/GetPersonalInfoFormQuery$Data;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/GetPersonalInfoFormQuery$PersonalInfoForm;", GetPersonalInfoFormQuery.OPERATION_NAME, "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        @NotNull
        private final PersonalInfoForm personalInfoForm;

        public Data(@NotNull PersonalInfoForm personalInfoForm) {
            Intrinsics.checkNotNullParameter(personalInfoForm, "personalInfoForm");
            this.personalInfoForm = personalInfoForm;
        }

        public static /* synthetic */ Data copy$default(Data data, PersonalInfoForm personalInfoForm, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                personalInfoForm = data.personalInfoForm;
            }
            return data.copy(personalInfoForm);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final PersonalInfoForm getPersonalInfoForm() {
            return this.personalInfoForm;
        }

        @NotNull
        public final Data copy(@NotNull PersonalInfoForm personalInfoForm) {
            Intrinsics.checkNotNullParameter(personalInfoForm, "personalInfoForm");
            return new Data(personalInfoForm);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.personalInfoForm, ((Data) other).personalInfoForm);
        }

        @NotNull
        public final PersonalInfoForm getPersonalInfoForm() {
            return this.personalInfoForm;
        }

        public int hashCode() {
            return this.personalInfoForm.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(personalInfoForm=" + this.personalInfoForm + ")";
        }
    }

    /* compiled from: GetPersonalInfoFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/GetPersonalInfoFormQuery$PersonalInfoForm;", "", "__typename", "", "profileComponent", "Lcom/expedia/bookings/apollographql/fragment/ProfileComponent;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/ProfileComponent;)V", "get__typename", "()Ljava/lang/String;", "getProfileComponent", "()Lcom/expedia/bookings/apollographql/fragment/ProfileComponent;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class PersonalInfoForm {

        @NotNull
        private final String __typename;

        @NotNull
        private final ProfileComponent profileComponent;

        public PersonalInfoForm(@NotNull String __typename, @NotNull ProfileComponent profileComponent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(profileComponent, "profileComponent");
            this.__typename = __typename;
            this.profileComponent = profileComponent;
        }

        public static /* synthetic */ PersonalInfoForm copy$default(PersonalInfoForm personalInfoForm, String str, ProfileComponent profileComponent, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = personalInfoForm.__typename;
            }
            if ((i14 & 2) != 0) {
                profileComponent = personalInfoForm.profileComponent;
            }
            return personalInfoForm.copy(str, profileComponent);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final ProfileComponent getProfileComponent() {
            return this.profileComponent;
        }

        @NotNull
        public final PersonalInfoForm copy(@NotNull String __typename, @NotNull ProfileComponent profileComponent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(profileComponent, "profileComponent");
            return new PersonalInfoForm(__typename, profileComponent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PersonalInfoForm)) {
                return false;
            }
            PersonalInfoForm personalInfoForm = (PersonalInfoForm) other;
            return Intrinsics.m123810e(this.__typename, personalInfoForm.__typename) && Intrinsics.m123810e(this.profileComponent, personalInfoForm.profileComponent);
        }

        @NotNull
        public final ProfileComponent getProfileComponent() {
            return this.profileComponent;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.profileComponent.hashCode();
        }

        @NotNull
        public String toString() {
            return "PersonalInfoForm(__typename=" + this.__typename + ", profileComponent=" + this.profileComponent + ")";
        }
    }

    public GetPersonalInfoFormQuery(@NotNull ContextInput context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public static /* synthetic */ GetPersonalInfoFormQuery copy$default(GetPersonalInfoFormQuery getPersonalInfoFormQuery, ContextInput contextInput, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            contextInput = getPersonalInfoFormQuery.context;
        }
        return getPersonalInfoFormQuery.copy(contextInput);
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(GetPersonalInfoFormQuery_ResponseAdapter.Data.INSTANCE, false, 1, null);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    public final GetPersonalInfoFormQuery copy(@NotNull ContextInput context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new GetPersonalInfoFormQuery(context);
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
        return (other instanceof GetPersonalInfoFormQuery) && Intrinsics.m123810e(this.context, ((GetPersonalInfoFormQuery) other).context);
    }

    @NotNull
    public final ContextInput getContext() {
        return this.context;
    }

    public int hashCode() {
        return this.context.hashCode();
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
        return new C46499t.a("data", Query.INSTANCE.getType()).m146486e(GetPersonalInfoFormQuerySelections.INSTANCE.get__root()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        GetPersonalInfoFormQuery_VariablesAdapter.INSTANCE.serializeVariables(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "GetPersonalInfoFormQuery(context=" + this.context + ")";
    }
}
