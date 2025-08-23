package com.expedia.bookings.itin.confirmation.productdescription;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItineraryNumberTextViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&R$\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005X¦\u000e¢\u0006\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005X¦\u000e¢\u0006\f\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\n¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/productdescription/ItineraryNumberTextViewModel;", "", "bindView", "", "setText", "Lkotlin/Function1;", "", "getSetText", "()Lkotlin/jvm/functions/Function1;", "setSetText", "(Lkotlin/jvm/functions/Function1;)V", "setContentDesc", "getSetContentDesc", "setSetContentDesc", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ItineraryNumberTextViewModel {
    void bindView();

    @NotNull
    Function1<String, Unit> getSetContentDesc();

    @NotNull
    Function1<String, Unit> getSetText();

    void setSetContentDesc(@NotNull Function1<? super String, Unit> function1);

    void setSetText(@NotNull Function1<? super String, Unit> function1);
}
