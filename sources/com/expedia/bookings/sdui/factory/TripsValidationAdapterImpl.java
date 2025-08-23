package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.data.sdui.form.SDUIMaxLengthInputValidation;
import com.expedia.bookings.data.sdui.form.SDUIMinLengthInputValidation;
import com.expedia.bookings.data.sdui.form.SDUIMultiEmailValidation;
import com.expedia.bookings.data.sdui.form.SDUIRegexInputValidation;
import com.expedia.bookings.data.sdui.form.SDUIRequiredInputValidation;
import com.expedia.bookings.data.sdui.form.SDUISingleEmailValidation;
import com.expedia.bookings.data.sdui.form.SDUIUnknownInputValidation;
import com.expedia.bookings.data.sdui.form.SDUIValidation;
import i33.AbstractC33585g0;
import i33.EGDSMaxLengthInputValidation;
import i33.EGDSMinLengthInputValidation;
import i33.EGDSMultiEmailValidation;
import i33.EGDSRegexInputValidation;
import i33.EGDSRequiredInputValidation;
import i33.EGDSSingleEmailValidation;
import i33.EGDSUnknownInputValidation;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsValidationAdapter.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsValidationAdapterImpl;", "Lcom/expedia/bookings/sdui/factory/TripsValidationAdapter;", "<init>", "()V", "", "Lcom/expedia/bookings/data/sdui/form/SDUIValidation;", "validations", "Li33/g0;", "adapt", "(Ljava/util/List;)Ljava/util/List;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsValidationAdapterImpl implements TripsValidationAdapter {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.sdui.factory.TripsValidationAdapter
    @NotNull
    public List<AbstractC33585g0> adapt(List<? extends SDUIValidation> validations) {
        Object eGDSUnknownInputValidation;
        if (validations == null) {
            return C41063f.m123527n();
        }
        List<? extends SDUIValidation> list = validations;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (SDUIValidation sDUIValidation : list) {
            if (sDUIValidation instanceof SDUIMaxLengthInputValidation) {
                SDUIMaxLengthInputValidation sDUIMaxLengthInputValidation = (SDUIMaxLengthInputValidation) sDUIValidation;
                eGDSUnknownInputValidation = new EGDSMaxLengthInputValidation(sDUIMaxLengthInputValidation.getErrorMessage(), sDUIMaxLengthInputValidation.getMaxLength());
            } else if (sDUIValidation instanceof SDUIMinLengthInputValidation) {
                SDUIMinLengthInputValidation sDUIMinLengthInputValidation = (SDUIMinLengthInputValidation) sDUIValidation;
                eGDSUnknownInputValidation = new EGDSMinLengthInputValidation(sDUIMinLengthInputValidation.getErrorMessage(), sDUIMinLengthInputValidation.getMinLength());
            } else if (sDUIValidation instanceof SDUIMultiEmailValidation) {
                eGDSUnknownInputValidation = new EGDSMultiEmailValidation(((SDUIMultiEmailValidation) sDUIValidation).getErrorMessage());
            } else if (sDUIValidation instanceof SDUISingleEmailValidation) {
                eGDSUnknownInputValidation = new EGDSSingleEmailValidation(((SDUISingleEmailValidation) sDUIValidation).getErrorMessage());
            } else if (sDUIValidation instanceof SDUIRegexInputValidation) {
                SDUIRegexInputValidation sDUIRegexInputValidation = (SDUIRegexInputValidation) sDUIValidation;
                eGDSUnknownInputValidation = new EGDSRegexInputValidation(sDUIRegexInputValidation.getErrorMessage(), sDUIRegexInputValidation.getPattern());
            } else if (sDUIValidation instanceof SDUIRequiredInputValidation) {
                eGDSUnknownInputValidation = new EGDSRequiredInputValidation(((SDUIRequiredInputValidation) sDUIValidation).getErrorMessage());
            } else {
                if (!(sDUIValidation instanceof SDUIUnknownInputValidation)) {
                    throw new NoWhenBranchMatchedException();
                }
                eGDSUnknownInputValidation = new EGDSUnknownInputValidation(((SDUIUnknownInputValidation) sDUIValidation).getErrorMessage());
            }
            arrayList.add(eGDSUnknownInputValidation);
        }
        return arrayList;
    }
}
