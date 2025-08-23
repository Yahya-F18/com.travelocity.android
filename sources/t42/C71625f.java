package t42;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import c32.EnumC7468c;
import com.apollographql.apollo.exception.ApolloHttpException;
import com.expedia.bookings.utils.Constants;
import du3.C23268a;
import e52.C24064h;
import h42.FlightsInfoSiteErrorModel;
import i42.C33648h;
import java.io.IOException;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p662v4.C77246a;
import p760y0.SnapshotStateMap;
import q42.C61942e;
import q42.FlightInfoSitePriceSummaryInputParams;
import rz2.C66903q;
import s42.C67910d;
import t42.AbstractC71644y;
import tj0.ComponentContentReady;
import tj0.ComponentFailed;
import tj0.ComponentStart;
import tj0.InterfaceC72640c0;
import tz2.InterfaceC74575g;
import uz2.InterfaceC76873n;
import x42.AbstractC81561a;
import xv3.InterfaceC84103o0;

/* compiled from: FlightPriceSummaryWrapper.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u009a\u0001\u0010\u0017\u001a\u00020\u00112\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072%\b\u0002\u0010\u0012\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\f2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00132\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00110\fH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0084\u0001\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u0005\u001a\u00020\u00042#\u0010\u0012\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\f2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00110\fH\u0003¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lq42/b;", "flightInfoSitePriceSummaryInputParams", "Le52/h;", "flightsActionHandler", "Ly0/x;", "", "", "priceSummaryPresentationDialogState", "priceSummaryPresentationDialogId", "tripType", "Lkotlin/Function1;", "Lh42/c;", "Lkotlin/ParameterName;", "name", "flightInfoSiteErrorModel", "", "errorCallback", "Law3/s0;", "refreshFlow", "Lx42/a;", "viewState", "e", "(Landroidx/compose/ui/Modifier;Lq42/b;Le52/h;Ly0/x;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Law3/s0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lt42/z;", "priceSummaryViewModel", "i", "(Lt42/z;Landroidx/compose/ui/Modifier;Lq42/b;Ljava/lang/String;Ly0/x;Le52/h;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: t42.f */
/* loaded from: classes19.dex */
public final class C71625f {

    /* compiled from: FlightPriceSummaryWrapper.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.priceSummary.presentation.FlightPriceSummaryWrapperKt$FlightPriceSummaryWrapper$2$1", m123675f = "FlightPriceSummaryWrapper.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: t42.f$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f287061d;

        /* renamed from: e */
        public final /* synthetic */ FlightInfoSitePriceSummaryInputParams f287062e;

        /* renamed from: f */
        public final /* synthetic */ C71645z f287063f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FlightInfoSitePriceSummaryInputParams flightInfoSitePriceSummaryInputParams, C71645z c71645z, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f287062e = flightInfoSitePriceSummaryInputParams;
            this.f287063f = c71645z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f287062e, this.f287063f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f287061d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            FlightInfoSitePriceSummaryInputParams flightInfoSitePriceSummaryInputParams = this.f287062e;
            if (flightInfoSitePriceSummaryInputParams != null) {
                this.f287063f.m223586v3(flightInfoSitePriceSummaryInputParams);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010c  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m223517e(androidx.compose.p019ui.Modifier r23, @org.jetbrains.annotations.NotNull final q42.FlightInfoSitePriceSummaryInputParams r24, @org.jetbrains.annotations.NotNull final e52.C24064h r25, @org.jetbrains.annotations.NotNull final p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r26, @org.jetbrains.annotations.NotNull final java.lang.String r27, @org.jetbrains.annotations.NotNull final java.lang.String r28, kotlin.jvm.functions.Function1<? super h42.FlightsInfoSiteErrorModel, kotlin.Unit> r29, aw3.InterfaceC5625s0<q42.FlightInfoSitePriceSummaryInputParams> r30, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super x42.AbstractC81561a, kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 747
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t42.C71625f.m223517e(androidx.compose.ui.Modifier, q42.b, e52.h, y0.x, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, aw3.s0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m223518f(FlightsInfoSiteErrorModel flightsInfoSiteErrorModel) {
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final C71645z m223519g(InterfaceC76873n interfaceC76873n, InterfaceC74575g interfaceC74575g, FlightInfoSitePriceSummaryInputParams flightInfoSitePriceSummaryInputParams, String str) {
        C71645z c71645z = new C71645z(new C67910d(new C61942e(interfaceC76873n, interfaceC74575g)));
        c71645z.m223585u3(flightInfoSitePriceSummaryInputParams, str);
        return c71645z;
    }

    /* renamed from: h */
    public static final Unit m223520h(Modifier modifier, FlightInfoSitePriceSummaryInputParams flightInfoSitePriceSummaryInputParams, C24064h c24064h, SnapshotStateMap snapshotStateMap, String str, String str2, Function1 function1, InterfaceC5625s0 interfaceC5625s0, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m223517e(modifier, flightInfoSitePriceSummaryInputParams, c24064h, snapshotStateMap, str, str2, function1, interfaceC5625s0, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m223521i(final C71645z c71645z, final Modifier modifier, FlightInfoSitePriceSummaryInputParams flightInfoSitePriceSummaryInputParams, final String str, final SnapshotStateMap<String, Boolean> snapshotStateMap, final C24064h c24064h, final Function1<? super FlightsInfoSiteErrorModel, Unit> function1, final Function1<? super AbstractC81561a, Unit> function12, InterfaceC3048a interfaceC3048a, final int i14) {
        C71645z c71645z2;
        int i15;
        FlightInfoSitePriceSummaryInputParams flightInfoSitePriceSummaryInputParams2;
        String str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-72564099);
        if ((i14 & 6) == 0) {
            c71645z2 = c71645z;
            i15 = (interfaceC3048aMo12172C.mo12203Q(c71645z2) ? 4 : 2) | i14;
        } else {
            c71645z2 = c71645z;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            flightInfoSitePriceSummaryInputParams2 = flightInfoSitePriceSummaryInputParams;
            i15 |= interfaceC3048aMo12172C.mo12203Q(flightInfoSitePriceSummaryInputParams2) ? 256 : 128;
        } else {
            flightInfoSitePriceSummaryInputParams2 = flightInfoSitePriceSummaryInputParams;
        }
        if ((i14 & 3072) == 0) {
            str2 = str;
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 2048 : 1024;
        } else {
            str2 = str;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(snapshotStateMap) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c24064h) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 8388608 : 4194304;
        }
        if ((4793491 & i15) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-72564099, i15, -1, "com.eg.shareduicomponents.flights.flightInfoSite.priceSummary.presentation.FlightsInfoSitePriceSummary (FlightPriceSummaryWrapper.kt:88)");
            }
            InterfaceC72640c0 interfaceC72640c0 = (InterfaceC72640c0) interfaceC3048aMo12172C.mo12231e(C66903q.m209718Q());
            InterfaceC53426d3 interfaceC53426d3M242494b = C77246a.m242494b(c71645z2.m223584t3(), AbstractC71644y.b.f287154a, null, null, null, interfaceC3048aMo12172C, 48, 14);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            EnumC7468c enumC7468c = EnumC7468c.f38594g;
            String rawValue = enumC7468c.getRawValue();
            EnumC7468c enumC7468c2 = EnumC7468c.f38596i;
            interfaceC72640c0.trackEvent(new ComponentStart(enumC7468c2.getRawValue(), rawValue, null, 4, null));
            AbstractC71644y abstractC71644y = (AbstractC71644y) interfaceC53426d3M242494b.getValue();
            if (abstractC71644y instanceof AbstractC71644y.c) {
                interfaceC3048aMo12172C.mo12271u(-115486085);
                C71643x.m223565x(null, flightInfoSitePriceSummaryInputParams2.getCurrentStep(), interfaceC3048aMo12172C, 0, 1);
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC71644y instanceof AbstractC71644y.Success) {
                interfaceC3048aMo12172C.mo12271u(-115283717);
                AbstractC71644y.Success success = (AbstractC71644y.Success) abstractC71644y;
                C71643x.m223562u(success.getPriceSummaryData().getPriceSummaryFooterModel(), success.getPriceSummaryData().getPriceSummaryFooterStackedModel(), success.getPriceSummaryData().getPricePresentationData(), c24064h, c71645z, snapshotStateMap, str2, flightInfoSitePriceSummaryInputParams2.getCurrentStep(), interfaceC3048aMo12172C, ((i15 >> 6) & 7168) | ((i15 << 12) & 57344) | ((i15 << 3) & 458752) | ((i15 << 9) & 3670016));
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC72640c0.trackEvent(new ComponentContentReady(enumC7468c2.getRawValue(), enumC7468c.getRawValue(), null, 4, null));
                function12.invoke(new AbstractC81561a.FlightsKeyComponentsLoaded(enumC7468c, success.getPriceSummaryData().getSupplyOverhead()));
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC71644y instanceof AbstractC71644y.Error) {
                interfaceC3048aMo12172C.mo12271u(-113872597);
                AbstractC71644y.Error error = (AbstractC71644y.Error) abstractC71644y;
                if ((error.getThrowable() instanceof ApolloHttpException) || (error.getThrowable() instanceof IOException)) {
                    Throwable throwable = error.getThrowable();
                    Resources resources = ((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources();
                    Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                    function1.invoke(C33648h.m99826b(throwable, resources, null, 2, null));
                } else {
                    function1.invoke(null);
                }
                interfaceC72640c0.trackEvent(new ComponentFailed(enumC7468c2.getRawValue(), enumC7468c.getRawValue(), 0, error.getThrowable(), null, 20, null));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(abstractC71644y instanceof AbstractC71644y.b)) {
                    interfaceC3048aMo12172C.mo12271u(689011111);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(-113086003);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final FlightInfoSitePriceSummaryInputParams flightInfoSitePriceSummaryInputParams3 = flightInfoSitePriceSummaryInputParams2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: t42.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C71625f.m223522j(c71645z, modifier, flightInfoSitePriceSummaryInputParams3, str, snapshotStateMap, c24064h, function1, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m223522j(C71645z c71645z, Modifier modifier, FlightInfoSitePriceSummaryInputParams flightInfoSitePriceSummaryInputParams, String str, SnapshotStateMap snapshotStateMap, C24064h c24064h, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m223521i(c71645z, modifier, flightInfoSitePriceSummaryInputParams, str, snapshotStateMap, c24064h, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
