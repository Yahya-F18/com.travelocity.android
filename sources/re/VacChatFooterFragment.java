package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: VacChatFooterFragment.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001:\u0007'0#)\u001b\u001d\u001fBE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001b\u0010!R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010\"\u0012\u0004\b%\u0010&\u001a\u0004\b#\u0010$R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b\u001f\u0010-R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u0010\u0012R\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b1\u0010/\u001a\u0004\b'\u0010\u0012¨\u00062"}, m122960d2 = {"Lre/vf0;", "Lma/m0;", "Lre/vf0$g;", "send", "Lre/vf0$c;", "input", "Lre/vf0$a;", "attach", "Lre/vf0$b;", "attachment", "Lre/vf0$d;", "microphone", "", "disabledInputPlaceholder", "__typename", "<init>", "(Lre/vf0$g;Lre/vf0$c;Lre/vf0$a;Lre/vf0$b;Lre/vf0$d;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lre/vf0$g;", PhoneLaunchActivity.TAG, "()Lre/vf0$g;", "e", "Lre/vf0$c;", "()Lre/vf0$c;", "Lre/vf0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lre/vf0$a;", "getAttach$annotations", "()V", "g", "Lre/vf0$b;", "b", "()Lre/vf0$b;", "h", "Lre/vf0$d;", "()Lre/vf0$d;", "i", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "j", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.vf0, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class VacChatFooterFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Send send;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Input input;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Attach attach;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Attachment attachment;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Microphone microphone;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String disabledInputPlaceholder;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* compiled from: VacChatFooterFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/vf0$a;", "", "", "__typename", "Lre/hx;", "iconEgdsButtonFragment", "<init>", "(Ljava/lang/String;Lre/hx;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/hx;", "()Lre/hx;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.vf0$a, reason: from toString */
    public static final /* data */ class Attach {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IconEgdsButtonFragment iconEgdsButtonFragment;

        public Attach(@NotNull String __typename, @NotNull IconEgdsButtonFragment iconEgdsButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(iconEgdsButtonFragment, "iconEgdsButtonFragment");
            this.__typename = __typename;
            this.iconEgdsButtonFragment = iconEgdsButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IconEgdsButtonFragment getIconEgdsButtonFragment() {
            return this.iconEgdsButtonFragment;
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
            if (!(other instanceof Attach)) {
                return false;
            }
            Attach attach = (Attach) other;
            return Intrinsics.m123810e(this.__typename, attach.__typename) && Intrinsics.m123810e(this.iconEgdsButtonFragment, attach.iconEgdsButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.iconEgdsButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Attach(__typename=" + this.__typename + ", iconEgdsButtonFragment=" + this.iconEgdsButtonFragment + ")";
        }
    }

    /* compiled from: VacChatFooterFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/vf0$b;", "", "", "__typename", "Lre/lg0;", "virtualAgentControlButtonFragment", "<init>", "(Ljava/lang/String;Lre/lg0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/lg0;", "()Lre/lg0;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.vf0$b, reason: from toString */
    public static final /* data */ class Attachment {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VirtualAgentControlButtonFragment virtualAgentControlButtonFragment;

        public Attachment(@NotNull String __typename, @NotNull VirtualAgentControlButtonFragment virtualAgentControlButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(virtualAgentControlButtonFragment, "virtualAgentControlButtonFragment");
            this.__typename = __typename;
            this.virtualAgentControlButtonFragment = virtualAgentControlButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VirtualAgentControlButtonFragment getVirtualAgentControlButtonFragment() {
            return this.virtualAgentControlButtonFragment;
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
            return Intrinsics.m123810e(this.__typename, attachment.__typename) && Intrinsics.m123810e(this.virtualAgentControlButtonFragment, attachment.virtualAgentControlButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.virtualAgentControlButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Attachment(__typename=" + this.__typename + ", virtualAgentControlButtonFragment=" + this.virtualAgentControlButtonFragment + ")";
        }
    }

    /* compiled from: VacChatFooterFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lre/vf0$c;", "", "", "__typename", "Lre/vf0$f;", "onEGDSTypeaheadInputField", "Lre/vf0$e;", "onEGDSTextInputField", "<init>", "(Ljava/lang/String;Lre/vf0$f;Lre/vf0$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lre/vf0$f;", "()Lre/vf0$f;", "Lre/vf0$e;", "()Lre/vf0$e;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.vf0$c, reason: from toString */
    public static final /* data */ class Input {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnEGDSTypeaheadInputField onEGDSTypeaheadInputField;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnEGDSTextInputField onEGDSTextInputField;

        public Input(@NotNull String __typename, OnEGDSTypeaheadInputField onEGDSTypeaheadInputField, OnEGDSTextInputField onEGDSTextInputField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onEGDSTypeaheadInputField = onEGDSTypeaheadInputField;
            this.onEGDSTextInputField = onEGDSTextInputField;
        }

        /* renamed from: a, reason: from getter */
        public final OnEGDSTextInputField getOnEGDSTextInputField() {
            return this.onEGDSTextInputField;
        }

        /* renamed from: b, reason: from getter */
        public final OnEGDSTypeaheadInputField getOnEGDSTypeaheadInputField() {
            return this.onEGDSTypeaheadInputField;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Input)) {
                return false;
            }
            Input input = (Input) other;
            return Intrinsics.m123810e(this.__typename, input.__typename) && Intrinsics.m123810e(this.onEGDSTypeaheadInputField, input.onEGDSTypeaheadInputField) && Intrinsics.m123810e(this.onEGDSTextInputField, input.onEGDSTextInputField);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnEGDSTypeaheadInputField onEGDSTypeaheadInputField = this.onEGDSTypeaheadInputField;
            int iHashCode2 = (iHashCode + (onEGDSTypeaheadInputField == null ? 0 : onEGDSTypeaheadInputField.hashCode())) * 31;
            OnEGDSTextInputField onEGDSTextInputField = this.onEGDSTextInputField;
            return iHashCode2 + (onEGDSTextInputField != null ? onEGDSTextInputField.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Input(__typename=" + this.__typename + ", onEGDSTypeaheadInputField=" + this.onEGDSTypeaheadInputField + ", onEGDSTextInputField=" + this.onEGDSTextInputField + ")";
        }
    }

    /* compiled from: VacChatFooterFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/vf0$d;", "", "", "__typename", "Lre/hx;", "iconEgdsButtonFragment", "<init>", "(Ljava/lang/String;Lre/hx;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/hx;", "()Lre/hx;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.vf0$d, reason: from toString */
    public static final /* data */ class Microphone {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IconEgdsButtonFragment iconEgdsButtonFragment;

        public Microphone(@NotNull String __typename, @NotNull IconEgdsButtonFragment iconEgdsButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(iconEgdsButtonFragment, "iconEgdsButtonFragment");
            this.__typename = __typename;
            this.iconEgdsButtonFragment = iconEgdsButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IconEgdsButtonFragment getIconEgdsButtonFragment() {
            return this.iconEgdsButtonFragment;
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
            if (!(other instanceof Microphone)) {
                return false;
            }
            Microphone microphone = (Microphone) other;
            return Intrinsics.m123810e(this.__typename, microphone.__typename) && Intrinsics.m123810e(this.iconEgdsButtonFragment, microphone.iconEgdsButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.iconEgdsButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Microphone(__typename=" + this.__typename + ", iconEgdsButtonFragment=" + this.iconEgdsButtonFragment + ")";
        }
    }

    /* compiled from: VacChatFooterFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u0019"}, m122960d2 = {"Lre/vf0$e;", "", "", PillElement.JSON_PROPERTY_LABEL, "placeholder", "", "readOnly", "__typename", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "()Z", "d", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.vf0$e, reason: from toString */
    public static final /* data */ class OnEGDSTextInputField {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String label;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String placeholder;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean readOnly;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public OnEGDSTextInputField(@NotNull String label, String str, boolean z14, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.label = label;
            this.placeholder = str;
            this.readOnly = z14;
            this.__typename = __typename;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* renamed from: b, reason: from getter */
        public final String getPlaceholder() {
            return this.placeholder;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getReadOnly() {
            return this.readOnly;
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
            if (!(other instanceof OnEGDSTextInputField)) {
                return false;
            }
            OnEGDSTextInputField onEGDSTextInputField = (OnEGDSTextInputField) other;
            return Intrinsics.m123810e(this.label, onEGDSTextInputField.label) && Intrinsics.m123810e(this.placeholder, onEGDSTextInputField.placeholder) && this.readOnly == onEGDSTextInputField.readOnly && Intrinsics.m123810e(this.__typename, onEGDSTextInputField.__typename);
        }

        public int hashCode() {
            int iHashCode = this.label.hashCode() * 31;
            String str = this.placeholder;
            return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.readOnly)) * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSTextInputField(label=" + this.label + ", placeholder=" + this.placeholder + ", readOnly=" + this.readOnly + ", __typename=" + this.__typename + ")";
        }
    }

    /* compiled from: VacChatFooterFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u0019"}, m122960d2 = {"Lre/vf0$f;", "", "", PillElement.JSON_PROPERTY_LABEL, "placeholder", "", "readOnly", "__typename", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "()Z", "d", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.vf0$f, reason: from toString */
    public static final /* data */ class OnEGDSTypeaheadInputField {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String label;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String placeholder;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean readOnly;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public OnEGDSTypeaheadInputField(@NotNull String label, String str, boolean z14, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.label = label;
            this.placeholder = str;
            this.readOnly = z14;
            this.__typename = __typename;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* renamed from: b, reason: from getter */
        public final String getPlaceholder() {
            return this.placeholder;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getReadOnly() {
            return this.readOnly;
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
            if (!(other instanceof OnEGDSTypeaheadInputField)) {
                return false;
            }
            OnEGDSTypeaheadInputField onEGDSTypeaheadInputField = (OnEGDSTypeaheadInputField) other;
            return Intrinsics.m123810e(this.label, onEGDSTypeaheadInputField.label) && Intrinsics.m123810e(this.placeholder, onEGDSTypeaheadInputField.placeholder) && this.readOnly == onEGDSTypeaheadInputField.readOnly && Intrinsics.m123810e(this.__typename, onEGDSTypeaheadInputField.__typename);
        }

        public int hashCode() {
            int iHashCode = this.label.hashCode() * 31;
            String str = this.placeholder;
            return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.readOnly)) * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSTypeaheadInputField(label=" + this.label + ", placeholder=" + this.placeholder + ", readOnly=" + this.readOnly + ", __typename=" + this.__typename + ")";
        }
    }

    /* compiled from: VacChatFooterFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/vf0$g;", "", "", "__typename", "Lre/hx;", "iconEgdsButtonFragment", "<init>", "(Ljava/lang/String;Lre/hx;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/hx;", "()Lre/hx;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.vf0$g, reason: from toString */
    public static final /* data */ class Send {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IconEgdsButtonFragment iconEgdsButtonFragment;

        public Send(@NotNull String __typename, @NotNull IconEgdsButtonFragment iconEgdsButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(iconEgdsButtonFragment, "iconEgdsButtonFragment");
            this.__typename = __typename;
            this.iconEgdsButtonFragment = iconEgdsButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IconEgdsButtonFragment getIconEgdsButtonFragment() {
            return this.iconEgdsButtonFragment;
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
            if (!(other instanceof Send)) {
                return false;
            }
            Send send = (Send) other;
            return Intrinsics.m123810e(this.__typename, send.__typename) && Intrinsics.m123810e(this.iconEgdsButtonFragment, send.iconEgdsButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.iconEgdsButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Send(__typename=" + this.__typename + ", iconEgdsButtonFragment=" + this.iconEgdsButtonFragment + ")";
        }
    }

    public VacChatFooterFragment(@NotNull Send send, @NotNull Input input, Attach attach, Attachment attachment, Microphone microphone, @NotNull String disabledInputPlaceholder, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(send, "send");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(disabledInputPlaceholder, "disabledInputPlaceholder");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.send = send;
        this.input = input;
        this.attach = attach;
        this.attachment = attachment;
        this.microphone = microphone;
        this.disabledInputPlaceholder = disabledInputPlaceholder;
        this.__typename = __typename;
    }

    /* renamed from: a, reason: from getter */
    public final Attach getAttach() {
        return this.attach;
    }

    /* renamed from: b, reason: from getter */
    public final Attachment getAttachment() {
        return this.attachment;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getDisabledInputPlaceholder() {
        return this.disabledInputPlaceholder;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Input getInput() {
        return this.input;
    }

    /* renamed from: e, reason: from getter */
    public final Microphone getMicrophone() {
        return this.microphone;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VacChatFooterFragment)) {
            return false;
        }
        VacChatFooterFragment vacChatFooterFragment = (VacChatFooterFragment) other;
        return Intrinsics.m123810e(this.send, vacChatFooterFragment.send) && Intrinsics.m123810e(this.input, vacChatFooterFragment.input) && Intrinsics.m123810e(this.attach, vacChatFooterFragment.attach) && Intrinsics.m123810e(this.attachment, vacChatFooterFragment.attachment) && Intrinsics.m123810e(this.microphone, vacChatFooterFragment.microphone) && Intrinsics.m123810e(this.disabledInputPlaceholder, vacChatFooterFragment.disabledInputPlaceholder) && Intrinsics.m123810e(this.__typename, vacChatFooterFragment.__typename);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final Send getSend() {
        return this.send;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = ((this.send.hashCode() * 31) + this.input.hashCode()) * 31;
        Attach attach = this.attach;
        int iHashCode2 = (iHashCode + (attach == null ? 0 : attach.hashCode())) * 31;
        Attachment attachment = this.attachment;
        int iHashCode3 = (iHashCode2 + (attachment == null ? 0 : attachment.hashCode())) * 31;
        Microphone microphone = this.microphone;
        return ((((iHashCode3 + (microphone != null ? microphone.hashCode() : 0)) * 31) + this.disabledInputPlaceholder.hashCode()) * 31) + this.__typename.hashCode();
    }

    @NotNull
    public String toString() {
        return "VacChatFooterFragment(send=" + this.send + ", input=" + this.input + ", attach=" + this.attach + ", attachment=" + this.attachment + ", microphone=" + this.microphone + ", disabledInputPlaceholder=" + this.disabledInputPlaceholder + ", __typename=" + this.__typename + ")";
    }
}
