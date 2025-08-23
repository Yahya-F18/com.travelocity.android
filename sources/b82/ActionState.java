package b82;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ODPSProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lb82/a;", "", "Lb82/b;", "action", "Lb82/h0;", "odpsType", "<init>", "(Lb82/b;Lb82/h0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lb82/b;", "()Lb82/b;", "b", "Lb82/h0;", "()Lb82/h0;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b82.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ActionState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC6182b action;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC6195h0 odpsType;

    /* JADX WARN: Multi-variable type inference failed */
    public ActionState() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC6182b getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC6195h0 getOdpsType() {
        return this.odpsType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionState)) {
            return false;
        }
        ActionState actionState = (ActionState) other;
        return this.action == actionState.action && this.odpsType == actionState.odpsType;
    }

    public int hashCode() {
        return (this.action.hashCode() * 31) + this.odpsType.hashCode();
    }

    @NotNull
    public String toString() {
        return "ActionState(action=" + this.action + ", odpsType=" + this.odpsType + ")";
    }

    public ActionState(@NotNull EnumC6182b action, @NotNull EnumC6195h0 odpsType) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(odpsType, "odpsType");
        this.action = action;
        this.odpsType = odpsType;
    }

    public /* synthetic */ ActionState(EnumC6182b enumC6182b, EnumC6195h0 enumC6195h0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? EnumC6182b.f32355f : enumC6182b, (i14 & 2) != 0 ? EnumC6195h0.f32376f : enumC6195h0);
    }
}
