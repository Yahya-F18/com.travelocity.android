package com.expedia.bookings.data.sdui.profile;

import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIProfileTextField.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/profile/SDUIProfileTextField;", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", PillElement.JSON_PROPERTY_LABEL, "", "value", "placeholder", "egdsElementId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getValue", "getPlaceholder", "getEgdsElementId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SDUIProfileTextField implements SDUIElement {
    private final String egdsElementId;
    private final String label;
    private final String placeholder;
    private final String value;

    public SDUIProfileTextField(String str, String str2, String str3, String str4) {
        this.label = str;
        this.value = str2;
        this.placeholder = str3;
        this.egdsElementId = str4;
    }

    public static /* synthetic */ SDUIProfileTextField copy$default(SDUIProfileTextField sDUIProfileTextField, String str, String str2, String str3, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUIProfileTextField.label;
        }
        if ((i14 & 2) != 0) {
            str2 = sDUIProfileTextField.value;
        }
        if ((i14 & 4) != 0) {
            str3 = sDUIProfileTextField.placeholder;
        }
        if ((i14 & 8) != 0) {
            str4 = sDUIProfileTextField.egdsElementId;
        }
        return sDUIProfileTextField.copy(str, str2, str3, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPlaceholder() {
        return this.placeholder;
    }

    /* renamed from: component4, reason: from getter */
    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    @NotNull
    public final SDUIProfileTextField copy(String label, String value, String placeholder, String egdsElementId) {
        return new SDUIProfileTextField(label, value, placeholder, egdsElementId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIProfileTextField)) {
            return false;
        }
        SDUIProfileTextField sDUIProfileTextField = (SDUIProfileTextField) other;
        return Intrinsics.m123810e(this.label, sDUIProfileTextField.label) && Intrinsics.m123810e(this.value, sDUIProfileTextField.value) && Intrinsics.m123810e(this.placeholder, sDUIProfileTextField.placeholder) && Intrinsics.m123810e(this.egdsElementId, sDUIProfileTextField.egdsElementId);
    }

    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getPlaceholder() {
        return this.placeholder;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        String str = this.label;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.value;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.placeholder;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.egdsElementId;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUIProfileTextField(label=" + this.label + ", value=" + this.value + ", placeholder=" + this.placeholder + ", egdsElementId=" + this.egdsElementId + ")";
    }
}
