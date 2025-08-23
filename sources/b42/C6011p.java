package b42;

import a42.AbstractC0237g;
import a42.FlightsBagSizeAndWeightLimitSheetData;
import a42.FlightsMessageContentAdditionalInformation;
import a42.FlightsMessageContentCardContentData;
import a42.FlightsMessageContentRowData;
import a42.FlightsSheetMessageContent;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2738f2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import h42.FlightsInfoSiteErrorModel;
import i42.C33647g;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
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
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52076d;
import mp.FlightsClickStreamAnalyticsFragment;
import nd3.EnumC54971t;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p714wr.EGDSHeadingFragment;
import p723x0.C81225c;
import qr1.C62959d;
import rz2.C66903q;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import sb3.EnumC68180e;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import w32.C78811c;
import w32.JourneyPill;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import z32.C86765z0;
import za3.C87004d;

/* compiled from: BagSizeAndWeightInfoView.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a1\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\r\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a)\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a)\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001f\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001f\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 \u001a\u0017\u0010!\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b!\u0010\"\u001a5\u0010)\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010&\u001a\u00020%2\b\b\u0002\u0010(\u001a\u00020'H\u0007¢\u0006\u0004\b)\u0010*¨\u0006+"}, m122960d2 = {"", "tripType", "Landroidx/compose/material/f2;", "modalBottomSheetState", "Lcq1/j;", "bottomSheetDialogHelper", "La42/a;", "sheetData", "", "D", "(Ljava/lang/String;Landroidx/compose/material/f2;Lcq1/j;La42/a;Landroidx/compose/runtime/a;I)V", "La42/f;", "responseData", "G", "(Ljava/lang/String;La42/f;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "La42/g$a;", "errorData", "x", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;La42/g$a;Landroidx/compose/runtime/a;II)V", "La42/g$b;", "successData", "K", "(La42/g$b;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "La42/c;", "information", "p", "(La42/c;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "La42/d;", "cardData", "t", "(Ljava/lang/String;La42/d;Landroidx/compose/runtime/a;I)V", Defaults.ABLY_VERSION_PARAM, "(La42/d;Landroidx/compose/runtime/a;I)V", "La42/e;", "rowData", "Lmd3/a;", "headingStyle", "Landroidx/compose/ui/c$c;", "verticalAlignment", "z", "(Landroidx/compose/ui/Modifier;La42/e;Lmd3/a;Landroidx/compose/ui/c$c;Landroidx/compose/runtime/a;II)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: b42.p */
/* loaded from: classes19.dex */
public final class C6011p {

    /* compiled from: BagSizeAndWeightInfoView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.sizeAndWeight.presentation.BagSizeAndWeightInfoViewKt$BagsSizeAndWeightCard$1$1", m123675f = "BagSizeAndWeightInfoView.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: b42.p$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f31428d;

        /* renamed from: e */
        public final /* synthetic */ FlightsMessageContentCardContentData f31429e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f31430f;

        /* renamed from: g */
        public final /* synthetic */ String f31431g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FlightsMessageContentCardContentData flightsMessageContentCardContentData, InterfaceC74590v interfaceC74590v, String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f31429e = flightsMessageContentCardContentData;
            this.f31430f = interfaceC74590v;
            this.f31431g = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f31429e, this.f31430f, this.f31431g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f31428d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<FlightsClickStreamAnalyticsFragment> listM690b = this.f31429e.m690b();
            InterfaceC74590v interfaceC74590v = this.f31430f;
            String str = this.f31431g;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM690b, 10));
            Iterator<T> it = listM690b.iterator();
            while (it.hasNext()) {
                C78811c.m247481f(interfaceC74590v, (FlightsClickStreamAnalyticsFragment) it.next(), str);
                arrayList.add(Unit.f159932a);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BagSizeAndWeightInfoView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: b42.p$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ FlightsMessageContentCardContentData f31432d;

        public b(FlightsMessageContentCardContentData flightsMessageContentCardContentData) {
            this.f31432d = flightsMessageContentCardContentData;
        }

        /* renamed from: a */
        public final void m26796a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-620177118, i14, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.sizeAndWeight.presentation.BagsSizeAndWeightCard.<anonymous> (BagSizeAndWeightInfoView.kt:254)");
            }
            C6011p.m26791v(this.f31432d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m26796a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BagSizeAndWeightInfoView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: b42.p$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ FlightsMessageContentCardContentData f31433d;

        public c(FlightsMessageContentCardContentData flightsMessageContentCardContentData) {
            this.f31433d = flightsMessageContentCardContentData;
        }

        /* renamed from: a */
        public final void m26797a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-649881749, i14, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.sizeAndWeight.presentation.BagsSizeAndWeightCardContent.<anonymous>.<anonymous> (BagSizeAndWeightInfoView.kt:278)");
            }
            C6011p.m26795z(null, this.f31433d.getHeader(), new AbstractC52073a.c(EnumC52076d.f208149f, null, C33519j.INSTANCE.m99530f(), null, 10, null), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048a, (C62959d.f251130g << 3) | 3072 | (AbstractC52073a.c.f208127f << 6), 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m26797a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BagSizeAndWeightInfoView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: b42.p$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ FlightsMessageContentCardContentData f31434d;

        public d(FlightsMessageContentCardContentData flightsMessageContentCardContentData) {
            this.f31434d = flightsMessageContentCardContentData;
        }

        /* renamed from: a */
        public final void m26798a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-126104912, i14, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.sizeAndWeight.presentation.BagsSizeAndWeightCardContent.<anonymous>.<anonymous> (BagSizeAndWeightInfoView.kt:294)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48264T5(interfaceC3048a, C18518c.f60318b));
            FlightsMessageContentCardContentData flightsMessageContentCardContentData = this.f31434d;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a.mo12271u(-99120270);
            for (FlightsMessageContentRowData flightsMessageContentRowData : flightsMessageContentCardContentData.m689a()) {
                InterfaceC3070c.c cVarM12809l = InterfaceC3070c.INSTANCE.m12809l();
                C6011p.m26795z(C3519q2.m15206a(Modifier.INSTANCE, "BagsSizeAndWeightInfoRow"), flightsMessageContentRowData, new AbstractC52073a.b(EnumC52076d.f208149f, null, C33519j.INSTANCE.m99530f(), null, 10, null), cVarM12809l, interfaceC3048a, (C62959d.f251130g << 3) | 3078 | (AbstractC52073a.b.f208126f << 6), 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m26798a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BagSizeAndWeightInfoView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.sizeAndWeight.presentation.BagSizeAndWeightInfoViewKt$BagsSizeAndWeightFailure$1$1", m123675f = "BagSizeAndWeightInfoView.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: b42.p$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f31435d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC0237g.FlightsMessageContentFailureFragment f31436e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f31437f;

        /* renamed from: g */
        public final /* synthetic */ String f31438g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(AbstractC0237g.FlightsMessageContentFailureFragment flightsMessageContentFailureFragment, InterfaceC74590v interfaceC74590v, String str, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f31436e = flightsMessageContentFailureFragment;
            this.f31437f = interfaceC74590v;
            this.f31438g = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f31436e, this.f31437f, this.f31438g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f31435d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<FlightsClickStreamAnalyticsFragment> listM699a = this.f31436e.m699a();
            InterfaceC74590v interfaceC74590v = this.f31437f;
            String str = this.f31438g;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM699a, 10));
            Iterator<T> it = listM699a.iterator();
            while (it.hasNext()) {
                C78811c.m247481f(interfaceC74590v, (FlightsClickStreamAnalyticsFragment) it.next(), str);
                arrayList.add(Unit.f159932a);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BagSizeAndWeightInfoView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.sizeAndWeight.presentation.BagSizeAndWeightInfoViewKt$BagsSizeAndWeightSheet$1$1$1", m123675f = "BagSizeAndWeightInfoView.kt", m123676l = {75}, m123677m = "invokeSuspend")
    /* renamed from: b42.p$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f31439d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f31440e;

        /* renamed from: f */
        public final /* synthetic */ C20475j f31441f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C2738f2 c2738f2, C20475j c20475j, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f31440e = c2738f2;
            this.f31441f = c20475j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f31440e, this.f31441f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f31439d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f31440e;
                this.f31439d = 1;
                if (c2738f2.m10810j(this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            this.f31441f.m59708g();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BagSizeAndWeightInfoView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: b42.p$g */
    public static final class g implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f31442d;

        /* renamed from: e */
        public final /* synthetic */ FlightsBagSizeAndWeightLimitSheetData f31443e;

        public g(String str, FlightsBagSizeAndWeightLimitSheetData flightsBagSizeAndWeightLimitSheetData) {
            this.f31442d = str;
            this.f31443e = flightsBagSizeAndWeightLimitSheetData;
        }

        /* renamed from: a */
        public final void m26799a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(566842646, i14, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.sizeAndWeight.presentation.BagsSizeAndWeightSheet.<anonymous> (BagSizeAndWeightInfoView.kt:82)");
            }
            String str = this.f31442d;
            FlightsBagSizeAndWeightLimitSheetData flightsBagSizeAndWeightLimitSheetData = this.f31443e;
            C6011p.m26764G(str, flightsBagSizeAndWeightLimitSheetData != null ? flightsBagSizeAndWeightLimitSheetData.getContent() : null, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m26799a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BagSizeAndWeightInfoView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.sizeAndWeight.presentation.BagSizeAndWeightInfoViewKt$BagsSizeAndWeightSuccess$1$1", m123675f = "BagSizeAndWeightInfoView.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: b42.p$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f31444d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC0237g.FlightsMessageContentSuccessFragment f31445e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f31446f;

        /* renamed from: g */
        public final /* synthetic */ String f31447g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(AbstractC0237g.FlightsMessageContentSuccessFragment flightsMessageContentSuccessFragment, InterfaceC74590v interfaceC74590v, String str, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f31445e = flightsMessageContentSuccessFragment;
            this.f31446f = interfaceC74590v;
            this.f31447g = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f31445e, this.f31446f, this.f31447g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f31444d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<FlightsClickStreamAnalyticsFragment> listM699a = this.f31445e.m699a();
            InterfaceC74590v interfaceC74590v = this.f31446f;
            String str = this.f31447g;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM699a, 10));
            Iterator<T> it = listM699a.iterator();
            while (it.hasNext()) {
                C78811c.m247481f(interfaceC74590v, (FlightsClickStreamAnalyticsFragment) it.next(), str);
                arrayList.add(Unit.f159932a);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m26758A(FlightsMessageContentRowData flightsMessageContentRowData, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String headingAccessibility = flightsMessageContentRowData != null ? flightsMessageContentRowData.getHeadingAccessibility() : null;
        if (headingAccessibility == null) {
            headingAccessibility = "";
        }
        C77035t.m241632d0(semantics, headingAccessibility);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m26759B(FlightsMessageContentRowData flightsMessageContentRowData, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String secondaryTextAccessibility = flightsMessageContentRowData != null ? flightsMessageContentRowData.getSecondaryTextAccessibility() : null;
        if (secondaryTextAccessibility == null) {
            secondaryTextAccessibility = "";
        }
        C77035t.m241632d0(semantics, secondaryTextAccessibility);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m26760C(Modifier modifier, FlightsMessageContentRowData flightsMessageContentRowData, AbstractC52073a abstractC52073a, InterfaceC3070c.c cVar, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m26795z(modifier, flightsMessageContentRowData, abstractC52073a, cVar, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m26761D(@NotNull final String tripType, @NotNull final C2738f2 modalBottomSheetState, @NotNull final C20475j bottomSheetDialogHelper, final FlightsBagSizeAndWeightLimitSheetData flightsBagSizeAndWeightLimitSheetData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Object obj;
        boolean z14;
        FlightsBagSizeAndWeightLimitSheetData flightsBagSizeAndWeightLimitSheetData2;
        String str;
        EGDSHeadingFragment toolbarTitle;
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        Intrinsics.checkNotNullParameter(modalBottomSheetState, "modalBottomSheetState");
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(796465375);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(tripType) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(modalBottomSheetState) : interfaceC3048aMo12172C.mo12203Q(modalBottomSheetState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(bottomSheetDialogHelper) : interfaceC3048aMo12172C.mo12203Q(bottomSheetDialogHelper) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(flightsBagSizeAndWeightLimitSheetData) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str = tripType;
            flightsBagSizeAndWeightLimitSheetData2 = flightsBagSizeAndWeightLimitSheetData;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(796465375, i16, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.sizeAndWeight.presentation.BagsSizeAndWeightSheet (BagSizeAndWeightInfoView.kt:63)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Bags size and weight bottom sheet");
            String text = (flightsBagSizeAndWeightLimitSheetData == null || (toolbarTitle = flightsBagSizeAndWeightLimitSheetData.getToolbarTitle()) == null) ? null : toolbarTitle.getText();
            if (text == null) {
                text = "";
            }
            String str2 = text;
            EnumC54971t enumC54971t = EnumC54971t.f217476f;
            interfaceC3048aMo12172C.mo12271u(2118022514);
            boolean zMo12203Q = ((i16 & 112) == 32 || ((i16 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(modalBottomSheetState))) | interfaceC3048aMo12172C.mo12203Q(coroutineScope) | ((i16 & 896) == 256 || ((i16 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(bottomSheetDialogHelper))) | interfaceC3048aMo12172C.mo12203Q(flightsBagSizeAndWeightLimitSheetData) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i16 & 14) == 4);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                z14 = true;
                obj = new Function0() { // from class: b42.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C6011p.m26762E(coroutineScope, flightsBagSizeAndWeightLimitSheetData, modalBottomSheetState, bottomSheetDialogHelper, tracking, tripType);
                    }
                };
                flightsBagSizeAndWeightLimitSheetData2 = flightsBagSizeAndWeightLimitSheetData;
                str = tripType;
                interfaceC3048aMo12172C.mo12187I(obj);
            } else {
                flightsBagSizeAndWeightLimitSheetData2 = flightsBagSizeAndWeightLimitSheetData;
                z14 = true;
                obj = objMo12199O2;
                str = tripType;
            }
            interfaceC3048aMo12172C.mo12262r();
            C87004d.m273024e(new AbstractC7990d.f(str2, (Function0) obj, null, enumC54971t, null, null, false, C76975c.m241308e(566842646, z14, new g(str, flightsBagSizeAndWeightLimitSheetData2), interfaceC3048aMo12172C, 54), 52, null), modifierM15206a, modalBottomSheetState, true, true, false, null, interfaceC3048aMo12172C, AbstractC7990d.f.f41048q | 27696 | (C2738f2.f14586e << 6) | ((i16 << 3) & 896), 96);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final String str3 = str;
            final FlightsBagSizeAndWeightLimitSheetData flightsBagSizeAndWeightLimitSheetData3 = flightsBagSizeAndWeightLimitSheetData2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: b42.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C6011p.m26763F(str3, modalBottomSheetState, bottomSheetDialogHelper, flightsBagSizeAndWeightLimitSheetData3, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m26762E(InterfaceC84103o0 interfaceC84103o0, FlightsBagSizeAndWeightLimitSheetData flightsBagSizeAndWeightLimitSheetData, C2738f2 c2738f2, C20475j c20475j, InterfaceC74590v interfaceC74590v, String str) {
        List<FlightsClickStreamAnalyticsFragment> listM680b;
        C84086k.m264625d(interfaceC84103o0, null, null, new f(c2738f2, c20475j, null), 3, null);
        if (flightsBagSizeAndWeightLimitSheetData != null && (listM680b = flightsBagSizeAndWeightLimitSheetData.m680b()) != null) {
            List<FlightsClickStreamAnalyticsFragment> list = listM680b;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                C78811c.m247482g(interfaceC74590v, (FlightsClickStreamAnalyticsFragment) it.next(), str);
                arrayList.add(Unit.f159932a);
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m26763F(String str, C2738f2 c2738f2, C20475j c20475j, FlightsBagSizeAndWeightLimitSheetData flightsBagSizeAndWeightLimitSheetData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m26761D(str, c2738f2, c20475j, flightsBagSizeAndWeightLimitSheetData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m26764G(@NotNull String str, final FlightsSheetMessageContent flightsSheetMessageContent, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        int i16;
        InterfaceC53449i1 interfaceC53449i1;
        Object obj;
        int i17;
        final String tripType = str;
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1732131803);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(tripType) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(flightsSheetMessageContent) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1732131803, i15, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.sizeAndWeight.presentation.BagsSizeAndWeightSheetContent (BagSizeAndWeightInfoView.kt:97)");
            }
            if (flightsSheetMessageContent != null) {
                Object[] objArr = new Object[0];
                interfaceC3048aMo12172C.mo12271u(2104478663);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = new Function0() { // from class: b42.l
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C6011p.m26766I();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048aMo12172C, 3072, 6);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i18 = C18518c.f60318b;
                Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7350m(companion2, 0.0f, c18518c.m48216N5(interfaceC3048aMo12172C, i18), 1, null), 0.0f, 1, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
                InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                C2044s c2044s = C2044s.f10280a;
                interfaceC3048aMo12172C.mo12271u(706183036);
                if (flightsSheetMessageContent.m698b().isEmpty()) {
                    i16 = i15;
                    interfaceC53449i1 = interfaceC53449i12;
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    obj = null;
                    i17 = 2;
                } else {
                    List<JourneyPill> listM698b = flightsSheetMessageContent.m698b();
                    int iIntValue = ((Number) interfaceC53449i12.getValue()).intValue();
                    Modifier modifierM7352o = C1998d1.m7352o(companion2, 0.0f, 0.0f, 0.0f, c18518c.m48216N5(interfaceC3048aMo12172C, i18), 7, null);
                    interfaceC3048aMo12172C.mo12271u(706196321);
                    boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53449i12);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: b42.m
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return C6011p.m26767J(interfaceC53449i12, ((Integer) obj2).intValue());
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    i16 = i15;
                    interfaceC53449i1 = interfaceC53449i12;
                    obj = null;
                    i17 = 2;
                    C86765z0.m272335S(listM698b, tripType, modifierM7352o, iIntValue, (Function1) objMo12199O2, interfaceC3048aMo12172C, (i15 << 3) & 112, 0);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                }
                interfaceC3048aMo12172C.mo12262r();
                AbstractC0237g abstractC0237g = flightsSheetMessageContent.m697a().get(((Number) interfaceC53449i1.getValue()).intValue());
                if (abstractC0237g instanceof AbstractC0237g.FlightsMessageContentFailureFragment) {
                    interfaceC3048aMo12172C.mo12271u(417485011);
                    tripType = str;
                    m26793x(C3519q2.m15206a(companion2, "BagsSizeAndWeightFailure"), tripType, (AbstractC0237g.FlightsMessageContentFailureFragment) abstractC0237g, interfaceC3048aMo12172C, ((i16 << 3) & 112) | 6, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    if (!(abstractC0237g instanceof AbstractC0237g.FlightsMessageContentSuccessFragment)) {
                        interfaceC3048aMo12172C.mo12271u(706200412);
                        interfaceC3048aMo12172C.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048aMo12172C.mo12271u(417798700);
                    tripType = str;
                    m26768K((AbstractC0237g.FlightsMessageContentSuccessFragment) abstractC0237g, tripType, C1998d1.m7350m(companion2, c18518c.m48216N5(interfaceC3048aMo12172C, i18), 0.0f, i17, obj), interfaceC3048aMo12172C, (i16 << 3) & 112, 0);
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: b42.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C6011p.m26765H(tripType, flightsSheetMessageContent, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m26765H(String str, FlightsSheetMessageContent flightsSheetMessageContent, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m26764G(str, flightsSheetMessageContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final InterfaceC53449i1 m26766I() {
        return C53513x2.m167685f(0, null, 2, null);
    }

    /* renamed from: J */
    public static final Unit m26767J(InterfaceC53449i1 interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01e8 A[LOOP:0: B:80:0x01e2->B:82:0x01e8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0212 A[LOOP:1: B:84:0x020c->B:86:0x0212, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x024b  */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m26768K(@org.jetbrains.annotations.NotNull final a42.AbstractC0237g.FlightsMessageContentSuccessFragment r24, @org.jetbrains.annotations.NotNull final java.lang.String r25, androidx.compose.p019ui.Modifier r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 782
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b42.C6011p.m26768K(a42.g$b, java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: L */
    public static final Unit m26769L(AbstractC0237g.FlightsMessageContentSuccessFragment flightsMessageContentSuccessFragment, String str, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m26768K(flightsMessageContentSuccessFragment, str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m26785p(final FlightsMessageContentAdditionalInformation flightsMessageContentAdditionalInformation, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-851129421);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(flightsMessageContentAdditionalInformation) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-851129421, i15, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.sizeAndWeight.presentation.AdditionalInformation (BagSizeAndWeightInfoView.kt:212)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "AdditionalInformation");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String heading = flightsMessageContentAdditionalInformation.getHeading();
            AbstractC52077e.j jVar = AbstractC52077e.j.f208243b;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-1103584638);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(flightsMessageContentAdditionalInformation);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: b42.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C6011p.m26786q(flightsMessageContentAdditionalInformation, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18400a1.m45686b(heading, jVar, C1998d1.m7352o(C77028m.m241498f(companion2, false, (Function1) objMo12199O, 1, null), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), null, false, null, null, 0, interfaceC3048aMo12172C, AbstractC52077e.j.f208252k << 3, 248);
            interfaceC3048aMo12172C.mo12271u(-1103579500);
            for (final String str : flightsMessageContentAdditionalInformation.m688b()) {
                AbstractC52077e.t tVar = AbstractC52077e.t.f208340b;
                Modifier.Companion companion3 = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(948189991);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(str);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: b42.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C6011p.m26787r(str, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18400a1.m45686b(str, tVar, C77028m.m241498f(companion3, false, (Function1) objMo12199O2, 1, null), null, false, null, null, 0, interfaceC3048aMo12172C, AbstractC52077e.t.f208349k << 3, 248);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: b42.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C6011p.m26788s(flightsMessageContentAdditionalInformation, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m26786q(FlightsMessageContentAdditionalInformation flightsMessageContentAdditionalInformation, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, flightsMessageContentAdditionalInformation.getHeading());
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m26787r(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m26788s(FlightsMessageContentAdditionalInformation flightsMessageContentAdditionalInformation, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m26785p(flightsMessageContentAdditionalInformation, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m26789t(@NotNull final String tripType, @NotNull final FlightsMessageContentCardContentData cardData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1867631391);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(tripType) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(cardData) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1867631391, i15, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.sizeAndWeight.presentation.BagsSizeAndWeightCard (BagSizeAndWeightInfoView.kt:240)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Boolean bool = Boolean.TRUE;
            interfaceC3048aMo12172C.mo12271u(-1365336697);
            boolean zMo12203Q = ((i15 & 14) == 4) | interfaceC3048aMo12172C.mo12203Q(cardData) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(cardData, tracking, tripType, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(bool, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-620177118, true, new b(cardData), interfaceC3048aMo12172C, 54), 2, null), null, null, null, EnumC68178c.f272728e, true, false, false, 78, null), C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i | 48, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: b42.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C6011p.m26790u(tripType, cardData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m26790u(String str, FlightsMessageContentCardContentData flightsMessageContentCardContentData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m26789t(str, flightsMessageContentCardContentData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m26791v(@NotNull final FlightsMessageContentCardContentData cardData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-378854493);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(cardData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-378854493, i15, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.sizeAndWeight.presentation.BagsSizeAndWeightCardContent (BagSizeAndWeightInfoView.kt:266)");
            }
            EnumC68180e enumC68180e = cardData.m689a().isEmpty() ? EnumC68180e.f272738d : EnumC68180e.f272741g;
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            EGDSCardContent eGDSCardContent = new EGDSCardContent(true, enumC68180e, C76975c.m241308e(-649881749, true, new c(cardData), interfaceC3048aMo12172C, 54));
            int i16 = EGDSCardContent.f272734d;
            C18436j.m46011a(eGDSCardContent, null, interfaceC3048aMo12172C, i16, 2);
            interfaceC3048aMo12172C.mo12271u(1861139259);
            if (!cardData.m689a().isEmpty()) {
                C18436j.m46011a(new EGDSCardContent(true, null, C76975c.m241308e(-126104912, true, new d(cardData), interfaceC3048aMo12172C, 54), 2, null), null, interfaceC3048aMo12172C, i16, 2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: b42.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C6011p.m26792w(cardData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m26792w(FlightsMessageContentCardContentData flightsMessageContentCardContentData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m26791v(flightsMessageContentCardContentData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m26793x(Modifier modifier, @NotNull final String tripType, @NotNull final AbstractC0237g.FlightsMessageContentFailureFragment errorData, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        Intrinsics.checkNotNullParameter(errorData, "errorData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1648832905);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(tripType) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(errorData) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1648832905, i16, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.sizeAndWeight.presentation.BagsSizeAndWeightFailure (BagSizeAndWeightInfoView.kt:143)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Boolean bool = Boolean.TRUE;
            interfaceC3048aMo12172C.mo12271u(1627039267);
            boolean zMo12203Q = ((i16 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(errorData) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new e(errorData, tracking, tripType, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(bool, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            Iterator<T> it = errorData.m700b().iterator();
            while (it.hasNext()) {
                C33647g.m99812g((FlightsInfoSiteErrorModel) it.next(), C2043r1.m7571f(modifier3, 0.0f, 1, null), null, InterfaceC3070c.INSTANCE.m12810m(), null, null, interfaceC3048aMo12172C, 3072, 52);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: b42.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C6011p.m26794y(modifier3, tripType, errorData, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m26794y(Modifier modifier, String str, AbstractC0237g.FlightsMessageContentFailureFragment flightsMessageContentFailureFragment, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m26793x(modifier, str, flightsMessageContentFailureFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:156:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0213  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m26795z(androidx.compose.p019ui.Modifier r27, final a42.FlightsMessageContentRowData r28, @org.jetbrains.annotations.NotNull final md3.AbstractC52073a r29, androidx.compose.p019ui.InterfaceC3070c.c r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 876
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b42.C6011p.m26795z(androidx.compose.ui.Modifier, a42.e, md3.a, androidx.compose.ui.c$c, androidx.compose.runtime.a, int, int):void");
    }
}
