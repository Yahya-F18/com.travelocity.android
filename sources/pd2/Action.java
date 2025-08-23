package pd2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.uq4;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingPropertyListingFooterActionsData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lpd2/a;", "", "Lmd0/uq4;", "target", "", "resource", "<init>", "(Lmd0/uq4;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/uq4;", "b", "()Lmd0/uq4;", "Ljava/lang/String;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pd2.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class Action {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final uq4 target;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String resource;

    public Action(uq4 uq4Var, @NotNull String resource) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        this.target = uq4Var;
        this.resource = resource;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getResource() {
        return this.resource;
    }

    /* renamed from: b, reason: from getter */
    public final uq4 getTarget() {
        return this.target;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Action)) {
            return false;
        }
        Action action = (Action) other;
        return this.target == action.target && Intrinsics.m123810e(this.resource, action.resource);
    }

    public int hashCode() {
        uq4 uq4Var = this.target;
        return ((uq4Var == null ? 0 : uq4Var.hashCode()) * 31) + this.resource.hashCode();
    }

    @NotNull
    public String toString() {
        return "Action(target=" + this.target + ", resource=" + this.resource + ")";
    }

    public /* synthetic */ Action(uq4 uq4Var, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : uq4Var, str);
    }
}
