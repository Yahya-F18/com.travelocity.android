package jp1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p689w1.EnumC78664a;

/* compiled from: SmartFormCheckboxGroupField.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, m122960d2 = {"Ljp1/a;", "", "", "value", "Ln0/i1;", "Lw1/a;", "state", PillElement.JSON_PROPERTY_LABEL, "<init>", "(Ljava/lang/String;Ln0/i1;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ln0/i1;", "()Ln0/i1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getLabel", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jp1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class SmartFormCheckboxFieldAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String value;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC53449i1<EnumC78664a> state;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    public SmartFormCheckboxFieldAttributes(@NotNull String value, @NotNull InterfaceC53449i1<EnumC78664a> state, @NotNull String label) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(label, "label");
        this.value = value;
        this.state = state;
        this.label = label;
    }

    @NotNull
    /* renamed from: a */
    public final InterfaceC53449i1<EnumC78664a> m112926a() {
        return this.state;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmartFormCheckboxFieldAttributes)) {
            return false;
        }
        SmartFormCheckboxFieldAttributes smartFormCheckboxFieldAttributes = (SmartFormCheckboxFieldAttributes) other;
        return Intrinsics.m123810e(this.value, smartFormCheckboxFieldAttributes.value) && Intrinsics.m123810e(this.state, smartFormCheckboxFieldAttributes.state) && Intrinsics.m123810e(this.label, smartFormCheckboxFieldAttributes.label);
    }

    public int hashCode() {
        return (((this.value.hashCode() * 31) + this.state.hashCode()) * 31) + this.label.hashCode();
    }

    @NotNull
    public String toString() {
        return "SmartFormCheckboxFieldAttributes(value=" + this.value + ", state=" + this.state + ", label=" + this.label + ")";
    }
}
