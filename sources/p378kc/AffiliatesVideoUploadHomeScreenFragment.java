package p378kc;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import java.util.List;
import ke.Image;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesVideoUploadHomeScreenFragment.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b%\b\u0087\b\u0018\u00002\u00020\u0001:\u000b(,&25970@*FBk\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\b\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b(\u0010.\u001a\u0004\b&\u0010/R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b,\u00104\u001a\u0004\b5\u00106R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b5\u0010;\u001a\u0004\b7\u0010<R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b9\u0010=\u001a\u0004\b0\u0010>R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\b8\u0006¢\u0006\f\n\u0004\b?\u00101\u001a\u0004\b@\u00103R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\b*\u0010CR\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G¨\u0006H"}, m122960d2 = {"Lkc/yv;", "Lma/m0;", "Lkc/yv$f;", "navigationBar", "Lkc/yv$h;", "productImage", "Lkc/yv$d;", "heading", "", "Lkc/yv$b;", "description", "Lkc/yv$j;", "videoRequirementsButton", "Lkc/yv$k;", "videoRequirementsDialog", "Lkc/yv$i;", "selectVideoButton", "Lkc/yv$g;", "permissionDeniedDialog", "Lkc/yv$c;", "fileValidations", "Lkc/yv$e;", "multiValidationFailureError", "Lkc/yv$a;", "contentGuidelines", "<init>", "(Lkc/yv$f;Lkc/yv$h;Lkc/yv$d;Ljava/util/List;Lkc/yv$j;Lkc/yv$k;Lkc/yv$i;Lkc/yv$g;Ljava/util/List;Lkc/yv$e;Lkc/yv$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lkc/yv$f;", PhoneLaunchActivity.TAG, "()Lkc/yv$f;", "e", "Lkc/yv$h;", "h", "()Lkc/yv$h;", "Lkc/yv$d;", "()Lkc/yv$d;", "g", "Ljava/util/List;", "b", "()Ljava/util/List;", "Lkc/yv$j;", "j", "()Lkc/yv$j;", "i", "Lkc/yv$k;", "k", "()Lkc/yv$k;", "Lkc/yv$i;", "()Lkc/yv$i;", "Lkc/yv$g;", "()Lkc/yv$g;", "l", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "m", "Lkc/yv$e;", "()Lkc/yv$e;", "n", "Lkc/yv$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkc/yv$a;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.yv, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliatesVideoUploadHomeScreenFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final NavigationBar navigationBar;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final ProductImage productImage;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Heading heading;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Description> description;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final VideoRequirementsButton videoRequirementsButton;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final VideoRequirementsDialog videoRequirementsDialog;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final SelectVideoButton selectVideoButton;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final PermissionDeniedDialog permissionDeniedDialog;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FileValidation> fileValidations;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final MultiValidationFailureError multiValidationFailureError;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContentGuidelines contentGuidelines;

    /* compiled from: AffiliatesVideoUploadHomeScreenFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/yv$a;", "", "", "__typename", "Lkc/dv;", "affiliatesVideoContentGuidelinesFragment", "<init>", "(Ljava/lang/String;Lkc/dv;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/dv;", "()Lkc/dv;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.yv$a, reason: from toString */
    public static final /* data */ class ContentGuidelines {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesVideoContentGuidelinesFragment affiliatesVideoContentGuidelinesFragment;

        public ContentGuidelines(@NotNull String __typename, @NotNull AffiliatesVideoContentGuidelinesFragment affiliatesVideoContentGuidelinesFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesVideoContentGuidelinesFragment, "affiliatesVideoContentGuidelinesFragment");
            this.__typename = __typename;
            this.affiliatesVideoContentGuidelinesFragment = affiliatesVideoContentGuidelinesFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesVideoContentGuidelinesFragment getAffiliatesVideoContentGuidelinesFragment() {
            return this.affiliatesVideoContentGuidelinesFragment;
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
            if (!(other instanceof ContentGuidelines)) {
                return false;
            }
            ContentGuidelines contentGuidelines = (ContentGuidelines) other;
            return Intrinsics.m123810e(this.__typename, contentGuidelines.__typename) && Intrinsics.m123810e(this.affiliatesVideoContentGuidelinesFragment, contentGuidelines.affiliatesVideoContentGuidelinesFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesVideoContentGuidelinesFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ContentGuidelines(__typename=" + this.__typename + ", affiliatesVideoContentGuidelinesFragment=" + this.affiliatesVideoContentGuidelinesFragment + ")";
        }
    }

    /* compiled from: AffiliatesVideoUploadHomeScreenFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/yv$b;", "", "", "__typename", "Lkc/to;", "affiliatesSpannableText", "<init>", "(Ljava/lang/String;Lkc/to;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/to;", "()Lkc/to;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.yv$b, reason: from toString */
    public static final /* data */ class Description {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesSpannableText affiliatesSpannableText;

        public Description(@NotNull String __typename, @NotNull AffiliatesSpannableText affiliatesSpannableText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesSpannableText, "affiliatesSpannableText");
            this.__typename = __typename;
            this.affiliatesSpannableText = affiliatesSpannableText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesSpannableText getAffiliatesSpannableText() {
            return this.affiliatesSpannableText;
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
            return Intrinsics.m123810e(this.__typename, description.__typename) && Intrinsics.m123810e(this.affiliatesSpannableText, description.affiliatesSpannableText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesSpannableText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Description(__typename=" + this.__typename + ", affiliatesSpannableText=" + this.affiliatesSpannableText + ")";
        }
    }

    /* compiled from: AffiliatesVideoUploadHomeScreenFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/yv$c;", "", "", "__typename", "Lkc/zc;", "affiliatesFileUploadValidationFragment", "<init>", "(Ljava/lang/String;Lkc/zc;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/zc;", "()Lkc/zc;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.yv$c, reason: from toString */
    public static final /* data */ class FileValidation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesFileUploadValidationFragment affiliatesFileUploadValidationFragment;

        public FileValidation(@NotNull String __typename, @NotNull AffiliatesFileUploadValidationFragment affiliatesFileUploadValidationFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesFileUploadValidationFragment, "affiliatesFileUploadValidationFragment");
            this.__typename = __typename;
            this.affiliatesFileUploadValidationFragment = affiliatesFileUploadValidationFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesFileUploadValidationFragment getAffiliatesFileUploadValidationFragment() {
            return this.affiliatesFileUploadValidationFragment;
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
            if (!(other instanceof FileValidation)) {
                return false;
            }
            FileValidation fileValidation = (FileValidation) other;
            return Intrinsics.m123810e(this.__typename, fileValidation.__typename) && Intrinsics.m123810e(this.affiliatesFileUploadValidationFragment, fileValidation.affiliatesFileUploadValidationFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesFileUploadValidationFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "FileValidation(__typename=" + this.__typename + ", affiliatesFileUploadValidationFragment=" + this.affiliatesFileUploadValidationFragment + ")";
        }
    }

    /* compiled from: AffiliatesVideoUploadHomeScreenFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/yv$d;", "", "", "__typename", "Lkc/to;", "affiliatesSpannableText", "<init>", "(Ljava/lang/String;Lkc/to;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/to;", "()Lkc/to;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.yv$d, reason: from toString */
    public static final /* data */ class Heading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesSpannableText affiliatesSpannableText;

        public Heading(@NotNull String __typename, @NotNull AffiliatesSpannableText affiliatesSpannableText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesSpannableText, "affiliatesSpannableText");
            this.__typename = __typename;
            this.affiliatesSpannableText = affiliatesSpannableText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesSpannableText getAffiliatesSpannableText() {
            return this.affiliatesSpannableText;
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
            if (!(other instanceof Heading)) {
                return false;
            }
            Heading heading = (Heading) other;
            return Intrinsics.m123810e(this.__typename, heading.__typename) && Intrinsics.m123810e(this.affiliatesSpannableText, heading.affiliatesSpannableText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesSpannableText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Heading(__typename=" + this.__typename + ", affiliatesSpannableText=" + this.affiliatesSpannableText + ")";
        }
    }

    /* compiled from: AffiliatesVideoUploadHomeScreenFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/yv$e;", "", "", "__typename", "Lkc/bj;", "affiliatesMultiValidationFailureErrorFragment", "<init>", "(Ljava/lang/String;Lkc/bj;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/bj;", "()Lkc/bj;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.yv$e, reason: from toString */
    public static final /* data */ class MultiValidationFailureError {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesMultiValidationFailureErrorFragment affiliatesMultiValidationFailureErrorFragment;

        public MultiValidationFailureError(@NotNull String __typename, @NotNull AffiliatesMultiValidationFailureErrorFragment affiliatesMultiValidationFailureErrorFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesMultiValidationFailureErrorFragment, "affiliatesMultiValidationFailureErrorFragment");
            this.__typename = __typename;
            this.affiliatesMultiValidationFailureErrorFragment = affiliatesMultiValidationFailureErrorFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesMultiValidationFailureErrorFragment getAffiliatesMultiValidationFailureErrorFragment() {
            return this.affiliatesMultiValidationFailureErrorFragment;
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
            if (!(other instanceof MultiValidationFailureError)) {
                return false;
            }
            MultiValidationFailureError multiValidationFailureError = (MultiValidationFailureError) other;
            return Intrinsics.m123810e(this.__typename, multiValidationFailureError.__typename) && Intrinsics.m123810e(this.affiliatesMultiValidationFailureErrorFragment, multiValidationFailureError.affiliatesMultiValidationFailureErrorFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesMultiValidationFailureErrorFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "MultiValidationFailureError(__typename=" + this.__typename + ", affiliatesMultiValidationFailureErrorFragment=" + this.affiliatesMultiValidationFailureErrorFragment + ")";
        }
    }

    /* compiled from: AffiliatesVideoUploadHomeScreenFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/yv$f;", "", "", "__typename", "Lkc/ij;", "affiliatesNavigationBarFragment", "<init>", "(Ljava/lang/String;Lkc/ij;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/ij;", "()Lkc/ij;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.yv$f, reason: from toString */
    public static final /* data */ class NavigationBar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesNavigationBarFragment affiliatesNavigationBarFragment;

        public NavigationBar(@NotNull String __typename, @NotNull AffiliatesNavigationBarFragment affiliatesNavigationBarFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesNavigationBarFragment, "affiliatesNavigationBarFragment");
            this.__typename = __typename;
            this.affiliatesNavigationBarFragment = affiliatesNavigationBarFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesNavigationBarFragment getAffiliatesNavigationBarFragment() {
            return this.affiliatesNavigationBarFragment;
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
            if (!(other instanceof NavigationBar)) {
                return false;
            }
            NavigationBar navigationBar = (NavigationBar) other;
            return Intrinsics.m123810e(this.__typename, navigationBar.__typename) && Intrinsics.m123810e(this.affiliatesNavigationBarFragment, navigationBar.affiliatesNavigationBarFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesNavigationBarFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavigationBar(__typename=" + this.__typename + ", affiliatesNavigationBarFragment=" + this.affiliatesNavigationBarFragment + ")";
        }
    }

    /* compiled from: AffiliatesVideoUploadHomeScreenFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/yv$g;", "", "", "__typename", "Lkc/s0;", "affiliateVideoUploadDialog", "<init>", "(Ljava/lang/String;Lkc/s0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/s0;", "()Lkc/s0;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.yv$g, reason: from toString */
    public static final /* data */ class PermissionDeniedDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliateVideoUploadDialog affiliateVideoUploadDialog;

        public PermissionDeniedDialog(@NotNull String __typename, @NotNull AffiliateVideoUploadDialog affiliateVideoUploadDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliateVideoUploadDialog, "affiliateVideoUploadDialog");
            this.__typename = __typename;
            this.affiliateVideoUploadDialog = affiliateVideoUploadDialog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliateVideoUploadDialog getAffiliateVideoUploadDialog() {
            return this.affiliateVideoUploadDialog;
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
            if (!(other instanceof PermissionDeniedDialog)) {
                return false;
            }
            PermissionDeniedDialog permissionDeniedDialog = (PermissionDeniedDialog) other;
            return Intrinsics.m123810e(this.__typename, permissionDeniedDialog.__typename) && Intrinsics.m123810e(this.affiliateVideoUploadDialog, permissionDeniedDialog.affiliateVideoUploadDialog);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliateVideoUploadDialog.hashCode();
        }

        @NotNull
        public String toString() {
            return "PermissionDeniedDialog(__typename=" + this.__typename + ", affiliateVideoUploadDialog=" + this.affiliateVideoUploadDialog + ")";
        }
    }

    /* compiled from: AffiliatesVideoUploadHomeScreenFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/yv$h;", "", "", "__typename", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ljava/lang/String;Lke/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c2;", "()Lke/c2;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.yv$h, reason: from toString */
    public static final /* data */ class ProductImage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Image image;

        public ProductImage(@NotNull String __typename, @NotNull Image image) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(image, "image");
            this.__typename = __typename;
            this.image = image;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Image getImage() {
            return this.image;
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
            if (!(other instanceof ProductImage)) {
                return false;
            }
            ProductImage productImage = (ProductImage) other;
            return Intrinsics.m123810e(this.__typename, productImage.__typename) && Intrinsics.m123810e(this.image, productImage.image);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "ProductImage(__typename=" + this.__typename + ", image=" + this.image + ")";
        }
    }

    /* compiled from: AffiliatesVideoUploadHomeScreenFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/yv$i;", "", "", "__typename", "Lkc/o0;", "affiliateVideoUploadButton", "<init>", "(Ljava/lang/String;Lkc/o0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/o0;", "()Lkc/o0;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.yv$i, reason: from toString */
    public static final /* data */ class SelectVideoButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliateVideoUploadButton affiliateVideoUploadButton;

        public SelectVideoButton(@NotNull String __typename, @NotNull AffiliateVideoUploadButton affiliateVideoUploadButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliateVideoUploadButton, "affiliateVideoUploadButton");
            this.__typename = __typename;
            this.affiliateVideoUploadButton = affiliateVideoUploadButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliateVideoUploadButton getAffiliateVideoUploadButton() {
            return this.affiliateVideoUploadButton;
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
            if (!(other instanceof SelectVideoButton)) {
                return false;
            }
            SelectVideoButton selectVideoButton = (SelectVideoButton) other;
            return Intrinsics.m123810e(this.__typename, selectVideoButton.__typename) && Intrinsics.m123810e(this.affiliateVideoUploadButton, selectVideoButton.affiliateVideoUploadButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliateVideoUploadButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectVideoButton(__typename=" + this.__typename + ", affiliateVideoUploadButton=" + this.affiliateVideoUploadButton + ")";
        }
    }

    /* compiled from: AffiliatesVideoUploadHomeScreenFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/yv$j;", "", "", "__typename", "Lkc/o0;", "affiliateVideoUploadButton", "<init>", "(Ljava/lang/String;Lkc/o0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/o0;", "()Lkc/o0;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.yv$j, reason: from toString */
    public static final /* data */ class VideoRequirementsButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliateVideoUploadButton affiliateVideoUploadButton;

        public VideoRequirementsButton(@NotNull String __typename, @NotNull AffiliateVideoUploadButton affiliateVideoUploadButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliateVideoUploadButton, "affiliateVideoUploadButton");
            this.__typename = __typename;
            this.affiliateVideoUploadButton = affiliateVideoUploadButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliateVideoUploadButton getAffiliateVideoUploadButton() {
            return this.affiliateVideoUploadButton;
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
            if (!(other instanceof VideoRequirementsButton)) {
                return false;
            }
            VideoRequirementsButton videoRequirementsButton = (VideoRequirementsButton) other;
            return Intrinsics.m123810e(this.__typename, videoRequirementsButton.__typename) && Intrinsics.m123810e(this.affiliateVideoUploadButton, videoRequirementsButton.affiliateVideoUploadButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliateVideoUploadButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "VideoRequirementsButton(__typename=" + this.__typename + ", affiliateVideoUploadButton=" + this.affiliateVideoUploadButton + ")";
        }
    }

    /* compiled from: AffiliatesVideoUploadHomeScreenFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/yv$k;", "", "", "__typename", "Lkc/s0;", "affiliateVideoUploadDialog", "<init>", "(Ljava/lang/String;Lkc/s0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/s0;", "()Lkc/s0;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.yv$k, reason: from toString */
    public static final /* data */ class VideoRequirementsDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliateVideoUploadDialog affiliateVideoUploadDialog;

        public VideoRequirementsDialog(@NotNull String __typename, @NotNull AffiliateVideoUploadDialog affiliateVideoUploadDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliateVideoUploadDialog, "affiliateVideoUploadDialog");
            this.__typename = __typename;
            this.affiliateVideoUploadDialog = affiliateVideoUploadDialog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliateVideoUploadDialog getAffiliateVideoUploadDialog() {
            return this.affiliateVideoUploadDialog;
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
            if (!(other instanceof VideoRequirementsDialog)) {
                return false;
            }
            VideoRequirementsDialog videoRequirementsDialog = (VideoRequirementsDialog) other;
            return Intrinsics.m123810e(this.__typename, videoRequirementsDialog.__typename) && Intrinsics.m123810e(this.affiliateVideoUploadDialog, videoRequirementsDialog.affiliateVideoUploadDialog);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliateVideoUploadDialog.hashCode();
        }

        @NotNull
        public String toString() {
            return "VideoRequirementsDialog(__typename=" + this.__typename + ", affiliateVideoUploadDialog=" + this.affiliateVideoUploadDialog + ")";
        }
    }

    public AffiliatesVideoUploadHomeScreenFragment(@NotNull NavigationBar navigationBar, @NotNull ProductImage productImage, @NotNull Heading heading, @NotNull List<Description> description, @NotNull VideoRequirementsButton videoRequirementsButton, @NotNull VideoRequirementsDialog videoRequirementsDialog, @NotNull SelectVideoButton selectVideoButton, @NotNull PermissionDeniedDialog permissionDeniedDialog, @NotNull List<FileValidation> fileValidations, @NotNull MultiValidationFailureError multiValidationFailureError, @NotNull ContentGuidelines contentGuidelines) {
        Intrinsics.checkNotNullParameter(navigationBar, "navigationBar");
        Intrinsics.checkNotNullParameter(productImage, "productImage");
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(videoRequirementsButton, "videoRequirementsButton");
        Intrinsics.checkNotNullParameter(videoRequirementsDialog, "videoRequirementsDialog");
        Intrinsics.checkNotNullParameter(selectVideoButton, "selectVideoButton");
        Intrinsics.checkNotNullParameter(permissionDeniedDialog, "permissionDeniedDialog");
        Intrinsics.checkNotNullParameter(fileValidations, "fileValidations");
        Intrinsics.checkNotNullParameter(multiValidationFailureError, "multiValidationFailureError");
        Intrinsics.checkNotNullParameter(contentGuidelines, "contentGuidelines");
        this.navigationBar = navigationBar;
        this.productImage = productImage;
        this.heading = heading;
        this.description = description;
        this.videoRequirementsButton = videoRequirementsButton;
        this.videoRequirementsDialog = videoRequirementsDialog;
        this.selectVideoButton = selectVideoButton;
        this.permissionDeniedDialog = permissionDeniedDialog;
        this.fileValidations = fileValidations;
        this.multiValidationFailureError = multiValidationFailureError;
        this.contentGuidelines = contentGuidelines;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContentGuidelines getContentGuidelines() {
        return this.contentGuidelines;
    }

    @NotNull
    /* renamed from: b */
    public final List<Description> m120212b() {
        return this.description;
    }

    @NotNull
    /* renamed from: c */
    public final List<FileValidation> m120213c() {
        return this.fileValidations;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Heading getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final MultiValidationFailureError getMultiValidationFailureError() {
        return this.multiValidationFailureError;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesVideoUploadHomeScreenFragment)) {
            return false;
        }
        AffiliatesVideoUploadHomeScreenFragment affiliatesVideoUploadHomeScreenFragment = (AffiliatesVideoUploadHomeScreenFragment) other;
        return Intrinsics.m123810e(this.navigationBar, affiliatesVideoUploadHomeScreenFragment.navigationBar) && Intrinsics.m123810e(this.productImage, affiliatesVideoUploadHomeScreenFragment.productImage) && Intrinsics.m123810e(this.heading, affiliatesVideoUploadHomeScreenFragment.heading) && Intrinsics.m123810e(this.description, affiliatesVideoUploadHomeScreenFragment.description) && Intrinsics.m123810e(this.videoRequirementsButton, affiliatesVideoUploadHomeScreenFragment.videoRequirementsButton) && Intrinsics.m123810e(this.videoRequirementsDialog, affiliatesVideoUploadHomeScreenFragment.videoRequirementsDialog) && Intrinsics.m123810e(this.selectVideoButton, affiliatesVideoUploadHomeScreenFragment.selectVideoButton) && Intrinsics.m123810e(this.permissionDeniedDialog, affiliatesVideoUploadHomeScreenFragment.permissionDeniedDialog) && Intrinsics.m123810e(this.fileValidations, affiliatesVideoUploadHomeScreenFragment.fileValidations) && Intrinsics.m123810e(this.multiValidationFailureError, affiliatesVideoUploadHomeScreenFragment.multiValidationFailureError) && Intrinsics.m123810e(this.contentGuidelines, affiliatesVideoUploadHomeScreenFragment.contentGuidelines);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final NavigationBar getNavigationBar() {
        return this.navigationBar;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final PermissionDeniedDialog getPermissionDeniedDialog() {
        return this.permissionDeniedDialog;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final ProductImage getProductImage() {
        return this.productImage;
    }

    public int hashCode() {
        return (((((((((((((((((((this.navigationBar.hashCode() * 31) + this.productImage.hashCode()) * 31) + this.heading.hashCode()) * 31) + this.description.hashCode()) * 31) + this.videoRequirementsButton.hashCode()) * 31) + this.videoRequirementsDialog.hashCode()) * 31) + this.selectVideoButton.hashCode()) * 31) + this.permissionDeniedDialog.hashCode()) * 31) + this.fileValidations.hashCode()) * 31) + this.multiValidationFailureError.hashCode()) * 31) + this.contentGuidelines.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final SelectVideoButton getSelectVideoButton() {
        return this.selectVideoButton;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final VideoRequirementsButton getVideoRequirementsButton() {
        return this.videoRequirementsButton;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final VideoRequirementsDialog getVideoRequirementsDialog() {
        return this.videoRequirementsDialog;
    }

    @NotNull
    public String toString() {
        return "AffiliatesVideoUploadHomeScreenFragment(navigationBar=" + this.navigationBar + ", productImage=" + this.productImage + ", heading=" + this.heading + ", description=" + this.description + ", videoRequirementsButton=" + this.videoRequirementsButton + ", videoRequirementsDialog=" + this.videoRequirementsDialog + ", selectVideoButton=" + this.selectVideoButton + ", permissionDeniedDialog=" + this.permissionDeniedDialog + ", fileValidations=" + this.fileValidations + ", multiValidationFailureError=" + this.multiValidationFailureError + ", contentGuidelines=" + this.contentGuidelines + ")";
    }
}
