package com.expedia.search.p141vo;

import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import com.expedia.bookings.utils.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecentSearchSubsection.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/search/vo/RecentSearchSubsection;", "Lcom/expedia/bookings/androidcommon/template/block/Block;", "id", "", "heading", "items", "", "Lcom/expedia/search/vo/RecentSearchItem;", Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getHeading", "getItems", "()Ljava/util/List;", "getAccessibility", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class RecentSearchSubsection implements Block {
    public static final int $stable = 0;
    private final String accessibility;
    private final String heading;

    @NotNull
    private final String id;

    @NotNull
    private final List<RecentSearchItem> items;

    public RecentSearchSubsection(@NotNull String id4, String str, @NotNull List<RecentSearchItem> items, String str2) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(items, "items");
        this.id = id4;
        this.heading = str;
        this.items = items;
        this.accessibility = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecentSearchSubsection copy$default(RecentSearchSubsection recentSearchSubsection, String str, String str2, List list, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = recentSearchSubsection.id;
        }
        if ((i14 & 2) != 0) {
            str2 = recentSearchSubsection.heading;
        }
        if ((i14 & 4) != 0) {
            list = recentSearchSubsection.items;
        }
        if ((i14 & 8) != 0) {
            str3 = recentSearchSubsection.accessibility;
        }
        return recentSearchSubsection.copy(str, str2, list, str3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    public final List<RecentSearchItem> component3() {
        return this.items;
    }

    /* renamed from: component4, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final RecentSearchSubsection copy(@NotNull String id4, String heading, @NotNull List<RecentSearchItem> items, String accessibility) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(items, "items");
        return new RecentSearchSubsection(id4, heading, items, accessibility);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecentSearchSubsection)) {
            return false;
        }
        RecentSearchSubsection recentSearchSubsection = (RecentSearchSubsection) other;
        return Intrinsics.m123810e(this.id, recentSearchSubsection.id) && Intrinsics.m123810e(this.heading, recentSearchSubsection.heading) && Intrinsics.m123810e(this.items, recentSearchSubsection.items) && Intrinsics.m123810e(this.accessibility, recentSearchSubsection.accessibility);
    }

    public final String getAccessibility() {
        return this.accessibility;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    public BlockViewType getBlockViewType() {
        return Block.DefaultImpls.getBlockViewType(this);
    }

    public final String getHeading() {
        return this.heading;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public String getId() {
        return this.id;
    }

    @NotNull
    public final List<RecentSearchItem> getItems() {
        return this.items;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.heading;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.items.hashCode()) * 31;
        String str2 = this.accessibility;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RecentSearchSubsection(id=" + this.id + ", heading=" + this.heading + ", items=" + this.items + ", accessibility=" + this.accessibility + ")";
    }

    public /* synthetic */ RecentSearchSubsection(String str, String str2, List list, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, list, (i14 & 8) != 0 ? null : str3);
    }
}
