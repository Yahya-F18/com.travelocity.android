package as;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSBasicTabsFragment.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u001c\u0019\u0017B1\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\fR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u0015\u0010\f¨\u0006\u001f"}, m122960d2 = {"Las/a;", "Lma/m0;", "", "egdsElementId", "selectedTabId", "", "Las/a$c;", "tabs", "__typename", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "g", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: as.a, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class EGDSBasicTabsFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String egdsElementId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String selectedTabId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Tab> tabs;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* compiled from: EGDSBasicTabsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/a$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.a$a, reason: from toString */
    public static final /* data */ class ClickAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public ClickAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof ClickAnalytics)) {
                return false;
            }
            ClickAnalytics clickAnalytics = (ClickAnalytics) other;
            return Intrinsics.m123810e(this.__typename, clickAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, clickAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClickAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: EGDSBasicTabsFragment.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u0017\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001b\u0010\f¨\u0006\u001c"}, m122960d2 = {"Las/a$b;", "", "", "tabId", PillElement.JSON_PROPERTY_LABEL, Constants.HOTEL_FILTER_ACCESSIBILITY, "Las/a$a;", "clickAnalytics", "__typename", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Las/a$a;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Las/a$a;", "()Las/a$a;", "e", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.a$b, reason: from toString */
    public static final /* data */ class OnEGDSBasicTab {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String tabId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String label;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final ClickAnalytics clickAnalytics;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public OnEGDSBasicTab(@NotNull String tabId, @NotNull String label, String str, ClickAnalytics clickAnalytics, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.tabId = tabId;
            this.label = label;
            this.accessibility = str;
            this.clickAnalytics = clickAnalytics;
            this.__typename = __typename;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        /* renamed from: b, reason: from getter */
        public final ClickAnalytics getClickAnalytics() {
            return this.clickAnalytics;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getTabId() {
            return this.tabId;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnEGDSBasicTab)) {
                return false;
            }
            OnEGDSBasicTab onEGDSBasicTab = (OnEGDSBasicTab) other;
            return Intrinsics.m123810e(this.tabId, onEGDSBasicTab.tabId) && Intrinsics.m123810e(this.label, onEGDSBasicTab.label) && Intrinsics.m123810e(this.accessibility, onEGDSBasicTab.accessibility) && Intrinsics.m123810e(this.clickAnalytics, onEGDSBasicTab.clickAnalytics) && Intrinsics.m123810e(this.__typename, onEGDSBasicTab.__typename);
        }

        public int hashCode() {
            int iHashCode = ((this.tabId.hashCode() * 31) + this.label.hashCode()) * 31;
            String str = this.accessibility;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            ClickAnalytics clickAnalytics = this.clickAnalytics;
            return ((iHashCode2 + (clickAnalytics != null ? clickAnalytics.hashCode() : 0)) * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSBasicTab(tabId=" + this.tabId + ", label=" + this.label + ", accessibility=" + this.accessibility + ", clickAnalytics=" + this.clickAnalytics + ", __typename=" + this.__typename + ")";
        }
    }

    /* compiled from: EGDSBasicTabsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/a$c;", "", "", "__typename", "Las/a$b;", "onEGDSBasicTab", "<init>", "(Ljava/lang/String;Las/a$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/a$b;", "()Las/a$b;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.a$c, reason: from toString */
    public static final /* data */ class Tab {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnEGDSBasicTab onEGDSBasicTab;

        public Tab(@NotNull String __typename, OnEGDSBasicTab onEGDSBasicTab) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onEGDSBasicTab = onEGDSBasicTab;
        }

        /* renamed from: a, reason: from getter */
        public final OnEGDSBasicTab getOnEGDSBasicTab() {
            return this.onEGDSBasicTab;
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
            if (!(other instanceof Tab)) {
                return false;
            }
            Tab tab = (Tab) other;
            return Intrinsics.m123810e(this.__typename, tab.__typename) && Intrinsics.m123810e(this.onEGDSBasicTab, tab.onEGDSBasicTab);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnEGDSBasicTab onEGDSBasicTab = this.onEGDSBasicTab;
            return iHashCode + (onEGDSBasicTab == null ? 0 : onEGDSBasicTab.hashCode());
        }

        @NotNull
        public String toString() {
            return "Tab(__typename=" + this.__typename + ", onEGDSBasicTab=" + this.onEGDSBasicTab + ")";
        }
    }

    public EGDSBasicTabsFragment(String str, String str2, @NotNull List<Tab> tabs, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.egdsElementId = str;
        this.selectedTabId = str2;
        this.tabs = tabs;
        this.__typename = __typename;
    }

    /* renamed from: a, reason: from getter */
    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    /* renamed from: b, reason: from getter */
    public final String getSelectedTabId() {
        return this.selectedTabId;
    }

    @NotNull
    /* renamed from: c */
    public final List<Tab> m24262c() {
        return this.tabs;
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
        if (!(other instanceof EGDSBasicTabsFragment)) {
            return false;
        }
        EGDSBasicTabsFragment eGDSBasicTabsFragment = (EGDSBasicTabsFragment) other;
        return Intrinsics.m123810e(this.egdsElementId, eGDSBasicTabsFragment.egdsElementId) && Intrinsics.m123810e(this.selectedTabId, eGDSBasicTabsFragment.selectedTabId) && Intrinsics.m123810e(this.tabs, eGDSBasicTabsFragment.tabs) && Intrinsics.m123810e(this.__typename, eGDSBasicTabsFragment.__typename);
    }

    public int hashCode() {
        String str = this.egdsElementId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.selectedTabId;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.tabs.hashCode()) * 31) + this.__typename.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSBasicTabsFragment(egdsElementId=" + this.egdsElementId + ", selectedTabId=" + this.selectedTabId + ", tabs=" + this.tabs + ", __typename=" + this.__typename + ")";
    }
}
