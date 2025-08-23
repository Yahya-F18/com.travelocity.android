package com.expedia.profile.transformer;

import com.expedia.bookings.apollographql.fragment.FormSection;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.RequiredText;
import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expedia.bookings.data.sdui.profile.SectionHeading;
import com.expedia.bookings.data.sdui.transformer.FragmentsToElementsResolver;
import com.expedia.bookings.data.sdui.transformer.GQLFragmentTransformer;
import com.expedia.profile.utils.HeadingHelper;
import com.expedia.util.KotlinStandardKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FormSectionToElementTransformer.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/profile/transformer/FormSectionToElementTransformer;", "Lcom/expedia/bookings/data/sdui/transformer/GQLFragmentTransformer;", "Lcom/expedia/bookings/data/sdui/transformer/FragmentsToElementsResolver;", "resolver", "Lcom/expedia/profile/utils/HeadingHelper;", "headingHelper", "<init>", "(Lcom/expedia/bookings/data/sdui/transformer/FragmentsToElementsResolver;Lcom/expedia/profile/utils/HeadingHelper;)V", "Lma/m0;", "fragment", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "transform", "(Lma/m0;)Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "Lcom/expedia/bookings/data/sdui/transformer/FragmentsToElementsResolver;", "Lcom/expedia/profile/utils/HeadingHelper;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class FormSectionToElementTransformer implements GQLFragmentTransformer {
    public static final int $stable = 8;

    @NotNull
    private final HeadingHelper headingHelper;

    @NotNull
    private final FragmentsToElementsResolver resolver;

    public FormSectionToElementTransformer(@NotNull FragmentsToElementsResolver resolver, @NotNull HeadingHelper headingHelper) {
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        Intrinsics.checkNotNullParameter(headingHelper, "headingHelper");
        this.resolver = resolver;
        this.headingHelper = headingHelper;
    }

    @Override // com.expedia.bookings.data.sdui.transformer.GQLFragmentTransformer
    public SDUIElement transform(@NotNull InterfaceC46486m0 fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FormSection formSection = fragment instanceof FormSection ? (FormSection) fragment : null;
        if (formSection == null) {
            return null;
        }
        FormSection.SectionHeading sectionHeading = formSection.getSectionHeading();
        FormSection.RequiredText requiredText = formSection.getRequiredText();
        RequiredText requiredText2 = requiredText != null ? new RequiredText(requiredText.getText(), requiredText.getAccessibility()) : null;
        List<FormSection.Element> elements = formSection.getElements();
        ArrayList arrayList = new ArrayList();
        for (FormSection.Element element : elements) {
            InterfaceC46486m0 interfaceC46486m0 = (InterfaceC46486m0) KotlinStandardKt.find(element.getFormNumberInput(), element.getFormPhoneNumberInput(), element.getFormTextInput(), element.getHorizontalContainer(), element.getRadioButtonGroup(), element.getSlimCard(), element.getBasicSelect(), element.getTextInputField(), element.getProfileLink(), element.getProfileBulletedListAPI());
            if (interfaceC46486m0 != null) {
                arrayList.add(interfaceC46486m0);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            SDUIElement sDUIElementTransform = this.resolver.transform((InterfaceC46486m0) it.next());
            if (sDUIElementTransform != null) {
                arrayList2.add(sDUIElementTransform);
            }
        }
        return new SDUIProfileElement.FormSection(new SectionHeading(this.headingHelper.transformGQLtoSDUI(sectionHeading.getHeadingType()), sectionHeading.getText()), requiredText2, arrayList2);
    }
}
