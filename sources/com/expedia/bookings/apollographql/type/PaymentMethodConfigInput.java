package com.expedia.bookings.apollographql.type;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentMethodConfigInput.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0002¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0018\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0018\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0018\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJj\u0010\u0014\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00022\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b \u0010\u000fR\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b!\u0010\u000fR\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b\"\u0010\u000fR\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b#\u0010\u000fR\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b$\u0010\u000f¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/PaymentMethodConfigInput;", "", "Lma/w0;", "Lcom/expedia/bookings/apollographql/type/AdyenPaymentConfigInput;", "adyenConfiguration", "Lcom/expedia/bookings/apollographql/type/KCPPaymentConfigInput;", "kcpPaymentConfig", "", "paymentMethod", "paymentSubMethod", "Lcom/expedia/bookings/apollographql/type/PaypalPaymentConfigInput;", "paypalConfiguration", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "component1", "()Lma/w0;", "component2", "component3", "component4", "component5", "copy", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)Lcom/expedia/bookings/apollographql/type/PaymentMethodConfigInput;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lma/w0;", "getAdyenConfiguration", "getKcpPaymentConfig", "getPaymentMethod", "getPaymentSubMethod", "getPaypalConfiguration", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PaymentMethodConfigInput {

    @NotNull
    private final AbstractC46506w0<AdyenPaymentConfigInput> adyenConfiguration;

    @NotNull
    private final AbstractC46506w0<KCPPaymentConfigInput> kcpPaymentConfig;

    @NotNull
    private final AbstractC46506w0<String> paymentMethod;

    @NotNull
    private final AbstractC46506w0<String> paymentSubMethod;

    @NotNull
    private final AbstractC46506w0<PaypalPaymentConfigInput> paypalConfiguration;

    public PaymentMethodConfigInput() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ PaymentMethodConfigInput copy$default(PaymentMethodConfigInput paymentMethodConfigInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC46506w0 = paymentMethodConfigInput.adyenConfiguration;
        }
        if ((i14 & 2) != 0) {
            abstractC46506w02 = paymentMethodConfigInput.kcpPaymentConfig;
        }
        if ((i14 & 4) != 0) {
            abstractC46506w03 = paymentMethodConfigInput.paymentMethod;
        }
        if ((i14 & 8) != 0) {
            abstractC46506w04 = paymentMethodConfigInput.paymentSubMethod;
        }
        if ((i14 & 16) != 0) {
            abstractC46506w05 = paymentMethodConfigInput.paypalConfiguration;
        }
        AbstractC46506w0 abstractC46506w06 = abstractC46506w05;
        AbstractC46506w0 abstractC46506w07 = abstractC46506w03;
        return paymentMethodConfigInput.copy(abstractC46506w0, abstractC46506w02, abstractC46506w07, abstractC46506w04, abstractC46506w06);
    }

    @NotNull
    public final AbstractC46506w0<AdyenPaymentConfigInput> component1() {
        return this.adyenConfiguration;
    }

    @NotNull
    public final AbstractC46506w0<KCPPaymentConfigInput> component2() {
        return this.kcpPaymentConfig;
    }

    @NotNull
    public final AbstractC46506w0<String> component3() {
        return this.paymentMethod;
    }

    @NotNull
    public final AbstractC46506w0<String> component4() {
        return this.paymentSubMethod;
    }

    @NotNull
    public final AbstractC46506w0<PaypalPaymentConfigInput> component5() {
        return this.paypalConfiguration;
    }

    @NotNull
    public final PaymentMethodConfigInput copy(@NotNull AbstractC46506w0<AdyenPaymentConfigInput> adyenConfiguration, @NotNull AbstractC46506w0<KCPPaymentConfigInput> kcpPaymentConfig, @NotNull AbstractC46506w0<String> paymentMethod, @NotNull AbstractC46506w0<String> paymentSubMethod, @NotNull AbstractC46506w0<PaypalPaymentConfigInput> paypalConfiguration) {
        Intrinsics.checkNotNullParameter(adyenConfiguration, "adyenConfiguration");
        Intrinsics.checkNotNullParameter(kcpPaymentConfig, "kcpPaymentConfig");
        Intrinsics.checkNotNullParameter(paymentMethod, "paymentMethod");
        Intrinsics.checkNotNullParameter(paymentSubMethod, "paymentSubMethod");
        Intrinsics.checkNotNullParameter(paypalConfiguration, "paypalConfiguration");
        return new PaymentMethodConfigInput(adyenConfiguration, kcpPaymentConfig, paymentMethod, paymentSubMethod, paypalConfiguration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentMethodConfigInput)) {
            return false;
        }
        PaymentMethodConfigInput paymentMethodConfigInput = (PaymentMethodConfigInput) other;
        return Intrinsics.m123810e(this.adyenConfiguration, paymentMethodConfigInput.adyenConfiguration) && Intrinsics.m123810e(this.kcpPaymentConfig, paymentMethodConfigInput.kcpPaymentConfig) && Intrinsics.m123810e(this.paymentMethod, paymentMethodConfigInput.paymentMethod) && Intrinsics.m123810e(this.paymentSubMethod, paymentMethodConfigInput.paymentSubMethod) && Intrinsics.m123810e(this.paypalConfiguration, paymentMethodConfigInput.paypalConfiguration);
    }

    @NotNull
    public final AbstractC46506w0<AdyenPaymentConfigInput> getAdyenConfiguration() {
        return this.adyenConfiguration;
    }

    @NotNull
    public final AbstractC46506w0<KCPPaymentConfigInput> getKcpPaymentConfig() {
        return this.kcpPaymentConfig;
    }

    @NotNull
    public final AbstractC46506w0<String> getPaymentMethod() {
        return this.paymentMethod;
    }

    @NotNull
    public final AbstractC46506w0<String> getPaymentSubMethod() {
        return this.paymentSubMethod;
    }

    @NotNull
    public final AbstractC46506w0<PaypalPaymentConfigInput> getPaypalConfiguration() {
        return this.paypalConfiguration;
    }

    public int hashCode() {
        return (((((((this.adyenConfiguration.hashCode() * 31) + this.kcpPaymentConfig.hashCode()) * 31) + this.paymentMethod.hashCode()) * 31) + this.paymentSubMethod.hashCode()) * 31) + this.paypalConfiguration.hashCode();
    }

    @NotNull
    public String toString() {
        return "PaymentMethodConfigInput(adyenConfiguration=" + this.adyenConfiguration + ", kcpPaymentConfig=" + this.kcpPaymentConfig + ", paymentMethod=" + this.paymentMethod + ", paymentSubMethod=" + this.paymentSubMethod + ", paypalConfiguration=" + this.paypalConfiguration + ")";
    }

    public PaymentMethodConfigInput(@NotNull AbstractC46506w0<AdyenPaymentConfigInput> adyenConfiguration, @NotNull AbstractC46506w0<KCPPaymentConfigInput> kcpPaymentConfig, @NotNull AbstractC46506w0<String> paymentMethod, @NotNull AbstractC46506w0<String> paymentSubMethod, @NotNull AbstractC46506w0<PaypalPaymentConfigInput> paypalConfiguration) {
        Intrinsics.checkNotNullParameter(adyenConfiguration, "adyenConfiguration");
        Intrinsics.checkNotNullParameter(kcpPaymentConfig, "kcpPaymentConfig");
        Intrinsics.checkNotNullParameter(paymentMethod, "paymentMethod");
        Intrinsics.checkNotNullParameter(paymentSubMethod, "paymentSubMethod");
        Intrinsics.checkNotNullParameter(paypalConfiguration, "paypalConfiguration");
        this.adyenConfiguration = adyenConfiguration;
        this.kcpPaymentConfig = kcpPaymentConfig;
        this.paymentMethod = paymentMethod;
        this.paymentSubMethod = paymentSubMethod;
        this.paypalConfiguration = paypalConfiguration;
    }

    public /* synthetic */ PaymentMethodConfigInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05);
    }
}
