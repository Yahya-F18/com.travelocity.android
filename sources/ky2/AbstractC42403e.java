package ky2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import k22.AttachmentData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p618te.VirtualAgentControlInboundDynamicCardMessageFragment;
import p618te.VirtualAgentControlInboundFileMessageFragment;
import p618te.VirtualAgentControlInboundTextMessageFragment;

/* compiled from: ChatBubble.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, m122960d2 = {"Lky2/e;", "", "<init>", "()V", "d", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Lky2/e$b;", "Lky2/e$c;", "Lky2/e$d;", "Lky2/e$f;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ky2.e */
/* loaded from: classes2.dex */
public abstract class AbstractC42403e {

    /* compiled from: ChatBubble.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lky2/e$b;", "Lky2/e;", "", "Lky2/e$a;", "attachments", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.e$b, reason: from toString */
    public static final /* data */ class Attachments extends AbstractC42403e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Attachment> attachments;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Attachments(@NotNull List<Attachment> attachments) {
            super(null);
            Intrinsics.checkNotNullParameter(attachments, "attachments");
            this.attachments = attachments;
        }

        @NotNull
        /* renamed from: a */
        public final List<Attachment> m133546a() {
            return this.attachments;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Attachments) && Intrinsics.m123810e(this.attachments, ((Attachments) other).attachments);
        }

        public int hashCode() {
            return this.attachments.hashCode();
        }

        @NotNull
        public String toString() {
            return "Attachments(attachments=" + this.attachments + ")";
        }
    }

    /* compiled from: ChatBubble.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u0018\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0015\u0010\f¨\u0006\u001e"}, m122960d2 = {"Lky2/e$c;", "Lky2/e;", "", "id", "Lte/t6;", "fragment", "Lte/t6$a;", "avatar", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "<init>", "(Ljava/lang/String;Lte/t6;Lte/t6$a;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lte/t6;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lte/t6;", "Lte/t6$a;", "()Lte/t6$a;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.e$c, reason: from toString */
    public static final /* data */ class DynamicCard extends AbstractC42403e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VirtualAgentControlInboundDynamicCardMessageFragment fragment;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final VirtualAgentControlInboundDynamicCardMessageFragment.Avatar avatar;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String accessibilityLabel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DynamicCard(@NotNull String id4, @NotNull VirtualAgentControlInboundDynamicCardMessageFragment fragment, VirtualAgentControlInboundDynamicCardMessageFragment.Avatar avatar, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            this.id = id4;
            this.fragment = fragment;
            this.avatar = avatar;
            this.accessibilityLabel = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibilityLabel() {
            return this.accessibilityLabel;
        }

        /* renamed from: b, reason: from getter */
        public final VirtualAgentControlInboundDynamicCardMessageFragment.Avatar getAvatar() {
            return this.avatar;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final VirtualAgentControlInboundDynamicCardMessageFragment getFragment() {
            return this.fragment;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DynamicCard)) {
                return false;
            }
            DynamicCard dynamicCard = (DynamicCard) other;
            return Intrinsics.m123810e(this.id, dynamicCard.id) && Intrinsics.m123810e(this.fragment, dynamicCard.fragment) && Intrinsics.m123810e(this.avatar, dynamicCard.avatar) && Intrinsics.m123810e(this.accessibilityLabel, dynamicCard.accessibilityLabel);
        }

        public int hashCode() {
            int iHashCode = ((this.id.hashCode() * 31) + this.fragment.hashCode()) * 31;
            VirtualAgentControlInboundDynamicCardMessageFragment.Avatar avatar = this.avatar;
            int iHashCode2 = (iHashCode + (avatar == null ? 0 : avatar.hashCode())) * 31;
            String str = this.accessibilityLabel;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "DynamicCard(id=" + this.id + ", fragment=" + this.fragment + ", avatar=" + this.avatar + ", accessibilityLabel=" + this.accessibilityLabel + ")";
        }
    }

    /* compiled from: ChatBubble.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lky2/e$d;", "Lky2/e;", "", TextNodeElement.JSON_PROPERTY_TEXT, "id", "Lte/n8$a;", "avatar", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lte/n8$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lte/n8$a;", "()Lte/n8$a;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.e$d, reason: from toString */
    public static final /* data */ class Standard extends AbstractC42403e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final VirtualAgentControlInboundTextMessageFragment.Avatar avatar;

        public /* synthetic */ Standard(String str, String str2, VirtualAgentControlInboundTextMessageFragment.Avatar avatar, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i14 & 4) != 0 ? null : avatar);
        }

        /* renamed from: a, reason: from getter */
        public final VirtualAgentControlInboundTextMessageFragment.Avatar getAvatar() {
            return this.avatar;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Standard)) {
                return false;
            }
            Standard standard = (Standard) other;
            return Intrinsics.m123810e(this.text, standard.text) && Intrinsics.m123810e(this.id, standard.id) && Intrinsics.m123810e(this.avatar, standard.avatar);
        }

        public int hashCode() {
            int iHashCode = ((this.text.hashCode() * 31) + this.id.hashCode()) * 31;
            VirtualAgentControlInboundTextMessageFragment.Avatar avatar = this.avatar;
            return iHashCode + (avatar == null ? 0 : avatar.hashCode());
        }

        @NotNull
        public String toString() {
            return "Standard(text=" + this.text + ", id=" + this.id + ", avatar=" + this.avatar + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Standard(@NotNull String text, @NotNull String id4, VirtualAgentControlInboundTextMessageFragment.Avatar avatar) {
            super(null);
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(id4, "id");
            this.text = text;
            this.id = id4;
            this.avatar = avatar;
        }
    }

    /* compiled from: ChatBubble.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lky2/e$e;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lk22/a;", "attachmentData", "uniqueAttachmentId", "<init>", "(Ljava/lang/String;Lk22/a;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lk22/a;", "()Lk22/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.e$e, reason: from toString */
    public static final /* data */ class Upload {

        /* renamed from: d */
        public static final int f168209d = AttachmentData.f149371h;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AttachmentData attachmentData;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String uniqueAttachmentId;

        public Upload(@NotNull String text, @NotNull AttachmentData attachmentData, String str) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(attachmentData, "attachmentData");
            this.text = text;
            this.attachmentData = attachmentData;
            this.uniqueAttachmentId = str;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AttachmentData getAttachmentData() {
            return this.attachmentData;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: c, reason: from getter */
        public final String getUniqueAttachmentId() {
            return this.uniqueAttachmentId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Upload)) {
                return false;
            }
            Upload upload = (Upload) other;
            return Intrinsics.m123810e(this.text, upload.text) && Intrinsics.m123810e(this.attachmentData, upload.attachmentData) && Intrinsics.m123810e(this.uniqueAttachmentId, upload.uniqueAttachmentId);
        }

        public int hashCode() {
            int iHashCode = ((this.text.hashCode() * 31) + this.attachmentData.hashCode()) * 31;
            String str = this.uniqueAttachmentId;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Upload(text=" + this.text + ", attachmentData=" + this.attachmentData + ", uniqueAttachmentId=" + this.uniqueAttachmentId + ")";
        }
    }

    /* compiled from: ChatBubble.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0003HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lky2/e$f;", "Lky2/e;", "", "", "attachments", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.e$f, reason: from toString */
    public static final /* data */ class Uploads extends AbstractC42403e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Object> attachments;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Uploads(@NotNull List<? extends Object> attachments) {
            super(null);
            Intrinsics.checkNotNullParameter(attachments, "attachments");
            this.attachments = attachments;
        }

        @NotNull
        /* renamed from: a */
        public final List<Object> m133557a() {
            return this.attachments;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Uploads) && Intrinsics.m123810e(this.attachments, ((Uploads) other).attachments);
        }

        public int hashCode() {
            return this.attachments.hashCode();
        }

        @NotNull
        public String toString() {
            return "Uploads(attachments=" + this.attachments + ")";
        }
    }

    public /* synthetic */ AbstractC42403e(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC42403e() {
    }

    /* compiled from: ChatBubble.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u001a\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0017\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lky2/e$a;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lk22/a;", "attachment", "uniqueAttachmentId", "Lte/h7$e;", "avatar", "<init>", "(Ljava/lang/String;Lk22/a;Ljava/lang/String;Lte/h7$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lk22/a;", "()Lk22/a;", "d", "Lte/h7$e;", "()Lte/h7$e;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.e$a, reason: from toString */
    public static final /* data */ class Attachment {

        /* renamed from: e */
        public static final int f168196e = AttachmentData.f149371h;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AttachmentData attachment;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String uniqueAttachmentId;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final VirtualAgentControlInboundFileMessageFragment.Avatar avatar;

        public Attachment(@NotNull String text, @NotNull AttachmentData attachment, String str, VirtualAgentControlInboundFileMessageFragment.Avatar avatar) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(attachment, "attachment");
            this.text = text;
            this.attachment = attachment;
            this.uniqueAttachmentId = str;
            this.avatar = avatar;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AttachmentData getAttachment() {
            return this.attachment;
        }

        /* renamed from: b, reason: from getter */
        public final VirtualAgentControlInboundFileMessageFragment.Avatar getAvatar() {
            return this.avatar;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: d, reason: from getter */
        public final String getUniqueAttachmentId() {
            return this.uniqueAttachmentId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Attachment)) {
                return false;
            }
            Attachment attachment = (Attachment) other;
            return Intrinsics.m123810e(this.text, attachment.text) && Intrinsics.m123810e(this.attachment, attachment.attachment) && Intrinsics.m123810e(this.uniqueAttachmentId, attachment.uniqueAttachmentId) && Intrinsics.m123810e(this.avatar, attachment.avatar);
        }

        public int hashCode() {
            int iHashCode = ((this.text.hashCode() * 31) + this.attachment.hashCode()) * 31;
            String str = this.uniqueAttachmentId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            VirtualAgentControlInboundFileMessageFragment.Avatar avatar = this.avatar;
            return iHashCode2 + (avatar != null ? avatar.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Attachment(text=" + this.text + ", attachment=" + this.attachment + ", uniqueAttachmentId=" + this.uniqueAttachmentId + ", avatar=" + this.avatar + ")";
        }

        public /* synthetic */ Attachment(String str, AttachmentData attachmentData, String str2, VirtualAgentControlInboundFileMessageFragment.Avatar avatar, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, attachmentData, str2, (i14 & 8) != 0 ? null : avatar);
        }
    }
}
