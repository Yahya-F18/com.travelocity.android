package p191dw;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p251fw.EGDSEmailInputField;
import p251fw.IdentityBasicCheckBoxFragment;
import p251fw.IdentityOtherOptionsButton;
import p251fw.IdentityPasswordInputField;
import p251fw.IdentitySpannableText;
import p251fw.IdentityToolbar;
import p251fw.LoginAnalyticsImpressionEvent;
import p251fw.LoginAnalyticsInteractionEvent;
import p251fw.LoginPrimaryButton;
import p251fw.LoginTertiaryButton;

/* compiled from: IdentityAuthenticateByPasswordFormResponse.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b%\b\u0087\b\u0018\u00002\u00020\u0001:\t*0)%+.(2EB\u0083\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u001cR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010&\u001a\u0004\b)\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b*\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b%\u0010-R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b.\u00104R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b(\u00107R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b2\u0010:R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b'\u0010;\u001a\u0004\b5\u0010<R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b+\u0010?R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b8\u0010BR\u001f\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F¨\u0006G"}, m122960d2 = {"Ldw/d2;", "Lma/m0;", "", "__typename", "heading", "emailLabel", "Ldw/d2$c;", "emailValue", "Ldw/d2$b;", "emailAuthButton", "Ldw/d2$f;", "passwordInputField", "Ldw/d2$d;", "forgotPasswordLink", "Ldw/d2$g;", "rememberMeCheckbox", "Ldw/d2$h;", "signInButton", "Ldw/d2$e;", "otherOptionsButton", "Ldw/d2$i;", "toolbar", "", "Ldw/d2$a;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ldw/d2$c;Ldw/d2$b;Ldw/d2$f;Ldw/d2$d;Ldw/d2$g;Ldw/d2$h;Ldw/d2$e;Ldw/d2$i;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "l", "e", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "Ldw/d2$c;", "()Ldw/d2$c;", "h", "Ldw/d2$b;", "b", "()Ldw/d2$b;", "i", "Ldw/d2$f;", "()Ldw/d2$f;", "j", "Ldw/d2$d;", "()Ldw/d2$d;", "k", "Ldw/d2$g;", "()Ldw/d2$g;", "Ldw/d2$h;", "()Ldw/d2$h;", "m", "Ldw/d2$e;", "()Ldw/d2$e;", "n", "Ldw/d2$i;", "()Ldw/d2$i;", "o", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dw.d2, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class IdentityAuthenticateByPasswordFormResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String emailLabel;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final EmailValue emailValue;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final EmailAuthButton emailAuthButton;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final PasswordInputField passwordInputField;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final ForgotPasswordLink forgotPasswordLink;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final RememberMeCheckbox rememberMeCheckbox;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final SignInButton signInButton;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final OtherOptionsButton otherOptionsButton;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final Toolbar toolbar;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final List<Analytic> analytics;

    /* compiled from: IdentityAuthenticateByPasswordFormResponse.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ldw/d2$a;", "", "", "__typename", "Lfw/v7;", "loginAnalyticsInteractionEvent", "Lfw/t7;", "loginAnalyticsImpressionEvent", "<init>", "(Ljava/lang/String;Lfw/v7;Lfw/t7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lfw/v7;", "()Lfw/v7;", "Lfw/t7;", "()Lfw/t7;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.d2$a, reason: from toString */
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

    /* compiled from: IdentityAuthenticateByPasswordFormResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/d2$b;", "", "", "__typename", "Lfw/g9;", "loginTertiaryButton", "<init>", "(Ljava/lang/String;Lfw/g9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/g9;", "()Lfw/g9;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.d2$b, reason: from toString */
    public static final /* data */ class EmailAuthButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LoginTertiaryButton loginTertiaryButton;

        public EmailAuthButton(@NotNull String __typename, @NotNull LoginTertiaryButton loginTertiaryButton) {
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
            if (!(other instanceof EmailAuthButton)) {
                return false;
            }
            EmailAuthButton emailAuthButton = (EmailAuthButton) other;
            return Intrinsics.m123810e(this.__typename, emailAuthButton.__typename) && Intrinsics.m123810e(this.loginTertiaryButton, emailAuthButton.loginTertiaryButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.loginTertiaryButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "EmailAuthButton(__typename=" + this.__typename + ", loginTertiaryButton=" + this.loginTertiaryButton + ")";
        }
    }

    /* compiled from: IdentityAuthenticateByPasswordFormResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/d2$c;", "", "", "__typename", "Lfw/f0;", "eGDSEmailInputField", "<init>", "(Ljava/lang/String;Lfw/f0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/f0;", "()Lfw/f0;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.d2$c, reason: from toString */
    public static final /* data */ class EmailValue {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSEmailInputField eGDSEmailInputField;

        public EmailValue(@NotNull String __typename, @NotNull EGDSEmailInputField eGDSEmailInputField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSEmailInputField, "eGDSEmailInputField");
            this.__typename = __typename;
            this.eGDSEmailInputField = eGDSEmailInputField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSEmailInputField getEGDSEmailInputField() {
            return this.eGDSEmailInputField;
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
            if (!(other instanceof EmailValue)) {
                return false;
            }
            EmailValue emailValue = (EmailValue) other;
            return Intrinsics.m123810e(this.__typename, emailValue.__typename) && Intrinsics.m123810e(this.eGDSEmailInputField, emailValue.eGDSEmailInputField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSEmailInputField.hashCode();
        }

        @NotNull
        public String toString() {
            return "EmailValue(__typename=" + this.__typename + ", eGDSEmailInputField=" + this.eGDSEmailInputField + ")";
        }
    }

    /* compiled from: IdentityAuthenticateByPasswordFormResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/d2$d;", "", "", "__typename", "Lfw/d6;", "identitySpannableText", "<init>", "(Ljava/lang/String;Lfw/d6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/d6;", "()Lfw/d6;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.d2$d, reason: from toString */
    public static final /* data */ class ForgotPasswordLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentitySpannableText identitySpannableText;

        public ForgotPasswordLink(@NotNull String __typename, @NotNull IdentitySpannableText identitySpannableText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identitySpannableText, "identitySpannableText");
            this.__typename = __typename;
            this.identitySpannableText = identitySpannableText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentitySpannableText getIdentitySpannableText() {
            return this.identitySpannableText;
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
            if (!(other instanceof ForgotPasswordLink)) {
                return false;
            }
            ForgotPasswordLink forgotPasswordLink = (ForgotPasswordLink) other;
            return Intrinsics.m123810e(this.__typename, forgotPasswordLink.__typename) && Intrinsics.m123810e(this.identitySpannableText, forgotPasswordLink.identitySpannableText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identitySpannableText.hashCode();
        }

        @NotNull
        public String toString() {
            return "ForgotPasswordLink(__typename=" + this.__typename + ", identitySpannableText=" + this.identitySpannableText + ")";
        }
    }

    /* compiled from: IdentityAuthenticateByPasswordFormResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/d2$e;", "", "", "__typename", "Lfw/m4;", "identityOtherOptionsButton", "<init>", "(Ljava/lang/String;Lfw/m4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/m4;", "()Lfw/m4;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.d2$e, reason: from toString */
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

    /* compiled from: IdentityAuthenticateByPasswordFormResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/d2$f;", "", "", "__typename", "Lfw/q4;", "identityPasswordInputField", "<init>", "(Ljava/lang/String;Lfw/q4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/q4;", "()Lfw/q4;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.d2$f, reason: from toString */
    public static final /* data */ class PasswordInputField {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityPasswordInputField identityPasswordInputField;

        public PasswordInputField(@NotNull String __typename, @NotNull IdentityPasswordInputField identityPasswordInputField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identityPasswordInputField, "identityPasswordInputField");
            this.__typename = __typename;
            this.identityPasswordInputField = identityPasswordInputField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityPasswordInputField getIdentityPasswordInputField() {
            return this.identityPasswordInputField;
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
            if (!(other instanceof PasswordInputField)) {
                return false;
            }
            PasswordInputField passwordInputField = (PasswordInputField) other;
            return Intrinsics.m123810e(this.__typename, passwordInputField.__typename) && Intrinsics.m123810e(this.identityPasswordInputField, passwordInputField.identityPasswordInputField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identityPasswordInputField.hashCode();
        }

        @NotNull
        public String toString() {
            return "PasswordInputField(__typename=" + this.__typename + ", identityPasswordInputField=" + this.identityPasswordInputField + ")";
        }
    }

    /* compiled from: IdentityAuthenticateByPasswordFormResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/d2$g;", "", "", "__typename", "Lfw/h1;", "identityBasicCheckBoxFragment", "<init>", "(Ljava/lang/String;Lfw/h1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/h1;", "()Lfw/h1;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.d2$g, reason: from toString */
    public static final /* data */ class RememberMeCheckbox {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityBasicCheckBoxFragment identityBasicCheckBoxFragment;

        public RememberMeCheckbox(@NotNull String __typename, @NotNull IdentityBasicCheckBoxFragment identityBasicCheckBoxFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identityBasicCheckBoxFragment, "identityBasicCheckBoxFragment");
            this.__typename = __typename;
            this.identityBasicCheckBoxFragment = identityBasicCheckBoxFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityBasicCheckBoxFragment getIdentityBasicCheckBoxFragment() {
            return this.identityBasicCheckBoxFragment;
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
            if (!(other instanceof RememberMeCheckbox)) {
                return false;
            }
            RememberMeCheckbox rememberMeCheckbox = (RememberMeCheckbox) other;
            return Intrinsics.m123810e(this.__typename, rememberMeCheckbox.__typename) && Intrinsics.m123810e(this.identityBasicCheckBoxFragment, rememberMeCheckbox.identityBasicCheckBoxFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identityBasicCheckBoxFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "RememberMeCheckbox(__typename=" + this.__typename + ", identityBasicCheckBoxFragment=" + this.identityBasicCheckBoxFragment + ")";
        }
    }

    /* compiled from: IdentityAuthenticateByPasswordFormResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/d2$h;", "", "", "__typename", "Lfw/a9;", "loginPrimaryButton", "<init>", "(Ljava/lang/String;Lfw/a9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/a9;", "()Lfw/a9;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.d2$h, reason: from toString */
    public static final /* data */ class SignInButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LoginPrimaryButton loginPrimaryButton;

        public SignInButton(@NotNull String __typename, @NotNull LoginPrimaryButton loginPrimaryButton) {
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
            if (!(other instanceof SignInButton)) {
                return false;
            }
            SignInButton signInButton = (SignInButton) other;
            return Intrinsics.m123810e(this.__typename, signInButton.__typename) && Intrinsics.m123810e(this.loginPrimaryButton, signInButton.loginPrimaryButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.loginPrimaryButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "SignInButton(__typename=" + this.__typename + ", loginPrimaryButton=" + this.loginPrimaryButton + ")";
        }
    }

    /* compiled from: IdentityAuthenticateByPasswordFormResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/d2$i;", "", "", "__typename", "Lfw/x6;", "identityToolbar", "<init>", "(Ljava/lang/String;Lfw/x6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/x6;", "()Lfw/x6;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.d2$i, reason: from toString */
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

    public IdentityAuthenticateByPasswordFormResponse(@NotNull String __typename, String str, String str2, EmailValue emailValue, EmailAuthButton emailAuthButton, PasswordInputField passwordInputField, ForgotPasswordLink forgotPasswordLink, RememberMeCheckbox rememberMeCheckbox, SignInButton signInButton, OtherOptionsButton otherOptionsButton, Toolbar toolbar, List<Analytic> list) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.heading = str;
        this.emailLabel = str2;
        this.emailValue = emailValue;
        this.emailAuthButton = emailAuthButton;
        this.passwordInputField = passwordInputField;
        this.forgotPasswordLink = forgotPasswordLink;
        this.rememberMeCheckbox = rememberMeCheckbox;
        this.signInButton = signInButton;
        this.otherOptionsButton = otherOptionsButton;
        this.toolbar = toolbar;
        this.analytics = list;
    }

    /* renamed from: a */
    public final List<Analytic> m68384a() {
        return this.analytics;
    }

    /* renamed from: b, reason: from getter */
    public final EmailAuthButton getEmailAuthButton() {
        return this.emailAuthButton;
    }

    /* renamed from: c, reason: from getter */
    public final String getEmailLabel() {
        return this.emailLabel;
    }

    /* renamed from: d, reason: from getter */
    public final EmailValue getEmailValue() {
        return this.emailValue;
    }

    /* renamed from: e, reason: from getter */
    public final ForgotPasswordLink getForgotPasswordLink() {
        return this.forgotPasswordLink;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityAuthenticateByPasswordFormResponse)) {
            return false;
        }
        IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse = (IdentityAuthenticateByPasswordFormResponse) other;
        return Intrinsics.m123810e(this.__typename, identityAuthenticateByPasswordFormResponse.__typename) && Intrinsics.m123810e(this.heading, identityAuthenticateByPasswordFormResponse.heading) && Intrinsics.m123810e(this.emailLabel, identityAuthenticateByPasswordFormResponse.emailLabel) && Intrinsics.m123810e(this.emailValue, identityAuthenticateByPasswordFormResponse.emailValue) && Intrinsics.m123810e(this.emailAuthButton, identityAuthenticateByPasswordFormResponse.emailAuthButton) && Intrinsics.m123810e(this.passwordInputField, identityAuthenticateByPasswordFormResponse.passwordInputField) && Intrinsics.m123810e(this.forgotPasswordLink, identityAuthenticateByPasswordFormResponse.forgotPasswordLink) && Intrinsics.m123810e(this.rememberMeCheckbox, identityAuthenticateByPasswordFormResponse.rememberMeCheckbox) && Intrinsics.m123810e(this.signInButton, identityAuthenticateByPasswordFormResponse.signInButton) && Intrinsics.m123810e(this.otherOptionsButton, identityAuthenticateByPasswordFormResponse.otherOptionsButton) && Intrinsics.m123810e(this.toolbar, identityAuthenticateByPasswordFormResponse.toolbar) && Intrinsics.m123810e(this.analytics, identityAuthenticateByPasswordFormResponse.analytics);
    }

    /* renamed from: f, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: g, reason: from getter */
    public final OtherOptionsButton getOtherOptionsButton() {
        return this.otherOptionsButton;
    }

    /* renamed from: h, reason: from getter */
    public final PasswordInputField getPasswordInputField() {
        return this.passwordInputField;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        String str = this.heading;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.emailLabel;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        EmailValue emailValue = this.emailValue;
        int iHashCode4 = (iHashCode3 + (emailValue == null ? 0 : emailValue.hashCode())) * 31;
        EmailAuthButton emailAuthButton = this.emailAuthButton;
        int iHashCode5 = (iHashCode4 + (emailAuthButton == null ? 0 : emailAuthButton.hashCode())) * 31;
        PasswordInputField passwordInputField = this.passwordInputField;
        int iHashCode6 = (iHashCode5 + (passwordInputField == null ? 0 : passwordInputField.hashCode())) * 31;
        ForgotPasswordLink forgotPasswordLink = this.forgotPasswordLink;
        int iHashCode7 = (iHashCode6 + (forgotPasswordLink == null ? 0 : forgotPasswordLink.hashCode())) * 31;
        RememberMeCheckbox rememberMeCheckbox = this.rememberMeCheckbox;
        int iHashCode8 = (iHashCode7 + (rememberMeCheckbox == null ? 0 : rememberMeCheckbox.hashCode())) * 31;
        SignInButton signInButton = this.signInButton;
        int iHashCode9 = (iHashCode8 + (signInButton == null ? 0 : signInButton.hashCode())) * 31;
        OtherOptionsButton otherOptionsButton = this.otherOptionsButton;
        int iHashCode10 = (iHashCode9 + (otherOptionsButton == null ? 0 : otherOptionsButton.hashCode())) * 31;
        Toolbar toolbar = this.toolbar;
        int iHashCode11 = (iHashCode10 + (toolbar == null ? 0 : toolbar.hashCode())) * 31;
        List<Analytic> list = this.analytics;
        return iHashCode11 + (list != null ? list.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final RememberMeCheckbox getRememberMeCheckbox() {
        return this.rememberMeCheckbox;
    }

    /* renamed from: j, reason: from getter */
    public final SignInButton getSignInButton() {
        return this.signInButton;
    }

    /* renamed from: k, reason: from getter */
    public final Toolbar getToolbar() {
        return this.toolbar;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "IdentityAuthenticateByPasswordFormResponse(__typename=" + this.__typename + ", heading=" + this.heading + ", emailLabel=" + this.emailLabel + ", emailValue=" + this.emailValue + ", emailAuthButton=" + this.emailAuthButton + ", passwordInputField=" + this.passwordInputField + ", forgotPasswordLink=" + this.forgotPasswordLink + ", rememberMeCheckbox=" + this.rememberMeCheckbox + ", signInButton=" + this.signInButton + ", otherOptionsButton=" + this.otherOptionsButton + ", toolbar=" + this.toolbar + ", analytics=" + this.analytics + ")";
    }
}
