package com.expedia.bookings.dagger;

import com.expedia.bookings.data.hotels.SearchFormHelperAdapter;
import com.expedia.search.utils.SearchFormHelperAdapterImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchFormHelperBindingsModule.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/dagger/SearchFormHelperBindingsModule;", "", "<init>", "()V", "bindSearchFormHelper", "Lcom/expedia/bookings/data/hotels/SearchFormHelperAdapter;", "impl", "Lcom/expedia/search/utils/SearchFormHelperAdapterImpl;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class SearchFormHelperBindingsModule {
    public static final int $stable = 0;

    @NotNull
    public abstract SearchFormHelperAdapter bindSearchFormHelper(@NotNull SearchFormHelperAdapterImpl impl);
}
