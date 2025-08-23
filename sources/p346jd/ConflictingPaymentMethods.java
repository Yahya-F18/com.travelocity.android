package p346jd;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConflictingPaymentMethods.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0018\u0010\u001fR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0016\u001a\u0004\b\u001a\u0010\r¨\u0006!"}, m122960d2 = {"Ljd/a;", "Lma/m0;", "", "paymentDescriptionText", "paymentHeadingText", "paymentMethodUrn", "paymentPrimaryButtonText", "", "showDescription", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "h", "Z", "()Z", "i", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jd.a, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class ConflictingPaymentMethods implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String paymentDescriptionText;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String paymentHeadingText;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String paymentMethodUrn;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String paymentPrimaryButtonText;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean showDescription;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    public ConflictingPaymentMethods(@NotNull String paymentDescriptionText, @NotNull String paymentHeadingText, @NotNull String paymentMethodUrn, @NotNull String paymentPrimaryButtonText, boolean z14, @NotNull String text) {
        Intrinsics.checkNotNullParameter(paymentDescriptionText, "paymentDescriptionText");
        Intrinsics.checkNotNullParameter(paymentHeadingText, "paymentHeadingText");
        Intrinsics.checkNotNullParameter(paymentMethodUrn, "paymentMethodUrn");
        Intrinsics.checkNotNullParameter(paymentPrimaryButtonText, "paymentPrimaryButtonText");
        Intrinsics.checkNotNullParameter(text, "text");
        this.paymentDescriptionText = paymentDescriptionText;
        this.paymentHeadingText = paymentHeadingText;
        this.paymentMethodUrn = paymentMethodUrn;
        this.paymentPrimaryButtonText = paymentPrimaryButtonText;
        this.showDescription = z14;
        this.text = text;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getPaymentDescriptionText() {
        return this.paymentDescriptionText;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getPaymentHeadingText() {
        return this.paymentHeadingText;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getPaymentMethodUrn() {
        return this.paymentMethodUrn;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getPaymentPrimaryButtonText() {
        return this.paymentPrimaryButtonText;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getShowDescription() {
        return this.showDescription;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConflictingPaymentMethods)) {
            return false;
        }
        ConflictingPaymentMethods conflictingPaymentMethods = (ConflictingPaymentMethods) other;
        return Intrinsics.m123810e(this.paymentDescriptionText, conflictingPaymentMethods.paymentDescriptionText) && Intrinsics.m123810e(this.paymentHeadingText, conflictingPaymentMethods.paymentHeadingText) && Intrinsics.m123810e(this.paymentMethodUrn, conflictingPaymentMethods.paymentMethodUrn) && Intrinsics.m123810e(this.paymentPrimaryButtonText, conflictingPaymentMethods.paymentPrimaryButtonText) && this.showDescription == conflictingPaymentMethods.showDescription && Intrinsics.m123810e(this.text, conflictingPaymentMethods.text);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return (((((((((this.paymentDescriptionText.hashCode() * 31) + this.paymentHeadingText.hashCode()) * 31) + this.paymentMethodUrn.hashCode()) * 31) + this.paymentPrimaryButtonText.hashCode()) * 31) + Boolean.hashCode(this.showDescription)) * 31) + this.text.hashCode();
    }

    @NotNull
    public String toString() {
        return "ConflictingPaymentMethods(paymentDescriptionText=" + this.paymentDescriptionText + ", paymentHeadingText=" + this.paymentHeadingText + ", paymentMethodUrn=" + this.paymentMethodUrn + ", paymentPrimaryButtonText=" + this.paymentPrimaryButtonText + ", showDescription=" + this.showDescription + ", text=" + this.text + ")";
    }
}
