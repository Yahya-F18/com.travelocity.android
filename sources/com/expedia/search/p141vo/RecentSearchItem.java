package com.expedia.search.p141vo;

import com.expedia.bookings.androidcommon.action.AppAction;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import com.expedia.bookings.data.DrawableResource;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecentSearchItem.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, m122960d2 = {"Lcom/expedia/search/vo/RecentSearchItem;", "Lcom/expedia/bookings/androidcommon/template/block/Block;", "id", "", "primary", "secondaries", "", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "action", "Lcom/expedia/bookings/androidcommon/action/AppAction;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Lcom/expedia/bookings/androidcommon/action/AppAction;)V", "getId", "()Ljava/lang/String;", "getPrimary", "getSecondaries", "()Ljava/util/List;", "getIcon", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getAction", "()Lcom/expedia/bookings/androidcommon/action/AppAction;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class RecentSearchItem implements Block {
    public static final int $stable = 0;
    private final AppAction action;
    private final DrawableResource.ResIdHolder icon;

    @NotNull
    private final String id;

    @NotNull
    private final String primary;

    @NotNull
    private final List<String> secondaries;

    public RecentSearchItem(@NotNull String id4, @NotNull String primary, @NotNull List<String> secondaries, DrawableResource.ResIdHolder resIdHolder, AppAction appAction) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        this.id = id4;
        this.primary = primary;
        this.secondaries = secondaries;
        this.icon = resIdHolder;
        this.action = appAction;
    }

    public static /* synthetic */ RecentSearchItem copy$default(RecentSearchItem recentSearchItem, String str, String str2, List list, DrawableResource.ResIdHolder resIdHolder, AppAction appAction, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = recentSearchItem.id;
        }
        if ((i14 & 2) != 0) {
            str2 = recentSearchItem.primary;
        }
        if ((i14 & 4) != 0) {
            list = recentSearchItem.secondaries;
        }
        if ((i14 & 8) != 0) {
            resIdHolder = recentSearchItem.icon;
        }
        if ((i14 & 16) != 0) {
            appAction = recentSearchItem.action;
        }
        AppAction appAction2 = appAction;
        List list2 = list;
        return recentSearchItem.copy(str, str2, list2, resIdHolder, appAction2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    @NotNull
    public final List<String> component3() {
        return this.secondaries;
    }

    /* renamed from: component4, reason: from getter */
    public final DrawableResource.ResIdHolder getIcon() {
        return this.icon;
    }

    /* renamed from: component5, reason: from getter */
    public final AppAction getAction() {
        return this.action;
    }

    @NotNull
    public final RecentSearchItem copy(@NotNull String id4, @NotNull String primary, @NotNull List<String> secondaries, DrawableResource.ResIdHolder icon, AppAction action) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        return new RecentSearchItem(id4, primary, secondaries, icon, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecentSearchItem)) {
            return false;
        }
        RecentSearchItem recentSearchItem = (RecentSearchItem) other;
        return Intrinsics.m123810e(this.id, recentSearchItem.id) && Intrinsics.m123810e(this.primary, recentSearchItem.primary) && Intrinsics.m123810e(this.secondaries, recentSearchItem.secondaries) && Intrinsics.m123810e(this.icon, recentSearchItem.icon) && Intrinsics.m123810e(this.action, recentSearchItem.action);
    }

    public final AppAction getAction() {
        return this.action;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    public BlockViewType getBlockViewType() {
        return Block.DefaultImpls.getBlockViewType(this);
    }

    public final DrawableResource.ResIdHolder getIcon() {
        return this.icon;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public String getId() {
        return this.id;
    }

    @NotNull
    public final String getPrimary() {
        return this.primary;
    }

    @NotNull
    public final List<String> getSecondaries() {
        return this.secondaries;
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.primary.hashCode()) * 31) + this.secondaries.hashCode()) * 31;
        DrawableResource.ResIdHolder resIdHolder = this.icon;
        int iHashCode2 = (iHashCode + (resIdHolder == null ? 0 : resIdHolder.hashCode())) * 31;
        AppAction appAction = this.action;
        return iHashCode2 + (appAction != null ? appAction.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RecentSearchItem(id=" + this.id + ", primary=" + this.primary + ", secondaries=" + this.secondaries + ", icon=" + this.icon + ", action=" + this.action + ")";
    }
}
