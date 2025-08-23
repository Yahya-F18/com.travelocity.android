package mp;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.lp0;
import md0.np0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsBagSheetFragment.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u001d\u001bB5\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Lmp/n1;", "Lma/m0;", "", "Lmp/n1$b;", "sheetTypes", "", "closeAccessibility", "closeText", "Lmp/n1$a;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lmp/n1$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", "()Ljava/util/List;", "e", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "b", "g", "Lmp/n1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmp/n1$a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mp.n1, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsBagSheetFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<SheetType> sheetTypes;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String closeAccessibility;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String closeText;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Icon icon;

    /* compiled from: FlightsBagSheetFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lmp/n1$a;", "", "", "token", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.n1$a, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String token;

        public Icon(@NotNull String token) {
            Intrinsics.checkNotNullParameter(token, "token");
            this.token = token;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Icon) && Intrinsics.m123810e(this.token, ((Icon) other).token);
        }

        public int hashCode() {
            return this.token.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(token=" + this.token + ")";
        }
    }

    /* compiled from: FlightsBagSheetFragment.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lmp/n1$b;", "", "Lmd0/lp0;", "sheetType", "Lmd0/np0;", "viewSize", "<init>", "(Lmd0/lp0;Lmd0/np0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/lp0;", "()Lmd0/lp0;", "b", "Lmd0/np0;", "()Lmd0/np0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.n1$b, reason: from toString */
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

    public FlightsBagSheetFragment(List<SheetType> list, String str, String str2, Icon icon) {
        this.sheetTypes = list;
        this.closeAccessibility = str;
        this.closeText = str2;
        this.icon = icon;
    }

    /* renamed from: a, reason: from getter */
    public final String getCloseAccessibility() {
        return this.closeAccessibility;
    }

    /* renamed from: b, reason: from getter */
    public final String getCloseText() {
        return this.closeText;
    }

    /* renamed from: c, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    /* renamed from: d */
    public final List<SheetType> m165994d() {
        return this.sheetTypes;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsBagSheetFragment)) {
            return false;
        }
        FlightsBagSheetFragment flightsBagSheetFragment = (FlightsBagSheetFragment) other;
        return Intrinsics.m123810e(this.sheetTypes, flightsBagSheetFragment.sheetTypes) && Intrinsics.m123810e(this.closeAccessibility, flightsBagSheetFragment.closeAccessibility) && Intrinsics.m123810e(this.closeText, flightsBagSheetFragment.closeText) && Intrinsics.m123810e(this.icon, flightsBagSheetFragment.icon);
    }

    public int hashCode() {
        List<SheetType> list = this.sheetTypes;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.closeAccessibility;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.closeText;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Icon icon = this.icon;
        return iHashCode3 + (icon != null ? icon.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsBagSheetFragment(sheetTypes=" + this.sheetTypes + ", closeAccessibility=" + this.closeAccessibility + ", closeText=" + this.closeText + ", icon=" + this.icon + ")";
    }
}
