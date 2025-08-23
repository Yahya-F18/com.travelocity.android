package androidx.compose.runtime;

import androidx.collection.C1750e0;
import androidx.collection.C1752f0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.C53417c;
import kotlin.C53453j0;
import kotlin.C53458k0;
import kotlin.C53469m2;
import kotlin.C53476o1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;
import p795z0.InterfaceC86423a;
import p795z0.InterfaceC86424b;

/* compiled from: SlotTable.kt */
@Metadata(m122959d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010(\n\u0002\b-\b\u0000\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\nJ\u0015\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u001aJ?\u0010!\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u000b2&\u0010\u001f\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cj\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d\u0018\u0001`\u001eH\u0000¢\u0006\u0004\b!\u0010\"J\u008f\u0001\u00101\u001a\u00020 2\u0006\u0010#\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u00062\u000e\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0'2\u0006\u0010*\u001a\u00020\u00062\u0016\u0010-\u001a\u0012\u0012\u0004\u0012\u00020\b0+j\b\u0012\u0004\u0012\u00020\b`,2&\u0010\u001f\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cj\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d\u0018\u0001`\u001e2\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.H\u0000¢\u0006\u0004\b1\u00102J\u0087\u0001\u00103\u001a\u00020 2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u00062\u000e\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0'2\u0006\u0010*\u001a\u00020\u00062\u0016\u0010-\u001a\u0012\u0012\u0004\u0012\u00020\b0+j\b\u0012\u0004\u0012\u00020\b`,2&\u0010\u001f\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cj\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d\u0018\u0001`\u001e2\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.H\u0000¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u0015¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u0004\u0018\u00010\u001d2\u0006\u00107\u001a\u00020\u0006¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020 ¢\u0006\u0004\b:\u0010\u0005J\r\u0010;\u001a\u00020 ¢\u0006\u0004\b;\u0010\u0005J!\u0010=\u001a\u0004\u0018\u00010(2\u0006\u00107\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u0006H\u0000¢\u0006\u0004\b=\u0010>J\u0016\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00030?H\u0096\u0002¢\u0006\u0004\b@\u0010AR$\u0010%\u001a\u00020$2\u0006\u0010B\u001a\u00020$8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR$\u0010&\u001a\u00020\u00062\u0006\u0010B\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR4\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0'2\u000e\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0'8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR$\u0010*\u001a\u00020\u00062\u0006\u0010B\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bO\u0010H\u001a\u0004\bP\u0010JR\u0016\u0010R\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010HR$\u0010#\u001a\u00020\u00152\u0006\u0010B\u001a\u00020\u00158\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u00106R\"\u0010Y\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010H\u001a\u0004\bV\u0010J\"\u0004\bW\u0010XR2\u0010-\u001a\u0012\u0012\u0004\u0012\u00020\b0+j\b\u0012\u0004\u0012\u00020\b`,8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b!\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^RB\u0010\u001f\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cj\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d\u0018\u0001`\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR*\u00100\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\u0014\u0010k\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bk\u00106¨\u0006l"}, m122960d2 = {"Landroidx/compose/runtime/i;", "Lz0/a;", "", "Lz0/b;", "<init>", "()V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Ln0/c;", "L", "(I)Ln0/c;", "Landroidx/compose/runtime/h;", "E", "()Landroidx/compose/runtime/h;", "Landroidx/compose/runtime/j;", "F", "()Landroidx/compose/runtime/j;", "b", "anchor", "j", "(Ln0/c;)I", "", "G", "(Ln0/c;)Z", "groupIndex", "D", "(ILn0/c;)Z", "reader", "Ljava/util/HashMap;", "Ln0/k0;", "Lkotlin/collections/HashMap;", "sourceInformationMap", "", "k", "(Landroidx/compose/runtime/h;Ljava/util/HashMap;)V", "writer", "", "groups", "groupsSize", "", "", "slots", "slotsSize", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "anchors", "Landroidx/collection/e0;", "Landroidx/collection/f0;", "calledByMap", "n", "(Landroidx/compose/runtime/j;[II[Ljava/lang/Object;ILjava/util/ArrayList;Ljava/util/HashMap;Landroidx/collection/e0;)V", "H", "([II[Ljava/lang/Object;ILjava/util/ArrayList;Ljava/util/HashMap;Landroidx/collection/e0;)V", "q", "()Z", "group", "K", "(I)Ln0/k0;", "o", "p", "slotIndex", "J", "(II)Ljava/lang/Object;", "", "iterator", "()Ljava/util/Iterator;", "<set-?>", "d", "[I", "u", "()[I", "e", "I", Defaults.ABLY_VERSION_PARAM, "()I", PhoneLaunchActivity.TAG, "[Ljava/lang/Object;", "w", "()[Ljava/lang/Object;", "g", "y", "h", "readers", "i", "Z", "C", "B", "setVersion$runtime_release", "(I)V", "version", "Ljava/util/ArrayList;", "s", "()Ljava/util/ArrayList;", "setAnchors$runtime_release", "(Ljava/util/ArrayList;)V", "l", "Ljava/util/HashMap;", "A", "()Ljava/util/HashMap;", "setSourceInformationMap$runtime_release", "(Ljava/util/HashMap;)V", "m", "Landroidx/collection/e0;", "t", "()Landroidx/collection/e0;", "setCalledByMap$runtime_release", "(Landroidx/collection/e0;)V", "isEmpty", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.runtime.i */
/* loaded from: classes.dex */
public final class C3056i implements InterfaceC86423a, Iterable<InterfaceC86424b>, KMappedMarker {

    /* renamed from: e, reason: from kotlin metadata */
    public int groupsSize;

    /* renamed from: g, reason: from kotlin metadata */
    public int slotsSize;

    /* renamed from: h, reason: from kotlin metadata */
    public int readers;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean writer;

    /* renamed from: j, reason: from kotlin metadata */
    public int version;

    /* renamed from: l, reason: from kotlin metadata */
    public HashMap<C53417c, C53458k0> sourceInformationMap;

    /* renamed from: m, reason: from kotlin metadata */
    public C1750e0<C1752f0> calledByMap;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public int[] groups = new int[0];

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public Object[] slots = new Object[0];

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public ArrayList<C53417c> anchors = new ArrayList<>();

    /* renamed from: A */
    public final HashMap<C53417c, C53458k0> m12609A() {
        return this.sourceInformationMap;
    }

    /* renamed from: B, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    /* renamed from: C, reason: from getter */
    public final boolean getWriter() {
        return this.writer;
    }

    /* renamed from: D */
    public final boolean m12612D(int groupIndex, @NotNull C53417c anchor) {
        if (this.writer) {
            C3049b.m12491s("Writer is active");
        }
        if (!(groupIndex >= 0 && groupIndex < this.groupsSize)) {
            C3049b.m12491s("Invalid group index");
        }
        if (m12615G(anchor)) {
            int iM167515I = C53469m2.m167515I(this.groups, groupIndex) + groupIndex;
            int iM167373a = anchor.getLocation();
            if (groupIndex <= iM167373a && iM167373a < iM167515I) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    /* renamed from: E */
    public final SlotReader m12613E() {
        if (this.writer) {
            throw new IllegalStateException("Cannot read while a writer is pending");
        }
        this.readers++;
        return new SlotReader(this);
    }

    @NotNull
    /* renamed from: F */
    public final SlotWriter m12614F() {
        if (this.writer) {
            C3049b.m12491s("Cannot start a writer when another writer is pending");
        }
        if (!(this.readers <= 0)) {
            C3049b.m12491s("Cannot start a writer when a reader is pending");
        }
        this.writer = true;
        this.version++;
        return new SlotWriter(this);
    }

    /* renamed from: G */
    public final boolean m12615G(@NotNull C53417c anchor) {
        int iM167527U;
        return anchor.m167374b() && (iM167527U = C53469m2.m167527U(this.anchors, anchor.getLocation(), this.groupsSize)) >= 0 && Intrinsics.m123810e(this.anchors.get(iM167527U), anchor);
    }

    /* renamed from: H */
    public final void m12616H(@NotNull int[] groups, int groupsSize, @NotNull Object[] slots, int slotsSize, @NotNull ArrayList<C53417c> anchors, HashMap<C53417c, C53458k0> sourceInformationMap, C1750e0<C1752f0> calledByMap) {
        this.groups = groups;
        this.groupsSize = groupsSize;
        this.slots = slots;
        this.slotsSize = slotsSize;
        this.anchors = anchors;
        this.sourceInformationMap = sourceInformationMap;
        this.calledByMap = calledByMap;
    }

    /* renamed from: J */
    public final Object m12617J(int group, int slotIndex) {
        int iM167528V = C53469m2.m167528V(this.groups, group);
        int i14 = group + 1;
        return (slotIndex < 0 || slotIndex >= (i14 < this.groupsSize ? C53469m2.m167512F(this.groups, i14) : this.slots.length) - iM167528V) ? InterfaceC3048a.INSTANCE.m12453a() : this.slots[iM167528V + slotIndex];
    }

    /* renamed from: K */
    public final C53458k0 m12618K(int group) {
        C53417c c53417cM12619L;
        HashMap<C53417c, C53458k0> map = this.sourceInformationMap;
        if (map == null || (c53417cM12619L = m12619L(group)) == null) {
            return null;
        }
        return map.get(c53417cM12619L);
    }

    /* renamed from: L */
    public final C53417c m12619L(int index) {
        int i14;
        if (this.writer) {
            C3049b.m12491s("use active SlotWriter to crate an anchor for location instead");
        }
        if (index < 0 || index >= (i14 = this.groupsSize)) {
            return null;
        }
        return C53469m2.m167513G(this.anchors, index, i14);
    }

    @NotNull
    /* renamed from: b */
    public final C53417c m12620b(int index) {
        if (this.writer) {
            C3049b.m12491s("use active SlotWriter to create an anchor location instead");
        }
        boolean z14 = false;
        if (index >= 0 && index < this.groupsSize) {
            z14 = true;
        }
        if (!z14) {
            C53476o1.m167579a("Parameter index is out of range");
        }
        ArrayList<C53417c> arrayList = this.anchors;
        int iM167527U = C53469m2.m167527U(arrayList, index, this.groupsSize);
        if (iM167527U >= 0) {
            return arrayList.get(iM167527U);
        }
        C53417c c53417c = new C53417c(index);
        arrayList.add(-(iM167527U + 1), c53417c);
        return c53417c;
    }

    public boolean isEmpty() {
        return this.groupsSize == 0;
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<InterfaceC86424b> iterator() {
        return new C53453j0(this, 0, this.groupsSize);
    }

    /* renamed from: j */
    public final int m12621j(@NotNull C53417c anchor) {
        if (this.writer) {
            C3049b.m12491s("Use active SlotWriter to determine anchor location instead");
        }
        if (!anchor.m167374b()) {
            C53476o1.m167579a("Anchor refers to a group that was removed");
        }
        return anchor.getLocation();
    }

    /* renamed from: k */
    public final void m12622k(@NotNull SlotReader reader, HashMap<C53417c, C53458k0> sourceInformationMap) {
        if (!(reader.getTable() == this && this.readers > 0)) {
            C3049b.m12491s("Unexpected reader close()");
        }
        this.readers--;
        if (sourceInformationMap != null) {
            synchronized (this) {
                try {
                    HashMap<C53417c, C53458k0> map = this.sourceInformationMap;
                    if (map != null) {
                        map.putAll(sourceInformationMap);
                    } else {
                        this.sourceInformationMap = sourceInformationMap;
                    }
                    Unit unit = Unit.f159932a;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    /* renamed from: n */
    public final void m12623n(@NotNull SlotWriter writer, @NotNull int[] groups, int groupsSize, @NotNull Object[] slots, int slotsSize, @NotNull ArrayList<C53417c> anchors, HashMap<C53417c, C53458k0> sourceInformationMap, C1750e0<C1752f0> calledByMap) {
        if (!(writer.getTable() == this && this.writer)) {
            C53476o1.m167579a("Unexpected writer close()");
        }
        this.writer = false;
        m12616H(groups, groupsSize, slots, slotsSize, anchors, sourceInformationMap, calledByMap);
    }

    /* renamed from: o */
    public final void m12624o() {
        this.calledByMap = new C1750e0<>(0, 1, null);
    }

    /* renamed from: p */
    public final void m12625p() {
        this.sourceInformationMap = new HashMap<>();
    }

    /* renamed from: q */
    public final boolean m12626q() {
        return this.groupsSize > 0 && C53469m2.m167510D(this.groups, 0);
    }

    @NotNull
    /* renamed from: s */
    public final ArrayList<C53417c> m12627s() {
        return this.anchors;
    }

    /* renamed from: t */
    public final C1750e0<C1752f0> m12628t() {
        return this.calledByMap;
    }

    @NotNull
    /* renamed from: u, reason: from getter */
    public final int[] getGroups() {
        return this.groups;
    }

    /* renamed from: v, reason: from getter */
    public final int getGroupsSize() {
        return this.groupsSize;
    }

    @NotNull
    /* renamed from: w, reason: from getter */
    public final Object[] getSlots() {
        return this.slots;
    }

    /* renamed from: y, reason: from getter */
    public final int getSlotsSize() {
        return this.slotsSize;
    }
}
