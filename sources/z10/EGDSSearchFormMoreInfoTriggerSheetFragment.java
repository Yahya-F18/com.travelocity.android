package z10;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.lp0;
import md0.np0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSSearchFormMoreInfoTriggerSheetFragment.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0017\u001e\u001aB)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lz10/g;", "Lma/m0;", "", "closeAccessibility", "Lz10/g$a;", "closeAnalytics", "", "Lz10/g$c;", "sheetTypes", "<init>", "(Ljava/lang/String;Lz10/g$a;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Lz10/g$a;", "b", "()Lz10/g$a;", PhoneLaunchActivity.TAG, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z10.g, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class EGDSSearchFormMoreInfoTriggerSheetFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String closeAccessibility;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final CloseAnalytics closeAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<SheetType> sheetTypes;

    /* compiled from: EGDSSearchFormMoreInfoTriggerSheetFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lz10/g$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z10.g$a, reason: from toString */
    public static final /* data */ class CloseAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public CloseAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof CloseAnalytics)) {
                return false;
            }
            CloseAnalytics closeAnalytics = (CloseAnalytics) other;
            return Intrinsics.m123810e(this.__typename, closeAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, closeAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "CloseAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: EGDSSearchFormMoreInfoTriggerSheetFragment.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lz10/g$b;", "", "Lmd0/lp0;", "sheetType", "Lmd0/np0;", "viewSize", "<init>", "(Lmd0/lp0;Lmd0/np0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/lp0;", "()Lmd0/lp0;", "b", "Lmd0/np0;", "()Lmd0/np0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z10.g$b, reason: from toString */
    public static final /* data */ class OnEGDSSheetTypePerViewSize {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final lp0 sheetType;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final np0 viewSize;

        public OnEGDSSheetTypePerViewSize(lp0 lp0Var, np0 np0Var) {
            this.sheetType = lp0Var;
            this.viewSize = np0Var;
        }

        /* renamed from: a, reason: from getter */
        public final lp0 getSheetType() {
            return this.sheetType;
        }

        /* renamed from: b, reason: from getter */
        public final np0 getViewSize() {
            return this.viewSize;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnEGDSSheetTypePerViewSize)) {
                return false;
            }
            OnEGDSSheetTypePerViewSize onEGDSSheetTypePerViewSize = (OnEGDSSheetTypePerViewSize) other;
            return this.sheetType == onEGDSSheetTypePerViewSize.sheetType && this.viewSize == onEGDSSheetTypePerViewSize.viewSize;
        }

        public int hashCode() {
            lp0 lp0Var = this.sheetType;
            int iHashCode = (lp0Var == null ? 0 : lp0Var.hashCode()) * 31;
            np0 np0Var = this.viewSize;
            return iHashCode + (np0Var != null ? np0Var.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnEGDSSheetTypePerViewSize(sheetType=" + this.sheetType + ", viewSize=" + this.viewSize + ")";
        }
    }

    /* compiled from: EGDSSearchFormMoreInfoTriggerSheetFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lz10/g$c;", "", "", "__typename", "Lz10/g$b;", "onEGDSSheetTypePerViewSize", "<init>", "(Ljava/lang/String;Lz10/g$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lz10/g$b;", "()Lz10/g$b;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z10.g$c, reason: from toString */
    public static final /* data */ class SheetType {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnEGDSSheetTypePerViewSize onEGDSSheetTypePerViewSize;

        public SheetType(@NotNull String __typename, @NotNull OnEGDSSheetTypePerViewSize onEGDSSheetTypePerViewSize) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onEGDSSheetTypePerViewSize, "onEGDSSheetTypePerViewSize");
            this.__typename = __typename;
            this.onEGDSSheetTypePerViewSize = onEGDSSheetTypePerViewSize;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnEGDSSheetTypePerViewSize getOnEGDSSheetTypePerViewSize() {
            return this.onEGDSSheetTypePerViewSize;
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
            if (!(other instanceof SheetType)) {
                return false;
            }
            SheetType sheetType = (SheetType) other;
            return Intrinsics.m123810e(this.__typename, sheetType.__typename) && Intrinsics.m123810e(this.onEGDSSheetTypePerViewSize, sheetType.onEGDSSheetTypePerViewSize);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onEGDSSheetTypePerViewSize.hashCode();
        }

        @NotNull
        public String toString() {
            return "SheetType(__typename=" + this.__typename + ", onEGDSSheetTypePerViewSize=" + this.onEGDSSheetTypePerViewSize + ")";
        }
    }

    public EGDSSearchFormMoreInfoTriggerSheetFragment(String str, @NotNull CloseAnalytics closeAnalytics, List<SheetType> list) {
        Intrinsics.checkNotNullParameter(closeAnalytics, "closeAnalytics");
        this.closeAccessibility = str;
        this.closeAnalytics = closeAnalytics;
        this.sheetTypes = list;
    }

    /* renamed from: a, reason: from getter */
    public final String getCloseAccessibility() {
        return this.closeAccessibility;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final CloseAnalytics getCloseAnalytics() {
        return this.closeAnalytics;
    }

    /* renamed from: c */
    public final List<SheetType> m271299c() {
        return this.sheetTypes;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSSearchFormMoreInfoTriggerSheetFragment)) {
            return false;
        }
        EGDSSearchFormMoreInfoTriggerSheetFragment eGDSSearchFormMoreInfoTriggerSheetFragment = (EGDSSearchFormMoreInfoTriggerSheetFragment) other;
        return Intrinsics.m123810e(this.closeAccessibility, eGDSSearchFormMoreInfoTriggerSheetFragment.closeAccessibility) && Intrinsics.m123810e(this.closeAnalytics, eGDSSearchFormMoreInfoTriggerSheetFragment.closeAnalytics) && Intrinsics.m123810e(this.sheetTypes, eGDSSearchFormMoreInfoTriggerSheetFragment.sheetTypes);
    }

    public int hashCode() {
        String str = this.closeAccessibility;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.closeAnalytics.hashCode()) * 31;
        List<SheetType> list = this.sheetTypes;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EGDSSearchFormMoreInfoTriggerSheetFragment(closeAccessibility=" + this.closeAccessibility + ", closeAnalytics=" + this.closeAnalytics + ", sheetTypes=" + this.sheetTypes + ")";
    }
}
