package com.expedia.flights.searchresults.utils;

import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.flights.searchresults.domain.FlightSearchComponentIdentifier;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ComposableItemViewRegistry.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\rR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/flights/searchresults/utils/ComposableItemViewRegistry;", "", "<init>", "()V", "viewRegistry", "", "Lcom/expedia/flights/searchresults/domain/FlightSearchComponentIdentifier;", "Lcom/expedia/flights/searchresults/utils/ComponentFactory;", "register", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "factory", "findComponentFactory", "Lcom/expedia/bookings/data/template/TemplateComponent;", "search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ComposableItemViewRegistry {
    public static final int $stable = 8;

    @NotNull
    private final Map<FlightSearchComponentIdentifier, ComponentFactory> viewRegistry = new LinkedHashMap();

    @NotNull
    public final ComponentFactory findComponentFactory(@NotNull TemplateComponent identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        ComponentFactory componentFactory = this.viewRegistry.get(FlightSearchComponentIdentifier.valueOf(identifier.getType()));
        if (componentFactory != null) {
            return componentFactory;
        }
        throw new IllegalArgumentException("No factory registered for component identifier: " + identifier);
    }

    public final void register(@NotNull FlightSearchComponentIdentifier identifier, @NotNull ComponentFactory factory) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.viewRegistry.put(identifier, factory);
    }
}
