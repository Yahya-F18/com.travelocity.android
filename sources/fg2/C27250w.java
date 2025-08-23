package fg2;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.focus.InterfaceC3127m;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.AbstractC3668j;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.C3684r0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import cd2.AbstractC7918j1;
import cd2.AbstractC7937n1;
import cd2.C7963u;
import cd2.CardLinkData;
import cd2.LodgingCardData;
import cd2.LodgingPropertyListingScrollTracking;
import cd2.Resource;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import du3.C23268a;
import fg2.InterfaceC27251x;
import java.util.Iterator;
import java.util.List;
import ke.EgdsBasicMap;
import ke.EgdsMapFeature;
import ke.Image;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52077e;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p302hy.PropertyMapQuery;
import p497oy.LodgingCard;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import rz2.C66903q;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import sb3.EnumC68180e;
import sy.PropertyEGDSImageCard;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import wd2.C79203e1;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;
import yq1.C85917e;
import yq1.DynamicMapEventMetadata;

/* compiled from: MapCards.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\u001ae\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a+\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a'\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\tH\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a'\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "selectedFeatureId", "", "Lhy/a$f;", "mapCards", "Lyq1/b;", "eventMetadata", "Lke/n0$g;", "markers", "Lkotlin/Function1;", "Lfg2/x;", "", "mapInteraction", "Lkotlin/Function0;", "cardDismissAction", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/util/List;Lyq1/b;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lcd2/j1;", "listInteraction", "n", "(Lcd2/j1;Lkotlin/jvm/functions/Function1;)V", "Lsy/bj;", "mapCard", "marker", "i", "(Landroidx/compose/ui/Modifier;Lsy/bj;Lke/n0$g;Landroidx/compose/runtime/a;I)V", "", "maxCardHeight", "l", "(Landroidx/compose/ui/Modifier;Lsy/bj;FLandroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fg2.w */
/* loaded from: classes19.dex */
public final class C27250w {

    /* compiled from: MapCards.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.propertyDetailMap.MapCardsKt$MapCard$1$1", m123675f = "MapCards.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: fg2.w$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f99716d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f99717e;

        /* renamed from: f */
        public final /* synthetic */ DynamicMapEventMetadata f99718f;

        /* renamed from: g */
        public final /* synthetic */ String f99719g;

        /* renamed from: h */
        public final /* synthetic */ List<EgdsBasicMap.Marker> f99720h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC74590v interfaceC74590v, DynamicMapEventMetadata dynamicMapEventMetadata, String str, List<EgdsBasicMap.Marker> list, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f99717e = interfaceC74590v;
            this.f99718f = dynamicMapEventMetadata;
            this.f99719g = str;
            this.f99720h = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f99717e, this.f99718f, this.f99719g, this.f99720h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f99716d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC74590v interfaceC74590v = this.f99717e;
            DynamicMapEventMetadata dynamicMapEventMetadata = this.f99718f;
            String str = this.f99719g;
            C85917e.m269754i(interfaceC74590v, dynamicMapEventMetadata, str, C27228a.m80703f(str, this.f99720h), null, 8, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: MapCards.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fg2.w$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertyEGDSImageCard f99721d;

        /* renamed from: e */
        public final /* synthetic */ float f99722e;

        public b(PropertyEGDSImageCard propertyEGDSImageCard, float f14) {
            this.f99721d = propertyEGDSImageCard;
            this.f99722e = f14;
        }

        /* renamed from: a */
        public final void m80765a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1617705409, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyDetailMap.PropertyEGDSImageCard.<anonymous> (MapCards.kt:154)");
            }
            C27250w.m80762l(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), this.f99721d, this.f99722e, interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m80765a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fg2.w$c */
    public static final class c extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f99723d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C3673l0 c3673l0) {
            super(1);
            this.f99723d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f99723d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fg2.w$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f99724d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f99725e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f99726f;

        /* renamed from: g */
        public final /* synthetic */ float f99727g;

        /* renamed from: h */
        public final /* synthetic */ Image f99728h;

        /* renamed from: i */
        public final /* synthetic */ PropertyEGDSImageCard f99729i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, float f14, Image image, PropertyEGDSImageCard propertyEGDSImageCard) {
            super(2);
            this.f99725e = constraintLayoutScope;
            this.f99726f = function0;
            this.f99727g = f14;
            this.f99728h = image;
            this.f99729i = propertyEGDSImageCard;
            this.f99724d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* JADX WARN: Type inference failed for: r5v22 */
        /* JADX WARN: Type inference failed for: r5v6 */
        /* JADX WARN: Type inference failed for: r5v7, types: [a0.l, androidx.compose.ui.c$c, java.lang.Object] */
        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            ?? r54;
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f99725e.getHelpersHashCode();
            this.f99725e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f99725e;
            interfaceC3048a.mo12271u(291865072);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            C3662g c3662gM15585c = c3648aM15582q.m15585c();
            C3662g c3662gM15586d = c3648aM15582q.m15586d();
            AbstractC3668j.VerticalAnchor verticalAnchorM15675d = constraintLayoutScope.m15675d(this.f99727g);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7569d(companion, 0.0f, 1, null), "propertyMapPOIImage");
            interfaceC3048a.mo12271u(840706294);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f99728h) | interfaceC3048a.mo12268t(verticalAnchorM15675d);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new e(verticalAnchorM15675d, this.f99728h);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o = constraintLayoutScope.m15580o(modifierM15206a, c3662gM15583a, (Function1) objMo12199O);
            Image image = this.f99728h;
            String strM120541e = image != null ? image.m120541e() : null;
            if (strM120541e == null) {
                strM120541e = "";
            }
            Image image2 = this.f99728h;
            String strM120543g = image2 != null ? image2.m120543g() : null;
            String str = strM120541e;
            C18399a0.m45666b(new AbstractC62206h.Remote(strM120543g == null ? "" : strM120543g, false, null, false, 14, null), modifierM15580o, str, new AbstractC62205g.FillMaximumSize(0.0f, 1, null), EnumC62199a.f247576m, null, EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048a, 1597440, 0, 8096);
            interfaceC3048a.mo12271u(840729019);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new C3143y();
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            C3143y c3143y = (C3143y) objMo12199O2;
            interfaceC3048a.mo12262r();
            InterfaceC3127m interfaceC3127m = (InterfaceC3127m) interfaceC3048a.mo12231e(C3448c1.m14927h());
            PropertyEGDSImageCard propertyEGDSImageCard = this.f99729i;
            interfaceC3048a.mo12271u(840732836);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(interfaceC3127m);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion2.m12453a()) {
                r54 = 0;
                objMo12199O3 = new f(interfaceC3127m, c3143y, null);
                interfaceC3048a.mo12187I(objMo12199O3);
            } else {
                r54 = 0;
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167427g(propertyEGDSImageCard, (Function2) objMo12199O3, interfaceC3048a, 0);
            String title = this.f99729i.getTitle();
            EGDSTypographyAttributes eGDSTypographyAttributes = new EGDSTypographyAttributes(title == null ? "" : title, null, true, null, null, 0, 58, null);
            AbstractC52077e.g gVar = AbstractC52077e.g.f208213b;
            Modifier modifierM6657c = FocusableKt.m6657c(C3144z.m13102a(companion, c3143y), true, r54, 2, r54);
            interfaceC3048a.mo12271u(840750347);
            boolean zMo12203Q3 = interfaceC3048a.mo12203Q(this.f99728h) | interfaceC3048a.mo12268t(verticalAnchorM15675d);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12203Q3 || objMo12199O4 == companion2.m12453a()) {
                objMo12199O4 = new g(this.f99728h, verticalAnchorM15675d);
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o2 = constraintLayoutScope.m15580o(modifierM6657c, c3662gM15584b, (Function1) objMo12199O4);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7561E = C2043r1.m7561E(C3519q2.m15206a(C1998d1.m7352o(modifierM15580o2, c18518c.m48183J4(interfaceC3048a, i15), c18518c.m48183J4(interfaceC3048a, i15), c18518c.m48183J4(interfaceC3048a, i15), 0.0f, 8, null), "propertyMapPOIHeading"), r54, false, 3, r54);
            int i16 = EGDSTypographyAttributes.f58720g;
            C18400a1.m45685a(modifierM7561E, eGDSTypographyAttributes, gVar, interfaceC3048a, (AbstractC52077e.g.f208222k << 6) | (i16 << 3), 0);
            String description = this.f99729i.getDescription();
            EGDSTypographyAttributes eGDSTypographyAttributes2 = new EGDSTypographyAttributes(description == null ? "" : description, null, true, null, null, 0, 58, null);
            AbstractC52077e.p pVar = AbstractC52077e.p.f208300b;
            interfaceC3048a.mo12271u(840779202);
            boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15584b) | interfaceC3048a.mo12268t(c3662gM15586d) | interfaceC3048a.mo12203Q(this.f99729i);
            Object objMo12199O5 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O5 == companion2.m12453a()) {
                objMo12199O5 = new h(c3662gM15584b, c3662gM15586d, this.f99729i);
                interfaceC3048a.mo12187I(objMo12199O5);
            }
            interfaceC3048a.mo12262r();
            C18400a1.m45685a(C1998d1.m7352o(C3519q2.m15206a(constraintLayoutScope.m15580o(companion, c3662gM15585c, (Function1) objMo12199O5), "propertyMapPOIMessage"), c18518c.m48183J4(interfaceC3048a, i15), c18518c.m48183J4(interfaceC3048a, i15), c18518c.m48183J4(interfaceC3048a, i15), 0.0f, 8, null), eGDSTypographyAttributes2, pVar, interfaceC3048a, (AbstractC52077e.p.f208309k << 6) | (i16 << 3), 0);
            String subTitle = this.f99729i.getSubTitle();
            EGDSTypographyAttributes eGDSTypographyAttributes3 = new EGDSTypographyAttributes(subTitle == null ? "" : subTitle, null, true, null, null, 0, 58, null);
            AbstractC52077e.u uVar = AbstractC52077e.u.f208350b;
            interfaceC3048a.mo12271u(840816076);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(c3662gM15584b);
            Object objMo12199O6 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O6 == companion2.m12453a()) {
                objMo12199O6 = new i(c3662gM15584b);
                interfaceC3048a.mo12187I(objMo12199O6);
            }
            interfaceC3048a.mo12262r();
            C18400a1.m45685a(C3519q2.m15206a(C1998d1.m7352o(constraintLayoutScope.m15580o(companion, c3662gM15586d, (Function1) objMo12199O6), c18518c.m48183J4(interfaceC3048a, i15), 0.0f, c18518c.m48183J4(interfaceC3048a, i15), c18518c.m48120B5(interfaceC3048a, i15), 2, null), "propertyMapPOISubheading"), eGDSTypographyAttributes3, uVar, interfaceC3048a, (i16 << 3) | (AbstractC52077e.u.f208359k << 6), 0);
            interfaceC3048a.mo12262r();
            if (this.f99725e.getHelpersHashCode() != helpersHashCode) {
                this.f99726f.invoke();
            }
        }
    }

    /* compiled from: MapCards.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fg2.w$e */
    public static final class e implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3668j.VerticalAnchor f99730d;

        /* renamed from: e */
        public final /* synthetic */ Image f99731e;

        public e(AbstractC3668j.VerticalAnchor verticalAnchor, Image image) {
            this.f99730d = verticalAnchor;
            this.f99731e = image;
        }

        /* renamed from: a */
        public final void m80766a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f99730d, 0.0f, 0.0f, 6, null);
            constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
            Image image = this.f99731e;
            String strM120543g = image != null ? image.m120543g() : null;
            constrainAs.m15654u((strM120543g == null || strM120543g.length() == 0) ? C3684r0.INSTANCE.m15774a() : C3684r0.INSTANCE.m15776c());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m80766a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: MapCards.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.propertyDetailMap.MapCardsKt$PropertyEGDSImageCardContent$1$2$1", m123675f = "MapCards.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SYNC_FAILED}, m123677m = "invokeSuspend")
    /* renamed from: fg2.w$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f99732d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC3127m f99733e;

        /* renamed from: f */
        public final /* synthetic */ C3143y f99734f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC3127m interfaceC3127m, C3143y c3143y, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f99733e = interfaceC3127m;
            this.f99734f = c3143y;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f99733e, this.f99734f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f99732d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC3127m.m13023e(this.f99733e, false, 1, null);
                this.f99732d = 1;
                if (C84143y0.m264760b(10L, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            this.f99734f.m13095g();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: MapCards.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fg2.w$g */
    public static final class g implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Image f99735d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC3668j.VerticalAnchor f99736e;

        public g(Image image, AbstractC3668j.VerticalAnchor verticalAnchor) {
            this.f99735d = image;
            this.f99736e = verticalAnchor;
        }

        /* renamed from: a */
        public final void m80767a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0 start = constrainAs.getStart();
            Image image = this.f99735d;
            String strM120543g = image != null ? image.m120543g() : null;
            InterfaceC3681p0.a.m15753a(start, (strM120543g == null || strM120543g.length() == 0) ? constrainAs.getParent().getStart() : this.f99736e, 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m80767a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: MapCards.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fg2.w$h */
    public static final class h implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f99737d;

        /* renamed from: e */
        public final /* synthetic */ C3662g f99738e;

        /* renamed from: f */
        public final /* synthetic */ PropertyEGDSImageCard f99739f;

        public h(C3662g c3662g, C3662g c3662g2, PropertyEGDSImageCard propertyEGDSImageCard) {
            this.f99737d = c3662g;
            this.f99738e = c3662g2;
            this.f99739f = propertyEGDSImageCard;
        }

        /* renamed from: a */
        public final void m80768a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f99737d.getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f99737d.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f99738e.getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3691y.Companion companion = InterfaceC3691y.INSTANCE;
            constrainAs.m15652s(companion.m15785a());
            constrainAs.m15655v(companion.m15785a());
            String description = this.f99739f.getDescription();
            constrainAs.m15654u((description == null || description.length() == 0) ? C3684r0.INSTANCE.m15774a() : C3684r0.INSTANCE.m15776c());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m80768a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: MapCards.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fg2.w$i */
    public static final class i implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f99740d;

        public i(C3662g c3662g) {
            this.f99740d = c3662g;
        }

        /* renamed from: a */
        public final void m80769a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f99740d.getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3691y.Companion companion = InterfaceC3691y.INSTANCE;
            constrainAs.m15652s(companion.m15788d());
            constrainAs.m15655v(companion.m15785a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m80769a(c3660f);
            return Unit.f159932a;
        }
    }

    /* renamed from: f */
    public static final void m80756f(@NotNull final Modifier modifier, @NotNull final String selectedFeatureId, @NotNull final List<PropertyMapQuery.MapCard> mapCards, @NotNull final DynamicMapEventMetadata eventMetadata, @NotNull final List<EgdsBasicMap.Marker> markers, @NotNull final Function1<? super InterfaceC27251x, Unit> mapInteraction, @NotNull final Function0<Unit> cardDismissAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str;
        Object next;
        Object next2;
        LodgingCard lodgingCard;
        Object next3;
        EgdsMapFeature egdsMapFeature;
        LodgingCard lodgingCard2;
        PropertyEGDSImageCard propertyEGDSImageCard;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(selectedFeatureId, "selectedFeatureId");
        Intrinsics.checkNotNullParameter(mapCards, "mapCards");
        Intrinsics.checkNotNullParameter(eventMetadata, "eventMetadata");
        Intrinsics.checkNotNullParameter(markers, "markers");
        Intrinsics.checkNotNullParameter(mapInteraction, "mapInteraction");
        Intrinsics.checkNotNullParameter(cardDismissAction, "cardDismissAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1832669213);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(selectedFeatureId) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(mapCards) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(eventMetadata) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(markers) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(mapInteraction) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(cardDismissAction) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        int i16 = i15;
        if ((599187 & i16) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1832669213, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyDetailMap.MapCard (MapCards.kt:55)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(-570348432);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | ((i16 & 7168) == 2048) | ((i16 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(markers);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Object aVar = new a(tracking, eventMetadata, selectedFeatureId, markers, null);
                str = selectedFeatureId;
                interfaceC3048aMo12172C.mo12187I(aVar);
                objMo12199O = aVar;
            } else {
                str = selectedFeatureId;
            }
            interfaceC3048aMo12172C.mo12262r();
            int i17 = i16 >> 3;
            C90423g0.m167427g(str, (Function2) objMo12199O, interfaceC3048aMo12172C, i17 & 14);
            List<PropertyMapQuery.MapCard> list = mapCards;
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                PropertyMapQuery.OnEGDSImageCard onEGDSImageCard = ((PropertyMapQuery.MapCard) next).getOnEGDSImageCard();
                if (Intrinsics.m123810e((onEGDSImageCard == null || (propertyEGDSImageCard = onEGDSImageCard.getPropertyEGDSImageCard()) == null) ? null : propertyEGDSImageCard.getImageCardId(), str)) {
                    break;
                }
            }
            PropertyMapQuery.MapCard mapCard = (PropertyMapQuery.MapCard) next;
            Iterator<T> it4 = list.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it4.next();
                PropertyMapQuery.OnLodgingCard onLodgingCard = ((PropertyMapQuery.MapCard) next2).getOnLodgingCard();
                if (Intrinsics.m123810e((onLodgingCard == null || (lodgingCard2 = onLodgingCard.getLodgingCard()) == null) ? null : lodgingCard2.getId(), str)) {
                    break;
                }
            }
            PropertyMapQuery.MapCard mapCard2 = (PropertyMapQuery.MapCard) next2;
            if (mapCard != null) {
                interfaceC3048aMo12172C.mo12271u(-500459270);
                Iterator<T> it5 = markers.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it5.next();
                    EgdsBasicMap.OnEGDSMapFeature onEGDSMapFeature = ((EgdsBasicMap.Marker) next3).getOnEGDSMapFeature();
                    if (Intrinsics.m123810e((onEGDSMapFeature == null || (egdsMapFeature = onEGDSMapFeature.getEgdsMapFeature()) == null) ? null : egdsMapFeature.getId(), str)) {
                        break;
                    }
                }
                EgdsBasicMap.Marker marker = (EgdsBasicMap.Marker) next3;
                PropertyMapQuery.OnEGDSImageCard onEGDSImageCard2 = mapCard.getOnEGDSImageCard();
                PropertyEGDSImageCard propertyEGDSImageCard2 = onEGDSImageCard2 != null ? onEGDSImageCard2.getPropertyEGDSImageCard() : null;
                if (propertyEGDSImageCard2 != null && marker != null) {
                    m80759i(modifier, propertyEGDSImageCard2, marker, interfaceC3048aMo12172C, i16 & 14);
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if (mapCard2 != null) {
                interfaceC3048aMo12172C.mo12271u(-570318416);
                PropertyMapQuery.OnLodgingCard onLodgingCard2 = mapCard2.getOnLodgingCard();
                AbstractC7937n1.a aVarM32795z = (onLodgingCard2 == null || (lodgingCard = onLodgingCard2.getLodgingCard()) == null) ? null : C7963u.m32795z(lodgingCard, null, null, false, 7, null);
                LodgingCardData data = aVarM32795z != null ? aVarM32795z.getData() : null;
                if (data != null) {
                    LodgingPropertyListingScrollTracking lodgingPropertyListingScrollTracking = new LodgingPropertyListingScrollTracking(false, 0, 0, null, 15, null);
                    interfaceC3048aMo12172C.mo12271u(1265918064);
                    boolean z14 = (i16 & 458752) == 131072;
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: fg2.r
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C27250w.m80757g(mapInteraction, (AbstractC7918j1) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C79203e1.m249674V(data, lodgingPropertyListingScrollTracking, modifier, 0, null, cardDismissAction, null, true, false, (Function1) objMo12199O2, null, 0, false, 0, interfaceC3048aMo12172C, ((i16 << 6) & 896) | 12610560 | (i17 & 458752), 0, 15680);
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-499372255);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fg2.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27250w.m80758h(modifier, selectedFeatureId, mapCards, eventMetadata, markers, mapInteraction, cardDismissAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m80757g(Function1 function1, AbstractC7918j1 interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        m80764n(interaction, function1);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m80758h(Modifier modifier, String str, List list, DynamicMapEventMetadata dynamicMapEventMetadata, List list2, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m80756f(modifier, str, list, dynamicMapEventMetadata, list2, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m80759i(@NotNull final Modifier modifier, @NotNull final PropertyEGDSImageCard mapCard, @NotNull final EgdsBasicMap.Marker marker, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(mapCard, "mapCard");
        Intrinsics.checkNotNullParameter(marker, "marker");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1482596077);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(mapCard) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(marker) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1482596077, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyDetailMap.PropertyEGDSImageCard (MapCards.kt:135)");
            }
            EgdsBasicMap.OnEGDSMapFeature onEGDSMapFeature = marker.getOnEGDSMapFeature();
            if (onEGDSMapFeature == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fg2.t
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C27250w.m80761k(modifier, mapCard, marker, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            if (!C27228a.m80702e(mapCard)) {
                float fM80698a = C27228a.m80698a(CollectionsKt.m123362v1(onEGDSMapFeature.getEgdsMapFeature().m120575j()), mapCard.getDescription());
                C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, EnumC68180e.f272738d, C76975c.m241308e(-1617705409, true, new b(mapCard, fM80698a), interfaceC3048aMo12172C, 54)), EnumC68177b.f272713e, null, null, EnumC68178c.f272727d, false, false, 108, null), C3519q2.m15206a(C2043r1.m7568c(modifier, fM80698a), "propertyMapPOI"), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: fg2.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27250w.m80760j(modifier, mapCard, marker, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m80760j(Modifier modifier, PropertyEGDSImageCard propertyEGDSImageCard, EgdsBasicMap.Marker marker, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m80759i(modifier, propertyEGDSImageCard, marker, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m80761k(Modifier modifier, PropertyEGDSImageCard propertyEGDSImageCard, EgdsBasicMap.Marker marker, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m80759i(modifier, propertyEGDSImageCard, marker, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m80762l(@NotNull final Modifier modifier, @NotNull PropertyEGDSImageCard mapCard, final float f14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final PropertyEGDSImageCard propertyEGDSImageCard;
        Image image;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(mapCard, "mapCard");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-353147948);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(mapCard) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            propertyEGDSImageCard = mapCard;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-353147948, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyDetailMap.PropertyEGDSImageCardContent (MapCards.kt:171)");
            }
            PropertyEGDSImageCard.Image image2 = mapCard.getImage();
            float fM80700c = C27228a.m80700c((image2 == null || (image = image2.getImage()) == null) ? null : image.m120543g(), mapCard.getDescription(), f14);
            PropertyEGDSImageCard.Image image3 = mapCard.getImage();
            Image image4 = image3 != null ? image3.getImage() : null;
            int i16 = i15 & 14;
            interfaceC3048aMo12172C.mo12197N(-270267587);
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048aMo12172C, 4544);
            InterfaceC3321k0 interfaceC3321k0M122967a = pairM15574j.m122967a();
            Function0<Unit> function0M122968b = pairM15574j.m122968b();
            Modifier modifierM241498f = C77028m.m241498f(modifier, false, new c(c3673l0), 1, null);
            d dVar = new d(constraintLayoutScope, i16, function0M122968b, fM80700c, image4, mapCard);
            propertyEGDSImageCard = mapCard;
            C3297c0.m13978a(modifierM241498f, C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, dVar), interfaceC3321k0M122967a, interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fg2.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27250w.m80763m(modifier, propertyEGDSImageCard, f14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m80763m(Modifier modifier, PropertyEGDSImageCard propertyEGDSImageCard, float f14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m80762l(modifier, propertyEGDSImageCard, f14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m80764n(@NotNull AbstractC7918j1 listInteraction, @NotNull Function1<? super InterfaceC27251x, Unit> mapInteraction) {
        Resource resource;
        String value;
        Intrinsics.checkNotNullParameter(listInteraction, "listInteraction");
        Intrinsics.checkNotNullParameter(mapInteraction, "mapInteraction");
        if (listInteraction instanceof AbstractC7918j1.e) {
            CardLinkData cardLink = ((AbstractC7918j1.e) listInteraction).getData().getCardLink();
            if (cardLink == null || (resource = cardLink.getResource()) == null || (value = resource.getValue()) == null) {
                return;
            }
            mapInteraction.invoke(new InterfaceC27251x.LodgingCardLinkClicked(value));
            return;
        }
        if (listInteraction instanceof AbstractC7918j1.r) {
            mapInteraction.invoke(new InterfaceC27251x.LodgingCardLinkClicked(((AbstractC7918j1.r) listInteraction).getLinkAction().getResource().getValue()));
        } else if (listInteraction instanceof AbstractC7918j1.n0) {
            mapInteraction.invoke(InterfaceC27251x.c.f99743a);
        }
    }
}
