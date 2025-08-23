package w22;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SeatSelectionHelper.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u001a\b\u0002\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR)\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\u0017¨\u0006\u001e"}, m122960d2 = {"Lw22/p0;", "", "Lkotlin/Function1;", "", "", "onFlightLegChanged", "Lkotlin/Function0;", "openLegendBottomSheet", "openDialog", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", "g", "()Lkotlin/jvm/functions/Function1;", "b", "Lkotlin/jvm/functions/Function0;", "i", "()Lkotlin/jvm/functions/Function0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w22.p0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SeatAncillarySelectionAction {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<Integer, Unit> onFlightLegChanged;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> openLegendBottomSheet;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<Function0<Unit>, Unit> openDialog;

    public SeatAncillarySelectionAction() {
        this(null, null, null, 7, null);
    }

    /* renamed from: d */
    public static final Unit m247403d(int i14) {
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m247404e() {
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m247405f(Function0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SeatAncillarySelectionAction)) {
            return false;
        }
        SeatAncillarySelectionAction seatAncillarySelectionAction = (SeatAncillarySelectionAction) other;
        return Intrinsics.m123810e(this.onFlightLegChanged, seatAncillarySelectionAction.onFlightLegChanged) && Intrinsics.m123810e(this.openLegendBottomSheet, seatAncillarySelectionAction.openLegendBottomSheet) && Intrinsics.m123810e(this.openDialog, seatAncillarySelectionAction.openDialog);
    }

    @NotNull
    /* renamed from: g */
    public final Function1<Integer, Unit> m247406g() {
        return this.onFlightLegChanged;
    }

    @NotNull
    /* renamed from: h */
    public final Function1<Function0<Unit>, Unit> m247407h() {
        return this.openDialog;
    }

    public int hashCode() {
        return (((this.onFlightLegChanged.hashCode() * 31) + this.openLegendBottomSheet.hashCode()) * 31) + this.openDialog.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final Function0<Unit> m247408i() {
        return this.openLegendBottomSheet;
    }

    @NotNull
    public String toString() {
        return "SeatAncillarySelectionAction(onFlightLegChanged=" + this.onFlightLegChanged + ", openLegendBottomSheet=" + this.openLegendBottomSheet + ", openDialog=" + this.openDialog + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SeatAncillarySelectionAction(@NotNull Function1<? super Integer, Unit> onFlightLegChanged, @NotNull Function0<Unit> openLegendBottomSheet, @NotNull Function1<? super Function0<Unit>, Unit> openDialog) {
        Intrinsics.checkNotNullParameter(onFlightLegChanged, "onFlightLegChanged");
        Intrinsics.checkNotNullParameter(openLegendBottomSheet, "openLegendBottomSheet");
        Intrinsics.checkNotNullParameter(openDialog, "openDialog");
        this.onFlightLegChanged = onFlightLegChanged;
        this.openLegendBottomSheet = openLegendBottomSheet;
        this.openDialog = openDialog;
    }

    public /* synthetic */ SeatAncillarySelectionAction(Function1 function1, Function0 function0, Function1 function12, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new Function1() { // from class: w22.m0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SeatAncillarySelectionAction.m247403d(((Integer) obj).intValue());
            }
        } : function1, (i14 & 2) != 0 ? new Function0() { // from class: w22.n0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SeatAncillarySelectionAction.m247404e();
            }
        } : function0, (i14 & 4) != 0 ? new Function1() { // from class: w22.o0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SeatAncillarySelectionAction.m247405f((Function0) obj);
            }
        } : function12);
    }
}
