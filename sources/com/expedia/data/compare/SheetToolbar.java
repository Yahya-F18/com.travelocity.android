package com.expedia.data.compare;

import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductCompareTableParams.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ4\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\r¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/data/compare/SheetToolbar;", "", "", "title", "closeAccessibility", "Lke/l;", "closeAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lke/l;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lke/l;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lke/l;)Lcom/expedia/data/compare/SheetToolbar;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getCloseAccessibility", "Lke/l;", "getCloseAnalytics", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SheetToolbar {
    public static final int $stable = 8;
    private final String closeAccessibility;
    private final ClientSideAnalytics closeAnalytics;
    private final String title;

    public SheetToolbar() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ SheetToolbar copy$default(SheetToolbar sheetToolbar, String str, String str2, ClientSideAnalytics clientSideAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sheetToolbar.title;
        }
        if ((i14 & 2) != 0) {
            str2 = sheetToolbar.closeAccessibility;
        }
        if ((i14 & 4) != 0) {
            clientSideAnalytics = sheetToolbar.closeAnalytics;
        }
        return sheetToolbar.copy(str, str2, clientSideAnalytics);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCloseAccessibility() {
        return this.closeAccessibility;
    }

    /* renamed from: component3, reason: from getter */
    public final ClientSideAnalytics getCloseAnalytics() {
        return this.closeAnalytics;
    }

    @NotNull
    public final SheetToolbar copy(String title, String closeAccessibility, ClientSideAnalytics closeAnalytics) {
        return new SheetToolbar(title, closeAccessibility, closeAnalytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SheetToolbar)) {
            return false;
        }
        SheetToolbar sheetToolbar = (SheetToolbar) other;
        return Intrinsics.m123810e(this.title, sheetToolbar.title) && Intrinsics.m123810e(this.closeAccessibility, sheetToolbar.closeAccessibility) && Intrinsics.m123810e(this.closeAnalytics, sheetToolbar.closeAnalytics);
    }

    public final String getCloseAccessibility() {
        return this.closeAccessibility;
    }

    public final ClientSideAnalytics getCloseAnalytics() {
        return this.closeAnalytics;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.closeAccessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.closeAnalytics;
        return iHashCode2 + (clientSideAnalytics != null ? clientSideAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SheetToolbar(title=" + this.title + ", closeAccessibility=" + this.closeAccessibility + ", closeAnalytics=" + this.closeAnalytics + ")";
    }

    public SheetToolbar(String str, String str2, ClientSideAnalytics clientSideAnalytics) {
        this.title = str;
        this.closeAccessibility = str2;
        this.closeAnalytics = clientSideAnalytics;
    }

    public /* synthetic */ SheetToolbar(String str, String str2, ClientSideAnalytics clientSideAnalytics, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : clientSideAnalytics);
    }
}
