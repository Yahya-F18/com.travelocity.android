package b82;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p689w1.EnumC78664a;

/* compiled from: CheckBoxProvider.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJF\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001c\u0010\u001fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0017\u0010 \u001a\u0004\b!\u0010\u0012¨\u0006\""}, m122960d2 = {"Lb82/h;", "", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Lw1/a;", "toggleableState", "error", "", "enabled", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "<init>", "(Ljava/lang/String;Lw1/a;Ljava/lang/String;ZI)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lw1/a;Ljava/lang/String;ZI)Lb82/h;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "e", "b", "Lw1/a;", "g", "()Lw1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Z", "()Z", "I", PhoneLaunchActivity.TAG, "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b82.h, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class CheckboxState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String identifier;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC78664a toggleableState;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String error;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean enabled;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int index;

    public CheckboxState(String str, @NotNull EnumC78664a toggleableState, String str2, boolean z14, int i14) {
        Intrinsics.checkNotNullParameter(toggleableState, "toggleableState");
        this.identifier = str;
        this.toggleableState = toggleableState;
        this.error = str2;
        this.enabled = z14;
        this.index = i14;
    }

    /* renamed from: b */
    public static /* synthetic */ CheckboxState m27371b(CheckboxState checkboxState, String str, EnumC78664a enumC78664a, String str2, boolean z14, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = checkboxState.identifier;
        }
        if ((i15 & 2) != 0) {
            enumC78664a = checkboxState.toggleableState;
        }
        if ((i15 & 4) != 0) {
            str2 = checkboxState.error;
        }
        if ((i15 & 8) != 0) {
            z14 = checkboxState.enabled;
        }
        if ((i15 & 16) != 0) {
            i14 = checkboxState.index;
        }
        int i16 = i14;
        String str3 = str2;
        return checkboxState.m27372a(str, enumC78664a, str3, z14, i16);
    }

    @NotNull
    /* renamed from: a */
    public final CheckboxState m27372a(String identifier, @NotNull EnumC78664a toggleableState, String error, boolean enabled, int index) {
        Intrinsics.checkNotNullParameter(toggleableState, "toggleableState");
        return new CheckboxState(identifier, toggleableState, error, enabled, index);
    }

    /* renamed from: c, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* renamed from: d, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* renamed from: e, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckboxState)) {
            return false;
        }
        CheckboxState checkboxState = (CheckboxState) other;
        return Intrinsics.m123810e(this.identifier, checkboxState.identifier) && this.toggleableState == checkboxState.toggleableState && Intrinsics.m123810e(this.error, checkboxState.error) && this.enabled == checkboxState.enabled && this.index == checkboxState.index;
    }

    /* renamed from: f, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final EnumC78664a getToggleableState() {
        return this.toggleableState;
    }

    public int hashCode() {
        String str = this.identifier;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.toggleableState.hashCode()) * 31;
        String str2 = this.error;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.enabled)) * 31) + Integer.hashCode(this.index);
    }

    @NotNull
    public String toString() {
        return "CheckboxState(identifier=" + this.identifier + ", toggleableState=" + this.toggleableState + ", error=" + this.error + ", enabled=" + this.enabled + ", index=" + this.index + ")";
    }

    public /* synthetic */ CheckboxState(String str, EnumC78664a enumC78664a, String str2, boolean z14, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? null : str, enumC78664a, (i15 & 4) != 0 ? null : str2, (i15 & 8) != 0 ? true : z14, (i15 & 16) != 0 ? 0 : i14);
    }
}
