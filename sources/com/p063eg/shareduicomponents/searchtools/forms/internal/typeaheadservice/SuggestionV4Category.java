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
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0013\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, m122960d2 = {"Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4Category;", "", "category", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getCategory", "()Ljava/lang/String;", "POPULAR", "USER_HISTORY", "ALTERNATE", "CURRENT_LOCATION", "UNKNOWN", "Companion", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final class SuggestionV4Category {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SuggestionV4Category[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    private final String category;
    public static final SuggestionV4Category POPULAR = new SuggestionV4Category("POPULAR", 0, "POPULAR");
    public static final SuggestionV4Category USER_HISTORY = new SuggestionV4Category("USER_HISTORY", 1, "USERHISTORY");
    public static final SuggestionV4Category ALTERNATE = new SuggestionV4Category("ALTERNATE", 2, "ALTERNATE");
    public static final SuggestionV4Category CURRENT_LOCATION = new SuggestionV4Category("CURRENT_LOCATION", 3, "CURRENT_LOCATION");
    public static final SuggestionV4Category UNKNOWN = new SuggestionV4Category("UNKNOWN", 4, null);

    /* compiled from: TypeAheadResponse.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4Category$Companion;", "", "<init>", "()V", "toSuggestionCategory", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4Category;", "category", "", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SuggestionV4Category toSuggestionCategory(String category) {
            SuggestionV4Category suggestionV4Category;
            SuggestionV4Category[] suggestionV4CategoryArrValues = SuggestionV4Category.values();
            int length = suggestionV4CategoryArrValues.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    suggestionV4Category = null;
                    break;
                }
                suggestionV4Category = suggestionV4CategoryArrValues[i14];
                if (Intrinsics.m123810e(suggestionV4Category.getCategory(), category)) {
                    break;
                }
                i14++;
            }
            return suggestionV4Category == null ? SuggestionV4Category.UNKNOWN : suggestionV4Category;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ SuggestionV4Category[] $values() {
        return new SuggestionV4Category[]{POPULAR, USER_HISTORY, ALTERNATE, CURRENT_LOCATION, UNKNOWN};
    }

    static {
        SuggestionV4Category[] suggestionV4CategoryArr$values = $values();
        $VALUES = suggestionV4CategoryArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(suggestionV4CategoryArr$values);
        INSTANCE = new Companion(null);
    }

    private SuggestionV4Category(String str, int i14, String str2) {
        this.category = str2;
    }

    @NotNull
    public static EnumEntries<SuggestionV4Category> getEntries() {
        return $ENTRIES;
    }

    public static SuggestionV4Category valueOf(String str) {
        return (SuggestionV4Category) Enum.valueOf(SuggestionV4Category.class, str);
    }

    public static SuggestionV4Category[] values() {
        return (SuggestionV4Category[]) $VALUES.clone();
    }

    public final String getCategory() {
        return this.category;
    }
}
