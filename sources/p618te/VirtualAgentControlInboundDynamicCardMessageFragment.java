package p618te;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.clickstream.serde.Key;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.EnumC49136lz;
import md0.yw1;
import org.jetbrains.annotations.NotNull;

/* compiled from: VirtualAgentControlInboundDynamicCardMessageFragment.kt */
@kotlin.Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b$\b\u0087\b\u0018\u00002\u00020\u0001:\fA)=%'29,*4/#B\u0081\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b)\u0010.\u001a\u0004\b/\u00100R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b,\u00101\u001a\u0004\b2\u00103R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b4\u0010(\u001a\u0004\b#\u0010\u001aR\"\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b/\u00105\u0012\u0004\b7\u00108\u001a\u0004\b*\u00106R\"\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b9\u0010:\u0012\u0004\b<\u00108\u001a\u0004\b'\u0010;R\u001f\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b4\u0010?R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b@\u0010(\u001a\u0004\bA\u0010\u001aR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bB\u0010(\u001a\u0004\b9\u0010\u001aR\u0017\u0010\u0016\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bC\u0010(\u001a\u0004\b=\u0010\u001a¨\u0006D"}, m122960d2 = {"Lte/t6;", "Lma/m0;", "Lte/t6$a;", "avatar", "", "eyebrow", "Lte/t6$g;", Key.METADATA, "Lte/t6$l;", "stateUpdates", "Lte/t6$b;", "cardCarousel", "cardPayload", "Lte/t6$e;", "dynamicCard", "Lte/t6$c;", "carousel", "", "Lte/t6$k;", "quickReplies", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "webviewUriAppender", "__typename", "<init>", "(Lte/t6$a;Ljava/lang/String;Lte/t6$g;Lte/t6$l;Lte/t6$b;Ljava/lang/String;Lte/t6$e;Lte/t6$c;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lte/t6$a;", "b", "()Lte/t6$a;", "e", "Ljava/lang/String;", "g", PhoneLaunchActivity.TAG, "Lte/t6$g;", "h", "()Lte/t6$g;", "Lte/t6$l;", "j", "()Lte/t6$l;", "Lte/t6$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lte/t6$b;", "i", "Lte/t6$e;", "()Lte/t6$e;", "getDynamicCard$annotations", "()V", "k", "Lte/t6$c;", "()Lte/t6$c;", "getCarousel$annotations", "l", "Ljava/util/List;", "()Ljava/util/List;", "m", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "n", "o", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: te.t6, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class VirtualAgentControlInboundDynamicCardMessageFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Avatar avatar;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String eyebrow;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Metadata metadata;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final StateUpdates stateUpdates;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final CardCarousel cardCarousel;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String cardPayload;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final DynamicCard dynamicCard;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final Carousel carousel;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final List<QuickReply> quickReplies;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final String accessibilityLabel;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final String webviewUriAppender;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* compiled from: VirtualAgentControlInboundDynamicCardMessageFragment.kt */
    @kotlin.Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lte/t6$a;", "", "", "__typename", "Lte/t6$h;", "onAvatar", "<init>", "(Ljava/lang/String;Lte/t6$h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lte/t6$h;", "()Lte/t6$h;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.t6$a, reason: from toString */
    public static final /* data */ class Avatar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnAvatar onAvatar;

        public Avatar(@NotNull String __typename, @NotNull OnAvatar onAvatar) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onAvatar, "onAvatar");
            this.__typename = __typename;
            this.onAvatar = onAvatar;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnAvatar getOnAvatar() {
            return this.onAvatar;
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
            if (!(other instanceof Avatar)) {
                return false;
            }
            Avatar avatar = (Avatar) other;
            return Intrinsics.m123810e(this.__typename, avatar.__typename) && Intrinsics.m123810e(this.onAvatar, avatar.onAvatar);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onAvatar.hashCode();
        }

        @NotNull
        public String toString() {
            return "Avatar(__typename=" + this.__typename + ", onAvatar=" + this.onAvatar + ")";
        }
    }

    /* compiled from: VirtualAgentControlInboundDynamicCardMessageFragment.kt */
    @kotlin.Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lte/t6$b;", "", "", "__typename", "Lte/v0;", "dynamicCardCarouselFragment", "<init>", "(Ljava/lang/String;Lte/v0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lte/v0;", "()Lte/v0;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.t6$b, reason: from toString */
    public static final /* data */ class CardCarousel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DynamicCardCarouselFragment dynamicCardCarouselFragment;

        public CardCarousel(@NotNull String __typename, @NotNull DynamicCardCarouselFragment dynamicCardCarouselFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dynamicCardCarouselFragment, "dynamicCardCarouselFragment");
            this.__typename = __typename;
            this.dynamicCardCarouselFragment = dynamicCardCarouselFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DynamicCardCarouselFragment getDynamicCardCarouselFragment() {
            return this.dynamicCardCarouselFragment;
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
            if (!(other instanceof CardCarousel)) {
                return false;
            }
            CardCarousel cardCarousel = (CardCarousel) other;
            return Intrinsics.m123810e(this.__typename, cardCarousel.__typename) && Intrinsics.m123810e(this.dynamicCardCarouselFragment, cardCarousel.dynamicCardCarouselFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.dynamicCardCarouselFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "CardCarousel(__typename=" + this.__typename + ", dynamicCardCarouselFragment=" + this.dynamicCardCarouselFragment + ")";
        }
    }

    /* compiled from: VirtualAgentControlInboundDynamicCardMessageFragment.kt */
    @kotlin.Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lte/t6$c;", "", "", "__typename", "Lte/h2;", "vacDynamicCardCarouselFragment", "<init>", "(Ljava/lang/String;Lte/h2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lte/h2;", "()Lte/h2;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.t6$c, reason: from toString */
    public static final /* data */ class Carousel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VacDynamicCardCarouselFragment vacDynamicCardCarouselFragment;

        public Carousel(@NotNull String __typename, @NotNull VacDynamicCardCarouselFragment vacDynamicCardCarouselFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(vacDynamicCardCarouselFragment, "vacDynamicCardCarouselFragment");
            this.__typename = __typename;
            this.vacDynamicCardCarouselFragment = vacDynamicCardCarouselFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VacDynamicCardCarouselFragment getVacDynamicCardCarouselFragment() {
            return this.vacDynamicCardCarouselFragment;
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
            if (!(other instanceof Carousel)) {
                return false;
            }
            Carousel carousel = (Carousel) other;
            return Intrinsics.m123810e(this.__typename, carousel.__typename) && Intrinsics.m123810e(this.vacDynamicCardCarouselFragment, carousel.vacDynamicCardCarouselFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.vacDynamicCardCarouselFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Carousel(__typename=" + this.__typename + ", vacDynamicCardCarouselFragment=" + this.vacDynamicCardCarouselFragment + ")";
        }
    }

    /* compiled from: VirtualAgentControlInboundDynamicCardMessageFragment.kt */
    @kotlin.Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lte/t6$d;", "", "Lmd0/lz;", "chatInputStatus", "Lmd0/yw1;", "interactionMode", "<init>", "(Lmd0/lz;Lmd0/yw1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/lz;", "()Lmd0/lz;", "b", "Lmd0/yw1;", "()Lmd0/yw1;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.t6$d, reason: from toString */
    public static final /* data */ class ChatInput {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final EnumC49136lz chatInputStatus;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final yw1 interactionMode;

        public ChatInput(EnumC49136lz enumC49136lz, yw1 yw1Var) {
            this.chatInputStatus = enumC49136lz;
            this.interactionMode = yw1Var;
        }

        /* renamed from: a, reason: from getter */
        public final EnumC49136lz getChatInputStatus() {
            return this.chatInputStatus;
        }

        /* renamed from: b, reason: from getter */
        public final yw1 getInteractionMode() {
            return this.interactionMode;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChatInput)) {
                return false;
            }
            ChatInput chatInput = (ChatInput) other;
            return this.chatInputStatus == chatInput.chatInputStatus && this.interactionMode == chatInput.interactionMode;
        }

        public int hashCode() {
            EnumC49136lz enumC49136lz = this.chatInputStatus;
            int iHashCode = (enumC49136lz == null ? 0 : enumC49136lz.hashCode()) * 31;
            yw1 yw1Var = this.interactionMode;
            return iHashCode + (yw1Var != null ? yw1Var.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ChatInput(chatInputStatus=" + this.chatInputStatus + ", interactionMode=" + this.interactionMode + ")";
        }
    }

    /* compiled from: VirtualAgentControlInboundDynamicCardMessageFragment.kt */
    @kotlin.Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lte/t6$e;", "", "", "__typename", "Lte/n5;", "virtualAgentControlDynamicCardFragment", "<init>", "(Ljava/lang/String;Lte/n5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lte/n5;", "()Lte/n5;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.t6$e, reason: from toString */
    public static final /* data */ class DynamicCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VirtualAgentControlDynamicCardFragment virtualAgentControlDynamicCardFragment;

        public DynamicCard(@NotNull String __typename, @NotNull VirtualAgentControlDynamicCardFragment virtualAgentControlDynamicCardFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(virtualAgentControlDynamicCardFragment, "virtualAgentControlDynamicCardFragment");
            this.__typename = __typename;
            this.virtualAgentControlDynamicCardFragment = virtualAgentControlDynamicCardFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VirtualAgentControlDynamicCardFragment getVirtualAgentControlDynamicCardFragment() {
            return this.virtualAgentControlDynamicCardFragment;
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
            if (!(other instanceof DynamicCard)) {
                return false;
            }
            DynamicCard dynamicCard = (DynamicCard) other;
            return Intrinsics.m123810e(this.__typename, dynamicCard.__typename) && Intrinsics.m123810e(this.virtualAgentControlDynamicCardFragment, dynamicCard.virtualAgentControlDynamicCardFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.virtualAgentControlDynamicCardFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "DynamicCard(__typename=" + this.__typename + ", virtualAgentControlDynamicCardFragment=" + this.virtualAgentControlDynamicCardFragment + ")";
        }
    }

    /* compiled from: VirtualAgentControlInboundDynamicCardMessageFragment.kt */
    @kotlin.Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lte/t6$f;", "", "", "__typename", "Lte/t6$i;", "onImage", "<init>", "(Ljava/lang/String;Lte/t6$i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lte/t6$i;", "()Lte/t6$i;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.t6$f, reason: from toString */
    public static final /* data */ class Image {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnImage onImage;

        public Image(@NotNull String __typename, @NotNull OnImage onImage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onImage, "onImage");
            this.__typename = __typename;
            this.onImage = onImage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnImage getOnImage() {
            return this.onImage;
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
            if (!(other instanceof Image)) {
                return false;
            }
            Image image = (Image) other;
            return Intrinsics.m123810e(this.__typename, image.__typename) && Intrinsics.m123810e(this.onImage, image.onImage);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onImage.hashCode();
        }

        @NotNull
        public String toString() {
            return "Image(__typename=" + this.__typename + ", onImage=" + this.onImage + ")";
        }
    }

    /* compiled from: VirtualAgentControlInboundDynamicCardMessageFragment.kt */
    @kotlin.Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lte/t6$g;", "", "", "__typename", "Lte/t6$j;", "onVirtualAgentControlMessageMetadata", "<init>", "(Ljava/lang/String;Lte/t6$j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lte/t6$j;", "()Lte/t6$j;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.t6$g, reason: from toString */
    public static final /* data */ class Metadata {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnVirtualAgentControlMessageMetadata onVirtualAgentControlMessageMetadata;

        public Metadata(@NotNull String __typename, @NotNull OnVirtualAgentControlMessageMetadata onVirtualAgentControlMessageMetadata) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onVirtualAgentControlMessageMetadata, "onVirtualAgentControlMessageMetadata");
            this.__typename = __typename;
            this.onVirtualAgentControlMessageMetadata = onVirtualAgentControlMessageMetadata;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnVirtualAgentControlMessageMetadata getOnVirtualAgentControlMessageMetadata() {
            return this.onVirtualAgentControlMessageMetadata;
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
            if (!(other instanceof Metadata)) {
                return false;
            }
            Metadata metadata = (Metadata) other;
            return Intrinsics.m123810e(this.__typename, metadata.__typename) && Intrinsics.m123810e(this.onVirtualAgentControlMessageMetadata, metadata.onVirtualAgentControlMessageMetadata);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onVirtualAgentControlMessageMetadata.hashCode();
        }

        @NotNull
        public String toString() {
            return "Metadata(__typename=" + this.__typename + ", onVirtualAgentControlMessageMetadata=" + this.onVirtualAgentControlMessageMetadata + ")";
        }
    }

    /* compiled from: VirtualAgentControlInboundDynamicCardMessageFragment.kt */
    @kotlin.Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lte/t6$h;", "", "Lte/t6$f;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "", "size", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Lte/t6$f;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lte/t6$f;", "()Lte/t6$f;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.t6$h, reason: from toString */
    public static final /* data */ class OnAvatar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Image image;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String size;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String text;

        public OnAvatar(Image image, String str, String str2) {
            this.image = image;
            this.size = str;
            this.text = str2;
        }

        /* renamed from: a, reason: from getter */
        public final Image getImage() {
            return this.image;
        }

        /* renamed from: b, reason: from getter */
        public final String getSize() {
            return this.size;
        }

        /* renamed from: c, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnAvatar)) {
                return false;
            }
            OnAvatar onAvatar = (OnAvatar) other;
            return Intrinsics.m123810e(this.image, onAvatar.image) && Intrinsics.m123810e(this.size, onAvatar.size) && Intrinsics.m123810e(this.text, onAvatar.text);
        }

        public int hashCode() {
            Image image = this.image;
            int iHashCode = (image == null ? 0 : image.hashCode()) * 31;
            String str = this.size;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.text;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnAvatar(image=" + this.image + ", size=" + this.size + ", text=" + this.text + ")";
        }
    }

    /* compiled from: VirtualAgentControlInboundDynamicCardMessageFragment.kt */
    @kotlin.Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lte/t6$i;", "", "", "url", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.t6$i, reason: from toString */
    public static final /* data */ class OnImage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String url;

        public OnImage(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnImage) && Intrinsics.m123810e(this.url, ((OnImage) other).url);
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnImage(url=" + this.url + ")";
        }
    }

    /* compiled from: VirtualAgentControlInboundDynamicCardMessageFragment.kt */
    @kotlin.Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0017\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u0019"}, m122960d2 = {"Lte/t6$j;", "", "", "newMessageAccessibilityAnnouncement", "messageContextAccessibilityLabel", "timeStamp", "messageId", "__typename", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "d", "e", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.t6$j, reason: from toString */
    public static final /* data */ class OnVirtualAgentControlMessageMetadata {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String newMessageAccessibilityAnnouncement;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String messageContextAccessibilityLabel;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String timeStamp;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String messageId;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public OnVirtualAgentControlMessageMetadata(String str, String str2, String str3, @NotNull String messageId, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.newMessageAccessibilityAnnouncement = str;
            this.messageContextAccessibilityLabel = str2;
            this.timeStamp = str3;
            this.messageId = messageId;
            this.__typename = __typename;
        }

        /* renamed from: a, reason: from getter */
        public final String getMessageContextAccessibilityLabel() {
            return this.messageContextAccessibilityLabel;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getMessageId() {
            return this.messageId;
        }

        /* renamed from: c, reason: from getter */
        public final String getNewMessageAccessibilityAnnouncement() {
            return this.newMessageAccessibilityAnnouncement;
        }

        /* renamed from: d, reason: from getter */
        public final String getTimeStamp() {
            return this.timeStamp;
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
            if (!(other instanceof OnVirtualAgentControlMessageMetadata)) {
                return false;
            }
            OnVirtualAgentControlMessageMetadata onVirtualAgentControlMessageMetadata = (OnVirtualAgentControlMessageMetadata) other;
            return Intrinsics.m123810e(this.newMessageAccessibilityAnnouncement, onVirtualAgentControlMessageMetadata.newMessageAccessibilityAnnouncement) && Intrinsics.m123810e(this.messageContextAccessibilityLabel, onVirtualAgentControlMessageMetadata.messageContextAccessibilityLabel) && Intrinsics.m123810e(this.timeStamp, onVirtualAgentControlMessageMetadata.timeStamp) && Intrinsics.m123810e(this.messageId, onVirtualAgentControlMessageMetadata.messageId) && Intrinsics.m123810e(this.__typename, onVirtualAgentControlMessageMetadata.__typename);
        }

        public int hashCode() {
            String str = this.newMessageAccessibilityAnnouncement;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.messageContextAccessibilityLabel;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.timeStamp;
            return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.messageId.hashCode()) * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnVirtualAgentControlMessageMetadata(newMessageAccessibilityAnnouncement=" + this.newMessageAccessibilityAnnouncement + ", messageContextAccessibilityLabel=" + this.messageContextAccessibilityLabel + ", timeStamp=" + this.timeStamp + ", messageId=" + this.messageId + ", __typename=" + this.__typename + ")";
        }
    }

    /* compiled from: VirtualAgentControlInboundDynamicCardMessageFragment.kt */
    @kotlin.Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lte/t6$k;", "", "", "__typename", "Lte/z3;", "vacQuickReplyItem", "<init>", "(Ljava/lang/String;Lte/z3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lte/z3;", "()Lte/z3;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.t6$k, reason: from toString */
    public static final /* data */ class QuickReply {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VacQuickReplyItem vacQuickReplyItem;

        public QuickReply(@NotNull String __typename, @NotNull VacQuickReplyItem vacQuickReplyItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(vacQuickReplyItem, "vacQuickReplyItem");
            this.__typename = __typename;
            this.vacQuickReplyItem = vacQuickReplyItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VacQuickReplyItem getVacQuickReplyItem() {
            return this.vacQuickReplyItem;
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
            if (!(other instanceof QuickReply)) {
                return false;
            }
            QuickReply quickReply = (QuickReply) other;
            return Intrinsics.m123810e(this.__typename, quickReply.__typename) && Intrinsics.m123810e(this.vacQuickReplyItem, quickReply.vacQuickReplyItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.vacQuickReplyItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "QuickReply(__typename=" + this.__typename + ", vacQuickReplyItem=" + this.vacQuickReplyItem + ")";
        }
    }

    /* compiled from: VirtualAgentControlInboundDynamicCardMessageFragment.kt */
    @kotlin.Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lte/t6$l;", "", "Lte/t6$d;", "chatInput", "<init>", "(Lte/t6$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lte/t6$d;", "()Lte/t6$d;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.t6$l, reason: from toString */
    public static final /* data */ class StateUpdates {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final ChatInput chatInput;

        public StateUpdates(ChatInput chatInput) {
            this.chatInput = chatInput;
        }

        /* renamed from: a, reason: from getter */
        public final ChatInput getChatInput() {
            return this.chatInput;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StateUpdates) && Intrinsics.m123810e(this.chatInput, ((StateUpdates) other).chatInput);
        }

        public int hashCode() {
            ChatInput chatInput = this.chatInput;
            if (chatInput == null) {
                return 0;
            }
            return chatInput.hashCode();
        }

        @NotNull
        public String toString() {
            return "StateUpdates(chatInput=" + this.chatInput + ")";
        }
    }

    public VirtualAgentControlInboundDynamicCardMessageFragment(Avatar avatar, String str, @NotNull Metadata metadata, StateUpdates stateUpdates, CardCarousel cardCarousel, String str2, DynamicCard dynamicCard, Carousel carousel, List<QuickReply> list, String str3, String str4, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.avatar = avatar;
        this.eyebrow = str;
        this.metadata = metadata;
        this.stateUpdates = stateUpdates;
        this.cardCarousel = cardCarousel;
        this.cardPayload = str2;
        this.dynamicCard = dynamicCard;
        this.carousel = carousel;
        this.quickReplies = list;
        this.accessibilityLabel = str3;
        this.webviewUriAppender = str4;
        this.__typename = __typename;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    /* renamed from: b, reason: from getter */
    public final Avatar getAvatar() {
        return this.avatar;
    }

    /* renamed from: c, reason: from getter */
    public final CardCarousel getCardCarousel() {
        return this.cardCarousel;
    }

    /* renamed from: d, reason: from getter */
    public final String getCardPayload() {
        return this.cardPayload;
    }

    /* renamed from: e, reason: from getter */
    public final Carousel getCarousel() {
        return this.carousel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VirtualAgentControlInboundDynamicCardMessageFragment)) {
            return false;
        }
        VirtualAgentControlInboundDynamicCardMessageFragment virtualAgentControlInboundDynamicCardMessageFragment = (VirtualAgentControlInboundDynamicCardMessageFragment) other;
        return Intrinsics.m123810e(this.avatar, virtualAgentControlInboundDynamicCardMessageFragment.avatar) && Intrinsics.m123810e(this.eyebrow, virtualAgentControlInboundDynamicCardMessageFragment.eyebrow) && Intrinsics.m123810e(this.metadata, virtualAgentControlInboundDynamicCardMessageFragment.metadata) && Intrinsics.m123810e(this.stateUpdates, virtualAgentControlInboundDynamicCardMessageFragment.stateUpdates) && Intrinsics.m123810e(this.cardCarousel, virtualAgentControlInboundDynamicCardMessageFragment.cardCarousel) && Intrinsics.m123810e(this.cardPayload, virtualAgentControlInboundDynamicCardMessageFragment.cardPayload) && Intrinsics.m123810e(this.dynamicCard, virtualAgentControlInboundDynamicCardMessageFragment.dynamicCard) && Intrinsics.m123810e(this.carousel, virtualAgentControlInboundDynamicCardMessageFragment.carousel) && Intrinsics.m123810e(this.quickReplies, virtualAgentControlInboundDynamicCardMessageFragment.quickReplies) && Intrinsics.m123810e(this.accessibilityLabel, virtualAgentControlInboundDynamicCardMessageFragment.accessibilityLabel) && Intrinsics.m123810e(this.webviewUriAppender, virtualAgentControlInboundDynamicCardMessageFragment.webviewUriAppender) && Intrinsics.m123810e(this.__typename, virtualAgentControlInboundDynamicCardMessageFragment.__typename);
    }

    /* renamed from: f, reason: from getter */
    public final DynamicCard getDynamicCard() {
        return this.dynamicCard;
    }

    /* renamed from: g, reason: from getter */
    public final String getEyebrow() {
        return this.eyebrow;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final Metadata getMetadata() {
        return this.metadata;
    }

    public int hashCode() {
        Avatar avatar = this.avatar;
        int iHashCode = (avatar == null ? 0 : avatar.hashCode()) * 31;
        String str = this.eyebrow;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.metadata.hashCode()) * 31;
        StateUpdates stateUpdates = this.stateUpdates;
        int iHashCode3 = (iHashCode2 + (stateUpdates == null ? 0 : stateUpdates.hashCode())) * 31;
        CardCarousel cardCarousel = this.cardCarousel;
        int iHashCode4 = (iHashCode3 + (cardCarousel == null ? 0 : cardCarousel.hashCode())) * 31;
        String str2 = this.cardPayload;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        DynamicCard dynamicCard = this.dynamicCard;
        int iHashCode6 = (iHashCode5 + (dynamicCard == null ? 0 : dynamicCard.hashCode())) * 31;
        Carousel carousel = this.carousel;
        int iHashCode7 = (iHashCode6 + (carousel == null ? 0 : carousel.hashCode())) * 31;
        List<QuickReply> list = this.quickReplies;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.accessibilityLabel;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.webviewUriAppender;
        return ((iHashCode9 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.__typename.hashCode();
    }

    /* renamed from: i */
    public final List<QuickReply> m226198i() {
        return this.quickReplies;
    }

    /* renamed from: j, reason: from getter */
    public final StateUpdates getStateUpdates() {
        return this.stateUpdates;
    }

    /* renamed from: k, reason: from getter */
    public final String getWebviewUriAppender() {
        return this.webviewUriAppender;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "VirtualAgentControlInboundDynamicCardMessageFragment(avatar=" + this.avatar + ", eyebrow=" + this.eyebrow + ", metadata=" + this.metadata + ", stateUpdates=" + this.stateUpdates + ", cardCarousel=" + this.cardCarousel + ", cardPayload=" + this.cardPayload + ", dynamicCard=" + this.dynamicCard + ", carousel=" + this.carousel + ", quickReplies=" + this.quickReplies + ", accessibilityLabel=" + this.accessibilityLabel + ", webviewUriAppender=" + this.webviewUriAppender + ", __typename=" + this.__typename + ")";
    }
}
