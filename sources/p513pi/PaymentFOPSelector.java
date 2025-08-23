package p513pi;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentFOPSelector.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0016B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u000bR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lpi/y2;", "Lma/m0;", "", "bottomPopoverTitle", PillElement.JSON_PROPERTY_LABEL, "", "Lpi/y2$a;", "selectOptions", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pi.y2, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class PaymentFOPSelector implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String bottomPopoverTitle;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<SelectOption> selectOptions;

    /* compiled from: PaymentFOPSelector.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpi/y2$a;", "", "", "__typename", "Lpi/q3;", "paymentInstrumentContainer", "<init>", "(Ljava/lang/String;Lpi/q3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpi/q3;", "()Lpi/q3;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pi.y2$a, reason: from toString */
    public static final /* data */ class SelectOption {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PaymentInstrumentContainer paymentInstrumentContainer;

        public SelectOption(@NotNull String __typename, @NotNull PaymentInstrumentContainer paymentInstrumentContainer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(paymentInstrumentContainer, "paymentInstrumentContainer");
            this.__typename = __typename;
            this.paymentInstrumentContainer = paymentInstrumentContainer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PaymentInstrumentContainer getPaymentInstrumentContainer() {
            return this.paymentInstrumentContainer;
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
            if (!(other instanceof SelectOption)) {
                return false;
            }
            SelectOption selectOption = (SelectOption) other;
            return Intrinsics.m123810e(this.__typename, selectOption.__typename) && Intrinsics.m123810e(this.paymentInstrumentContainer, selectOption.paymentInstrumentContainer);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.paymentInstrumentContainer.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectOption(__typename=" + this.__typename + ", paymentInstrumentContainer=" + this.paymentInstrumentContainer + ")";
        }
    }

    public PaymentFOPSelector(@NotNull String bottomPopoverTitle, @NotNull String label, @NotNull List<SelectOption> selectOptions) {
        Intrinsics.checkNotNullParameter(bottomPopoverTitle, "bottomPopoverTitle");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(selectOptions, "selectOptions");
        this.bottomPopoverTitle = bottomPopoverTitle;
        this.label = label;
        this.selectOptions = selectOptions;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getBottomPopoverTitle() {
        return this.bottomPopoverTitle;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    /* renamed from: c */
    public final List<SelectOption> m188130c() {
        return this.selectOptions;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentFOPSelector)) {
            return false;
        }
        PaymentFOPSelector paymentFOPSelector = (PaymentFOPSelector) other;
        return Intrinsics.m123810e(this.bottomPopoverTitle, paymentFOPSelector.bottomPopoverTitle) && Intrinsics.m123810e(this.label, paymentFOPSelector.label) && Intrinsics.m123810e(this.selectOptions, paymentFOPSelector.selectOptions);
    }

    public int hashCode() {
        return (((this.bottomPopoverTitle.hashCode() * 31) + this.label.hashCode()) * 31) + this.selectOptions.hashCode();
    }

    @NotNull
    public String toString() {
        return "PaymentFOPSelector(bottomPopoverTitle=" + this.bottomPopoverTitle + ", label=" + this.label + ", selectOptions=" + this.selectOptions + ")";
    }
}
