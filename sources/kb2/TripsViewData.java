package kb2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.xz3;
import org.jetbrains.annotations.NotNull;
import s30.TripsToast;
import s30.TripsView;

/* compiled from: TripsViewData.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJL\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b#\u0010%\u001a\u0004\b!\u0010&¨\u0006'"}, m122960d2 = {"Lkb2/k2;", "", "Ls30/zn;", "toast", "Lmd0/xz3;", "status", "", "Ls30/ip$i;", "sideEffects", "Lkotlin/Function0;", "", "onToastActionPerformed", "<init>", "(Ls30/zn;Lmd0/xz3;Ljava/util/List;Lkotlin/jvm/functions/Function0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls30/zn;Lmd0/xz3;Ljava/util/List;Lkotlin/jvm/functions/Function0;)Lkb2/k2;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ls30/zn;", PhoneLaunchActivity.TAG, "()Ls30/zn;", "b", "Lmd0/xz3;", "e", "()Lmd0/xz3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "d", "()Ljava/util/List;", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.k2, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TripsViewData {

    /* renamed from: e */
    public static final int f151558e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final TripsToast toast;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final xz3 status;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final List<TripsView.TripsSideEffect> sideEffects;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Function0<Unit> onToastActionPerformed;

    public TripsViewData(TripsToast c67880zn, xz3 xz3Var, List<TripsView.TripsSideEffect> list, Function0<Unit> function0) {
        this.toast = c67880zn;
        this.status = xz3Var;
        this.sideEffects = list;
        this.onToastActionPerformed = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ TripsViewData m116738b(TripsViewData tripsViewData, TripsToast c67880zn, xz3 xz3Var, List list, Function0 function0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            c67880zn = tripsViewData.toast;
        }
        if ((i14 & 2) != 0) {
            xz3Var = tripsViewData.status;
        }
        if ((i14 & 4) != 0) {
            list = tripsViewData.sideEffects;
        }
        if ((i14 & 8) != 0) {
            function0 = tripsViewData.onToastActionPerformed;
        }
        return tripsViewData.m116739a(c67880zn, xz3Var, list, function0);
    }

    @NotNull
    /* renamed from: a */
    public final TripsViewData m116739a(TripsToast toast, xz3 status, List<TripsView.TripsSideEffect> sideEffects, Function0<Unit> onToastActionPerformed) {
        return new TripsViewData(toast, status, sideEffects, onToastActionPerformed);
    }

    /* renamed from: c */
    public final Function0<Unit> m116740c() {
        return this.onToastActionPerformed;
    }

    /* renamed from: d */
    public final List<TripsView.TripsSideEffect> m116741d() {
        return this.sideEffects;
    }

    /* renamed from: e, reason: from getter */
    public final xz3 getStatus() {
        return this.status;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsViewData)) {
            return false;
        }
        TripsViewData tripsViewData = (TripsViewData) other;
        return Intrinsics.m123810e(this.toast, tripsViewData.toast) && this.status == tripsViewData.status && Intrinsics.m123810e(this.sideEffects, tripsViewData.sideEffects) && Intrinsics.m123810e(this.onToastActionPerformed, tripsViewData.onToastActionPerformed);
    }

    /* renamed from: f, reason: from getter */
    public final TripsToast getToast() {
        return this.toast;
    }

    public int hashCode() {
        TripsToast c67880zn = this.toast;
        int iHashCode = (c67880zn == null ? 0 : c67880zn.hashCode()) * 31;
        xz3 xz3Var = this.status;
        int iHashCode2 = (iHashCode + (xz3Var == null ? 0 : xz3Var.hashCode())) * 31;
        List<TripsView.TripsSideEffect> list = this.sideEffects;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Function0<Unit> function0 = this.onToastActionPerformed;
        return iHashCode3 + (function0 != null ? function0.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsViewData(toast=" + this.toast + ", status=" + this.status + ", sideEffects=" + this.sideEffects + ", onToastActionPerformed=" + this.onToastActionPerformed + ")";
    }

    public /* synthetic */ TripsViewData(TripsToast c67880zn, xz3 xz3Var, List list, Function0 function0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(c67880zn, xz3Var, (i14 & 4) != 0 ? null : list, (i14 & 8) != 0 ? null : function0);
    }
}
