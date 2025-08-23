package com.expedia.productsearchresults.template;

import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.productsearchresults.presentation.components.DefaultSearchResultsComponent;
import com.expedia.template.ShoppingComponentManager;
import com.p063eg.android.core.template.models.TemplateComponent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchResultsComponentManager.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\b\u0007\u0012\u001c\u0010\u0003\u001a\u0018\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u0006\u0012\t\u0012\u00070\u0002¢\u0006\u0002\b\u00060\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0016R$\u0010\u0003\u001a\u0018\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u0006\u0012\t\u0012\u00070\u0002¢\u0006\u0002\b\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/productsearchresults/template/SearchResultsComponentManager;", "Lcom/expedia/template/ShoppingComponentManager;", "Lcom/expedia/productsearchresults/template/SearchResultsComponent;", "componentMap", "", "", "Lkotlin/jvm/JvmSuppressWildcards;", "<init>", "(Ljava/util/Map;)V", "getComponent", CarsTestingTags.CHECKBOX_COMPONENT, "Lcom/eg/android/core/template/models/TemplateComponent;", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class SearchResultsComponentManager implements ShoppingComponentManager<SearchResultsComponent> {
    public static final int $stable = 8;

    @NotNull
    private final Map<String, SearchResultsComponent> componentMap;

    public SearchResultsComponentManager(@NotNull Map<String, SearchResultsComponent> componentMap) {
        Intrinsics.checkNotNullParameter(componentMap, "componentMap");
        this.componentMap = componentMap;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.expedia.template.ShoppingComponentManager
    @NotNull
    public SearchResultsComponent getComponent(@NotNull TemplateComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        SearchResultsComponent orDefault = this.componentMap.getOrDefault(component.getType(), new DefaultSearchResultsComponent());
        SearchResultsComponent searchResultsComponent = orDefault;
        searchResultsComponent.setTemplateMetadata(component.getMetadata());
        searchResultsComponent.setChildComponents(component.getChildren());
        if (!searchResultsComponent.isEnabled()) {
            orDefault = null;
        }
        SearchResultsComponent searchResultsComponent2 = orDefault;
        return searchResultsComponent2 == null ? new DefaultSearchResultsComponent() : searchResultsComponent2;
    }
}
