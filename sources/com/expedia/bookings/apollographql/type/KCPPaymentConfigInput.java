package com.expedia.bookings.apollographql.type;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: KCPPaymentConfigInput.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0018\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0018\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0018\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJj\u0010\u0011\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001e\u0010\fR\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001f\u0010\fR\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b \u0010\fR\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b!\u0010\f¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/KCPPaymentConfigInput;", "", "Lma/w0;", "", "encodedData", "encodedInfo", "resultCode", "resultMessage", "transactionCode", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "component1", "()Lma/w0;", "component2", "component3", "component4", "component5", "copy", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)Lcom/expedia/bookings/apollographql/type/KCPPaymentConfigInput;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lma/w0;", "getEncodedData", "getEncodedInfo", "getResultCode", "getResultMessage", "getTransactionCode", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class KCPPaymentConfigInput {

    @NotNull
    private final AbstractC46506w0<String> encodedData;

    @NotNull
    private final AbstractC46506w0<String> encodedInfo;

    @NotNull
    private final AbstractC46506w0<String> resultCode;

    @NotNull
    private final AbstractC46506w0<String> resultMessage;

    @NotNull
    private final AbstractC46506w0<String> transactionCode;

    public KCPPaymentConfigInput() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ KCPPaymentConfigInput copy$default(KCPPaymentConfigInput kCPPaymentConfigInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC46506w0 = kCPPaymentConfigInput.encodedData;
        }
        if ((i14 & 2) != 0) {
            abstractC46506w02 = kCPPaymentConfigInput.encodedInfo;
        }
        if ((i14 & 4) != 0) {
            abstractC46506w03 = kCPPaymentConfigInput.resultCode;
        }
        if ((i14 & 8) != 0) {
            abstractC46506w04 = kCPPaymentConfigInput.resultMessage;
        }
        if ((i14 & 16) != 0) {
            abstractC46506w05 = kCPPaymentConfigInput.transactionCode;
        }
        AbstractC46506w0 abstractC46506w06 = abstractC46506w05;
        AbstractC46506w0 abstractC46506w07 = abstractC46506w03;
        return kCPPaymentConfigInput.copy(abstractC46506w0, abstractC46506w02, abstractC46506w07, abstractC46506w04, abstractC46506w06);
    }

    @NotNull
    public final AbstractC46506w0<String> component1() {
        return this.encodedData;
    }

    @NotNull
    public final AbstractC46506w0<String> component2() {
        return this.encodedInfo;
    }

    @NotNull
    public final AbstractC46506w0<String> component3() {
        return this.resultCode;
    }

    @NotNull
    public final AbstractC46506w0<String> component4() {
        return this.resultMessage;
    }

    @NotNull
    public final AbstractC46506w0<String> component5() {
        return this.transactionCode;
    }

    @NotNull
    public final KCPPaymentConfigInput copy(@NotNull AbstractC46506w0<String> encodedData, @NotNull AbstractC46506w0<String> encodedInfo, @NotNull AbstractC46506w0<String> resultCode, @NotNull AbstractC46506w0<String> resultMessage, @NotNull AbstractC46506w0<String> transactionCode) {
        Intrinsics.checkNotNullParameter(encodedData, "encodedData");
        Intrinsics.checkNotNullParameter(encodedInfo, "encodedInfo");
        Intrinsics.checkNotNullParameter(resultCode, "resultCode");
        Intrinsics.checkNotNullParameter(resultMessage, "resultMessage");
        Intrinsics.checkNotNullParameter(transactionCode, "transactionCode");
        return new KCPPaymentConfigInput(encodedData, encodedInfo, resultCode, resultMessage, transactionCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KCPPaymentConfigInput)) {
            return false;
        }
        KCPPaymentConfigInput kCPPaymentConfigInput = (KCPPaymentConfigInput) other;
        return Intrinsics.m123810e(this.encodedData, kCPPaymentConfigInput.encodedData) && Intrinsics.m123810e(this.encodedInfo, kCPPaymentConfigInput.encodedInfo) && Intrinsics.m123810e(this.resultCode, kCPPaymentConfigInput.resultCode) && Intrinsics.m123810e(this.resultMessage, kCPPaymentConfigInput.resultMessage) && Intrinsics.m123810e(this.transactionCode, kCPPaymentConfigInput.transactionCode);
    }

    @NotNull
    public final AbstractC46506w0<String> getEncodedData() {
        return this.encodedData;
    }

    @NotNull
    public final AbstractC46506w0<String> getEncodedInfo() {
        return this.encodedInfo;
    }

    @NotNull
    public final AbstractC46506w0<String> getResultCode() {
        return this.resultCode;
    }

    @NotNull
    public final AbstractC46506w0<String> getResultMessage() {
        return this.resultMessage;
    }

    @NotNull
    public final AbstractC46506w0<String> getTransactionCode() {
        return this.transactionCode;
    }

    public int hashCode() {
        return (((((((this.encodedData.hashCode() * 31) + this.encodedInfo.hashCode()) * 31) + this.resultCode.hashCode()) * 31) + this.resultMessage.hashCode()) * 31) + this.transactionCode.hashCode();
    }

    @NotNull
    public String toString() {
        return "KCPPaymentConfigInput(encodedData=" + this.encodedData + ", encodedInfo=" + this.encodedInfo + ", resultCode=" + this.resultCode + ", resultMessage=" + this.resultMessage + ", transactionCode=" + this.transactionCode + ")";
    }

    public KCPPaymentConfigInput(@NotNull AbstractC46506w0<String> encodedData, @NotNull AbstractC46506w0<String> encodedInfo, @NotNull AbstractC46506w0<String> resultCode, @NotNull AbstractC46506w0<String> resultMessage, @NotNull AbstractC46506w0<String> transactionCode) {
        Intrinsics.checkNotNullParameter(encodedData, "encodedData");
        Intrinsics.checkNotNullParameter(encodedInfo, "encodedInfo");
        Intrinsics.checkNotNullParameter(resultCode, "resultCode");
        Intrinsics.checkNotNullParameter(resultMessage, "resultMessage");
        Intrinsics.checkNotNullParameter(transactionCode, "transactionCode");
        this.encodedData = encodedData;
        this.encodedInfo = encodedInfo;
        this.resultCode = resultCode;
        this.resultMessage = resultMessage;
        this.transactionCode = transactionCode;
    }

    public /* synthetic */ KCPPaymentConfigInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05);
    }
}
