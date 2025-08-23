package com.expedia.bookings.data.sdui.search.factory;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIExtensionsKt;
import com.expedia.bookings.data.sdui.SDUIOpenDatePickerAction;
import com.expedia.bookings.data.sdui.SDUIOpenTravelerSelectorAction;
import com.expedia.bookings.data.sdui.SDUIOpenTypeAheadAction;
import com.expedia.bookings.data.sdui.SDUISearchFormAction;
import com.expedia.bookings.data.sdui.SDUISubmitSearchFormAction;
import com.expedia.bookings.data.sdui.factory.SDUIDatePickerFactory;
import com.expedia.bookings.data.sdui.factory.SDUITravelerSelectorFactory;
import com.expedia.bookings.data.sdui.search.PropertySearchFormFixedInputs;
import com.expedia.bookings.data.sdui.search.SDUIShoppingSearchCriteria;
import ie.EgdsOpenTravelerSelectorAction;
import ie.EgdsRoomsTravelerSelector;
import ie.TypeaheadInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p240ff.EgdsOpenDatePickerAction;
import p289hf.EgdsSearchFormAction;
import p289hf.EgdsSearchInputs;
import p289hf.EgdsSubmitSearchFormAction;
import p289hf.OpenTypeaheadAction;
import p289hf.ShoppingSearchCriteria;
import p380kf.UiAction;

/* compiled from: SDUISearchFormActionFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/search/factory/SDUISearchFormActionFactoryImpl;", "Lcom/expedia/bookings/data/sdui/search/factory/SDUISearchFormActionFactory;", "Lcom/expedia/bookings/data/sdui/factory/SDUIDatePickerFactory;", "datePickerFactory", "Lcom/expedia/bookings/data/sdui/factory/SDUITravelerSelectorFactory;", "travelerSelectorFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/factory/SDUIDatePickerFactory;Lcom/expedia/bookings/data/sdui/factory/SDUITravelerSelectorFactory;)V", "Lhf/g;", "egdsSearchFormAction", "Lcom/expedia/bookings/data/sdui/SDUISearchFormAction;", "createAction", "(Lhf/g;)Lcom/expedia/bookings/data/sdui/SDUISearchFormAction;", "Lcom/expedia/bookings/data/sdui/factory/SDUIDatePickerFactory;", "Lcom/expedia/bookings/data/sdui/factory/SDUITravelerSelectorFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUISearchFormActionFactoryImpl implements SDUISearchFormActionFactory {

    @NotNull
    private final SDUIDatePickerFactory datePickerFactory;

    @NotNull
    private final SDUITravelerSelectorFactory travelerSelectorFactory;

    public SDUISearchFormActionFactoryImpl(@NotNull SDUIDatePickerFactory datePickerFactory, @NotNull SDUITravelerSelectorFactory travelerSelectorFactory) {
        Intrinsics.checkNotNullParameter(datePickerFactory, "datePickerFactory");
        Intrinsics.checkNotNullParameter(travelerSelectorFactory, "travelerSelectorFactory");
        this.datePickerFactory = datePickerFactory;
        this.travelerSelectorFactory = travelerSelectorFactory;
    }

    @Override // com.expedia.bookings.data.sdui.search.factory.SDUISearchFormActionFactory
    public SDUISearchFormAction createAction(@NotNull EgdsSearchFormAction egdsSearchFormAction) {
        EgdsSearchInputs egdsSearchInputs;
        EgdsSearchInputs.ShoppingSearchCriteria shoppingSearchCriteria;
        ShoppingSearchCriteria shoppingSearchCriteria2;
        Intrinsics.checkNotNullParameter(egdsSearchFormAction, "egdsSearchFormAction");
        EgdsOpenDatePickerAction egdsOpenDatePickerAction = egdsSearchFormAction.getEgdsOpenDatePickerAction();
        EgdsOpenTravelerSelectorAction egdsOpenTravelerSelectorAction = egdsSearchFormAction.getEgdsOpenTravelerSelectorAction();
        OpenTypeaheadAction openTypeaheadAction = egdsSearchFormAction.getOpenTypeaheadAction();
        EgdsSubmitSearchFormAction egdsSubmitSearchFormAction = egdsSearchFormAction.getEgdsSubmitSearchFormAction();
        UiAction uiAction = egdsSearchFormAction.getUiAction();
        SDUIShoppingSearchCriteria sDUIShoppingCriteria = null;
        SDUIAnalytics sDUIAnalytics = uiAction != null ? SDUIExtensionsKt.toSDUIAnalytics(uiAction) : null;
        if (egdsOpenDatePickerAction != null) {
            EgdsOpenDatePickerAction.DatePicker datePicker = egdsOpenDatePickerAction.getDatePicker();
            return new SDUIOpenDatePickerAction(this.datePickerFactory.createDatePicker(datePicker.getEgdsDatePicker(), datePicker.getEgdsDateRangePicker()), sDUIAnalytics);
        }
        if (egdsOpenTravelerSelectorAction != null) {
            EgdsRoomsTravelerSelector egdsRoomsTravelerSelector = egdsOpenTravelerSelectorAction.getTravelerSelector().getEgdsRoomsTravelerSelector();
            SDUITravelerSelectorFactory sDUITravelerSelectorFactory = this.travelerSelectorFactory;
            Intrinsics.m123812g(egdsRoomsTravelerSelector);
            return new SDUIOpenTravelerSelectorAction(sDUITravelerSelectorFactory.createTravelerSelector(egdsRoomsTravelerSelector), sDUIAnalytics);
        }
        if (openTypeaheadAction != null) {
            TypeaheadInfo typeaheadInfo = openTypeaheadAction.getInfo().getTypeaheadInfo();
            return new SDUIOpenTypeAheadAction(new com.expedia.bookings.data.sdui.search.TypeaheadInfo(typeaheadInfo.getClient(), typeaheadInfo.getIsDestination(), typeaheadInfo.getLineOfBusiness(), typeaheadInfo.getMaxNumberOfResults(), typeaheadInfo.getPackageType(), typeaheadInfo.getPersonalize(), typeaheadInfo.getRegionType(), typeaheadInfo.getTypeaheadFeatures()), sDUIAnalytics, null, 4, null);
        }
        if (egdsSubmitSearchFormAction == null) {
            return null;
        }
        EgdsSubmitSearchFormAction.FixedInputs fixedInputs = egdsSubmitSearchFormAction.getFixedInputs();
        if (fixedInputs != null && (egdsSearchInputs = fixedInputs.getEgdsSearchInputs()) != null && (shoppingSearchCriteria = egdsSearchInputs.getShoppingSearchCriteria()) != null && (shoppingSearchCriteria2 = shoppingSearchCriteria.getShoppingSearchCriteria()) != null) {
            sDUIShoppingCriteria = SDUIExtensionsKt.toSDUIShoppingCriteria(shoppingSearchCriteria2);
        }
        return new SDUISubmitSearchFormAction(new PropertySearchFormFixedInputs(sDUIShoppingCriteria), sDUIAnalytics);
    }
}
