package s30;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import ma.InterfaceC46486m0;
import md0.wf1;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsSaveItemHeartView.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ls30/dk;", "Lma/m0;", "Lmd0/wf1;", "heartOutlineType", "<init>", "(Lmd0/wf1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmd0/wf1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/wf1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.dk, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsSaveItemHeartView implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final wf1 heartOutlineType;

    public TripsSaveItemHeartView(wf1 wf1Var) {
        this.heartOutlineType = wf1Var;
    }

    /* renamed from: a, reason: from getter */
    public final wf1 getHeartOutlineType() {
        return this.heartOutlineType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TripsSaveItemHeartView) && this.heartOutlineType == ((TripsSaveItemHeartView) other).heartOutlineType;
    }

    public int hashCode() {
        wf1 wf1Var = this.heartOutlineType;
        if (wf1Var == null) {
            return 0;
        }
        return wf1Var.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsSaveItemHeartView(heartOutlineType=" + this.heartOutlineType + ")";
    }
}
