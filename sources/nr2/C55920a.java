package nr2;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3129n;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74589u;
import zz2.C89027h;

/* compiled from: ShoppingSortAndFilterFieldExtensions.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a?\u0010\n\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000b\u001a7\u0010\r\u001a\u00020\f*\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "Landroidx/compose/ui/focus/y;", "focusRequesters", "", "componentName", "Ltz2/u;", "telemetryProvider", "b", "(Landroidx/compose/ui/Modifier;ILjava/util/List;Ljava/lang/String;Ltz2/u;)Landroidx/compose/ui/Modifier;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;ILjava/lang/String;Ltz2/u;)V", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nr2.a */
/* loaded from: classes2.dex */
public final class C55920a {
    /* renamed from: a */
    public static final void m174482a(@NotNull List<C3143y> list, int i14, String str, InterfaceC74589u interfaceC74589u) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        try {
            C3143y c3143y = (C3143y) CollectionsKt.m123365x0(list, i14);
            if (c3143y != null) {
                c3143y.m13095g();
            }
        } catch (Exception e14) {
            if (interfaceC74589u != null) {
                String str2 = str + "_EXPANDED";
                Pair pairM122991a = TuplesKt.m122991a("focusIndex", String.valueOf(i14));
                Pair pairM122991a2 = TuplesKt.m122991a("listSize", String.valueOf(list.size()));
                String message = e14.getMessage();
                if (message == null) {
                    message = "Unknown error";
                }
                C89027h.m279703j(interfaceC74589u, str2, C41077t.m123594n(pairM122991a, pairM122991a2, TuplesKt.m122991a("error", message)));
            }
        }
    }

    @NotNull
    /* renamed from: b */
    public static final Modifier m174483b(@NotNull Modifier modifier, int i14, @NotNull List<C3143y> focusRequesters, String str, InterfaceC74589u interfaceC74589u) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(focusRequesters, "focusRequesters");
        if (i14 >= 0 && i14 < focusRequesters.size()) {
            return C3129n.m13031a(FocusableKt.m6657c(C3144z.m13102a(modifier, focusRequesters.get(i14)), false, null, 3, null));
        }
        if (interfaceC74589u != null) {
            C89027h.m279703j(interfaceC74589u, str + "_OUT_OF_BOUNDS", C41077t.m123594n(TuplesKt.m122991a("focusIndex", String.valueOf(i14)), TuplesKt.m122991a("listSize", String.valueOf(focusRequesters.size())), TuplesKt.m122991a("error", "IndexOutOfBoundsError")));
        }
        return modifier;
    }
}
