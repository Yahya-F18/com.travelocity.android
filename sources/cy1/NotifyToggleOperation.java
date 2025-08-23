package cy1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import md0.xc0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DealsTrackingToggleUiModel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcy1/q;", "", "Lmd0/xc0;", "dealErrorStateType", "<init>", "(Lmd0/xc0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/xc0;", "()Lmd0/xc0;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cy1.q, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class NotifyToggleOperation {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final xc0 dealErrorStateType;

    /* JADX WARN: Multi-variable type inference failed */
    public NotifyToggleOperation() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* renamed from: a, reason: from getter */
    public final xc0 getDealErrorStateType() {
        return this.dealErrorStateType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof NotifyToggleOperation) && this.dealErrorStateType == ((NotifyToggleOperation) other).dealErrorStateType;
    }

    public int hashCode() {
        xc0 xc0Var = this.dealErrorStateType;
        if (xc0Var == null) {
            return 0;
        }
        return xc0Var.hashCode();
    }

    @NotNull
    public String toString() {
        return "NotifyToggleOperation(dealErrorStateType=" + this.dealErrorStateType + ")";
    }

    public NotifyToggleOperation(xc0 xc0Var) {
        this.dealErrorStateType = xc0Var;
    }

    public /* synthetic */ NotifyToggleOperation(xc0 xc0Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : xc0Var);
    }
}
