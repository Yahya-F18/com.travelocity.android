package wv2;

import android.content.res.Configuration;
import android.content.res.Resources;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3352y;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.bookings.utils.Constants;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18412c0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import db3.C21575f;
import db3.C21584o;
import du3.C23268a;
import et2.C25634h0;
import ge.EgdsPlainText;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k50.TripsUIClickstreamAnalytics;
import ke.Image;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lu3.C45420c;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p396l2.C42759h;
import p607t1.C71323b;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import qc3.AbstractC62206h;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qc3.EnumC62203e;
import rz2.C66903q;
import s72.C68042r;
import t50.TripsUIButton;
import t50.TripsUILinkActionButton;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uc3.AbstractC75457i;
import uc3.AbstractC75458j;
import uc3.EGDSListAttributes;
import uc3.EGDSListItemComposable;
import wt2.C80871f;
import wt2.InterfaceC80867b;
import wt2.InterfaceC80868c;
import wv2.C80982o;
import xv2.C84037a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import za3.C87004d;

/* compiled from: TripsThirdPartyConsentSheet.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a9\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a?\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a%\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a!\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a-\u0010\u001a\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u000f2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u000fH\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a'\u0010\u001f\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a7\u0010#\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b#\u0010$\u001a\u0013\u0010%\u001a\u00020\u0000*\u00020\u0000H\u0001¢\u0006\u0004\b%\u0010&\u001a\u0019\u0010(\u001a\u00020'*\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lwv2/s;", "consentSheetData", "Lkotlin/Function0;", "", "onClose", "Landroidx/compose/foundation/ScrollState;", "scrollState", "A", "(Landroidx/compose/ui/Modifier;Lwv2/s;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/ScrollState;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/material/f2;", "modalBottomSheetState", "D", "(Landroidx/compose/ui/Modifier;Lwv2/s;Landroidx/compose/material/f2;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/ScrollState;Landroidx/compose/runtime/a;II)V", "", "closeAccessibility", "closeSheet", "y", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "s", "(Landroidx/compose/ui/Modifier;Lke/c2;Landroidx/compose/runtime/a;II)V", TextNodeElement.JSON_PROPERTY_TEXT, Constants.HOTEL_FILTER_ACCESSIBILITY, Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "", "Lge/p6;", "redirectInstructions", "q", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Landroidx/compose/runtime/a;II)V", "Lt50/f3;", "consentButton", "n", "(Landroidx/compose/ui/Modifier;Lt50/f3;Landroidx/compose/material/f2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "I", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "Luc3/a;", "J", "(Ljava/util/List;)Luc3/a;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wv2.o */
/* loaded from: classes2.dex */
public final class C80982o {

    /* compiled from: TripsThirdPartyConsentSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.thirdPartyConsentSheet.TripsThirdPartyConsentSheetKt$ConsentButton$1$1$2", m123675f = "TripsThirdPartyConsentSheet.kt", m123676l = {Constants.LX_EXIT_LOB_RESULT_CODE}, m123677m = "invokeSuspend")
    /* renamed from: wv2.o$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f334528d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f334529e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2738f2 c2738f2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f334529e = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f334529e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f334528d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f334529e;
                this.f334528d = 1;
                if (c2738f2.m10810j(this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsThirdPartyConsentSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wv2.o$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2738f2 f334530d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f334531e;

        /* renamed from: f */
        public final /* synthetic */ TripsUIThirdPartyConsentSheetData f334532f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f334533g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f334534h;

        /* renamed from: i */
        public final /* synthetic */ ScrollState f334535i;

        /* compiled from: TripsThirdPartyConsentSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: wv2.o$b$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Modifier f334536d;

            /* renamed from: e */
            public final /* synthetic */ TripsUIThirdPartyConsentSheetData f334537e;

            /* renamed from: f */
            public final /* synthetic */ C2738f2 f334538f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC84103o0 f334539g;

            /* renamed from: h */
            public final /* synthetic */ Function0<Unit> f334540h;

            /* renamed from: i */
            public final /* synthetic */ ScrollState f334541i;

            /* compiled from: TripsThirdPartyConsentSheet.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.thirdPartyConsentSheet.TripsThirdPartyConsentSheetKt$TripsThirdPartyConsentSheet$1$1$2$1$1", m123675f = "TripsThirdPartyConsentSheet.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED}, m123677m = "invokeSuspend")
            /* renamed from: wv2.o$b$a$a, reason: collision with other inner class name */
            public static final class C90294a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f334542d;

                /* renamed from: e */
                public final /* synthetic */ C2738f2 f334543e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C90294a(C2738f2 c2738f2, Continuation<? super C90294a> continuation) {
                    super(2, continuation);
                    this.f334543e = c2738f2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C90294a(this.f334543e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f334542d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C2738f2 c2738f2 = this.f334543e;
                        this.f334542d = 1;
                        if (c2738f2.m10810j(this) == objM68194g) {
                            return objM68194g;
                        }
                    } else {
                        if (i14 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m122984b(obj);
                    }
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C90294a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            public a(Modifier modifier, TripsUIThirdPartyConsentSheetData tripsUIThirdPartyConsentSheetData, C2738f2 c2738f2, InterfaceC84103o0 interfaceC84103o0, Function0<Unit> function0, ScrollState scrollState) {
                this.f334536d = modifier;
                this.f334537e = tripsUIThirdPartyConsentSheetData;
                this.f334538f = c2738f2;
                this.f334539g = interfaceC84103o0;
                this.f334540h = function0;
                this.f334541i = scrollState;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: i */
            public static final Unit m256188i(InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C77035t.m241645k(semantics);
                return Unit.f159932a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: k */
            public static final Unit m256189k(InterfaceC84103o0 interfaceC84103o0, Function0 function0, C2738f2 c2738f2) {
                C84086k.m264625d(interfaceC84103o0, null, null, new C90294a(c2738f2, null), 3, null);
                function0.invoke();
                return Unit.f159932a;
            }

            /* renamed from: h */
            public final void m256190h(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1278741009, i14, -1, "com.eg.shareduicomponents.trips.thirdPartyConsentSheet.TripsThirdPartyConsentSheet.<anonymous>.<anonymous> (TripsThirdPartyConsentSheet.kt:102)");
                }
                Modifier modifier = this.f334536d;
                interfaceC3048a.mo12271u(-2032633358);
                Object objMo12199O = interfaceC3048a.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = new Function1() { // from class: wv2.p
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C80982o.b.a.m256188i((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(modifier, false, (Function1) objMo12199O, 1, null), "ThirdPartyConsentSheetView");
                TripsUIThirdPartyConsentSheetData tripsUIThirdPartyConsentSheetData = this.f334537e;
                C2738f2 c2738f2 = this.f334538f;
                interfaceC3048a.mo12271u(-2032625854);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f334539g) | interfaceC3048a.mo12203Q(this.f334538f) | interfaceC3048a.mo12268t(this.f334540h);
                final InterfaceC84103o0 interfaceC84103o0 = this.f334539g;
                final Function0<Unit> function0 = this.f334540h;
                final C2738f2 c2738f22 = this.f334538f;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: wv2.q
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C80982o.b.a.m256189k(interfaceC84103o0, function0, c2738f22);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C80982o.m256152D(modifierM15206a, tripsUIThirdPartyConsentSheetData, c2738f2, (Function0) objMo12199O2, this.f334541i, interfaceC3048a, C2738f2.f14586e << 6, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                m256190h(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public b(C2738f2 c2738f2, Modifier modifier, TripsUIThirdPartyConsentSheetData tripsUIThirdPartyConsentSheetData, InterfaceC84103o0 interfaceC84103o0, Function0<Unit> function0, ScrollState scrollState) {
            this.f334530d = c2738f2;
            this.f334531e = modifier;
            this.f334532f = tripsUIThirdPartyConsentSheetData;
            this.f334533g = interfaceC84103o0;
            this.f334534h = function0;
            this.f334535i = scrollState;
        }

        /* renamed from: a */
        public final void m256185a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(984064261, i14, -1, "com.eg.shareduicomponents.trips.thirdPartyConsentSheet.TripsThirdPartyConsentSheet.<anonymous> (TripsThirdPartyConsentSheet.kt:100)");
            }
            C87004d.m273024e(new AbstractC7990d.c(false, C76975c.m241308e(-1278741009, true, new a(this.f334531e, this.f334532f, this.f334530d, this.f334533g, this.f334534h, this.f334535i), interfaceC3048a, 54)), null, this.f334530d, false, false, false, C80968a.f334473a.m256147a(), interfaceC3048a, 1597440 | AbstractC7990d.c.f41033d | (C2738f2.f14586e << 6), 42);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m256185a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripsThirdPartyConsentSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wv2.o$c */
    public static final class c implements Function3<Float, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EgdsPlainText f334544d;

        public c(EgdsPlainText egdsPlainText) {
            this.f334544d = egdsPlainText;
        }

        /* renamed from: h */
        public static final Unit m256192h(EgdsPlainText egdsPlainText, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            String accessibility = egdsPlainText.getAccessibility();
            if (accessibility == null) {
                accessibility = egdsPlainText.getText();
            }
            C77035t.m241632d0(semantics, accessibility);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m256193g(float f14, InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-374138065, i14, -1, "com.eg.shareduicomponents.trips.thirdPartyConsentSheet.toListAttributes.<anonymous>.<anonymous> (TripsThirdPartyConsentSheet.kt:323)");
            }
            String text = this.f334544d.getText();
            AbstractC52073a.c cVar = new AbstractC52073a.c(EnumC52076d.f208148e, null, C33519j.INSTANCE.m99528d(), null, 10, null);
            Modifier modifierM6657c = FocusableKt.m6657c(Modifier.INSTANCE, false, null, 3, null);
            interfaceC3048a.mo12271u(-1307022724);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f334544d);
            final EgdsPlainText egdsPlainText = this.f334544d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: wv2.r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C80982o.c.m256192h(egdsPlainText, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18465v0.m46468a(text, cVar, C77028m.m241498f(modifierM6657c, false, (Function1) objMo12199O, 1, null), 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Float f14, InterfaceC3048a interfaceC3048a, Integer num) {
            m256193g(f14.floatValue(), interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m256149A(Modifier modifier, @NotNull final TripsUIThirdPartyConsentSheetData consentSheetData, @NotNull final Function0<Unit> onClose, ScrollState scrollState, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        ScrollState scrollStateM6664c;
        Modifier modifier3;
        final Modifier modifier4;
        Intrinsics.checkNotNullParameter(consentSheetData, "consentSheetData");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1995520175);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(consentSheetData) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClose) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            if ((i15 & 8) == 0) {
                scrollStateM6664c = scrollState;
                int i18 = interfaceC3048aMo12172C.mo12268t(scrollStateM6664c) ? 2048 : 1024;
                i16 |= i18;
            } else {
                scrollStateM6664c = scrollState;
            }
            i16 |= i18;
        } else {
            scrollStateM6664c = scrollState;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier4 = modifier2;
        } else {
            interfaceC3048aMo12172C.mo12207S();
            if ((i14 & 1) == 0 || interfaceC3048aMo12172C.mo12259q()) {
                modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
                if ((i15 & 8) != 0) {
                    i16 &= -7169;
                    scrollStateM6664c = ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1);
                }
            } else {
                interfaceC3048aMo12172C.mo12256p();
                if ((i15 & 8) != 0) {
                    i16 &= -7169;
                }
                modifier3 = modifier2;
            }
            interfaceC3048aMo12172C.mo12189J();
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1995520175, i16, -1, "com.eg.shareduicomponents.trips.thirdPartyConsentSheet.TripsThirdPartyConsentSheet (TripsThirdPartyConsentSheet.kt:86)");
            }
            EnumC2743g2 enumC2743g2 = EnumC2743g2.Expanded;
            interfaceC3048aMo12172C.mo12271u(1897274757);
            boolean z14 = (i16 & 896) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: wv2.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C80982o.m256150B(onClose, (EnumC2743g2) obj));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2738f2 c2738f2M10779j = C2733e2.m10779j(enumC2743g2, null, (Function1) objMo12199O, false, interfaceC3048aMo12172C, 3078, 2);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O2 = c53498u;
            }
            Modifier modifier5 = modifier3;
            C21575f.m63405d(C21584o.m63419a(interfaceC3048aMo12172C, 0), C76975c.m241308e(984064261, true, new b(c2738f2M10779j, modifier5, consentSheetData, ((C53498u) objMo12199O2).getCoroutineScope(), onClose, scrollStateM6664c), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier4 = modifier5;
        }
        final ScrollState scrollState2 = scrollStateM6664c;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wv2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C80982o.m256151C(modifier4, consentSheetData, onClose, scrollState2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final boolean m256150B(Function0 function0, EnumC2743g2 newValue) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        boolean z14 = newValue == EnumC2743g2.Hidden;
        function0.invoke();
        return z14;
    }

    /* renamed from: C */
    public static final Unit m256151C(Modifier modifier, TripsUIThirdPartyConsentSheetData tripsUIThirdPartyConsentSheetData, Function0 function0, ScrollState scrollState, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m256149A(modifier, tripsUIThirdPartyConsentSheetData, function0, scrollState, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m256152D(Modifier modifier, final TripsUIThirdPartyConsentSheetData tripsUIThirdPartyConsentSheetData, final C2738f2 c2738f2, final Function0<Unit> function0, final ScrollState scrollState, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        Modifier modifier2;
        int i16;
        ScrollState scrollState2;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(871395550);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(tripsUIThirdPartyConsentSheetData) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(c2738f2) : interfaceC3048aMo12172C.mo12203Q(c2738f2) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
            scrollState2 = scrollState;
        } else {
            scrollState2 = scrollState;
            if ((i14 & 24576) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12268t(scrollState2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
            }
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(871395550, i16, -1, "com.eg.shareduicomponents.trips.thirdPartyConsentSheet.TripsThirdPartyConsentSheetContent (TripsThirdPartyConsentSheet.kt:132)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(-722844237);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(tripsUIThirdPartyConsentSheetData);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: wv2.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C80982o.m256153E(tracking, tripsUIThirdPartyConsentSheetData);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167429i((Function0) objMo12199O, interfaceC3048aMo12172C, 0);
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifier5 = modifier4;
            Modifier modifierM7561E = C2043r1.m7561E(C2043r1.m7573h(C1998d1.m7352o(modifier4, 0.0f, 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i18), 7, null), 0.0f, 1, null), null, false, 3, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7561E);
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
            String closeAccessibility = tripsUIThirdPartyConsentSheetData.getToolbar().getCloseAccessibility();
            interfaceC3048aMo12172C.mo12271u(-1421321809);
            int i19 = i16 & 7168;
            boolean zMo12203Q2 = (i19 == 2048) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(tripsUIThirdPartyConsentSheetData);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: wv2.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C80982o.m256154F(function0, tracking, tripsUIThirdPartyConsentSheetData);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            m256183y(closeAccessibility, (Function0) objMo12199O2, interfaceC3048aMo12172C, 0);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Modifier modifierM6667f = ScrollKt.m6667f(C1998d1.m7349l(companion3, c18518c.m48136D5(interfaceC3048aMo12172C, i18), c18518c.m48128C5(interfaceC3048aMo12172C, i18)), scrollState2, false, null, false, 14, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7434o(c18518c.m48128C5(interfaceC3048aMo12172C, i18)), companion.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6667f);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            m256177s(m256157I(companion3, interfaceC3048aMo12172C, 6), tripsUIThirdPartyConsentSheetData.getImage(), interfaceC3048aMo12172C, 0, 0);
            m256180v(null, tripsUIThirdPartyConsentSheetData.getPrimary(), null, interfaceC3048aMo12172C, 0, 5);
            m256175q(null, CollectionsKt.m123355s0(tripsUIThirdPartyConsentSheetData.m256199f()), interfaceC3048aMo12172C, 0, 1);
            m256180v(null, tripsUIThirdPartyConsentSheetData.getFooter().getText(), tripsUIThirdPartyConsentSheetData.getFooter().getAccessibility(), interfaceC3048aMo12172C, 0, 1);
            m256172n(null, tripsUIThirdPartyConsentSheetData.getConsentButton(), c2738f2, function0, interfaceC3048aMo12172C, (C2738f2.f14586e << 6) | (i16 & 896) | i19, 1);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wv2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C80982o.m256155G(modifier3, tripsUIThirdPartyConsentSheetData, c2738f2, function0, scrollState, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m256153E(InterfaceC74590v interfaceC74590v, TripsUIThirdPartyConsentSheetData tripsUIThirdPartyConsentSheetData) {
        interfaceC74590v.track(C25634h0.m76220f(tripsUIThirdPartyConsentSheetData.getClickStreamAnalytics().getClickstreamEvent().getTripsUIEGClickstreamEvent()), tripsUIThirdPartyConsentSheetData.getClickStreamAnalytics().getPayload());
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m256154F(Function0 function0, InterfaceC74590v interfaceC74590v, TripsUIThirdPartyConsentSheetData tripsUIThirdPartyConsentSheetData) {
        function0.invoke();
        C68042r.m213549l(interfaceC74590v, tripsUIThirdPartyConsentSheetData.getToolbar().getCloseAnalytics().getClientSideAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m256155G(Modifier modifier, TripsUIThirdPartyConsentSheetData tripsUIThirdPartyConsentSheetData, C2738f2 c2738f2, Function0 function0, ScrollState scrollState, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m256152D(modifier, tripsUIThirdPartyConsentSheetData, c2738f2, function0, scrollState, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: I */
    public static final Modifier m256157I(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        Modifier modifierM7574i;
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        interfaceC3048a.mo12271u(-505915542);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-505915542, i14, -1, "com.eg.shareduicomponents.trips.thirdPartyConsentSheet.getLogoSize (TripsThirdPartyConsentSheet.kt:312)");
        }
        if (C45420c.m143231d(C42759h.m134760k(C42759h.m134762p(0)), C42759h.m134760k(C42759h.m134762p(600))).mo123922b(C42759h.m134760k(C42759h.m134762p(((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp)))) {
            modifierM7574i = Modifier.INSTANCE;
        } else {
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            modifierM7574i = C2043r1.m7574i(C2043r1.m7557A(modifier, c18518c.m48302Y4(interfaceC3048a, i15)), c18518c.m48127C4(interfaceC3048a, i15));
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierM7574i;
    }

    /* renamed from: J */
    public static final EGDSListAttributes m256158J(List<EgdsPlainText> list) {
        List<EgdsPlainText> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new EGDSListItemComposable(true, C76975c.m241306c(-374138065, true, new c((EgdsPlainText) it.next()))));
        }
        return new EGDSListAttributes(new AbstractC75457i.List2(false, 1, null), new AbstractC75458j.a(arrayList));
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m256172n(androidx.compose.p019ui.Modifier r25, final t50.TripsUILinkActionButton r26, final androidx.compose.material.C2738f2 r27, final kotlin.jvm.functions.Function0<kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 463
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wv2.C80982o.m256172n(androidx.compose.ui.Modifier, t50.f3, androidx.compose.material.f2, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o */
    public static final Unit m256173o(TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics, InterfaceC80867b interfaceC80867b, TripsUILinkActionButton tripsUILinkActionButton, Function0 function0, InterfaceC84103o0 interfaceC84103o0, TripsUIButton.ClickAnalytics clickAnalytics, InterfaceC74590v interfaceC74590v, C2738f2 c2738f2) {
        interfaceC74590v.track(C25634h0.m76221g(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent()), tripsUIClickstreamAnalytics.getPayload());
        interfaceC80867b.navigate(new InterfaceC80868c.e(tripsUILinkActionButton.getLinkAction().getTripsUiLinkAction().getResource().getUri().getValue(), C80871f.m255876g(tripsUILinkActionButton.getLinkAction().getTripsUiLinkAction().getTarget()), false, true, false, 20, null));
        function0.invoke();
        C84086k.m264625d(interfaceC84103o0, null, null, new a(c2738f2, null), 3, null);
        C84037a.m264407d(interfaceC74590v, clickAnalytics != null ? clickAnalytics.getUisPrimeClientSideAnalytics() : null, null, null, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m256174p(Modifier modifier, TripsUILinkActionButton tripsUILinkActionButton, C2738f2 c2738f2, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m256172n(modifier, tripsUILinkActionButton, c2738f2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m256175q(final Modifier modifier, final List<EgdsPlainText> list, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-898601489);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-898601489, i16, -1, "com.eg.shareduicomponents.trips.thirdPartyConsentSheet.SheetBulletPoints (TripsThirdPartyConsentSheet.kt:248)");
            }
            if (!list.isEmpty()) {
                C18412c0.m45797c(m256158J(list), C3519q2.m15206a(modifier, "ThirdPartyConsentSheetBulletPoints"), interfaceC3048aMo12172C, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wv2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C80982o.m256176r(modifier, list, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m256176r(Modifier modifier, List list, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m256175q(modifier, list, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m256177s(Modifier modifier, final Image image, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1965805984);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(image) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1965805984, i16, -1, "com.eg.shareduicomponents.trips.thirdPartyConsentSheet.SheetLogo (TripsThirdPartyConsentSheet.kt:214)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C3352y.m14165b(C1998d1.m7349l(modifier4, c18518c.m48143E4(interfaceC3048aMo12172C, i18), c18518c.m48461s5(interfaceC3048aMo12172C, i18)), "ThirdPartyConsentSheetViewIcon"), "ThirdPartyConsentSheetViewIcon");
            interfaceC3048aMo12172C.mo12271u(1743557763);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(image);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: wv2.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C80982o.m256178t(image, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier3 = modifier4;
            C18399a0.m45666b(new AbstractC62206h.Remote(image.m120543g(), false, null, false, 12, null), modifierM241498f, null, null, EnumC62199a.f247574k, new EGDSImageRoundCorner(EnumC62203e.f247604e, null, 2, null), EnumC62201c.f247586d, 0, false, null, null, null, null, interfaceC3048a2, 1794048, 0, 8076);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wv2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C80982o.m256179u(modifier3, image, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m256178t(Image image, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, image.m120541e());
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m256179u(Modifier modifier, Image image, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m256177s(modifier, image, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m256180v(androidx.compose.p019ui.Modifier r19, final java.lang.String r20, java.lang.String r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wv2.C80982o.m256180v(androidx.compose.ui.Modifier, java.lang.String, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w */
    public static final Unit m256181w(String str, String str2, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (str == null) {
            str = str2;
        }
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m256182x(Modifier modifier, String str, String str2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m256180v(modifier, str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m256183y(final String str, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        final Function0<Unit> function02;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(592961513);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            function02 = function0;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(592961513, i15, -1, "com.eg.shareduicomponents.trips.thirdPartyConsentSheet.SheetToolBar (TripsThirdPartyConsentSheet.kt:190)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7349l = C1998d1.m7349l(modifierM7573h, c18518c.m48136D5(interfaceC3048aMo12172C, i16), c18518c.m48128C5(interfaceC3048aMo12172C, i16));
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7349l);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            function02 = function0;
            C18470y.m46503d(C18515R.drawable.icon__close, EnumC59867a.f237977h, C2258n.m8471d(C3519q2.m15206a(FocusableKt.m6657c(companion, false, null, 3, null), "ThirdPartyConsentSheetCloseToolbar"), false, null, null, function0, 7, null), str, C71323b.m223039a(C18515R.color.light_1__primary, interfaceC3048aMo12172C, 0), interfaceC3048a2, ((i15 << 9) & 7168) | 48, 0);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wv2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C80982o.m256184z(str, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m256184z(String str, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256183y(str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
