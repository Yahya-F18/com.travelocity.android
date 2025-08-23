package p618te;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.clickstream.serde.Key;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.EnumC49136lz;
import md0.yw1;
import org.jetbrains.annotations.NotNull;

/* compiled from: VirtualAgentControlInboundTextMessageFragment.kt */
@kotlin.Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001:\t\u001d\u001b,)\u001f$\"&!BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\"\u0010(R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001f\u0010+R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b,\u0010 \u001a\u0004\b\u001b\u0010\u0012R\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b-\u0010 \u001a\u0004\b&\u0010\u0012¨\u0006."}, m122960d2 = {"Lte/n8;", "Lma/m0;", "Lte/n8$a;", "avatar", "", "eyebrow", "Lte/n8$d;", Key.METADATA, "Lte/n8$i;", "stateUpdates", "", "Lte/n8$h;", "quickReplies", "primary", "__typename", "<init>", "(Lte/n8$a;Ljava/lang/String;Lte/n8$d;Lte/n8$i;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lte/n8$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lte/n8$a;", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, "Lte/n8$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lte/n8$d;", "g", "Lte/n8$i;", "()Lte/n8$i;", "h", "Ljava/util/List;", "()Ljava/util/List;", "i", "j", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: te.n8, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class VirtualAgentControlInboundTextMessageFragment implements InterfaceC46486m0 {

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
    public final List<QuickReply> quickReplies;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String primary;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* compiled from: VirtualAgentControlInboundTextMessageFragment.kt */
    @kotlin.Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lte/n8$a;", "", "", "__typename", "Lte/n8$e;", "onAvatar", "<init>", "(Ljava/lang/String;Lte/n8$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lte/n8$e;", "()Lte/n8$e;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.n8$a, reason: from toString */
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

    /* compiled from: VirtualAgentControlInboundTextMessageFragment.kt */
    @kotlin.Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lte/n8$b;", "", "Lmd0/lz;", "chatInputStatus", "Lmd0/yw1;", "interactionMode", "<init>", "(Lmd0/lz;Lmd0/yw1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/lz;", "()Lmd0/lz;", "b", "Lmd0/yw1;", "()Lmd0/yw1;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.n8$b, reason: from toString */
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

    /* compiled from: VirtualAgentControlInboundTextMessageFragment.kt */
    @kotlin.Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lte/n8$c;", "", "", "__typename", "Lte/n8$f;", "onImage", "<init>", "(Ljava/lang/String;Lte/n8$f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lte/n8$f;", "()Lte/n8$f;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.n8$c, reason: from toString */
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

    /* compiled from: VirtualAgentControlInboundTextMessageFragment.kt */
    @kotlin.Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lte/n8$d;", "", "", "__typename", "Lte/n8$g;", "onVirtualAgentControlMessageMetadata", "<init>", "(Ljava/lang/String;Lte/n8$g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lte/n8$g;", "()Lte/n8$g;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.n8$d, reason: from toString */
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

    /* compiled from: VirtualAgentControlInboundTextMessageFragment.kt */
    @kotlin.Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lte/n8$e;", "", "Lte/n8$c;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "", "size", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Lte/n8$c;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lte/n8$c;", "()Lte/n8$c;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.n8$e, reason: from toString */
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

    /* compiled from: VirtualAgentControlInboundTextMessageFragment.kt */
    @kotlin.Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lte/n8$f;", "", "", "url", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.n8$f, reason: from toString */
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

    /* compiled from: VirtualAgentControlInboundTextMessageFragment.kt */
    @kotlin.Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0015\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001d\u0010\u000eR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001e\u0010\u000e¨\u0006\u001f"}, m122960d2 = {"Lte/n8$g;", "", "", "newMessageAccessibilityAnnouncement", "messageContextAccessibilityLabel", "", "isActivityIndicatorMessage", "messageAuthor", "timeStamp", "messageId", "__typename", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Boolean;", "g", "()Ljava/lang/Boolean;", "e", PhoneLaunchActivity.TAG, "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.n8$g, reason: from toString */
    public static final /* data */ class OnVirtualAgentControlMessageMetadata {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String newMessageAccessibilityAnnouncement;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String messageContextAccessibilityLabel;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Boolean isActivityIndicatorMessage;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String messageAuthor;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String timeStamp;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final String messageId;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public OnVirtualAgentControlMessageMetadata(String str, String str2, Boolean bool, String str3, String str4, @NotNull String messageId, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.newMessageAccessibilityAnnouncement = str;
            this.messageContextAccessibilityLabel = str2;
            this.isActivityIndicatorMessage = bool;
            this.messageAuthor = str3;
            this.timeStamp = str4;
            this.messageId = messageId;
            this.__typename = __typename;
        }

        /* renamed from: a, reason: from getter */
        public final String getMessageAuthor() {
            return this.messageAuthor;
        }

        /* renamed from: b, reason: from getter */
        public final String getMessageContextAccessibilityLabel() {
            return this.messageContextAccessibilityLabel;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getMessageId() {
            return this.messageId;
        }

        /* renamed from: d, reason: from getter */
        public final String getNewMessageAccessibilityAnnouncement() {
            return this.newMessageAccessibilityAnnouncement;
        }

        /* renamed from: e, reason: from getter */
        public final String getTimeStamp() {
            return this.timeStamp;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnVirtualAgentControlMessageMetadata)) {
                return false;
            }
            OnVirtualAgentControlMessageMetadata onVirtualAgentControlMessageMetadata = (OnVirtualAgentControlMessageMetadata) other;
            return Intrinsics.m123810e(this.newMessageAccessibilityAnnouncement, onVirtualAgentControlMessageMetadata.newMessageAccessibilityAnnouncement) && Intrinsics.m123810e(this.messageContextAccessibilityLabel, onVirtualAgentControlMessageMetadata.messageContextAccessibilityLabel) && Intrinsics.m123810e(this.isActivityIndicatorMessage, onVirtualAgentControlMessageMetadata.isActivityIndicatorMessage) && Intrinsics.m123810e(this.messageAuthor, onVirtualAgentControlMessageMetadata.messageAuthor) && Intrinsics.m123810e(this.timeStamp, onVirtualAgentControlMessageMetadata.timeStamp) && Intrinsics.m123810e(this.messageId, onVirtualAgentControlMessageMetadata.messageId) && Intrinsics.m123810e(this.__typename, onVirtualAgentControlMessageMetadata.__typename);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        /* renamed from: g, reason: from getter */
        public final Boolean getIsActivityIndicatorMessage() {
            return this.isActivityIndicatorMessage;
        }

        public int hashCode() {
            String str = this.newMessageAccessibilityAnnouncement;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.messageContextAccessibilityLabel;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Boolean bool = this.isActivityIndicatorMessage;
            int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
            String str3 = this.messageAuthor;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.timeStamp;
            return ((((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.messageId.hashCode()) * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnVirtualAgentControlMessageMetadata(newMessageAccessibilityAnnouncement=" + this.newMessageAccessibilityAnnouncement + ", messageContextAccessibilityLabel=" + this.messageContextAccessibilityLabel + ", isActivityIndicatorMessage=" + this.isActivityIndicatorMessage + ", messageAuthor=" + this.messageAuthor + ", timeStamp=" + this.timeStamp + ", messageId=" + this.messageId + ", __typename=" + this.__typename + ")";
        }
    }

    /* compiled from: VirtualAgentControlInboundTextMessageFragment.kt */
    @kotlin.Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lte/n8$h;", "", "", "__typename", "Lte/z3;", "vacQuickReplyItem", "<init>", "(Ljava/lang/String;Lte/z3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lte/z3;", "()Lte/z3;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.n8$h, reason: from toString */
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

    /* compiled from: VirtualAgentControlInboundTextMessageFragment.kt */
    @kotlin.Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lte/n8$i;", "", "Lte/n8$b;", "chatInput", "<init>", "(Lte/n8$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lte/n8$b;", "()Lte/n8$b;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.n8$i, reason: from toString */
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

    public VirtualAgentControlInboundTextMessageFragment(Avatar avatar, String str, @NotNull Metadata metadata, StateUpdates stateUpdates, List<QuickReply> list, @NotNull String primary, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.avatar = avatar;
        this.eyebrow = str;
        this.metadata = metadata;
        this.stateUpdates = stateUpdates;
        this.quickReplies = list;
        this.primary = primary;
        this.__typename = __typename;
    }

    /* renamed from: a, reason: from getter */
    public final Avatar getAvatar() {
        return this.avatar;
    }

    /* renamed from: b, reason: from getter */
    public final String getEyebrow() {
        return this.eyebrow;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Metadata getMetadata() {
        return this.metadata;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    /* renamed from: e */
    public final List<QuickReply> m226006e() {
        return this.quickReplies;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VirtualAgentControlInboundTextMessageFragment)) {
            return false;
        }
        VirtualAgentControlInboundTextMessageFragment virtualAgentControlInboundTextMessageFragment = (VirtualAgentControlInboundTextMessageFragment) other;
        return Intrinsics.m123810e(this.avatar, virtualAgentControlInboundTextMessageFragment.avatar) && Intrinsics.m123810e(this.eyebrow, virtualAgentControlInboundTextMessageFragment.eyebrow) && Intrinsics.m123810e(this.metadata, virtualAgentControlInboundTextMessageFragment.metadata) && Intrinsics.m123810e(this.stateUpdates, virtualAgentControlInboundTextMessageFragment.stateUpdates) && Intrinsics.m123810e(this.quickReplies, virtualAgentControlInboundTextMessageFragment.quickReplies) && Intrinsics.m123810e(this.primary, virtualAgentControlInboundTextMessageFragment.primary) && Intrinsics.m123810e(this.__typename, virtualAgentControlInboundTextMessageFragment.__typename);
    }

    /* renamed from: f, reason: from getter */
    public final StateUpdates getStateUpdates() {
        return this.stateUpdates;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        Avatar avatar = this.avatar;
        int iHashCode = (avatar == null ? 0 : avatar.hashCode()) * 31;
        String str = this.eyebrow;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.metadata.hashCode()) * 31;
        StateUpdates stateUpdates = this.stateUpdates;
        int iHashCode3 = (iHashCode2 + (stateUpdates == null ? 0 : stateUpdates.hashCode())) * 31;
        List<QuickReply> list = this.quickReplies;
        return ((((iHashCode3 + (list != null ? list.hashCode() : 0)) * 31) + this.primary.hashCode()) * 31) + this.__typename.hashCode();
    }

    @NotNull
    public String toString() {
        return "VirtualAgentControlInboundTextMessageFragment(avatar=" + this.avatar + ", eyebrow=" + this.eyebrow + ", metadata=" + this.metadata + ", stateUpdates=" + this.stateUpdates + ", quickReplies=" + this.quickReplies + ", primary=" + this.primary + ", __typename=" + this.__typename + ")";
    }
}
