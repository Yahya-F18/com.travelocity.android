package p813zj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: UiToolbar.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001:\u0006\u0018\u0016\u001a\u0014\u001b\bB\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, m122960d2 = {"Lzj/fd;", "Lma/m0;", "", "primary", "Lzj/fd$c;", "actions", "<init>", "(Ljava/lang/String;Lzj/fd$c;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lzj/fd$c;)Lzj/fd;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lzj/fd$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lzj/fd$c;", "b", PhoneLaunchActivity.TAG, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.fd, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class UiToolbar implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String primary;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Actions actions;

    /* compiled from: UiToolbar.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/fd$a;", "", "", "__typename", "Lzj/j8;", "shoppingSortAndFilterAction", "<init>", "(Ljava/lang/String;Lzj/j8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/j8;", "()Lzj/j8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.fd$a, reason: from toString */
    public static final /* data */ class Action1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ShoppingSortAndFilterAction shoppingSortAndFilterAction;

        public Action1(@NotNull String __typename, ShoppingSortAndFilterAction shoppingSortAndFilterAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.shoppingSortAndFilterAction = shoppingSortAndFilterAction;
        }

        /* renamed from: a, reason: from getter */
        public final ShoppingSortAndFilterAction getShoppingSortAndFilterAction() {
            return this.shoppingSortAndFilterAction;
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
            if (!(other instanceof Action1)) {
                return false;
            }
            Action1 action1 = (Action1) other;
            return Intrinsics.m123810e(this.__typename, action1.__typename) && Intrinsics.m123810e(this.shoppingSortAndFilterAction, action1.shoppingSortAndFilterAction);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            ShoppingSortAndFilterAction shoppingSortAndFilterAction = this.shoppingSortAndFilterAction;
            return iHashCode + (shoppingSortAndFilterAction == null ? 0 : shoppingSortAndFilterAction.hashCode());
        }

        @NotNull
        public String toString() {
            return "Action1(__typename=" + this.__typename + ", shoppingSortAndFilterAction=" + this.shoppingSortAndFilterAction + ")";
        }
    }

    /* compiled from: UiToolbar.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/fd$b;", "", "", "__typename", "Lzj/j8;", "shoppingSortAndFilterAction", "<init>", "(Ljava/lang/String;Lzj/j8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/j8;", "()Lzj/j8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.fd$b, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ShoppingSortAndFilterAction shoppingSortAndFilterAction;

        public Action(@NotNull String __typename, ShoppingSortAndFilterAction shoppingSortAndFilterAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.shoppingSortAndFilterAction = shoppingSortAndFilterAction;
        }

        /* renamed from: a, reason: from getter */
        public final ShoppingSortAndFilterAction getShoppingSortAndFilterAction() {
            return this.shoppingSortAndFilterAction;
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
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.shoppingSortAndFilterAction, action.shoppingSortAndFilterAction);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            ShoppingSortAndFilterAction shoppingSortAndFilterAction = this.shoppingSortAndFilterAction;
            return iHashCode + (shoppingSortAndFilterAction == null ? 0 : shoppingSortAndFilterAction.hashCode());
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", shoppingSortAndFilterAction=" + this.shoppingSortAndFilterAction + ")";
        }
    }

    /* compiled from: UiToolbar.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ,\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lzj/fd$c;", "", "Lzj/fd$e;", "primary", "", "Lzj/fd$f;", "secondaries", "<init>", "(Lzj/fd$e;Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzj/fd$e;Ljava/util/List;)Lzj/fd$c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lzj/fd$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lzj/fd$e;", "b", "Ljava/util/List;", "d", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.fd$c, reason: from toString */
    public static final /* data */ class Actions {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Primary primary;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<Secondary> secondaries;

        public Actions(@NotNull Primary primary, List<Secondary> list) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            this.primary = primary;
            this.secondaries = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public static /* synthetic */ Actions m275315b(Actions actions, Primary primary, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                primary = actions.primary;
            }
            if ((i14 & 2) != 0) {
                list = actions.secondaries;
            }
            return actions.m275316a(primary, list);
        }

        @NotNull
        /* renamed from: a */
        public final Actions m275316a(@NotNull Primary primary, List<Secondary> secondaries) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            return new Actions(primary, secondaries);
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Primary getPrimary() {
            return this.primary;
        }

        /* renamed from: d */
        public final List<Secondary> m275318d() {
            return this.secondaries;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Actions)) {
                return false;
            }
            Actions actions = (Actions) other;
            return Intrinsics.m123810e(this.primary, actions.primary) && Intrinsics.m123810e(this.secondaries, actions.secondaries);
        }

        public int hashCode() {
            int iHashCode = this.primary.hashCode() * 31;
            List<Secondary> list = this.secondaries;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        @NotNull
        public String toString() {
            return "Actions(primary=" + this.primary + ", secondaries=" + this.secondaries + ")";
        }
    }

    /* compiled from: UiToolbar.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/fd$d;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.fd$d, reason: from toString */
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

    /* compiled from: UiToolbar.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001d\u001a\u0004\b\u0018\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lzj/fd$e;", "", "", "primary", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lzj/fd$b;", "action", "Lzj/fd$d;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lzj/fd$b;Lzj/fd$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lzj/fd$b;", "()Lzj/fd$b;", "getAction$annotations", "()V", "Lzj/fd$d;", "()Lzj/fd$d;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.fd$e, reason: from toString */
    public static final /* data */ class Primary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String primary;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Action action;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Analytics analytics;

        public Primary(String str, String str2, Action action, Analytics analytics) {
            this.primary = str;
            this.accessibility = str2;
            this.action = action;
            this.analytics = analytics;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        /* renamed from: b, reason: from getter */
        public final Action getAction() {
            return this.action;
        }

        /* renamed from: c, reason: from getter */
        public final Analytics getAnalytics() {
            return this.analytics;
        }

        /* renamed from: d, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Primary)) {
                return false;
            }
            Primary primary = (Primary) other;
            return Intrinsics.m123810e(this.primary, primary.primary) && Intrinsics.m123810e(this.accessibility, primary.accessibility) && Intrinsics.m123810e(this.action, primary.action) && Intrinsics.m123810e(this.analytics, primary.analytics);
        }

        public int hashCode() {
            String str = this.primary;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.accessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Action action = this.action;
            int iHashCode3 = (iHashCode2 + (action == null ? 0 : action.hashCode())) * 31;
            Analytics analytics = this.analytics;
            return iHashCode3 + (analytics != null ? analytics.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Primary(primary=" + this.primary + ", accessibility=" + this.accessibility + ", action=" + this.action + ", analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: UiToolbar.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ2\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001f"}, m122960d2 = {"Lzj/fd$f;", "", "", "primary", "", "disabled", "Lzj/fd$a;", "action", "<init>", "(Ljava/lang/String;ZLzj/fd$a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;ZLzj/fd$a;)Lzj/fd$f;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "e", "b", "Z", "d", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lzj/fd$a;", "()Lzj/fd$a;", "getAction$annotations", "()V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.fd$f, reason: from toString */
    public static final /* data */ class Secondary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String primary;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean disabled;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Action1 action;

        public Secondary(String str, boolean z14, Action1 action1) {
            this.primary = str;
            this.disabled = z14;
            this.action = action1;
        }

        /* renamed from: b */
        public static /* synthetic */ Secondary m275325b(Secondary secondary, String str, boolean z14, Action1 action1, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = secondary.primary;
            }
            if ((i14 & 2) != 0) {
                z14 = secondary.disabled;
            }
            if ((i14 & 4) != 0) {
                action1 = secondary.action;
            }
            return secondary.m275326a(str, z14, action1);
        }

        @NotNull
        /* renamed from: a */
        public final Secondary m275326a(String primary, boolean disabled, Action1 action) {
            return new Secondary(primary, disabled, action);
        }

        /* renamed from: c, reason: from getter */
        public final Action1 getAction() {
            return this.action;
        }

        /* renamed from: d, reason: from getter */
        public final boolean getDisabled() {
            return this.disabled;
        }

        /* renamed from: e, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Secondary)) {
                return false;
            }
            Secondary secondary = (Secondary) other;
            return Intrinsics.m123810e(this.primary, secondary.primary) && this.disabled == secondary.disabled && Intrinsics.m123810e(this.action, secondary.action);
        }

        public int hashCode() {
            String str = this.primary;
            int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.disabled)) * 31;
            Action1 action1 = this.action;
            return iHashCode + (action1 != null ? action1.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Secondary(primary=" + this.primary + ", disabled=" + this.disabled + ", action=" + this.action + ")";
        }
    }

    public UiToolbar(String str, @NotNull Actions actions) {
        Intrinsics.checkNotNullParameter(actions, "actions");
        this.primary = str;
        this.actions = actions;
    }

    /* renamed from: b */
    public static /* synthetic */ UiToolbar m275307b(UiToolbar uiToolbar, String str, Actions actions, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = uiToolbar.primary;
        }
        if ((i14 & 2) != 0) {
            actions = uiToolbar.actions;
        }
        return uiToolbar.m275308a(str, actions);
    }

    @NotNull
    /* renamed from: a */
    public final UiToolbar m275308a(String primary, @NotNull Actions actions) {
        Intrinsics.checkNotNullParameter(actions, "actions");
        return new UiToolbar(primary, actions);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Actions getActions() {
        return this.actions;
    }

    /* renamed from: d, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UiToolbar)) {
            return false;
        }
        UiToolbar uiToolbar = (UiToolbar) other;
        return Intrinsics.m123810e(this.primary, uiToolbar.primary) && Intrinsics.m123810e(this.actions, uiToolbar.actions);
    }

    public int hashCode() {
        String str = this.primary;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.actions.hashCode();
    }

    @NotNull
    public String toString() {
        return "UiToolbar(primary=" + this.primary + ", actions=" + this.actions + ")";
    }
}
