package y12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.cl0;
import org.jetbrains.annotations.NotNull;

/* compiled from: InfoSectionConfig.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Ly12/o;", "", "Ly12/m;", "action", "Lmd0/cl0;", "type", "", "isFullWidth", "<init>", "(Ly12/m;Lmd0/cl0;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ly12/m;", "()Ly12/m;", "b", "Lmd0/cl0;", "()Lmd0/cl0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "()Z", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y12.o, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ExperimentalButton {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ExperimentalAction action;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final cl0 type;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isFullWidth;

    public ExperimentalButton(@NotNull ExperimentalAction action, @NotNull cl0 type, boolean z14) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(type, "type");
        this.action = action;
        this.type = type;
        this.isFullWidth = z14;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ExperimentalAction getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final cl0 getType() {
        return this.type;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsFullWidth() {
        return this.isFullWidth;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperimentalButton)) {
            return false;
        }
        ExperimentalButton experimentalButton = (ExperimentalButton) other;
        return Intrinsics.m123810e(this.action, experimentalButton.action) && this.type == experimentalButton.type && this.isFullWidth == experimentalButton.isFullWidth;
    }

    public int hashCode() {
        return (((this.action.hashCode() * 31) + this.type.hashCode()) * 31) + Boolean.hashCode(this.isFullWidth);
    }

    @NotNull
    public String toString() {
        return "ExperimentalButton(action=" + this.action + ", type=" + this.type + ", isFullWidth=" + this.isFullWidth + ")";
    }
}
