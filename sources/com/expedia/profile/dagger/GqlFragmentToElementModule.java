package com.expedia.profile.dagger;

import com.expedia.bookings.apollographql.fragment.BasicSelect;
import com.expedia.bookings.apollographql.fragment.EgdsCheckBoxGroupAPI;
import com.expedia.bookings.apollographql.fragment.EgdsInlineLinkAPI;
import com.expedia.bookings.apollographql.fragment.EgdsPlainTextAPI;
import com.expedia.bookings.apollographql.fragment.EgdsSectionContainer;
import com.expedia.bookings.apollographql.fragment.EgdsSpannableTextAPI;
import com.expedia.bookings.apollographql.fragment.EmptyState;
import com.expedia.bookings.apollographql.fragment.ErrorSummary;
import com.expedia.bookings.apollographql.fragment.FormNumberInput;
import com.expedia.bookings.apollographql.fragment.FormPhoneNumberInput;
import com.expedia.bookings.apollographql.fragment.FormSection;
import com.expedia.bookings.apollographql.fragment.FormSelectInput;
import com.expedia.bookings.apollographql.fragment.FormTextInput;
import com.expedia.bookings.apollographql.fragment.Heading;
import com.expedia.bookings.apollographql.fragment.HorizontalContainer;
import com.expedia.bookings.apollographql.fragment.Illustration;
import com.expedia.bookings.apollographql.fragment.MessagingCard;
import com.expedia.bookings.apollographql.fragment.Paragraph;
import com.expedia.bookings.apollographql.fragment.PrimaryButton;
import com.expedia.bookings.apollographql.fragment.ProfileAccountFormComponent;
import com.expedia.bookings.apollographql.fragment.ProfileActionDialogAPIComponent;
import com.expedia.bookings.apollographql.fragment.ProfileBulletedListAPI;
import com.expedia.bookings.apollographql.fragment.ProfileButton;
import com.expedia.bookings.apollographql.fragment.ProfileComponent;
import com.expedia.bookings.apollographql.fragment.ProfileFormBottomSheet;
import com.expedia.bookings.apollographql.fragment.ProfileFormContent;
import com.expedia.bookings.apollographql.fragment.ProfileFormVerticalComponent;
import com.expedia.bookings.apollographql.fragment.ProfileLink;
import com.expedia.bookings.apollographql.fragment.ProfilePopUIToRoot;
import com.expedia.bookings.apollographql.fragment.ProfilePresentUI;
import com.expedia.bookings.apollographql.fragment.ProfilePushUI;
import com.expedia.bookings.apollographql.fragment.RadioButtonGroup;
import com.expedia.bookings.apollographql.fragment.SecondaryButton;
import com.expedia.bookings.apollographql.fragment.SlimCard;
import com.expedia.bookings.apollographql.fragment.TertiaryButton;
import com.expedia.bookings.apollographql.fragment.TextInputField;
import com.expedia.bookings.apollographql.fragment.TypeaheadInputField;
import com.expedia.bookings.data.sdui.transformer.GQLFragmentTransformer;
import com.expedia.profile.transformer.BottomSheetTransformer;
import com.expedia.profile.transformer.CheckBoxTransformer;
import com.expedia.profile.transformer.EGDSInlineLinkTransformer;
import com.expedia.profile.transformer.EGDSPlainTextTransformer;
import com.expedia.profile.transformer.EGDSSpannableTextTransformer;
import com.expedia.profile.transformer.EgdsSectionContainerTransformer;
import com.expedia.profile.transformer.EmptyStateTransformer;
import com.expedia.profile.transformer.ErrorSummaryTransformer;
import com.expedia.profile.transformer.FormSectionToElementTransformer;
import com.expedia.profile.transformer.FormTextInputTransformer;
import com.expedia.profile.transformer.HeadingTransformer;
import com.expedia.profile.transformer.HorizontalContainerTransformer;
import com.expedia.profile.transformer.IllustrationTransformer;
import com.expedia.profile.transformer.MessagingCardTransformer;
import com.expedia.profile.transformer.NumberInputTransformer;
import com.expedia.profile.transformer.ParagraphTransformer;
import com.expedia.profile.transformer.PhoneNumberFieldTransformer;
import com.expedia.profile.transformer.PopUITransformer;
import com.expedia.profile.transformer.PresentUITransformer;
import com.expedia.profile.transformer.PrimaryButtonTransformer;
import com.expedia.profile.transformer.ProfileAccountFormComponentTransformer;
import com.expedia.profile.transformer.ProfileActionDialogComponentTransformer;
import com.expedia.profile.transformer.ProfileBulletedListTransformer;
import com.expedia.profile.transformer.ProfileButtonTransformer;
import com.expedia.profile.transformer.ProfileComponentTransformer;
import com.expedia.profile.transformer.ProfileFormContentTransformer;
import com.expedia.profile.transformer.ProfileLinkTransformer;
import com.expedia.profile.transformer.ProfileVerticalComponentTransformer;
import com.expedia.profile.transformer.PushUITransformer;
import com.expedia.profile.transformer.RadioButtonGroupTransformer;
import com.expedia.profile.transformer.SecondaryButtonTransformer;
import com.expedia.profile.transformer.SelectInputFieldTransformer;
import com.expedia.profile.transformer.SelectInputTransformer;
import com.expedia.profile.transformer.SlimCardTransformer;
import com.expedia.profile.transformer.TertiaryButtonTransformer;
import com.expedia.profile.transformer.TextInputFieldTransformer;
import com.expedia.profile.transformer.TypeAheadTransformer;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: GqlFragmentToElementModule.kt */
@Metadata(m122959d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H'J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\tH'J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u000bH'J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\rH'J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u000fH'J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0011H'J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0013H'J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0015H'J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0017H'J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0019H'J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u001bH'J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u001dH'J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u001fH'J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020!H'J\u0010\u0010\"\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020#H'J\u0010\u0010$\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020%H'J\u0010\u0010&\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020'H'J\u0010\u0010(\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020)H'J\u0010\u0010*\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020+H'J\u0010\u0010,\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020-H'J\u0010\u0010.\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020/H'J\u0010\u00100\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u000201H'J\u0010\u00102\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u000203H'J\u0010\u00104\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u000205H'J\u0010\u00106\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u000207H'J\u0010\u00108\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u000209H'J\u0010\u0010:\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020;H'J\u0010\u0010<\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020=H'J\u0010\u0010>\u001a\u00020\u00032\u0006\u0010?\u001a\u00020@H'J\u0010\u0010A\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020BH'J\u0010\u0010C\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020DH'J\u0010\u0010E\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020FH'J\u0010\u0010G\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020HH'J\u0010\u0010I\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020JH'J\u0010\u0010K\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020LH'J\u0010\u0010M\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020NH'¨\u0006O"}, m122960d2 = {"Lcom/expedia/profile/dagger/GqlFragmentToElementModule;", "", "provideEgdsSectionContainerTransformer", "Lcom/expedia/bookings/data/sdui/transformer/GQLFragmentTransformer;", "transformer", "Lcom/expedia/profile/transformer/EgdsSectionContainerTransformer;", "provideProfileVerticalComponentTransformer", "Lcom/expedia/profile/transformer/ProfileVerticalComponentTransformer;", "provideProfileButtonTransformer", "Lcom/expedia/profile/transformer/ProfileButtonTransformer;", "provideProfileFormContentTransformer", "Lcom/expedia/profile/transformer/ProfileFormContentTransformer;", "provideProfileComponentTransformer", "Lcom/expedia/profile/transformer/ProfileComponentTransformer;", "provideProfileAccountFormComponentTransformer", "Lcom/expedia/profile/transformer/ProfileAccountFormComponentTransformer;", "provideEmptyStateTransformer", "Lcom/expedia/profile/transformer/EmptyStateTransformer;", "provideFormTextInputTransformer", "Lcom/expedia/profile/transformer/FormTextInputTransformer;", "provideTextInputFieldTransformer", "Lcom/expedia/profile/transformer/TextInputFieldTransformer;", "provideIllustrationTransformer", "Lcom/expedia/profile/transformer/IllustrationTransformer;", "provideParagraphTransformer", "Lcom/expedia/profile/transformer/ParagraphTransformer;", "provideErrorSummaryTransformer", "Lcom/expedia/profile/transformer/ErrorSummaryTransformer;", "providePrimaryButtonTransformer", "Lcom/expedia/profile/transformer/PrimaryButtonTransformer;", "provideSecondaryButtonTransformer", "Lcom/expedia/profile/transformer/SecondaryButtonTransformer;", "provideHeadingTransformer", "Lcom/expedia/profile/transformer/HeadingTransformer;", "provideRadioButtonGroupTransformer", "Lcom/expedia/profile/transformer/RadioButtonGroupTransformer;", "provideTertiaryButtonTransformer", "Lcom/expedia/profile/transformer/TertiaryButtonTransformer;", "provideFormSectionToElementTransformer", "Lcom/expedia/profile/transformer/FormSectionToElementTransformer;", "provideHorizontalContainerTransformer", "Lcom/expedia/profile/transformer/HorizontalContainerTransformer;", "providePhoneNumberFieldTransformer", "Lcom/expedia/profile/transformer/PhoneNumberFieldTransformer;", "provideSelectInputFieldTransformer", "Lcom/expedia/profile/transformer/SelectInputFieldTransformer;", "providePushUITransformer", "Lcom/expedia/profile/transformer/PushUITransformer;", "providePopUITransformer", "Lcom/expedia/profile/transformer/PopUITransformer;", "providePresentUITransformer", "Lcom/expedia/profile/transformer/PresentUITransformer;", "provideBottomSheetTransformer", "Lcom/expedia/profile/transformer/BottomSheetTransformer;", "provideNumberInputTransformer", "Lcom/expedia/profile/transformer/NumberInputTransformer;", "provideMessagingCardTransformer", "Lcom/expedia/profile/transformer/MessagingCardTransformer;", "provideSelectInputTransformer", "Lcom/expedia/profile/transformer/SelectInputTransformer;", "provideTypeAheadTransformer", "Lcom/expedia/profile/transformer/TypeAheadTransformer;", "provideSlimCardTransformer", "tranformer", "Lcom/expedia/profile/transformer/SlimCardTransformer;", "provideProfileLinkTransformer", "Lcom/expedia/profile/transformer/ProfileLinkTransformer;", "provideEGDSCheckBoxGroupAPITransformer", "Lcom/expedia/profile/transformer/CheckBoxTransformer;", "provideEgdsPlainTextAPIAPITransformer", "Lcom/expedia/profile/transformer/EGDSPlainTextTransformer;", "provideProfileBulletedListAPITransformer", "Lcom/expedia/profile/transformer/ProfileBulletedListTransformer;", "provideEgdsInlineLinkAPITransformer", "Lcom/expedia/profile/transformer/EGDSInlineLinkTransformer;", "provideEGDSSpannableTextTransformer", "Lcom/expedia/profile/transformer/EGDSSpannableTextTransformer;", "provideProfileActionDialogComponentTransformer", "Lcom/expedia/profile/transformer/ProfileActionDialogComponentTransformer;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface GqlFragmentToElementModule {
    @FragmentClassKey(ProfileFormBottomSheet.class)
    @NotNull
    GQLFragmentTransformer provideBottomSheetTransformer(@NotNull BottomSheetTransformer transformer);

    @FragmentClassKey(EgdsCheckBoxGroupAPI.class)
    @NotNull
    GQLFragmentTransformer provideEGDSCheckBoxGroupAPITransformer(@NotNull CheckBoxTransformer transformer);

    @FragmentClassKey(EgdsSpannableTextAPI.class)
    @NotNull
    GQLFragmentTransformer provideEGDSSpannableTextTransformer(@NotNull EGDSSpannableTextTransformer transformer);

    @FragmentClassKey(EgdsInlineLinkAPI.class)
    @NotNull
    GQLFragmentTransformer provideEgdsInlineLinkAPITransformer(@NotNull EGDSInlineLinkTransformer transformer);

    @FragmentClassKey(EgdsPlainTextAPI.class)
    @NotNull
    GQLFragmentTransformer provideEgdsPlainTextAPIAPITransformer(@NotNull EGDSPlainTextTransformer transformer);

    @FragmentClassKey(EgdsSectionContainer.class)
    @NotNull
    GQLFragmentTransformer provideEgdsSectionContainerTransformer(@NotNull EgdsSectionContainerTransformer transformer);

    @FragmentClassKey(EmptyState.class)
    @NotNull
    GQLFragmentTransformer provideEmptyStateTransformer(@NotNull EmptyStateTransformer transformer);

    @FragmentClassKey(ErrorSummary.class)
    @NotNull
    GQLFragmentTransformer provideErrorSummaryTransformer(@NotNull ErrorSummaryTransformer transformer);

    @FragmentClassKey(FormSection.class)
    @NotNull
    GQLFragmentTransformer provideFormSectionToElementTransformer(@NotNull FormSectionToElementTransformer transformer);

    @FragmentClassKey(FormTextInput.class)
    @NotNull
    GQLFragmentTransformer provideFormTextInputTransformer(@NotNull FormTextInputTransformer transformer);

    @FragmentClassKey(Heading.class)
    @NotNull
    GQLFragmentTransformer provideHeadingTransformer(@NotNull HeadingTransformer transformer);

    @FragmentClassKey(HorizontalContainer.class)
    @NotNull
    GQLFragmentTransformer provideHorizontalContainerTransformer(@NotNull HorizontalContainerTransformer transformer);

    @FragmentClassKey(Illustration.class)
    @NotNull
    GQLFragmentTransformer provideIllustrationTransformer(@NotNull IllustrationTransformer transformer);

    @FragmentClassKey(MessagingCard.class)
    @NotNull
    GQLFragmentTransformer provideMessagingCardTransformer(@NotNull MessagingCardTransformer transformer);

    @FragmentClassKey(FormNumberInput.class)
    @NotNull
    GQLFragmentTransformer provideNumberInputTransformer(@NotNull NumberInputTransformer transformer);

    @FragmentClassKey(Paragraph.class)
    @NotNull
    GQLFragmentTransformer provideParagraphTransformer(@NotNull ParagraphTransformer transformer);

    @FragmentClassKey(FormPhoneNumberInput.class)
    @NotNull
    GQLFragmentTransformer providePhoneNumberFieldTransformer(@NotNull PhoneNumberFieldTransformer transformer);

    @FragmentClassKey(ProfilePopUIToRoot.class)
    @NotNull
    GQLFragmentTransformer providePopUITransformer(@NotNull PopUITransformer transformer);

    @FragmentClassKey(ProfilePresentUI.class)
    @NotNull
    GQLFragmentTransformer providePresentUITransformer(@NotNull PresentUITransformer transformer);

    @FragmentClassKey(PrimaryButton.class)
    @NotNull
    GQLFragmentTransformer providePrimaryButtonTransformer(@NotNull PrimaryButtonTransformer transformer);

    @FragmentClassKey(ProfileAccountFormComponent.class)
    @NotNull
    GQLFragmentTransformer provideProfileAccountFormComponentTransformer(@NotNull ProfileAccountFormComponentTransformer transformer);

    @FragmentClassKey(ProfileActionDialogAPIComponent.class)
    @NotNull
    GQLFragmentTransformer provideProfileActionDialogComponentTransformer(@NotNull ProfileActionDialogComponentTransformer transformer);

    @FragmentClassKey(ProfileBulletedListAPI.class)
    @NotNull
    GQLFragmentTransformer provideProfileBulletedListAPITransformer(@NotNull ProfileBulletedListTransformer transformer);

    @FragmentClassKey(ProfileButton.class)
    @NotNull
    GQLFragmentTransformer provideProfileButtonTransformer(@NotNull ProfileButtonTransformer transformer);

    @FragmentClassKey(ProfileComponent.class)
    @NotNull
    GQLFragmentTransformer provideProfileComponentTransformer(@NotNull ProfileComponentTransformer transformer);

    @FragmentClassKey(ProfileFormContent.class)
    @NotNull
    GQLFragmentTransformer provideProfileFormContentTransformer(@NotNull ProfileFormContentTransformer transformer);

    @FragmentClassKey(ProfileLink.class)
    @NotNull
    GQLFragmentTransformer provideProfileLinkTransformer(@NotNull ProfileLinkTransformer transformer);

    @FragmentClassKey(ProfileFormVerticalComponent.class)
    @NotNull
    GQLFragmentTransformer provideProfileVerticalComponentTransformer(@NotNull ProfileVerticalComponentTransformer transformer);

    @FragmentClassKey(ProfilePushUI.class)
    @NotNull
    GQLFragmentTransformer providePushUITransformer(@NotNull PushUITransformer transformer);

    @FragmentClassKey(RadioButtonGroup.class)
    @NotNull
    GQLFragmentTransformer provideRadioButtonGroupTransformer(@NotNull RadioButtonGroupTransformer transformer);

    @FragmentClassKey(SecondaryButton.class)
    @NotNull
    GQLFragmentTransformer provideSecondaryButtonTransformer(@NotNull SecondaryButtonTransformer transformer);

    @FragmentClassKey(BasicSelect.class)
    @NotNull
    GQLFragmentTransformer provideSelectInputFieldTransformer(@NotNull SelectInputFieldTransformer transformer);

    @FragmentClassKey(FormSelectInput.class)
    @NotNull
    GQLFragmentTransformer provideSelectInputTransformer(@NotNull SelectInputTransformer transformer);

    @FragmentClassKey(SlimCard.class)
    @NotNull
    GQLFragmentTransformer provideSlimCardTransformer(@NotNull SlimCardTransformer tranformer);

    @FragmentClassKey(TertiaryButton.class)
    @NotNull
    GQLFragmentTransformer provideTertiaryButtonTransformer(@NotNull TertiaryButtonTransformer transformer);

    @FragmentClassKey(TextInputField.class)
    @NotNull
    GQLFragmentTransformer provideTextInputFieldTransformer(@NotNull TextInputFieldTransformer transformer);

    @FragmentClassKey(TypeaheadInputField.class)
    @NotNull
    GQLFragmentTransformer provideTypeAheadTransformer(@NotNull TypeAheadTransformer transformer);
}
