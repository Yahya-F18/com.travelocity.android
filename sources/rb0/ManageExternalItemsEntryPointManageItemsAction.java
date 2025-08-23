package rb0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import t50.TripsUISheetToolbar;

/* compiled from: ManageExternalItemsEntryPointManageItemsAction.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001:\u0005/\u001d*\u0011\u001fB?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010JT\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u0014R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b$\u0010&\u001a\u0004\b\"\u0010'R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b(\u0010.¨\u00060"}, m122960d2 = {"Lrb0/v0;", "Lma/m0;", "", "primary", "", "Lrb0/v0$b;", "sections", "Lrb0/v0$d;", "toolbar", "Lrb0/v0$c;", "submitButton", "Lrb0/v0$a;", "analytics", "Lrb0/v0$e;", "toolbarButton", "<init>", "(Ljava/lang/String;Ljava/util/List;Lrb0/v0$d;Lrb0/v0$c;Lrb0/v0$a;Lrb0/v0$e;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/util/List;Lrb0/v0$d;Lrb0/v0$c;Lrb0/v0$a;Lrb0/v0$e;)Lrb0/v0;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Ljava/util/List;", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lrb0/v0$d;", "g", "()Lrb0/v0$d;", "Lrb0/v0$c;", "()Lrb0/v0$c;", "h", "Lrb0/v0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lrb0/v0$a;", "i", "Lrb0/v0$e;", "()Lrb0/v0$e;", "b", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rb0.v0, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class ManageExternalItemsEntryPointManageItemsAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String primary;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Section> sections;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Toolbar toolbar;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final SubmitButton submitButton;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final Analytics analytics;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final ToolbarButton toolbarButton;

    /* compiled from: ManageExternalItemsEntryPointManageItemsAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrb0/v0$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rb0.v0$a, reason: from toString */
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

    /* compiled from: ManageExternalItemsEntryPointManageItemsAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrb0/v0$b;", "", "", "__typename", "Lrb0/i2;", "manageExternalItemsSheetSection", "<init>", "(Ljava/lang/String;Lrb0/i2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrb0/i2;", "()Lrb0/i2;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rb0.v0$b, reason: from toString */
    public static final /* data */ class Section {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ManageExternalItemsSheetSection manageExternalItemsSheetSection;

        public Section(@NotNull String __typename, @NotNull ManageExternalItemsSheetSection manageExternalItemsSheetSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(manageExternalItemsSheetSection, "manageExternalItemsSheetSection");
            this.__typename = __typename;
            this.manageExternalItemsSheetSection = manageExternalItemsSheetSection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ManageExternalItemsSheetSection getManageExternalItemsSheetSection() {
            return this.manageExternalItemsSheetSection;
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
            if (!(other instanceof Section)) {
                return false;
            }
            Section section = (Section) other;
            return Intrinsics.m123810e(this.__typename, section.__typename) && Intrinsics.m123810e(this.manageExternalItemsSheetSection, section.manageExternalItemsSheetSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.manageExternalItemsSheetSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "Section(__typename=" + this.__typename + ", manageExternalItemsSheetSection=" + this.manageExternalItemsSheetSection + ")";
        }
    }

    /* compiled from: ManageExternalItemsEntryPointManageItemsAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lrb0/v0$c;", "", "", "__typename", "Lrb0/l2;", "manageItemsSubmitButton", "<init>", "(Ljava/lang/String;Lrb0/l2;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lrb0/l2;)Lrb0/v0$c;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Lrb0/l2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lrb0/l2;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rb0.v0$c, reason: from toString */
    public static final /* data */ class SubmitButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ManageItemsSubmitButton manageItemsSubmitButton;

        public SubmitButton(@NotNull String __typename, @NotNull ManageItemsSubmitButton manageItemsSubmitButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(manageItemsSubmitButton, "manageItemsSubmitButton");
            this.__typename = __typename;
            this.manageItemsSubmitButton = manageItemsSubmitButton;
        }

        /* renamed from: b */
        public static /* synthetic */ SubmitButton m199106b(SubmitButton submitButton, String str, ManageItemsSubmitButton manageItemsSubmitButton, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = submitButton.__typename;
            }
            if ((i14 & 2) != 0) {
                manageItemsSubmitButton = submitButton.manageItemsSubmitButton;
            }
            return submitButton.m199107a(str, manageItemsSubmitButton);
        }

        @NotNull
        /* renamed from: a */
        public final SubmitButton m199107a(@NotNull String __typename, @NotNull ManageItemsSubmitButton manageItemsSubmitButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(manageItemsSubmitButton, "manageItemsSubmitButton");
            return new SubmitButton(__typename, manageItemsSubmitButton);
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final ManageItemsSubmitButton getManageItemsSubmitButton() {
            return this.manageItemsSubmitButton;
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
            if (!(other instanceof SubmitButton)) {
                return false;
            }
            SubmitButton submitButton = (SubmitButton) other;
            return Intrinsics.m123810e(this.__typename, submitButton.__typename) && Intrinsics.m123810e(this.manageItemsSubmitButton, submitButton.manageItemsSubmitButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.manageItemsSubmitButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "SubmitButton(__typename=" + this.__typename + ", manageItemsSubmitButton=" + this.manageItemsSubmitButton + ")";
        }
    }

    /* compiled from: ManageExternalItemsEntryPointManageItemsAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrb0/v0$d;", "", "", "__typename", "Lt50/g4;", "tripsUISheetToolbar", "<init>", "(Ljava/lang/String;Lt50/g4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/g4;", "()Lt50/g4;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rb0.v0$d, reason: from toString */
    public static final /* data */ class Toolbar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUISheetToolbar tripsUISheetToolbar;

        public Toolbar(@NotNull String __typename, @NotNull TripsUISheetToolbar tripsUISheetToolbar) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUISheetToolbar, "tripsUISheetToolbar");
            this.__typename = __typename;
            this.tripsUISheetToolbar = tripsUISheetToolbar;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUISheetToolbar getTripsUISheetToolbar() {
            return this.tripsUISheetToolbar;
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
            return Intrinsics.m123810e(this.__typename, toolbar.__typename) && Intrinsics.m123810e(this.tripsUISheetToolbar, toolbar.tripsUISheetToolbar);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUISheetToolbar.hashCode();
        }

        @NotNull
        public String toString() {
            return "Toolbar(__typename=" + this.__typename + ", tripsUISheetToolbar=" + this.tripsUISheetToolbar + ")";
        }
    }

    /* compiled from: ManageExternalItemsEntryPointManageItemsAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrb0/v0$e;", "", "", "__typename", "Lrb0/v2;", "tripsManageExternalItemsSheetToolbarButton", "<init>", "(Ljava/lang/String;Lrb0/v2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrb0/v2;", "()Lrb0/v2;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rb0.v0$e, reason: from toString */
    public static final /* data */ class ToolbarButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsManageExternalItemsSheetToolbarButton tripsManageExternalItemsSheetToolbarButton;

        public ToolbarButton(@NotNull String __typename, @NotNull TripsManageExternalItemsSheetToolbarButton tripsManageExternalItemsSheetToolbarButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsManageExternalItemsSheetToolbarButton, "tripsManageExternalItemsSheetToolbarButton");
            this.__typename = __typename;
            this.tripsManageExternalItemsSheetToolbarButton = tripsManageExternalItemsSheetToolbarButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsManageExternalItemsSheetToolbarButton getTripsManageExternalItemsSheetToolbarButton() {
            return this.tripsManageExternalItemsSheetToolbarButton;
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
            if (!(other instanceof ToolbarButton)) {
                return false;
            }
            ToolbarButton toolbarButton = (ToolbarButton) other;
            return Intrinsics.m123810e(this.__typename, toolbarButton.__typename) && Intrinsics.m123810e(this.tripsManageExternalItemsSheetToolbarButton, toolbarButton.tripsManageExternalItemsSheetToolbarButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsManageExternalItemsSheetToolbarButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "ToolbarButton(__typename=" + this.__typename + ", tripsManageExternalItemsSheetToolbarButton=" + this.tripsManageExternalItemsSheetToolbarButton + ")";
        }
    }

    public ManageExternalItemsEntryPointManageItemsAction(@NotNull String primary, @NotNull List<Section> sections, @NotNull Toolbar toolbar, @NotNull SubmitButton submitButton, @NotNull Analytics analytics, ToolbarButton toolbarButton) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(sections, "sections");
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(submitButton, "submitButton");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.primary = primary;
        this.sections = sections;
        this.toolbar = toolbar;
        this.submitButton = submitButton;
        this.analytics = analytics;
        this.toolbarButton = toolbarButton;
    }

    /* renamed from: b */
    public static /* synthetic */ ManageExternalItemsEntryPointManageItemsAction m199094b(ManageExternalItemsEntryPointManageItemsAction manageExternalItemsEntryPointManageItemsAction, String str, List list, Toolbar toolbar, SubmitButton submitButton, Analytics analytics, ToolbarButton toolbarButton, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = manageExternalItemsEntryPointManageItemsAction.primary;
        }
        if ((i14 & 2) != 0) {
            list = manageExternalItemsEntryPointManageItemsAction.sections;
        }
        if ((i14 & 4) != 0) {
            toolbar = manageExternalItemsEntryPointManageItemsAction.toolbar;
        }
        if ((i14 & 8) != 0) {
            submitButton = manageExternalItemsEntryPointManageItemsAction.submitButton;
        }
        if ((i14 & 16) != 0) {
            analytics = manageExternalItemsEntryPointManageItemsAction.analytics;
        }
        if ((i14 & 32) != 0) {
            toolbarButton = manageExternalItemsEntryPointManageItemsAction.toolbarButton;
        }
        Analytics analytics2 = analytics;
        ToolbarButton toolbarButton2 = toolbarButton;
        return manageExternalItemsEntryPointManageItemsAction.m199095a(str, list, toolbar, submitButton, analytics2, toolbarButton2);
    }

    @NotNull
    /* renamed from: a */
    public final ManageExternalItemsEntryPointManageItemsAction m199095a(@NotNull String primary, @NotNull List<Section> sections, @NotNull Toolbar toolbar, @NotNull SubmitButton submitButton, @NotNull Analytics analytics, ToolbarButton toolbarButton) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(sections, "sections");
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(submitButton, "submitButton");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        return new ManageExternalItemsEntryPointManageItemsAction(primary, sections, toolbar, submitButton, analytics, toolbarButton);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    @NotNull
    /* renamed from: e */
    public final List<Section> m199098e() {
        return this.sections;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ManageExternalItemsEntryPointManageItemsAction)) {
            return false;
        }
        ManageExternalItemsEntryPointManageItemsAction manageExternalItemsEntryPointManageItemsAction = (ManageExternalItemsEntryPointManageItemsAction) other;
        return Intrinsics.m123810e(this.primary, manageExternalItemsEntryPointManageItemsAction.primary) && Intrinsics.m123810e(this.sections, manageExternalItemsEntryPointManageItemsAction.sections) && Intrinsics.m123810e(this.toolbar, manageExternalItemsEntryPointManageItemsAction.toolbar) && Intrinsics.m123810e(this.submitButton, manageExternalItemsEntryPointManageItemsAction.submitButton) && Intrinsics.m123810e(this.analytics, manageExternalItemsEntryPointManageItemsAction.analytics) && Intrinsics.m123810e(this.toolbarButton, manageExternalItemsEntryPointManageItemsAction.toolbarButton);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final SubmitButton getSubmitButton() {
        return this.submitButton;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final Toolbar getToolbar() {
        return this.toolbar;
    }

    /* renamed from: h, reason: from getter */
    public final ToolbarButton getToolbarButton() {
        return this.toolbarButton;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.primary.hashCode() * 31) + this.sections.hashCode()) * 31) + this.toolbar.hashCode()) * 31) + this.submitButton.hashCode()) * 31) + this.analytics.hashCode()) * 31;
        ToolbarButton toolbarButton = this.toolbarButton;
        return iHashCode + (toolbarButton == null ? 0 : toolbarButton.hashCode());
    }

    @NotNull
    public String toString() {
        return "ManageExternalItemsEntryPointManageItemsAction(primary=" + this.primary + ", sections=" + this.sections + ", toolbar=" + this.toolbar + ", submitButton=" + this.submitButton + ", analytics=" + this.analytics + ", toolbarButton=" + this.toolbarButton + ")";
    }
}
