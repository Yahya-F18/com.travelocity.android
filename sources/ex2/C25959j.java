package ex2;

import android.content.Context;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import du3.C23268a;
import ex2.InterfaceC25962m;
import fx2.C28490e;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import od3.InterfaceC57374c;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qr1.C62963h;
import xv3.InterfaceC84103o0;

/* compiled from: TripsTypeaheadComponent.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a?\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001ak\u0010\u0016\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0014H\u0001¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018²\u0006\u000e\u0010\u0012\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lex2/l;", "typeaheadData", "", "showTypeahead", "Lkotlin/Function1;", "Lex2/k;", "", "eventHandler", "q", "(Landroidx/compose/ui/Modifier;Lex2/l;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lfx2/e;", "viewModel", "Ln0/d3;", "Lex2/o;", "state", "showSearchInputTextItem", "showTypeAhead", "showLoadingSkeleton", "Lkotlin/Function0;", "hideTypeAhead", "j", "(Landroidx/compose/ui/Modifier;Lfx2/e;Ln0/d3;Lkotlin/jvm/functions/Function1;ZZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ex2.j */
/* loaded from: classes2.dex */
public final class C25959j {

    /* compiled from: TripsTypeaheadComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.typeahead.TripsTypeaheadComponentKt$TripsTypeaheadComponent$1$1", m123675f = "TripsTypeaheadComponent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ex2.j$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f93967d;

        /* renamed from: e */
        public final /* synthetic */ C28490e f93968e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C28490e c28490e, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f93968e = c28490e;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f93968e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f93967d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f93968e.m84877E3(InterfaceC25962m.e.f93995a);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0120  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m76875j(androidx.compose.p019ui.Modifier r34, @org.jetbrains.annotations.NotNull final fx2.C28490e r35, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<ex2.TypeaheadState> r36, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ex2.AbstractC25960k, kotlin.Unit> r37, boolean r38, final boolean r39, final boolean r40, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r41, androidx.compose.runtime.InterfaceC3048a r42, final int r43, final int r44) {
        /*
            Method dump skipped, instructions count: 795
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ex2.C25959j.m76875j(androidx.compose.ui.Modifier, fx2.e, n0.d3, kotlin.jvm.functions.Function1, boolean, boolean, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m76876k(InterfaceC53426d3 interfaceC53426d3, C28490e c28490e, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String input = ((TypeaheadState) interfaceC53426d3.getValue()).getInput();
        if (input.length() == 0 && (input = c28490e.getTypeaheadData().getTextFieldPlaceHolder()) == null) {
            input = "";
        }
        C77035t.m241632d0(semantics, input);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m76877l(C28490e c28490e, Function1 function1, Function0 function0) {
        c28490e.m84877E3(new InterfaceC25962m.OnMyLocationClicked(function1, function0));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m76878m(C28490e c28490e, Function1 function1, Function0 function0) {
        c28490e.m84877E3(new InterfaceC25962m.OnTypeaheadDismissed(function1, function0));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m76879n(C28490e c28490e, Function1 function1, Function0 function0, InterfaceC57374c typeaheadItem) {
        Intrinsics.checkNotNullParameter(typeaheadItem, "typeaheadItem");
        c28490e.m84877E3(new InterfaceC25962m.OnTypeaheadItemClick(typeaheadItem, function1, function0));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m76880o(C28490e c28490e, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c28490e.m84877E3(new InterfaceC25962m.OnTypeaheadInputChanged(it));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m76881p(Modifier modifier, C28490e c28490e, InterfaceC53426d3 interfaceC53426d3, Function1 function1, boolean z14, boolean z15, boolean z16, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m76875j(modifier, c28490e, interfaceC53426d3, function1, z14, z15, z16, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m76882q(androidx.compose.p019ui.Modifier r22, @org.jetbrains.annotations.NotNull final ex2.TypeaheadData r23, boolean r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ex2.AbstractC25960k, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ex2.C25959j.m76882q(androidx.compose.ui.Modifier, ex2.l, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: r */
    public static final Integer m76883r(Context context, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return C62963h.m195973n(it, context, null, 2, null);
    }

    /* renamed from: s */
    public static final boolean m76884s(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: t */
    public static final void m76885t(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: u */
    public static final Unit m76886u(InterfaceC53449i1 interfaceC53449i1) {
        m76885t(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m76887v(Modifier modifier, TypeaheadData typeaheadData, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m76882q(modifier, typeaheadData, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
