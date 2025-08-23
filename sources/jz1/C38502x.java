package jz1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.AbstractC9070a;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.C9098x;
import ge.EgdsInlineLink;
import ge.EgdsSpannableText;
import ge.EgdsStandardLink;
import ke.ClientSideAnalytics;
import ke.UITertiaryButton;
import ke.UiPrimaryButton;
import ke.UiSecondaryButton;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p813zj.DirectFeedbackCallToAction;
import qq1.C62915c0;
import qq1.C62938s;
import qr1.C62963h;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: DirectFeedbackCallToAction.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aS\u0010\f\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001aO\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\u000e\u0010\r\u001ac\u0010\u0013\u001a\u00020\u00052\u0012\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a-\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a%\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a-\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a%\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u001b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001aS\u0010)\u001a\u00020\u00052\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010!\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010&\u001a\u00020\n2\b\u0010(\u001a\u0004\u0018\u00010'H\u0003¢\u0006\u0004\b)\u0010*¨\u0006-²\u0006\u000e\u0010+\u001a\u00020\n8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010,\u001a\u00020\n8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010+\u001a\u00020\n8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010,\u001a\u00020\n8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lzj/w;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "onSubmit", "Lkotlin/Function1;", "Lke/s3;", "onLinkClicked", "", "forcePostSubmit", "G", "(Lzj/w;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;II)V", "V", "Ln0/d3;", "Luz2/d;", "Ltn/a$d;", "state", "M", "(Ln0/d3;Lzj/w;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;II)V", "Lzj/w$a;", "onClick", "u", "(Lzj/w$a;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "I", "(Lzj/w$a;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lzj/w$c;", "y", "(Lzj/w$c;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "K", "(Lzj/w$c;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lxb3/k;", "type", "", "primary", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "disabled", "Lke/l;", "analytics", "D", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lxb3/k;Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;ZLke/l;Landroidx/compose/runtime/a;I)V", "showIdDialog", "isSubmitted", "direct-feedback_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jz1.x */
/* loaded from: classes18.dex */
public final class C38502x {
    /* renamed from: A */
    public static final Unit m115117A(EgdsStandardLink egdsStandardLink, InterfaceC74590v interfaceC74590v, Function0 function0) {
        C68042r.m213549l(interfaceC74590v, egdsStandardLink.getLinkAction().getUiLinkAction().getAnalytics().getClientSideAnalytics());
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m115118B(AbstractC9070a abstractC9070a) {
        Intrinsics.checkNotNullParameter(abstractC9070a, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m115119C(DirectFeedbackCallToAction.PostSubmitDisplay postSubmitDisplay, Modifier modifier, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m115171y(postSubmitDisplay, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m115120D(final Function0<Unit> function0, final Modifier modifier, final AbstractC82441k abstractC82441k, final String str, final Icon icon, final boolean z14, final ClientSideAnalytics clientSideAnalytics, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(603206375);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC82441k) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            str2 = str;
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 2048 : 1024;
        } else {
            str2 = str;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(icon) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(603206375, i15, -1, "com.eg.shareduicomponents.directfeedback.DirectFeedbackButton (DirectFeedbackCallToAction.kt:346)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(551821083);
            boolean zMo12203Q = ((i15 & 14) == 4) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: jz1.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C38502x.m115121E(tracking, clientSideAnalytics, function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function02 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            boolean z15 = !z14;
            String token = icon != null ? icon.getToken() : null;
            interfaceC3048aMo12172C.mo12271u(551829038);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(new EGDSButtonAttributes(abstractC82441k, numM195972m != null ? new AbstractC82436f.Leading(numM195972m.intValue(), null, 2, null) : AbstractC82436f.d.f340245d, str2, false, z15, false, null, 104, null), function02, modifier, null, interfaceC3048aMo12172C, (i15 << 3) & 896, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jz1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38502x.m115122F(function0, modifier, abstractC82441k, str, icon, z14, clientSideAnalytics, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m115121E(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, Function0 function0) {
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m115122F(Function0 function0, Modifier modifier, AbstractC82441k abstractC82441k, String str, Icon icon, boolean z14, ClientSideAnalytics clientSideAnalytics, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m115120D(function0, modifier, abstractC82441k, str, icon, z14, clientSideAnalytics, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m115123G(@org.jetbrains.annotations.NotNull final p813zj.DirectFeedbackCallToAction r18, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r19, kotlin.jvm.functions.Function0<kotlin.Unit> r20, kotlin.jvm.functions.Function1<? super ke.UiLinkAction, kotlin.Unit> r21, boolean r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jz1.C38502x.m115123G(zj.w, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: H */
    public static final Unit m115124H(DirectFeedbackCallToAction directFeedbackCallToAction, Modifier modifier, Function0 function0, Function1 function1, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m115123G(directFeedbackCallToAction, modifier, function0, function1, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m115125I(final DirectFeedbackCallToAction.CallToAction callToAction, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean disabled;
        ClientSideAnalytics clientSideAnalytics;
        AbstractC82441k tertiary;
        String primary;
        Icon icon;
        ClientSideAnalytics clientSideAnalytics2;
        final Function0<Unit> function02;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-586194047);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(callToAction) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function02 = function0;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-586194047, i15, -1, "com.eg.shareduicomponents.directfeedback.DirectFeedbackCallToActionButton (DirectFeedbackCallToAction.kt:214)");
            }
            UiPrimaryButton uiPrimaryButton = callToAction.getUiPrimaryButton();
            if (uiPrimaryButton != null) {
                tertiary = new AbstractC82441k.Primary(EnumC82438h.f340252f);
                primary = uiPrimaryButton.getPrimary();
                UiPrimaryButton.Icon icon2 = uiPrimaryButton.getIcon();
                icon = icon2 != null ? icon2.getIcon() : null;
                disabled = uiPrimaryButton.getDisabled();
                UiPrimaryButton.Analytics1 analytics = uiPrimaryButton.getAnalytics();
                clientSideAnalytics = analytics != null ? analytics.getClientSideAnalytics() : null;
            } else {
                disabled = false;
                clientSideAnalytics = null;
                tertiary = null;
                primary = null;
                icon = null;
            }
            UiSecondaryButton uiSecondaryButton = callToAction.getUiSecondaryButton();
            if (uiSecondaryButton != null) {
                tertiary = new AbstractC82441k.Secondary(EnumC82438h.f340252f);
                primary = uiSecondaryButton.getPrimary();
                UiSecondaryButton.Icon icon3 = uiSecondaryButton.getIcon();
                icon = icon3 != null ? icon3.getIcon() : null;
                disabled = uiSecondaryButton.getDisabled();
                UiSecondaryButton.Analytics1 analytics2 = uiSecondaryButton.getAnalytics();
                clientSideAnalytics = analytics2 != null ? analytics2.getClientSideAnalytics() : null;
            }
            UITertiaryButton uITertiaryButton = callToAction.getUITertiaryButton();
            if (uITertiaryButton != null) {
                tertiary = new AbstractC82441k.Tertiary(EnumC82438h.f340252f, null, 2, null);
                primary = uITertiaryButton.getPrimary();
                UITertiaryButton.Icon icon4 = uITertiaryButton.getIcon();
                icon = icon4 != null ? icon4.getIcon() : null;
                disabled = uITertiaryButton.getDisabled();
                UITertiaryButton.Analytics analytics3 = uITertiaryButton.getAnalytics();
                clientSideAnalytics2 = analytics3 != null ? analytics3.getClientSideAnalytics() : null;
            } else {
                clientSideAnalytics2 = clientSideAnalytics;
            }
            if (tertiary == null) {
                function02 = function0;
            } else {
                function02 = function0;
                m115120D(function02, Modifier.INSTANCE, tertiary, primary, icon, disabled, clientSideAnalytics2, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | 48);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jz1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38502x.m115126J(callToAction, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m115126J(DirectFeedbackCallToAction.CallToAction callToAction, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m115125I(callToAction, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final void m115127K(final DirectFeedbackCallToAction.PostSubmitDisplay postSubmitDisplay, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean disabled;
        ClientSideAnalytics clientSideAnalytics;
        AbstractC82441k tertiary;
        String primary;
        Icon icon;
        ClientSideAnalytics clientSideAnalytics2;
        final Function0<Unit> function02;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-750418375);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(postSubmitDisplay) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function02 = function0;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-750418375, i15, -1, "com.eg.shareduicomponents.directfeedback.DirectFeedbackPostSubmitDisplayButton (DirectFeedbackCallToAction.kt:297)");
            }
            UiPrimaryButton uiPrimaryButton = postSubmitDisplay.getUiPrimaryButton();
            if (uiPrimaryButton != null) {
                tertiary = new AbstractC82441k.Primary(EnumC82438h.f340252f);
                primary = uiPrimaryButton.getPrimary();
                UiPrimaryButton.Icon icon2 = uiPrimaryButton.getIcon();
                icon = icon2 != null ? icon2.getIcon() : null;
                disabled = uiPrimaryButton.getDisabled();
                UiPrimaryButton.Analytics1 analytics = uiPrimaryButton.getAnalytics();
                clientSideAnalytics = analytics != null ? analytics.getClientSideAnalytics() : null;
            } else {
                disabled = false;
                clientSideAnalytics = null;
                tertiary = null;
                primary = null;
                icon = null;
            }
            UiSecondaryButton uiSecondaryButton = postSubmitDisplay.getUiSecondaryButton();
            if (uiSecondaryButton != null) {
                tertiary = new AbstractC82441k.Secondary(EnumC82438h.f340252f);
                primary = uiSecondaryButton.getPrimary();
                UiSecondaryButton.Icon icon3 = uiSecondaryButton.getIcon();
                icon = icon3 != null ? icon3.getIcon() : null;
                disabled = uiSecondaryButton.getDisabled();
                UiSecondaryButton.Analytics1 analytics2 = uiSecondaryButton.getAnalytics();
                clientSideAnalytics = analytics2 != null ? analytics2.getClientSideAnalytics() : null;
            }
            UITertiaryButton uITertiaryButton = postSubmitDisplay.getUITertiaryButton();
            if (uITertiaryButton != null) {
                tertiary = new AbstractC82441k.Tertiary(EnumC82438h.f340252f, null, 2, null);
                primary = uITertiaryButton.getPrimary();
                UITertiaryButton.Icon icon4 = uITertiaryButton.getIcon();
                icon = icon4 != null ? icon4.getIcon() : null;
                disabled = uITertiaryButton.getDisabled();
                UITertiaryButton.Analytics analytics3 = uITertiaryButton.getAnalytics();
                clientSideAnalytics2 = analytics3 != null ? analytics3.getClientSideAnalytics() : null;
            } else {
                clientSideAnalytics2 = clientSideAnalytics;
            }
            if (tertiary == null) {
                function02 = function0;
            } else {
                function02 = function0;
                m115120D(function02, Modifier.INSTANCE, tertiary, primary, icon, disabled, clientSideAnalytics2, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | 48);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jz1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38502x.m115128L(postSubmitDisplay, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L */
    public static final Unit m115128L(DirectFeedbackCallToAction.PostSubmitDisplay postSubmitDisplay, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m115127K(postSubmitDisplay, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0171  */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m115129M(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<tn.DirectFeedbackPromptQuery.Data>> r18, @org.jetbrains.annotations.NotNull final p813zj.DirectFeedbackCallToAction r19, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r20, final kotlin.jvm.functions.Function0<kotlin.Unit> r21, final kotlin.jvm.functions.Function1<? super ke.UiLinkAction, kotlin.Unit> r22, boolean r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 702
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jz1.C38502x.m115129M(n0.d3, zj.w, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: N */
    public static final boolean m115130N(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: O */
    public static final void m115131O(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: P */
    public static final Unit m115132P(InterfaceC53449i1 interfaceC53449i1) {
        m115131O(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m115133Q(InterfaceC53449i1 interfaceC53449i1) {
        m115131O(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final boolean m115134R(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: S */
    public static final void m115135S(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: T */
    public static final Unit m115136T(Function0 function0, InterfaceC53449i1 interfaceC53449i1) {
        if (function0 != null) {
            function0.invoke();
        }
        m115135S(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m115137U(InterfaceC53426d3 interfaceC53426d3, DirectFeedbackCallToAction directFeedbackCallToAction, Modifier modifier, Function0 function0, Function1 function1, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m115129M(interfaceC53426d3, directFeedbackCallToAction, modifier, function0, function1, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0199  */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m115138V(@org.jetbrains.annotations.NotNull final p813zj.DirectFeedbackCallToAction r23, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r24, final kotlin.jvm.functions.Function0<kotlin.Unit> r25, final kotlin.jvm.functions.Function1<? super ke.UiLinkAction, kotlin.Unit> r26, boolean r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 687
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jz1.C38502x.m115138V(zj.w, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: W */
    public static final void m115139W(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: X */
    public static final Unit m115140X(Function0 function0, InterfaceC53449i1 interfaceC53449i1) {
        if (function0 != null) {
            function0.invoke();
        }
        m115139W(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m115141Y(DirectFeedbackCallToAction directFeedbackCallToAction, Modifier modifier, Function0 function0, Function1 function1, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m115138V(directFeedbackCallToAction, modifier, function0, function1, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final boolean m115142Z(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: a0 */
    public static final void m115144a0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: b0 */
    public static final Unit m115146b0(InterfaceC53449i1 interfaceC53449i1) {
        m115144a0(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m115148c0(InterfaceC53449i1 interfaceC53449i1) {
        m115144a0(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final boolean m115150d0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: u */
    public static final void m115167u(final DirectFeedbackCallToAction.CallToAction callToAction, Modifier modifier, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Modifier modifier2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-235942244);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(callToAction) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-235942244, i15, -1, "com.eg.shareduicomponents.directfeedback.ComposeCallToAction (DirectFeedbackCallToAction.kt:180)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            final EgdsInlineLink egdsInlineLink = callToAction.getEgdsInlineLink();
            interfaceC3048aMo12172C.mo12271u(-915486231);
            if (egdsInlineLink == null) {
                modifier2 = modifier;
            } else {
                interfaceC3048aMo12172C.mo12271u(164358988);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(egdsInlineLink) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i15 & 896) == 256);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: jz1.w
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C38502x.m115168v(egdsInlineLink, tracking, function0);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                modifier2 = modifier;
                C62938s.m195917d(egdsInlineLink, (Function0) objMo12199O, modifier2, interfaceC3048aMo12172C, (i15 << 3) & 896, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            final EgdsStandardLink egdsStandardLink = callToAction.getEgdsStandardLink();
            interfaceC3048aMo12172C.mo12271u(-915475861);
            if (egdsStandardLink != null) {
                interfaceC3048aMo12172C.mo12271u(164369420);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(egdsStandardLink) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i15 & 896) == 256);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: jz1.e
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C38502x.m115169w(egdsStandardLink, tracking, function0);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C62915c0.m195844f(egdsStandardLink, (Function0) objMo12199O2, modifier2, 0.0f, null, interfaceC3048aMo12172C, (i15 << 3) & 896, 24);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            m115125I(callToAction, function0, interfaceC3048aMo12172C, (i15 & 14) | ((i15 >> 3) & 112));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jz1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38502x.m115170x(callToAction, modifier2, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m115168v(EgdsInlineLink egdsInlineLink, InterfaceC74590v interfaceC74590v, Function0 function0) {
        C68042r.m213549l(interfaceC74590v, egdsInlineLink.getLinkAction().getUiLinkAction().getAnalytics().getClientSideAnalytics());
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m115169w(EgdsStandardLink egdsStandardLink, InterfaceC74590v interfaceC74590v, Function0 function0) {
        C68042r.m213549l(interfaceC74590v, egdsStandardLink.getLinkAction().getUiLinkAction().getAnalytics().getClientSideAnalytics());
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m115170x(DirectFeedbackCallToAction.CallToAction callToAction, Modifier modifier, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m115167u(callToAction, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m115171y(@NotNull final DirectFeedbackCallToAction.PostSubmitDisplay data, @NotNull final Modifier modifier, @NotNull final Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Modifier modifier2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1422594986);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1422594986, i15, -1, "com.eg.shareduicomponents.directfeedback.ComposePostSubmit (DirectFeedbackCallToAction.kt:258)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            final EgdsInlineLink egdsInlineLink = data.getEgdsInlineLink();
            interfaceC3048aMo12172C.mo12271u(-1384881849);
            if (egdsInlineLink == null) {
                modifier2 = modifier;
            } else {
                interfaceC3048aMo12172C.mo12271u(-611992278);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(egdsInlineLink) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i15 & 896) == 256);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: jz1.s
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C38502x.m115172z(egdsInlineLink, tracking, onClick);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                modifier2 = modifier;
                C62938s.m195917d(egdsInlineLink, (Function0) objMo12199O, modifier2, interfaceC3048aMo12172C, (i15 << 3) & 896, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            final EgdsStandardLink egdsStandardLink = data.getEgdsStandardLink();
            interfaceC3048aMo12172C.mo12271u(-1384870807);
            if (egdsStandardLink == null) {
                modifier = modifier2;
            } else {
                interfaceC3048aMo12172C.mo12271u(-611981174);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(egdsStandardLink) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i15 & 896) == 256);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: jz1.t
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C38502x.m115117A(egdsStandardLink, tracking, onClick);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C62915c0.m195844f(egdsStandardLink, (Function0) objMo12199O2, modifier2, 0.0f, null, interfaceC3048aMo12172C, (i15 << 3) & 896, 24);
                modifier = modifier2;
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            m115127K(data, onClick, interfaceC3048aMo12172C, ((i15 >> 3) & 112) | (i15 & 14));
            EgdsSpannableText egdsSpannableText = data.getEgdsSpannableText();
            if (egdsSpannableText != null) {
                interfaceC3048aMo12172C.mo12271u(-611967887);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: jz1.u
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C38502x.m115118B((AbstractC9070a) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                C9098x.m35887w(egdsSpannableText, null, null, null, null, null, (Function1) objMo12199O3, interfaceC3048a2, 1572864, 62);
                interfaceC3048aMo12172C = interfaceC3048a2;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jz1.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38502x.m115119C(data, modifier, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m115172z(EgdsInlineLink egdsInlineLink, InterfaceC74590v interfaceC74590v, Function0 function0) {
        C68042r.m213549l(interfaceC74590v, egdsInlineLink.getLinkAction().getUiLinkAction().getAnalytics().getClientSideAnalytics());
        function0.invoke();
        return Unit.f159932a;
    }
}
