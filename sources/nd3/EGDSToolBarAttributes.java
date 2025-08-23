package nd3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSToolBarAttributes.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010!\u001a\u0004\b\u0017\u0010\"¨\u0006#"}, m122960d2 = {"Lnd3/f;", "", "Lnd3/x;", "toolbarType", "Lnd3/u;", "navigationItem", "Lnd3/w;", "titleItem", "", "Lnd3/e;", "actions", "<init>", "(Lnd3/x;Lnd3/u;Lnd3/w;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lnd3/x;", "d", "()Lnd3/x;", "b", "Lnd3/u;", "()Lnd3/u;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lnd3/w;", "()Lnd3/w;", "Ljava/util/List;", "()Ljava/util/List;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: nd3.f, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSToolBarAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC54975x toolbarType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EGDSToolBarNavigationItem navigationItem;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EGDSToolBarTitleItem titleItem;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EGDSToolBarActionItem> actions;

    public EGDSToolBarAttributes(@NotNull EnumC54975x toolbarType, @NotNull EGDSToolBarNavigationItem navigationItem, EGDSToolBarTitleItem eGDSToolBarTitleItem, @NotNull List<EGDSToolBarActionItem> actions) {
        Intrinsics.checkNotNullParameter(toolbarType, "toolbarType");
        Intrinsics.checkNotNullParameter(navigationItem, "navigationItem");
        Intrinsics.checkNotNullParameter(actions, "actions");
        this.toolbarType = toolbarType;
        this.navigationItem = navigationItem;
        this.titleItem = eGDSToolBarTitleItem;
        this.actions = actions;
    }

    @NotNull
    /* renamed from: a */
    public final List<EGDSToolBarActionItem> m171050a() {
        return this.actions;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EGDSToolBarNavigationItem getNavigationItem() {
        return this.navigationItem;
    }

    /* renamed from: c, reason: from getter */
    public final EGDSToolBarTitleItem getTitleItem() {
        return this.titleItem;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final EnumC54975x getToolbarType() {
        return this.toolbarType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSToolBarAttributes)) {
            return false;
        }
        EGDSToolBarAttributes eGDSToolBarAttributes = (EGDSToolBarAttributes) other;
        return this.toolbarType == eGDSToolBarAttributes.toolbarType && Intrinsics.m123810e(this.navigationItem, eGDSToolBarAttributes.navigationItem) && Intrinsics.m123810e(this.titleItem, eGDSToolBarAttributes.titleItem) && Intrinsics.m123810e(this.actions, eGDSToolBarAttributes.actions);
    }

    public int hashCode() {
        int iHashCode = ((this.toolbarType.hashCode() * 31) + this.navigationItem.hashCode()) * 31;
        EGDSToolBarTitleItem eGDSToolBarTitleItem = this.titleItem;
        return ((iHashCode + (eGDSToolBarTitleItem == null ? 0 : eGDSToolBarTitleItem.hashCode())) * 31) + this.actions.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSToolBarAttributes(toolbarType=" + this.toolbarType + ", navigationItem=" + this.navigationItem + ", titleItem=" + this.titleItem + ", actions=" + this.actions + ")";
    }

    public /* synthetic */ EGDSToolBarAttributes(EnumC54975x enumC54975x, EGDSToolBarNavigationItem eGDSToolBarNavigationItem, EGDSToolBarTitleItem eGDSToolBarTitleItem, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC54975x, eGDSToolBarNavigationItem, (i14 & 4) != 0 ? null : eGDSToolBarTitleItem, (i14 & 8) != 0 ? C41063f.m123527n() : list);
    }
}
