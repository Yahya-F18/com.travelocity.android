package p191dw;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p251fw.IdentitySpannableTextField;
import p251fw.LoginAnalyticsImpressionEvent;
import p251fw.LoginAnalyticsInteractionEvent;
import p251fw.LoginPhoneNumberField;
import p251fw.LoginPrimaryButton;
import p251fw.LoginTertiaryButton;

/* compiled from: IdentityAddPhoneFormSuccessResponse.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001:\u0006-!\"6\u001f0Bg\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0016R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b\u001f\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b*\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b/\u0010 \u001a\u0004\b0\u0010\u0016R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b%\u00103R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107¨\u00068"}, m122960d2 = {"Ldw/f0;", "Lma/m0;", "", "heading", "description", "Ldw/f0$c;", "phoneNumberField", "Ldw/f0$e;", "sendCodeButton", "Ldw/f0$f;", "skipNowButton", "Ldw/f0$b;", "deletePhoneNumberButton", "addPhoneFormContext", "Ldw/f0$d;", "privacyStatement", "", "Ldw/f0$a;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ldw/f0$c;Ldw/f0$e;Ldw/f0$f;Ldw/f0$b;Ljava/lang/String;Ldw/f0$d;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "Ldw/f0$c;", "()Ldw/f0$c;", "g", "Ldw/f0$e;", "h", "()Ldw/f0$e;", "Ldw/f0$f;", "i", "()Ldw/f0$f;", "Ldw/f0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ldw/f0$b;", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "k", "Ldw/f0$d;", "()Ldw/f0$d;", "l", "Ljava/util/List;", "b", "()Ljava/util/List;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dw.f0, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class IdentityAddPhoneFormSuccessResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String description;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final PhoneNumberField phoneNumberField;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final SendCodeButton sendCodeButton;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final SkipNowButton skipNowButton;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final DeletePhoneNumberButton deletePhoneNumberButton;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String addPhoneFormContext;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final PrivacyStatement privacyStatement;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final List<Analytic> analytics;

    /* compiled from: IdentityAddPhoneFormSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ldw/f0$a;", "", "", "__typename", "Lfw/t7;", "loginAnalyticsImpressionEvent", "Lfw/v7;", "loginAnalyticsInteractionEvent", "<init>", "(Ljava/lang/String;Lfw/t7;Lfw/v7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lfw/t7;", "()Lfw/t7;", "Lfw/v7;", "()Lfw/v7;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.f0$a, reason: from toString */
    public static final /* data */ class Analytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final LoginAnalyticsImpressionEvent loginAnalyticsImpressionEvent;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent;

        public Analytic(@NotNull String __typename, LoginAnalyticsImpressionEvent loginAnalyticsImpressionEvent, LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.loginAnalyticsImpressionEvent = loginAnalyticsImpressionEvent;
            this.loginAnalyticsInteractionEvent = loginAnalyticsInteractionEvent;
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
            return Intrinsics.m123810e(this.__typename, analytic.__typename) && Intrinsics.m123810e(this.loginAnalyticsImpressionEvent, analytic.loginAnalyticsImpressionEvent) && Intrinsics.m123810e(this.loginAnalyticsInteractionEvent, analytic.loginAnalyticsInteractionEvent);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            LoginAnalyticsImpressionEvent loginAnalyticsImpressionEvent = this.loginAnalyticsImpressionEvent;
            int iHashCode2 = (iHashCode + (loginAnalyticsImpressionEvent == null ? 0 : loginAnalyticsImpressionEvent.hashCode())) * 31;
            LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent = this.loginAnalyticsInteractionEvent;
            return iHashCode2 + (loginAnalyticsInteractionEvent != null ? loginAnalyticsInteractionEvent.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Analytic(__typename=" + this.__typename + ", loginAnalyticsImpressionEvent=" + this.loginAnalyticsImpressionEvent + ", loginAnalyticsInteractionEvent=" + this.loginAnalyticsInteractionEvent + ")";
        }
    }

    /* compiled from: IdentityAddPhoneFormSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/f0$b;", "", "", "__typename", "Lfw/j;", "deletePhoneNumberButton", "<init>", "(Ljava/lang/String;Lfw/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/j;", "()Lfw/j;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.f0$b, reason: from toString */
    public static final /* data */ class DeletePhoneNumberButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p251fw.DeletePhoneNumberButton deletePhoneNumberButton;

        public DeletePhoneNumberButton(@NotNull String __typename, @NotNull p251fw.DeletePhoneNumberButton deletePhoneNumberButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(deletePhoneNumberButton, "deletePhoneNumberButton");
            this.__typename = __typename;
            this.deletePhoneNumberButton = deletePhoneNumberButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p251fw.DeletePhoneNumberButton getDeletePhoneNumberButton() {
            return this.deletePhoneNumberButton;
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
            if (!(other instanceof DeletePhoneNumberButton)) {
                return false;
            }
            DeletePhoneNumberButton deletePhoneNumberButton = (DeletePhoneNumberButton) other;
            return Intrinsics.m123810e(this.__typename, deletePhoneNumberButton.__typename) && Intrinsics.m123810e(this.deletePhoneNumberButton, deletePhoneNumberButton.deletePhoneNumberButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.deletePhoneNumberButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "DeletePhoneNumberButton(__typename=" + this.__typename + ", deletePhoneNumberButton=" + this.deletePhoneNumberButton + ")";
        }
    }

    /* compiled from: IdentityAddPhoneFormSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/f0$c;", "", "", "__typename", "Lfw/w8;", "loginPhoneNumberField", "<init>", "(Ljava/lang/String;Lfw/w8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/w8;", "()Lfw/w8;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.f0$c, reason: from toString */
    public static final /* data */ class PhoneNumberField {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LoginPhoneNumberField loginPhoneNumberField;

        public PhoneNumberField(@NotNull String __typename, @NotNull LoginPhoneNumberField loginPhoneNumberField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(loginPhoneNumberField, "loginPhoneNumberField");
            this.__typename = __typename;
            this.loginPhoneNumberField = loginPhoneNumberField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LoginPhoneNumberField getLoginPhoneNumberField() {
            return this.loginPhoneNumberField;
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
            if (!(other instanceof PhoneNumberField)) {
                return false;
            }
            PhoneNumberField phoneNumberField = (PhoneNumberField) other;
            return Intrinsics.m123810e(this.__typename, phoneNumberField.__typename) && Intrinsics.m123810e(this.loginPhoneNumberField, phoneNumberField.loginPhoneNumberField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.loginPhoneNumberField.hashCode();
        }

        @NotNull
        public String toString() {
            return "PhoneNumberField(__typename=" + this.__typename + ", loginPhoneNumberField=" + this.loginPhoneNumberField + ")";
        }
    }

    /* compiled from: IdentityAddPhoneFormSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/f0$d;", "", "", "__typename", "Lfw/e6;", "identitySpannableTextField", "<init>", "(Ljava/lang/String;Lfw/e6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/e6;", "()Lfw/e6;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.f0$d, reason: from toString */
    public static final /* data */ class PrivacyStatement {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentitySpannableTextField identitySpannableTextField;

        public PrivacyStatement(@NotNull String __typename, @NotNull IdentitySpannableTextField identitySpannableTextField) {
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
            if (!(other instanceof PrivacyStatement)) {
                return false;
            }
            PrivacyStatement privacyStatement = (PrivacyStatement) other;
            return Intrinsics.m123810e(this.__typename, privacyStatement.__typename) && Intrinsics.m123810e(this.identitySpannableTextField, privacyStatement.identitySpannableTextField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identitySpannableTextField.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrivacyStatement(__typename=" + this.__typename + ", identitySpannableTextField=" + this.identitySpannableTextField + ")";
        }
    }

    /* compiled from: IdentityAddPhoneFormSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/f0$e;", "", "", "__typename", "Lfw/a9;", "loginPrimaryButton", "<init>", "(Ljava/lang/String;Lfw/a9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/a9;", "()Lfw/a9;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.f0$e, reason: from toString */
    public static final /* data */ class SendCodeButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LoginPrimaryButton loginPrimaryButton;

        public SendCodeButton(@NotNull String __typename, @NotNull LoginPrimaryButton loginPrimaryButton) {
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
            if (!(other instanceof SendCodeButton)) {
                return false;
            }
            SendCodeButton sendCodeButton = (SendCodeButton) other;
            return Intrinsics.m123810e(this.__typename, sendCodeButton.__typename) && Intrinsics.m123810e(this.loginPrimaryButton, sendCodeButton.loginPrimaryButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.loginPrimaryButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "SendCodeButton(__typename=" + this.__typename + ", loginPrimaryButton=" + this.loginPrimaryButton + ")";
        }
    }

    /* compiled from: IdentityAddPhoneFormSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/f0$f;", "", "", "__typename", "Lfw/g9;", "loginTertiaryButton", "<init>", "(Ljava/lang/String;Lfw/g9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/g9;", "()Lfw/g9;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.f0$f, reason: from toString */
    public static final /* data */ class SkipNowButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LoginTertiaryButton loginTertiaryButton;

        public SkipNowButton(@NotNull String __typename, @NotNull LoginTertiaryButton loginTertiaryButton) {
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
            if (!(other instanceof SkipNowButton)) {
                return false;
            }
            SkipNowButton skipNowButton = (SkipNowButton) other;
            return Intrinsics.m123810e(this.__typename, skipNowButton.__typename) && Intrinsics.m123810e(this.loginTertiaryButton, skipNowButton.loginTertiaryButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.loginTertiaryButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "SkipNowButton(__typename=" + this.__typename + ", loginTertiaryButton=" + this.loginTertiaryButton + ")";
        }
    }

    public IdentityAddPhoneFormSuccessResponse(String str, String str2, PhoneNumberField phoneNumberField, SendCodeButton sendCodeButton, SkipNowButton skipNowButton, DeletePhoneNumberButton deletePhoneNumberButton, String str3, PrivacyStatement privacyStatement, List<Analytic> list) {
        this.heading = str;
        this.description = str2;
        this.phoneNumberField = phoneNumberField;
        this.sendCodeButton = sendCodeButton;
        this.skipNowButton = skipNowButton;
        this.deletePhoneNumberButton = deletePhoneNumberButton;
        this.addPhoneFormContext = str3;
        this.privacyStatement = privacyStatement;
        this.analytics = list;
    }

    /* renamed from: a, reason: from getter */
    public final String getAddPhoneFormContext() {
        return this.addPhoneFormContext;
    }

    /* renamed from: b */
    public final List<Analytic> m68461b() {
        return this.analytics;
    }

    /* renamed from: c, reason: from getter */
    public final DeletePhoneNumberButton getDeletePhoneNumberButton() {
        return this.deletePhoneNumberButton;
    }

    /* renamed from: d, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: e, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityAddPhoneFormSuccessResponse)) {
            return false;
        }
        IdentityAddPhoneFormSuccessResponse identityAddPhoneFormSuccessResponse = (IdentityAddPhoneFormSuccessResponse) other;
        return Intrinsics.m123810e(this.heading, identityAddPhoneFormSuccessResponse.heading) && Intrinsics.m123810e(this.description, identityAddPhoneFormSuccessResponse.description) && Intrinsics.m123810e(this.phoneNumberField, identityAddPhoneFormSuccessResponse.phoneNumberField) && Intrinsics.m123810e(this.sendCodeButton, identityAddPhoneFormSuccessResponse.sendCodeButton) && Intrinsics.m123810e(this.skipNowButton, identityAddPhoneFormSuccessResponse.skipNowButton) && Intrinsics.m123810e(this.deletePhoneNumberButton, identityAddPhoneFormSuccessResponse.deletePhoneNumberButton) && Intrinsics.m123810e(this.addPhoneFormContext, identityAddPhoneFormSuccessResponse.addPhoneFormContext) && Intrinsics.m123810e(this.privacyStatement, identityAddPhoneFormSuccessResponse.privacyStatement) && Intrinsics.m123810e(this.analytics, identityAddPhoneFormSuccessResponse.analytics);
    }

    /* renamed from: f, reason: from getter */
    public final PhoneNumberField getPhoneNumberField() {
        return this.phoneNumberField;
    }

    /* renamed from: g, reason: from getter */
    public final PrivacyStatement getPrivacyStatement() {
        return this.privacyStatement;
    }

    /* renamed from: h, reason: from getter */
    public final SendCodeButton getSendCodeButton() {
        return this.sendCodeButton;
    }

    public int hashCode() {
        String str = this.heading;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.description;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        PhoneNumberField phoneNumberField = this.phoneNumberField;
        int iHashCode3 = (iHashCode2 + (phoneNumberField == null ? 0 : phoneNumberField.hashCode())) * 31;
        SendCodeButton sendCodeButton = this.sendCodeButton;
        int iHashCode4 = (iHashCode3 + (sendCodeButton == null ? 0 : sendCodeButton.hashCode())) * 31;
        SkipNowButton skipNowButton = this.skipNowButton;
        int iHashCode5 = (iHashCode4 + (skipNowButton == null ? 0 : skipNowButton.hashCode())) * 31;
        DeletePhoneNumberButton deletePhoneNumberButton = this.deletePhoneNumberButton;
        int iHashCode6 = (iHashCode5 + (deletePhoneNumberButton == null ? 0 : deletePhoneNumberButton.hashCode())) * 31;
        String str3 = this.addPhoneFormContext;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        PrivacyStatement privacyStatement = this.privacyStatement;
        int iHashCode8 = (iHashCode7 + (privacyStatement == null ? 0 : privacyStatement.hashCode())) * 31;
        List<Analytic> list = this.analytics;
        return iHashCode8 + (list != null ? list.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final SkipNowButton getSkipNowButton() {
        return this.skipNowButton;
    }

    @NotNull
    public String toString() {
        return "IdentityAddPhoneFormSuccessResponse(heading=" + this.heading + ", description=" + this.description + ", phoneNumberField=" + this.phoneNumberField + ", sendCodeButton=" + this.sendCodeButton + ", skipNowButton=" + this.skipNowButton + ", deletePhoneNumberButton=" + this.deletePhoneNumberButton + ", addPhoneFormContext=" + this.addPhoneFormContext + ", privacyStatement=" + this.privacyStatement + ", analytics=" + this.analytics + ")";
    }
}
