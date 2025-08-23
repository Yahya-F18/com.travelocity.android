package com.expedia.bookings.apollographql.fragment;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FormTextInput.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0010\u0010\u0012\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0013J`\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b#\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b$\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010\u0013R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b'\u0010\u000eR\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b(\u0010\u0013¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/FormTextInput;", "Lma/m0;", "", "textLabel", "value", "placeholder", "egdsElementId", "", "inputRequired", "errorMessage", "readOnly", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Z", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Z)Lcom/expedia/bookings/apollographql/fragment/FormTextInput;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTextLabel", "getValue", "getPlaceholder", "getEgdsElementId", "Z", "getInputRequired", "getErrorMessage", "getReadOnly", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class FormTextInput implements InterfaceC46486m0 {
    private final String egdsElementId;
    private final String errorMessage;
    private final boolean inputRequired;
    private final String placeholder;
    private final boolean readOnly;
    private final String textLabel;
    private final String value;

    public FormTextInput(String str, String str2, String str3, String str4, boolean z14, String str5, boolean z15) {
        this.textLabel = str;
        this.value = str2;
        this.placeholder = str3;
        this.egdsElementId = str4;
        this.inputRequired = z14;
        this.errorMessage = str5;
        this.readOnly = z15;
    }

    public static /* synthetic */ FormTextInput copy$default(FormTextInput formTextInput, String str, String str2, String str3, String str4, boolean z14, String str5, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = formTextInput.textLabel;
        }
        if ((i14 & 2) != 0) {
            str2 = formTextInput.value;
        }
        if ((i14 & 4) != 0) {
            str3 = formTextInput.placeholder;
        }
        if ((i14 & 8) != 0) {
            str4 = formTextInput.egdsElementId;
        }
        if ((i14 & 16) != 0) {
            z14 = formTextInput.inputRequired;
        }
        if ((i14 & 32) != 0) {
            str5 = formTextInput.errorMessage;
        }
        if ((i14 & 64) != 0) {
            z15 = formTextInput.readOnly;
        }
        String str6 = str5;
        boolean z16 = z15;
        boolean z17 = z14;
        String str7 = str3;
        return formTextInput.copy(str, str2, str7, str4, z17, str6, z16);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTextLabel() {
        return this.textLabel;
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

    /* renamed from: component5, reason: from getter */
    public final boolean getInputRequired() {
        return this.inputRequired;
    }

    /* renamed from: component6, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getReadOnly() {
        return this.readOnly;
    }

    @NotNull
    public final FormTextInput copy(String textLabel, String value, String placeholder, String egdsElementId, boolean inputRequired, String errorMessage, boolean readOnly) {
        return new FormTextInput(textLabel, value, placeholder, egdsElementId, inputRequired, errorMessage, readOnly);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FormTextInput)) {
            return false;
        }
        FormTextInput formTextInput = (FormTextInput) other;
        return Intrinsics.m123810e(this.textLabel, formTextInput.textLabel) && Intrinsics.m123810e(this.value, formTextInput.value) && Intrinsics.m123810e(this.placeholder, formTextInput.placeholder) && Intrinsics.m123810e(this.egdsElementId, formTextInput.egdsElementId) && this.inputRequired == formTextInput.inputRequired && Intrinsics.m123810e(this.errorMessage, formTextInput.errorMessage) && this.readOnly == formTextInput.readOnly;
    }

    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final boolean getInputRequired() {
        return this.inputRequired;
    }

    public final String getPlaceholder() {
        return this.placeholder;
    }

    public final boolean getReadOnly() {
        return this.readOnly;
    }

    public final String getTextLabel() {
        return this.textLabel;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        String str = this.textLabel;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.value;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.placeholder;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.egdsElementId;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.inputRequired)) * 31;
        String str5 = this.errorMessage;
        return ((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + Boolean.hashCode(this.readOnly);
    }

    @NotNull
    public String toString() {
        return "FormTextInput(textLabel=" + this.textLabel + ", value=" + this.value + ", placeholder=" + this.placeholder + ", egdsElementId=" + this.egdsElementId + ", inputRequired=" + this.inputRequired + ", errorMessage=" + this.errorMessage + ", readOnly=" + this.readOnly + ")";
    }
}
