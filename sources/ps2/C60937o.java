package ps2;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.media3.datasource.InterfaceC4223a;
import androidx.media3.exoplayer.InterfaceC4371k;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.sponsoredcontent.C9479R;
import du3.C23268a;
import gs2.EnumC30624d;
import gs2.MeSoTravelAdSrpVideoSignal;
import jf3.AbstractC36591b;
import js2.AbstractC37959g;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kr1.CommonVideoPlayerAttributes;
import kr1.PlayerControlAttributes;
import lf3.AbstractC43826c;
import lf3.EGDSTeamAdBadgeAttributes;
import lf3.EGDSTeamOverlayContentAttributes;
import lf3.EGDSTeamOverlayFooterContentAttributes;
import lf3.EGDSTeamPlayerControlsAttributes;
import lf3.EGDSTeamPlayerStateAttributes;
import lf3.EGDSTeamSingleMediaItemConfig;
import lf3.EGDSTeamVideoCustomPlayerAttributes;
import ms2.C53122d;
import ns2.AbstractC55999d;
import ns2.C56000e;
import p200e5.C24023t;
import p425m5.InterfaceC46184b;
import p607t1.C71330i;
import p692w4.AbstractC78835a;
import vj0.InterfaceC77835d;
import xv3.InterfaceC84103o0;
import z20.AdTransparencyButton;
import z20.AdTransparencyTrigger;
import z20.SponsoredContentAdBadge;

/* compiled from: TravelAdsSrpVideoContainer.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aF\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022#\b\u0002\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a)\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a#\u0010 \u001a\u00020\u001f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0003¢\u0006\u0004\b \u0010!¨\u0006&²\u0006\u000e\u0010\"\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010#\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0015\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010$\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010%\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lns2/d$a;", "travelAdsSrpData", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Ljs2/g;", "Lkotlin/ParameterName;", "name", "interaction", "", "o", "(Lns2/d$a;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lkr1/a;", "O", "()Lkr1/a;", "Llf3/f;", "P", "(Lns2/d$a;Landroidx/compose/runtime/a;I)Llf3/f;", "Landroidx/media3/datasource/a$a;", "factory", "", "autoPlay", "Lm5/b;", "analyticsListener", "Llf3/q;", "Q", "(Landroidx/media3/datasource/a$a;ZLm5/b;)Llf3/q;", "Lz20/x1;", "adBadge", "Lz20/d;", "adButton", "Llf3/b;", "N", "(Lz20/x1;Lz20/d;Landroidx/compose/runtime/a;I)Llf3/b;", "showThumbnail", "showBuffering", "isPausedBySignal", "isPausedByVisibility", "sponsored-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ps2.o */
/* loaded from: classes2.dex */
public final class C60937o {

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ps2.o$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f242533d;

        /* renamed from: e */
        public /* synthetic */ Object f242534e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f242535f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f242536g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f242537h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f242538i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f242535f = interfaceC77835d;
            this.f242536g = coroutineContext;
            this.f242537h = function1;
            this.f242538i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f242535f, this.f242536g, this.f242537h, this.f242538i, continuation);
            aVar.f242534e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f242533d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f242534e;
            this.f242535f.subscribe(Reflection.m123839c(MeSoTravelAdSrpVideoSignal.class), interfaceC84103o0, this.f242536g, this.f242537h, this.f242538i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TravelAdsSrpVideoContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sponsoredcontent.video.lodging.srp.TravelAdsSrpVideoContainerKt$TravelAdsSrpVideoContainer$6$1", m123675f = "TravelAdsSrpVideoContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ps2.o$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f242539d;

        /* renamed from: e */
        public final /* synthetic */ C53122d f242540e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC4371k f242541f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C53122d c53122d, InterfaceC4371k interfaceC4371k, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f242540e = c53122d;
            this.f242541f = interfaceC4371k;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f242540e, this.f242541f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f242539d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f242540e.getPlayerSeekPosition() > 0) {
                this.f242541f.mo70626d0(this.f242540e.getPlayerSeekPosition());
            }
            this.f242540e.m166756p3();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TravelAdsSrpVideoContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ps2.o$c */
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function0<Integer> {
        public c(Object obj) {
            super(0, obj, C53122d.class, "getCompletedLoops", "getCompletedLoops()I", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(((C53122d) this.receiver).getCompletedLoops());
        }
    }

    /* compiled from: TravelAdsSrpVideoContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ps2.o$d */
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function0<Integer> {
        public d(Object obj) {
            super(0, obj, C53122d.class, "getCompletedLoops", "getCompletedLoops()I", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(((C53122d) this.receiver).getCompletedLoops());
        }
    }

    /* renamed from: A */
    public static final Unit m190315A(C53122d c53122d, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, int i14) {
        c53122d.m166751C3(i14);
        if (i14 == 1) {
            m190324J(interfaceC53449i1, true);
            m190327M(interfaceC53449i12, false);
            c53122d.m166749A3(new AbstractC43826c.Pause(null, 1, null));
            c53122d.m166754F3(0L);
        }
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m190316B(C53122d c53122d, InterfaceC4371k interfaceC4371k, InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m190355x(interfaceC53449i1, c53122d.m166755G3(interfaceC4371k, z14, m190354w(interfaceC53449i1)));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final InterfaceC53449i1 m190317C() {
        return C53513x2.m167685f(Boolean.TRUE, null, 2, null);
    }

    /* renamed from: D */
    public static final Unit m190318D(Function1 function1, C56000e c56000e, InterfaceC53449i1 interfaceC53449i1, AbstractC36591b videoAction) {
        Intrinsics.checkNotNullParameter(videoAction, "videoAction");
        if (videoAction instanceof AbstractC36591b.OnSurfaceClick) {
            function1.invoke(new AbstractC37959g.OnClick(null, 1, null));
        } else if (videoAction instanceof AbstractC36591b.OnClick) {
            AbstractC36591b.OnClick onClick = (AbstractC36591b.OnClick) videoAction;
            AbstractC43826c elementType = onClick.getElementType();
            if (elementType instanceof AbstractC43826c.Pause) {
                m190350s(interfaceC53449i1, false);
            } else if (elementType instanceof AbstractC43826c.Play) {
                m190350s(interfaceC53449i1, true);
            }
            c56000e.m174788d(onClick);
        }
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m190319E(C53122d c53122d, InterfaceC4371k interfaceC4371k, InterfaceC53449i1 interfaceC53449i1, EGDSTeamPlayerStateAttributes playerAttributes) {
        Intrinsics.checkNotNullParameter(playerAttributes, "playerAttributes");
        if (!m190323I(interfaceC53449i1)) {
            c53122d.m166754F3(playerAttributes.getCurrentPlaybackPosition());
        }
        interfaceC4371k.stop();
        interfaceC4371k.release();
        c53122d.m166752D3(playerAttributes.getCurrentPlayerVolume());
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m190320F(C53122d c53122d, C56000e c56000e, InterfaceC53449i1 interfaceC53449i1) {
        m190324J(interfaceC53449i1, false);
        c53122d.m166749A3(new AbstractC43826c.Play(null, 1, null));
        c56000e.m174787c();
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m190321G(C53122d c53122d, InterfaceC4371k interfaceC4371k, InterfaceC53449i1 interfaceC53449i1, MeSoTravelAdSrpVideoSignal it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m190352u(interfaceC53449i1, c53122d.m166755G3(interfaceC4371k, it.getPayload() == EnumC30624d.f114462e, m190351t(interfaceC53449i1)));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m190322H(AbstractC55999d.a aVar, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m190346o(aVar, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final boolean m190323I(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: J */
    public static final void m190324J(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: K */
    public static final InterfaceC53449i1 m190325K() {
        return C53513x2.m167685f(Boolean.TRUE, null, 2, null);
    }

    /* renamed from: L */
    public static final boolean m190326L(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: M */
    public static final void m190327M(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: N */
    public static final EGDSTeamAdBadgeAttributes m190328N(SponsoredContentAdBadge sponsoredContentAdBadge, AdTransparencyTrigger adTransparencyTrigger, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        String text;
        String strM223057b;
        String str;
        AdTransparencyTrigger.AdTransparencyButton adTransparencyButton;
        interfaceC3048a.mo12271u(1113991710);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1113991710, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.video.lodging.srp.getAdBadgeAttributes (TravelAdsSrpVideoContainer.kt:293)");
        }
        boolean z14 = adTransparencyTrigger != null;
        if (z14) {
            interfaceC3048a.mo12271u(800961178);
            AdTransparencyButton adTransparencyButton2 = (adTransparencyTrigger == null || (adTransparencyButton = adTransparencyTrigger.getAdTransparencyButton()) == null) ? null : adTransparencyButton.getAdTransparencyButton();
            strM223057b = adTransparencyButton2 != null ? adTransparencyButton2.getPrimary() : null;
            if (strM223057b == null) {
                strM223057b = C71330i.m223057b(C9479R.string.ad_badge_label_fallback, interfaceC3048a, 0);
            }
            text = adTransparencyButton2 != null ? adTransparencyButton2.getAccessibility() : null;
            interfaceC3048a.mo12262r();
            str = text;
        } else {
            interfaceC3048a.mo12271u(801177682);
            text = sponsoredContentAdBadge != null ? sponsoredContentAdBadge.getText() : null;
            strM223057b = text == null ? C71330i.m223057b(C9479R.string.ad_badge_label_fallback, interfaceC3048a, 0) : text;
            interfaceC3048a.mo12262r();
            str = strM223057b;
        }
        EGDSTeamAdBadgeAttributes eGDSTeamAdBadgeAttributes = new EGDSTeamAdBadgeAttributes(strM223057b, str, false, !z14, z14, C1998d1.m7352o(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null), 4, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSTeamAdBadgeAttributes;
    }

    /* renamed from: O */
    public static final CommonVideoPlayerAttributes m190329O() {
        return new CommonVideoPlayerAttributes(new PlayerControlAttributes(0.0f, 1, 1), true, null, null, false, null, 60, null);
    }

    /* renamed from: P */
    public static final EGDSTeamOverlayContentAttributes m190330P(AbstractC55999d.a aVar, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-758540840);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-758540840, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.video.lodging.srp.getOverlayContentAttributes (TravelAdsSrpVideoContainer.kt:253)");
        }
        EGDSTeamOverlayContentAttributes eGDSTeamOverlayContentAttributes = new EGDSTeamOverlayContentAttributes(null, null, new EGDSTeamOverlayFooterContentAttributes(null, false, new EGDSTeamPlayerControlsAttributes(true, false, false, null, m190328N(aVar.getVideoContainer().getTravelAdVideo().getAdBadge(), aVar.getVideoContainer().getTravelAdVideo().getAdButton(), interfaceC3048a, 0), false, 8, null), 1, null), 3, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSTeamOverlayContentAttributes;
    }

    /* renamed from: Q */
    public static final EGDSTeamVideoCustomPlayerAttributes m190331Q(InterfaceC4223a.a aVar, boolean z14, InterfaceC46184b interfaceC46184b) {
        return new EGDSTeamVideoCustomPlayerAttributes(2, null, z14, false, 1, new EGDSTeamSingleMediaItemConfig("", aVar, (C24023t.d) null, interfaceC46184b, 4, (DefaultConstructorMarker) null), false, 74, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0530  */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01dd  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m190346o(@org.jetbrains.annotations.NotNull final ns2.AbstractC55999d.a r31, androidx.compose.p019ui.Modifier r32, kotlin.jvm.functions.Function1<? super js2.AbstractC37959g, kotlin.Unit> r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ps2.C60937o.m190346o(ns2.d$a, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m190347p(AbstractC37959g it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final InterfaceC53449i1 m190348q() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: r */
    public static final boolean m190349r(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: s */
    public static final void m190350s(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: t */
    public static final boolean m190351t(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: u */
    public static final void m190352u(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: v */
    public static final InterfaceC53449i1 m190353v() {
        return C53513x2.m167685f(Boolean.TRUE, null, 2, null);
    }

    /* renamed from: w */
    public static final boolean m190354w(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: x */
    public static final void m190355x(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: y */
    public static final C53122d m190356y(AbstractC78835a viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new C53122d();
    }

    /* renamed from: z */
    public static final Unit m190357z(InterfaceC53449i1 interfaceC53449i1) {
        m190324J(interfaceC53449i1, false);
        return Unit.f159932a;
    }
}
