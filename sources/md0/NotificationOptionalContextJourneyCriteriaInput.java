package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: NotificationOptionalContextJourneyCriteriaInput.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001Bµ\u0001\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t0\u0002\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0002\u0012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\t0\u0002\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0002\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b$\u0010#R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b%\u0010#R%\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t0\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b&\u0010#R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b'\u0010#R\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\"\u001a\u0004\b(\u0010#R%\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\t0\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\"\u001a\u0004\b)\u0010#R\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\"\u001a\u0004\b*\u0010#R\u001f\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00028\u0006¢\u0006\f\n\u0004\b+\u0010\"\u001a\u0004\b+\u0010#¨\u0006,"}, m122960d2 = {"Lmd0/gf2;", "", "Lma/w0;", "Lmd0/t11;", "cabinClass", "Lmd0/lc0;", "dateRange", "Lmd0/hf2;", "destination", "", "Lmd0/ff2;", "filter", "origin", "Lmd0/xr3;", "scheduleChangeStatus", "Lmd0/dp3;", "travelerDetail", "Lmd0/ud1;", "tripType", "Lmd0/su3;", "tripsData", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.gf2, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class NotificationOptionalContextJourneyCriteriaInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<t11> cabinClass;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<DateRangeInput> dateRange;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<NotificationOptionalContextJourneyCriteriaLocationInput> destination;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<NotificationOptionalContextJourneyCriteriaFiltersInput>> filter;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<NotificationOptionalContextJourneyCriteriaLocationInput> origin;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<xr3> scheduleChangeStatus;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<TravelerDetailsInput>> travelerDetail;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ud1> tripType;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<TripsDataInput> tripsData;

    public NotificationOptionalContextJourneyCriteriaInput() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<t11> m150493a() {
        return this.cabinClass;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<DateRangeInput> m150494b() {
        return this.dateRange;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<NotificationOptionalContextJourneyCriteriaLocationInput> m150495c() {
        return this.destination;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<List<NotificationOptionalContextJourneyCriteriaFiltersInput>> m150496d() {
        return this.filter;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<NotificationOptionalContextJourneyCriteriaLocationInput> m150497e() {
        return this.origin;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationOptionalContextJourneyCriteriaInput)) {
            return false;
        }
        NotificationOptionalContextJourneyCriteriaInput notificationOptionalContextJourneyCriteriaInput = (NotificationOptionalContextJourneyCriteriaInput) other;
        return Intrinsics.m123810e(this.cabinClass, notificationOptionalContextJourneyCriteriaInput.cabinClass) && Intrinsics.m123810e(this.dateRange, notificationOptionalContextJourneyCriteriaInput.dateRange) && Intrinsics.m123810e(this.destination, notificationOptionalContextJourneyCriteriaInput.destination) && Intrinsics.m123810e(this.filter, notificationOptionalContextJourneyCriteriaInput.filter) && Intrinsics.m123810e(this.origin, notificationOptionalContextJourneyCriteriaInput.origin) && Intrinsics.m123810e(this.scheduleChangeStatus, notificationOptionalContextJourneyCriteriaInput.scheduleChangeStatus) && Intrinsics.m123810e(this.travelerDetail, notificationOptionalContextJourneyCriteriaInput.travelerDetail) && Intrinsics.m123810e(this.tripType, notificationOptionalContextJourneyCriteriaInput.tripType) && Intrinsics.m123810e(this.tripsData, notificationOptionalContextJourneyCriteriaInput.tripsData);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<xr3> m150498f() {
        return this.scheduleChangeStatus;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<List<TravelerDetailsInput>> m150499g() {
        return this.travelerDetail;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<ud1> m150500h() {
        return this.tripType;
    }

    public int hashCode() {
        return (((((((((((((((this.cabinClass.hashCode() * 31) + this.dateRange.hashCode()) * 31) + this.destination.hashCode()) * 31) + this.filter.hashCode()) * 31) + this.origin.hashCode()) * 31) + this.scheduleChangeStatus.hashCode()) * 31) + this.travelerDetail.hashCode()) * 31) + this.tripType.hashCode()) * 31) + this.tripsData.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC46506w0<TripsDataInput> m150501i() {
        return this.tripsData;
    }

    @NotNull
    public String toString() {
        return "NotificationOptionalContextJourneyCriteriaInput(cabinClass=" + this.cabinClass + ", dateRange=" + this.dateRange + ", destination=" + this.destination + ", filter=" + this.filter + ", origin=" + this.origin + ", scheduleChangeStatus=" + this.scheduleChangeStatus + ", travelerDetail=" + this.travelerDetail + ", tripType=" + this.tripType + ", tripsData=" + this.tripsData + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NotificationOptionalContextJourneyCriteriaInput(@NotNull AbstractC46506w0<? extends t11> cabinClass, @NotNull AbstractC46506w0<DateRangeInput> dateRange, @NotNull AbstractC46506w0<NotificationOptionalContextJourneyCriteriaLocationInput> destination, @NotNull AbstractC46506w0<? extends List<NotificationOptionalContextJourneyCriteriaFiltersInput>> filter, @NotNull AbstractC46506w0<NotificationOptionalContextJourneyCriteriaLocationInput> origin, @NotNull AbstractC46506w0<? extends xr3> scheduleChangeStatus, @NotNull AbstractC46506w0<? extends List<TravelerDetailsInput>> travelerDetail, @NotNull AbstractC46506w0<? extends ud1> tripType, @NotNull AbstractC46506w0<TripsDataInput> tripsData) {
        Intrinsics.checkNotNullParameter(cabinClass, "cabinClass");
        Intrinsics.checkNotNullParameter(dateRange, "dateRange");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(scheduleChangeStatus, "scheduleChangeStatus");
        Intrinsics.checkNotNullParameter(travelerDetail, "travelerDetail");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        Intrinsics.checkNotNullParameter(tripsData, "tripsData");
        this.cabinClass = cabinClass;
        this.dateRange = dateRange;
        this.destination = destination;
        this.filter = filter;
        this.origin = origin;
        this.scheduleChangeStatus = scheduleChangeStatus;
        this.travelerDetail = travelerDetail;
        this.tripType = tripType;
        this.tripsData = tripsData;
    }

    public /* synthetic */ NotificationOptionalContextJourneyCriteriaInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, AbstractC46506w0 abstractC46506w09, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w07, (i14 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w08, (i14 & 256) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w09);
    }
}
