package com.expedia.cars.data.details;

import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/cars/data/details/PaymentInfo;", "", "additionalPaymentInfo", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/cars/data/details/Icon;", TextNodeElement.JSON_PROPERTY_TEXT, "", "<init>", "(Ljava/lang/Object;Lcom/expedia/cars/data/details/Icon;Ljava/lang/String;)V", "getAdditionalPaymentInfo", "()Ljava/lang/Object;", "getIcon", "()Lcom/expedia/cars/data/details/Icon;", "getText", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PaymentInfo {
    public static final int $stable = 8;
    private final Object additionalPaymentInfo;

    @NotNull
    private final Icon icon;

    @NotNull
    private final String text;

    public PaymentInfo(Object obj, @NotNull Icon icon, @NotNull String text) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(text, "text");
        this.additionalPaymentInfo = obj;
        this.icon = icon;
        this.text = text;
    }

    public static /* synthetic */ PaymentInfo copy$default(PaymentInfo paymentInfo, Object obj, Icon icon, String str, int i14, Object obj2) {
        if ((i14 & 1) != 0) {
            obj = paymentInfo.additionalPaymentInfo;
        }
        if ((i14 & 2) != 0) {
            icon = paymentInfo.icon;
        }
        if ((i14 & 4) != 0) {
            str = paymentInfo.text;
        }
        return paymentInfo.copy(obj, icon, str);
    }

    /* renamed from: component1, reason: from getter */
    public final Object getAdditionalPaymentInfo() {
        return this.additionalPaymentInfo;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final PaymentInfo copy(Object additionalPaymentInfo, @NotNull Icon icon, @NotNull String text) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(text, "text");
        return new PaymentInfo(additionalPaymentInfo, icon, text);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentInfo)) {
            return false;
        }
        PaymentInfo paymentInfo = (PaymentInfo) other;
        return Intrinsics.m123810e(this.additionalPaymentInfo, paymentInfo.additionalPaymentInfo) && Intrinsics.m123810e(this.icon, paymentInfo.icon) && Intrinsics.m123810e(this.text, paymentInfo.text);
    }

    public final Object getAdditionalPaymentInfo() {
        return this.additionalPaymentInfo;
    }

    @NotNull
    public final Icon getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        Object obj = this.additionalPaymentInfo;
        return ((((obj == null ? 0 : obj.hashCode()) * 31) + this.icon.hashCode()) * 31) + this.text.hashCode();
    }

    @NotNull
    public String toString() {
        return "PaymentInfo(additionalPaymentInfo=" + this.additionalPaymentInfo + ", icon=" + this.icon + ", text=" + this.text + ")";
    }
}
