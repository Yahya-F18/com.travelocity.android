package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ge.EgdsGraphicText;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardInactivityAndTimeout.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u0015\u0018\u0017\u001c\u0019B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0015\u0010 ¨\u0006!"}, m122960d2 = {"Lre/oo;", "Lma/m0;", "", "inactivityWarningSeconds", "expiringSessionTimerSeconds", "Lre/oo$d;", "inactivityWarningScreen", "Lre/oo$e;", "sessionTimeoutScreen", "<init>", "(IILre/oo$d;Lre/oo$e;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "Lre/oo$d;", "b", "()Lre/oo$d;", "g", "Lre/oo$e;", "()Lre/oo$e;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.oo, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class CreditCardInactivityAndTimeout implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int inactivityWarningSeconds;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int expiringSessionTimerSeconds;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final InactivityWarningScreen inactivityWarningScreen;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final SessionTimeoutScreen sessionTimeoutScreen;

    /* compiled from: CreditCardInactivityAndTimeout.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/oo$a;", "", "", "__typename", "Lre/mn;", "creditCardCtaButton", "<init>", "(Ljava/lang/String;Lre/mn;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/mn;", "()Lre/mn;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.oo$a, reason: from toString */
    public static final /* data */ class Button1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardCtaButton creditCardCtaButton;

        public Button1(@NotNull String __typename, @NotNull CreditCardCtaButton creditCardCtaButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(creditCardCtaButton, "creditCardCtaButton");
            this.__typename = __typename;
            this.creditCardCtaButton = creditCardCtaButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CreditCardCtaButton getCreditCardCtaButton() {
            return this.creditCardCtaButton;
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
            if (!(other instanceof Button1)) {
                return false;
            }
            Button1 button1 = (Button1) other;
            return Intrinsics.m123810e(this.__typename, button1.__typename) && Intrinsics.m123810e(this.creditCardCtaButton, button1.creditCardCtaButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.creditCardCtaButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "Button1(__typename=" + this.__typename + ", creditCardCtaButton=" + this.creditCardCtaButton + ")";
        }
    }

    /* compiled from: CreditCardInactivityAndTimeout.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/oo$b;", "", "", "__typename", "Lre/mn;", "creditCardCtaButton", "<init>", "(Ljava/lang/String;Lre/mn;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/mn;", "()Lre/mn;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.oo$b, reason: from toString */
    public static final /* data */ class Button {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardCtaButton creditCardCtaButton;

        public Button(@NotNull String __typename, @NotNull CreditCardCtaButton creditCardCtaButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(creditCardCtaButton, "creditCardCtaButton");
            this.__typename = __typename;
            this.creditCardCtaButton = creditCardCtaButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CreditCardCtaButton getCreditCardCtaButton() {
            return this.creditCardCtaButton;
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
            if (!(other instanceof Button)) {
                return false;
            }
            Button button = (Button) other;
            return Intrinsics.m123810e(this.__typename, button.__typename) && Intrinsics.m123810e(this.creditCardCtaButton, button.creditCardCtaButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.creditCardCtaButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "Button(__typename=" + this.__typename + ", creditCardCtaButton=" + this.creditCardCtaButton + ")";
        }
    }

    /* compiled from: CreditCardInactivityAndTimeout.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/oo$c;", "", "", "__typename", "Lge/c4;", "egdsGraphicText", "<init>", "(Ljava/lang/String;Lge/c4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/c4;", "()Lge/c4;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.oo$c, reason: from toString */
    public static final /* data */ class Counter {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsGraphicText egdsGraphicText;

        public Counter(@NotNull String __typename, @NotNull EgdsGraphicText egdsGraphicText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsGraphicText, "egdsGraphicText");
            this.__typename = __typename;
            this.egdsGraphicText = egdsGraphicText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsGraphicText getEgdsGraphicText() {
            return this.egdsGraphicText;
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
            if (!(other instanceof Counter)) {
                return false;
            }
            Counter counter = (Counter) other;
            return Intrinsics.m123810e(this.__typename, counter.__typename) && Intrinsics.m123810e(this.egdsGraphicText, counter.egdsGraphicText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsGraphicText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Counter(__typename=" + this.__typename + ", egdsGraphicText=" + this.egdsGraphicText + ")";
        }
    }

    /* compiled from: CreditCardInactivityAndTimeout.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0015\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lre/oo$d;", "", "", "title", "content", "Lre/oo$c;", "counter", "", "Lre/oo$b;", OTUXParamsKeys.OT_UX_BUTTONS, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lre/oo$c;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lre/oo$c;", "()Lre/oo$c;", "Ljava/util/List;", "()Ljava/util/List;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.oo$d, reason: from toString */
    public static final /* data */ class InactivityWarningScreen {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String content;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Counter counter;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Button> buttons;

        public InactivityWarningScreen(@NotNull String title, @NotNull String content, @NotNull Counter counter, @NotNull List<Button> buttons) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(counter, "counter");
            Intrinsics.checkNotNullParameter(buttons, "buttons");
            this.title = title;
            this.content = content;
            this.counter = counter;
            this.buttons = buttons;
        }

        @NotNull
        /* renamed from: a */
        public final List<Button> m202158a() {
            return this.buttons;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Counter getCounter() {
            return this.counter;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InactivityWarningScreen)) {
                return false;
            }
            InactivityWarningScreen inactivityWarningScreen = (InactivityWarningScreen) other;
            return Intrinsics.m123810e(this.title, inactivityWarningScreen.title) && Intrinsics.m123810e(this.content, inactivityWarningScreen.content) && Intrinsics.m123810e(this.counter, inactivityWarningScreen.counter) && Intrinsics.m123810e(this.buttons, inactivityWarningScreen.buttons);
        }

        public int hashCode() {
            return (((((this.title.hashCode() * 31) + this.content.hashCode()) * 31) + this.counter.hashCode()) * 31) + this.buttons.hashCode();
        }

        @NotNull
        public String toString() {
            return "InactivityWarningScreen(title=" + this.title + ", content=" + this.content + ", counter=" + this.counter + ", buttons=" + this.buttons + ")";
        }
    }

    /* compiled from: CreditCardInactivityAndTimeout.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lre/oo$e;", "", "", "title", "content", "", "Lre/oo$a;", OTUXParamsKeys.OT_UX_BUTTONS, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljava/util/List;", "()Ljava/util/List;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.oo$e, reason: from toString */
    public static final /* data */ class SessionTimeoutScreen {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String content;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Button1> buttons;

        public SessionTimeoutScreen(@NotNull String title, @NotNull String content, @NotNull List<Button1> buttons) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(buttons, "buttons");
            this.title = title;
            this.content = content;
            this.buttons = buttons;
        }

        @NotNull
        /* renamed from: a */
        public final List<Button1> m202162a() {
            return this.buttons;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SessionTimeoutScreen)) {
                return false;
            }
            SessionTimeoutScreen sessionTimeoutScreen = (SessionTimeoutScreen) other;
            return Intrinsics.m123810e(this.title, sessionTimeoutScreen.title) && Intrinsics.m123810e(this.content, sessionTimeoutScreen.content) && Intrinsics.m123810e(this.buttons, sessionTimeoutScreen.buttons);
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.content.hashCode()) * 31) + this.buttons.hashCode();
        }

        @NotNull
        public String toString() {
            return "SessionTimeoutScreen(title=" + this.title + ", content=" + this.content + ", buttons=" + this.buttons + ")";
        }
    }

    public CreditCardInactivityAndTimeout(int i14, int i15, @NotNull InactivityWarningScreen inactivityWarningScreen, @NotNull SessionTimeoutScreen sessionTimeoutScreen) {
        Intrinsics.checkNotNullParameter(inactivityWarningScreen, "inactivityWarningScreen");
        Intrinsics.checkNotNullParameter(sessionTimeoutScreen, "sessionTimeoutScreen");
        this.inactivityWarningSeconds = i14;
        this.expiringSessionTimerSeconds = i15;
        this.inactivityWarningScreen = inactivityWarningScreen;
        this.sessionTimeoutScreen = sessionTimeoutScreen;
    }

    /* renamed from: a, reason: from getter */
    public final int getExpiringSessionTimerSeconds() {
        return this.expiringSessionTimerSeconds;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final InactivityWarningScreen getInactivityWarningScreen() {
        return this.inactivityWarningScreen;
    }

    /* renamed from: c, reason: from getter */
    public final int getInactivityWarningSeconds() {
        return this.inactivityWarningSeconds;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final SessionTimeoutScreen getSessionTimeoutScreen() {
        return this.sessionTimeoutScreen;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreditCardInactivityAndTimeout)) {
            return false;
        }
        CreditCardInactivityAndTimeout creditCardInactivityAndTimeout = (CreditCardInactivityAndTimeout) other;
        return this.inactivityWarningSeconds == creditCardInactivityAndTimeout.inactivityWarningSeconds && this.expiringSessionTimerSeconds == creditCardInactivityAndTimeout.expiringSessionTimerSeconds && Intrinsics.m123810e(this.inactivityWarningScreen, creditCardInactivityAndTimeout.inactivityWarningScreen) && Intrinsics.m123810e(this.sessionTimeoutScreen, creditCardInactivityAndTimeout.sessionTimeoutScreen);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.inactivityWarningSeconds) * 31) + Integer.hashCode(this.expiringSessionTimerSeconds)) * 31) + this.inactivityWarningScreen.hashCode()) * 31) + this.sessionTimeoutScreen.hashCode();
    }

    @NotNull
    public String toString() {
        return "CreditCardInactivityAndTimeout(inactivityWarningSeconds=" + this.inactivityWarningSeconds + ", expiringSessionTimerSeconds=" + this.expiringSessionTimerSeconds + ", inactivityWarningScreen=" + this.inactivityWarningScreen + ", sessionTimeoutScreen=" + this.sessionTimeoutScreen + ")";
    }
}
