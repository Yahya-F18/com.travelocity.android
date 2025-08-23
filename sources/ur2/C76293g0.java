package ur2;

import a30.SponsoredContentVideo;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.media3.datasource.InterfaceC4223a;
import androidx.media3.exoplayer.InterfaceC4371k;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import dq1.AbstractC22961g;
import du3.C23268a;
import gs2.C30625e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jf3.AbstractC36591b;
import js2.AbstractC37959g;
import js2.C37953a;
import js2.C37960h;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kr1.CommonVideoPlayerAttributes;
import kr1.PlayerControlAttributes;
import lf3.AbstractC43826c;
import lf3.EGDSTeamAdBadgeAttributes;
import lf3.EGDSTeamFileConfig;
import lf3.EGDSTeamOverlayContentAttributes;
import lf3.EGDSTeamOverlayFooterContentAttributes;
import lf3.EGDSTeamOverlayMidSectionContentAttributes;
import lf3.EGDSTeamPlayerControlsAttributes;
import lf3.EGDSTeamPlayerStateAttributes;
import lf3.EGDSTeamSingleMediaItemConfig;
import lf3.EGDSTeamVideoCustomPlayerAttributes;
import ms2.C53122d;
import p425m5.InterfaceC46184b;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import ts2.AbstractC74123a;
import ur2.C76293g0;
import vj0.InterfaceC77835d;
import xv3.InterfaceC84103o0;
import z20.AdTransparencyTrigger;
import z20.BrandResultListing;
import z20.SponsoredContentAdBadge;

/* compiled from: SponsoredBRLVideoContainer.kt */
@Metadata(m122959d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aP\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042#\b\u0002\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0007¢\u0006\u0004\b\f\u0010\r\u001a>\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2#\b\u0002\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u000f\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a-\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001aG\u0010&\u001a\u00020%2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010 2\u0006\u0010\u0018\u001a\u00020\u0017H\u0003¢\u0006\u0004\b&\u0010'\u001a\u0019\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b)\u0010*\u001a/\u00101\u001a\u00020\u000b2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00170+2\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0007¢\u0006\u0004\b1\u00102¨\u00066²\u0006\u000e\u00103\u001a\u00020\u00178\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00104\u001a\u00020\u00178\n@\nX\u008a\u008e\u0002²\u0006\f\u00105\u001a\u00020\u00178\nX\u008a\u0084\u0002"}, m122960d2 = {"Lz20/k;", "brlData", "Landroidx/compose/ui/Modifier;", "modifier", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lkotlin/Function1;", "Ljs2/g;", "Lkotlin/ParameterName;", "name", "interaction", "", "x", "(Lz20/k;Landroidx/compose/ui/Modifier;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lz20/k$e;", "callToActionButton", "t", "(Lz20/k$e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lkr1/a;", "R", "()Lkr1/a;", "Lkotlin/Function0;", "midSectionContent", "", "isAccessibilityChangesEnabled", "Llf3/f;", "S", "(Lz20/k;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/runtime/a;I)Llf3/f;", "Landroidx/media3/datasource/a$a;", "factory", "Lm5/b;", "analyticsListener", "", "La30/h$c;", "audioDescriptions", "La30/h$d;", "closedCaptions", "Llf3/q;", "T", "(Landroidx/media3/datasource/a$a;Lm5/b;Ljava/util/List;Ljava/util/List;Z)Llf3/q;", "Llf3/b;", "Q", "(Lz20/k;Landroidx/compose/runtime/a;I)Llf3/b;", "Ln0/i1;", "showDsaContent", "Lz20/d;", "adTransparencyTrigger", "Lms2/d;", "viewModel", "q", "(Ln0/i1;Lz20/d;Lms2/d;Landroidx/compose/runtime/a;I)V", "playerIsVisible", "isPlayerPaused", "analyticsPlaybackMessagesInitiated", "sponsored-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ur2.g0 */
/* loaded from: classes2.dex */
public final class C76293g0 {

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ur2.g0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f309463d;

        /* renamed from: e */
        public /* synthetic */ Object f309464e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f309465f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f309466g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f309467h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f309468i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f309465f = interfaceC77835d;
            this.f309466g = coroutineContext;
            this.f309467h = function1;
            this.f309468i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f309465f, this.f309466g, this.f309467h, this.f309468i, continuation);
            aVar.f309464e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f309463d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f309464e;
            this.f309465f.subscribe(Reflection.m123839c(C30625e.class), interfaceC84103o0, this.f309466g, this.f309467h, this.f309468i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SponsoredBRLVideoContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sponsoredcontent.brl.video.SponsoredBRLVideoContainerKt$SponsoredBRLVideoContainer$4$1", m123675f = "SponsoredBRLVideoContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ur2.g0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f309469d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC4371k f309470e;

        /* renamed from: f */
        public final /* synthetic */ C53122d f309471f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f309472g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f309473h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC4371k interfaceC4371k, C53122d c53122d, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f309470e = interfaceC4371k;
            this.f309471f = c53122d;
            this.f309472g = interfaceC53449i1;
            this.f309473h = interfaceC53449i12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f309470e, this.f309471f, this.f309472g, this.f309473h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f309469d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (C76293g0.m238980I(this.f309472g) && !this.f309470e.mo70615F() && !C76293g0.m238984M(this.f309473h)) {
                this.f309471f.m166749A3(new AbstractC43826c.Play(null, 1, null));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SponsoredBRLVideoContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sponsoredcontent.brl.video.SponsoredBRLVideoContainerKt$SponsoredBRLVideoContainer$5$1", m123675f = "SponsoredBRLVideoContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ur2.g0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f309474d;

        /* renamed from: e */
        public final /* synthetic */ C53122d f309475e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC4371k f309476f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C53122d c53122d, InterfaceC4371k interfaceC4371k, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f309475e = c53122d;
            this.f309476f = interfaceC4371k;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f309475e, this.f309476f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f309474d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f309475e.getPlayerSeekPosition() > 0) {
                this.f309476f.mo70626d0(this.f309475e.getPlayerSeekPosition());
            }
            this.f309475e.m166756p3();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SponsoredBRLVideoContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ur2.g0$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ BrandResultListing f309477d;

        /* renamed from: e */
        public final /* synthetic */ SponsoredContentVideo.Analytics f309478e;

        /* renamed from: f */
        public final /* synthetic */ C37953a f309479f;

        /* renamed from: g */
        public final /* synthetic */ int f309480g;

        /* renamed from: h */
        public final /* synthetic */ Function1<AbstractC37959g, Unit> f309481h;

        /* JADX WARN: Multi-variable type inference failed */
        public d(BrandResultListing brandResultListing, SponsoredContentVideo.Analytics analytics, C37953a c37953a, int i14, Function1<? super AbstractC37959g, Unit> function1) {
            this.f309477d = brandResultListing;
            this.f309478e = analytics;
            this.f309479f = c37953a;
            this.f309480g = i14;
            this.f309481h = function1;
        }

        /* renamed from: h */
        public static final Unit m239019h(SponsoredContentVideo.Analytics analytics, C37953a c37953a, int i14, Function1 function1, AbstractC37959g it) {
            Intrinsics.checkNotNullParameter(it, "it");
            c37953a.m113762a(analytics != null ? analytics.getClientSideAnalytics() : null, String.valueOf(i14), true);
            function1.invoke(new AbstractC37959g.OnClick(null, 1, null));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m239020g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(378882463, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.brl.video.SponsoredBRLVideoContainer.<anonymous> (SponsoredBRLVideoContainer.kt:170)");
            }
            BrandResultListing.CallToAction callToAction = this.f309477d.getCallToAction();
            interfaceC3048a.mo12271u(184474257);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f309478e) | interfaceC3048a.mo12203Q(this.f309479f) | interfaceC3048a.mo12283y(this.f309480g) | interfaceC3048a.mo12268t(this.f309481h);
            final SponsoredContentVideo.Analytics analytics = this.f309478e;
            final C37953a c37953a = this.f309479f;
            final int i15 = this.f309480g;
            final Function1<AbstractC37959g, Unit> function1 = this.f309481h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ur2.h0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C76293g0.d.m239019h(analytics, c37953a, i15, function1, (AbstractC37959g) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C76293g0.m239011t(callToAction, (Function1) objMo12199O, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m239020g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SponsoredBRLVideoContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ur2.g0$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f309482d;

        /* JADX WARN: Multi-variable type inference failed */
        public e(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f309482d = function2;
        }

        /* renamed from: a */
        public final void m239021a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-43431275, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.brl.video.getOverlayContentAttributes.<anonymous> (SponsoredBRLVideoContainer.kt:322)");
            }
            this.f309482d.invoke(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m239021a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final boolean m238972A(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: B */
    public static final InterfaceC53449i1 m238973B() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: C */
    public static final C53122d m238974C(AbstractC78835a viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new C53122d();
    }

    /* renamed from: D */
    public static final Unit m238975D(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        if (z14 != m238980I(interfaceC53449i1)) {
            m238982K(interfaceC53449i1, z14);
        }
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m238976E(C37953a c37953a, int i14, AbstractC74123a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c37953a.m113763c(it, Integer.valueOf(i14));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m238977F(SponsoredContentVideo.Analytics analytics, C37953a c37953a, Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, AbstractC36591b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC36591b.OnSurfaceClick) {
            C37953a.m113761b(c37953a, analytics != null ? analytics.getClientSideAnalytics() : null, null, false, 4, null);
            function1.invoke(new AbstractC37959g.OnClick(null, 1, null));
        } else if (it instanceof AbstractC36591b.OnClick) {
            AbstractC43826c elementType = ((AbstractC36591b.OnClick) it).getElementType();
            if (elementType instanceof AbstractC43826c.AdBadgeButton) {
                interfaceC53449i1.setValue(Boolean.valueOf(!((Boolean) interfaceC53449i1.getValue()).booleanValue()));
            } else if (elementType instanceof AbstractC43826c.Pause) {
                m238985N(interfaceC53449i12, true);
            } else if (elementType instanceof AbstractC43826c.Play) {
                m238985N(interfaceC53449i12, false);
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m238978G(InterfaceC4371k interfaceC4371k, C53122d c53122d, EGDSTeamPlayerStateAttributes playerAttributes) {
        Intrinsics.checkNotNullParameter(playerAttributes, "playerAttributes");
        interfaceC4371k.stop();
        interfaceC4371k.release();
        c53122d.m166754F3(playerAttributes.getCurrentPlaybackPosition());
        c53122d.m166752D3(playerAttributes.getCurrentPlayerVolume());
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m238979H(InterfaceC4371k interfaceC4371k, C53122d c53122d, C30625e it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!interfaceC4371k.mo70615F()) {
            c53122d.m166749A3(new AbstractC43826c.Play(null, 1, null));
        }
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final boolean m238980I(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: J */
    public static final Unit m238981J(BrandResultListing brandResultListing, Modifier modifier, int i14, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m239015x(brandResultListing, modifier, i14, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final void m238982K(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: L */
    public static final InterfaceC53449i1 m238983L() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: M */
    public static final boolean m238984M(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: N */
    public static final void m238985N(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: Q */
    public static final EGDSTeamAdBadgeAttributes m238988Q(BrandResultListing brandResultListing, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-727986438);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-727986438, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.brl.video.getAdBadgeAttributes (SponsoredBRLVideoContainer.kt:365)");
        }
        BrandResultListing.Badge badge = brandResultListing.getBadge();
        SponsoredContentAdBadge sponsoredContentAdBadge = badge != null ? badge.getSponsoredContentAdBadge() : null;
        boolean z14 = brandResultListing.getAdTransparencyTrigger() != null;
        String text = sponsoredContentAdBadge != null ? sponsoredContentAdBadge.getText() : null;
        EGDSTeamAdBadgeAttributes eGDSTeamAdBadgeAttributes = text != null ? new EGDSTeamAdBadgeAttributes(text, sponsoredContentAdBadge.getAccessibility(), false, !z14, z14, C1998d1.m7352o(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null), 4, null) : null;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSTeamAdBadgeAttributes;
    }

    /* renamed from: R */
    public static final CommonVideoPlayerAttributes m238989R() {
        return new CommonVideoPlayerAttributes(new PlayerControlAttributes(0.0f, 1, 1), true, null, null, false, null, 60, null);
    }

    /* renamed from: S */
    public static final EGDSTeamOverlayContentAttributes m238990S(BrandResultListing brandResultListing, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1105121699);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1105121699, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.brl.video.getOverlayContentAttributes (SponsoredBRLVideoContainer.kt:319)");
        }
        EGDSTeamOverlayContentAttributes eGDSTeamOverlayContentAttributes = new EGDSTeamOverlayContentAttributes(null, new EGDSTeamOverlayMidSectionContentAttributes(C76975c.m241308e(-43431275, true, new e(function2), interfaceC3048a, 54)), new EGDSTeamOverlayFooterContentAttributes(null, false, new EGDSTeamPlayerControlsAttributes(true, false, true, null, m238988Q(brandResultListing, interfaceC3048a, i14 & 14), false, z14, 8, null), 1, null), 1, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSTeamOverlayContentAttributes;
    }

    /* renamed from: T */
    public static final EGDSTeamVideoCustomPlayerAttributes m238991T(InterfaceC4223a.a aVar, InterfaceC46184b interfaceC46184b, List<SponsoredContentVideo.AudioDescription> list, List<SponsoredContentVideo.ClosedCaption> list2, boolean z14) {
        ArrayList arrayList;
        SponsoredContentVideo.AudioDescription audioDescription;
        EGDSTeamFileConfig eGDSTeamFileConfigM113787f = (list == null || (audioDescription = (SponsoredContentVideo.AudioDescription) CollectionsKt.firstOrNull(list)) == null) ? null : C37960h.m113787f(audioDescription);
        if (list2 != null) {
            List<SponsoredContentVideo.ClosedCaption> list3 = list2;
            arrayList = new ArrayList(C41064g.m123540y(list3, 10));
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                arrayList.add(C37960h.m113788g((SponsoredContentVideo.ClosedCaption) it.next()));
            }
        } else {
            arrayList = null;
        }
        return new EGDSTeamVideoCustomPlayerAttributes(0, Float.valueOf(1.7777778f), false, false, 1, new EGDSTeamSingleMediaItemConfig("", aVar, null, interfaceC46184b, z14 ? arrayList : null, z14 ? eGDSTeamFileConfigM113787f : null, 4, null), false, 73, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x008b  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m239008q(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<java.lang.Boolean> r20, final z20.AdTransparencyTrigger r21, @org.jetbrains.annotations.NotNull final ms2.C53122d r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ur2.C76293g0.m239008q(n0.i1, z20.d, ms2.d, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: r */
    public static final Unit m239009r(InterfaceC53449i1 interfaceC53449i1, C53122d c53122d, AbstractC22961g interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        if (interaction instanceof AbstractC22961g.OnDismiss) {
            interfaceC53449i1.setValue(Boolean.FALSE);
            c53122d.m166749A3(new AbstractC43826c.Play(null, 1, null));
        } else {
            interfaceC53449i1.setValue(Boolean.TRUE);
        }
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m239010s(InterfaceC53449i1 interfaceC53449i1, AdTransparencyTrigger adTransparencyTrigger, C53122d c53122d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m239008q(interfaceC53449i1, adTransparencyTrigger, c53122d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m239011t(final z20.BrandResultListing.CallToAction r22, kotlin.jvm.functions.Function1<? super js2.AbstractC37959g, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ur2.C76293g0.m239011t(z20.k$e, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: u */
    public static final Unit m239012u(AbstractC37959g it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m239013v(Function1 function1) {
        function1.invoke(new AbstractC37959g.OnClick(null, 1, null));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m239014w(BrandResultListing.CallToAction callToAction, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m239011t(callToAction, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:197:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:201:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01f0  */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m239015x(@org.jetbrains.annotations.NotNull z20.BrandResultListing r51, androidx.compose.p019ui.Modifier r52, int r53, kotlin.jvm.functions.Function1<? super js2.AbstractC37959g, kotlin.Unit> r54, androidx.compose.runtime.InterfaceC3048a r55, final int r56, final int r57) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ur2.C76293g0.m239015x(z20.k, androidx.compose.ui.Modifier, int, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: y */
    public static final Unit m239016y(AbstractC37959g it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final InterfaceC53449i1 m239017z() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }
}
