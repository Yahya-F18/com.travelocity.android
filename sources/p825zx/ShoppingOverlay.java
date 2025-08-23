package p825zx;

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

/* compiled from: ShoppingOverlay.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u0014\u0017\u0019B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lzx/c0;", "Lma/m0;", "", "__typename", "Lzx/c0$b;", "onEGDSSheet", "<init>", "(Ljava/lang/String;Lzx/c0$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "b", "e", "Lzx/c0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lzx/c0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zx.c0, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class ShoppingOverlay implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final OnEGDSSheet onEGDSSheet;

    /* compiled from: ShoppingOverlay.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzx/c0$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zx.c0$a, reason: from toString */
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

    /* compiled from: ShoppingOverlay.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJP\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u001a\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010 \u0012\u0004\b#\u0010$\u001a\u0004\b!\u0010\"R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001a\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Lzx/c0$b;", "", "", "closeText", "closeAccessibility", "Lzx/c0$a;", "closeAnalytics", "Lmd0/lp0;", "sheetType", "", "Lzx/c0$c;", "sheetTypes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lzx/c0$a;Lmd0/lp0;Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Lzx/c0$a;Lmd0/lp0;Ljava/util/List;)Lzx/c0$b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "e", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lzx/c0$a;", "d", "()Lzx/c0$a;", "Lmd0/lp0;", PhoneLaunchActivity.TAG, "()Lmd0/lp0;", "getSheetType$annotations", "()V", "Ljava/util/List;", "g", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zx.c0$b, reason: from toString */
    public static final /* data */ class OnEGDSSheet {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String closeText;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String closeAccessibility;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final CloseAnalytics closeAnalytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final lp0 sheetType;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final List<SheetType> sheetTypes;

        public OnEGDSSheet(String str, String str2, @NotNull CloseAnalytics closeAnalytics, lp0 lp0Var, List<SheetType> list) {
            Intrinsics.checkNotNullParameter(closeAnalytics, "closeAnalytics");
            this.closeText = str;
            this.closeAccessibility = str2;
            this.closeAnalytics = closeAnalytics;
            this.sheetType = lp0Var;
            this.sheetTypes = list;
        }

        /* renamed from: b */
        public static /* synthetic */ OnEGDSSheet m279207b(OnEGDSSheet onEGDSSheet, String str, String str2, CloseAnalytics closeAnalytics, lp0 lp0Var, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = onEGDSSheet.closeText;
            }
            if ((i14 & 2) != 0) {
                str2 = onEGDSSheet.closeAccessibility;
            }
            if ((i14 & 4) != 0) {
                closeAnalytics = onEGDSSheet.closeAnalytics;
            }
            if ((i14 & 8) != 0) {
                lp0Var = onEGDSSheet.sheetType;
            }
            if ((i14 & 16) != 0) {
                list = onEGDSSheet.sheetTypes;
            }
            List list2 = list;
            CloseAnalytics closeAnalytics2 = closeAnalytics;
            return onEGDSSheet.m279208a(str, str2, closeAnalytics2, lp0Var, list2);
        }

        @NotNull
        /* renamed from: a */
        public final OnEGDSSheet m279208a(String closeText, String closeAccessibility, @NotNull CloseAnalytics closeAnalytics, lp0 sheetType, List<SheetType> sheetTypes) {
            Intrinsics.checkNotNullParameter(closeAnalytics, "closeAnalytics");
            return new OnEGDSSheet(closeText, closeAccessibility, closeAnalytics, sheetType, sheetTypes);
        }

        /* renamed from: c, reason: from getter */
        public final String getCloseAccessibility() {
            return this.closeAccessibility;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final CloseAnalytics getCloseAnalytics() {
            return this.closeAnalytics;
        }

        /* renamed from: e, reason: from getter */
        public final String getCloseText() {
            return this.closeText;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnEGDSSheet)) {
                return false;
            }
            OnEGDSSheet onEGDSSheet = (OnEGDSSheet) other;
            return Intrinsics.m123810e(this.closeText, onEGDSSheet.closeText) && Intrinsics.m123810e(this.closeAccessibility, onEGDSSheet.closeAccessibility) && Intrinsics.m123810e(this.closeAnalytics, onEGDSSheet.closeAnalytics) && this.sheetType == onEGDSSheet.sheetType && Intrinsics.m123810e(this.sheetTypes, onEGDSSheet.sheetTypes);
        }

        /* renamed from: f, reason: from getter */
        public final lp0 getSheetType() {
            return this.sheetType;
        }

        /* renamed from: g */
        public final List<SheetType> m279213g() {
            return this.sheetTypes;
        }

        public int hashCode() {
            String str = this.closeText;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.closeAccessibility;
            int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.closeAnalytics.hashCode()) * 31;
            lp0 lp0Var = this.sheetType;
            int iHashCode3 = (iHashCode2 + (lp0Var == null ? 0 : lp0Var.hashCode())) * 31;
            List<SheetType> list = this.sheetTypes;
            return iHashCode3 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnEGDSSheet(closeText=" + this.closeText + ", closeAccessibility=" + this.closeAccessibility + ", closeAnalytics=" + this.closeAnalytics + ", sheetType=" + this.sheetType + ", sheetTypes=" + this.sheetTypes + ")";
        }
    }

    /* compiled from: ShoppingOverlay.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001b"}, m122960d2 = {"Lzx/c0$c;", "", "Lmd0/lp0;", "sheetType", "Lmd0/np0;", "viewSize", "", "__typename", "<init>", "(Lmd0/lp0;Lmd0/np0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/lp0;", "()Lmd0/lp0;", "b", "Lmd0/np0;", "()Lmd0/np0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zx.c0$c, reason: from toString */
    public static final /* data */ class SheetType {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final lp0 sheetType;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final np0 viewSize;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public SheetType(lp0 lp0Var, np0 np0Var, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.sheetType = lp0Var;
            this.viewSize = np0Var;
            this.__typename = __typename;
        }

        /* renamed from: a, reason: from getter */
        public final lp0 getSheetType() {
            return this.sheetType;
        }

        /* renamed from: b, reason: from getter */
        public final np0 getViewSize() {
            return this.viewSize;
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
            if (!(other instanceof SheetType)) {
                return false;
            }
            SheetType sheetType = (SheetType) other;
            return this.sheetType == sheetType.sheetType && this.viewSize == sheetType.viewSize && Intrinsics.m123810e(this.__typename, sheetType.__typename);
        }

        public int hashCode() {
            lp0 lp0Var = this.sheetType;
            int iHashCode = (lp0Var == null ? 0 : lp0Var.hashCode()) * 31;
            np0 np0Var = this.viewSize;
            return ((iHashCode + (np0Var != null ? np0Var.hashCode() : 0)) * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "SheetType(sheetType=" + this.sheetType + ", viewSize=" + this.viewSize + ", __typename=" + this.__typename + ")";
        }
    }

    public ShoppingOverlay(@NotNull String __typename, OnEGDSSheet onEGDSSheet) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.onEGDSSheet = onEGDSSheet;
    }

    /* renamed from: a, reason: from getter */
    public final OnEGDSSheet getOnEGDSSheet() {
        return this.onEGDSSheet;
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
        if (!(other instanceof ShoppingOverlay)) {
            return false;
        }
        ShoppingOverlay shoppingOverlay = (ShoppingOverlay) other;
        return Intrinsics.m123810e(this.__typename, shoppingOverlay.__typename) && Intrinsics.m123810e(this.onEGDSSheet, shoppingOverlay.onEGDSSheet);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        OnEGDSSheet onEGDSSheet = this.onEGDSSheet;
        return iHashCode + (onEGDSSheet == null ? 0 : onEGDSSheet.hashCode());
    }

    @NotNull
    public String toString() {
        return "ShoppingOverlay(__typename=" + this.__typename + ", onEGDSSheet=" + this.onEGDSSheet + ")";
    }
}
