package y12;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ln3;
import org.jetbrains.annotations.NotNull;

/* compiled from: TabsConfig.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u0006\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u0019R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0013R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001a\u0010%¨\u0006&"}, m122960d2 = {"Ly12/t0;", "", "", "border", "Lmd0/ln3;", "type", "isJumpLink", "scrollTo", "", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "", "Ly12/s0;", "tabs", "<init>", "(ZLmd0/ln3;ZZILjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "b", "Lmd0/ln3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/ln3;", "d", "getScrollTo", "e", "I", "getSelectedIndex", PhoneLaunchActivity.TAG, "Ljava/util/List;", "()Ljava/util/List;", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y12.t0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TabsConfig {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean border;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ln3 type;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isJumpLink;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean scrollTo;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int selectedIndex;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Tab> tabs;

    public TabsConfig(boolean z14, @NotNull ln3 type, boolean z15, boolean z16, int i14, @NotNull List<Tab> tabs) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        this.border = z14;
        this.type = type;
        this.isJumpLink = z15;
        this.scrollTo = z16;
        this.selectedIndex = i14;
        this.tabs = tabs;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getBorder() {
        return this.border;
    }

    @NotNull
    /* renamed from: b */
    public final List<Tab> m266406b() {
        return this.tabs;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ln3 getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TabsConfig)) {
            return false;
        }
        TabsConfig tabsConfig = (TabsConfig) other;
        return this.border == tabsConfig.border && this.type == tabsConfig.type && this.isJumpLink == tabsConfig.isJumpLink && this.scrollTo == tabsConfig.scrollTo && this.selectedIndex == tabsConfig.selectedIndex && Intrinsics.m123810e(this.tabs, tabsConfig.tabs);
    }

    public int hashCode() {
        return (((((((((Boolean.hashCode(this.border) * 31) + this.type.hashCode()) * 31) + Boolean.hashCode(this.isJumpLink)) * 31) + Boolean.hashCode(this.scrollTo)) * 31) + Integer.hashCode(this.selectedIndex)) * 31) + this.tabs.hashCode();
    }

    @NotNull
    public String toString() {
        return "TabsConfig(border=" + this.border + ", type=" + this.type + ", isJumpLink=" + this.isJumpLink + ", scrollTo=" + this.scrollTo + ", selectedIndex=" + this.selectedIndex + ", tabs=" + this.tabs + ")";
    }
}
