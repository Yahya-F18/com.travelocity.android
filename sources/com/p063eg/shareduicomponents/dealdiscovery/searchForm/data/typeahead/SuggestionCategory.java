package com.p063eg.shareduicomponents.dealdiscovery.searchForm.data.typeahead;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DealsTypeaheadResponse.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0080\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0013\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, m122960d2 = {"Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/SuggestionCategory;", "", "category", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getCategory", "()Ljava/lang/String;", "POPULAR", "USER_HISTORY", "ALTERNATE", "DRIVABLE", "CURRENT_LOCATION", "UNKNOWN", "Companion", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes18.dex */
public final class SuggestionCategory {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SuggestionCategory[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    private final String category;
    public static final SuggestionCategory POPULAR = new SuggestionCategory("POPULAR", 0, "POPULAR");
    public static final SuggestionCategory USER_HISTORY = new SuggestionCategory("USER_HISTORY", 1, "USERHISTORY");
    public static final SuggestionCategory ALTERNATE = new SuggestionCategory("ALTERNATE", 2, "ALTERNATE");
    public static final SuggestionCategory DRIVABLE = new SuggestionCategory("DRIVABLE", 3, "DRIVABLE");
    public static final SuggestionCategory CURRENT_LOCATION = new SuggestionCategory("CURRENT_LOCATION", 4, "CURRENT_LOCATION");
    public static final SuggestionCategory UNKNOWN = new SuggestionCategory("UNKNOWN", 5, null);

    /* compiled from: DealsTypeaheadResponse.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/SuggestionCategory$Companion;", "", "<init>", "()V", "toSuggestionCategory", "Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/SuggestionCategory;", "category", "", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SuggestionCategory toSuggestionCategory(String category) {
            SuggestionCategory suggestionCategory;
            SuggestionCategory[] suggestionCategoryArrValues = SuggestionCategory.values();
            int length = suggestionCategoryArrValues.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    suggestionCategory = null;
                    break;
                }
                suggestionCategory = suggestionCategoryArrValues[i14];
                if (Intrinsics.m123810e(suggestionCategory.getCategory(), category)) {
                    break;
                }
                i14++;
            }
            return suggestionCategory == null ? SuggestionCategory.UNKNOWN : suggestionCategory;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ SuggestionCategory[] $values() {
        return new SuggestionCategory[]{POPULAR, USER_HISTORY, ALTERNATE, DRIVABLE, CURRENT_LOCATION, UNKNOWN};
    }

    static {
        SuggestionCategory[] suggestionCategoryArr$values = $values();
        $VALUES = suggestionCategoryArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(suggestionCategoryArr$values);
        INSTANCE = new Companion(null);
    }

    private SuggestionCategory(String str, int i14, String str2) {
        this.category = str2;
    }

    @NotNull
    public static EnumEntries<SuggestionCategory> getEntries() {
        return $ENTRIES;
    }

    public static SuggestionCategory valueOf(String str) {
        return (SuggestionCategory) Enum.valueOf(SuggestionCategory.class, str);
    }

    public static SuggestionCategory[] values() {
        return (SuggestionCategory[]) $VALUES.clone();
    }

    public final String getCategory() {
        return this.category;
    }
}
