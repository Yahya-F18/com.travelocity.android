package p189du;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollectionHeader.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Ldu/b;", "", "", "__typename", "Ldu/a;", "onTermsAndConditions", "<init>", "(Ljava/lang/String;Ldu/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "get__typename", "b", "Ldu/a;", "()Ldu/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: du.b, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class TermsAndConditionsDialog {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final OnTermsAndConditions onTermsAndConditions;

    public TermsAndConditionsDialog(@NotNull String __typename, @NotNull OnTermsAndConditions onTermsAndConditions) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(onTermsAndConditions, "onTermsAndConditions");
        this.__typename = __typename;
        this.onTermsAndConditions = onTermsAndConditions;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final OnTermsAndConditions getOnTermsAndConditions() {
        return this.onTermsAndConditions;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TermsAndConditionsDialog)) {
            return false;
        }
        TermsAndConditionsDialog termsAndConditionsDialog = (TermsAndConditionsDialog) other;
        return Intrinsics.m123810e(this.__typename, termsAndConditionsDialog.__typename) && Intrinsics.m123810e(this.onTermsAndConditions, termsAndConditionsDialog.onTermsAndConditions);
    }

    public int hashCode() {
        return (this.__typename.hashCode() * 31) + this.onTermsAndConditions.hashCode();
    }

    @NotNull
    public String toString() {
        return "TermsAndConditionsDialog(__typename=" + this.__typename + ", onTermsAndConditions=" + this.onTermsAndConditions + ")";
    }
}
