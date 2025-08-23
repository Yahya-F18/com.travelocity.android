package re;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: LocalizationContentFragment.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001:\u0006\u001e\"&\u001c $BK\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b\u001c\u0010*R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b \u0010\u0013R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b$\u0010/R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b(\u00102¨\u00063"}, m122960d2 = {"Lre/gy;", "Lma/m0;", "Lre/gy$a;", "activityIndicator", "Lre/gy$b;", "attachment", "Lre/gy$c;", "dialog", "Lre/gy$d;", "error", "", "id", "Lre/gy$e;", GrowthMobileProviderImpl.MESSAGE, "Lre/gy$f;", "participant", "<init>", "(Lre/gy$a;Lre/gy$b;Lre/gy$c;Lre/gy$d;Ljava/lang/String;Lre/gy$e;Lre/gy$f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lre/gy$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lre/gy$a;", "e", "Lre/gy$b;", "b", "()Lre/gy$b;", PhoneLaunchActivity.TAG, "Lre/gy$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lre/gy$c;", "g", "Lre/gy$d;", "()Lre/gy$d;", "h", "Ljava/lang/String;", "i", "Lre/gy$e;", "()Lre/gy$e;", "j", "Lre/gy$f;", "()Lre/gy$f;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.gy, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class LocalizationContentFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ActivityIndicator activityIndicator;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Attachment attachment;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Dialog dialog;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Error error;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Message message;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final Participant participant;

    /* compiled from: LocalizationContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/gy$a;", "", "", "__typename", "Lre/j;", "activityIndicatorLocalizationFragment", "<init>", "(Ljava/lang/String;Lre/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/j;", "()Lre/j;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.gy$a, reason: from toString */
    public static final /* data */ class ActivityIndicator {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ActivityIndicatorLocalizationFragment activityIndicatorLocalizationFragment;

        public ActivityIndicator(@NotNull String __typename, @NotNull ActivityIndicatorLocalizationFragment activityIndicatorLocalizationFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(activityIndicatorLocalizationFragment, "activityIndicatorLocalizationFragment");
            this.__typename = __typename;
            this.activityIndicatorLocalizationFragment = activityIndicatorLocalizationFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ActivityIndicatorLocalizationFragment getActivityIndicatorLocalizationFragment() {
            return this.activityIndicatorLocalizationFragment;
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
            if (!(other instanceof ActivityIndicator)) {
                return false;
            }
            ActivityIndicator activityIndicator = (ActivityIndicator) other;
            return Intrinsics.m123810e(this.__typename, activityIndicator.__typename) && Intrinsics.m123810e(this.activityIndicatorLocalizationFragment, activityIndicator.activityIndicatorLocalizationFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.activityIndicatorLocalizationFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActivityIndicator(__typename=" + this.__typename + ", activityIndicatorLocalizationFragment=" + this.activityIndicatorLocalizationFragment + ")";
        }
    }

    /* compiled from: LocalizationContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/gy$b;", "", "", "__typename", "Lre/p;", "attachmentLocalizationFragment", "<init>", "(Ljava/lang/String;Lre/p;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/p;", "()Lre/p;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.gy$b, reason: from toString */
    public static final /* data */ class Attachment {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AttachmentLocalizationFragment attachmentLocalizationFragment;

        public Attachment(@NotNull String __typename, @NotNull AttachmentLocalizationFragment attachmentLocalizationFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(attachmentLocalizationFragment, "attachmentLocalizationFragment");
            this.__typename = __typename;
            this.attachmentLocalizationFragment = attachmentLocalizationFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AttachmentLocalizationFragment getAttachmentLocalizationFragment() {
            return this.attachmentLocalizationFragment;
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
            return Intrinsics.m123810e(this.__typename, attachment.__typename) && Intrinsics.m123810e(this.attachmentLocalizationFragment, attachment.attachmentLocalizationFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.attachmentLocalizationFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Attachment(__typename=" + this.__typename + ", attachmentLocalizationFragment=" + this.attachmentLocalizationFragment + ")";
        }
    }

    /* compiled from: LocalizationContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/gy$c;", "", "", "__typename", "Lre/sr;", "dialogLocalizationFragment", "<init>", "(Ljava/lang/String;Lre/sr;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/sr;", "()Lre/sr;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.gy$c, reason: from toString */
    public static final /* data */ class Dialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DialogLocalizationFragment dialogLocalizationFragment;

        public Dialog(@NotNull String __typename, @NotNull DialogLocalizationFragment dialogLocalizationFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dialogLocalizationFragment, "dialogLocalizationFragment");
            this.__typename = __typename;
            this.dialogLocalizationFragment = dialogLocalizationFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DialogLocalizationFragment getDialogLocalizationFragment() {
            return this.dialogLocalizationFragment;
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
            if (!(other instanceof Dialog)) {
                return false;
            }
            Dialog dialog = (Dialog) other;
            return Intrinsics.m123810e(this.__typename, dialog.__typename) && Intrinsics.m123810e(this.dialogLocalizationFragment, dialog.dialogLocalizationFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.dialogLocalizationFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Dialog(__typename=" + this.__typename + ", dialogLocalizationFragment=" + this.dialogLocalizationFragment + ")";
        }
    }

    /* compiled from: LocalizationContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/gy$d;", "", "", "__typename", "Lre/yu;", "errorLocalizationFragment", "<init>", "(Ljava/lang/String;Lre/yu;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/yu;", "()Lre/yu;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.gy$d, reason: from toString */
    public static final /* data */ class Error {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ErrorLocalizationFragment errorLocalizationFragment;

        public Error(@NotNull String __typename, @NotNull ErrorLocalizationFragment errorLocalizationFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(errorLocalizationFragment, "errorLocalizationFragment");
            this.__typename = __typename;
            this.errorLocalizationFragment = errorLocalizationFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ErrorLocalizationFragment getErrorLocalizationFragment() {
            return this.errorLocalizationFragment;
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
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return Intrinsics.m123810e(this.__typename, error.__typename) && Intrinsics.m123810e(this.errorLocalizationFragment, error.errorLocalizationFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.errorLocalizationFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(__typename=" + this.__typename + ", errorLocalizationFragment=" + this.errorLocalizationFragment + ")";
        }
    }

    /* compiled from: LocalizationContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/gy$e;", "", "", "__typename", "Lre/t20;", "messageLocalizationFragment", "<init>", "(Ljava/lang/String;Lre/t20;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/t20;", "()Lre/t20;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.gy$e, reason: from toString */
    public static final /* data */ class Message {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final MessageLocalizationFragment messageLocalizationFragment;

        public Message(@NotNull String __typename, @NotNull MessageLocalizationFragment messageLocalizationFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(messageLocalizationFragment, "messageLocalizationFragment");
            this.__typename = __typename;
            this.messageLocalizationFragment = messageLocalizationFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final MessageLocalizationFragment getMessageLocalizationFragment() {
            return this.messageLocalizationFragment;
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
            if (!(other instanceof Message)) {
                return false;
            }
            Message message = (Message) other;
            return Intrinsics.m123810e(this.__typename, message.__typename) && Intrinsics.m123810e(this.messageLocalizationFragment, message.messageLocalizationFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.messageLocalizationFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Message(__typename=" + this.__typename + ", messageLocalizationFragment=" + this.messageLocalizationFragment + ")";
        }
    }

    /* compiled from: LocalizationContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/gy$f;", "", "", "__typename", "Lre/pa0;", "participantLocalizationFragment", "<init>", "(Ljava/lang/String;Lre/pa0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/pa0;", "()Lre/pa0;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.gy$f, reason: from toString */
    public static final /* data */ class Participant {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ParticipantLocalizationFragment participantLocalizationFragment;

        public Participant(@NotNull String __typename, @NotNull ParticipantLocalizationFragment participantLocalizationFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(participantLocalizationFragment, "participantLocalizationFragment");
            this.__typename = __typename;
            this.participantLocalizationFragment = participantLocalizationFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ParticipantLocalizationFragment getParticipantLocalizationFragment() {
            return this.participantLocalizationFragment;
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
            if (!(other instanceof Participant)) {
                return false;
            }
            Participant participant = (Participant) other;
            return Intrinsics.m123810e(this.__typename, participant.__typename) && Intrinsics.m123810e(this.participantLocalizationFragment, participant.participantLocalizationFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.participantLocalizationFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Participant(__typename=" + this.__typename + ", participantLocalizationFragment=" + this.participantLocalizationFragment + ")";
        }
    }

    public LocalizationContentFragment(ActivityIndicator activityIndicator, Attachment attachment, Dialog dialog, Error error, @NotNull String id4, Message message, Participant participant) {
        Intrinsics.checkNotNullParameter(id4, "id");
        this.activityIndicator = activityIndicator;
        this.attachment = attachment;
        this.dialog = dialog;
        this.error = error;
        this.id = id4;
        this.message = message;
        this.participant = participant;
    }

    /* renamed from: a, reason: from getter */
    public final ActivityIndicator getActivityIndicator() {
        return this.activityIndicator;
    }

    /* renamed from: b, reason: from getter */
    public final Attachment getAttachment() {
        return this.attachment;
    }

    /* renamed from: c, reason: from getter */
    public final Dialog getDialog() {
        return this.dialog;
    }

    /* renamed from: d, reason: from getter */
    public final Error getError() {
        return this.error;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocalizationContentFragment)) {
            return false;
        }
        LocalizationContentFragment localizationContentFragment = (LocalizationContentFragment) other;
        return Intrinsics.m123810e(this.activityIndicator, localizationContentFragment.activityIndicator) && Intrinsics.m123810e(this.attachment, localizationContentFragment.attachment) && Intrinsics.m123810e(this.dialog, localizationContentFragment.dialog) && Intrinsics.m123810e(this.error, localizationContentFragment.error) && Intrinsics.m123810e(this.id, localizationContentFragment.id) && Intrinsics.m123810e(this.message, localizationContentFragment.message) && Intrinsics.m123810e(this.participant, localizationContentFragment.participant);
    }

    /* renamed from: f, reason: from getter */
    public final Message getMessage() {
        return this.message;
    }

    /* renamed from: g, reason: from getter */
    public final Participant getParticipant() {
        return this.participant;
    }

    public int hashCode() {
        ActivityIndicator activityIndicator = this.activityIndicator;
        int iHashCode = (activityIndicator == null ? 0 : activityIndicator.hashCode()) * 31;
        Attachment attachment = this.attachment;
        int iHashCode2 = (iHashCode + (attachment == null ? 0 : attachment.hashCode())) * 31;
        Dialog dialog = this.dialog;
        int iHashCode3 = (iHashCode2 + (dialog == null ? 0 : dialog.hashCode())) * 31;
        Error error = this.error;
        int iHashCode4 = (((iHashCode3 + (error == null ? 0 : error.hashCode())) * 31) + this.id.hashCode()) * 31;
        Message message = this.message;
        int iHashCode5 = (iHashCode4 + (message == null ? 0 : message.hashCode())) * 31;
        Participant participant = this.participant;
        return iHashCode5 + (participant != null ? participant.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LocalizationContentFragment(activityIndicator=" + this.activityIndicator + ", attachment=" + this.attachment + ", dialog=" + this.dialog + ", error=" + this.error + ", id=" + this.id + ", message=" + this.message + ", participant=" + this.participant + ")";
    }
}
