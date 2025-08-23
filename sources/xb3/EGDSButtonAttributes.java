package xb3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xb3.AbstractC82436f;

/* compiled from: EGDSButtonAttributes.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010\u0010R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u0017\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b#\u0010\"R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\u001a\u0010\u0010¨\u0006%"}, m122960d2 = {"Lxb3/a;", "", "Lxb3/k;", "buttonType", "Lxb3/f;", "iconType", "", PillElement.JSON_PROPERTY_LABEL, "", "isInverse", "isEnabled", "isActive", "contentDescription", "<init>", "(Lxb3/k;Lxb3/f;Ljava/lang/String;ZZZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxb3/k;", "()Lxb3/k;", "b", "Lxb3/f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lxb3/f;", "Ljava/lang/String;", "d", "Z", "g", "()Z", "e", PhoneLaunchActivity.TAG, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: xb3.a, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSButtonAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC82441k buttonType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC82436f iconType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String label;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean isInverse;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean isEnabled;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean isActive;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String contentDescription;

    public EGDSButtonAttributes(@NotNull AbstractC82441k buttonType, @NotNull AbstractC82436f iconType, String str, boolean z14, boolean z15, boolean z16, String str2) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        Intrinsics.checkNotNullParameter(iconType, "iconType");
        this.buttonType = buttonType;
        this.iconType = iconType;
        this.label = str;
        this.isInverse = z14;
        this.isEnabled = z15;
        this.isActive = z16;
        this.contentDescription = str2;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AbstractC82441k getButtonType() {
        return this.buttonType;
    }

    /* renamed from: b, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AbstractC82436f getIconType() {
        return this.iconType;
    }

    /* renamed from: d, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSButtonAttributes)) {
            return false;
        }
        EGDSButtonAttributes eGDSButtonAttributes = (EGDSButtonAttributes) other;
        return Intrinsics.m123810e(this.buttonType, eGDSButtonAttributes.buttonType) && Intrinsics.m123810e(this.iconType, eGDSButtonAttributes.iconType) && Intrinsics.m123810e(this.label, eGDSButtonAttributes.label) && this.isInverse == eGDSButtonAttributes.isInverse && this.isEnabled == eGDSButtonAttributes.isEnabled && this.isActive == eGDSButtonAttributes.isActive && Intrinsics.m123810e(this.contentDescription, eGDSButtonAttributes.contentDescription);
    }

    /* renamed from: f, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getIsInverse() {
        return this.isInverse;
    }

    public int hashCode() {
        int iHashCode = ((this.buttonType.hashCode() * 31) + this.iconType.hashCode()) * 31;
        String str = this.label;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isInverse)) * 31) + Boolean.hashCode(this.isEnabled)) * 31) + Boolean.hashCode(this.isActive)) * 31;
        String str2 = this.contentDescription;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EGDSButtonAttributes(buttonType=" + this.buttonType + ", iconType=" + this.iconType + ", label=" + this.label + ", isInverse=" + this.isInverse + ", isEnabled=" + this.isEnabled + ", isActive=" + this.isActive + ", contentDescription=" + this.contentDescription + ")";
    }

    public /* synthetic */ EGDSButtonAttributes(AbstractC82441k abstractC82441k, AbstractC82436f abstractC82436f, String str, boolean z14, boolean z15, boolean z16, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC82441k, (i14 & 2) != 0 ? AbstractC82436f.d.f340245d : abstractC82436f, (i14 & 4) != 0 ? null : str, (i14 & 8) != 0 ? false : z14, (i14 & 16) != 0 ? true : z15, (i14 & 32) == 0 ? z16 : false, (i14 & 64) != 0 ? null : str2);
    }
}
