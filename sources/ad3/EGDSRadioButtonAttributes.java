package ad3;

import androidx.compose.p019ui.Modifier;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSRadioButtonAttributes.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fB3\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u0016\u0010\u000fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b\u001b\u0010 ¨\u0006!"}, m122960d2 = {"Lad3/a;", "", "", PillElement.JSON_PROPERTY_LABEL, "suffix", "description", "", "isEnabled", "contentDescription", "Landroidx/compose/ui/Modifier;", "modifier", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Landroidx/compose/ui/Modifier;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "e", "d", "Z", PhoneLaunchActivity.TAG, "()Z", "Landroidx/compose/ui/Modifier;", "()Landroidx/compose/ui/Modifier;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ad3.a, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSRadioButtonAttributes {

    /* renamed from: g */
    public static final int f3222g = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String suffix;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String description;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean isEnabled;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String contentDescription;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Modifier modifier;

    public EGDSRadioButtonAttributes(@NotNull String label, String str, String str2, boolean z14, String str3, @NotNull Modifier modifier) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        this.label = label;
        this.suffix = str;
        this.description = str2;
        this.isEnabled = z14;
        this.contentDescription = str3;
        this.modifier = modifier;
    }

    /* renamed from: a, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    /* renamed from: b, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Modifier getModifier() {
        return this.modifier;
    }

    /* renamed from: e, reason: from getter */
    public final String getSuffix() {
        return this.suffix;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSRadioButtonAttributes)) {
            return false;
        }
        EGDSRadioButtonAttributes eGDSRadioButtonAttributes = (EGDSRadioButtonAttributes) other;
        return Intrinsics.m123810e(this.label, eGDSRadioButtonAttributes.label) && Intrinsics.m123810e(this.suffix, eGDSRadioButtonAttributes.suffix) && Intrinsics.m123810e(this.description, eGDSRadioButtonAttributes.description) && this.isEnabled == eGDSRadioButtonAttributes.isEnabled && Intrinsics.m123810e(this.contentDescription, eGDSRadioButtonAttributes.contentDescription) && Intrinsics.m123810e(this.modifier, eGDSRadioButtonAttributes.modifier);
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
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.isEnabled)) * 31;
        String str3 = this.contentDescription;
        return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.modifier.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSRadioButtonAttributes(label=" + this.label + ", suffix=" + this.suffix + ", description=" + this.description + ", isEnabled=" + this.isEnabled + ", contentDescription=" + this.contentDescription + ", modifier=" + this.modifier + ")";
    }

    public /* synthetic */ EGDSRadioButtonAttributes(String str, String str2, String str3, boolean z14, String str4, Modifier modifier, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? true : z14, (i14 & 16) != 0 ? null : str4, (i14 & 32) != 0 ? Modifier.INSTANCE : modifier);
    }

    public /* synthetic */ EGDSRadioButtonAttributes(String str, String str2, String str3, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? true : z14);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EGDSRadioButtonAttributes(@NotNull String label, String str, String str2, boolean z14) {
        this(label, str, str2, z14, null, null, 32, null);
        Intrinsics.checkNotNullParameter(label, "label");
    }
}
