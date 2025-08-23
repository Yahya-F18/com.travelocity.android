package androidx.compose.foundation.lazy.layout;

import androidx.compose.p019ui.layout.InterfaceC3331n1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyLayout.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000f\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011R\"\u0010\u0015\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/u;", "Landroidx/compose/ui/layout/n1;", "Landroidx/compose/foundation/lazy/layout/q;", "factory", "<init>", "(Landroidx/compose/foundation/lazy/layout/q;)V", "Landroidx/compose/ui/layout/n1$a;", "slotIds", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/n1$a;)V", "", "slotId", "reusableSlotId", "", "b", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "Landroidx/compose/foundation/lazy/layout/q;", "", "", "Ljava/util/Map;", "countPerType", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.lazy.layout.u */
/* loaded from: classes.dex */
public final class C2189u implements InterfaceC3331n1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C2181q factory;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Map<Object, Integer> countPerType = new LinkedHashMap();

    public C2189u(@NotNull C2181q c2181q) {
        this.factory = c2181q;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3331n1
    /* renamed from: a */
    public void mo8208a(@NotNull InterfaceC3331n1.a slotIds) {
        this.countPerType.clear();
        Iterator<Object> it = slotIds.iterator();
        while (it.hasNext()) {
            Object objM8169c = this.factory.m8169c(it.next());
            Integer num = this.countPerType.get(objM8169c);
            int iIntValue = num != null ? num.intValue() : 0;
            if (iIntValue == 7) {
                it.remove();
            } else {
                this.countPerType.put(objM8169c, Integer.valueOf(iIntValue + 1));
            }
        }
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3331n1
    /* renamed from: b */
    public boolean mo8209b(Object slotId, Object reusableSlotId) {
        return Intrinsics.m123810e(this.factory.m8169c(slotId), this.factory.m8169c(reusableSlotId));
    }
}
