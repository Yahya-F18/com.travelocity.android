package nn2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import ge.EgdsButton;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import ln2.AbstractC44426a;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import q10.EGDSTravelerChildrenFragment;
import q10.EGDSTravelerSelectorRoomFragment;
import q10.EGDSTravelerStepInputFragment;
import s72.C68042r;
import tz2.InterfaceC74590v;
import xv3.InterfaceC84103o0;

/* compiled from: ProductTravelerSelectorRoomSelections.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aG\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a1\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a?\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0001¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "roomCount", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lq10/n0;", "egdsTravelerSelectorRoom", "Lkotlin/Function1;", "Lln2/a;", "", "onAction", "l", "(Landroidx/compose/ui/Modifier;IILq10/n0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "headerText", "Landroidx/compose/ui/focus/y;", "focusRequester", "j", "(Landroidx/compose/ui/Modifier;ILjava/lang/String;Landroidx/compose/ui/focus/y;Landroidx/compose/runtime/a;II)V", "g", "(Landroidx/compose/ui/Modifier;ILq10/n0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nn2.r0 */
/* loaded from: classes2.dex */
public final class C55670r0 {

    /* compiled from: ProductTravelerSelectorRoomSelections.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.selector.ui.ProductTravelerSelectorRoomSelectionsKt$ProductTravelerSelectorRoomHeader$1$1", m123675f = "ProductTravelerSelectorRoomSelections.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: nn2.r0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f220664d;

        /* renamed from: e */
        public final /* synthetic */ C3143y f220665e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3143y c3143y, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f220665e = c3143y;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f220665e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f220664d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f220665e.m13095g();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m173608g(androidx.compose.p019ui.Modifier r28, int r29, @org.jetbrains.annotations.NotNull final q10.EGDSTravelerSelectorRoomFragment r30, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ln2.AbstractC44426a, kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nn2.C55670r0.m173608g(androidx.compose.ui.Modifier, int, q10.n0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m173609h(EGDSTravelerSelectorRoomFragment eGDSTravelerSelectorRoomFragment, InterfaceC74590v interfaceC74590v, Function1 function1, int i14) {
        EgdsButton.Analytics analytics;
        EGDSTravelerSelectorRoomFragment.RemoveRoomButton removeRoomButton = eGDSTravelerSelectorRoomFragment.getRemoveRoomButton();
        ClientSideAnalytics clientSideAnalytics = null;
        EgdsButton egdsButton = removeRoomButton != null ? removeRoomButton.getEgdsButton() : null;
        if (egdsButton != null && (analytics = egdsButton.getAnalytics()) != null) {
            clientSideAnalytics = analytics.getClientSideAnalytics();
        }
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        function1.invoke(new AbstractC44426a.RemoveRoomClicked(i14));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m173610i(Modifier modifier, int i14, EGDSTravelerSelectorRoomFragment eGDSTravelerSelectorRoomFragment, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m173608g(modifier, i14, eGDSTravelerSelectorRoomFragment, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m173611j(Modifier modifier, final int i14, @NotNull final String headerText, @NotNull final C3143y focusRequester, InterfaceC3048a interfaceC3048a, final int i15, final int i16) {
        Modifier modifier2;
        int i17;
        Intrinsics.checkNotNullParameter(headerText, "headerText");
        Intrinsics.checkNotNullParameter(focusRequester, "focusRequester");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(123762045);
        int i18 = i16 & 1;
        if (i18 != 0) {
            i17 = i15 | 6;
            modifier2 = modifier;
        } else if ((i15 & 6) == 0) {
            modifier2 = modifier;
            i17 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i15;
        } else {
            modifier2 = modifier;
            i17 = i15;
        }
        if ((i16 & 2) != 0) {
            i17 |= 48;
        } else if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i16 & 4) != 0) {
            i17 |= 384;
        } else if ((i15 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(headerText) ? 256 : 128;
        }
        if ((i16 & 8) != 0) {
            i17 |= 3072;
        } else if ((i15 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(focusRequester) ? 2048 : 1024;
        }
        int i19 = i17;
        if ((i19 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            Modifier modifier3 = i18 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(123762045, i19, -1, "com.eg.shareduicomponents.product.selector.ui.ProductTravelerSelectorRoomHeader (ProductTravelerSelectorRoomSelections.kt:111)");
            }
            Modifier modifier4 = modifier3;
            C18465v0.m46468a(C41405k.m130407J(headerText, "${roomNumber}", String.valueOf(i14 + 1), false, 4, null), new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null), modifier4, 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | ((i19 << 6) & 896), 56);
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(1504856288);
            boolean z14 = (i19 & 7168) == 2048;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(focusRequester, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final Modifier modifier5 = modifier2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nn2.n0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55670r0.m173612k(modifier5, i14, headerText, focusRequester, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m173612k(Modifier modifier, int i14, String str, C3143y c3143y, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m173611j(modifier, i14, str, c3143y, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01d8  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m173613l(androidx.compose.p019ui.Modifier r26, final int r27, int r28, @org.jetbrains.annotations.NotNull final q10.EGDSTravelerSelectorRoomFragment r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ln2.AbstractC44426a, kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 748
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nn2.C55670r0.m173613l(androidx.compose.ui.Modifier, int, int, q10.n0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m173614m(Function1 function1, int i14, EGDSTravelerStepInputFragment adults) {
        Intrinsics.checkNotNullParameter(adults, "adults");
        function1.invoke(new AbstractC44426a.e(adults, i14));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m173615n(Function1 function1, int i14, EGDSTravelerChildrenFragment children) {
        Intrinsics.checkNotNullParameter(children, "children");
        function1.invoke(new AbstractC44426a.f(children, i14));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m173616o(Modifier modifier, int i14, int i15, EGDSTravelerSelectorRoomFragment eGDSTravelerSelectorRoomFragment, Function1 function1, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m173613l(modifier, i14, i15, eGDSTravelerSelectorRoomFragment, function1, interfaceC3048a, C53512x1.m167679a(i16 | 1), i17);
        return Unit.f159932a;
    }
}
