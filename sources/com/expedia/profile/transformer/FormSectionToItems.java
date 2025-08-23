package com.expedia.profile.transformer;

import b53.EnumC6044a;
import b53.SimpleTypographyViewModel;
import com.expedia.bookings.androidcommon.extensions.CollectionsExtKt;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.RequiredText;
import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expedia.bookings.data.sdui.profile.SectionHeading;
import com.expedia.profile.utils.HeadingHelper;
import com.expedia.profile.utils.RequiredTextHelper;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import j23.AbstractC36062d;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41068k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FormSectionToItems.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ!\u0010\u0014\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/profile/transformer/FormSectionToItems;", "Lcom/expedia/profile/transformer/SDUIElementTransformer;", "Lcom/expedia/profile/utils/HeadingHelper;", "headingHelper", "Lcom/expedia/profile/utils/RequiredTextHelper;", "requiredTextHelper", "Lcom/expedia/profile/transformer/ElementsToEGCItemsResolver;", "elementsResolver", "<init>", "(Lcom/expedia/profile/utils/HeadingHelper;Lcom/expedia/profile/utils/RequiredTextHelper;Lcom/expedia/profile/transformer/ElementsToEGCItemsResolver;)V", "Lcom/expedia/bookings/data/sdui/profile/SDUIProfileElement$FormSection;", "form", "Lj23/d$l1;", "getRequiredTextItem", "(Lcom/expedia/bookings/data/sdui/profile/SDUIProfileElement$FormSection;)Lj23/d$l1;", "getHeadingItem", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "Lj23/d;", "transform", "(Lcom/expedia/bookings/data/sdui/element/SDUIElement;)Ljava/util/List;", "Lcom/expedia/profile/utils/HeadingHelper;", "Lcom/expedia/profile/utils/RequiredTextHelper;", "Lcom/expedia/profile/transformer/ElementsToEGCItemsResolver;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class FormSectionToItems implements SDUIElementTransformer {
    public static final int $stable = 8;

    @NotNull
    private final ElementsToEGCItemsResolver elementsResolver;

    @NotNull
    private final HeadingHelper headingHelper;

    @NotNull
    private final RequiredTextHelper requiredTextHelper;

    public FormSectionToItems(@NotNull HeadingHelper headingHelper, @NotNull RequiredTextHelper requiredTextHelper, @NotNull ElementsToEGCItemsResolver elementsResolver) {
        Intrinsics.checkNotNullParameter(headingHelper, "headingHelper");
        Intrinsics.checkNotNullParameter(requiredTextHelper, "requiredTextHelper");
        Intrinsics.checkNotNullParameter(elementsResolver, "elementsResolver");
        this.headingHelper = headingHelper;
        this.requiredTextHelper = requiredTextHelper;
        this.elementsResolver = elementsResolver;
    }

    private final AbstractC36062d.Typography getHeadingItem(SDUIProfileElement.FormSection form) {
        SectionHeading heading = form.getHeading();
        return new AbstractC36062d.Typography(new SimpleTypographyViewModel(this.headingHelper.getBaseStyle(heading.getStyle()), heading.getValue(), null, 4, null));
    }

    private final AbstractC36062d.Typography getRequiredTextItem(SDUIProfileElement.FormSection form) {
        RequiredText requiredText = form.getRequiredText();
        if (requiredText != null) {
            return new AbstractC36062d.Typography(new SimpleTypographyViewModel(EnumC6044a.f31688w, this.requiredTextHelper.addAsteriskPrefixTo(requiredText.getText()), requiredText.getContentDescription()));
        }
        return null;
    }

    @Override // com.expedia.profile.transformer.SDUIElementTransformer
    @NotNull
    public List<AbstractC36062d<?>> transform(@NotNull SDUIElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        SDUIProfileElement.FormSection formSection = element instanceof SDUIProfileElement.FormSection ? (SDUIProfileElement.FormSection) element : null;
        if (formSection == null) {
            return C41063f.m123527n();
        }
        ArrayList arrayList = new ArrayList();
        AbstractC36062d.Typography requiredTextItem = getRequiredTextItem(formSection);
        AbstractC36062d.Typography headingItem = getHeadingItem(formSection);
        CollectionsExtKt.addIfNonNull(arrayList, requiredTextItem);
        arrayList.add(headingItem);
        C41068k.m123544E(arrayList, this.elementsResolver.getItems(formSection.getElements()));
        return arrayList;
    }
}
