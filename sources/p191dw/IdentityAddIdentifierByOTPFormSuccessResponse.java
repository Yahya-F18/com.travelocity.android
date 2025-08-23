package p191dw;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p251fw.IdentityResendCodeButton;
import p251fw.IdentityToolbar;
import p251fw.LoginAnalyticsImpressionEvent;
import p251fw.LoginAnalyticsInteractionEvent;
import p251fw.LoginNumberInputField;
import p251fw.LoginPrimaryButton;

/* compiled from: IdentityAddIdentifierByOTPFormSuccessResponse.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001:\u0005#' \u001d\u001fB]\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u0014R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b \u0010\u0014R\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001f\u0010+R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b!\u0010.R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b%\u00101R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b2\u0010\u001e\u001a\u0004\b)\u0010\u0014¨\u00063"}, m122960d2 = {"Ldw/s;", "Lma/m0;", "", "heading", "description", "", "Ldw/s$a;", "analytics", "Ldw/s$b;", CarsTestingTags.CONTINUE_BUTTON, "Ldw/s$c;", "oneTimePasscodeField", "Ldw/s$d;", "resendCodeButton", "Ldw/s$e;", "toolbar", "verifyOTPFormContext", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ldw/s$b;Ldw/s$c;Ldw/s$d;Ldw/s$e;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "g", "Ldw/s$b;", "b", "()Ldw/s$b;", "h", "Ldw/s$c;", "()Ldw/s$c;", "i", "Ldw/s$d;", "()Ldw/s$d;", "j", "Ldw/s$e;", "()Ldw/s$e;", "k", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dw.s, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class IdentityAddIdentifierByOTPFormSuccessResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String description;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<Analytic> analytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final ContinueButton continueButton;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final OneTimePasscodeField oneTimePasscodeField;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final ResendCodeButton resendCodeButton;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final Toolbar toolbar;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final String verifyOTPFormContext;

    /* compiled from: IdentityAddIdentifierByOTPFormSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ldw/s$a;", "", "", "__typename", "Lfw/v7;", "loginAnalyticsInteractionEvent", "Lfw/t7;", "loginAnalyticsImpressionEvent", "<init>", "(Ljava/lang/String;Lfw/v7;Lfw/t7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lfw/v7;", "()Lfw/v7;", "Lfw/t7;", "()Lfw/t7;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.s$a, reason: from toString */
    public static final /* data */ class Analytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final LoginAnalyticsImpressionEvent loginAnalyticsImpressionEvent;

        public Analytic(@NotNull String __typename, LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent, LoginAnalyticsImpressionEvent loginAnalyticsImpressionEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.loginAnalyticsInteractionEvent = loginAnalyticsInteractionEvent;
            this.loginAnalyticsImpressionEvent = loginAnalyticsImpressionEvent;
        }

        /* renamed from: a, reason: from getter */
        public final LoginAnalyticsImpressionEvent getLoginAnalyticsImpressionEvent() {
            return this.loginAnalyticsImpressionEvent;
        }

        /* renamed from: b, reason: from getter */
        public final LoginAnalyticsInteractionEvent getLoginAnalyticsInteractionEvent() {
            return this.loginAnalyticsInteractionEvent;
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
            if (!(other instanceof Analytic)) {
                return false;
            }
            Analytic analytic = (Analytic) other;
            return Intrinsics.m123810e(this.__typename, analytic.__typename) && Intrinsics.m123810e(this.loginAnalyticsInteractionEvent, analytic.loginAnalyticsInteractionEvent) && Intrinsics.m123810e(this.loginAnalyticsImpressionEvent, analytic.loginAnalyticsImpressionEvent);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent = this.loginAnalyticsInteractionEvent;
            int iHashCode2 = (iHashCode + (loginAnalyticsInteractionEvent == null ? 0 : loginAnalyticsInteractionEvent.hashCode())) * 31;
            LoginAnalyticsImpressionEvent loginAnalyticsImpressionEvent = this.loginAnalyticsImpressionEvent;
            return iHashCode2 + (loginAnalyticsImpressionEvent != null ? loginAnalyticsImpressionEvent.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Analytic(__typename=" + this.__typename + ", loginAnalyticsInteractionEvent=" + this.loginAnalyticsInteractionEvent + ", loginAnalyticsImpressionEvent=" + this.loginAnalyticsImpressionEvent + ")";
        }
    }

    /* compiled from: IdentityAddIdentifierByOTPFormSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/s$b;", "", "", "__typename", "Lfw/a9;", "loginPrimaryButton", "<init>", "(Ljava/lang/String;Lfw/a9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/a9;", "()Lfw/a9;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.s$b, reason: from toString */
    public static final /* data */ class ContinueButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LoginPrimaryButton loginPrimaryButton;

        public ContinueButton(@NotNull String __typename, @NotNull LoginPrimaryButton loginPrimaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(loginPrimaryButton, "loginPrimaryButton");
            this.__typename = __typename;
            this.loginPrimaryButton = loginPrimaryButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LoginPrimaryButton getLoginPrimaryButton() {
            return this.loginPrimaryButton;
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
            return Intrinsics.m123810e(this.__typename, continueButton.__typename) && Intrinsics.m123810e(this.loginPrimaryButton, continueButton.loginPrimaryButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.loginPrimaryButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "ContinueButton(__typename=" + this.__typename + ", loginPrimaryButton=" + this.loginPrimaryButton + ")";
        }
    }

    /* compiled from: IdentityAddIdentifierByOTPFormSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/s$c;", "", "", "__typename", "Lfw/q8;", "loginNumberInputField", "<init>", "(Ljava/lang/String;Lfw/q8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/q8;", "()Lfw/q8;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.s$c, reason: from toString */
    public static final /* data */ class OneTimePasscodeField {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LoginNumberInputField loginNumberInputField;

        public OneTimePasscodeField(@NotNull String __typename, @NotNull LoginNumberInputField loginNumberInputField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(loginNumberInputField, "loginNumberInputField");
            this.__typename = __typename;
            this.loginNumberInputField = loginNumberInputField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LoginNumberInputField getLoginNumberInputField() {
            return this.loginNumberInputField;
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
            if (!(other instanceof OneTimePasscodeField)) {
                return false;
            }
            OneTimePasscodeField oneTimePasscodeField = (OneTimePasscodeField) other;
            return Intrinsics.m123810e(this.__typename, oneTimePasscodeField.__typename) && Intrinsics.m123810e(this.loginNumberInputField, oneTimePasscodeField.loginNumberInputField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.loginNumberInputField.hashCode();
        }

        @NotNull
        public String toString() {
            return "OneTimePasscodeField(__typename=" + this.__typename + ", loginNumberInputField=" + this.loginNumberInputField + ")";
        }
    }

    /* compiled from: IdentityAddIdentifierByOTPFormSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/s$d;", "", "", "__typename", "Lfw/y4;", "identityResendCodeButton", "<init>", "(Ljava/lang/String;Lfw/y4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/y4;", "()Lfw/y4;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.s$d, reason: from toString */
    public static final /* data */ class ResendCodeButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityResendCodeButton identityResendCodeButton;

        public ResendCodeButton(@NotNull String __typename, @NotNull IdentityResendCodeButton identityResendCodeButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identityResendCodeButton, "identityResendCodeButton");
            this.__typename = __typename;
            this.identityResendCodeButton = identityResendCodeButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityResendCodeButton getIdentityResendCodeButton() {
            return this.identityResendCodeButton;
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
            if (!(other instanceof ResendCodeButton)) {
                return false;
            }
            ResendCodeButton resendCodeButton = (ResendCodeButton) other;
            return Intrinsics.m123810e(this.__typename, resendCodeButton.__typename) && Intrinsics.m123810e(this.identityResendCodeButton, resendCodeButton.identityResendCodeButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identityResendCodeButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "ResendCodeButton(__typename=" + this.__typename + ", identityResendCodeButton=" + this.identityResendCodeButton + ")";
        }
    }

    /* compiled from: IdentityAddIdentifierByOTPFormSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/s$e;", "", "", "__typename", "Lfw/x6;", "identityToolbar", "<init>", "(Ljava/lang/String;Lfw/x6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/x6;", "()Lfw/x6;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.s$e, reason: from toString */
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

    public IdentityAddIdentifierByOTPFormSuccessResponse(String str, String str2, List<Analytic> list, ContinueButton continueButton, OneTimePasscodeField oneTimePasscodeField, ResendCodeButton resendCodeButton, Toolbar toolbar, String str3) {
        this.heading = str;
        this.description = str2;
        this.analytics = list;
        this.continueButton = continueButton;
        this.oneTimePasscodeField = oneTimePasscodeField;
        this.resendCodeButton = resendCodeButton;
        this.toolbar = toolbar;
        this.verifyOTPFormContext = str3;
    }

    /* renamed from: a */
    public final List<Analytic> m68990a() {
        return this.analytics;
    }

    /* renamed from: b, reason: from getter */
    public final ContinueButton getContinueButton() {
        return this.continueButton;
    }

    /* renamed from: c, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: d, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: e, reason: from getter */
    public final OneTimePasscodeField getOneTimePasscodeField() {
        return this.oneTimePasscodeField;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityAddIdentifierByOTPFormSuccessResponse)) {
            return false;
        }
        IdentityAddIdentifierByOTPFormSuccessResponse identityAddIdentifierByOTPFormSuccessResponse = (IdentityAddIdentifierByOTPFormSuccessResponse) other;
        return Intrinsics.m123810e(this.heading, identityAddIdentifierByOTPFormSuccessResponse.heading) && Intrinsics.m123810e(this.description, identityAddIdentifierByOTPFormSuccessResponse.description) && Intrinsics.m123810e(this.analytics, identityAddIdentifierByOTPFormSuccessResponse.analytics) && Intrinsics.m123810e(this.continueButton, identityAddIdentifierByOTPFormSuccessResponse.continueButton) && Intrinsics.m123810e(this.oneTimePasscodeField, identityAddIdentifierByOTPFormSuccessResponse.oneTimePasscodeField) && Intrinsics.m123810e(this.resendCodeButton, identityAddIdentifierByOTPFormSuccessResponse.resendCodeButton) && Intrinsics.m123810e(this.toolbar, identityAddIdentifierByOTPFormSuccessResponse.toolbar) && Intrinsics.m123810e(this.verifyOTPFormContext, identityAddIdentifierByOTPFormSuccessResponse.verifyOTPFormContext);
    }

    /* renamed from: f, reason: from getter */
    public final ResendCodeButton getResendCodeButton() {
        return this.resendCodeButton;
    }

    /* renamed from: g, reason: from getter */
    public final Toolbar getToolbar() {
        return this.toolbar;
    }

    /* renamed from: h, reason: from getter */
    public final String getVerifyOTPFormContext() {
        return this.verifyOTPFormContext;
    }

    public int hashCode() {
        String str = this.heading;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.description;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Analytic> list = this.analytics;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        ContinueButton continueButton = this.continueButton;
        int iHashCode4 = (iHashCode3 + (continueButton == null ? 0 : continueButton.hashCode())) * 31;
        OneTimePasscodeField oneTimePasscodeField = this.oneTimePasscodeField;
        int iHashCode5 = (iHashCode4 + (oneTimePasscodeField == null ? 0 : oneTimePasscodeField.hashCode())) * 31;
        ResendCodeButton resendCodeButton = this.resendCodeButton;
        int iHashCode6 = (iHashCode5 + (resendCodeButton == null ? 0 : resendCodeButton.hashCode())) * 31;
        Toolbar toolbar = this.toolbar;
        int iHashCode7 = (iHashCode6 + (toolbar == null ? 0 : toolbar.hashCode())) * 31;
        String str3 = this.verifyOTPFormContext;
        return iHashCode7 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "IdentityAddIdentifierByOTPFormSuccessResponse(heading=" + this.heading + ", description=" + this.description + ", analytics=" + this.analytics + ", continueButton=" + this.continueButton + ", oneTimePasscodeField=" + this.oneTimePasscodeField + ", resendCodeButton=" + this.resendCodeButton + ", toolbar=" + this.toolbar + ", verifyOTPFormContext=" + this.verifyOTPFormContext + ")";
    }
}
