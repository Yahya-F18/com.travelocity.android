package androidx.compose.p019ui.platform;

import android.view.PointerIcon;
import android.view.View;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p421m1.AndroidPointerIcon;
import p421m1.InterfaceC45878s;

/* compiled from: AndroidComposeView.android.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/ui/platform/g0;", "", "<init>", "()V", "Landroid/view/View;", "view", "Lm1/s;", IconElement.JSON_PROPERTY_ICON, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/View;Lm1/s;)V", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.g0 */
/* loaded from: classes.dex */
public final class C3467g0 {

    /* renamed from: a */
    @NotNull
    public static final C3467g0 f19538a = new C3467g0();

    /* renamed from: a */
    public final void m15048a(@NotNull View view, InterfaceC45878s icon) {
        PointerIcon pointerIcon = icon instanceof AndroidPointerIcon ? ((AndroidPointerIcon) icon).getPointerIcon() : icon instanceof p421m1.AndroidPointerIcon ? PointerIcon.getSystemIcon(view.getContext(), ((p421m1.AndroidPointerIcon) icon).getType()) : PointerIcon.getSystemIcon(view.getContext(), 1000);
        if (Intrinsics.m123810e(view.getPointerIcon(), pointerIcon)) {
            return;
        }
        view.setPointerIcon(pointerIcon);
    }
}
