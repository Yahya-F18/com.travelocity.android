package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DirectFeedbackValuesInput.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001b\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lmd0/dh0;", "", "Lma/w0;", "Lmd0/em;", "atoShieldValidation", "", "Lmd0/df1;", "context", "formValues", "<init>", "(Lma/w0;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.dh0, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class DirectFeedbackValuesInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<AtoChallengeValidationInput> atoShieldValidation;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<GraphQLPairInput> context;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<GraphQLPairInput> formValues;

    public DirectFeedbackValuesInput(@NotNull AbstractC46506w0<AtoChallengeValidationInput> atoShieldValidation, @NotNull List<GraphQLPairInput> context, @NotNull List<GraphQLPairInput> formValues) {
        Intrinsics.checkNotNullParameter(atoShieldValidation, "atoShieldValidation");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(formValues, "formValues");
        this.atoShieldValidation = atoShieldValidation;
        this.context = context;
        this.formValues = formValues;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<AtoChallengeValidationInput> m148848a() {
        return this.atoShieldValidation;
    }

    @NotNull
    /* renamed from: b */
    public final List<GraphQLPairInput> m148849b() {
        return this.context;
    }

    @NotNull
    /* renamed from: c */
    public final List<GraphQLPairInput> m148850c() {
        return this.formValues;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DirectFeedbackValuesInput)) {
            return false;
        }
        DirectFeedbackValuesInput directFeedbackValuesInput = (DirectFeedbackValuesInput) other;
        return Intrinsics.m123810e(this.atoShieldValidation, directFeedbackValuesInput.atoShieldValidation) && Intrinsics.m123810e(this.context, directFeedbackValuesInput.context) && Intrinsics.m123810e(this.formValues, directFeedbackValuesInput.formValues);
    }

    public int hashCode() {
        return (((this.atoShieldValidation.hashCode() * 31) + this.context.hashCode()) * 31) + this.formValues.hashCode();
    }

    @NotNull
    public String toString() {
        return "DirectFeedbackValuesInput(atoShieldValidation=" + this.atoShieldValidation + ", context=" + this.context + ", formValues=" + this.formValues + ")";
    }
}
