package p813zj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.dl3;
import org.jetbrains.annotations.NotNull;

/* compiled from: SortAndFilterModalFooter.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001:\u0004\"\u001b\u0017\u000bB+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ:\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000eR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b \u0010!\u001a\u0004\b\u0017\u0010\u001f¨\u0006#"}, m122960d2 = {"Lzj/gc;", "Lma/m0;", "", "footerLabel", "", "Lzj/gc$b;", "containers", "Lzj/gc$c;", "fallbackApplyAction", "<init>", "(Ljava/lang/String;Ljava/util/List;Lzj/gc$c;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/util/List;Lzj/gc$c;)Lzj/gc;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lzj/gc$c;", "()Lzj/gc$c;", "getFallbackApplyAction$annotations", "()V", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.gc, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class SortAndFilterModalFooter implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String footerLabel;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<Container> containers;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final FallbackApplyAction fallbackApplyAction;

    /* compiled from: SortAndFilterModalFooter.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lzj/gc$a;", "", "", "__typename", "Lzj/ad;", "uiFloatingActionButton", "<init>", "(Ljava/lang/String;Lzj/ad;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lzj/ad;)Lzj/gc$a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Lzj/ad;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lzj/ad;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.gc$a, reason: from toString */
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

        /* renamed from: b */
        public static /* synthetic */ ApplyAction m275398b(ApplyAction applyAction, String str, UiFloatingActionButton uiFloatingActionButton, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = applyAction.__typename;
            }
            if ((i14 & 2) != 0) {
                uiFloatingActionButton = applyAction.uiFloatingActionButton;
            }
            return applyAction.m275399a(str, uiFloatingActionButton);
        }

        @NotNull
        /* renamed from: a */
        public final ApplyAction m275399a(@NotNull String __typename, @NotNull UiFloatingActionButton uiFloatingActionButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uiFloatingActionButton, "uiFloatingActionButton");
            return new ApplyAction(__typename, uiFloatingActionButton);
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final UiFloatingActionButton getUiFloatingActionButton() {
            return this.uiFloatingActionButton;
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

    /* compiled from: SortAndFilterModalFooter.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lzj/gc$b;", "", "", "__typename", "Lzj/gc$d;", "onShoppingSortAndFilterDialogContainer", "<init>", "(Ljava/lang/String;Lzj/gc$d;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lzj/gc$d;)Lzj/gc$b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Lzj/gc$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lzj/gc$d;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.gc$b, reason: from toString */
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

        /* renamed from: b */
        public static /* synthetic */ Container m275402b(Container container, String str, OnShoppingSortAndFilterDialogContainer onShoppingSortAndFilterDialogContainer, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = container.__typename;
            }
            if ((i14 & 2) != 0) {
                onShoppingSortAndFilterDialogContainer = container.onShoppingSortAndFilterDialogContainer;
            }
            return container.m275403a(str, onShoppingSortAndFilterDialogContainer);
        }

        @NotNull
        /* renamed from: a */
        public final Container m275403a(@NotNull String __typename, OnShoppingSortAndFilterDialogContainer onShoppingSortAndFilterDialogContainer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new Container(__typename, onShoppingSortAndFilterDialogContainer);
        }

        /* renamed from: c, reason: from getter */
        public final OnShoppingSortAndFilterDialogContainer getOnShoppingSortAndFilterDialogContainer() {
            return this.onShoppingSortAndFilterDialogContainer;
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

    /* compiled from: SortAndFilterModalFooter.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/gc$c;", "", "", "__typename", "Lzj/ad;", "uiFloatingActionButton", "<init>", "(Ljava/lang/String;Lzj/ad;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/ad;", "()Lzj/ad;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.gc$c, reason: from toString */
    public static final /* data */ class FallbackApplyAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UiFloatingActionButton uiFloatingActionButton;

        public FallbackApplyAction(@NotNull String __typename, @NotNull UiFloatingActionButton uiFloatingActionButton) {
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
            if (!(other instanceof FallbackApplyAction)) {
                return false;
            }
            FallbackApplyAction fallbackApplyAction = (FallbackApplyAction) other;
            return Intrinsics.m123810e(this.__typename, fallbackApplyAction.__typename) && Intrinsics.m123810e(this.uiFloatingActionButton, fallbackApplyAction.uiFloatingActionButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uiFloatingActionButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "FallbackApplyAction(__typename=" + this.__typename + ", uiFloatingActionButton=" + this.uiFloatingActionButton + ")";
        }
    }

    /* compiled from: SortAndFilterModalFooter.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lzj/gc$d;", "", "Lzj/gc$a;", "applyAction", "Lmd0/dl3;", "view", "<init>", "(Lzj/gc$a;Lmd0/dl3;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzj/gc$a;Lmd0/dl3;)Lzj/gc$d;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lzj/gc$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lzj/gc$a;", "b", "Lmd0/dl3;", "d", "()Lmd0/dl3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.gc$d, reason: from toString */
    public static final /* data */ class OnShoppingSortAndFilterDialogContainer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final ApplyAction applyAction;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final dl3 view;

        public OnShoppingSortAndFilterDialogContainer(ApplyAction applyAction, @NotNull dl3 view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.applyAction = applyAction;
            this.view = view;
        }

        /* renamed from: b */
        public static /* synthetic */ OnShoppingSortAndFilterDialogContainer m275408b(OnShoppingSortAndFilterDialogContainer onShoppingSortAndFilterDialogContainer, ApplyAction applyAction, dl3 dl3Var, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                applyAction = onShoppingSortAndFilterDialogContainer.applyAction;
            }
            if ((i14 & 2) != 0) {
                dl3Var = onShoppingSortAndFilterDialogContainer.view;
            }
            return onShoppingSortAndFilterDialogContainer.m275409a(applyAction, dl3Var);
        }

        @NotNull
        /* renamed from: a */
        public final OnShoppingSortAndFilterDialogContainer m275409a(ApplyAction applyAction, @NotNull dl3 view) {
            Intrinsics.checkNotNullParameter(view, "view");
            return new OnShoppingSortAndFilterDialogContainer(applyAction, view);
        }

        /* renamed from: c, reason: from getter */
        public final ApplyAction getApplyAction() {
            return this.applyAction;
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
            return Intrinsics.m123810e(this.applyAction, onShoppingSortAndFilterDialogContainer.applyAction) && this.view == onShoppingSortAndFilterDialogContainer.view;
        }

        public int hashCode() {
            ApplyAction applyAction = this.applyAction;
            return ((applyAction == null ? 0 : applyAction.hashCode()) * 31) + this.view.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnShoppingSortAndFilterDialogContainer(applyAction=" + this.applyAction + ", view=" + this.view + ")";
        }
    }

    public SortAndFilterModalFooter(String str, List<Container> list, FallbackApplyAction fallbackApplyAction) {
        this.footerLabel = str;
        this.containers = list;
        this.fallbackApplyAction = fallbackApplyAction;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ SortAndFilterModalFooter m275393b(SortAndFilterModalFooter sortAndFilterModalFooter, String str, List list, FallbackApplyAction fallbackApplyAction, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sortAndFilterModalFooter.footerLabel;
        }
        if ((i14 & 2) != 0) {
            list = sortAndFilterModalFooter.containers;
        }
        if ((i14 & 4) != 0) {
            fallbackApplyAction = sortAndFilterModalFooter.fallbackApplyAction;
        }
        return sortAndFilterModalFooter.m275394a(str, list, fallbackApplyAction);
    }

    @NotNull
    /* renamed from: a */
    public final SortAndFilterModalFooter m275394a(String footerLabel, List<Container> containers, FallbackApplyAction fallbackApplyAction) {
        return new SortAndFilterModalFooter(footerLabel, containers, fallbackApplyAction);
    }

    /* renamed from: c */
    public final List<Container> m275395c() {
        return this.containers;
    }

    /* renamed from: d, reason: from getter */
    public final FallbackApplyAction getFallbackApplyAction() {
        return this.fallbackApplyAction;
    }

    /* renamed from: e, reason: from getter */
    public final String getFooterLabel() {
        return this.footerLabel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SortAndFilterModalFooter)) {
            return false;
        }
        SortAndFilterModalFooter sortAndFilterModalFooter = (SortAndFilterModalFooter) other;
        return Intrinsics.m123810e(this.footerLabel, sortAndFilterModalFooter.footerLabel) && Intrinsics.m123810e(this.containers, sortAndFilterModalFooter.containers) && Intrinsics.m123810e(this.fallbackApplyAction, sortAndFilterModalFooter.fallbackApplyAction);
    }

    public int hashCode() {
        String str = this.footerLabel;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Container> list = this.containers;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        FallbackApplyAction fallbackApplyAction = this.fallbackApplyAction;
        return iHashCode2 + (fallbackApplyAction != null ? fallbackApplyAction.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SortAndFilterModalFooter(footerLabel=" + this.footerLabel + ", containers=" + this.containers + ", fallbackApplyAction=" + this.fallbackApplyAction + ")";
    }
}
