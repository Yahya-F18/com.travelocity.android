package uh2;

import androidx.compose.p019ui.InterfaceC3070c;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference2Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p659v1.C77024i;
import p659v1.C77037v;
import p659v1.InterfaceC77038w;

/* compiled from: CustomToolbarHelpers.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\tR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0007\u001a\u0004\b\u0011\u0010\tR\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0007\u001a\u0004\b\u0015\u0010\tR/\u0010\u001f\u001a\u00020\u000f*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c*\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Luh2/a0;", "", "<init>", "()V", "Lv1/v;", "Lv1/i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lv1/v;", "getRoleKey", "()Lv1/v;", "roleKey", "", "d", "getVisibleText", "visibleText", "", "e", "getIconKey", "iconKey", "Landroidx/compose/ui/c;", PhoneLaunchActivity.TAG, "getAlignmentKey", "alignmentKey", "Lv1/w;", "<set-?>", "getIcon", "(Lv1/w;)I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv1/w;I)V", "getIcon$delegate", "(Luh2/a0;Lv1/w;)Ljava/lang/Object;", IconElement.JSON_PROPERTY_ICON, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uh2.a0 */
/* loaded from: classes19.dex */
public final class C75639a0 {

    /* renamed from: b */
    public static final /* synthetic */ KProperty<Object>[] f306396b = {Reflection.m123845i(new MutablePropertyReference2Impl(C75639a0.class, "visibleText", "getVisibleText(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 0)), Reflection.m123845i(new MutablePropertyReference2Impl(C75639a0.class, IconElement.JSON_PROPERTY_ICON, "getIcon(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 0)), Reflection.m123845i(new MutablePropertyReference2Impl(C75639a0.class, "alignment", "getAlignment(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/Alignment;", 0))};

    /* renamed from: a */
    @NotNull
    public static final C75639a0 f306395a = new C75639a0();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<C77024i> roleKey = new C77037v<>("Role", null, 2, null);

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<String> visibleText = new C77037v<>("VisibleText", null, 2, null);

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<Integer> iconKey = new C77037v<>("Icon", null, 2, null);

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<InterfaceC3070c> alignmentKey = new C77037v<>("Alignment", null, 2, null);

    /* renamed from: g */
    public static final int f306401g = C77037v.f312934d;

    /* renamed from: a */
    public final void m236995a(@NotNull InterfaceC77038w interfaceC77038w, int i14) {
        Intrinsics.checkNotNullParameter(interfaceC77038w, "<this>");
        iconKey.m241682d(interfaceC77038w, f306396b[1], Integer.valueOf(i14));
    }
}
