package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurtechPostBookCriteriaInput.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lmd0/rt1;", "", "Lmd0/tt1;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Lma/w0;", "Lmd0/l53;", "residencyDetails", "<init>", "(Lmd0/tt1;Lma/w0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/tt1;", "()Lmd0/tt1;", "b", "Lma/w0;", "()Lma/w0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.rt1, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class InsurtechPostBookCriteriaInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final InsurtechPostBookIdentifierInput identifier;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ResidencyDetailsInput> residencyDetails;

    public InsurtechPostBookCriteriaInput(@NotNull InsurtechPostBookIdentifierInput identifier, @NotNull AbstractC46506w0<ResidencyDetailsInput> residencyDetails) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(residencyDetails, "residencyDetails");
        this.identifier = identifier;
        this.residencyDetails = residencyDetails;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final InsurtechPostBookIdentifierInput getIdentifier() {
        return this.identifier;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<ResidencyDetailsInput> m156958b() {
        return this.residencyDetails;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsurtechPostBookCriteriaInput)) {
            return false;
        }
        InsurtechPostBookCriteriaInput insurtechPostBookCriteriaInput = (InsurtechPostBookCriteriaInput) other;
        return Intrinsics.m123810e(this.identifier, insurtechPostBookCriteriaInput.identifier) && Intrinsics.m123810e(this.residencyDetails, insurtechPostBookCriteriaInput.residencyDetails);
    }

    public int hashCode() {
        return (this.identifier.hashCode() * 31) + this.residencyDetails.hashCode();
    }

    @NotNull
    public String toString() {
        return "InsurtechPostBookCriteriaInput(identifier=" + this.identifier + ", residencyDetails=" + this.residencyDetails + ")";
    }

    public /* synthetic */ InsurtechPostBookCriteriaInput(InsurtechPostBookIdentifierInput insurtechPostBookIdentifierInput, AbstractC46506w0 abstractC46506w0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(insurtechPostBookIdentifierInput, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0);
    }
}
