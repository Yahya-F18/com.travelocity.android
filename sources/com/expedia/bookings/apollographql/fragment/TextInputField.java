package com.expedia.bookings.apollographql.fragment;

import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TextInputField.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0010\u0010\u0014\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u000eJ`\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000eJ\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b#\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b$\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010\u0012R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b'\u0010\u000eR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010(\u001a\u0004\b)\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b*\u0010\u000e¨\u0006+"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/TextInputField;", "Lma/m0;", "", "egdsElementId", PillElement.JSON_PROPERTY_LABEL, "value", "", "required", "errorMessage", "readOnly", "placeholder", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;ZLjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/lang/Boolean;", "component5", "component6", "()Z", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;ZLjava/lang/String;)Lcom/expedia/bookings/apollographql/fragment/TextInputField;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEgdsElementId", "getLabel", "getValue", "Ljava/lang/Boolean;", "getRequired", "getErrorMessage", "Z", "getReadOnly", "getPlaceholder", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TextInputField implements InterfaceC46486m0 {
    private final String egdsElementId;
    private final String errorMessage;

    @NotNull
    private final String label;
    private final String placeholder;
    private final boolean readOnly;
    private final Boolean required;
    private final String value;

    public TextInputField(String str, @NotNull String label, String str2, Boolean bool, String str3, boolean z14, String str4) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.egdsElementId = str;
        this.label = label;
        this.value = str2;
        this.required = bool;
        this.errorMessage = str3;
        this.readOnly = z14;
        this.placeholder = str4;
    }

    public static /* synthetic */ TextInputField copy$default(TextInputField textInputField, String str, String str2, String str3, Boolean bool, String str4, boolean z14, String str5, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = textInputField.egdsElementId;
        }
        if ((i14 & 2) != 0) {
            str2 = textInputField.label;
        }
        if ((i14 & 4) != 0) {
            str3 = textInputField.value;
        }
        if ((i14 & 8) != 0) {
            bool = textInputField.required;
        }
        if ((i14 & 16) != 0) {
            str4 = textInputField.errorMessage;
        }
        if ((i14 & 32) != 0) {
            z14 = textInputField.readOnly;
        }
        if ((i14 & 64) != 0) {
            str5 = textInputField.placeholder;
        }
        boolean z15 = z14;
        String str6 = str5;
        String str7 = str4;
        String str8 = str3;
        return textInputField.copy(str, str2, str8, bool, str7, z15, str6);
    }

    /* renamed from: component1, reason: from getter */
    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component3, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* renamed from: component4, reason: from getter */
    public final Boolean getRequired() {
        return this.required;
    }

    /* renamed from: component5, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getReadOnly() {
        return this.readOnly;
    }

    /* renamed from: component7, reason: from getter */
    public final String getPlaceholder() {
        return this.placeholder;
    }

    @NotNull
    public final TextInputField copy(String egdsElementId, @NotNull String label, String value, Boolean required, String errorMessage, boolean readOnly, String placeholder) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new TextInputField(egdsElementId, label, value, required, errorMessage, readOnly, placeholder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextInputField)) {
            return false;
        }
        TextInputField textInputField = (TextInputField) other;
        return Intrinsics.m123810e(this.egdsElementId, textInputField.egdsElementId) && Intrinsics.m123810e(this.label, textInputField.label) && Intrinsics.m123810e(this.value, textInputField.value) && Intrinsics.m123810e(this.required, textInputField.required) && Intrinsics.m123810e(this.errorMessage, textInputField.errorMessage) && this.readOnly == textInputField.readOnly && Intrinsics.m123810e(this.placeholder, textInputField.placeholder);
    }

    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }

    public final String getPlaceholder() {
        return this.placeholder;
    }

    public final boolean getReadOnly() {
        return this.readOnly;
    }

    public final Boolean getRequired() {
        return this.required;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        String str = this.egdsElementId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.label.hashCode()) * 31;
        String str2 = this.value;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.required;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.errorMessage;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.readOnly)) * 31;
        String str4 = this.placeholder;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TextInputField(egdsElementId=" + this.egdsElementId + ", label=" + this.label + ", value=" + this.value + ", required=" + this.required + ", errorMessage=" + this.errorMessage + ", readOnly=" + this.readOnly + ", placeholder=" + this.placeholder + ")";
    }
}
