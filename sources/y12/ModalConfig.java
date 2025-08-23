package y12;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.iv0;
import md0.kv0;
import md0.nc2;
import org.jetbrains.annotations.NotNull;

/* compiled from: ModalConfig.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\u001cR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001d\u0010$R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010%\u001a\u0004\b\"\u0010&R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.¨\u0006/"}, m122960d2 = {"Ly12/j0;", "", "", "fullWidth", "isExpanded", "Ly12/k0;", "toolbar", "Ly12/r;", "modalId", "Lmd0/kv0;", "type", "Lmd0/iv0;", "position", "Lmd0/nc2;", "sideSheetLayout", "<init>", "(ZZLy12/k0;Ly12/r;Lmd0/kv0;Lmd0/iv0;Lmd0/nc2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ly12/k0;", "()Ly12/k0;", "d", "Ly12/r;", "()Ly12/r;", "Lmd0/kv0;", "()Lmd0/kv0;", PhoneLaunchActivity.TAG, "Lmd0/iv0;", "getPosition", "()Lmd0/iv0;", "g", "Lmd0/nc2;", "getSideSheetLayout", "()Lmd0/nc2;", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y12.j0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ModalConfig {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean fullWidth;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isExpanded;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ModalToolbar toolbar;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final ExperimentalModal modalId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final kv0 type;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final iv0 position;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final nc2 sideSheetLayout;

    public ModalConfig(boolean z14, boolean z15, ModalToolbar modalToolbar, @NotNull ExperimentalModal modalId, kv0 kv0Var, @NotNull iv0 position, @NotNull nc2 sideSheetLayout) {
        Intrinsics.checkNotNullParameter(modalId, "modalId");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(sideSheetLayout, "sideSheetLayout");
        this.fullWidth = z14;
        this.isExpanded = z15;
        this.toolbar = modalToolbar;
        this.modalId = modalId;
        this.type = kv0Var;
        this.position = position;
        this.sideSheetLayout = sideSheetLayout;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getFullWidth() {
        return this.fullWidth;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ExperimentalModal getModalId() {
        return this.modalId;
    }

    /* renamed from: c, reason: from getter */
    public final ModalToolbar getToolbar() {
        return this.toolbar;
    }

    /* renamed from: d, reason: from getter */
    public final kv0 getType() {
        return this.type;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsExpanded() {
        return this.isExpanded;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModalConfig)) {
            return false;
        }
        ModalConfig modalConfig = (ModalConfig) other;
        return this.fullWidth == modalConfig.fullWidth && this.isExpanded == modalConfig.isExpanded && Intrinsics.m123810e(this.toolbar, modalConfig.toolbar) && Intrinsics.m123810e(this.modalId, modalConfig.modalId) && this.type == modalConfig.type && this.position == modalConfig.position && this.sideSheetLayout == modalConfig.sideSheetLayout;
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.fullWidth) * 31) + Boolean.hashCode(this.isExpanded)) * 31;
        ModalToolbar modalToolbar = this.toolbar;
        int iHashCode2 = (((iHashCode + (modalToolbar == null ? 0 : modalToolbar.hashCode())) * 31) + this.modalId.hashCode()) * 31;
        kv0 kv0Var = this.type;
        return ((((iHashCode2 + (kv0Var != null ? kv0Var.hashCode() : 0)) * 31) + this.position.hashCode()) * 31) + this.sideSheetLayout.hashCode();
    }

    @NotNull
    public String toString() {
        return "ModalConfig(fullWidth=" + this.fullWidth + ", isExpanded=" + this.isExpanded + ", toolbar=" + this.toolbar + ", modalId=" + this.modalId + ", type=" + this.type + ", position=" + this.position + ", sideSheetLayout=" + this.sideSheetLayout + ")";
    }
}
