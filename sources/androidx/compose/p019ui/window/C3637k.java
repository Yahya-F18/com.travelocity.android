package androidx.compose.p019ui.window;

import android.graphics.Rect;
import android.view.View;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidPopup.android.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Landroidx/compose/ui/window/k;", "Landroidx/compose/ui/window/l;", "<init>", "()V", "Landroid/view/View;", "composeView", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "", "b", "(Landroid/view/View;II)V", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.window.k */
/* loaded from: classes.dex */
public final class C3637k extends C3638l {
    @Override // androidx.compose.p019ui.window.InterfaceC3636j
    /* renamed from: b */
    public void mo15555b(@NotNull View composeView, int width, int height) {
        composeView.setSystemGestureExclusionRects(C41063f.m123533t(new Rect(0, 0, width, height)));
    }
}
