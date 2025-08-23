package com.p063eg.shareduicomponents.dealdiscovery.searchForm.data.typeahead;

import com.quantummetric.instrument.BuildConfig;
import gx1.C31005c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lx1.EnumC45587b;
import od3.EGDSTypeaheadList;
import od3.InterfaceC57374c;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: DealsTypeaheadSuggestionManager.kt */
@Metadata(m122959d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0010\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ'\u0010\u0013\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015*\b\u0012\u0004\u0012\u00020\u000b0\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00152\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ/\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00150\u001d2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0015H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020\bH\u0002¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b(\u0010)Jg\u00107\u001a\u0002062\u0006\u0010*\u001a\u00020\b2\u0006\u0010,\u001a\u00020+2\u0012\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150-2\u0006\u00100\u001a\u00020/2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\r0-2\u0006\u00102\u001a\u00020\r2\b\b\u0002\u00103\u001a\u00020\r2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u001104¢\u0006\u0004\b7\u00108J)\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00152\u0006\u00109\u001a\u00020\r¢\u0006\u0004\b:\u0010;R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010<R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010=R\u0018\u0010?\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u001c\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010C\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006E"}, m122960d2 = {"Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/DealsTypeaheadSuggestionManager;", "", "Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/DealsTypeaheadConfiguration;", "config", "Lgx1/c;", "suggestionRepo", "<init>", "(Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/DealsTypeaheadConfiguration;Lgx1/c;)V", "", "primaryText", "secondaryText", "Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/Suggestion;", "suggestion", "", "isSimpleConditionMet", "(Ljava/lang/String;Ljava/lang/String;Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/Suggestion;)Z", "isHistorySearchesConditionMet", "Lod3/c;", "typeaheadItem", "isPopularFilterConditionMet", "(Ljava/lang/String;Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/Suggestion;Lod3/c;)Z", "", "Lod3/d;", "mapUserHistorySuggestions", "(Ljava/util/List;)Ljava/util/List;", "suggestions", "title", "mapSuggestionsWithoutSearchDetailsV4", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "", "Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/SuggestionCategory;", "groupSuggestionsByCategoryV4", "(Ljava/util/List;)Ljava/util/Map;", "name", "", "getDrawableIdByName", "(Ljava/lang/String;)I", "findSelectedSuggestionsV4", "(Lod3/c;)Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/Suggestion;", "Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/FilterValue;", "findPopularFilter", "(Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/Suggestion;Lod3/c;)Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/FilterValue;", "query", "Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/DealsTypeaheadData;", "typeaheadData", "Ln0/i1;", "defaultItems", "Lxv3/o0;", "scope", "isGoogle", "supportPlayback", "firstCall", "", "removedItems", "", "getSuggestionsV4", "(Ljava/lang/String;Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/DealsTypeaheadData;Ln0/i1;Lxv3/o0;Ln0/i1;ZZLjava/util/List;)V", "categorize", "mapSuggestionsToEGDSTypeaheadListsV4", "(Ljava/util/List;Z)Ljava/util/List;", "Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/DealsTypeaheadConfiguration;", "Lgx1/c;", "Lxv3/b2;", "job", "Lxv3/b2;", "latestSuggestionsList", "Ljava/util/List;", "rid", "Ljava/lang/String;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes18.dex */
public final class DealsTypeaheadSuggestionManager {
    public static final int $stable = 8;

    @NotNull
    private final DealsTypeaheadConfiguration config;
    private InterfaceC84046b2 job;

    @NotNull
    private List<Suggestion> latestSuggestionsList;
    private String rid;

    @NotNull
    private final C31005c suggestionRepo;

    /* compiled from: DealsTypeaheadSuggestionManager.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.searchForm.data.typeahead.DealsTypeaheadSuggestionManager$getSuggestionsV4$1", m123675f = "DealsTypeaheadSuggestionManager.kt", m123676l = {127, BuildConfig.VERSION_CODE}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.dealdiscovery.searchForm.data.typeahead.DealsTypeaheadSuggestionManager$getSuggestionsV4$1 */
    public static final class C91411 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterfaceC53449i1<List<EGDSTypeaheadList>> $defaultItems;
        final /* synthetic */ boolean $firstCall;
        final /* synthetic */ InterfaceC53449i1<Boolean> $isGoogle;
        final /* synthetic */ String $query;
        final /* synthetic */ List<InterfaceC57374c> $removedItems;
        final /* synthetic */ boolean $supportPlayback;
        final /* synthetic */ DealsTypeaheadData $typeaheadData;
        int I$0;
        int I$1;
        Object L$0;
        boolean Z$0;
        int label;
        final /* synthetic */ DealsTypeaheadSuggestionManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C91411(boolean z14, DealsTypeaheadSuggestionManager dealsTypeaheadSuggestionManager, String str, boolean z15, DealsTypeaheadData dealsTypeaheadData, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<List<EGDSTypeaheadList>> interfaceC53449i12, List<InterfaceC57374c> list, Continuation<? super C91411> continuation) {
            super(2, continuation);
            this.$supportPlayback = z14;
            this.this$0 = dealsTypeaheadSuggestionManager;
            this.$query = str;
            this.$firstCall = z15;
            this.$typeaheadData = dealsTypeaheadData;
            this.$isGoogle = interfaceC53449i1;
            this.$defaultItems = interfaceC53449i12;
            this.$removedItems = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C91411(this.$supportPlayback, this.this$0, this.$query, this.$firstCall, this.$typeaheadData, this.$isGoogle, this.$defaultItems, this.$removedItems, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:106:0x021b A[Catch: IOException -> 0x02cf, TryCatch #1 {IOException -> 0x02cf, blocks: (B:104:0x0213, B:106:0x021b, B:108:0x021e, B:110:0x0226, B:112:0x0229, B:114:0x0241, B:118:0x0254, B:120:0x025e, B:121:0x0261, B:123:0x026a, B:124:0x0272, B:125:0x0287, B:127:0x028d, B:128:0x02a3, B:130:0x02a9, B:132:0x02b6, B:133:0x02ba, B:134:0x02c9), top: B:142:0x0213 }] */
        /* JADX WARN: Removed duplicated region for block: B:108:0x021e A[Catch: IOException -> 0x02cf, TryCatch #1 {IOException -> 0x02cf, blocks: (B:104:0x0213, B:106:0x021b, B:108:0x021e, B:110:0x0226, B:112:0x0229, B:114:0x0241, B:118:0x0254, B:120:0x025e, B:121:0x0261, B:123:0x026a, B:124:0x0272, B:125:0x0287, B:127:0x028d, B:128:0x02a3, B:130:0x02a9, B:132:0x02b6, B:133:0x02ba, B:134:0x02c9), top: B:142:0x0213 }] */
        /* JADX WARN: Removed duplicated region for block: B:63:0x0117 A[PHI: r11
  0x0117: PHI (r11v18 java.lang.String) = (r11v6 java.lang.String), (r11v19 java.lang.String) binds: [B:65:0x0127, B:61:0x0114] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r26) {
            /*
                Method dump skipped, instructions count: 736
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.dealdiscovery.searchForm.data.typeahead.DealsTypeaheadSuggestionManager.C91411.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C91411) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public DealsTypeaheadSuggestionManager(@NotNull DealsTypeaheadConfiguration config, @NotNull C31005c suggestionRepo) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(suggestionRepo, "suggestionRepo");
        this.config = config;
        this.suggestionRepo = suggestionRepo;
        this.latestSuggestionsList = C41063f.m123527n();
    }

    private final int getDrawableIdByName(String name) {
        EnumEntries<EnumC45587b> enumEntriesM143550b = EnumC45587b.m143550b();
        if (enumEntriesM143550b == null || !enumEntriesM143550b.isEmpty()) {
            Iterator<EnumC45587b> it = enumEntriesM143550b.iterator();
            while (it.hasNext()) {
                if (Intrinsics.m123810e(it.next().name(), name)) {
                    return EnumC45587b.valueOf(name).getId();
                }
            }
        }
        return EnumC45587b.f183072f.getId();
    }

    private final Map<SuggestionCategory, List<Suggestion>> groupSuggestionsByCategoryV4(List<Suggestion> suggestions) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : suggestions) {
            SuggestionCategory suggestionCategory = SuggestionCategory.INSTANCE.toSuggestionCategory(((Suggestion) obj).getCategory());
            Object arrayList = linkedHashMap.get(suggestionCategory);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(suggestionCategory, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        return linkedHashMap;
    }

    private final boolean isHistorySearchesConditionMet(String primaryText, String secondaryText, Suggestion suggestion) {
        RegionNames regionNames = suggestion.getRegionNames();
        return Intrinsics.m123810e(primaryText, regionNames != null ? regionNames.getPrimaryDisplayName() : null) && Intrinsics.m123810e(secondaryText, suggestion.getRegionNames().getSecondaryDisplayName());
    }

    private final boolean isPopularFilterConditionMet(String primaryText, Suggestion suggestion, InterfaceC57374c typeaheadItem) {
        FilterValue filterValueFindPopularFilter = findPopularFilter(suggestion, typeaheadItem);
        RegionNames regionNames = suggestion.getRegionNames();
        return Intrinsics.m123810e(primaryText, regionNames != null ? regionNames.getPrimaryDisplayName() : null) && filterValueFindPopularFilter != null;
    }

    private final boolean isSimpleConditionMet(String primaryText, String secondaryText, Suggestion suggestion) {
        RegionNames regionNames = suggestion.getRegionNames();
        return Intrinsics.m123810e(primaryText, regionNames != null ? regionNames.getPrimaryDisplayName() : null) && Intrinsics.m123810e(secondaryText, suggestion.getRegionNames().getSecondaryDisplayName());
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<od3.EGDSTypeaheadList> mapSuggestionsWithoutSearchDetailsV4(java.util.List<com.p063eg.shareduicomponents.dealdiscovery.searchForm.data.typeahead.Suggestion> r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.dealdiscovery.searchForm.data.typeahead.DealsTypeaheadSuggestionManager.mapSuggestionsWithoutSearchDetailsV4(java.util.List, java.lang.String):java.util.List");
    }

    public static /* synthetic */ List mapSuggestionsWithoutSearchDetailsV4$default(DealsTypeaheadSuggestionManager dealsTypeaheadSuggestionManager, List list, String str, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = null;
        }
        return dealsTypeaheadSuggestionManager.mapSuggestionsWithoutSearchDetailsV4(list, str);
    }

    private final List<EGDSTypeaheadList> mapUserHistorySuggestions(List<Suggestion> list) {
        return mapSuggestionsWithoutSearchDetailsV4$default(this, list, null, 2, null);
    }

    public final FilterValue findPopularFilter(@NotNull Suggestion suggestion, @NotNull InterfaceC57374c typeaheadItem) {
        FilterRefinement filterRefinement;
        List<FilterValue> arrayOfValues;
        Object next;
        Intrinsics.checkNotNullParameter(suggestion, "suggestion");
        Intrinsics.checkNotNullParameter(typeaheadItem, "typeaheadItem");
        List<FilterRefinement> filterRefinements = suggestion.getFilterRefinements();
        Object obj = null;
        if (filterRefinements != null) {
            Iterator<T> it = filterRefinements.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((FilterRefinement) next).getCategory().getExternalId(), FilterCategoryValue.POPULAR_FILTER.getId())) {
                    break;
                }
            }
            filterRefinement = (FilterRefinement) next;
        } else {
            filterRefinement = null;
        }
        if (filterRefinement == null || (arrayOfValues = filterRefinement.getArrayOfValues()) == null) {
            return null;
        }
        Iterator<T> it4 = arrayOfValues.iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            Object next2 = it4.next();
            if (Intrinsics.m123810e(((FilterValue) next2).getDisplayName(), typeaheadItem.getSubtext())) {
                obj = next2;
                break;
            }
        }
        return (FilterValue) obj;
    }

    @NotNull
    public final Suggestion findSelectedSuggestionsV4(@NotNull InterfaceC57374c typeaheadItem) {
        Object next;
        Intrinsics.checkNotNullParameter(typeaheadItem, "typeaheadItem");
        String text = typeaheadItem.getText();
        String subtext = typeaheadItem.getSubtext();
        if (subtext == null) {
            subtext = "";
        }
        String str = subtext;
        Iterator<T> it = this.latestSuggestionsList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Suggestion suggestion = (Suggestion) next;
            if (isSimpleConditionMet(text, str, suggestion) || isHistorySearchesConditionMet(text, str, suggestion) || isPopularFilterConditionMet(text, suggestion, typeaheadItem)) {
                break;
            }
        }
        Suggestion suggestion2 = (Suggestion) next;
        return suggestion2 == null ? new Suggestion("", null, "", new RegionNames(text, text, text, null, text, str), null, null, null, Boolean.FALSE, null, null, null, null, 3072, null) : suggestion2;
    }

    public final void getSuggestionsV4(@NotNull String query, @NotNull DealsTypeaheadData typeaheadData, @NotNull InterfaceC53449i1<List<EGDSTypeaheadList>> defaultItems, @NotNull InterfaceC84103o0 scope, @NotNull InterfaceC53449i1<Boolean> isGoogle, boolean supportPlayback, boolean firstCall, @NotNull List<InterfaceC57374c> removedItems) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(typeaheadData, "typeaheadData");
        Intrinsics.checkNotNullParameter(defaultItems, "defaultItems");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(isGoogle, "isGoogle");
        Intrinsics.checkNotNullParameter(removedItems, "removedItems");
        InterfaceC84046b2 interfaceC84046b2 = this.job;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        this.job = C84086k.m264625d(scope, null, null, new C91411(supportPlayback, this, query, firstCall, typeaheadData, isGoogle, defaultItems, removedItems, null), 3, null);
    }

    @NotNull
    public final List<EGDSTypeaheadList> mapSuggestionsToEGDSTypeaheadListsV4(@NotNull List<Suggestion> suggestions, boolean categorize) {
        Intrinsics.checkNotNullParameter(suggestions, "suggestions");
        if (suggestions.isEmpty()) {
            return C41063f.m123527n();
        }
        ArrayList arrayList = new ArrayList();
        if (!categorize) {
            arrayList.addAll(mapSuggestionsWithoutSearchDetailsV4$default(this, suggestions, null, 2, null));
            return arrayList;
        }
        Map<SuggestionCategory, List<Suggestion>> mapGroupSuggestionsByCategoryV4 = groupSuggestionsByCategoryV4(suggestions);
        List<Suggestion> list = mapGroupSuggestionsByCategoryV4.get(SuggestionCategory.UNKNOWN);
        if (list != null) {
            arrayList.addAll(mapSuggestionsWithoutSearchDetailsV4$default(this, list, null, 2, null));
        }
        List<Suggestion> list2 = mapGroupSuggestionsByCategoryV4.get(SuggestionCategory.USER_HISTORY);
        if (list2 != null) {
            arrayList.addAll(mapUserHistorySuggestions(list2));
        }
        return arrayList;
    }
}
