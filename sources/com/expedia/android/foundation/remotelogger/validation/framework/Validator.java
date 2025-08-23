package com.expedia.android.foundation.remotelogger.validation.framework;

import com.expedia.android.foundation.remotelogger.model.Log;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Validator.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/validation/framework/Validator;", "", "execute", "Lcom/expedia/android/foundation/remotelogger/validation/framework/ValidationResult;", "log", "Lcom/expedia/android/foundation/remotelogger/model/Log;", "previousValidationResults", "", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface Validator {
    @NotNull
    ValidationResult execute(@NotNull Log log, @NotNull List<ValidationResult> previousValidationResults);
}
