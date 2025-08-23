package p511pc;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesButton;
import p378kc.AffiliatesCoachMark;
import p378kc.AffiliatesImpressionAnalyticEvent;
import p378kc.AffiliatesMenu;

/* compiled from: AffiliatesToolboxMenuSuccessResponseFragment.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001:\u0004\u001a\u0018!%B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Lpc/g;", "Lma/m0;", "Lpc/g$c;", "toolboxButton", "Lpc/g$d;", "toolboxCoachMark", "Lpc/g$b;", "menu", "", "Lpc/g$a;", "impressionAnalytics", "<init>", "(Lpc/g$c;Lpc/g$d;Lpc/g$b;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lpc/g$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lpc/g$c;", "e", "Lpc/g$d;", "()Lpc/g$d;", PhoneLaunchActivity.TAG, "Lpc/g$b;", "b", "()Lpc/g$b;", "g", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pc.g, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliatesToolboxMenuSuccessResponseFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final ToolboxButton toolboxButton;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final ToolboxCoachMark toolboxCoachMark;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Menu menu;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ImpressionAnalytic> impressionAnalytics;

    /* compiled from: AffiliatesToolboxMenuSuccessResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpc/g$a;", "", "", "__typename", "Lkc/ke;", "affiliatesImpressionAnalyticEvent", "<init>", "(Ljava/lang/String;Lkc/ke;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/ke;", "()Lkc/ke;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pc.g$a, reason: from toString */
    public static final /* data */ class ImpressionAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent;

        public ImpressionAnalytic(@NotNull String __typename, @NotNull AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesImpressionAnalyticEvent, "affiliatesImpressionAnalyticEvent");
            this.__typename = __typename;
            this.affiliatesImpressionAnalyticEvent = affiliatesImpressionAnalyticEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesImpressionAnalyticEvent getAffiliatesImpressionAnalyticEvent() {
            return this.affiliatesImpressionAnalyticEvent;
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
            if (!(other instanceof ImpressionAnalytic)) {
                return false;
            }
            ImpressionAnalytic impressionAnalytic = (ImpressionAnalytic) other;
            return Intrinsics.m123810e(this.__typename, impressionAnalytic.__typename) && Intrinsics.m123810e(this.affiliatesImpressionAnalyticEvent, impressionAnalytic.affiliatesImpressionAnalyticEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesImpressionAnalyticEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytic(__typename=" + this.__typename + ", affiliatesImpressionAnalyticEvent=" + this.affiliatesImpressionAnalyticEvent + ")";
        }
    }

    /* compiled from: AffiliatesToolboxMenuSuccessResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpc/g$b;", "", "", "__typename", "Lkc/oi;", "affiliatesMenu", "<init>", "(Ljava/lang/String;Lkc/oi;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/oi;", "()Lkc/oi;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pc.g$b, reason: from toString */
    public static final /* data */ class Menu {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesMenu affiliatesMenu;

        public Menu(@NotNull String __typename, @NotNull AffiliatesMenu affiliatesMenu) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesMenu, "affiliatesMenu");
            this.__typename = __typename;
            this.affiliatesMenu = affiliatesMenu;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesMenu getAffiliatesMenu() {
            return this.affiliatesMenu;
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
            if (!(other instanceof Menu)) {
                return false;
            }
            Menu menu = (Menu) other;
            return Intrinsics.m123810e(this.__typename, menu.__typename) && Intrinsics.m123810e(this.affiliatesMenu, menu.affiliatesMenu);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesMenu.hashCode();
        }

        @NotNull
        public String toString() {
            return "Menu(__typename=" + this.__typename + ", affiliatesMenu=" + this.affiliatesMenu + ")";
        }
    }

    /* compiled from: AffiliatesToolboxMenuSuccessResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpc/g$c;", "", "", "__typename", "Lkc/c3;", "affiliatesButton", "<init>", "(Ljava/lang/String;Lkc/c3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/c3;", "()Lkc/c3;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pc.g$c, reason: from toString */
    public static final /* data */ class ToolboxButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesButton affiliatesButton;

        public ToolboxButton(@NotNull String __typename, @NotNull AffiliatesButton affiliatesButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesButton, "affiliatesButton");
            this.__typename = __typename;
            this.affiliatesButton = affiliatesButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesButton getAffiliatesButton() {
            return this.affiliatesButton;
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
            if (!(other instanceof ToolboxButton)) {
                return false;
            }
            ToolboxButton toolboxButton = (ToolboxButton) other;
            return Intrinsics.m123810e(this.__typename, toolboxButton.__typename) && Intrinsics.m123810e(this.affiliatesButton, toolboxButton.affiliatesButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "ToolboxButton(__typename=" + this.__typename + ", affiliatesButton=" + this.affiliatesButton + ")";
        }
    }

    /* compiled from: AffiliatesToolboxMenuSuccessResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpc/g$d;", "", "", "__typename", "Lkc/j4;", "affiliatesCoachMark", "<init>", "(Ljava/lang/String;Lkc/j4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/j4;", "()Lkc/j4;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pc.g$d, reason: from toString */
    public static final /* data */ class ToolboxCoachMark {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesCoachMark affiliatesCoachMark;

        public ToolboxCoachMark(@NotNull String __typename, @NotNull AffiliatesCoachMark affiliatesCoachMark) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesCoachMark, "affiliatesCoachMark");
            this.__typename = __typename;
            this.affiliatesCoachMark = affiliatesCoachMark;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesCoachMark getAffiliatesCoachMark() {
            return this.affiliatesCoachMark;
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
            if (!(other instanceof ToolboxCoachMark)) {
                return false;
            }
            ToolboxCoachMark toolboxCoachMark = (ToolboxCoachMark) other;
            return Intrinsics.m123810e(this.__typename, toolboxCoachMark.__typename) && Intrinsics.m123810e(this.affiliatesCoachMark, toolboxCoachMark.affiliatesCoachMark);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesCoachMark.hashCode();
        }

        @NotNull
        public String toString() {
            return "ToolboxCoachMark(__typename=" + this.__typename + ", affiliatesCoachMark=" + this.affiliatesCoachMark + ")";
        }
    }

    public AffiliatesToolboxMenuSuccessResponseFragment(@NotNull ToolboxButton toolboxButton, @NotNull ToolboxCoachMark toolboxCoachMark, @NotNull Menu menu, @NotNull List<ImpressionAnalytic> impressionAnalytics) {
        Intrinsics.checkNotNullParameter(toolboxButton, "toolboxButton");
        Intrinsics.checkNotNullParameter(toolboxCoachMark, "toolboxCoachMark");
        Intrinsics.checkNotNullParameter(menu, "menu");
        Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
        this.toolboxButton = toolboxButton;
        this.toolboxCoachMark = toolboxCoachMark;
        this.menu = menu;
        this.impressionAnalytics = impressionAnalytics;
    }

    @NotNull
    /* renamed from: a */
    public final List<ImpressionAnalytic> m187114a() {
        return this.impressionAnalytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Menu getMenu() {
        return this.menu;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ToolboxButton getToolboxButton() {
        return this.toolboxButton;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final ToolboxCoachMark getToolboxCoachMark() {
        return this.toolboxCoachMark;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesToolboxMenuSuccessResponseFragment)) {
            return false;
        }
        AffiliatesToolboxMenuSuccessResponseFragment affiliatesToolboxMenuSuccessResponseFragment = (AffiliatesToolboxMenuSuccessResponseFragment) other;
        return Intrinsics.m123810e(this.toolboxButton, affiliatesToolboxMenuSuccessResponseFragment.toolboxButton) && Intrinsics.m123810e(this.toolboxCoachMark, affiliatesToolboxMenuSuccessResponseFragment.toolboxCoachMark) && Intrinsics.m123810e(this.menu, affiliatesToolboxMenuSuccessResponseFragment.menu) && Intrinsics.m123810e(this.impressionAnalytics, affiliatesToolboxMenuSuccessResponseFragment.impressionAnalytics);
    }

    public int hashCode() {
        return (((((this.toolboxButton.hashCode() * 31) + this.toolboxCoachMark.hashCode()) * 31) + this.menu.hashCode()) * 31) + this.impressionAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "AffiliatesToolboxMenuSuccessResponseFragment(toolboxButton=" + this.toolboxButton + ", toolboxCoachMark=" + this.toolboxCoachMark + ", menu=" + this.menu + ", impressionAnalytics=" + this.impressionAnalytics + ")";
    }
}
