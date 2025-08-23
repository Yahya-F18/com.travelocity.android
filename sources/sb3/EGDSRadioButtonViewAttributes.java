package sb3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import rb3.InterfaceC64034b;

/* compiled from: EGDSRadioButtonViewAttributes.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0019R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u001a\u0010\u000e\"\u0004\b\u001b\u0010\u0019R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u001d\u0010\u0019R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001e\u001a\u0004\b\u001c\u0010\u001f\"\u0004\b \u0010!R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010\n\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010#\u001a\u0004\b\"\u0010%\"\u0004\b(\u0010'¨\u0006)"}, m122960d2 = {"Lsb3/l;", "", "", PillElement.JSON_PROPERTY_LABEL, "suffix", "description", "Lrb3/b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "isEnabled", "isChecked", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lrb3/b;ZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "setLabel", "(Ljava/lang/String;)V", "d", "setSuffix", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "setDescription", "Lrb3/b;", "()Lrb3/b;", "setListener", "(Lrb3/b;)V", "e", "Z", PhoneLaunchActivity.TAG, "()Z", "setEnabled", "(Z)V", "setChecked", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: sb3.l, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSRadioButtonViewAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public String label;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public String suffix;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public String description;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public InterfaceC64034b listener;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public boolean isEnabled;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public boolean isChecked;

    public EGDSRadioButtonViewAttributes(@NotNull String label, String str, String str2, InterfaceC64034b interfaceC64034b, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.label = label;
        this.suffix = str;
        this.description = str2;
        this.listener = interfaceC64034b;
        this.isEnabled = z14;
        this.isChecked = z15;
    }

    /* renamed from: a, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: c, reason: from getter */
    public final InterfaceC64034b getListener() {
        return this.listener;
    }

    /* renamed from: d, reason: from getter */
    public final String getSuffix() {
        return this.suffix;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsChecked() {
        return this.isChecked;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSRadioButtonViewAttributes)) {
            return false;
        }
        EGDSRadioButtonViewAttributes eGDSRadioButtonViewAttributes = (EGDSRadioButtonViewAttributes) other;
        return Intrinsics.m123810e(this.label, eGDSRadioButtonViewAttributes.label) && Intrinsics.m123810e(this.suffix, eGDSRadioButtonViewAttributes.suffix) && Intrinsics.m123810e(this.description, eGDSRadioButtonViewAttributes.description) && Intrinsics.m123810e(this.listener, eGDSRadioButtonViewAttributes.listener) && this.isEnabled == eGDSRadioButtonViewAttributes.isEnabled && this.isChecked == eGDSRadioButtonViewAttributes.isChecked;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    public int hashCode() {
        int iHashCode = this.label.hashCode() * 31;
        String str = this.suffix;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        InterfaceC64034b interfaceC64034b = this.listener;
        return ((((iHashCode3 + (interfaceC64034b != null ? interfaceC64034b.hashCode() : 0)) * 31) + Boolean.hashCode(this.isEnabled)) * 31) + Boolean.hashCode(this.isChecked);
    }

    @NotNull
    public String toString() {
        return "EGDSRadioButtonViewAttributes(label=" + this.label + ", suffix=" + this.suffix + ", description=" + this.description + ", listener=" + this.listener + ", isEnabled=" + this.isEnabled + ", isChecked=" + this.isChecked + ")";
    }

    public /* synthetic */ EGDSRadioButtonViewAttributes(String str, String str2, String str3, InterfaceC64034b interfaceC64034b, boolean z14, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : interfaceC64034b, (i14 & 16) != 0 ? true : z14, (i14 & 32) != 0 ? false : z15);
    }
}
