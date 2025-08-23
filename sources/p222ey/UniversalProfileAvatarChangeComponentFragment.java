package p222ey;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import tm.UniversalProfileImpressionAnalyticEvent;
import tm.UniversalProfileInteractionAnalyticEvent;

/* compiled from: UniversalProfileAvatarChangeComponentFragment.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\b\u0087\b\u0018\u00002\u00020\u0001:\u0010 '$.13;<+=\")>5?8BQ\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b \u0010&R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b$\u0010-R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b'\u00100R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b+\u00107R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b.\u0010:¨\u0006@"}, m122960d2 = {"Ley/s;", "Lma/m0;", "", "Ley/s$d;", "analytics", "Ley/s$f;", "avatar", "Ley/s$e;", "appPermission", "Ley/s$h;", "choosePhotoButton", "Ley/s$i;", "choosePhotoSheet", "Ley/s$a;", "acceptedFileFormatsValidation", "Ley/s$n;", "minFileSizeValidation", "Ley/s$o;", "minImageDimensionsValidation", "<init>", "(Ljava/util/List;Ley/s$f;Ley/s$e;Ley/s$h;Ley/s$i;Ley/s$a;Ley/s$n;Ley/s$o;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", "b", "()Ljava/util/List;", "e", "Ley/s$f;", "()Ley/s$f;", PhoneLaunchActivity.TAG, "Ley/s$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ley/s$e;", "g", "Ley/s$h;", "()Ley/s$h;", "h", "Ley/s$i;", "()Ley/s$i;", "i", "Ley/s$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ley/s$a;", "j", "Ley/s$n;", "()Ley/s$n;", "k", "Ley/s$o;", "()Ley/s$o;", "n", "o", "p", "l", "m", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ey.s, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class UniversalProfileAvatarChangeComponentFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Analytic> analytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Avatar avatar;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AppPermission appPermission;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final ChoosePhotoButton choosePhotoButton;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final ChoosePhotoSheet choosePhotoSheet;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final AcceptedFileFormatsValidation acceptedFileFormatsValidation;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final MinFileSizeValidation minFileSizeValidation;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final MinImageDimensionsValidation minImageDimensionsValidation;

    /* compiled from: UniversalProfileAvatarChangeComponentFragment.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ley/s$a;", "", "", "", "fileFormats", "Ley/s$l;", "errorSummary", "<init>", "(Ljava/util/List;Ley/s$l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "Ley/s$l;", "()Ley/s$l;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.s$a, reason: from toString */
    public static final /* data */ class AcceptedFileFormatsValidation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> fileFormats;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ErrorSummary errorSummary;

        public AcceptedFileFormatsValidation(@NotNull List<String> fileFormats, @NotNull ErrorSummary errorSummary) {
            Intrinsics.checkNotNullParameter(fileFormats, "fileFormats");
            Intrinsics.checkNotNullParameter(errorSummary, "errorSummary");
            this.fileFormats = fileFormats;
            this.errorSummary = errorSummary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ErrorSummary getErrorSummary() {
            return this.errorSummary;
        }

        @NotNull
        /* renamed from: b */
        public final List<String> m77260b() {
            return this.fileFormats;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AcceptedFileFormatsValidation)) {
                return false;
            }
            AcceptedFileFormatsValidation acceptedFileFormatsValidation = (AcceptedFileFormatsValidation) other;
            return Intrinsics.m123810e(this.fileFormats, acceptedFileFormatsValidation.fileFormats) && Intrinsics.m123810e(this.errorSummary, acceptedFileFormatsValidation.errorSummary);
        }

        public int hashCode() {
            return (this.fileFormats.hashCode() * 31) + this.errorSummary.hashCode();
        }

        @NotNull
        public String toString() {
            return "AcceptedFileFormatsValidation(fileFormats=" + this.fileFormats + ", errorSummary=" + this.errorSummary + ")";
        }
    }

    /* compiled from: UniversalProfileAvatarChangeComponentFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Ley/s$b;", "", "", "Ley/s$c;", "analytics", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.s$b, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Analytic1> analytics;

        public Action(@NotNull List<Analytic1> analytics) {
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.analytics = analytics;
        }

        @NotNull
        /* renamed from: a */
        public final List<Analytic1> m77261a() {
            return this.analytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Action) && Intrinsics.m123810e(this.analytics, ((Action) other).analytics);
        }

        public int hashCode() {
            return this.analytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: UniversalProfileAvatarChangeComponentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ley/s$c;", "", "", "__typename", "Ltm/o9;", "universalProfileInteractionAnalyticEvent", "<init>", "(Ljava/lang/String;Ltm/o9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/o9;", "()Ltm/o9;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.s$c, reason: from toString */
    public static final /* data */ class Analytic1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UniversalProfileInteractionAnalyticEvent universalProfileInteractionAnalyticEvent;

        public Analytic1(@NotNull String __typename, UniversalProfileInteractionAnalyticEvent c73471o9) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.universalProfileInteractionAnalyticEvent = c73471o9;
        }

        /* renamed from: a, reason: from getter */
        public final UniversalProfileInteractionAnalyticEvent getUniversalProfileInteractionAnalyticEvent() {
            return this.universalProfileInteractionAnalyticEvent;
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
            return Intrinsics.m123810e(this.__typename, analytic1.__typename) && Intrinsics.m123810e(this.universalProfileInteractionAnalyticEvent, analytic1.universalProfileInteractionAnalyticEvent);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UniversalProfileInteractionAnalyticEvent c73471o9 = this.universalProfileInteractionAnalyticEvent;
            return iHashCode + (c73471o9 == null ? 0 : c73471o9.hashCode());
        }

        @NotNull
        public String toString() {
            return "Analytic1(__typename=" + this.__typename + ", universalProfileInteractionAnalyticEvent=" + this.universalProfileInteractionAnalyticEvent + ")";
        }
    }

    /* compiled from: UniversalProfileAvatarChangeComponentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ley/s$d;", "", "", "__typename", "Ltm/n8;", "universalProfileImpressionAnalyticEvent", "<init>", "(Ljava/lang/String;Ltm/n8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/n8;", "()Ltm/n8;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.s$d, reason: from toString */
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

    /* compiled from: UniversalProfileAvatarChangeComponentFragment.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ley/s$e;", "", "Ley/s$g;", "cameraAccess", "Ley/s$p;", "photoAccess", "<init>", "(Ley/s$g;Ley/s$p;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ley/s$g;", "()Ley/s$g;", "b", "Ley/s$p;", "()Ley/s$p;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.s$e, reason: from toString */
    public static final /* data */ class AppPermission {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final CameraAccess cameraAccess;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PhotoAccess photoAccess;

        public AppPermission(@NotNull CameraAccess cameraAccess, @NotNull PhotoAccess photoAccess) {
            Intrinsics.checkNotNullParameter(cameraAccess, "cameraAccess");
            Intrinsics.checkNotNullParameter(photoAccess, "photoAccess");
            this.cameraAccess = cameraAccess;
            this.photoAccess = photoAccess;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CameraAccess getCameraAccess() {
            return this.cameraAccess;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final PhotoAccess getPhotoAccess() {
            return this.photoAccess;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AppPermission)) {
                return false;
            }
            AppPermission appPermission = (AppPermission) other;
            return Intrinsics.m123810e(this.cameraAccess, appPermission.cameraAccess) && Intrinsics.m123810e(this.photoAccess, appPermission.photoAccess);
        }

        public int hashCode() {
            return (this.cameraAccess.hashCode() * 31) + this.photoAccess.hashCode();
        }

        @NotNull
        public String toString() {
            return "AppPermission(cameraAccess=" + this.cameraAccess + ", photoAccess=" + this.photoAccess + ")";
        }
    }

    /* compiled from: UniversalProfileAvatarChangeComponentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ley/s$f;", "", "", "__typename", "Ley/d1;", "universalProfileAvatarFragment", "<init>", "(Ljava/lang/String;Ley/d1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ley/d1;", "()Ley/d1;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.s$f, reason: from toString */
    public static final /* data */ class Avatar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileAvatarFragment universalProfileAvatarFragment;

        public Avatar(@NotNull String __typename, @NotNull UniversalProfileAvatarFragment universalProfileAvatarFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileAvatarFragment, "universalProfileAvatarFragment");
            this.__typename = __typename;
            this.universalProfileAvatarFragment = universalProfileAvatarFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileAvatarFragment getUniversalProfileAvatarFragment() {
            return this.universalProfileAvatarFragment;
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
            return Intrinsics.m123810e(this.__typename, avatar.__typename) && Intrinsics.m123810e(this.universalProfileAvatarFragment, avatar.universalProfileAvatarFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileAvatarFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Avatar(__typename=" + this.__typename + ", universalProfileAvatarFragment=" + this.universalProfileAvatarFragment + ")";
        }
    }

    /* compiled from: UniversalProfileAvatarChangeComponentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ley/s$g;", "", "", "__typename", "Ley/g3;", "universalProfileDialogFragment", "<init>", "(Ljava/lang/String;Ley/g3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ley/g3;", "()Ley/g3;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.s$g, reason: from toString */
    public static final /* data */ class CameraAccess {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileDialogFragment universalProfileDialogFragment;

        public CameraAccess(@NotNull String __typename, @NotNull UniversalProfileDialogFragment universalProfileDialogFragment) {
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
            if (!(other instanceof CameraAccess)) {
                return false;
            }
            CameraAccess cameraAccess = (CameraAccess) other;
            return Intrinsics.m123810e(this.__typename, cameraAccess.__typename) && Intrinsics.m123810e(this.universalProfileDialogFragment, cameraAccess.universalProfileDialogFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileDialogFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "CameraAccess(__typename=" + this.__typename + ", universalProfileDialogFragment=" + this.universalProfileDialogFragment + ")";
        }
    }

    /* compiled from: UniversalProfileAvatarChangeComponentFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ley/s$h;", "", "", "__typename", "Ley/s$b;", "action", "Ley/m1;", "universalProfileButtonFragment", "<init>", "(Ljava/lang/String;Ley/s$b;Ley/m1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ley/s$b;", "()Ley/s$b;", "Ley/m1;", "()Ley/m1;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.s$h, reason: from toString */
    public static final /* data */ class ChoosePhotoButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Action action;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileButtonFragment universalProfileButtonFragment;

        public ChoosePhotoButton(@NotNull String __typename, @NotNull Action action, @NotNull UniversalProfileButtonFragment universalProfileButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(universalProfileButtonFragment, "universalProfileButtonFragment");
            this.__typename = __typename;
            this.action = action;
            this.universalProfileButtonFragment = universalProfileButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Action getAction() {
            return this.action;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final UniversalProfileButtonFragment getUniversalProfileButtonFragment() {
            return this.universalProfileButtonFragment;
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
            if (!(other instanceof ChoosePhotoButton)) {
                return false;
            }
            ChoosePhotoButton choosePhotoButton = (ChoosePhotoButton) other;
            return Intrinsics.m123810e(this.__typename, choosePhotoButton.__typename) && Intrinsics.m123810e(this.action, choosePhotoButton.action) && Intrinsics.m123810e(this.universalProfileButtonFragment, choosePhotoButton.universalProfileButtonFragment);
        }

        public int hashCode() {
            return (((this.__typename.hashCode() * 31) + this.action.hashCode()) * 31) + this.universalProfileButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ChoosePhotoButton(__typename=" + this.__typename + ", action=" + this.action + ", universalProfileButtonFragment=" + this.universalProfileButtonFragment + ")";
        }
    }

    /* compiled from: UniversalProfileAvatarChangeComponentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ley/s$i;", "", "", "__typename", "Ley/w1;", "universalProfileChoosePhotoSheetFragment", "<init>", "(Ljava/lang/String;Ley/w1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ley/w1;", "()Ley/w1;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.s$i, reason: from toString */
    public static final /* data */ class ChoosePhotoSheet {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileChoosePhotoSheetFragment universalProfileChoosePhotoSheetFragment;

        public ChoosePhotoSheet(@NotNull String __typename, @NotNull UniversalProfileChoosePhotoSheetFragment universalProfileChoosePhotoSheetFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileChoosePhotoSheetFragment, "universalProfileChoosePhotoSheetFragment");
            this.__typename = __typename;
            this.universalProfileChoosePhotoSheetFragment = universalProfileChoosePhotoSheetFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileChoosePhotoSheetFragment getUniversalProfileChoosePhotoSheetFragment() {
            return this.universalProfileChoosePhotoSheetFragment;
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
            if (!(other instanceof ChoosePhotoSheet)) {
                return false;
            }
            ChoosePhotoSheet choosePhotoSheet = (ChoosePhotoSheet) other;
            return Intrinsics.m123810e(this.__typename, choosePhotoSheet.__typename) && Intrinsics.m123810e(this.universalProfileChoosePhotoSheetFragment, choosePhotoSheet.universalProfileChoosePhotoSheetFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileChoosePhotoSheetFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ChoosePhotoSheet(__typename=" + this.__typename + ", universalProfileChoosePhotoSheetFragment=" + this.universalProfileChoosePhotoSheetFragment + ")";
        }
    }

    /* compiled from: UniversalProfileAvatarChangeComponentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ley/s$j;", "", "", "__typename", "Ley/q3;", "universalProfileErrorSummaryFragment", "<init>", "(Ljava/lang/String;Ley/q3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ley/q3;", "()Ley/q3;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.s$j, reason: from toString */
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

    /* compiled from: UniversalProfileAvatarChangeComponentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ley/s$k;", "", "", "__typename", "Ley/q3;", "universalProfileErrorSummaryFragment", "<init>", "(Ljava/lang/String;Ley/q3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ley/q3;", "()Ley/q3;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.s$k, reason: from toString */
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

    /* compiled from: UniversalProfileAvatarChangeComponentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ley/s$l;", "", "", "__typename", "Ley/q3;", "universalProfileErrorSummaryFragment", "<init>", "(Ljava/lang/String;Ley/q3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ley/q3;", "()Ley/q3;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.s$l, reason: from toString */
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

    /* compiled from: UniversalProfileAvatarChangeComponentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ley/s$m;", "", "", "__typename", "Ley/a;", "dimensionsFragment", "<init>", "(Ljava/lang/String;Ley/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ley/a;", "()Ley/a;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.s$m, reason: from toString */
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

    /* compiled from: UniversalProfileAvatarChangeComponentFragment.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ley/s$n;", "", "", "sizeInMb", "Ley/s$j;", "errorSummary", "<init>", "(DLey/s$j;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "D", "b", "()D", "Ley/s$j;", "()Ley/s$j;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.s$n, reason: from toString */
    public static final /* data */ class MinFileSizeValidation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final double sizeInMb;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ErrorSummary1 errorSummary;

        public MinFileSizeValidation(double d14, @NotNull ErrorSummary1 errorSummary) {
            Intrinsics.checkNotNullParameter(errorSummary, "errorSummary");
            this.sizeInMb = d14;
            this.errorSummary = errorSummary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ErrorSummary1 getErrorSummary() {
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
            if (!(other instanceof MinFileSizeValidation)) {
                return false;
            }
            MinFileSizeValidation minFileSizeValidation = (MinFileSizeValidation) other;
            return Double.compare(this.sizeInMb, minFileSizeValidation.sizeInMb) == 0 && Intrinsics.m123810e(this.errorSummary, minFileSizeValidation.errorSummary);
        }

        public int hashCode() {
            return (Double.hashCode(this.sizeInMb) * 31) + this.errorSummary.hashCode();
        }

        @NotNull
        public String toString() {
            return "MinFileSizeValidation(sizeInMb=" + this.sizeInMb + ", errorSummary=" + this.errorSummary + ")";
        }
    }

    /* compiled from: UniversalProfileAvatarChangeComponentFragment.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ley/s$o;", "", "Ley/s$m;", "imageDimensions", "Ley/s$k;", "errorSummary", "<init>", "(Ley/s$m;Ley/s$k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ley/s$m;", "b", "()Ley/s$m;", "Ley/s$k;", "()Ley/s$k;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.s$o, reason: from toString */
    public static final /* data */ class MinImageDimensionsValidation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ImageDimensions imageDimensions;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ErrorSummary2 errorSummary;

        public MinImageDimensionsValidation(@NotNull ImageDimensions imageDimensions, @NotNull ErrorSummary2 errorSummary) {
            Intrinsics.checkNotNullParameter(imageDimensions, "imageDimensions");
            Intrinsics.checkNotNullParameter(errorSummary, "errorSummary");
            this.imageDimensions = imageDimensions;
            this.errorSummary = errorSummary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ErrorSummary2 getErrorSummary() {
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
            if (!(other instanceof MinImageDimensionsValidation)) {
                return false;
            }
            MinImageDimensionsValidation minImageDimensionsValidation = (MinImageDimensionsValidation) other;
            return Intrinsics.m123810e(this.imageDimensions, minImageDimensionsValidation.imageDimensions) && Intrinsics.m123810e(this.errorSummary, minImageDimensionsValidation.errorSummary);
        }

        public int hashCode() {
            return (this.imageDimensions.hashCode() * 31) + this.errorSummary.hashCode();
        }

        @NotNull
        public String toString() {
            return "MinImageDimensionsValidation(imageDimensions=" + this.imageDimensions + ", errorSummary=" + this.errorSummary + ")";
        }
    }

    /* compiled from: UniversalProfileAvatarChangeComponentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ley/s$p;", "", "", "__typename", "Ley/g3;", "universalProfileDialogFragment", "<init>", "(Ljava/lang/String;Ley/g3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ley/g3;", "()Ley/g3;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.s$p, reason: from toString */
    public static final /* data */ class PhotoAccess {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileDialogFragment universalProfileDialogFragment;

        public PhotoAccess(@NotNull String __typename, @NotNull UniversalProfileDialogFragment universalProfileDialogFragment) {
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
            if (!(other instanceof PhotoAccess)) {
                return false;
            }
            PhotoAccess photoAccess = (PhotoAccess) other;
            return Intrinsics.m123810e(this.__typename, photoAccess.__typename) && Intrinsics.m123810e(this.universalProfileDialogFragment, photoAccess.universalProfileDialogFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileDialogFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "PhotoAccess(__typename=" + this.__typename + ", universalProfileDialogFragment=" + this.universalProfileDialogFragment + ")";
        }
    }

    public UniversalProfileAvatarChangeComponentFragment(@NotNull List<Analytic> analytics, @NotNull Avatar avatar, @NotNull AppPermission appPermission, @NotNull ChoosePhotoButton choosePhotoButton, ChoosePhotoSheet choosePhotoSheet, @NotNull AcceptedFileFormatsValidation acceptedFileFormatsValidation, MinFileSizeValidation minFileSizeValidation, @NotNull MinImageDimensionsValidation minImageDimensionsValidation) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(appPermission, "appPermission");
        Intrinsics.checkNotNullParameter(choosePhotoButton, "choosePhotoButton");
        Intrinsics.checkNotNullParameter(acceptedFileFormatsValidation, "acceptedFileFormatsValidation");
        Intrinsics.checkNotNullParameter(minImageDimensionsValidation, "minImageDimensionsValidation");
        this.analytics = analytics;
        this.avatar = avatar;
        this.appPermission = appPermission;
        this.choosePhotoButton = choosePhotoButton;
        this.choosePhotoSheet = choosePhotoSheet;
        this.acceptedFileFormatsValidation = acceptedFileFormatsValidation;
        this.minFileSizeValidation = minFileSizeValidation;
        this.minImageDimensionsValidation = minImageDimensionsValidation;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AcceptedFileFormatsValidation getAcceptedFileFormatsValidation() {
        return this.acceptedFileFormatsValidation;
    }

    @NotNull
    /* renamed from: b */
    public final List<Analytic> m77252b() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AppPermission getAppPermission() {
        return this.appPermission;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Avatar getAvatar() {
        return this.avatar;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final ChoosePhotoButton getChoosePhotoButton() {
        return this.choosePhotoButton;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileAvatarChangeComponentFragment)) {
            return false;
        }
        UniversalProfileAvatarChangeComponentFragment universalProfileAvatarChangeComponentFragment = (UniversalProfileAvatarChangeComponentFragment) other;
        return Intrinsics.m123810e(this.analytics, universalProfileAvatarChangeComponentFragment.analytics) && Intrinsics.m123810e(this.avatar, universalProfileAvatarChangeComponentFragment.avatar) && Intrinsics.m123810e(this.appPermission, universalProfileAvatarChangeComponentFragment.appPermission) && Intrinsics.m123810e(this.choosePhotoButton, universalProfileAvatarChangeComponentFragment.choosePhotoButton) && Intrinsics.m123810e(this.choosePhotoSheet, universalProfileAvatarChangeComponentFragment.choosePhotoSheet) && Intrinsics.m123810e(this.acceptedFileFormatsValidation, universalProfileAvatarChangeComponentFragment.acceptedFileFormatsValidation) && Intrinsics.m123810e(this.minFileSizeValidation, universalProfileAvatarChangeComponentFragment.minFileSizeValidation) && Intrinsics.m123810e(this.minImageDimensionsValidation, universalProfileAvatarChangeComponentFragment.minImageDimensionsValidation);
    }

    /* renamed from: f, reason: from getter */
    public final ChoosePhotoSheet getChoosePhotoSheet() {
        return this.choosePhotoSheet;
    }

    /* renamed from: g, reason: from getter */
    public final MinFileSizeValidation getMinFileSizeValidation() {
        return this.minFileSizeValidation;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final MinImageDimensionsValidation getMinImageDimensionsValidation() {
        return this.minImageDimensionsValidation;
    }

    public int hashCode() {
        int iHashCode = ((((((this.analytics.hashCode() * 31) + this.avatar.hashCode()) * 31) + this.appPermission.hashCode()) * 31) + this.choosePhotoButton.hashCode()) * 31;
        ChoosePhotoSheet choosePhotoSheet = this.choosePhotoSheet;
        int iHashCode2 = (((iHashCode + (choosePhotoSheet == null ? 0 : choosePhotoSheet.hashCode())) * 31) + this.acceptedFileFormatsValidation.hashCode()) * 31;
        MinFileSizeValidation minFileSizeValidation = this.minFileSizeValidation;
        return ((iHashCode2 + (minFileSizeValidation != null ? minFileSizeValidation.hashCode() : 0)) * 31) + this.minImageDimensionsValidation.hashCode();
    }

    @NotNull
    public String toString() {
        return "UniversalProfileAvatarChangeComponentFragment(analytics=" + this.analytics + ", avatar=" + this.avatar + ", appPermission=" + this.appPermission + ", choosePhotoButton=" + this.choosePhotoButton + ", choosePhotoSheet=" + this.choosePhotoSheet + ", acceptedFileFormatsValidation=" + this.acceptedFileFormatsValidation + ", minFileSizeValidation=" + this.minFileSizeValidation + ", minImageDimensionsValidation=" + this.minImageDimensionsValidation + ")";
    }
}
