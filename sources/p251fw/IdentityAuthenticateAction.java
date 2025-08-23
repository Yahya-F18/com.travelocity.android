package p251fw;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: IdentityAuthenticateAction.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u001a\u001dB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001b¨\u0006\u001e"}, m122960d2 = {"Lfw/z0;", "Lma/m0;", "", "__typename", "", "Lfw/z0$b;", "interactionAnalytics", "Lfw/z0$a;", "accountTakeOverWidgets", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Ljava/util/List;", "b", "()Ljava/util/List;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fw.z0, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class IdentityAuthenticateAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<InteractionAnalytic> interactionAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<AccountTakeOverWidget> accountTakeOverWidgets;

    /* compiled from: IdentityAuthenticateAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfw/z0$a;", "", "", "__typename", "Lfw/s0;", "identityAccountTakeOverWidgetAction", "<init>", "(Ljava/lang/String;Lfw/s0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/s0;", "()Lfw/s0;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fw.z0$a, reason: from toString */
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

    /* compiled from: IdentityAuthenticateAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfw/z0$b;", "", "", "__typename", "Lfw/v7;", "loginAnalyticsInteractionEvent", "<init>", "(Ljava/lang/String;Lfw/v7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/v7;", "()Lfw/v7;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fw.z0$b, reason: from toString */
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

    public IdentityAuthenticateAction(@NotNull String __typename, List<InteractionAnalytic> list, List<AccountTakeOverWidget> list2) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.interactionAnalytics = list;
        this.accountTakeOverWidgets = list2;
    }

    /* renamed from: a */
    public final List<AccountTakeOverWidget> m84600a() {
        return this.accountTakeOverWidgets;
    }

    /* renamed from: b */
    public final List<InteractionAnalytic> m84601b() {
        return this.interactionAnalytics;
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
        if (!(other instanceof IdentityAuthenticateAction)) {
            return false;
        }
        IdentityAuthenticateAction identityAuthenticateAction = (IdentityAuthenticateAction) other;
        return Intrinsics.m123810e(this.__typename, identityAuthenticateAction.__typename) && Intrinsics.m123810e(this.interactionAnalytics, identityAuthenticateAction.interactionAnalytics) && Intrinsics.m123810e(this.accountTakeOverWidgets, identityAuthenticateAction.accountTakeOverWidgets);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        List<InteractionAnalytic> list = this.interactionAnalytics;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<AccountTakeOverWidget> list2 = this.accountTakeOverWidgets;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "IdentityAuthenticateAction(__typename=" + this.__typename + ", interactionAnalytics=" + this.interactionAnalytics + ", accountTakeOverWidgets=" + this.accountTakeOverWidgets + ")";
    }
}
