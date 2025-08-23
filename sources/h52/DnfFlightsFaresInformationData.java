package h52;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import e52.C24064h;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsDetailsAndFaresSection.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R%\u0010\u0007\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lh52/b;", "", "Le52/h;", "actionHandler", "", "Lkotlin/Function0;", "", "actionsOnClick", "<init>", "(Le52/h;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Le52/h;", "()Le52/h;", "b", "Ljava/util/List;", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h52.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class DnfFlightsFaresInformationData {

    /* renamed from: c */
    public static final int f117522c = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final C24064h actionHandler;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List<Function0<Unit>> actionsOnClick;

    /* JADX WARN: Multi-variable type inference failed */
    public DnfFlightsFaresInformationData(@NotNull C24064h actionHandler, List<? extends Function0<Unit>> list) {
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        this.actionsOnClick = list;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final C24064h getActionHandler() {
        return this.actionHandler;
    }

    /* renamed from: b */
    public final List<Function0<Unit>> m93464b() {
        return this.actionsOnClick;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DnfFlightsFaresInformationData)) {
            return false;
        }
        DnfFlightsFaresInformationData dnfFlightsFaresInformationData = (DnfFlightsFaresInformationData) other;
        return Intrinsics.m123810e(this.actionHandler, dnfFlightsFaresInformationData.actionHandler) && Intrinsics.m123810e(this.actionsOnClick, dnfFlightsFaresInformationData.actionsOnClick);
    }

    public int hashCode() {
        int iHashCode = this.actionHandler.hashCode() * 31;
        List<Function0<Unit>> list = this.actionsOnClick;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "DnfFlightsFaresInformationData(actionHandler=" + this.actionHandler + ", actionsOnClick=" + this.actionsOnClick + ")";
    }

    public /* synthetic */ DnfFlightsFaresInformationData(C24064h c24064h, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(c24064h, (i14 & 2) != 0 ? null : list);
    }
}
