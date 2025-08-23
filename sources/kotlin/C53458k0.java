package kotlin;

import androidx.compose.runtime.C3056i;
import androidx.compose.runtime.SlotWriter;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SlotTable.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001J\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u0014R\u0017\u0010\u001d\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR6\u0010%\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001ej\n\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010+\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006,"}, m122960d2 = {"Ln0/k0;", "", "Landroidx/compose/runtime/j;", "writer", "", "group", "", "i", "(Landroidx/compose/runtime/j;I)V", "Landroidx/compose/runtime/i;", "table", "h", "(Landroidx/compose/runtime/i;I)V", "predecessor", "b", "(Landroidx/compose/runtime/j;II)V", "Ln0/c;", "anchor", "", "g", "(Ln0/c;)Z", PhoneLaunchActivity.TAG, "()Ln0/k0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)V", "e", "I", "d", "()I", Element.JSON_PROPERTY_KEY, "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/ArrayList;", "setGroups", "(Ljava/util/ArrayList;)V", "groups", "Z", "getClosed", "()Z", "setClosed", "(Z)V", "closed", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n0.k0 */
/* loaded from: classes.dex */
public final class C53458k0 {

    /* renamed from: a, reason: from kotlin metadata */
    public final int key;

    /* renamed from: b, reason: from kotlin metadata */
    public ArrayList<Object> groups;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean closed;

    /* renamed from: a */
    public final void m167462a(Object group) {
        ArrayList<Object> arrayList = this.groups;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        this.groups = arrayList;
        arrayList.add(group);
    }

    /* renamed from: b */
    public final void m167463b(@NotNull SlotWriter writer, int predecessor, int group) {
        C53417c c53417cM12741o1;
        ArrayList<Object> arrayList = this.groups;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.groups = arrayList;
        }
        int i14 = 0;
        if (predecessor >= 0 && (c53417cM12741o1 = writer.m12741o1(predecessor)) != null) {
            int size = arrayList.size();
            while (true) {
                if (i14 >= size) {
                    i14 = -1;
                    break;
                }
                Object obj = arrayList.get(i14);
                if (Intrinsics.m123810e(obj, c53417cM12741o1) || ((obj instanceof C53458k0) && ((C53458k0) obj).m167466e(c53417cM12741o1))) {
                    break;
                } else {
                    i14++;
                }
            }
        }
        arrayList.add(i14, writer.m12668E(group));
    }

    /* renamed from: c */
    public final ArrayList<Object> m167464c() {
        return this.groups;
    }

    /* renamed from: d, reason: from getter */
    public final int getKey() {
        return this.key;
    }

    /* renamed from: e */
    public final boolean m167466e(C53417c anchor) {
        ArrayList<Object> arrayList = this.groups;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i14 = 0; i14 < size; i14++) {
                Object obj = arrayList.get(i14);
                if (Intrinsics.m123810e(obj, anchor)) {
                    return true;
                }
                if ((obj instanceof C53458k0) && ((C53458k0) obj).m167466e(anchor)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: f */
    public final C53458k0 m167467f() {
        Object obj;
        C53458k0 c53458k0M167467f;
        ArrayList<Object> arrayList = this.groups;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                obj = arrayList.get(size);
                if ((obj instanceof C53458k0) && !((C53458k0) obj).closed) {
                    break;
                }
            }
            obj = null;
        } else {
            obj = null;
        }
        C53458k0 c53458k0 = obj instanceof C53458k0 ? (C53458k0) obj : null;
        return (c53458k0 == null || (c53458k0M167467f = c53458k0.m167467f()) == null) ? this : c53458k0M167467f;
    }

    /* renamed from: g */
    public final boolean m167468g(@NotNull C53417c anchor) {
        ArrayList<Object> arrayList = this.groups;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if (obj instanceof C53417c) {
                    if (Intrinsics.m123810e(obj, anchor)) {
                        arrayList.remove(size);
                    }
                } else if ((obj instanceof C53458k0) && !((C53458k0) obj).m167468g(anchor)) {
                    arrayList.remove(size);
                }
            }
            if (arrayList.isEmpty()) {
                this.groups = null;
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    public final void m167469h(@NotNull C3056i table, int group) {
        m167467f().m167462a(table.m12620b(group));
    }

    /* renamed from: i */
    public final void m167470i(@NotNull SlotWriter writer, int group) {
        m167467f().m167462a(writer.m12668E(group));
    }
}
