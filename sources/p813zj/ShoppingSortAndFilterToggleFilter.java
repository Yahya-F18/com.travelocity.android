package p813zj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productsearchresults.utils.ProductSearchResultsIdentifiers;
import ge.EgdsBasicPill;
import ge.EgdsBasicRemovablePill;
import ie.RangeValue;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingSortAndFilterToggleFilter.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001:\b\u001b\u001c\u0017\u0015\u001d\u0019\u0013\u001eB\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001f"}, m122960d2 = {"Lzj/sa;", "Lma/m0;", "Lzj/sa$c;", ProductSearchResultsIdentifiers.TEST_TAG_FILTER_PILL, "Lzj/sa$f;", "option", "<init>", "(Lzj/sa$c;Lzj/sa$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lzj/sa$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lzj/sa$c;", "e", "Lzj/sa$f;", "b", "()Lzj/sa$f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.sa, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ShoppingSortAndFilterToggleFilter implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final FilterPill filterPill;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Option option;

    /* compiled from: ShoppingSortAndFilterToggleFilter.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lzj/sa$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "Lzj/nd;", "uisPrimeMessages", "<init>", "(Ljava/lang/String;Lke/l;Lzj/nd;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lke/l;", "()Lke/l;", "Lzj/nd;", "()Lzj/nd;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.sa$a, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final UisPrimeMessages uisPrimeMessages;

        public Analytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics, @NotNull UisPrimeMessages uisPrimeMessages) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            Intrinsics.checkNotNullParameter(uisPrimeMessages, "uisPrimeMessages");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
            this.uisPrimeMessages = uisPrimeMessages;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final UisPrimeMessages getUisPrimeMessages() {
            return this.uisPrimeMessages;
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
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, analytics.clientSideAnalytics) && Intrinsics.m123810e(this.uisPrimeMessages, analytics.uisPrimeMessages);
        }

        public int hashCode() {
            return (((this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode()) * 31) + this.uisPrimeMessages.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ", uisPrimeMessages=" + this.uisPrimeMessages + ")";
        }
    }

    /* compiled from: ShoppingSortAndFilterToggleFilter.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lzj/sa$b;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "Lzj/nd;", "uisPrimeMessages", "<init>", "(Ljava/lang/String;Lke/l;Lzj/nd;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lke/l;", "()Lke/l;", "Lzj/nd;", "()Lzj/nd;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.sa$b, reason: from toString */
    public static final /* data */ class DeselectAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final UisPrimeMessages uisPrimeMessages;

        public DeselectAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics, @NotNull UisPrimeMessages uisPrimeMessages) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            Intrinsics.checkNotNullParameter(uisPrimeMessages, "uisPrimeMessages");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
            this.uisPrimeMessages = uisPrimeMessages;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final UisPrimeMessages getUisPrimeMessages() {
            return this.uisPrimeMessages;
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
            if (!(other instanceof DeselectAnalytics)) {
                return false;
            }
            DeselectAnalytics deselectAnalytics = (DeselectAnalytics) other;
            return Intrinsics.m123810e(this.__typename, deselectAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, deselectAnalytics.clientSideAnalytics) && Intrinsics.m123810e(this.uisPrimeMessages, deselectAnalytics.uisPrimeMessages);
        }

        public int hashCode() {
            return (((this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode()) * 31) + this.uisPrimeMessages.hashCode();
        }

        @NotNull
        public String toString() {
            return "DeselectAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ", uisPrimeMessages=" + this.uisPrimeMessages + ")";
        }
    }

    /* compiled from: ShoppingSortAndFilterToggleFilter.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lzj/sa$c;", "", "", "__typename", "Lge/f0;", "egdsBasicPill", "Lge/o0;", "egdsBasicRemovablePill", "<init>", "(Ljava/lang/String;Lge/f0;Lge/o0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lge/f0;", "()Lge/f0;", "Lge/o0;", "()Lge/o0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.sa$c, reason: from toString */
    public static final /* data */ class FilterPill {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsBasicPill egdsBasicPill;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final EgdsBasicRemovablePill egdsBasicRemovablePill;

        public FilterPill(@NotNull String __typename, EgdsBasicPill egdsBasicPill, EgdsBasicRemovablePill egdsBasicRemovablePill) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsBasicPill = egdsBasicPill;
            this.egdsBasicRemovablePill = egdsBasicRemovablePill;
        }

        /* renamed from: a, reason: from getter */
        public final EgdsBasicPill getEgdsBasicPill() {
            return this.egdsBasicPill;
        }

        /* renamed from: b, reason: from getter */
        public final EgdsBasicRemovablePill getEgdsBasicRemovablePill() {
            return this.egdsBasicRemovablePill;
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
            if (!(other instanceof FilterPill)) {
                return false;
            }
            FilterPill filterPill = (FilterPill) other;
            return Intrinsics.m123810e(this.__typename, filterPill.__typename) && Intrinsics.m123810e(this.egdsBasicPill, filterPill.egdsBasicPill) && Intrinsics.m123810e(this.egdsBasicRemovablePill, filterPill.egdsBasicRemovablePill);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsBasicPill egdsBasicPill = this.egdsBasicPill;
            int iHashCode2 = (iHashCode + (egdsBasicPill == null ? 0 : egdsBasicPill.hashCode())) * 31;
            EgdsBasicRemovablePill egdsBasicRemovablePill = this.egdsBasicRemovablePill;
            return iHashCode2 + (egdsBasicRemovablePill != null ? egdsBasicRemovablePill.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FilterPill(__typename=" + this.__typename + ", egdsBasicPill=" + this.egdsBasicPill + ", egdsBasicRemovablePill=" + this.egdsBasicRemovablePill + ")";
        }
    }

    /* compiled from: ShoppingSortAndFilterToggleFilter.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/sa$d;", "", "", "id", "Lzj/sa$h;", "selected", "<init>", "(Ljava/lang/String;Lzj/sa$h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/sa$h;", "()Lzj/sa$h;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.sa$d, reason: from toString */
    public static final /* data */ class OnShoppingRangeFilterOption {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Selected selected;

        public OnShoppingRangeFilterOption(@NotNull String id4, @NotNull Selected selected) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(selected, "selected");
            this.id = id4;
            this.selected = selected;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Selected getSelected() {
            return this.selected;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnShoppingRangeFilterOption)) {
                return false;
            }
            OnShoppingRangeFilterOption onShoppingRangeFilterOption = (OnShoppingRangeFilterOption) other;
            return Intrinsics.m123810e(this.id, onShoppingRangeFilterOption.id) && Intrinsics.m123810e(this.selected, onShoppingRangeFilterOption.selected);
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.selected.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnShoppingRangeFilterOption(id=" + this.id + ", selected=" + this.selected + ")";
        }
    }

    /* compiled from: ShoppingSortAndFilterToggleFilter.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u000eR \u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010\u001b\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0016\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\"\u001a\u0004\b\u0019\u0010#¨\u0006$"}, m122960d2 = {"Lzj/sa$e;", "", "", "id", "value", "Lzj/sa$a;", "analytics", "Lzj/sa$g;", "selectAnalytics", "Lzj/sa$b;", "deselectAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lzj/sa$a;Lzj/sa$g;Lzj/sa$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "e", "Lzj/sa$a;", "()Lzj/sa$a;", "getAnalytics$annotations", "()V", "d", "Lzj/sa$g;", "()Lzj/sa$g;", "Lzj/sa$b;", "()Lzj/sa$b;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.sa$e, reason: from toString */
    public static final /* data */ class OnShoppingSelectableFilterOption {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Analytics analytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final SelectAnalytics selectAnalytics;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final DeselectAnalytics deselectAnalytics;

        public OnShoppingSelectableFilterOption(@NotNull String id4, @NotNull String value, @NotNull Analytics analytics, @NotNull SelectAnalytics selectAnalytics, @NotNull DeselectAnalytics deselectAnalytics) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            Intrinsics.checkNotNullParameter(selectAnalytics, "selectAnalytics");
            Intrinsics.checkNotNullParameter(deselectAnalytics, "deselectAnalytics");
            this.id = id4;
            this.value = value;
            this.analytics = analytics;
            this.selectAnalytics = selectAnalytics;
            this.deselectAnalytics = deselectAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Analytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final DeselectAnalytics getDeselectAnalytics() {
            return this.deselectAnalytics;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final SelectAnalytics getSelectAnalytics() {
            return this.selectAnalytics;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnShoppingSelectableFilterOption)) {
                return false;
            }
            OnShoppingSelectableFilterOption onShoppingSelectableFilterOption = (OnShoppingSelectableFilterOption) other;
            return Intrinsics.m123810e(this.id, onShoppingSelectableFilterOption.id) && Intrinsics.m123810e(this.value, onShoppingSelectableFilterOption.value) && Intrinsics.m123810e(this.analytics, onShoppingSelectableFilterOption.analytics) && Intrinsics.m123810e(this.selectAnalytics, onShoppingSelectableFilterOption.selectAnalytics) && Intrinsics.m123810e(this.deselectAnalytics, onShoppingSelectableFilterOption.deselectAnalytics);
        }

        public int hashCode() {
            return (((((((this.id.hashCode() * 31) + this.value.hashCode()) * 31) + this.analytics.hashCode()) * 31) + this.selectAnalytics.hashCode()) * 31) + this.deselectAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnShoppingSelectableFilterOption(id=" + this.id + ", value=" + this.value + ", analytics=" + this.analytics + ", selectAnalytics=" + this.selectAnalytics + ", deselectAnalytics=" + this.deselectAnalytics + ")";
        }
    }

    /* compiled from: ShoppingSortAndFilterToggleFilter.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lzj/sa$f;", "", "", "__typename", "Lzj/sa$e;", "onShoppingSelectableFilterOption", "Lzj/sa$d;", "onShoppingRangeFilterOption", "<init>", "(Ljava/lang/String;Lzj/sa$e;Lzj/sa$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lzj/sa$e;", "()Lzj/sa$e;", "Lzj/sa$d;", "()Lzj/sa$d;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.sa$f, reason: from toString */
    public static final /* data */ class Option {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnShoppingSelectableFilterOption onShoppingSelectableFilterOption;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnShoppingRangeFilterOption onShoppingRangeFilterOption;

        public Option(@NotNull String __typename, OnShoppingSelectableFilterOption onShoppingSelectableFilterOption, OnShoppingRangeFilterOption onShoppingRangeFilterOption) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onShoppingSelectableFilterOption = onShoppingSelectableFilterOption;
            this.onShoppingRangeFilterOption = onShoppingRangeFilterOption;
        }

        /* renamed from: a, reason: from getter */
        public final OnShoppingRangeFilterOption getOnShoppingRangeFilterOption() {
            return this.onShoppingRangeFilterOption;
        }

        /* renamed from: b, reason: from getter */
        public final OnShoppingSelectableFilterOption getOnShoppingSelectableFilterOption() {
            return this.onShoppingSelectableFilterOption;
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
            if (!(other instanceof Option)) {
                return false;
            }
            Option option = (Option) other;
            return Intrinsics.m123810e(this.__typename, option.__typename) && Intrinsics.m123810e(this.onShoppingSelectableFilterOption, option.onShoppingSelectableFilterOption) && Intrinsics.m123810e(this.onShoppingRangeFilterOption, option.onShoppingRangeFilterOption);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnShoppingSelectableFilterOption onShoppingSelectableFilterOption = this.onShoppingSelectableFilterOption;
            int iHashCode2 = (iHashCode + (onShoppingSelectableFilterOption == null ? 0 : onShoppingSelectableFilterOption.hashCode())) * 31;
            OnShoppingRangeFilterOption onShoppingRangeFilterOption = this.onShoppingRangeFilterOption;
            return iHashCode2 + (onShoppingRangeFilterOption != null ? onShoppingRangeFilterOption.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Option(__typename=" + this.__typename + ", onShoppingSelectableFilterOption=" + this.onShoppingSelectableFilterOption + ", onShoppingRangeFilterOption=" + this.onShoppingRangeFilterOption + ")";
        }
    }

    /* compiled from: ShoppingSortAndFilterToggleFilter.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lzj/sa$g;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "Lzj/nd;", "uisPrimeMessages", "<init>", "(Ljava/lang/String;Lke/l;Lzj/nd;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lke/l;", "()Lke/l;", "Lzj/nd;", "()Lzj/nd;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.sa$g, reason: from toString */
    public static final /* data */ class SelectAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final UisPrimeMessages uisPrimeMessages;

        public SelectAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics, @NotNull UisPrimeMessages uisPrimeMessages) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            Intrinsics.checkNotNullParameter(uisPrimeMessages, "uisPrimeMessages");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
            this.uisPrimeMessages = uisPrimeMessages;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final UisPrimeMessages getUisPrimeMessages() {
            return this.uisPrimeMessages;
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
            if (!(other instanceof SelectAnalytics)) {
                return false;
            }
            SelectAnalytics selectAnalytics = (SelectAnalytics) other;
            return Intrinsics.m123810e(this.__typename, selectAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, selectAnalytics.clientSideAnalytics) && Intrinsics.m123810e(this.uisPrimeMessages, selectAnalytics.uisPrimeMessages);
        }

        public int hashCode() {
            return (((this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode()) * 31) + this.uisPrimeMessages.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ", uisPrimeMessages=" + this.uisPrimeMessages + ")";
        }
    }

    /* compiled from: ShoppingSortAndFilterToggleFilter.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/sa$h;", "", "", "__typename", "Lie/t0;", "rangeValue", "<init>", "(Ljava/lang/String;Lie/t0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lie/t0;", "()Lie/t0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.sa$h, reason: from toString */
    public static final /* data */ class Selected {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final RangeValue rangeValue;

        public Selected(@NotNull String __typename, @NotNull RangeValue rangeValue) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(rangeValue, "rangeValue");
            this.__typename = __typename;
            this.rangeValue = rangeValue;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final RangeValue getRangeValue() {
            return this.rangeValue;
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
            if (!(other instanceof Selected)) {
                return false;
            }
            Selected selected = (Selected) other;
            return Intrinsics.m123810e(this.__typename, selected.__typename) && Intrinsics.m123810e(this.rangeValue, selected.rangeValue);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.rangeValue.hashCode();
        }

        @NotNull
        public String toString() {
            return "Selected(__typename=" + this.__typename + ", rangeValue=" + this.rangeValue + ")";
        }
    }

    public ShoppingSortAndFilterToggleFilter(FilterPill filterPill, @NotNull Option option) {
        Intrinsics.checkNotNullParameter(option, "option");
        this.filterPill = filterPill;
        this.option = option;
    }

    /* renamed from: a, reason: from getter */
    public final FilterPill getFilterPill() {
        return this.filterPill;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Option getOption() {
        return this.option;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShoppingSortAndFilterToggleFilter)) {
            return false;
        }
        ShoppingSortAndFilterToggleFilter shoppingSortAndFilterToggleFilter = (ShoppingSortAndFilterToggleFilter) other;
        return Intrinsics.m123810e(this.filterPill, shoppingSortAndFilterToggleFilter.filterPill) && Intrinsics.m123810e(this.option, shoppingSortAndFilterToggleFilter.option);
    }

    public int hashCode() {
        FilterPill filterPill = this.filterPill;
        return ((filterPill == null ? 0 : filterPill.hashCode()) * 31) + this.option.hashCode();
    }

    @NotNull
    public String toString() {
        return "ShoppingSortAndFilterToggleFilter(filterPill=" + this.filterPill + ", option=" + this.option + ")";
    }
}
