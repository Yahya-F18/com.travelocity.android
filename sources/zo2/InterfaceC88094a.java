package zo2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import ec3.InterfaceC24583d;
import ec3.Selection;
import ke.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DateSelectorAction.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0007\u0002\u0003\u0004\u0005\u0006\u0007\b\u0082\u0001\b\t\n\u000b\f\r\u000e\u000f\u0010¨\u0006\u0011"}, m122960d2 = {"Lzo2/a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "d", PhoneLaunchActivity.TAG, "e", "b", "Lzo2/a$a;", "Lzo2/a$b;", "Lzo2/a$c;", "Lzo2/a$d;", "Lzo2/a$e;", "Lzo2/a$f;", "Lzo2/a$g;", "Lzo2/c;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zo2.a */
/* loaded from: classes2.dex */
public interface InterfaceC88094a {

    /* compiled from: DateSelectorAction.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lzo2/a$a;", "Lzo2/a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zo2.a$a */
    public static final /* data */ class a implements InterfaceC88094a {

        /* renamed from: a */
        @NotNull
        public static final a f364491a = new a();

        public boolean equals(Object other) {
            return this == other || (other instanceof a);
        }

        public int hashCode() {
            return 785614672;
        }

        @NotNull
        public String toString() {
            return "ClearCalendarDates";
        }
    }

    /* compiled from: DateSelectorAction.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lzo2/a$b;", "Lzo2/a;", "Lec3/d;", "selectionState", "Lke/z;", "upperBound", "<init>", "(Lec3/d;Lke/z;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lec3/d;", "()Lec3/d;", "b", "Lke/z;", "()Lke/z;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zo2.a$b, reason: from toString */
    public static final /* data */ class OnDoneButtonClicked implements InterfaceC88094a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC24583d selectionState;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Date upperBound;

        public OnDoneButtonClicked(@NotNull InterfaceC24583d selectionState, Date date) {
            Intrinsics.checkNotNullParameter(selectionState, "selectionState");
            this.selectionState = selectionState;
            this.upperBound = date;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InterfaceC24583d getSelectionState() {
            return this.selectionState;
        }

        /* renamed from: b, reason: from getter */
        public final Date getUpperBound() {
            return this.upperBound;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnDoneButtonClicked)) {
                return false;
            }
            OnDoneButtonClicked onDoneButtonClicked = (OnDoneButtonClicked) other;
            return Intrinsics.m123810e(this.selectionState, onDoneButtonClicked.selectionState) && Intrinsics.m123810e(this.upperBound, onDoneButtonClicked.upperBound);
        }

        public int hashCode() {
            int iHashCode = this.selectionState.hashCode() * 31;
            Date date = this.upperBound;
            return iHashCode + (date == null ? 0 : date.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnDoneButtonClicked(selectionState=" + this.selectionState + ", upperBound=" + this.upperBound + ")";
        }
    }

    /* compiled from: DateSelectorAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\n¨\u0006\u0012"}, m122960d2 = {"Lzo2/a$c;", "Lzo2/a;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zo2.a$c, reason: from toString */
    public static final /* data */ class OnSelectedTab implements InterfaceC88094a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int index;

        public OnSelectedTab(int i14) {
            this.index = i14;
        }

        /* renamed from: a, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnSelectedTab) && this.index == ((OnSelectedTab) other).index;
        }

        public int hashCode() {
            return Integer.hashCode(this.index);
        }

        @NotNull
        public String toString() {
            return "OnSelectedTab(index=" + this.index + ")";
        }
    }

    /* compiled from: DateSelectorAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzo2/a$d;", "Lzo2/a;", "Lec3/c;", "oldSelection", "newSelection", "<init>", "(Lec3/c;Lec3/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lec3/c;", "b", "()Lec3/c;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zo2.a$d, reason: from toString */
    public static final /* data */ class OnSelectionChanged implements InterfaceC88094a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Selection oldSelection;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Selection newSelection;

        public OnSelectionChanged(@NotNull Selection oldSelection, @NotNull Selection newSelection) {
            Intrinsics.checkNotNullParameter(oldSelection, "oldSelection");
            Intrinsics.checkNotNullParameter(newSelection, "newSelection");
            this.oldSelection = oldSelection;
            this.newSelection = newSelection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Selection getNewSelection() {
            return this.newSelection;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Selection getOldSelection() {
            return this.oldSelection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnSelectionChanged)) {
                return false;
            }
            OnSelectionChanged onSelectionChanged = (OnSelectionChanged) other;
            return Intrinsics.m123810e(this.oldSelection, onSelectionChanged.oldSelection) && Intrinsics.m123810e(this.newSelection, onSelectionChanged.newSelection);
        }

        public int hashCode() {
            return (this.oldSelection.hashCode() * 31) + this.newSelection.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnSelectionChanged(oldSelection=" + this.oldSelection + ", newSelection=" + this.newSelection + ")";
        }
    }

    /* compiled from: DateSelectorAction.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lzo2/a$e;", "Lzo2/a;", "", "show", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zo2.a$e, reason: from toString */
    public static final /* data */ class UpdateBottomSheet implements InterfaceC88094a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean show;

        public UpdateBottomSheet(boolean z14) {
            this.show = z14;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getShow() {
            return this.show;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateBottomSheet) && this.show == ((UpdateBottomSheet) other).show;
        }

        public int hashCode() {
            return Boolean.hashCode(this.show);
        }

        @NotNull
        public String toString() {
            return "UpdateBottomSheet(show=" + this.show + ")";
        }
    }

    /* compiled from: DateSelectorAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\n¨\u0006\u0012"}, m122960d2 = {"Lzo2/a$f;", "Lzo2/a;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zo2.a$f, reason: from toString */
    public static final /* data */ class UpdateCalendarFlexSelectedOption implements InterfaceC88094a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int index;

        public UpdateCalendarFlexSelectedOption(int i14) {
            this.index = i14;
        }

        /* renamed from: a, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateCalendarFlexSelectedOption) && this.index == ((UpdateCalendarFlexSelectedOption) other).index;
        }

        public int hashCode() {
            return Integer.hashCode(this.index);
        }

        @NotNull
        public String toString() {
            return "UpdateCalendarFlexSelectedOption(index=" + this.index + ")";
        }
    }

    /* compiled from: DateSelectorAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lzo2/a$g;", "Lzo2/a;", "Lec3/c;", "selection", "<init>", "(Lec3/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lec3/c;", "()Lec3/c;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zo2.a$g, reason: from toString */
    public static final /* data */ class UpdateDates implements InterfaceC88094a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Selection selection;

        public UpdateDates(@NotNull Selection selection) {
            Intrinsics.checkNotNullParameter(selection, "selection");
            this.selection = selection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Selection getSelection() {
            return this.selection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateDates) && Intrinsics.m123810e(this.selection, ((UpdateDates) other).selection);
        }

        public int hashCode() {
            return this.selection.hashCode();
        }

        @NotNull
        public String toString() {
            return "UpdateDates(selection=" + this.selection + ")";
        }
    }
}
