package com.expedia.search.performance;

import com.expedia.performance.tracker.model.KeyComponent;
import com.expedia.performance.tracker.model.ScreenId;
import com.expedia.search.utils.SearchFormHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.C41080w;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchKeyComponents.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0010B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/search/performance/SearchKeyComponents;", "", "searchFormHelper", "Lcom/expedia/search/utils/SearchFormHelper;", "<init>", "(Lcom/expedia/search/utils/SearchFormHelper;)V", "getKeyComponentsIds", "", "", "searchScreen", "Lcom/expedia/search/performance/SearchKeyComponents$SearchScreen;", "getKeyComponents", "", "Lcom/expedia/performance/tracker/model/KeyComponent;", "shouldGetLodgingSearch", "", "SearchScreen", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class SearchKeyComponents {
    public static final int $stable = 8;

    @NotNull
    private final SearchFormHelper searchFormHelper;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: SearchKeyComponents.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007j\u0002\b\u0004j\u0002\b\u0005¨\u0006\b"}, m122960d2 = {"Lcom/expedia/search/performance/SearchKeyComponents$SearchScreen;", "", "<init>", "(Ljava/lang/String;I)V", "SEARCH_LOB", "SEARCH_DIALOG", "mapToScreenId", "Lcom/expedia/performance/tracker/model/ScreenId;", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class SearchScreen {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SearchScreen[] $VALUES;
        public static final SearchScreen SEARCH_LOB = new SearchScreen("SEARCH_LOB", 0);
        public static final SearchScreen SEARCH_DIALOG = new SearchScreen("SEARCH_DIALOG", 1);

        /* compiled from: SearchKeyComponents.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[SearchScreen.values().length];
                try {
                    iArr[SearchScreen.SEARCH_LOB.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SearchScreen.SEARCH_DIALOG.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private static final /* synthetic */ SearchScreen[] $values() {
            return new SearchScreen[]{SEARCH_LOB, SEARCH_DIALOG};
        }

        static {
            SearchScreen[] searchScreenArr$values = $values();
            $VALUES = searchScreenArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(searchScreenArr$values);
        }

        private SearchScreen(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<SearchScreen> getEntries() {
            return $ENTRIES;
        }

        public static SearchScreen valueOf(String str) {
            return (SearchScreen) Enum.valueOf(SearchScreen.class, str);
        }

        public static SearchScreen[] values() {
            return (SearchScreen[]) $VALUES.clone();
        }

        @NotNull
        public final ScreenId mapToScreenId() {
            int i14 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
            if (i14 == 1) {
                return ScreenId.SEARCH_LOB;
            }
            if (i14 == 2) {
                return ScreenId.SEARCH_DIALOG;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* compiled from: SearchKeyComponents.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SearchScreen.values().length];
            try {
                iArr[SearchScreen.SEARCH_LOB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SearchScreen.SEARCH_DIALOG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SearchKeyComponents(@NotNull SearchFormHelper searchFormHelper) {
        Intrinsics.checkNotNullParameter(searchFormHelper, "searchFormHelper");
        this.searchFormHelper = searchFormHelper;
    }

    private final boolean shouldGetLodgingSearch(SearchScreen searchScreen) {
        int i14 = WhenMappings.$EnumSwitchMapping$0[searchScreen.ordinal()];
        if (i14 == 1) {
            return this.searchFormHelper.isHcom() && !this.searchFormHelper.isRecentSearchOnLobSelectorEnabled();
        }
        if (i14 == 2) {
            return !this.searchFormHelper.isRecentSearchOnLobSelectorEnabled() && this.searchFormHelper.isHcom();
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final Set<KeyComponent> getKeyComponents(@NotNull SearchScreen searchScreen) {
        Intrinsics.checkNotNullParameter(searchScreen, "searchScreen");
        int i14 = WhenMappings.$EnumSwitchMapping$0[searchScreen.ordinal()];
        if (i14 == 1) {
            return C41080w.m123628d(new KeyComponent(ScreenId.SEARCH_LOB, SearchComponentId.LODGING_SEARCH, C41062e.m123518e(SearchOperation.LODGING_SEARCH.getOperation()), null, 8, null));
        }
        if (i14 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return C41080w.m123628d(new KeyComponent(ScreenId.SEARCH_DIALOG, SearchComponentId.LODGING_SEARCH, C41062e.m123518e(SearchOperation.LODGING_SEARCH.getOperation()), null, 8, null));
    }

    @NotNull
    public final List<String> getKeyComponentsIds(@NotNull SearchScreen searchScreen) {
        Intrinsics.checkNotNullParameter(searchScreen, "searchScreen");
        Set<KeyComponent> keyComponents = getKeyComponents(searchScreen);
        ArrayList arrayList = new ArrayList();
        for (Object obj : keyComponents) {
            if (((KeyComponent) obj).getComponentId() == SearchComponentId.LODGING_SEARCH ? shouldGetLodgingSearch(searchScreen) : true) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((KeyComponent) it.next()).getComponentId().getId());
        }
        return arrayList2;
    }
}
