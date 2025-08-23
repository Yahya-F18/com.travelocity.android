package com.expedia.profile.dagger;

import com.expedia.bookings.data.sdui.element.SDUIButton;
import com.expedia.bookings.data.sdui.element.SDUIParagraph;
import com.expedia.bookings.data.sdui.element.SDUIillustration;
import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expedia.bookings.data.sdui.profile.SectionHeading;
import com.expedia.profile.transformer.ButtonToEGCTransformer;
import com.expedia.profile.transformer.CheckBoxToEGCTransformer;
import com.expedia.profile.transformer.CustomContainerToItems;
import com.expedia.profile.transformer.EGDSPlainTextToEGCTransformer;
import com.expedia.profile.transformer.EGDSSpannableTextToEGCTransformer;
import com.expedia.profile.transformer.EmptyStateToItems;
import com.expedia.profile.transformer.ErrorSummaryToItems;
import com.expedia.profile.transformer.FormSectionToItems;
import com.expedia.profile.transformer.HeadingToEGCTransformer;
import com.expedia.profile.transformer.HorizontalContainerToItems;
import com.expedia.profile.transformer.IllustrationToItems;
import com.expedia.profile.transformer.LinkToEGCTransformer;
import com.expedia.profile.transformer.MessagingCardToEGC;
import com.expedia.profile.transformer.ParagraphToItems;
import com.expedia.profile.transformer.ProfileBulletedListToEGCTransformer;
import com.expedia.profile.transformer.RadioButtonToEGCTransformer;
import com.expedia.profile.transformer.SDUIElementTransformer;
import com.expedia.profile.transformer.SectionContainerTransformer;
import com.expedia.profile.transformer.SelectInputToEGCTransformer;
import com.expedia.profile.transformer.SelectToEGCTransformer;
import com.expedia.profile.transformer.SlimCardToEGCTransformer;
import com.expedia.profile.transformer.SubHeadingToItems;
import com.expedia.profile.transformer.TextInputFieldToEGCTransformer;
import com.expedia.profile.transformer.TypeaheadToEGCTransformer;
import com.expedia.profile.transformer.VerticalComponentToEGCTransformer;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ElementsToItemsModule.kt */
@Metadata(m122959d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H'J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\tH'J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u000bH'J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\rH'J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u000fH'J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0011H'J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0013H'J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0015H'J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0017H'J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0019H'J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u001bH'J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u001dH'J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u001fH'J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020!H'J\u0010\u0010\"\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020#H'J\u0010\u0010$\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020%H'J\u0010\u0010&\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020'H'J\u0010\u0010(\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020)H'J\u0010\u0010*\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020+H'J\u0010\u0010,\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020-H'J\u0010\u0010.\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020/H'J\u0010\u00100\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u000201H'J\u0010\u00102\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u000203H'¨\u00064"}, m122960d2 = {"Lcom/expedia/profile/dagger/ElementsToItemsModule;", "", "provideProfileComponentToEGCTransformer", "Lcom/expedia/profile/transformer/SDUIElementTransformer;", "transformer", "Lcom/expedia/profile/transformer/VerticalComponentToEGCTransformer;", "provideCustomContainerToItems", "Lcom/expedia/profile/transformer/CustomContainerToItems;", "provideEmptyStateToItems", "Lcom/expedia/profile/transformer/EmptyStateToItems;", "provideIllustrationToItems", "Lcom/expedia/profile/transformer/IllustrationToItems;", "provideParagraphToItems", "Lcom/expedia/profile/transformer/ParagraphToItems;", "provideSubHeadingToItems", "Lcom/expedia/profile/transformer/SubHeadingToItems;", "provideHeadingToEGCTransformer", "Lcom/expedia/profile/transformer/HeadingToEGCTransformer;", "provideButtonToEGCTransformer", "Lcom/expedia/profile/transformer/ButtonToEGCTransformer;", "provideFormSectionToItems", "Lcom/expedia/profile/transformer/FormSectionToItems;", "provideHorizontalContainerToItems", "Lcom/expedia/profile/transformer/HorizontalContainerToItems;", "provideRadioButtonToEGCTransformer", "Lcom/expedia/profile/transformer/RadioButtonToEGCTransformer;", "provideCheckBoxOptionToEGCTransformer", "Lcom/expedia/profile/transformer/CheckBoxToEGCTransformer;", "provideErrorSummaryToItems", "Lcom/expedia/profile/transformer/ErrorSummaryToItems;", "provideSectionContainerTransformer", "Lcom/expedia/profile/transformer/SectionContainerTransformer;", "provideTextInputFieldTransformer", "Lcom/expedia/profile/transformer/TextInputFieldToEGCTransformer;", "provideSelectInputToEGCTransformer", "Lcom/expedia/profile/transformer/SelectInputToEGCTransformer;", "provideTypeaheadToEGCTransformer", "Lcom/expedia/profile/transformer/TypeaheadToEGCTransformer;", "provideSlimCardToEGCTransformer", "Lcom/expedia/profile/transformer/SlimCardToEGCTransformer;", "provideLinkToEGCTransformer", "Lcom/expedia/profile/transformer/LinkToEGCTransformer;", "provideMessagingCardToEGC", "Lcom/expedia/profile/transformer/MessagingCardToEGC;", "provideSelectToEGCTransformer", "Lcom/expedia/profile/transformer/SelectToEGCTransformer;", "provideSDUIProfileBulletedListTransformer", "Lcom/expedia/profile/transformer/ProfileBulletedListToEGCTransformer;", "provideSDUIEGDSSpannableTextToEGCTransformer", "Lcom/expedia/profile/transformer/EGDSSpannableTextToEGCTransformer;", "provideEGDSPlainTextTransformer", "Lcom/expedia/profile/transformer/EGDSPlainTextToEGCTransformer;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface ElementsToItemsModule {
    @ElementClassKey(SDUIButton.class)
    @NotNull
    SDUIElementTransformer provideButtonToEGCTransformer(@NotNull ButtonToEGCTransformer transformer);

    @ElementClassKey(SDUIProfileElement.SDUIProfileCheckBoxGroupOption.class)
    @NotNull
    SDUIElementTransformer provideCheckBoxOptionToEGCTransformer(@NotNull CheckBoxToEGCTransformer transformer);

    @ElementClassKey(SDUIProfileElement.CustomContainer.class)
    @NotNull
    SDUIElementTransformer provideCustomContainerToItems(@NotNull CustomContainerToItems transformer);

    @ElementClassKey(SDUIProfileElement.SDUIEGDSPlainText.class)
    @NotNull
    SDUIElementTransformer provideEGDSPlainTextTransformer(@NotNull EGDSPlainTextToEGCTransformer transformer);

    @ElementClassKey(SDUIProfileElement.SDUIProfileEmptyState.class)
    @NotNull
    SDUIElementTransformer provideEmptyStateToItems(@NotNull EmptyStateToItems transformer);

    @ElementClassKey(SDUIProfileElement.ErrorSummary.class)
    @NotNull
    SDUIElementTransformer provideErrorSummaryToItems(@NotNull ErrorSummaryToItems transformer);

    @ElementClassKey(SDUIProfileElement.FormSection.class)
    @NotNull
    SDUIElementTransformer provideFormSectionToItems(@NotNull FormSectionToItems transformer);

    @ElementClassKey(SectionHeading.class)
    @NotNull
    SDUIElementTransformer provideHeadingToEGCTransformer(@NotNull HeadingToEGCTransformer transformer);

    @ElementClassKey(SDUIProfileElement.HorizontalContainer.class)
    @NotNull
    SDUIElementTransformer provideHorizontalContainerToItems(@NotNull HorizontalContainerToItems transformer);

    @ElementClassKey(SDUIillustration.class)
    @NotNull
    SDUIElementTransformer provideIllustrationToItems(@NotNull IllustrationToItems transformer);

    @ElementClassKey(SDUIProfileElement.ProfileLink.class)
    @NotNull
    SDUIElementTransformer provideLinkToEGCTransformer(@NotNull LinkToEGCTransformer transformer);

    @ElementClassKey(SDUIProfileElement.MessagingCard.class)
    @NotNull
    SDUIElementTransformer provideMessagingCardToEGC(@NotNull MessagingCardToEGC transformer);

    @ElementClassKey(SDUIParagraph.class)
    @NotNull
    SDUIElementTransformer provideParagraphToItems(@NotNull ParagraphToItems transformer);

    @ElementClassKey(SDUIProfileElement.VerticalComponent.class)
    @NotNull
    SDUIElementTransformer provideProfileComponentToEGCTransformer(@NotNull VerticalComponentToEGCTransformer transformer);

    @ElementClassKey(SDUIProfileElement.SDUIProfileRadioGroup.class)
    @NotNull
    SDUIElementTransformer provideRadioButtonToEGCTransformer(@NotNull RadioButtonToEGCTransformer transformer);

    @ElementClassKey(SDUIProfileElement.SDUIEGDSSpannableText.class)
    @NotNull
    SDUIElementTransformer provideSDUIEGDSSpannableTextToEGCTransformer(@NotNull EGDSSpannableTextToEGCTransformer transformer);

    @ElementClassKey(SDUIProfileElement.SDUIProfileBulletedList.class)
    @NotNull
    SDUIElementTransformer provideSDUIProfileBulletedListTransformer(@NotNull ProfileBulletedListToEGCTransformer transformer);

    @ElementClassKey(SDUIProfileElement.SDUIProfileSectionContainer.class)
    @NotNull
    SDUIElementTransformer provideSectionContainerTransformer(@NotNull SectionContainerTransformer transformer);

    @ElementClassKey(SDUIProfileElement.SDUIProfileSelectInput.class)
    @NotNull
    SDUIElementTransformer provideSelectInputToEGCTransformer(@NotNull SelectInputToEGCTransformer transformer);

    @ElementClassKey(SDUIProfileElement.SDUIProfileTextSelectInput.class)
    @NotNull
    SDUIElementTransformer provideSelectToEGCTransformer(@NotNull SelectToEGCTransformer transformer);

    @ElementClassKey(SDUIProfileElement.SDUIProfileSlimCard.class)
    @NotNull
    SDUIElementTransformer provideSlimCardToEGCTransformer(@NotNull SlimCardToEGCTransformer transformer);

    @ElementClassKey(SDUIProfileElement.SubHeading.class)
    @NotNull
    SDUIElementTransformer provideSubHeadingToItems(@NotNull SubHeadingToItems transformer);

    @ElementClassKey(SDUIProfileElement.SDUIProfileTextInputField.class)
    @NotNull
    SDUIElementTransformer provideTextInputFieldTransformer(@NotNull TextInputFieldToEGCTransformer transformer);

    @ElementClassKey(SDUIProfileElement.TypeaheadInput.class)
    @NotNull
    SDUIElementTransformer provideTypeaheadToEGCTransformer(@NotNull TypeaheadToEGCTransformer transformer);
}
