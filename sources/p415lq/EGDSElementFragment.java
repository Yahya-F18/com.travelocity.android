package p415lq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge.EgdsBulletedList;
import ge.EgdsStandardLink;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.io0;
import md0.um0;
import org.jetbrains.annotations.NotNull;
import p783yo.FlightsSpannableText;

/* compiled from: EGDSElementFragment.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\b\u0086\b\u0018\u00002\u00020\u0001:\u0002:.Bi\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b'\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b+\u00100\u001a\u0004\b1\u00102R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b1\u00103\u001a\u0004\b4\u00105R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b$\u00106\u001a\u0004\b%\u00107R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b)\u0010>R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b\"\u0010A¨\u0006B"}, m122960d2 = {"Llq/k0;", "Lma/m0;", "", "__typename", "Llq/k0$a;", "onEGDSHeading", "Llq/k0$b;", "onEGDSParagraph", "Lge/x7;", "egdsStandardLink", "Llq/ki;", "uIMessagingCardFragment", "Llq/q1;", "flightsActionButtonFragment", "Llq/j5;", "flightsDialogTriggerFragment", "Lge/j1;", "egdsBulletedList", "Lyo/a;", "flightsSpannableText", "Llq/d2;", "flightsActionLinkFragment", "<init>", "(Ljava/lang/String;Llq/k0$a;Llq/k0$b;Lge/x7;Llq/ki;Llq/q1;Llq/j5;Lge/j1;Lyo/a;Llq/d2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "j", "e", "Llq/k0$a;", "g", "()Llq/k0$a;", PhoneLaunchActivity.TAG, "Llq/k0$b;", "h", "()Llq/k0$b;", "Lge/x7;", "b", "()Lge/x7;", "Llq/ki;", "i", "()Llq/ki;", "Llq/q1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Llq/q1;", "Llq/j5;", "()Llq/j5;", "k", "Lge/j1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lge/j1;", "l", "Lyo/a;", "()Lyo/a;", "m", "Llq/d2;", "()Llq/d2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.k0, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class EGDSElementFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final OnEGDSHeading onEGDSHeading;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final OnEGDSParagraph onEGDSParagraph;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final EgdsStandardLink egdsStandardLink;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final UIMessagingCardFragment uIMessagingCardFragment;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final FlightsActionButtonFragment flightsActionButtonFragment;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final FlightsDialogTriggerFragment flightsDialogTriggerFragment;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final EgdsBulletedList egdsBulletedList;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final FlightsSpannableText flightsSpannableText;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final FlightsActionLinkFragment flightsActionLinkFragment;

    /* compiled from: EGDSElementFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0018"}, m122960d2 = {"Llq/k0$a;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd0/um0;", "headingType", "<init>", "(Ljava/lang/String;Lmd0/um0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/um0;", "()Lmd0/um0;", "getHeadingType$annotations", "()V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.k0$a, reason: from toString */
    public static final /* data */ class OnEGDSHeading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final um0 headingType;

        public OnEGDSHeading(@NotNull String text, um0 um0Var) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.headingType = um0Var;
        }

        /* renamed from: a, reason: from getter */
        public final um0 getHeadingType() {
            return this.headingType;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnEGDSHeading)) {
                return false;
            }
            OnEGDSHeading onEGDSHeading = (OnEGDSHeading) other;
            return Intrinsics.m123810e(this.text, onEGDSHeading.text) && this.headingType == onEGDSHeading.headingType;
        }

        public int hashCode() {
            int iHashCode = this.text.hashCode() * 31;
            um0 um0Var = this.headingType;
            return iHashCode + (um0Var == null ? 0 : um0Var.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnEGDSHeading(text=" + this.text + ", headingType=" + this.headingType + ")";
        }
    }

    /* compiled from: EGDSElementFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/k0$b;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd0/io0;", "style", "<init>", "(Ljava/lang/String;Lmd0/io0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/io0;", "()Lmd0/io0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.k0$b, reason: from toString */
    public static final /* data */ class OnEGDSParagraph {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final io0 style;

        public OnEGDSParagraph(@NotNull String text, @NotNull io0 style) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(style, "style");
            this.text = text;
            this.style = style;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final io0 getStyle() {
            return this.style;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnEGDSParagraph)) {
                return false;
            }
            OnEGDSParagraph onEGDSParagraph = (OnEGDSParagraph) other;
            return Intrinsics.m123810e(this.text, onEGDSParagraph.text) && this.style == onEGDSParagraph.style;
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.style.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSParagraph(text=" + this.text + ", style=" + this.style + ")";
        }
    }

    public EGDSElementFragment(@NotNull String __typename, OnEGDSHeading onEGDSHeading, OnEGDSParagraph onEGDSParagraph, EgdsStandardLink egdsStandardLink, UIMessagingCardFragment uIMessagingCardFragment, FlightsActionButtonFragment flightsActionButtonFragment, FlightsDialogTriggerFragment flightsDialogTriggerFragment, EgdsBulletedList egdsBulletedList, FlightsSpannableText c85790a, FlightsActionLinkFragment flightsActionLinkFragment) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.onEGDSHeading = onEGDSHeading;
        this.onEGDSParagraph = onEGDSParagraph;
        this.egdsStandardLink = egdsStandardLink;
        this.uIMessagingCardFragment = uIMessagingCardFragment;
        this.flightsActionButtonFragment = flightsActionButtonFragment;
        this.flightsDialogTriggerFragment = flightsDialogTriggerFragment;
        this.egdsBulletedList = egdsBulletedList;
        this.flightsSpannableText = c85790a;
        this.flightsActionLinkFragment = flightsActionLinkFragment;
    }

    /* renamed from: a, reason: from getter */
    public final EgdsBulletedList getEgdsBulletedList() {
        return this.egdsBulletedList;
    }

    /* renamed from: b, reason: from getter */
    public final EgdsStandardLink getEgdsStandardLink() {
        return this.egdsStandardLink;
    }

    /* renamed from: c, reason: from getter */
    public final FlightsActionButtonFragment getFlightsActionButtonFragment() {
        return this.flightsActionButtonFragment;
    }

    /* renamed from: d, reason: from getter */
    public final FlightsActionLinkFragment getFlightsActionLinkFragment() {
        return this.flightsActionLinkFragment;
    }

    /* renamed from: e, reason: from getter */
    public final FlightsDialogTriggerFragment getFlightsDialogTriggerFragment() {
        return this.flightsDialogTriggerFragment;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSElementFragment)) {
            return false;
        }
        EGDSElementFragment eGDSElementFragment = (EGDSElementFragment) other;
        return Intrinsics.m123810e(this.__typename, eGDSElementFragment.__typename) && Intrinsics.m123810e(this.onEGDSHeading, eGDSElementFragment.onEGDSHeading) && Intrinsics.m123810e(this.onEGDSParagraph, eGDSElementFragment.onEGDSParagraph) && Intrinsics.m123810e(this.egdsStandardLink, eGDSElementFragment.egdsStandardLink) && Intrinsics.m123810e(this.uIMessagingCardFragment, eGDSElementFragment.uIMessagingCardFragment) && Intrinsics.m123810e(this.flightsActionButtonFragment, eGDSElementFragment.flightsActionButtonFragment) && Intrinsics.m123810e(this.flightsDialogTriggerFragment, eGDSElementFragment.flightsDialogTriggerFragment) && Intrinsics.m123810e(this.egdsBulletedList, eGDSElementFragment.egdsBulletedList) && Intrinsics.m123810e(this.flightsSpannableText, eGDSElementFragment.flightsSpannableText) && Intrinsics.m123810e(this.flightsActionLinkFragment, eGDSElementFragment.flightsActionLinkFragment);
    }

    /* renamed from: f, reason: from getter */
    public final FlightsSpannableText getFlightsSpannableText() {
        return this.flightsSpannableText;
    }

    /* renamed from: g, reason: from getter */
    public final OnEGDSHeading getOnEGDSHeading() {
        return this.onEGDSHeading;
    }

    /* renamed from: h, reason: from getter */
    public final OnEGDSParagraph getOnEGDSParagraph() {
        return this.onEGDSParagraph;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        OnEGDSHeading onEGDSHeading = this.onEGDSHeading;
        int iHashCode2 = (iHashCode + (onEGDSHeading == null ? 0 : onEGDSHeading.hashCode())) * 31;
        OnEGDSParagraph onEGDSParagraph = this.onEGDSParagraph;
        int iHashCode3 = (iHashCode2 + (onEGDSParagraph == null ? 0 : onEGDSParagraph.hashCode())) * 31;
        EgdsStandardLink egdsStandardLink = this.egdsStandardLink;
        int iHashCode4 = (iHashCode3 + (egdsStandardLink == null ? 0 : egdsStandardLink.hashCode())) * 31;
        UIMessagingCardFragment uIMessagingCardFragment = this.uIMessagingCardFragment;
        int iHashCode5 = (iHashCode4 + (uIMessagingCardFragment == null ? 0 : uIMessagingCardFragment.hashCode())) * 31;
        FlightsActionButtonFragment flightsActionButtonFragment = this.flightsActionButtonFragment;
        int iHashCode6 = (iHashCode5 + (flightsActionButtonFragment == null ? 0 : flightsActionButtonFragment.hashCode())) * 31;
        FlightsDialogTriggerFragment flightsDialogTriggerFragment = this.flightsDialogTriggerFragment;
        int iHashCode7 = (iHashCode6 + (flightsDialogTriggerFragment == null ? 0 : flightsDialogTriggerFragment.hashCode())) * 31;
        EgdsBulletedList egdsBulletedList = this.egdsBulletedList;
        int iHashCode8 = (iHashCode7 + (egdsBulletedList == null ? 0 : egdsBulletedList.hashCode())) * 31;
        FlightsSpannableText c85790a = this.flightsSpannableText;
        int iHashCode9 = (iHashCode8 + (c85790a == null ? 0 : c85790a.hashCode())) * 31;
        FlightsActionLinkFragment flightsActionLinkFragment = this.flightsActionLinkFragment;
        return iHashCode9 + (flightsActionLinkFragment != null ? flightsActionLinkFragment.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final UIMessagingCardFragment getUIMessagingCardFragment() {
        return this.uIMessagingCardFragment;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "EGDSElementFragment(__typename=" + this.__typename + ", onEGDSHeading=" + this.onEGDSHeading + ", onEGDSParagraph=" + this.onEGDSParagraph + ", egdsStandardLink=" + this.egdsStandardLink + ", uIMessagingCardFragment=" + this.uIMessagingCardFragment + ", flightsActionButtonFragment=" + this.flightsActionButtonFragment + ", flightsDialogTriggerFragment=" + this.flightsDialogTriggerFragment + ", egdsBulletedList=" + this.egdsBulletedList + ", flightsSpannableText=" + this.flightsSpannableText + ", flightsActionLinkFragment=" + this.flightsActionLinkFragment + ")";
    }
}
