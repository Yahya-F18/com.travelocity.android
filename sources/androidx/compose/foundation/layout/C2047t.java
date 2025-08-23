package androidx.compose.foundation.layout;

import androidx.compose.p019ui.layout.InterfaceC3318j0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: ContextualFlowLayout.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\n\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\rRJ\u0010\u0016\u001a8\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00130\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\rR\u0016\u0010\u001d\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\rR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, m122960d2 = {"Landroidx/compose/foundation/layout/t;", "", "Landroidx/compose/ui/layout/j0;", "", "hasNext", "()Z", PhoneLaunchActivity.TAG, "()Landroidx/compose/ui/layout/j0;", "Landroidx/compose/foundation/layout/g0;", "info", "d", "(Landroidx/compose/foundation/layout/g0;)Landroidx/compose/ui/layout/j0;", "", "I", "itemCount", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "e", "Lkotlin/jvm/functions/Function2;", "getMeasurables", "", "Ljava/util/List;", "_list", "g", "itemIndex", "h", "listIndex", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "list", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.layout.t */
/* loaded from: classes.dex */
public final class C2047t implements Iterator<InterfaceC3318j0>, KMappedMarker {

    /* renamed from: d, reason: from kotlin metadata */
    public final int itemCount;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function2<Integer, C2009g0, List<InterfaceC3318j0>> getMeasurables;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC3318j0> _list;

    /* renamed from: g, reason: from kotlin metadata */
    public int itemIndex;

    /* renamed from: h, reason: from kotlin metadata */
    public int listIndex;

    /* renamed from: e */
    public static /* synthetic */ InterfaceC3318j0 m7607e(C2047t c2047t, C2009g0 c2009g0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            c2009g0 = new C2009g0(0, 0, 0.0f, 0.0f, 15, null);
        }
        return c2047t.m7609d(c2009g0);
    }

    @NotNull
    /* renamed from: a */
    public final List<InterfaceC3318j0> m7608a() {
        return this._list;
    }

    @NotNull
    /* renamed from: d */
    public final InterfaceC3318j0 m7609d(@NotNull C2009g0 info) {
        if (this.listIndex < m7608a().size()) {
            InterfaceC3318j0 interfaceC3318j0 = m7608a().get(this.listIndex);
            this.listIndex++;
            return interfaceC3318j0;
        }
        int i14 = this.itemIndex;
        if (i14 >= this.itemCount) {
            throw new IndexOutOfBoundsException("No item returned at index call. Index: " + this.itemIndex);
        }
        List<InterfaceC3318j0> listInvoke = this.getMeasurables.invoke(Integer.valueOf(i14), info);
        this.itemIndex++;
        if (listInvoke.isEmpty()) {
            return next();
        }
        InterfaceC3318j0 interfaceC3318j02 = (InterfaceC3318j0) CollectionsKt.m123361v0(listInvoke);
        this._list.addAll(listInvoke);
        this.listIndex++;
        return interfaceC3318j02;
    }

    @Override // java.util.Iterator
    @NotNull
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public InterfaceC3318j0 next() {
        return m7607e(this, null, 1, null);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.listIndex < m7608a().size() || this.itemIndex < this.itemCount;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
