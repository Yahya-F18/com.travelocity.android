package p813zj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.dl3;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingSortAndFilters.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001:\u000b)2>$/49':-\u0018B\u007f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\n\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u009c\u0001\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\n2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u0014HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u001bR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010(\u0012\u0004\b+\u0010,\u001a\u0004\b)\u0010*R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b-\u0010.\u0012\u0004\b1\u0010,\u001a\u0004\b/\u00100R\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b2\u00103\u0012\u0004\b6\u0010,\u001a\u0004\b4\u00105R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b/\u00107\u001a\u0004\b'\u00108R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b9\u00107\u001a\u0004\b9\u00108R\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b:\u00107\u001a\u0004\b$\u00108R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b)\u00107\u001a\u0004\b:\u00108R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010%\u001a\u0004\b-\u0010\u001bR\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b2\u0010=¨\u0006?"}, m122960d2 = {"Lzj/cb;", "Lma/m0;", "", "__typename", "Lzj/cb$k;", "toolbar", "Lzj/cb$g;", "revealAction", "Lzj/cb$b;", "applyAction", "", "Lzj/cb$d;", "filterSections", "Lzj/cb$h;", "sortSections", "Lzj/cb$c;", "containers", "Lzj/cb$i;", "tnlFields", "footerLabel", "Lzj/v3;", "quickAccessFiltersOnShoppingSortAndFilters", "<init>", "(Ljava/lang/String;Lzj/cb$k;Lzj/cb$g;Lzj/cb$b;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lzj/v3;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lzj/cb$k;Lzj/cb$g;Lzj/cb$b;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lzj/v3;)Lzj/cb;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "l", "e", "Lzj/cb$k;", "k", "()Lzj/cb$k;", "getToolbar$annotations", "()V", PhoneLaunchActivity.TAG, "Lzj/cb$g;", "h", "()Lzj/cb$g;", "getRevealAction$annotations", "g", "Lzj/cb$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lzj/cb$b;", "getApplyAction$annotations", "Ljava/util/List;", "()Ljava/util/List;", "i", "j", "m", "Lzj/v3;", "()Lzj/v3;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.cb, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ShoppingSortAndFilters implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Toolbar toolbar;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final RevealAction revealAction;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final ApplyAction applyAction;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<FilterSection> filterSections;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final List<SortSection> sortSections;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final List<Container> containers;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final List<TnlField> tnlFields;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final String footerLabel;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final QuickAccessFiltersOnShoppingSortAndFilters quickAccessFiltersOnShoppingSortAndFilters;

    /* compiled from: ShoppingSortAndFilters.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/cb$a;", "", "", "__typename", "Lzj/ad;", "uiFloatingActionButton", "<init>", "(Ljava/lang/String;Lzj/ad;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/ad;", "()Lzj/ad;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.cb$a, reason: from toString */
    public static final /* data */ class ApplyAction1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UiFloatingActionButton uiFloatingActionButton;

        public ApplyAction1(@NotNull String __typename, @NotNull UiFloatingActionButton uiFloatingActionButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uiFloatingActionButton, "uiFloatingActionButton");
            this.__typename = __typename;
            this.uiFloatingActionButton = uiFloatingActionButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UiFloatingActionButton getUiFloatingActionButton() {
            return this.uiFloatingActionButton;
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
            if (!(other instanceof ApplyAction1)) {
                return false;
            }
            ApplyAction1 applyAction1 = (ApplyAction1) other;
            return Intrinsics.m123810e(this.__typename, applyAction1.__typename) && Intrinsics.m123810e(this.uiFloatingActionButton, applyAction1.uiFloatingActionButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uiFloatingActionButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "ApplyAction1(__typename=" + this.__typename + ", uiFloatingActionButton=" + this.uiFloatingActionButton + ")";
        }
    }

    /* compiled from: ShoppingSortAndFilters.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/cb$b;", "", "", "__typename", "Lzj/ad;", "uiFloatingActionButton", "<init>", "(Ljava/lang/String;Lzj/ad;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/ad;", "()Lzj/ad;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.cb$b, reason: from toString */
    public static final /* data */ class ApplyAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UiFloatingActionButton uiFloatingActionButton;

        public ApplyAction(@NotNull String __typename, @NotNull UiFloatingActionButton uiFloatingActionButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uiFloatingActionButton, "uiFloatingActionButton");
            this.__typename = __typename;
            this.uiFloatingActionButton = uiFloatingActionButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UiFloatingActionButton getUiFloatingActionButton() {
            return this.uiFloatingActionButton;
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
            if (!(other instanceof ApplyAction)) {
                return false;
            }
            ApplyAction applyAction = (ApplyAction) other;
            return Intrinsics.m123810e(this.__typename, applyAction.__typename) && Intrinsics.m123810e(this.uiFloatingActionButton, applyAction.uiFloatingActionButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uiFloatingActionButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "ApplyAction(__typename=" + this.__typename + ", uiFloatingActionButton=" + this.uiFloatingActionButton + ")";
        }
    }

    /* compiled from: ShoppingSortAndFilters.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/cb$c;", "", "", "__typename", "Lzj/cb$e;", "onShoppingSortAndFilterDialogContainer", "<init>", "(Ljava/lang/String;Lzj/cb$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/cb$e;", "()Lzj/cb$e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.cb$c, reason: from toString */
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

    /* compiled from: ShoppingSortAndFilters.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/cb$d;", "", "", "__typename", "Lzj/pa;", "shoppingSortAndFilterSection", "<init>", "(Ljava/lang/String;Lzj/pa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/pa;", "()Lzj/pa;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.cb$d, reason: from toString */
    public static final /* data */ class FilterSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingSortAndFilterSection shoppingSortAndFilterSection;

        public FilterSection(@NotNull String __typename, @NotNull ShoppingSortAndFilterSection shoppingSortAndFilterSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingSortAndFilterSection, "shoppingSortAndFilterSection");
            this.__typename = __typename;
            this.shoppingSortAndFilterSection = shoppingSortAndFilterSection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingSortAndFilterSection getShoppingSortAndFilterSection() {
            return this.shoppingSortAndFilterSection;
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
            if (!(other instanceof FilterSection)) {
                return false;
            }
            FilterSection filterSection = (FilterSection) other;
            return Intrinsics.m123810e(this.__typename, filterSection.__typename) && Intrinsics.m123810e(this.shoppingSortAndFilterSection, filterSection.shoppingSortAndFilterSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingSortAndFilterSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "FilterSection(__typename=" + this.__typename + ", shoppingSortAndFilterSection=" + this.shoppingSortAndFilterSection + ")";
        }
    }

    /* compiled from: ShoppingSortAndFilters.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u0016\u0010\u001eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!¨\u0006\""}, m122960d2 = {"Lzj/cb$e;", "", "Lzj/cb$j;", "toolbar", "Lzj/cb$f;", "revealAction", "Lzj/cb$a;", "applyAction", "Lmd0/dl3;", "view", "<init>", "(Lzj/cb$j;Lzj/cb$f;Lzj/cb$a;Lmd0/dl3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lzj/cb$j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lzj/cb$j;", "b", "Lzj/cb$f;", "()Lzj/cb$f;", "Lzj/cb$a;", "()Lzj/cb$a;", "d", "Lmd0/dl3;", "()Lmd0/dl3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.cb$e, reason: from toString */
    public static final /* data */ class OnShoppingSortAndFilterDialogContainer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Toolbar1 toolbar;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final RevealAction1 revealAction;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final ApplyAction1 applyAction;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final dl3 view;

        public OnShoppingSortAndFilterDialogContainer(Toolbar1 toolbar1, RevealAction1 revealAction1, ApplyAction1 applyAction1, @NotNull dl3 view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.toolbar = toolbar1;
            this.revealAction = revealAction1;
            this.applyAction = applyAction1;
            this.view = view;
        }

        /* renamed from: a, reason: from getter */
        public final ApplyAction1 getApplyAction() {
            return this.applyAction;
        }

        /* renamed from: b, reason: from getter */
        public final RevealAction1 getRevealAction() {
            return this.revealAction;
        }

        /* renamed from: c, reason: from getter */
        public final Toolbar1 getToolbar() {
            return this.toolbar;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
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
            return Intrinsics.m123810e(this.toolbar, onShoppingSortAndFilterDialogContainer.toolbar) && Intrinsics.m123810e(this.revealAction, onShoppingSortAndFilterDialogContainer.revealAction) && Intrinsics.m123810e(this.applyAction, onShoppingSortAndFilterDialogContainer.applyAction) && this.view == onShoppingSortAndFilterDialogContainer.view;
        }

        public int hashCode() {
            Toolbar1 toolbar1 = this.toolbar;
            int iHashCode = (toolbar1 == null ? 0 : toolbar1.hashCode()) * 31;
            RevealAction1 revealAction1 = this.revealAction;
            int iHashCode2 = (iHashCode + (revealAction1 == null ? 0 : revealAction1.hashCode())) * 31;
            ApplyAction1 applyAction1 = this.applyAction;
            return ((iHashCode2 + (applyAction1 != null ? applyAction1.hashCode() : 0)) * 31) + this.view.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnShoppingSortAndFilterDialogContainer(toolbar=" + this.toolbar + ", revealAction=" + this.revealAction + ", applyAction=" + this.applyAction + ", view=" + this.view + ")";
        }
    }

    /* compiled from: ShoppingSortAndFilters.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/cb$f;", "", "", "__typename", "Lzj/ad;", "uiFloatingActionButton", "<init>", "(Ljava/lang/String;Lzj/ad;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/ad;", "()Lzj/ad;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.cb$f, reason: from toString */
    public static final /* data */ class RevealAction1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UiFloatingActionButton uiFloatingActionButton;

        public RevealAction1(@NotNull String __typename, @NotNull UiFloatingActionButton uiFloatingActionButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uiFloatingActionButton, "uiFloatingActionButton");
            this.__typename = __typename;
            this.uiFloatingActionButton = uiFloatingActionButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UiFloatingActionButton getUiFloatingActionButton() {
            return this.uiFloatingActionButton;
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
            if (!(other instanceof RevealAction1)) {
                return false;
            }
            RevealAction1 revealAction1 = (RevealAction1) other;
            return Intrinsics.m123810e(this.__typename, revealAction1.__typename) && Intrinsics.m123810e(this.uiFloatingActionButton, revealAction1.uiFloatingActionButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uiFloatingActionButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "RevealAction1(__typename=" + this.__typename + ", uiFloatingActionButton=" + this.uiFloatingActionButton + ")";
        }
    }

    /* compiled from: ShoppingSortAndFilters.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/cb$g;", "", "", "__typename", "Lzj/ad;", "uiFloatingActionButton", "<init>", "(Ljava/lang/String;Lzj/ad;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/ad;", "()Lzj/ad;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.cb$g, reason: from toString */
    public static final /* data */ class RevealAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UiFloatingActionButton uiFloatingActionButton;

        public RevealAction(@NotNull String __typename, @NotNull UiFloatingActionButton uiFloatingActionButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uiFloatingActionButton, "uiFloatingActionButton");
            this.__typename = __typename;
            this.uiFloatingActionButton = uiFloatingActionButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UiFloatingActionButton getUiFloatingActionButton() {
            return this.uiFloatingActionButton;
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
            if (!(other instanceof RevealAction)) {
                return false;
            }
            RevealAction revealAction = (RevealAction) other;
            return Intrinsics.m123810e(this.__typename, revealAction.__typename) && Intrinsics.m123810e(this.uiFloatingActionButton, revealAction.uiFloatingActionButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uiFloatingActionButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "RevealAction(__typename=" + this.__typename + ", uiFloatingActionButton=" + this.uiFloatingActionButton + ")";
        }
    }

    /* compiled from: ShoppingSortAndFilters.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/cb$h;", "", "", "__typename", "Lzj/pa;", "shoppingSortAndFilterSection", "<init>", "(Ljava/lang/String;Lzj/pa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/pa;", "()Lzj/pa;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.cb$h, reason: from toString */
    public static final /* data */ class SortSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingSortAndFilterSection shoppingSortAndFilterSection;

        public SortSection(@NotNull String __typename, @NotNull ShoppingSortAndFilterSection shoppingSortAndFilterSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingSortAndFilterSection, "shoppingSortAndFilterSection");
            this.__typename = __typename;
            this.shoppingSortAndFilterSection = shoppingSortAndFilterSection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingSortAndFilterSection getShoppingSortAndFilterSection() {
            return this.shoppingSortAndFilterSection;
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
            if (!(other instanceof SortSection)) {
                return false;
            }
            SortSection sortSection = (SortSection) other;
            return Intrinsics.m123810e(this.__typename, sortSection.__typename) && Intrinsics.m123810e(this.shoppingSortAndFilterSection, sortSection.shoppingSortAndFilterSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingSortAndFilterSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "SortSection(__typename=" + this.__typename + ", shoppingSortAndFilterSection=" + this.shoppingSortAndFilterSection + ")";
        }
    }

    /* compiled from: ShoppingSortAndFilters.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lzj/cb$i;", "", "", Element.JSON_PROPERTY_KEY, "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.cb$i, reason: from toString */
    public static final /* data */ class TnlField {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String key;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public TnlField(@NotNull String key, @NotNull String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this.key = key;
            this.value = value;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TnlField)) {
                return false;
            }
            TnlField tnlField = (TnlField) other;
            return Intrinsics.m123810e(this.key, tnlField.key) && Intrinsics.m123810e(this.value, tnlField.value);
        }

        public int hashCode() {
            return (this.key.hashCode() * 31) + this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "TnlField(key=" + this.key + ", value=" + this.value + ")";
        }
    }

    /* compiled from: ShoppingSortAndFilters.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/cb$j;", "", "", "__typename", "Lzj/fd;", "uiToolbar", "<init>", "(Ljava/lang/String;Lzj/fd;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/fd;", "()Lzj/fd;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.cb$j, reason: from toString */
    public static final /* data */ class Toolbar1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UiToolbar uiToolbar;

        public Toolbar1(@NotNull String __typename, @NotNull UiToolbar uiToolbar) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uiToolbar, "uiToolbar");
            this.__typename = __typename;
            this.uiToolbar = uiToolbar;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UiToolbar getUiToolbar() {
            return this.uiToolbar;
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
            if (!(other instanceof Toolbar1)) {
                return false;
            }
            Toolbar1 toolbar1 = (Toolbar1) other;
            return Intrinsics.m123810e(this.__typename, toolbar1.__typename) && Intrinsics.m123810e(this.uiToolbar, toolbar1.uiToolbar);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uiToolbar.hashCode();
        }

        @NotNull
        public String toString() {
            return "Toolbar1(__typename=" + this.__typename + ", uiToolbar=" + this.uiToolbar + ")";
        }
    }

    /* compiled from: ShoppingSortAndFilters.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/cb$k;", "", "", "__typename", "Lzj/fd;", "uiToolbar", "<init>", "(Ljava/lang/String;Lzj/fd;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/fd;", "()Lzj/fd;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.cb$k, reason: from toString */
    public static final /* data */ class Toolbar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UiToolbar uiToolbar;

        public Toolbar(@NotNull String __typename, @NotNull UiToolbar uiToolbar) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uiToolbar, "uiToolbar");
            this.__typename = __typename;
            this.uiToolbar = uiToolbar;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UiToolbar getUiToolbar() {
            return this.uiToolbar;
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
            return Intrinsics.m123810e(this.__typename, toolbar.__typename) && Intrinsics.m123810e(this.uiToolbar, toolbar.uiToolbar);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uiToolbar.hashCode();
        }

        @NotNull
        public String toString() {
            return "Toolbar(__typename=" + this.__typename + ", uiToolbar=" + this.uiToolbar + ")";
        }
    }

    public ShoppingSortAndFilters(@NotNull String __typename, Toolbar toolbar, RevealAction revealAction, ApplyAction applyAction, List<FilterSection> list, List<SortSection> list2, List<Container> list3, List<TnlField> list4, String str, @NotNull QuickAccessFiltersOnShoppingSortAndFilters quickAccessFiltersOnShoppingSortAndFilters) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(quickAccessFiltersOnShoppingSortAndFilters, "quickAccessFiltersOnShoppingSortAndFilters");
        this.__typename = __typename;
        this.toolbar = toolbar;
        this.revealAction = revealAction;
        this.applyAction = applyAction;
        this.filterSections = list;
        this.sortSections = list2;
        this.containers = list3;
        this.tnlFields = list4;
        this.footerLabel = str;
        this.quickAccessFiltersOnShoppingSortAndFilters = quickAccessFiltersOnShoppingSortAndFilters;
    }

    /* renamed from: b */
    public static /* synthetic */ ShoppingSortAndFilters m275024b(ShoppingSortAndFilters shoppingSortAndFilters, String str, Toolbar toolbar, RevealAction revealAction, ApplyAction applyAction, List list, List list2, List list3, List list4, String str2, QuickAccessFiltersOnShoppingSortAndFilters c87815v3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = shoppingSortAndFilters.__typename;
        }
        if ((i14 & 2) != 0) {
            toolbar = shoppingSortAndFilters.toolbar;
        }
        if ((i14 & 4) != 0) {
            revealAction = shoppingSortAndFilters.revealAction;
        }
        if ((i14 & 8) != 0) {
            applyAction = shoppingSortAndFilters.applyAction;
        }
        if ((i14 & 16) != 0) {
            list = shoppingSortAndFilters.filterSections;
        }
        if ((i14 & 32) != 0) {
            list2 = shoppingSortAndFilters.sortSections;
        }
        if ((i14 & 64) != 0) {
            list3 = shoppingSortAndFilters.containers;
        }
        if ((i14 & 128) != 0) {
            list4 = shoppingSortAndFilters.tnlFields;
        }
        if ((i14 & 256) != 0) {
            str2 = shoppingSortAndFilters.footerLabel;
        }
        if ((i14 & 512) != 0) {
            c87815v3 = shoppingSortAndFilters.quickAccessFiltersOnShoppingSortAndFilters;
        }
        String str3 = str2;
        QuickAccessFiltersOnShoppingSortAndFilters c87815v32 = c87815v3;
        List list5 = list3;
        List list6 = list4;
        List list7 = list;
        List list8 = list2;
        return shoppingSortAndFilters.m275025a(str, toolbar, revealAction, applyAction, list7, list8, list5, list6, str3, c87815v32);
    }

    @NotNull
    /* renamed from: a */
    public final ShoppingSortAndFilters m275025a(@NotNull String __typename, Toolbar toolbar, RevealAction revealAction, ApplyAction applyAction, List<FilterSection> filterSections, List<SortSection> sortSections, List<Container> containers, List<TnlField> tnlFields, String footerLabel, @NotNull QuickAccessFiltersOnShoppingSortAndFilters quickAccessFiltersOnShoppingSortAndFilters) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(quickAccessFiltersOnShoppingSortAndFilters, "quickAccessFiltersOnShoppingSortAndFilters");
        return new ShoppingSortAndFilters(__typename, toolbar, revealAction, applyAction, filterSections, sortSections, containers, tnlFields, footerLabel, quickAccessFiltersOnShoppingSortAndFilters);
    }

    /* renamed from: c, reason: from getter */
    public final ApplyAction getApplyAction() {
        return this.applyAction;
    }

    /* renamed from: d */
    public final List<Container> m275027d() {
        return this.containers;
    }

    /* renamed from: e */
    public final List<FilterSection> m275028e() {
        return this.filterSections;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShoppingSortAndFilters)) {
            return false;
        }
        ShoppingSortAndFilters shoppingSortAndFilters = (ShoppingSortAndFilters) other;
        return Intrinsics.m123810e(this.__typename, shoppingSortAndFilters.__typename) && Intrinsics.m123810e(this.toolbar, shoppingSortAndFilters.toolbar) && Intrinsics.m123810e(this.revealAction, shoppingSortAndFilters.revealAction) && Intrinsics.m123810e(this.applyAction, shoppingSortAndFilters.applyAction) && Intrinsics.m123810e(this.filterSections, shoppingSortAndFilters.filterSections) && Intrinsics.m123810e(this.sortSections, shoppingSortAndFilters.sortSections) && Intrinsics.m123810e(this.containers, shoppingSortAndFilters.containers) && Intrinsics.m123810e(this.tnlFields, shoppingSortAndFilters.tnlFields) && Intrinsics.m123810e(this.footerLabel, shoppingSortAndFilters.footerLabel) && Intrinsics.m123810e(this.quickAccessFiltersOnShoppingSortAndFilters, shoppingSortAndFilters.quickAccessFiltersOnShoppingSortAndFilters);
    }

    /* renamed from: f, reason: from getter */
    public final String getFooterLabel() {
        return this.footerLabel;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final QuickAccessFiltersOnShoppingSortAndFilters getQuickAccessFiltersOnShoppingSortAndFilters() {
        return this.quickAccessFiltersOnShoppingSortAndFilters;
    }

    /* renamed from: h, reason: from getter */
    public final RevealAction getRevealAction() {
        return this.revealAction;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        Toolbar toolbar = this.toolbar;
        int iHashCode2 = (iHashCode + (toolbar == null ? 0 : toolbar.hashCode())) * 31;
        RevealAction revealAction = this.revealAction;
        int iHashCode3 = (iHashCode2 + (revealAction == null ? 0 : revealAction.hashCode())) * 31;
        ApplyAction applyAction = this.applyAction;
        int iHashCode4 = (iHashCode3 + (applyAction == null ? 0 : applyAction.hashCode())) * 31;
        List<FilterSection> list = this.filterSections;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<SortSection> list2 = this.sortSections;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Container> list3 = this.containers;
        int iHashCode7 = (iHashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<TnlField> list4 = this.tnlFields;
        int iHashCode8 = (iHashCode7 + (list4 == null ? 0 : list4.hashCode())) * 31;
        String str = this.footerLabel;
        return ((iHashCode8 + (str != null ? str.hashCode() : 0)) * 31) + this.quickAccessFiltersOnShoppingSortAndFilters.hashCode();
    }

    /* renamed from: i */
    public final List<SortSection> m275032i() {
        return this.sortSections;
    }

    /* renamed from: j */
    public final List<TnlField> m275033j() {
        return this.tnlFields;
    }

    /* renamed from: k, reason: from getter */
    public final Toolbar getToolbar() {
        return this.toolbar;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "ShoppingSortAndFilters(__typename=" + this.__typename + ", toolbar=" + this.toolbar + ", revealAction=" + this.revealAction + ", applyAction=" + this.applyAction + ", filterSections=" + this.filterSections + ", sortSections=" + this.sortSections + ", containers=" + this.containers + ", tnlFields=" + this.tnlFields + ", footerLabel=" + this.footerLabel + ", quickAccessFiltersOnShoppingSortAndFilters=" + this.quickAccessFiltersOnShoppingSortAndFilters + ")";
    }
}
