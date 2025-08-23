package ig2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import ba1.Event;
import ba1.Experience;
import ba1.RatePlanPresented;
import ba1.RatePlansItem;
import ba1.RoomsItem;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import java.util.List;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingPlainMessage;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import sy.LodgingCategorizedUnit;
import sy.PropertyUnit;
import tz2.InterfaceC74590v;
import vg2.C77765a;

/* compiled from: AvailabilityCallToAction.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\f\u001a\u00020\u00042\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lsy/mp$b;", "availabilityCallToAction", "Landroidx/compose/ui/Modifier;", "modifier", "", "d", "(Lsy/mp$b;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "", "Lsy/i4$y;", "tnlFields", "Ltz2/v;", "tracking", "h", "(Ljava/util/List;Ltz2/v;)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ig2.s */
/* loaded from: classes19.dex */
public final class C34431s {
    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102354d(final sy.PropertyUnit.AvailabilityCallToAction r21, androidx.compose.p019ui.Modifier r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34431s.m102354d(sy.mp$b, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m102355e(PropertyUnit.AvailabilityCallToAction availabilityCallToAction, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102354d(availabilityCallToAction, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m102356f(LodgingPlainMessage lodgingPlainMessage, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, lodgingPlainMessage.getValue());
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m102357g(PropertyUnit.AvailabilityCallToAction availabilityCallToAction, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102354d(availabilityCallToAction, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m102358h(List<LodgingCategorizedUnit.TnlField> list, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        InterfaceC74590v.a.m234668b(tracking, new RatePlanPresented(new Event(null, null, null, null, 15, null), new Experience("Product Details"), new RoomsItem[]{new RoomsItem(new RatePlansItem[]{new RatePlansItem(Boolean.valueOf(C41405k.m130399B(list != null ? C77765a.f317270a.m243899a(list, "SUITABILITY_V2_QUALIFIED_EVENT_SOLD_OUT_BOOL") : null, InterfaceC20301b.a.f69438p, false, 2, null)))})}), null, 2, null);
    }
}
