package com.expedia.bookings.itin.car.pricingRewards;

import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarItinPricingAdditionInfoViewModel.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\b\u0012\bg\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001e\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0018\u0010\u000b\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\f\u0010\u0005\"\u0004\b\r\u0010\u000eR3\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\b0\u0007X¦\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0017\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0005\"\u0004\b\u0019\u0010\u000eR3\u0010\u001a\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\b0\u0007X¦\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\n\"\u0004\b\u001c\u0010\u0016R\u0018\u0010\u001d\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u0005\"\u0004\b\u001f\u0010\u000eR3\u0010 \u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\b0\u0007X¦\u000e¢\u0006\f\u001a\u0004\b!\u0010\n\"\u0004\b\"\u0010\u0016¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/itin/car/pricingRewards/CarItinPricingAdditionInfoViewModel;", "", "toolbarTitle", "", "getToolbarTitle", "()Ljava/lang/String;", "urlCompletion", "Lkotlin/Function1;", "", "getUrlCompletion", "()Lkotlin/jvm/functions/Function1;", "lateFeesHeaderText", "getLateFeesHeaderText", "setLateFeesHeaderText", "(Ljava/lang/String;)V", "lateFeesContentTextCompletion", "", "Lkotlin/ParameterName;", "name", TextNodeElement.JSON_PROPERTY_TEXT, "getLateFeesContentTextCompletion", "setLateFeesContentTextCompletion", "(Lkotlin/jvm/functions/Function1;)V", "chargesForRefuelingHeaderText", "getChargesForRefuelingHeaderText", "setChargesForRefuelingHeaderText", "chargesForRefuelingContentTextCompletion", "getChargesForRefuelingContentTextCompletion", "setChargesForRefuelingContentTextCompletion", "additionalChargesHeaderText", "getAdditionalChargesHeaderText", "setAdditionalChargesHeaderText", "additionalChargesHeaderContentCompletion", "getAdditionalChargesHeaderContentCompletion", "setAdditionalChargesHeaderContentCompletion", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface CarItinPricingAdditionInfoViewModel {
    @NotNull
    Function1<CharSequence, Unit> getAdditionalChargesHeaderContentCompletion();

    @NotNull
    String getAdditionalChargesHeaderText();

    @NotNull
    Function1<CharSequence, Unit> getChargesForRefuelingContentTextCompletion();

    @NotNull
    String getChargesForRefuelingHeaderText();

    @NotNull
    Function1<CharSequence, Unit> getLateFeesContentTextCompletion();

    @NotNull
    String getLateFeesHeaderText();

    @NotNull
    String getToolbarTitle();

    @NotNull
    Function1<String, Unit> getUrlCompletion();

    void setAdditionalChargesHeaderContentCompletion(@NotNull Function1<? super CharSequence, Unit> function1);

    void setAdditionalChargesHeaderText(@NotNull String str);

    void setChargesForRefuelingContentTextCompletion(@NotNull Function1<? super CharSequence, Unit> function1);

    void setChargesForRefuelingHeaderText(@NotNull String str);

    void setLateFeesContentTextCompletion(@NotNull Function1<? super CharSequence, Unit> function1);

    void setLateFeesHeaderText(@NotNull String str);
}
