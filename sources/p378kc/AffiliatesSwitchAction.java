package p378kc;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsToast;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesSwitchAction.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001:\r),/34\u001e#1!%5\u001c\u001fBK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010'\u001a\u0004\b\u001c\u0010(R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001f\u0010+R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b#\u0010.R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102¨\u00066"}, m122960d2 = {"Lkc/xr;", "Lma/m0;", "", "__typename", "Lkc/xr$h;", "onAffiliatesAddCollectionToListAction", "Lkc/xr$i;", "onAffiliatesRemoveCollectionFromListAction", "Lkc/xr$j;", "onAffiliatesShowCreateTagFormAction", "Lkc/xr$k;", "onAffiliatesShowDescriptiveLinkFormAction", "Lkc/xr$l;", "onAffiliatesShowVanityLinkFormAction", "Lkc/xr$g;", "onAffiliatesAddCollectionItemToRemovalListAction", "<init>", "(Ljava/lang/String;Lkc/xr$h;Lkc/xr$i;Lkc/xr$j;Lkc/xr$k;Lkc/xr$l;Lkc/xr$g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "g", "e", "Lkc/xr$h;", "b", "()Lkc/xr$h;", PhoneLaunchActivity.TAG, "Lkc/xr$i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkc/xr$i;", "Lkc/xr$j;", "()Lkc/xr$j;", "h", "Lkc/xr$k;", "()Lkc/xr$k;", "i", "Lkc/xr$l;", "()Lkc/xr$l;", "j", "Lkc/xr$g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkc/xr$g;", "k", "l", "m", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.xr, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliatesSwitchAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final OnAffiliatesAddCollectionToListAction onAffiliatesAddCollectionToListAction;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final OnAffiliatesRemoveCollectionFromListAction onAffiliatesRemoveCollectionFromListAction;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final OnAffiliatesShowCreateTagFormAction onAffiliatesShowCreateTagFormAction;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final OnAffiliatesShowDescriptiveLinkFormAction onAffiliatesShowDescriptiveLinkFormAction;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final OnAffiliatesShowVanityLinkFormAction onAffiliatesShowVanityLinkFormAction;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final OnAffiliatesAddCollectionItemToRemovalListAction onAffiliatesAddCollectionItemToRemovalListAction;

    /* compiled from: AffiliatesSwitchAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/xr$a;", "", "", "__typename", "Lkc/o2;", "affiliatesAnalyticEvent", "<init>", "(Ljava/lang/String;Lkc/o2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/o2;", "()Lkc/o2;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.xr$a, reason: from toString */
    public static final /* data */ class Analytic1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesAnalyticEvent affiliatesAnalyticEvent;

        public Analytic1(@NotNull String __typename, @NotNull AffiliatesAnalyticEvent affiliatesAnalyticEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesAnalyticEvent, "affiliatesAnalyticEvent");
            this.__typename = __typename;
            this.affiliatesAnalyticEvent = affiliatesAnalyticEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesAnalyticEvent getAffiliatesAnalyticEvent() {
            return this.affiliatesAnalyticEvent;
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
            if (!(other instanceof Analytic1)) {
                return false;
            }
            Analytic1 analytic1 = (Analytic1) other;
            return Intrinsics.m123810e(this.__typename, analytic1.__typename) && Intrinsics.m123810e(this.affiliatesAnalyticEvent, analytic1.affiliatesAnalyticEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesAnalyticEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytic1(__typename=" + this.__typename + ", affiliatesAnalyticEvent=" + this.affiliatesAnalyticEvent + ")";
        }
    }

    /* compiled from: AffiliatesSwitchAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/xr$b;", "", "", "__typename", "Lkc/o2;", "affiliatesAnalyticEvent", "<init>", "(Ljava/lang/String;Lkc/o2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/o2;", "()Lkc/o2;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.xr$b, reason: from toString */
    public static final /* data */ class Analytic2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesAnalyticEvent affiliatesAnalyticEvent;

        public Analytic2(@NotNull String __typename, @NotNull AffiliatesAnalyticEvent affiliatesAnalyticEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesAnalyticEvent, "affiliatesAnalyticEvent");
            this.__typename = __typename;
            this.affiliatesAnalyticEvent = affiliatesAnalyticEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesAnalyticEvent getAffiliatesAnalyticEvent() {
            return this.affiliatesAnalyticEvent;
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
            if (!(other instanceof Analytic2)) {
                return false;
            }
            Analytic2 analytic2 = (Analytic2) other;
            return Intrinsics.m123810e(this.__typename, analytic2.__typename) && Intrinsics.m123810e(this.affiliatesAnalyticEvent, analytic2.affiliatesAnalyticEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesAnalyticEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytic2(__typename=" + this.__typename + ", affiliatesAnalyticEvent=" + this.affiliatesAnalyticEvent + ")";
        }
    }

    /* compiled from: AffiliatesSwitchAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/xr$c;", "", "", "__typename", "Lkc/o2;", "affiliatesAnalyticEvent", "<init>", "(Ljava/lang/String;Lkc/o2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/o2;", "()Lkc/o2;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.xr$c, reason: from toString */
    public static final /* data */ class Analytic3 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesAnalyticEvent affiliatesAnalyticEvent;

        public Analytic3(@NotNull String __typename, @NotNull AffiliatesAnalyticEvent affiliatesAnalyticEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesAnalyticEvent, "affiliatesAnalyticEvent");
            this.__typename = __typename;
            this.affiliatesAnalyticEvent = affiliatesAnalyticEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesAnalyticEvent getAffiliatesAnalyticEvent() {
            return this.affiliatesAnalyticEvent;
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
            if (!(other instanceof Analytic3)) {
                return false;
            }
            Analytic3 analytic3 = (Analytic3) other;
            return Intrinsics.m123810e(this.__typename, analytic3.__typename) && Intrinsics.m123810e(this.affiliatesAnalyticEvent, analytic3.affiliatesAnalyticEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesAnalyticEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytic3(__typename=" + this.__typename + ", affiliatesAnalyticEvent=" + this.affiliatesAnalyticEvent + ")";
        }
    }

    /* compiled from: AffiliatesSwitchAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/xr$d;", "", "", "__typename", "Lkc/o2;", "affiliatesAnalyticEvent", "<init>", "(Ljava/lang/String;Lkc/o2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/o2;", "()Lkc/o2;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.xr$d, reason: from toString */
    public static final /* data */ class Analytic4 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesAnalyticEvent affiliatesAnalyticEvent;

        public Analytic4(@NotNull String __typename, @NotNull AffiliatesAnalyticEvent affiliatesAnalyticEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesAnalyticEvent, "affiliatesAnalyticEvent");
            this.__typename = __typename;
            this.affiliatesAnalyticEvent = affiliatesAnalyticEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesAnalyticEvent getAffiliatesAnalyticEvent() {
            return this.affiliatesAnalyticEvent;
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
            if (!(other instanceof Analytic4)) {
                return false;
            }
            Analytic4 analytic4 = (Analytic4) other;
            return Intrinsics.m123810e(this.__typename, analytic4.__typename) && Intrinsics.m123810e(this.affiliatesAnalyticEvent, analytic4.affiliatesAnalyticEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesAnalyticEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytic4(__typename=" + this.__typename + ", affiliatesAnalyticEvent=" + this.affiliatesAnalyticEvent + ")";
        }
    }

    /* compiled from: AffiliatesSwitchAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/xr$e;", "", "", "__typename", "Lkc/o2;", "affiliatesAnalyticEvent", "<init>", "(Ljava/lang/String;Lkc/o2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/o2;", "()Lkc/o2;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.xr$e, reason: from toString */
    public static final /* data */ class Analytic5 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesAnalyticEvent affiliatesAnalyticEvent;

        public Analytic5(@NotNull String __typename, @NotNull AffiliatesAnalyticEvent affiliatesAnalyticEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesAnalyticEvent, "affiliatesAnalyticEvent");
            this.__typename = __typename;
            this.affiliatesAnalyticEvent = affiliatesAnalyticEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesAnalyticEvent getAffiliatesAnalyticEvent() {
            return this.affiliatesAnalyticEvent;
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
            if (!(other instanceof Analytic5)) {
                return false;
            }
            Analytic5 analytic5 = (Analytic5) other;
            return Intrinsics.m123810e(this.__typename, analytic5.__typename) && Intrinsics.m123810e(this.affiliatesAnalyticEvent, analytic5.affiliatesAnalyticEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesAnalyticEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytic5(__typename=" + this.__typename + ", affiliatesAnalyticEvent=" + this.affiliatesAnalyticEvent + ")";
        }
    }

    /* compiled from: AffiliatesSwitchAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/xr$f;", "", "", "__typename", "Lkc/o2;", "affiliatesAnalyticEvent", "<init>", "(Ljava/lang/String;Lkc/o2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/o2;", "()Lkc/o2;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.xr$f, reason: from toString */
    public static final /* data */ class Analytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesAnalyticEvent affiliatesAnalyticEvent;

        public Analytic(@NotNull String __typename, @NotNull AffiliatesAnalyticEvent affiliatesAnalyticEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesAnalyticEvent, "affiliatesAnalyticEvent");
            this.__typename = __typename;
            this.affiliatesAnalyticEvent = affiliatesAnalyticEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesAnalyticEvent getAffiliatesAnalyticEvent() {
            return this.affiliatesAnalyticEvent;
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
            if (!(other instanceof Analytic)) {
                return false;
            }
            Analytic analytic = (Analytic) other;
            return Intrinsics.m123810e(this.__typename, analytic.__typename) && Intrinsics.m123810e(this.affiliatesAnalyticEvent, analytic.affiliatesAnalyticEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesAnalyticEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytic(__typename=" + this.__typename + ", affiliatesAnalyticEvent=" + this.affiliatesAnalyticEvent + ")";
        }
    }

    /* compiled from: AffiliatesSwitchAction.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u0019"}, m122960d2 = {"Lkc/xr$g;", "", "", "Lkc/xr$e;", "analytics", "", "collectionId", "itemId", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.xr$g, reason: from toString */
    public static final /* data */ class OnAffiliatesAddCollectionItemToRemovalListAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Analytic5> analytics;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String collectionId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String itemId;

        public OnAffiliatesAddCollectionItemToRemovalListAction(@NotNull List<Analytic5> analytics, @NotNull String collectionId, @NotNull String itemId) {
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            Intrinsics.checkNotNullParameter(collectionId, "collectionId");
            Intrinsics.checkNotNullParameter(itemId, "itemId");
            this.analytics = analytics;
            this.collectionId = collectionId;
            this.itemId = itemId;
        }

        @NotNull
        /* renamed from: a */
        public final List<Analytic5> m120054a() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getCollectionId() {
            return this.collectionId;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getItemId() {
            return this.itemId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnAffiliatesAddCollectionItemToRemovalListAction)) {
                return false;
            }
            OnAffiliatesAddCollectionItemToRemovalListAction onAffiliatesAddCollectionItemToRemovalListAction = (OnAffiliatesAddCollectionItemToRemovalListAction) other;
            return Intrinsics.m123810e(this.analytics, onAffiliatesAddCollectionItemToRemovalListAction.analytics) && Intrinsics.m123810e(this.collectionId, onAffiliatesAddCollectionItemToRemovalListAction.collectionId) && Intrinsics.m123810e(this.itemId, onAffiliatesAddCollectionItemToRemovalListAction.itemId);
        }

        public int hashCode() {
            return (((this.analytics.hashCode() * 31) + this.collectionId.hashCode()) * 31) + this.itemId.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnAffiliatesAddCollectionItemToRemovalListAction(analytics=" + this.analytics + ", collectionId=" + this.collectionId + ", itemId=" + this.itemId + ")";
        }
    }

    /* compiled from: AffiliatesSwitchAction.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\n¨\u0006\u0017"}, m122960d2 = {"Lkc/xr$h;", "", "", "Lkc/xr$f;", "analytics", "", "collectionId", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/lang/String;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.xr$h, reason: from toString */
    public static final /* data */ class OnAffiliatesAddCollectionToListAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Analytic> analytics;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String collectionId;

        public OnAffiliatesAddCollectionToListAction(@NotNull List<Analytic> analytics, @NotNull String collectionId) {
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            Intrinsics.checkNotNullParameter(collectionId, "collectionId");
            this.analytics = analytics;
            this.collectionId = collectionId;
        }

        @NotNull
        /* renamed from: a */
        public final List<Analytic> m120057a() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getCollectionId() {
            return this.collectionId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnAffiliatesAddCollectionToListAction)) {
                return false;
            }
            OnAffiliatesAddCollectionToListAction onAffiliatesAddCollectionToListAction = (OnAffiliatesAddCollectionToListAction) other;
            return Intrinsics.m123810e(this.analytics, onAffiliatesAddCollectionToListAction.analytics) && Intrinsics.m123810e(this.collectionId, onAffiliatesAddCollectionToListAction.collectionId);
        }

        public int hashCode() {
            return (this.analytics.hashCode() * 31) + this.collectionId.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnAffiliatesAddCollectionToListAction(analytics=" + this.analytics + ", collectionId=" + this.collectionId + ")";
        }
    }

    /* compiled from: AffiliatesSwitchAction.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\n¨\u0006\u0017"}, m122960d2 = {"Lkc/xr$i;", "", "", "Lkc/xr$a;", "analytics", "", "collectionId", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/lang/String;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.xr$i, reason: from toString */
    public static final /* data */ class OnAffiliatesRemoveCollectionFromListAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Analytic1> analytics;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String collectionId;

        public OnAffiliatesRemoveCollectionFromListAction(@NotNull List<Analytic1> analytics, @NotNull String collectionId) {
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            Intrinsics.checkNotNullParameter(collectionId, "collectionId");
            this.analytics = analytics;
            this.collectionId = collectionId;
        }

        @NotNull
        /* renamed from: a */
        public final List<Analytic1> m120059a() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getCollectionId() {
            return this.collectionId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnAffiliatesRemoveCollectionFromListAction)) {
                return false;
            }
            OnAffiliatesRemoveCollectionFromListAction onAffiliatesRemoveCollectionFromListAction = (OnAffiliatesRemoveCollectionFromListAction) other;
            return Intrinsics.m123810e(this.analytics, onAffiliatesRemoveCollectionFromListAction.analytics) && Intrinsics.m123810e(this.collectionId, onAffiliatesRemoveCollectionFromListAction.collectionId);
        }

        public int hashCode() {
            return (this.analytics.hashCode() * 31) + this.collectionId.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnAffiliatesRemoveCollectionFromListAction(analytics=" + this.analytics + ", collectionId=" + this.collectionId + ")";
        }
    }

    /* compiled from: AffiliatesSwitchAction.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lkc/xr$j;", "", "", "Lkc/xr$b;", "analytics", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.xr$j, reason: from toString */
    public static final /* data */ class OnAffiliatesShowCreateTagFormAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Analytic2> analytics;

        public OnAffiliatesShowCreateTagFormAction(@NotNull List<Analytic2> analytics) {
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.analytics = analytics;
        }

        @NotNull
        /* renamed from: a */
        public final List<Analytic2> m120061a() {
            return this.analytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnAffiliatesShowCreateTagFormAction) && Intrinsics.m123810e(this.analytics, ((OnAffiliatesShowCreateTagFormAction) other).analytics);
        }

        public int hashCode() {
            return this.analytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnAffiliatesShowCreateTagFormAction(analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: AffiliatesSwitchAction.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lkc/xr$k;", "", "", "Lkc/xr$c;", "analytics", "Lkc/xr$m;", "toast", "<init>", "(Ljava/util/List;Lkc/xr$m;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lkc/xr$m;", "()Lkc/xr$m;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.xr$k, reason: from toString */
    public static final /* data */ class OnAffiliatesShowDescriptiveLinkFormAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Analytic3> analytics;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Toast toast;

        public OnAffiliatesShowDescriptiveLinkFormAction(@NotNull List<Analytic3> analytics, Toast toast) {
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.analytics = analytics;
            this.toast = toast;
        }

        @NotNull
        /* renamed from: a */
        public final List<Analytic3> m120062a() {
            return this.analytics;
        }

        /* renamed from: b, reason: from getter */
        public final Toast getToast() {
            return this.toast;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnAffiliatesShowDescriptiveLinkFormAction)) {
                return false;
            }
            OnAffiliatesShowDescriptiveLinkFormAction onAffiliatesShowDescriptiveLinkFormAction = (OnAffiliatesShowDescriptiveLinkFormAction) other;
            return Intrinsics.m123810e(this.analytics, onAffiliatesShowDescriptiveLinkFormAction.analytics) && Intrinsics.m123810e(this.toast, onAffiliatesShowDescriptiveLinkFormAction.toast);
        }

        public int hashCode() {
            int iHashCode = this.analytics.hashCode() * 31;
            Toast toast = this.toast;
            return iHashCode + (toast == null ? 0 : toast.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnAffiliatesShowDescriptiveLinkFormAction(analytics=" + this.analytics + ", toast=" + this.toast + ")";
        }
    }

    /* compiled from: AffiliatesSwitchAction.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lkc/xr$l;", "", "", "Lkc/xr$d;", "analytics", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.xr$l, reason: from toString */
    public static final /* data */ class OnAffiliatesShowVanityLinkFormAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Analytic4> analytics;

        public OnAffiliatesShowVanityLinkFormAction(@NotNull List<Analytic4> analytics) {
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.analytics = analytics;
        }

        @NotNull
        /* renamed from: a */
        public final List<Analytic4> m120064a() {
            return this.analytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnAffiliatesShowVanityLinkFormAction) && Intrinsics.m123810e(this.analytics, ((OnAffiliatesShowVanityLinkFormAction) other).analytics);
        }

        public int hashCode() {
            return this.analytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnAffiliatesShowVanityLinkFormAction(analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: AffiliatesSwitchAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/xr$m;", "", "", "__typename", "Lge/ua;", "egdsToast", "<init>", "(Ljava/lang/String;Lge/ua;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/ua;", "()Lge/ua;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.xr$m, reason: from toString */
    public static final /* data */ class Toast {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsToast egdsToast;

        public Toast(@NotNull String __typename, @NotNull EgdsToast egdsToast) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsToast, "egdsToast");
            this.__typename = __typename;
            this.egdsToast = egdsToast;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsToast getEgdsToast() {
            return this.egdsToast;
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
            if (!(other instanceof Toast)) {
                return false;
            }
            Toast toast = (Toast) other;
            return Intrinsics.m123810e(this.__typename, toast.__typename) && Intrinsics.m123810e(this.egdsToast, toast.egdsToast);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsToast.hashCode();
        }

        @NotNull
        public String toString() {
            return "Toast(__typename=" + this.__typename + ", egdsToast=" + this.egdsToast + ")";
        }
    }

    public AffiliatesSwitchAction(@NotNull String __typename, OnAffiliatesAddCollectionToListAction onAffiliatesAddCollectionToListAction, OnAffiliatesRemoveCollectionFromListAction onAffiliatesRemoveCollectionFromListAction, OnAffiliatesShowCreateTagFormAction onAffiliatesShowCreateTagFormAction, OnAffiliatesShowDescriptiveLinkFormAction onAffiliatesShowDescriptiveLinkFormAction, OnAffiliatesShowVanityLinkFormAction onAffiliatesShowVanityLinkFormAction, OnAffiliatesAddCollectionItemToRemovalListAction onAffiliatesAddCollectionItemToRemovalListAction) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.onAffiliatesAddCollectionToListAction = onAffiliatesAddCollectionToListAction;
        this.onAffiliatesRemoveCollectionFromListAction = onAffiliatesRemoveCollectionFromListAction;
        this.onAffiliatesShowCreateTagFormAction = onAffiliatesShowCreateTagFormAction;
        this.onAffiliatesShowDescriptiveLinkFormAction = onAffiliatesShowDescriptiveLinkFormAction;
        this.onAffiliatesShowVanityLinkFormAction = onAffiliatesShowVanityLinkFormAction;
        this.onAffiliatesAddCollectionItemToRemovalListAction = onAffiliatesAddCollectionItemToRemovalListAction;
    }

    /* renamed from: a, reason: from getter */
    public final OnAffiliatesAddCollectionItemToRemovalListAction getOnAffiliatesAddCollectionItemToRemovalListAction() {
        return this.onAffiliatesAddCollectionItemToRemovalListAction;
    }

    /* renamed from: b, reason: from getter */
    public final OnAffiliatesAddCollectionToListAction getOnAffiliatesAddCollectionToListAction() {
        return this.onAffiliatesAddCollectionToListAction;
    }

    /* renamed from: c, reason: from getter */
    public final OnAffiliatesRemoveCollectionFromListAction getOnAffiliatesRemoveCollectionFromListAction() {
        return this.onAffiliatesRemoveCollectionFromListAction;
    }

    /* renamed from: d, reason: from getter */
    public final OnAffiliatesShowCreateTagFormAction getOnAffiliatesShowCreateTagFormAction() {
        return this.onAffiliatesShowCreateTagFormAction;
    }

    /* renamed from: e, reason: from getter */
    public final OnAffiliatesShowDescriptiveLinkFormAction getOnAffiliatesShowDescriptiveLinkFormAction() {
        return this.onAffiliatesShowDescriptiveLinkFormAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesSwitchAction)) {
            return false;
        }
        AffiliatesSwitchAction affiliatesSwitchAction = (AffiliatesSwitchAction) other;
        return Intrinsics.m123810e(this.__typename, affiliatesSwitchAction.__typename) && Intrinsics.m123810e(this.onAffiliatesAddCollectionToListAction, affiliatesSwitchAction.onAffiliatesAddCollectionToListAction) && Intrinsics.m123810e(this.onAffiliatesRemoveCollectionFromListAction, affiliatesSwitchAction.onAffiliatesRemoveCollectionFromListAction) && Intrinsics.m123810e(this.onAffiliatesShowCreateTagFormAction, affiliatesSwitchAction.onAffiliatesShowCreateTagFormAction) && Intrinsics.m123810e(this.onAffiliatesShowDescriptiveLinkFormAction, affiliatesSwitchAction.onAffiliatesShowDescriptiveLinkFormAction) && Intrinsics.m123810e(this.onAffiliatesShowVanityLinkFormAction, affiliatesSwitchAction.onAffiliatesShowVanityLinkFormAction) && Intrinsics.m123810e(this.onAffiliatesAddCollectionItemToRemovalListAction, affiliatesSwitchAction.onAffiliatesAddCollectionItemToRemovalListAction);
    }

    /* renamed from: f, reason: from getter */
    public final OnAffiliatesShowVanityLinkFormAction getOnAffiliatesShowVanityLinkFormAction() {
        return this.onAffiliatesShowVanityLinkFormAction;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        OnAffiliatesAddCollectionToListAction onAffiliatesAddCollectionToListAction = this.onAffiliatesAddCollectionToListAction;
        int iHashCode2 = (iHashCode + (onAffiliatesAddCollectionToListAction == null ? 0 : onAffiliatesAddCollectionToListAction.hashCode())) * 31;
        OnAffiliatesRemoveCollectionFromListAction onAffiliatesRemoveCollectionFromListAction = this.onAffiliatesRemoveCollectionFromListAction;
        int iHashCode3 = (iHashCode2 + (onAffiliatesRemoveCollectionFromListAction == null ? 0 : onAffiliatesRemoveCollectionFromListAction.hashCode())) * 31;
        OnAffiliatesShowCreateTagFormAction onAffiliatesShowCreateTagFormAction = this.onAffiliatesShowCreateTagFormAction;
        int iHashCode4 = (iHashCode3 + (onAffiliatesShowCreateTagFormAction == null ? 0 : onAffiliatesShowCreateTagFormAction.hashCode())) * 31;
        OnAffiliatesShowDescriptiveLinkFormAction onAffiliatesShowDescriptiveLinkFormAction = this.onAffiliatesShowDescriptiveLinkFormAction;
        int iHashCode5 = (iHashCode4 + (onAffiliatesShowDescriptiveLinkFormAction == null ? 0 : onAffiliatesShowDescriptiveLinkFormAction.hashCode())) * 31;
        OnAffiliatesShowVanityLinkFormAction onAffiliatesShowVanityLinkFormAction = this.onAffiliatesShowVanityLinkFormAction;
        int iHashCode6 = (iHashCode5 + (onAffiliatesShowVanityLinkFormAction == null ? 0 : onAffiliatesShowVanityLinkFormAction.hashCode())) * 31;
        OnAffiliatesAddCollectionItemToRemovalListAction onAffiliatesAddCollectionItemToRemovalListAction = this.onAffiliatesAddCollectionItemToRemovalListAction;
        return iHashCode6 + (onAffiliatesAddCollectionItemToRemovalListAction != null ? onAffiliatesAddCollectionItemToRemovalListAction.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AffiliatesSwitchAction(__typename=" + this.__typename + ", onAffiliatesAddCollectionToListAction=" + this.onAffiliatesAddCollectionToListAction + ", onAffiliatesRemoveCollectionFromListAction=" + this.onAffiliatesRemoveCollectionFromListAction + ", onAffiliatesShowCreateTagFormAction=" + this.onAffiliatesShowCreateTagFormAction + ", onAffiliatesShowDescriptiveLinkFormAction=" + this.onAffiliatesShowDescriptiveLinkFormAction + ", onAffiliatesShowVanityLinkFormAction=" + this.onAffiliatesShowVanityLinkFormAction + ", onAffiliatesAddCollectionItemToRemovalListAction=" + this.onAffiliatesAddCollectionItemToRemovalListAction + ")";
    }
}
