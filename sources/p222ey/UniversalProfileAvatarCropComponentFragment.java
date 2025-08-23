package p222ey;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import tm.UniversalProfileImpressionAnalyticEvent;

/* compiled from: UniversalProfileAvatarCropComponentFragment.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b'\b\u0087\b\u0018\u00002\u00020\u0001:\u000e-1$3;C&@G/6')+Be\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u001bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b$\u00105R \u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b6\u00107\u0012\u0004\b9\u0010:\u001a\u0004\b'\u00108R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b3\u0010=R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b&\u0010>\u001a\u0004\b+\u0010?R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b/\u0010BR \u0010\u0016\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bC\u0010D\u0012\u0004\bF\u0010:\u001a\u0004\b6\u0010ER\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bG\u0010%\u001a\u0004\b;\u0010\u001b¨\u0006H"}, m122960d2 = {"Ley/k0;", "Lma/m0;", "", "__typename", "", "Ley/k0$b;", "analytics", "Ley/k0$c;", "choosePhotoButton", "Ley/k0$d;", "discardUpdatesDialog", "Ley/k0$h;", "imageCropper", "Ley/k0$j;", "imageUploadConfiguration", "Ley/k0$m;", "saveButton", "Ley/k0$k;", "maxFileSizeValidation", "Ley/k0$l;", "maxImageDimensionsValidation", "Ley/k0$n;", "uploadFailureError", "uploadingText", "<init>", "(Ljava/lang/String;Ljava/util/List;Ley/k0$c;Ley/k0$d;Ley/k0$h;Ley/k0$j;Ley/k0$m;Ley/k0$k;Ley/k0$l;Ley/k0$n;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "k", "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Ley/k0$c;", "b", "()Ley/k0$c;", "g", "Ley/k0$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ley/k0$d;", "h", "Ley/k0$h;", "()Ley/k0$h;", "i", "Ley/k0$j;", "()Ley/k0$j;", "getImageUploadConfiguration$annotations", "()V", "j", "Ley/k0$m;", "()Ley/k0$m;", "Ley/k0$k;", "()Ley/k0$k;", "l", "Ley/k0$l;", "()Ley/k0$l;", "m", "Ley/k0$n;", "()Ley/k0$n;", "getUploadFailureError$annotations", "n", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ey.k0, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class UniversalProfileAvatarCropComponentFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Analytic> analytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final ChoosePhotoButton choosePhotoButton;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final DiscardUpdatesDialog discardUpdatesDialog;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final ImageCropper imageCropper;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final ImageUploadConfiguration imageUploadConfiguration;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final SaveButton saveButton;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final MaxFileSizeValidation maxFileSizeValidation;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final MaxImageDimensionsValidation maxImageDimensionsValidation;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final UploadFailureError uploadFailureError;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final String uploadingText;

    /* compiled from: UniversalProfileAvatarCropComponentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ley/k0$a;", "", "", "__typename", "Ltm/n8;", "universalProfileImpressionAnalyticEvent", "<init>", "(Ljava/lang/String;Ltm/n8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/n8;", "()Ltm/n8;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.k0$a, reason: from toString */
    public static final /* data */ class Analytic1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UniversalProfileImpressionAnalyticEvent universalProfileImpressionAnalyticEvent;

        public Analytic1(@NotNull String __typename, UniversalProfileImpressionAnalyticEvent universalProfileImpressionAnalyticEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.universalProfileImpressionAnalyticEvent = universalProfileImpressionAnalyticEvent;
        }

        /* renamed from: a, reason: from getter */
        public final UniversalProfileImpressionAnalyticEvent getUniversalProfileImpressionAnalyticEvent() {
            return this.universalProfileImpressionAnalyticEvent;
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
            if (!(other instanceof Analytic1)) {
                return false;
            }
            Analytic1 analytic1 = (Analytic1) other;
            return Intrinsics.m123810e(this.__typename, analytic1.__typename) && Intrinsics.m123810e(this.universalProfileImpressionAnalyticEvent, analytic1.universalProfileImpressionAnalyticEvent);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UniversalProfileImpressionAnalyticEvent universalProfileImpressionAnalyticEvent = this.universalProfileImpressionAnalyticEvent;
            return iHashCode + (universalProfileImpressionAnalyticEvent == null ? 0 : universalProfileImpressionAnalyticEvent.hashCode());
        }

        @NotNull
        public String toString() {
            return "Analytic1(__typename=" + this.__typename + ", universalProfileImpressionAnalyticEvent=" + this.universalProfileImpressionAnalyticEvent + ")";
        }
    }

    /* compiled from: UniversalProfileAvatarCropComponentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ley/k0$b;", "", "", "__typename", "Ltm/n8;", "universalProfileImpressionAnalyticEvent", "<init>", "(Ljava/lang/String;Ltm/n8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/n8;", "()Ltm/n8;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.k0$b, reason: from toString */
    public static final /* data */ class Analytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UniversalProfileImpressionAnalyticEvent universalProfileImpressionAnalyticEvent;

        public Analytic(@NotNull String __typename, UniversalProfileImpressionAnalyticEvent universalProfileImpressionAnalyticEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.universalProfileImpressionAnalyticEvent = universalProfileImpressionAnalyticEvent;
        }

        /* renamed from: a, reason: from getter */
        public final UniversalProfileImpressionAnalyticEvent getUniversalProfileImpressionAnalyticEvent() {
            return this.universalProfileImpressionAnalyticEvent;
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
            if (!(other instanceof Analytic)) {
                return false;
            }
            Analytic analytic = (Analytic) other;
            return Intrinsics.m123810e(this.__typename, analytic.__typename) && Intrinsics.m123810e(this.universalProfileImpressionAnalyticEvent, analytic.universalProfileImpressionAnalyticEvent);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UniversalProfileImpressionAnalyticEvent universalProfileImpressionAnalyticEvent = this.universalProfileImpressionAnalyticEvent;
            return iHashCode + (universalProfileImpressionAnalyticEvent == null ? 0 : universalProfileImpressionAnalyticEvent.hashCode());
        }

        @NotNull
        public String toString() {
            return "Analytic(__typename=" + this.__typename + ", universalProfileImpressionAnalyticEvent=" + this.universalProfileImpressionAnalyticEvent + ")";
        }
    }

    /* compiled from: UniversalProfileAvatarCropComponentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ley/k0$c;", "", "", "__typename", "Ley/m1;", "universalProfileButtonFragment", "<init>", "(Ljava/lang/String;Ley/m1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ley/m1;", "()Ley/m1;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.k0$c, reason: from toString */
    public static final /* data */ class ChoosePhotoButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileButtonFragment universalProfileButtonFragment;

        public ChoosePhotoButton(@NotNull String __typename, @NotNull UniversalProfileButtonFragment universalProfileButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileButtonFragment, "universalProfileButtonFragment");
            this.__typename = __typename;
            this.universalProfileButtonFragment = universalProfileButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileButtonFragment getUniversalProfileButtonFragment() {
            return this.universalProfileButtonFragment;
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
            if (!(other instanceof ChoosePhotoButton)) {
                return false;
            }
            ChoosePhotoButton choosePhotoButton = (ChoosePhotoButton) other;
            return Intrinsics.m123810e(this.__typename, choosePhotoButton.__typename) && Intrinsics.m123810e(this.universalProfileButtonFragment, choosePhotoButton.universalProfileButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ChoosePhotoButton(__typename=" + this.__typename + ", universalProfileButtonFragment=" + this.universalProfileButtonFragment + ")";
        }
    }

    /* compiled from: UniversalProfileAvatarCropComponentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ley/k0$d;", "", "", "__typename", "Ley/g3;", "universalProfileDialogFragment", "<init>", "(Ljava/lang/String;Ley/g3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ley/g3;", "()Ley/g3;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.k0$d, reason: from toString */
    public static final /* data */ class DiscardUpdatesDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileDialogFragment universalProfileDialogFragment;

        public DiscardUpdatesDialog(@NotNull String __typename, @NotNull UniversalProfileDialogFragment universalProfileDialogFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileDialogFragment, "universalProfileDialogFragment");
            this.__typename = __typename;
            this.universalProfileDialogFragment = universalProfileDialogFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileDialogFragment getUniversalProfileDialogFragment() {
            return this.universalProfileDialogFragment;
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
            if (!(other instanceof DiscardUpdatesDialog)) {
                return false;
            }
            DiscardUpdatesDialog discardUpdatesDialog = (DiscardUpdatesDialog) other;
            return Intrinsics.m123810e(this.__typename, discardUpdatesDialog.__typename) && Intrinsics.m123810e(this.universalProfileDialogFragment, discardUpdatesDialog.universalProfileDialogFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileDialogFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "DiscardUpdatesDialog(__typename=" + this.__typename + ", universalProfileDialogFragment=" + this.universalProfileDialogFragment + ")";
        }
    }

    /* compiled from: UniversalProfileAvatarCropComponentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ley/k0$e;", "", "", "__typename", "Ley/q3;", "universalProfileErrorSummaryFragment", "<init>", "(Ljava/lang/String;Ley/q3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ley/q3;", "()Ley/q3;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.k0$e, reason: from toString */
    public static final /* data */ class ErrorSummary1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileErrorSummaryFragment universalProfileErrorSummaryFragment;

        public ErrorSummary1(@NotNull String __typename, @NotNull UniversalProfileErrorSummaryFragment universalProfileErrorSummaryFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileErrorSummaryFragment, "universalProfileErrorSummaryFragment");
            this.__typename = __typename;
            this.universalProfileErrorSummaryFragment = universalProfileErrorSummaryFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileErrorSummaryFragment getUniversalProfileErrorSummaryFragment() {
            return this.universalProfileErrorSummaryFragment;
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
            if (!(other instanceof ErrorSummary1)) {
                return false;
            }
            ErrorSummary1 errorSummary1 = (ErrorSummary1) other;
            return Intrinsics.m123810e(this.__typename, errorSummary1.__typename) && Intrinsics.m123810e(this.universalProfileErrorSummaryFragment, errorSummary1.universalProfileErrorSummaryFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileErrorSummaryFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorSummary1(__typename=" + this.__typename + ", universalProfileErrorSummaryFragment=" + this.universalProfileErrorSummaryFragment + ")";
        }
    }

    /* compiled from: UniversalProfileAvatarCropComponentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ley/k0$f;", "", "", "__typename", "Ley/q3;", "universalProfileErrorSummaryFragment", "<init>", "(Ljava/lang/String;Ley/q3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ley/q3;", "()Ley/q3;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.k0$f, reason: from toString */
    public static final /* data */ class ErrorSummary2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileErrorSummaryFragment universalProfileErrorSummaryFragment;

        public ErrorSummary2(@NotNull String __typename, @NotNull UniversalProfileErrorSummaryFragment universalProfileErrorSummaryFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileErrorSummaryFragment, "universalProfileErrorSummaryFragment");
            this.__typename = __typename;
            this.universalProfileErrorSummaryFragment = universalProfileErrorSummaryFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileErrorSummaryFragment getUniversalProfileErrorSummaryFragment() {
            return this.universalProfileErrorSummaryFragment;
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
            if (!(other instanceof ErrorSummary2)) {
                return false;
            }
            ErrorSummary2 errorSummary2 = (ErrorSummary2) other;
            return Intrinsics.m123810e(this.__typename, errorSummary2.__typename) && Intrinsics.m123810e(this.universalProfileErrorSummaryFragment, errorSummary2.universalProfileErrorSummaryFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileErrorSummaryFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorSummary2(__typename=" + this.__typename + ", universalProfileErrorSummaryFragment=" + this.universalProfileErrorSummaryFragment + ")";
        }
    }

    /* compiled from: UniversalProfileAvatarCropComponentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ley/k0$g;", "", "", "__typename", "Ley/q3;", "universalProfileErrorSummaryFragment", "<init>", "(Ljava/lang/String;Ley/q3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ley/q3;", "()Ley/q3;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.k0$g, reason: from toString */
    public static final /* data */ class ErrorSummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileErrorSummaryFragment universalProfileErrorSummaryFragment;

        public ErrorSummary(@NotNull String __typename, @NotNull UniversalProfileErrorSummaryFragment universalProfileErrorSummaryFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileErrorSummaryFragment, "universalProfileErrorSummaryFragment");
            this.__typename = __typename;
            this.universalProfileErrorSummaryFragment = universalProfileErrorSummaryFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileErrorSummaryFragment getUniversalProfileErrorSummaryFragment() {
            return this.universalProfileErrorSummaryFragment;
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
            if (!(other instanceof ErrorSummary)) {
                return false;
            }
            ErrorSummary errorSummary = (ErrorSummary) other;
            return Intrinsics.m123810e(this.__typename, errorSummary.__typename) && Intrinsics.m123810e(this.universalProfileErrorSummaryFragment, errorSummary.universalProfileErrorSummaryFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileErrorSummaryFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorSummary(__typename=" + this.__typename + ", universalProfileErrorSummaryFragment=" + this.universalProfileErrorSummaryFragment + ")";
        }
    }

    /* compiled from: UniversalProfileAvatarCropComponentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ley/k0$h;", "", "", "__typename", "Ley/v3;", "universalProfileImageCropperFragment", "<init>", "(Ljava/lang/String;Ley/v3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ley/v3;", "()Ley/v3;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.k0$h, reason: from toString */
    public static final /* data */ class ImageCropper {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileImageCropperFragment universalProfileImageCropperFragment;

        public ImageCropper(@NotNull String __typename, @NotNull UniversalProfileImageCropperFragment universalProfileImageCropperFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileImageCropperFragment, "universalProfileImageCropperFragment");
            this.__typename = __typename;
            this.universalProfileImageCropperFragment = universalProfileImageCropperFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileImageCropperFragment getUniversalProfileImageCropperFragment() {
            return this.universalProfileImageCropperFragment;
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
            if (!(other instanceof ImageCropper)) {
                return false;
            }
            ImageCropper imageCropper = (ImageCropper) other;
            return Intrinsics.m123810e(this.__typename, imageCropper.__typename) && Intrinsics.m123810e(this.universalProfileImageCropperFragment, imageCropper.universalProfileImageCropperFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileImageCropperFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImageCropper(__typename=" + this.__typename + ", universalProfileImageCropperFragment=" + this.universalProfileImageCropperFragment + ")";
        }
    }

    /* compiled from: UniversalProfileAvatarCropComponentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ley/k0$i;", "", "", "__typename", "Ley/a;", "dimensionsFragment", "<init>", "(Ljava/lang/String;Ley/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ley/a;", "()Ley/a;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.k0$i, reason: from toString */
    public static final /* data */ class ImageDimensions {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DimensionsFragment dimensionsFragment;

        public ImageDimensions(@NotNull String __typename, @NotNull DimensionsFragment dimensionsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dimensionsFragment, "dimensionsFragment");
            this.__typename = __typename;
            this.dimensionsFragment = dimensionsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DimensionsFragment getDimensionsFragment() {
            return this.dimensionsFragment;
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
            if (!(other instanceof ImageDimensions)) {
                return false;
            }
            ImageDimensions imageDimensions = (ImageDimensions) other;
            return Intrinsics.m123810e(this.__typename, imageDimensions.__typename) && Intrinsics.m123810e(this.dimensionsFragment, imageDimensions.dimensionsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.dimensionsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImageDimensions(__typename=" + this.__typename + ", dimensionsFragment=" + this.dimensionsFragment + ")";
        }
    }

    /* compiled from: UniversalProfileAvatarCropComponentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ley/k0$j;", "", "", "__typename", "Ley/y3;", "universalProfileImageUploadConfigurationFragment", "<init>", "(Ljava/lang/String;Ley/y3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ley/y3;", "()Ley/y3;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.k0$j, reason: from toString */
    public static final /* data */ class ImageUploadConfiguration {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileImageUploadConfigurationFragment universalProfileImageUploadConfigurationFragment;

        public ImageUploadConfiguration(@NotNull String __typename, @NotNull UniversalProfileImageUploadConfigurationFragment universalProfileImageUploadConfigurationFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileImageUploadConfigurationFragment, "universalProfileImageUploadConfigurationFragment");
            this.__typename = __typename;
            this.universalProfileImageUploadConfigurationFragment = universalProfileImageUploadConfigurationFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileImageUploadConfigurationFragment getUniversalProfileImageUploadConfigurationFragment() {
            return this.universalProfileImageUploadConfigurationFragment;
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
            if (!(other instanceof ImageUploadConfiguration)) {
                return false;
            }
            ImageUploadConfiguration imageUploadConfiguration = (ImageUploadConfiguration) other;
            return Intrinsics.m123810e(this.__typename, imageUploadConfiguration.__typename) && Intrinsics.m123810e(this.universalProfileImageUploadConfigurationFragment, imageUploadConfiguration.universalProfileImageUploadConfigurationFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileImageUploadConfigurationFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImageUploadConfiguration(__typename=" + this.__typename + ", universalProfileImageUploadConfigurationFragment=" + this.universalProfileImageUploadConfigurationFragment + ")";
        }
    }

    /* compiled from: UniversalProfileAvatarCropComponentFragment.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ley/k0$k;", "", "", "sizeInMb", "Ley/k0$g;", "errorSummary", "<init>", "(DLey/k0$g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "D", "b", "()D", "Ley/k0$g;", "()Ley/k0$g;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.k0$k, reason: from toString */
    public static final /* data */ class MaxFileSizeValidation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final double sizeInMb;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ErrorSummary errorSummary;

        public MaxFileSizeValidation(double d14, @NotNull ErrorSummary errorSummary) {
            Intrinsics.checkNotNullParameter(errorSummary, "errorSummary");
            this.sizeInMb = d14;
            this.errorSummary = errorSummary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ErrorSummary getErrorSummary() {
            return this.errorSummary;
        }

        /* renamed from: b, reason: from getter */
        public final double getSizeInMb() {
            return this.sizeInMb;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MaxFileSizeValidation)) {
                return false;
            }
            MaxFileSizeValidation maxFileSizeValidation = (MaxFileSizeValidation) other;
            return Double.compare(this.sizeInMb, maxFileSizeValidation.sizeInMb) == 0 && Intrinsics.m123810e(this.errorSummary, maxFileSizeValidation.errorSummary);
        }

        public int hashCode() {
            return (Double.hashCode(this.sizeInMb) * 31) + this.errorSummary.hashCode();
        }

        @NotNull
        public String toString() {
            return "MaxFileSizeValidation(sizeInMb=" + this.sizeInMb + ", errorSummary=" + this.errorSummary + ")";
        }
    }

    /* compiled from: UniversalProfileAvatarCropComponentFragment.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ley/k0$l;", "", "Ley/k0$i;", "imageDimensions", "Ley/k0$e;", "errorSummary", "<init>", "(Ley/k0$i;Ley/k0$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ley/k0$i;", "b", "()Ley/k0$i;", "Ley/k0$e;", "()Ley/k0$e;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.k0$l, reason: from toString */
    public static final /* data */ class MaxImageDimensionsValidation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ImageDimensions imageDimensions;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ErrorSummary1 errorSummary;

        public MaxImageDimensionsValidation(@NotNull ImageDimensions imageDimensions, @NotNull ErrorSummary1 errorSummary) {
            Intrinsics.checkNotNullParameter(imageDimensions, "imageDimensions");
            Intrinsics.checkNotNullParameter(errorSummary, "errorSummary");
            this.imageDimensions = imageDimensions;
            this.errorSummary = errorSummary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ErrorSummary1 getErrorSummary() {
            return this.errorSummary;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final ImageDimensions getImageDimensions() {
            return this.imageDimensions;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MaxImageDimensionsValidation)) {
                return false;
            }
            MaxImageDimensionsValidation maxImageDimensionsValidation = (MaxImageDimensionsValidation) other;
            return Intrinsics.m123810e(this.imageDimensions, maxImageDimensionsValidation.imageDimensions) && Intrinsics.m123810e(this.errorSummary, maxImageDimensionsValidation.errorSummary);
        }

        public int hashCode() {
            return (this.imageDimensions.hashCode() * 31) + this.errorSummary.hashCode();
        }

        @NotNull
        public String toString() {
            return "MaxImageDimensionsValidation(imageDimensions=" + this.imageDimensions + ", errorSummary=" + this.errorSummary + ")";
        }
    }

    /* compiled from: UniversalProfileAvatarCropComponentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ley/k0$m;", "", "", "__typename", "Ley/m1;", "universalProfileButtonFragment", "<init>", "(Ljava/lang/String;Ley/m1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ley/m1;", "()Ley/m1;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.k0$m, reason: from toString */
    public static final /* data */ class SaveButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileButtonFragment universalProfileButtonFragment;

        public SaveButton(@NotNull String __typename, @NotNull UniversalProfileButtonFragment universalProfileButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileButtonFragment, "universalProfileButtonFragment");
            this.__typename = __typename;
            this.universalProfileButtonFragment = universalProfileButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileButtonFragment getUniversalProfileButtonFragment() {
            return this.universalProfileButtonFragment;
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
            if (!(other instanceof SaveButton)) {
                return false;
            }
            SaveButton saveButton = (SaveButton) other;
            return Intrinsics.m123810e(this.__typename, saveButton.__typename) && Intrinsics.m123810e(this.universalProfileButtonFragment, saveButton.universalProfileButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SaveButton(__typename=" + this.__typename + ", universalProfileButtonFragment=" + this.universalProfileButtonFragment + ")";
        }
    }

    /* compiled from: UniversalProfileAvatarCropComponentFragment.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Ley/k0$n;", "", "", "Ley/k0$a;", "analytics", "Ley/k0$f;", "errorSummary", "<init>", "(Ljava/util/List;Ley/k0$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Ley/k0$f;", "()Ley/k0$f;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.k0$n, reason: from toString */
    public static final /* data */ class UploadFailureError {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Analytic1> analytics;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ErrorSummary2 errorSummary;

        public UploadFailureError(@NotNull List<Analytic1> analytics, @NotNull ErrorSummary2 errorSummary) {
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            Intrinsics.checkNotNullParameter(errorSummary, "errorSummary");
            this.analytics = analytics;
            this.errorSummary = errorSummary;
        }

        @NotNull
        /* renamed from: a */
        public final List<Analytic1> m77141a() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final ErrorSummary2 getErrorSummary() {
            return this.errorSummary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UploadFailureError)) {
                return false;
            }
            UploadFailureError uploadFailureError = (UploadFailureError) other;
            return Intrinsics.m123810e(this.analytics, uploadFailureError.analytics) && Intrinsics.m123810e(this.errorSummary, uploadFailureError.errorSummary);
        }

        public int hashCode() {
            return (this.analytics.hashCode() * 31) + this.errorSummary.hashCode();
        }

        @NotNull
        public String toString() {
            return "UploadFailureError(analytics=" + this.analytics + ", errorSummary=" + this.errorSummary + ")";
        }
    }

    public UniversalProfileAvatarCropComponentFragment(@NotNull String __typename, @NotNull List<Analytic> analytics, @NotNull ChoosePhotoButton choosePhotoButton, @NotNull DiscardUpdatesDialog discardUpdatesDialog, @NotNull ImageCropper imageCropper, @NotNull ImageUploadConfiguration imageUploadConfiguration, @NotNull SaveButton saveButton, @NotNull MaxFileSizeValidation maxFileSizeValidation, @NotNull MaxImageDimensionsValidation maxImageDimensionsValidation, @NotNull UploadFailureError uploadFailureError, @NotNull String uploadingText) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(choosePhotoButton, "choosePhotoButton");
        Intrinsics.checkNotNullParameter(discardUpdatesDialog, "discardUpdatesDialog");
        Intrinsics.checkNotNullParameter(imageCropper, "imageCropper");
        Intrinsics.checkNotNullParameter(imageUploadConfiguration, "imageUploadConfiguration");
        Intrinsics.checkNotNullParameter(saveButton, "saveButton");
        Intrinsics.checkNotNullParameter(maxFileSizeValidation, "maxFileSizeValidation");
        Intrinsics.checkNotNullParameter(maxImageDimensionsValidation, "maxImageDimensionsValidation");
        Intrinsics.checkNotNullParameter(uploadFailureError, "uploadFailureError");
        Intrinsics.checkNotNullParameter(uploadingText, "uploadingText");
        this.__typename = __typename;
        this.analytics = analytics;
        this.choosePhotoButton = choosePhotoButton;
        this.discardUpdatesDialog = discardUpdatesDialog;
        this.imageCropper = imageCropper;
        this.imageUploadConfiguration = imageUploadConfiguration;
        this.saveButton = saveButton;
        this.maxFileSizeValidation = maxFileSizeValidation;
        this.maxImageDimensionsValidation = maxImageDimensionsValidation;
        this.uploadFailureError = uploadFailureError;
        this.uploadingText = uploadingText;
    }

    @NotNull
    /* renamed from: a */
    public final List<Analytic> m77104a() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ChoosePhotoButton getChoosePhotoButton() {
        return this.choosePhotoButton;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final DiscardUpdatesDialog getDiscardUpdatesDialog() {
        return this.discardUpdatesDialog;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final ImageCropper getImageCropper() {
        return this.imageCropper;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final ImageUploadConfiguration getImageUploadConfiguration() {
        return this.imageUploadConfiguration;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileAvatarCropComponentFragment)) {
            return false;
        }
        UniversalProfileAvatarCropComponentFragment universalProfileAvatarCropComponentFragment = (UniversalProfileAvatarCropComponentFragment) other;
        return Intrinsics.m123810e(this.__typename, universalProfileAvatarCropComponentFragment.__typename) && Intrinsics.m123810e(this.analytics, universalProfileAvatarCropComponentFragment.analytics) && Intrinsics.m123810e(this.choosePhotoButton, universalProfileAvatarCropComponentFragment.choosePhotoButton) && Intrinsics.m123810e(this.discardUpdatesDialog, universalProfileAvatarCropComponentFragment.discardUpdatesDialog) && Intrinsics.m123810e(this.imageCropper, universalProfileAvatarCropComponentFragment.imageCropper) && Intrinsics.m123810e(this.imageUploadConfiguration, universalProfileAvatarCropComponentFragment.imageUploadConfiguration) && Intrinsics.m123810e(this.saveButton, universalProfileAvatarCropComponentFragment.saveButton) && Intrinsics.m123810e(this.maxFileSizeValidation, universalProfileAvatarCropComponentFragment.maxFileSizeValidation) && Intrinsics.m123810e(this.maxImageDimensionsValidation, universalProfileAvatarCropComponentFragment.maxImageDimensionsValidation) && Intrinsics.m123810e(this.uploadFailureError, universalProfileAvatarCropComponentFragment.uploadFailureError) && Intrinsics.m123810e(this.uploadingText, universalProfileAvatarCropComponentFragment.uploadingText);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final MaxFileSizeValidation getMaxFileSizeValidation() {
        return this.maxFileSizeValidation;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final MaxImageDimensionsValidation getMaxImageDimensionsValidation() {
        return this.maxImageDimensionsValidation;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final SaveButton getSaveButton() {
        return this.saveButton;
    }

    public int hashCode() {
        return (((((((((((((((((((this.__typename.hashCode() * 31) + this.analytics.hashCode()) * 31) + this.choosePhotoButton.hashCode()) * 31) + this.discardUpdatesDialog.hashCode()) * 31) + this.imageCropper.hashCode()) * 31) + this.imageUploadConfiguration.hashCode()) * 31) + this.saveButton.hashCode()) * 31) + this.maxFileSizeValidation.hashCode()) * 31) + this.maxImageDimensionsValidation.hashCode()) * 31) + this.uploadFailureError.hashCode()) * 31) + this.uploadingText.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final UploadFailureError getUploadFailureError() {
        return this.uploadFailureError;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final String getUploadingText() {
        return this.uploadingText;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "UniversalProfileAvatarCropComponentFragment(__typename=" + this.__typename + ", analytics=" + this.analytics + ", choosePhotoButton=" + this.choosePhotoButton + ", discardUpdatesDialog=" + this.discardUpdatesDialog + ", imageCropper=" + this.imageCropper + ", imageUploadConfiguration=" + this.imageUploadConfiguration + ", saveButton=" + this.saveButton + ", maxFileSizeValidation=" + this.maxFileSizeValidation + ", maxImageDimensionsValidation=" + this.maxImageDimensionsValidation + ", uploadFailureError=" + this.uploadFailureError + ", uploadingText=" + this.uploadingText + ")";
    }
}
