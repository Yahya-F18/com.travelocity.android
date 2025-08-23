package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyLayoutItemProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\bg\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0001H'¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/s;", "", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, Element.JSON_PROPERTY_KEY, "", "h", "(ILjava/lang/Object;Landroidx/compose/runtime/a;I)V", "d", "(I)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "(Ljava/lang/Object;)I", "getItemCount", "()I", "itemCount", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.lazy.layout.s */
/* loaded from: classes.dex */
public interface InterfaceC2185s {
    /* renamed from: b */
    default int mo7893b(@NotNull Object key) {
        return -1;
    }

    @NotNull
    /* renamed from: c */
    default Object mo7894c(int index) {
        return C2174m0.m8113a(index);
    }

    /* renamed from: d */
    default Object mo7895d(int index) {
        return null;
    }

    int getItemCount();

    /* renamed from: h */
    void mo7896h(int i14, @NotNull Object obj, InterfaceC3048a interfaceC3048a, int i15);
}
