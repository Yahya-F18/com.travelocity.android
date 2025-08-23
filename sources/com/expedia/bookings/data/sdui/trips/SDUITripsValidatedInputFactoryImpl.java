package com.expedia.bookings.data.sdui.trips;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.data.sdui.SDUIExtensionsKt;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.form.SDUIValidation;
import com.expedia.bookings.data.sdui.form.SDUIValidationFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.pw3;
import org.jetbrains.annotations.NotNull;
import s30.TripsValidatedInput;

/* compiled from: SDUITripsValidatedInputFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsValidatedInputFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsValidatedInputFactory;", "Lcom/expedia/bookings/data/sdui/form/SDUIValidationFactory;", "validationFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/form/SDUIValidationFactory;)V", "Ls30/cp;", "validatedInput", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsComposableElement;", "create", "(Ls30/cp;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsComposableElement;", "Lcom/expedia/bookings/data/sdui/form/SDUIValidationFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsValidatedInputFactoryImpl implements SDUITripsValidatedInputFactory {

    @NotNull
    private final SDUIValidationFactory validationFactory;

    public SDUITripsValidatedInputFactoryImpl(@NotNull SDUIValidationFactory validationFactory) {
        Intrinsics.checkNotNullParameter(validationFactory, "validationFactory");
        this.validationFactory = validationFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsValidatedInputFactory
    @NotNull
    public SDUITripsComposableElement create(@NotNull TripsValidatedInput validatedInput) {
        Icon icon;
        Icon icon2;
        Intrinsics.checkNotNullParameter(validatedInput, "validatedInput");
        String egdsElementId = validatedInput.getEgdsElementId();
        String instructions = validatedInput.getInstructions();
        String label = validatedInput.getLabel();
        TripsValidatedInput.LeftIcon leftIcon = validatedInput.getLeftIcon();
        ArrayList arrayList = null;
        SDUIIcon sDUIIcon = (leftIcon == null || (icon2 = leftIcon.getIcon()) == null) ? null : SDUIExtensionsKt.toSDUIIcon(icon2);
        String placeholder = validatedInput.getPlaceholder();
        Boolean required = validatedInput.getRequired();
        boolean zBooleanValue = required != null ? required.booleanValue() : false;
        TripsValidatedInput.RightIcon rightIcon = validatedInput.getRightIcon();
        SDUIIcon sDUIIcon2 = (rightIcon == null || (icon = rightIcon.getIcon()) == null) ? null : SDUIExtensionsKt.toSDUIIcon(icon);
        pw3 inputType = validatedInput.getInputType();
        SDUITripsInputType sDUITripsInputType = inputType != null ? SDUITripsValidatedInputFactoryKt.toSDUITripsInputType(inputType) : null;
        List<TripsValidatedInput.Validation> listM210812j = validatedInput.m210812j();
        if (listM210812j != null) {
            arrayList = new ArrayList();
            Iterator<T> it = listM210812j.iterator();
            while (it.hasNext()) {
                SDUIValidation sDUIValidationCreate = this.validationFactory.create(((TripsValidatedInput.Validation) it.next()).getEgdsInputValidation());
                if (sDUIValidationCreate != null) {
                    arrayList.add(sDUIValidationCreate);
                }
            }
        }
        return new SDUITripsValidatedInput(egdsElementId, instructions, label, sDUIIcon, placeholder, zBooleanValue, sDUIIcon2, sDUITripsInputType, arrayList, validatedInput.getValue());
    }
}
