package com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TypeAheadResponse.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0013\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, m122960d2 = {"Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV2Category;", "", "category", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getCategory", "()Ljava/lang/String;", "POPULAR", "OTHER", "UNKNOWN", "Companion", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final class SuggestionV2Category {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SuggestionV2Category[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    private final String category;
    public static final SuggestionV2Category POPULAR = new SuggestionV2Category("POPULAR", 0, "POPULAR_DESTINATION");
    public static final SuggestionV2Category OTHER = new SuggestionV2Category("OTHER", 1, "OTHER_DESTINATION");
    public static final SuggestionV2Category UNKNOWN = new SuggestionV2Category("UNKNOWN", 2, null);

    /* compiled from: TypeAheadResponse.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV2Category$Companion;", "", "<init>", "()V", "toSuggestionCategory", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV2Category;", "category", "", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SuggestionV2Category toSuggestionCategory(String category) {
            SuggestionV2Category suggestionV2Category;
            SuggestionV2Category[] suggestionV2CategoryArrValues = SuggestionV2Category.values();
            int length = suggestionV2CategoryArrValues.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    suggestionV2Category = null;
                    break;
                }
                suggestionV2Category = suggestionV2CategoryArrValues[i14];
                if (Intrinsics.m123810e(suggestionV2Category.getCategory(), category)) {
                    break;
                }
                i14++;
            }
            return suggestionV2Category == null ? SuggestionV2Category.UNKNOWN : suggestionV2Category;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ SuggestionV2Category[] $values() {
        return new SuggestionV2Category[]{POPULAR, OTHER, UNKNOWN};
    }

    static {
        SuggestionV2Category[] suggestionV2CategoryArr$values = $values();
        $VALUES = suggestionV2CategoryArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(suggestionV2CategoryArr$values);
        INSTANCE = new Companion(null);
    }

    private SuggestionV2Category(String str, int i14, String str2) {
        this.category = str2;
    }

    @NotNull
    public static EnumEntries<SuggestionV2Category> getEntries() {
        return $ENTRIES;
    }

    public static SuggestionV2Category valueOf(String str) {
        return (SuggestionV2Category) Enum.valueOf(SuggestionV2Category.class, str);
    }

    public static SuggestionV2Category[] values() {
        return (SuggestionV2Category[]) $VALUES.clone();
    }

    public final String getCategory() {
        return this.category;
    }
}
