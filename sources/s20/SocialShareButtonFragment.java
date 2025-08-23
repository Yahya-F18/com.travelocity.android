package s20;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsOverlayButton;
import ke.UITertiaryButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SocialShareButtonFragment.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001:\u0005\u0018\u001b\u001d\u0014\u0016B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\u000b¨\u0006\u001e"}, m122960d2 = {"Ls20/j0;", "Lma/m0;", "", "__typename", "Ls20/j0$a;", "button", "clickAnalytics", "impressionAnalytics", "<init>", "(Ljava/lang/String;Ls20/j0$a;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Ls20/j0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ls20/j0$a;", PhoneLaunchActivity.TAG, "b", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s20.j0, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class SocialShareButtonFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Button button;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String clickAnalytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String impressionAnalytics;

    /* compiled from: SocialShareButtonFragment.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0017\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001d\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0019\u0010#\u001a\u0004\b \u0010$¨\u0006%"}, m122960d2 = {"Ls20/j0$a;", "", "", "__typename", "Ls20/j0$b;", "onEGDSOverlayButton", "Ls20/j0$c;", "onUIPrimaryButton", "Ls20/j0$d;", "onUISecondaryButton", "Ls20/j0$e;", "onUITertiaryButton", "<init>", "(Ljava/lang/String;Ls20/j0$b;Ls20/j0$c;Ls20/j0$d;Ls20/j0$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "Ls20/j0$b;", "()Ls20/j0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ls20/j0$c;", "()Ls20/j0$c;", "d", "Ls20/j0$d;", "()Ls20/j0$d;", "Ls20/j0$e;", "()Ls20/j0$e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s20.j0$a, reason: from toString */
    public static final /* data */ class Button {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnEGDSOverlayButton onEGDSOverlayButton;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnUIPrimaryButton onUIPrimaryButton;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final OnUISecondaryButton onUISecondaryButton;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final OnUITertiaryButton onUITertiaryButton;

        public Button(@NotNull String __typename, OnEGDSOverlayButton onEGDSOverlayButton, OnUIPrimaryButton onUIPrimaryButton, OnUISecondaryButton onUISecondaryButton, OnUITertiaryButton onUITertiaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onEGDSOverlayButton = onEGDSOverlayButton;
            this.onUIPrimaryButton = onUIPrimaryButton;
            this.onUISecondaryButton = onUISecondaryButton;
            this.onUITertiaryButton = onUITertiaryButton;
        }

        /* renamed from: a, reason: from getter */
        public final OnEGDSOverlayButton getOnEGDSOverlayButton() {
            return this.onEGDSOverlayButton;
        }

        /* renamed from: b, reason: from getter */
        public final OnUIPrimaryButton getOnUIPrimaryButton() {
            return this.onUIPrimaryButton;
        }

        /* renamed from: c, reason: from getter */
        public final OnUISecondaryButton getOnUISecondaryButton() {
            return this.onUISecondaryButton;
        }

        /* renamed from: d, reason: from getter */
        public final OnUITertiaryButton getOnUITertiaryButton() {
            return this.onUITertiaryButton;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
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
            return Intrinsics.m123810e(this.__typename, button.__typename) && Intrinsics.m123810e(this.onEGDSOverlayButton, button.onEGDSOverlayButton) && Intrinsics.m123810e(this.onUIPrimaryButton, button.onUIPrimaryButton) && Intrinsics.m123810e(this.onUISecondaryButton, button.onUISecondaryButton) && Intrinsics.m123810e(this.onUITertiaryButton, button.onUITertiaryButton);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnEGDSOverlayButton onEGDSOverlayButton = this.onEGDSOverlayButton;
            int iHashCode2 = (iHashCode + (onEGDSOverlayButton == null ? 0 : onEGDSOverlayButton.hashCode())) * 31;
            OnUIPrimaryButton onUIPrimaryButton = this.onUIPrimaryButton;
            int iHashCode3 = (iHashCode2 + (onUIPrimaryButton == null ? 0 : onUIPrimaryButton.hashCode())) * 31;
            OnUISecondaryButton onUISecondaryButton = this.onUISecondaryButton;
            int iHashCode4 = (iHashCode3 + (onUISecondaryButton == null ? 0 : onUISecondaryButton.hashCode())) * 31;
            OnUITertiaryButton onUITertiaryButton = this.onUITertiaryButton;
            return iHashCode4 + (onUITertiaryButton != null ? onUITertiaryButton.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Button(__typename=" + this.__typename + ", onEGDSOverlayButton=" + this.onEGDSOverlayButton + ", onUIPrimaryButton=" + this.onUIPrimaryButton + ", onUISecondaryButton=" + this.onUISecondaryButton + ", onUITertiaryButton=" + this.onUITertiaryButton + ")";
        }
    }

    /* compiled from: SocialShareButtonFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls20/j0$b;", "", "", "__typename", "Lge/d6;", "egdsOverlayButton", "<init>", "(Ljava/lang/String;Lge/d6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/d6;", "()Lge/d6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s20.j0$b, reason: from toString */
    public static final /* data */ class OnEGDSOverlayButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsOverlayButton egdsOverlayButton;

        public OnEGDSOverlayButton(@NotNull String __typename, @NotNull EgdsOverlayButton egdsOverlayButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsOverlayButton, "egdsOverlayButton");
            this.__typename = __typename;
            this.egdsOverlayButton = egdsOverlayButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsOverlayButton getEgdsOverlayButton() {
            return this.egdsOverlayButton;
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
            if (!(other instanceof OnEGDSOverlayButton)) {
                return false;
            }
            OnEGDSOverlayButton onEGDSOverlayButton = (OnEGDSOverlayButton) other;
            return Intrinsics.m123810e(this.__typename, onEGDSOverlayButton.__typename) && Intrinsics.m123810e(this.egdsOverlayButton, onEGDSOverlayButton.egdsOverlayButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsOverlayButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSOverlayButton(__typename=" + this.__typename + ", egdsOverlayButton=" + this.egdsOverlayButton + ")";
        }
    }

    /* compiled from: SocialShareButtonFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls20/j0$c;", "", "", "__typename", "Ls20/u0;", "socialShareUIiPrimaryButton", "<init>", "(Ljava/lang/String;Ls20/u0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls20/u0;", "()Ls20/u0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s20.j0$c, reason: from toString */
    public static final /* data */ class OnUIPrimaryButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SocialShareUIiPrimaryButton socialShareUIiPrimaryButton;

        public OnUIPrimaryButton(@NotNull String __typename, @NotNull SocialShareUIiPrimaryButton socialShareUIiPrimaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(socialShareUIiPrimaryButton, "socialShareUIiPrimaryButton");
            this.__typename = __typename;
            this.socialShareUIiPrimaryButton = socialShareUIiPrimaryButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SocialShareUIiPrimaryButton getSocialShareUIiPrimaryButton() {
            return this.socialShareUIiPrimaryButton;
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
            if (!(other instanceof OnUIPrimaryButton)) {
                return false;
            }
            OnUIPrimaryButton onUIPrimaryButton = (OnUIPrimaryButton) other;
            return Intrinsics.m123810e(this.__typename, onUIPrimaryButton.__typename) && Intrinsics.m123810e(this.socialShareUIiPrimaryButton, onUIPrimaryButton.socialShareUIiPrimaryButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.socialShareUIiPrimaryButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnUIPrimaryButton(__typename=" + this.__typename + ", socialShareUIiPrimaryButton=" + this.socialShareUIiPrimaryButton + ")";
        }
    }

    /* compiled from: SocialShareButtonFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls20/j0$d;", "", "", "__typename", "Ls20/q0;", "socialShareUISecondaryButton", "<init>", "(Ljava/lang/String;Ls20/q0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls20/q0;", "()Ls20/q0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s20.j0$d, reason: from toString */
    public static final /* data */ class OnUISecondaryButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SocialShareUISecondaryButton socialShareUISecondaryButton;

        public OnUISecondaryButton(@NotNull String __typename, @NotNull SocialShareUISecondaryButton socialShareUISecondaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(socialShareUISecondaryButton, "socialShareUISecondaryButton");
            this.__typename = __typename;
            this.socialShareUISecondaryButton = socialShareUISecondaryButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SocialShareUISecondaryButton getSocialShareUISecondaryButton() {
            return this.socialShareUISecondaryButton;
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
            if (!(other instanceof OnUISecondaryButton)) {
                return false;
            }
            OnUISecondaryButton onUISecondaryButton = (OnUISecondaryButton) other;
            return Intrinsics.m123810e(this.__typename, onUISecondaryButton.__typename) && Intrinsics.m123810e(this.socialShareUISecondaryButton, onUISecondaryButton.socialShareUISecondaryButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.socialShareUISecondaryButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnUISecondaryButton(__typename=" + this.__typename + ", socialShareUISecondaryButton=" + this.socialShareUISecondaryButton + ")";
        }
    }

    /* compiled from: SocialShareButtonFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls20/j0$e;", "", "", "__typename", "Lke/d3;", "uITertiaryButton", "<init>", "(Ljava/lang/String;Lke/d3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/d3;", "()Lke/d3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s20.j0$e, reason: from toString */
    public static final /* data */ class OnUITertiaryButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UITertiaryButton uITertiaryButton;

        public OnUITertiaryButton(@NotNull String __typename, @NotNull UITertiaryButton uITertiaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uITertiaryButton, "uITertiaryButton");
            this.__typename = __typename;
            this.uITertiaryButton = uITertiaryButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UITertiaryButton getUITertiaryButton() {
            return this.uITertiaryButton;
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
            if (!(other instanceof OnUITertiaryButton)) {
                return false;
            }
            OnUITertiaryButton onUITertiaryButton = (OnUITertiaryButton) other;
            return Intrinsics.m123810e(this.__typename, onUITertiaryButton.__typename) && Intrinsics.m123810e(this.uITertiaryButton, onUITertiaryButton.uITertiaryButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uITertiaryButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnUITertiaryButton(__typename=" + this.__typename + ", uITertiaryButton=" + this.uITertiaryButton + ")";
        }
    }

    public SocialShareButtonFragment(@NotNull String __typename, @NotNull Button button, @NotNull String clickAnalytics, @NotNull String impressionAnalytics) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(clickAnalytics, "clickAnalytics");
        Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
        this.__typename = __typename;
        this.button = button;
        this.clickAnalytics = clickAnalytics;
        this.impressionAnalytics = impressionAnalytics;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Button getButton() {
        return this.button;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getClickAnalytics() {
        return this.clickAnalytics;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialShareButtonFragment)) {
            return false;
        }
        SocialShareButtonFragment socialShareButtonFragment = (SocialShareButtonFragment) other;
        return Intrinsics.m123810e(this.__typename, socialShareButtonFragment.__typename) && Intrinsics.m123810e(this.button, socialShareButtonFragment.button) && Intrinsics.m123810e(this.clickAnalytics, socialShareButtonFragment.clickAnalytics) && Intrinsics.m123810e(this.impressionAnalytics, socialShareButtonFragment.impressionAnalytics);
    }

    public int hashCode() {
        return (((((this.__typename.hashCode() * 31) + this.button.hashCode()) * 31) + this.clickAnalytics.hashCode()) * 31) + this.impressionAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "SocialShareButtonFragment(__typename=" + this.__typename + ", button=" + this.button + ", clickAnalytics=" + this.clickAnalytics + ", impressionAnalytics=" + this.impressionAnalytics + ")";
    }
}
