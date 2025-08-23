package a52;

import a52.C0263j;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expediagroup.egds.tokens.C18518c;
import defpackage.AbstractC21025d0;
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
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import tz2.InterfaceC74590v;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsBadgePlacard.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a7\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a!\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0016²\u0006\u000e\u0010\u0015\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"La52/k;", "model", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Ld0;", "", "onAction", "m", "(La52/k;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "La52/a;", "card", "Lkotlin/Function0;", "onMoreInfoClicked", "h", "(La52/a;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "", GrowthMobileProviderImpl.MESSAGE, "j", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "", "showDialog", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: a52.j */
/* loaded from: classes19.dex */
public final class C0263j {

    /* compiled from: FlightsBadgePlacard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: a52.j$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ BadgePlacard f1231d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f1232e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC21025d0, Unit> f1233f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f1234g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(BadgePlacard badgePlacard, InterfaceC74590v interfaceC74590v, Function1<? super AbstractC21025d0, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f1231d = badgePlacard;
            this.f1232e = interfaceC74590v;
            this.f1233f = function1;
            this.f1234g = interfaceC53449i1;
        }

        /* renamed from: h */
        public static final Unit m751h(BadgePlacard badgePlacard, Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v) {
            C0263j.m745r(interfaceC53449i1, true);
            Pair<String, String> pairM726d = badgePlacard.m726d();
            if (pairM726d != null) {
                InterfaceC74590v.a.m234672f(interfaceC74590v, pairM726d.m122970e(), pairM726d.m122971f(), null, null, 12, null);
            }
            function1.invoke(AbstractC21025d0.b.f72536a);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m752g(InterfaceC2006f1 unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(187246455, i14, -1, "com.eg.shareduicomponents.flights.flightsinfosite.placard.FlightsBadgePlacard.<anonymous>.<anonymous> (FlightsBadgePlacard.kt:60)");
            }
            BadgePlacard badgePlacard = this.f1231d;
            Modifier modifierM7348k = C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48136D5(interfaceC3048a, C18518c.f60318b));
            interfaceC3048a.mo12271u(510762236);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f1231d) | interfaceC3048a.mo12203Q(this.f1232e) | interfaceC3048a.mo12268t(this.f1233f);
            final BadgePlacard badgePlacard2 = this.f1231d;
            final Function1<AbstractC21025d0, Unit> function1 = this.f1233f;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f1234g;
            final InterfaceC74590v interfaceC74590v = this.f1232e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: a52.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C0263j.a.m751h(badgePlacard2, function1, interfaceC53449i1, interfaceC74590v);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C0263j.m735h(badgePlacard, modifierM7348k, (Function0) objMo12199O, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m752g(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsBadgePlacard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightsinfosite.placard.FlightsBadgePlacardKt$FlightsBadgePlacard$onDismiss$1", m123675f = "FlightsBadgePlacard.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: a52.j$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f1235d;

        /* renamed from: e */
        public final /* synthetic */ Pair<String, String> f1236e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC21025d0, Unit> f1237f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f1238g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f1239h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Pair<String, String> pair, Function1<? super AbstractC21025d0, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC74590v interfaceC74590v, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f1236e = pair;
            this.f1237f = function1;
            this.f1238g = interfaceC53449i1;
            this.f1239h = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f1236e, this.f1237f, this.f1238g, this.f1239h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f1235d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C0263j.m745r(this.f1238g, false);
            Pair<String, String> pair = this.f1236e;
            if (pair != null) {
                InterfaceC74590v.a.m234672f(this.f1239h, pair.m122970e(), pair.m122971f(), null, null, 12, null);
            }
            this.f1237f.invoke(AbstractC21025d0.a.f72530a);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m735h(a52.BadgePlacard r23, androidx.compose.p019ui.Modifier r24, final kotlin.jvm.functions.Function0<kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 514
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a52.C0263j.m735h(a52.a, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m736i(BadgePlacard badgePlacard, Modifier modifier, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m735h(badgePlacard, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m737j(final java.lang.String r19, androidx.compose.p019ui.Modifier r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a52.C0263j.m737j(java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m738k(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m739l(String str, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m737j(str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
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
    /* JADX WARN: Removed duplicated region for block: B:62:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01fe  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m740m(@org.jetbrains.annotations.NotNull final a52.FlightsBadgePlacardModel r24, androidx.compose.p019ui.Modifier r25, kotlin.jvm.functions.Function1<? super defpackage.AbstractC21025d0, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 523
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a52.C0263j.m740m(a52.k, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m741n(AbstractC21025d0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m742o(MoreInfoSheet moreInfoSheet, InterfaceC84103o0 interfaceC84103o0, Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v) {
        m747t(interfaceC84103o0, function1, interfaceC53449i1, interfaceC74590v, moreInfoSheet.m26265b());
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m743p(FlightsBadgePlacardModel flightsBadgePlacardModel, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m740m(flightsBadgePlacardModel, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final boolean m744q(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: r */
    public static final void m745r(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: s */
    public static final Unit m746s(BadgePlacard badgePlacard, Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v) {
        m745r(interfaceC53449i1, true);
        Pair<String, String> pairM726d = badgePlacard.m726d();
        if (pairM726d != null) {
            InterfaceC74590v.a.m234672f(interfaceC74590v, pairM726d.m122970e(), pairM726d.m122971f(), null, null, 12, null);
        }
        function1.invoke(AbstractC21025d0.b.f72536a);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m747t(InterfaceC84103o0 interfaceC84103o0, Function1<? super AbstractC21025d0, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC74590v interfaceC74590v, Pair<String, String> pair) {
        C84086k.m264625d(interfaceC84103o0, null, null, new b(pair, function1, interfaceC53449i1, interfaceC74590v, null), 3, null);
    }
}
