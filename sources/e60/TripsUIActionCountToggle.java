package e60;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUIActionCountToggle.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001:\u0004\u001e\"%\u001cBO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001c\u0010\u0017R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b \u0010+R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b,\u0010!\u001a\u0004\b#\u0010\u0015R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b'\u0010/R\u0017\u0010\u000f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b0\u0010(\u001a\u0004\b)\u0010\u0017R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b,\u00103¨\u00064"}, m122960d2 = {"Le60/r;", "Lma/m0;", "", "checked", "", "checkedAccessibility", "Le60/r$a;", "checkedAnalytics", "", "checkedCount", "Le60/r$b;", "checkedIcon", "uncheckedAccessibility", "Le60/r$c;", "uncheckedAnalytics", "uncheckedCount", "Le60/r$d;", "uncheckedIcon", "<init>", "(ZLjava/lang/String;Le60/r$a;ILe60/r$b;Ljava/lang/String;Le60/r$c;ILe60/r$d;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, "Le60/r$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Le60/r$a;", "g", "I", "h", "Le60/r$b;", "()Le60/r$b;", "i", "j", "Le60/r$c;", "()Le60/r$c;", "k", "l", "Le60/r$d;", "()Le60/r$d;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e60.r, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIActionCountToggle implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean checked;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String checkedAccessibility;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final CheckedAnalytics checkedAnalytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final int checkedCount;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final CheckedIcon checkedIcon;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String uncheckedAccessibility;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final UncheckedAnalytics uncheckedAnalytics;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final int uncheckedCount;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final UncheckedIcon uncheckedIcon;

    /* compiled from: TripsUIActionCountToggle.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le60/r$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e60.r$a, reason: from toString */
    public static final /* data */ class CheckedAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public CheckedAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof CheckedAnalytics)) {
                return false;
            }
            CheckedAnalytics checkedAnalytics = (CheckedAnalytics) other;
            return Intrinsics.m123810e(this.__typename, checkedAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, checkedAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "CheckedAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: TripsUIActionCountToggle.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le60/r$b;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e60.r$b, reason: from toString */
    public static final /* data */ class CheckedIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        public CheckedIcon(@NotNull String __typename, @NotNull Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Icon getIcon() {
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
            if (!(other instanceof CheckedIcon)) {
                return false;
            }
            CheckedIcon checkedIcon = (CheckedIcon) other;
            return Intrinsics.m123810e(this.__typename, checkedIcon.__typename) && Intrinsics.m123810e(this.icon, checkedIcon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "CheckedIcon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: TripsUIActionCountToggle.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le60/r$c;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e60.r$c, reason: from toString */
    public static final /* data */ class UncheckedAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public UncheckedAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof UncheckedAnalytics)) {
                return false;
            }
            UncheckedAnalytics uncheckedAnalytics = (UncheckedAnalytics) other;
            return Intrinsics.m123810e(this.__typename, uncheckedAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, uncheckedAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "UncheckedAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: TripsUIActionCountToggle.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le60/r$d;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e60.r$d, reason: from toString */
    public static final /* data */ class UncheckedIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        public UncheckedIcon(@NotNull String __typename, @NotNull Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Icon getIcon() {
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
            if (!(other instanceof UncheckedIcon)) {
                return false;
            }
            UncheckedIcon uncheckedIcon = (UncheckedIcon) other;
            return Intrinsics.m123810e(this.__typename, uncheckedIcon.__typename) && Intrinsics.m123810e(this.icon, uncheckedIcon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "UncheckedIcon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    public TripsUIActionCountToggle(boolean z14, @NotNull String checkedAccessibility, @NotNull CheckedAnalytics checkedAnalytics, int i14, @NotNull CheckedIcon checkedIcon, @NotNull String uncheckedAccessibility, @NotNull UncheckedAnalytics uncheckedAnalytics, int i15, @NotNull UncheckedIcon uncheckedIcon) {
        Intrinsics.checkNotNullParameter(checkedAccessibility, "checkedAccessibility");
        Intrinsics.checkNotNullParameter(checkedAnalytics, "checkedAnalytics");
        Intrinsics.checkNotNullParameter(checkedIcon, "checkedIcon");
        Intrinsics.checkNotNullParameter(uncheckedAccessibility, "uncheckedAccessibility");
        Intrinsics.checkNotNullParameter(uncheckedAnalytics, "uncheckedAnalytics");
        Intrinsics.checkNotNullParameter(uncheckedIcon, "uncheckedIcon");
        this.checked = z14;
        this.checkedAccessibility = checkedAccessibility;
        this.checkedAnalytics = checkedAnalytics;
        this.checkedCount = i14;
        this.checkedIcon = checkedIcon;
        this.uncheckedAccessibility = uncheckedAccessibility;
        this.uncheckedAnalytics = uncheckedAnalytics;
        this.uncheckedCount = i15;
        this.uncheckedIcon = uncheckedIcon;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getChecked() {
        return this.checked;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getCheckedAccessibility() {
        return this.checkedAccessibility;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final CheckedAnalytics getCheckedAnalytics() {
        return this.checkedAnalytics;
    }

    /* renamed from: d, reason: from getter */
    public final int getCheckedCount() {
        return this.checkedCount;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final CheckedIcon getCheckedIcon() {
        return this.checkedIcon;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIActionCountToggle)) {
            return false;
        }
        TripsUIActionCountToggle tripsUIActionCountToggle = (TripsUIActionCountToggle) other;
        return this.checked == tripsUIActionCountToggle.checked && Intrinsics.m123810e(this.checkedAccessibility, tripsUIActionCountToggle.checkedAccessibility) && Intrinsics.m123810e(this.checkedAnalytics, tripsUIActionCountToggle.checkedAnalytics) && this.checkedCount == tripsUIActionCountToggle.checkedCount && Intrinsics.m123810e(this.checkedIcon, tripsUIActionCountToggle.checkedIcon) && Intrinsics.m123810e(this.uncheckedAccessibility, tripsUIActionCountToggle.uncheckedAccessibility) && Intrinsics.m123810e(this.uncheckedAnalytics, tripsUIActionCountToggle.uncheckedAnalytics) && this.uncheckedCount == tripsUIActionCountToggle.uncheckedCount && Intrinsics.m123810e(this.uncheckedIcon, tripsUIActionCountToggle.uncheckedIcon);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getUncheckedAccessibility() {
        return this.uncheckedAccessibility;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final UncheckedAnalytics getUncheckedAnalytics() {
        return this.uncheckedAnalytics;
    }

    /* renamed from: h, reason: from getter */
    public final int getUncheckedCount() {
        return this.uncheckedCount;
    }

    public int hashCode() {
        return (((((((((((((((Boolean.hashCode(this.checked) * 31) + this.checkedAccessibility.hashCode()) * 31) + this.checkedAnalytics.hashCode()) * 31) + Integer.hashCode(this.checkedCount)) * 31) + this.checkedIcon.hashCode()) * 31) + this.uncheckedAccessibility.hashCode()) * 31) + this.uncheckedAnalytics.hashCode()) * 31) + Integer.hashCode(this.uncheckedCount)) * 31) + this.uncheckedIcon.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final UncheckedIcon getUncheckedIcon() {
        return this.uncheckedIcon;
    }

    @NotNull
    public String toString() {
        return "TripsUIActionCountToggle(checked=" + this.checked + ", checkedAccessibility=" + this.checkedAccessibility + ", checkedAnalytics=" + this.checkedAnalytics + ", checkedCount=" + this.checkedCount + ", checkedIcon=" + this.checkedIcon + ", uncheckedAccessibility=" + this.uncheckedAccessibility + ", uncheckedAnalytics=" + this.uncheckedAnalytics + ", uncheckedCount=" + this.uncheckedCount + ", uncheckedIcon=" + this.uncheckedIcon + ")";
    }
}
