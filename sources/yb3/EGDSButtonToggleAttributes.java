package yb3;

import androidx.compose.p019ui.Modifier;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSButtonToggleAttributes.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b!\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b\"\u0010\u0014R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010#\u001a\u0004\b\u001c\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u001b\u001a\u0004\b*\u0010\u0014R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\u001d\u001a\u0004\b,\u0010\u001fR)\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b \u0010/¨\u00060"}, m122960d2 = {"Lyb3/a;", "", "", PillElement.JSON_PROPERTY_LABEL, "", "stacked", "selected", "subtext", "Landroidx/compose/ui/Modifier;", "modifier", "", IconElement.JSON_PROPERTY_ICON, "iconContentDescription", "enabled", "Lkotlin/Function2;", "", "onClick", "<init>", "(Ljava/lang/String;ZZLjava/lang/String;Landroidx/compose/ui/Modifier;Ljava/lang/Integer;Ljava/lang/String;ZLkotlin/jvm/functions/Function2;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Z", "e", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "getSubtext", "Landroidx/compose/ui/Modifier;", "()Landroidx/compose/ui/Modifier;", PhoneLaunchActivity.TAG, "Ljava/lang/Integer;", "getIcon", "()Ljava/lang/Integer;", "g", "getIconContentDescription", "h", "getEnabled", "i", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: yb3.a, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSButtonToggleAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean stacked;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean selected;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String subtext;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Modifier modifier;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Integer icon;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String iconContentDescription;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean enabled;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function2<Boolean, String, Unit> onClick;

    /* JADX WARN: Multi-variable type inference failed */
    public EGDSButtonToggleAttributes(@NotNull String label, boolean z14, boolean z15, String str, @NotNull Modifier modifier, Integer num, String str2, boolean z16, @NotNull Function2<? super Boolean, ? super String, Unit> onClick) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.label = label;
        this.stacked = z14;
        this.selected = z15;
        this.subtext = str;
        this.modifier = modifier;
        this.icon = num;
        this.iconContentDescription = str2;
        this.enabled = z16;
        this.onClick = onClick;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Modifier getModifier() {
        return this.modifier;
    }

    @NotNull
    /* renamed from: c */
    public final Function2<Boolean, String, Unit> m267810c() {
        return this.onClick;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getStacked() {
        return this.stacked;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSButtonToggleAttributes)) {
            return false;
        }
        EGDSButtonToggleAttributes eGDSButtonToggleAttributes = (EGDSButtonToggleAttributes) other;
        return Intrinsics.m123810e(this.label, eGDSButtonToggleAttributes.label) && this.stacked == eGDSButtonToggleAttributes.stacked && this.selected == eGDSButtonToggleAttributes.selected && Intrinsics.m123810e(this.subtext, eGDSButtonToggleAttributes.subtext) && Intrinsics.m123810e(this.modifier, eGDSButtonToggleAttributes.modifier) && Intrinsics.m123810e(this.icon, eGDSButtonToggleAttributes.icon) && Intrinsics.m123810e(this.iconContentDescription, eGDSButtonToggleAttributes.iconContentDescription) && this.enabled == eGDSButtonToggleAttributes.enabled && Intrinsics.m123810e(this.onClick, eGDSButtonToggleAttributes.onClick);
    }

    public int hashCode() {
        int iHashCode = ((((this.label.hashCode() * 31) + Boolean.hashCode(this.stacked)) * 31) + Boolean.hashCode(this.selected)) * 31;
        String str = this.subtext;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.modifier.hashCode()) * 31;
        Integer num = this.icon;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.iconContentDescription;
        return ((((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.enabled)) * 31) + this.onClick.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSButtonToggleAttributes(label=" + this.label + ", stacked=" + this.stacked + ", selected=" + this.selected + ", subtext=" + this.subtext + ", modifier=" + this.modifier + ", icon=" + this.icon + ", iconContentDescription=" + this.iconContentDescription + ", enabled=" + this.enabled + ", onClick=" + this.onClick + ")";
    }

    public /* synthetic */ EGDSButtonToggleAttributes(String str, boolean z14, boolean z15, String str2, Modifier modifier, Integer num, String str3, boolean z16, Function2 function2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z14, z15, (i14 & 8) != 0 ? null : str2, (i14 & 16) != 0 ? Modifier.INSTANCE : modifier, (i14 & 32) != 0 ? null : num, (i14 & 64) != 0 ? null : str3, (i14 & 128) != 0 ? true : z16, function2);
    }
}
