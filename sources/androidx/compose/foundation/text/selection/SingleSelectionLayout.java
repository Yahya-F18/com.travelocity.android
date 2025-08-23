package androidx.compose.foundation.text.selection;

import androidx.collection.AbstractC1781u;
import androidx.collection.C1783v;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: SelectionLayout.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u0000 12\u00020\u0001:\u0001\u001cB1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00162\u0006\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010(R\u0014\u0010*\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\"R\u0014\u0010-\u001a\u00020+8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010,R\u0014\u00100\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00102\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u0010/R\u0014\u00103\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010/R\u0014\u00105\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u0010/¨\u00066"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/o0;", "Landroidx/compose/foundation/text/selection/d0;", "", "isStartHandle", "", "startSlot", "endSlot", "Landroidx/compose/foundation/text/selection/q;", "previousSelection", "Landroidx/compose/foundation/text/selection/p;", "info", "<init>", "(ZIILandroidx/compose/foundation/text/selection/q;Landroidx/compose/foundation/text/selection/p;)V", "Lkotlin/Function1;", "", "block", "k", "(Lkotlin/jvm/functions/Function1;)V", "other", "e", "(Landroidx/compose/foundation/text/selection/d0;)Z", "selection", "Landroidx/collection/u;", "l", "(Landroidx/compose/foundation/text/selection/q;)Landroidx/collection/u;", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "b", "I", "h", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "j", "d", "Landroidx/compose/foundation/text/selection/q;", "()Landroidx/compose/foundation/text/selection/q;", "Landroidx/compose/foundation/text/selection/p;", "getSize", "size", "Landroidx/compose/foundation/text/selection/e;", "()Landroidx/compose/foundation/text/selection/e;", "crossStatus", "g", "()Landroidx/compose/foundation/text/selection/p;", "startInfo", PhoneLaunchActivity.TAG, "endInfo", "currentInfo", "i", "firstInfo", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.selection.o0, reason: from toString */
/* loaded from: classes.dex */
public final class SingleSelectionLayout implements InterfaceC2599d0 {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean isStartHandle;

    /* renamed from: b, reason: from kotlin metadata */
    public final int startSlot;

    /* renamed from: c, reason: from kotlin metadata */
    public final int endSlot;

    /* renamed from: d, reason: from kotlin metadata */
    public final Selection previousSelection;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final C2622p info;

    public SingleSelectionLayout(boolean z14, int i14, int i15, Selection selection, @NotNull C2622p c2622p) {
        this.isStartHandle = z14;
        this.startSlot = i14;
        this.endSlot = i15;
        this.previousSelection = selection;
        this.info = c2622p;
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2599d0
    /* renamed from: a, reason: from getter */
    public boolean getIsStartHandle() {
        return this.isStartHandle;
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2599d0
    @NotNull
    /* renamed from: b, reason: from getter */
    public C2622p getInfo() {
        return this.info;
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2599d0
    @NotNull
    /* renamed from: c */
    public EnumC2600e mo9993c() {
        return getStartSlot() < getEndSlot() ? EnumC2600e.NOT_CROSSED : getStartSlot() > getEndSlot() ? EnumC2600e.CROSSED : this.info.m10211d();
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2599d0
    /* renamed from: d, reason: from getter */
    public Selection getPreviousSelection() {
        return this.previousSelection;
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2599d0
    /* renamed from: e */
    public boolean mo9995e(InterfaceC2599d0 other) {
        if (getPreviousSelection() == null || other == null || !(other instanceof SingleSelectionLayout)) {
            return true;
        }
        SingleSelectionLayout singleSelectionLayout = (SingleSelectionLayout) other;
        return (getStartSlot() == singleSelectionLayout.getStartSlot() && getEndSlot() == singleSelectionLayout.getEndSlot() && getIsStartHandle() == singleSelectionLayout.getIsStartHandle() && !this.info.m10221n(singleSelectionLayout.info)) ? false : true;
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2599d0
    @NotNull
    /* renamed from: f */
    public C2622p mo9996f() {
        return this.info;
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2599d0
    @NotNull
    /* renamed from: g */
    public C2622p mo9997g() {
        return this.info;
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2599d0
    public int getSize() {
        return 1;
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2599d0
    /* renamed from: h, reason: from getter */
    public int getStartSlot() {
        return this.startSlot;
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2599d0
    @NotNull
    /* renamed from: i */
    public C2622p mo9999i() {
        return this.info;
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2599d0
    /* renamed from: j, reason: from getter */
    public int getEndSlot() {
        return this.endSlot;
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2599d0
    @NotNull
    /* renamed from: l */
    public AbstractC1781u<Selection> mo10002l(@NotNull Selection selection) {
        return C1783v.m6259b(this.info.getSelectableId(), ((selection.getHandlesCrossed() || selection.getStart().getOffset() <= selection.getEnd().getOffset()) && (!selection.getHandlesCrossed() || selection.getStart().getOffset() > selection.getEnd().getOffset())) ? selection : Selection.m10227b(selection, null, null, !selection.getHandlesCrossed(), 3, null));
    }

    @NotNull
    public String toString() {
        return "SingleSelectionLayout(isStartHandle=" + getIsStartHandle() + ", crossed=" + mo9993c() + ", info=\n\t" + this.info + ')';
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2599d0
    /* renamed from: k */
    public void mo10001k(@NotNull Function1<? super C2622p, Unit> block) {
    }
}
