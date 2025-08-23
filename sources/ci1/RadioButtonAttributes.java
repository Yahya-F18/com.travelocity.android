package ci1;

import androidx.compose.p019ui.Modifier;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXOfferComponentResult.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0016\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001e\u0010\u000fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u0017\u001a\u0004\b\u001a\u0010\u000f¨\u0006$"}, m122960d2 = {"Lci1/s;", "", "", PillElement.JSON_PROPERTY_LABEL, "suffix", "description", "", "isEnabled", "contentDescription", "Landroidx/compose/ui/Modifier;", "modifier", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Landroidx/compose/ui/Modifier;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Z", "e", "()Z", "getContentDescription", PhoneLaunchActivity.TAG, "Landroidx/compose/ui/Modifier;", "getModifier", "()Landroidx/compose/ui/Modifier;", "g", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ci1.s, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class RadioButtonAttributes {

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

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String value;

    public RadioButtonAttributes(@NotNull String label, String str, String str2, boolean z14, String str3, @NotNull Modifier modifier, String str4) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        this.label = label;
        this.suffix = str;
        this.description = str2;
        this.isEnabled = z14;
        this.contentDescription = str3;
        this.modifier = modifier;
        this.value = str4;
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
    public final String getSuffix() {
        return this.suffix;
    }

    /* renamed from: d, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* renamed from: e, reason: from getter */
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
        return Intrinsics.m123810e(this.label, radioButtonAttributes.label) && Intrinsics.m123810e(this.suffix, radioButtonAttributes.suffix) && Intrinsics.m123810e(this.description, radioButtonAttributes.description) && this.isEnabled == radioButtonAttributes.isEnabled && Intrinsics.m123810e(this.contentDescription, radioButtonAttributes.contentDescription) && Intrinsics.m123810e(this.modifier, radioButtonAttributes.modifier) && Intrinsics.m123810e(this.value, radioButtonAttributes.value);
    }

    public int hashCode() {
        int iHashCode = this.label.hashCode() * 31;
        String str = this.suffix;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.isEnabled)) * 31;
        String str3 = this.contentDescription;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.modifier.hashCode()) * 31;
        String str4 = this.value;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RadioButtonAttributes(label=" + this.label + ", suffix=" + this.suffix + ", description=" + this.description + ", isEnabled=" + this.isEnabled + ", contentDescription=" + this.contentDescription + ", modifier=" + this.modifier + ", value=" + this.value + ")";
    }

    public /* synthetic */ RadioButtonAttributes(String str, String str2, String str3, boolean z14, String str4, Modifier modifier, String str5, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? true : z14, (i14 & 16) != 0 ? null : str4, (i14 & 32) != 0 ? Modifier.INSTANCE : modifier, (i14 & 64) != 0 ? null : str5);
    }
}
