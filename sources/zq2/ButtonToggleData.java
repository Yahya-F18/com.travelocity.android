package zq2;

import androidx.compose.p019ui.Modifier;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ButtonToggleGroupWithDynamicColumns.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001c\b\u0081\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001c\u0010\u0013R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0019\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#R\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b$\u0010#R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010&\u001a\u0004\b\u001d\u0010'R)\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b\"\u0010(\u001a\u0004\b \u0010)¨\u0006*"}, m122960d2 = {"Lzq2/a;", "", "", PillElement.JSON_PROPERTY_LABEL, "subtext", "", IconElement.JSON_PROPERTY_ICON, "", "isEnabled", "stacked", "selectedState", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function2;", "", "onClick", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ZZZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "d", "Z", "h", "()Z", "e", PhoneLaunchActivity.TAG, "Landroidx/compose/ui/Modifier;", "()Landroidx/compose/ui/Modifier;", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zq2.a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ButtonToggleData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String subtext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Integer icon;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean isEnabled;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean stacked;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean selectedState;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Modifier modifier;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function2<Boolean, String, Unit> onClick;

    /* JADX WARN: Multi-variable type inference failed */
    public ButtonToggleData(@NotNull String label, String str, Integer num, boolean z14, boolean z15, boolean z16, @NotNull Modifier modifier, @NotNull Function2<? super Boolean, ? super String, Unit> onClick) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.label = label;
        this.subtext = str;
        this.icon = num;
        this.isEnabled = z14;
        this.stacked = z15;
        this.selectedState = z16;
        this.modifier = modifier;
        this.onClick = onClick;
    }

    /* renamed from: a, reason: from getter */
    public final Integer getIcon() {
        return this.icon;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Modifier getModifier() {
        return this.modifier;
    }

    @NotNull
    /* renamed from: d */
    public final Function2<Boolean, String, Unit> m277859d() {
        return this.onClick;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getSelectedState() {
        return this.selectedState;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ButtonToggleData)) {
            return false;
        }
        ButtonToggleData buttonToggleData = (ButtonToggleData) other;
        return Intrinsics.m123810e(this.label, buttonToggleData.label) && Intrinsics.m123810e(this.subtext, buttonToggleData.subtext) && Intrinsics.m123810e(this.icon, buttonToggleData.icon) && this.isEnabled == buttonToggleData.isEnabled && this.stacked == buttonToggleData.stacked && this.selectedState == buttonToggleData.selectedState && Intrinsics.m123810e(this.modifier, buttonToggleData.modifier) && Intrinsics.m123810e(this.onClick, buttonToggleData.onClick);
    }

    /* renamed from: f, reason: from getter */
    public final boolean getStacked() {
        return this.stacked;
    }

    /* renamed from: g, reason: from getter */
    public final String getSubtext() {
        return this.subtext;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    public int hashCode() {
        int iHashCode = this.label.hashCode() * 31;
        String str = this.subtext;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.icon;
        return ((((((((((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31) + Boolean.hashCode(this.isEnabled)) * 31) + Boolean.hashCode(this.stacked)) * 31) + Boolean.hashCode(this.selectedState)) * 31) + this.modifier.hashCode()) * 31) + this.onClick.hashCode();
    }

    @NotNull
    public String toString() {
        return "ButtonToggleData(label=" + this.label + ", subtext=" + this.subtext + ", icon=" + this.icon + ", isEnabled=" + this.isEnabled + ", stacked=" + this.stacked + ", selectedState=" + this.selectedState + ", modifier=" + this.modifier + ", onClick=" + this.onClick + ")";
    }
}
