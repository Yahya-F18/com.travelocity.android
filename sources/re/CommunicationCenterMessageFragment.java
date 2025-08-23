package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import ge.EgdsStylizedText;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommunicationCenterMessageFragment.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b \b\u0087\b\u0018\u00002\u00020\u0001:\u0007&/*$(0.B\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R(\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010)\u0012\u0004\b,\u0010-\u001a\u0004\b*\u0010+R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b.\u0010)\u001a\u0004\b/\u0010+R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b0\u0010)\u001a\u0004\b$\u0010+R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b1\u0010)\u001a\u0004\b(\u0010+R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b.\u00104R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b1\u00107R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b2\u0010\u001bR\u0017\u0010\u0013\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b:\u00109\u001a\u0004\b5\u0010\u001bR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b8\u0010=R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b0\u0010@¨\u0006A"}, m122960d2 = {"Lre/dh;", "Lma/m0;", "Lmd0/w20;", "alignment", "", "Lre/dh$a;", "attachments", "Lre/dh$b;", "attachmentList", "Lre/dh$c;", "bookingUpdates", "Lre/dh$d;", "callToActionButtons", "Lre/dh$e;", "description", "Lmd0/b50;", "messageType", "", "senderName", "timeStamp", "Lre/dh$g;", "title", "Lre/dh$f;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Lmd0/w20;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lre/dh$e;Lmd0/b50;Ljava/lang/String;Ljava/lang/String;Lre/dh$g;Lre/dh$f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmd0/w20;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/w20;", "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "getAttachments$annotations", "()V", PhoneLaunchActivity.TAG, "b", "g", "h", "i", "Lre/dh$e;", "()Lre/dh$e;", "j", "Lmd0/b50;", "()Lmd0/b50;", "k", "Ljava/lang/String;", "l", "m", "Lre/dh$g;", "()Lre/dh$g;", "n", "Lre/dh$f;", "()Lre/dh$f;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.dh, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class CommunicationCenterMessageFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final md0.w20 alignment;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<Attachment> attachments;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<AttachmentList> attachmentList;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<BookingUpdate> bookingUpdates;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<CallToActionButton> callToActionButtons;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Description description;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final md0.b50 messageType;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final String senderName;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final String timeStamp;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final Title title;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final Icon icon;

    /* compiled from: CommunicationCenterMessageFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/dh$a;", "", "", "__typename", "Lre/rg;", "communicationCenterButton", "<init>", "(Ljava/lang/String;Lre/rg;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/rg;", "()Lre/rg;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.dh$a, reason: from toString */
    public static final /* data */ class Attachment {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CommunicationCenterButton communicationCenterButton;

        public Attachment(@NotNull String __typename, @NotNull CommunicationCenterButton communicationCenterButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(communicationCenterButton, "communicationCenterButton");
            this.__typename = __typename;
            this.communicationCenterButton = communicationCenterButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CommunicationCenterButton getCommunicationCenterButton() {
            return this.communicationCenterButton;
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
            if (!(other instanceof Attachment)) {
                return false;
            }
            Attachment attachment = (Attachment) other;
            return Intrinsics.m123810e(this.__typename, attachment.__typename) && Intrinsics.m123810e(this.communicationCenterButton, attachment.communicationCenterButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.communicationCenterButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "Attachment(__typename=" + this.__typename + ", communicationCenterButton=" + this.communicationCenterButton + ")";
        }
    }

    /* compiled from: CommunicationCenterMessageFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/dh$b;", "", "", "__typename", "Lre/bg;", "communicationCenterAttachmentListFragment", "<init>", "(Ljava/lang/String;Lre/bg;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/bg;", "()Lre/bg;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.dh$b, reason: from toString */
    public static final /* data */ class AttachmentList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CommunicationCenterAttachmentListFragment communicationCenterAttachmentListFragment;

        public AttachmentList(@NotNull String __typename, @NotNull CommunicationCenterAttachmentListFragment communicationCenterAttachmentListFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(communicationCenterAttachmentListFragment, "communicationCenterAttachmentListFragment");
            this.__typename = __typename;
            this.communicationCenterAttachmentListFragment = communicationCenterAttachmentListFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CommunicationCenterAttachmentListFragment getCommunicationCenterAttachmentListFragment() {
            return this.communicationCenterAttachmentListFragment;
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
            if (!(other instanceof AttachmentList)) {
                return false;
            }
            AttachmentList attachmentList = (AttachmentList) other;
            return Intrinsics.m123810e(this.__typename, attachmentList.__typename) && Intrinsics.m123810e(this.communicationCenterAttachmentListFragment, attachmentList.communicationCenterAttachmentListFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.communicationCenterAttachmentListFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "AttachmentList(__typename=" + this.__typename + ", communicationCenterAttachmentListFragment=" + this.communicationCenterAttachmentListFragment + ")";
        }
    }

    /* compiled from: CommunicationCenterMessageFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/dh$c;", "", "", "__typename", "Lre/mg;", "communicationCenterBookingUpdateFragment", "<init>", "(Ljava/lang/String;Lre/mg;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/mg;", "()Lre/mg;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.dh$c, reason: from toString */
    public static final /* data */ class BookingUpdate {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CommunicationCenterBookingUpdateFragment communicationCenterBookingUpdateFragment;

        public BookingUpdate(@NotNull String __typename, @NotNull CommunicationCenterBookingUpdateFragment communicationCenterBookingUpdateFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(communicationCenterBookingUpdateFragment, "communicationCenterBookingUpdateFragment");
            this.__typename = __typename;
            this.communicationCenterBookingUpdateFragment = communicationCenterBookingUpdateFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CommunicationCenterBookingUpdateFragment getCommunicationCenterBookingUpdateFragment() {
            return this.communicationCenterBookingUpdateFragment;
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
            if (!(other instanceof BookingUpdate)) {
                return false;
            }
            BookingUpdate bookingUpdate = (BookingUpdate) other;
            return Intrinsics.m123810e(this.__typename, bookingUpdate.__typename) && Intrinsics.m123810e(this.communicationCenterBookingUpdateFragment, bookingUpdate.communicationCenterBookingUpdateFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.communicationCenterBookingUpdateFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "BookingUpdate(__typename=" + this.__typename + ", communicationCenterBookingUpdateFragment=" + this.communicationCenterBookingUpdateFragment + ")";
        }
    }

    /* compiled from: CommunicationCenterMessageFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/dh$d;", "", "", "__typename", "Lre/rg;", "communicationCenterButton", "<init>", "(Ljava/lang/String;Lre/rg;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/rg;", "()Lre/rg;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.dh$d, reason: from toString */
    public static final /* data */ class CallToActionButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CommunicationCenterButton communicationCenterButton;

        public CallToActionButton(@NotNull String __typename, @NotNull CommunicationCenterButton communicationCenterButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(communicationCenterButton, "communicationCenterButton");
            this.__typename = __typename;
            this.communicationCenterButton = communicationCenterButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CommunicationCenterButton getCommunicationCenterButton() {
            return this.communicationCenterButton;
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
            if (!(other instanceof CallToActionButton)) {
                return false;
            }
            CallToActionButton callToActionButton = (CallToActionButton) other;
            return Intrinsics.m123810e(this.__typename, callToActionButton.__typename) && Intrinsics.m123810e(this.communicationCenterButton, callToActionButton.communicationCenterButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.communicationCenterButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "CallToActionButton(__typename=" + this.__typename + ", communicationCenterButton=" + this.communicationCenterButton + ")";
        }
    }

    /* compiled from: CommunicationCenterMessageFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/dh$e;", "", "", "__typename", "Lre/zg;", "communicationCenterMessageDescriptionFragment", "<init>", "(Ljava/lang/String;Lre/zg;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/zg;", "()Lre/zg;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.dh$e, reason: from toString */
    public static final /* data */ class Description {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CommunicationCenterMessageDescriptionFragment communicationCenterMessageDescriptionFragment;

        public Description(@NotNull String __typename, @NotNull CommunicationCenterMessageDescriptionFragment communicationCenterMessageDescriptionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(communicationCenterMessageDescriptionFragment, "communicationCenterMessageDescriptionFragment");
            this.__typename = __typename;
            this.communicationCenterMessageDescriptionFragment = communicationCenterMessageDescriptionFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CommunicationCenterMessageDescriptionFragment getCommunicationCenterMessageDescriptionFragment() {
            return this.communicationCenterMessageDescriptionFragment;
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
            if (!(other instanceof Description)) {
                return false;
            }
            Description description = (Description) other;
            return Intrinsics.m123810e(this.__typename, description.__typename) && Intrinsics.m123810e(this.communicationCenterMessageDescriptionFragment, description.communicationCenterMessageDescriptionFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.communicationCenterMessageDescriptionFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Description(__typename=" + this.__typename + ", communicationCenterMessageDescriptionFragment=" + this.communicationCenterMessageDescriptionFragment + ")";
        }
    }

    /* compiled from: CommunicationCenterMessageFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/dh$f;", "", "", "__typename", "Lre/kx;", "iconFragment", "<init>", "(Ljava/lang/String;Lre/kx;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/kx;", "()Lre/kx;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.dh$f, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IconFragment iconFragment;

        public Icon(@NotNull String __typename, @NotNull IconFragment iconFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(iconFragment, "iconFragment");
            this.__typename = __typename;
            this.iconFragment = iconFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IconFragment getIconFragment() {
            return this.iconFragment;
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
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.m123810e(this.__typename, icon.__typename) && Intrinsics.m123810e(this.iconFragment, icon.iconFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.iconFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(__typename=" + this.__typename + ", iconFragment=" + this.iconFragment + ")";
        }
    }

    /* compiled from: CommunicationCenterMessageFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/dh$g;", "", "", "__typename", "Lge/c9;", "egdsStylizedText", "<init>", "(Ljava/lang/String;Lge/c9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/c9;", "()Lge/c9;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.dh$g, reason: from toString */
    public static final /* data */ class Title {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStylizedText egdsStylizedText;

        public Title(@NotNull String __typename, @NotNull EgdsStylizedText egdsStylizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStylizedText, "egdsStylizedText");
            this.__typename = __typename;
            this.egdsStylizedText = egdsStylizedText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStylizedText getEgdsStylizedText() {
            return this.egdsStylizedText;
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
            if (!(other instanceof Title)) {
                return false;
            }
            Title title = (Title) other;
            return Intrinsics.m123810e(this.__typename, title.__typename) && Intrinsics.m123810e(this.egdsStylizedText, title.egdsStylizedText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStylizedText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Title(__typename=" + this.__typename + ", egdsStylizedText=" + this.egdsStylizedText + ")";
        }
    }

    public CommunicationCenterMessageFragment(@NotNull md0.w20 alignment, List<Attachment> list, List<AttachmentList> list2, List<BookingUpdate> list3, List<CallToActionButton> list4, Description description, @NotNull md0.b50 messageType, String str, @NotNull String timeStamp, Title title, Icon icon) {
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        this.alignment = alignment;
        this.attachments = list;
        this.attachmentList = list2;
        this.bookingUpdates = list3;
        this.callToActionButtons = list4;
        this.description = description;
        this.messageType = messageType;
        this.senderName = str;
        this.timeStamp = timeStamp;
        this.title = title;
        this.icon = icon;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final md0.w20 getAlignment() {
        return this.alignment;
    }

    /* renamed from: b */
    public final List<AttachmentList> m199920b() {
        return this.attachmentList;
    }

    /* renamed from: c */
    public final List<Attachment> m199921c() {
        return this.attachments;
    }

    /* renamed from: d */
    public final List<BookingUpdate> m199922d() {
        return this.bookingUpdates;
    }

    /* renamed from: e */
    public final List<CallToActionButton> m199923e() {
        return this.callToActionButtons;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommunicationCenterMessageFragment)) {
            return false;
        }
        CommunicationCenterMessageFragment communicationCenterMessageFragment = (CommunicationCenterMessageFragment) other;
        return this.alignment == communicationCenterMessageFragment.alignment && Intrinsics.m123810e(this.attachments, communicationCenterMessageFragment.attachments) && Intrinsics.m123810e(this.attachmentList, communicationCenterMessageFragment.attachmentList) && Intrinsics.m123810e(this.bookingUpdates, communicationCenterMessageFragment.bookingUpdates) && Intrinsics.m123810e(this.callToActionButtons, communicationCenterMessageFragment.callToActionButtons) && Intrinsics.m123810e(this.description, communicationCenterMessageFragment.description) && this.messageType == communicationCenterMessageFragment.messageType && Intrinsics.m123810e(this.senderName, communicationCenterMessageFragment.senderName) && Intrinsics.m123810e(this.timeStamp, communicationCenterMessageFragment.timeStamp) && Intrinsics.m123810e(this.title, communicationCenterMessageFragment.title) && Intrinsics.m123810e(this.icon, communicationCenterMessageFragment.icon);
    }

    /* renamed from: f, reason: from getter */
    public final Description getDescription() {
        return this.description;
    }

    /* renamed from: g, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final md0.b50 getMessageType() {
        return this.messageType;
    }

    public int hashCode() {
        int iHashCode = this.alignment.hashCode() * 31;
        List<Attachment> list = this.attachments;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<AttachmentList> list2 = this.attachmentList;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<BookingUpdate> list3 = this.bookingUpdates;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<CallToActionButton> list4 = this.callToActionButtons;
        int iHashCode5 = (iHashCode4 + (list4 == null ? 0 : list4.hashCode())) * 31;
        Description description = this.description;
        int iHashCode6 = (((iHashCode5 + (description == null ? 0 : description.hashCode())) * 31) + this.messageType.hashCode()) * 31;
        String str = this.senderName;
        int iHashCode7 = (((iHashCode6 + (str == null ? 0 : str.hashCode())) * 31) + this.timeStamp.hashCode()) * 31;
        Title title = this.title;
        int iHashCode8 = (iHashCode7 + (title == null ? 0 : title.hashCode())) * 31;
        Icon icon = this.icon;
        return iHashCode8 + (icon != null ? icon.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final String getSenderName() {
        return this.senderName;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final String getTimeStamp() {
        return this.timeStamp;
    }

    /* renamed from: k, reason: from getter */
    public final Title getTitle() {
        return this.title;
    }

    @NotNull
    public String toString() {
        return "CommunicationCenterMessageFragment(alignment=" + this.alignment + ", attachments=" + this.attachments + ", attachmentList=" + this.attachmentList + ", bookingUpdates=" + this.bookingUpdates + ", callToActionButtons=" + this.callToActionButtons + ", description=" + this.description + ", messageType=" + this.messageType + ", senderName=" + this.senderName + ", timeStamp=" + this.timeStamp + ", title=" + this.title + ", icon=" + this.icon + ")";
    }
}
