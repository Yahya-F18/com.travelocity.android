package q10;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ge.EgdsButton;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l10.EGDSInputValidationFragment;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSBasicTravelerSelectorFragment.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001:\u0004.\u0011\"\u001dBS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\b¢\u0006\u0004\b\u000f\u0010\u0010Jj\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0014R\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b$\u0010(R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b,\u0010%\u001a\u0004\b \u0010\u0014R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b-\u0010'\u001a\u0004\b,\u0010(¨\u0006/"}, m122960d2 = {"Lq10/i;", "Lma/m0;", "Lq10/i$b;", "doneButton", "Lq10/i$a;", OTUXParamsKeys.OT_UX_CLOSE_BUTTON, "", "title", "", "subTitles", "Lq10/i$c;", "travelers", "egdsElementId", "Lq10/i$d;", "validations", "<init>", "(Lq10/i$b;Lq10/i$a;Ljava/lang/String;Ljava/util/List;Lq10/i$c;Ljava/lang/String;Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lq10/i$b;Lq10/i$a;Ljava/lang/String;Ljava/util/List;Lq10/i$c;Ljava/lang/String;Ljava/util/List;)Lq10/i;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lq10/i$b;", "()Lq10/i$b;", "e", "Lq10/i$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lq10/i$a;", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "g", "Ljava/util/List;", "()Ljava/util/List;", "h", "Lq10/i$c;", "()Lq10/i$c;", "i", "j", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q10.i, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class EGDSBasicTravelerSelectorFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final DoneButton doneButton;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final CloseButton closeButton;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<String> subTitles;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Travelers travelers;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String egdsElementId;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final List<Validation> validations;

    /* compiled from: EGDSBasicTravelerSelectorFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lq10/i$a;", "", "", "__typename", "Lge/m1;", "egdsButton", "<init>", "(Ljava/lang/String;Lge/m1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/m1;", "()Lge/m1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.i$a, reason: from toString */
    public static final /* data */ class CloseButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsButton egdsButton;

        public CloseButton(@NotNull String __typename, @NotNull EgdsButton egdsButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsButton, "egdsButton");
            this.__typename = __typename;
            this.egdsButton = egdsButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsButton getEgdsButton() {
            return this.egdsButton;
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
            if (!(other instanceof CloseButton)) {
                return false;
            }
            CloseButton closeButton = (CloseButton) other;
            return Intrinsics.m123810e(this.__typename, closeButton.__typename) && Intrinsics.m123810e(this.egdsButton, closeButton.egdsButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "CloseButton(__typename=" + this.__typename + ", egdsButton=" + this.egdsButton + ")";
        }
    }

    /* compiled from: EGDSBasicTravelerSelectorFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lq10/i$b;", "", "", "__typename", "Lge/m1;", "egdsButton", "<init>", "(Ljava/lang/String;Lge/m1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/m1;", "()Lge/m1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.i$b, reason: from toString */
    public static final /* data */ class DoneButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsButton egdsButton;

        public DoneButton(@NotNull String __typename, @NotNull EgdsButton egdsButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsButton, "egdsButton");
            this.__typename = __typename;
            this.egdsButton = egdsButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsButton getEgdsButton() {
            return this.egdsButton;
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
            if (!(other instanceof DoneButton)) {
                return false;
            }
            DoneButton doneButton = (DoneButton) other;
            return Intrinsics.m123810e(this.__typename, doneButton.__typename) && Intrinsics.m123810e(this.egdsButton, doneButton.egdsButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "DoneButton(__typename=" + this.__typename + ", egdsButton=" + this.egdsButton + ")";
        }
    }

    /* compiled from: EGDSBasicTravelerSelectorFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lq10/i$c;", "", "", "__typename", "Lq10/c1;", "eGDSTravelersFragment", "<init>", "(Ljava/lang/String;Lq10/c1;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lq10/c1;)Lq10/i$c;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Lq10/c1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lq10/c1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.i$c, reason: from toString */
    public static final /* data */ class Travelers {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSTravelersFragment eGDSTravelersFragment;

        public Travelers(@NotNull String __typename, @NotNull EGDSTravelersFragment eGDSTravelersFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSTravelersFragment, "eGDSTravelersFragment");
            this.__typename = __typename;
            this.eGDSTravelersFragment = eGDSTravelersFragment;
        }

        /* renamed from: b */
        public static /* synthetic */ Travelers m192698b(Travelers travelers, String str, EGDSTravelersFragment eGDSTravelersFragment, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = travelers.__typename;
            }
            if ((i14 & 2) != 0) {
                eGDSTravelersFragment = travelers.eGDSTravelersFragment;
            }
            return travelers.m192699a(str, eGDSTravelersFragment);
        }

        @NotNull
        /* renamed from: a */
        public final Travelers m192699a(@NotNull String __typename, @NotNull EGDSTravelersFragment eGDSTravelersFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSTravelersFragment, "eGDSTravelersFragment");
            return new Travelers(__typename, eGDSTravelersFragment);
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final EGDSTravelersFragment getEGDSTravelersFragment() {
            return this.eGDSTravelersFragment;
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
            if (!(other instanceof Travelers)) {
                return false;
            }
            Travelers travelers = (Travelers) other;
            return Intrinsics.m123810e(this.__typename, travelers.__typename) && Intrinsics.m123810e(this.eGDSTravelersFragment, travelers.eGDSTravelersFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSTravelersFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Travelers(__typename=" + this.__typename + ", eGDSTravelersFragment=" + this.eGDSTravelersFragment + ")";
        }
    }

    /* compiled from: EGDSBasicTravelerSelectorFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lq10/i$d;", "", "", "__typename", "Ll10/o;", "eGDSInputValidationFragment", "<init>", "(Ljava/lang/String;Ll10/o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll10/o;", "()Ll10/o;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.i$d, reason: from toString */
    public static final /* data */ class Validation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSInputValidationFragment eGDSInputValidationFragment;

        public Validation(@NotNull String __typename, @NotNull EGDSInputValidationFragment eGDSInputValidationFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSInputValidationFragment, "eGDSInputValidationFragment");
            this.__typename = __typename;
            this.eGDSInputValidationFragment = eGDSInputValidationFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSInputValidationFragment getEGDSInputValidationFragment() {
            return this.eGDSInputValidationFragment;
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
            if (!(other instanceof Validation)) {
                return false;
            }
            Validation validation = (Validation) other;
            return Intrinsics.m123810e(this.__typename, validation.__typename) && Intrinsics.m123810e(this.eGDSInputValidationFragment, validation.eGDSInputValidationFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSInputValidationFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Validation(__typename=" + this.__typename + ", eGDSInputValidationFragment=" + this.eGDSInputValidationFragment + ")";
        }
    }

    public EGDSBasicTravelerSelectorFragment(@NotNull DoneButton doneButton, @NotNull CloseButton closeButton, @NotNull String title, List<String> list, Travelers travelers, String str, List<Validation> list2) {
        Intrinsics.checkNotNullParameter(doneButton, "doneButton");
        Intrinsics.checkNotNullParameter(closeButton, "closeButton");
        Intrinsics.checkNotNullParameter(title, "title");
        this.doneButton = doneButton;
        this.closeButton = closeButton;
        this.title = title;
        this.subTitles = list;
        this.travelers = travelers;
        this.egdsElementId = str;
        this.validations = list2;
    }

    /* renamed from: b */
    public static /* synthetic */ EGDSBasicTravelerSelectorFragment m192685b(EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment, DoneButton doneButton, CloseButton closeButton, String str, List list, Travelers travelers, String str2, List list2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            doneButton = eGDSBasicTravelerSelectorFragment.doneButton;
        }
        if ((i14 & 2) != 0) {
            closeButton = eGDSBasicTravelerSelectorFragment.closeButton;
        }
        if ((i14 & 4) != 0) {
            str = eGDSBasicTravelerSelectorFragment.title;
        }
        if ((i14 & 8) != 0) {
            list = eGDSBasicTravelerSelectorFragment.subTitles;
        }
        if ((i14 & 16) != 0) {
            travelers = eGDSBasicTravelerSelectorFragment.travelers;
        }
        if ((i14 & 32) != 0) {
            str2 = eGDSBasicTravelerSelectorFragment.egdsElementId;
        }
        if ((i14 & 64) != 0) {
            list2 = eGDSBasicTravelerSelectorFragment.validations;
        }
        String str3 = str2;
        List list3 = list2;
        Travelers travelers2 = travelers;
        String str4 = str;
        return eGDSBasicTravelerSelectorFragment.m192686a(doneButton, closeButton, str4, list, travelers2, str3, list3);
    }

    @NotNull
    /* renamed from: a */
    public final EGDSBasicTravelerSelectorFragment m192686a(@NotNull DoneButton doneButton, @NotNull CloseButton closeButton, @NotNull String title, List<String> subTitles, Travelers travelers, String egdsElementId, List<Validation> validations) {
        Intrinsics.checkNotNullParameter(doneButton, "doneButton");
        Intrinsics.checkNotNullParameter(closeButton, "closeButton");
        Intrinsics.checkNotNullParameter(title, "title");
        return new EGDSBasicTravelerSelectorFragment(doneButton, closeButton, title, subTitles, travelers, egdsElementId, validations);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final CloseButton getCloseButton() {
        return this.closeButton;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final DoneButton getDoneButton() {
        return this.doneButton;
    }

    /* renamed from: e, reason: from getter */
    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSBasicTravelerSelectorFragment)) {
            return false;
        }
        EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment = (EGDSBasicTravelerSelectorFragment) other;
        return Intrinsics.m123810e(this.doneButton, eGDSBasicTravelerSelectorFragment.doneButton) && Intrinsics.m123810e(this.closeButton, eGDSBasicTravelerSelectorFragment.closeButton) && Intrinsics.m123810e(this.title, eGDSBasicTravelerSelectorFragment.title) && Intrinsics.m123810e(this.subTitles, eGDSBasicTravelerSelectorFragment.subTitles) && Intrinsics.m123810e(this.travelers, eGDSBasicTravelerSelectorFragment.travelers) && Intrinsics.m123810e(this.egdsElementId, eGDSBasicTravelerSelectorFragment.egdsElementId) && Intrinsics.m123810e(this.validations, eGDSBasicTravelerSelectorFragment.validations);
    }

    /* renamed from: f */
    public final List<String> m192690f() {
        return this.subTitles;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: h, reason: from getter */
    public final Travelers getTravelers() {
        return this.travelers;
    }

    public int hashCode() {
        int iHashCode = ((((this.doneButton.hashCode() * 31) + this.closeButton.hashCode()) * 31) + this.title.hashCode()) * 31;
        List<String> list = this.subTitles;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Travelers travelers = this.travelers;
        int iHashCode3 = (iHashCode2 + (travelers == null ? 0 : travelers.hashCode())) * 31;
        String str = this.egdsElementId;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        List<Validation> list2 = this.validations;
        return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
    }

    /* renamed from: i */
    public final List<Validation> m192693i() {
        return this.validations;
    }

    @NotNull
    public String toString() {
        return "EGDSBasicTravelerSelectorFragment(doneButton=" + this.doneButton + ", closeButton=" + this.closeButton + ", title=" + this.title + ", subTitles=" + this.subTitles + ", travelers=" + this.travelers + ", egdsElementId=" + this.egdsElementId + ", validations=" + this.validations + ")";
    }
}
