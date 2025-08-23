package os2;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.media3.datasource.InterfaceC4223a;
import androidx.media3.exoplayer.InterfaceC4371k;
import androidx.view.AbstractC4126q;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import jf3.AbstractC36591b;
import js2.AbstractC37959g;
import js2.C37953a;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.C53513x2;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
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
import ns2.C56000e;
import p200e5.C24023t;
import p425m5.InterfaceC46184b;
import p692w4.AbstractC78835a;
import xv3.InterfaceC84103o0;
import z20.AdTransparencyTrigger;
import z20.SponsoredContentAdBadge;

/* compiled from: TravelAdsQuickViewVideoContainer.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001ax\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022#\b\u0002\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u000f\u0010\u0015\u001a\u00020\u0014H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a-\u0010\u0018\u001a\u00020\u00172\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a'\u0010!\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0003¢\u0006\u0004\b!\u0010\"\u001a/\u0010$\u001a\u0004\u0018\u00010#2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b$\u0010%¨\u0006(²\u0006\u000e\u0010\u001f\u001a\u00020\u001e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010&\u001a\u00020\u001e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010'\u001a\u00020\u001e8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "propertyId", "", "searchResultIndex", "videoUrl", "Lz20/d;", "adTransparencyTrigger", "Lz20/x1;", "adBadge", "contentDescription", "Lkotlin/Function1;", "Ljs2/g;", "Lkotlin/ParameterName;", "name", "interaction", "", "j", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;ILjava/lang/String;Lz20/d;Lz20/x1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lkr1/a;", "C", "()Lkr1/a;", "Llf3/f;", "D", "(Lz20/x1;Lz20/d;Ljava/lang/String;Landroidx/compose/runtime/a;I)Llf3/f;", "Landroidx/media3/datasource/a$a;", "factory", "Lm5/b;", "analyticsListener", "", "isPlayerPausedByUser", "Llf3/q;", "E", "(Landroidx/media3/datasource/a$a;Lm5/b;Z)Llf3/q;", "Llf3/b;", "B", "(Lz20/x1;Lz20/d;Ljava/lang/String;Landroidx/compose/runtime/a;I)Llf3/b;", "playerIsVisible", "resumeVideoPlayback", "sponsored-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: os2.j */
/* loaded from: classes2.dex */
public final class C58326j {

    /* compiled from: TravelAdsQuickViewVideoContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sponsoredcontent.video.lodging.quickview.TravelAdsQuickViewVideoContainerKt$TravelAdsQuickViewVideoContainer$5$1", m123675f = "TravelAdsQuickViewVideoContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: os2.j$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f232102d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC4371k f232103e;

        /* renamed from: f */
        public final /* synthetic */ C53122d f232104f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f232105g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f232106h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC4371k interfaceC4371k, C53122d c53122d, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f232103e = interfaceC4371k;
            this.f232104f = c53122d;
            this.f232105g = interfaceC53449i1;
            this.f232106h = interfaceC53449i12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f232103e, this.f232104f, this.f232105g, this.f232106h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f232102d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (C58326j.m182538x(this.f232105g) && !this.f232103e.mo70615F() && !C58326j.m182536v(this.f232106h)) {
                this.f232104f.m166749A3(new AbstractC43826c.Play(null, 1, null));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TravelAdsQuickViewVideoContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sponsoredcontent.video.lodging.quickview.TravelAdsQuickViewVideoContainerKt$TravelAdsQuickViewVideoContainer$6$1", m123675f = "TravelAdsQuickViewVideoContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: os2.j$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f232107d;

        /* renamed from: e */
        public final /* synthetic */ C53122d f232108e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC4371k f232109f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C53122d c53122d, InterfaceC4371k interfaceC4371k, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f232108e = c53122d;
            this.f232109f = interfaceC4371k;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f232108e, this.f232109f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f232107d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f232108e.getPlayerSeekPosition() > 0) {
                this.f232109f.mo70626d0(this.f232108e.getPlayerSeekPosition());
            }
            this.f232108e.m166756p3();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TravelAdsQuickViewVideoContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: os2.j$c */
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

    /* compiled from: TravelAdsQuickViewVideoContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: os2.j$d */
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<Integer, Unit> {
        public d(Object obj) {
            super(1, obj, C53122d.class, "setCompletedLoops", "setCompletedLoops(I)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(int i14) {
            ((C53122d) this.receiver).m166751C3(i14);
        }
    }

    /* compiled from: TravelAdsQuickViewVideoContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: os2.j$e */
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function0<Integer> {
        public e(Object obj) {
            super(0, obj, C53122d.class, "getCompletedLoops", "getCompletedLoops()I", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(((C53122d) this.receiver).getCompletedLoops());
        }
    }

    /* renamed from: B */
    public static final EGDSTeamAdBadgeAttributes m182511B(SponsoredContentAdBadge sponsoredContentAdBadge, AdTransparencyTrigger adTransparencyTrigger, String str, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(714964841);
        if (C3049b.m12463J()) {
            C3049b.m12472S(714964841, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.video.lodging.quickview.getAdBadgeAttributes (TravelAdsQuickViewVideoContainer.kt:286)");
        }
        if ((sponsoredContentAdBadge != null ? sponsoredContentAdBadge.getText() : null) == null) {
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return null;
        }
        String text = sponsoredContentAdBadge.getText();
        if (text == null) {
            text = "";
        }
        String str2 = text;
        boolean z14 = adTransparencyTrigger != null;
        EGDSTeamAdBadgeAttributes eGDSTeamAdBadgeAttributes = new EGDSTeamAdBadgeAttributes(str2, str, false, !z14, z14, C1998d1.m7352o(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null), 4, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSTeamAdBadgeAttributes;
    }

    /* renamed from: C */
    public static final CommonVideoPlayerAttributes m182512C() {
        return new CommonVideoPlayerAttributes(new PlayerControlAttributes(0.0f, 1, 1), true, null, null, false, null, 60, null);
    }

    /* renamed from: D */
    public static final EGDSTeamOverlayContentAttributes m182513D(SponsoredContentAdBadge sponsoredContentAdBadge, AdTransparencyTrigger adTransparencyTrigger, String str, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1904684591);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1904684591, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.video.lodging.quickview.getOverlayContentAttributes (TravelAdsQuickViewVideoContainer.kt:245)");
        }
        EGDSTeamOverlayContentAttributes eGDSTeamOverlayContentAttributes = new EGDSTeamOverlayContentAttributes(null, null, new EGDSTeamOverlayFooterContentAttributes(null, false, new EGDSTeamPlayerControlsAttributes(true, false, true, null, m182511B(sponsoredContentAdBadge, adTransparencyTrigger, str, interfaceC3048a, i14 & 1022), false, 8, null), 1, null), 3, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSTeamOverlayContentAttributes;
    }

    /* renamed from: E */
    public static final EGDSTeamVideoCustomPlayerAttributes m182514E(InterfaceC4223a.a aVar, InterfaceC46184b interfaceC46184b, boolean z14) {
        return new EGDSTeamVideoCustomPlayerAttributes(0, null, !z14, false, 1, new EGDSTeamSingleMediaItemConfig("", aVar, (C24023t.d) null, interfaceC46184b, 4, (DefaultConstructorMarker) null), false, 75, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:200:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0119  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m182524j(androidx.compose.p019ui.Modifier r44, @org.jetbrains.annotations.NotNull final java.lang.String r45, final int r46, @org.jetbrains.annotations.NotNull final java.lang.String r47, final z20.AdTransparencyTrigger r48, z20.SponsoredContentAdBadge r49, java.lang.String r50, kotlin.jvm.functions.Function1<? super js2.AbstractC37959g, kotlin.Unit> r51, androidx.compose.runtime.InterfaceC3048a r52, final int r53, final int r54) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: os2.C58326j.m182524j(androidx.compose.ui.Modifier, java.lang.String, int, java.lang.String, z20.d, z20.x1, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m182525k(AbstractC37959g it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final boolean m182526l(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: m */
    public static final void m182527m(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: n */
    public static final C53122d m182528n(AbstractC78835a viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new C53122d();
    }

    /* renamed from: o */
    public static final Unit m182529o(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m182539y(interfaceC53449i1, z14);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m182530p(C53122d c53122d, InterfaceC4371k interfaceC4371k, final InterfaceC53449i1 interfaceC53449i1, AbstractC4126q.a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        c53122d.m166765z3(event, interfaceC4371k, m182526l(interfaceC53449i1), new Function1() { // from class: os2.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C58326j.m182531q(interfaceC53449i1, ((Boolean) obj).booleanValue());
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m182531q(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m182527m(interfaceC53449i1, z14);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: r */
    public static final Unit m182532r(C37953a c37953a, Void r94, Function1 function1, C56000e c56000e, InterfaceC53449i1 interfaceC53449i1, AbstractC36591b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC36591b.OnSurfaceClick) {
            C37953a.m113761b(c37953a, (ClientSideAnalytics) r94, null, false, 4, null);
            function1.invoke(new AbstractC37959g.OnClick(null, 1, null));
        } else if (it instanceof AbstractC36591b.OnClick) {
            AbstractC36591b.OnClick onClick = (AbstractC36591b.OnClick) it;
            AbstractC43826c elementType = onClick.getElementType();
            if (elementType instanceof AbstractC43826c.Pause) {
                m182537w(interfaceC53449i1, true);
            } else if (elementType instanceof AbstractC43826c.Play) {
                m182537w(interfaceC53449i1, false);
            }
            c56000e.m174788d(onClick);
        }
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m182533s(InterfaceC4371k interfaceC4371k, C53122d c53122d, EGDSTeamPlayerStateAttributes playerAttributes) {
        Intrinsics.checkNotNullParameter(playerAttributes, "playerAttributes");
        interfaceC4371k.stop();
        interfaceC4371k.release();
        c53122d.m166754F3(playerAttributes.getCurrentPlaybackPosition());
        c53122d.m166752D3(playerAttributes.getCurrentPlayerVolume());
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final InterfaceC53449i1 m182534t() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: u */
    public static final Unit m182535u(Modifier modifier, String str, int i14, String str2, AdTransparencyTrigger adTransparencyTrigger, SponsoredContentAdBadge sponsoredContentAdBadge, String str3, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m182524j(modifier, str, i14, str2, adTransparencyTrigger, sponsoredContentAdBadge, str3, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final boolean m182536v(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: w */
    public static final void m182537w(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: x */
    public static final boolean m182538x(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: y */
    public static final void m182539y(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }
}
