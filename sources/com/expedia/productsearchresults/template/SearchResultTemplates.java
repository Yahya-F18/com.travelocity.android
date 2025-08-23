package com.expedia.productsearchresults.template;

import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SearchResultsIds.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/productsearchresults/template/SearchResultTemplates;", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getIdentifier", "()Ljava/lang/String;", "LODGING_DEFAULT_ID", "CARS_DEFAULT_ID", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class SearchResultTemplates {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SearchResultTemplates[] $VALUES;

    @NotNull
    private final String identifier;
    public static final SearchResultTemplates LODGING_DEFAULT_ID = new SearchResultTemplates("LODGING_DEFAULT_ID", 0, "lodging_search_results_default");
    public static final SearchResultTemplates CARS_DEFAULT_ID = new SearchResultTemplates("CARS_DEFAULT_ID", 1, "cars_search_results_default");

    private static final /* synthetic */ SearchResultTemplates[] $values() {
        return new SearchResultTemplates[]{LODGING_DEFAULT_ID, CARS_DEFAULT_ID};
    }

    static {
        SearchResultTemplates[] searchResultTemplatesArr$values = $values();
        $VALUES = searchResultTemplatesArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(searchResultTemplatesArr$values);
    }

    private SearchResultTemplates(String str, int i14, String str2) {
        this.identifier = str2;
    }

    @NotNull
    public static EnumEntries<SearchResultTemplates> getEntries() {
        return $ENTRIES;
    }

    public static SearchResultTemplates valueOf(String str) {
        return (SearchResultTemplates) Enum.valueOf(SearchResultTemplates.class, str);
    }

    public static SearchResultTemplates[] values() {
        return (SearchResultTemplates[]) $VALUES.clone();
    }

    @NotNull
    public final String getIdentifier() {
        return this.identifier;
    }
}
