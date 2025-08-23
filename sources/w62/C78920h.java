package w62;

import androidx.compose.foundation.pager.PagerState;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import du3.C23268a;
import ge.EgdsGraphicText;
import ge.EgdsPlainText;
import ge.EgdsStylizedText;
import ge.EgdsTextWrapper;
import io.ably.lib.transport.Defaults;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md3.EnumC52075c;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import p724x1.SpanStyle;
import qr1.C62963h;
import s72.C68038n;
import us.HomeCard;
import us.HomeOverlayButton;
import us.HomeUiPrimaryButton;
import us.HomeUiSecondaryButton;

/* compiled from: CommonElements.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u001a&\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0080@¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a)\u0010\u0011\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a[\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u001328\u0010\u001c\u001a4\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0015\u0012\u0013\u0018\u00010\u001a¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00050\u00152\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 \u001a[\u0010\"\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020!28\u0010\u001c\u001a4\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0015\u0012\u0013\u0018\u00010\u001a¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00050\u00152\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\"\u0010#\u001a!\u0010&\u001a\u00020\u00012\b\u0010$\u001a\u0004\u0018\u00010\b2\u0006\u0010%\u001a\u00020\u0001H\u0001¢\u0006\u0004\b&\u0010'\u001a!\u0010)\u001a\u00020\u00012\b\u0010\u0014\u001a\u0004\u0018\u00010(2\u0006\u0010%\u001a\u00020\u0001H\u0001¢\u0006\u0004\b)\u0010*\u001a!\u0010,\u001a\u00020\u00012\b\u0010+\u001a\u0004\u0018\u00010\u00162\u0006\u0010%\u001a\u00020\u0001H\u0001¢\u0006\u0004\b,\u0010-\u001a\u0013\u0010.\u001a\u00020\u0003*\u00020\fH\u0002¢\u0006\u0004\b.\u0010/¨\u00060"}, m122960d2 = {"Landroidx/compose/foundation/pager/PagerState;", "", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "", "animatedScroll", "", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/foundation/pager/PagerState;IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lge/sa;", "Lx1/d;", "r", "(Lge/sa;)Lx1/d;", "Lus/f;", "card", "showPlaceIcon", "Lmd3/c;", "egdsTextTheme", "p", "(Lus/f;ZLmd3/c;Landroidx/compose/runtime/a;II)V", "Lus/y0;", "button", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "url", "Lke/l;", "analytics", "onClick", "Landroidx/compose/ui/Modifier;", "modifier", "l", "(Lus/y0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lus/t0;", "h", "(Lus/t0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "egdsHomeText", "default", "w", "(Lge/sa;ILandroidx/compose/runtime/a;I)I", "Lus/a0;", "s", "(Lus/a0;ILandroidx/compose/runtime/a;I)I", "token", "u", "(Ljava/lang/String;ILandroidx/compose/runtime/a;I)I", "t", "(Lus/f;)Z", "global-navigation_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: w62.h */
/* loaded from: classes19.dex */
public final class C78920h {
    /* JADX WARN: Removed duplicated region for block: B:40:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m247754h(@org.jetbrains.annotations.NotNull final us.HomeUiPrimaryButton r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super ke.ClientSideAnalytics, kotlin.Unit> r24, androidx.compose.p019ui.Modifier r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w62.C78920h.m247754h(us.t0, kotlin.jvm.functions.Function2, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m247755i(Function2 function2, HomeUiPrimaryButton homeUiPrimaryButton) {
        UiLinkAction uiLinkAction;
        UiLinkAction.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        UiLinkAction uiLinkAction2;
        UiLinkAction.Resource resource;
        Uri uri;
        HomeUiPrimaryButton.Action action = homeUiPrimaryButton.getAction();
        ClientSideAnalytics clientSideAnalytics2 = null;
        String value = (action == null || (uiLinkAction2 = action.getUiLinkAction()) == null || (resource = uiLinkAction2.getResource()) == null || (uri = resource.getUri()) == null) ? null : uri.getValue();
        if (value == null) {
            value = "";
        }
        HomeUiPrimaryButton.Action action2 = homeUiPrimaryButton.getAction();
        if (action2 == null || (uiLinkAction = action2.getUiLinkAction()) == null || (analytics = uiLinkAction.getAnalytics()) == null || (clientSideAnalytics = analytics.getClientSideAnalytics()) == null) {
            HomeUiPrimaryButton.Analytics analytics2 = homeUiPrimaryButton.getAnalytics();
            if (analytics2 != null) {
                clientSideAnalytics2 = analytics2.getClientSideAnalytics();
            }
        } else {
            clientSideAnalytics2 = clientSideAnalytics;
        }
        function2.invoke(value, clientSideAnalytics2);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m247756j(HomeUiPrimaryButton homeUiPrimaryButton, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, String.valueOf(homeUiPrimaryButton.getAccessibility()));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m247757k(HomeUiPrimaryButton homeUiPrimaryButton, Function2 function2, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m247754h(homeUiPrimaryButton, function2, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m247758l(@org.jetbrains.annotations.NotNull final us.HomeUiSecondaryButton r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super ke.ClientSideAnalytics, kotlin.Unit> r24, androidx.compose.p019ui.Modifier r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w62.C78920h.m247758l(us.y0, kotlin.jvm.functions.Function2, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m247759m(Function2 function2, HomeUiSecondaryButton homeUiSecondaryButton) {
        UiLinkAction uiLinkAction;
        UiLinkAction.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        UiLinkAction uiLinkAction2;
        UiLinkAction.Resource resource;
        Uri uri;
        HomeUiSecondaryButton.Action action = homeUiSecondaryButton.getAction();
        ClientSideAnalytics clientSideAnalytics2 = null;
        String value = (action == null || (uiLinkAction2 = action.getUiLinkAction()) == null || (resource = uiLinkAction2.getResource()) == null || (uri = resource.getUri()) == null) ? null : uri.getValue();
        if (value == null) {
            value = "";
        }
        HomeUiSecondaryButton.Action action2 = homeUiSecondaryButton.getAction();
        if (action2 == null || (uiLinkAction = action2.getUiLinkAction()) == null || (analytics = uiLinkAction.getAnalytics()) == null || (clientSideAnalytics = analytics.getClientSideAnalytics()) == null) {
            HomeUiSecondaryButton.Analytics analytics2 = homeUiSecondaryButton.getAnalytics();
            if (analytics2 != null) {
                clientSideAnalytics2 = analytics2.getClientSideAnalytics();
            }
        } else {
            clientSideAnalytics2 = clientSideAnalytics;
        }
        function2.invoke(value, clientSideAnalytics2);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m247760n(HomeUiSecondaryButton homeUiSecondaryButton, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, String.valueOf(homeUiSecondaryButton.getAccessibility()));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m247761o(HomeUiSecondaryButton homeUiSecondaryButton, Function2 function2, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m247758l(homeUiSecondaryButton, function2, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:161:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0129  */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45, types: [ge.sa] */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r3v46, types: [x1.d$a] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m247762p(@org.jetbrains.annotations.NotNull final us.HomeCard r34, boolean r35, @org.jetbrains.annotations.NotNull final md3.EnumC52075c r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 1202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w62.C78920h.m247762p(us.f, boolean, md3.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m247763q(HomeCard homeCard, boolean z14, EnumC52075c enumC52075c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m247762p(homeCard, z14, enumC52075c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: r */
    public static final C81400d m247764r(@NotNull EgdsTextWrapper egdsTextWrapper) {
        Intrinsics.checkNotNullParameter(egdsTextWrapper, "<this>");
        C81400d.a aVar = new C81400d.a(0, 1, null);
        EgdsStylizedText egdsStylizedText = egdsTextWrapper.getEgdsStylizedText();
        if (egdsStylizedText != null) {
            int iM257456o = aVar.m257456o(new SpanStyle(0L, 0L, C68038n.m213520b(egdsStylizedText.getWeight()), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65531, null));
            try {
                aVar.m257448g(egdsStylizedText.getText());
                Unit unit = Unit.f159932a;
            } finally {
                aVar.m257453l(iM257456o);
            }
        } else {
            EgdsGraphicText egdsGraphicText = egdsTextWrapper.getEgdsGraphicText();
            if (egdsGraphicText != null) {
                aVar.m257448g(egdsGraphicText.getText());
            } else {
                EgdsPlainText egdsPlainText = egdsTextWrapper.getEgdsPlainText();
                if (egdsPlainText != null) {
                    aVar.m257448g(egdsPlainText.getText());
                }
            }
        }
        return aVar.m257458q();
    }

    /* renamed from: s */
    public static final int m247765s(HomeOverlayButton homeOverlayButton, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        HomeOverlayButton.Icon icon;
        Icon icon2;
        interfaceC3048a.mo12271u(1381626554);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1381626554, i15, -1, "com.eg.shareduicomponents.globalnav.nextclickexperience.buttonIconId (CommonElements.kt:220)");
        }
        int iM247767u = m247767u((homeOverlayButton == null || (icon = homeOverlayButton.getIcon()) == null || (icon2 = icon.getIcon()) == null) ? null : icon2.getToken(), i14, interfaceC3048a, i15 & 112);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return iM247767u;
    }

    /* renamed from: t */
    public static final boolean m247766t(HomeCard homeCard) {
        List<HomeCard.SecondaryContent> listM239163o = homeCard.m239163o();
        return listM239163o != null && (listM239163o.isEmpty() ^ true);
    }

    /* renamed from: u */
    public static final int m247767u(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        Integer numM195972m;
        interfaceC3048a.mo12271u(-1902948174);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1902948174, i15, -1, "com.eg.shareduicomponents.globalnav.nextclickexperience.iconId (CommonElements.kt:223)");
        }
        Integer num = null;
        if (str != null) {
            if (StringsKt.m130301U(str, "icon__", false, 2, null)) {
                interfaceC3048a.mo12271u(-1679240335);
                numM195972m = C62963h.m195972m(str, null, interfaceC3048a, 0, 1);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1679304970);
                numM195972m = C62963h.m195972m(str, "icon__", interfaceC3048a, 48, 0);
                interfaceC3048a.mo12262r();
            }
            num = numM195972m;
        }
        if (num != null) {
            i14 = num.intValue();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return i14;
    }

    /* renamed from: v */
    public static final Object m247768v(@NotNull PagerState pagerState, int i14, boolean z14, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        if (z14) {
            Object objAnimateScrollToPage$default = PagerState.animateScrollToPage$default(pagerState, i14, 0.0f, null, continuation, 6, null);
            return objAnimateScrollToPage$default == C23268a.m68194g() ? objAnimateScrollToPage$default : Unit.f159932a;
        }
        Object objScrollToPage$default = PagerState.scrollToPage$default(pagerState, i14, 0.0f, continuation, 2, null);
        return objScrollToPage$default == C23268a.m68194g() ? objScrollToPage$default : Unit.f159932a;
    }

    /* renamed from: w */
    public static final int m247769w(EgdsTextWrapper egdsTextWrapper, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        EgdsGraphicText egdsGraphicText;
        EgdsGraphicText.Graphic graphic;
        UIGraphicFragment uIGraphicFragment;
        UIGraphicFragment.OnIcon onIcon;
        Icon icon;
        interfaceC3048a.mo12271u(1005123629);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1005123629, i15, -1, "com.eg.shareduicomponents.globalnav.nextclickexperience.textIconId (CommonElements.kt:216)");
        }
        int iM247767u = m247767u((egdsTextWrapper == null || (egdsGraphicText = egdsTextWrapper.getEgdsGraphicText()) == null || (graphic = egdsGraphicText.getGraphic()) == null || (uIGraphicFragment = graphic.getUIGraphicFragment()) == null || (onIcon = uIGraphicFragment.getOnIcon()) == null || (icon = onIcon.getIcon()) == null) ? null : icon.getToken(), i14, interfaceC3048a, i15 & 112);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return iM247767u;
    }
}
