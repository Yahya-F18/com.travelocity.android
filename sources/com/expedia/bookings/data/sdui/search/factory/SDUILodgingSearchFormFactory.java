package com.expedia.bookings.data.sdui.search.factory;

import com.expedia.bookings.data.sdui.search.SDUILodgingSearchForm;
import ge.EgdsErrorSummary;
import kotlin.Metadata;
import mg.LodgingSearchForm;
import org.jetbrains.annotations.NotNull;
import p289hf.EgdsSearchForm;

/* compiled from: SDUILodgingSearchFormFactory.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/search/factory/SDUILodgingSearchFormFactory;", "", "Lhf/f;", "egdsSearchForm", "Lmg/a;", "egdsLodgingSearchForm", "Lge/t2;", "errorSummary", "Lcom/expedia/bookings/data/sdui/search/SDUILodgingSearchForm;", "createSearchForm", "(Lhf/f;Lmg/a;Lge/t2;)Lcom/expedia/bookings/data/sdui/search/SDUILodgingSearchForm;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface SDUILodgingSearchFormFactory {
    @NotNull
    SDUILodgingSearchForm createSearchForm(@NotNull EgdsSearchForm egdsSearchForm, @NotNull LodgingSearchForm egdsLodgingSearchForm, EgdsErrorSummary errorSummary);
}
