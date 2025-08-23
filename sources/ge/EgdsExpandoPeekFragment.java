package ge;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsExpandoPeekFragment.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001:\u0002#*B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010!R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u001a\u0010'R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001b\u001a\u0004\b\u001f\u0010\u0013R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u001b\u001a\u0004\b*\u0010\u0013R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b%\u0010-R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b.\u0010,\u001a\u0004\b(\u0010-¨\u0006/"}, m122960d2 = {"Lge/m3;", "Lma/m0;", "", "expandedLabel", "collapsedLabel", "", "expanded", "Lge/m3$a;", "collapseAnalytics", "Lge/m3$b;", "expandAnalytics", "expandedAccessibilityText", "collapsedAccessibilityText", "", "items", "lines", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLge/m3$a;Lge/m3$b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "g", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "Z", "()Z", "Lge/m3$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lge/m3$a;", "h", "Lge/m3$b;", "()Lge/m3$b;", "i", "j", "b", "k", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "l", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ge.m3, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class EgdsExpandoPeekFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String expandedLabel;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String collapsedLabel;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean expanded;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final CollapseAnalytics collapseAnalytics;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final ExpandAnalytics expandAnalytics;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String expandedAccessibilityText;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String collapsedAccessibilityText;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final Integer items;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final Integer lines;

    /* compiled from: EgdsExpandoPeekFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lge/m3$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ge.m3$a, reason: from toString */
    public static final /* data */ class CollapseAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public CollapseAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof CollapseAnalytics)) {
                return false;
            }
            CollapseAnalytics collapseAnalytics = (CollapseAnalytics) other;
            return Intrinsics.m123810e(this.__typename, collapseAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, collapseAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "CollapseAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: EgdsExpandoPeekFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lge/m3$b;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ge.m3$b, reason: from toString */
    public static final /* data */ class ExpandAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public ExpandAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof ExpandAnalytics)) {
                return false;
            }
            ExpandAnalytics expandAnalytics = (ExpandAnalytics) other;
            return Intrinsics.m123810e(this.__typename, expandAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, expandAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ExpandAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    public EgdsExpandoPeekFragment(@NotNull String expandedLabel, @NotNull String collapsedLabel, boolean z14, CollapseAnalytics collapseAnalytics, ExpandAnalytics expandAnalytics, String str, String str2, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(expandedLabel, "expandedLabel");
        Intrinsics.checkNotNullParameter(collapsedLabel, "collapsedLabel");
        this.expandedLabel = expandedLabel;
        this.collapsedLabel = collapsedLabel;
        this.expanded = z14;
        this.collapseAnalytics = collapseAnalytics;
        this.expandAnalytics = expandAnalytics;
        this.expandedAccessibilityText = str;
        this.collapsedAccessibilityText = str2;
        this.items = num;
        this.lines = num2;
    }

    /* renamed from: a, reason: from getter */
    public final CollapseAnalytics getCollapseAnalytics() {
        return this.collapseAnalytics;
    }

    /* renamed from: b, reason: from getter */
    public final String getCollapsedAccessibilityText() {
        return this.collapsedAccessibilityText;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getCollapsedLabel() {
        return this.collapsedLabel;
    }

    /* renamed from: d, reason: from getter */
    public final ExpandAnalytics getExpandAnalytics() {
        return this.expandAnalytics;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getExpanded() {
        return this.expanded;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EgdsExpandoPeekFragment)) {
            return false;
        }
        EgdsExpandoPeekFragment egdsExpandoPeekFragment = (EgdsExpandoPeekFragment) other;
        return Intrinsics.m123810e(this.expandedLabel, egdsExpandoPeekFragment.expandedLabel) && Intrinsics.m123810e(this.collapsedLabel, egdsExpandoPeekFragment.collapsedLabel) && this.expanded == egdsExpandoPeekFragment.expanded && Intrinsics.m123810e(this.collapseAnalytics, egdsExpandoPeekFragment.collapseAnalytics) && Intrinsics.m123810e(this.expandAnalytics, egdsExpandoPeekFragment.expandAnalytics) && Intrinsics.m123810e(this.expandedAccessibilityText, egdsExpandoPeekFragment.expandedAccessibilityText) && Intrinsics.m123810e(this.collapsedAccessibilityText, egdsExpandoPeekFragment.collapsedAccessibilityText) && Intrinsics.m123810e(this.items, egdsExpandoPeekFragment.items) && Intrinsics.m123810e(this.lines, egdsExpandoPeekFragment.lines);
    }

    /* renamed from: f, reason: from getter */
    public final String getExpandedAccessibilityText() {
        return this.expandedAccessibilityText;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getExpandedLabel() {
        return this.expandedLabel;
    }

    /* renamed from: h, reason: from getter */
    public final Integer getItems() {
        return this.items;
    }

    public int hashCode() {
        int iHashCode = ((((this.expandedLabel.hashCode() * 31) + this.collapsedLabel.hashCode()) * 31) + Boolean.hashCode(this.expanded)) * 31;
        CollapseAnalytics collapseAnalytics = this.collapseAnalytics;
        int iHashCode2 = (iHashCode + (collapseAnalytics == null ? 0 : collapseAnalytics.hashCode())) * 31;
        ExpandAnalytics expandAnalytics = this.expandAnalytics;
        int iHashCode3 = (iHashCode2 + (expandAnalytics == null ? 0 : expandAnalytics.hashCode())) * 31;
        String str = this.expandedAccessibilityText;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.collapsedAccessibilityText;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.items;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.lines;
        return iHashCode6 + (num2 != null ? num2.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final Integer getLines() {
        return this.lines;
    }

    @NotNull
    public String toString() {
        return "EgdsExpandoPeekFragment(expandedLabel=" + this.expandedLabel + ", collapsedLabel=" + this.collapsedLabel + ", expanded=" + this.expanded + ", collapseAnalytics=" + this.collapseAnalytics + ", expandAnalytics=" + this.expandAnalytics + ", expandedAccessibilityText=" + this.expandedAccessibilityText + ", collapsedAccessibilityText=" + this.collapsedAccessibilityText + ", items=" + this.items + ", lines=" + this.lines + ")";
    }
}
