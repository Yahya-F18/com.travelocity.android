package p251fw;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: IdentitySpannableTextField.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0018\u001c\u001fB1\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019¨\u0006 "}, m122960d2 = {"Lfw/e6;", "Lma/m0;", "", "Lfw/e6$a;", "interactionAnalytics", "Lfw/e6$c;", TextNodeElement.JSON_PROPERTY_TEXT, "Lfw/e6$b;", "linkAnalytics", "<init>", "(Ljava/util/List;Lfw/e6$c;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Lfw/e6$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lfw/e6$c;", PhoneLaunchActivity.TAG, "b", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fw.e6, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class IdentitySpannableTextField implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<InteractionAnalytic> interactionAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Text text;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<LinkAnalytic> linkAnalytics;

    /* compiled from: IdentitySpannableTextField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfw/e6$a;", "", "", "__typename", "Lfw/v7;", "loginAnalyticsInteractionEvent", "<init>", "(Ljava/lang/String;Lfw/v7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/v7;", "()Lfw/v7;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fw.e6$a, reason: from toString */
    public static final /* data */ class InteractionAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent;

        public InteractionAnalytic(@NotNull String __typename, LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.loginAnalyticsInteractionEvent = loginAnalyticsInteractionEvent;
        }

        /* renamed from: a, reason: from getter */
        public final LoginAnalyticsInteractionEvent getLoginAnalyticsInteractionEvent() {
            return this.loginAnalyticsInteractionEvent;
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
            if (!(other instanceof InteractionAnalytic)) {
                return false;
            }
            InteractionAnalytic interactionAnalytic = (InteractionAnalytic) other;
            return Intrinsics.m123810e(this.__typename, interactionAnalytic.__typename) && Intrinsics.m123810e(this.loginAnalyticsInteractionEvent, interactionAnalytic.loginAnalyticsInteractionEvent);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent = this.loginAnalyticsInteractionEvent;
            return iHashCode + (loginAnalyticsInteractionEvent == null ? 0 : loginAnalyticsInteractionEvent.hashCode());
        }

        @NotNull
        public String toString() {
            return "InteractionAnalytic(__typename=" + this.__typename + ", loginAnalyticsInteractionEvent=" + this.loginAnalyticsInteractionEvent + ")";
        }
    }

    /* compiled from: IdentitySpannableTextField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfw/e6$b;", "", "", "__typename", "Lfw/w0;", "identityAnalyticsPair", "<init>", "(Ljava/lang/String;Lfw/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/w0;", "()Lfw/w0;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fw.e6$b, reason: from toString */
    public static final /* data */ class LinkAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityAnalyticsPair identityAnalyticsPair;

        public LinkAnalytic(@NotNull String __typename, @NotNull IdentityAnalyticsPair identityAnalyticsPair) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identityAnalyticsPair, "identityAnalyticsPair");
            this.__typename = __typename;
            this.identityAnalyticsPair = identityAnalyticsPair;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityAnalyticsPair getIdentityAnalyticsPair() {
            return this.identityAnalyticsPair;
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
            if (!(other instanceof LinkAnalytic)) {
                return false;
            }
            LinkAnalytic linkAnalytic = (LinkAnalytic) other;
            return Intrinsics.m123810e(this.__typename, linkAnalytic.__typename) && Intrinsics.m123810e(this.identityAnalyticsPair, linkAnalytic.identityAnalyticsPair);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identityAnalyticsPair.hashCode();
        }

        @NotNull
        public String toString() {
            return "LinkAnalytic(__typename=" + this.__typename + ", identityAnalyticsPair=" + this.identityAnalyticsPair + ")";
        }
    }

    /* compiled from: IdentitySpannableTextField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfw/e6$c;", "", "", "__typename", "Lfw/h0;", "eGDSSpannableText", "<init>", "(Ljava/lang/String;Lfw/h0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/h0;", "()Lfw/h0;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fw.e6$c, reason: from toString */
    public static final /* data */ class Text {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSSpannableText eGDSSpannableText;

        public Text(@NotNull String __typename, @NotNull EGDSSpannableText eGDSSpannableText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSSpannableText, "eGDSSpannableText");
            this.__typename = __typename;
            this.eGDSSpannableText = eGDSSpannableText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSSpannableText getEGDSSpannableText() {
            return this.eGDSSpannableText;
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
            if (!(other instanceof Text)) {
                return false;
            }
            Text text = (Text) other;
            return Intrinsics.m123810e(this.__typename, text.__typename) && Intrinsics.m123810e(this.eGDSSpannableText, text.eGDSSpannableText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSSpannableText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Text(__typename=" + this.__typename + ", eGDSSpannableText=" + this.eGDSSpannableText + ")";
        }
    }

    public IdentitySpannableTextField(List<InteractionAnalytic> list, Text text, List<LinkAnalytic> list2) {
        this.interactionAnalytics = list;
        this.text = text;
        this.linkAnalytics = list2;
    }

    /* renamed from: a */
    public final List<InteractionAnalytic> m83802a() {
        return this.interactionAnalytics;
    }

    /* renamed from: b */
    public final List<LinkAnalytic> m83803b() {
        return this.linkAnalytics;
    }

    /* renamed from: c, reason: from getter */
    public final Text getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentitySpannableTextField)) {
            return false;
        }
        IdentitySpannableTextField identitySpannableTextField = (IdentitySpannableTextField) other;
        return Intrinsics.m123810e(this.interactionAnalytics, identitySpannableTextField.interactionAnalytics) && Intrinsics.m123810e(this.text, identitySpannableTextField.text) && Intrinsics.m123810e(this.linkAnalytics, identitySpannableTextField.linkAnalytics);
    }

    public int hashCode() {
        List<InteractionAnalytic> list = this.interactionAnalytics;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Text text = this.text;
        int iHashCode2 = (iHashCode + (text == null ? 0 : text.hashCode())) * 31;
        List<LinkAnalytic> list2 = this.linkAnalytics;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "IdentitySpannableTextField(interactionAnalytics=" + this.interactionAnalytics + ", text=" + this.text + ", linkAnalytics=" + this.linkAnalytics + ")";
    }
}
