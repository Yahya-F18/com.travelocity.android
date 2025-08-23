package com.expedia.search.p140ui.component.factory;

import com.expedia.bookings.data.sdui.SDUIOpenDatePickerAction;
import com.expedia.bookings.data.sdui.search.SDUISearchFormInputField;
import j23.AbstractC36062d;
import kotlin.Metadata;
import kotlin.ranges.LongRange;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchFormDateFieldFactory.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J9\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/search/ui/component/factory/SearchFormDateFieldFactory;", "", "Lcom/expedia/bookings/data/sdui/search/SDUISearchFormInputField;", "initialField", "Lkotlin/ranges/LongRange;", "dates", "Lcom/expedia/bookings/data/sdui/SDUIOpenDatePickerAction;", "action", "", "validationError", "", "isError", "Lj23/d$d0;", "createDateField", "(Lcom/expedia/bookings/data/sdui/search/SDUISearchFormInputField;Lkotlin/ranges/LongRange;Lcom/expedia/bookings/data/sdui/SDUIOpenDatePickerAction;Ljava/lang/String;Z)Lj23/d$d0;", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface SearchFormDateFieldFactory {
    @NotNull
    AbstractC36062d.FormField createDateField(@NotNull SDUISearchFormInputField initialField, LongRange dates, @NotNull SDUIOpenDatePickerAction action, @NotNull String validationError, boolean isError);
}
