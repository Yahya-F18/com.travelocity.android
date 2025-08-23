package com.expedia.bookings.apollographql.fragment;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FormPhoneNumberInput.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000eJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000eJ`\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b#\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b&\u0010\u0012R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b'\u0010\u000eR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b(\u0010\u000e¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/FormPhoneNumberInput;", "Lma/m0;", "", "phoneLabel", "value", "placeholder", "", "phoneRequired", "hasError", "errorMessage", "egdsElementId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Z", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/apollographql/fragment/FormPhoneNumberInput;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPhoneLabel", "getValue", "getPlaceholder", "Z", "getPhoneRequired", "getHasError", "getErrorMessage", "getEgdsElementId", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class FormPhoneNumberInput implements InterfaceC46486m0 {
    private final String egdsElementId;
    private final String errorMessage;
    private final boolean hasError;
    private final String phoneLabel;
    private final boolean phoneRequired;
    private final String placeholder;
    private final String value;

    public FormPhoneNumberInput(String str, String str2, String str3, boolean z14, boolean z15, String str4, String str5) {
        this.phoneLabel = str;
        this.value = str2;
        this.placeholder = str3;
        this.phoneRequired = z14;
        this.hasError = z15;
        this.errorMessage = str4;
        this.egdsElementId = str5;
    }

    public static /* synthetic */ FormPhoneNumberInput copy$default(FormPhoneNumberInput formPhoneNumberInput, String str, String str2, String str3, boolean z14, boolean z15, String str4, String str5, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = formPhoneNumberInput.phoneLabel;
        }
        if ((i14 & 2) != 0) {
            str2 = formPhoneNumberInput.value;
        }
        if ((i14 & 4) != 0) {
            str3 = formPhoneNumberInput.placeholder;
        }
        if ((i14 & 8) != 0) {
            z14 = formPhoneNumberInput.phoneRequired;
        }
        if ((i14 & 16) != 0) {
            z15 = formPhoneNumberInput.hasError;
        }
        if ((i14 & 32) != 0) {
            str4 = formPhoneNumberInput.errorMessage;
        }
        if ((i14 & 64) != 0) {
            str5 = formPhoneNumberInput.egdsElementId;
        }
        String str6 = str4;
        String str7 = str5;
        boolean z16 = z15;
        String str8 = str3;
        return formPhoneNumberInput.copy(str, str2, str8, z14, z16, str6, str7);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPhoneLabel() {
        return this.phoneLabel;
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
    public final boolean getPhoneRequired() {
        return this.phoneRequired;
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
    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    @NotNull
    public final FormPhoneNumberInput copy(String phoneLabel, String value, String placeholder, boolean phoneRequired, boolean hasError, String errorMessage, String egdsElementId) {
        return new FormPhoneNumberInput(phoneLabel, value, placeholder, phoneRequired, hasError, errorMessage, egdsElementId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FormPhoneNumberInput)) {
            return false;
        }
        FormPhoneNumberInput formPhoneNumberInput = (FormPhoneNumberInput) other;
        return Intrinsics.m123810e(this.phoneLabel, formPhoneNumberInput.phoneLabel) && Intrinsics.m123810e(this.value, formPhoneNumberInput.value) && Intrinsics.m123810e(this.placeholder, formPhoneNumberInput.placeholder) && this.phoneRequired == formPhoneNumberInput.phoneRequired && this.hasError == formPhoneNumberInput.hasError && Intrinsics.m123810e(this.errorMessage, formPhoneNumberInput.errorMessage) && Intrinsics.m123810e(this.egdsElementId, formPhoneNumberInput.egdsElementId);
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

    public final String getPhoneLabel() {
        return this.phoneLabel;
    }

    public final boolean getPhoneRequired() {
        return this.phoneRequired;
    }

    public final String getPlaceholder() {
        return this.placeholder;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        String str = this.phoneLabel;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.value;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.placeholder;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.phoneRequired)) * 31) + Boolean.hashCode(this.hasError)) * 31;
        String str4 = this.errorMessage;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.egdsElementId;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FormPhoneNumberInput(phoneLabel=" + this.phoneLabel + ", value=" + this.value + ", placeholder=" + this.placeholder + ", phoneRequired=" + this.phoneRequired + ", hasError=" + this.hasError + ", errorMessage=" + this.errorMessage + ", egdsElementId=" + this.egdsElementId + ")";
    }
}
