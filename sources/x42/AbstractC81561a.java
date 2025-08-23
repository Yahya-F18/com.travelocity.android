package x42;

import c32.EnumC7468c;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsInfoSiteViewStateChange.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m122960d2 = {"Lx42/a;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lx42/a$a;", "Lx42/a$b;", "Lx42/a$c;", "Lx42/a$d;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x42.a */
/* loaded from: classes19.dex */
public abstract class AbstractC81561a {

    /* compiled from: FlightsInfoSiteViewStateChange.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lx42/a$a;", "Lx42/a;", "Lc32/c;", "flightsComponentsKey", "", "supplyOverhead", "<init>", "(Lc32/c;Ljava/lang/Long;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lc32/c;", "()Lc32/c;", "b", "Ljava/lang/Long;", "()Ljava/lang/Long;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x42.a$a, reason: from toString */
    public static final /* data */ class FlightsKeyComponentsLoaded extends AbstractC81561a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC7468c flightsComponentsKey;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Long supplyOverhead;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FlightsKeyComponentsLoaded(@NotNull EnumC7468c flightsComponentsKey, Long l14) {
            super(null);
            Intrinsics.checkNotNullParameter(flightsComponentsKey, "flightsComponentsKey");
            this.flightsComponentsKey = flightsComponentsKey;
            this.supplyOverhead = l14;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EnumC7468c getFlightsComponentsKey() {
            return this.flightsComponentsKey;
        }

        /* renamed from: b, reason: from getter */
        public final Long getSupplyOverhead() {
            return this.supplyOverhead;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightsKeyComponentsLoaded)) {
                return false;
            }
            FlightsKeyComponentsLoaded flightsKeyComponentsLoaded = (FlightsKeyComponentsLoaded) other;
            return this.flightsComponentsKey == flightsKeyComponentsLoaded.flightsComponentsKey && Intrinsics.m123810e(this.supplyOverhead, flightsKeyComponentsLoaded.supplyOverhead);
        }

        public int hashCode() {
            int iHashCode = this.flightsComponentsKey.hashCode() * 31;
            Long l14 = this.supplyOverhead;
            return iHashCode + (l14 == null ? 0 : l14.hashCode());
        }

        @NotNull
        public String toString() {
            return "FlightsKeyComponentsLoaded(flightsComponentsKey=" + this.flightsComponentsKey + ", supplyOverhead=" + this.supplyOverhead + ")";
        }
    }

    /* compiled from: FlightsInfoSiteViewStateChange.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lx42/a$b;", "Lx42/a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x42.a$b */
    public static final /* data */ class b extends AbstractC81561a {

        /* renamed from: a */
        @NotNull
        public static final b f337144a = new b();

        public b() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof b);
        }

        public int hashCode() {
            return -727009492;
        }

        @NotNull
        public String toString() {
            return "Refresh";
        }
    }

    /* compiled from: FlightsInfoSiteViewStateChange.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lx42/a$c;", "Lx42/a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x42.a$c */
    public static final /* data */ class c extends AbstractC81561a {

        /* renamed from: a */
        @NotNull
        public static final c f337145a = new c();

        public c() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof c);
        }

        public int hashCode() {
            return -65215639;
        }

        @NotNull
        public String toString() {
            return "RefreshPriceSummary";
        }
    }

    /* compiled from: FlightsInfoSiteViewStateChange.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lx42/a$d;", "Lx42/a;", "", "visibility", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x42.a$d, reason: from toString */
    public static final /* data */ class TogglePriceSummaryVisibility extends AbstractC81561a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean visibility;

        public TogglePriceSummaryVisibility(boolean z14) {
            super(null);
            this.visibility = z14;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getVisibility() {
            return this.visibility;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TogglePriceSummaryVisibility) && this.visibility == ((TogglePriceSummaryVisibility) other).visibility;
        }

        public int hashCode() {
            return Boolean.hashCode(this.visibility);
        }

        @NotNull
        public String toString() {
            return "TogglePriceSummaryVisibility(visibility=" + this.visibility + ")";
        }
    }

    public /* synthetic */ AbstractC81561a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC81561a() {
    }
}
