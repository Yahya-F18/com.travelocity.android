package hk2;

import c52.FlightDetailsSheetData;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAction;
import p714wr.FlightsDetailsAndFaresPresentation;

/* compiled from: FlightsProductCardInteraction.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m122960d2 = {"Lhk2/f;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lhk2/f$a;", "Lhk2/f$b;", "Lhk2/f$c;", "Lhk2/f$d;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hk2.f */
/* loaded from: classes2.dex */
public abstract class AbstractC32327f {

    /* compiled from: FlightsProductCardInteraction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lhk2/f$a;", "Lhk2/f;", "Lwr/k6;", "flightsAction", "<init>", "(Lwr/k6;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwr/k6;", "()Lwr/k6;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hk2.f$a, reason: from toString */
    public static final /* data */ class ChangeFareInteraction extends AbstractC32327f {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final FlightsDetailsAndFaresPresentation flightsAction;

        public ChangeFareInteraction(FlightsDetailsAndFaresPresentation c80472k6) {
            super(null);
            this.flightsAction = c80472k6;
        }

        /* renamed from: a, reason: from getter */
        public final FlightsDetailsAndFaresPresentation getFlightsAction() {
            return this.flightsAction;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ChangeFareInteraction) && Intrinsics.m123810e(this.flightsAction, ((ChangeFareInteraction) other).flightsAction);
        }

        public int hashCode() {
            FlightsDetailsAndFaresPresentation c80472k6 = this.flightsAction;
            if (c80472k6 == null) {
                return 0;
            }
            return c80472k6.hashCode();
        }

        @NotNull
        public String toString() {
            return "ChangeFareInteraction(flightsAction=" + this.flightsAction + ")";
        }
    }

    /* compiled from: FlightsProductCardInteraction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lhk2/f$b;", "Lhk2/f;", "Llq/p1;", "action", "", "isInbound", "<init>", "(Llq/p1;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llq/p1;", "()Llq/p1;", "b", "Z", "()Z", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hk2.f$b, reason: from toString */
    public static final /* data */ class ChangeFlightInteraction extends AbstractC32327f {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAction action;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean isInbound;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChangeFlightInteraction(@NotNull FlightsAction action, boolean z14) {
            super(null);
            Intrinsics.checkNotNullParameter(action, "action");
            this.action = action;
            this.isInbound = z14;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsAction getAction() {
            return this.action;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getIsInbound() {
            return this.isInbound;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChangeFlightInteraction)) {
                return false;
            }
            ChangeFlightInteraction changeFlightInteraction = (ChangeFlightInteraction) other;
            return Intrinsics.m123810e(this.action, changeFlightInteraction.action) && this.isInbound == changeFlightInteraction.isInbound;
        }

        public int hashCode() {
            return (this.action.hashCode() * 31) + Boolean.hashCode(this.isInbound);
        }

        @NotNull
        public String toString() {
            return "ChangeFlightInteraction(action=" + this.action + ", isInbound=" + this.isInbound + ")";
        }
    }

    /* compiled from: FlightsProductCardInteraction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lhk2/f$c;", "Lhk2/f;", "Lc52/b;", "flightDetailsSheetData", "<init>", "(Lc52/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lc52/b;", "()Lc52/b;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hk2.f$c, reason: from toString */
    public static final /* data */ class FlightDetailsInteraction extends AbstractC32327f {

        /* renamed from: b */
        public static final int f121570b = FlightDetailsSheetData.f38806d;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final FlightDetailsSheetData flightDetailsSheetData;

        public FlightDetailsInteraction(FlightDetailsSheetData c7522b) {
            super(null);
            this.flightDetailsSheetData = c7522b;
        }

        /* renamed from: a, reason: from getter */
        public final FlightDetailsSheetData getFlightDetailsSheetData() {
            return this.flightDetailsSheetData;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FlightDetailsInteraction) && Intrinsics.m123810e(this.flightDetailsSheetData, ((FlightDetailsInteraction) other).flightDetailsSheetData);
        }

        public int hashCode() {
            FlightDetailsSheetData c7522b = this.flightDetailsSheetData;
            if (c7522b == null) {
                return 0;
            }
            return c7522b.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightDetailsInteraction(flightDetailsSheetData=" + this.flightDetailsSheetData + ")";
        }
    }

    /* compiled from: FlightsProductCardInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lhk2/f$d;", "Lhk2/f;", "<init>", "()V", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hk2.f$d */
    public static final class d extends AbstractC32327f {

        /* renamed from: a */
        @NotNull
        public static final d f121572a = new d();

        public d() {
            super(null);
        }
    }

    public /* synthetic */ AbstractC32327f(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC32327f() {
    }
}
