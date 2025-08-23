package kotlin;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.C3056i;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;
import p795z0.InterfaceC86424b;

/* compiled from: SlotTable.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0017R\u0016\u0010%\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\u0017¨\u0006&"}, m122960d2 = {"Ln0/z2;", "", "Lz0/b;", "Landroidx/compose/runtime/i;", "table", "", LocalState.JSON_PROPERTY_PARENT, "Ln0/k0;", "group", "Ln0/a3;", "path", "<init>", "(Landroidx/compose/runtime/i;ILn0/k0;Ln0/a3;)V", "", "hasNext", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lz0/b;", "d", "Landroidx/compose/runtime/i;", "getTable", "()Landroidx/compose/runtime/i;", "e", "I", "getParent", "()I", PhoneLaunchActivity.TAG, "Ln0/k0;", "getGroup", "()Ln0/k0;", "g", "Ln0/a3;", "getPath", "()Ln0/a3;", "h", "version", "i", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n0.z2 */
/* loaded from: classes.dex */
public final class C53521z2 implements Iterator<InterfaceC86424b>, KMappedMarker {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C3056i table;

    /* renamed from: e, reason: from kotlin metadata */
    public final int parent;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C53458k0 group;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final AbstractC53411a3 path;

    /* renamed from: h, reason: from kotlin metadata */
    public final int version;

    /* renamed from: i, reason: from kotlin metadata */
    public int index;

    public C53521z2(@NotNull C3056i c3056i, int i14, @NotNull C53458k0 c53458k0, @NotNull AbstractC53411a3 abstractC53411a3) {
        this.table = c3056i;
        this.parent = i14;
        this.group = c53458k0;
        this.path = abstractC53411a3;
        this.version = c3056i.getVersion();
    }

    @Override // java.util.Iterator
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InterfaceC86424b next() {
        Object obj;
        ArrayList<Object> arrayListM167464c = this.group.m167464c();
        if (arrayListM167464c != null) {
            int i14 = this.index;
            this.index = i14 + 1;
            obj = arrayListM167464c.get(i14);
        } else {
            obj = null;
        }
        if (obj instanceof C53417c) {
            return new C53465l2(this.table, ((C53417c) obj).getLocation(), this.version);
        }
        if (obj instanceof C53458k0) {
            return new C53416b3(this.table, this.parent, (C53458k0) obj, new C53415b2(this.path, this.index - 1));
        }
        C3049b.m12492t("Unexpected group information structure");
        throw new KotlinNothingValueException();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        ArrayList<Object> arrayListM167464c = this.group.m167464c();
        return arrayListM167464c != null && this.index < arrayListM167464c.size();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
