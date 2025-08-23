package androidx.compose.p019ui.layout;

import androidx.compose.p019ui.Modifier;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: LayoutId.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "", "layoutId", "b", "(Landroidx/compose/ui/Modifier;Ljava/lang/Object;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/layout/j0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/j0;)Ljava/lang/Object;", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.layout.y */
/* loaded from: classes.dex */
public final class C3352y {
    /* renamed from: a */
    public static final Object m14164a(@NotNull InterfaceC3318j0 interfaceC3318j0) {
        Object objMo14135a = interfaceC3318j0.mo14135a();
        InterfaceC3291a0 interfaceC3291a0 = objMo14135a instanceof InterfaceC3291a0 ? (InterfaceC3291a0) objMo14135a : null;
        if (interfaceC3291a0 != null) {
            return interfaceC3291a0.getLayoutId();
        }
        return null;
    }

    @NotNull
    /* renamed from: b */
    public static final Modifier m14165b(@NotNull Modifier modifier, @NotNull Object obj) {
        return modifier.then(new LayoutIdElement(obj));
    }
}
