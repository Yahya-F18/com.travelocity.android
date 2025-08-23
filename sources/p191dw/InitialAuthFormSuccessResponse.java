package p191dw;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p251fw.IdentityAuthenticateButton;
import p251fw.IdentityLegalConsentPopup;
import p251fw.IdentitySpannableTextField;
import p251fw.IdentityTextInputField;
import p251fw.IdentityToolbar;
import p251fw.LoginAnalyticsImpressionEvent;

/* compiled from: InitialAuthFormSuccessResponse.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b*\b\u0087\b\u0018\u00002\u00020\u0001:\u000b*=2?;(037,5B\u008f\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b?\u00101\u001a\u0004\b(\u0010\u001fR\u001f\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b=\u0010@\u001a\u0004\b0\u0010AR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b9\u0010B\u001a\u0004\b7\u0010CR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b.\u0010D\u001a\u0004\b;\u0010ER\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\b?\u0010HR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\b3\u0010KR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\b,\u0010N¨\u0006O"}, m122960d2 = {"Ldw/k7;", "Lma/m0;", "Ldw/k7$a;", CarsTestingTags.CONTINUE_BUTTON, "Ldw/k7$k;", "toolbar", "", "description", "Ldw/k7$b;", "emailInputField", "Ldw/k7$j;", "termsAndConditionsFooterText", "Ldw/k7$i;", "regulationsFooterBlock", "heading", "", "Ldw/k7$d;", "impressionAnalytics", "Ldw/k7$f;", "logoLockupComponent", "Ldw/k7$g;", "mainSocialAuthBlock", "Ldw/k7$h;", "otherSocialAuthOptionsBlock", "Ldw/k7$e;", "legalConsentPopup", "Ldw/k7$c;", "identitySingleTapComponent", "<init>", "(Ldw/k7$a;Ldw/k7$k;Ljava/lang/String;Ldw/k7$b;Ldw/k7$j;Ldw/k7$i;Ljava/lang/String;Ljava/util/List;Ldw/k7$f;Ldw/k7$g;Ldw/k7$h;Ldw/k7$e;Ldw/k7$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ldw/k7$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ldw/k7$a;", "e", "Ldw/k7$k;", "m", "()Ldw/k7$k;", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "b", "g", "Ldw/k7$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ldw/k7$b;", "h", "Ldw/k7$j;", "l", "()Ldw/k7$j;", "i", "Ldw/k7$i;", "k", "()Ldw/k7$i;", "j", "Ljava/util/List;", "()Ljava/util/List;", "Ldw/k7$f;", "()Ldw/k7$f;", "Ldw/k7$g;", "()Ldw/k7$g;", "n", "Ldw/k7$h;", "()Ldw/k7$h;", "o", "Ldw/k7$e;", "()Ldw/k7$e;", "p", "Ldw/k7$c;", "()Ldw/k7$c;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dw.k7, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class InitialAuthFormSuccessResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ContinueButton continueButton;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Toolbar toolbar;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String description;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final EmailInputField emailInputField;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final TermsAndConditionsFooterText termsAndConditionsFooterText;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final RegulationsFooterBlock regulationsFooterBlock;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final List<ImpressionAnalytic> impressionAnalytics;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final LogoLockupComponent logoLockupComponent;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final MainSocialAuthBlock mainSocialAuthBlock;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final OtherSocialAuthOptionsBlock otherSocialAuthOptionsBlock;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final LegalConsentPopup legalConsentPopup;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final IdentitySingleTapComponent identitySingleTapComponent;

    /* compiled from: InitialAuthFormSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/k7$a;", "", "", "__typename", "Lfw/d1;", "identityAuthenticateButton", "<init>", "(Ljava/lang/String;Lfw/d1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/d1;", "()Lfw/d1;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.k7$a, reason: from toString */
    public static final /* data */ class ContinueButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityAuthenticateButton identityAuthenticateButton;

        public ContinueButton(@NotNull String __typename, @NotNull IdentityAuthenticateButton identityAuthenticateButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identityAuthenticateButton, "identityAuthenticateButton");
            this.__typename = __typename;
            this.identityAuthenticateButton = identityAuthenticateButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityAuthenticateButton getIdentityAuthenticateButton() {
            return this.identityAuthenticateButton;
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
            return Intrinsics.m123810e(this.__typename, continueButton.__typename) && Intrinsics.m123810e(this.identityAuthenticateButton, continueButton.identityAuthenticateButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identityAuthenticateButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "ContinueButton(__typename=" + this.__typename + ", identityAuthenticateButton=" + this.identityAuthenticateButton + ")";
        }
    }

    /* compiled from: InitialAuthFormSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/k7$b;", "", "", "__typename", "Lfw/p6;", "identityTextInputField", "<init>", "(Ljava/lang/String;Lfw/p6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/p6;", "()Lfw/p6;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.k7$b, reason: from toString */
    public static final /* data */ class EmailInputField {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityTextInputField identityTextInputField;

        public EmailInputField(@NotNull String __typename, @NotNull IdentityTextInputField identityTextInputField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identityTextInputField, "identityTextInputField");
            this.__typename = __typename;
            this.identityTextInputField = identityTextInputField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityTextInputField getIdentityTextInputField() {
            return this.identityTextInputField;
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
            if (!(other instanceof EmailInputField)) {
                return false;
            }
            EmailInputField emailInputField = (EmailInputField) other;
            return Intrinsics.m123810e(this.__typename, emailInputField.__typename) && Intrinsics.m123810e(this.identityTextInputField, emailInputField.identityTextInputField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identityTextInputField.hashCode();
        }

        @NotNull
        public String toString() {
            return "EmailInputField(__typename=" + this.__typename + ", identityTextInputField=" + this.identityTextInputField + ")";
        }
    }

    /* compiled from: InitialAuthFormSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/k7$c;", "", "", "__typename", "Ldw/e4;", "identitySingleTapComponent", "<init>", "(Ljava/lang/String;Ldw/e4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldw/e4;", "()Ldw/e4;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.k7$c, reason: from toString */
    public static final /* data */ class IdentitySingleTapComponent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p191dw.IdentitySingleTapComponent identitySingleTapComponent;

        public IdentitySingleTapComponent(@NotNull String __typename, @NotNull p191dw.IdentitySingleTapComponent identitySingleTapComponent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identitySingleTapComponent, "identitySingleTapComponent");
            this.__typename = __typename;
            this.identitySingleTapComponent = identitySingleTapComponent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p191dw.IdentitySingleTapComponent getIdentitySingleTapComponent() {
            return this.identitySingleTapComponent;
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
            if (!(other instanceof IdentitySingleTapComponent)) {
                return false;
            }
            IdentitySingleTapComponent identitySingleTapComponent = (IdentitySingleTapComponent) other;
            return Intrinsics.m123810e(this.__typename, identitySingleTapComponent.__typename) && Intrinsics.m123810e(this.identitySingleTapComponent, identitySingleTapComponent.identitySingleTapComponent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identitySingleTapComponent.hashCode();
        }

        @NotNull
        public String toString() {
            return "IdentitySingleTapComponent(__typename=" + this.__typename + ", identitySingleTapComponent=" + this.identitySingleTapComponent + ")";
        }
    }

    /* compiled from: InitialAuthFormSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/k7$d;", "", "", "__typename", "Lfw/t7;", "loginAnalyticsImpressionEvent", "<init>", "(Ljava/lang/String;Lfw/t7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/t7;", "()Lfw/t7;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.k7$d, reason: from toString */
    public static final /* data */ class ImpressionAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final LoginAnalyticsImpressionEvent loginAnalyticsImpressionEvent;

        public ImpressionAnalytic(@NotNull String __typename, LoginAnalyticsImpressionEvent loginAnalyticsImpressionEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.loginAnalyticsImpressionEvent = loginAnalyticsImpressionEvent;
        }

        /* renamed from: a, reason: from getter */
        public final LoginAnalyticsImpressionEvent getLoginAnalyticsImpressionEvent() {
            return this.loginAnalyticsImpressionEvent;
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
            if (!(other instanceof ImpressionAnalytic)) {
                return false;
            }
            ImpressionAnalytic impressionAnalytic = (ImpressionAnalytic) other;
            return Intrinsics.m123810e(this.__typename, impressionAnalytic.__typename) && Intrinsics.m123810e(this.loginAnalyticsImpressionEvent, impressionAnalytic.loginAnalyticsImpressionEvent);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            LoginAnalyticsImpressionEvent loginAnalyticsImpressionEvent = this.loginAnalyticsImpressionEvent;
            return iHashCode + (loginAnalyticsImpressionEvent == null ? 0 : loginAnalyticsImpressionEvent.hashCode());
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytic(__typename=" + this.__typename + ", loginAnalyticsImpressionEvent=" + this.loginAnalyticsImpressionEvent + ")";
        }
    }

    /* compiled from: InitialAuthFormSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/k7$e;", "", "", "__typename", "Lfw/l3;", "identityLegalConsentPopup", "<init>", "(Ljava/lang/String;Lfw/l3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/l3;", "()Lfw/l3;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.k7$e, reason: from toString */
    public static final /* data */ class LegalConsentPopup {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityLegalConsentPopup identityLegalConsentPopup;

        public LegalConsentPopup(@NotNull String __typename, @NotNull IdentityLegalConsentPopup identityLegalConsentPopup) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identityLegalConsentPopup, "identityLegalConsentPopup");
            this.__typename = __typename;
            this.identityLegalConsentPopup = identityLegalConsentPopup;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityLegalConsentPopup getIdentityLegalConsentPopup() {
            return this.identityLegalConsentPopup;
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
            if (!(other instanceof LegalConsentPopup)) {
                return false;
            }
            LegalConsentPopup legalConsentPopup = (LegalConsentPopup) other;
            return Intrinsics.m123810e(this.__typename, legalConsentPopup.__typename) && Intrinsics.m123810e(this.identityLegalConsentPopup, legalConsentPopup.identityLegalConsentPopup);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identityLegalConsentPopup.hashCode();
        }

        @NotNull
        public String toString() {
            return "LegalConsentPopup(__typename=" + this.__typename + ", identityLegalConsentPopup=" + this.identityLegalConsentPopup + ")";
        }
    }

    /* compiled from: InitialAuthFormSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/k7$f;", "", "", "__typename", "Ldw/n;", "brandLogoLockup", "<init>", "(Ljava/lang/String;Ldw/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldw/n;", "()Ldw/n;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.k7$f, reason: from toString */
    public static final /* data */ class LogoLockupComponent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BrandLogoLockup brandLogoLockup;

        public LogoLockupComponent(@NotNull String __typename, @NotNull BrandLogoLockup brandLogoLockup) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(brandLogoLockup, "brandLogoLockup");
            this.__typename = __typename;
            this.brandLogoLockup = brandLogoLockup;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BrandLogoLockup getBrandLogoLockup() {
            return this.brandLogoLockup;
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
            if (!(other instanceof LogoLockupComponent)) {
                return false;
            }
            LogoLockupComponent logoLockupComponent = (LogoLockupComponent) other;
            return Intrinsics.m123810e(this.__typename, logoLockupComponent.__typename) && Intrinsics.m123810e(this.brandLogoLockup, logoLockupComponent.brandLogoLockup);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.brandLogoLockup.hashCode();
        }

        @NotNull
        public String toString() {
            return "LogoLockupComponent(__typename=" + this.__typename + ", brandLogoLockup=" + this.brandLogoLockup + ")";
        }
    }

    /* compiled from: InitialAuthFormSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/k7$g;", "", "", "__typename", "Ldw/x7;", "mainSocialAuthBlock", "<init>", "(Ljava/lang/String;Ldw/x7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldw/x7;", "()Ldw/x7;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.k7$g, reason: from toString */
    public static final /* data */ class MainSocialAuthBlock {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p191dw.MainSocialAuthBlock mainSocialAuthBlock;

        public MainSocialAuthBlock(@NotNull String __typename, @NotNull p191dw.MainSocialAuthBlock mainSocialAuthBlock) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(mainSocialAuthBlock, "mainSocialAuthBlock");
            this.__typename = __typename;
            this.mainSocialAuthBlock = mainSocialAuthBlock;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p191dw.MainSocialAuthBlock getMainSocialAuthBlock() {
            return this.mainSocialAuthBlock;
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
            if (!(other instanceof MainSocialAuthBlock)) {
                return false;
            }
            MainSocialAuthBlock mainSocialAuthBlock = (MainSocialAuthBlock) other;
            return Intrinsics.m123810e(this.__typename, mainSocialAuthBlock.__typename) && Intrinsics.m123810e(this.mainSocialAuthBlock, mainSocialAuthBlock.mainSocialAuthBlock);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.mainSocialAuthBlock.hashCode();
        }

        @NotNull
        public String toString() {
            return "MainSocialAuthBlock(__typename=" + this.__typename + ", mainSocialAuthBlock=" + this.mainSocialAuthBlock + ")";
        }
    }

    /* compiled from: InitialAuthFormSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/k7$h;", "", "", "__typename", "Ldw/r8;", "otherSocialAuthOptionsBlock", "<init>", "(Ljava/lang/String;Ldw/r8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldw/r8;", "()Ldw/r8;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.k7$h, reason: from toString */
    public static final /* data */ class OtherSocialAuthOptionsBlock {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p191dw.OtherSocialAuthOptionsBlock otherSocialAuthOptionsBlock;

        public OtherSocialAuthOptionsBlock(@NotNull String __typename, @NotNull p191dw.OtherSocialAuthOptionsBlock otherSocialAuthOptionsBlock) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(otherSocialAuthOptionsBlock, "otherSocialAuthOptionsBlock");
            this.__typename = __typename;
            this.otherSocialAuthOptionsBlock = otherSocialAuthOptionsBlock;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p191dw.OtherSocialAuthOptionsBlock getOtherSocialAuthOptionsBlock() {
            return this.otherSocialAuthOptionsBlock;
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
            if (!(other instanceof OtherSocialAuthOptionsBlock)) {
                return false;
            }
            OtherSocialAuthOptionsBlock otherSocialAuthOptionsBlock = (OtherSocialAuthOptionsBlock) other;
            return Intrinsics.m123810e(this.__typename, otherSocialAuthOptionsBlock.__typename) && Intrinsics.m123810e(this.otherSocialAuthOptionsBlock, otherSocialAuthOptionsBlock.otherSocialAuthOptionsBlock);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.otherSocialAuthOptionsBlock.hashCode();
        }

        @NotNull
        public String toString() {
            return "OtherSocialAuthOptionsBlock(__typename=" + this.__typename + ", otherSocialAuthOptionsBlock=" + this.otherSocialAuthOptionsBlock + ")";
        }
    }

    /* compiled from: InitialAuthFormSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/k7$i;", "", "", "__typename", "Ldw/u8;", "regulationsFooterBlock", "<init>", "(Ljava/lang/String;Ldw/u8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldw/u8;", "()Ldw/u8;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.k7$i, reason: from toString */
    public static final /* data */ class RegulationsFooterBlock {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p191dw.RegulationsFooterBlock regulationsFooterBlock;

        public RegulationsFooterBlock(@NotNull String __typename, @NotNull p191dw.RegulationsFooterBlock regulationsFooterBlock) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(regulationsFooterBlock, "regulationsFooterBlock");
            this.__typename = __typename;
            this.regulationsFooterBlock = regulationsFooterBlock;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p191dw.RegulationsFooterBlock getRegulationsFooterBlock() {
            return this.regulationsFooterBlock;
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
            if (!(other instanceof RegulationsFooterBlock)) {
                return false;
            }
            RegulationsFooterBlock regulationsFooterBlock = (RegulationsFooterBlock) other;
            return Intrinsics.m123810e(this.__typename, regulationsFooterBlock.__typename) && Intrinsics.m123810e(this.regulationsFooterBlock, regulationsFooterBlock.regulationsFooterBlock);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.regulationsFooterBlock.hashCode();
        }

        @NotNull
        public String toString() {
            return "RegulationsFooterBlock(__typename=" + this.__typename + ", regulationsFooterBlock=" + this.regulationsFooterBlock + ")";
        }
    }

    /* compiled from: InitialAuthFormSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/k7$j;", "", "", "__typename", "Lfw/e6;", "identitySpannableTextField", "<init>", "(Ljava/lang/String;Lfw/e6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/e6;", "()Lfw/e6;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.k7$j, reason: from toString */
    public static final /* data */ class TermsAndConditionsFooterText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentitySpannableTextField identitySpannableTextField;

        public TermsAndConditionsFooterText(@NotNull String __typename, @NotNull IdentitySpannableTextField identitySpannableTextField) {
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
            if (!(other instanceof TermsAndConditionsFooterText)) {
                return false;
            }
            TermsAndConditionsFooterText termsAndConditionsFooterText = (TermsAndConditionsFooterText) other;
            return Intrinsics.m123810e(this.__typename, termsAndConditionsFooterText.__typename) && Intrinsics.m123810e(this.identitySpannableTextField, termsAndConditionsFooterText.identitySpannableTextField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identitySpannableTextField.hashCode();
        }

        @NotNull
        public String toString() {
            return "TermsAndConditionsFooterText(__typename=" + this.__typename + ", identitySpannableTextField=" + this.identitySpannableTextField + ")";
        }
    }

    /* compiled from: InitialAuthFormSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/k7$k;", "", "", "__typename", "Lfw/x6;", "identityToolbar", "<init>", "(Ljava/lang/String;Lfw/x6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/x6;", "()Lfw/x6;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.k7$k, reason: from toString */
    public static final /* data */ class Toolbar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityToolbar identityToolbar;

        public Toolbar(@NotNull String __typename, @NotNull IdentityToolbar identityToolbar) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identityToolbar, "identityToolbar");
            this.__typename = __typename;
            this.identityToolbar = identityToolbar;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityToolbar getIdentityToolbar() {
            return this.identityToolbar;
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
            if (!(other instanceof Toolbar)) {
                return false;
            }
            Toolbar toolbar = (Toolbar) other;
            return Intrinsics.m123810e(this.__typename, toolbar.__typename) && Intrinsics.m123810e(this.identityToolbar, toolbar.identityToolbar);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identityToolbar.hashCode();
        }

        @NotNull
        public String toString() {
            return "Toolbar(__typename=" + this.__typename + ", identityToolbar=" + this.identityToolbar + ")";
        }
    }

    public InitialAuthFormSuccessResponse(ContinueButton continueButton, Toolbar toolbar, String str, EmailInputField emailInputField, TermsAndConditionsFooterText termsAndConditionsFooterText, RegulationsFooterBlock regulationsFooterBlock, String str2, List<ImpressionAnalytic> list, LogoLockupComponent logoLockupComponent, MainSocialAuthBlock mainSocialAuthBlock, OtherSocialAuthOptionsBlock otherSocialAuthOptionsBlock, LegalConsentPopup legalConsentPopup, IdentitySingleTapComponent identitySingleTapComponent) {
        this.continueButton = continueButton;
        this.toolbar = toolbar;
        this.description = str;
        this.emailInputField = emailInputField;
        this.termsAndConditionsFooterText = termsAndConditionsFooterText;
        this.regulationsFooterBlock = regulationsFooterBlock;
        this.heading = str2;
        this.impressionAnalytics = list;
        this.logoLockupComponent = logoLockupComponent;
        this.mainSocialAuthBlock = mainSocialAuthBlock;
        this.otherSocialAuthOptionsBlock = otherSocialAuthOptionsBlock;
        this.legalConsentPopup = legalConsentPopup;
        this.identitySingleTapComponent = identitySingleTapComponent;
    }

    /* renamed from: a, reason: from getter */
    public final ContinueButton getContinueButton() {
        return this.continueButton;
    }

    /* renamed from: b, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: c, reason: from getter */
    public final EmailInputField getEmailInputField() {
        return this.emailInputField;
    }

    /* renamed from: d, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: e, reason: from getter */
    public final IdentitySingleTapComponent getIdentitySingleTapComponent() {
        return this.identitySingleTapComponent;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InitialAuthFormSuccessResponse)) {
            return false;
        }
        InitialAuthFormSuccessResponse initialAuthFormSuccessResponse = (InitialAuthFormSuccessResponse) other;
        return Intrinsics.m123810e(this.continueButton, initialAuthFormSuccessResponse.continueButton) && Intrinsics.m123810e(this.toolbar, initialAuthFormSuccessResponse.toolbar) && Intrinsics.m123810e(this.description, initialAuthFormSuccessResponse.description) && Intrinsics.m123810e(this.emailInputField, initialAuthFormSuccessResponse.emailInputField) && Intrinsics.m123810e(this.termsAndConditionsFooterText, initialAuthFormSuccessResponse.termsAndConditionsFooterText) && Intrinsics.m123810e(this.regulationsFooterBlock, initialAuthFormSuccessResponse.regulationsFooterBlock) && Intrinsics.m123810e(this.heading, initialAuthFormSuccessResponse.heading) && Intrinsics.m123810e(this.impressionAnalytics, initialAuthFormSuccessResponse.impressionAnalytics) && Intrinsics.m123810e(this.logoLockupComponent, initialAuthFormSuccessResponse.logoLockupComponent) && Intrinsics.m123810e(this.mainSocialAuthBlock, initialAuthFormSuccessResponse.mainSocialAuthBlock) && Intrinsics.m123810e(this.otherSocialAuthOptionsBlock, initialAuthFormSuccessResponse.otherSocialAuthOptionsBlock) && Intrinsics.m123810e(this.legalConsentPopup, initialAuthFormSuccessResponse.legalConsentPopup) && Intrinsics.m123810e(this.identitySingleTapComponent, initialAuthFormSuccessResponse.identitySingleTapComponent);
    }

    /* renamed from: f */
    public final List<ImpressionAnalytic> m68696f() {
        return this.impressionAnalytics;
    }

    /* renamed from: g, reason: from getter */
    public final LegalConsentPopup getLegalConsentPopup() {
        return this.legalConsentPopup;
    }

    /* renamed from: h, reason: from getter */
    public final LogoLockupComponent getLogoLockupComponent() {
        return this.logoLockupComponent;
    }

    public int hashCode() {
        ContinueButton continueButton = this.continueButton;
        int iHashCode = (continueButton == null ? 0 : continueButton.hashCode()) * 31;
        Toolbar toolbar = this.toolbar;
        int iHashCode2 = (iHashCode + (toolbar == null ? 0 : toolbar.hashCode())) * 31;
        String str = this.description;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        EmailInputField emailInputField = this.emailInputField;
        int iHashCode4 = (iHashCode3 + (emailInputField == null ? 0 : emailInputField.hashCode())) * 31;
        TermsAndConditionsFooterText termsAndConditionsFooterText = this.termsAndConditionsFooterText;
        int iHashCode5 = (iHashCode4 + (termsAndConditionsFooterText == null ? 0 : termsAndConditionsFooterText.hashCode())) * 31;
        RegulationsFooterBlock regulationsFooterBlock = this.regulationsFooterBlock;
        int iHashCode6 = (iHashCode5 + (regulationsFooterBlock == null ? 0 : regulationsFooterBlock.hashCode())) * 31;
        String str2 = this.heading;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<ImpressionAnalytic> list = this.impressionAnalytics;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        LogoLockupComponent logoLockupComponent = this.logoLockupComponent;
        int iHashCode9 = (iHashCode8 + (logoLockupComponent == null ? 0 : logoLockupComponent.hashCode())) * 31;
        MainSocialAuthBlock mainSocialAuthBlock = this.mainSocialAuthBlock;
        int iHashCode10 = (iHashCode9 + (mainSocialAuthBlock == null ? 0 : mainSocialAuthBlock.hashCode())) * 31;
        OtherSocialAuthOptionsBlock otherSocialAuthOptionsBlock = this.otherSocialAuthOptionsBlock;
        int iHashCode11 = (iHashCode10 + (otherSocialAuthOptionsBlock == null ? 0 : otherSocialAuthOptionsBlock.hashCode())) * 31;
        LegalConsentPopup legalConsentPopup = this.legalConsentPopup;
        int iHashCode12 = (iHashCode11 + (legalConsentPopup == null ? 0 : legalConsentPopup.hashCode())) * 31;
        IdentitySingleTapComponent identitySingleTapComponent = this.identitySingleTapComponent;
        return iHashCode12 + (identitySingleTapComponent != null ? identitySingleTapComponent.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final MainSocialAuthBlock getMainSocialAuthBlock() {
        return this.mainSocialAuthBlock;
    }

    /* renamed from: j, reason: from getter */
    public final OtherSocialAuthOptionsBlock getOtherSocialAuthOptionsBlock() {
        return this.otherSocialAuthOptionsBlock;
    }

    /* renamed from: k, reason: from getter */
    public final RegulationsFooterBlock getRegulationsFooterBlock() {
        return this.regulationsFooterBlock;
    }

    /* renamed from: l, reason: from getter */
    public final TermsAndConditionsFooterText getTermsAndConditionsFooterText() {
        return this.termsAndConditionsFooterText;
    }

    /* renamed from: m, reason: from getter */
    public final Toolbar getToolbar() {
        return this.toolbar;
    }

    @NotNull
    public String toString() {
        return "InitialAuthFormSuccessResponse(continueButton=" + this.continueButton + ", toolbar=" + this.toolbar + ", description=" + this.description + ", emailInputField=" + this.emailInputField + ", termsAndConditionsFooterText=" + this.termsAndConditionsFooterText + ", regulationsFooterBlock=" + this.regulationsFooterBlock + ", heading=" + this.heading + ", impressionAnalytics=" + this.impressionAnalytics + ", logoLockupComponent=" + this.logoLockupComponent + ", mainSocialAuthBlock=" + this.mainSocialAuthBlock + ", otherSocialAuthOptionsBlock=" + this.otherSocialAuthOptionsBlock + ", legalConsentPopup=" + this.legalConsentPopup + ", identitySingleTapComponent=" + this.identitySingleTapComponent + ")";
    }
}
