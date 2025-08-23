package com.expedia.profile.transformer;

import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expedia.profile.personalinfo.DisplayAnchoredViewsAction;
import com.expedia.profile.personalinfo.Event;
import com.expedia.profile.personalinfo.EventHandler;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VerticalComponentToEGCTransformer.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/profile/transformer/VerticalComponentToEGCTransformer;", "Lcom/expedia/profile/transformer/SDUIElementTransformer;", "Lcom/expedia/profile/transformer/ElementsToEGCItemsResolver;", "elementsToItemsResolver", "Lcom/expedia/profile/personalinfo/EventHandler;", "eventHandler", "<init>", "(Lcom/expedia/profile/transformer/ElementsToEGCItemsResolver;Lcom/expedia/profile/personalinfo/EventHandler;)V", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "Lj23/d;", "transform", "(Lcom/expedia/bookings/data/sdui/element/SDUIElement;)Ljava/util/List;", "Lcom/expedia/profile/transformer/ElementsToEGCItemsResolver;", "Lcom/expedia/profile/personalinfo/EventHandler;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class VerticalComponentToEGCTransformer implements SDUIElementTransformer {
    public static final int $stable = 8;

    @NotNull
    private final ElementsToEGCItemsResolver elementsToItemsResolver;

    @NotNull
    private final EventHandler eventHandler;

    public VerticalComponentToEGCTransformer(@NotNull ElementsToEGCItemsResolver elementsToItemsResolver, @NotNull EventHandler eventHandler) {
        Intrinsics.checkNotNullParameter(elementsToItemsResolver, "elementsToItemsResolver");
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
        this.elementsToItemsResolver = elementsToItemsResolver;
        this.eventHandler = eventHandler;
    }

    @Override // com.expedia.profile.transformer.SDUIElementTransformer
    @NotNull
    public List<AbstractC36062d<?>> transform(@NotNull SDUIElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        SDUIProfileElement.VerticalComponent verticalComponent = element instanceof SDUIProfileElement.VerticalComponent ? (SDUIProfileElement.VerticalComponent) element : null;
        if (verticalComponent != null) {
            List<SDUIElement> elements = verticalComponent.getElements();
            List<SDUIElement> anchoredViews = verticalComponent.getAnchoredViews();
            if (anchoredViews != null) {
                this.eventHandler.takeEvent(new Event.Native(new DisplayAnchoredViewsAction(anchoredViews)));
            }
            List<AbstractC36062d<?>> items = this.elementsToItemsResolver.getItems(elements);
            if (items != null) {
                return items;
            }
        }
        return C41063f.m123527n();
    }
}
