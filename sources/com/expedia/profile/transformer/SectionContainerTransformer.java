package com.expedia.profile.transformer;

import b53.EnumC6044a;
import com.expedia.bookings.androidcommon.egcomponents.EGCTypographyItemFactory;
import com.expedia.bookings.data.sdui.SDUIContainerTheme;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expedia.profile.p138vm.ProfileSpacingViewModel;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import j23.AbstractC36062d;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41068k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: SectionContainerTransformer.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/profile/transformer/SectionContainerTransformer;", "Lcom/expedia/profile/transformer/SDUIElementTransformer;", "Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactory;", "typographyFactory", "Lcom/expedia/profile/transformer/ElementsToEGCItemsResolver;", "elementsToItemsResolver", "<init>", "(Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactory;Lcom/expedia/profile/transformer/ElementsToEGCItemsResolver;)V", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "Lj23/d;", "transform", "(Lcom/expedia/bookings/data/sdui/element/SDUIElement;)Ljava/util/List;", "Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactory;", "Lcom/expedia/profile/transformer/ElementsToEGCItemsResolver;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class SectionContainerTransformer implements SDUIElementTransformer {
    public static final int $stable = 8;

    @NotNull
    private final ElementsToEGCItemsResolver elementsToItemsResolver;

    @NotNull
    private final EGCTypographyItemFactory typographyFactory;

    public SectionContainerTransformer(@NotNull EGCTypographyItemFactory typographyFactory, @NotNull ElementsToEGCItemsResolver elementsToItemsResolver) {
        Intrinsics.checkNotNullParameter(typographyFactory, "typographyFactory");
        Intrinsics.checkNotNullParameter(elementsToItemsResolver, "elementsToItemsResolver");
        this.typographyFactory = typographyFactory;
        this.elementsToItemsResolver = elementsToItemsResolver;
    }

    @Override // com.expedia.profile.transformer.SDUIElementTransformer
    @NotNull
    public List<AbstractC36062d<?>> transform(@NotNull SDUIElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        SDUIProfileElement.SDUIProfileSectionContainer sDUIProfileSectionContainer = element instanceof SDUIProfileElement.SDUIProfileSectionContainer ? (SDUIProfileElement.SDUIProfileSectionContainer) element : null;
        if (sDUIProfileSectionContainer == null) {
            return C41063f.m123527n();
        }
        ArrayList arrayList = new ArrayList();
        String heading = sDUIProfileSectionContainer.getHeading();
        if (heading != null && !StringsKt.m130339n0(heading)) {
            arrayList.add(sDUIProfileSectionContainer.getTheme() == SDUIContainerTheme.IMPORTANT ? EGCTypographyItemFactory.DefaultImpls.create$default(this.typographyFactory, heading, EnumC6044a.f31673h, null, null, null, null, null, 124, null) : EGCTypographyItemFactory.DefaultImpls.create$default(this.typographyFactory, heading, EnumC6044a.f31671f, null, null, null, null, null, 124, null));
        } else if (sDUIProfileSectionContainer.getTheme() != SDUIContainerTheme.IMPORTANT) {
            arrayList.add(new AbstractC36062d.Spacing(new ProfileSpacingViewModel(0, 1, null)));
        }
        C41068k.m123544E(arrayList, this.elementsToItemsResolver.getItems(sDUIProfileSectionContainer.getElements()));
        return arrayList;
    }
}
