package com.expedia.bookings.sdui;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsFormInputHolder.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsFormInputHolder;", "", "addInput", "", Element.JSON_PROPERTY_KEY, "", "value", "Lcom/expedia/bookings/sdui/TripsFormInputValue;", "getInput", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TripsFormInputHolder {
    void addInput(@NotNull String key, @NotNull TripsFormInputValue value);

    TripsFormInputValue getInput(@NotNull String key);
}
