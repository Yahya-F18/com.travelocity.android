package u72;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ThirdPartySignInButtonAttributes.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u0016\u0010\u001eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b\u001f\u0010\"¨\u0006#"}, m122960d2 = {"Lu72/a;", "", "Lu72/l;", "buttonType", "Lu72/k;", "buttonSize", "Lu72/j;", "buttonMode", "", "isEnabled", "isActive", "<init>", "(Lu72/l;Lu72/k;Lu72/j;ZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lu72/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lu72/l;", "b", "Lu72/k;", "()Lu72/k;", "Lu72/j;", "()Lu72/j;", "d", "Z", "e", "()Z", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u72.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ThirdPartySignInButtonAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC74925l buttonType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC74924k buttonSize;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC74923j buttonMode;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean isEnabled;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean isActive;

    public ThirdPartySignInButtonAttributes(@NotNull AbstractC74925l buttonType, @NotNull AbstractC74924k buttonSize, @NotNull AbstractC74923j buttonMode, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        Intrinsics.checkNotNullParameter(buttonSize, "buttonSize");
        Intrinsics.checkNotNullParameter(buttonMode, "buttonMode");
        this.buttonType = buttonType;
        this.buttonSize = buttonSize;
        this.buttonMode = buttonMode;
        this.isEnabled = z14;
        this.isActive = z15;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AbstractC74923j getButtonMode() {
        return this.buttonMode;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AbstractC74924k getButtonSize() {
        return this.buttonSize;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AbstractC74925l getButtonType() {
        return this.buttonType;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThirdPartySignInButtonAttributes)) {
            return false;
        }
        ThirdPartySignInButtonAttributes thirdPartySignInButtonAttributes = (ThirdPartySignInButtonAttributes) other;
        return Intrinsics.m123810e(this.buttonType, thirdPartySignInButtonAttributes.buttonType) && Intrinsics.m123810e(this.buttonSize, thirdPartySignInButtonAttributes.buttonSize) && Intrinsics.m123810e(this.buttonMode, thirdPartySignInButtonAttributes.buttonMode) && this.isEnabled == thirdPartySignInButtonAttributes.isEnabled && this.isActive == thirdPartySignInButtonAttributes.isActive;
    }

    public int hashCode() {
        return (((((((this.buttonType.hashCode() * 31) + this.buttonSize.hashCode()) * 31) + this.buttonMode.hashCode()) * 31) + Boolean.hashCode(this.isEnabled)) * 31) + Boolean.hashCode(this.isActive);
    }

    @NotNull
    public String toString() {
        return "ThirdPartySignInButtonAttributes(buttonType=" + this.buttonType + ", buttonSize=" + this.buttonSize + ", buttonMode=" + this.buttonMode + ", isEnabled=" + this.isEnabled + ", isActive=" + this.isActive + ")";
    }

    public /* synthetic */ ThirdPartySignInButtonAttributes(AbstractC74925l abstractC74925l, AbstractC74924k abstractC74924k, AbstractC74923j abstractC74923j, boolean z14, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC74925l, abstractC74924k, abstractC74923j, (i14 & 8) != 0 ? true : z14, (i14 & 16) != 0 ? false : z15);
    }
}
