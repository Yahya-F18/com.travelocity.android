package b82;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ButtonProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lb82/d;", "", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "", "shouldShowLoading", "isButtonEnabled", "<init>", "(Ljava/lang/String;ZZ)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;ZZ)Lb82/d;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Z", "d", "()Z", "e", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b82.d, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ButtonState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String identifier;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean shouldShowLoading;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isButtonEnabled;

    public ButtonState() {
        this(null, false, false, 7, null);
    }

    /* renamed from: b */
    public static /* synthetic */ ButtonState m27355b(ButtonState buttonState, String str, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = buttonState.identifier;
        }
        if ((i14 & 2) != 0) {
            z14 = buttonState.shouldShowLoading;
        }
        if ((i14 & 4) != 0) {
            z15 = buttonState.isButtonEnabled;
        }
        return buttonState.m27356a(str, z14, z15);
    }

    @NotNull
    /* renamed from: a */
    public final ButtonState m27356a(String identifier, boolean shouldShowLoading, boolean isButtonEnabled) {
        return new ButtonState(identifier, shouldShowLoading, isButtonEnabled);
    }

    /* renamed from: c, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getShouldShowLoading() {
        return this.shouldShowLoading;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsButtonEnabled() {
        return this.isButtonEnabled;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ButtonState)) {
            return false;
        }
        ButtonState buttonState = (ButtonState) other;
        return Intrinsics.m123810e(this.identifier, buttonState.identifier) && this.shouldShowLoading == buttonState.shouldShowLoading && this.isButtonEnabled == buttonState.isButtonEnabled;
    }

    public int hashCode() {
        String str = this.identifier;
        return ((((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.shouldShowLoading)) * 31) + Boolean.hashCode(this.isButtonEnabled);
    }

    @NotNull
    public String toString() {
        return "ButtonState(identifier=" + this.identifier + ", shouldShowLoading=" + this.shouldShowLoading + ", isButtonEnabled=" + this.isButtonEnabled + ")";
    }

    public ButtonState(String str, boolean z14, boolean z15) {
        this.identifier = str;
        this.shouldShowLoading = z14;
        this.isButtonEnabled = z15;
    }

    public /* synthetic */ ButtonState(String str, boolean z14, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? true : z15);
    }
}
