package yk0;

import android.content.res.Resources;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import nd3.EnumC54971t;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import pk0.AbstractC60450x;

/* compiled from: CheckoutViewUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"", "screenRoute", "b", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)Ljava/lang/String;", "Lnd3/t;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Landroidx/compose/runtime/a;I)Lnd3/t;", "checkout_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yk0.j */
/* loaded from: classes17.dex */
public final class C85670j {
    @NotNull
    /* renamed from: a */
    public static final EnumC54971t m269105a(@NotNull String screenRoute, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(screenRoute, "screenRoute");
        if (C3049b.m12463J()) {
            C3049b.m12472S(-878043600, i14, -1, "com.eg.checkout.util.getToolbarNavIcon (CheckoutViewUtils.kt:35)");
        }
        EnumC54971t enumC54971t = StringsKt.m130301U(screenRoute, AbstractC60450x.b.f240377c.getRoute(), false, 2, null) ? EnumC54971t.f217476f : EnumC54971t.f217475e;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return enumC54971t;
    }

    @NotNull
    /* renamed from: b */
    public static final String m269106b(@NotNull String screenRoute, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        String strM223057b;
        Intrinsics.checkNotNullParameter(screenRoute, "screenRoute");
        if (C3049b.m12463J()) {
            C3049b.m12472S(1385165192, i14, -1, "com.eg.checkout.util.getToolbarTitle (CheckoutViewUtils.kt:14)");
        }
        AbstractC60450x.a aVar = AbstractC60450x.a.f240376c;
        if (StringsKt.m130301U(screenRoute, aVar.getRoute(), false, 2, null)) {
            interfaceC3048a.mo12271u(-1121883428);
            strM223057b = C71330i.m223057b(aVar.getToolbarTitle(), interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        } else {
            AbstractC60450x.b bVar = AbstractC60450x.b.f240377c;
            if (StringsKt.m130301U(screenRoute, bVar.getRoute(), false, 2, null)) {
                interfaceC3048a.mo12271u(-1121739619);
                strM223057b = C71330i.m223057b(bVar.getToolbarTitle(), interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                AbstractC60450x.c cVar = AbstractC60450x.c.f240378c;
                if (StringsKt.m130301U(screenRoute, cVar.getRoute(), false, 2, null)) {
                    interfaceC3048a.mo12271u(-1121603932);
                    strM223057b = C71330i.m223057b(cVar.getToolbarTitle(), interfaceC3048a, 0);
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(-1121504639);
                    strM223057b = C71330i.m223057b(aVar.getToolbarTitle(), interfaceC3048a, 0);
                    interfaceC3048a.mo12262r();
                }
            }
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return strM223057b;
    }
}
