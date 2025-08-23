package com.expedia.profile.transformer;

import com.expedia.bookings.androidcommon.utils.ResourceFinder;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.SDUIAction;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expedia.profile.p138vm.ProfileSlimCardViewModel;
import com.expedia.profile.personalinfo.Event;
import com.expedia.profile.personalinfo.EventHandler;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SlimCardToEGCTransformer.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/profile/transformer/SlimCardToEGCTransformer;", "Lcom/expedia/profile/transformer/SDUIElementTransformer;", "Lcom/expedia/profile/personalinfo/EventHandler;", "eventHandler", "Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;", "resourceFinder", "<init>", "(Lcom/expedia/profile/personalinfo/EventHandler;Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;)V", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "Lj23/d;", "transform", "(Lcom/expedia/bookings/data/sdui/element/SDUIElement;)Ljava/util/List;", "Lcom/expedia/profile/personalinfo/EventHandler;", "Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class SlimCardToEGCTransformer implements SDUIElementTransformer {
    public static final int $stable = 8;

    @NotNull
    private final EventHandler eventHandler;

    @NotNull
    private final ResourceFinder resourceFinder;

    public SlimCardToEGCTransformer(@NotNull EventHandler eventHandler, @NotNull ResourceFinder resourceFinder) {
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
        Intrinsics.checkNotNullParameter(resourceFinder, "resourceFinder");
        this.eventHandler = eventHandler;
        this.resourceFinder = resourceFinder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit transform$lambda$3$lambda$2(SDUIAction sDUIAction, SlimCardToEGCTransformer slimCardToEGCTransformer) {
        if (sDUIAction != null) {
            slimCardToEGCTransformer.eventHandler.takeEvent(new Event.SDUIEvent(sDUIAction));
        }
        return Unit.f159932a;
    }

    @Override // com.expedia.profile.transformer.SDUIElementTransformer
    @NotNull
    public List<AbstractC36062d<?>> transform(@NotNull SDUIElement element) {
        String id4;
        Integer drawableResId;
        Intrinsics.checkNotNullParameter(element, "element");
        DrawableResource.ResIdHolder resIdHolder = null;
        SDUIProfileElement.SDUIProfileSlimCard sDUIProfileSlimCard = element instanceof SDUIProfileElement.SDUIProfileSlimCard ? (SDUIProfileElement.SDUIProfileSlimCard) element : null;
        if (sDUIProfileSlimCard != null) {
            final SDUIAction action = sDUIProfileSlimCard.getAction();
            String heading = sDUIProfileSlimCard.getHeading();
            List<String> secondaryHeadings = sDUIProfileSlimCard.getSecondaryHeadings();
            String str = secondaryHeadings != null ? (String) CollectionsKt.firstOrNull(secondaryHeadings) : null;
            List<String> tertiaries = sDUIProfileSlimCard.getTertiaries();
            String str2 = tertiaries != null ? (String) CollectionsKt.firstOrNull(tertiaries) : null;
            List<String> alertMessages = sDUIProfileSlimCard.getAlertMessages();
            String str3 = alertMessages != null ? (String) CollectionsKt.firstOrNull(alertMessages) : null;
            SDUIIcon icon = sDUIProfileSlimCard.getIcon();
            if (icon != null && (id4 = icon.getId()) != null && (drawableResId = this.resourceFinder.getDrawableResId(id4)) != null) {
                resIdHolder = new DrawableResource.ResIdHolder(drawableResId.intValue(), null, false, 6, null);
            }
            List<AbstractC36062d<?>> listM123518e = C41062e.m123518e(new AbstractC36062d.EGProfileSlimCard(new ProfileSlimCardViewModel(heading, str, str2, str3, resIdHolder, null, new Function0() { // from class: com.expedia.profile.transformer.h
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SlimCardToEGCTransformer.transform$lambda$3$lambda$2(action, this);
                }
            }, 32, null)));
            if (listM123518e != null) {
                return listM123518e;
            }
        }
        return C41063f.m123527n();
    }
}
