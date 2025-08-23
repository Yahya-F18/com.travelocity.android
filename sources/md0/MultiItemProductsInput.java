package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: MultiItemProductsInput.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR%\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR%\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b\u001f\u0010\u001eR%\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b \u0010\u001eR%\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b!\u0010\u001eR%\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b\"\u0010\u001eR%\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b#\u0010\u001e¨\u0006$"}, m122960d2 = {"Lmd0/jd2;", "", "Lma/w0;", "", "Lmd0/t2;", "activities", "Lmd0/pw;", CarSuggestionAdapterViewModel.LINE_OF_BUSINESS, "Lmd0/py0;", "flights", "Lmd0/kf1;", "groundTransfers", "Lmd0/sj2;", Constants.SERVICE_PACKAGES, "Lmd0/t13;", "properties", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.jd2, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class MultiItemProductsInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<ActivityNaturalKeyInput>> activities;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<CarNaturalKeyInput>> cars;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<FlightNaturalKeyInput>> flights;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<GroundTransfersNaturalKeyInput>> groundTransfers;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<PackageNaturalKeyInput>> packages;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<PropertyNaturalKeyInput>> properties;

    public MultiItemProductsInput() {
        this(null, null, null, null, null, null, 63, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<List<ActivityNaturalKeyInput>> m152110a() {
        return this.activities;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<List<CarNaturalKeyInput>> m152111b() {
        return this.cars;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<List<FlightNaturalKeyInput>> m152112c() {
        return this.flights;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<List<GroundTransfersNaturalKeyInput>> m152113d() {
        return this.groundTransfers;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<List<PackageNaturalKeyInput>> m152114e() {
        return this.packages;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiItemProductsInput)) {
            return false;
        }
        MultiItemProductsInput multiItemProductsInput = (MultiItemProductsInput) other;
        return Intrinsics.m123810e(this.activities, multiItemProductsInput.activities) && Intrinsics.m123810e(this.cars, multiItemProductsInput.cars) && Intrinsics.m123810e(this.flights, multiItemProductsInput.flights) && Intrinsics.m123810e(this.groundTransfers, multiItemProductsInput.groundTransfers) && Intrinsics.m123810e(this.packages, multiItemProductsInput.packages) && Intrinsics.m123810e(this.properties, multiItemProductsInput.properties);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<List<PropertyNaturalKeyInput>> m152115f() {
        return this.properties;
    }

    public int hashCode() {
        return (((((((((this.activities.hashCode() * 31) + this.cars.hashCode()) * 31) + this.flights.hashCode()) * 31) + this.groundTransfers.hashCode()) * 31) + this.packages.hashCode()) * 31) + this.properties.hashCode();
    }

    @NotNull
    public String toString() {
        return "MultiItemProductsInput(activities=" + this.activities + ", cars=" + this.cars + ", flights=" + this.flights + ", groundTransfers=" + this.groundTransfers + ", packages=" + this.packages + ", properties=" + this.properties + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MultiItemProductsInput(@NotNull AbstractC46506w0<? extends List<ActivityNaturalKeyInput>> activities, @NotNull AbstractC46506w0<? extends List<CarNaturalKeyInput>> cars, @NotNull AbstractC46506w0<? extends List<FlightNaturalKeyInput>> flights, @NotNull AbstractC46506w0<? extends List<GroundTransfersNaturalKeyInput>> groundTransfers, @NotNull AbstractC46506w0<? extends List<PackageNaturalKeyInput>> packages, @NotNull AbstractC46506w0<? extends List<PropertyNaturalKeyInput>> properties) {
        Intrinsics.checkNotNullParameter(activities, "activities");
        Intrinsics.checkNotNullParameter(cars, "cars");
        Intrinsics.checkNotNullParameter(flights, "flights");
        Intrinsics.checkNotNullParameter(groundTransfers, "groundTransfers");
        Intrinsics.checkNotNullParameter(packages, "packages");
        Intrinsics.checkNotNullParameter(properties, "properties");
        this.activities = activities;
        this.cars = cars;
        this.flights = flights;
        this.groundTransfers = groundTransfers;
        this.packages = packages;
        this.properties = properties;
    }

    public /* synthetic */ MultiItemProductsInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06);
    }
}
