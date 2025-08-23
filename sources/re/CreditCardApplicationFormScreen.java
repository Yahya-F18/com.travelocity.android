package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsSpannableText;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardApplicationFormScreen.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001:\u0006$+\"\u001f26Ba\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0016R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b#\u0010\u0016R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b&\u0010(\u001a\u0004\b$\u0010)R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b#\u0010*\u001a\u0004\b+\u0010,R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00058\u0006¢\u0006\f\n\u0004\b!\u0010%\u001a\u0004\b\"\u0010'R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b\u001f\u0010/R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107¨\u00068"}, m122960d2 = {"Lre/am;", "Lma/m0;", "", "toolbarTitle", "title", "", "subtitles", "Lre/am$f;", "requiredLabel", "Lre/am$c;", "header", "Lre/am$e;", "modules", "Lre/am$d;", "inactivityAndTimeout", "Lre/am$b;", "earlyExitDialog", "Lre/am$a;", "consentAndCta", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lre/am$f;Lre/am$c;Ljava/util/List;Lre/am$d;Lre/am$b;Lre/am$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "i", "e", "h", PhoneLaunchActivity.TAG, "Ljava/util/List;", "g", "()Ljava/util/List;", "Lre/am$f;", "()Lre/am$f;", "Lre/am$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lre/am$c;", "j", "Lre/am$d;", "()Lre/am$d;", "k", "Lre/am$b;", "b", "()Lre/am$b;", "l", "Lre/am$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lre/am$a;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.am, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class CreditCardApplicationFormScreen implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String toolbarTitle;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String title;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<String> subtitles;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final RequiredLabel requiredLabel;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Header header;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Module> modules;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final InactivityAndTimeout inactivityAndTimeout;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final EarlyExitDialog earlyExitDialog;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final ConsentAndCta consentAndCta;

    /* compiled from: CreditCardApplicationFormScreen.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/am$a;", "", "", "__typename", "Lre/in;", "creditCardConsentAndCta", "<init>", "(Ljava/lang/String;Lre/in;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/in;", "()Lre/in;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.am$a, reason: from toString */
    public static final /* data */ class ConsentAndCta {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardConsentAndCta creditCardConsentAndCta;

        public ConsentAndCta(@NotNull String __typename, @NotNull CreditCardConsentAndCta creditCardConsentAndCta) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(creditCardConsentAndCta, "creditCardConsentAndCta");
            this.__typename = __typename;
            this.creditCardConsentAndCta = creditCardConsentAndCta;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CreditCardConsentAndCta getCreditCardConsentAndCta() {
            return this.creditCardConsentAndCta;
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
            if (!(other instanceof ConsentAndCta)) {
                return false;
            }
            ConsentAndCta consentAndCta = (ConsentAndCta) other;
            return Intrinsics.m123810e(this.__typename, consentAndCta.__typename) && Intrinsics.m123810e(this.creditCardConsentAndCta, consentAndCta.creditCardConsentAndCta);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.creditCardConsentAndCta.hashCode();
        }

        @NotNull
        public String toString() {
            return "ConsentAndCta(__typename=" + this.__typename + ", creditCardConsentAndCta=" + this.creditCardConsentAndCta + ")";
        }
    }

    /* compiled from: CreditCardApplicationFormScreen.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/am$b;", "", "", "__typename", "Lre/vk;", "creditCardApplicationEarlyExitDialog", "<init>", "(Ljava/lang/String;Lre/vk;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/vk;", "()Lre/vk;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.am$b, reason: from toString */
    public static final /* data */ class EarlyExitDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardApplicationEarlyExitDialog creditCardApplicationEarlyExitDialog;

        public EarlyExitDialog(@NotNull String __typename, @NotNull CreditCardApplicationEarlyExitDialog creditCardApplicationEarlyExitDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(creditCardApplicationEarlyExitDialog, "creditCardApplicationEarlyExitDialog");
            this.__typename = __typename;
            this.creditCardApplicationEarlyExitDialog = creditCardApplicationEarlyExitDialog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CreditCardApplicationEarlyExitDialog getCreditCardApplicationEarlyExitDialog() {
            return this.creditCardApplicationEarlyExitDialog;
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
            if (!(other instanceof EarlyExitDialog)) {
                return false;
            }
            EarlyExitDialog earlyExitDialog = (EarlyExitDialog) other;
            return Intrinsics.m123810e(this.__typename, earlyExitDialog.__typename) && Intrinsics.m123810e(this.creditCardApplicationEarlyExitDialog, earlyExitDialog.creditCardApplicationEarlyExitDialog);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.creditCardApplicationEarlyExitDialog.hashCode();
        }

        @NotNull
        public String toString() {
            return "EarlyExitDialog(__typename=" + this.__typename + ", creditCardApplicationEarlyExitDialog=" + this.creditCardApplicationEarlyExitDialog + ")";
        }
    }

    /* compiled from: CreditCardApplicationFormScreen.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/am$c;", "", "", "__typename", "Lre/kl;", "creditCardApplicationFormHeader", "<init>", "(Ljava/lang/String;Lre/kl;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/kl;", "()Lre/kl;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.am$c, reason: from toString */
    public static final /* data */ class Header {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardApplicationFormHeader creditCardApplicationFormHeader;

        public Header(@NotNull String __typename, @NotNull CreditCardApplicationFormHeader creditCardApplicationFormHeader) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(creditCardApplicationFormHeader, "creditCardApplicationFormHeader");
            this.__typename = __typename;
            this.creditCardApplicationFormHeader = creditCardApplicationFormHeader;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CreditCardApplicationFormHeader getCreditCardApplicationFormHeader() {
            return this.creditCardApplicationFormHeader;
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
            return Intrinsics.m123810e(this.__typename, header.__typename) && Intrinsics.m123810e(this.creditCardApplicationFormHeader, header.creditCardApplicationFormHeader);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.creditCardApplicationFormHeader.hashCode();
        }

        @NotNull
        public String toString() {
            return "Header(__typename=" + this.__typename + ", creditCardApplicationFormHeader=" + this.creditCardApplicationFormHeader + ")";
        }
    }

    /* compiled from: CreditCardApplicationFormScreen.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/am$d;", "", "", "__typename", "Lre/oo;", "creditCardInactivityAndTimeout", "<init>", "(Ljava/lang/String;Lre/oo;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/oo;", "()Lre/oo;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.am$d, reason: from toString */
    public static final /* data */ class InactivityAndTimeout {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardInactivityAndTimeout creditCardInactivityAndTimeout;

        public InactivityAndTimeout(@NotNull String __typename, @NotNull CreditCardInactivityAndTimeout creditCardInactivityAndTimeout) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(creditCardInactivityAndTimeout, "creditCardInactivityAndTimeout");
            this.__typename = __typename;
            this.creditCardInactivityAndTimeout = creditCardInactivityAndTimeout;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CreditCardInactivityAndTimeout getCreditCardInactivityAndTimeout() {
            return this.creditCardInactivityAndTimeout;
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
            if (!(other instanceof InactivityAndTimeout)) {
                return false;
            }
            InactivityAndTimeout inactivityAndTimeout = (InactivityAndTimeout) other;
            return Intrinsics.m123810e(this.__typename, inactivityAndTimeout.__typename) && Intrinsics.m123810e(this.creditCardInactivityAndTimeout, inactivityAndTimeout.creditCardInactivityAndTimeout);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.creditCardInactivityAndTimeout.hashCode();
        }

        @NotNull
        public String toString() {
            return "InactivityAndTimeout(__typename=" + this.__typename + ", creditCardInactivityAndTimeout=" + this.creditCardInactivityAndTimeout + ")";
        }
    }

    /* compiled from: CreditCardApplicationFormScreen.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/am$e;", "", "", "__typename", "Lre/pl;", "creditCardApplicationFormModule", "<init>", "(Ljava/lang/String;Lre/pl;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/pl;", "()Lre/pl;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.am$e, reason: from toString */
    public static final /* data */ class Module {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardApplicationFormModule creditCardApplicationFormModule;

        public Module(@NotNull String __typename, @NotNull CreditCardApplicationFormModule creditCardApplicationFormModule) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(creditCardApplicationFormModule, "creditCardApplicationFormModule");
            this.__typename = __typename;
            this.creditCardApplicationFormModule = creditCardApplicationFormModule;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CreditCardApplicationFormModule getCreditCardApplicationFormModule() {
            return this.creditCardApplicationFormModule;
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
            if (!(other instanceof Module)) {
                return false;
            }
            Module module = (Module) other;
            return Intrinsics.m123810e(this.__typename, module.__typename) && Intrinsics.m123810e(this.creditCardApplicationFormModule, module.creditCardApplicationFormModule);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.creditCardApplicationFormModule.hashCode();
        }

        @NotNull
        public String toString() {
            return "Module(__typename=" + this.__typename + ", creditCardApplicationFormModule=" + this.creditCardApplicationFormModule + ")";
        }
    }

    /* compiled from: CreditCardApplicationFormScreen.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/am$f;", "", "", "__typename", "Lge/n7;", "egdsSpannableText", "<init>", "(Ljava/lang/String;Lge/n7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/n7;", "()Lge/n7;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.am$f, reason: from toString */
    public static final /* data */ class RequiredLabel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsSpannableText egdsSpannableText;

        public RequiredLabel(@NotNull String __typename, @NotNull EgdsSpannableText egdsSpannableText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsSpannableText, "egdsSpannableText");
            this.__typename = __typename;
            this.egdsSpannableText = egdsSpannableText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsSpannableText getEgdsSpannableText() {
            return this.egdsSpannableText;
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
            if (!(other instanceof RequiredLabel)) {
                return false;
            }
            RequiredLabel requiredLabel = (RequiredLabel) other;
            return Intrinsics.m123810e(this.__typename, requiredLabel.__typename) && Intrinsics.m123810e(this.egdsSpannableText, requiredLabel.egdsSpannableText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsSpannableText.hashCode();
        }

        @NotNull
        public String toString() {
            return "RequiredLabel(__typename=" + this.__typename + ", egdsSpannableText=" + this.egdsSpannableText + ")";
        }
    }

    public CreditCardApplicationFormScreen(@NotNull String toolbarTitle, String str, List<String> list, @NotNull RequiredLabel requiredLabel, Header header, @NotNull List<Module> modules, @NotNull InactivityAndTimeout inactivityAndTimeout, @NotNull EarlyExitDialog earlyExitDialog, @NotNull ConsentAndCta consentAndCta) {
        Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
        Intrinsics.checkNotNullParameter(requiredLabel, "requiredLabel");
        Intrinsics.checkNotNullParameter(modules, "modules");
        Intrinsics.checkNotNullParameter(inactivityAndTimeout, "inactivityAndTimeout");
        Intrinsics.checkNotNullParameter(earlyExitDialog, "earlyExitDialog");
        Intrinsics.checkNotNullParameter(consentAndCta, "consentAndCta");
        this.toolbarTitle = toolbarTitle;
        this.title = str;
        this.subtitles = list;
        this.requiredLabel = requiredLabel;
        this.header = header;
        this.modules = modules;
        this.inactivityAndTimeout = inactivityAndTimeout;
        this.earlyExitDialog = earlyExitDialog;
        this.consentAndCta = consentAndCta;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ConsentAndCta getConsentAndCta() {
        return this.consentAndCta;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EarlyExitDialog getEarlyExitDialog() {
        return this.earlyExitDialog;
    }

    /* renamed from: c, reason: from getter */
    public final Header getHeader() {
        return this.header;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final InactivityAndTimeout getInactivityAndTimeout() {
        return this.inactivityAndTimeout;
    }

    @NotNull
    /* renamed from: e */
    public final List<Module> m199349e() {
        return this.modules;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreditCardApplicationFormScreen)) {
            return false;
        }
        CreditCardApplicationFormScreen creditCardApplicationFormScreen = (CreditCardApplicationFormScreen) other;
        return Intrinsics.m123810e(this.toolbarTitle, creditCardApplicationFormScreen.toolbarTitle) && Intrinsics.m123810e(this.title, creditCardApplicationFormScreen.title) && Intrinsics.m123810e(this.subtitles, creditCardApplicationFormScreen.subtitles) && Intrinsics.m123810e(this.requiredLabel, creditCardApplicationFormScreen.requiredLabel) && Intrinsics.m123810e(this.header, creditCardApplicationFormScreen.header) && Intrinsics.m123810e(this.modules, creditCardApplicationFormScreen.modules) && Intrinsics.m123810e(this.inactivityAndTimeout, creditCardApplicationFormScreen.inactivityAndTimeout) && Intrinsics.m123810e(this.earlyExitDialog, creditCardApplicationFormScreen.earlyExitDialog) && Intrinsics.m123810e(this.consentAndCta, creditCardApplicationFormScreen.consentAndCta);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final RequiredLabel getRequiredLabel() {
        return this.requiredLabel;
    }

    /* renamed from: g */
    public final List<String> m199351g() {
        return this.subtitles;
    }

    /* renamed from: h, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.toolbarTitle.hashCode() * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.subtitles;
        int iHashCode3 = (((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31) + this.requiredLabel.hashCode()) * 31;
        Header header = this.header;
        return ((((((((iHashCode3 + (header != null ? header.hashCode() : 0)) * 31) + this.modules.hashCode()) * 31) + this.inactivityAndTimeout.hashCode()) * 31) + this.earlyExitDialog.hashCode()) * 31) + this.consentAndCta.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getToolbarTitle() {
        return this.toolbarTitle;
    }

    @NotNull
    public String toString() {
        return "CreditCardApplicationFormScreen(toolbarTitle=" + this.toolbarTitle + ", title=" + this.title + ", subtitles=" + this.subtitles + ", requiredLabel=" + this.requiredLabel + ", header=" + this.header + ", modules=" + this.modules + ", inactivityAndTimeout=" + this.inactivityAndTimeout + ", earlyExitDialog=" + this.earlyExitDialog + ", consentAndCta=" + this.consentAndCta + ")";
    }
}
