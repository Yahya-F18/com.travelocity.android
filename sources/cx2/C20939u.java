package cx2;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.p063eg.shareduicomponents.common.composable.C9068b;
import cu2.C20689a;
import cx2.C20939u;
import db3.C21574e;
import du3.C23268a;
import ec0.TripsUIEditTripFormSheet;
import ec0.TripsUITopNavMenuItemEditTrip;
import ge.EgdsTextAreaInputField;
import ge.EgdsTextInputFieldFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C20520z;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C75355b;
import kotlin.C75356c;
import kotlin.C90423g0;
import kotlin.FullScreenDialogData;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md3.AbstractC52077e;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import re.IconFragment;
import re.UiGraphicFragment;
import rz2.C66903q;
import s72.C68042r;
import sb3.EGDSTextAreaValidation;
import t50.TripsUIButton;
import tv2.AbstractC74249l0;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vq1.C78237t;
import vt2.C78328g;
import vu2.InterfaceC78415a;
import x50.TripsUIMenuItem;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv2.C84037a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zu2.C88586b;

/* compiled from: EditTripMenuItem.kt */
@Metadata(m122959d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\u001aR\u0010\f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022+\u0010\u000b\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00030\u0005H\u0001¢\u0006\u0004\b\f\u0010\r\u001aR\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022+\u0010\u000b\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00030\u0005H\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a\\\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152+\u0010\u000b\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00030\u0005H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a%\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a9\u0010 \u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00122\u0018\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00030\u001eH\u0003¢\u0006\u0004\b \u0010!\u001a9\u0010\"\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0018\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00030\u001eH\u0003¢\u0006\u0004\b\"\u0010!\"\u0018\u0010&\u001a\u00020\u0012*\u00020#8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%\"\u001a\u0010+\u001a\u0004\u0018\u00010(*\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*\"\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u0012*\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-\" \u00102\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010\u0006*\u00020.8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00101\"\u0018\u00105\u001a\u00020\u0015*\u00020.8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u00104\"\u001a\u00108\u001a\u0004\u0018\u00010\u0012*\u00020.8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00107\"\u0018\u0010:\u001a\u00020\u0012*\u00020.8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b9\u00107\"\u0018\u0010:\u001a\u00020\u0012*\u00020;8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=\"\u001a\u00108\u001a\u0004\u0018\u00010\u0012*\u00020;8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u0010=\"\u001a\u0010@\u001a\u0004\u0018\u00010\u0012*\u00020;8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b?\u0010=\"\u0018\u00105\u001a\u00020\u0015*\u00020;8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bA\u0010B\" \u00102\u001a\n\u0012\u0004\u0012\u00020C\u0018\u00010\u0006*\u00020;8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010E\"\u0018\u0010I\u001a\u00020F*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u0010H\"\u0018\u0010L\u001a\u00020\u0012*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010K\"\u0018\u0010O\u001a\u00020F*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bM\u0010N\"\u001a\u0010S\u001a\u0004\u0018\u00010P*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010R\"\u0018\u0010V\u001a\u00020\u0012*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bT\u0010U\"\u0018\u0010X\u001a\u00020\u0012*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bW\u0010U¨\u0006\\²\u0006\u000e\u0010\u0013\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0014\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010Y\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010Z\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010[\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lec0/w1;", "item", "Lkotlin/Function0;", "", "onDismiss", "Lkotlin/Function1;", "", "Ltv2/l0;", "Lkotlin/ParameterName;", "name", "signals", "onResult", "w", "(Lec0/w1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lec0/i0;", "sheet", "E", "(Lec0/i0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "tripName", "tripDescription", "", "submitButtonEnabled", "M", "(Lec0/i0;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "primary", "u", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "m", "(Lec0/i0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lkotlin/Function2;", "onValueChange", "p", "(Lec0/i0;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "z", "Lec0/i0$b;", "n0", "(Lec0/i0$b;)Ljava/lang/String;", "tripId", "Lec0/i0$c;", "Lke/m4;", "b0", "(Lec0/i0$c;)Lke/m4;", "analytics", "j0", "(Lec0/i0$c;)Ljava/lang/String;", "Lec0/i0$e;", "Lge/f9$c;", "o0", "(Lec0/i0$e;)Ljava/util/List;", "validations", "k0", "(Lec0/i0$e;)Z", "required", "q0", "(Lec0/i0$e;)Ljava/lang/String;", "value", "h0", PillElement.JSON_PROPERTY_LABEL, "Lec0/i0$f;", "i0", "(Lec0/i0$f;)Ljava/lang/String;", "r0", "g0", "instructions", "l0", "(Lec0/i0$f;)Z", "Lge/ca$c;", "p0", "(Lec0/i0$f;)Ljava/util/List;", "Lke/l;", "e0", "(Lec0/i0;)Lke/l;", "closeButtonAnalytics", "d0", "(Lec0/i0;)Ljava/lang/String;", "closeButtonAccessibilityText", "c0", "(Lec0/w1;)Lke/l;", "clickTracking", "Lre/kx;", "f0", "(Lec0/w1;)Lre/kx;", IconElement.JSON_PROPERTY_ICON, "a0", "(Lec0/w1;)Ljava/lang/String;", "a11yText", "m0", "title", "submitEnabled", "tripDescriptionValidationMessage", "tripNameValidationMessage", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cx2.u */
/* loaded from: classes2.dex */
public final class C20939u {

    /* compiled from: EditTripMenuItem.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripsPageHeader.toolbar.overview.EditTripMenuItemKt$EditTripMenuItem$1$1$1", m123675f = "EditTripMenuItem.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: cx2.u$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f72104d;

        /* renamed from: e */
        public final /* synthetic */ C20520z f72105e;

        /* renamed from: f */
        public final /* synthetic */ TripsUITopNavMenuItemEditTrip f72106f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f72107g;

        /* renamed from: h */
        public final /* synthetic */ Function1<List<? extends AbstractC74249l0<?>>, Unit> f72108h;

        /* compiled from: EditTripMenuItem.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: cx2.u$a$a, reason: collision with other inner class name */
        public static final class C89617a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ TripsUITopNavMenuItemEditTrip f72109d;

            /* renamed from: e */
            public final /* synthetic */ C20520z f72110e;

            /* renamed from: f */
            public final /* synthetic */ Function0<Unit> f72111f;

            /* renamed from: g */
            public final /* synthetic */ Function1<List<? extends AbstractC74249l0<?>>, Unit> f72112g;

            /* JADX WARN: Multi-variable type inference failed */
            public C89617a(TripsUITopNavMenuItemEditTrip tripsUITopNavMenuItemEditTrip, C20520z c20520z, Function0<Unit> function0, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1) {
                this.f72109d = tripsUITopNavMenuItemEditTrip;
                this.f72110e = c20520z;
                this.f72111f = function0;
                this.f72112g = function1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: h */
            public static final Unit m61312h(C20520z c20520z, Function0 function0) {
                c20520z.m59847g();
                function0.invoke();
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m61313g(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-504484236, i14, -1, "com.eg.shareduicomponents.trips.tripsPageHeader.toolbar.overview.EditTripMenuItem.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EditTripMenuItem.kt:76)");
                }
                TripsUIEditTripFormSheet tripsUIEditTripFormSheet = this.f72109d.getSheet().getTripsUIEditTripFormSheet();
                interfaceC3048a.mo12271u(1012611386);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f72110e) | interfaceC3048a.mo12268t(this.f72111f);
                final C20520z c20520z = this.f72110e;
                final Function0<Unit> function0 = this.f72111f;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: cx2.t
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C20939u.a.C89617a.m61312h(c20520z, function0);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C20939u.m61245E(tripsUIEditTripFormSheet, (Function0) objMo12199O, this.f72112g, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m61313g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C20520z c20520z, TripsUITopNavMenuItemEditTrip tripsUITopNavMenuItemEditTrip, Function0<Unit> function0, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f72105e = c20520z;
            this.f72106f = tripsUITopNavMenuItemEditTrip;
            this.f72107g = function0;
            this.f72108h = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f72105e, this.f72106f, this.f72107g, this.f72108h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f72104d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f72105e.m59848h(new FullScreenDialogData(null, null, null, null, null, null, C76975c.m241306c(-504484236, true, new C89617a(this.f72106f, this.f72105e, this.f72107g, this.f72108h)), 0, null, 439, null));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EditTripMenuItem.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: cx2.u$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUIEditTripFormSheet f72113d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f72114e;

        /* renamed from: f */
        public final /* synthetic */ Function1<List<? extends AbstractC74249l0<?>>, Unit> f72115f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<String> f72116g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f72117h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<String> f72118i;

        /* JADX WARN: Multi-variable type inference failed */
        public b(TripsUIEditTripFormSheet tripsUIEditTripFormSheet, Function0<Unit> function0, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1, InterfaceC53449i1<String> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, InterfaceC53449i1<String> interfaceC53449i13) {
            this.f72113d = tripsUIEditTripFormSheet;
            this.f72114e = function0;
            this.f72115f = function1;
            this.f72116g = interfaceC53449i1;
            this.f72117h = interfaceC53449i12;
            this.f72118i = interfaceC53449i13;
        }

        /* renamed from: i */
        public static final Unit m61316i(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, String input, String errorMessage) {
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            C20939u.m61250J(interfaceC53449i1, input);
            C20939u.m61247G(interfaceC53449i12, !StringsKt.m130339n0(input) && StringsKt.m130339n0(errorMessage));
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m61317k(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, String input, String errorMessage) {
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            C20939u.m61252L(interfaceC53449i1, input);
            C20939u.m61247G(interfaceC53449i12, StringsKt.m130339n0(errorMessage));
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m61318h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1372573887, i14, -1, "com.eg.shareduicomponents.trips.tripsPageHeader.toolbar.overview.EditTripSheet.<anonymous> (EditTripMenuItem.kt:104)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "EditTrip_Sheet");
            TripsUIEditTripFormSheet tripsUIEditTripFormSheet = this.f72113d;
            Function0<Unit> function0 = this.f72114e;
            Function1<List<? extends AbstractC74249l0<?>>, Unit> function1 = this.f72115f;
            final InterfaceC53449i1<String> interfaceC53449i1 = this.f72116g;
            final InterfaceC53449i1<Boolean> interfaceC53449i12 = this.f72117h;
            final InterfaceC53449i1<String> interfaceC53449i13 = this.f72118i;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C20939u.m61291m(tripsUIEditTripFormSheet, function0, interfaceC3048a, 0);
            Modifier modifierM7571f = C2043r1.m7571f(C78237t.m245749c(C1882e.m6778d(companion, C21574e.f74567a.m63399a(interfaceC3048a, C21574e.f74568b).m11277c(), null, 2, null)), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7434o(C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b)), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7571f);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C20939u.m61305u(tripsUIEditTripFormSheet.getPrimary(), interfaceC3048a, 0);
            String strM61249I = C20939u.m61249I(interfaceC53449i1);
            interfaceC3048a.mo12271u(-1927803697);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion4.m12453a()) {
                objMo12199O = new Function2() { // from class: cx2.v
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C20939u.b.m61316i(interfaceC53449i1, interfaceC53449i12, (String) obj, (String) obj2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C20939u.m61310z(tripsUIEditTripFormSheet, strM61249I, (Function2) objMo12199O, interfaceC3048a, 384);
            String strM61251K = C20939u.m61251K(interfaceC53449i13);
            interfaceC3048a.mo12271u(-1927795424);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion4.m12453a()) {
                objMo12199O2 = new Function2() { // from class: cx2.w
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C20939u.b.m61317k(interfaceC53449i13, interfaceC53449i12, (String) obj, (String) obj2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C20939u.m61297p(tripsUIEditTripFormSheet, strM61251K, (Function2) objMo12199O2, interfaceC3048a, 384);
            C20939u.m61253M(tripsUIEditTripFormSheet, C20939u.m61249I(interfaceC53449i1), C20939u.m61251K(interfaceC53449i13), C20939u.m61246F(interfaceC53449i12), function1, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m61318h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final String m61241A(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: B */
    public static final void m61242B(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: C */
    public static final Unit m61243C(TripsUIEditTripFormSheet tripsUIEditTripFormSheet, Function2 function2, InterfaceC53449i1 interfaceC53449i1, String input) {
        Object next;
        Intrinsics.checkNotNullParameter(input, "input");
        List<EgdsTextInputFieldFragment.Validation> listM61298p0 = m61298p0(tripsUIEditTripFormSheet.getTripNameInput());
        if (listM61298p0 == null) {
            listM61298p0 = C41063f.m123527n();
        }
        List<EgdsTextInputFieldFragment.Validation> list = listM61298p0;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C20689a.m60623c((EgdsTextInputFieldFragment.Validation) it.next(), input));
        }
        Iterator it4 = arrayList.iterator();
        while (true) {
            if (!it4.hasNext()) {
                next = null;
                break;
            }
            next = it4.next();
            if (!StringsKt.m130339n0((String) next)) {
                break;
            }
        }
        String str = (String) next;
        if (str == null) {
            str = "";
        }
        m61242B(interfaceC53449i1, str);
        function2.invoke(input, m61241A(interfaceC53449i1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m61244D(TripsUIEditTripFormSheet tripsUIEditTripFormSheet, String str, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m61310z(tripsUIEditTripFormSheet, str, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m61245E(@NotNull final TripsUIEditTripFormSheet sheet, @NotNull final Function0<Unit> onDismiss, @NotNull final Function1<? super List<? extends AbstractC74249l0<?>>, Unit> onResult, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(sheet, "sheet");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1584830952);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(sheet) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onResult) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1584830952, i16, -1, "com.eg.shareduicomponents.trips.tripsPageHeader.toolbar.overview.EditTripSheet (EditTripMenuItem.kt:96)");
            }
            interfaceC3048aMo12172C.mo12271u(-1347077102);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                String strM61302r0 = m61302r0(sheet.getTripNameInput());
                if (strM61302r0 == null) {
                    strM61302r0 = "";
                }
                objMo12199O = C53513x2.m167685f(strM61302r0, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1347074151);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                String strM61300q0 = m61300q0(sheet.getTripDescriptionInput());
                objMo12199O2 = C53513x2.m167685f(strM61300q0 != null ? strM61300q0 : "", null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1347071042);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                boolean z14 = false;
                if (m61302r0(sheet.getTripNameInput()) != null && (!StringsKt.m130339n0(r4))) {
                    z14 = true;
                }
                objMo12199O3 = C53513x2.m167685f(Boolean.valueOf(z14), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C9068b.m35798d(true, false, onDismiss, C76975c.m241308e(1372573887, true, new b(sheet, onDismiss, onResult, interfaceC53449i1, (InterfaceC53449i1) objMo12199O3, interfaceC53449i12), interfaceC3048aMo12172C, 54), interfaceC3048a2, ((i16 << 3) & 896) | 3078, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cx2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20939u.m61248H(sheet, onDismiss, onResult, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final boolean m61246F(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: G */
    public static final void m61247G(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: H */
    public static final Unit m61248H(TripsUIEditTripFormSheet tripsUIEditTripFormSheet, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m61245E(tripsUIEditTripFormSheet, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final String m61249I(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: J */
    public static final void m61250J(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: K */
    public static final String m61251K(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: L */
    public static final void m61252L(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: M */
    public static final void m61253M(final TripsUIEditTripFormSheet tripsUIEditTripFormSheet, final String str, final String str2, final boolean z14, final Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2023959027);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIEditTripFormSheet) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2023959027, i15, -1, "com.eg.shareduicomponents.trips.tripsPageHeader.toolbar.overview.EditTripSubmitButton (EditTripMenuItem.kt:139)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            final InterfaceC78415a interfaceC78415aM278500b = C88586b.m278500b(m61294n0(tripsUIEditTripFormSheet.getPrimer()), str, str2, "EditTrip_MenuItem", tripsUIEditTripFormSheet.getErrorToast().getTripsUIToast(), function1, interfaceC3048aMo12172C, (i15 & 112) | 3072 | (i15 & 896) | ((i15 << 3) & 458752));
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "EditTrip_PostButton");
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340253g), null, m61286j0(tripsUIEditTripFormSheet.getSubmitButton()), false, z14, false, null, 106, null);
            interfaceC3048aMo12172C.mo12271u(2081020063);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsUIEditTripFormSheet) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(interfaceC78415aM278500b);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: cx2.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C20939u.m61254N(tripsUIEditTripFormSheet, interfaceC78415aM278500b, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048aMo12172C, 384, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cx2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20939u.m61255O(tripsUIEditTripFormSheet, str, str2, z14, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: N */
    public static final Unit m61254N(TripsUIEditTripFormSheet tripsUIEditTripFormSheet, InterfaceC78415a interfaceC78415a, InterfaceC74590v interfaceC74590v) {
        UisPrimeClientSideAnalytics uisPrimeClientSideAnalyticsM61270b0 = m61270b0(tripsUIEditTripFormSheet.getSubmitButton());
        if (uisPrimeClientSideAnalyticsM61270b0 != null) {
            C84037a.m264407d(interfaceC74590v, uisPrimeClientSideAnalyticsM61270b0, null, null, 6, null);
        }
        interfaceC78415a.execute();
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m61255O(TripsUIEditTripFormSheet tripsUIEditTripFormSheet, String str, String str2, boolean z14, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m61253M(tripsUIEditTripFormSheet, str, str2, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final String m61268a0(TripsUITopNavMenuItemEditTrip tripsUITopNavMenuItemEditTrip) {
        String accessibility = tripsUITopNavMenuItemEditTrip.getItem().getTripsUIMenuItem().getAccessibility();
        return accessibility == null ? "" : accessibility;
    }

    /* renamed from: b0 */
    public static final UisPrimeClientSideAnalytics m61270b0(TripsUIEditTripFormSheet.SubmitButton submitButton) {
        TripsUIButton.ClickAnalytics clickAnalytics = submitButton.getTripsUIPrimaryButton().getTripsUIButton().getClickAnalytics();
        if (clickAnalytics != null) {
            return clickAnalytics.getUisPrimeClientSideAnalytics();
        }
        return null;
    }

    /* renamed from: c0 */
    public static final ClientSideAnalytics m61272c0(TripsUITopNavMenuItemEditTrip tripsUITopNavMenuItemEditTrip) {
        return tripsUITopNavMenuItemEditTrip.getAnalytics().getClientSideAnalytics();
    }

    /* renamed from: d0 */
    public static final String m61274d0(TripsUIEditTripFormSheet tripsUIEditTripFormSheet) {
        return tripsUIEditTripFormSheet.getToolbar().getTripsUISheetToolbar().getCloseAccessibility();
    }

    /* renamed from: e0 */
    public static final ClientSideAnalytics m61276e0(TripsUIEditTripFormSheet tripsUIEditTripFormSheet) {
        return tripsUIEditTripFormSheet.getToolbar().getTripsUISheetToolbar().getCloseAnalytics().getClientSideAnalytics();
    }

    /* renamed from: f0 */
    public static final IconFragment m61278f0(TripsUITopNavMenuItemEditTrip tripsUITopNavMenuItemEditTrip) {
        UiGraphicFragment uiGraphicFragment;
        UiGraphicFragment.OnIcon onIcon;
        TripsUIMenuItem.Graphic graphic = tripsUITopNavMenuItemEditTrip.getItem().getTripsUIMenuItem().getGraphic();
        if (graphic == null || (uiGraphicFragment = graphic.getUiGraphicFragment()) == null || (onIcon = uiGraphicFragment.getOnIcon()) == null) {
            return null;
        }
        return onIcon.getIconFragment();
    }

    /* renamed from: g0 */
    public static final String m61280g0(TripsUIEditTripFormSheet.TripNameInput tripNameInput) {
        return tripNameInput.getEgdsTextInputFieldFragment().getInstructions();
    }

    /* renamed from: h0 */
    public static final String m61282h0(TripsUIEditTripFormSheet.TripDescriptionInput tripDescriptionInput) {
        return tripDescriptionInput.getEgdsTextAreaInputField().getLabel();
    }

    /* renamed from: i0 */
    public static final String m61284i0(TripsUIEditTripFormSheet.TripNameInput tripNameInput) {
        return tripNameInput.getEgdsTextInputFieldFragment().getLabel();
    }

    /* renamed from: j0 */
    public static final String m61286j0(TripsUIEditTripFormSheet.SubmitButton submitButton) {
        return submitButton.getTripsUIPrimaryButton().getTripsUIButton().getPrimary();
    }

    /* renamed from: k0 */
    public static final boolean m61288k0(TripsUIEditTripFormSheet.TripDescriptionInput tripDescriptionInput) {
        return Intrinsics.m123810e(tripDescriptionInput.getEgdsTextAreaInputField().getRequired(), Boolean.TRUE);
    }

    /* renamed from: l0 */
    public static final boolean m61290l0(TripsUIEditTripFormSheet.TripNameInput tripNameInput) {
        return Intrinsics.m123810e(tripNameInput.getEgdsTextInputFieldFragment().getRequired(), Boolean.TRUE);
    }

    /* renamed from: m */
    public static final void m61291m(final TripsUIEditTripFormSheet tripsUIEditTripFormSheet, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1198410745);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIEditTripFormSheet) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1198410745, i15, -1, "com.eg.shareduicomponents.trips.tripsPageHeader.toolbar.overview.EditTripCloseSheet (EditTripMenuItem.kt:181)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7573h, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 5, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "EditTrip_CloseButton");
            int i17 = i15;
            AbstractC82441k.Tertiary tertiary = new AbstractC82441k.Tertiary(EnumC82438h.f340253g, null, 2, null);
            AbstractC82436f.IconOnly iconOnly = new AbstractC82436f.IconOnly(C18376R.drawable.icon__close, m61274d0(tripsUIEditTripFormSheet));
            interfaceC3048aMo12172C.mo12271u(-398978375);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | ((i17 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(tripsUIEditTripFormSheet);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: cx2.o
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C20939u.m61293n(function0, interfaceC74590vM234673a, tripsUIEditTripFormSheet);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45618g(tertiary, (Function0) objMo12199O, modifierM15206a, iconOnly, null, null, false, false, false, null, interfaceC3048aMo12172C, 390, 1008);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cx2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20939u.m61295o(tripsUIEditTripFormSheet, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m0 */
    public static final String m61292m0(TripsUITopNavMenuItemEditTrip tripsUITopNavMenuItemEditTrip) {
        return tripsUITopNavMenuItemEditTrip.getItem().getTripsUIMenuItem().getTitle();
    }

    /* renamed from: n */
    public static final Unit m61293n(Function0 function0, InterfaceC74590v interfaceC74590v, TripsUIEditTripFormSheet tripsUIEditTripFormSheet) {
        function0.invoke();
        C68042r.m213549l(interfaceC74590v, m61276e0(tripsUIEditTripFormSheet));
        return Unit.f159932a;
    }

    /* renamed from: n0 */
    public static final String m61294n0(TripsUIEditTripFormSheet.Primer primer) {
        return primer.getTripsUIEditTripPrimer().getTripId();
    }

    /* renamed from: o */
    public static final Unit m61295o(TripsUIEditTripFormSheet tripsUIEditTripFormSheet, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m61291m(tripsUIEditTripFormSheet, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o0 */
    public static final List<EgdsTextAreaInputField.Validation> m61296o0(TripsUIEditTripFormSheet.TripDescriptionInput tripDescriptionInput) {
        return tripDescriptionInput.getEgdsTextAreaInputField().m87594l();
    }

    /* renamed from: p */
    public static final void m61297p(final TripsUIEditTripFormSheet tripsUIEditTripFormSheet, String str, final Function2<? super String, ? super String, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str2 = str;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-442427543);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIEditTripFormSheet) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-442427543, i15, -1, "com.eg.shareduicomponents.trips.tripsPageHeader.toolbar.overview.EditTripDescription (EditTripMenuItem.kt:213)");
            }
            interfaceC3048aMo12172C.mo12271u(920230926);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f("", null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            String strM61282h0 = m61282h0(tripsUIEditTripFormSheet.getTripDescriptionInput());
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "EditTrip_NameInput");
            String strM61300q0 = m61300q0(tripsUIEditTripFormSheet.getTripDescriptionInput());
            boolean zM61288k0 = m61288k0(tripsUIEditTripFormSheet.getTripDescriptionInput());
            String strM61299q = m61299q(interfaceC53449i1);
            EGDSTextAreaValidation eGDSTextAreaValidationM60621a = C20689a.m60621a(m61296o0(tripsUIEditTripFormSheet.getTripDescriptionInput()));
            interfaceC3048aMo12172C.mo12271u(920247035);
            boolean zMo12203Q = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(tripsUIEditTripFormSheet);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: cx2.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C20939u.m61303s(tripsUIEditTripFormSheet, function2, interfaceC53449i1, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            str2 = str;
            C75355b.m236223b(strM61282h0, modifierM15206a, str2, strM61300q0, strM61299q, eGDSTextAreaValidationM60621a, false, false, zM61288k0, 4, 1, null, (Function1) objMo12199O2, interfaceC3048aMo12172C, ((i15 << 3) & 896) | 805306416 | (EGDSTextAreaValidation.f272800f << 15), 6, 2240);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cx2.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20939u.m61304t(tripsUIEditTripFormSheet, str2, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p0 */
    public static final List<EgdsTextInputFieldFragment.Validation> m61298p0(TripsUIEditTripFormSheet.TripNameInput tripNameInput) {
        return tripNameInput.getEgdsTextInputFieldFragment().m87447k();
    }

    /* renamed from: q */
    public static final String m61299q(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: q0 */
    public static final String m61300q0(TripsUIEditTripFormSheet.TripDescriptionInput tripDescriptionInput) {
        return tripDescriptionInput.getEgdsTextAreaInputField().getValue();
    }

    /* renamed from: r */
    public static final void m61301r(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: r0 */
    public static final String m61302r0(TripsUIEditTripFormSheet.TripNameInput tripNameInput) {
        return tripNameInput.getEgdsTextInputFieldFragment().getValue();
    }

    /* renamed from: s */
    public static final Unit m61303s(TripsUIEditTripFormSheet tripsUIEditTripFormSheet, Function2 function2, InterfaceC53449i1 interfaceC53449i1, String input) {
        Object next;
        Intrinsics.checkNotNullParameter(input, "input");
        List<EgdsTextAreaInputField.Validation> listM61296o0 = m61296o0(tripsUIEditTripFormSheet.getTripDescriptionInput());
        if (listM61296o0 == null) {
            listM61296o0 = C41063f.m123527n();
        }
        List<EgdsTextAreaInputField.Validation> list = listM61296o0;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C20689a.m60622b((EgdsTextAreaInputField.Validation) it.next(), input));
        }
        Iterator it4 = arrayList.iterator();
        while (true) {
            if (!it4.hasNext()) {
                next = null;
                break;
            }
            next = it4.next();
            if (!StringsKt.m130339n0((String) next)) {
                break;
            }
        }
        String str = (String) next;
        if (str == null) {
            str = "";
        }
        m61301r(interfaceC53449i1, str);
        function2.invoke(input, m61299q(interfaceC53449i1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m61304t(TripsUIEditTripFormSheet tripsUIEditTripFormSheet, String str, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m61297p(tripsUIEditTripFormSheet, str, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m61305u(String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str2;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1859187214);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1859187214, i15, -1, "com.eg.shareduicomponents.trips.tripsPageHeader.toolbar.overview.EditTripHeader (EditTripMenuItem.kt:170)");
            }
            str2 = str;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18400a1.m45685a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), new EGDSTypographyAttributes(str, null, false, null, null, 0, 62, null), AbstractC52077e.f.f208203b, interfaceC3048a2, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.f.f208212k << 6), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cx2.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20939u.m61306v(str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m61306v(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m61305u(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m61307w(@NotNull final TripsUITopNavMenuItemEditTrip item, @NotNull final Function0<Unit> onDismiss, @NotNull final Function1<? super List<? extends AbstractC74249l0<?>>, Unit> onResult, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2015333552);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(item) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onResult) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2015333552, i15, -1, "com.eg.shareduicomponents.trips.tripsPageHeader.toolbar.overview.EditTripMenuItem (EditTripMenuItem.kt:61)");
            }
            interfaceC3048aMo12172C.mo12271u(-1781079375);
            final C20520z c20520z = new C20520z();
            c20520z.m59846d(interfaceC3048aMo12172C, C20520z.f70476c);
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            String strM61292m0 = m61292m0(item);
            String strM61268a0 = m61268a0(item);
            IconFragment iconFragmentM61278f0 = m61278f0(item);
            interfaceC3048aMo12172C.mo12271u(-1781070893);
            boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(item) | interfaceC3048aMo12172C.mo12203Q(coroutineScope) | interfaceC3048aMo12172C.mo12203Q(c20520z) | ((i15 & 896) == 256);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                Object obj = new Function0() { // from class: cx2.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C20939u.m61308x(interfaceC74590vM234673a, item, coroutineScope, c20520z, onDismiss, onResult);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(obj);
                objMo12199O2 = obj;
            }
            interfaceC3048aMo12172C.mo12262r();
            C78328g.m246038d(strM61292m0, strM61268a0, iconFragmentM61278f0, (Function0) objMo12199O2, interfaceC3048aMo12172C, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cx2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C20939u.m61309y(item, onDismiss, onResult, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m61308x(InterfaceC74590v interfaceC74590v, TripsUITopNavMenuItemEditTrip tripsUITopNavMenuItemEditTrip, InterfaceC84103o0 interfaceC84103o0, C20520z c20520z, Function0 function0, Function1 function1) {
        C68042r.m213549l(interfaceC74590v, m61272c0(tripsUITopNavMenuItemEditTrip));
        C84086k.m264625d(interfaceC84103o0, null, null, new a(c20520z, tripsUITopNavMenuItemEditTrip, function0, function1, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m61309y(TripsUITopNavMenuItemEditTrip tripsUITopNavMenuItemEditTrip, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m61307w(tripsUITopNavMenuItemEditTrip, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m61310z(final TripsUIEditTripFormSheet tripsUIEditTripFormSheet, final String str, final Function2<? super String, ? super String, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1500772768);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIEditTripFormSheet) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1500772768, i15, -1, "com.eg.shareduicomponents.trips.tripsPageHeader.toolbar.overview.EditTripName (EditTripMenuItem.kt:240)");
            }
            interfaceC3048aMo12172C.mo12271u(638753399);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f("", null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            String strM61284i0 = m61284i0(tripsUIEditTripFormSheet.getTripNameInput());
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "EditTrip_NameInput");
            String strM61302r0 = m61302r0(tripsUIEditTripFormSheet.getTripNameInput());
            String strM61280g0 = m61280g0(tripsUIEditTripFormSheet.getTripNameInput());
            boolean zM61290l0 = m61290l0(tripsUIEditTripFormSheet.getTripNameInput());
            String strM61241A = m61241A(interfaceC53449i1);
            interfaceC3048aMo12172C.mo12271u(638766863);
            boolean zMo12203Q = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(tripsUIEditTripFormSheet);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: cx2.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C20939u.m61243C(tripsUIEditTripFormSheet, function2, interfaceC53449i1, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C75356c.m236281d(strM61284i0, modifierM15206a, null, str, strM61302r0, strM61241A, strM61280g0, null, null, false, zM61290l0, false, 0, null, null, null, null, (Function1) objMo12199O2, interfaceC3048a2, ((i15 << 6) & 7168) | 48, 0, 129924);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cx2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20939u.m61244D(tripsUIEditTripFormSheet, str, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
