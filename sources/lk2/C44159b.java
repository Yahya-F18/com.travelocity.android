package lk2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import du3.C23268a;
import e52.C24064h;
import h52.FareCardPaddingConfig;
import h52.FlightsDetailsAndFaresContentData;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import p714wr.DnfTriggerClientAction;
import p714wr.FlightsDetailsAndFaresPresentation;
import q52.C61979a;
import s72.C68042r;
import tz2.InterfaceC74590v;
import xv3.InterfaceC84103o0;

/* compiled from: PackagesFlightDetailsContainer.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aS\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lwr/k6;", "data", "Le52/h;", "actionHandler", "Landroidx/compose/ui/Modifier;", "modifier", "Lh52/e;", "flightsDetailsAndFaresContentData", "Lh52/d;", "fareCardPaddingConfig", "Lkotlin/Function0;", "", "footerOnClick", "b", "(Lwr/k6;Le52/h;Landroidx/compose/ui/Modifier;Lh52/e;Lh52/d;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "packages_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lk2.b */
/* loaded from: classes2.dex */
public final class C44159b {

    /* compiled from: PackagesFlightDetailsContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.packages.udp.flightsProductCard.changeFare.PackagesFlightDetailsContainerKt$PackagesFlightDetailsContainer$1$1", m123675f = "PackagesFlightDetailsContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: lk2.b$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f177055d;

        /* renamed from: e */
        public final /* synthetic */ FlightsDetailsAndFaresPresentation f177056e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f177057f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f177056e = flightsDetailsAndFaresPresentation;
            this.f177057f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f177056e, this.f177057f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f177055d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<DnfTriggerClientAction.AnalyticsList> listM193303a = C61979a.m193303a(this.f177056e.getTrigger());
            if (listM193303a != null) {
                InterfaceC74590v interfaceC74590v = this.f177057f;
                Iterator<T> it = listM193303a.iterator();
                while (it.hasNext()) {
                    C68042r.m213549l(interfaceC74590v, ((DnfTriggerClientAction.AnalyticsList) it.next()).getClientSideIncludeUisPrimeMessage().getClientSideAnalytics());
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0113  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m138995b(@org.jetbrains.annotations.NotNull final p714wr.FlightsDetailsAndFaresPresentation r32, @org.jetbrains.annotations.NotNull final e52.C24064h r33, androidx.compose.p019ui.Modifier r34, h52.FlightsDetailsAndFaresContentData r35, h52.FareCardPaddingConfig r36, kotlin.jvm.functions.Function0<kotlin.Unit> r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39, final int r40) {
        /*
            Method dump skipped, instructions count: 873
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lk2.C44159b.m138995b(wr.k6, e52.h, androidx.compose.ui.Modifier, h52.e, h52.d, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m138996c(FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation, C24064h c24064h, Modifier modifier, FlightsDetailsAndFaresContentData flightsDetailsAndFaresContentData, FareCardPaddingConfig fareCardPaddingConfig, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m138995b(flightsDetailsAndFaresPresentation, c24064h, modifier, flightsDetailsAndFaresContentData, fareCardPaddingConfig, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
