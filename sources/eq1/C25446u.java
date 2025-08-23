package eq1;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.viewinterop.C3593e;
import androidx.compose.p019ui.window.AndroidDialog_androidKt;
import androidx.compose.p019ui.window.C3632f;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18462u;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import dq1.AbstractC22961g;
import dq1.C22958d;
import eq1.C25446u;
import ge.EgdsExpandoPeekFragment;
import ge.EgdsHeading;
import ge.EgdsInlineLink;
import iz2.HttpURI;
import iz2.InterfaceC35840b;
import iz2.InterfaceC35841c;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.UiLinkAction;
import kotlin.C20464f0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.FullScreenDialogData;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.um0;
import md0.vr0;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import oc3.ExpandoPeekLink;
import oq1.C58214b;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p742xj.AdTransparencyOverlayQuery;
import p813zj.AdTransparencyOverlayContent;
import p813zj.TransparencyOverlayEntity;
import qq1.C62931l;
import qq1.C62938s;
import rz2.C66903q;
import sb3.AbstractC68185j;
import tc3.EnumC72105i;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import z20.AdTransparencyTrigger;

/* compiled from: AdTransparencyModal.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001aR\u0010\r\u001a\u00020\f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0013\u0010\u0012\u001a%\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001aB\u0010%\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2!\u0010$\u001a\u001d\u0012\u0013\u0012\u00110\"¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\f0\u0007H\u0007¢\u0006\u0004\b%\u0010&\u001a\u000f\u0010'\u001a\u00020\fH\u0007¢\u0006\u0004\b'\u0010(\u001a\u0017\u0010*\u001a\u00020\f2\u0006\u0010)\u001a\u00020\u0017H\u0007¢\u0006\u0004\b*\u0010\u001d¨\u00060²\u0006\u000e\u0010,\u001a\u00020+8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010.\u001a\u00020-8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010/\u001a\u0004\u0018\u00010-8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Luz2/d;", "Lxj/a$b;", "result", "Liz2/c;", "forceRefresh", "Lz20/d$b;", "adTransparencySkeleton", "Lkotlin/Function1;", "Ldq1/g;", "Lkotlin/ParameterName;", "name", "interaction", "", "y", "(Luz2/d;Liz2/c;Lz20/d$b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lxj/a$d;", "adTransparency", "q", "(Lxj/a$d;Landroidx/compose/runtime/a;I)V", "S", "Lzj/xc;", "transparencyOverlayEntity", "", "", "partnerNames", "H", "(Lzj/xc;Ljava/util/List;Landroidx/compose/runtime/a;I)V", "partnerName", "Q", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lzj/a$a;", "callToActionElement", "Ltz2/v;", "tracking", "Liz2/b;", "linkAction", "onLinkClickAction", "E", "(Lzj/a$a;Ltz2/v;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "w", "(Landroidx/compose/runtime/a;I)V", "mUrl", "M", "", "refreshCount", "", "showWebview", "expanded", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: eq1.u */
/* loaded from: classes18.dex */
public final class C25446u {

    /* compiled from: AdTransparencyModal.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: eq1.u$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f91722d;

        /* renamed from: e */
        public final /* synthetic */ EgdsInlineLink.LinkAction f91723e;

        /* compiled from: AdTransparencyModal.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: eq1.u$a$a, reason: collision with other inner class name */
        public static final class C89665a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ EgdsInlineLink.LinkAction f91724d;

            public C89665a(EgdsInlineLink.LinkAction linkAction) {
                this.f91724d = linkAction;
            }

            /* renamed from: a */
            public final void m75438a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-334386136, i14, -1, "com.eg.shareduicomponents.common.composable.adBadge.adTransparency.AdTransparency.<anonymous>.<anonymous> (AdTransparencyModal.kt:183)");
                }
                C25446u.m75398M(this.f91724d.getUiLinkAction().getResource().getUri().getValue(), interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m75438a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(InterfaceC53449i1<Boolean> interfaceC53449i1, EgdsInlineLink.LinkAction linkAction) {
            this.f91722d = interfaceC53449i1;
            this.f91723e = linkAction;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m75436h(InterfaceC53449i1 interfaceC53449i1) {
            C25446u.m75426r(interfaceC53449i1, false);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m75437g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-258525160, i14, -1, "com.eg.shareduicomponents.common.composable.adBadge.adTransparency.AdTransparency.<anonymous> (AdTransparencyModal.kt:179)");
            }
            interfaceC3048a.mo12271u(1555053368);
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f91722d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: eq1.t
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C25446u.a.m75436h(interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C20464f0.m59693i(new FullScreenDialogData(null, null, null, null, null, (Function0) objMo12199O, C76975c.m241308e(-334386136, true, new C89665a(this.f91723e), interfaceC3048a, 54), 0, null, 415, null), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m75437g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AdTransparencyModal.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: eq1.u$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<AdTransparencyOverlayQuery.Data> f91725d;

        /* renamed from: e */
        public final /* synthetic */ AdTransparencyOverlayQuery.TransparencyOverlay f91726e;

        /* renamed from: f */
        public final /* synthetic */ AdTransparencyTrigger.AdTransparencyOverlaySkeleton f91727f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC35841c f91728g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53434f1 f91729h;

        public b(AbstractC76863d<AdTransparencyOverlayQuery.Data> abstractC76863d, AdTransparencyOverlayQuery.TransparencyOverlay transparencyOverlay, AdTransparencyTrigger.AdTransparencyOverlaySkeleton adTransparencyOverlaySkeleton, InterfaceC35841c interfaceC35841c, InterfaceC53434f1 interfaceC53434f1) {
            this.f91725d = abstractC76863d;
            this.f91726e = transparencyOverlay;
            this.f91727f = adTransparencyOverlaySkeleton;
            this.f91728g = interfaceC35841c;
            this.f91729h = interfaceC53434f1;
        }

        /* renamed from: i */
        public static final Unit m75441i(InterfaceC35841c interfaceC35841c, InterfaceC53434f1 interfaceC53434f1) {
            interfaceC35841c.invoke();
            C25446u.m75386A(interfaceC53434f1, C25446u.m75434z(interfaceC53434f1) + 1);
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m75442k(InterfaceC35841c interfaceC35841c, InterfaceC53434f1 interfaceC53434f1) {
            interfaceC35841c.invoke();
            C25446u.m75386A(interfaceC53434f1, C25446u.m75434z(interfaceC53434f1) + 1);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m75443h(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(804942716, i14, -1, "com.eg.shareduicomponents.common.composable.adBadge.adTransparency.AdTransparencyModal.<anonymous> (AdTransparencyModal.kt:101)");
            }
            AbstractC76863d<AdTransparencyOverlayQuery.Data> abstractC76863d = this.f91725d;
            if (abstractC76863d instanceof AbstractC76863d.Loading) {
                interfaceC3048a.mo12271u(532900917);
                C25446u.m75431w(interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else if (abstractC76863d instanceof AbstractC76863d.Success) {
                interfaceC3048a.mo12271u(533022096);
                if (this.f91726e != null) {
                    interfaceC3048a.mo12271u(533064163);
                    C25446u.m75425q(this.f91726e, interfaceC3048a, 0);
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(533163766);
                    AdTransparencyTrigger.AdTransparencyOverlaySkeleton adTransparencyOverlaySkeleton = this.f91727f;
                    int iM75434z = C25446u.m75434z(this.f91729h);
                    interfaceC3048a.mo12271u(987036618);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f91728g);
                    final InterfaceC35841c interfaceC35841c = this.f91728g;
                    final InterfaceC53434f1 interfaceC53434f1 = this.f91729h;
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: eq1.v
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C25446u.b.m75441i(interfaceC35841c, interfaceC53434f1);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    C25428c.m75383c(adTransparencyOverlaySkeleton, iM75434z, (Function0) objMo12199O, interfaceC3048a, 0);
                    interfaceC3048a.mo12262r();
                }
                interfaceC3048a.mo12262r();
            } else {
                if (!(abstractC76863d instanceof AbstractC76863d.Error)) {
                    interfaceC3048a.mo12271u(987020966);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(533601114);
                AdTransparencyTrigger.AdTransparencyOverlaySkeleton adTransparencyOverlaySkeleton2 = this.f91727f;
                int iM75434z2 = C25446u.m75434z(this.f91729h);
                interfaceC3048a.mo12271u(987050238);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f91728g);
                final InterfaceC35841c interfaceC35841c2 = this.f91728g;
                final InterfaceC53434f1 interfaceC53434f12 = this.f91729h;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: eq1.w
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C25446u.b.m75442k(interfaceC35841c2, interfaceC53434f12);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C25428c.m75383c(adTransparencyOverlaySkeleton2, iM75434z2, (Function0) objMo12199O2, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m75443h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AdTransparencyModal.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eq1.u$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<String> f91730d;

        public c(List<String> list) {
            this.f91730d = list;
        }

        /* renamed from: a */
        public final void m75444a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(352769870, i14, -1, "com.eg.shareduicomponents.common.composable.adBadge.adTransparency.MultiLinePartnerName.<anonymous>.<anonymous> (AdTransparencyModal.kt:241)");
            }
            C25446u.m75402Q(C22958d.m67279b(CollectionsKt.m123336i1(this.f91730d, 3)), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m75444a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AdTransparencyModal.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eq1.u$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<String> f91731d;

        public d(List<String> list) {
            this.f91731d = list;
        }

        /* renamed from: a */
        public final void m75445a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(216742573, i14, -1, "com.eg.shareduicomponents.common.composable.adBadge.adTransparency.MultiLinePartnerName.<anonymous>.<anonymous> (AdTransparencyModal.kt:237)");
            }
            C25446u.m75402Q(C22958d.m67279b(this.f91731d), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m75445a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m75386A(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: B */
    public static final Unit m75387B(Function1 function1) {
        function1.invoke(new AbstractC22961g.OnDismiss(null, 1, null));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m75388C(Function1 function1) {
        function1.invoke(new AbstractC22961g.OnDismiss(null, 1, null));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m75389D(AbstractC76863d abstractC76863d, InterfaceC35841c interfaceC35841c, AdTransparencyTrigger.AdTransparencyOverlaySkeleton adTransparencyOverlaySkeleton, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m75433y(abstractC76863d, interfaceC35841c, adTransparencyOverlaySkeleton, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m75390E(@NotNull final AdTransparencyOverlayContent.CallToAction callToActionElement, @NotNull final InterfaceC74590v tracking, @NotNull final Function1<? super InterfaceC35840b, Unit> onLinkClickAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(callToActionElement, "callToActionElement");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(onLinkClickAction, "onLinkClickAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-642495295);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(callToActionElement) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLinkClickAction) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-642495295, i15, -1, "com.eg.shareduicomponents.common.composable.adBadge.adTransparency.InlineLinkAction (AdTransparencyModal.kt:266)");
            }
            final UiLinkAction uiLinkAction = callToActionElement.getEgdsInlineLink().getLinkAction().getUiLinkAction();
            EgdsInlineLink egdsInlineLink = callToActionElement.getEgdsInlineLink();
            interfaceC3048aMo12172C.mo12271u(-265754449);
            boolean zMo12203Q = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(uiLinkAction) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: eq1.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C25446u.m75391F(uiLinkAction, onLinkClickAction, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C62938s.m195917d(egdsInlineLink, (Function0) objMo12199O, null, interfaceC3048aMo12172C, 0, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eq1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25446u.m75392G(callToActionElement, tracking, onLinkClickAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m75391F(UiLinkAction uiLinkAction, Function1 function1, InterfaceC74590v interfaceC74590v) {
        ClientSideAnalytics clientSideAnalytics = uiLinkAction.getAnalytics().getClientSideAnalytics();
        InterfaceC74590v.a.m234672f(interfaceC74590v, clientSideAnalytics.getReferrerId(), clientSideAnalytics.getLinkName(), vr0.f205000g.getRawValue(), null, 8, null);
        function1.invoke(InterfaceC35840b.Companion.m107155b(InterfaceC35840b.INSTANCE, new HttpURI(uiLinkAction.getResource().getUri().getValue()), null, 2, null));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m75392G(AdTransparencyOverlayContent.CallToAction callToAction, InterfaceC74590v interfaceC74590v, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m75390E(callToAction, interfaceC74590v, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m75393H(@NotNull final TransparencyOverlayEntity transparencyOverlayEntity, @NotNull final List<String> partnerNames, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(transparencyOverlayEntity, "transparencyOverlayEntity");
        Intrinsics.checkNotNullParameter(partnerNames, "partnerNames");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-651915436);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(transparencyOverlayEntity) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(partnerNames) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-651915436, i15, -1, "com.eg.shareduicomponents.common.composable.adBadge.adTransparency.MultiLinePartnerName (AdTransparencyModal.kt:221)");
            }
            TransparencyOverlayEntity.Expando expando = transparencyOverlayEntity.getExpando();
            EgdsExpandoPeekFragment egdsExpandoPeekFragment = expando != null ? expando.getEgdsExpandoPeekFragment() : null;
            interfaceC3048aMo12172C.mo12271u(-1134582674);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(egdsExpandoPeekFragment != null ? Boolean.valueOf(egdsExpandoPeekFragment.getExpanded()) : null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            if (egdsExpandoPeekFragment != null) {
                Boolean boolM75394I = m75394I(interfaceC53449i1);
                boolean zBooleanValue = boolM75394I != null ? boolM75394I.booleanValue() : false;
                ExpandoPeekLink expandoPeekLink = new ExpandoPeekLink(EnumC72105i.f289075f, egdsExpandoPeekFragment.getExpandedLabel(), egdsExpandoPeekFragment.getCollapsedLabel(), egdsExpandoPeekFragment.getExpandedAccessibilityText(), egdsExpandoPeekFragment.getCollapsedAccessibilityText());
                interfaceC3048aMo12172C.mo12271u(-1441503491);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: eq1.m
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C25446u.m75396K(interfaceC53449i1, ((Boolean) obj).booleanValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18462u.m46435b(zBooleanValue, (Function1) objMo12199O2, expandoPeekLink, false, C76975c.m241308e(352769870, true, new c(partnerNames), interfaceC3048aMo12172C, 54), C76975c.m241308e(216742573, true, new d(partnerNames), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (ExpandoPeekLink.f227343f << 6) | 224304, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eq1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25446u.m75397L(transparencyOverlayEntity, partnerNames, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Boolean m75394I(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: J */
    public static final void m75395J(InterfaceC53449i1<Boolean> interfaceC53449i1, Boolean bool) {
        interfaceC53449i1.setValue(bool);
    }

    /* renamed from: K */
    public static final Unit m75396K(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m75395J(interfaceC53449i1, Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m75397L(TransparencyOverlayEntity transparencyOverlayEntity, List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m75393H(transparencyOverlayEntity, list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final void m75398M(@NotNull final String mUrl, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(mUrl, "mUrl");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1559556841);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(mUrl) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1559556841, i15, -1, "com.eg.shareduicomponents.common.composable.adBadge.adTransparency.OpenWebView (AdTransparencyModal.kt:301)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "WebViewOpen");
            interfaceC3048aMo12172C.mo12271u(707221243);
            int i16 = i15 & 14;
            boolean z14 = i16 == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: eq1.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C25446u.m75399N(mUrl, (Context) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(707233136);
            boolean z15 = i16 == 4;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: eq1.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C25446u.m75400O(mUrl, (WebView) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C3593e.m15452a(function1, modifierM15206a, (Function1) objMo12199O2, interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eq1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25446u.m75401P(mUrl, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: N */
    public static final WebView m75399N(String str, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        WebView webView = new WebView(it);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        webView.setWebViewClient(new WebViewClient());
        webView.loadUrl(str);
        return webView;
    }

    /* renamed from: O */
    public static final Unit m75400O(String str, WebView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.loadUrl(str);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m75401P(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m75398M(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m75402Q(@NotNull final String partnerName, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(partnerName, "partnerName");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(558443877);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(partnerName) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(558443877, i15, -1, "com.eg.shareduicomponents.common.composable.adBadge.adTransparency.PartnerName (AdTransparencyModal.kt:251)");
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
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18400a1.m45685a(C3519q2.m15206a(companion, "singleLinePartnerName"), new EGDSTypographyAttributes(partnerName, null, false, null, null, 0, 62, null), AbstractC52077e.j.f208243b, interfaceC3048a2, (EGDSTypographyAttributes.f58720g << 3) | 6 | (AbstractC52077e.j.f208252k << 6), 0);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eq1.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25446u.m75403R(partnerName, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: R */
    public static final Unit m75403R(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m75402Q(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final void m75404S(@NotNull final AdTransparencyOverlayQuery.TransparencyOverlay adTransparency, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(adTransparency, "adTransparency");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1318239943);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(adTransparency) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1318239943, i15, -1, "com.eg.shareduicomponents.common.composable.adBadge.adTransparency.TransparencyEntityContainer (AdTransparencyModal.kt:194)");
            }
            Iterator<T> it = adTransparency.getAdTransparencyOverlayContent().m274846b().iterator();
            while (it.hasNext()) {
                TransparencyOverlayEntity transparencyOverlayEntity = ((AdTransparencyOverlayContent.Entity) it.next()).getTransparencyOverlayEntity();
                String label = transparencyOverlayEntity.getLabel();
                Modifier.Companion companion = Modifier.INSTANCE;
                C18465v0.m46468a(label, new AbstractC52073a.a(null, null, 0, null, 15, null), C3519q2.m15206a(companion, "AdPresentedLabel"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.a.f208125f << 3) | 384, 56);
                interfaceC3048aMo12172C.mo12271u(-540122480);
                List<String> listM67281d = C22958d.m67281d(transparencyOverlayEntity.getNames());
                if (listM67281d.size() > 3) {
                    interfaceC3048aMo12172C.mo12271u(1044774184);
                    m75393H(transparencyOverlayEntity, listM67281d, interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(1044872578);
                    m75402Q(C22958d.m67279b(listM67281d), interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
                C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eq1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25446u.m75405T(adTransparency, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: T */
    public static final Unit m75405T(AdTransparencyOverlayQuery.TransparencyOverlay transparencyOverlay, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m75404S(transparencyOverlay, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m75425q(@NotNull final AdTransparencyOverlayQuery.TransparencyOverlay adTransparency, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(adTransparency, "adTransparency");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-678082294);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(adTransparency) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-678082294, i15, -1, "com.eg.shareduicomponents.common.composable.adBadge.adTransparency.AdTransparency (AdTransparencyModal.kt:138)");
            }
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            interfaceC3048aMo12172C.mo12271u(32547204);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            AdTransparencyOverlayContent.CallToAction callToAction = adTransparency.getAdTransparencyOverlayContent().getCallToAction();
            EgdsInlineLink.LinkAction linkAction = callToAction.getEgdsInlineLink().getLinkAction();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM6667f = ScrollKt.m6667f(C3519q2.m15206a(companion2, "AdTransparencyContent"), ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6667f);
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
            m75404S(adTransparency, interfaceC3048aMo12172C, i15 & 14);
            AdTransparencyOverlayContent.TargetingCategories targetingCategories = adTransparency.getAdTransparencyOverlayContent().getTargetingCategories();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C62931l.m195906b(C3519q2.m15206a(companion2, "adShownReasonHeaderLabel"), new EgdsHeading(targetingCategories.getHeading().getEgdsHeading().getText(), null), null, um0.f202306m, 0, interfaceC3048a2, 3078, 20);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48112A5(interfaceC3048a2, i16)), interfaceC3048a2, 0);
            C58214b.m182112b(C3519q2.m15206a(companion2, "TargetingCategoriesList"), targetingCategories.getItems().getEgdsBulletedList(), interfaceC3048a2, 6, 0);
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48112A5(interfaceC3048a2, i16)), interfaceC3048a2, 0);
            interfaceC3048a2.mo12271u(1555041611);
            Object objMo12199O2 = interfaceC3048a2.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: eq1.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C25446u.m75427s(interfaceC53449i1, (InterfaceC35840b) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O2);
            }
            interfaceC3048a2.mo12262r();
            m75390E(callToAction, interfaceC74590vM234673a, (Function1) objMo12199O2, interfaceC3048a2, 384);
            interfaceC3048a2.mo12244l();
            if (m75430v(interfaceC53449i1)) {
                interfaceC3048a2.mo12271u(32591129);
                Object objMo12199O3 = interfaceC3048a2.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: eq1.f
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C25446u.m75428t(interfaceC53449i1);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O3);
                }
                interfaceC3048a2.mo12262r();
                AndroidDialog_androidKt.m15483a((Function0) objMo12199O3, new C3632f(false, false, false, 3, (DefaultConstructorMarker) null), C76975c.m241308e(-258525160, true, new a(interfaceC53449i1, linkAction), interfaceC3048a2, 54), interfaceC3048a2, 438, 0);
                interfaceC3048a2 = interfaceC3048a2;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eq1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25446u.m75429u(adTransparency, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final void m75426r(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: s */
    public static final Unit m75427s(InterfaceC53449i1 interfaceC53449i1, InterfaceC35840b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m75426r(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m75428t(InterfaceC53449i1 interfaceC53449i1) {
        m75426r(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m75429u(AdTransparencyOverlayQuery.TransparencyOverlay transparencyOverlay, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m75425q(transparencyOverlay, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final boolean m75430v(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: w */
    public static final void m75431w(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-911989535);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-911989535, i14, -1, "com.eg.shareduicomponents.common.composable.adBadge.adTransparency.AdTransparencyLoadingView (AdTransparencyModal.kt:285)");
            }
            C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(C2043r1.m7569d(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null), "LoadingSkeletonContainer");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7421b, bVarM12804g, interfaceC3048aMo12172C, 54);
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
            C18422e0.m45866b(AbstractC68185j.c.f272777i, null, null, interfaceC3048aMo12172C, AbstractC68185j.c.f272778j, 6);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eq1.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25446u.m75432x(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m75432x(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m75431w(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m75433y(@org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<p742xj.AdTransparencyOverlayQuery.Data> r26, iz2.InterfaceC35841c r27, @org.jetbrains.annotations.NotNull final z20.AdTransparencyTrigger.AdTransparencyOverlaySkeleton r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super dq1.AbstractC22961g, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: eq1.C25446u.m75433y(uz2.d, iz2.c, z20.d$b, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: z */
    public static final int m75434z(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }
}
