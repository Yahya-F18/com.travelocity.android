package a52;

import a52.C0270q;
import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import defpackage.AbstractC21025d0;
import defpackage.C81217x;
import defpackage.MoreInfoSheet;
import du3.C23268a;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import tz2.InterfaceC74590v;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsGraphicPlacardModel.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a7\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\f²\u0006\u000e\u0010\u000b\u001a\u00020\n8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"La52/l;", "model", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Ld0;", "", "onAction", "d", "(La52/l;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "showDialog", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: a52.q */
/* loaded from: classes19.dex */
public final class C0270q {

    /* compiled from: FlightsGraphicPlacardModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: a52.q$a */
    public static final class a implements Function3<String, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ GraphicPlacard f1260d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f1261e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC21025d0, Unit> f1262f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f1263g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(GraphicPlacard graphicPlacard, InterfaceC74590v interfaceC74590v, Function1<? super AbstractC21025d0, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f1260d = graphicPlacard;
            this.f1261e = interfaceC74590v;
            this.f1262f = function1;
            this.f1263g = interfaceC53449i1;
        }

        /* renamed from: h */
        public static final Unit m769h(GraphicPlacard graphicPlacard, Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v) {
            C0270q.m763g(interfaceC53449i1, true);
            Pair<String, String> pairM775e = graphicPlacard.m775e();
            if (pairM775e != null) {
                InterfaceC74590v.a.m234672f(interfaceC74590v, pairM775e.m122970e(), pairM775e.m122971f(), null, null, 12, null);
            }
            function1.invoke(AbstractC21025d0.b.f72536a);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m770g(String labelText, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(labelText, "labelText");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(labelText) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1251498903, i14, -1, "com.eg.shareduicomponents.flights.flightsinfosite.placard.FlightsGraphicPlacard.<anonymous>.<anonymous> (FlightsGraphicPlacardModel.kt:39)");
            }
            interfaceC3048a.mo12271u(-1788884915);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f1260d) | interfaceC3048a.mo12203Q(this.f1261e) | interfaceC3048a.mo12268t(this.f1262f);
            final GraphicPlacard graphicPlacard = this.f1260d;
            final Function1<AbstractC21025d0, Unit> function1 = this.f1262f;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f1263g;
            final InterfaceC74590v interfaceC74590v = this.f1261e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: a52.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C0270q.a.m769h(graphicPlacard, function1, interfaceC53449i1, interfaceC74590v);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C81217x.m256769j(labelText, null, (Function0) objMo12199O, interfaceC3048a, i14 & 14, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(String str, InterfaceC3048a interfaceC3048a, Integer num) {
            m770g(str, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsGraphicPlacardModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightsinfosite.placard.FlightsGraphicPlacardModelKt$FlightsGraphicPlacard$onDismiss$1", m123675f = "FlightsGraphicPlacardModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: a52.q$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f1264d;

        /* renamed from: e */
        public final /* synthetic */ Pair<String, String> f1265e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC21025d0, Unit> f1266f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f1267g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f1268h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Pair<String, String> pair, Function1<? super AbstractC21025d0, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC74590v interfaceC74590v, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f1265e = pair;
            this.f1266f = function1;
            this.f1267g = interfaceC53449i1;
            this.f1268h = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f1265e, this.f1266f, this.f1267g, this.f1268h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f1264d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C0270q.m763g(this.f1267g, false);
            Pair<String, String> pair = this.f1265e;
            if (pair != null) {
                InterfaceC74590v.a.m234672f(this.f1268h, pair.m122970e(), pair.m122971f(), null, null, 12, null);
            }
            this.f1266f.invoke(AbstractC21025d0.a.f72530a);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m760d(@org.jetbrains.annotations.NotNull final a52.FlightsGraphicPlacardModel r23, androidx.compose.p019ui.Modifier r24, kotlin.jvm.functions.Function1<? super defpackage.AbstractC21025d0, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a52.C0270q.m760d(a52.l, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m761e(AbstractC21025d0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final boolean m762f(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: g */
    public static final void m763g(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: h */
    public static final Unit m764h(MoreInfoSheet moreInfoSheet, InterfaceC84103o0 interfaceC84103o0, Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v) {
        m766j(interfaceC84103o0, function1, interfaceC53449i1, interfaceC74590v, moreInfoSheet.m26265b());
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m765i(FlightsGraphicPlacardModel flightsGraphicPlacardModel, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m760d(flightsGraphicPlacardModel, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m766j(InterfaceC84103o0 interfaceC84103o0, Function1<? super AbstractC21025d0, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC74590v interfaceC74590v, Pair<String, String> pair) {
        C84086k.m264625d(interfaceC84103o0, null, null, new b(pair, function1, interfaceC53449i1, interfaceC74590v, null), 3, null);
    }
}
