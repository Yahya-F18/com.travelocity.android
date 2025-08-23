package com.expedia.search.domain;

import com.expedia.search.p141vo.SearchFormState;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchFormInitialStateProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/search/domain/SearchFormInitialStateProvider;", "", "initialSearchFormState", "Lcom/expedia/search/vo/SearchFormState;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface SearchFormInitialStateProvider {
    Object initialSearchFormState(@NotNull Continuation<? super SearchFormState> continuation);
}
