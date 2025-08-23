package androidx.compose.runtime;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.C53417c;
import kotlin.C53458k0;
import kotlin.C53463l0;
import kotlin.C53469m2;
import kotlin.C53476o1;
import kotlin.C53483q0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SlotTable.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b!\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u0004\u0018\u00010\u0001*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u0001*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u001d\u0010\f\u001a\u0004\u0018\u00010\u0001*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\nJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u000eJ\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u000eJ\u0015\u0010\u0016\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u000eJ\u0015\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\u0011J\u0017\u0010\u0018\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\u0014J\u0017\u0010\u0019\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\u0014J\u0015\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001a\u0010\u0011J\u0015\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001b\u0010\u0011J\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\u0014J\u001f\u0010\u001e\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b \u0010!J\r\u0010#\u001a\u00020\"¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\"¢\u0006\u0004\b%\u0010$J\r\u0010&\u001a\u00020\"¢\u0006\u0004\b&\u0010$J\r\u0010'\u001a\u00020\"¢\u0006\u0004\b'\u0010$J\r\u0010(\u001a\u00020\"¢\u0006\u0004\b(\u0010$J\r\u0010)\u001a\u00020\u0007¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\"¢\u0006\u0004\b+\u0010$J\u0015\u0010,\u001a\u00020\"2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b,\u0010-J\u0015\u0010.\u001a\u00020\"2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b.\u0010-J\r\u0010/\u001a\u00020\"¢\u0006\u0004\b/\u0010$J\u0013\u00102\u001a\b\u0012\u0004\u0012\u00020100¢\u0006\u0004\b2\u00103J\u000f\u00105\u001a\u000204H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u0002072\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b8\u00109R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b8\u0010:\u001a\u0004\b;\u0010<R\u0014\u0010>\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010=R\u0014\u0010@\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010?R\u001c\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010BR\u0014\u0010D\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010?R6\u0010I\u001a\"\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020F\u0018\u00010Ej\u0010\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020F\u0018\u0001`G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010HR$\u0010N\u001a\u00020\u000f2\u0006\u0010J\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b/\u0010K\u001a\u0004\bL\u0010MR$\u0010P\u001a\u00020\u00072\u0006\u0010J\u001a\u00020\u00078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b2\u0010?\u001a\u0004\bO\u0010*R$\u0010R\u001a\u00020\u00072\u0006\u0010J\u001a\u00020\u00078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bL\u0010?\u001a\u0004\bQ\u0010*R$\u0010T\u001a\u00020\u00072\u0006\u0010J\u001a\u00020\u00078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bQ\u0010?\u001a\u0004\bS\u0010*R\u0014\u0010W\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010VR\u0016\u0010Y\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010?R\u0016\u0010[\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010?R\u0016\u0010]\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010?R$\u0010`\u001a\u00020\u000f2\u0006\u0010J\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b^\u0010K\u001a\u0004\b_\u0010MR\u0011\u0010b\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\ba\u0010*R\u0011\u0010c\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b?\u0010MR\u0011\u0010e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\bd\u0010MR\u0011\u0010g\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\bf\u0010MR\u0011\u0010i\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bh\u0010*R\u0011\u0010j\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bZ\u0010*R\u0011\u0010k\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\\\u0010*R\u0011\u0010m\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bl\u0010*R\u0011\u0010o\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\bn\u0010MR\u0013\u0010p\u001a\u0004\u0018\u00010\u00018F¢\u0006\u0006\u001a\u0004\b^\u0010!R\u0013\u0010q\u001a\u0004\u0018\u00010\u00018F¢\u0006\u0006\u001a\u0004\bX\u0010!R\u0011\u0010s\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\br\u0010*R\u0011\u0010u\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bt\u0010*¨\u0006v"}, m122960d2 = {"Landroidx/compose/runtime/h;", "", "Landroidx/compose/runtime/i;", "table", "<init>", "(Landroidx/compose/runtime/i;)V", "", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "M", "([II)Ljava/lang/Object;", "b", "O", "P", "(I)I", "", "J", "(I)Z", "N", "L", "(I)Ljava/lang/Object;", "E", "C", "G", "D", "z", "F", "e", "A", "group", "B", "(II)Ljava/lang/Object;", "K", "()Ljava/lang/Object;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", PhoneLaunchActivity.TAG, "d", "U", "V", "S", "()I", "T", "Q", "(I)V", "R", "g", "", "Ln0/q0;", "h", "()Ljava/util/List;", "", "toString", "()Ljava/lang/String;", "Ln0/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Ln0/c;", "Landroidx/compose/runtime/i;", "y", "()Landroidx/compose/runtime/i;", "[I", "groups", "I", "groupsSize", "", "[Ljava/lang/Object;", "slots", "slotsSize", "Ljava/util/HashMap;", "Ln0/k0;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "sourceInformationMap", "<set-?>", "Z", "i", "()Z", "closed", "k", "currentGroup", "j", "currentEnd", "u", LocalState.JSON_PROPERTY_PARENT, "Ln0/l0;", "Ln0/l0;", "currentSlotStack", "l", "emptyCount", "m", "currentSlot", "n", "currentSlotEnd", "o", "r", "hadNext", "x", "size", "isNode", "H", "isGroupEnd", "t", "inEmpty", "p", "groupSize", "groupEnd", "groupKey", "q", "groupSlotIndex", "s", "hasObjectKey", "groupObjectKey", "groupAux", Defaults.ABLY_VERSION_PARAM, "parentNodes", "w", "remainingSlots", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.runtime.h, reason: from toString */
/* loaded from: classes.dex */
public final class SlotReader {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C3056i table;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final int[] groups;

    /* renamed from: c, reason: from kotlin metadata */
    public final int groupsSize;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Object[] slots;

    /* renamed from: e, reason: from kotlin metadata */
    public final int slotsSize;

    /* renamed from: f, reason: from kotlin metadata */
    public HashMap<C53417c, C53458k0> sourceInformationMap;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean closed;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public int current;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public int end;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public int parent;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C53463l0 currentSlotStack;

    /* renamed from: l, reason: from kotlin metadata */
    public int emptyCount;

    /* renamed from: m, reason: from kotlin metadata */
    public int currentSlot;

    /* renamed from: n, reason: from kotlin metadata */
    public int currentSlotEnd;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean hadNext;

    public SlotReader(@NotNull C3056i c3056i) {
        this.table = c3056i;
        this.groups = c3056i.getGroups();
        int groupsSize = c3056i.getGroupsSize();
        this.groupsSize = groupsSize;
        this.slots = c3056i.getSlots();
        this.slotsSize = c3056i.getSlotsSize();
        this.end = groupsSize;
        this.parent = -1;
        this.currentSlotStack = new C53463l0();
    }

    /* renamed from: A */
    public final Object m12561A(int index) {
        return m12562B(this.current, index);
    }

    /* renamed from: B */
    public final Object m12562B(int group, int index) {
        int iM167528V = C53469m2.m167528V(this.groups, group);
        int i14 = group + 1;
        int i15 = iM167528V + index;
        return i15 < (i14 < this.groupsSize ? C53469m2.m167512F(this.groups, i14) : this.slotsSize) ? this.slots[i15] : InterfaceC3048a.INSTANCE.m12453a();
    }

    /* renamed from: C */
    public final int m12563C(int index) {
        return C53469m2.m167521O(this.groups, index);
    }

    /* renamed from: D */
    public final Object m12564D(int index) {
        return m12575O(this.groups, index);
    }

    /* renamed from: E */
    public final int m12565E(int index) {
        return C53469m2.m167515I(this.groups, index);
    }

    /* renamed from: F */
    public final boolean m12566F(int index) {
        return C53469m2.m167517K(this.groups, index);
    }

    /* renamed from: G */
    public final boolean m12567G(int index) {
        return C53469m2.m167518L(this.groups, index);
    }

    /* renamed from: H */
    public final boolean m12568H() {
        return m12602t() || this.current == this.end;
    }

    /* renamed from: I */
    public final boolean m12569I() {
        return C53469m2.m167520N(this.groups, this.current);
    }

    /* renamed from: J */
    public final boolean m12570J(int index) {
        return C53469m2.m167520N(this.groups, index);
    }

    /* renamed from: K */
    public final Object m12571K() {
        int i14;
        if (this.emptyCount > 0 || (i14 = this.currentSlot) >= this.currentSlotEnd) {
            this.hadNext = false;
            return InterfaceC3048a.INSTANCE.m12453a();
        }
        this.hadNext = true;
        Object[] objArr = this.slots;
        this.currentSlot = i14 + 1;
        return objArr[i14];
    }

    /* renamed from: L */
    public final Object m12572L(int index) {
        if (C53469m2.m167520N(this.groups, index)) {
            return m12573M(this.groups, index);
        }
        return null;
    }

    /* renamed from: M */
    public final Object m12573M(int[] iArr, int i14) {
        return C53469m2.m167520N(iArr, i14) ? this.slots[C53469m2.m167524R(iArr, i14)] : InterfaceC3048a.INSTANCE.m12453a();
    }

    /* renamed from: N */
    public final int m12574N(int index) {
        return C53469m2.m167523Q(this.groups, index);
    }

    /* renamed from: O */
    public final Object m12575O(int[] iArr, int i14) {
        if (C53469m2.m167518L(iArr, i14)) {
            return this.slots[C53469m2.m167525S(iArr, i14)];
        }
        return null;
    }

    /* renamed from: P */
    public final int m12576P(int index) {
        return C53469m2.m167526T(this.groups, index);
    }

    /* renamed from: Q */
    public final void m12577Q(int index) {
        if (!(this.emptyCount == 0)) {
            C3049b.m12491s("Cannot reposition while in an empty region");
        }
        this.current = index;
        int iM167526T = index < this.groupsSize ? C53469m2.m167526T(this.groups, index) : -1;
        this.parent = iM167526T;
        if (iM167526T < 0) {
            this.end = this.groupsSize;
        } else {
            this.end = iM167526T + C53469m2.m167515I(this.groups, iM167526T);
        }
        this.currentSlot = 0;
        this.currentSlotEnd = 0;
    }

    /* renamed from: R */
    public final void m12578R(int index) {
        int iM167515I = C53469m2.m167515I(this.groups, index) + index;
        int i14 = this.current;
        if (!(i14 >= index && i14 <= iM167515I)) {
            C3049b.m12491s("Index " + index + " is not a parent of " + i14);
        }
        this.parent = index;
        this.end = iM167515I;
        this.currentSlot = 0;
        this.currentSlotEnd = 0;
    }

    /* renamed from: S */
    public final int m12579S() {
        if (!(this.emptyCount == 0)) {
            C3049b.m12491s("Cannot skip while in an empty region");
        }
        int iM167523Q = C53469m2.m167520N(this.groups, this.current) ? 1 : C53469m2.m167523Q(this.groups, this.current);
        int i14 = this.current;
        this.current = i14 + C53469m2.m167515I(this.groups, i14);
        return iM167523Q;
    }

    /* renamed from: T */
    public final void m12580T() {
        if (!(this.emptyCount == 0)) {
            C3049b.m12491s("Cannot skip the enclosing group while in an empty region");
        }
        this.current = this.end;
        this.currentSlot = 0;
        this.currentSlotEnd = 0;
    }

    /* renamed from: U */
    public final void m12581U() {
        C53458k0 c53458k0;
        if (this.emptyCount <= 0) {
            int i14 = this.parent;
            int i15 = this.current;
            if (!(C53469m2.m167526T(this.groups, i15) == i14)) {
                C53476o1.m167579a("Invalid slot table detected");
            }
            HashMap<C53417c, C53458k0> map = this.sourceInformationMap;
            if (map != null && (c53458k0 = map.get(m12583a(i14))) != null) {
                c53458k0.m167469h(this.table, i15);
            }
            C53463l0 c53463l0 = this.currentSlotStack;
            int i16 = this.currentSlot;
            int i17 = this.currentSlotEnd;
            if (i16 == 0 && i17 == 0) {
                c53463l0.m167486j(-1);
            } else {
                c53463l0.m167486j(i16);
            }
            this.parent = i15;
            this.end = C53469m2.m167515I(this.groups, i15) + i15;
            int i18 = i15 + 1;
            this.current = i18;
            this.currentSlot = C53469m2.m167528V(this.groups, i15);
            this.currentSlotEnd = i15 >= this.groupsSize - 1 ? this.slotsSize : C53469m2.m167512F(this.groups, i18);
        }
    }

    /* renamed from: V */
    public final void m12582V() {
        if (this.emptyCount <= 0) {
            if (!C53469m2.m167520N(this.groups, this.current)) {
                C53476o1.m167579a("Expected a node group");
            }
            m12581U();
        }
    }

    @NotNull
    /* renamed from: a */
    public final C53417c m12583a(int index) {
        ArrayList<C53417c> arrayListM12627s = this.table.m12627s();
        int iM167527U = C53469m2.m167527U(arrayListM12627s, index, this.groupsSize);
        if (iM167527U >= 0) {
            return arrayListM12627s.get(iM167527U);
        }
        C53417c c53417c = new C53417c(index);
        arrayListM12627s.add(-(iM167527U + 1), c53417c);
        return c53417c;
    }

    /* renamed from: b */
    public final Object m12584b(int[] iArr, int i14) {
        return C53469m2.m167516J(iArr, i14) ? this.slots[C53469m2.m167508B(iArr, i14)] : InterfaceC3048a.INSTANCE.m12453a();
    }

    /* renamed from: c */
    public final void m12585c() {
        this.emptyCount++;
    }

    /* renamed from: d */
    public final void m12586d() {
        this.closed = true;
        this.table.m12622k(this, this.sourceInformationMap);
    }

    /* renamed from: e */
    public final boolean m12587e(int index) {
        return C53469m2.m167510D(this.groups, index);
    }

    /* renamed from: f */
    public final void m12588f() {
        if (!(this.emptyCount > 0)) {
            C53476o1.m167579a("Unbalanced begin/end empty");
        }
        this.emptyCount--;
    }

    /* renamed from: g */
    public final void m12589g() {
        if (this.emptyCount == 0) {
            if (!(this.current == this.end)) {
                C3049b.m12491s("endGroup() not called at the end of a group");
            }
            int iM167526T = C53469m2.m167526T(this.groups, this.parent);
            this.parent = iM167526T;
            this.end = iM167526T < 0 ? this.groupsSize : C53469m2.m167515I(this.groups, iM167526T) + iM167526T;
            int iM167485i = this.currentSlotStack.m167485i();
            if (iM167485i < 0) {
                this.currentSlot = 0;
                this.currentSlotEnd = 0;
            } else {
                this.currentSlot = iM167485i;
                this.currentSlotEnd = iM167526T >= this.groupsSize - 1 ? this.slotsSize : C53469m2.m167512F(this.groups, iM167526T + 1);
            }
        }
    }

    @NotNull
    /* renamed from: h */
    public final List<C53483q0> m12590h() {
        ArrayList arrayList = new ArrayList();
        if (this.emptyCount <= 0) {
            int i14 = 0;
            int iM167515I = this.current;
            while (true) {
                int i15 = i14;
                if (iM167515I >= this.end) {
                    break;
                }
                i14 = i15 + 1;
                arrayList.add(new C53483q0(C53469m2.m167521O(this.groups, iM167515I), m12575O(this.groups, iM167515I), iM167515I, C53469m2.m167520N(this.groups, iM167515I) ? 1 : C53469m2.m167523Q(this.groups, iM167515I), i15));
                iM167515I += C53469m2.m167515I(this.groups, iM167515I);
            }
        }
        return arrayList;
    }

    /* renamed from: i, reason: from getter */
    public final boolean getClosed() {
        return this.closed;
    }

    /* renamed from: j, reason: from getter */
    public final int getEnd() {
        return this.end;
    }

    /* renamed from: k, reason: from getter */
    public final int getCurrent() {
        return this.current;
    }

    /* renamed from: l */
    public final Object m12594l() {
        int i14 = this.current;
        if (i14 < this.end) {
            return m12584b(this.groups, i14);
        }
        return 0;
    }

    /* renamed from: m */
    public final int m12595m() {
        return this.end;
    }

    /* renamed from: n */
    public final int m12596n() {
        int i14 = this.current;
        if (i14 < this.end) {
            return C53469m2.m167521O(this.groups, i14);
        }
        return 0;
    }

    /* renamed from: o */
    public final Object m12597o() {
        int i14 = this.current;
        if (i14 < this.end) {
            return m12575O(this.groups, i14);
        }
        return null;
    }

    /* renamed from: p */
    public final int m12598p() {
        return C53469m2.m167515I(this.groups, this.current);
    }

    /* renamed from: q */
    public final int m12599q() {
        return this.currentSlot - C53469m2.m167528V(this.groups, this.parent);
    }

    /* renamed from: r, reason: from getter */
    public final boolean getHadNext() {
        return this.hadNext;
    }

    /* renamed from: s */
    public final boolean m12601s() {
        int i14 = this.current;
        return i14 < this.end && C53469m2.m167518L(this.groups, i14);
    }

    /* renamed from: t */
    public final boolean m12602t() {
        return this.emptyCount > 0;
    }

    @NotNull
    public String toString() {
        return "SlotReader(current=" + this.current + ", key=" + m12596n() + ", parent=" + this.parent + ", end=" + this.end + ')';
    }

    /* renamed from: u, reason: from getter */
    public final int getParent() {
        return this.parent;
    }

    /* renamed from: v */
    public final int m12604v() {
        int i14 = this.parent;
        if (i14 >= 0) {
            return C53469m2.m167523Q(this.groups, i14);
        }
        return 0;
    }

    /* renamed from: w */
    public final int m12605w() {
        return this.currentSlotEnd - this.currentSlot;
    }

    /* renamed from: x, reason: from getter */
    public final int getGroupsSize() {
        return this.groupsSize;
    }

    @NotNull
    /* renamed from: y, reason: from getter */
    public final C3056i getTable() {
        return this.table;
    }

    /* renamed from: z */
    public final Object m12608z(int index) {
        return m12584b(this.groups, index);
    }
}
