package androidx.compose.p019ui.platform;

import android.view.View;
import androidx.compose.p019ui.platform.InterfaceC3500m3;
import androidx.compose.runtime.Recomposer;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: WindowRecomposer.android.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bç\u0080\u0001\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, m122960d2 = {"Landroidx/compose/ui/platform/m3;", "", "Landroid/view/View;", "windowRootView", "Landroidx/compose/runtime/Recomposer;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/View;)Landroidx/compose/runtime/Recomposer;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.m3 */
/* loaded from: classes.dex */
public interface InterfaceC3500m3 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f19669a;

    /* compiled from: WindowRecomposer.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\u00020\u00048\u0006¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/ui/platform/m3$a;", "", "<init>", "()V", "Landroidx/compose/ui/platform/m3;", "b", "Landroidx/compose/ui/platform/m3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Landroidx/compose/ui/platform/m3;", "getLifecycleAware$annotations", "LifecycleAware", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.m3$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f19669a = new Companion();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final InterfaceC3500m3 LifecycleAware = new InterfaceC3500m3() { // from class: androidx.compose.ui.platform.l3
            @Override // androidx.compose.p019ui.platform.InterfaceC3500m3
            /* renamed from: a */
            public final Recomposer mo15136a(View view) {
                return InterfaceC3500m3.Companion.m15161b(view);
            }
        };

        /* renamed from: b */
        public static final Recomposer m15161b(View view) {
            return C3510o3.m15193c(view, null, null, 3, null);
        }

        @NotNull
        /* renamed from: c */
        public final InterfaceC3500m3 m15162c() {
            return LifecycleAware;
        }
    }

    @NotNull
    /* renamed from: a */
    Recomposer mo15136a(@NotNull View windowRootView);
}
