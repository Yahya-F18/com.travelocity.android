package com.expedia.productsearchresults.template;

import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SearchResultsIds.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/productsearchresults/template/SearchResultsComponentId;", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getIdentifier", "()Ljava/lang/String;", "DEFAULT_COMPONENT_ID", "TOOLBAR_LAYOUT_SECTION", "COLUMN_LAYOUT_SECTION", "OVERLAY_LAYOUT_SECTION", "CAR_SEARCH_FORM_PLAYBACK", "CARS_MAP_VIEW", "CARS_LIST_VIEW", "PRODUCTS_MAP_LIST_FLOATING_PILL", "QUICK_FILTERS_BAR", "LODGING_LIST_VIEW", "LODGING_MAP_VIEW", "LODGING_SEARCH_FORM_PLAYBACK", "ROW_LAYOUT_SECTION", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class SearchResultsComponentId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SearchResultsComponentId[] $VALUES;

    @NotNull
    private final String identifier;
    public static final SearchResultsComponentId DEFAULT_COMPONENT_ID = new SearchResultsComponentId("DEFAULT_COMPONENT_ID", 0, SearchResultsIdsKt.DEFAULT_COMPONENT_TEMPLATE_KEY);
    public static final SearchResultsComponentId TOOLBAR_LAYOUT_SECTION = new SearchResultsComponentId("TOOLBAR_LAYOUT_SECTION", 1, SearchResultsIdsKt.TOOLBAR_LAYOUT_SECTION_TEMPLATE_KEY);
    public static final SearchResultsComponentId COLUMN_LAYOUT_SECTION = new SearchResultsComponentId("COLUMN_LAYOUT_SECTION", 2, SearchResultsIdsKt.COLUMN_LAYOUT_SECTION_TEMPLATE_KEY);
    public static final SearchResultsComponentId OVERLAY_LAYOUT_SECTION = new SearchResultsComponentId("OVERLAY_LAYOUT_SECTION", 3, SearchResultsIdsKt.OVERLAY_LAYOUT_SECTION_TEMPLATE_KEY);
    public static final SearchResultsComponentId CAR_SEARCH_FORM_PLAYBACK = new SearchResultsComponentId("CAR_SEARCH_FORM_PLAYBACK", 4, SearchResultsIdsKt.CARS_SEARCH_PLAYBACK_TEMPLATE_KEY);
    public static final SearchResultsComponentId CARS_MAP_VIEW = new SearchResultsComponentId("CARS_MAP_VIEW", 5, SearchResultsIdsKt.CARS_MAP_VIEW_TEMPLATE_KEY);
    public static final SearchResultsComponentId CARS_LIST_VIEW = new SearchResultsComponentId("CARS_LIST_VIEW", 6, SearchResultsIdsKt.CARS_LIST_VIEW_TEMPLATE_KEY);
    public static final SearchResultsComponentId PRODUCTS_MAP_LIST_FLOATING_PILL = new SearchResultsComponentId("PRODUCTS_MAP_LIST_FLOATING_PILL", 7, SearchResultsIdsKt.PRODUCTS_FLOATING_PILL_TEMPLATE_KEY);
    public static final SearchResultsComponentId QUICK_FILTERS_BAR = new SearchResultsComponentId("QUICK_FILTERS_BAR", 8, "quick_filters_bar");
    public static final SearchResultsComponentId LODGING_LIST_VIEW = new SearchResultsComponentId("LODGING_LIST_VIEW", 9, SearchResultsIdsKt.LODGING_LIST_VIEW_TEMPLATE_KEY);
    public static final SearchResultsComponentId LODGING_MAP_VIEW = new SearchResultsComponentId("LODGING_MAP_VIEW", 10, SearchResultsIdsKt.LODGING_MAP_VIEW_TEMPLATE_KEY);
    public static final SearchResultsComponentId LODGING_SEARCH_FORM_PLAYBACK = new SearchResultsComponentId("LODGING_SEARCH_FORM_PLAYBACK", 11, SearchResultsIdsKt.LODGING_SEARCH_FORM_TEMPLATE_KEY);
    public static final SearchResultsComponentId ROW_LAYOUT_SECTION = new SearchResultsComponentId("ROW_LAYOUT_SECTION", 12, SearchResultsIdsKt.ROW_LAYOUT_SECTION_TEMPLATE_KEY);

    private static final /* synthetic */ SearchResultsComponentId[] $values() {
        return new SearchResultsComponentId[]{DEFAULT_COMPONENT_ID, TOOLBAR_LAYOUT_SECTION, COLUMN_LAYOUT_SECTION, OVERLAY_LAYOUT_SECTION, CAR_SEARCH_FORM_PLAYBACK, CARS_MAP_VIEW, CARS_LIST_VIEW, PRODUCTS_MAP_LIST_FLOATING_PILL, QUICK_FILTERS_BAR, LODGING_LIST_VIEW, LODGING_MAP_VIEW, LODGING_SEARCH_FORM_PLAYBACK, ROW_LAYOUT_SECTION};
    }

    static {
        SearchResultsComponentId[] searchResultsComponentIdArr$values = $values();
        $VALUES = searchResultsComponentIdArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(searchResultsComponentIdArr$values);
    }

    private SearchResultsComponentId(String str, int i14, String str2) {
        this.identifier = str2;
    }

    @NotNull
    public static EnumEntries<SearchResultsComponentId> getEntries() {
        return $ENTRIES;
    }

    public static SearchResultsComponentId valueOf(String str) {
        return (SearchResultsComponentId) Enum.valueOf(SearchResultsComponentId.class, str);
    }

    public static SearchResultsComponentId[] values() {
        return (SearchResultsComponentId[]) $VALUES.clone();
    }

    @NotNull
    public final String getIdentifier() {
        return this.identifier;
    }
}
