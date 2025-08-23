package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CustomerNotificationOptionalContextJourneyCriteriaInput.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\u0016R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, m122960d2 = {"Lmd0/vb0;", "", "Lma/w0;", "Lmd0/lc0;", "dateRange", "Lmd0/wb0;", "destination", "origin", "<init>", "(Lma/w0;Lma/w0;Lma/w0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.vb0, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class CustomerNotificationOptionalContextJourneyCriteriaInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<DateRangeInput> dateRange;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<CustomerNotificationOptionalContextJourneyCriteriaLocationInput> destination;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<CustomerNotificationOptionalContextJourneyCriteriaLocationInput> origin;

    public CustomerNotificationOptionalContextJourneyCriteriaInput() {
        this(null, null, null, 7, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<DateRangeInput> m161091a() {
        return this.dateRange;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<CustomerNotificationOptionalContextJourneyCriteriaLocationInput> m161092b() {
        return this.destination;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<CustomerNotificationOptionalContextJourneyCriteriaLocationInput> m161093c() {
        return this.origin;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomerNotificationOptionalContextJourneyCriteriaInput)) {
            return false;
        }
        CustomerNotificationOptionalContextJourneyCriteriaInput customerNotificationOptionalContextJourneyCriteriaInput = (CustomerNotificationOptionalContextJourneyCriteriaInput) other;
        return Intrinsics.m123810e(this.dateRange, customerNotificationOptionalContextJourneyCriteriaInput.dateRange) && Intrinsics.m123810e(this.destination, customerNotificationOptionalContextJourneyCriteriaInput.destination) && Intrinsics.m123810e(this.origin, customerNotificationOptionalContextJourneyCriteriaInput.origin);
    }

    public int hashCode() {
        return (((this.dateRange.hashCode() * 31) + this.destination.hashCode()) * 31) + this.origin.hashCode();
    }

    @NotNull
    public String toString() {
        return "CustomerNotificationOptionalContextJourneyCriteriaInput(dateRange=" + this.dateRange + ", destination=" + this.destination + ", origin=" + this.origin + ")";
    }

    public CustomerNotificationOptionalContextJourneyCriteriaInput(@NotNull AbstractC46506w0<DateRangeInput> dateRange, @NotNull AbstractC46506w0<CustomerNotificationOptionalContextJourneyCriteriaLocationInput> destination, @NotNull AbstractC46506w0<CustomerNotificationOptionalContextJourneyCriteriaLocationInput> origin) {
        Intrinsics.checkNotNullParameter(dateRange, "dateRange");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.dateRange = dateRange;
        this.destination = destination;
        this.origin = origin;
    }

    public /* synthetic */ CustomerNotificationOptionalContextJourneyCriteriaInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03);
    }
}
