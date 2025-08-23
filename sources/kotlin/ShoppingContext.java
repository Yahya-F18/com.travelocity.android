package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.ak2;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageSeachVO.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Ldh1/a0;", "Ljava/io/Serializable;", "", "multiItemId", "Lmd0/ak2;", "packageType", "<init>", "(Ljava/lang/String;Lmd0/ak2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Lmd0/ak2;", "getPackageType", "()Lmd0/ak2;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dh1.a0, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ShoppingContext implements Serializable {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String multiItemId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ak2 packageType;

    /* JADX WARN: Multi-variable type inference failed */
    public ShoppingContext() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a, reason: from getter */
    public final String getMultiItemId() {
        return this.multiItemId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShoppingContext)) {
            return false;
        }
        ShoppingContext shoppingContext = (ShoppingContext) other;
        return Intrinsics.m123810e(this.multiItemId, shoppingContext.multiItemId) && this.packageType == shoppingContext.packageType;
    }

    public int hashCode() {
        String str = this.multiItemId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ak2 ak2Var = this.packageType;
        return iHashCode + (ak2Var != null ? ak2Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ShoppingContext(multiItemId=" + this.multiItemId + ", packageType=" + this.packageType + ")";
    }

    public ShoppingContext(String str, ak2 ak2Var) {
        this.multiItemId = str;
        this.packageType = ak2Var;
    }

    public /* synthetic */ ShoppingContext(String str, ak2 ak2Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : ak2Var);
    }
}
