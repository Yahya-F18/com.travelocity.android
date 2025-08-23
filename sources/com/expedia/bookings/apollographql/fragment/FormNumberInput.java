package com.expedia.bookings.apollographql.fragment;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FormNumberInput.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000fJ\u0010\u0010\u0016\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0013J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u000fJj\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\n\u001a\u00020\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000fJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b%\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b\u0007\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b'\u0010\u0013R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b(\u0010\u000fR\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010&\u001a\u0004\b)\u0010\u0013R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\"\u001a\u0004\b*\u0010\u000f¨\u0006+"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/FormNumberInput;", "Lma/m0;", "", "numberLabel", "value", "placeholder", "", "isRequired", "hasError", "errorMessage", "readOnly", "egdsElementId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;ZLjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Z", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;ZLjava/lang/String;)Lcom/expedia/bookings/apollographql/fragment/FormNumberInput;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getNumberLabel", "getValue", "getPlaceholder", "Z", "getHasError", "getErrorMessage", "getReadOnly", "getEgdsElementId", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class FormNumberInput implements InterfaceC46486m0 {
    private final String egdsElementId;
    private final String errorMessage;
    private final boolean hasError;
    private final boolean isRequired;
    private final String numberLabel;
    private final String placeholder;
    private final boolean readOnly;
    private final String value;

    public FormNumberInput(String str, String str2, String str3, boolean z14, boolean z15, String str4, boolean z16, String str5) {
        this.numberLabel = str;
        this.value = str2;
        this.placeholder = str3;
        this.isRequired = z14;
        this.hasError = z15;
        this.errorMessage = str4;
        this.readOnly = z16;
        this.egdsElementId = str5;
    }

    public static /* synthetic */ FormNumberInput copy$default(FormNumberInput formNumberInput, String str, String str2, String str3, boolean z14, boolean z15, String str4, boolean z16, String str5, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = formNumberInput.numberLabel;
        }
        if ((i14 & 2) != 0) {
            str2 = formNumberInput.value;
        }
        if ((i14 & 4) != 0) {
            str3 = formNumberInput.placeholder;
        }
        if ((i14 & 8) != 0) {
            z14 = formNumberInput.isRequired;
        }
        if ((i14 & 16) != 0) {
            z15 = formNumberInput.hasError;
        }
        if ((i14 & 32) != 0) {
            str4 = formNumberInput.errorMessage;
        }
        if ((i14 & 64) != 0) {
            z16 = formNumberInput.readOnly;
        }
        if ((i14 & 128) != 0) {
            str5 = formNumberInput.egdsElementId;
        }
        boolean z17 = z16;
        String str6 = str5;
        boolean z18 = z15;
        String str7 = str4;
        return formNumberInput.copy(str, str2, str3, z14, z18, str7, z17, str6);
    }

    /* renamed from: component1, reason: from getter */
    public final String getNumberLabel() {
        return this.numberLabel;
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
    public final boolean getIsRequired() {
        return this.isRequired;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getHasError() {
        return this.hasError;
    }

    /* renamed from: component6, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getReadOnly() {
        return this.readOnly;
    }

    /* renamed from: component8, reason: from getter */
    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    @NotNull
    public final FormNumberInput copy(String numberLabel, String value, String placeholder, boolean isRequired, boolean hasError, String errorMessage, boolean readOnly, String egdsElementId) {
        return new FormNumberInput(numberLabel, value, placeholder, isRequired, hasError, errorMessage, readOnly, egdsElementId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FormNumberInput)) {
            return false;
        }
        FormNumberInput formNumberInput = (FormNumberInput) other;
        return Intrinsics.m123810e(this.numberLabel, formNumberInput.numberLabel) && Intrinsics.m123810e(this.value, formNumberInput.value) && Intrinsics.m123810e(this.placeholder, formNumberInput.placeholder) && this.isRequired == formNumberInput.isRequired && this.hasError == formNumberInput.hasError && Intrinsics.m123810e(this.errorMessage, formNumberInput.errorMessage) && this.readOnly == formNumberInput.readOnly && Intrinsics.m123810e(this.egdsElementId, formNumberInput.egdsElementId);
    }

    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final boolean getHasError() {
        return this.hasError;
    }

    public final String getNumberLabel() {
        return this.numberLabel;
    }

    public final String getPlaceholder() {
        return this.placeholder;
    }

    public final boolean getReadOnly() {
        return this.readOnly;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        String str = this.numberLabel;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.value;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.placeholder;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.isRequired)) * 31) + Boolean.hashCode(this.hasError)) * 31;
        String str4 = this.errorMessage;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.readOnly)) * 31;
        String str5 = this.egdsElementId;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final boolean isRequired() {
        return this.isRequired;
    }

    @NotNull
    public String toString() {
        return "FormNumberInput(numberLabel=" + this.numberLabel + ", value=" + this.value + ", placeholder=" + this.placeholder + ", isRequired=" + this.isRequired + ", hasError=" + this.hasError + ", errorMessage=" + this.errorMessage + ", readOnly=" + this.readOnly + ", egdsElementId=" + this.egdsElementId + ")";
    }
}
