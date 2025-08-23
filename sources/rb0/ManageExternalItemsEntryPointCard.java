package rb0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.v44;
import md0.w44;
import org.jetbrains.annotations.NotNull;

/* compiled from: ManageExternalItemsEntryPointCard.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b!\b\u0087\b\u0018\u00002\u00020\u0001:\u0005!$:.6Bk\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0018R\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b$\u0010*R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b!\u0010-R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\"\u001a\u0004\b.\u0010\u0018R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b+\u00101R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b&\u00102\u001a\u0004\b/\u00103R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b(\u0010>¨\u0006?"}, m122960d2 = {"Lrb0/d0;", "Lma/m0;", "", "primary", "", "secondaries", "Lmd0/w44;", "border", "Lmd0/v44;", "backgroundTheme", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lrb0/d0$d;", "leftGraphic", "Lrb0/d0$e;", "rightGraphic", "Lrb0/d0$b;", "analytics", "Lrb0/d0$a;", "action", "Lrb0/d0$c;", "bottomSection", "<init>", "(Ljava/lang/String;Ljava/util/List;Lmd0/w44;Lmd0/v44;Ljava/lang/String;Lrb0/d0$d;Lrb0/d0$e;Lrb0/d0$b;Lrb0/d0$a;Lrb0/d0$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "h", "e", "Ljava/util/List;", "j", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lmd0/w44;", "()Lmd0/w44;", "g", "Lmd0/v44;", "()Lmd0/v44;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "i", "Lrb0/d0$d;", "()Lrb0/d0$d;", "Lrb0/d0$e;", "()Lrb0/d0$e;", "k", "Lrb0/d0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lrb0/d0$b;", "l", "Lrb0/d0$a;", "b", "()Lrb0/d0$a;", "m", "Lrb0/d0$c;", "()Lrb0/d0$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rb0.d0, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class ManageExternalItemsEntryPointCard implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String primary;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<String> secondaries;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final w44 border;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final v44 backgroundTheme;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final LeftGraphic leftGraphic;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final RightGraphic rightGraphic;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final Analytics analytics;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final Action action;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final BottomSection bottomSection;

    /* compiled from: ManageExternalItemsEntryPointCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrb0/d0$a;", "", "", "__typename", "Lrb0/b0;", "manageExternalItemsEntryPointAction", "<init>", "(Ljava/lang/String;Lrb0/b0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrb0/b0;", "()Lrb0/b0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rb0.d0$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ManageExternalItemsEntryPointAction manageExternalItemsEntryPointAction;

        public Action(@NotNull String __typename, @NotNull ManageExternalItemsEntryPointAction manageExternalItemsEntryPointAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(manageExternalItemsEntryPointAction, "manageExternalItemsEntryPointAction");
            this.__typename = __typename;
            this.manageExternalItemsEntryPointAction = manageExternalItemsEntryPointAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ManageExternalItemsEntryPointAction getManageExternalItemsEntryPointAction() {
            return this.manageExternalItemsEntryPointAction;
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
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.manageExternalItemsEntryPointAction, action.manageExternalItemsEntryPointAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.manageExternalItemsEntryPointAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", manageExternalItemsEntryPointAction=" + this.manageExternalItemsEntryPointAction + ")";
        }
    }

    /* compiled from: ManageExternalItemsEntryPointCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrb0/d0$b;", "", "", "__typename", "Lke/n;", "clientSideImpressionEventAnalytics", "<init>", "(Ljava/lang/String;Lke/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/n;", "()Lke/n;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rb0.d0$b, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;

        public Analytics(@NotNull String __typename, @NotNull ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideImpressionEventAnalytics, "clientSideImpressionEventAnalytics");
            this.__typename = __typename;
            this.clientSideImpressionEventAnalytics = clientSideImpressionEventAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideImpressionEventAnalytics getClientSideImpressionEventAnalytics() {
            return this.clientSideImpressionEventAnalytics;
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
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.clientSideImpressionEventAnalytics, analytics.clientSideImpressionEventAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideImpressionEventAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", clientSideImpressionEventAnalytics=" + this.clientSideImpressionEventAnalytics + ")";
        }
    }

    /* compiled from: ManageExternalItemsEntryPointCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrb0/d0$c;", "", "", "__typename", "Lrb0/g;", "entryPointCardBottomSection", "<init>", "(Ljava/lang/String;Lrb0/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrb0/g;", "()Lrb0/g;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rb0.d0$c, reason: from toString */
    public static final /* data */ class BottomSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EntryPointCardBottomSection entryPointCardBottomSection;

        public BottomSection(@NotNull String __typename, @NotNull EntryPointCardBottomSection entryPointCardBottomSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(entryPointCardBottomSection, "entryPointCardBottomSection");
            this.__typename = __typename;
            this.entryPointCardBottomSection = entryPointCardBottomSection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EntryPointCardBottomSection getEntryPointCardBottomSection() {
            return this.entryPointCardBottomSection;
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
            if (!(other instanceof BottomSection)) {
                return false;
            }
            BottomSection bottomSection = (BottomSection) other;
            return Intrinsics.m123810e(this.__typename, bottomSection.__typename) && Intrinsics.m123810e(this.entryPointCardBottomSection, bottomSection.entryPointCardBottomSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.entryPointCardBottomSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "BottomSection(__typename=" + this.__typename + ", entryPointCardBottomSection=" + this.entryPointCardBottomSection + ")";
        }
    }

    /* compiled from: ManageExternalItemsEntryPointCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrb0/d0$d;", "", "", "__typename", "Lrb0/o0;", "manageExternalItemsEntryPointGraphic", "<init>", "(Ljava/lang/String;Lrb0/o0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrb0/o0;", "()Lrb0/o0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rb0.d0$d, reason: from toString */
    public static final /* data */ class LeftGraphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ManageExternalItemsEntryPointGraphic manageExternalItemsEntryPointGraphic;

        public LeftGraphic(@NotNull String __typename, @NotNull ManageExternalItemsEntryPointGraphic manageExternalItemsEntryPointGraphic) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(manageExternalItemsEntryPointGraphic, "manageExternalItemsEntryPointGraphic");
            this.__typename = __typename;
            this.manageExternalItemsEntryPointGraphic = manageExternalItemsEntryPointGraphic;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ManageExternalItemsEntryPointGraphic getManageExternalItemsEntryPointGraphic() {
            return this.manageExternalItemsEntryPointGraphic;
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
            if (!(other instanceof LeftGraphic)) {
                return false;
            }
            LeftGraphic leftGraphic = (LeftGraphic) other;
            return Intrinsics.m123810e(this.__typename, leftGraphic.__typename) && Intrinsics.m123810e(this.manageExternalItemsEntryPointGraphic, leftGraphic.manageExternalItemsEntryPointGraphic);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.manageExternalItemsEntryPointGraphic.hashCode();
        }

        @NotNull
        public String toString() {
            return "LeftGraphic(__typename=" + this.__typename + ", manageExternalItemsEntryPointGraphic=" + this.manageExternalItemsEntryPointGraphic + ")";
        }
    }

    /* compiled from: ManageExternalItemsEntryPointCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrb0/d0$e;", "", "", "__typename", "Lrb0/o0;", "manageExternalItemsEntryPointGraphic", "<init>", "(Ljava/lang/String;Lrb0/o0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrb0/o0;", "()Lrb0/o0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rb0.d0$e, reason: from toString */
    public static final /* data */ class RightGraphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ManageExternalItemsEntryPointGraphic manageExternalItemsEntryPointGraphic;

        public RightGraphic(@NotNull String __typename, @NotNull ManageExternalItemsEntryPointGraphic manageExternalItemsEntryPointGraphic) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(manageExternalItemsEntryPointGraphic, "manageExternalItemsEntryPointGraphic");
            this.__typename = __typename;
            this.manageExternalItemsEntryPointGraphic = manageExternalItemsEntryPointGraphic;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ManageExternalItemsEntryPointGraphic getManageExternalItemsEntryPointGraphic() {
            return this.manageExternalItemsEntryPointGraphic;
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
            if (!(other instanceof RightGraphic)) {
                return false;
            }
            RightGraphic rightGraphic = (RightGraphic) other;
            return Intrinsics.m123810e(this.__typename, rightGraphic.__typename) && Intrinsics.m123810e(this.manageExternalItemsEntryPointGraphic, rightGraphic.manageExternalItemsEntryPointGraphic);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.manageExternalItemsEntryPointGraphic.hashCode();
        }

        @NotNull
        public String toString() {
            return "RightGraphic(__typename=" + this.__typename + ", manageExternalItemsEntryPointGraphic=" + this.manageExternalItemsEntryPointGraphic + ")";
        }
    }

    public ManageExternalItemsEntryPointCard(@NotNull String primary, List<String> list, w44 w44Var, v44 v44Var, String str, @NotNull LeftGraphic leftGraphic, RightGraphic rightGraphic, @NotNull Analytics analytics, Action action, BottomSection bottomSection) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(leftGraphic, "leftGraphic");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.primary = primary;
        this.secondaries = list;
        this.border = w44Var;
        this.backgroundTheme = v44Var;
        this.accessibility = str;
        this.leftGraphic = leftGraphic;
        this.rightGraphic = rightGraphic;
        this.analytics = analytics;
        this.action = action;
        this.bottomSection = bottomSection;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: d, reason: from getter */
    public final v44 getBackgroundTheme() {
        return this.backgroundTheme;
    }

    /* renamed from: e, reason: from getter */
    public final w44 getBorder() {
        return this.border;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ManageExternalItemsEntryPointCard)) {
            return false;
        }
        ManageExternalItemsEntryPointCard manageExternalItemsEntryPointCard = (ManageExternalItemsEntryPointCard) other;
        return Intrinsics.m123810e(this.primary, manageExternalItemsEntryPointCard.primary) && Intrinsics.m123810e(this.secondaries, manageExternalItemsEntryPointCard.secondaries) && this.border == manageExternalItemsEntryPointCard.border && this.backgroundTheme == manageExternalItemsEntryPointCard.backgroundTheme && Intrinsics.m123810e(this.accessibility, manageExternalItemsEntryPointCard.accessibility) && Intrinsics.m123810e(this.leftGraphic, manageExternalItemsEntryPointCard.leftGraphic) && Intrinsics.m123810e(this.rightGraphic, manageExternalItemsEntryPointCard.rightGraphic) && Intrinsics.m123810e(this.analytics, manageExternalItemsEntryPointCard.analytics) && Intrinsics.m123810e(this.action, manageExternalItemsEntryPointCard.action) && Intrinsics.m123810e(this.bottomSection, manageExternalItemsEntryPointCard.bottomSection);
    }

    /* renamed from: f, reason: from getter */
    public final BottomSection getBottomSection() {
        return this.bottomSection;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final LeftGraphic getLeftGraphic() {
        return this.leftGraphic;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    public int hashCode() {
        int iHashCode = this.primary.hashCode() * 31;
        List<String> list = this.secondaries;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        w44 w44Var = this.border;
        int iHashCode3 = (iHashCode2 + (w44Var == null ? 0 : w44Var.hashCode())) * 31;
        v44 v44Var = this.backgroundTheme;
        int iHashCode4 = (iHashCode3 + (v44Var == null ? 0 : v44Var.hashCode())) * 31;
        String str = this.accessibility;
        int iHashCode5 = (((iHashCode4 + (str == null ? 0 : str.hashCode())) * 31) + this.leftGraphic.hashCode()) * 31;
        RightGraphic rightGraphic = this.rightGraphic;
        int iHashCode6 = (((iHashCode5 + (rightGraphic == null ? 0 : rightGraphic.hashCode())) * 31) + this.analytics.hashCode()) * 31;
        Action action = this.action;
        int iHashCode7 = (iHashCode6 + (action == null ? 0 : action.hashCode())) * 31;
        BottomSection bottomSection = this.bottomSection;
        return iHashCode7 + (bottomSection != null ? bottomSection.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final RightGraphic getRightGraphic() {
        return this.rightGraphic;
    }

    /* renamed from: j */
    public final List<String> m198866j() {
        return this.secondaries;
    }

    @NotNull
    public String toString() {
        return "ManageExternalItemsEntryPointCard(primary=" + this.primary + ", secondaries=" + this.secondaries + ", border=" + this.border + ", backgroundTheme=" + this.backgroundTheme + ", accessibility=" + this.accessibility + ", leftGraphic=" + this.leftGraphic + ", rightGraphic=" + this.rightGraphic + ", analytics=" + this.analytics + ", action=" + this.action + ", bottomSection=" + this.bottomSection + ")";
    }
}
