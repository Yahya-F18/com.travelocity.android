package p346jd;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConflictingPaymentsListItem.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0017B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u0015\u0010\f¨\u0006\u001f"}, m122960d2 = {"Ljd/c;", "Lma/m0;", "", "Ljd/c$a;", "conflictingPaymentMethods", "", "paymentMethodUrn", "paymentTertiaryButtonText", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jd.c, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class ConflictingPaymentsListItem implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ConflictingPaymentMethod> conflictingPaymentMethods;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String paymentMethodUrn;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String paymentTertiaryButtonText;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* compiled from: ConflictingPaymentsListItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljd/c$a;", "", "", "__typename", "Ljd/a;", "conflictingPaymentMethods", "<init>", "(Ljava/lang/String;Ljd/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljd/a;", "()Ljd/a;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jd.c$a, reason: from toString */
    public static final /* data */ class ConflictingPaymentMethod {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ConflictingPaymentMethods conflictingPaymentMethods;

        public ConflictingPaymentMethod(@NotNull String __typename, @NotNull ConflictingPaymentMethods conflictingPaymentMethods) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(conflictingPaymentMethods, "conflictingPaymentMethods");
            this.__typename = __typename;
            this.conflictingPaymentMethods = conflictingPaymentMethods;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ConflictingPaymentMethods getConflictingPaymentMethods() {
            return this.conflictingPaymentMethods;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ConflictingPaymentMethod)) {
                return false;
            }
            ConflictingPaymentMethod conflictingPaymentMethod = (ConflictingPaymentMethod) other;
            return Intrinsics.m123810e(this.__typename, conflictingPaymentMethod.__typename) && Intrinsics.m123810e(this.conflictingPaymentMethods, conflictingPaymentMethod.conflictingPaymentMethods);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.conflictingPaymentMethods.hashCode();
        }

        @NotNull
        public String toString() {
            return "ConflictingPaymentMethod(__typename=" + this.__typename + ", conflictingPaymentMethods=" + this.conflictingPaymentMethods + ")";
        }
    }

    public ConflictingPaymentsListItem(@NotNull List<ConflictingPaymentMethod> conflictingPaymentMethods, @NotNull String paymentMethodUrn, @NotNull String paymentTertiaryButtonText, @NotNull String text) {
        Intrinsics.checkNotNullParameter(conflictingPaymentMethods, "conflictingPaymentMethods");
        Intrinsics.checkNotNullParameter(paymentMethodUrn, "paymentMethodUrn");
        Intrinsics.checkNotNullParameter(paymentTertiaryButtonText, "paymentTertiaryButtonText");
        Intrinsics.checkNotNullParameter(text, "text");
        this.conflictingPaymentMethods = conflictingPaymentMethods;
        this.paymentMethodUrn = paymentMethodUrn;
        this.paymentTertiaryButtonText = paymentTertiaryButtonText;
        this.text = text;
    }

    @NotNull
    /* renamed from: a */
    public final List<ConflictingPaymentMethod> m109061a() {
        return this.conflictingPaymentMethods;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getPaymentMethodUrn() {
        return this.paymentMethodUrn;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getPaymentTertiaryButtonText() {
        return this.paymentTertiaryButtonText;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConflictingPaymentsListItem)) {
            return false;
        }
        ConflictingPaymentsListItem conflictingPaymentsListItem = (ConflictingPaymentsListItem) other;
        return Intrinsics.m123810e(this.conflictingPaymentMethods, conflictingPaymentsListItem.conflictingPaymentMethods) && Intrinsics.m123810e(this.paymentMethodUrn, conflictingPaymentsListItem.paymentMethodUrn) && Intrinsics.m123810e(this.paymentTertiaryButtonText, conflictingPaymentsListItem.paymentTertiaryButtonText) && Intrinsics.m123810e(this.text, conflictingPaymentsListItem.text);
    }

    public int hashCode() {
        return (((((this.conflictingPaymentMethods.hashCode() * 31) + this.paymentMethodUrn.hashCode()) * 31) + this.paymentTertiaryButtonText.hashCode()) * 31) + this.text.hashCode();
    }

    @NotNull
    public String toString() {
        return "ConflictingPaymentsListItem(conflictingPaymentMethods=" + this.conflictingPaymentMethods + ", paymentMethodUrn=" + this.paymentMethodUrn + ", paymentTertiaryButtonText=" + this.paymentTertiaryButtonText + ", text=" + this.text + ")";
    }
}
