package yd3;

import androidx.compose.p019ui.Modifier;
import androidx.constraintlayout.compose.InterfaceC3676n;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RadioButtonAttributes.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001d\u001a\u0004\b\u0015\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001f\u001a\u0004\b\u0019\u0010 ¨\u0006!"}, m122960d2 = {"Lyd3/a;", "", "Lyd3/b;", "radioButtonPosition", "", "isEnabled", "Landroidx/compose/ui/Modifier;", "buttonModifier", "Landroidx/constraintlayout/compose/n;", "constraintSet", "<init>", "(Lyd3/b;ZLandroidx/compose/ui/Modifier;Landroidx/constraintlayout/compose/n;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lyd3/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lyd3/b;", "b", "Z", "d", "()Z", "Landroidx/compose/ui/Modifier;", "()Landroidx/compose/ui/Modifier;", "Landroidx/constraintlayout/compose/n;", "()Landroidx/constraintlayout/compose/n;", "flights-shopping_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: yd3.a, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class RadioButtonAttributes {

    /* renamed from: e */
    public static final int f351961e = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC85292b radioButtonPosition;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isEnabled;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Modifier buttonModifier;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final InterfaceC3676n constraintSet;

    public RadioButtonAttributes() {
        this(null, false, null, null, 15, null);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Modifier getButtonModifier() {
        return this.buttonModifier;
    }

    /* renamed from: b, reason: from getter */
    public final InterfaceC3676n getConstraintSet() {
        return this.constraintSet;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC85292b getRadioButtonPosition() {
        return this.radioButtonPosition;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RadioButtonAttributes)) {
            return false;
        }
        RadioButtonAttributes radioButtonAttributes = (RadioButtonAttributes) other;
        return this.radioButtonPosition == radioButtonAttributes.radioButtonPosition && this.isEnabled == radioButtonAttributes.isEnabled && Intrinsics.m123810e(this.buttonModifier, radioButtonAttributes.buttonModifier) && Intrinsics.m123810e(this.constraintSet, radioButtonAttributes.constraintSet);
    }

    public int hashCode() {
        int iHashCode = ((((this.radioButtonPosition.hashCode() * 31) + Boolean.hashCode(this.isEnabled)) * 31) + this.buttonModifier.hashCode()) * 31;
        InterfaceC3676n interfaceC3676n = this.constraintSet;
        return iHashCode + (interfaceC3676n == null ? 0 : interfaceC3676n.hashCode());
    }

    @NotNull
    public String toString() {
        return "RadioButtonAttributes(radioButtonPosition=" + this.radioButtonPosition + ", isEnabled=" + this.isEnabled + ", buttonModifier=" + this.buttonModifier + ", constraintSet=" + this.constraintSet + ")";
    }

    public RadioButtonAttributes(@NotNull EnumC85292b radioButtonPosition, boolean z14, @NotNull Modifier buttonModifier, InterfaceC3676n interfaceC3676n) {
        Intrinsics.checkNotNullParameter(radioButtonPosition, "radioButtonPosition");
        Intrinsics.checkNotNullParameter(buttonModifier, "buttonModifier");
        this.radioButtonPosition = radioButtonPosition;
        this.isEnabled = z14;
        this.buttonModifier = buttonModifier;
        this.constraintSet = interfaceC3676n;
    }

    public /* synthetic */ RadioButtonAttributes(EnumC85292b enumC85292b, boolean z14, Modifier modifier, InterfaceC3676n interfaceC3676n, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? EnumC85292b.f351967e : enumC85292b, (i14 & 2) != 0 ? true : z14, (i14 & 4) != 0 ? Modifier.INSTANCE : modifier, (i14 & 8) != 0 ? null : interfaceC3676n);
    }
}
