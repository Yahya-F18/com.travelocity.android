package p519pv;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingSearchCategoriesFragment.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001:\u0005\u0019\u001d\u0014\u0017\u0016B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lpv/r2;", "Lma/m0;", "", "__typename", "Lpv/r2$a;", Constants.DEEPLINK_CATEGORIES_KEY, "Lpv/r2$b;", "clickstreamAnalytics", "<init>", "(Ljava/lang/String;Lpv/r2$a;Lpv/r2$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Lpv/r2$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lpv/r2$a;", PhoneLaunchActivity.TAG, "Lpv/r2$b;", "b", "()Lpv/r2$b;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pv.r2, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class ShoppingSearchCategoriesFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Categories categories;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ClickstreamAnalytics clickstreamAnalytics;

    /* compiled from: ShoppingSearchCategoriesFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpv/r2$a;", "", "", "__typename", "Lpv/r2$d;", "onEGDSBasicTabs", "<init>", "(Ljava/lang/String;Lpv/r2$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpv/r2$d;", "()Lpv/r2$d;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pv.r2$a, reason: from toString */
    public static final /* data */ class Categories {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnEGDSBasicTabs onEGDSBasicTabs;

        public Categories(@NotNull String __typename, OnEGDSBasicTabs onEGDSBasicTabs) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onEGDSBasicTabs = onEGDSBasicTabs;
        }

        /* renamed from: a, reason: from getter */
        public final OnEGDSBasicTabs getOnEGDSBasicTabs() {
            return this.onEGDSBasicTabs;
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
            if (!(other instanceof Categories)) {
                return false;
            }
            Categories categories = (Categories) other;
            return Intrinsics.m123810e(this.__typename, categories.__typename) && Intrinsics.m123810e(this.onEGDSBasicTabs, categories.onEGDSBasicTabs);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnEGDSBasicTabs onEGDSBasicTabs = this.onEGDSBasicTabs;
            return iHashCode + (onEGDSBasicTabs == null ? 0 : onEGDSBasicTabs.hashCode());
        }

        @NotNull
        public String toString() {
            return "Categories(__typename=" + this.__typename + ", onEGDSBasicTabs=" + this.onEGDSBasicTabs + ")";
        }
    }

    /* compiled from: ShoppingSearchCategoriesFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lpv/r2$b;", "", "", "categoryListPresented", "categoryPresented", "categorySelected", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pv.r2$b, reason: from toString */
    public static final /* data */ class ClickstreamAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String categoryListPresented;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String categoryPresented;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String categorySelected;

        public ClickstreamAnalytics(String str, String str2, String str3) {
            this.categoryListPresented = str;
            this.categoryPresented = str2;
            this.categorySelected = str3;
        }

        /* renamed from: a, reason: from getter */
        public final String getCategoryListPresented() {
            return this.categoryListPresented;
        }

        /* renamed from: b, reason: from getter */
        public final String getCategoryPresented() {
            return this.categoryPresented;
        }

        /* renamed from: c, reason: from getter */
        public final String getCategorySelected() {
            return this.categorySelected;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClickstreamAnalytics)) {
                return false;
            }
            ClickstreamAnalytics clickstreamAnalytics = (ClickstreamAnalytics) other;
            return Intrinsics.m123810e(this.categoryListPresented, clickstreamAnalytics.categoryListPresented) && Intrinsics.m123810e(this.categoryPresented, clickstreamAnalytics.categoryPresented) && Intrinsics.m123810e(this.categorySelected, clickstreamAnalytics.categorySelected);
        }

        public int hashCode() {
            String str = this.categoryListPresented;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.categoryPresented;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.categorySelected;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ClickstreamAnalytics(categoryListPresented=" + this.categoryListPresented + ", categoryPresented=" + this.categoryPresented + ", categorySelected=" + this.categorySelected + ")";
        }
    }

    /* compiled from: ShoppingSearchCategoriesFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lpv/r2$c;", "", "", "tabId", PillElement.JSON_PROPERTY_LABEL, Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pv.r2$c, reason: from toString */
    public static final /* data */ class OnEGDSBasicTab {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String tabId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String label;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String accessibility;

        public OnEGDSBasicTab(@NotNull String tabId, @NotNull String label, String str) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(label, "label");
            this.tabId = tabId;
            this.label = label;
            this.accessibility = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getTabId() {
            return this.tabId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnEGDSBasicTab)) {
                return false;
            }
            OnEGDSBasicTab onEGDSBasicTab = (OnEGDSBasicTab) other;
            return Intrinsics.m123810e(this.tabId, onEGDSBasicTab.tabId) && Intrinsics.m123810e(this.label, onEGDSBasicTab.label) && Intrinsics.m123810e(this.accessibility, onEGDSBasicTab.accessibility);
        }

        public int hashCode() {
            int iHashCode = ((this.tabId.hashCode() * 31) + this.label.hashCode()) * 31;
            String str = this.accessibility;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnEGDSBasicTab(tabId=" + this.tabId + ", label=" + this.label + ", accessibility=" + this.accessibility + ")";
        }
    }

    /* compiled from: ShoppingSearchCategoriesFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lpv/r2$d;", "", "", "__typename", "egdsElementId", "selectedTabId", "", "Lpv/r2$e;", "tabs", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pv.r2$d, reason: from toString */
    public static final /* data */ class OnEGDSBasicTabs {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String egdsElementId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String selectedTabId;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Tab> tabs;

        public OnEGDSBasicTabs(@NotNull String __typename, String str, String str2, @NotNull List<Tab> tabs) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tabs, "tabs");
            this.__typename = __typename;
            this.egdsElementId = str;
            this.selectedTabId = str2;
            this.tabs = tabs;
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
        public final List<Tab> m190993c() {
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
            if (!(other instanceof OnEGDSBasicTabs)) {
                return false;
            }
            OnEGDSBasicTabs onEGDSBasicTabs = (OnEGDSBasicTabs) other;
            return Intrinsics.m123810e(this.__typename, onEGDSBasicTabs.__typename) && Intrinsics.m123810e(this.egdsElementId, onEGDSBasicTabs.egdsElementId) && Intrinsics.m123810e(this.selectedTabId, onEGDSBasicTabs.selectedTabId) && Intrinsics.m123810e(this.tabs, onEGDSBasicTabs.tabs);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            String str = this.egdsElementId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.selectedTabId;
            return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.tabs.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSBasicTabs(__typename=" + this.__typename + ", egdsElementId=" + this.egdsElementId + ", selectedTabId=" + this.selectedTabId + ", tabs=" + this.tabs + ")";
        }
    }

    /* compiled from: ShoppingSearchCategoriesFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpv/r2$e;", "", "", "__typename", "Lpv/r2$c;", "onEGDSBasicTab", "<init>", "(Ljava/lang/String;Lpv/r2$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpv/r2$c;", "()Lpv/r2$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pv.r2$e, reason: from toString */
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

    public ShoppingSearchCategoriesFragment(@NotNull String __typename, @NotNull Categories categories, ClickstreamAnalytics clickstreamAnalytics) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(categories, "categories");
        this.__typename = __typename;
        this.categories = categories;
        this.clickstreamAnalytics = clickstreamAnalytics;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Categories getCategories() {
        return this.categories;
    }

    /* renamed from: b, reason: from getter */
    public final ClickstreamAnalytics getClickstreamAnalytics() {
        return this.clickstreamAnalytics;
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
        if (!(other instanceof ShoppingSearchCategoriesFragment)) {
            return false;
        }
        ShoppingSearchCategoriesFragment shoppingSearchCategoriesFragment = (ShoppingSearchCategoriesFragment) other;
        return Intrinsics.m123810e(this.__typename, shoppingSearchCategoriesFragment.__typename) && Intrinsics.m123810e(this.categories, shoppingSearchCategoriesFragment.categories) && Intrinsics.m123810e(this.clickstreamAnalytics, shoppingSearchCategoriesFragment.clickstreamAnalytics);
    }

    public int hashCode() {
        int iHashCode = ((this.__typename.hashCode() * 31) + this.categories.hashCode()) * 31;
        ClickstreamAnalytics clickstreamAnalytics = this.clickstreamAnalytics;
        return iHashCode + (clickstreamAnalytics == null ? 0 : clickstreamAnalytics.hashCode());
    }

    @NotNull
    public String toString() {
        return "ShoppingSearchCategoriesFragment(__typename=" + this.__typename + ", categories=" + this.categories + ", clickstreamAnalytics=" + this.clickstreamAnalytics + ")";
    }
}
