package com.expedia.profile.transformer;

import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.ElementWithPossibleImpression;
import com.expedia.profile.analytics.ProfileAnalyticsLogger;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import j23.AbstractC36062d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41068k;
import kotlin.jvm.JvmSuppressWildcards;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xt3.InterfaceC83974a;

/* compiled from: ElementsToEGCItemsResolver.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012 \u0010\t\u001a\u001c\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0004¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u000f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\f2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R.\u0010\t\u001a\u001c\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/profile/transformer/ElementsToEGCItemsResolver;", "", "Lcom/expedia/profile/analytics/ProfileAnalyticsLogger;", "logger", "", "Ljava/lang/Class;", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "Lxt3/a;", "Lcom/expedia/profile/transformer/SDUIElementTransformer;", "transformerMap", "<init>", "(Lcom/expedia/profile/analytics/ProfileAnalyticsLogger;Ljava/util/Map;)V", "", "elements", "Lj23/d;", "getItems", "(Ljava/util/List;)Ljava/util/List;", ModuleResponse.JSON_PROPERTY_ELEMENT, "(Lcom/expedia/bookings/data/sdui/element/SDUIElement;)Ljava/util/List;", "Lcom/expedia/profile/analytics/ProfileAnalyticsLogger;", "Ljava/util/Map;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@JvmSuppressWildcards
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ElementsToEGCItemsResolver {
    public static final int $stable = 8;

    @NotNull
    private final ProfileAnalyticsLogger logger;

    @NotNull
    private final Map<Class<? extends SDUIElement>, InterfaceC83974a<SDUIElementTransformer>> transformerMap;

    public ElementsToEGCItemsResolver(@NotNull ProfileAnalyticsLogger logger, @NotNull Map<Class<? extends SDUIElement>, InterfaceC83974a<SDUIElementTransformer>> transformerMap) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(transformerMap, "transformerMap");
        this.logger = logger;
        this.transformerMap = transformerMap;
    }

    @NotNull
    public final List<AbstractC36062d<?>> getItems(@NotNull List<SDUIElement> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = elements.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList, getItems((SDUIElement) it.next()));
        }
        return arrayList;
    }

    @NotNull
    public final List<AbstractC36062d<?>> getItems(@NotNull SDUIElement element) {
        SDUIElementTransformer sDUIElementTransformer;
        Intrinsics.checkNotNullParameter(element, "element");
        if (element instanceof ElementWithPossibleImpression) {
            this.logger.logImpression(((ElementWithPossibleImpression) element).getImpression());
        }
        InterfaceC83974a<SDUIElementTransformer> interfaceC83974a = this.transformerMap.get(element.getClass());
        List<AbstractC36062d<?>> listTransform = (interfaceC83974a == null || (sDUIElementTransformer = interfaceC83974a.get()) == null) ? null : sDUIElementTransformer.transform(element);
        return listTransform == null ? C41063f.m123527n() : listTransform;
    }
}
