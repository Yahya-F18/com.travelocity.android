package ml2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18450q;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import ke.ClientSideAnalytics;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import nl2.ToggleRetryDialogOption;
import org.jetbrains.annotations.NotNull;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xv3.InterfaceC84103o0;

/* compiled from: PriceInsightsTimeSeriesToggleRetryDialog.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a3\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lnl2/f;", "toggleRetryDialogOption", "Lkotlin/Function0;", "", "onConfirmClick", "onDismiss", "d", "(Lnl2/f;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ml2.d0 */
/* loaded from: classes2.dex */
public final class C52548d0 {

    /* compiled from: PriceInsightsTimeSeriesToggleRetryDialog.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.priceinsights.toggle.PriceInsightsTimeSeriesToggleRetryDialogKt$PriceInsightsTimeSeriesToggleRetryDialog$1$1$1", m123675f = "PriceInsightsTimeSeriesToggleRetryDialog.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ml2.d0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f210397d;

        /* renamed from: e */
        public final /* synthetic */ ToggleRetryDialogOption f210398e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f210399f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ToggleRetryDialogOption toggleRetryDialogOption, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f210398e = toggleRetryDialogOption;
            this.f210399f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f210398e, this.f210399f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f210397d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ClientSideAnalytics displayAnalytics = this.f210398e.getDialogUiModel().getDisplayAnalytics();
            if (displayAnalytics != null) {
                C68042r.m213549l(this.f210399f, displayAnalytics);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: d */
    public static final void m165110d(@NotNull final ToggleRetryDialogOption toggleRetryDialogOption, @NotNull final Function0<Unit> onConfirmClick, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(toggleRetryDialogOption, "toggleRetryDialogOption");
        Intrinsics.checkNotNullParameter(onConfirmClick, "onConfirmClick");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-662201859);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(toggleRetryDialogOption) ? 4 : 2) | i14 : i14;
        int i16 = 32;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onConfirmClick) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-662201859, i15, -1, "com.eg.shareduicomponents.priceinsights.toggle.PriceInsightsTimeSeriesToggleRetryDialog (PriceInsightsTimeSeriesToggleRetryDialog.kt:16)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            ToggleRetryDialogOption.PriceInsightsDialogUiModel dialogUiModel = toggleRetryDialogOption.getDialogUiModel();
            if (dialogUiModel != null) {
                Boolean bool = Boolean.TRUE;
                interfaceC3048aMo12172C.mo12271u(1548414665);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(toggleRetryDialogOption) | interfaceC3048aMo12172C.mo12203Q(tracking);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(toggleRetryDialogOption, tracking, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(bool, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
                String title = dialogUiModel.getTitle();
                String desc = dialogUiModel.getDesc();
                EnumC46643c enumC46643c = EnumC46643c.f187444e;
                List<ToggleRetryDialogOption.PriceInsightsDialogUiModel.PriceInsightsButtonUiModel> listM172592a = dialogUiModel.m172592a();
                ArrayList arrayList = new ArrayList(C41064g.m123540y(listM172592a, 10));
                for (final ToggleRetryDialogOption.PriceInsightsDialogUiModel.PriceInsightsButtonUiModel priceInsightsButtonUiModel : listM172592a) {
                    String primary = priceInsightsButtonUiModel.getPrimary();
                    if (primary == null) {
                        primary = "";
                    }
                    String str = primary;
                    boolean isPrimary = priceInsightsButtonUiModel.getIsPrimary();
                    interfaceC3048aMo12172C.mo12271u(1561521089);
                    String str2 = title;
                    boolean zMo12203Q2 = ((i15 & 112) == i16) | interfaceC3048aMo12172C.mo12203Q(priceInsightsButtonUiModel) | ((i15 & 896) == 256);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function0() { // from class: ml2.a0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C52548d0.m165111e(priceInsightsButtonUiModel, onConfirmClick, onDismiss);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    arrayList.add(new EGDSDialogButtonAttributes(str, isPrimary, (Function0) objMo12199O2));
                    title = str2;
                    i16 = 32;
                }
                String str3 = title;
                EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = (EGDSDialogButtonAttributes[]) arrayList.toArray(new EGDSDialogButtonAttributes[0]);
                EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr2 = (EGDSDialogButtonAttributes[]) Arrays.copyOf(eGDSDialogButtonAttributesArr, eGDSDialogButtonAttributesArr.length);
                interfaceC3048aMo12172C.mo12271u(1548436102);
                boolean z14 = (i15 & 896) == 256;
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: ml2.b0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C52548d0.m165112f(onDismiss);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18450q.m46267d(str3, desc, enumC46643c, eGDSDialogButtonAttributesArr2, (Function0) objMo12199O3, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 9) | 384);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ml2.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52548d0.m165113g(toggleRetryDialogOption, onConfirmClick, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m165111e(ToggleRetryDialogOption.PriceInsightsDialogUiModel.PriceInsightsButtonUiModel priceInsightsButtonUiModel, Function0 function0, Function0 function02) {
        if (priceInsightsButtonUiModel.getIsPrimary()) {
            function0.invoke();
        } else {
            function02.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m165112f(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m165113g(ToggleRetryDialogOption toggleRetryDialogOption, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m165110d(toggleRetryDialogOption, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
