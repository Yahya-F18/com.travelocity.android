package p378kc;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsExpandoPeek.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001:\u0002 #Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001c\u001a\u0004\b%\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001b\u0010(R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001e\u0010+R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\"\u0010\u0014R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\u001c\u001a\u0004\b$\u0010\u0014R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b&\u0010/R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b0\u0010.\u001a\u0004\b)\u0010/¨\u00061"}, m122960d2 = {"Lkc/nz;", "Lma/m0;", "", "__typename", "Lkc/nz$a;", "collapseAnalytics", "collapsedAccessibilityText", "collapsedLabel", "Lkc/nz$b;", "expandAnalytics", "", "expanded", "expandedAccessibilityText", "expandedLabel", "", "items", "lines", "<init>", "(Ljava/lang/String;Lkc/nz$a;Ljava/lang/String;Ljava/lang/String;Lkc/nz$b;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "j", "e", "Lkc/nz$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkc/nz$a;", PhoneLaunchActivity.TAG, "b", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "Lkc/nz$b;", "()Lkc/nz$b;", "i", "Z", "()Z", "k", "l", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "m", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.nz, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class EgdsExpandoPeek implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final CollapseAnalytics collapseAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String collapsedAccessibilityText;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String collapsedLabel;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final ExpandAnalytics expandAnalytics;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final boolean expanded;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String expandedAccessibilityText;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final String expandedLabel;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final Integer items;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final Integer lines;

    /* compiled from: EgdsExpandoPeek.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/nz$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.nz$a, reason: from toString */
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

    /* compiled from: EgdsExpandoPeek.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/nz$b;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.nz$b, reason: from toString */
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

    public EgdsExpandoPeek(@NotNull String __typename, CollapseAnalytics collapseAnalytics, String str, @NotNull String collapsedLabel, ExpandAnalytics expandAnalytics, boolean z14, String str2, @NotNull String expandedLabel, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(collapsedLabel, "collapsedLabel");
        Intrinsics.checkNotNullParameter(expandedLabel, "expandedLabel");
        this.__typename = __typename;
        this.collapseAnalytics = collapseAnalytics;
        this.collapsedAccessibilityText = str;
        this.collapsedLabel = collapsedLabel;
        this.expandAnalytics = expandAnalytics;
        this.expanded = z14;
        this.expandedAccessibilityText = str2;
        this.expandedLabel = expandedLabel;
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
        if (!(other instanceof EgdsExpandoPeek)) {
            return false;
        }
        EgdsExpandoPeek egdsExpandoPeek = (EgdsExpandoPeek) other;
        return Intrinsics.m123810e(this.__typename, egdsExpandoPeek.__typename) && Intrinsics.m123810e(this.collapseAnalytics, egdsExpandoPeek.collapseAnalytics) && Intrinsics.m123810e(this.collapsedAccessibilityText, egdsExpandoPeek.collapsedAccessibilityText) && Intrinsics.m123810e(this.collapsedLabel, egdsExpandoPeek.collapsedLabel) && Intrinsics.m123810e(this.expandAnalytics, egdsExpandoPeek.expandAnalytics) && this.expanded == egdsExpandoPeek.expanded && Intrinsics.m123810e(this.expandedAccessibilityText, egdsExpandoPeek.expandedAccessibilityText) && Intrinsics.m123810e(this.expandedLabel, egdsExpandoPeek.expandedLabel) && Intrinsics.m123810e(this.items, egdsExpandoPeek.items) && Intrinsics.m123810e(this.lines, egdsExpandoPeek.lines);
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
        int iHashCode = this.__typename.hashCode() * 31;
        CollapseAnalytics collapseAnalytics = this.collapseAnalytics;
        int iHashCode2 = (iHashCode + (collapseAnalytics == null ? 0 : collapseAnalytics.hashCode())) * 31;
        String str = this.collapsedAccessibilityText;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.collapsedLabel.hashCode()) * 31;
        ExpandAnalytics expandAnalytics = this.expandAnalytics;
        int iHashCode4 = (((iHashCode3 + (expandAnalytics == null ? 0 : expandAnalytics.hashCode())) * 31) + Boolean.hashCode(this.expanded)) * 31;
        String str2 = this.expandedAccessibilityText;
        int iHashCode5 = (((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.expandedLabel.hashCode()) * 31;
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
    /* renamed from: j, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "EgdsExpandoPeek(__typename=" + this.__typename + ", collapseAnalytics=" + this.collapseAnalytics + ", collapsedAccessibilityText=" + this.collapsedAccessibilityText + ", collapsedLabel=" + this.collapsedLabel + ", expandAnalytics=" + this.expandAnalytics + ", expanded=" + this.expanded + ", expandedAccessibilityText=" + this.expandedAccessibilityText + ", expandedLabel=" + this.expandedLabel + ", items=" + this.items + ", lines=" + this.lines + ")";
    }
}
