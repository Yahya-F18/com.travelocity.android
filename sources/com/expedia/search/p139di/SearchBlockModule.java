package com.expedia.search.p139di;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import com.expedia.bookings.androidcommon.template.block.BlockViewTypeKey;
import com.expedia.bookings.androidcommon.template.block.composer.BlockComposer;
import com.expedia.search.p140ui.blockcomposer.GlobalNavWithFocusedSearchEntryComposer;
import com.expedia.search.p140ui.blockcomposer.LodgingSearchFormBlockComposer;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchBlockModule.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H'¨\u0006\b"}, m122960d2 = {"Lcom/expedia/search/di/SearchBlockModule;", "", "bindsLodgingSearchFormBlockComposer", "Lcom/expedia/bookings/androidcommon/template/block/composer/BlockComposer;", "impl", "Lcom/expedia/search/ui/blockcomposer/LodgingSearchFormBlockComposer;", "bindsGlobalNavWithFocusedSearchEntryComposer", "Lcom/expedia/search/ui/blockcomposer/GlobalNavWithFocusedSearchEntryComposer;", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface SearchBlockModule {
    @BlockViewTypeKey(BlockViewType.GLOBAL_NAVIGATION_WITH_FOCUSED_SEARCH_ENTRY)
    @NotNull
    BlockComposer bindsGlobalNavWithFocusedSearchEntryComposer(@NotNull GlobalNavWithFocusedSearchEntryComposer impl);

    @BlockViewTypeKey(BlockViewType.LODGING_SEARCH_FORM)
    @NotNull
    BlockComposer bindsLodgingSearchFormBlockComposer(@NotNull LodgingSearchFormBlockComposer impl);
}
