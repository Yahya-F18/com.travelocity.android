package androidx.compose.foundation.text.selection;

import androidx.collection.AbstractC1777s;
import androidx.collection.AbstractC1781u;
import androidx.collection.C1756h0;
import androidx.collection.C1783v;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SelectionLayout.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00020\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u00192\u0006\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001f\u0010 J9\u0010%\u001a\u00020\u0011*\b\u0012\u0004\u0012\u00020\f0!2\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u0007H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\nH\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010,\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\nH\u0002¢\u0006\u0004\b,\u0010*J\u0017\u0010/\u001a\u00020\u00072\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001a\u0010\t\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010:\u001a\u0004\b>\u0010<R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010?\u001a\u0004\b1\u0010@R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\b=\u0010CR\u0014\u0010E\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010<R\u0014\u0010H\u001a\u00020F8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010GR\u0014\u0010K\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010JR\u0014\u0010L\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bA\u0010JR\u0014\u0010M\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u0010JR\u0014\u0010O\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010JR\u0014\u0010Q\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010J¨\u0006R"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/k;", "Landroidx/compose/foundation/text/selection/d0;", "Landroidx/collection/s;", "selectableIdToInfoListIndex", "", "Landroidx/compose/foundation/text/selection/p;", "infoList", "", "startSlot", "endSlot", "", "isStartHandle", "Landroidx/compose/foundation/text/selection/q;", "previousSelection", "<init>", "(Landroidx/collection/s;Ljava/util/List;IIZLandroidx/compose/foundation/text/selection/q;)V", "Lkotlin/Function1;", "", "block", "k", "(Lkotlin/jvm/functions/Function1;)V", "other", "e", "(Landroidx/compose/foundation/text/selection/d0;)Z", "selection", "Landroidx/collection/u;", "l", "(Landroidx/compose/foundation/text/selection/q;)Landroidx/collection/u;", "", "toString", "()Ljava/lang/String;", "q", "(Landroidx/compose/foundation/text/selection/k;)Z", "Landroidx/collection/h0;", "info", "minOffset", "maxOffset", "n", "(Landroidx/collection/h0;Landroidx/compose/foundation/text/selection/q;Landroidx/compose/foundation/text/selection/p;II)V", "slot", "isStartSlot", "s", "(IZ)I", "isMinimumSlot", "r", "", "id", "o", "(J)I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/collection/s;", "getSelectableIdToInfoListIndex", "()Landroidx/collection/s;", "b", "Ljava/util/List;", "getInfoList", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "h", "()I", "d", "j", "Z", "()Z", PhoneLaunchActivity.TAG, "Landroidx/compose/foundation/text/selection/q;", "()Landroidx/compose/foundation/text/selection/q;", "getSize", "size", "Landroidx/compose/foundation/text/selection/e;", "()Landroidx/compose/foundation/text/selection/e;", "crossStatus", "g", "()Landroidx/compose/foundation/text/selection/p;", "startInfo", "endInfo", "currentInfo", "i", "firstInfo", "p", "lastInfo", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.selection.k */
/* loaded from: classes.dex */
public final class C2612k implements InterfaceC2599d0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC1777s selectableIdToInfoListIndex;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<C2622p> infoList;

    /* renamed from: c, reason: from kotlin metadata */
    public final int startSlot;

    /* renamed from: d, reason: from kotlin metadata */
    public final int endSlot;

    /* renamed from: e, reason: from kotlin metadata */
    public final boolean isStartHandle;

    /* renamed from: f, reason: from kotlin metadata */
    public final Selection previousSelection;

    /* compiled from: SelectionLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.selection.k$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f13459a;

        static {
            int[] iArr = new int[EnumC2600e.values().length];
            try {
                iArr[EnumC2600e.COLLAPSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2600e.NOT_CROSSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2600e.CROSSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f13459a = iArr;
        }
    }

    /* compiled from: SelectionLayout.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/p;", "info", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/selection/p;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.k$b */
    public static final class b extends Lambda implements Function1<C2622p, Unit> {

        /* renamed from: e */
        public final /* synthetic */ C1756h0<Selection> f13461e;

        /* renamed from: f */
        public final /* synthetic */ Selection f13462f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C1756h0<Selection> c1756h0, Selection selection) {
            super(1);
            this.f13461e = c1756h0;
            this.f13462f = selection;
        }

        /* renamed from: a */
        public final void m10156a(@NotNull C2622p c2622p) {
            C2612k.this.m10150n(this.f13461e, this.f13462f, c2622p, 0, c2622p.m10219l());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C2622p c2622p) {
            m10156a(c2622p);
            return Unit.f159932a;
        }
    }

    public C2612k(@NotNull AbstractC1777s abstractC1777s, @NotNull List<C2622p> list, int i14, int i15, boolean z14, Selection selection) {
        this.selectableIdToInfoListIndex = abstractC1777s;
        this.infoList = list;
        this.startSlot = i14;
        this.endSlot = i15;
        this.isStartHandle = z14;
        this.previousSelection = selection;
        if (list.size() > 1) {
            return;
        }
        throw new IllegalStateException(("MultiSelectionLayout requires an infoList size greater than 1, was " + list.size() + '.').toString());
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2599d0
    /* renamed from: a, reason: from getter */
    public boolean getIsStartHandle() {
        return this.isStartHandle;
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2599d0
    @NotNull
    /* renamed from: b */
    public C2622p getInfo() {
        return getIsStartHandle() ? mo9997g() : mo9996f();
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2599d0
    @NotNull
    /* renamed from: c */
    public EnumC2600e mo9993c() {
        return getStartSlot() < getEndSlot() ? EnumC2600e.NOT_CROSSED : getStartSlot() > getEndSlot() ? EnumC2600e.CROSSED : this.infoList.get(getStartSlot() / 2).m10211d();
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2599d0
    /* renamed from: d, reason: from getter */
    public Selection getPreviousSelection() {
        return this.previousSelection;
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2599d0
    /* renamed from: e */
    public boolean mo9995e(InterfaceC2599d0 other) {
        if (getPreviousSelection() == null || other == null || !(other instanceof C2612k)) {
            return true;
        }
        C2612k c2612k = (C2612k) other;
        return (getIsStartHandle() == c2612k.getIsStartHandle() && getStartSlot() == c2612k.getStartSlot() && getEndSlot() == c2612k.getEndSlot() && !m10153q(c2612k)) ? false : true;
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2599d0
    @NotNull
    /* renamed from: f */
    public C2622p mo9996f() {
        return this.infoList.get(m10155s(getEndSlot(), false));
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2599d0
    @NotNull
    /* renamed from: g */
    public C2622p mo9997g() {
        return this.infoList.get(m10155s(getStartSlot(), true));
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2599d0
    public int getSize() {
        return this.infoList.size();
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
        return mo9993c() == EnumC2600e.CROSSED ? mo9996f() : mo9997g();
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2599d0
    /* renamed from: j, reason: from getter */
    public int getEndSlot() {
        return this.endSlot;
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2599d0
    /* renamed from: k */
    public void mo10001k(@NotNull Function1<? super C2622p, Unit> block) {
        int iM10151o = m10151o(mo9999i().getSelectableId());
        int iM10151o2 = m10151o(m10152p().getSelectableId());
        int i14 = iM10151o + 1;
        if (i14 >= iM10151o2) {
            return;
        }
        while (i14 < iM10151o2) {
            block.invoke(this.infoList.get(i14));
            i14++;
        }
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2599d0
    @NotNull
    /* renamed from: l */
    public AbstractC1781u<Selection> mo10002l(@NotNull Selection selection) {
        if (selection.getStart().getSelectableId() != selection.getEnd().getSelectableId()) {
            C1756h0<Selection> c1756h0M6260c = C1783v.m6260c();
            m10150n(c1756h0M6260c, selection, mo9999i(), (selection.getHandlesCrossed() ? selection.getEnd() : selection.getStart()).getOffset(), mo9999i().m10219l());
            mo10001k(new b(c1756h0M6260c, selection));
            m10150n(c1756h0M6260c, selection, m10152p(), 0, (selection.getHandlesCrossed() ? selection.getStart() : selection.getEnd()).getOffset());
            return c1756h0M6260c;
        }
        if ((selection.getHandlesCrossed() && selection.getStart().getOffset() >= selection.getEnd().getOffset()) || (!selection.getHandlesCrossed() && selection.getStart().getOffset() <= selection.getEnd().getOffset())) {
            return C1783v.m6259b(selection.getStart().getSelectableId(), selection);
        }
        throw new IllegalStateException(("unexpectedly miss-crossed selection: " + selection).toString());
    }

    /* renamed from: n */
    public final void m10150n(C1756h0<Selection> c1756h0, Selection selection, C2622p c2622p, int i14, int i15) {
        Selection selectionM10220m = selection.getHandlesCrossed() ? c2622p.m10220m(i15, i14) : c2622p.m10220m(i14, i15);
        if (i14 <= i15) {
            c1756h0.m6089o(c2622p.getSelectableId(), selectionM10220m);
            return;
        }
        throw new IllegalStateException(("minOffset should be less than or equal to maxOffset: " + selectionM10220m).toString());
    }

    /* renamed from: o */
    public final int m10151o(long id4) {
        try {
            return this.selectableIdToInfoListIndex.m6233b(id4);
        } catch (NoSuchElementException e14) {
            throw new IllegalStateException("Invalid selectableId: " + id4, e14);
        }
    }

    @NotNull
    /* renamed from: p */
    public C2622p m10152p() {
        return mo9993c() == EnumC2600e.CROSSED ? mo9997g() : mo9996f();
    }

    /* renamed from: q */
    public final boolean m10153q(C2612k other) {
        if (getSize() != other.getSize()) {
            return true;
        }
        int size = this.infoList.size();
        for (int i14 = 0; i14 < size; i14++) {
            if (this.infoList.get(i14).m10221n(other.infoList.get(i14))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: r */
    public final int m10154r(int slot, boolean isMinimumSlot) {
        return (slot - (!isMinimumSlot ? 1 : 0)) / 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0017  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m10155s(int r4, boolean r5) {
        /*
            r3 = this;
            androidx.compose.foundation.text.selection.e r0 = r3.mo9993c()
            int[] r1 = androidx.compose.foundation.text.selection.C2612k.a.f13459a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L17
            r2 = 2
            if (r0 == r2) goto L21
            r2 = 3
            if (r0 != r2) goto L1b
            if (r5 != 0) goto L19
        L17:
            r5 = r1
            goto L21
        L19:
            r5 = 0
            goto L21
        L1b:
            kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
            r3.<init>()
            throw r3
        L21:
            int r3 = r3.m10154r(r4, r5)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.C2612k.m10155s(int, boolean):int");
    }

    @NotNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("MultiSelectionLayout(isStartHandle=");
        sb4.append(getIsStartHandle());
        sb4.append(", startPosition=");
        boolean z14 = true;
        float f14 = 2;
        sb4.append((getStartSlot() + 1) / f14);
        sb4.append(", endPosition=");
        sb4.append((getEndSlot() + 1) / f14);
        sb4.append(", crossed=");
        sb4.append(mo9993c());
        sb4.append(", infos=");
        StringBuilder sb5 = new StringBuilder();
        sb5.append("[\n\t");
        List<C2622p> list = this.infoList;
        int size = list.size();
        int i14 = 0;
        while (i14 < size) {
            C2622p c2622p = list.get(i14);
            if (z14) {
                z14 = false;
            } else {
                sb5.append(",\n\t");
            }
            StringBuilder sb6 = new StringBuilder();
            i14++;
            sb6.append(i14);
            sb6.append(" -> ");
            sb6.append(c2622p);
            sb5.append(sb6.toString());
        }
        sb5.append("\n]");
        String string = sb5.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        sb4.append(string);
        sb4.append(')');
        return sb4.toString();
    }
}
