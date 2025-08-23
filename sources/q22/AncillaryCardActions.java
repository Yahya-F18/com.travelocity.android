package q22;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.d01;
import org.jetbrains.annotations.NotNull;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;

/* compiled from: AncillaryCardData.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001Bt\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012#\b\u0002\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001b\u001a\u0004\b%\u0010\u001dR2\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001b\u001a\u0004\b'\u0010\u001d¨\u0006("}, m122960d2 = {"Lq22/f;", "", "Lkotlin/Function1;", "Lro/b$e;", "", "openAncillaryPageAction", "Lkotlin/Function0;", "openFareSelectionPageAction", "errorAction", "setAncillaryData", "Lmd0/d01;", "Lkotlin/ParameterName;", "name", "onDisplayAction", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", "i", "()Lkotlin/jvm/functions/Function1;", "b", "Lkotlin/jvm/functions/Function0;", "j", "()Lkotlin/jvm/functions/Function0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "d", "k", "e", "h", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q22.f, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class AncillaryCardActions {

    /* renamed from: f */
    public static final int f246013f = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<AndroidFlightsAncillarySummaryLoadingQuery.Data, Unit> openAncillaryPageAction;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> openFareSelectionPageAction;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> errorAction;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<AndroidFlightsAncillarySummaryLoadingQuery.Data, Unit> setAncillaryData;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<d01, Unit> onDisplayAction;

    /* JADX WARN: Multi-variable type inference failed */
    public AncillaryCardActions(@NotNull Function1<? super AndroidFlightsAncillarySummaryLoadingQuery.Data, Unit> openAncillaryPageAction, @NotNull Function0<Unit> openFareSelectionPageAction, @NotNull Function0<Unit> errorAction, @NotNull Function1<? super AndroidFlightsAncillarySummaryLoadingQuery.Data, Unit> setAncillaryData, @NotNull Function1<? super d01, Unit> onDisplayAction) {
        Intrinsics.checkNotNullParameter(openAncillaryPageAction, "openAncillaryPageAction");
        Intrinsics.checkNotNullParameter(openFareSelectionPageAction, "openFareSelectionPageAction");
        Intrinsics.checkNotNullParameter(errorAction, "errorAction");
        Intrinsics.checkNotNullParameter(setAncillaryData, "setAncillaryData");
        Intrinsics.checkNotNullParameter(onDisplayAction, "onDisplayAction");
        this.openAncillaryPageAction = openAncillaryPageAction;
        this.openFareSelectionPageAction = openFareSelectionPageAction;
        this.errorAction = errorAction;
        this.setAncillaryData = setAncillaryData;
        this.onDisplayAction = onDisplayAction;
    }

    /* renamed from: d */
    public static final Unit m193005d(AndroidFlightsAncillarySummaryLoadingQuery.Data it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m193006e(AndroidFlightsAncillarySummaryLoadingQuery.Data it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m193007f(d01 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AncillaryCardActions)) {
            return false;
        }
        AncillaryCardActions ancillaryCardActions = (AncillaryCardActions) other;
        return Intrinsics.m123810e(this.openAncillaryPageAction, ancillaryCardActions.openAncillaryPageAction) && Intrinsics.m123810e(this.openFareSelectionPageAction, ancillaryCardActions.openFareSelectionPageAction) && Intrinsics.m123810e(this.errorAction, ancillaryCardActions.errorAction) && Intrinsics.m123810e(this.setAncillaryData, ancillaryCardActions.setAncillaryData) && Intrinsics.m123810e(this.onDisplayAction, ancillaryCardActions.onDisplayAction);
    }

    @NotNull
    /* renamed from: g */
    public final Function0<Unit> m193008g() {
        return this.errorAction;
    }

    @NotNull
    /* renamed from: h */
    public final Function1<d01, Unit> m193009h() {
        return this.onDisplayAction;
    }

    public int hashCode() {
        return (((((((this.openAncillaryPageAction.hashCode() * 31) + this.openFareSelectionPageAction.hashCode()) * 31) + this.errorAction.hashCode()) * 31) + this.setAncillaryData.hashCode()) * 31) + this.onDisplayAction.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final Function1<AndroidFlightsAncillarySummaryLoadingQuery.Data, Unit> m193010i() {
        return this.openAncillaryPageAction;
    }

    @NotNull
    /* renamed from: j */
    public final Function0<Unit> m193011j() {
        return this.openFareSelectionPageAction;
    }

    @NotNull
    /* renamed from: k */
    public final Function1<AndroidFlightsAncillarySummaryLoadingQuery.Data, Unit> m193012k() {
        return this.setAncillaryData;
    }

    @NotNull
    public String toString() {
        return "AncillaryCardActions(openAncillaryPageAction=" + this.openAncillaryPageAction + ", openFareSelectionPageAction=" + this.openFareSelectionPageAction + ", errorAction=" + this.errorAction + ", setAncillaryData=" + this.setAncillaryData + ", onDisplayAction=" + this.onDisplayAction + ")";
    }

    public /* synthetic */ AncillaryCardActions(Function1 function1, Function0 function0, Function0 function02, Function1 function12, Function1 function13, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new Function1() { // from class: q22.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AncillaryCardActions.m193005d((AndroidFlightsAncillarySummaryLoadingQuery.Data) obj);
            }
        } : function1, function0, function02, (i14 & 8) != 0 ? new Function1() { // from class: q22.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AncillaryCardActions.m193006e((AndroidFlightsAncillarySummaryLoadingQuery.Data) obj);
            }
        } : function12, (i14 & 16) != 0 ? new Function1() { // from class: q22.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AncillaryCardActions.m193007f((d01) obj);
            }
        } : function13);
    }
}
