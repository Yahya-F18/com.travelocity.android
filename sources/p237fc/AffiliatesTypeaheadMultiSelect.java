package p237fc;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesTypeaheadMultiSelect.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0018\u001cB7\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001a\u0010$¨\u0006%"}, m122960d2 = {"Lfc/u4;", "Lma/m0;", "Lfc/u4$a;", "clearAllSelectedItemsAction", "", "clearAllText", "Lfc/u4$b;", "removeSelectedItemAction", "selectedItemHeading", "", "showPills", "<init>", "(Lfc/u4$a;Ljava/lang/String;Lfc/u4$b;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Lfc/u4$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lfc/u4$a;", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, "Lfc/u4$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lfc/u4$b;", "g", "h", "Z", "()Z", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fc.u4, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliatesTypeaheadMultiSelect implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ClearAllSelectedItemsAction clearAllSelectedItemsAction;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String clearAllText;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final RemoveSelectedItemAction removeSelectedItemAction;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String selectedItemHeading;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean showPills;

    /* compiled from: AffiliatesTypeaheadMultiSelect.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/u4$a;", "", "", "__typename", "Lfc/f4;", "affiliatesTypeaheadClearAllSelectedItemsAction", "<init>", "(Ljava/lang/String;Lfc/f4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfc/f4;", "()Lfc/f4;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.u4$a, reason: from toString */
    public static final /* data */ class ClearAllSelectedItemsAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesTypeaheadClearAllSelectedItemsAction affiliatesTypeaheadClearAllSelectedItemsAction;

        public ClearAllSelectedItemsAction(@NotNull String __typename, @NotNull AffiliatesTypeaheadClearAllSelectedItemsAction affiliatesTypeaheadClearAllSelectedItemsAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesTypeaheadClearAllSelectedItemsAction, "affiliatesTypeaheadClearAllSelectedItemsAction");
            this.__typename = __typename;
            this.affiliatesTypeaheadClearAllSelectedItemsAction = affiliatesTypeaheadClearAllSelectedItemsAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesTypeaheadClearAllSelectedItemsAction getAffiliatesTypeaheadClearAllSelectedItemsAction() {
            return this.affiliatesTypeaheadClearAllSelectedItemsAction;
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
            if (!(other instanceof ClearAllSelectedItemsAction)) {
                return false;
            }
            ClearAllSelectedItemsAction clearAllSelectedItemsAction = (ClearAllSelectedItemsAction) other;
            return Intrinsics.m123810e(this.__typename, clearAllSelectedItemsAction.__typename) && Intrinsics.m123810e(this.affiliatesTypeaheadClearAllSelectedItemsAction, clearAllSelectedItemsAction.affiliatesTypeaheadClearAllSelectedItemsAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesTypeaheadClearAllSelectedItemsAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClearAllSelectedItemsAction(__typename=" + this.__typename + ", affiliatesTypeaheadClearAllSelectedItemsAction=" + this.affiliatesTypeaheadClearAllSelectedItemsAction + ")";
        }
    }

    /* compiled from: AffiliatesTypeaheadMultiSelect.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/u4$b;", "", "", "__typename", "Lfc/y4;", "affiliatesTypeaheadRemoveSelectedItemAction", "<init>", "(Ljava/lang/String;Lfc/y4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfc/y4;", "()Lfc/y4;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.u4$b, reason: from toString */
    public static final /* data */ class RemoveSelectedItemAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesTypeaheadRemoveSelectedItemAction affiliatesTypeaheadRemoveSelectedItemAction;

        public RemoveSelectedItemAction(@NotNull String __typename, @NotNull AffiliatesTypeaheadRemoveSelectedItemAction affiliatesTypeaheadRemoveSelectedItemAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesTypeaheadRemoveSelectedItemAction, "affiliatesTypeaheadRemoveSelectedItemAction");
            this.__typename = __typename;
            this.affiliatesTypeaheadRemoveSelectedItemAction = affiliatesTypeaheadRemoveSelectedItemAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesTypeaheadRemoveSelectedItemAction getAffiliatesTypeaheadRemoveSelectedItemAction() {
            return this.affiliatesTypeaheadRemoveSelectedItemAction;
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
            if (!(other instanceof RemoveSelectedItemAction)) {
                return false;
            }
            RemoveSelectedItemAction removeSelectedItemAction = (RemoveSelectedItemAction) other;
            return Intrinsics.m123810e(this.__typename, removeSelectedItemAction.__typename) && Intrinsics.m123810e(this.affiliatesTypeaheadRemoveSelectedItemAction, removeSelectedItemAction.affiliatesTypeaheadRemoveSelectedItemAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesTypeaheadRemoveSelectedItemAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "RemoveSelectedItemAction(__typename=" + this.__typename + ", affiliatesTypeaheadRemoveSelectedItemAction=" + this.affiliatesTypeaheadRemoveSelectedItemAction + ")";
        }
    }

    public AffiliatesTypeaheadMultiSelect(ClearAllSelectedItemsAction clearAllSelectedItemsAction, String str, RemoveSelectedItemAction removeSelectedItemAction, String str2, boolean z14) {
        this.clearAllSelectedItemsAction = clearAllSelectedItemsAction;
        this.clearAllText = str;
        this.removeSelectedItemAction = removeSelectedItemAction;
        this.selectedItemHeading = str2;
        this.showPills = z14;
    }

    /* renamed from: a, reason: from getter */
    public final ClearAllSelectedItemsAction getClearAllSelectedItemsAction() {
        return this.clearAllSelectedItemsAction;
    }

    /* renamed from: b, reason: from getter */
    public final String getClearAllText() {
        return this.clearAllText;
    }

    /* renamed from: c, reason: from getter */
    public final RemoveSelectedItemAction getRemoveSelectedItemAction() {
        return this.removeSelectedItemAction;
    }

    /* renamed from: d, reason: from getter */
    public final String getSelectedItemHeading() {
        return this.selectedItemHeading;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getShowPills() {
        return this.showPills;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesTypeaheadMultiSelect)) {
            return false;
        }
        AffiliatesTypeaheadMultiSelect affiliatesTypeaheadMultiSelect = (AffiliatesTypeaheadMultiSelect) other;
        return Intrinsics.m123810e(this.clearAllSelectedItemsAction, affiliatesTypeaheadMultiSelect.clearAllSelectedItemsAction) && Intrinsics.m123810e(this.clearAllText, affiliatesTypeaheadMultiSelect.clearAllText) && Intrinsics.m123810e(this.removeSelectedItemAction, affiliatesTypeaheadMultiSelect.removeSelectedItemAction) && Intrinsics.m123810e(this.selectedItemHeading, affiliatesTypeaheadMultiSelect.selectedItemHeading) && this.showPills == affiliatesTypeaheadMultiSelect.showPills;
    }

    public int hashCode() {
        ClearAllSelectedItemsAction clearAllSelectedItemsAction = this.clearAllSelectedItemsAction;
        int iHashCode = (clearAllSelectedItemsAction == null ? 0 : clearAllSelectedItemsAction.hashCode()) * 31;
        String str = this.clearAllText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        RemoveSelectedItemAction removeSelectedItemAction = this.removeSelectedItemAction;
        int iHashCode3 = (iHashCode2 + (removeSelectedItemAction == null ? 0 : removeSelectedItemAction.hashCode())) * 31;
        String str2 = this.selectedItemHeading;
        return ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.showPills);
    }

    @NotNull
    public String toString() {
        return "AffiliatesTypeaheadMultiSelect(clearAllSelectedItemsAction=" + this.clearAllSelectedItemsAction + ", clearAllText=" + this.clearAllText + ", removeSelectedItemAction=" + this.removeSelectedItemAction + ", selectedItemHeading=" + this.selectedItemHeading + ", showPills=" + this.showPills + ")";
    }
}
