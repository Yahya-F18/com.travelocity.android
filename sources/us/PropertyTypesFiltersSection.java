package us;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ge.EgdsCardCarouselItem;
import ge.EgdsHeading;
import ge.HomeCarouselItem;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyTypesFiltersSection.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001:\u0007 \u001e'),%\"BW\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001e\u0010$R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001f\u001a\u0004\b)\u0010!R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b%\u00100R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b\"\u00103¨\u00064"}, m122960d2 = {"Lus/l1;", "Lma/m0;", "", "Lus/l1$c;", "filterItems", "Lus/l1$d;", "heading", "Lus/l1$g;", "subheading", "Lus/l1$a;", OTUXParamsKeys.OT_UX_BUTTONS, "Lus/l1$b;", "dismissAction", "Lus/l1$f;", "prevButton", "Lus/l1$e;", "impressionTracking", "<init>", "(Ljava/util/List;Lus/l1$d;Lus/l1$g;Ljava/util/List;Lus/l1$b;Lus/l1$f;Lus/l1$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "e", "Lus/l1$d;", "()Lus/l1$d;", PhoneLaunchActivity.TAG, "Lus/l1$g;", "g", "()Lus/l1$g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "h", "Lus/l1$b;", "b", "()Lus/l1$b;", "i", "Lus/l1$f;", "()Lus/l1$f;", "j", "Lus/l1$e;", "()Lus/l1$e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: us.l1, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class PropertyTypesFiltersSection implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<FilterItem> filterItems;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Heading heading;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Subheading subheading;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Button> buttons;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final DismissAction dismissAction;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final PrevButton prevButton;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final ImpressionTracking impressionTracking;

    /* compiled from: PropertyTypesFiltersSection.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lus/l1$a;", "", "", "__typename", "Lus/t0;", "homeUiPrimaryButton", "Lus/y0;", "homeUiSecondaryButton", "<init>", "(Ljava/lang/String;Lus/t0;Lus/y0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lus/t0;", "()Lus/t0;", "Lus/y0;", "()Lus/y0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: us.l1$a, reason: from toString */
    public static final /* data */ class Button {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final HomeUiPrimaryButton homeUiPrimaryButton;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final HomeUiSecondaryButton homeUiSecondaryButton;

        public Button(@NotNull String __typename, HomeUiPrimaryButton homeUiPrimaryButton, HomeUiSecondaryButton homeUiSecondaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.homeUiPrimaryButton = homeUiPrimaryButton;
            this.homeUiSecondaryButton = homeUiSecondaryButton;
        }

        /* renamed from: a, reason: from getter */
        public final HomeUiPrimaryButton getHomeUiPrimaryButton() {
            return this.homeUiPrimaryButton;
        }

        /* renamed from: b, reason: from getter */
        public final HomeUiSecondaryButton getHomeUiSecondaryButton() {
            return this.homeUiSecondaryButton;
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
            if (!(other instanceof Button)) {
                return false;
            }
            Button button = (Button) other;
            return Intrinsics.m123810e(this.__typename, button.__typename) && Intrinsics.m123810e(this.homeUiPrimaryButton, button.homeUiPrimaryButton) && Intrinsics.m123810e(this.homeUiSecondaryButton, button.homeUiSecondaryButton);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            HomeUiPrimaryButton homeUiPrimaryButton = this.homeUiPrimaryButton;
            int iHashCode2 = (iHashCode + (homeUiPrimaryButton == null ? 0 : homeUiPrimaryButton.hashCode())) * 31;
            HomeUiSecondaryButton homeUiSecondaryButton = this.homeUiSecondaryButton;
            return iHashCode2 + (homeUiSecondaryButton != null ? homeUiSecondaryButton.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Button(__typename=" + this.__typename + ", homeUiPrimaryButton=" + this.homeUiPrimaryButton + ", homeUiSecondaryButton=" + this.homeUiSecondaryButton + ")";
        }
    }

    /* compiled from: PropertyTypesFiltersSection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lus/l1$b;", "", "", "__typename", "Lus/w;", "homeDismissAction", "<init>", "(Ljava/lang/String;Lus/w;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lus/w;", "()Lus/w;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: us.l1$b, reason: from toString */
    public static final /* data */ class DismissAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final HomeDismissAction homeDismissAction;

        public DismissAction(@NotNull String __typename, @NotNull HomeDismissAction homeDismissAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(homeDismissAction, "homeDismissAction");
            this.__typename = __typename;
            this.homeDismissAction = homeDismissAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final HomeDismissAction getHomeDismissAction() {
            return this.homeDismissAction;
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
            if (!(other instanceof DismissAction)) {
                return false;
            }
            DismissAction dismissAction = (DismissAction) other;
            return Intrinsics.m123810e(this.__typename, dismissAction.__typename) && Intrinsics.m123810e(this.homeDismissAction, dismissAction.homeDismissAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.homeDismissAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "DismissAction(__typename=" + this.__typename + ", homeDismissAction=" + this.homeDismissAction + ")";
        }
    }

    /* compiled from: PropertyTypesFiltersSection.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lus/l1$c;", "", "", "__typename", "Lge/q1;", "egdsCardCarouselItem", "Lge/yb;", "homeCarouselItem", "<init>", "(Ljava/lang/String;Lge/q1;Lge/yb;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lge/q1;", "()Lge/q1;", "Lge/yb;", "()Lge/yb;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: us.l1$c, reason: from toString */
    public static final /* data */ class FilterItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsCardCarouselItem egdsCardCarouselItem;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final HomeCarouselItem homeCarouselItem;

        public FilterItem(@NotNull String __typename, EgdsCardCarouselItem egdsCardCarouselItem, HomeCarouselItem homeCarouselItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsCardCarouselItem = egdsCardCarouselItem;
            this.homeCarouselItem = homeCarouselItem;
        }

        /* renamed from: a, reason: from getter */
        public final EgdsCardCarouselItem getEgdsCardCarouselItem() {
            return this.egdsCardCarouselItem;
        }

        /* renamed from: b, reason: from getter */
        public final HomeCarouselItem getHomeCarouselItem() {
            return this.homeCarouselItem;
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
            if (!(other instanceof FilterItem)) {
                return false;
            }
            FilterItem filterItem = (FilterItem) other;
            return Intrinsics.m123810e(this.__typename, filterItem.__typename) && Intrinsics.m123810e(this.egdsCardCarouselItem, filterItem.egdsCardCarouselItem) && Intrinsics.m123810e(this.homeCarouselItem, filterItem.homeCarouselItem);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsCardCarouselItem egdsCardCarouselItem = this.egdsCardCarouselItem;
            int iHashCode2 = (iHashCode + (egdsCardCarouselItem == null ? 0 : egdsCardCarouselItem.hashCode())) * 31;
            HomeCarouselItem homeCarouselItem = this.homeCarouselItem;
            return iHashCode2 + (homeCarouselItem != null ? homeCarouselItem.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FilterItem(__typename=" + this.__typename + ", egdsCardCarouselItem=" + this.egdsCardCarouselItem + ", homeCarouselItem=" + this.homeCarouselItem + ")";
        }
    }

    /* compiled from: PropertyTypesFiltersSection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lus/l1$d;", "", "", "__typename", "Lge/g4;", "egdsHeading", "<init>", "(Ljava/lang/String;Lge/g4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/g4;", "()Lge/g4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: us.l1$d, reason: from toString */
    public static final /* data */ class Heading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsHeading egdsHeading;

        public Heading(@NotNull String __typename, @NotNull EgdsHeading egdsHeading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsHeading, "egdsHeading");
            this.__typename = __typename;
            this.egdsHeading = egdsHeading;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsHeading getEgdsHeading() {
            return this.egdsHeading;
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
            if (!(other instanceof Heading)) {
                return false;
            }
            Heading heading = (Heading) other;
            return Intrinsics.m123810e(this.__typename, heading.__typename) && Intrinsics.m123810e(this.egdsHeading, heading.egdsHeading);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsHeading.hashCode();
        }

        @NotNull
        public String toString() {
            return "Heading(__typename=" + this.__typename + ", egdsHeading=" + this.egdsHeading + ")";
        }
    }

    /* compiled from: PropertyTypesFiltersSection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lus/l1$e;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: us.l1$e, reason: from toString */
    public static final /* data */ class ImpressionTracking {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public ImpressionTracking(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof ImpressionTracking)) {
                return false;
            }
            ImpressionTracking impressionTracking = (ImpressionTracking) other;
            return Intrinsics.m123810e(this.__typename, impressionTracking.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, impressionTracking.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionTracking(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: PropertyTypesFiltersSection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lus/l1$f;", "", "", "__typename", "Lus/a0;", "homeOverlayButton", "<init>", "(Ljava/lang/String;Lus/a0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lus/a0;", "()Lus/a0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: us.l1$f, reason: from toString */
    public static final /* data */ class PrevButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final HomeOverlayButton homeOverlayButton;

        public PrevButton(@NotNull String __typename, HomeOverlayButton homeOverlayButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.homeOverlayButton = homeOverlayButton;
        }

        /* renamed from: a, reason: from getter */
        public final HomeOverlayButton getHomeOverlayButton() {
            return this.homeOverlayButton;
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
            if (!(other instanceof PrevButton)) {
                return false;
            }
            PrevButton prevButton = (PrevButton) other;
            return Intrinsics.m123810e(this.__typename, prevButton.__typename) && Intrinsics.m123810e(this.homeOverlayButton, prevButton.homeOverlayButton);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            HomeOverlayButton homeOverlayButton = this.homeOverlayButton;
            return iHashCode + (homeOverlayButton == null ? 0 : homeOverlayButton.hashCode());
        }

        @NotNull
        public String toString() {
            return "PrevButton(__typename=" + this.__typename + ", homeOverlayButton=" + this.homeOverlayButton + ")";
        }
    }

    /* compiled from: PropertyTypesFiltersSection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lus/l1$g;", "", "", "__typename", "Lge/g4;", "egdsHeading", "<init>", "(Ljava/lang/String;Lge/g4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/g4;", "()Lge/g4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: us.l1$g, reason: from toString */
    public static final /* data */ class Subheading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsHeading egdsHeading;

        public Subheading(@NotNull String __typename, @NotNull EgdsHeading egdsHeading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsHeading, "egdsHeading");
            this.__typename = __typename;
            this.egdsHeading = egdsHeading;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsHeading getEgdsHeading() {
            return this.egdsHeading;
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
            if (!(other instanceof Subheading)) {
                return false;
            }
            Subheading subheading = (Subheading) other;
            return Intrinsics.m123810e(this.__typename, subheading.__typename) && Intrinsics.m123810e(this.egdsHeading, subheading.egdsHeading);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsHeading.hashCode();
        }

        @NotNull
        public String toString() {
            return "Subheading(__typename=" + this.__typename + ", egdsHeading=" + this.egdsHeading + ")";
        }
    }

    public PropertyTypesFiltersSection(List<FilterItem> list, Heading heading, Subheading subheading, @NotNull List<Button> buttons, DismissAction dismissAction, PrevButton prevButton, ImpressionTracking impressionTracking) {
        Intrinsics.checkNotNullParameter(buttons, "buttons");
        this.filterItems = list;
        this.heading = heading;
        this.subheading = subheading;
        this.buttons = buttons;
        this.dismissAction = dismissAction;
        this.prevButton = prevButton;
        this.impressionTracking = impressionTracking;
    }

    @NotNull
    /* renamed from: a */
    public final List<Button> m239276a() {
        return this.buttons;
    }

    /* renamed from: b, reason: from getter */
    public final DismissAction getDismissAction() {
        return this.dismissAction;
    }

    /* renamed from: c */
    public final List<FilterItem> m239278c() {
        return this.filterItems;
    }

    /* renamed from: d, reason: from getter */
    public final Heading getHeading() {
        return this.heading;
    }

    /* renamed from: e, reason: from getter */
    public final ImpressionTracking getImpressionTracking() {
        return this.impressionTracking;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyTypesFiltersSection)) {
            return false;
        }
        PropertyTypesFiltersSection propertyTypesFiltersSection = (PropertyTypesFiltersSection) other;
        return Intrinsics.m123810e(this.filterItems, propertyTypesFiltersSection.filterItems) && Intrinsics.m123810e(this.heading, propertyTypesFiltersSection.heading) && Intrinsics.m123810e(this.subheading, propertyTypesFiltersSection.subheading) && Intrinsics.m123810e(this.buttons, propertyTypesFiltersSection.buttons) && Intrinsics.m123810e(this.dismissAction, propertyTypesFiltersSection.dismissAction) && Intrinsics.m123810e(this.prevButton, propertyTypesFiltersSection.prevButton) && Intrinsics.m123810e(this.impressionTracking, propertyTypesFiltersSection.impressionTracking);
    }

    /* renamed from: f, reason: from getter */
    public final PrevButton getPrevButton() {
        return this.prevButton;
    }

    /* renamed from: g, reason: from getter */
    public final Subheading getSubheading() {
        return this.subheading;
    }

    public int hashCode() {
        List<FilterItem> list = this.filterItems;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Heading heading = this.heading;
        int iHashCode2 = (iHashCode + (heading == null ? 0 : heading.hashCode())) * 31;
        Subheading subheading = this.subheading;
        int iHashCode3 = (((iHashCode2 + (subheading == null ? 0 : subheading.hashCode())) * 31) + this.buttons.hashCode()) * 31;
        DismissAction dismissAction = this.dismissAction;
        int iHashCode4 = (iHashCode3 + (dismissAction == null ? 0 : dismissAction.hashCode())) * 31;
        PrevButton prevButton = this.prevButton;
        int iHashCode5 = (iHashCode4 + (prevButton == null ? 0 : prevButton.hashCode())) * 31;
        ImpressionTracking impressionTracking = this.impressionTracking;
        return iHashCode5 + (impressionTracking != null ? impressionTracking.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PropertyTypesFiltersSection(filterItems=" + this.filterItems + ", heading=" + this.heading + ", subheading=" + this.subheading + ", buttons=" + this.buttons + ", dismissAction=" + this.dismissAction + ", prevButton=" + this.prevButton + ", impressionTracking=" + this.impressionTracking + ")";
    }
}
