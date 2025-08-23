package ml2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18450q;
import com.p063eg.clickstream.schema_v5.Event;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C73846c;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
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
import org.jetbrains.annotations.NotNull;
import p587rx.PriceInsightsDialog;
import p587rx.PriceInsightsTrackingDialogFooter;
import p587rx.PriceInsightsUIPrimaryButton;
import p587rx.PriceInsightsUITertiaryButton;
import rz2.C66903q;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xv3.InterfaceC84103o0;

/* compiled from: PriceInsightsDialog.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a3\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lrx/sa;", "dialogContent", "Lkotlin/Function0;", "", "onConfirmClick", "onDismiss", "d", "(Lrx/sa;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ml2.d */
/* loaded from: classes2.dex */
public final class C52547d {

    /* compiled from: PriceInsightsDialog.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.priceinsights.toggle.PriceInsightsDialogKt$PriceInsightsDialog$2$1", m123675f = "PriceInsightsDialog.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ml2.d$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f210394d;

        /* renamed from: e */
        public final /* synthetic */ PriceInsightsDialog f210395e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f210396f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(PriceInsightsDialog priceInsightsDialog, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f210395e = priceInsightsDialog;
            this.f210396f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f210395e, this.f210396f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f210394d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            Pair<Event, String> pairM232936c = C73846c.m232936c(this.f210395e);
            if (pairM232936c != null) {
                this.f210396f.track(pairM232936c.m122970e(), pairM232936c.m122971f());
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: d */
    public static final void m165103d(@NotNull final PriceInsightsDialog dialogContent, @NotNull final Function0<Unit> onConfirmClick, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str;
        Iterator it;
        boolean z14;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(dialogContent, "dialogContent");
        Intrinsics.checkNotNullParameter(onConfirmClick, "onConfirmClick");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1220575000);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(dialogContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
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
                C3049b.m12472S(-1220575000, i15, -1, "com.eg.shareduicomponents.priceinsights.toggle.PriceInsightsDialog (PriceInsightsDialog.kt:17)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            ArrayList arrayList = new ArrayList();
            interfaceC3048aMo12172C.mo12271u(1234102204);
            List<PriceInsightsTrackingDialogFooter.Button> listM208578a = dialogContent.getFooter().getPriceInsightsTrackingDialogFooter().m208578a();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM208578a, 10));
            Iterator it4 = listM208578a.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                PriceInsightsTrackingDialogFooter.Button button = (PriceInsightsTrackingDialogFooter.Button) it4.next();
                final PriceInsightsUIPrimaryButton priceInsightsUIPrimaryButton = button.getPriceInsightsUIPrimaryButton();
                interfaceC3048aMo12172C.mo12271u(1234103525);
                if (priceInsightsUIPrimaryButton == null) {
                    it = it4;
                    z14 = true;
                } else {
                    String primary = priceInsightsUIPrimaryButton.getPrimary();
                    String str2 = primary == null ? "" : primary;
                    interfaceC3048aMo12172C.mo12271u(-881619281);
                    it = it4;
                    boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(priceInsightsUIPrimaryButton) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: ml2.a
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C52547d.m165105f(priceInsightsUIPrimaryButton, onConfirmClick, interfaceC74590vM234673a);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    z14 = true;
                    arrayList.add(new EGDSDialogButtonAttributes(str2, true, (Function0) objMo12199O));
                }
                interfaceC3048aMo12172C.mo12262r();
                final PriceInsightsUITertiaryButton priceInsightsUITertiaryButton = button.getPriceInsightsUITertiaryButton();
                interfaceC3048aMo12172C.mo12271u(1234121697);
                if (priceInsightsUITertiaryButton == null) {
                    boolValueOf = null;
                } else {
                    String primary2 = priceInsightsUITertiaryButton.getPrimary();
                    str = primary2 != null ? primary2 : "";
                    interfaceC3048aMo12172C.mo12271u(-881601078);
                    boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(priceInsightsUITertiaryButton) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
                    if ((i15 & 896) != 256) {
                        z14 = false;
                    }
                    boolean z15 = zMo12203Q2 | z14;
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function0() { // from class: ml2.b
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C52547d.m165106g(priceInsightsUITertiaryButton, onDismiss, interfaceC74590vM234673a);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    boolValueOf = Boolean.valueOf(arrayList.add(new EGDSDialogButtonAttributes(str, false, (Function0) objMo12199O2)));
                }
                interfaceC3048aMo12172C.mo12262r();
                arrayList2.add(boolValueOf);
                it4 = it;
            }
            interfaceC3048aMo12172C.mo12262r();
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(1234138931);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(dialogContent) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new a(dialogContent, interfaceC74590vM234673a, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O3, interfaceC3048aMo12172C, 6);
            String heading = dialogContent.getHeading();
            str = heading != null ? heading : "";
            int i16 = i15;
            String paragraph = dialogContent.getParagraph();
            EnumC46643c enumC46643c = EnumC46643c.f187444e;
            EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = (EGDSDialogButtonAttributes[]) arrayList.toArray(new EGDSDialogButtonAttributes[0]);
            C18450q.m46267d(str, paragraph, enumC46643c, (EGDSDialogButtonAttributes[]) Arrays.copyOf(eGDSDialogButtonAttributesArr, eGDSDialogButtonAttributesArr.length), onDismiss, interfaceC3048aMo12172C, ((i16 << 6) & 57344) | (EGDSDialogButtonAttributes.f187439d << 9) | 384);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ml2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52547d.m165104e(dialogContent, onConfirmClick, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m165104e(PriceInsightsDialog priceInsightsDialog, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m165103d(priceInsightsDialog, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m165105f(PriceInsightsUIPrimaryButton priceInsightsUIPrimaryButton, Function0 function0, InterfaceC74590v interfaceC74590v) {
        Pair<Event, String> pairM232938e = C73846c.m232938e(priceInsightsUIPrimaryButton);
        if (pairM232938e != null) {
            interfaceC74590v.track(pairM232938e.m122970e(), pairM232938e.m122971f());
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m165106g(PriceInsightsUITertiaryButton priceInsightsUITertiaryButton, Function0 function0, InterfaceC74590v interfaceC74590v) {
        Pair<Event, String> pairM232939f = C73846c.m232939f(priceInsightsUITertiaryButton);
        if (pairM232939f != null) {
            interfaceC74590v.track(pairM232939f.m122970e(), pairM232939f.m122971f());
        }
        function0.invoke();
        return Unit.f159932a;
    }
}
