package com.expedia.bookings.androidcommon.utils.suggestion;

import com.expedia.bookings.data.SuggestionV4;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ISuggestionV4Utils.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\"\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\r\u001a\u00020\u0003H&¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/suggestion/ISuggestionV4Utils;", "", "saveSuggestionHistory", "", "suggestion", "Lcom/expedia/bookings/data/SuggestionV4;", "file", "", "shouldSaveSuggestionHierarchyChildInfo", "", "loadSuggestionHistory", "", "suggestionToFilter", "deleteCachedSuggestions", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface ISuggestionV4Utils {

    /* compiled from: ISuggestionV4Utils.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ List loadSuggestionHistory$default(ISuggestionV4Utils iSuggestionV4Utils, String str, SuggestionV4 suggestionV4, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadSuggestionHistory");
            }
            if ((i14 & 2) != 0) {
                suggestionV4 = null;
            }
            return iSuggestionV4Utils.loadSuggestionHistory(str, suggestionV4);
        }
    }

    void deleteCachedSuggestions();

    @NotNull
    List<SuggestionV4> loadSuggestionHistory(@NotNull String file, SuggestionV4 suggestionToFilter);

    void saveSuggestionHistory(@NotNull SuggestionV4 suggestion, @NotNull String file, boolean shouldSaveSuggestionHierarchyChildInfo);
}
