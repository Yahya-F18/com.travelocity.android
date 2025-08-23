package com.expedia.android.foundation.remotelogger.validation.framework;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: ValidationResult.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001dB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\rHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR+\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/validation/framework/ValidationResult;", "", "validationSuccessful", "", "failureReasons", "", "Lcom/expedia/android/foundation/remotelogger/validation/framework/ValidationResult$FailureReason;", "(ZLjava/util/List;)V", "getFailureReasons", "()Ljava/util/List;", "getValidationSuccessful", "()Z", "<set-?>", "", "validatorId", "getValidatorId", "()I", "setValidatorId", "(I)V", "validatorId$delegate", "Lkotlin/properties/ReadWriteProperty;", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "FailureReason", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ValidationResult {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(ValidationResult.class, "validatorId", "getValidatorId()I", 0))};

    @NotNull
    private final List<FailureReason> failureReasons;
    private final boolean validationSuccessful;

    /* renamed from: validatorId$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty validatorId;

    /* compiled from: ValidationResult.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/validation/framework/ValidationResult$FailureReason;", "", "reason", "", "correctionHint", "(Ljava/lang/String;Ljava/lang/String;)V", "getCorrectionHint", "()Ljava/lang/String;", "getReason", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    public static final /* data */ class FailureReason {
        private final String correctionHint;

        @NotNull
        private final String reason;

        public FailureReason(@NotNull String reason, String str) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
            this.correctionHint = str;
        }

        public static /* synthetic */ FailureReason copy$default(FailureReason failureReason, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = failureReason.reason;
            }
            if ((i14 & 2) != 0) {
                str2 = failureReason.correctionHint;
            }
            return failureReason.copy(str, str2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* renamed from: component2, reason: from getter */
        public final String getCorrectionHint() {
            return this.correctionHint;
        }

        @NotNull
        public final FailureReason copy(@NotNull String reason, String correctionHint) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new FailureReason(reason, correctionHint);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FailureReason)) {
                return false;
            }
            FailureReason failureReason = (FailureReason) other;
            return Intrinsics.m123810e(this.reason, failureReason.reason) && Intrinsics.m123810e(this.correctionHint, failureReason.correctionHint);
        }

        public final String getCorrectionHint() {
            return this.correctionHint;
        }

        @NotNull
        public final String getReason() {
            return this.reason;
        }

        public int hashCode() {
            int iHashCode = this.reason.hashCode() * 31;
            String str = this.correctionHint;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "FailureReason(reason=" + this.reason + ", correctionHint=" + ((Object) this.correctionHint) + ')';
        }

        public /* synthetic */ FailureReason(String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i14 & 2) != 0 ? null : str2);
        }
    }

    public ValidationResult(boolean z14, @NotNull List<FailureReason> failureReasons) {
        Intrinsics.checkNotNullParameter(failureReasons, "failureReasons");
        this.validationSuccessful = z14;
        this.failureReasons = failureReasons;
        this.validatorId = Delegates.f160366a.m123904a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ValidationResult copy$default(ValidationResult validationResult, boolean z14, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = validationResult.validationSuccessful;
        }
        if ((i14 & 2) != 0) {
            list = validationResult.failureReasons;
        }
        return validationResult.copy(z14, list);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getValidationSuccessful() {
        return this.validationSuccessful;
    }

    @NotNull
    public final List<FailureReason> component2() {
        return this.failureReasons;
    }

    @NotNull
    public final ValidationResult copy(boolean validationSuccessful, @NotNull List<FailureReason> failureReasons) {
        Intrinsics.checkNotNullParameter(failureReasons, "failureReasons");
        return new ValidationResult(validationSuccessful, failureReasons);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValidationResult)) {
            return false;
        }
        ValidationResult validationResult = (ValidationResult) other;
        return this.validationSuccessful == validationResult.validationSuccessful && Intrinsics.m123810e(this.failureReasons, validationResult.failureReasons);
    }

    @NotNull
    public final List<FailureReason> getFailureReasons() {
        return this.failureReasons;
    }

    public final boolean getValidationSuccessful() {
        return this.validationSuccessful;
    }

    public final int getValidatorId() {
        return ((Number) this.validatorId.getValue(this, $$delegatedProperties[0])).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z14 = this.validationSuccessful;
        ?? r04 = z14;
        if (z14) {
            r04 = 1;
        }
        return (r04 * 31) + this.failureReasons.hashCode();
    }

    public final void setValidatorId(int i14) {
        this.validatorId.setValue(this, $$delegatedProperties[0], Integer.valueOf(i14));
    }

    @NotNull
    public String toString() {
        return "ValidationResult(validationSuccessful=" + this.validationSuccessful + ", failureReasons=" + this.failureReasons + ')';
    }

    public /* synthetic */ ValidationResult(boolean z14, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, (i14 & 2) != 0 ? C41063f.m123527n() : list);
    }
}
