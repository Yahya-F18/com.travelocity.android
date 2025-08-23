package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CustomerNotificationOptionalContextJourneyCriteriaLocationInput.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\u0014R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, m122960d2 = {"Lmd0/wb0;", "", "Lma/w0;", "", "airportTLA", "propertyId", "regionId", "<init>", "(Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.wb0, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class CustomerNotificationOptionalContextJourneyCriteriaLocationInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> airportTLA;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> propertyId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> regionId;

    public CustomerNotificationOptionalContextJourneyCriteriaLocationInput() {
        this(null, null, null, 7, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m161654a() {
        return this.airportTLA;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m161655b() {
        return this.propertyId;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m161656c() {
        return this.regionId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomerNotificationOptionalContextJourneyCriteriaLocationInput)) {
            return false;
        }
        CustomerNotificationOptionalContextJourneyCriteriaLocationInput customerNotificationOptionalContextJourneyCriteriaLocationInput = (CustomerNotificationOptionalContextJourneyCriteriaLocationInput) other;
        return Intrinsics.m123810e(this.airportTLA, customerNotificationOptionalContextJourneyCriteriaLocationInput.airportTLA) && Intrinsics.m123810e(this.propertyId, customerNotificationOptionalContextJourneyCriteriaLocationInput.propertyId) && Intrinsics.m123810e(this.regionId, customerNotificationOptionalContextJourneyCriteriaLocationInput.regionId);
    }

    public int hashCode() {
        return (((this.airportTLA.hashCode() * 31) + this.propertyId.hashCode()) * 31) + this.regionId.hashCode();
    }

    @NotNull
    public String toString() {
        return "CustomerNotificationOptionalContextJourneyCriteriaLocationInput(airportTLA=" + this.airportTLA + ", propertyId=" + this.propertyId + ", regionId=" + this.regionId + ")";
    }

    public CustomerNotificationOptionalContextJourneyCriteriaLocationInput(@NotNull AbstractC46506w0<String> airportTLA, @NotNull AbstractC46506w0<String> propertyId, @NotNull AbstractC46506w0<String> regionId) {
        Intrinsics.checkNotNullParameter(airportTLA, "airportTLA");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        this.airportTLA = airportTLA;
        this.propertyId = propertyId;
        this.regionId = regionId;
    }

    public /* synthetic */ CustomerNotificationOptionalContextJourneyCriteriaLocationInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03);
    }
}
