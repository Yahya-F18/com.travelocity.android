package dy1;

import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.core.app.C3747q;
import by1.EnumC7207d;
import by1.ToggleOverlay;
import com.expediagroup.egds.components.core.composables.C18450q;
import cy1.C20966n;
import du3.C23268a;
import ey1.C26107c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import org.jetbrains.annotations.NotNull;
import p662v4.C77246a;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import wx1.DealsClickStreamEvent;
import xv3.InterfaceC84103o0;

/* compiled from: DealsTrackingToggleOverlay.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a+\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcy1/n;", "uiModel", "Lkotlin/Function1;", "Lby1/d;", "", "onToggleRedirection", "e", "(Lcy1/n;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "deal-discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dy1.e */
/* loaded from: classes18.dex */
public final class C23684e {

    /* compiled from: DealsTrackingToggleOverlay.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.trackingToggle.presentation.composable.DealsTrackingToggleOverlayKt$DealsTrackingToggleOverlay$2$1", m123675f = "DealsTrackingToggleOverlay.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: dy1.e$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f82944d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f82945e;

        /* renamed from: f */
        public final /* synthetic */ ToggleOverlay f82946f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC74590v interfaceC74590v, ToggleOverlay toggleOverlay, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f82945e = interfaceC74590v;
            this.f82946f = toggleOverlay;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f82945e, this.f82946f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f82944d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C26107c.m77409d(this.f82945e, this.f82946f.getDisplayAnalytics());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DealsTrackingToggleOverlay.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dy1.e$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f82947a;

        static {
            int[] iArr = new int[EnumC7207d.values().length];
            try {
                iArr[EnumC7207d.f37504f.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC7207d.f37506h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f82947a = iArr;
        }
    }

    /* renamed from: e */
    public static final void m69628e(@NotNull final C20966n uiModel, @NotNull final Function1<? super EnumC7207d, Unit> onToggleRedirection, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(uiModel, "uiModel");
        Intrinsics.checkNotNullParameter(onToggleRedirection, "onToggleRedirection");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(128842464);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(uiModel) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onToggleRedirection) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(128842464, i15, -1, "com.eg.shareduicomponents.dealdiscovery.trackingToggle.presentation.composable.DealsTrackingToggleOverlay (DealsTrackingToggleOverlay.kt:19)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(-375709195);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(context);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: dy1.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(C23684e.m69629f(context));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final Function0<Boolean> function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            EnumC7207d enumC7207d = (EnumC7207d) C77246a.m242495c(uiModel.m61408n(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue();
            if (enumC7207d != null) {
                int i16 = b.f82947a[enumC7207d.ordinal()];
                if (i16 == 1 || i16 == 2) {
                    uiModel.m61415u(enumC7207d, function0);
                } else {
                    onToggleRedirection.invoke(enumC7207d);
                }
                uiModel.m61418x();
            }
            ToggleOverlay toggleOverlay = (ToggleOverlay) C77246a.m242495c(uiModel.m61410p(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue();
            if (toggleOverlay != null) {
                interfaceC3048aMo12172C.mo12271u(-375682154);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12268t(toggleOverlay);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new a(tracking, toggleOverlay, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(toggleOverlay, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12271u(-375677559);
                List<ToggleOverlay.Footer> listM30510c = toggleOverlay.m30510c();
                ArrayList arrayList = new ArrayList(C41064g.m123540y(listM30510c, 10));
                for (final ToggleOverlay.Footer footer : listM30510c) {
                    String primary = footer.getPrimary();
                    boolean isPrimary = footer.getIsPrimary();
                    interfaceC3048aMo12172C.mo12271u(341113795);
                    boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(footer) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(uiModel) | interfaceC3048aMo12172C.mo12268t(function0);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12268t || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new Function0() { // from class: dy1.b
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C23684e.m69631h(footer, uiModel, function0, tracking);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    arrayList.add(new EGDSDialogButtonAttributes(primary, isPrimary, (Function0) objMo12199O3));
                }
                interfaceC3048aMo12172C.mo12262r();
                String header = toggleOverlay.getHeader();
                String body = toggleOverlay.getBody();
                EnumC46643c enumC46643c = EnumC46643c.f187444e;
                EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = (EGDSDialogButtonAttributes[]) arrayList.toArray(new EGDSDialogButtonAttributes[0]);
                EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr2 = (EGDSDialogButtonAttributes[]) Arrays.copyOf(eGDSDialogButtonAttributesArr, eGDSDialogButtonAttributesArr.length);
                interfaceC3048aMo12172C.mo12271u(-375657301);
                boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(uiModel) | interfaceC3048aMo12172C.mo12268t(function0);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q3 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: dy1.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C23684e.m69632i(uiModel, function0);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18450q.m46267d(header, body, enumC46643c, eGDSDialogButtonAttributesArr2, (Function0) objMo12199O4, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 9) | 384);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dy1.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23684e.m69630g(uiModel, onToggleRedirection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final boolean m69629f(Context context) {
        return C3747q.m16418c(context).m16421a();
    }

    /* renamed from: g */
    public static final Unit m69630g(C20966n c20966n, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m69628e(c20966n, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m69631h(ToggleOverlay.Footer footer, C20966n c20966n, Function0 function0, InterfaceC74590v interfaceC74590v) {
        DealsClickStreamEvent clickAnalytics = footer.getClickAnalytics();
        if (clickAnalytics != null) {
            C26107c.m77409d(interfaceC74590v, clickAnalytics);
        }
        c20966n.m61415u(footer.getActionId(), function0);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m69632i(C20966n c20966n, Function0 function0) {
        c20966n.m61415u(EnumC7207d.f37516r, function0);
        return Unit.f159932a;
    }
}
