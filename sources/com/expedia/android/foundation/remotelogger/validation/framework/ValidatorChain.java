package com.expedia.android.foundation.remotelogger.validation.framework;

import com.expedia.android.foundation.remotelogger.model.Log;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ValidatorChain.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB\u0019\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/validation/framework/ValidatorChain;", "", "validatorIdToValidator", "", "", "Lcom/expedia/android/foundation/remotelogger/validation/framework/Validator;", "(Ljava/util/Map;)V", "execute", "Lcom/expedia/android/foundation/remotelogger/validation/framework/ValidationResult;", "log", "Lcom/expedia/android/foundation/remotelogger/model/Log;", "Builder", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ValidatorChain {

    @NotNull
    private final Map<Integer, Validator> validatorIdToValidator;

    /* compiled from: ValidatorChain.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001f\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0002\u0010\fJ\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0005\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/validation/framework/ValidatorChain$Builder;", "", "()V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "validatorIdToValidator", "Ljava/util/LinkedHashMap;", "Lcom/expedia/android/foundation/remotelogger/validation/framework/Validator;", "Lkotlin/collections/LinkedHashMap;", "addValidator", "id", "validator", "(Ljava/lang/Integer;Lcom/expedia/android/foundation/remotelogger/validation/framework/Validator;)Lcom/expedia/android/foundation/remotelogger/validation/framework/ValidatorChain$Builder;", "build", "Lcom/expedia/android/foundation/remotelogger/validation/framework/ValidatorChain;", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    public static final class Builder {
        private int index;

        @NotNull
        private final LinkedHashMap<Integer, Validator> validatorIdToValidator = new LinkedHashMap<>();

        public static /* synthetic */ Builder addValidator$default(Builder builder, Integer num, Validator validator, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                num = null;
            }
            return builder.addValidator(num, validator);
        }

        @NotNull
        public final Builder addValidator(Integer id4, @NotNull Validator validator) {
            int iIntValue;
            Intrinsics.checkNotNullParameter(validator, "validator");
            if (id4 == null) {
                iIntValue = this.index;
                this.index = iIntValue + 1;
            } else {
                iIntValue = id4.intValue();
            }
            this.validatorIdToValidator.put(Integer.valueOf(iIntValue), validator);
            return this;
        }

        @NotNull
        public final ValidatorChain build() {
            return new ValidatorChain(this.validatorIdToValidator);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ValidatorChain(@NotNull Map<Integer, ? extends Validator> validatorIdToValidator) {
        Intrinsics.checkNotNullParameter(validatorIdToValidator, "validatorIdToValidator");
        this.validatorIdToValidator = validatorIdToValidator;
    }

    @NotNull
    public final ValidationResult execute(@NotNull Log log) {
        Intrinsics.checkNotNullParameter(log, "log");
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Integer, Validator> entry : this.validatorIdToValidator.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            ValidationResult validationResultExecute = entry.getValue().execute(log, arrayList);
            validationResultExecute.setValidatorId(iIntValue);
            if (!validationResultExecute.getValidationSuccessful()) {
                return validationResultExecute;
            }
            arrayList.add(validationResultExecute);
        }
        return new ValidationResult(true, null, 2, null);
    }
}
