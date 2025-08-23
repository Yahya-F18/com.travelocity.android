package com.expedia.bookings.androidcommon.utils.suggestion;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import ws3.InterfaceC80856x;

/* compiled from: QueryableBaseSuggestionAdapterViewModel.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/suggestion/QueryableBaseSuggestionAdapterViewModel;", "", "Lws3/x;", "", "getQueryObserver", "()Lws3/x;", "queryObserver", "Lvt3/b;", "Lcom/expedia/bookings/androidcommon/utils/suggestion/SearchSuggestion;", "getSuggestionSelectedSubject", "()Lvt3/b;", "suggestionSelectedSubject", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface QueryableBaseSuggestionAdapterViewModel {
    @NotNull
    InterfaceC80856x<String> getQueryObserver();

    @NotNull
    C78332b<SearchSuggestion> getSuggestionSelectedSubject();
}
