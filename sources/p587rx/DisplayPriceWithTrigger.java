package p587rx;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import re.UiTertiaryButtonFragment;
import sy.LodgingDialogTriggerMessage;

/* compiled from: DisplayPriceWithTrigger.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001:\u0004\u0016\u001a\u001e\u0014B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u000b¨\u0006\u001f"}, m122960d2 = {"Lrx/g8;", "Lma/m0;", "Lrx/g8$a;", "disclaimer", "Lrx/g8$b;", AppsFlyerConstants.PRICE, "", "role", "<init>", "(Lrx/g8$a;Lrx/g8$b;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lrx/g8$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lrx/g8$a;", "e", "Lrx/g8$b;", "b", "()Lrx/g8$b;", PhoneLaunchActivity.TAG, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rx.g8, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class DisplayPriceWithTrigger implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Disclaimer disclaimer;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Price price;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String role;

    /* compiled from: DisplayPriceWithTrigger.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u001cR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f¨\u0006 "}, m122960d2 = {"Lrx/g8$a;", "", "", "", "content", "title", "Lrx/g8$c;", "tertiaryUIButton", "Lrx/g8$d;", "trigger", "<init>", "(Ljava/util/List;Ljava/lang/String;Lrx/g8$c;Lrx/g8$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lrx/g8$c;", "()Lrx/g8$c;", "d", "Lrx/g8$d;", "()Lrx/g8$d;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.g8$a, reason: from toString */
    public static final /* data */ class Disclaimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> content;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String title;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final TertiaryUIButton tertiaryUIButton;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Trigger trigger;

        public Disclaimer(@NotNull List<String> content, String str, TertiaryUIButton tertiaryUIButton, @NotNull Trigger trigger) {
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(trigger, "trigger");
            this.content = content;
            this.title = str;
            this.tertiaryUIButton = tertiaryUIButton;
            this.trigger = trigger;
        }

        @NotNull
        /* renamed from: a */
        public final List<String> m208261a() {
            return this.content;
        }

        /* renamed from: b, reason: from getter */
        public final TertiaryUIButton getTertiaryUIButton() {
            return this.tertiaryUIButton;
        }

        /* renamed from: c, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final Trigger getTrigger() {
            return this.trigger;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Disclaimer)) {
                return false;
            }
            Disclaimer disclaimer = (Disclaimer) other;
            return Intrinsics.m123810e(this.content, disclaimer.content) && Intrinsics.m123810e(this.title, disclaimer.title) && Intrinsics.m123810e(this.tertiaryUIButton, disclaimer.tertiaryUIButton) && Intrinsics.m123810e(this.trigger, disclaimer.trigger);
        }

        public int hashCode() {
            int iHashCode = this.content.hashCode() * 31;
            String str = this.title;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            TertiaryUIButton tertiaryUIButton = this.tertiaryUIButton;
            return ((iHashCode2 + (tertiaryUIButton != null ? tertiaryUIButton.hashCode() : 0)) * 31) + this.trigger.hashCode();
        }

        @NotNull
        public String toString() {
            return "Disclaimer(content=" + this.content + ", title=" + this.title + ", tertiaryUIButton=" + this.tertiaryUIButton + ", trigger=" + this.trigger + ")";
        }
    }

    /* compiled from: DisplayPriceWithTrigger.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lrx/g8$b;", "", "", "formatted", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.g8$b, reason: from toString */
    public static final /* data */ class Price {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String formatted;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String accessibilityLabel;

        public Price(@NotNull String formatted, String str) {
            Intrinsics.checkNotNullParameter(formatted, "formatted");
            this.formatted = formatted;
            this.accessibilityLabel = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibilityLabel() {
            return this.accessibilityLabel;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getFormatted() {
            return this.formatted;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Price)) {
                return false;
            }
            Price price = (Price) other;
            return Intrinsics.m123810e(this.formatted, price.formatted) && Intrinsics.m123810e(this.accessibilityLabel, price.accessibilityLabel);
        }

        public int hashCode() {
            int iHashCode = this.formatted.hashCode() * 31;
            String str = this.accessibilityLabel;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Price(formatted=" + this.formatted + ", accessibilityLabel=" + this.accessibilityLabel + ")";
        }
    }

    /* compiled from: DisplayPriceWithTrigger.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/g8$c;", "", "", "__typename", "Lre/ef0;", "uiTertiaryButtonFragment", "<init>", "(Ljava/lang/String;Lre/ef0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/ef0;", "()Lre/ef0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.g8$c, reason: from toString */
    public static final /* data */ class TertiaryUIButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UiTertiaryButtonFragment uiTertiaryButtonFragment;

        public TertiaryUIButton(@NotNull String __typename, @NotNull UiTertiaryButtonFragment uiTertiaryButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uiTertiaryButtonFragment, "uiTertiaryButtonFragment");
            this.__typename = __typename;
            this.uiTertiaryButtonFragment = uiTertiaryButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UiTertiaryButtonFragment getUiTertiaryButtonFragment() {
            return this.uiTertiaryButtonFragment;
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
            if (!(other instanceof TertiaryUIButton)) {
                return false;
            }
            TertiaryUIButton tertiaryUIButton = (TertiaryUIButton) other;
            return Intrinsics.m123810e(this.__typename, tertiaryUIButton.__typename) && Intrinsics.m123810e(this.uiTertiaryButtonFragment, tertiaryUIButton.uiTertiaryButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uiTertiaryButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "TertiaryUIButton(__typename=" + this.__typename + ", uiTertiaryButtonFragment=" + this.uiTertiaryButtonFragment + ")";
        }
    }

    /* compiled from: DisplayPriceWithTrigger.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/g8$d;", "", "", "__typename", "Lsy/y5;", "lodgingDialogTriggerMessage", "<init>", "(Ljava/lang/String;Lsy/y5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/y5;", "()Lsy/y5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.g8$d, reason: from toString */
    public static final /* data */ class Trigger {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingDialogTriggerMessage lodgingDialogTriggerMessage;

        public Trigger(@NotNull String __typename, @NotNull LodgingDialogTriggerMessage lodgingDialogTriggerMessage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingDialogTriggerMessage, "lodgingDialogTriggerMessage");
            this.__typename = __typename;
            this.lodgingDialogTriggerMessage = lodgingDialogTriggerMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingDialogTriggerMessage getLodgingDialogTriggerMessage() {
            return this.lodgingDialogTriggerMessage;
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
            if (!(other instanceof Trigger)) {
                return false;
            }
            Trigger trigger = (Trigger) other;
            return Intrinsics.m123810e(this.__typename, trigger.__typename) && Intrinsics.m123810e(this.lodgingDialogTriggerMessage, trigger.lodgingDialogTriggerMessage);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingDialogTriggerMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "Trigger(__typename=" + this.__typename + ", lodgingDialogTriggerMessage=" + this.lodgingDialogTriggerMessage + ")";
        }
    }

    public DisplayPriceWithTrigger(Disclaimer disclaimer, @NotNull Price price, @NotNull String role) {
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(role, "role");
        this.disclaimer = disclaimer;
        this.price = price;
        this.role = role;
    }

    /* renamed from: a, reason: from getter */
    public final Disclaimer getDisclaimer() {
        return this.disclaimer;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Price getPrice() {
        return this.price;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getRole() {
        return this.role;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisplayPriceWithTrigger)) {
            return false;
        }
        DisplayPriceWithTrigger displayPriceWithTrigger = (DisplayPriceWithTrigger) other;
        return Intrinsics.m123810e(this.disclaimer, displayPriceWithTrigger.disclaimer) && Intrinsics.m123810e(this.price, displayPriceWithTrigger.price) && Intrinsics.m123810e(this.role, displayPriceWithTrigger.role);
    }

    public int hashCode() {
        Disclaimer disclaimer = this.disclaimer;
        return ((((disclaimer == null ? 0 : disclaimer.hashCode()) * 31) + this.price.hashCode()) * 31) + this.role.hashCode();
    }

    @NotNull
    public String toString() {
        return "DisplayPriceWithTrigger(disclaimer=" + this.disclaimer + ", price=" + this.price + ", role=" + this.role + ")";
    }
}
