package kotlin;

import ac.AffiliateCreatorFragment;
import ac.AffiliateCreatorShopFragment;
import ac.AffiliatesCuratedTripSuccessResponseFragment;
import ac.AffiliatesHeroCarouselFragment;
import ac.AffiliatesHeroCarouselImageItemFragment;
import ac.AffiliatesHeroCarouselVideoItemFragment;
import ac.AffiliatesNavigationBarFragments;
import ac.AffiliatesOpenMapAction;
import ac.AffiliatesVideoFragment;
import ac.EgdsAvatar;
import ac.ImageFragments;
import ac.MarkFragment;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.C1962k;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.C3351x0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import bd3.AbstractC6420a;
import bd3.AbstractC6422c;
import ca3.C7810a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.google.accompanist.flowlayout.FlowKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import ge.EgdsButton;
import java.util.Iterator;
import java.util.List;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import p307i2.C33529t;
import p378kc.AffiliateButton;
import p378kc.AffiliatesCloseAction;
import p378kc.AffiliatesInteractionAnalyticEvent;
import p378kc.AffiliatesNavigateAction;
import p378kc.AffiliatesShareLinkAction;
import p378kc.AffiliatesSpannableText;
import p378kc.AffiliatesText;
import p378kc.AffliateImage;
import p396l2.C42759h;
import p396l2.C42769r;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qc3.EnumC62202d;
import qc3.EnumC62203e;
import qr1.C62963h;
import re3.C65325a;
import ri2.C65483a;
import rz2.C66903q;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uk1.C75879b;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import vb3.EnumC77615i;
import ve3.EGDSTeamVideoGestureControlsParams;
import xa3.C81911b;

/* compiled from: CuratedTripsHeroView.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u001a5\u0010\b\u001a\u00020\u00022\u0014\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001a!\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a'\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\rH\u0007¢\u0006\u0004\b\u0014\u0010\u0011\u001a)\u0010\u0019\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a!\u0010\u001b\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001aA\u0010$\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020\"H\u0007¢\u0006\u0004\b$\u0010%\u001aU\u0010,\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020&2\u000e\b\u0002\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020\"2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(2\u0014\b\u0002\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0007¢\u0006\u0004\b,\u0010-\u001a?\u00101\u001a\u00020\u0002*\u00020.2\u0006\u00100\u001a\u00020/2\u0006\u0010\u0007\u001a\u00020&2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020\"2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(H\u0007¢\u0006\u0004\b1\u00102\u001a\u001d\u00104\u001a\u00020\u00022\u0006\u00100\u001a\u00020/2\u0006\u00103\u001a\u00020 ¢\u0006\u0004\b4\u00105\u001a?\u00106\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020\"2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(H\u0007¢\u0006\u0004\b6\u00107\u001a+\u0010;\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u00109\u001a\u0002082\b\u0010:\u001a\u0004\u0018\u00010 H\u0007¢\u0006\u0004\b;\u0010<¨\u0006@²\u0006\u000e\u0010=\u001a\u00020\u00018\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010>\u001a\u00020)8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010?\u001a\u00020\u00018\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lkotlin/Function1;", "", "", "onVideoHeightUpdated", "Landroidx/compose/ui/Modifier;", "modifier", "Lac/o2;", "data", "t0", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lac/o2;Landroidx/compose/runtime/a;II)V", "Lac/y3$a;", "L", "(Landroidx/compose/ui/Modifier;Lac/y3$a;Landroidx/compose/runtime/a;II)V", "", "Lac/o2$y;", C20314k.a.f69535g, "J", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Landroidx/compose/runtime/a;II)V", "Lac/o2$z;", "title", "b0", "Lac/o2$w;", "shopDetail", "Lac/o2$k;", "location", "S", "(Landroidx/compose/ui/Modifier;Lac/o2$w;Lac/o2$k;Landroidx/compose/runtime/a;II)V", "Y", "(Landroidx/compose/ui/Modifier;Lac/o2$k;Landroidx/compose/runtime/a;II)V", "iconResource", "Lpc3/a;", "iconSize", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lkotlin/Function0;", "onClick", "F0", "(Landroidx/compose/ui/Modifier;ILpc3/a;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lac/s4;", "onDismiss", "Ln0/i1;", "", "showFullMap", "onToolbarHeightUpdated", "d0", "(Landroidx/compose/ui/Modifier;Lac/s4;Lkotlin/jvm/functions/Function0;Ln0/i1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/constraintlayout/compose/ConstraintLayoutScope;", "Landroid/content/Context;", "context", "k0", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;Landroid/content/Context;Lac/s4;Lkotlin/jvm/functions/Function0;Ln0/i1;Landroidx/compose/runtime/a;I)V", "url", "L0", "(Landroid/content/Context;Ljava/lang/String;)V", "y0", "(Landroidx/compose/ui/Modifier;Lac/o2;Lkotlin/jvm/functions/Function0;Ln0/i1;Landroidx/compose/runtime/a;II)V", "Lac/g6;", "egdsAvatar", "navigationTitle", "B0", "(Landroidx/compose/ui/Modifier;Lac/g6;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", OTUXParamsKeys.OT_UX_HEIGHT, "isVideoPlaying", "toolbarHeight", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sv1.p0, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C90443p0 {

    /* compiled from: CuratedTripsHeroView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sv1.p0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AffiliatesCuratedTripSuccessResponseFragment.Tag> f280111d;

        public a(List<AffiliatesCuratedTripSuccessResponseFragment.Tag> list) {
            this.f280111d = list;
        }

        /* renamed from: a */
        public final void m218391a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2080848257, i14, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripHeroTags.<anonymous> (CuratedTripsHeroView.kt:309)");
            }
            Iterator<T> it = this.f280111d.iterator();
            while (it.hasNext()) {
                C7810a.m32195a(new AbstractC77610d.Standard(EnumC77615i.f316545f, EnumC77608b.f316457k), null, ((AffiliatesCuratedTripSuccessResponseFragment.Tag) it.next()).getAffiliatesBadge().getBadge().getEgdsStandardBadge().getText(), null, null, interfaceC3048a, AbstractC77610d.Standard.f316509e, 26);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m218391a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"sv1/p0$b", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sv1.p0$b */
    public static final class b implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC4149x f280112a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC4139u f280113b;

        public b(InterfaceC4149x interfaceC4149x, InterfaceC4139u interfaceC4139u) {
            this.f280112a = interfaceC4149x;
            this.f280113b = interfaceC4139u;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f280112a.getLifecycle().mo18746d(this.f280113b);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sv1.p0$c */
    public static final class c extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f280114d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C3673l0 c3673l0) {
            super(1);
            this.f280114d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f280114d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sv1.p0$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f280115d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f280116e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f280117f;

        /* renamed from: g */
        public final /* synthetic */ Context f280118g;

        /* renamed from: h */
        public final /* synthetic */ AffiliatesNavigationBarFragments f280119h;

        /* renamed from: i */
        public final /* synthetic */ Function0 f280120i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53449i1 f280121j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, Context context, AffiliatesNavigationBarFragments affiliatesNavigationBarFragments, Function0 function02, InterfaceC53449i1 interfaceC53449i1) {
            super(2);
            this.f280116e = constraintLayoutScope;
            this.f280117f = function0;
            this.f280118g = context;
            this.f280119h = affiliatesNavigationBarFragments;
            this.f280120i = function02;
            this.f280121j = interfaceC53449i1;
            this.f280115d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f280116e.getHelpersHashCode();
            this.f280116e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f280116e;
            interfaceC3048a.mo12271u(-471357076);
            C90443p0.m218360k0(constraintLayoutScope, this.f280118g, this.f280119h, this.f280120i, this.f280121j, interfaceC3048a, ConstraintLayoutScope.f20191i | 8);
            interfaceC3048a.mo12262r();
            if (this.f280116e.getHelpersHashCode() != helpersHashCode) {
                this.f280117f.invoke();
            }
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sv1.p0$e */
    public static final class e extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f280122d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C3673l0 c3673l0) {
            super(1);
            this.f280122d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f280122d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sv1.p0$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f280123d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f280124e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f280125f;

        /* renamed from: g */
        public final /* synthetic */ AffiliatesCuratedTripSuccessResponseFragment f280126g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f280127h;

        /* renamed from: i */
        public final /* synthetic */ Modifier f280128i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, Function1 function1, Modifier modifier) {
            super(2);
            this.f280124e = constraintLayoutScope;
            this.f280125f = function0;
            this.f280126g = affiliatesCuratedTripSuccessResponseFragment;
            this.f280127h = function1;
            this.f280128i = modifier;
            this.f280123d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f280124e.getHelpersHashCode();
            this.f280124e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f280124e;
            interfaceC3048a.mo12271u(217804983);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            interfaceC3048a.mo12271u(976856170);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            List<AffiliatesHeroCarouselFragment.Item> listM1993a = this.f280126g.getHeroCarousel().getAffiliatesHeroCarouselFragment().m1993a();
            interfaceC3048a.mo12271u(976863771);
            if (!listM1993a.isEmpty()) {
                AffiliatesHeroCarouselFragment.Item item = listM1993a.get(0);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                Modifier modifierM15206a = C3519q2.m15206a(companion2, "tag_curated_trips_hero_view_curated_trips_hero");
                interfaceC3048a.mo12271u(976868327);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f280127h);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new g(this.f280127h, interfaceC53449i1);
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM14163a = C3351x0.m14163a(modifierM15206a, (Function1) objMo12199O2);
                interfaceC3048a.mo12271u(976875657);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = h.f280131d;
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                C90443p0.m218323L(constraintLayoutScope.m15580o(modifierM14163a, c3662gM15583a, (Function1) objMo12199O3), item, interfaceC3048a, 0, 0);
                Modifier modifierM7561E = C2043r1.m7561E(C2043r1.m7573h(C3519q2.m15206a(companion2, "tag_curated_trips_hero_view_box"), 0.0f, 1, null), null, false, 3, null);
                interfaceC3048a.mo12271u(976891097);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(c3662gM15583a);
                Object objMo12199O4 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new i(c3662gM15583a);
                    interfaceC3048a.mo12187I(objMo12199O4);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM15580o = constraintLayoutScope.m15580o(modifierM7561E, c3662gM15584b, (Function1) objMo12199O4);
                InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15580o);
                InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
                Modifier modifierM15206a2 = C3519q2.m15206a(C2024l.f10204a.mo7509j(companion2), "tag_curated_trips_hero_view_inner_box");
                InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion3.m12812o(), false);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM15206a2);
                Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                Modifier modifierM15206a3 = C3519q2.m15206a(C2043r1.m7571f(companion2, 0.0f, 1, null), "tag_curated_trips_hero_view_scrim_1");
                C69846a c69846a = C69846a.f279765a;
                AbstractC6422c.a aVar = new AbstractC6422c.a(new AbstractC6420a.b(c69846a.m217981a()));
                int i15 = AbstractC6422c.a.f33425b;
                C81911b.m259384a(aVar, modifierM15206a3, null, interfaceC3048a, i15 | 48, 4);
                C81911b.m259384a(new AbstractC6422c.a(new AbstractC6420a.b(c69846a.m217982b())), C3519q2.m15206a(C2043r1.m7571f(companion2, 0.0f, 1, null), "tag_curated_trips_hero_view_scrim_2"), null, interfaceC3048a, i15 | 48, 4);
                C81911b.m259384a(new AbstractC6422c.a(new AbstractC6420a.b(c69846a.m217983c())), C3519q2.m15206a(C2043r1.m7571f(companion2, 0.0f, 1, null), "tag_curated_trips_hero_view_scrim_3"), null, interfaceC3048a, i15 | 48, 4);
                interfaceC3048a.mo12244l();
                Modifier modifierM7561E2 = C2043r1.m7561E(C2043r1.m7573h(C3519q2.m15206a(companion2, "tag_curated_trips_hero_view_column"), 0.0f, 1, null), null, false, 3, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion3.m12808k(), interfaceC3048a, 0);
                int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, modifierM7561E2);
                Function0<InterfaceC3377c> function0M14357a3 = companion4.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion4.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion4.m14362f());
                C2044s c2044s = C2044s.f10280a;
                C2049t1.m7612a(C2043r1.m7574i(C2043r1.m7573h(this.f280128i, 0.0f, 1, null), C42759h.m134762p(300)), interfaceC3048a, 0);
                C90443p0.m218319J(C3519q2.m15206a(companion2, "tatg_curated_trips_hero_view_tags"), this.f280126g.m1657l(), interfaceC3048a, 6, 0);
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                C90443p0.m218342b0(C3519q2.m15206a(C1998d1.m7352o(companion2, 0.0f, c18518c.m48120B5(interfaceC3048a, i16), 0.0f, c18518c.m48136D5(interfaceC3048a, i16), 5, null), "tag_curated_trips_hero_view_title"), this.f280126g.m1658m(), interfaceC3048a, 0, 0);
                C90443p0.m218331S(C3519q2.m15206a(C1998d1.m7352o(companion2, c18518c.m48144E5(interfaceC3048a, i16), 0.0f, 0.0f, 0.0f, 14, null), "tag_curated_trips_hero_view_avatar"), this.f280126g.getShopDetails(), this.f280126g.getLocation(), interfaceC3048a, 0, 0);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12244l();
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
            if (this.f280124e.getHelpersHashCode() != helpersHashCode) {
                this.f280125f.invoke();
            }
        }
    }

    /* compiled from: CuratedTripsHeroView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sv1.p0$g */
    public static final class g implements Function1<C42769r, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Integer, Unit> f280129d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Integer> f280130e;

        /* JADX WARN: Multi-variable type inference failed */
        public g(Function1<? super Integer, Unit> function1, InterfaceC53449i1<Integer> interfaceC53449i1) {
            this.f280129d = function1;
            this.f280130e = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m218392a(long j14) {
            C90443p0.m218384w0(this.f280130e, C42769r.m134845f(j14));
            this.f280129d.invoke(Integer.valueOf(C90443p0.m218382v0(this.f280130e)));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C42769r c42769r) {
            m218392a(c42769r.getPackedValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CuratedTripsHeroView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sv1.p0$h */
    public static final class h implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final h f280131d = new h();

        /* renamed from: a */
        public final void m218393a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m218393a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: CuratedTripsHeroView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sv1.p0$i */
    public static final class i implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f280132d;

        public i(C3662g c3662g) {
            this.f280132d = c3662g;
        }

        /* renamed from: a */
        public final void m218394a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f280132d.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m218394a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sv1.p0$j */
    public static final class j extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f280133d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(C3673l0 c3673l0) {
            super(1);
            this.f280133d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f280133d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sv1.p0$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f280134d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f280135e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f280136f;

        /* renamed from: g */
        public final /* synthetic */ AffiliatesCuratedTripSuccessResponseFragment f280137g;

        /* renamed from: h */
        public final /* synthetic */ Function0 f280138h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1 f280139i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, Function0 function02, InterfaceC53449i1 interfaceC53449i1) {
            super(2);
            this.f280135e = constraintLayoutScope;
            this.f280136f = function0;
            this.f280137g = affiliatesCuratedTripSuccessResponseFragment;
            this.f280138h = function02;
            this.f280139i = interfaceC53449i1;
            this.f280134d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* JADX WARN: Removed duplicated region for block: B:131:0x03c6  */
        /* JADX WARN: Removed duplicated region for block: B:93:0x029e  */
        /* JADX WARN: Type inference failed for: r13v1 */
        /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r13v3 */
        /* JADX WARN: Type inference failed for: r13v4 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void invoke(androidx.compose.runtime.InterfaceC3048a r42, int r43) {
            /*
                Method dump skipped, instructions count: 1095
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C90443p0.k.invoke(androidx.compose.runtime.a, int):void");
        }
    }

    /* compiled from: CuratedTripsHeroView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sv1.p0$l */
    public static final class l implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesNavigationBarFragments f280140d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f280141e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f280142f;

        public l(AffiliatesNavigationBarFragments affiliatesNavigationBarFragments, Function0<Unit> function0, InterfaceC74590v interfaceC74590v) {
            this.f280140d = affiliatesNavigationBarFragments;
            this.f280141e = function0;
            this.f280142f = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m218395a() {
            List<AffiliatesCloseAction.Analytic> listM117176a;
            AffiliatesCloseAction affiliatesCloseAction = this.f280140d.getLeadingButton().getAffiliateButton().getAction().getAffiliatesButtonAction().getAffiliatesCloseAction();
            if (affiliatesCloseAction != null && (listM117176a = affiliatesCloseAction.m117176a()) != null) {
                InterfaceC74590v interfaceC74590v = this.f280142f;
                Iterator<T> it = listM117176a.iterator();
                while (it.hasNext()) {
                    AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent = ((AffiliatesCloseAction.Analytic) it.next()).getAffiliatesInteractionAnalyticEvent();
                    String payload = affiliatesInteractionAnalyticEvent != null ? affiliatesInteractionAnalyticEvent.getPayload() : null;
                    if (payload == null) {
                        payload = "";
                    }
                    C75879b.m237731L(interfaceC74590v, null, payload, 1, null);
                }
            }
            this.f280141e.invoke();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m218395a();
            return Unit.f159932a;
        }
    }

    /* compiled from: CuratedTripsHeroView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sv1.p0$m */
    public static final class m implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesNavigationBarFragments f280143d;

        public m(AffiliatesNavigationBarFragments affiliatesNavigationBarFragments) {
            this.f280143d = affiliatesNavigationBarFragments;
        }

        /* renamed from: a */
        public final void m218396a(InterfaceC77038w semantics) {
            Icon icon;
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            EgdsButton.Icon icon2 = this.f280143d.getLeadingButton().getAffiliateButton().getButton().getEgdsButton().getIcon();
            C77035t.m241632d0(semantics, String.valueOf((icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getDescription()));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            m218396a(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: CuratedTripsHeroView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sv1.p0$n */
    public static final class n implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final n f280144d = new n();

        /* renamed from: a */
        public final void m218397a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), C42759h.m134762p(10), 0.0f, 4, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m218397a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: CuratedTripsHeroView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sv1.p0$o */
    public static final class o implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f280145d;

        /* renamed from: e */
        public final /* synthetic */ AffiliatesNavigationBarFragments f280146e;

        /* renamed from: f */
        public final /* synthetic */ C3662g f280147f;

        public o(C3662g c3662g, AffiliatesNavigationBarFragments affiliatesNavigationBarFragments, C3662g c3662g2) {
            this.f280145d = c3662g;
            this.f280146e = affiliatesNavigationBarFragments;
            this.f280147f = c3662g2;
        }

        /* renamed from: a */
        public final void m218398a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f280145d.getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), !this.f280146e.m1826e().isEmpty() ? this.f280147f.getStart() : constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m218398a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: CuratedTripsHeroView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sv1.p0$p */
    public static final class p implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesNavigationBarFragments.TrailingButton f280148d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f280149e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f280150f;

        public p(AffiliatesNavigationBarFragments.TrailingButton trailingButton, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC74590v interfaceC74590v) {
            this.f280148d = trailingButton;
            this.f280149e = interfaceC53449i1;
            this.f280150f = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m218399a() {
            List<AffiliatesOpenMapAction.Analytic> listM1341a;
            AffiliatesOpenMapAction affiliatesOpenMapAction = this.f280148d.getAction().getCuratedAffiliatesButtonAction().getAffiliatesOpenMapAction();
            if (affiliatesOpenMapAction != null && (listM1341a = affiliatesOpenMapAction.m1341a()) != null) {
                InterfaceC74590v interfaceC74590v = this.f280150f;
                Iterator<T> it = listM1341a.iterator();
                while (it.hasNext()) {
                    C75879b.m237761V(interfaceC74590v, null, ((AffiliatesOpenMapAction.Analytic) it.next()).getAffiliatesAnalyticEvent().getPayload(), 1, null);
                }
            }
            this.f280149e.setValue(Boolean.TRUE);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m218399a();
            return Unit.f159932a;
        }
    }

    /* compiled from: CuratedTripsHeroView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sv1.p0$q */
    public static final class q implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesNavigationBarFragments.TrailingButton f280151d;

        public q(AffiliatesNavigationBarFragments.TrailingButton trailingButton) {
            this.f280151d = trailingButton;
        }

        /* renamed from: a */
        public final void m218400a(InterfaceC77038w semantics) {
            Icon icon;
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            EgdsButton.Icon icon2 = this.f280151d.getButton().getEgdsButton().getIcon();
            C77035t.m241632d0(semantics, String.valueOf((icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getDescription()));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            m218400a(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: CuratedTripsHeroView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sv1.p0$r */
    public static final class r implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f280152d;

        public r(C3662g c3662g) {
            this.f280152d = c3662g;
        }

        /* renamed from: a */
        public final void m218401a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f280152d.getStart(), C42759h.m134762p(2), 0.0f, 4, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m218401a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: CuratedTripsHeroView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sv1.p0$s */
    public static final class s implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesNavigationBarFragments.TrailingButton f280153d;

        /* renamed from: e */
        public final /* synthetic */ Context f280154e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f280155f;

        public s(AffiliatesNavigationBarFragments.TrailingButton trailingButton, Context context, InterfaceC74590v interfaceC74590v) {
            this.f280153d = trailingButton;
            this.f280154e = context;
            this.f280155f = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m218402a() {
            AffiliatesShareLinkAction affiliatesShareLinkAction = this.f280153d.getAction().getCuratedAffiliatesButtonAction().getAffiliatesShareLinkAction();
            if (affiliatesShareLinkAction != null) {
                Context context = this.f280154e;
                InterfaceC74590v interfaceC74590v = this.f280155f;
                Iterator<T> it = affiliatesShareLinkAction.m118497a().iterator();
                while (it.hasNext()) {
                    AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent = ((AffiliatesShareLinkAction.Analytic) it.next()).getAffiliatesInteractionAnalyticEvent();
                    String payload = affiliatesInteractionAnalyticEvent != null ? affiliatesInteractionAnalyticEvent.getPayload() : null;
                    if (payload == null) {
                        payload = "";
                    }
                    C75879b.m237708D0(interfaceC74590v, null, payload, 1, null);
                }
                C90443p0.m218324L0(context, affiliatesShareLinkAction.getUrl());
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m218402a();
            return Unit.f159932a;
        }
    }

    /* compiled from: CuratedTripsHeroView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sv1.p0$t */
    public static final class t implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesNavigationBarFragments.TrailingButton f280156d;

        public t(AffiliatesNavigationBarFragments.TrailingButton trailingButton) {
            this.f280156d = trailingButton;
        }

        /* renamed from: a */
        public final void m218403a(InterfaceC77038w semantics) {
            Icon icon;
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            EgdsButton.Icon icon2 = this.f280156d.getButton().getEgdsButton().getIcon();
            C77035t.m241632d0(semantics, String.valueOf((icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getDescription()));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            m218403a(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: CuratedTripsHeroView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sv1.p0$u */
    public static final class u implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final u f280157d = new u();

        /* renamed from: a */
        public final void m218404a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), C42759h.m134762p(20), 0.0f, 4, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m218404a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: CuratedTripsHeroView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sv1.p0$v */
    public /* synthetic */ class v {

        /* renamed from: a */
        public static final /* synthetic */ int[] f280158a;

        static {
            int[] iArr = new int[AbstractC4126q.a.values().length];
            try {
                iArr[AbstractC4126q.a.ON_RESUME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC4126q.a.ON_PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f280158a = iArr;
        }
    }

    /* renamed from: A0 */
    public static final Unit m218302A0() {
        return Unit.f159932a;
    }

    /* renamed from: B0 */
    public static final void m218304B0(Modifier modifier, @NotNull final EgdsAvatar egdsAvatar, final String str, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        boolean z14;
        Modifier modifier3;
        int i17;
        Object obj;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier4;
        AffliateImage affliateImage;
        Intrinsics.checkNotNullParameter(egdsAvatar, "egdsAvatar");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(455792607);
        int i18 = i15 & 1;
        if (i18 != 0) {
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(egdsAvatar) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier4 = modifier2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            Modifier modifier5 = i18 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(455792607, i16, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsToolbarAvatar (CuratedTripsHeroView.kt:792)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(modifier5, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            EgdsAvatar.Image image = egdsAvatar.getImage();
            String url = (image == null || (affliateImage = image.getAffliateImage()) == null) ? null : affliateImage.getUrl();
            interfaceC3048aMo12172C.mo12271u(-1443580653);
            if (url == null) {
                modifier3 = modifier5;
                i17 = 1;
                obj = null;
                z14 = false;
            } else {
                AbstractC62206h.Remote remote = new AbstractC62206h.Remote(url, false, null, false, 14, null);
                C18518c c18518c = C18518c.f60317a;
                int i19 = C18518c.f60318b;
                AbstractC62205g.SizeValue sizeValue = new AbstractC62205g.SizeValue(c18518c.m48399l(interfaceC3048aMo12172C, i19), c18518c.m48399l(interfaceC3048aMo12172C, i19), null);
                z14 = false;
                EnumC62199a enumC62199a = EnumC62199a.f247576m;
                Modifier modifier6 = modifier5;
                EnumC62201c enumC62201c = EnumC62201c.f247587e;
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "curated_trips_avatar_test_tag");
                interfaceC3048aMo12172C.mo12271u(1368574055);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: sv1.e0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C90443p0.m218306C0((InterfaceC77038w) obj2);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                modifier3 = modifier6;
                i17 = 1;
                obj = null;
                C18399a0.m45666b(remote, C3080h.m12843a(C77028m.m241495c(modifierM15206a, (Function1) objMo12199O), C2329e.m8723g()), null, sizeValue, enumC62199a, null, enumC62201c, 0, false, null, null, null, null, interfaceC3048aMo12172C, 1597440, 0, 8100);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1443560949);
            if (str != null) {
                Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "curated_trips_name_text_test_tag"), C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null);
                interfaceC3048aMo12172C.mo12271u(1368583583);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(str);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: sv1.f0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C90443p0.m218308D0(str, (InterfaceC77038w) obj2);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(str, new AbstractC52073a.c(EnumC52076d.f208150g, EnumC52075c.f208134e, 0, null, 12, null), C77028m.m241498f(modifierM7352o, z14, (Function1) objMo12199O2, i17, obj), C33529t.INSTANCE.m99604b(), 1, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 27648, 32);
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier4 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C90443p0.m218310E0(modifier4, egdsAvatar, str, i14, i15, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: C0 */
    public static final Unit m218306C0(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: D0 */
    public static final Unit m218308D0(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: E0 */
    public static final Unit m218310E0(Modifier modifier, EgdsAvatar egdsAvatar, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218304B0(modifier, egdsAvatar, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0201  */
    /* renamed from: F0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m218312F0(androidx.compose.p019ui.Modifier r28, final int r29, @org.jetbrains.annotations.NotNull final pc3.EnumC59867a r30, final java.lang.String r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C90443p0.m218312F0(androidx.compose.ui.Modifier, int, pc3.a, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: G0 */
    public static final Unit m218314G0(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: H0 */
    public static final Unit m218316H0(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, String.valueOf(str));
        return Unit.f159932a;
    }

    /* renamed from: I0 */
    public static final Unit m218318I0(Modifier modifier, int i14, EnumC59867a enumC59867a, String str, Function0 function0, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m218312F0(modifier, i14, enumC59867a, str, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m218319J(Modifier modifier, @NotNull final List<AffiliatesCuratedTripSuccessResponseFragment.Tag> tags, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(tags, "tags");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-314505036);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(tags) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-314505036, i16, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripHeroTags (CuratedTripsHeroView.kt:296)");
            }
            if (tags.isEmpty()) {
                modifier3 = modifier4;
            } else {
                C18518c c18518c = C18518c.f60317a;
                int i18 = C18518c.f60318b;
                modifier3 = modifier4;
                FlowKt.m49506c(C3519q2.m15206a(C1998d1.m7352o(modifier4, c18518c.m48144E5(interfaceC3048aMo12172C, i18), c18518c.m48128C5(interfaceC3048aMo12172C, i18), c18518c.m48128C5(interfaceC3048aMo12172C, i18), 0.0f, 8, null), "curated_trips_flow_row_test_tag"), null, null, c18518c.m48112A5(interfaceC3048aMo12172C, i18), null, c18518c.m48112A5(interfaceC3048aMo12172C, i18), null, C76975c.m241308e(-2080848257, true, new a(tags), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 12582912, 86);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90443p0.m218321K(modifier3, tags, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final Unit m218321K(Modifier modifier, List list, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218319J(modifier, list, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final void m218323L(Modifier modifier, @NotNull final AffiliatesHeroCarouselFragment.Item data, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        AffiliatesHeroCarouselImageItemFragment.Image image;
        ImageFragments imageFragments;
        AffiliatesHeroCarouselVideoItemFragment.Video video;
        AffiliatesVideoFragment affiliatesVideoFragment;
        AffiliatesVideoFragment.Video video2;
        AffiliatesVideoFragment.OnVideo onVideo;
        AffiliatesVideoFragment.Url url;
        AffiliatesVideoFragment.OnURI onURI;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1112232617);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1112232617, i16, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsHero (CuratedTripsHeroView.kt:226)");
            }
            interfaceC3048aMo12172C.mo12271u(-374770103);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            int i18 = ((Configuration) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenHeightDp;
            data.getAffiliatesHeroCarouselVideoItemFragment();
            final InterfaceC4149x interfaceC4149x = (InterfaceC4149x) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            interfaceC3048aMo12172C.mo12271u(-374762139);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC4149x);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: sv1.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C90443p0.m218327O(interfaceC4149x, interfaceC53449i1, (C53423d0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167423c(interfaceC4149x, (Function1) objMo12199O2, interfaceC3048aMo12172C, 0);
            AffiliatesHeroCarouselVideoItemFragment affiliatesHeroCarouselVideoItemFragment = data.getAffiliatesHeroCarouselVideoItemFragment();
            if (((affiliatesHeroCarouselVideoItemFragment == null || (video = affiliatesHeroCarouselVideoItemFragment.getVideo()) == null || (affiliatesVideoFragment = video.getAffiliatesVideoFragment()) == null || (video2 = affiliatesVideoFragment.getVideo()) == null || (onVideo = video2.getOnVideo()) == null || (url = onVideo.getUrl()) == null || (onURI = url.getOnURI()) == null) ? null : onURI.getValue()) == null) {
                interfaceC3048aMo12172C.mo12271u(1267933742);
                AffiliatesHeroCarouselImageItemFragment affiliatesHeroCarouselImageItemFragment = data.getAffiliatesHeroCarouselImageItemFragment();
                String url2 = (affiliatesHeroCarouselImageItemFragment == null || (image = affiliatesHeroCarouselImageItemFragment.getImage()) == null || (imageFragments = image.getImageFragments()) == null) ? null : imageFragments.getUrl();
                if (url2 == null) {
                    modifier3 = modifier4;
                } else {
                    modifier3 = modifier4;
                    C18399a0.m45666b(new AbstractC62206h.Remote(url2, false, null, false, 14, null), C2043r1.m7574i(C2043r1.m7573h(C3519q2.m15206a(modifier4, "curated_trips_hero_image_test_tag"), 0.0f, 1, null), C42759h.m134762p(C42759h.m134762p(i18) * 0.9f)), null, null, EnumC62199a.f247573j, new EGDSImageRoundCorner(EnumC62203e.f247604e, C41062e.m123518e(EnumC62202d.f247593d)), null, 0, false, null, null, null, null, interfaceC3048aMo12172C, 221184, 0, 8140);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1268619896);
                boolean zM218325M = m218325M(interfaceC53449i1);
                EGDSTeamVideoGestureControlsParams eGDSTeamVideoGestureControlsParams = new EGDSTeamVideoGestureControlsParams(data.getAffiliatesHeroCarouselVideoItemFragment().getVideo().getAffiliatesVideoFragment().getVideo().getOnVideo().getUrl().getOnURI().getValue(), true, 0.0f);
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7574i(C2043r1.m7573h(modifier4, 0.0f, 1, null), C42759h.m134762p(C42759h.m134762p(i18) * 0.9f)), "curated_trips_video_test_tag");
                interfaceC3048aMo12172C.mo12271u(-374701718);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: sv1.s
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C90443p0.m218329Q();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                modifier3 = modifier4;
                C65325a.m204362c(modifierM15206a, eGDSTeamVideoGestureControlsParams, zM218325M, true, false, false, null, (Function0) objMo12199O3, null, interfaceC3048aMo12172C, (EGDSTeamVideoGestureControlsParams.f317124d << 3) | 14380032, 256);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90443p0.m218330R(modifier3, data, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L0 */
    public static final void m218324L0(@NotNull Context context, @NotNull String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", url);
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TITLE", "CuratedTrips");
        intent.setFlags(268435456);
        C0149a.startActivity(context, Intent.createChooser(intent, null), null);
    }

    /* renamed from: M */
    public static final boolean m218325M(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: N */
    public static final void m218326N(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: O */
    public static final InterfaceC53418c0 m218327O(InterfaceC4149x interfaceC4149x, final InterfaceC53449i1 interfaceC53449i1, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        InterfaceC4139u interfaceC4139u = new InterfaceC4139u() { // from class: sv1.h
            @Override // androidx.view.InterfaceC4139u
            public final void onStateChanged(InterfaceC4149x interfaceC4149x2, AbstractC4126q.a aVar) {
                C90443p0.m218328P(interfaceC53449i1, interfaceC4149x2, aVar);
            }
        };
        interfaceC4149x.getLifecycle().mo18743a(interfaceC4139u);
        return new b(interfaceC4149x, interfaceC4139u);
    }

    /* renamed from: P */
    public static final void m218328P(InterfaceC53449i1 interfaceC53449i1, InterfaceC4149x interfaceC4149x, AbstractC4126q.a event) {
        Intrinsics.checkNotNullParameter(interfaceC4149x, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        int i14 = v.f280158a[event.ordinal()];
        if (i14 == 1) {
            m218326N(interfaceC53449i1, true);
        } else {
            if (i14 != 2) {
                return;
            }
            m218326N(interfaceC53449i1, false);
        }
    }

    /* renamed from: Q */
    public static final Unit m218329Q() {
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m218330R(Modifier modifier, AffiliatesHeroCarouselFragment.Item item, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218323L(modifier, item, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final void m218331S(Modifier modifier, @NotNull final AffiliatesCuratedTripSuccessResponseFragment.ShopDetails shopDetail, @NotNull final AffiliatesCuratedTripSuccessResponseFragment.Location location, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        AffiliatesSpannableText affiliatesSpannableText;
        List<AffiliatesSpannableText.InlineContent> listM119443b;
        AffiliatesSpannableText.InlineContent inlineContent;
        AffiliatesText affiliatesText;
        Intrinsics.checkNotNullParameter(shopDetail, "shopDetail");
        Intrinsics.checkNotNullParameter(location, "location");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2080499324);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(shopDetail) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(location) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(2080499324, i16, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsHeroAvatar (CuratedTripsHeroView.kt:349)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            interfaceC3048aMo12172C.mo12271u(-1394075282);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(shopDetail) | interfaceC3048aMo12172C.mo12203Q(context);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: sv1.y
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C90443p0.m218332T(shopDetail, context);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(modifier4, false, null, null, (Function0) objMo12199O, 7, null);
            Modifier modifier5 = modifier4;
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12809l = companion.m12809l();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12809l, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM8471d);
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
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(shopDetail.getAffiliateCreatorShopFragment().getCreator().getAffiliateCreatorFragment().getCreatorImage().getImage().m120543g(), false, null, false, 14, null);
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            AbstractC62205g.SizeValue sizeValue = new AbstractC62205g.SizeValue(c18518c.m48391k(interfaceC3048aMo12172C, i18), c18518c.m48391k(interfaceC3048aMo12172C, i18), null);
            EnumC62199a enumC62199a = EnumC62199a.f247576m;
            EnumC62201c enumC62201c = EnumC62201c.f247587e;
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion3, "curated_trips_avatar_test_tag");
            interfaceC3048aMo12172C.mo12271u(1164168963);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion4.m12453a()) {
                objMo12199O2 = new Function1() { // from class: sv1.z
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C90443p0.m218333U((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i19 = i16;
            C18399a0.m45666b(remote, C3080h.m12843a(BorderKt.m6643e(C77028m.m241495c(modifierM15206a, (Function1) objMo12199O2), C1962k.m7183a(c18518c.m48367h(interfaceC3048aMo12172C, i18), C18516a.f60310a.m48071z0(interfaceC3048aMo12172C, C18516a.f60311b)), C2329e.m8720d(c18518c.m48375i(interfaceC3048aMo12172C, i18))), C2329e.m8723g()), null, sizeValue, enumC62199a, null, enumC62201c, 0, false, null, null, null, null, interfaceC3048aMo12172C, 1597440, 0, 8100);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            Modifier modifierM7352o = C1998d1.m7352o(companion3, c18518c.m48112A5(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 0.0f, 14, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM15206a2 = C3519q2.m15206a(companion3, "curated_trips_name_text_test_tag");
            interfaceC3048aMo12172C.mo12271u(-916228556);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(shopDetail);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion4.m12453a()) {
                objMo12199O3 = new Function1() { // from class: sv1.a0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C90443p0.m218334V(shopDetail, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a2, false, (Function1) objMo12199O3, 1, null);
            String shopName = shopDetail.getAffiliateCreatorShopFragment().getShopName();
            EnumC52076d enumC52076d = EnumC52076d.f208149f;
            EnumC52075c enumC52075c = EnumC52075c.f208141l;
            C18465v0.m46468a(shopName, new AbstractC52073a.c(enumC52076d, enumC52075c, 0, null, 12, null), modifierM241498f, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            AffiliateCreatorFragment.PartnerEngagementText partnerEngagementText = shopDetail.getAffiliateCreatorShopFragment().getCreator().getAffiliateCreatorFragment().getPartnerEngagementText();
            final String text = (partnerEngagementText == null || (affiliatesSpannableText = partnerEngagementText.getAffiliatesSpannableText()) == null || (listM119443b = affiliatesSpannableText.m119443b()) == null || (inlineContent = listM119443b.get(0)) == null || (affiliatesText = inlineContent.getAffiliatesText()) == null) ? null : affiliatesText.getText();
            interfaceC3048aMo12172C.mo12271u(-916209593);
            if (text != null) {
                Modifier modifierM7352o2 = C1998d1.m7352o(C3519q2.m15206a(companion3, "curated_trips_partner_engagement_text_test_tag"), 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 13, null);
                interfaceC3048aMo12172C.mo12271u(-2132985031);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(text);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O4 == companion4.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: sv1.b0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C90443p0.m218335W(text, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(text, new AbstractC52073a.b(EnumC52076d.f208148e, enumC52075c, 0, null, 12, null), C77028m.m241498f(modifierM7352o2, false, (Function1) objMo12199O4, 1, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            m218337Y(C3519q2.m15206a(C1998d1.m7352o(companion3, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i18), 0.0f, c18518c.m48477u5(interfaceC3048aMo12172C, i18), 5, null), "tag_curated_trips_hero_view_location"), location, interfaceC3048aMo12172C, (i19 >> 3) & 112, 0);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90443p0.m218336X(modifier3, shopDetail, location, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: T */
    public static final Unit m218332T(AffiliatesCuratedTripSuccessResponseFragment.ShopDetails shopDetails, Context context) {
        String destination;
        AffiliateCreatorShopFragment.ShopLinkAction shopLinkAction = shopDetails.getAffiliateCreatorShopFragment().getShopLinkAction();
        AffiliatesNavigateAction affiliatesNavigateAction = shopLinkAction != null ? shopLinkAction.getAffiliatesNavigateAction() : null;
        if (affiliatesNavigateAction != null && (destination = affiliatesNavigateAction.getDestination()) != null) {
            C65483a.m204830c(C65483a.f262433a, context, destination, false, false, true, false, false, 40, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m218333U(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m218334V(AffiliatesCuratedTripSuccessResponseFragment.ShopDetails shopDetails, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, shopDetails.getAffiliateCreatorShopFragment().getShopName());
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m218335W(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final Unit m218336X(Modifier modifier, AffiliatesCuratedTripSuccessResponseFragment.ShopDetails shopDetails, AffiliatesCuratedTripSuccessResponseFragment.Location location, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218331S(modifier, shopDetails, location, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final void m218337Y(Modifier modifier, @NotNull final AffiliatesCuratedTripSuccessResponseFragment.Location location, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(location, "location");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1235649024);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(location) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1235649024, i16, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsHeroLocation (CuratedTripsHeroView.kt:431)");
            }
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier3);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion2, "curated_trips_place_test_tag");
            int i18 = C18515R.drawable.icon__place;
            EnumC59867a enumC59867a = EnumC59867a.f237974e;
            EnumC52075c enumC52075c = EnumC52075c.f208141l;
            C18470y.m46500a(i18, enumC59867a, modifierM15206a, null, Integer.valueOf(enumC52075c.getColor()), interfaceC3048aMo12172C, 432, 8);
            interfaceC3048aMo12172C.mo12271u(1517280591);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(location);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: sv1.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C90443p0.m218338Z(location, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(location.getAffiliatesIconText().getText().getEgdsStylizedTextFragment().getText(), new AbstractC52073a.b(EnumC52076d.f208148e, enumC52075c, 0, null, 12, null), C3519q2.m15206a(C77028m.m241498f(companion2, false, (Function1) objMo12199O, 1, null), "tag_curated_trips_hero_view_location_text"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90443p0.m218340a0(modifier3, location, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Z */
    public static final Unit m218338Z(AffiliatesCuratedTripSuccessResponseFragment.Location location, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, location.getAffiliatesIconText().getText().getEgdsStylizedTextFragment().getText());
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m218340a0(Modifier modifier, AffiliatesCuratedTripSuccessResponseFragment.Location location, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218337Y(modifier, location, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final void m218342b0(Modifier modifier, @NotNull final List<AffiliatesCuratedTripSuccessResponseFragment.Title> title, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(title, "title");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(770911228);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(title) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(770911228, i16, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsHeroTitle (CuratedTripsHeroView.kt:325)");
            }
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier3);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(-63342715);
            if (!title.isEmpty()) {
                AffiliatesText affiliatesText = title.get(0).getAffiliatesSpannableText().m119443b().get(0).getAffiliatesText();
                String text = affiliatesText != null ? affiliatesText.getText() : null;
                if (text != null) {
                    Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "curated_trips_title_text_test_tag");
                    C18518c c18518c = C18518c.f60317a;
                    int i18 = C18518c.f60318b;
                    C18465v0.m46468a(text, new AbstractC52073a.e(EnumC52076d.f208150g, EnumC52075c.f208141l, 0, null, 12, null), C1998d1.m7352o(modifierM15206a, c18518c.m48144E5(interfaceC3048aMo12172C, i18), 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i18), 0.0f, 10, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.e.f208129f << 3, 56);
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90443p0.m218344c0(modifier3, title, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c0 */
    public static final Unit m218344c0(Modifier modifier, List list, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218342b0(modifier, list, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01bb  */
    /* renamed from: d0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m218346d0(androidx.compose.p019ui.Modifier r16, @org.jetbrains.annotations.NotNull final ac.AffiliatesNavigationBarFragments r17, kotlin.jvm.functions.Function0<kotlin.Unit> r18, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<java.lang.Boolean> r19, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 565
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C90443p0.m218346d0(androidx.compose.ui.Modifier, ac.s4, kotlin.jvm.functions.Function0, n0.i1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e0 */
    public static final Unit m218348e0() {
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final Unit m218350f0(int i14) {
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final int m218352g0(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: h0 */
    public static final void m218354h0(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: i0 */
    public static final Unit m218356i0(Function1 function1, InterfaceC53449i1 interfaceC53449i1, C42769r c42769r) {
        m218354h0(interfaceC53449i1, C42769r.m134845f(c42769r.getPackedValue()));
        function1.invoke(Integer.valueOf(m218352g0(interfaceC53449i1)));
        return Unit.f159932a;
    }

    /* renamed from: j0 */
    public static final Unit m218358j0(Modifier modifier, AffiliatesNavigationBarFragments affiliatesNavigationBarFragments, Function0 function0, InterfaceC53449i1 interfaceC53449i1, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218346d0(modifier, affiliatesNavigationBarFragments, function0, interfaceC53449i1, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v4, types: [boolean, int] */
    /* renamed from: k0 */
    public static final void m218360k0(@NotNull final ConstraintLayoutScope constraintLayoutScope, @NotNull final Context context, @NotNull final AffiliatesNavigationBarFragments data, @NotNull final Function0<Unit> onDismiss, @NotNull final InterfaceC53449i1<Boolean> showFullMap, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        C3662g c3662g;
        C3662g c3662g2;
        C3662g c3662g3;
        boolean z14;
        String str;
        int i17;
        Icon icon;
        Icon icon2;
        ?? r34;
        String str2;
        final C3662g c3662g4;
        int i18;
        Icon icon3;
        Icon icon4;
        Modifier modifier;
        String str3;
        Icon icon5;
        Icon icon6;
        MarkFragment markFragment;
        MarkFragment markFragment2;
        AffiliateButton affiliateButton;
        Intrinsics.checkNotNullParameter(constraintLayoutScope, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(showFullMap, "showFullMap");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-174940420);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(constraintLayoutScope) : interfaceC3048aMo12172C.mo12203Q(constraintLayoutScope) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(context) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(data) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(showFullMap) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-174940420, i15, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsHeroToolbarContent (CuratedTripsHeroView.kt:519)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            C3662g c3662gM15585c = c3648aM15582q.m15585c();
            C3662g c3662gM15586d = c3648aM15582q.m15586d();
            AffiliatesNavigationBarFragments.LeadingButton leadingButton = data.getLeadingButton();
            AffiliateButton.Button button = (leadingButton == null || (affiliateButton = leadingButton.getAffiliateButton()) == null) ? null : affiliateButton.getButton();
            interfaceC3048aMo12172C.mo12271u(44010180);
            AffiliateButton.Button button2 = button;
            if (button2 == null) {
                i16 = i15;
                c3662g = c3662gM15586d;
                c3662g2 = c3662gM15584b;
                r34 = 0;
                c3662g3 = c3662gM15585c;
                str = "icon__";
                i17 = 48;
            } else {
                EgdsButton.Icon icon7 = button2.getEgdsButton().getIcon();
                String token = (icon7 == null || (icon2 = icon7.getIcon()) == null) ? null : icon2.getToken();
                interfaceC3048aMo12172C.mo12271u(44010623);
                Integer numM195972m = token == null ? null : C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(44012468);
                if (numM195972m == null) {
                    i16 = i15;
                    c3662g = c3662gM15586d;
                    c3662g2 = c3662gM15584b;
                    z14 = false;
                    c3662g3 = c3662gM15585c;
                    str = "icon__";
                    i17 = 48;
                } else {
                    int iIntValue = numM195972m.intValue();
                    Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "curated_trips_close_test_tag");
                    interfaceC3048aMo12172C.mo12271u(-894693054);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                    if (objMo12199O == companion.m12453a()) {
                        objMo12199O = new Function1() { // from class: sv1.c0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C90443p0.m218362l0((C3660f) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    Modifier modifierM15580o = constraintLayoutScope.m15580o(modifierM15206a, c3662gM15583a, (Function1) objMo12199O);
                    EnumC59867a enumC59867a = EnumC59867a.f237977h;
                    EgdsButton.Icon icon8 = button2.getEgdsButton().getIcon();
                    String description = (icon8 == null || (icon = icon8.getIcon()) == null) ? null : icon.getDescription();
                    interfaceC3048aMo12172C.mo12271u(-894681489);
                    i16 = i15;
                    boolean zMo12203Q = ((i15 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(data) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                        objMo12199O2 = new Function0() { // from class: sv1.i0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C90443p0.m218364m0(data, onDismiss, interfaceC74590vM234673a);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    c3662g = c3662gM15586d;
                    c3662g2 = c3662gM15584b;
                    c3662g3 = c3662gM15585c;
                    z14 = false;
                    str = "icon__";
                    i17 = 48;
                    m218312F0(modifierM15580o, iIntValue, enumC59867a, description, (Function0) objMo12199O2, interfaceC3048aMo12172C, 384, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                r34 = z14;
            }
            interfaceC3048aMo12172C.mo12262r();
            AffiliatesNavigationBarFragments.NavigationLogo navigationLogo = data.getNavigationLogo();
            String token2 = (navigationLogo == null || (markFragment2 = navigationLogo.getMarkFragment()) == null) ? null : markFragment2.getToken();
            interfaceC3048aMo12172C.mo12271u(44045855);
            Integer numM195972m2 = token2 == null ? null : C62963h.m195972m(token2, CarConstants.KEY_MARK, interfaceC3048aMo12172C, i17, r34);
            interfaceC3048aMo12172C.mo12262r();
            AffiliatesNavigationBarFragments.NavigationLogo navigationLogo2 = data.getNavigationLogo();
            String strValueOf = String.valueOf((navigationLogo2 == null || (markFragment = navigationLogo2.getMarkFragment()) == null) ? null : markFragment.getDescription());
            interfaceC3048aMo12172C.mo12271u(44050754);
            if (numM195972m2 == null) {
                str2 = str;
            } else {
                AbstractC62206h.Local local = new AbstractC62206h.Local(numM195972m2.intValue(), r34);
                Modifier modifierM15206a2 = C3519q2.m15206a(Modifier.INSTANCE, "curated_trips_mark_one_key_test_tag");
                interfaceC3048aMo12172C.mo12271u(2103364562);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: sv1.j0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C90443p0.m218366n0((C3660f) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM15580o2 = constraintLayoutScope.m15580o(modifierM15206a2, c3662g2, (Function1) objMo12199O3);
                C18518c c18518c = C18518c.f60317a;
                int i19 = C18518c.f60318b;
                str2 = str;
                C18399a0.m45666b(local, modifierM15580o2, strValueOf, new AbstractC62205g.SizeValue(C42759h.m134762p(c18518c.m48508y4(interfaceC3048aMo12172C, i19) + c18518c.m48143E4(interfaceC3048aMo12172C, i19)), C42759h.m134762p(c18518c.m48215N4(interfaceC3048aMo12172C, i19) + c18518c.m48388j4(interfaceC3048aMo12172C, i19)), null), null, null, EnumC62201c.f247586d, 0, false, null, null, null, null, interfaceC3048aMo12172C, 1572864, 0, 8112);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(44074753);
            if (data.m1826e().isEmpty()) {
                c3662g4 = c3662g;
                i18 = 48;
            } else {
                final AffiliatesNavigationBarFragments.TrailingButton trailingButton = data.m1826e().get(r34);
                EgdsButton.Icon icon9 = trailingButton.getButton().getEgdsButton().getIcon();
                String token3 = (icon9 == null || (icon6 = icon9.getIcon()) == null) ? null : icon6.getToken();
                interfaceC3048aMo12172C.mo12271u(44078143);
                Integer numM195972m3 = token3 == null ? null : C62963h.m195972m(token3, str2, interfaceC3048aMo12172C, 48, r34);
                interfaceC3048aMo12172C.mo12262r();
                if (numM195972m3 == null) {
                    i18 = 48;
                    c3662g4 = c3662g;
                } else {
                    int iIntValue2 = numM195972m3.intValue();
                    Modifier modifierM15206a3 = C3519q2.m15206a(Modifier.INSTANCE, "curated_trips_map_test_tag");
                    interfaceC3048aMo12172C.mo12271u(2103387648);
                    c3662g4 = c3662g;
                    boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(c3662g4);
                    Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12268t || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O4 = new Function1() { // from class: sv1.k0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C90443p0.m218368o0(c3662g4, (C3660f) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    Modifier modifierM15580o3 = constraintLayoutScope.m15580o(modifierM15206a3, c3662g3, (Function1) objMo12199O4);
                    EnumC59867a enumC59867a2 = EnumC59867a.f237977h;
                    EgdsButton.Icon icon10 = trailingButton.getButton().getEgdsButton().getIcon();
                    if (icon10 == null || (icon5 = icon10.getIcon()) == null) {
                        modifier = modifierM15580o3;
                        str3 = null;
                    } else {
                        String description2 = icon5.getDescription();
                        modifier = modifierM15580o3;
                        str3 = description2;
                    }
                    interfaceC3048aMo12172C.mo12271u(2103399435);
                    boolean zMo12203Q2 = ((i16 & 57344) == 16384 ? true : r34) | interfaceC3048aMo12172C.mo12203Q(trailingButton) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
                    Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q2 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O5 = new Function0() { // from class: sv1.l0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C90443p0.m218370p0(showFullMap, trailingButton, interfaceC74590vM234673a);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    i18 = 48;
                    m218312F0(modifier, iIntValue2, enumC59867a2, str3, (Function0) objMo12199O5, interfaceC3048aMo12172C, 384, 0);
                    Unit unit3 = Unit.f159932a;
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            if (data.m1826e().size() > 1) {
                final AffiliatesNavigationBarFragments.TrailingButton trailingButton2 = data.m1826e().get(1);
                EgdsButton.Icon icon11 = trailingButton2.getButton().getEgdsButton().getIcon();
                String token4 = (icon11 == null || (icon4 = icon11.getIcon()) == null) ? null : icon4.getToken();
                interfaceC3048aMo12172C.mo12271u(44114015);
                Integer numM195972m4 = token4 == null ? null : C62963h.m195972m(token4, str2, interfaceC3048aMo12172C, i18, r34);
                interfaceC3048aMo12172C.mo12262r();
                if (numM195972m4 != null) {
                    int iIntValue3 = numM195972m4.intValue();
                    Modifier modifierM15206a4 = C3519q2.m15206a(Modifier.INSTANCE, "curated_trips_share_test_tag");
                    interfaceC3048aMo12172C.mo12271u(2103423647);
                    Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                    InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                    if (objMo12199O6 == companion2.m12453a()) {
                        objMo12199O6 = new Function1() { // from class: sv1.m0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C90443p0.m218372q0((C3660f) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    Modifier modifierM15580o4 = constraintLayoutScope.m15580o(modifierM15206a4, c3662g4, (Function1) objMo12199O6);
                    EnumC59867a enumC59867a3 = EnumC59867a.f237977h;
                    EgdsButton.Icon icon12 = trailingButton2.getButton().getEgdsButton().getIcon();
                    String description3 = (icon12 == null || (icon3 = icon12.getIcon()) == null) ? null : icon3.getDescription();
                    interfaceC3048aMo12172C.mo12271u(2103435084);
                    boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(trailingButton2) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(context);
                    Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q3 || objMo12199O7 == companion2.m12453a()) {
                        objMo12199O7 = new Function0() { // from class: sv1.n0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C90443p0.m218374r0(trailingButton2, context, interfaceC74590vM234673a);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O7);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    m218312F0(modifierM15580o4, iIntValue3, enumC59867a3, description3, (Function0) objMo12199O7, interfaceC3048aMo12172C, 384, 0);
                    Unit unit4 = Unit.f159932a;
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.o0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90443p0.m218376s0(constraintLayoutScope, context, data, onDismiss, showFullMap, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l0 */
    public static final Unit m218362l0(C3660f constrainAs) {
        Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
        InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), C42759h.m134762p(20), 0.0f, 4, null);
        InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: m0 */
    public static final Unit m218364m0(AffiliatesNavigationBarFragments affiliatesNavigationBarFragments, Function0 function0, InterfaceC74590v interfaceC74590v) {
        List<AffiliatesCloseAction.Analytic> listM117176a;
        AffiliatesCloseAction affiliatesCloseAction = affiliatesNavigationBarFragments.getLeadingButton().getAffiliateButton().getAction().getAffiliatesButtonAction().getAffiliatesCloseAction();
        if (affiliatesCloseAction != null && (listM117176a = affiliatesCloseAction.m117176a()) != null) {
            Iterator<T> it = listM117176a.iterator();
            while (it.hasNext()) {
                AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent = ((AffiliatesCloseAction.Analytic) it.next()).getAffiliatesInteractionAnalyticEvent();
                String payload = affiliatesInteractionAnalyticEvent != null ? affiliatesInteractionAnalyticEvent.getPayload() : null;
                if (payload == null) {
                    payload = "";
                }
                C75879b.m237731L(interfaceC74590v, null, payload, 1, null);
            }
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: n0 */
    public static final Unit m218366n0(C3660f constrainAs) {
        Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
        InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: o0 */
    public static final Unit m218368o0(C3662g c3662g, C3660f constrainAs) {
        Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
        InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), c3662g.getStart(), C42759h.m134762p(12), 0.0f, 4, null);
        InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: p0 */
    public static final Unit m218370p0(InterfaceC53449i1 interfaceC53449i1, AffiliatesNavigationBarFragments.TrailingButton trailingButton, InterfaceC74590v interfaceC74590v) {
        List<AffiliatesOpenMapAction.Analytic> listM1341a;
        interfaceC53449i1.setValue(Boolean.TRUE);
        AffiliatesOpenMapAction affiliatesOpenMapAction = trailingButton.getAction().getCuratedAffiliatesButtonAction().getAffiliatesOpenMapAction();
        if (affiliatesOpenMapAction != null && (listM1341a = affiliatesOpenMapAction.m1341a()) != null) {
            Iterator<T> it = listM1341a.iterator();
            while (it.hasNext()) {
                C75879b.m237761V(interfaceC74590v, null, ((AffiliatesOpenMapAction.Analytic) it.next()).getAffiliatesAnalyticEvent().getPayload(), 1, null);
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: q0 */
    public static final Unit m218372q0(C3660f constrainAs) {
        Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
        InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), C42759h.m134762p(20), 0.0f, 4, null);
        InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: r0 */
    public static final Unit m218374r0(AffiliatesNavigationBarFragments.TrailingButton trailingButton, Context context, InterfaceC74590v interfaceC74590v) {
        AffiliatesShareLinkAction affiliatesShareLinkAction = trailingButton.getAction().getCuratedAffiliatesButtonAction().getAffiliatesShareLinkAction();
        if (affiliatesShareLinkAction != null) {
            Iterator<T> it = affiliatesShareLinkAction.m118497a().iterator();
            while (it.hasNext()) {
                AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent = ((AffiliatesShareLinkAction.Analytic) it.next()).getAffiliatesInteractionAnalyticEvent();
                String payload = affiliatesInteractionAnalyticEvent != null ? affiliatesInteractionAnalyticEvent.getPayload() : null;
                if (payload == null) {
                    payload = "";
                }
                C75879b.m237708D0(interfaceC74590v, null, payload, 1, null);
            }
            m218324L0(context, affiliatesShareLinkAction.getUrl());
        }
        return Unit.f159932a;
    }

    /* renamed from: s0 */
    public static final Unit m218376s0(ConstraintLayoutScope constraintLayoutScope, Context context, AffiliatesNavigationBarFragments affiliatesNavigationBarFragments, Function0 function0, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218360k0(constraintLayoutScope, context, affiliatesNavigationBarFragments, function0, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t0 */
    public static final void m218378t0(Function1<? super Integer, Unit> function1, @NotNull final Modifier modifier, @NotNull final AffiliatesCuratedTripSuccessResponseFragment data, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2034504053);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(function1) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(-1530373424);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: sv1.n
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C90443p0.m218380u0(((Integer) obj).intValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2034504053, i16, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsHeroView (CuratedTripsHeroView.kt:109)");
            }
            Modifier modifierM7569d = C2043r1.m7569d(C2043r1.m7573h(C3519q2.m15206a(modifier, "tag_curated_trips_hero_view_constraint_layout"), 0.0f, 1, null), 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12197N(-270267587);
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new C3673l0();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O2;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new ConstraintLayoutScope();
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O3;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O4, c3673l0, interfaceC3048aMo12172C, 4544);
            C3297c0.m13978a(C77028m.m241498f(modifierM7569d, false, new e(c3673l0), 1, null), C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, new f(constraintLayoutScope, 0, pairM15574j.m122968b(), data, function1, modifier)), pairM15574j.m122967a(), interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Function1<? super Integer, Unit> function12 = function1;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90443p0.m218386x0(function12, modifier, data, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u0 */
    public static final Unit m218380u0(int i14) {
        return Unit.f159932a;
    }

    /* renamed from: v0 */
    public static final int m218382v0(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: w0 */
    public static final void m218384w0(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: x0 */
    public static final Unit m218386x0(Function1 function1, Modifier modifier, AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218378t0(function1, modifier, affiliatesCuratedTripSuccessResponseFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /* renamed from: y0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m218388y0(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r23, final ac.AffiliatesCuratedTripSuccessResponseFragment r24, kotlin.jvm.functions.Function0<kotlin.Unit> r25, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<java.lang.Boolean> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C90443p0.m218388y0(androidx.compose.ui.Modifier, ac.o2, kotlin.jvm.functions.Function0, n0.i1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: z0 */
    public static final Unit m218390z0(Modifier modifier, AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, Function0 function0, InterfaceC53449i1 interfaceC53449i1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218388y0(modifier, affiliatesCuratedTripSuccessResponseFragment, function0, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
