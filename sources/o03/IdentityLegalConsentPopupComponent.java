package o03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: IdentityLegalConsentPopupComponent.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001:\u0006( $\u001c\u001e\"BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b\u001e\u0010,R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b\"\u0010/R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b&\u00102¨\u00063"}, m122960d2 = {"Lo03/b3;", "Lma/m0;", "", "egdsElementId", "Lo03/b3$b;", "consentCheckBox", "Lo03/b3$c;", CarsTestingTags.CONTINUE_BUTTON, "Lo03/b3$a;", "cancelButton", "Lo03/b3$d;", "egdsSheet", "Lo03/b3$e;", "regulationInformationText", "Lo03/b3$f;", "termsAndConditionsText", "<init>", "(Ljava/lang/String;Lo03/b3$b;Lo03/b3$c;Lo03/b3$a;Lo03/b3$d;Lo03/b3$e;Lo03/b3$f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lo03/b3$b;", "b", "()Lo03/b3$b;", PhoneLaunchActivity.TAG, "Lo03/b3$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lo03/b3$c;", "g", "Lo03/b3$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lo03/b3$a;", "h", "Lo03/b3$d;", "()Lo03/b3$d;", "i", "Lo03/b3$e;", "()Lo03/b3$e;", "j", "Lo03/b3$f;", "()Lo03/b3$f;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.b3, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class IdentityLegalConsentPopupComponent implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String egdsElementId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ConsentCheckBox consentCheckBox;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ContinueButton continueButton;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final CancelButton cancelButton;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final EgdsSheet egdsSheet;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final RegulationInformationText regulationInformationText;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final TermsAndConditionsText termsAndConditionsText;

    /* compiled from: IdentityLegalConsentPopupComponent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/b3$a;", "", "", "__typename", "Lo03/l1;", "identityButton", "<init>", "(Ljava/lang/String;Lo03/l1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/l1;", "()Lo03/l1;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.b3$a, reason: from toString */
    public static final /* data */ class CancelButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityButton identityButton;

        public CancelButton(@NotNull String __typename, @NotNull IdentityButton identityButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identityButton, "identityButton");
            this.__typename = __typename;
            this.identityButton = identityButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityButton getIdentityButton() {
            return this.identityButton;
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
            if (!(other instanceof CancelButton)) {
                return false;
            }
            CancelButton cancelButton = (CancelButton) other;
            return Intrinsics.m123810e(this.__typename, cancelButton.__typename) && Intrinsics.m123810e(this.identityButton, cancelButton.identityButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identityButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "CancelButton(__typename=" + this.__typename + ", identityButton=" + this.identityButton + ")";
        }
    }

    /* compiled from: IdentityLegalConsentPopupComponent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/b3$b;", "", "", "__typename", "Lo03/w2;", "identityLegalConsentNestedCheckBox", "<init>", "(Ljava/lang/String;Lo03/w2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/w2;", "()Lo03/w2;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.b3$b, reason: from toString */
    public static final /* data */ class ConsentCheckBox {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityLegalConsentNestedCheckBox identityLegalConsentNestedCheckBox;

        public ConsentCheckBox(@NotNull String __typename, @NotNull IdentityLegalConsentNestedCheckBox identityLegalConsentNestedCheckBox) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identityLegalConsentNestedCheckBox, "identityLegalConsentNestedCheckBox");
            this.__typename = __typename;
            this.identityLegalConsentNestedCheckBox = identityLegalConsentNestedCheckBox;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityLegalConsentNestedCheckBox getIdentityLegalConsentNestedCheckBox() {
            return this.identityLegalConsentNestedCheckBox;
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
            if (!(other instanceof ConsentCheckBox)) {
                return false;
            }
            ConsentCheckBox consentCheckBox = (ConsentCheckBox) other;
            return Intrinsics.m123810e(this.__typename, consentCheckBox.__typename) && Intrinsics.m123810e(this.identityLegalConsentNestedCheckBox, consentCheckBox.identityLegalConsentNestedCheckBox);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identityLegalConsentNestedCheckBox.hashCode();
        }

        @NotNull
        public String toString() {
            return "ConsentCheckBox(__typename=" + this.__typename + ", identityLegalConsentNestedCheckBox=" + this.identityLegalConsentNestedCheckBox + ")";
        }
    }

    /* compiled from: IdentityLegalConsentPopupComponent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/b3$c;", "", "", "__typename", "Lo03/l1;", "identityButton", "<init>", "(Ljava/lang/String;Lo03/l1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/l1;", "()Lo03/l1;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.b3$c, reason: from toString */
    public static final /* data */ class ContinueButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityButton identityButton;

        public ContinueButton(@NotNull String __typename, @NotNull IdentityButton identityButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identityButton, "identityButton");
            this.__typename = __typename;
            this.identityButton = identityButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityButton getIdentityButton() {
            return this.identityButton;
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
            if (!(other instanceof ContinueButton)) {
                return false;
            }
            ContinueButton continueButton = (ContinueButton) other;
            return Intrinsics.m123810e(this.__typename, continueButton.__typename) && Intrinsics.m123810e(this.identityButton, continueButton.identityButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identityButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "ContinueButton(__typename=" + this.__typename + ", identityButton=" + this.identityButton + ")";
        }
    }

    /* compiled from: IdentityLegalConsentPopupComponent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/b3$d;", "", "", "__typename", "Lo03/e0;", "eGDSSheet", "<init>", "(Ljava/lang/String;Lo03/e0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/e0;", "()Lo03/e0;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.b3$d, reason: from toString */
    public static final /* data */ class EgdsSheet {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSSheet eGDSSheet;

        public EgdsSheet(@NotNull String __typename, @NotNull EGDSSheet eGDSSheet) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSSheet, "eGDSSheet");
            this.__typename = __typename;
            this.eGDSSheet = eGDSSheet;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSSheet getEGDSSheet() {
            return this.eGDSSheet;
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
            if (!(other instanceof EgdsSheet)) {
                return false;
            }
            EgdsSheet egdsSheet = (EgdsSheet) other;
            return Intrinsics.m123810e(this.__typename, egdsSheet.__typename) && Intrinsics.m123810e(this.eGDSSheet, egdsSheet.eGDSSheet);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSSheet.hashCode();
        }

        @NotNull
        public String toString() {
            return "EgdsSheet(__typename=" + this.__typename + ", eGDSSheet=" + this.eGDSSheet + ")";
        }
    }

    /* compiled from: IdentityLegalConsentPopupComponent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/b3$e;", "", "", "__typename", "Lo03/o6;", "identityText", "<init>", "(Ljava/lang/String;Lo03/o6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/o6;", "()Lo03/o6;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.b3$e, reason: from toString */
    public static final /* data */ class RegulationInformationText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityText identityText;

        public RegulationInformationText(@NotNull String __typename, @NotNull IdentityText identityText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identityText, "identityText");
            this.__typename = __typename;
            this.identityText = identityText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityText getIdentityText() {
            return this.identityText;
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
            if (!(other instanceof RegulationInformationText)) {
                return false;
            }
            RegulationInformationText regulationInformationText = (RegulationInformationText) other;
            return Intrinsics.m123810e(this.__typename, regulationInformationText.__typename) && Intrinsics.m123810e(this.identityText, regulationInformationText.identityText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identityText.hashCode();
        }

        @NotNull
        public String toString() {
            return "RegulationInformationText(__typename=" + this.__typename + ", identityText=" + this.identityText + ")";
        }
    }

    /* compiled from: IdentityLegalConsentPopupComponent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/b3$f;", "", "", "__typename", "Lo03/o5;", "identitySpannableTextField", "<init>", "(Ljava/lang/String;Lo03/o5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/o5;", "()Lo03/o5;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.b3$f, reason: from toString */
    public static final /* data */ class TermsAndConditionsText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentitySpannableTextField identitySpannableTextField;

        public TermsAndConditionsText(@NotNull String __typename, @NotNull IdentitySpannableTextField identitySpannableTextField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identitySpannableTextField, "identitySpannableTextField");
            this.__typename = __typename;
            this.identitySpannableTextField = identitySpannableTextField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentitySpannableTextField getIdentitySpannableTextField() {
            return this.identitySpannableTextField;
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
            if (!(other instanceof TermsAndConditionsText)) {
                return false;
            }
            TermsAndConditionsText termsAndConditionsText = (TermsAndConditionsText) other;
            return Intrinsics.m123810e(this.__typename, termsAndConditionsText.__typename) && Intrinsics.m123810e(this.identitySpannableTextField, termsAndConditionsText.identitySpannableTextField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identitySpannableTextField.hashCode();
        }

        @NotNull
        public String toString() {
            return "TermsAndConditionsText(__typename=" + this.__typename + ", identitySpannableTextField=" + this.identitySpannableTextField + ")";
        }
    }

    public IdentityLegalConsentPopupComponent(String str, ConsentCheckBox consentCheckBox, ContinueButton continueButton, CancelButton cancelButton, EgdsSheet egdsSheet, RegulationInformationText regulationInformationText, TermsAndConditionsText termsAndConditionsText) {
        this.egdsElementId = str;
        this.consentCheckBox = consentCheckBox;
        this.continueButton = continueButton;
        this.cancelButton = cancelButton;
        this.egdsSheet = egdsSheet;
        this.regulationInformationText = regulationInformationText;
        this.termsAndConditionsText = termsAndConditionsText;
    }

    /* renamed from: a, reason: from getter */
    public final CancelButton getCancelButton() {
        return this.cancelButton;
    }

    /* renamed from: b, reason: from getter */
    public final ConsentCheckBox getConsentCheckBox() {
        return this.consentCheckBox;
    }

    /* renamed from: c, reason: from getter */
    public final ContinueButton getContinueButton() {
        return this.continueButton;
    }

    /* renamed from: d, reason: from getter */
    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    /* renamed from: e, reason: from getter */
    public final EgdsSheet getEgdsSheet() {
        return this.egdsSheet;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityLegalConsentPopupComponent)) {
            return false;
        }
        IdentityLegalConsentPopupComponent identityLegalConsentPopupComponent = (IdentityLegalConsentPopupComponent) other;
        return Intrinsics.m123810e(this.egdsElementId, identityLegalConsentPopupComponent.egdsElementId) && Intrinsics.m123810e(this.consentCheckBox, identityLegalConsentPopupComponent.consentCheckBox) && Intrinsics.m123810e(this.continueButton, identityLegalConsentPopupComponent.continueButton) && Intrinsics.m123810e(this.cancelButton, identityLegalConsentPopupComponent.cancelButton) && Intrinsics.m123810e(this.egdsSheet, identityLegalConsentPopupComponent.egdsSheet) && Intrinsics.m123810e(this.regulationInformationText, identityLegalConsentPopupComponent.regulationInformationText) && Intrinsics.m123810e(this.termsAndConditionsText, identityLegalConsentPopupComponent.termsAndConditionsText);
    }

    /* renamed from: f, reason: from getter */
    public final RegulationInformationText getRegulationInformationText() {
        return this.regulationInformationText;
    }

    /* renamed from: g, reason: from getter */
    public final TermsAndConditionsText getTermsAndConditionsText() {
        return this.termsAndConditionsText;
    }

    public int hashCode() {
        String str = this.egdsElementId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ConsentCheckBox consentCheckBox = this.consentCheckBox;
        int iHashCode2 = (iHashCode + (consentCheckBox == null ? 0 : consentCheckBox.hashCode())) * 31;
        ContinueButton continueButton = this.continueButton;
        int iHashCode3 = (iHashCode2 + (continueButton == null ? 0 : continueButton.hashCode())) * 31;
        CancelButton cancelButton = this.cancelButton;
        int iHashCode4 = (iHashCode3 + (cancelButton == null ? 0 : cancelButton.hashCode())) * 31;
        EgdsSheet egdsSheet = this.egdsSheet;
        int iHashCode5 = (iHashCode4 + (egdsSheet == null ? 0 : egdsSheet.hashCode())) * 31;
        RegulationInformationText regulationInformationText = this.regulationInformationText;
        int iHashCode6 = (iHashCode5 + (regulationInformationText == null ? 0 : regulationInformationText.hashCode())) * 31;
        TermsAndConditionsText termsAndConditionsText = this.termsAndConditionsText;
        return iHashCode6 + (termsAndConditionsText != null ? termsAndConditionsText.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "IdentityLegalConsentPopupComponent(egdsElementId=" + this.egdsElementId + ", consentCheckBox=" + this.consentCheckBox + ", continueButton=" + this.continueButton + ", cancelButton=" + this.cancelButton + ", egdsSheet=" + this.egdsSheet + ", regulationInformationText=" + this.regulationInformationText + ", termsAndConditionsText=" + this.termsAndConditionsText + ")";
    }
}
