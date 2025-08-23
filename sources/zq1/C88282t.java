package zq1;

import android.content.Context;
import androidx.compose.material.C2749h3;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.maps.api.EGCameraState;
import com.expedia.android.maps.compose.MapStates;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import yq1.DynamicMapEventMetadata;

/* compiled from: CustomPlacesState.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ai\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lzq1/a;", "entry", "Lyq1/b;", "eventMetadata", "Ltz2/v;", "tracking", "Lkotlin/Function0;", "Lcom/expedia/android/maps/api/EGCameraState;", "cameraStateProvider", "Lkotlin/Function1;", "Lcom/expedia/android/maps/compose/MapStates$CameraState;", "", "requestNewCamera", "Landroidx/compose/material/h3;", "snackbarHostState", "Landroid/content/Context;", "context", "Lzq1/r;", "b", "(Lzq1/a;Lyq1/b;Ltz2/v;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/material/h3;Landroid/content/Context;Landroidx/compose/runtime/a;II)Lzq1/r;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zq1.t */
/* loaded from: classes18.dex */
public final class C88282t {

    /* compiled from: CustomPlacesState.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zq1.t$a */
    public static final class a implements Function0 {

        /* renamed from: d */
        public static final a f365318d = new a();

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke() {
            return null;
        }
    }

    @NotNull
    /* renamed from: b */
    public static final C88280r m277851b(@NotNull EnumC88263a entry, DynamicMapEventMetadata dynamicMapEventMetadata, InterfaceC74590v interfaceC74590v, Function0<EGCameraState> function0, Function1<? super MapStates.CameraState, Unit> function1, C2749h3 c2749h3, Context context, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Function0<EGCameraState> function02;
        Function1<? super MapStates.CameraState, Unit> function12;
        Intrinsics.checkNotNullParameter(entry, "entry");
        interfaceC3048a.mo12271u(-1535863533);
        if ((i15 & 4) != 0) {
            interfaceC74590v = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
        }
        InterfaceC74590v interfaceC74590v2 = interfaceC74590v;
        if ((i15 & 8) != 0) {
            interfaceC3048a.mo12271u(-1397939529);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = a.f365318d;
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            function02 = (Function0) objMo12199O;
        } else {
            function02 = function0;
        }
        if ((i15 & 16) != 0) {
            interfaceC3048a.mo12271u(-1397937423);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: zq1.s
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C88282t.m277852c((MapStates.CameraState) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            function12 = (Function1) objMo12199O2;
        } else {
            function12 = function1;
        }
        C2749h3 c2749h32 = (i15 & 32) != 0 ? null : c2749h3;
        Context context2 = (i15 & 64) != 0 ? (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()) : context;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1535863533, i14, -1, "com.eg.shareduicomponents.common.map.customplaces.presentation.rememberCustomPlacesState (CustomPlacesState.kt:72)");
        }
        interfaceC3048a.mo12271u(-1397933925);
        boolean zMo12268t = interfaceC3048a.mo12268t(context2);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
            C88280r c88280r = new C88280r(entry, dynamicMapEventMetadata, interfaceC74590v2, function02, function12, c2749h32, context2, null, 128, null);
            interfaceC3048a.mo12187I(c88280r);
            objMo12199O3 = c88280r;
        }
        C88280r c88280r2 = (C88280r) objMo12199O3;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c88280r2;
    }

    /* renamed from: c */
    public static final Unit m277852c(MapStates.CameraState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }
}
