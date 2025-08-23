package kotlin;

import androidx.compose.runtime.C3056i;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;
import p795z0.InterfaceC86424b;

/* compiled from: SlotTable.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00010\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\rH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010%\u001a\u00020 8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R \u0010*\u001a\b\u0012\u0004\u0012\u00020\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006+"}, m122960d2 = {"Ln0/b3;", "Lz0/b;", "", "Landroidx/compose/runtime/i;", "table", "", LocalState.JSON_PROPERTY_PARENT, "Ln0/k0;", "sourceInformation", "Ln0/a3;", "identityPath", "<init>", "(Landroidx/compose/runtime/i;ILn0/k0;Ln0/a3;)V", "", "iterator", "()Ljava/util/Iterator;", "d", "Landroidx/compose/runtime/i;", "getTable", "()Landroidx/compose/runtime/i;", "e", "I", "getParent", "()I", PhoneLaunchActivity.TAG, "Ln0/k0;", "getSourceInformation", "()Ln0/k0;", "g", "Ln0/a3;", "getIdentityPath", "()Ln0/a3;", "", "h", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", Element.JSON_PROPERTY_KEY, "i", "Ljava/lang/Iterable;", "getCompositionGroups", "()Ljava/lang/Iterable;", "compositionGroups", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: n0.b3 */
/* loaded from: classes.dex */
public final class C53416b3 implements InterfaceC86424b, Iterable<InterfaceC86424b>, KMappedMarker {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C3056i table;

    /* renamed from: e, reason: from kotlin metadata */
    public final int parent;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C53458k0 sourceInformation;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final AbstractC53411a3 identityPath;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Object key;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Iterable<InterfaceC86424b> compositionGroups = this;

    public C53416b3(@NotNull C3056i c3056i, int i14, @NotNull C53458k0 c53458k0, @NotNull AbstractC53411a3 abstractC53411a3) {
        this.table = c3056i;
        this.parent = i14;
        this.sourceInformation = c53458k0;
        this.identityPath = abstractC53411a3;
        this.key = Integer.valueOf(c53458k0.getKey());
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<InterfaceC86424b> iterator() {
        return new C53521z2(this.table, this.parent, this.sourceInformation, this.identityPath);
    }
}
