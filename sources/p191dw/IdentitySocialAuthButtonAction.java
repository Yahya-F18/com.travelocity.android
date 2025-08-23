package p191dw;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p251fw.IdentityAccountTakeOverWidgetAction;
import p251fw.LoginAnalyticsInteractionEvent;

/* compiled from: IdentitySocialAuthButtonAction.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u001c \"B_\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0011R\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b\"\u0010\u001dR\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001b\u001a\u0004\b\u001a\u0010\u001dR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b\u001e\u0010\u0011R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b%\u0010\u001f\u001a\u0004\b#\u0010\u0011R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b!\u0010(¨\u0006)"}, m122960d2 = {"Ldw/j4;", "Lma/m0;", "", "Ldw/j4$a;", "accountTakeOverWidgets", "", "context", "inputIds", "Ldw/j4$b;", "interactionAnalytics", "nonce", "retrieveAtoLayout", "Ldw/j4$c;", "preAction", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ldw/j4$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "h", "i", "j", "Ldw/j4$c;", "()Ldw/j4$c;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dw.j4, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class IdentitySocialAuthButtonAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<AccountTakeOverWidget> accountTakeOverWidgets;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String context;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<String> inputIds;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<InteractionAnalytic> interactionAnalytics;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String nonce;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String retrieveAtoLayout;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final PreAction preAction;

    /* compiled from: IdentitySocialAuthButtonAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/j4$a;", "", "", "__typename", "Lfw/s0;", "identityAccountTakeOverWidgetAction", "<init>", "(Ljava/lang/String;Lfw/s0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/s0;", "()Lfw/s0;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.j4$a, reason: from toString */
    public static final /* data */ class AccountTakeOverWidget {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityAccountTakeOverWidgetAction identityAccountTakeOverWidgetAction;

        public AccountTakeOverWidget(@NotNull String __typename, @NotNull IdentityAccountTakeOverWidgetAction identityAccountTakeOverWidgetAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identityAccountTakeOverWidgetAction, "identityAccountTakeOverWidgetAction");
            this.__typename = __typename;
            this.identityAccountTakeOverWidgetAction = identityAccountTakeOverWidgetAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityAccountTakeOverWidgetAction getIdentityAccountTakeOverWidgetAction() {
            return this.identityAccountTakeOverWidgetAction;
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
            if (!(other instanceof AccountTakeOverWidget)) {
                return false;
            }
            AccountTakeOverWidget accountTakeOverWidget = (AccountTakeOverWidget) other;
            return Intrinsics.m123810e(this.__typename, accountTakeOverWidget.__typename) && Intrinsics.m123810e(this.identityAccountTakeOverWidgetAction, accountTakeOverWidget.identityAccountTakeOverWidgetAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identityAccountTakeOverWidgetAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "AccountTakeOverWidget(__typename=" + this.__typename + ", identityAccountTakeOverWidgetAction=" + this.identityAccountTakeOverWidgetAction + ")";
        }
    }

    /* compiled from: IdentitySocialAuthButtonAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/j4$b;", "", "", "__typename", "Lfw/v7;", "loginAnalyticsInteractionEvent", "<init>", "(Ljava/lang/String;Lfw/v7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/v7;", "()Lfw/v7;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.j4$b, reason: from toString */
    public static final /* data */ class InteractionAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent;

        public InteractionAnalytic(@NotNull String __typename, LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.loginAnalyticsInteractionEvent = loginAnalyticsInteractionEvent;
        }

        /* renamed from: a, reason: from getter */
        public final LoginAnalyticsInteractionEvent getLoginAnalyticsInteractionEvent() {
            return this.loginAnalyticsInteractionEvent;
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
            if (!(other instanceof InteractionAnalytic)) {
                return false;
            }
            InteractionAnalytic interactionAnalytic = (InteractionAnalytic) other;
            return Intrinsics.m123810e(this.__typename, interactionAnalytic.__typename) && Intrinsics.m123810e(this.loginAnalyticsInteractionEvent, interactionAnalytic.loginAnalyticsInteractionEvent);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent = this.loginAnalyticsInteractionEvent;
            return iHashCode + (loginAnalyticsInteractionEvent == null ? 0 : loginAnalyticsInteractionEvent.hashCode());
        }

        @NotNull
        public String toString() {
            return "InteractionAnalytic(__typename=" + this.__typename + ", loginAnalyticsInteractionEvent=" + this.loginAnalyticsInteractionEvent + ")";
        }
    }

    /* compiled from: IdentitySocialAuthButtonAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/j4$c;", "", "", "__typename", "Ldw/r4;", "identitySubmitPreAction", "<init>", "(Ljava/lang/String;Ldw/r4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldw/r4;", "()Ldw/r4;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.j4$c, reason: from toString */
    public static final /* data */ class PreAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentitySubmitPreAction identitySubmitPreAction;

        public PreAction(@NotNull String __typename, @NotNull IdentitySubmitPreAction identitySubmitPreAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identitySubmitPreAction, "identitySubmitPreAction");
            this.__typename = __typename;
            this.identitySubmitPreAction = identitySubmitPreAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentitySubmitPreAction getIdentitySubmitPreAction() {
            return this.identitySubmitPreAction;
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
            if (!(other instanceof PreAction)) {
                return false;
            }
            PreAction preAction = (PreAction) other;
            return Intrinsics.m123810e(this.__typename, preAction.__typename) && Intrinsics.m123810e(this.identitySubmitPreAction, preAction.identitySubmitPreAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identitySubmitPreAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "PreAction(__typename=" + this.__typename + ", identitySubmitPreAction=" + this.identitySubmitPreAction + ")";
        }
    }

    public IdentitySocialAuthButtonAction(List<AccountTakeOverWidget> list, String str, List<String> list2, List<InteractionAnalytic> list3, String str2, String str3, PreAction preAction) {
        this.accountTakeOverWidgets = list;
        this.context = str;
        this.inputIds = list2;
        this.interactionAnalytics = list3;
        this.nonce = str2;
        this.retrieveAtoLayout = str3;
        this.preAction = preAction;
    }

    /* renamed from: a */
    public final List<AccountTakeOverWidget> m68645a() {
        return this.accountTakeOverWidgets;
    }

    /* renamed from: b, reason: from getter */
    public final String getContext() {
        return this.context;
    }

    /* renamed from: c */
    public final List<String> m68647c() {
        return this.inputIds;
    }

    /* renamed from: d */
    public final List<InteractionAnalytic> m68648d() {
        return this.interactionAnalytics;
    }

    /* renamed from: e, reason: from getter */
    public final String getNonce() {
        return this.nonce;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentitySocialAuthButtonAction)) {
            return false;
        }
        IdentitySocialAuthButtonAction identitySocialAuthButtonAction = (IdentitySocialAuthButtonAction) other;
        return Intrinsics.m123810e(this.accountTakeOverWidgets, identitySocialAuthButtonAction.accountTakeOverWidgets) && Intrinsics.m123810e(this.context, identitySocialAuthButtonAction.context) && Intrinsics.m123810e(this.inputIds, identitySocialAuthButtonAction.inputIds) && Intrinsics.m123810e(this.interactionAnalytics, identitySocialAuthButtonAction.interactionAnalytics) && Intrinsics.m123810e(this.nonce, identitySocialAuthButtonAction.nonce) && Intrinsics.m123810e(this.retrieveAtoLayout, identitySocialAuthButtonAction.retrieveAtoLayout) && Intrinsics.m123810e(this.preAction, identitySocialAuthButtonAction.preAction);
    }

    /* renamed from: f, reason: from getter */
    public final PreAction getPreAction() {
        return this.preAction;
    }

    /* renamed from: g, reason: from getter */
    public final String getRetrieveAtoLayout() {
        return this.retrieveAtoLayout;
    }

    public int hashCode() {
        List<AccountTakeOverWidget> list = this.accountTakeOverWidgets;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.context;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list2 = this.inputIds;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<InteractionAnalytic> list3 = this.interactionAnalytics;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str2 = this.nonce;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.retrieveAtoLayout;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        PreAction preAction = this.preAction;
        return iHashCode6 + (preAction != null ? preAction.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "IdentitySocialAuthButtonAction(accountTakeOverWidgets=" + this.accountTakeOverWidgets + ", context=" + this.context + ", inputIds=" + this.inputIds + ", interactionAnalytics=" + this.interactionAnalytics + ", nonce=" + this.nonce + ", retrieveAtoLayout=" + this.retrieveAtoLayout + ", preAction=" + this.preAction + ")";
    }
}
