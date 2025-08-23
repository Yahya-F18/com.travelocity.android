package p268gk;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SmartFormSelectInputOption.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u0017\u0010\f¨\u0006\u001f"}, m122960d2 = {"Lgk/y1;", "Lma/m0;", "", PillElement.JSON_PROPERTY_LABEL, "", "selected", "value", "shortLabel", "__typename", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Ljava/lang/Boolean;", "b", "()Ljava/lang/Boolean;", PhoneLaunchActivity.TAG, "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gk.y1, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class SmartFormSelectInputOption implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Boolean selected;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String value;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String shortLabel;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    public SmartFormSelectInputOption(@NotNull String label, Boolean bool, @NotNull String value, @NotNull String shortLabel, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(shortLabel, "shortLabel");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.label = label;
        this.selected = bool;
        this.value = value;
        this.shortLabel = shortLabel;
        this.__typename = __typename;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: b, reason: from getter */
    public final Boolean getSelected() {
        return this.selected;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getShortLabel() {
        return this.shortLabel;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmartFormSelectInputOption)) {
            return false;
        }
        SmartFormSelectInputOption smartFormSelectInputOption = (SmartFormSelectInputOption) other;
        return Intrinsics.m123810e(this.label, smartFormSelectInputOption.label) && Intrinsics.m123810e(this.selected, smartFormSelectInputOption.selected) && Intrinsics.m123810e(this.value, smartFormSelectInputOption.value) && Intrinsics.m123810e(this.shortLabel, smartFormSelectInputOption.shortLabel) && Intrinsics.m123810e(this.__typename, smartFormSelectInputOption.__typename);
    }

    public int hashCode() {
        int iHashCode = this.label.hashCode() * 31;
        Boolean bool = this.selected;
        return ((((((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + this.value.hashCode()) * 31) + this.shortLabel.hashCode()) * 31) + this.__typename.hashCode();
    }

    @NotNull
    public String toString() {
        return "SmartFormSelectInputOption(label=" + this.label + ", selected=" + this.selected + ", value=" + this.value + ", shortLabel=" + this.shortLabel + ", __typename=" + this.__typename + ")";
    }
}
