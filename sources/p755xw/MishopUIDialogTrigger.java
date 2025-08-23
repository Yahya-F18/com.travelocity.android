package p755xw;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: MishopUIDialogTrigger.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001:\b\u0018\u001c \"\u001a\u0016\u001e$B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006%"}, m122960d2 = {"Lxw/a0;", "Lma/m0;", "", "__typename", "Lxw/a0$e;", "onMishopUIDialogAutoOpenTrigger", "Lxw/a0$f;", "onMishopUIDialogLinkTrigger", "Lxw/a0$g;", "onMishopUIDialogPriceLockupTrigger", "<init>", "(Ljava/lang/String;Lxw/a0$e;Lxw/a0$f;Lxw/a0$g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lxw/a0$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lxw/a0$e;", PhoneLaunchActivity.TAG, "Lxw/a0$f;", "b", "()Lxw/a0$f;", "g", "Lxw/a0$g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lxw/a0$g;", "h", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xw.a0, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class MishopUIDialogTrigger implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final OnMishopUIDialogAutoOpenTrigger onMishopUIDialogAutoOpenTrigger;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final OnMishopUIDialogLinkTrigger onMishopUIDialogLinkTrigger;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final OnMishopUIDialogPriceLockupTrigger onMishopUIDialogPriceLockupTrigger;

    /* compiled from: MishopUIDialogTrigger.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxw/a0$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xw.a0$a, reason: from toString */
    public static final /* data */ class Analytics1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public Analytics1(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof Analytics1)) {
                return false;
            }
            Analytics1 analytics1 = (Analytics1) other;
            return Intrinsics.m123810e(this.__typename, analytics1.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, analytics1.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics1(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: MishopUIDialogTrigger.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxw/a0$b;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xw.a0$b, reason: from toString */
    public static final /* data */ class Analytics2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public Analytics2(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof Analytics2)) {
                return false;
            }
            Analytics2 analytics2 = (Analytics2) other;
            return Intrinsics.m123810e(this.__typename, analytics2.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, analytics2.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics2(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: MishopUIDialogTrigger.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxw/a0$c;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xw.a0$c, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public Analytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, analytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: MishopUIDialogTrigger.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxw/a0$d;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xw.a0$d, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public Icon(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final com.bex.graphqlmodels.egds.fragment.Icon getIcon() {
            return this.icon;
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
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.m123810e(this.__typename, icon.__typename) && Intrinsics.m123810e(this.icon, icon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: MishopUIDialogTrigger.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lxw/a0$e;", "", "Lxw/a0$c;", "analytics", "", "dialogName", "<init>", "(Lxw/a0$c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxw/a0$c;", "()Lxw/a0$c;", "b", "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xw.a0$e, reason: from toString */
    public static final /* data */ class OnMishopUIDialogAutoOpenTrigger {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Analytics analytics;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String dialogName;

        public OnMishopUIDialogAutoOpenTrigger(@NotNull Analytics analytics, @NotNull String dialogName) {
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            Intrinsics.checkNotNullParameter(dialogName, "dialogName");
            this.analytics = analytics;
            this.dialogName = dialogName;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Analytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getDialogName() {
            return this.dialogName;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnMishopUIDialogAutoOpenTrigger)) {
                return false;
            }
            OnMishopUIDialogAutoOpenTrigger onMishopUIDialogAutoOpenTrigger = (OnMishopUIDialogAutoOpenTrigger) other;
            return Intrinsics.m123810e(this.analytics, onMishopUIDialogAutoOpenTrigger.analytics) && Intrinsics.m123810e(this.dialogName, onMishopUIDialogAutoOpenTrigger.dialogName);
        }

        public int hashCode() {
            return (this.analytics.hashCode() * 31) + this.dialogName.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnMishopUIDialogAutoOpenTrigger(analytics=" + this.analytics + ", dialogName=" + this.dialogName + ")";
        }
    }

    /* compiled from: MishopUIDialogTrigger.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001c\u0010\f¨\u0006\u001d"}, m122960d2 = {"Lxw/a0$f;", "", "Lxw/a0$a;", "analytics", "", "dialogName", "Lxw/a0$d;", IconElement.JSON_PROPERTY_ICON, PillElement.JSON_PROPERTY_LABEL, "<init>", "(Lxw/a0$a;Ljava/lang/String;Lxw/a0$d;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxw/a0$a;", "()Lxw/a0$a;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lxw/a0$d;", "()Lxw/a0$d;", "d", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xw.a0$f, reason: from toString */
    public static final /* data */ class OnMishopUIDialogLinkTrigger {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Analytics1 analytics;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String dialogName;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Icon icon;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String label;

        public OnMishopUIDialogLinkTrigger(@NotNull Analytics1 analytics, @NotNull String dialogName, Icon icon, @NotNull String label) {
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            Intrinsics.checkNotNullParameter(dialogName, "dialogName");
            Intrinsics.checkNotNullParameter(label, "label");
            this.analytics = analytics;
            this.dialogName = dialogName;
            this.icon = icon;
            this.label = label;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Analytics1 getAnalytics() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getDialogName() {
            return this.dialogName;
        }

        /* renamed from: c, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnMishopUIDialogLinkTrigger)) {
                return false;
            }
            OnMishopUIDialogLinkTrigger onMishopUIDialogLinkTrigger = (OnMishopUIDialogLinkTrigger) other;
            return Intrinsics.m123810e(this.analytics, onMishopUIDialogLinkTrigger.analytics) && Intrinsics.m123810e(this.dialogName, onMishopUIDialogLinkTrigger.dialogName) && Intrinsics.m123810e(this.icon, onMishopUIDialogLinkTrigger.icon) && Intrinsics.m123810e(this.label, onMishopUIDialogLinkTrigger.label);
        }

        public int hashCode() {
            int iHashCode = ((this.analytics.hashCode() * 31) + this.dialogName.hashCode()) * 31;
            Icon icon = this.icon;
            return ((iHashCode + (icon == null ? 0 : icon.hashCode())) * 31) + this.label.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnMishopUIDialogLinkTrigger(analytics=" + this.analytics + ", dialogName=" + this.dialogName + ", icon=" + this.icon + ", label=" + this.label + ")";
        }
    }

    /* compiled from: MishopUIDialogTrigger.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lxw/a0$g;", "", "Lxw/a0$b;", "analytics", "", "dialogName", "Lxw/a0$h;", "priceLockup", "<init>", "(Lxw/a0$b;Ljava/lang/String;Lxw/a0$h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxw/a0$b;", "()Lxw/a0$b;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lxw/a0$h;", "()Lxw/a0$h;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xw.a0$g, reason: from toString */
    public static final /* data */ class OnMishopUIDialogPriceLockupTrigger {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Analytics2 analytics;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String dialogName;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final PriceLockup priceLockup;

        public OnMishopUIDialogPriceLockupTrigger(@NotNull Analytics2 analytics, @NotNull String dialogName, PriceLockup priceLockup) {
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            Intrinsics.checkNotNullParameter(dialogName, "dialogName");
            this.analytics = analytics;
            this.dialogName = dialogName;
            this.priceLockup = priceLockup;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Analytics2 getAnalytics() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getDialogName() {
            return this.dialogName;
        }

        /* renamed from: c, reason: from getter */
        public final PriceLockup getPriceLockup() {
            return this.priceLockup;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnMishopUIDialogPriceLockupTrigger)) {
                return false;
            }
            OnMishopUIDialogPriceLockupTrigger onMishopUIDialogPriceLockupTrigger = (OnMishopUIDialogPriceLockupTrigger) other;
            return Intrinsics.m123810e(this.analytics, onMishopUIDialogPriceLockupTrigger.analytics) && Intrinsics.m123810e(this.dialogName, onMishopUIDialogPriceLockupTrigger.dialogName) && Intrinsics.m123810e(this.priceLockup, onMishopUIDialogPriceLockupTrigger.priceLockup);
        }

        public int hashCode() {
            int iHashCode = ((this.analytics.hashCode() * 31) + this.dialogName.hashCode()) * 31;
            PriceLockup priceLockup = this.priceLockup;
            return iHashCode + (priceLockup == null ? 0 : priceLockup.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnMishopUIDialogPriceLockupTrigger(analytics=" + this.analytics + ", dialogName=" + this.dialogName + ", priceLockup=" + this.priceLockup + ")";
        }
    }

    /* compiled from: MishopUIDialogTrigger.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lxw/a0$h;", "", "", "accessiblePrice", "accessibleStrikeThroughDialogTrigger", "strikeThroughPrice", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xw.a0$h, reason: from toString */
    public static final /* data */ class PriceLockup {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String accessiblePrice;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String accessibleStrikeThroughDialogTrigger;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String strikeThroughPrice;

        public PriceLockup(@NotNull String accessiblePrice, @NotNull String accessibleStrikeThroughDialogTrigger, @NotNull String strikeThroughPrice) {
            Intrinsics.checkNotNullParameter(accessiblePrice, "accessiblePrice");
            Intrinsics.checkNotNullParameter(accessibleStrikeThroughDialogTrigger, "accessibleStrikeThroughDialogTrigger");
            Intrinsics.checkNotNullParameter(strikeThroughPrice, "strikeThroughPrice");
            this.accessiblePrice = accessiblePrice;
            this.accessibleStrikeThroughDialogTrigger = accessibleStrikeThroughDialogTrigger;
            this.strikeThroughPrice = strikeThroughPrice;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getAccessiblePrice() {
            return this.accessiblePrice;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getAccessibleStrikeThroughDialogTrigger() {
            return this.accessibleStrikeThroughDialogTrigger;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getStrikeThroughPrice() {
            return this.strikeThroughPrice;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PriceLockup)) {
                return false;
            }
            PriceLockup priceLockup = (PriceLockup) other;
            return Intrinsics.m123810e(this.accessiblePrice, priceLockup.accessiblePrice) && Intrinsics.m123810e(this.accessibleStrikeThroughDialogTrigger, priceLockup.accessibleStrikeThroughDialogTrigger) && Intrinsics.m123810e(this.strikeThroughPrice, priceLockup.strikeThroughPrice);
        }

        public int hashCode() {
            return (((this.accessiblePrice.hashCode() * 31) + this.accessibleStrikeThroughDialogTrigger.hashCode()) * 31) + this.strikeThroughPrice.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceLockup(accessiblePrice=" + this.accessiblePrice + ", accessibleStrikeThroughDialogTrigger=" + this.accessibleStrikeThroughDialogTrigger + ", strikeThroughPrice=" + this.strikeThroughPrice + ")";
        }
    }

    public MishopUIDialogTrigger(@NotNull String __typename, OnMishopUIDialogAutoOpenTrigger onMishopUIDialogAutoOpenTrigger, OnMishopUIDialogLinkTrigger onMishopUIDialogLinkTrigger, OnMishopUIDialogPriceLockupTrigger onMishopUIDialogPriceLockupTrigger) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.onMishopUIDialogAutoOpenTrigger = onMishopUIDialogAutoOpenTrigger;
        this.onMishopUIDialogLinkTrigger = onMishopUIDialogLinkTrigger;
        this.onMishopUIDialogPriceLockupTrigger = onMishopUIDialogPriceLockupTrigger;
    }

    /* renamed from: a, reason: from getter */
    public final OnMishopUIDialogAutoOpenTrigger getOnMishopUIDialogAutoOpenTrigger() {
        return this.onMishopUIDialogAutoOpenTrigger;
    }

    /* renamed from: b, reason: from getter */
    public final OnMishopUIDialogLinkTrigger getOnMishopUIDialogLinkTrigger() {
        return this.onMishopUIDialogLinkTrigger;
    }

    /* renamed from: c, reason: from getter */
    public final OnMishopUIDialogPriceLockupTrigger getOnMishopUIDialogPriceLockupTrigger() {
        return this.onMishopUIDialogPriceLockupTrigger;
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
        if (!(other instanceof MishopUIDialogTrigger)) {
            return false;
        }
        MishopUIDialogTrigger mishopUIDialogTrigger = (MishopUIDialogTrigger) other;
        return Intrinsics.m123810e(this.__typename, mishopUIDialogTrigger.__typename) && Intrinsics.m123810e(this.onMishopUIDialogAutoOpenTrigger, mishopUIDialogTrigger.onMishopUIDialogAutoOpenTrigger) && Intrinsics.m123810e(this.onMishopUIDialogLinkTrigger, mishopUIDialogTrigger.onMishopUIDialogLinkTrigger) && Intrinsics.m123810e(this.onMishopUIDialogPriceLockupTrigger, mishopUIDialogTrigger.onMishopUIDialogPriceLockupTrigger);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        OnMishopUIDialogAutoOpenTrigger onMishopUIDialogAutoOpenTrigger = this.onMishopUIDialogAutoOpenTrigger;
        int iHashCode2 = (iHashCode + (onMishopUIDialogAutoOpenTrigger == null ? 0 : onMishopUIDialogAutoOpenTrigger.hashCode())) * 31;
        OnMishopUIDialogLinkTrigger onMishopUIDialogLinkTrigger = this.onMishopUIDialogLinkTrigger;
        int iHashCode3 = (iHashCode2 + (onMishopUIDialogLinkTrigger == null ? 0 : onMishopUIDialogLinkTrigger.hashCode())) * 31;
        OnMishopUIDialogPriceLockupTrigger onMishopUIDialogPriceLockupTrigger = this.onMishopUIDialogPriceLockupTrigger;
        return iHashCode3 + (onMishopUIDialogPriceLockupTrigger != null ? onMishopUIDialogPriceLockupTrigger.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MishopUIDialogTrigger(__typename=" + this.__typename + ", onMishopUIDialogAutoOpenTrigger=" + this.onMishopUIDialogAutoOpenTrigger + ", onMishopUIDialogLinkTrigger=" + this.onMishopUIDialogLinkTrigger + ", onMishopUIDialogPriceLockupTrigger=" + this.onMishopUIDialogPriceLockupTrigger + ")";
    }
}
