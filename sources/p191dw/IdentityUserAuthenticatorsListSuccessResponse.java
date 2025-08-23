package p191dw;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p251fw.IdentityOtherOptionsButton;
import p251fw.IdentityToolbar;
import p251fw.LoginAnalyticsImpressionEvent;
import p251fw.LoginAnalyticsInteractionEvent;

/* compiled from: IdentityUserAuthenticatorsListSuccessResponse.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001:\u0004#\u001b\u001f!BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0012R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u0012R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b \u0010'R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b\u001e\u0010*R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b\u001b\u0010-¨\u0006."}, m122960d2 = {"Ldw/w4;", "Lma/m0;", "", "__typename", "heading", "description", "", "Ldw/w4$a;", "analytics", "Ldw/w4$d;", "toolbar", "Ldw/w4$c;", "sendCodeButton", "Ldw/w4$b;", "otherOptionsButton", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ldw/w4$d;Ldw/w4$c;Ldw/w4$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "g", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "b", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "h", "Ldw/w4$d;", "()Ldw/w4$d;", "i", "Ldw/w4$c;", "()Ldw/w4$c;", "j", "Ldw/w4$b;", "()Ldw/w4$b;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dw.w4, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class IdentityUserAuthenticatorsListSuccessResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String description;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<Analytic> analytics;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Toolbar toolbar;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final SendCodeButton sendCodeButton;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final OtherOptionsButton otherOptionsButton;

    /* compiled from: IdentityUserAuthenticatorsListSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ldw/w4$a;", "", "", "__typename", "Lfw/t7;", "loginAnalyticsImpressionEvent", "Lfw/v7;", "loginAnalyticsInteractionEvent", "<init>", "(Ljava/lang/String;Lfw/t7;Lfw/v7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lfw/t7;", "()Lfw/t7;", "Lfw/v7;", "()Lfw/v7;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.w4$a, reason: from toString */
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

    /* compiled from: IdentityUserAuthenticatorsListSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/w4$b;", "", "", "__typename", "Lfw/m4;", "identityOtherOptionsButton", "<init>", "(Ljava/lang/String;Lfw/m4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/m4;", "()Lfw/m4;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.w4$b, reason: from toString */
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

    /* compiled from: IdentityUserAuthenticatorsListSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/w4$c;", "", "", "__typename", "Ldw/c3;", "identityPrimaryButton", "<init>", "(Ljava/lang/String;Ldw/c3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldw/c3;", "()Ldw/c3;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.w4$c, reason: from toString */
    public static final /* data */ class SendCodeButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityPrimaryButton identityPrimaryButton;

        public SendCodeButton(@NotNull String __typename, @NotNull IdentityPrimaryButton identityPrimaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identityPrimaryButton, "identityPrimaryButton");
            this.__typename = __typename;
            this.identityPrimaryButton = identityPrimaryButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityPrimaryButton getIdentityPrimaryButton() {
            return this.identityPrimaryButton;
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
            return Intrinsics.m123810e(this.__typename, sendCodeButton.__typename) && Intrinsics.m123810e(this.identityPrimaryButton, sendCodeButton.identityPrimaryButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identityPrimaryButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "SendCodeButton(__typename=" + this.__typename + ", identityPrimaryButton=" + this.identityPrimaryButton + ")";
        }
    }

    /* compiled from: IdentityUserAuthenticatorsListSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/w4$d;", "", "", "__typename", "Lfw/x6;", "identityToolbar", "<init>", "(Ljava/lang/String;Lfw/x6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/x6;", "()Lfw/x6;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.w4$d, reason: from toString */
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

    public IdentityUserAuthenticatorsListSuccessResponse(@NotNull String __typename, String str, String str2, List<Analytic> list, Toolbar toolbar, SendCodeButton sendCodeButton, OtherOptionsButton otherOptionsButton) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.heading = str;
        this.description = str2;
        this.analytics = list;
        this.toolbar = toolbar;
        this.sendCodeButton = sendCodeButton;
        this.otherOptionsButton = otherOptionsButton;
    }

    /* renamed from: a */
    public final List<Analytic> m69194a() {
        return this.analytics;
    }

    /* renamed from: b, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: c, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: d, reason: from getter */
    public final OtherOptionsButton getOtherOptionsButton() {
        return this.otherOptionsButton;
    }

    /* renamed from: e, reason: from getter */
    public final SendCodeButton getSendCodeButton() {
        return this.sendCodeButton;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityUserAuthenticatorsListSuccessResponse)) {
            return false;
        }
        IdentityUserAuthenticatorsListSuccessResponse identityUserAuthenticatorsListSuccessResponse = (IdentityUserAuthenticatorsListSuccessResponse) other;
        return Intrinsics.m123810e(this.__typename, identityUserAuthenticatorsListSuccessResponse.__typename) && Intrinsics.m123810e(this.heading, identityUserAuthenticatorsListSuccessResponse.heading) && Intrinsics.m123810e(this.description, identityUserAuthenticatorsListSuccessResponse.description) && Intrinsics.m123810e(this.analytics, identityUserAuthenticatorsListSuccessResponse.analytics) && Intrinsics.m123810e(this.toolbar, identityUserAuthenticatorsListSuccessResponse.toolbar) && Intrinsics.m123810e(this.sendCodeButton, identityUserAuthenticatorsListSuccessResponse.sendCodeButton) && Intrinsics.m123810e(this.otherOptionsButton, identityUserAuthenticatorsListSuccessResponse.otherOptionsButton);
    }

    /* renamed from: f, reason: from getter */
    public final Toolbar getToolbar() {
        return this.toolbar;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        String str = this.heading;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Analytic> list = this.analytics;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Toolbar toolbar = this.toolbar;
        int iHashCode5 = (iHashCode4 + (toolbar == null ? 0 : toolbar.hashCode())) * 31;
        SendCodeButton sendCodeButton = this.sendCodeButton;
        int iHashCode6 = (iHashCode5 + (sendCodeButton == null ? 0 : sendCodeButton.hashCode())) * 31;
        OtherOptionsButton otherOptionsButton = this.otherOptionsButton;
        return iHashCode6 + (otherOptionsButton != null ? otherOptionsButton.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "IdentityUserAuthenticatorsListSuccessResponse(__typename=" + this.__typename + ", heading=" + this.heading + ", description=" + this.description + ", analytics=" + this.analytics + ", toolbar=" + this.toolbar + ", sendCodeButton=" + this.sendCodeButton + ", otherOptionsButton=" + this.otherOptionsButton + ")";
    }
}
