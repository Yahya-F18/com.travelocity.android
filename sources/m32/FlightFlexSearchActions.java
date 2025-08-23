package m32;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsFlexSearchExtensions.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lm32/e;", "", "Lkotlin/Function1;", "Lm32/f;", "", "invokeFlexSearchForSelectedDate", "Lkotlin/Function0;", "errorAction", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", PhoneLaunchActivity.TAG, "()Lkotlin/jvm/functions/Function1;", "b", "Lkotlin/jvm/functions/Function0;", "e", "()Lkotlin/jvm/functions/Function0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m32.e, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightFlexSearchActions {

    /* renamed from: c */
    public static final int f185250c = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<FlightsDepartureDate, Unit> invokeFlexSearchForSelectedDate;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> errorAction;

    /* JADX WARN: Multi-variable type inference failed */
    public FlightFlexSearchActions() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: c */
    public static final Unit m145512c(FlightsDepartureDate it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: d */
    public static final Unit m145513d() {
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: e */
    public final Function0<Unit> m145514e() {
        return this.errorAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightFlexSearchActions)) {
            return false;
        }
        FlightFlexSearchActions flightFlexSearchActions = (FlightFlexSearchActions) other;
        return Intrinsics.m123810e(this.invokeFlexSearchForSelectedDate, flightFlexSearchActions.invokeFlexSearchForSelectedDate) && Intrinsics.m123810e(this.errorAction, flightFlexSearchActions.errorAction);
    }

    @NotNull
    /* renamed from: f */
    public final Function1<FlightsDepartureDate, Unit> m145515f() {
        return this.invokeFlexSearchForSelectedDate;
    }

    public int hashCode() {
        return (this.invokeFlexSearchForSelectedDate.hashCode() * 31) + this.errorAction.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightFlexSearchActions(invokeFlexSearchForSelectedDate=" + this.invokeFlexSearchForSelectedDate + ", errorAction=" + this.errorAction + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FlightFlexSearchActions(@NotNull Function1<? super FlightsDepartureDate, Unit> invokeFlexSearchForSelectedDate, @NotNull Function0<Unit> errorAction) {
        Intrinsics.checkNotNullParameter(invokeFlexSearchForSelectedDate, "invokeFlexSearchForSelectedDate");
        Intrinsics.checkNotNullParameter(errorAction, "errorAction");
        this.invokeFlexSearchForSelectedDate = invokeFlexSearchForSelectedDate;
        this.errorAction = errorAction;
    }

    public /* synthetic */ FlightFlexSearchActions(Function1 function1, Function0 function0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new Function1() { // from class: m32.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightFlexSearchActions.m145512c((FlightsDepartureDate) obj);
            }
        } : function1, (i14 & 2) != 0 ? new Function0() { // from class: m32.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightFlexSearchActions.m145513d();
            }
        } : function0);
    }
}
