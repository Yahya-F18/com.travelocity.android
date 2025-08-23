package androidx.compose.foundation.lazy.layout;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyLayoutItemProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/s;", "", Element.JSON_PROPERTY_KEY, "", "lastKnownIndex", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/layout/s;Ljava/lang/Object;I)I", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.lazy.layout.t */
/* loaded from: classes.dex */
public final class C2187t {
    /* renamed from: a */
    public static final int m8207a(@NotNull InterfaceC2185s interfaceC2185s, Object obj, int i14) {
        int iMo7893b;
        return (obj == null || interfaceC2185s.getItemCount() == 0 || (i14 < interfaceC2185s.getItemCount() && Intrinsics.m123810e(obj, interfaceC2185s.mo7894c(i14))) || (iMo7893b = interfaceC2185s.mo7893b(obj)) == -1) ? i14 : iMo7893b;
    }
}
