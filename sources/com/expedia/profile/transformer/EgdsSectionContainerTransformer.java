package com.expedia.profile.transformer;

import com.expedia.bookings.apollographql.fragment.EgdsSectionContainer;
import com.expedia.bookings.apollographql.type.ContainerTheme;
import com.expedia.bookings.data.sdui.SDUIContainerTheme;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expedia.bookings.data.sdui.transformer.FragmentsToElementsResolver;
import com.expedia.bookings.data.sdui.transformer.GQLFragmentTransformer;
import com.expedia.util.KotlinStandardKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsSectionContainerTransformer.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u0007*\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/profile/transformer/EgdsSectionContainerTransformer;", "Lcom/expedia/bookings/data/sdui/transformer/GQLFragmentTransformer;", "Lcom/expedia/bookings/data/sdui/transformer/FragmentsToElementsResolver;", "fragmentsToElementsResolver", "<init>", "(Lcom/expedia/bookings/data/sdui/transformer/FragmentsToElementsResolver;)V", "Lcom/expedia/bookings/apollographql/type/ContainerTheme;", "Lcom/expedia/bookings/data/sdui/SDUIContainerTheme;", "getSDUITheme", "(Lcom/expedia/bookings/apollographql/type/ContainerTheme;)Lcom/expedia/bookings/data/sdui/SDUIContainerTheme;", "Lma/m0;", "fragment", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "transform", "(Lma/m0;)Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "Lcom/expedia/bookings/data/sdui/transformer/FragmentsToElementsResolver;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class EgdsSectionContainerTransformer implements GQLFragmentTransformer {
    public static final int $stable = 8;

    @NotNull
    private final FragmentsToElementsResolver fragmentsToElementsResolver;

    public EgdsSectionContainerTransformer(@NotNull FragmentsToElementsResolver fragmentsToElementsResolver) {
        Intrinsics.checkNotNullParameter(fragmentsToElementsResolver, "fragmentsToElementsResolver");
        this.fragmentsToElementsResolver = fragmentsToElementsResolver;
    }

    private final SDUIContainerTheme getSDUITheme(ContainerTheme containerTheme) {
        return containerTheme == ContainerTheme.IMPORTANT ? SDUIContainerTheme.IMPORTANT : SDUIContainerTheme.DEFAULT;
    }

    @Override // com.expedia.bookings.data.sdui.transformer.GQLFragmentTransformer
    public SDUIElement transform(@NotNull InterfaceC46486m0 fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        EgdsSectionContainer egdsSectionContainer = fragment instanceof EgdsSectionContainer ? (EgdsSectionContainer) fragment : null;
        if (egdsSectionContainer == null) {
            return null;
        }
        List<EgdsSectionContainer.Element> elements = egdsSectionContainer.getElements();
        ArrayList arrayList = new ArrayList();
        for (EgdsSectionContainer.Element element : elements) {
            InterfaceC46486m0 interfaceC46486m0 = (InterfaceC46486m0) KotlinStandardKt.find(element.getTertiaryButton(), element.getFormTextInput(), element.getIllustration(), element.getParagraph(), element.getPrimaryButton());
            if (interfaceC46486m0 != null) {
                arrayList.add(interfaceC46486m0);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            SDUIElement sDUIElementTransform = this.fragmentsToElementsResolver.transform((InterfaceC46486m0) it.next());
            if (sDUIElementTransform != null) {
                arrayList2.add(sDUIElementTransform);
            }
        }
        EgdsSectionContainer egdsSectionContainer2 = (EgdsSectionContainer) fragment;
        return new SDUIProfileElement.SDUIProfileSectionContainer(egdsSectionContainer2.getHeading(), getSDUITheme(egdsSectionContainer2.getTheme()), arrayList2);
    }
}
