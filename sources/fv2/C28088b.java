package fv2;

import a03.C0083j;
import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.p063eg.shareduicomponents.trips.C9483R;
import e80.SharedUIAndroid_SelectPackageMutation;
import g80.SearchContextCreatedResponse;
import g80.SearchContextErrorResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import rz2.C66892f0;
import rz2.C66903q;
import tv2.C74247k0;
import tv2.TripsToastSignalPayload;
import tz2.InterfaceC74575g;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import y40.TripsSelectPackagePrimer;

/* compiled from: SelectPackageMutation.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a5\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\" \u0010\u0010\u001a\u0004\u0018\u00010\r*\b\u0012\u0004\u0012\u00020\f0\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\" \u0010\u0014\u001a\u0004\u0018\u00010\u0011*\b\u0012\u0004\u0012\u00020\f0\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Ly40/k;", "primer", "Ltz2/v;", "tracking", "Lvj0/d;", "egSignalProvider", "La03/j;", "mutationsViewModel", "Lfv2/c;", "d", "(Ly40/k;Ltz2/v;Lvj0/d;La03/j;Landroidx/compose/runtime/a;II)Lfv2/c;", "Luz2/d$c;", "Le80/n$b;", "Lg80/d;", PhoneLaunchActivity.TAG, "(Luz2/d$c;)Lg80/d;", "successResponse", "", "g", "(Luz2/d$c;)Ljava/lang/String;", "toastErrorMessage", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fv2.b */
/* loaded from: classes2.dex */
public final class C28088b {

    /* compiled from: SelectPackageMutation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fv2.b$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<ContextInput> {
        public a(Object obj) {
            super(0, obj, InterfaceC74575g.class, "contextInput", "contextInput()Lcom/bex/graphqlmodels/type/ContextInput;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final ContextInput invoke() {
            return ((InterfaceC74575g) this.receiver).contextInput();
        }
    }

    @NotNull
    /* renamed from: d */
    public static final InterfaceC28089c m83631d(@NotNull TripsSelectPackagePrimer primer, InterfaceC74590v interfaceC74590v, final InterfaceC77835d interfaceC77835d, C0083j c0083j, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(primer, "primer");
        interfaceC3048a.mo12271u(-683411381);
        if ((i15 & 2) != 0) {
            interfaceC74590v = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
        }
        InterfaceC74590v interfaceC74590v2 = interfaceC74590v;
        if ((i15 & 4) != 0) {
            interfaceC77835d = (InterfaceC77835d) interfaceC3048a.mo12231e(C66903q.m209713L());
        }
        if ((i15 & 8) != 0) {
            c0083j = C66892f0.m209696u(interfaceC3048a, 0);
        }
        C0083j c0083j2 = c0083j;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-683411381, i14, -1, "com.eg.shareduicomponents.trips.mutation.selectPackage.createSelectPackageViewModel (SelectPackageMutation.kt:33)");
        }
        InterfaceC74575g interfaceC74575g = (InterfaceC74575g) interfaceC3048a.mo12231e(C66903q.m209712K());
        final Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        interfaceC3048a.mo12271u(489593493);
        boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC74575g) | ((((i14 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12268t(c0083j2)) || (i14 & 3072) == 2048) | interfaceC3048a.mo12268t(primer);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            C28091e c28091e = new C28091e(primer, interfaceC74590v2, c0083j2, new a(interfaceC74575g), new Function1() { // from class: fv2.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C28088b.m83632e(context, interfaceC77835d, (String) obj);
                }
            });
            interfaceC3048a.mo12187I(c28091e);
            objMo12199O = c28091e;
        }
        C28091e c28091e2 = (C28091e) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c28091e2;
    }

    /* renamed from: e */
    public static final Unit m83632e(Context context, InterfaceC77835d interfaceC77835d, String str) {
        if (str == null) {
            str = context.getString(C9483R.string.error_message);
            Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
        }
        interfaceC77835d.publish(new C74247k0(new TripsToastSignalPayload(str, null, null, null, null, null, false, null, 254, null)));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final SearchContextCreatedResponse m83633f(AbstractC76863d.Success<SharedUIAndroid_SelectPackageMutation.Data> success) {
        return success.mo240752a().getMultiItemShopping().getSelectPackage().getSearchContextCreatedResponse();
    }

    /* renamed from: g */
    public static final String m83634g(AbstractC76863d.Success<SharedUIAndroid_SelectPackageMutation.Data> success) {
        SearchContextErrorResponse searchContextErrorResponse = success.mo240752a().getMultiItemShopping().getSelectPackage().getSearchContextErrorResponse();
        if (searchContextErrorResponse != null) {
            return searchContextErrorResponse.getMessage();
        }
        return null;
    }
}
