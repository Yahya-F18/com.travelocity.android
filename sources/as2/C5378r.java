package as2;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.media3.datasource.InterfaceC4223a;
import androidx.media3.exoplayer.InterfaceC4371k;
import as2.C5378r;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.C9064R;
import com.p063eg.shareduicomponents.sponsoredcontent.C9479R;
import jf3.AbstractC36591b;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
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
import lf3.EGDSTeamOverlayMidSectionContentAttributes;
import lf3.EGDSTeamPlayerControlsAttributes;
import lf3.EGDSTeamPlayerStateAttributes;
import lf3.EGDSTeamSingleMediaItemConfig;
import lf3.EGDSTeamVideoCustomPlayerAttributes;
import ms2.C53121c;
import ms2.C53122d;
import p200e5.C24023t;
import p425m5.InterfaceC46184b;
import p607t1.C71330i;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import qr2.EnumC62975a;
import z20.AdTransparencyButton;
import z20.AdTransparencyTrigger;
import z20.MarqueeSponsoredContent;

/* compiled from: MarqueeVideoPlayerContainer.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aF\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022#\b\u0002\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u000f\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a:\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a+\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a;\u0010 \u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u00152\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u001fH\u0003¢\u0006\u0004\b \u0010!\u001a\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b#\u0010$¨\u0006'²\u0006\u000e\u0010\u0016\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010%\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010&\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lz20/b1;", "marqueeSponsoredContent", "Lkotlin/Function1;", "Lqr2/a;", "Lkotlin/ParameterName;", "name", "actionLocation", "", "interaction", "p", "(Landroidx/compose/ui/Modifier;Lz20/b1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lkr1/a;", "N", "()Lkr1/a;", "Llf3/f;", "O", "(Lz20/b1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Llf3/f;", "Landroidx/media3/datasource/a$a;", "factory", "", "autoPlay", "Lm5/b;", "analyticsListener", "Llf3/q;", "P", "(Landroidx/media3/datasource/a$a;ZLm5/b;)Llf3/q;", "", "imageUrl", "showBuffering", "Lkotlin/Function0;", "J", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Llf3/b;", "M", "(Lz20/b1;Landroidx/compose/runtime/a;I)Llf3/b;", "isPausedByVisibility", "showThumbnail", "sponsored-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: as2.r */
/* loaded from: classes2.dex */
public final class C5378r {

    /* compiled from: MarqueeVideoPlayerContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as2.r$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Integer> {
        public a(Object obj) {
            super(0, obj, C53122d.class, "getCompletedLoops", "getCompletedLoops()I", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(((C53122d) this.receiver).getCompletedLoops());
        }
    }

    /* compiled from: MarqueeVideoPlayerContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as2.r$b */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function0<Integer> {
        public b(Object obj) {
            super(0, obj, C53122d.class, "getCompletedLoops", "getCompletedLoops()I", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(((C53122d) this.receiver).getCompletedLoops());
        }
    }

    /* compiled from: MarqueeVideoPlayerContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: as2.r$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ MarqueeSponsoredContent.CallToAction f29060d;

        /* renamed from: e */
        public final /* synthetic */ Function1<EnumC62975a, Unit> f29061e;

        /* JADX WARN: Multi-variable type inference failed */
        public c(MarqueeSponsoredContent.CallToAction callToAction, Function1<? super EnumC62975a, Unit> function1) {
            this.f29060d = callToAction;
            this.f29061e = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m25055h(Function1 function1) {
            function1.invoke(EnumC62975a.f251220e);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m25056g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1362573332, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.marquee.video.getOverlayContentAttributes.<anonymous>.<anonymous> (MarqueeVideoPlayerContainer.kt:232)");
            }
            String primary = this.f29060d.getEgdsOverlayButton().getPrimary();
            interfaceC3048a.mo12271u(-1646445061);
            if (primary == null) {
                primary = ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getString(C9064R.string.reserve_button);
                Intrinsics.checkNotNullExpressionValue(primary, "getString(...)");
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-1646437761);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f29061e);
            final Function1<EnumC62975a, Unit> function1 = this.f29061e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: as2.s
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C5378r.c.m25055h(function1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C53121c.m166744c(primary, (Function0) objMo12199O, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m25056g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m25010A(C53122d c53122d, InterfaceC4371k interfaceC4371k, InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m25045t(interfaceC53449i1, c53122d.m166755G3(interfaceC4371k, z14, m25044s(interfaceC53449i1)));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m25011B(Function1 function1, InterfaceC53449i1 interfaceC53449i1, C5362b c5362b, InterfaceC53449i1 interfaceC53449i12, AbstractC36591b videoAction) {
        Intrinsics.checkNotNullParameter(videoAction, "videoAction");
        if (videoAction instanceof AbstractC36591b.OnSurfaceClick) {
            function1.invoke(EnumC62975a.f251220e);
        } else if (videoAction instanceof AbstractC36591b.OnClick) {
            AbstractC36591b.OnClick onClick = (AbstractC36591b.OnClick) videoAction;
            AbstractC43826c elementType = onClick.getElementType();
            if (elementType instanceof AbstractC43826c.AdBadgeButton) {
                interfaceC53449i1.setValue(Boolean.valueOf(!((Boolean) interfaceC53449i1.getValue()).booleanValue()));
            } else if (elementType instanceof AbstractC43826c.Pause) {
                m25043r(interfaceC53449i12, false);
            } else if (elementType instanceof AbstractC43826c.Play) {
                m25043r(interfaceC53449i12, true);
            }
            c5362b.m25009c(onClick);
        }
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m25012C(InterfaceC4371k interfaceC4371k, C53122d c53122d, EGDSTeamPlayerStateAttributes playerAttributes) {
        Intrinsics.checkNotNullParameter(playerAttributes, "playerAttributes");
        interfaceC4371k.stop();
        interfaceC4371k.release();
        c53122d.m166754F3(playerAttributes.getCurrentPlaybackPosition());
        c53122d.m166752D3(playerAttributes.getCurrentPlayerVolume());
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m25013D(Function1 function1) {
        function1.invoke(EnumC62975a.f251220e);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m25014E(Modifier modifier, MarqueeSponsoredContent marqueeSponsoredContent, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m25041p(modifier, marqueeSponsoredContent, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final InterfaceC53449i1 m25015F() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: G */
    public static final C53122d m25016G(AbstractC78835a viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new C53122d();
    }

    /* renamed from: H */
    public static final InterfaceC53449i1 m25017H() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: I */
    public static final boolean m25018I(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m25019J(androidx.compose.p019ui.Modifier r24, final java.lang.String r25, boolean r26, kotlin.jvm.functions.Function0<kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 449
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: as2.C5378r.m25019J(androidx.compose.ui.Modifier, java.lang.String, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: K */
    public static final Unit m25020K() {
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m25021L(Modifier modifier, String str, boolean z14, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m25019J(modifier, str, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final EGDSTeamAdBadgeAttributes m25022M(MarqueeSponsoredContent marqueeSponsoredContent, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        String text;
        String primary;
        String str;
        AdTransparencyTrigger adTransparencyTrigger;
        AdTransparencyTrigger.AdTransparencyButton adTransparencyButton;
        interfaceC3048a.mo12271u(-1956788038);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1956788038, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.marquee.video.getAdBadgeAttributes (MarqueeVideoPlayerContainer.kt:301)");
        }
        boolean z14 = marqueeSponsoredContent.getAdTransparencyTrigger() != null;
        if (z14) {
            interfaceC3048a.mo12271u(-158441676);
            MarqueeSponsoredContent.AdTransparencyTrigger adTransparencyTrigger2 = marqueeSponsoredContent.getAdTransparencyTrigger();
            AdTransparencyButton adTransparencyButton2 = (adTransparencyTrigger2 == null || (adTransparencyTrigger = adTransparencyTrigger2.getAdTransparencyTrigger()) == null || (adTransparencyButton = adTransparencyTrigger.getAdTransparencyButton()) == null) ? null : adTransparencyButton.getAdTransparencyButton();
            primary = adTransparencyButton2 != null ? adTransparencyButton2.getPrimary() : null;
            if (primary == null) {
                primary = C71330i.m223057b(C9479R.string.ad_badge_label_fallback, interfaceC3048a, 0);
            }
            text = adTransparencyButton2 != null ? adTransparencyButton2.getAccessibility() : null;
            interfaceC3048a.mo12262r();
            str = text;
        } else {
            interfaceC3048a.mo12271u(-158154337);
            MarqueeSponsoredContent.Badge badge = marqueeSponsoredContent.getBadge();
            text = badge != null ? badge.getText() : null;
            if (text == null) {
                text = C71330i.m223057b(C9479R.string.ad_badge_label_fallback, interfaceC3048a, 0);
            }
            primary = text;
            interfaceC3048a.mo12262r();
            str = primary;
        }
        EGDSTeamAdBadgeAttributes eGDSTeamAdBadgeAttributes = new EGDSTeamAdBadgeAttributes(primary, str, false, !z14, z14, C1998d1.m7352o(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null), 4, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSTeamAdBadgeAttributes;
    }

    /* renamed from: N */
    public static final CommonVideoPlayerAttributes m25023N() {
        return new CommonVideoPlayerAttributes(new PlayerControlAttributes(0.0f, 1, 1), true, null, null, false, null, 60, null);
    }

    /* renamed from: O */
    public static final EGDSTeamOverlayContentAttributes m25024O(MarqueeSponsoredContent marqueeSponsoredContent, Function1<? super EnumC62975a, Unit> function1, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1836578085);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1836578085, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.marquee.video.getOverlayContentAttributes (MarqueeVideoPlayerContainer.kt:227)");
        }
        MarqueeSponsoredContent.CallToAction callToAction = marqueeSponsoredContent.getCallToAction();
        interfaceC3048a.mo12271u(748411649);
        EGDSTeamOverlayMidSectionContentAttributes eGDSTeamOverlayMidSectionContentAttributes = callToAction == null ? null : new EGDSTeamOverlayMidSectionContentAttributes(C76975c.m241308e(-1362573332, true, new c(callToAction, function1), interfaceC3048a, 54));
        interfaceC3048a.mo12262r();
        EGDSTeamOverlayContentAttributes eGDSTeamOverlayContentAttributes = new EGDSTeamOverlayContentAttributes(null, eGDSTeamOverlayMidSectionContentAttributes, new EGDSTeamOverlayFooterContentAttributes(null, false, new EGDSTeamPlayerControlsAttributes(true, false, true, null, m25022M(marqueeSponsoredContent, interfaceC3048a, i14 & 14), false, 8, null), 1, null), 1, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSTeamOverlayContentAttributes;
    }

    /* renamed from: P */
    public static final EGDSTeamVideoCustomPlayerAttributes m25025P(InterfaceC4223a.a aVar, boolean z14, InterfaceC46184b interfaceC46184b) {
        return new EGDSTeamVideoCustomPlayerAttributes(0, Float.valueOf(1.7777778f), z14, false, 1, new EGDSTeamSingleMediaItemConfig("", aVar, (C24023t.d) null, interfaceC46184b, 4, (DefaultConstructorMarker) null), false, 73, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d6  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m25041p(androidx.compose.p019ui.Modifier r33, @org.jetbrains.annotations.NotNull final z20.MarqueeSponsoredContent r34, kotlin.jvm.functions.Function1<? super qr2.EnumC62975a, kotlin.Unit> r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 1205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: as2.C5378r.m25041p(androidx.compose.ui.Modifier, z20.b1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m25042q(EnumC62975a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m25043r(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: s */
    public static final boolean m25044s(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: t */
    public static final void m25045t(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: u */
    public static final InterfaceC53449i1 m25046u() {
        return C53513x2.m167685f(Boolean.TRUE, null, 2, null);
    }

    /* renamed from: v */
    public static final boolean m25047v(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: w */
    public static final void m25048w(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: x */
    public static final Unit m25049x(Modifier modifier, MarqueeSponsoredContent marqueeSponsoredContent, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m25041p(modifier, marqueeSponsoredContent, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m25050y(InterfaceC53449i1 interfaceC53449i1) {
        m25048w(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m25051z(C53122d c53122d, int i14) {
        c53122d.m166751C3(i14);
        return Unit.f159932a;
    }
}
