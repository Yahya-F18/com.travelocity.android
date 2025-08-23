package mp2;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.focus.C3143y;
import cf3.C8145a;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RoomTravelerSelectorState.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\"\b\u0081\b\u0018\u00002\u00020\u0001Bs\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J|\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u0014HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u001bR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b'\u0010,\u001a\u0004\b-\u0010.R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b+\u00103\u001a\u0004\b4\u00105R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b8\u0010:\u001a\u0004\b6\u0010;R\u0017\u0010\u0013\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b1\u0010:\u001a\u0004\b)\u0010;R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b-\u0010<\u001a\u0004\b/\u0010=¨\u0006>"}, m122960d2 = {"Lmp2/c;", "", "Lmp2/d;", "toolbarState", "Lmp2/a;", "addButtonState", "", "doneButtonTitle", "", "showRemoveRoom", "", "Lmp2/b;", ShareLogConstants.ROOMS, "Lmp2/e;", "validationErrorSummary", "Landroidx/compose/foundation/lazy/LazyListState;", "listState", "Landroidx/compose/ui/focus/y;", "errorSummaryFocusRequester", "addButtonFocusRequester", "Lcf3/a;", "bottomSheetState", "<init>", "(Lmp2/d;Lmp2/a;Ljava/lang/String;ZLjava/util/List;Lmp2/e;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/ui/focus/y;Landroidx/compose/ui/focus/y;Lcf3/a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmp2/d;Lmp2/a;Ljava/lang/String;ZLjava/util/List;Lmp2/e;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/ui/focus/y;Landroidx/compose/ui/focus/y;Lcf3/a;)Lmp2/c;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lmp2/d;", "k", "()Lmp2/d;", "b", "Lmp2/a;", "d", "()Lmp2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", PhoneLaunchActivity.TAG, "Z", "j", "()Z", "e", "Ljava/util/List;", "i", "()Ljava/util/List;", "Lmp2/e;", "l", "()Lmp2/e;", "g", "Landroidx/compose/foundation/lazy/LazyListState;", "h", "()Landroidx/compose/foundation/lazy/LazyListState;", "Landroidx/compose/ui/focus/y;", "()Landroidx/compose/ui/focus/y;", "Lcf3/a;", "()Lcf3/a;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mp2.c, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class RoomTravelerSelectorState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ToolbarState toolbarState;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AddButtonState addButtonState;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String doneButtonTitle;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean showRemoveRoom;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<RoomState> rooms;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final ValidationCallback validationErrorSummary;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final LazyListState listState;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final C3143y errorSummaryFocusRequester;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final C3143y addButtonFocusRequester;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final C8145a bottomSheetState;

    public RoomTravelerSelectorState() {
        this(null, null, null, false, null, null, null, null, null, null, 1023, null);
    }

    /* renamed from: b */
    public static /* synthetic */ RoomTravelerSelectorState m166380b(RoomTravelerSelectorState roomTravelerSelectorState, ToolbarState toolbarState, AddButtonState addButtonState, String str, boolean z14, List list, ValidationCallback validationCallback, LazyListState lazyListState, C3143y c3143y, C3143y c3143y2, C8145a c8145a, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            toolbarState = roomTravelerSelectorState.toolbarState;
        }
        if ((i14 & 2) != 0) {
            addButtonState = roomTravelerSelectorState.addButtonState;
        }
        if ((i14 & 4) != 0) {
            str = roomTravelerSelectorState.doneButtonTitle;
        }
        if ((i14 & 8) != 0) {
            z14 = roomTravelerSelectorState.showRemoveRoom;
        }
        if ((i14 & 16) != 0) {
            list = roomTravelerSelectorState.rooms;
        }
        if ((i14 & 32) != 0) {
            validationCallback = roomTravelerSelectorState.validationErrorSummary;
        }
        if ((i14 & 64) != 0) {
            lazyListState = roomTravelerSelectorState.listState;
        }
        if ((i14 & 128) != 0) {
            c3143y = roomTravelerSelectorState.errorSummaryFocusRequester;
        }
        if ((i14 & 256) != 0) {
            c3143y2 = roomTravelerSelectorState.addButtonFocusRequester;
        }
        if ((i14 & 512) != 0) {
            c8145a = roomTravelerSelectorState.bottomSheetState;
        }
        C3143y c3143y3 = c3143y2;
        C8145a c8145a2 = c8145a;
        LazyListState lazyListState2 = lazyListState;
        C3143y c3143y4 = c3143y;
        List list2 = list;
        ValidationCallback validationCallback2 = validationCallback;
        return roomTravelerSelectorState.m166381a(toolbarState, addButtonState, str, z14, list2, validationCallback2, lazyListState2, c3143y4, c3143y3, c8145a2);
    }

    @NotNull
    /* renamed from: a */
    public final RoomTravelerSelectorState m166381a(@NotNull ToolbarState toolbarState, @NotNull AddButtonState addButtonState, String doneButtonTitle, boolean showRemoveRoom, @NotNull List<RoomState> rooms, @NotNull ValidationCallback validationErrorSummary, @NotNull LazyListState listState, @NotNull C3143y errorSummaryFocusRequester, @NotNull C3143y addButtonFocusRequester, @NotNull C8145a bottomSheetState) {
        Intrinsics.checkNotNullParameter(toolbarState, "toolbarState");
        Intrinsics.checkNotNullParameter(addButtonState, "addButtonState");
        Intrinsics.checkNotNullParameter(rooms, "rooms");
        Intrinsics.checkNotNullParameter(validationErrorSummary, "validationErrorSummary");
        Intrinsics.checkNotNullParameter(listState, "listState");
        Intrinsics.checkNotNullParameter(errorSummaryFocusRequester, "errorSummaryFocusRequester");
        Intrinsics.checkNotNullParameter(addButtonFocusRequester, "addButtonFocusRequester");
        Intrinsics.checkNotNullParameter(bottomSheetState, "bottomSheetState");
        return new RoomTravelerSelectorState(toolbarState, addButtonState, doneButtonTitle, showRemoveRoom, rooms, validationErrorSummary, listState, errorSummaryFocusRequester, addButtonFocusRequester, bottomSheetState);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final C3143y getAddButtonFocusRequester() {
        return this.addButtonFocusRequester;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final AddButtonState getAddButtonState() {
        return this.addButtonState;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final C8145a getBottomSheetState() {
        return this.bottomSheetState;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoomTravelerSelectorState)) {
            return false;
        }
        RoomTravelerSelectorState roomTravelerSelectorState = (RoomTravelerSelectorState) other;
        return Intrinsics.m123810e(this.toolbarState, roomTravelerSelectorState.toolbarState) && Intrinsics.m123810e(this.addButtonState, roomTravelerSelectorState.addButtonState) && Intrinsics.m123810e(this.doneButtonTitle, roomTravelerSelectorState.doneButtonTitle) && this.showRemoveRoom == roomTravelerSelectorState.showRemoveRoom && Intrinsics.m123810e(this.rooms, roomTravelerSelectorState.rooms) && Intrinsics.m123810e(this.validationErrorSummary, roomTravelerSelectorState.validationErrorSummary) && Intrinsics.m123810e(this.listState, roomTravelerSelectorState.listState) && Intrinsics.m123810e(this.errorSummaryFocusRequester, roomTravelerSelectorState.errorSummaryFocusRequester) && Intrinsics.m123810e(this.addButtonFocusRequester, roomTravelerSelectorState.addButtonFocusRequester) && Intrinsics.m123810e(this.bottomSheetState, roomTravelerSelectorState.bottomSheetState);
    }

    /* renamed from: f, reason: from getter */
    public final String getDoneButtonTitle() {
        return this.doneButtonTitle;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final C3143y getErrorSummaryFocusRequester() {
        return this.errorSummaryFocusRequester;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final LazyListState getListState() {
        return this.listState;
    }

    public int hashCode() {
        int iHashCode = ((this.toolbarState.hashCode() * 31) + this.addButtonState.hashCode()) * 31;
        String str = this.doneButtonTitle;
        return ((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.showRemoveRoom)) * 31) + this.rooms.hashCode()) * 31) + this.validationErrorSummary.hashCode()) * 31) + this.listState.hashCode()) * 31) + this.errorSummaryFocusRequester.hashCode()) * 31) + this.addButtonFocusRequester.hashCode()) * 31) + this.bottomSheetState.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final List<RoomState> m166388i() {
        return this.rooms;
    }

    /* renamed from: j, reason: from getter */
    public final boolean getShowRemoveRoom() {
        return this.showRemoveRoom;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final ToolbarState getToolbarState() {
        return this.toolbarState;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final ValidationCallback getValidationErrorSummary() {
        return this.validationErrorSummary;
    }

    @NotNull
    public String toString() {
        return "RoomTravelerSelectorState(toolbarState=" + this.toolbarState + ", addButtonState=" + this.addButtonState + ", doneButtonTitle=" + this.doneButtonTitle + ", showRemoveRoom=" + this.showRemoveRoom + ", rooms=" + this.rooms + ", validationErrorSummary=" + this.validationErrorSummary + ", listState=" + this.listState + ", errorSummaryFocusRequester=" + this.errorSummaryFocusRequester + ", addButtonFocusRequester=" + this.addButtonFocusRequester + ", bottomSheetState=" + this.bottomSheetState + ")";
    }

    public RoomTravelerSelectorState(@NotNull ToolbarState toolbarState, @NotNull AddButtonState addButtonState, String str, boolean z14, @NotNull List<RoomState> rooms, @NotNull ValidationCallback validationErrorSummary, @NotNull LazyListState listState, @NotNull C3143y errorSummaryFocusRequester, @NotNull C3143y addButtonFocusRequester, @NotNull C8145a bottomSheetState) {
        Intrinsics.checkNotNullParameter(toolbarState, "toolbarState");
        Intrinsics.checkNotNullParameter(addButtonState, "addButtonState");
        Intrinsics.checkNotNullParameter(rooms, "rooms");
        Intrinsics.checkNotNullParameter(validationErrorSummary, "validationErrorSummary");
        Intrinsics.checkNotNullParameter(listState, "listState");
        Intrinsics.checkNotNullParameter(errorSummaryFocusRequester, "errorSummaryFocusRequester");
        Intrinsics.checkNotNullParameter(addButtonFocusRequester, "addButtonFocusRequester");
        Intrinsics.checkNotNullParameter(bottomSheetState, "bottomSheetState");
        this.toolbarState = toolbarState;
        this.addButtonState = addButtonState;
        this.doneButtonTitle = str;
        this.showRemoveRoom = z14;
        this.rooms = rooms;
        this.validationErrorSummary = validationErrorSummary;
        this.listState = listState;
        this.errorSummaryFocusRequester = errorSummaryFocusRequester;
        this.addButtonFocusRequester = addButtonFocusRequester;
        this.bottomSheetState = bottomSheetState;
    }

    public /* synthetic */ RoomTravelerSelectorState(ToolbarState toolbarState, AddButtonState addButtonState, String str, boolean z14, List list, ValidationCallback validationCallback, LazyListState lazyListState, C3143y c3143y, C3143y c3143y2, C8145a c8145a, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new ToolbarState(null, null, 3, null) : toolbarState, (i14 & 2) != 0 ? new AddButtonState(null, false, 3, null) : addButtonState, (i14 & 4) != 0 ? null : str, (i14 & 8) != 0 ? false : z14, (i14 & 16) != 0 ? C41063f.m123527n() : list, (i14 & 32) != 0 ? new ValidationCallback(false, null, null, 7, null) : validationCallback, (i14 & 64) != 0 ? new LazyListState(0, 0, 3, null) : lazyListState, (i14 & 128) != 0 ? new C3143y() : c3143y, (i14 & 256) != 0 ? new C3143y() : c3143y2, (i14 & 512) != 0 ? new C8145a(true) : c8145a);
    }
}
