package nd3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSToolBarButton.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0080\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b\u001c\u0010 ¨\u0006!"}, m122960d2 = {"Lnd3/g;", "", "Lnd3/p;", "buttonType", "", "isEnabled", "Lnd3/b;", IconElement.JSON_PROPERTY_ICON, "", PillElement.JSON_PROPERTY_LABEL, "<init>", "(Lnd3/p;ZLnd3/b;Ljava/lang/CharSequence;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lnd3/p;", "()Lnd3/p;", "b", "Z", "d", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lnd3/b;", "()Lnd3/b;", "Ljava/lang/CharSequence;", "()Ljava/lang/CharSequence;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: nd3.g, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSToolBarButtonAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC54967p buttonType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isEnabled;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EGDSToolBarActionIcon icon;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final CharSequence label;

    public EGDSToolBarButtonAttributes(@NotNull AbstractC54967p buttonType, boolean z14, EGDSToolBarActionIcon eGDSToolBarActionIcon, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        this.buttonType = buttonType;
        this.isEnabled = z14;
        this.icon = eGDSToolBarActionIcon;
        this.label = charSequence;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AbstractC54967p getButtonType() {
        return this.buttonType;
    }

    /* renamed from: b, reason: from getter */
    public final EGDSToolBarActionIcon getIcon() {
        return this.icon;
    }

    /* renamed from: c, reason: from getter */
    public final CharSequence getLabel() {
        return this.label;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSToolBarButtonAttributes)) {
            return false;
        }
        EGDSToolBarButtonAttributes eGDSToolBarButtonAttributes = (EGDSToolBarButtonAttributes) other;
        return Intrinsics.m123810e(this.buttonType, eGDSToolBarButtonAttributes.buttonType) && this.isEnabled == eGDSToolBarButtonAttributes.isEnabled && Intrinsics.m123810e(this.icon, eGDSToolBarButtonAttributes.icon) && Intrinsics.m123810e(this.label, eGDSToolBarButtonAttributes.label);
    }

    public int hashCode() {
        int iHashCode = ((this.buttonType.hashCode() * 31) + Boolean.hashCode(this.isEnabled)) * 31;
        EGDSToolBarActionIcon eGDSToolBarActionIcon = this.icon;
        int iHashCode2 = (iHashCode + (eGDSToolBarActionIcon == null ? 0 : eGDSToolBarActionIcon.hashCode())) * 31;
        CharSequence charSequence = this.label;
        return iHashCode2 + (charSequence != null ? charSequence.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EGDSToolBarButtonAttributes(buttonType=" + this.buttonType + ", isEnabled=" + this.isEnabled + ", icon=" + this.icon + ", label=" + ((Object) this.label) + ")";
    }

    public /* synthetic */ EGDSToolBarButtonAttributes(AbstractC54967p abstractC54967p, boolean z14, EGDSToolBarActionIcon eGDSToolBarActionIcon, CharSequence charSequence, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC54967p, z14, (i14 & 4) != 0 ? null : eGDSToolBarActionIcon, (i14 & 8) != 0 ? null : charSequence);
    }
}
