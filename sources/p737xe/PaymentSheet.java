package p737xe;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentSheet.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u001c\u001f\"BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u000fR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b\"\u0010\u001d¨\u0006#"}, m122960d2 = {"Lxe/o1;", "Lma/m0;", "", "sheetId", "", "Lxe/o1$c;", "header", "Lxe/o1$a;", "content", "showOnAction", "Lxe/o1$b;", "footer", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "b", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xe.o1, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class PaymentSheet implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sheetId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<Header> header;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<Content> content;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String showOnAction;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<Footer> footer;

    /* compiled from: PaymentSheet.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001e\u0010$R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b&\u0010+\u001a\u0004\b\"\u0010,R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u001d\u0010-\u001a\u0004\b\u001b\u0010.¨\u0006/"}, m122960d2 = {"Lxe/o1$a;", "", "", "__typename", "Lxe/b1;", "paymentLink", "Lxe/l0;", "paymentHeading", "Lxe/w1;", "paymentText", "Lxe/e1;", "paymentList", "Lxe/o0;", "paymentHorizontalLine", "Lxe/i0;", "paymentForm", "<init>", "(Ljava/lang/String;Lxe/b1;Lxe/l0;Lxe/w1;Lxe/e1;Lxe/o0;Lxe/i0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "g", "b", "Lxe/b1;", "d", "()Lxe/b1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lxe/l0;", "()Lxe/l0;", "Lxe/w1;", PhoneLaunchActivity.TAG, "()Lxe/w1;", "e", "Lxe/e1;", "()Lxe/e1;", "Lxe/o0;", "()Lxe/o0;", "Lxe/i0;", "()Lxe/i0;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xe.o1$a, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final PaymentLink paymentLink;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final PaymentHeading paymentHeading;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final PaymentText paymentText;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final PaymentList paymentList;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final PaymentHorizontalLine paymentHorizontalLine;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final PaymentForm paymentForm;

        public Content(@NotNull String __typename, PaymentLink paymentLink, PaymentHeading paymentHeading, PaymentText paymentText, PaymentList paymentList, PaymentHorizontalLine paymentHorizontalLine, PaymentForm paymentForm) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.paymentLink = paymentLink;
            this.paymentHeading = paymentHeading;
            this.paymentText = paymentText;
            this.paymentList = paymentList;
            this.paymentHorizontalLine = paymentHorizontalLine;
            this.paymentForm = paymentForm;
        }

        /* renamed from: a, reason: from getter */
        public final PaymentForm getPaymentForm() {
            return this.paymentForm;
        }

        /* renamed from: b, reason: from getter */
        public final PaymentHeading getPaymentHeading() {
            return this.paymentHeading;
        }

        /* renamed from: c, reason: from getter */
        public final PaymentHorizontalLine getPaymentHorizontalLine() {
            return this.paymentHorizontalLine;
        }

        /* renamed from: d, reason: from getter */
        public final PaymentLink getPaymentLink() {
            return this.paymentLink;
        }

        /* renamed from: e, reason: from getter */
        public final PaymentList getPaymentList() {
            return this.paymentList;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.paymentLink, content.paymentLink) && Intrinsics.m123810e(this.paymentHeading, content.paymentHeading) && Intrinsics.m123810e(this.paymentText, content.paymentText) && Intrinsics.m123810e(this.paymentList, content.paymentList) && Intrinsics.m123810e(this.paymentHorizontalLine, content.paymentHorizontalLine) && Intrinsics.m123810e(this.paymentForm, content.paymentForm);
        }

        /* renamed from: f, reason: from getter */
        public final PaymentText getPaymentText() {
            return this.paymentText;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            PaymentLink paymentLink = this.paymentLink;
            int iHashCode2 = (iHashCode + (paymentLink == null ? 0 : paymentLink.hashCode())) * 31;
            PaymentHeading paymentHeading = this.paymentHeading;
            int iHashCode3 = (iHashCode2 + (paymentHeading == null ? 0 : paymentHeading.hashCode())) * 31;
            PaymentText paymentText = this.paymentText;
            int iHashCode4 = (iHashCode3 + (paymentText == null ? 0 : paymentText.hashCode())) * 31;
            PaymentList paymentList = this.paymentList;
            int iHashCode5 = (iHashCode4 + (paymentList == null ? 0 : paymentList.hashCode())) * 31;
            PaymentHorizontalLine paymentHorizontalLine = this.paymentHorizontalLine;
            int iHashCode6 = (iHashCode5 + (paymentHorizontalLine == null ? 0 : paymentHorizontalLine.hashCode())) * 31;
            PaymentForm paymentForm = this.paymentForm;
            return iHashCode6 + (paymentForm != null ? paymentForm.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", paymentLink=" + this.paymentLink + ", paymentHeading=" + this.paymentHeading + ", paymentText=" + this.paymentText + ", paymentList=" + this.paymentList + ", paymentHorizontalLine=" + this.paymentHorizontalLine + ", paymentForm=" + this.paymentForm + ")";
        }
    }

    /* compiled from: PaymentSheet.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lxe/o1$b;", "", "", "__typename", "Lxe/k1;", "paymentPrimaryButton", "Lxe/t1;", "paymentTertiaryButton", "<init>", "(Ljava/lang/String;Lxe/k1;Lxe/t1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lxe/k1;", "()Lxe/k1;", "Lxe/t1;", "()Lxe/t1;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xe.o1$b, reason: from toString */
    public static final /* data */ class Footer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final PaymentPrimaryButton paymentPrimaryButton;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final PaymentTertiaryButton paymentTertiaryButton;

        public Footer(@NotNull String __typename, PaymentPrimaryButton paymentPrimaryButton, PaymentTertiaryButton paymentTertiaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.paymentPrimaryButton = paymentPrimaryButton;
            this.paymentTertiaryButton = paymentTertiaryButton;
        }

        /* renamed from: a, reason: from getter */
        public final PaymentPrimaryButton getPaymentPrimaryButton() {
            return this.paymentPrimaryButton;
        }

        /* renamed from: b, reason: from getter */
        public final PaymentTertiaryButton getPaymentTertiaryButton() {
            return this.paymentTertiaryButton;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Footer)) {
                return false;
            }
            Footer footer = (Footer) other;
            return Intrinsics.m123810e(this.__typename, footer.__typename) && Intrinsics.m123810e(this.paymentPrimaryButton, footer.paymentPrimaryButton) && Intrinsics.m123810e(this.paymentTertiaryButton, footer.paymentTertiaryButton);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            PaymentPrimaryButton paymentPrimaryButton = this.paymentPrimaryButton;
            int iHashCode2 = (iHashCode + (paymentPrimaryButton == null ? 0 : paymentPrimaryButton.hashCode())) * 31;
            PaymentTertiaryButton paymentTertiaryButton = this.paymentTertiaryButton;
            return iHashCode2 + (paymentTertiaryButton != null ? paymentTertiaryButton.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Footer(__typename=" + this.__typename + ", paymentPrimaryButton=" + this.paymentPrimaryButton + ", paymentTertiaryButton=" + this.paymentTertiaryButton + ")";
        }
    }

    /* compiled from: PaymentSheet.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxe/o1$c;", "", "", "__typename", "Lxe/z1;", "paymentToolbar", "<init>", "(Ljava/lang/String;Lxe/z1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxe/z1;", "()Lxe/z1;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xe.o1$c, reason: from toString */
    public static final /* data */ class Header {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final PaymentToolbar paymentToolbar;

        public Header(@NotNull String __typename, PaymentToolbar paymentToolbar) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.paymentToolbar = paymentToolbar;
        }

        /* renamed from: a, reason: from getter */
        public final PaymentToolbar getPaymentToolbar() {
            return this.paymentToolbar;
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
            if (!(other instanceof Header)) {
                return false;
            }
            Header header = (Header) other;
            return Intrinsics.m123810e(this.__typename, header.__typename) && Intrinsics.m123810e(this.paymentToolbar, header.paymentToolbar);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            PaymentToolbar paymentToolbar = this.paymentToolbar;
            return iHashCode + (paymentToolbar == null ? 0 : paymentToolbar.hashCode());
        }

        @NotNull
        public String toString() {
            return "Header(__typename=" + this.__typename + ", paymentToolbar=" + this.paymentToolbar + ")";
        }
    }

    public PaymentSheet(@NotNull String sheetId, List<Header> list, List<Content> list2, String str, List<Footer> list3) {
        Intrinsics.checkNotNullParameter(sheetId, "sheetId");
        this.sheetId = sheetId;
        this.header = list;
        this.content = list2;
        this.showOnAction = str;
        this.footer = list3;
    }

    /* renamed from: a */
    public final List<Content> m260711a() {
        return this.content;
    }

    /* renamed from: b */
    public final List<Footer> m260712b() {
        return this.footer;
    }

    /* renamed from: c */
    public final List<Header> m260713c() {
        return this.header;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getSheetId() {
        return this.sheetId;
    }

    /* renamed from: e, reason: from getter */
    public final String getShowOnAction() {
        return this.showOnAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentSheet)) {
            return false;
        }
        PaymentSheet paymentSheet = (PaymentSheet) other;
        return Intrinsics.m123810e(this.sheetId, paymentSheet.sheetId) && Intrinsics.m123810e(this.header, paymentSheet.header) && Intrinsics.m123810e(this.content, paymentSheet.content) && Intrinsics.m123810e(this.showOnAction, paymentSheet.showOnAction) && Intrinsics.m123810e(this.footer, paymentSheet.footer);
    }

    public int hashCode() {
        int iHashCode = this.sheetId.hashCode() * 31;
        List<Header> list = this.header;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Content> list2 = this.content;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.showOnAction;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        List<Footer> list3 = this.footer;
        return iHashCode4 + (list3 != null ? list3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PaymentSheet(sheetId=" + this.sheetId + ", header=" + this.header + ", content=" + this.content + ", showOnAction=" + this.showOnAction + ", footer=" + this.footer + ")";
    }
}
