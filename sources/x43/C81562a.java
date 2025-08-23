package x43;

import androidx.appcompat.widget.Toolbar;
import com.egcomponents.toolbarmenuitem.EGToolbarMenuItemView;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGToolbarMenuItemViewFactory.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\r\u001a\u00020\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m122960d2 = {"Lx43/a;", "Lx43/c;", "<init>", "()V", "Landroidx/appcompat/widget/Toolbar;", LocalState.JSON_PROPERTY_PARENT, "Lx43/b;", "actionItem", "Lcom/egcomponents/toolbarmenuitem/EGToolbarMenuItemView;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/appcompat/widget/Toolbar;Lx43/b;)Lcom/egcomponents/toolbarmenuitem/EGToolbarMenuItemView;", "b", "Lx43/c;", "delegate", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x43.a */
/* loaded from: classes3.dex */
public final class C81562a implements InterfaceC81564c {

    /* renamed from: a */
    @NotNull
    public static final C81562a f337147a = new C81562a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static InterfaceC81564c delegate = new C81565d();

    /* renamed from: c */
    public static final int f337149c = 8;

    @Override // x43.InterfaceC81564c
    @NotNull
    /* renamed from: a */
    public EGToolbarMenuItemView mo258257a(@NotNull Toolbar parent, @NotNull InterfaceViewOnClickListenerC81563b actionItem) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(actionItem, "actionItem");
        return delegate.mo258257a(parent, actionItem);
    }
}
