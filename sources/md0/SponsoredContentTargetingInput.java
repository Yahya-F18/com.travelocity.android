package md0;

import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SponsoredContentTargetingInput.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0002\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR%\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001d\u0010\u001cR\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001e\u0010\u001cR\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b\u001f\u0010\u001cR\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b \u0010\u001cR\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b!\u0010\u001cR\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001b\u001a\u0004\b\"\u0010\u001cR\u001f\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001b\u001a\u0004\b#\u0010\u001c¨\u0006$"}, m122960d2 = {"Lmd0/fm3;", "", "Lma/w0;", "", "adults", "", "", "cruiseDest", "Lmd0/fc0;", "dateEnd", "dateStart", "destination", "kids", "Lmd0/wl3;", "locationResolver", "origin", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "g", "h", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.fm3, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class SponsoredContentTargetingInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Integer> adults;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<String>> cruiseDest;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<DateInput> dateEnd;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<DateInput> dateStart;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> destination;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Integer> kids;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<wl3> locationResolver;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> origin;

    public SponsoredContentTargetingInput() {
        this(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<Integer> m150058a() {
        return this.adults;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<List<String>> m150059b() {
        return this.cruiseDest;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<DateInput> m150060c() {
        return this.dateEnd;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<DateInput> m150061d() {
        return this.dateStart;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<String> m150062e() {
        return this.destination;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SponsoredContentTargetingInput)) {
            return false;
        }
        SponsoredContentTargetingInput sponsoredContentTargetingInput = (SponsoredContentTargetingInput) other;
        return Intrinsics.m123810e(this.adults, sponsoredContentTargetingInput.adults) && Intrinsics.m123810e(this.cruiseDest, sponsoredContentTargetingInput.cruiseDest) && Intrinsics.m123810e(this.dateEnd, sponsoredContentTargetingInput.dateEnd) && Intrinsics.m123810e(this.dateStart, sponsoredContentTargetingInput.dateStart) && Intrinsics.m123810e(this.destination, sponsoredContentTargetingInput.destination) && Intrinsics.m123810e(this.kids, sponsoredContentTargetingInput.kids) && Intrinsics.m123810e(this.locationResolver, sponsoredContentTargetingInput.locationResolver) && Intrinsics.m123810e(this.origin, sponsoredContentTargetingInput.origin);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<Integer> m150063f() {
        return this.kids;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<wl3> m150064g() {
        return this.locationResolver;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<String> m150065h() {
        return this.origin;
    }

    public int hashCode() {
        return (((((((((((((this.adults.hashCode() * 31) + this.cruiseDest.hashCode()) * 31) + this.dateEnd.hashCode()) * 31) + this.dateStart.hashCode()) * 31) + this.destination.hashCode()) * 31) + this.kids.hashCode()) * 31) + this.locationResolver.hashCode()) * 31) + this.origin.hashCode();
    }

    @NotNull
    public String toString() {
        return "SponsoredContentTargetingInput(adults=" + this.adults + ", cruiseDest=" + this.cruiseDest + ", dateEnd=" + this.dateEnd + ", dateStart=" + this.dateStart + ", destination=" + this.destination + ", kids=" + this.kids + ", locationResolver=" + this.locationResolver + ", origin=" + this.origin + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SponsoredContentTargetingInput(@NotNull AbstractC46506w0<Integer> adults, @NotNull AbstractC46506w0<? extends List<String>> cruiseDest, @NotNull AbstractC46506w0<DateInput> dateEnd, @NotNull AbstractC46506w0<DateInput> dateStart, @NotNull AbstractC46506w0<String> destination, @NotNull AbstractC46506w0<Integer> kids, @NotNull AbstractC46506w0<? extends wl3> locationResolver, @NotNull AbstractC46506w0<String> origin) {
        Intrinsics.checkNotNullParameter(adults, "adults");
        Intrinsics.checkNotNullParameter(cruiseDest, "cruiseDest");
        Intrinsics.checkNotNullParameter(dateEnd, "dateEnd");
        Intrinsics.checkNotNullParameter(dateStart, "dateStart");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(kids, "kids");
        Intrinsics.checkNotNullParameter(locationResolver, "locationResolver");
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.adults = adults;
        this.cruiseDest = cruiseDest;
        this.dateEnd = dateEnd;
        this.dateStart = dateStart;
        this.destination = destination;
        this.kids = kids;
        this.locationResolver = locationResolver;
        this.origin = origin;
    }

    public /* synthetic */ SponsoredContentTargetingInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w07, (i14 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w08);
    }
}
