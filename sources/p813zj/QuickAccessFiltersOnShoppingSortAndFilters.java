package p813zj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.dl3;
import org.jetbrains.annotations.NotNull;

/* compiled from: QuickAccessFiltersOnShoppingSortAndFilters.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001:\u0005\u0017\u001b!\u0019\u001eB7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u000eR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lzj/v3;", "Lma/m0;", "", "__typename", "", "Lzj/v3$d;", "quickAccessFilters", "Lzj/v3$b;", "containers", "Lzj/fa;", "shoppingSortAndFilterFooter", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lzj/fa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Ljava/util/List;", "b", "()Ljava/util/List;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "Lzj/fa;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lzj/fa;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.v3, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class QuickAccessFiltersOnShoppingSortAndFilters implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<QuickAccessFilter> quickAccessFilters;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<Container> containers;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final ShoppingSortAndFilterFooter shoppingSortAndFilterFooter;

    /* compiled from: QuickAccessFiltersOnShoppingSortAndFilters.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lzj/v3$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "Lzj/nd;", "uisPrimeMessages", "<init>", "(Ljava/lang/String;Lke/l;Lzj/nd;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lke/l;", "()Lke/l;", "Lzj/nd;", "()Lzj/nd;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.v3$a, reason: from toString */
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

    /* compiled from: QuickAccessFiltersOnShoppingSortAndFilters.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/v3$b;", "", "", "__typename", "Lzj/v3$c;", "onShoppingSortAndFilterDialogContainer", "<init>", "(Ljava/lang/String;Lzj/v3$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/v3$c;", "()Lzj/v3$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.v3$b, reason: from toString */
    public static final /* data */ class Container {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnShoppingSortAndFilterDialogContainer onShoppingSortAndFilterDialogContainer;

        public Container(@NotNull String __typename, OnShoppingSortAndFilterDialogContainer onShoppingSortAndFilterDialogContainer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onShoppingSortAndFilterDialogContainer = onShoppingSortAndFilterDialogContainer;
        }

        /* renamed from: a, reason: from getter */
        public final OnShoppingSortAndFilterDialogContainer getOnShoppingSortAndFilterDialogContainer() {
            return this.onShoppingSortAndFilterDialogContainer;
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
            if (!(other instanceof Container)) {
                return false;
            }
            Container container = (Container) other;
            return Intrinsics.m123810e(this.__typename, container.__typename) && Intrinsics.m123810e(this.onShoppingSortAndFilterDialogContainer, container.onShoppingSortAndFilterDialogContainer);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnShoppingSortAndFilterDialogContainer onShoppingSortAndFilterDialogContainer = this.onShoppingSortAndFilterDialogContainer;
            return iHashCode + (onShoppingSortAndFilterDialogContainer == null ? 0 : onShoppingSortAndFilterDialogContainer.hashCode());
        }

        @NotNull
        public String toString() {
            return "Container(__typename=" + this.__typename + ", onShoppingSortAndFilterDialogContainer=" + this.onShoppingSortAndFilterDialogContainer + ")";
        }
    }

    /* compiled from: QuickAccessFiltersOnShoppingSortAndFilters.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lzj/v3$c;", "", "Lzj/v3$e;", "revealAction", "Lmd0/dl3;", "view", "<init>", "(Lzj/v3$e;Lmd0/dl3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lzj/v3$e;", "()Lzj/v3$e;", "b", "Lmd0/dl3;", "()Lmd0/dl3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.v3$c, reason: from toString */
    public static final /* data */ class OnShoppingSortAndFilterDialogContainer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final RevealAction revealAction;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final dl3 view;

        public OnShoppingSortAndFilterDialogContainer(RevealAction revealAction, @NotNull dl3 view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.revealAction = revealAction;
            this.view = view;
        }

        /* renamed from: a, reason: from getter */
        public final RevealAction getRevealAction() {
            return this.revealAction;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final dl3 getView() {
            return this.view;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnShoppingSortAndFilterDialogContainer)) {
                return false;
            }
            OnShoppingSortAndFilterDialogContainer onShoppingSortAndFilterDialogContainer = (OnShoppingSortAndFilterDialogContainer) other;
            return Intrinsics.m123810e(this.revealAction, onShoppingSortAndFilterDialogContainer.revealAction) && this.view == onShoppingSortAndFilterDialogContainer.view;
        }

        public int hashCode() {
            RevealAction revealAction = this.revealAction;
            return ((revealAction == null ? 0 : revealAction.hashCode()) * 31) + this.view.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnShoppingSortAndFilterDialogContainer(revealAction=" + this.revealAction + ", view=" + this.view + ")";
        }
    }

    /* compiled from: QuickAccessFiltersOnShoppingSortAndFilters.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u0015\u0010\u001f¨\u0006 "}, m122960d2 = {"Lzj/v3$d;", "", "", "__typename", "Lzj/la;", "shoppingSortAndFilterQuickFilter", "Lzj/sa;", "shoppingSortAndFilterToggleFilter", "Lzj/m8;", "shoppingSortAndFilterButtonTrigger", "<init>", "(Ljava/lang/String;Lzj/la;Lzj/sa;Lzj/m8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lzj/la;", "()Lzj/la;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lzj/sa;", "()Lzj/sa;", "Lzj/m8;", "()Lzj/m8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.v3$d, reason: from toString */
    public static final /* data */ class QuickAccessFilter {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ShoppingSortAndFilterQuickFilter shoppingSortAndFilterQuickFilter;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final ShoppingSortAndFilterToggleFilter shoppingSortAndFilterToggleFilter;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final ShoppingSortAndFilterButtonTrigger shoppingSortAndFilterButtonTrigger;

        public QuickAccessFilter(@NotNull String __typename, ShoppingSortAndFilterQuickFilter c87672la, ShoppingSortAndFilterToggleFilter c87777sa, ShoppingSortAndFilterButtonTrigger c87685m8) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.shoppingSortAndFilterQuickFilter = c87672la;
            this.shoppingSortAndFilterToggleFilter = c87777sa;
            this.shoppingSortAndFilterButtonTrigger = c87685m8;
        }

        /* renamed from: a, reason: from getter */
        public final ShoppingSortAndFilterButtonTrigger getShoppingSortAndFilterButtonTrigger() {
            return this.shoppingSortAndFilterButtonTrigger;
        }

        /* renamed from: b, reason: from getter */
        public final ShoppingSortAndFilterQuickFilter getShoppingSortAndFilterQuickFilter() {
            return this.shoppingSortAndFilterQuickFilter;
        }

        /* renamed from: c, reason: from getter */
        public final ShoppingSortAndFilterToggleFilter getShoppingSortAndFilterToggleFilter() {
            return this.shoppingSortAndFilterToggleFilter;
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
            if (!(other instanceof QuickAccessFilter)) {
                return false;
            }
            QuickAccessFilter quickAccessFilter = (QuickAccessFilter) other;
            return Intrinsics.m123810e(this.__typename, quickAccessFilter.__typename) && Intrinsics.m123810e(this.shoppingSortAndFilterQuickFilter, quickAccessFilter.shoppingSortAndFilterQuickFilter) && Intrinsics.m123810e(this.shoppingSortAndFilterToggleFilter, quickAccessFilter.shoppingSortAndFilterToggleFilter) && Intrinsics.m123810e(this.shoppingSortAndFilterButtonTrigger, quickAccessFilter.shoppingSortAndFilterButtonTrigger);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            ShoppingSortAndFilterQuickFilter c87672la = this.shoppingSortAndFilterQuickFilter;
            int iHashCode2 = (iHashCode + (c87672la == null ? 0 : c87672la.hashCode())) * 31;
            ShoppingSortAndFilterToggleFilter c87777sa = this.shoppingSortAndFilterToggleFilter;
            int iHashCode3 = (iHashCode2 + (c87777sa == null ? 0 : c87777sa.hashCode())) * 31;
            ShoppingSortAndFilterButtonTrigger c87685m8 = this.shoppingSortAndFilterButtonTrigger;
            return iHashCode3 + (c87685m8 != null ? c87685m8.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "QuickAccessFilter(__typename=" + this.__typename + ", shoppingSortAndFilterQuickFilter=" + this.shoppingSortAndFilterQuickFilter + ", shoppingSortAndFilterToggleFilter=" + this.shoppingSortAndFilterToggleFilter + ", shoppingSortAndFilterButtonTrigger=" + this.shoppingSortAndFilterButtonTrigger + ")";
        }
    }

    /* compiled from: QuickAccessFiltersOnShoppingSortAndFilters.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lzj/v3$e;", "", "", "__typename", "Lzj/v3$a;", "analytics", "Lzj/ad;", "uiFloatingActionButton", "<init>", "(Ljava/lang/String;Lzj/v3$a;Lzj/ad;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lzj/v3$a;", "()Lzj/v3$a;", "Lzj/ad;", "()Lzj/ad;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.v3$e, reason: from toString */
    public static final /* data */ class RevealAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Analytics analytics;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final UiFloatingActionButton uiFloatingActionButton;

        public RevealAction(@NotNull String __typename, Analytics analytics, @NotNull UiFloatingActionButton uiFloatingActionButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uiFloatingActionButton, "uiFloatingActionButton");
            this.__typename = __typename;
            this.analytics = analytics;
            this.uiFloatingActionButton = uiFloatingActionButton;
        }

        /* renamed from: a, reason: from getter */
        public final Analytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final UiFloatingActionButton getUiFloatingActionButton() {
            return this.uiFloatingActionButton;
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
            if (!(other instanceof RevealAction)) {
                return false;
            }
            RevealAction revealAction = (RevealAction) other;
            return Intrinsics.m123810e(this.__typename, revealAction.__typename) && Intrinsics.m123810e(this.analytics, revealAction.analytics) && Intrinsics.m123810e(this.uiFloatingActionButton, revealAction.uiFloatingActionButton);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            Analytics analytics = this.analytics;
            return ((iHashCode + (analytics == null ? 0 : analytics.hashCode())) * 31) + this.uiFloatingActionButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "RevealAction(__typename=" + this.__typename + ", analytics=" + this.analytics + ", uiFloatingActionButton=" + this.uiFloatingActionButton + ")";
        }
    }

    public QuickAccessFiltersOnShoppingSortAndFilters(@NotNull String __typename, List<QuickAccessFilter> list, List<Container> list2, @NotNull ShoppingSortAndFilterFooter shoppingSortAndFilterFooter) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(shoppingSortAndFilterFooter, "shoppingSortAndFilterFooter");
        this.__typename = __typename;
        this.quickAccessFilters = list;
        this.containers = list2;
        this.shoppingSortAndFilterFooter = shoppingSortAndFilterFooter;
    }

    /* renamed from: a */
    public final List<Container> m276158a() {
        return this.containers;
    }

    /* renamed from: b */
    public final List<QuickAccessFilter> m276159b() {
        return this.quickAccessFilters;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ShoppingSortAndFilterFooter getShoppingSortAndFilterFooter() {
        return this.shoppingSortAndFilterFooter;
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
        if (!(other instanceof QuickAccessFiltersOnShoppingSortAndFilters)) {
            return false;
        }
        QuickAccessFiltersOnShoppingSortAndFilters quickAccessFiltersOnShoppingSortAndFilters = (QuickAccessFiltersOnShoppingSortAndFilters) other;
        return Intrinsics.m123810e(this.__typename, quickAccessFiltersOnShoppingSortAndFilters.__typename) && Intrinsics.m123810e(this.quickAccessFilters, quickAccessFiltersOnShoppingSortAndFilters.quickAccessFilters) && Intrinsics.m123810e(this.containers, quickAccessFiltersOnShoppingSortAndFilters.containers) && Intrinsics.m123810e(this.shoppingSortAndFilterFooter, quickAccessFiltersOnShoppingSortAndFilters.shoppingSortAndFilterFooter);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        List<QuickAccessFilter> list = this.quickAccessFilters;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Container> list2 = this.containers;
        return ((iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.shoppingSortAndFilterFooter.hashCode();
    }

    @NotNull
    public String toString() {
        return "QuickAccessFiltersOnShoppingSortAndFilters(__typename=" + this.__typename + ", quickAccessFilters=" + this.quickAccessFilters + ", containers=" + this.containers + ", shoppingSortAndFilterFooter=" + this.shoppingSortAndFilterFooter + ")";
    }
}
