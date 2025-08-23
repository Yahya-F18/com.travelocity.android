package com.expediagroup.egds.components.core.composables;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSSwitch.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014¨\u0006\u0017"}, m122960d2 = {"Lcom/expediagroup/egds/components/core/composables/u0;", "", "", "enabled", "pressed", "checked", "<init>", "(ZZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "getEnabled", "()Z", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: com.expediagroup.egds.components.core.composables.u0, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSSwitchState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean enabled;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean pressed;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean checked;

    public EGDSSwitchState(boolean z14, boolean z15, boolean z16) {
        this.enabled = z14;
        this.pressed = z15;
        this.checked = z16;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getChecked() {
        return this.checked;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getPressed() {
        return this.pressed;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSSwitchState)) {
            return false;
        }
        EGDSSwitchState eGDSSwitchState = (EGDSSwitchState) other;
        return this.enabled == eGDSSwitchState.enabled && this.pressed == eGDSSwitchState.pressed && this.checked == eGDSSwitchState.checked;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.enabled) * 31) + Boolean.hashCode(this.pressed)) * 31) + Boolean.hashCode(this.checked);
    }

    @NotNull
    public String toString() {
        return "EGDSSwitchState(enabled=" + this.enabled + ", pressed=" + this.pressed + ", checked=" + this.checked + ")";
    }
}
