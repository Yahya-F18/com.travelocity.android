package lp2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.BottomSheetElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q10.EGDSTravelerChildrenFragment;
import q10.EGDSTravelerInfantFragment;
import q10.EGDSTravelerStepInputFragment;

/* compiled from: RoomTravelerSelectorAction.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\n\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\u0082\u0001\n\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, m122960d2 = {"Llp2/a;", "", PhoneLaunchActivity.TAG, "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "b", "g", "h", "i", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llp2/a$a;", "Llp2/a$b;", "Llp2/a$c;", "Llp2/a$d;", "Llp2/a$e;", "Llp2/a$f;", "Llp2/a$g;", "Llp2/a$h;", "Llp2/a$i;", "Llp2/a$j;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lp2.a */
/* loaded from: classes2.dex */
public interface InterfaceC44539a {

    /* compiled from: RoomTravelerSelectorAction.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Llp2/a$a;", "Llp2/a;", "<init>", "()V", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lp2.a$a */
    public static final class a implements InterfaceC44539a {

        /* renamed from: a */
        @NotNull
        public static final a f178867a = new a();
    }

    /* compiled from: RoomTravelerSelectorAction.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Llp2/a$b;", "Llp2/a;", "<init>", "()V", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lp2.a$b */
    public static final class b implements InterfaceC44539a {

        /* renamed from: a */
        @NotNull
        public static final b f178868a = new b();
    }

    /* compiled from: RoomTravelerSelectorAction.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Llp2/a$c;", "Llp2/a;", "<init>", "()V", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lp2.a$c */
    public static final class c implements InterfaceC44539a {

        /* renamed from: a */
        @NotNull
        public static final c f178869a = new c();
    }

    /* compiled from: RoomTravelerSelectorAction.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Llp2/a$d;", "Llp2/a;", "", BottomSheetElement.JSON_PROPERTY_IS_MODAL, "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lp2.a$d, reason: from toString */
    public static final /* data */ class OnDismissed implements InterfaceC44539a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean isModal;

        public OnDismissed(boolean z14) {
            this.isModal = z14;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getIsModal() {
            return this.isModal;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnDismissed) && this.isModal == ((OnDismissed) other).isModal;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isModal);
        }

        @NotNull
        public String toString() {
            return "OnDismissed(isModal=" + this.isModal + ")";
        }
    }

    /* compiled from: RoomTravelerSelectorAction.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Llp2/a$e;", "Llp2/a;", "<init>", "()V", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lp2.a$e */
    public static final class e implements InterfaceC44539a {

        /* renamed from: a */
        @NotNull
        public static final e f178871a = new e();
    }

    /* compiled from: RoomTravelerSelectorAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\n¨\u0006\u0012"}, m122960d2 = {"Llp2/a$f;", "Llp2/a;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lp2.a$f, reason: from toString */
    public static final /* data */ class OnRemoveRoomClicked implements InterfaceC44539a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int index;

        public OnRemoveRoomClicked(int i14) {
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
            return (other instanceof OnRemoveRoomClicked) && this.index == ((OnRemoveRoomClicked) other).index;
        }

        public int hashCode() {
            return Integer.hashCode(this.index);
        }

        @NotNull
        public String toString() {
            return "OnRemoveRoomClicked(index=" + this.index + ")";
        }
    }

    /* compiled from: RoomTravelerSelectorAction.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\f¨\u0006\u0017"}, m122960d2 = {"Llp2/a$g;", "Llp2/a;", "Lq10/w0;", "adults", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "<init>", "(Lq10/w0;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lq10/w0;", "()Lq10/w0;", "b", "I", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lp2.a$g, reason: from toString */
    public static final /* data */ class UpdateAdultsInRoom implements InterfaceC44539a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSTravelerStepInputFragment adults;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int index;

        public UpdateAdultsInRoom(@NotNull EGDSTravelerStepInputFragment adults, int i14) {
            Intrinsics.checkNotNullParameter(adults, "adults");
            this.adults = adults;
            this.index = i14;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSTravelerStepInputFragment getAdults() {
            return this.adults;
        }

        /* renamed from: b, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateAdultsInRoom)) {
                return false;
            }
            UpdateAdultsInRoom updateAdultsInRoom = (UpdateAdultsInRoom) other;
            return Intrinsics.m123810e(this.adults, updateAdultsInRoom.adults) && this.index == updateAdultsInRoom.index;
        }

        public int hashCode() {
            return (this.adults.hashCode() * 31) + Integer.hashCode(this.index);
        }

        @NotNull
        public String toString() {
            return "UpdateAdultsInRoom(adults=" + this.adults + ", index=" + this.index + ")";
        }
    }

    /* compiled from: RoomTravelerSelectorAction.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\f¨\u0006\u0017"}, m122960d2 = {"Llp2/a$h;", "Llp2/a;", "Lq10/d0;", "children", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "<init>", "(Lq10/d0;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lq10/d0;", "()Lq10/d0;", "b", "I", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lp2.a$h, reason: from toString */
    public static final /* data */ class UpdateChildrenInRoom implements InterfaceC44539a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSTravelerChildrenFragment children;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int index;

        public UpdateChildrenInRoom(@NotNull EGDSTravelerChildrenFragment children, int i14) {
            Intrinsics.checkNotNullParameter(children, "children");
            this.children = children;
            this.index = i14;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSTravelerChildrenFragment getChildren() {
            return this.children;
        }

        /* renamed from: b, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateChildrenInRoom)) {
                return false;
            }
            UpdateChildrenInRoom updateChildrenInRoom = (UpdateChildrenInRoom) other;
            return Intrinsics.m123810e(this.children, updateChildrenInRoom.children) && this.index == updateChildrenInRoom.index;
        }

        public int hashCode() {
            return (this.children.hashCode() * 31) + Integer.hashCode(this.index);
        }

        @NotNull
        public String toString() {
            return "UpdateChildrenInRoom(children=" + this.children + ", index=" + this.index + ")";
        }
    }

    /* compiled from: RoomTravelerSelectorAction.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\f¨\u0006\u0017"}, m122960d2 = {"Llp2/a$i;", "Llp2/a;", "Lq10/i0;", "infantsInSeat", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "<init>", "(Lq10/i0;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lq10/i0;", "b", "()Lq10/i0;", "I", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lp2.a$i, reason: from toString */
    public static final /* data */ class UpdateInfantsInSeat implements InterfaceC44539a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSTravelerInfantFragment infantsInSeat;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int index;

        public UpdateInfantsInSeat(@NotNull EGDSTravelerInfantFragment infantsInSeat, int i14) {
            Intrinsics.checkNotNullParameter(infantsInSeat, "infantsInSeat");
            this.infantsInSeat = infantsInSeat;
            this.index = i14;
        }

        /* renamed from: a, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final EGDSTravelerInfantFragment getInfantsInSeat() {
            return this.infantsInSeat;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateInfantsInSeat)) {
                return false;
            }
            UpdateInfantsInSeat updateInfantsInSeat = (UpdateInfantsInSeat) other;
            return Intrinsics.m123810e(this.infantsInSeat, updateInfantsInSeat.infantsInSeat) && this.index == updateInfantsInSeat.index;
        }

        public int hashCode() {
            return (this.infantsInSeat.hashCode() * 31) + Integer.hashCode(this.index);
        }

        @NotNull
        public String toString() {
            return "UpdateInfantsInSeat(infantsInSeat=" + this.infantsInSeat + ", index=" + this.index + ")";
        }
    }

    /* compiled from: RoomTravelerSelectorAction.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\f¨\u0006\u0017"}, m122960d2 = {"Llp2/a$j;", "Llp2/a;", "Lq10/i0;", "infantsOnLap", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "<init>", "(Lq10/i0;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lq10/i0;", "b", "()Lq10/i0;", "I", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lp2.a$j, reason: from toString */
    public static final /* data */ class UpdateInfantsOnLap implements InterfaceC44539a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSTravelerInfantFragment infantsOnLap;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int index;

        public UpdateInfantsOnLap(@NotNull EGDSTravelerInfantFragment infantsOnLap, int i14) {
            Intrinsics.checkNotNullParameter(infantsOnLap, "infantsOnLap");
            this.infantsOnLap = infantsOnLap;
            this.index = i14;
        }

        /* renamed from: a, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final EGDSTravelerInfantFragment getInfantsOnLap() {
            return this.infantsOnLap;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateInfantsOnLap)) {
                return false;
            }
            UpdateInfantsOnLap updateInfantsOnLap = (UpdateInfantsOnLap) other;
            return Intrinsics.m123810e(this.infantsOnLap, updateInfantsOnLap.infantsOnLap) && this.index == updateInfantsOnLap.index;
        }

        public int hashCode() {
            return (this.infantsOnLap.hashCode() * 31) + Integer.hashCode(this.index);
        }

        @NotNull
        public String toString() {
            return "UpdateInfantsOnLap(infantsOnLap=" + this.infantsOnLap + ", index=" + this.index + ")";
        }
    }
}
