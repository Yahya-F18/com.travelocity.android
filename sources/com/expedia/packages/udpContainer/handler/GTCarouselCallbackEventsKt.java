package com.expedia.packages.udpContainer.handler;

import com.expedia.packages.udp.data.GTAction;
import com.expedia.packages.udpContainer.handler.GTCarouselCallbackEvents;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zh2.AbstractC87370i;

/* compiled from: GTCarouselCallbackEvents.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lzh2/i$g;", "Lcom/expedia/packages/udpContainer/handler/GTCarouselCallbackEvents;", "toGTCarouselCallbackEvent", "(Lzh2/i$g;)Lcom/expedia/packages/udpContainer/handler/GTCarouselCallbackEvents;", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class GTCarouselCallbackEventsKt {
    @NotNull
    public static final GTCarouselCallbackEvents toGTCarouselCallbackEvent(@NotNull AbstractC87370i.SummaryFooterViewButtonAction summaryFooterViewButtonAction) {
        Intrinsics.checkNotNullParameter(summaryFooterViewButtonAction, "<this>");
        String actionName = summaryFooterViewButtonAction.getActionName();
        return Intrinsics.m123810e(actionName, GTAction.AddToTrip.getActionName()) ? new GTCarouselCallbackEvents.AddGTtoPackage(summaryFooterViewButtonAction) : Intrinsics.m123810e(actionName, GTAction.RemoveFromTrip.getActionName()) ? new GTCarouselCallbackEvents.RemoveGTFromPackage(summaryFooterViewButtonAction) : new GTCarouselCallbackEvents.AddGTtoPackage(summaryFooterViewButtonAction);
    }
}
