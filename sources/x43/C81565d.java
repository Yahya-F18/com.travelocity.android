package x43;

import android.view.View;
import androidx.appcompat.widget.Toolbar;
import com.egcomponents.C9494R;
import com.egcomponents.toolbarmenuitem.EGToolbarMenuItemView;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import kotlin.C7538e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGToolbarMenuItemViewFactory.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lx43/d;", "Lx43/c;", "<init>", "()V", "Landroidx/appcompat/widget/Toolbar;", LocalState.JSON_PROPERTY_PARENT, "Lx43/b;", "actionItem", "Lcom/egcomponents/toolbarmenuitem/EGToolbarMenuItemView;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/appcompat/widget/Toolbar;Lx43/b;)Lcom/egcomponents/toolbarmenuitem/EGToolbarMenuItemView;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x43.d */
/* loaded from: classes3.dex */
public final class C81565d implements InterfaceC81564c {
    @Override // x43.InterfaceC81564c
    @NotNull
    /* renamed from: a */
    public EGToolbarMenuItemView mo258257a(@NotNull Toolbar parent, @NotNull InterfaceViewOnClickListenerC81563b actionItem) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(actionItem, "actionItem");
        View viewInflate = C7538e.f38854a.inflate(C9494R.layout.eg_menu_item_view, parent, false);
        Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.egcomponents.toolbarmenuitem.EGToolbarMenuItemView");
        EGToolbarMenuItemView eGToolbarMenuItemView = (EGToolbarMenuItemView) viewInflate;
        eGToolbarMenuItemView.setActionItem(actionItem);
        return eGToolbarMenuItemView;
    }
}
