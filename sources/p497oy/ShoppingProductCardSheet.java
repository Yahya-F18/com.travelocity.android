package p497oy;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.lp0;
import md0.np0;
import md0.vr0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingProductCardSheet.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001:\u0002 \u001aB=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u000fR\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010\"\u0012\u0004\b$\u0010%\u001a\u0004\b\u0018\u0010#R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001c\u0010(¨\u0006)"}, m122960d2 = {"Loy/me;", "Lma/m0;", "Loy/me$a;", "closeAnalytics", "", "closeText", "closeAccessibility", "Lmd0/lp0;", "sheetType", "", "Loy/me$b;", "sheetTypes", "<init>", "(Loy/me$a;Ljava/lang/String;Ljava/lang/String;Lmd0/lp0;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Loy/me$a;", "b", "()Loy/me$a;", "e", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "Lmd0/lp0;", "()Lmd0/lp0;", "getSheetType$annotations", "()V", "h", "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oy.me, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class ShoppingProductCardSheet implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final CloseAnalytics closeAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String closeText;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String closeAccessibility;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final lp0 sheetType;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<SheetType> sheetTypes;

    /* compiled from: ShoppingProductCardSheet.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Loy/me$a;", "", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "Lmd0/vr0;", ProductTemplateFailureEventKeys.EVENT_TYPE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/vr0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/vr0;", "()Lmd0/vr0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.me$a, reason: from toString */
    public static final /* data */ class CloseAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String linkName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referrerId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final vr0 eventType;

        public CloseAnalytics(@NotNull String linkName, @NotNull String referrerId, vr0 vr0Var) {
            Intrinsics.checkNotNullParameter(linkName, "linkName");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            this.linkName = linkName;
            this.referrerId = referrerId;
            this.eventType = vr0Var;
        }

        /* renamed from: a, reason: from getter */
        public final vr0 getEventType() {
            return this.eventType;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getLinkName() {
            return this.linkName;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CloseAnalytics)) {
                return false;
            }
            CloseAnalytics closeAnalytics = (CloseAnalytics) other;
            return Intrinsics.m123810e(this.linkName, closeAnalytics.linkName) && Intrinsics.m123810e(this.referrerId, closeAnalytics.referrerId) && this.eventType == closeAnalytics.eventType;
        }

        public int hashCode() {
            int iHashCode = ((this.linkName.hashCode() * 31) + this.referrerId.hashCode()) * 31;
            vr0 vr0Var = this.eventType;
            return iHashCode + (vr0Var == null ? 0 : vr0Var.hashCode());
        }

        @NotNull
        public String toString() {
            return "CloseAnalytics(linkName=" + this.linkName + ", referrerId=" + this.referrerId + ", eventType=" + this.eventType + ")";
        }
    }

    /* compiled from: ShoppingProductCardSheet.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Loy/me$b;", "", "Lmd0/lp0;", "sheetType", "Lmd0/np0;", "viewSize", "<init>", "(Lmd0/lp0;Lmd0/np0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/lp0;", "()Lmd0/lp0;", "b", "Lmd0/np0;", "()Lmd0/np0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.me$b, reason: from toString */
    public static final /* data */ class SheetType {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final lp0 sheetType;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final np0 viewSize;

        public SheetType(lp0 lp0Var, np0 np0Var) {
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
            if (!(other instanceof SheetType)) {
                return false;
            }
            SheetType sheetType = (SheetType) other;
            return this.sheetType == sheetType.sheetType && this.viewSize == sheetType.viewSize;
        }

        public int hashCode() {
            lp0 lp0Var = this.sheetType;
            int iHashCode = (lp0Var == null ? 0 : lp0Var.hashCode()) * 31;
            np0 np0Var = this.viewSize;
            return iHashCode + (np0Var != null ? np0Var.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SheetType(sheetType=" + this.sheetType + ", viewSize=" + this.viewSize + ")";
        }
    }

    public ShoppingProductCardSheet(@NotNull CloseAnalytics closeAnalytics, String str, String str2, lp0 lp0Var, List<SheetType> list) {
        Intrinsics.checkNotNullParameter(closeAnalytics, "closeAnalytics");
        this.closeAnalytics = closeAnalytics;
        this.closeText = str;
        this.closeAccessibility = str2;
        this.sheetType = lp0Var;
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

    /* renamed from: c, reason: from getter */
    public final String getCloseText() {
        return this.closeText;
    }

    /* renamed from: d, reason: from getter */
    public final lp0 getSheetType() {
        return this.sheetType;
    }

    /* renamed from: e */
    public final List<SheetType> m183781e() {
        return this.sheetTypes;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShoppingProductCardSheet)) {
            return false;
        }
        ShoppingProductCardSheet shoppingProductCardSheet = (ShoppingProductCardSheet) other;
        return Intrinsics.m123810e(this.closeAnalytics, shoppingProductCardSheet.closeAnalytics) && Intrinsics.m123810e(this.closeText, shoppingProductCardSheet.closeText) && Intrinsics.m123810e(this.closeAccessibility, shoppingProductCardSheet.closeAccessibility) && this.sheetType == shoppingProductCardSheet.sheetType && Intrinsics.m123810e(this.sheetTypes, shoppingProductCardSheet.sheetTypes);
    }

    public int hashCode() {
        int iHashCode = this.closeAnalytics.hashCode() * 31;
        String str = this.closeText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.closeAccessibility;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        lp0 lp0Var = this.sheetType;
        int iHashCode4 = (iHashCode3 + (lp0Var == null ? 0 : lp0Var.hashCode())) * 31;
        List<SheetType> list = this.sheetTypes;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ShoppingProductCardSheet(closeAnalytics=" + this.closeAnalytics + ", closeText=" + this.closeText + ", closeAccessibility=" + this.closeAccessibility + ", sheetType=" + this.sheetType + ", sheetTypes=" + this.sheetTypes + ")";
    }
}
