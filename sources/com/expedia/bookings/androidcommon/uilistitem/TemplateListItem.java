package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import com.expedia.bookings.androidcommon.uilistitem.StorefrontItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TemplateListItem.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/TemplateListItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "userColdOrWarmState", "", "userSignedInState", "templateListItem", "", "id", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getUserColdOrWarmState", "()Ljava/lang/String;", "getUserSignedInState", "getTemplateListItem", "()Ljava/util/List;", "getId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TemplateListItem implements StorefrontItem {
    public static final int $stable = 0;

    @NotNull
    private final String id;

    @NotNull
    private final List<String> templateListItem;

    @NotNull
    private final String userColdOrWarmState;

    @NotNull
    private final String userSignedInState;

    public TemplateListItem() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TemplateListItem copy$default(TemplateListItem templateListItem, String str, String str2, List list, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = templateListItem.userColdOrWarmState;
        }
        if ((i14 & 2) != 0) {
            str2 = templateListItem.userSignedInState;
        }
        if ((i14 & 4) != 0) {
            list = templateListItem.templateListItem;
        }
        if ((i14 & 8) != 0) {
            str3 = templateListItem.id;
        }
        return templateListItem.copy(str, str2, list, str3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getUserColdOrWarmState() {
        return this.userColdOrWarmState;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getUserSignedInState() {
        return this.userSignedInState;
    }

    @NotNull
    public final List<String> component3() {
        return this.templateListItem;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final TemplateListItem copy(@NotNull String userColdOrWarmState, @NotNull String userSignedInState, @NotNull List<String> templateListItem, @NotNull String id4) {
        Intrinsics.checkNotNullParameter(userColdOrWarmState, "userColdOrWarmState");
        Intrinsics.checkNotNullParameter(userSignedInState, "userSignedInState");
        Intrinsics.checkNotNullParameter(templateListItem, "templateListItem");
        Intrinsics.checkNotNullParameter(id4, "id");
        return new TemplateListItem(userColdOrWarmState, userSignedInState, templateListItem, id4);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateListItem)) {
            return false;
        }
        TemplateListItem templateListItem = (TemplateListItem) other;
        return Intrinsics.m123810e(this.userColdOrWarmState, templateListItem.userColdOrWarmState) && Intrinsics.m123810e(this.userSignedInState, templateListItem.userSignedInState) && Intrinsics.m123810e(this.templateListItem, templateListItem.templateListItem) && Intrinsics.m123810e(this.id, templateListItem.id);
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    public BlockViewType getBlockViewType() {
        return StorefrontItem.DefaultImpls.getBlockViewType(this);
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public String getId() {
        return this.id;
    }

    @NotNull
    public final List<String> getTemplateListItem() {
        return this.templateListItem;
    }

    @NotNull
    public final String getUserColdOrWarmState() {
        return this.userColdOrWarmState;
    }

    @NotNull
    public final String getUserSignedInState() {
        return this.userSignedInState;
    }

    public int hashCode() {
        return (((((this.userColdOrWarmState.hashCode() * 31) + this.userSignedInState.hashCode()) * 31) + this.templateListItem.hashCode()) * 31) + this.id.hashCode();
    }

    @NotNull
    public String toString() {
        return "TemplateListItem(userColdOrWarmState=" + this.userColdOrWarmState + ", userSignedInState=" + this.userSignedInState + ", templateListItem=" + this.templateListItem + ", id=" + this.id + ")";
    }

    public TemplateListItem(@NotNull String userColdOrWarmState, @NotNull String userSignedInState, @NotNull List<String> templateListItem, @NotNull String id4) {
        Intrinsics.checkNotNullParameter(userColdOrWarmState, "userColdOrWarmState");
        Intrinsics.checkNotNullParameter(userSignedInState, "userSignedInState");
        Intrinsics.checkNotNullParameter(templateListItem, "templateListItem");
        Intrinsics.checkNotNullParameter(id4, "id");
        this.userColdOrWarmState = userColdOrWarmState;
        this.userSignedInState = userSignedInState;
        this.templateListItem = templateListItem;
        this.id = id4;
    }

    public /* synthetic */ TemplateListItem(String str, String str2, List list, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "COLD" : str, (i14 & 2) != 0 ? "SIGNED_OUT" : str2, (i14 & 4) != 0 ? C41063f.m123527n() : list, (i14 & 8) != 0 ? UIListItemIds.TEMPLATE_LIST : str3);
    }
}
