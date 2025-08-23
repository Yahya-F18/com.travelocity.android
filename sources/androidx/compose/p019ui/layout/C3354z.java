package androidx.compose.p019ui.layout;

import androidx.compose.p019ui.Modifier;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p396l2.InterfaceC42755d;
import p501p1.InterfaceC59313z0;

/* compiled from: LayoutId.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\u0004\u0018\u00010\u0004*\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bR*\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00048\u0016@PX\u0096\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/ui/layout/z;", "Lp1/z0;", "Landroidx/compose/ui/layout/a0;", "Landroidx/compose/ui/Modifier$a;", "", "layoutId", "<init>", "(Ljava/lang/Object;)V", "Ll2/d;", "parentData", "modifyParentData", "(Ll2/d;Ljava/lang/Object;)Ljava/lang/Object;", "<set-?>", "d", "Ljava/lang/Object;", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "()Ljava/lang/Object;", "H1", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.layout.z */
/* loaded from: classes.dex */
public final class C3354z extends Modifier.AbstractC3066a implements InterfaceC59313z0, InterfaceC3291a0 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public Object layoutId;

    public C3354z(@NotNull Object obj) {
        this.layoutId = obj;
    }

    /* renamed from: H1 */
    public void m14167H1(@NotNull Object obj) {
        this.layoutId = obj;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3291a0
    @NotNull
    /* renamed from: d1, reason: from getter */
    public Object getLayoutId() {
        return this.layoutId;
    }

    @Override // p501p1.InterfaceC59313z0
    public Object modifyParentData(@NotNull InterfaceC42755d interfaceC42755d, Object obj) {
        return this;
    }
}
