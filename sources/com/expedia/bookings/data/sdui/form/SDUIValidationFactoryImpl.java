package com.expedia.bookings.data.sdui.form;

import ie.EgdsInputValidation;
import ie.EgdsMaxLengthInputValidation;
import ie.EgdsMinLengthInputValidation;
import ie.EgdsRegexInputValidationFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIValidationFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/form/SDUIValidationFactoryImpl;", "Lcom/expedia/bookings/data/sdui/form/SDUIValidationFactory;", "<init>", "()V", "Lie/g;", "validation", "Lcom/expedia/bookings/data/sdui/form/SDUIValidation;", "create", "(Lie/g;)Lcom/expedia/bookings/data/sdui/form/SDUIValidation;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUIValidationFactoryImpl implements SDUIValidationFactory {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.expedia.bookings.data.sdui.form.SDUIValidationFactory
    public SDUIValidation create(@NotNull EgdsInputValidation validation) {
        EgdsRegexInputValidationFragment egdsRegexInputValidationFragment;
        EgdsMaxLengthInputValidation egdsMaxLengthInputValidation;
        EgdsMinLengthInputValidation egdsMinLengthInputValidation;
        Intrinsics.checkNotNullParameter(validation, "validation");
        String errorMessage = validation.getErrorMessage();
        String str = validation.get__typename();
        switch (str.hashCode()) {
            case -1025505363:
                if (str.equals("SingleEmailValidation")) {
                    return new SDUISingleEmailValidation(errorMessage);
                }
                return null;
            case -1012172051:
                if (str.equals("EGDSRegexInputValidation") && (egdsRegexInputValidationFragment = validation.getEgdsRegexInputValidationFragment()) != null) {
                    return new SDUIRegexInputValidation(errorMessage, egdsRegexInputValidationFragment.getPattern());
                }
                return null;
            case -642942244:
                if (str.equals("MultiEmailValidation")) {
                    return new SDUIMultiEmailValidation(errorMessage);
                }
                return null;
            case 1420423763:
                if (str.equals("EGDSRequiredInputValidation")) {
                    return new SDUIRequiredInputValidation(errorMessage);
                }
                return null;
            case 1539890922:
                if (str.equals("EGDSMaxLengthInputValidation") && (egdsMaxLengthInputValidation = validation.getEgdsMaxLengthInputValidation()) != null) {
                    return new SDUIMaxLengthInputValidation(errorMessage, egdsMaxLengthInputValidation.getMaxLength());
                }
                return null;
            case 1813798588:
                if (str.equals("EGDSMinLengthInputValidation") && (egdsMinLengthInputValidation = validation.getEgdsMinLengthInputValidation()) != null) {
                    return new SDUIMinLengthInputValidation(errorMessage, egdsMinLengthInputValidation.getMinLength());
                }
                return null;
            default:
                return null;
        }
    }
}
