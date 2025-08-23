package tc3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSLinkAttributes.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001e\u001a\u0004\b\u0017\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\t\u0010\"R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b#\u0010\"R\u0017\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b \u0010\"¨\u0006%"}, m122960d2 = {"Ltc3/d;", "", "", "linkText", "Ltc3/i;", "linkSize", "Ltc3/h;", "iconType", "", "isEnabled", "isInverse", "isInline", "<init>", "(Ljava/lang/CharSequence;Ltc3/i;Ltc3/h;ZZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/CharSequence;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/CharSequence;", "b", "Ltc3/i;", "()Ltc3/i;", "Ltc3/h;", "()Ltc3/h;", "d", "Z", "()Z", "e", PhoneLaunchActivity.TAG, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: tc3.d, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSLinkAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final CharSequence linkText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC72105i linkSize;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC72104h iconType;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean isEnabled;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean isInverse;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean isInline;

    public EGDSLinkAttributes(@NotNull CharSequence linkText, @NotNull EnumC72105i linkSize, @NotNull AbstractC72104h iconType, boolean z14, boolean z15, boolean z16) {
        Intrinsics.checkNotNullParameter(linkText, "linkText");
        Intrinsics.checkNotNullParameter(linkSize, "linkSize");
        Intrinsics.checkNotNullParameter(iconType, "iconType");
        this.linkText = linkText;
        this.linkSize = linkSize;
        this.iconType = iconType;
        this.isEnabled = z14;
        this.isInverse = z15;
        this.isInline = z16;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AbstractC72104h getIconType() {
        return this.iconType;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC72105i getLinkSize() {
        return this.linkSize;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final CharSequence getLinkText() {
        return this.linkText;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsInline() {
        return this.isInline;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsInverse() {
        return this.isInverse;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSLinkAttributes)) {
            return false;
        }
        EGDSLinkAttributes eGDSLinkAttributes = (EGDSLinkAttributes) other;
        return Intrinsics.m123810e(this.linkText, eGDSLinkAttributes.linkText) && this.linkSize == eGDSLinkAttributes.linkSize && Intrinsics.m123810e(this.iconType, eGDSLinkAttributes.iconType) && this.isEnabled == eGDSLinkAttributes.isEnabled && this.isInverse == eGDSLinkAttributes.isInverse && this.isInline == eGDSLinkAttributes.isInline;
    }

    public int hashCode() {
        return (((((((((this.linkText.hashCode() * 31) + this.linkSize.hashCode()) * 31) + this.iconType.hashCode()) * 31) + Boolean.hashCode(this.isEnabled)) * 31) + Boolean.hashCode(this.isInverse)) * 31) + Boolean.hashCode(this.isInline);
    }

    @NotNull
    public String toString() {
        CharSequence charSequence = this.linkText;
        return "EGDSLinkAttributes(linkText=" + ((Object) charSequence) + ", linkSize=" + this.linkSize + ", iconType=" + this.iconType + ", isEnabled=" + this.isEnabled + ", isInverse=" + this.isInverse + ", isInline=" + this.isInline + ")";
    }

    public /* synthetic */ EGDSLinkAttributes(CharSequence charSequence, EnumC72105i enumC72105i, AbstractC72104h abstractC72104h, boolean z14, boolean z15, boolean z16, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(charSequence, enumC72105i, abstractC72104h, (i14 & 8) != 0 ? true : z14, (i14 & 16) != 0 ? false : z15, (i14 & 32) != 0 ? false : z16);
    }
}
