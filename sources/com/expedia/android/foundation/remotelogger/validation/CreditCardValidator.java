package com.expedia.android.foundation.remotelogger.validation;

import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.android.foundation.remotelogger.validation.framework.ValidationResult;
import com.expedia.android.foundation.remotelogger.validation.framework.Validator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardValidator.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bH\u0016R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/validation/CreditCardValidator;", "Lcom/expedia/android/foundation/remotelogger/validation/framework/Validator;", "()V", "pattern", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "execute", "Lcom/expedia/android/foundation/remotelogger/validation/framework/ValidationResult;", "log", "Lcom/expedia/android/foundation/remotelogger/model/Log;", "previousValidationResults", "", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class CreditCardValidator implements Validator {
    private final Pattern pattern = Pattern.compile("((?:(?:\\d{4}[- ]){3}\\d{4}|\\d{16}))(?![\\d])");

    @Override // com.expedia.android.foundation.remotelogger.validation.framework.Validator
    @NotNull
    public ValidationResult execute(@NotNull Log log, @NotNull List<ValidationResult> previousValidationResults) {
        Intrinsics.checkNotNullParameter(log, "log");
        Intrinsics.checkNotNullParameter(previousValidationResults, "previousValidationResults");
        return this.pattern.matcher(log.getMessage()).find() ? new ValidationResult(false, C41062e.m123518e(new ValidationResult.FailureReason("Logging credit card numbers is not allowed!", null, 2, null))) : new ValidationResult(true, null, 2, null);
    }
}
