package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.data.sdui.trips.SDUITripsInputType;
import com.expedia.bookings.data.sdui.trips.SDUITripsValidatedInput;
import com.expedia.bookings.sdui.TripsFormFieldViewModel;
import com.expedia.bookings.sdui.TripsFormInputHolder;
import com.expedia.bookings.sdui.TripsFormInputValue;
import com.expedia.bookings.sdui.TripsTextAreaViewModel;
import i33.AbstractC33585g0;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import sb3.EGDSTextAreaViewModel;
import sb3.EGDSTextInputViewModel;
import vt3.C78332b;

/* compiled from: TripsValidatedInputFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsValidatedInputFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsValidatedInputFactory;", "Lcom/expedia/bookings/sdui/TripsFormInputHolder;", "inputHolder", "Lcom/expedia/bookings/sdui/factory/TripsValidationAdapter;", "validationAdapter", "<init>", "(Lcom/expedia/bookings/sdui/TripsFormInputHolder;Lcom/expedia/bookings/sdui/factory/TripsValidationAdapter;)V", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsValidatedInput;", "validatedInput", "Lj23/d;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsValidatedInput;)Lj23/d;", "Lcom/expedia/bookings/sdui/TripsFormInputHolder;", "Lcom/expedia/bookings/sdui/factory/TripsValidationAdapter;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsValidatedInputFactoryImpl implements TripsValidatedInputFactory {
    public static final int $stable = 0;

    @NotNull
    private final TripsFormInputHolder inputHolder;

    @NotNull
    private final TripsValidationAdapter validationAdapter;

    public TripsValidatedInputFactoryImpl(@NotNull TripsFormInputHolder inputHolder, @NotNull TripsValidationAdapter validationAdapter) {
        Intrinsics.checkNotNullParameter(inputHolder, "inputHolder");
        Intrinsics.checkNotNullParameter(validationAdapter, "validationAdapter");
        this.inputHolder = inputHolder;
        this.validationAdapter = validationAdapter;
    }

    @Override // com.expedia.bookings.sdui.factory.TripsValidatedInputFactory
    @NotNull
    public AbstractC36062d<?> create(@NotNull SDUITripsValidatedInput validatedInput) {
        Intrinsics.checkNotNullParameter(validatedInput, "validatedInput");
        List<AbstractC33585g0> listAdapt = this.validationAdapter.adapt(validatedInput.getValidations());
        C78332b c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        TripsFormInputHolder tripsFormInputHolder = this.inputHolder;
        String egdsElementId = validatedInput.getEgdsElementId();
        String value = validatedInput.getValue();
        if (value == null) {
            value = "";
        }
        tripsFormInputHolder.addInput(egdsElementId, new TripsFormInputValue(value, false, listAdapt, c78332bM246056c));
        if (validatedInput.getInputType() == SDUITripsInputType.MULTIPLE) {
            String egdsElementId2 = validatedInput.getEgdsElementId();
            String label = validatedInput.getLabel();
            return new AbstractC36062d.EGDSTextArea(new TripsTextAreaViewModel(egdsElementId2, this.inputHolder, new EGDSTextAreaViewModel(label == null ? "" : label, validatedInput.getValue(), validatedInput.getPlaceholder(), false, null, null, 6, null, validatedInput.getRequired(), 184, null), listAdapt, c78332bM246056c));
        }
        String egdsElementId3 = validatedInput.getEgdsElementId();
        String label2 = validatedInput.getLabel();
        EGDSTextInputViewModel eGDSTextInputViewModel = new EGDSTextInputViewModel(label2 == null ? "" : label2, validatedInput.getValue(), validatedInput.getPlaceholder(), false, null, null, null, null, validatedInput.getInstructions(), null, null, null, 3832, null);
        eGDSTextInputViewModel.m213946o(validatedInput.getRequired());
        return new AbstractC36062d.TripsTextInputCompat(new TripsFormFieldViewModel(egdsElementId3, this.inputHolder, eGDSTextInputViewModel, listAdapt, c78332bM246056c));
    }
}
