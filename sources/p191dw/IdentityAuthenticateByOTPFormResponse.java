package p191dw;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p251fw.AlternativeOTPButton;
import p251fw.IdentityOtherOptionsButton;
import p251fw.IdentityResendCodeButton;
import p251fw.IdentityToolbar;
import p251fw.LoginAnalyticsImpressionEvent;
import p251fw.LoginAnalyticsInteractionEvent;
import p251fw.LoginNumberInputField;
import p251fw.LoginPrimaryButton;
import p251fw.LoginTertiaryButton;

/* compiled from: IdentityAuthenticateByOTPFormResponse.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001:\b(.&#',)@By\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u001aR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b#\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b(\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b&\u0010+R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b)\u00102R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b'\u00105R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b%\u00106\u001a\u0004\b,\u00107R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b3\u0010:R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b0\u0010=R\u001f\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A¨\u0006B"}, m122960d2 = {"Ldw/t1;", "Lma/m0;", "", "__typename", "heading", "description", "Ldw/t1$c;", "oneTimePasscodeField", "Ldw/t1$b;", CarsTestingTags.CONTINUE_BUTTON, "Ldw/t1$e;", "resendCodeButton", "Ldw/t1$d;", "otherOptionsButton", "Ldw/t1$f;", "toolbar", "Ldw/t1$h;", "usePasswordButton", "Ldw/t1$g;", "useAlternativeOTPButton", "", "Ldw/t1$a;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ldw/t1$c;Ldw/t1$b;Ldw/t1$e;Ldw/t1$d;Ldw/t1$f;Ldw/t1$h;Ldw/t1$g;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "k", "e", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "Ldw/t1$c;", "()Ldw/t1$c;", "h", "Ldw/t1$b;", "b", "()Ldw/t1$b;", "i", "Ldw/t1$e;", "()Ldw/t1$e;", "j", "Ldw/t1$d;", "()Ldw/t1$d;", "Ldw/t1$f;", "()Ldw/t1$f;", "l", "Ldw/t1$h;", "()Ldw/t1$h;", "m", "Ldw/t1$g;", "()Ldw/t1$g;", "n", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dw.t1, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class IdentityAuthenticateByOTPFormResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String description;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final OneTimePasscodeField oneTimePasscodeField;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final ContinueButton continueButton;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final ResendCodeButton resendCodeButton;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final OtherOptionsButton otherOptionsButton;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final Toolbar toolbar;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final UsePasswordButton usePasswordButton;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final UseAlternativeOTPButton useAlternativeOTPButton;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final List<Analytic> analytics;

    /* compiled from: IdentityAuthenticateByOTPFormResponse.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ldw/t1$a;", "", "", "__typename", "Lfw/v7;", "loginAnalyticsInteractionEvent", "Lfw/t7;", "loginAnalyticsImpressionEvent", "<init>", "(Ljava/lang/String;Lfw/v7;Lfw/t7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lfw/v7;", "()Lfw/v7;", "Lfw/t7;", "()Lfw/t7;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.t1$a, reason: from toString */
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

    /* compiled from: IdentityAuthenticateByOTPFormResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/t1$b;", "", "", "__typename", "Lfw/a9;", "loginPrimaryButton", "<init>", "(Ljava/lang/String;Lfw/a9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/a9;", "()Lfw/a9;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.t1$b, reason: from toString */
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

    /* compiled from: IdentityAuthenticateByOTPFormResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/t1$c;", "", "", "__typename", "Lfw/q8;", "loginNumberInputField", "<init>", "(Ljava/lang/String;Lfw/q8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/q8;", "()Lfw/q8;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.t1$c, reason: from toString */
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

    /* compiled from: IdentityAuthenticateByOTPFormResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/t1$d;", "", "", "__typename", "Lfw/m4;", "identityOtherOptionsButton", "<init>", "(Ljava/lang/String;Lfw/m4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/m4;", "()Lfw/m4;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.t1$d, reason: from toString */
    public static final /* data */ class OtherOptionsButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityOtherOptionsButton identityOtherOptionsButton;

        public OtherOptionsButton(@NotNull String __typename, @NotNull IdentityOtherOptionsButton identityOtherOptionsButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identityOtherOptionsButton, "identityOtherOptionsButton");
            this.__typename = __typename;
            this.identityOtherOptionsButton = identityOtherOptionsButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityOtherOptionsButton getIdentityOtherOptionsButton() {
            return this.identityOtherOptionsButton;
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
            if (!(other instanceof OtherOptionsButton)) {
                return false;
            }
            OtherOptionsButton otherOptionsButton = (OtherOptionsButton) other;
            return Intrinsics.m123810e(this.__typename, otherOptionsButton.__typename) && Intrinsics.m123810e(this.identityOtherOptionsButton, otherOptionsButton.identityOtherOptionsButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identityOtherOptionsButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "OtherOptionsButton(__typename=" + this.__typename + ", identityOtherOptionsButton=" + this.identityOtherOptionsButton + ")";
        }
    }

    /* compiled from: IdentityAuthenticateByOTPFormResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/t1$e;", "", "", "__typename", "Lfw/y4;", "identityResendCodeButton", "<init>", "(Ljava/lang/String;Lfw/y4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/y4;", "()Lfw/y4;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.t1$e, reason: from toString */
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

    /* compiled from: IdentityAuthenticateByOTPFormResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/t1$f;", "", "", "__typename", "Lfw/x6;", "identityToolbar", "<init>", "(Ljava/lang/String;Lfw/x6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/x6;", "()Lfw/x6;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.t1$f, reason: from toString */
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

    /* compiled from: IdentityAuthenticateByOTPFormResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/t1$g;", "", "", "__typename", "Lfw/a;", "alternativeOTPButton", "<init>", "(Ljava/lang/String;Lfw/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/a;", "()Lfw/a;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.t1$g, reason: from toString */
    public static final /* data */ class UseAlternativeOTPButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AlternativeOTPButton alternativeOTPButton;

        public UseAlternativeOTPButton(@NotNull String __typename, @NotNull AlternativeOTPButton alternativeOTPButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(alternativeOTPButton, "alternativeOTPButton");
            this.__typename = __typename;
            this.alternativeOTPButton = alternativeOTPButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AlternativeOTPButton getAlternativeOTPButton() {
            return this.alternativeOTPButton;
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
            if (!(other instanceof UseAlternativeOTPButton)) {
                return false;
            }
            UseAlternativeOTPButton useAlternativeOTPButton = (UseAlternativeOTPButton) other;
            return Intrinsics.m123810e(this.__typename, useAlternativeOTPButton.__typename) && Intrinsics.m123810e(this.alternativeOTPButton, useAlternativeOTPButton.alternativeOTPButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.alternativeOTPButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "UseAlternativeOTPButton(__typename=" + this.__typename + ", alternativeOTPButton=" + this.alternativeOTPButton + ")";
        }
    }

    /* compiled from: IdentityAuthenticateByOTPFormResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/t1$h;", "", "", "__typename", "Lfw/g9;", "loginTertiaryButton", "<init>", "(Ljava/lang/String;Lfw/g9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/g9;", "()Lfw/g9;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.t1$h, reason: from toString */
    public static final /* data */ class UsePasswordButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LoginTertiaryButton loginTertiaryButton;

        public UsePasswordButton(@NotNull String __typename, @NotNull LoginTertiaryButton loginTertiaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(loginTertiaryButton, "loginTertiaryButton");
            this.__typename = __typename;
            this.loginTertiaryButton = loginTertiaryButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LoginTertiaryButton getLoginTertiaryButton() {
            return this.loginTertiaryButton;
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
            if (!(other instanceof UsePasswordButton)) {
                return false;
            }
            UsePasswordButton usePasswordButton = (UsePasswordButton) other;
            return Intrinsics.m123810e(this.__typename, usePasswordButton.__typename) && Intrinsics.m123810e(this.loginTertiaryButton, usePasswordButton.loginTertiaryButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.loginTertiaryButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "UsePasswordButton(__typename=" + this.__typename + ", loginTertiaryButton=" + this.loginTertiaryButton + ")";
        }
    }

    public IdentityAuthenticateByOTPFormResponse(@NotNull String __typename, String str, String str2, OneTimePasscodeField oneTimePasscodeField, ContinueButton continueButton, ResendCodeButton resendCodeButton, OtherOptionsButton otherOptionsButton, Toolbar toolbar, UsePasswordButton usePasswordButton, UseAlternativeOTPButton useAlternativeOTPButton, List<Analytic> list) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.heading = str;
        this.description = str2;
        this.oneTimePasscodeField = oneTimePasscodeField;
        this.continueButton = continueButton;
        this.resendCodeButton = resendCodeButton;
        this.otherOptionsButton = otherOptionsButton;
        this.toolbar = toolbar;
        this.usePasswordButton = usePasswordButton;
        this.useAlternativeOTPButton = useAlternativeOTPButton;
        this.analytics = list;
    }

    /* renamed from: a */
    public final List<Analytic> m69033a() {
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
        if (!(other instanceof IdentityAuthenticateByOTPFormResponse)) {
            return false;
        }
        IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse = (IdentityAuthenticateByOTPFormResponse) other;
        return Intrinsics.m123810e(this.__typename, identityAuthenticateByOTPFormResponse.__typename) && Intrinsics.m123810e(this.heading, identityAuthenticateByOTPFormResponse.heading) && Intrinsics.m123810e(this.description, identityAuthenticateByOTPFormResponse.description) && Intrinsics.m123810e(this.oneTimePasscodeField, identityAuthenticateByOTPFormResponse.oneTimePasscodeField) && Intrinsics.m123810e(this.continueButton, identityAuthenticateByOTPFormResponse.continueButton) && Intrinsics.m123810e(this.resendCodeButton, identityAuthenticateByOTPFormResponse.resendCodeButton) && Intrinsics.m123810e(this.otherOptionsButton, identityAuthenticateByOTPFormResponse.otherOptionsButton) && Intrinsics.m123810e(this.toolbar, identityAuthenticateByOTPFormResponse.toolbar) && Intrinsics.m123810e(this.usePasswordButton, identityAuthenticateByOTPFormResponse.usePasswordButton) && Intrinsics.m123810e(this.useAlternativeOTPButton, identityAuthenticateByOTPFormResponse.useAlternativeOTPButton) && Intrinsics.m123810e(this.analytics, identityAuthenticateByOTPFormResponse.analytics);
    }

    /* renamed from: f, reason: from getter */
    public final OtherOptionsButton getOtherOptionsButton() {
        return this.otherOptionsButton;
    }

    /* renamed from: g, reason: from getter */
    public final ResendCodeButton getResendCodeButton() {
        return this.resendCodeButton;
    }

    /* renamed from: h, reason: from getter */
    public final Toolbar getToolbar() {
        return this.toolbar;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        String str = this.heading;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        OneTimePasscodeField oneTimePasscodeField = this.oneTimePasscodeField;
        int iHashCode4 = (iHashCode3 + (oneTimePasscodeField == null ? 0 : oneTimePasscodeField.hashCode())) * 31;
        ContinueButton continueButton = this.continueButton;
        int iHashCode5 = (iHashCode4 + (continueButton == null ? 0 : continueButton.hashCode())) * 31;
        ResendCodeButton resendCodeButton = this.resendCodeButton;
        int iHashCode6 = (iHashCode5 + (resendCodeButton == null ? 0 : resendCodeButton.hashCode())) * 31;
        OtherOptionsButton otherOptionsButton = this.otherOptionsButton;
        int iHashCode7 = (iHashCode6 + (otherOptionsButton == null ? 0 : otherOptionsButton.hashCode())) * 31;
        Toolbar toolbar = this.toolbar;
        int iHashCode8 = (iHashCode7 + (toolbar == null ? 0 : toolbar.hashCode())) * 31;
        UsePasswordButton usePasswordButton = this.usePasswordButton;
        int iHashCode9 = (iHashCode8 + (usePasswordButton == null ? 0 : usePasswordButton.hashCode())) * 31;
        UseAlternativeOTPButton useAlternativeOTPButton = this.useAlternativeOTPButton;
        int iHashCode10 = (iHashCode9 + (useAlternativeOTPButton == null ? 0 : useAlternativeOTPButton.hashCode())) * 31;
        List<Analytic> list = this.analytics;
        return iHashCode10 + (list != null ? list.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final UseAlternativeOTPButton getUseAlternativeOTPButton() {
        return this.useAlternativeOTPButton;
    }

    /* renamed from: j, reason: from getter */
    public final UsePasswordButton getUsePasswordButton() {
        return this.usePasswordButton;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "IdentityAuthenticateByOTPFormResponse(__typename=" + this.__typename + ", heading=" + this.heading + ", description=" + this.description + ", oneTimePasscodeField=" + this.oneTimePasscodeField + ", continueButton=" + this.continueButton + ", resendCodeButton=" + this.resendCodeButton + ", otherOptionsButton=" + this.otherOptionsButton + ", toolbar=" + this.toolbar + ", usePasswordButton=" + this.usePasswordButton + ", useAlternativeOTPButton=" + this.useAlternativeOTPButton + ", analytics=" + this.analytics + ")";
    }
}
