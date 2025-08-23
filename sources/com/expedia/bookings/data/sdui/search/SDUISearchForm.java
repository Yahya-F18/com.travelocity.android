package com.expedia.bookings.data.sdui.search;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUISearchForm.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0001\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/search/SDUISearchForm;", "", "<init>", "()V", "elements", "", "Lcom/expedia/bookings/data/sdui/search/SDUISearchFormElement;", "getElements", "()Ljava/util/List;", "Lcom/expedia/bookings/data/sdui/search/SDUILodgingSearchForm;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class SDUISearchForm {
    public /* synthetic */ SDUISearchForm(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract List<SDUISearchFormElement> getElements();

    private SDUISearchForm() {
    }
}
