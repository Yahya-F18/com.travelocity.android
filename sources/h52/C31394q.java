package h52;

import android.content.res.Resources;
import androidx.compose.animation.C1811f;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.material.C2821u2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.google.android.gms.common.ConnectionResult;
import du3.C23268a;
import e52.C24064h;
import ge.EgdsBasicTab;
import ge.EgdsBasicTabs;
import ge.EgdsTextWrapper;
import h52.C31394q;
import j52.C36158b;
import java.util.Iterator;
import java.util.List;
import kd3.EGDSTab;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C76914j;
import kotlin.C76969y1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p307i2.C33519j;
import p415lq.ClientActionFragment;
import p415lq.TextWrapper;
import p52.C59496d;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p714wr.DnfTriggerClientAction;
import p714wr.FlightsDetailsAndFaresContent;
import p714wr.FlightsDetailsAndFaresFooter;
import p714wr.FlightsDetailsAndFaresPresentation;
import p760y0.SnapshotStateMap;
import q52.C61979a;
import qq1.C62927i0;
import rz2.C66903q;
import s72.C68042r;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vq1.C78233p;
import w12.EnumC78671a;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsDetailsAndFaresPresentation.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u001ay\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u000f\u0010\u0017\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001aÁ\u0001\u0010#\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u001a\u001a\u00020\u00192\"\u0010\u001d\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u00062\u0018\u0010!\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00140\u001f2\u001a\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00140\u001f2\u0006\u0010\u0013\u001a\u00020\u0006H\u0003¢\u0006\u0004\b#\u0010$\u001aE\u0010)\u001a\u00020\u00142\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u000f2\b\b\u0002\u0010\t\u001a\u00020\b2\u001a\u0010(\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00140\u001fH\u0003¢\u0006\u0004\b)\u0010*¨\u0006-²\u0006\u000e\u0010+\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010,\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lh52/h;", "data", "Le52/h;", "actionHandler", "Ly0/x;", "", "", "dialogState", "Landroidx/compose/ui/Modifier;", "modifier", "Lh52/e;", "flightsDetailsAndFaresContentData", "Lh52/d;", "fareCardPaddingConfig", "useDynamicDialogId", "", "initialPageIndex", "Lh52/a;", "actions", "shouldHighlightFare", "", "k", "(Lh52/h;Le52/h;Ly0/x;Landroidx/compose/ui/Modifier;Lh52/e;Lh52/d;ZILh52/a;ZLandroidx/compose/runtime/a;II)V", PhoneLaunchActivity.TAG, "(Landroidx/compose/runtime/a;I)V", "Landroidx/compose/foundation/ScrollState;", "scrollState", "Lkotlin/Function3;", "Llq/j;", "onToggleStatusChanged", "isVerticalScroll", "Lkotlin/Function2;", "", "setScrollTo", "onCodeShareOfferSelection", "n", "(Lh52/h;Le52/h;Ly0/x;Landroidx/compose/foundation/ScrollState;Lkotlin/jvm/functions/Function3;Lh52/e;Lh52/d;IZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/runtime/a;II)V", "Lge/d1;", "egdsBasicTabs", "selectedTab", "onTabSelection", "h", "(Lge/d1;ILandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "scrolled", "lastScrollValue", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: h52.q */
/* loaded from: classes19.dex */
public final class C31394q {

    /* compiled from: FlightsDetailsAndFaresPresentation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: h52.q$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ FlightsDetailsAndFaresData f117623d;

        /* renamed from: e */
        public final /* synthetic */ boolean f117624e;

        /* renamed from: f */
        public final /* synthetic */ Ref.BooleanRef f117625f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f117626g;

        /* renamed from: h */
        public final /* synthetic */ Ref.FloatRef f117627h;

        /* renamed from: i */
        public final /* synthetic */ String f117628i;

        /* renamed from: j */
        public final /* synthetic */ List<FlightsDetailsAndFaresContent.Section> f117629j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC74590v f117630k;

        /* renamed from: l */
        public final /* synthetic */ Modifier f117631l;

        /* renamed from: m */
        public final /* synthetic */ C24064h f117632m;

        /* renamed from: n */
        public final /* synthetic */ SnapshotStateMap<String, Boolean> f117633n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC31367a f117634o;

        /* renamed from: p */
        public final /* synthetic */ FlightsDetailsAndFaresContentData f117635p;

        /* renamed from: q */
        public final /* synthetic */ FareCardPaddingConfig f117636q;

        /* renamed from: r */
        public final /* synthetic */ int f117637r;

        /* renamed from: s */
        public final /* synthetic */ boolean f117638s;

        /* compiled from: FlightsDetailsAndFaresPresentation.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: h52.q$a$a, reason: collision with other inner class name */
        public static final class C89743a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ boolean f117639d;

            /* renamed from: e */
            public final /* synthetic */ Ref.BooleanRef f117640e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53426d3<EnumC31403z> f117641f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC84103o0 f117642g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f117643h;

            /* renamed from: i */
            public final /* synthetic */ ScrollState f117644i;

            /* renamed from: j */
            public final /* synthetic */ Ref.FloatRef f117645j;

            /* renamed from: k */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f117646k;

            /* renamed from: l */
            public final /* synthetic */ String f117647l;

            /* renamed from: m */
            public final /* synthetic */ List<FlightsDetailsAndFaresContent.Section> f117648m;

            /* renamed from: n */
            public final /* synthetic */ InterfaceC74590v f117649n;

            /* compiled from: FlightsDetailsAndFaresPresentation.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.FlightsDetailsAndFaresPresentationKt$FlightsDetailsAndFaresPresentation$1$1$1", m123675f = "FlightsDetailsAndFaresPresentation.kt", m123676l = {}, m123677m = "invokeSuspend")
            /* renamed from: h52.q$a$a$a, reason: collision with other inner class name */
            public static final class C89744a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f117650d;

                /* renamed from: e */
                public final /* synthetic */ Ref.BooleanRef f117651e;

                /* renamed from: f */
                public final /* synthetic */ InterfaceC84103o0 f117652f;

                /* renamed from: g */
                public final /* synthetic */ InterfaceC53449i1<Boolean> f117653g;

                /* renamed from: h */
                public final /* synthetic */ ScrollState f117654h;

                /* renamed from: i */
                public final /* synthetic */ Ref.FloatRef f117655i;

                /* renamed from: j */
                public final /* synthetic */ InterfaceC53449i1<Boolean> f117656j;

                /* compiled from: FlightsDetailsAndFaresPresentation.kt */
                @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
                @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.FlightsDetailsAndFaresPresentationKt$FlightsDetailsAndFaresPresentation$1$1$1$1", m123675f = "FlightsDetailsAndFaresPresentation.kt", m123676l = {145}, m123677m = "invokeSuspend")
                /* renamed from: h52.q$a$a$a$a, reason: collision with other inner class name */
                public static final class C89745a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                    /* renamed from: d */
                    public int f117657d;

                    /* renamed from: e */
                    public final /* synthetic */ ScrollState f117658e;

                    /* renamed from: f */
                    public final /* synthetic */ Ref.FloatRef f117659f;

                    /* renamed from: g */
                    public final /* synthetic */ InterfaceC53449i1<Boolean> f117660g;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C89745a(ScrollState scrollState, Ref.FloatRef floatRef, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super C89745a> continuation) {
                        super(2, continuation);
                        this.f117658e = scrollState;
                        this.f117659f = floatRef;
                        this.f117660g = interfaceC53449i1;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C89745a(this.f117658e, this.f117659f, this.f117660g, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object objM68194g = C23268a.m68194g();
                        int i14 = this.f117657d;
                        if (i14 == 0) {
                            ResultKt.m122984b(obj);
                            ScrollState scrollState = this.f117658e;
                            int i15 = (int) this.f117659f.f160325d;
                            C76969y1 c76969y1M240974n = C76914j.m240974n(ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED, 0, null, 6, null);
                            this.f117657d = 1;
                            if (scrollState.m6675f(i15, c76969y1M240974n, this) == objM68194g) {
                                return objM68194g;
                            }
                        } else {
                            if (i14 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.m122984b(obj);
                        }
                        this.f117660g.setValue(Boxing.m123669a(true));
                        return Unit.f159932a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                        return ((C89745a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89744a(Ref.BooleanRef booleanRef, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1<Boolean> interfaceC53449i1, ScrollState scrollState, Ref.FloatRef floatRef, InterfaceC53449i1<Boolean> interfaceC53449i12, Continuation<? super C89744a> continuation) {
                    super(2, continuation);
                    this.f117651e = booleanRef;
                    this.f117652f = interfaceC84103o0;
                    this.f117653g = interfaceC53449i1;
                    this.f117654h = scrollState;
                    this.f117655i = floatRef;
                    this.f117656j = interfaceC53449i12;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C89744a(this.f117651e, this.f117652f, this.f117653g, this.f117654h, this.f117655i, this.f117656j, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    C23268a.m68194g();
                    if (this.f117650d != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    if (this.f117651e.f160321d && !a.m93543m(this.f117653g)) {
                        a.m93545r(this.f117653g, true);
                        this.f117651e.f160321d = false;
                        C84086k.m264625d(this.f117652f, null, null, new C89745a(this.f117654h, this.f117655i, this.f117656j, null), 3, null);
                    }
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C89744a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* compiled from: FlightsDetailsAndFaresPresentation.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: h52.q$a$a$b */
            public static final class b implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ String f117661d;

                /* renamed from: e */
                public final /* synthetic */ Ref.BooleanRef f117662e;

                /* renamed from: f */
                public final /* synthetic */ InterfaceC84103o0 f117663f;

                /* renamed from: g */
                public final /* synthetic */ List<FlightsDetailsAndFaresContent.Section> f117664g;

                /* renamed from: h */
                public final /* synthetic */ InterfaceC74590v f117665h;

                /* renamed from: i */
                public final /* synthetic */ InterfaceC53449i1<Boolean> f117666i;

                /* renamed from: j */
                public final /* synthetic */ InterfaceC53449i1<Boolean> f117667j;

                /* renamed from: k */
                public final /* synthetic */ ScrollState f117668k;

                /* renamed from: l */
                public final /* synthetic */ Ref.FloatRef f117669l;

                /* compiled from: FlightsDetailsAndFaresPresentation.kt */
                @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
                @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.FlightsDetailsAndFaresPresentationKt$FlightsDetailsAndFaresPresentation$1$1$2$2$1", m123675f = "FlightsDetailsAndFaresPresentation.kt", m123676l = {161}, m123677m = "invokeSuspend")
                /* renamed from: h52.q$a$a$b$a, reason: collision with other inner class name */
                public static final class C89746a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                    /* renamed from: d */
                    public int f117670d;

                    /* renamed from: e */
                    public final /* synthetic */ ScrollState f117671e;

                    /* renamed from: f */
                    public final /* synthetic */ Ref.FloatRef f117672f;

                    /* renamed from: g */
                    public final /* synthetic */ InterfaceC53449i1<Boolean> f117673g;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C89746a(ScrollState scrollState, Ref.FloatRef floatRef, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super C89746a> continuation) {
                        super(2, continuation);
                        this.f117671e = scrollState;
                        this.f117672f = floatRef;
                        this.f117673g = interfaceC53449i1;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C89746a(this.f117671e, this.f117672f, this.f117673g, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object objM68194g = C23268a.m68194g();
                        int i14 = this.f117670d;
                        if (i14 == 0) {
                            ResultKt.m122984b(obj);
                            ScrollState scrollState = this.f117671e;
                            int i15 = (int) this.f117672f.f160325d;
                            C76969y1 c76969y1M240974n = C76914j.m240974n(ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED, 0, null, 6, null);
                            this.f117670d = 1;
                            if (scrollState.m6675f(i15, c76969y1M240974n, this) == objM68194g) {
                                return objM68194g;
                            }
                        } else {
                            if (i14 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.m122984b(obj);
                        }
                        this.f117673g.setValue(Boxing.m123669a(false));
                        return Unit.f159932a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                        return ((C89746a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                    }
                }

                public b(String str, Ref.BooleanRef booleanRef, InterfaceC84103o0 interfaceC84103o0, List<FlightsDetailsAndFaresContent.Section> list, InterfaceC74590v interfaceC74590v, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, ScrollState scrollState, Ref.FloatRef floatRef) {
                    this.f117661d = str;
                    this.f117662e = booleanRef;
                    this.f117663f = interfaceC84103o0;
                    this.f117664g = list;
                    this.f117665h = interfaceC74590v;
                    this.f117666i = interfaceC53449i1;
                    this.f117667j = interfaceC53449i12;
                    this.f117668k = scrollState;
                    this.f117669l = floatRef;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* renamed from: i */
                public static final Unit m93553i(String str, InterfaceC77038w semantics) {
                    Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                    C77035t.m241632d0(semantics, str);
                    return Unit.f159932a;
                }

                /* renamed from: k */
                public static final Unit m93554k(Ref.BooleanRef booleanRef, InterfaceC84103o0 interfaceC84103o0, List list, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, ScrollState scrollState, Ref.FloatRef floatRef) {
                    a.m93545r(interfaceC53449i12, true);
                    booleanRef.f160321d = false;
                    C84086k.m264625d(interfaceC84103o0, null, null, new C89746a(scrollState, floatRef, interfaceC53449i1, null), 3, null);
                    C68042r.m213549l(interfaceC74590v, C31397t.m93560a(list, EnumC31403z.f117738h));
                    interfaceC53449i1.setValue(Boolean.TRUE);
                    return Unit.f159932a;
                }

                /* renamed from: h */
                public final void m93555h(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-1917959028, i14, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.FlightsDetailsAndFaresPresentation.<anonymous>.<anonymous>.<anonymous> (FlightsDetailsAndFaresPresentation.kt:154)");
                    }
                    AbstractC82441k.c cVar = AbstractC82441k.c.f340277b;
                    AbstractC82436f.IconOnly iconOnly = new AbstractC82436f.IconOnly(C18515R.drawable.icon__arrow_downward, null, 2, null);
                    Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "FlightsDetailsAndFaresFloatingActionButton");
                    interfaceC3048a.mo12271u(471672959);
                    boolean zMo12268t = interfaceC3048a.mo12268t(this.f117661d);
                    final String str = this.f117661d;
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: h52.r
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C31394q.a.C89743a.b.m93553i(str, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null);
                    final Ref.BooleanRef booleanRef = this.f117662e;
                    final InterfaceC84103o0 interfaceC84103o0 = this.f117663f;
                    final List<FlightsDetailsAndFaresContent.Section> list = this.f117664g;
                    final InterfaceC74590v interfaceC74590v = this.f117665h;
                    final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f117666i;
                    final InterfaceC53449i1<Boolean> interfaceC53449i12 = this.f117667j;
                    final ScrollState scrollState = this.f117668k;
                    final Ref.FloatRef floatRef = this.f117669l;
                    EGDSButtonKt.m45618g(cVar, new Function0() { // from class: h52.s
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C31394q.a.C89743a.b.m93554k(booleanRef, interfaceC84103o0, list, interfaceC74590v, interfaceC53449i1, interfaceC53449i12, scrollState, floatRef);
                        }
                    }, modifierM241498f, iconOnly, null, null, false, false, false, null, interfaceC3048a, 6, 1008);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
                    m93555h(interfaceC1813g, interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C89743a(boolean z14, Ref.BooleanRef booleanRef, InterfaceC53426d3<? extends EnumC31403z> interfaceC53426d3, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1<Boolean> interfaceC53449i1, ScrollState scrollState, Ref.FloatRef floatRef, InterfaceC53449i1<Boolean> interfaceC53449i12, String str, List<FlightsDetailsAndFaresContent.Section> list, InterfaceC74590v interfaceC74590v) {
                this.f117639d = z14;
                this.f117640e = booleanRef;
                this.f117641f = interfaceC53426d3;
                this.f117642g = interfaceC84103o0;
                this.f117643h = interfaceC53449i1;
                this.f117644i = scrollState;
                this.f117645j = floatRef;
                this.f117646k = interfaceC53449i12;
                this.f117647l = str;
                this.f117648m = list;
                this.f117649n = interfaceC74590v;
            }

            /* renamed from: a */
            public final void m93550a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1261536345, i14, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.FlightsDetailsAndFaresPresentation.<anonymous>.<anonymous> (FlightsDetailsAndFaresPresentation.kt:137)");
                }
                if (this.f117639d) {
                    C90423g0.m167427g(Boolean.valueOf(this.f117640e.f160321d), new C89744a(this.f117640e, this.f117642g, this.f117643h, this.f117644i, this.f117645j, this.f117646k, null), interfaceC3048a, 0);
                    C1811f.m6367g((a.m93543m(this.f117643h) || this.f117640e.f160321d || this.f117641f.getValue() != null) ? false : true, null, null, null, null, C76975c.m241308e(-1917959028, true, new b(this.f117647l, this.f117640e, this.f117642g, this.f117648m, this.f117649n, this.f117646k, this.f117643h, this.f117644i, this.f117645j), interfaceC3048a, 54), interfaceC3048a, 196608, 30);
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m93550a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: FlightsDetailsAndFaresPresentation.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: h52.q$a$b */
        public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ FlightsDetailsAndFaresData f117674d;

            /* renamed from: e */
            public final /* synthetic */ Modifier f117675e;

            /* renamed from: f */
            public final /* synthetic */ boolean f117676f;

            /* renamed from: g */
            public final /* synthetic */ boolean f117677g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC53426d3<EnumC31403z> f117678h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f117679i;

            /* renamed from: j */
            public final /* synthetic */ List<FlightsDetailsAndFaresContent.Section> f117680j;

            /* renamed from: k */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f117681k;

            /* renamed from: l */
            public final /* synthetic */ C24064h f117682l;

            /* renamed from: m */
            public final /* synthetic */ SnapshotStateMap<String, Boolean> f117683m;

            /* renamed from: n */
            public final /* synthetic */ ScrollState f117684n;

            /* renamed from: o */
            public final /* synthetic */ InterfaceC31367a f117685o;

            /* renamed from: p */
            public final /* synthetic */ FlightsDetailsAndFaresContentData f117686p;

            /* renamed from: q */
            public final /* synthetic */ FareCardPaddingConfig f117687q;

            /* renamed from: r */
            public final /* synthetic */ int f117688r;

            /* renamed from: s */
            public final /* synthetic */ boolean f117689s;

            /* renamed from: t */
            public final /* synthetic */ Ref.BooleanRef f117690t;

            /* renamed from: u */
            public final /* synthetic */ Ref.FloatRef f117691u;

            /* compiled from: FlightsDetailsAndFaresPresentation.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.FlightsDetailsAndFaresPresentationKt$FlightsDetailsAndFaresPresentation$1$2$1$1", m123675f = "FlightsDetailsAndFaresPresentation.kt", m123676l = {}, m123677m = "invokeSuspend")
            @SourceDebugExtension
            /* renamed from: h52.q$a$b$a, reason: collision with other inner class name */
            public static final class C89747a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f117692d;

                /* renamed from: e */
                public final /* synthetic */ FlightsDetailsAndFaresData f117693e;

                /* renamed from: f */
                public final /* synthetic */ InterfaceC74590v f117694f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89747a(FlightsDetailsAndFaresData flightsDetailsAndFaresData, InterfaceC74590v interfaceC74590v, Continuation<? super C89747a> continuation) {
                    super(2, continuation);
                    this.f117693e = flightsDetailsAndFaresData;
                    this.f117694f = interfaceC74590v;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C89747a(this.f117693e, this.f117694f, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    C23268a.m68194g();
                    if (this.f117692d != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    List<DnfTriggerClientAction.AnalyticsList> listM193303a = C61979a.m193303a(this.f117693e.getTrigger());
                    if (listM193303a != null) {
                        InterfaceC74590v interfaceC74590v = this.f117694f;
                        Iterator<T> it = listM193303a.iterator();
                        while (it.hasNext()) {
                            C31383i.m93496e(interfaceC74590v, ((DnfTriggerClientAction.AnalyticsList) it.next()).getClientSideIncludeUisPrimeMessage());
                        }
                    }
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C89747a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* compiled from: FlightsDetailsAndFaresPresentation.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: h52.q$a$b$b, reason: collision with other inner class name */
            public /* synthetic */ class C89748b extends FunctionReferenceImpl implements Function3<Boolean, ClientActionFragment, String, Unit> {
                public C89748b(Object obj) {
                    super(3, obj, InterfaceC31367a.class, "onToggleStatusChanged", "onToggleStatusChanged(ZLcom/bex/graphqlmodels/spinner/flights/fragment/ClientActionFragment;Ljava/lang/String;)V", 0);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, ClientActionFragment clientActionFragment, String str) {
                    m93557r(bool.booleanValue(), clientActionFragment, str);
                    return Unit.f159932a;
                }

                /* renamed from: r */
                public final void m93557r(boolean z14, ClientActionFragment p14, String str) {
                    Intrinsics.checkNotNullParameter(p14, "p1");
                    ((InterfaceC31367a) this.receiver).onToggleStatusChanged(z14, p14, str);
                }
            }

            /* compiled from: FlightsDetailsAndFaresPresentation.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: h52.q$a$b$c */
            public /* synthetic */ class c extends FunctionReferenceImpl implements Function2<Float, Boolean, Unit> {

                /* renamed from: d */
                public final /* synthetic */ Ref.BooleanRef f117695d;

                /* renamed from: e */
                public final /* synthetic */ Ref.FloatRef f117696e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(Ref.BooleanRef booleanRef, Ref.FloatRef floatRef) {
                    super(2, Intrinsics.Kotlin.class, "onFabScrollToInfo", "FlightsDetailsAndFaresPresentation$onFabScrollToInfo(Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/jvm/internal/Ref$FloatRef;FZ)V", 0);
                    this.f117695d = booleanRef;
                    this.f117696e = floatRef;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Float f14, Boolean bool) {
                    m93558r(f14.floatValue(), bool.booleanValue());
                    return Unit.f159932a;
                }

                /* renamed from: r */
                public final void m93558r(float f14, boolean z14) {
                    C31394q.m93534m(this.f117695d, this.f117696e, f14, z14);
                }
            }

            /* compiled from: FlightsDetailsAndFaresPresentation.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: h52.q$a$b$d */
            public /* synthetic */ class d extends FunctionReferenceImpl implements Function2<Integer, String, Unit> {
                public d(Object obj) {
                    super(2, obj, InterfaceC31367a.class, "onCodeShareOfferSelection", "onCodeShareOfferSelection(ILjava/lang/String;)V", 0);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
                    m93559r(num.intValue(), str);
                    return Unit.f159932a;
                }

                /* renamed from: r */
                public final void m93559r(int i14, String str) {
                    ((InterfaceC31367a) this.receiver).onCodeShareOfferSelection(i14, str);
                }
            }

            /* compiled from: FlightsDetailsAndFaresPresentation.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: h52.q$a$b$e */
            public /* synthetic */ class e extends FunctionReferenceImpl implements Function0<Unit> {
                public e(Object obj) {
                    super(0, obj, InterfaceC31367a.class, "footerOnClick", "footerOnClick()V", 0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ((InterfaceC31367a) this.receiver).footerOnClick();
                }
            }

            /* compiled from: FlightsDetailsAndFaresPresentation.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: h52.q$a$b$f */
            public /* synthetic */ class f {

                /* renamed from: a */
                public static final /* synthetic */ int[] f117697a;

                static {
                    int[] iArr = new int[EnumC31403z.values().length];
                    try {
                        iArr[EnumC31403z.f117734d.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[EnumC31403z.f117735e.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[EnumC31403z.f117736f.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[EnumC31403z.f117737g.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[EnumC31403z.f117738h.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    f117697a = iArr;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public b(FlightsDetailsAndFaresData flightsDetailsAndFaresData, Modifier modifier, boolean z14, boolean z15, InterfaceC53426d3<? extends EnumC31403z> interfaceC53426d3, InterfaceC53449i1<Boolean> interfaceC53449i1, List<FlightsDetailsAndFaresContent.Section> list, InterfaceC53449i1<Boolean> interfaceC53449i12, C24064h c24064h, SnapshotStateMap<String, Boolean> snapshotStateMap, ScrollState scrollState, InterfaceC31367a interfaceC31367a, FlightsDetailsAndFaresContentData flightsDetailsAndFaresContentData, FareCardPaddingConfig fareCardPaddingConfig, int i14, boolean z16, Ref.BooleanRef booleanRef, Ref.FloatRef floatRef) {
                this.f117674d = flightsDetailsAndFaresData;
                this.f117675e = modifier;
                this.f117676f = z14;
                this.f117677g = z15;
                this.f117678h = interfaceC53426d3;
                this.f117679i = interfaceC53449i1;
                this.f117680j = list;
                this.f117681k = interfaceC53449i12;
                this.f117682l = c24064h;
                this.f117683m = snapshotStateMap;
                this.f117684n = scrollState;
                this.f117685o = interfaceC31367a;
                this.f117686p = flightsDetailsAndFaresContentData;
                this.f117687q = fareCardPaddingConfig;
                this.f117688r = i14;
                this.f117689s = z16;
                this.f117690t = booleanRef;
                this.f117691u = floatRef;
            }

            /* renamed from: a */
            public final void m93556a(InterfaceC2006f1 paddingValues, InterfaceC3048a interfaceC3048a, int i14) {
                int i15;
                Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
                if ((i14 & 6) == 0) {
                    i15 = i14 | (interfaceC3048a.mo12268t(paddingValues) ? 4 : 2);
                } else {
                    i15 = i14;
                }
                if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-127993137, i15, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.FlightsDetailsAndFaresPresentation.<anonymous>.<anonymous> (FlightsDetailsAndFaresPresentation.kt:186)");
                }
                paddingValues.getTop();
                Object objMo12231e = interfaceC3048a.mo12231e(C66903q.m209722U());
                if (objMo12231e == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
                Integer numValueOf = Integer.valueOf(this.f117674d.getSelectedTab());
                interfaceC3048a.mo12271u(-936715779);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f117674d) | interfaceC3048a.mo12203Q(tracking);
                FlightsDetailsAndFaresData flightsDetailsAndFaresData = this.f117674d;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new C89747a(flightsDetailsAndFaresData, tracking, null);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C90423g0.m167427g(numValueOf, (Function2) objMo12199O, interfaceC3048a, 0);
                Modifier modifierM7573h = C2043r1.m7573h(this.f117675e, 0.0f, 1, null);
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7350m(modifierM7573h, 0.0f, c18518c.m48112A5(interfaceC3048a, i16), 1, null), "FlightsDetailsAndFaresPresentationDialog");
                FlightsDetailsAndFaresData flightsDetailsAndFaresData2 = this.f117674d;
                boolean z14 = this.f117676f;
                boolean z15 = this.f117677g;
                InterfaceC53426d3<EnumC31403z> interfaceC53426d3 = this.f117678h;
                InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f117679i;
                List<FlightsDetailsAndFaresContent.Section> list = this.f117680j;
                InterfaceC53449i1<Boolean> interfaceC53449i12 = this.f117681k;
                C24064h c24064h = this.f117682l;
                SnapshotStateMap<String, Boolean> snapshotStateMap = this.f117683m;
                ScrollState scrollState = this.f117684n;
                Object obj = this.f117685o;
                FlightsDetailsAndFaresContentData flightsDetailsAndFaresContentData = this.f117686p;
                FareCardPaddingConfig fareCardPaddingConfig = this.f117687q;
                int i17 = this.f117688r;
                boolean z16 = this.f117689s;
                Ref.BooleanRef booleanRef = this.f117690t;
                Ref.FloatRef floatRef = this.f117691u;
                C2008g c2008g = C2008g.f10113a;
                C2008g.m mVarM7427h = c2008g.m7427h();
                InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion.m12808k(), interfaceC3048a, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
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
                Modifier.Companion companion3 = Modifier.INSTANCE;
                Modifier modifierM245708A = C78233p.m245708A(C2043r1.m7573h(C1998d1.m7350m(companion3, c18518c.m48128C5(interfaceC3048a, i16), 0.0f, 2, null), 0.0f, 1, null));
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048a, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM245708A);
                Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                if (z14 && z15) {
                    EnumC31403z value = interfaceC53426d3.getValue();
                    int i18 = value == null ? -1 : f.f117697a[value.ordinal()];
                    if (i18 != -1) {
                        if (i18 == 1) {
                            if (!interfaceC53449i1.getValue().booleanValue()) {
                                C68042r.m213549l(tracking, C31397t.m93560a(list, EnumC31403z.f117734d));
                                interfaceC53449i1.setValue(Boolean.TRUE);
                            }
                            Unit unit = Unit.f159932a;
                        } else if (i18 != 2) {
                            if (i18 != 3 && i18 != 4 && i18 != 5) {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else if (!interfaceC53449i12.getValue().booleanValue()) {
                            C68042r.m213549l(tracking, C31397t.m93560a(list, EnumC31403z.f117735e));
                            interfaceC53449i12.setValue(Boolean.TRUE);
                        }
                    }
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048a.mo12271u(-1344603716);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(obj);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new C89748b(obj);
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                Function3 function3 = (Function3) ((KFunction) objMo12199O2);
                c cVar = new c(booleanRef, floatRef);
                interfaceC3048a.mo12271u(-1344589920);
                boolean zMo12203Q3 = interfaceC3048a.mo12203Q(obj);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new d(obj);
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                C31394q.m93535n(flightsDetailsAndFaresData2, c24064h, snapshotStateMap, scrollState, function3, flightsDetailsAndFaresContentData, fareCardPaddingConfig, i17, z14, cVar, (Function2) ((KFunction) objMo12199O3), z16, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12244l();
                FlightsDetailsAndFaresPresentation.Footer footer = flightsDetailsAndFaresData2.getFooter();
                interfaceC3048a.mo12271u(471780435);
                if (footer != null) {
                    C2049t1.m7612a(InterfaceC2039q.m7546b(c2044s, companion3, 1.0f, false, 2, null), interfaceC3048a, 0);
                    Modifier modifierM7573h2 = C2043r1.m7573h(companion3, 0.0f, 1, null);
                    InterfaceC3321k0 interfaceC3321k0M7539a3 = C2036p.m7539a(c2008g.m7420a(), companion.m12808k(), interfaceC3048a, 6);
                    int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
                    InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
                    Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, modifierM7573h2);
                    Function0<InterfaceC3377c> function0M14357a3 = companion2.m14357a();
                    if (interfaceC3048a.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a.mo12250n();
                    if (interfaceC3048a.getInserting()) {
                        interfaceC3048a.mo12213V(function0M14357a3);
                    } else {
                        interfaceC3048a.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a);
                    C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a3, companion2.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion2.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion2.m14358b();
                    if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                        interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                        interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion2.m14362f());
                    C31394q.m93527f(interfaceC3048a, 0);
                    Modifier modifierM15206a2 = C3519q2.m15206a(companion3, "FlightsDetailsAndFaresPresentationFooter");
                    FlightsDetailsAndFaresFooter flightsDetailsAndFaresFooter = footer.getFlightsDetailsAndFaresFooter();
                    interfaceC3048a.mo12271u(-793260685);
                    boolean zMo12203Q4 = interfaceC3048a.mo12203Q(obj);
                    Object objMo12199O4 = interfaceC3048a.mo12199O();
                    if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O4 = new e(obj);
                        interfaceC3048a.mo12187I(objMo12199O4);
                    }
                    interfaceC3048a.mo12262r();
                    C36158b.m108221b(modifierM15206a2, flightsDetailsAndFaresFooter, c24064h, (Function0) ((KFunction) objMo12199O4), interfaceC3048a, 6, 0);
                    interfaceC3048a.mo12244l();
                    Unit unit3 = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
                m93556a(interfaceC2006f1, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(FlightsDetailsAndFaresData flightsDetailsAndFaresData, boolean z14, Ref.BooleanRef booleanRef, InterfaceC84103o0 interfaceC84103o0, Ref.FloatRef floatRef, String str, List<FlightsDetailsAndFaresContent.Section> list, InterfaceC74590v interfaceC74590v, Modifier modifier, C24064h c24064h, SnapshotStateMap<String, Boolean> snapshotStateMap, InterfaceC31367a interfaceC31367a, FlightsDetailsAndFaresContentData flightsDetailsAndFaresContentData, FareCardPaddingConfig fareCardPaddingConfig, int i14, boolean z15) {
            this.f117623d = flightsDetailsAndFaresData;
            this.f117624e = z14;
            this.f117625f = booleanRef;
            this.f117626g = interfaceC84103o0;
            this.f117627h = floatRef;
            this.f117628i = str;
            this.f117629j = list;
            this.f117630k = interfaceC74590v;
            this.f117631l = modifier;
            this.f117632m = c24064h;
            this.f117633n = snapshotStateMap;
            this.f117634o = interfaceC31367a;
            this.f117635p = flightsDetailsAndFaresContentData;
            this.f117636q = fareCardPaddingConfig;
            this.f117637r = i14;
            this.f117638s = z15;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: m */
        public static final boolean m93543m(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            return interfaceC53449i1.getValue().booleanValue();
        }

        /* renamed from: n */
        public static final boolean m93544n(ScrollState scrollState) {
            return scrollState.isScrollInProgress();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: r */
        public static final void m93545r(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
            interfaceC53449i1.setValue(Boolean.valueOf(z14));
        }

        /* renamed from: v */
        public static final int m93546v(InterfaceC53434f1 interfaceC53434f1) {
            return interfaceC53434f1.getIntValue();
        }

        /* renamed from: w */
        public static final void m93547w(InterfaceC53434f1 interfaceC53434f1, int i14) {
            interfaceC53434f1.setIntValue(i14);
        }

        /* renamed from: x */
        public static final EnumC31403z m93548x(ScrollState scrollState, InterfaceC53434f1 interfaceC53434f1, InterfaceC53449i1 interfaceC53449i1) {
            EnumC31403z enumC31403z;
            if (m93546v(interfaceC53434f1) < scrollState.m6678j()) {
                m93545r(interfaceC53449i1, true);
                enumC31403z = EnumC31403z.f117735e;
            } else {
                enumC31403z = m93546v(interfaceC53434f1) > scrollState.m6678j() ? EnumC31403z.f117734d : null;
            }
            m93547w(interfaceC53434f1, scrollState.m6678j());
            return enumC31403z;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m93549k(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: k */
        public final void m93549k(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2004588945, i14, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.FlightsDetailsAndFaresPresentation.<anonymous> (FlightsDetailsAndFaresPresentation.kt:104)");
            }
            int selectedTab = this.f117623d.getSelectedTab();
            interfaceC3048a.mo12271u(1678407337);
            boolean zMo12283y = interfaceC3048a.mo12283y(selectedTab);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12283y || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            int selectedTab2 = this.f117623d.getSelectedTab();
            interfaceC3048a.mo12271u(1678410478);
            boolean zMo12283y2 = interfaceC3048a.mo12283y(selectedTab2);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12283y2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new ScrollState(0);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            final ScrollState scrollState = (ScrollState) objMo12199O2;
            interfaceC3048a.mo12262r();
            int selectedTab3 = this.f117623d.getSelectedTab();
            interfaceC3048a.mo12271u(1678412968);
            boolean zMo12283y3 = interfaceC3048a.mo12283y(selectedTab3);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12283y3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = C53473n2.m167575a(0);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O3;
            interfaceC3048a.mo12262r();
            int selectedTab4 = this.f117623d.getSelectedTab();
            interfaceC3048a.mo12271u(1678416645);
            boolean zMo12283y4 = interfaceC3048a.mo12283y(selectedTab4);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12283y4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = C53493s2.m167617d(new Function0() { // from class: h52.o
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C31394q.a.m93548x(scrollState, interfaceC53434f1, interfaceC53449i1);
                    }
                });
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            InterfaceC53426d3 interfaceC53426d3 = (InterfaceC53426d3) objMo12199O4;
            interfaceC3048a.mo12262r();
            int selectedTab5 = this.f117623d.getSelectedTab();
            interfaceC3048a.mo12271u(1678433045);
            boolean zMo12283y5 = interfaceC3048a.mo12283y(selectedTab5);
            Object objMo12199O5 = interfaceC3048a.mo12199O();
            if (zMo12283y5 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O5 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O5);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O5;
            interfaceC3048a.mo12262r();
            int selectedTab6 = this.f117623d.getSelectedTab();
            interfaceC3048a.mo12271u(1678435989);
            boolean zMo12283y6 = interfaceC3048a.mo12283y(selectedTab6);
            Object objMo12199O6 = interfaceC3048a.mo12199O();
            if (zMo12283y6 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O6 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O6);
            }
            InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O6;
            interfaceC3048a.mo12262r();
            int selectedTab7 = this.f117623d.getSelectedTab();
            interfaceC3048a.mo12271u(1678438921);
            boolean zMo12283y7 = interfaceC3048a.mo12283y(selectedTab7);
            Object objMo12199O7 = interfaceC3048a.mo12199O();
            if (zMo12283y7 || objMo12199O7 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O7 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O7);
            }
            InterfaceC53449i1 interfaceC53449i14 = (InterfaceC53449i1) objMo12199O7;
            interfaceC3048a.mo12262r();
            int selectedTab8 = this.f117623d.getSelectedTab();
            interfaceC3048a.mo12271u(1678446341);
            boolean zMo12283y8 = interfaceC3048a.mo12283y(selectedTab8);
            Object objMo12199O8 = interfaceC3048a.mo12199O();
            if (zMo12283y8 || objMo12199O8 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O8 = C53493s2.m167617d(new Function0() { // from class: h52.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(C31394q.a.m93544n(scrollState));
                    }
                });
                interfaceC3048a.mo12187I(objMo12199O8);
            }
            interfaceC3048a.mo12262r();
            C2821u2.m11207a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, C76975c.m241308e(1261536345, true, new C89743a(this.f117624e, this.f117625f, interfaceC53426d3, this.f117626g, interfaceC53449i1, scrollState, this.f117627h, interfaceC53449i14, this.f117628i, this.f117629j, this.f117630k), interfaceC3048a, 54), 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C76975c.m241308e(-127993137, true, new b(this.f117623d, this.f117631l, this.f117624e, ((Boolean) ((InterfaceC53426d3) objMo12199O8).getValue()).booleanValue() && !((Boolean) interfaceC53449i14.getValue()).booleanValue(), interfaceC53426d3, interfaceC53449i13, this.f117629j, interfaceC53449i12, this.f117632m, this.f117633n, scrollState, this.f117634o, this.f117635p, this.f117636q, this.f117637r, this.f117638s, this.f117625f, this.f117627h), interfaceC3048a, 54), interfaceC3048a, 196614, 12582912, 131038);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* renamed from: f */
    public static final void m93527f(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-87087468);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-87087468, i14, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.FaresFooterShadow (FlightsDetailsAndFaresPresentation.kt:270)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            AbstractC3154b0.Companion companion3 = AbstractC3154b0.INSTANCE;
            C18516a c18516a = C18516a.f60310a;
            int i15 = C18516a.f60311b;
            BoxKt.m7200a(C2043r1.m7574i(C2043r1.m7573h(C1882e.m6776b(companion, AbstractC3154b0.Companion.m13221m(companion3, C41063f.m123530q(Color.m13116j(c18516a.m47433am(interfaceC3048aMo12172C, i15)), Color.m13116j(c18516a.m47276Ul(interfaceC3048aMo12172C, i15))), 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), 0.0f, 1, null), C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: h52.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31394q.m93528g(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m93528g(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m93527f(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b5 A[LOOP:0: B:57:0x00af->B:59:0x00b5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m93529h(final ge.EgdsBasicTabs r20, final int r21, androidx.compose.p019ui.Modifier r22, final kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.String, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h52.C31394q.m93529h(ge.d1, int, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m93530i(InterfaceC74590v interfaceC74590v, List list, EgdsBasicTabs egdsBasicTabs, Function2 function2, int i14) {
        EgdsBasicTab egdsBasicTab;
        C68042r.m213549l(interfaceC74590v, C31383i.m93492a((EGDSTab) list.get(i14), egdsBasicTabs.m87468b()));
        Integer numValueOf = Integer.valueOf(i14);
        EgdsBasicTabs.Tab tab = (EgdsBasicTabs.Tab) CollectionsKt.m123365x0(egdsBasicTabs.m87468b(), i14);
        function2.invoke(numValueOf, (tab == null || (egdsBasicTab = tab.getEgdsBasicTab()) == null) ? null : egdsBasicTab.getTabId());
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m93531j(EgdsBasicTabs egdsBasicTabs, int i14, Modifier modifier, Function2 function2, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m93529h(egdsBasicTabs, i14, modifier, function2, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01fb A[LOOP:0: B:147:0x01c3->B:163:0x01fb, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x01f9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:180:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0104  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m93532k(@org.jetbrains.annotations.NotNull final h52.FlightsDetailsAndFaresData r21, @org.jetbrains.annotations.NotNull final e52.C24064h r22, @org.jetbrains.annotations.NotNull final p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r23, androidx.compose.p019ui.Modifier r24, h52.FlightsDetailsAndFaresContentData r25, h52.FareCardPaddingConfig r26, final boolean r27, int r28, @org.jetbrains.annotations.NotNull final h52.InterfaceC31367a r29, boolean r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 722
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h52.C31394q.m93532k(h52.h, e52.h, y0.x, androidx.compose.ui.Modifier, h52.e, h52.d, boolean, int, h52.a, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m93533l(FlightsDetailsAndFaresData flightsDetailsAndFaresData, C24064h c24064h, SnapshotStateMap snapshotStateMap, Modifier modifier, FlightsDetailsAndFaresContentData flightsDetailsAndFaresContentData, FareCardPaddingConfig fareCardPaddingConfig, boolean z14, int i14, InterfaceC31367a interfaceC31367a, boolean z15, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m93532k(flightsDetailsAndFaresData, c24064h, snapshotStateMap, modifier, flightsDetailsAndFaresContentData, fareCardPaddingConfig, z14, i14, interfaceC31367a, z15, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m93534m(Ref.BooleanRef booleanRef, Ref.FloatRef floatRef, float f14, boolean z14) {
        if (booleanRef.f160321d) {
            return;
        }
        floatRef.f160325d = f14;
        booleanRef.f160321d = z14;
    }

    /* renamed from: n */
    public static final void m93535n(final FlightsDetailsAndFaresData flightsDetailsAndFaresData, final C24064h c24064h, final SnapshotStateMap<String, Boolean> snapshotStateMap, final ScrollState scrollState, final Function3<? super Boolean, ? super ClientActionFragment, ? super String, Unit> function3, final FlightsDetailsAndFaresContentData flightsDetailsAndFaresContentData, final FareCardPaddingConfig fareCardPaddingConfig, final int i14, final boolean z14, final Function2<? super Float, ? super Boolean, Unit> function2, final Function2<? super Integer, ? super String, Unit> function22, final boolean z15, InterfaceC3048a interfaceC3048a, final int i15, final int i16) {
        int i17;
        int i18;
        int i19;
        int i24;
        FlightsDetailsAndFaresContent flightsDetailsAndFaresContent;
        TextWrapper textWrapper;
        TextWrapper.Text text;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(94935676);
        if ((i15 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12203Q(flightsDetailsAndFaresData) ? 4 : 2) | i15;
        } else {
            i17 = i15;
        }
        if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(c24064h) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(snapshotStateMap) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(scrollState) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(function3) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i15) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(flightsDetailsAndFaresContentData) ? 131072 : 65536;
        }
        if ((1572864 & i15) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(fareCardPaddingConfig) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i15) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i14) ? 8388608 : 4194304;
        }
        if ((i15 & 100663296) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12274v(z14) ? 67108864 : 33554432;
        }
        if ((i15 & 805306368) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 536870912 : 268435456;
        }
        if ((i16 & 6) == 0) {
            i18 = i16 | (interfaceC3048aMo12172C.mo12203Q(function22) ? 4 : 2);
        } else {
            i18 = i16;
        }
        if ((i16 & 48) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12274v(z15) ? 32 : 16;
        }
        if ((306783379 & i17) == 306783378 && (i18 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(94935676, i17, i18, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.ShowDetailAndFareContent (FlightsDetailsAndFaresPresentation.kt:303)");
            }
            AbstractC74583o abstractC74583o = (AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M());
            interfaceC3048aMo12172C.mo12271u(-994315788);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = Boolean.valueOf(abstractC74583o.resolveExperimentAndLog(EnumC78671a.f322479X2.getId()).isVariant1());
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            boolean zBooleanValue = ((Boolean) objMo12199O).booleanValue();
            interfaceC3048aMo12172C.mo12262r();
            FlightsDetailsAndFaresPresentation.SideSheetInformationText sideSheetInformationText = flightsDetailsAndFaresData.getSideSheetInformationText();
            EgdsTextWrapper egdsTextWrapper = (sideSheetInformationText == null || (textWrapper = sideSheetInformationText.getTextWrapper()) == null || (text = textWrapper.getText()) == null) ? null : text.getEgdsTextWrapper();
            interfaceC3048aMo12172C.mo12271u(-994308625);
            if (egdsTextWrapper == null) {
                i24 = i17;
                i19 = i18;
                flightsDetailsAndFaresContent = null;
            } else {
                EgdsTextWrapper egdsTextWrapper2 = egdsTextWrapper;
                i19 = i18;
                i24 = i17;
                flightsDetailsAndFaresContent = null;
                C62927i0.m195871c(C3519q2.m15206a(Modifier.INSTANCE, "sideSheetInformationText"), egdsTextWrapper2, null, null, null, 0, C33519j.INSTANCE.m99530f(), null, null, interfaceC3048aMo12172C, 6, 444);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            FlightsDetailsAndFaresPresentation.AirlineTabs airlineTabs = flightsDetailsAndFaresData.getAirlineTabs();
            interfaceC3048aMo12172C.mo12271u(-994302144);
            if (airlineTabs != null) {
                m93529h(airlineTabs.getEgdsBasicTabs(), flightsDetailsAndFaresData.getSelectedTab(), null, function22, interfaceC3048aMo12172C, (i19 << 9) & 7168, 4);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            FlightsDetailsAndFaresPresentation.FlightsDetailsAndFares flightsDetailsAndFares = flightsDetailsAndFaresData.getFlightsDetailsAndFares();
            if ((flightsDetailsAndFares != null ? flightsDetailsAndFares.getFlightsDetailsAndFaresContent() : flightsDetailsAndFaresContent) != null) {
                interfaceC3048aMo12172C.mo12271u(-758221189);
                int i25 = i24;
                int i26 = i25 << 6;
                int i27 = i25 >> 21;
                C31379g.m93475b(flightsDetailsAndFaresData.getFlightsDetailsAndFares().getFlightsDetailsAndFaresContent(), snapshotStateMap, c24064h, scrollState, C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, flightsDetailsAndFaresContent), "FlightsDetailsAndFaresPresentationContent"), i14, function3, flightsDetailsAndFaresContentData, fareCardPaddingConfig, flightsDetailsAndFaresData.getSelectedTab(), zBooleanValue, z14, function2, z15, interfaceC3048aMo12172C, ((i25 >> 3) & 112) | 24576 | ((i25 << 3) & 896) | (i25 & 7168) | ((i25 >> 6) & 458752) | (3670016 & i26) | (29360128 & i26) | (i26 & 234881024), (i27 & 896) | (i27 & 112) | 6 | ((i19 << 6) & 7168), 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-757341161);
                C59496d.m186046c(C2043r1.m7569d(Modifier.INSTANCE, 0.0f, 1, flightsDetailsAndFaresContent), interfaceC3048aMo12172C, 6);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: h52.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31394q.m93536o(flightsDetailsAndFaresData, c24064h, snapshotStateMap, scrollState, function3, flightsDetailsAndFaresContentData, fareCardPaddingConfig, i14, z14, function2, function22, z15, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m93536o(FlightsDetailsAndFaresData flightsDetailsAndFaresData, C24064h c24064h, SnapshotStateMap snapshotStateMap, ScrollState scrollState, Function3 function3, FlightsDetailsAndFaresContentData flightsDetailsAndFaresContentData, FareCardPaddingConfig fareCardPaddingConfig, int i14, boolean z14, Function2 function2, Function2 function22, boolean z15, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m93535n(flightsDetailsAndFaresData, c24064h, snapshotStateMap, scrollState, function3, flightsDetailsAndFaresContentData, fareCardPaddingConfig, i14, z14, function2, function22, z15, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16));
        return Unit.f159932a;
    }
}
