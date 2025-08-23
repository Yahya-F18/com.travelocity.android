package com.expedia.search.event;

import aw3.InterfaceC5605i0;
import com.expedia.bookings.data.sdui.SDUISearchFormAction;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchFormActionObserver.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R*\u0010\t\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u00060\u0005j\u0002`\u00060\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m122960d2 = {"Lcom/expedia/search/event/SearchFormActionProducer;", "", "Law3/i0;", "Lkotlin/Pair;", "Lcom/expedia/bookings/data/sdui/SDUISearchFormAction;", "", "Lcom/expedia/search/event/EGDSElementId;", "getAction", "()Law3/i0;", "action", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface SearchFormActionProducer {
    @NotNull
    InterfaceC5605i0<Pair<SDUISearchFormAction, String>> getAction();
}
