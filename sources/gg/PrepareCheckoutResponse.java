package gg;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.packages.data.PackagesConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p755xw.MishopUIDialogFooterButton;

/* compiled from: PrepareCheckoutResponse.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001:\f\u0016\u001c\u0013\u0018\u001b\u001d\u001e\u001f\u001a\u0015 !B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\n¨\u0006\""}, m122960d2 = {"Lgg/p0;", "Lma/m0;", "", PackagesConstants.PACKAGES_CHECKOUT_URL, "Lgg/p0$e;", "failureReason", "tripId", "<init>", "(Ljava/lang/String;Lgg/p0$e;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Lgg/p0$e;", "b", "()Lgg/p0$e;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "h", "k", "l", "i", "j", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gg.p0, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class PrepareCheckoutResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String checkoutUrl;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final FailureReason failureReason;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String tripId;

    /* compiled from: PrepareCheckoutResponse.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lgg/p0$a;", "", "", "__typename", "Lgg/p0$i;", "onMishopUIDialogHomeButton", "Lgg/p0$j;", "onMishopUIDialogRetryButton", "<init>", "(Ljava/lang/String;Lgg/p0$i;Lgg/p0$j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lgg/p0$i;", "()Lgg/p0$i;", "Lgg/p0$j;", "()Lgg/p0$j;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg.p0$a, reason: from toString */
    public static final /* data */ class Button {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnMishopUIDialogHomeButton onMishopUIDialogHomeButton;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnMishopUIDialogRetryButton onMishopUIDialogRetryButton;

        public Button(@NotNull String __typename, OnMishopUIDialogHomeButton onMishopUIDialogHomeButton, OnMishopUIDialogRetryButton onMishopUIDialogRetryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onMishopUIDialogHomeButton = onMishopUIDialogHomeButton;
            this.onMishopUIDialogRetryButton = onMishopUIDialogRetryButton;
        }

        /* renamed from: a, reason: from getter */
        public final OnMishopUIDialogHomeButton getOnMishopUIDialogHomeButton() {
            return this.onMishopUIDialogHomeButton;
        }

        /* renamed from: b, reason: from getter */
        public final OnMishopUIDialogRetryButton getOnMishopUIDialogRetryButton() {
            return this.onMishopUIDialogRetryButton;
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
            if (!(other instanceof Button)) {
                return false;
            }
            Button button = (Button) other;
            return Intrinsics.m123810e(this.__typename, button.__typename) && Intrinsics.m123810e(this.onMishopUIDialogHomeButton, button.onMishopUIDialogHomeButton) && Intrinsics.m123810e(this.onMishopUIDialogRetryButton, button.onMishopUIDialogRetryButton);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnMishopUIDialogHomeButton onMishopUIDialogHomeButton = this.onMishopUIDialogHomeButton;
            int iHashCode2 = (iHashCode + (onMishopUIDialogHomeButton == null ? 0 : onMishopUIDialogHomeButton.hashCode())) * 31;
            OnMishopUIDialogRetryButton onMishopUIDialogRetryButton = this.onMishopUIDialogRetryButton;
            return iHashCode2 + (onMishopUIDialogRetryButton != null ? onMishopUIDialogRetryButton.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Button(__typename=" + this.__typename + ", onMishopUIDialogHomeButton=" + this.onMishopUIDialogHomeButton + ", onMishopUIDialogRetryButton=" + this.onMishopUIDialogRetryButton + ")";
        }
    }

    /* compiled from: PrepareCheckoutResponse.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lgg/p0$b;", "", "", "Lgg/p0$c;", "elements", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg.p0$b, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Element> elements;

        public Content(@NotNull List<Element> elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            this.elements = elements;
        }

        @NotNull
        /* renamed from: a */
        public final List<Element> m89187a() {
            return this.elements;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Content) && Intrinsics.m123810e(this.elements, ((Content) other).elements);
        }

        public int hashCode() {
            return this.elements.hashCode();
        }

        @NotNull
        public String toString() {
            return "Content(elements=" + this.elements + ")";
        }
    }

    /* compiled from: PrepareCheckoutResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lgg/p0$c;", "", "", "__typename", "Lgg/p0$h;", "onMishopUIDialogErrorElement", "<init>", "(Ljava/lang/String;Lgg/p0$h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lgg/p0$h;", "()Lgg/p0$h;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg.p0$c, reason: from toString */
    public static final /* data */ class Element {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnMishopUIDialogErrorElement onMishopUIDialogErrorElement;

        public Element(@NotNull String __typename, OnMishopUIDialogErrorElement onMishopUIDialogErrorElement) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onMishopUIDialogErrorElement = onMishopUIDialogErrorElement;
        }

        /* renamed from: a, reason: from getter */
        public final OnMishopUIDialogErrorElement getOnMishopUIDialogErrorElement() {
            return this.onMishopUIDialogErrorElement;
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
            if (!(other instanceof Element)) {
                return false;
            }
            Element element = (Element) other;
            return Intrinsics.m123810e(this.__typename, element.__typename) && Intrinsics.m123810e(this.onMishopUIDialogErrorElement, element.onMishopUIDialogErrorElement);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnMishopUIDialogErrorElement onMishopUIDialogErrorElement = this.onMishopUIDialogErrorElement;
            return iHashCode + (onMishopUIDialogErrorElement == null ? 0 : onMishopUIDialogErrorElement.hashCode());
        }

        @NotNull
        public String toString() {
            return "Element(__typename=" + this.__typename + ", onMishopUIDialogErrorElement=" + this.onMishopUIDialogErrorElement + ")";
        }
    }

    /* compiled from: PrepareCheckoutResponse.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lgg/p0$d;", "", "Lgg/p0$b;", "content", "Lgg/p0$f;", "footer", "<init>", "(Lgg/p0$b;Lgg/p0$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lgg/p0$b;", "()Lgg/p0$b;", "b", "Lgg/p0$f;", "()Lgg/p0$f;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg.p0$d, reason: from toString */
    public static final /* data */ class FailureDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Content content;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Footer footer;

        public FailureDialog(@NotNull Content content, @NotNull Footer footer) {
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(footer, "footer");
            this.content = content;
            this.footer = footer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Content getContent() {
            return this.content;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Footer getFooter() {
            return this.footer;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FailureDialog)) {
                return false;
            }
            FailureDialog failureDialog = (FailureDialog) other;
            return Intrinsics.m123810e(this.content, failureDialog.content) && Intrinsics.m123810e(this.footer, failureDialog.footer);
        }

        public int hashCode() {
            return (this.content.hashCode() * 31) + this.footer.hashCode();
        }

        @NotNull
        public String toString() {
            return "FailureDialog(content=" + this.content + ", footer=" + this.footer + ")";
        }
    }

    /* compiled from: PrepareCheckoutResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lgg/p0$e;", "", "", "__typename", "Lgg/p0$g;", "onCheckoutFailureReason", "<init>", "(Ljava/lang/String;Lgg/p0$g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lgg/p0$g;", "()Lgg/p0$g;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg.p0$e, reason: from toString */
    public static final /* data */ class FailureReason {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnCheckoutFailureReason onCheckoutFailureReason;

        public FailureReason(@NotNull String __typename, OnCheckoutFailureReason onCheckoutFailureReason) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onCheckoutFailureReason = onCheckoutFailureReason;
        }

        /* renamed from: a, reason: from getter */
        public final OnCheckoutFailureReason getOnCheckoutFailureReason() {
            return this.onCheckoutFailureReason;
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
            if (!(other instanceof FailureReason)) {
                return false;
            }
            FailureReason failureReason = (FailureReason) other;
            return Intrinsics.m123810e(this.__typename, failureReason.__typename) && Intrinsics.m123810e(this.onCheckoutFailureReason, failureReason.onCheckoutFailureReason);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnCheckoutFailureReason onCheckoutFailureReason = this.onCheckoutFailureReason;
            return iHashCode + (onCheckoutFailureReason == null ? 0 : onCheckoutFailureReason.hashCode());
        }

        @NotNull
        public String toString() {
            return "FailureReason(__typename=" + this.__typename + ", onCheckoutFailureReason=" + this.onCheckoutFailureReason + ")";
        }
    }

    /* compiled from: PrepareCheckoutResponse.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lgg/p0$f;", "", "", "Lgg/p0$a;", OTUXParamsKeys.OT_UX_BUTTONS, "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg.p0$f, reason: from toString */
    public static final /* data */ class Footer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Button> buttons;

        public Footer(@NotNull List<Button> buttons) {
            Intrinsics.checkNotNullParameter(buttons, "buttons");
            this.buttons = buttons;
        }

        @NotNull
        /* renamed from: a */
        public final List<Button> m89194a() {
            return this.buttons;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Footer) && Intrinsics.m123810e(this.buttons, ((Footer) other).buttons);
        }

        public int hashCode() {
            return this.buttons.hashCode();
        }

        @NotNull
        public String toString() {
            return "Footer(buttons=" + this.buttons + ")";
        }
    }

    /* compiled from: PrepareCheckoutResponse.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lgg/p0$g;", "", "Lgg/p0$d;", "failureDialog", "<init>", "(Lgg/p0$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lgg/p0$d;", "()Lgg/p0$d;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg.p0$g, reason: from toString */
    public static final /* data */ class OnCheckoutFailureReason {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final FailureDialog failureDialog;

        public OnCheckoutFailureReason(@NotNull FailureDialog failureDialog) {
            Intrinsics.checkNotNullParameter(failureDialog, "failureDialog");
            this.failureDialog = failureDialog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FailureDialog getFailureDialog() {
            return this.failureDialog;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnCheckoutFailureReason) && Intrinsics.m123810e(this.failureDialog, ((OnCheckoutFailureReason) other).failureDialog);
        }

        public int hashCode() {
            return this.failureDialog.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnCheckoutFailureReason(failureDialog=" + this.failureDialog + ")";
        }
    }

    /* compiled from: PrepareCheckoutResponse.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lgg/p0$h;", "", "Lgg/p0$k;", "primary", "", "Lgg/p0$l;", "secondaries", "<init>", "(Lgg/p0$k;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lgg/p0$k;", "()Lgg/p0$k;", "b", "Ljava/util/List;", "()Ljava/util/List;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg.p0$h, reason: from toString */
    public static final /* data */ class OnMishopUIDialogErrorElement {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Primary primary;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Secondary> secondaries;

        public OnMishopUIDialogErrorElement(@NotNull Primary primary, @NotNull List<Secondary> secondaries) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            Intrinsics.checkNotNullParameter(secondaries, "secondaries");
            this.primary = primary;
            this.secondaries = secondaries;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Primary getPrimary() {
            return this.primary;
        }

        @NotNull
        /* renamed from: b */
        public final List<Secondary> m89197b() {
            return this.secondaries;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnMishopUIDialogErrorElement)) {
                return false;
            }
            OnMishopUIDialogErrorElement onMishopUIDialogErrorElement = (OnMishopUIDialogErrorElement) other;
            return Intrinsics.m123810e(this.primary, onMishopUIDialogErrorElement.primary) && Intrinsics.m123810e(this.secondaries, onMishopUIDialogErrorElement.secondaries);
        }

        public int hashCode() {
            return (this.primary.hashCode() * 31) + this.secondaries.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnMishopUIDialogErrorElement(primary=" + this.primary + ", secondaries=" + this.secondaries + ")";
        }
    }

    /* compiled from: PrepareCheckoutResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lgg/p0$i;", "", "", "__typename", "Lxw/x;", "mishopUIDialogFooterButton", "<init>", "(Ljava/lang/String;Lxw/x;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/x;", "()Lxw/x;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg.p0$i, reason: from toString */
    public static final /* data */ class OnMishopUIDialogHomeButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final MishopUIDialogFooterButton mishopUIDialogFooterButton;

        public OnMishopUIDialogHomeButton(@NotNull String __typename, @NotNull MishopUIDialogFooterButton mishopUIDialogFooterButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(mishopUIDialogFooterButton, "mishopUIDialogFooterButton");
            this.__typename = __typename;
            this.mishopUIDialogFooterButton = mishopUIDialogFooterButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final MishopUIDialogFooterButton getMishopUIDialogFooterButton() {
            return this.mishopUIDialogFooterButton;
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
            if (!(other instanceof OnMishopUIDialogHomeButton)) {
                return false;
            }
            OnMishopUIDialogHomeButton onMishopUIDialogHomeButton = (OnMishopUIDialogHomeButton) other;
            return Intrinsics.m123810e(this.__typename, onMishopUIDialogHomeButton.__typename) && Intrinsics.m123810e(this.mishopUIDialogFooterButton, onMishopUIDialogHomeButton.mishopUIDialogFooterButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.mishopUIDialogFooterButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnMishopUIDialogHomeButton(__typename=" + this.__typename + ", mishopUIDialogFooterButton=" + this.mishopUIDialogFooterButton + ")";
        }
    }

    /* compiled from: PrepareCheckoutResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lgg/p0$j;", "", "", "__typename", "Lxw/x;", "mishopUIDialogFooterButton", "<init>", "(Ljava/lang/String;Lxw/x;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/x;", "()Lxw/x;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg.p0$j, reason: from toString */
    public static final /* data */ class OnMishopUIDialogRetryButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final MishopUIDialogFooterButton mishopUIDialogFooterButton;

        public OnMishopUIDialogRetryButton(@NotNull String __typename, @NotNull MishopUIDialogFooterButton mishopUIDialogFooterButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(mishopUIDialogFooterButton, "mishopUIDialogFooterButton");
            this.__typename = __typename;
            this.mishopUIDialogFooterButton = mishopUIDialogFooterButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final MishopUIDialogFooterButton getMishopUIDialogFooterButton() {
            return this.mishopUIDialogFooterButton;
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
            if (!(other instanceof OnMishopUIDialogRetryButton)) {
                return false;
            }
            OnMishopUIDialogRetryButton onMishopUIDialogRetryButton = (OnMishopUIDialogRetryButton) other;
            return Intrinsics.m123810e(this.__typename, onMishopUIDialogRetryButton.__typename) && Intrinsics.m123810e(this.mishopUIDialogFooterButton, onMishopUIDialogRetryButton.mishopUIDialogFooterButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.mishopUIDialogFooterButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnMishopUIDialogRetryButton(__typename=" + this.__typename + ", mishopUIDialogFooterButton=" + this.mishopUIDialogFooterButton + ")";
        }
    }

    /* compiled from: PrepareCheckoutResponse.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lgg/p0$k;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg.p0$k, reason: from toString */
    public static final /* data */ class Primary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public Primary(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Primary) && Intrinsics.m123810e(this.text, ((Primary) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "Primary(text=" + this.text + ")";
        }
    }

    /* compiled from: PrepareCheckoutResponse.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lgg/p0$l;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gg.p0$l, reason: from toString */
    public static final /* data */ class Secondary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public Secondary(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Secondary) && Intrinsics.m123810e(this.text, ((Secondary) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "Secondary(text=" + this.text + ")";
        }
    }

    public PrepareCheckoutResponse(String str, FailureReason failureReason, String str2) {
        this.checkoutUrl = str;
        this.failureReason = failureReason;
        this.tripId = str2;
    }

    /* renamed from: a, reason: from getter */
    public final String getCheckoutUrl() {
        return this.checkoutUrl;
    }

    /* renamed from: b, reason: from getter */
    public final FailureReason getFailureReason() {
        return this.failureReason;
    }

    /* renamed from: c, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrepareCheckoutResponse)) {
            return false;
        }
        PrepareCheckoutResponse prepareCheckoutResponse = (PrepareCheckoutResponse) other;
        return Intrinsics.m123810e(this.checkoutUrl, prepareCheckoutResponse.checkoutUrl) && Intrinsics.m123810e(this.failureReason, prepareCheckoutResponse.failureReason) && Intrinsics.m123810e(this.tripId, prepareCheckoutResponse.tripId);
    }

    public int hashCode() {
        String str = this.checkoutUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        FailureReason failureReason = this.failureReason;
        int iHashCode2 = (iHashCode + (failureReason == null ? 0 : failureReason.hashCode())) * 31;
        String str2 = this.tripId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PrepareCheckoutResponse(checkoutUrl=" + this.checkoutUrl + ", failureReason=" + this.failureReason + ", tripId=" + this.tripId + ")";
    }
}
