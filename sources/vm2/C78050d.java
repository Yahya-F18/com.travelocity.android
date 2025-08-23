package vm2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import java.util.Iterator;
import java.util.List;
import ke.EgdsBasicMap;
import ke.EgdsMapFeature;
import ke.Image;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.nn0;
import md3.AbstractC52077e;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import pk.ProductLocationMapContent;
import pk.ProductLocationMapInfoCard;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import rz2.C66903q;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xv3.InterfaceC84103o0;
import yq1.C85917e;
import yq1.DynamicMapEventMetadata;

/* compiled from: ProductLocationMapCards.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001aE\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002H\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a!\u0010\u0013\u001a\u00020\u0012*\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002H\u0000¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "Lpk/l0$c;", "mapCards", "", "selectedFeatureId", "Lyq1/b;", "eventMetadata", "Lke/n0$g;", "markers", "", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Ljava/util/List;Ljava/lang/String;Lyq1/b;Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Lpk/q0;", "mapInfoCard", "d", "(Landroidx/compose/ui/Modifier;Lpk/q0;Landroidx/compose/runtime/a;I)V", "", "i", "(Ljava/lang/String;Ljava/util/List;)Z", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vm2.d */
/* loaded from: classes2.dex */
public final class C78050d {

    /* compiled from: ProductLocationMapCards.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.location.map.ProductLocationMapCardsKt$ProductMapCard$2$1", m123675f = "ProductLocationMapCards.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: vm2.d$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f319762d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f319763e;

        /* renamed from: f */
        public final /* synthetic */ DynamicMapEventMetadata f319764f;

        /* renamed from: g */
        public final /* synthetic */ String f319765g;

        /* renamed from: h */
        public final /* synthetic */ List<EgdsBasicMap.Marker> f319766h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC74590v interfaceC74590v, DynamicMapEventMetadata dynamicMapEventMetadata, String str, List<EgdsBasicMap.Marker> list, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f319763e = interfaceC74590v;
            this.f319764f = dynamicMapEventMetadata;
            this.f319765g = str;
            this.f319766h = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f319763e, this.f319764f, this.f319765g, this.f319766h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f319762d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC74590v interfaceC74590v = this.f319763e;
            DynamicMapEventMetadata dynamicMapEventMetadata = this.f319764f;
            String str = this.f319765g;
            C85917e.m269754i(interfaceC74590v, dynamicMapEventMetadata, str, C78050d.m245239i(str, this.f319766h), null, 8, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProductLocationMapCards.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vm2.d$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductLocationMapInfoCard f319767d;

        /* renamed from: e */
        public final /* synthetic */ ProductLocationMapInfoCard f319768e;

        public b(ProductLocationMapInfoCard productLocationMapInfoCard, ProductLocationMapInfoCard productLocationMapInfoCard2) {
            this.f319767d = productLocationMapInfoCard;
            this.f319768e = productLocationMapInfoCard2;
        }

        /* renamed from: a */
        public final void m245240a(InterfaceC3048a interfaceC3048a, int i14) {
            C2038p1 c2038p1;
            Modifier.Companion companion;
            ProductLocationMapInfoCard productLocationMapInfoCard;
            ProductLocationMapInfoCard.Image image;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-942700567, i14, -1, "com.eg.shareduicomponents.product.location.map.ProductMapCard.<anonymous>.<anonymous> (ProductLocationMapCards.kt:64)");
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Image image2 = null;
            Modifier modifierM7561E = C2043r1.m7561E(C2043r1.m7573h(companion2, 0.0f, 1, null), null, false, 3, null);
            ProductLocationMapInfoCard productLocationMapInfoCard2 = this.f319767d;
            ProductLocationMapInfoCard productLocationMapInfoCard3 = this.f319768e;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7561E);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p12 = C2038p1.f10238a;
            if (productLocationMapInfoCard2 != null && (image = productLocationMapInfoCard2.getImage()) != null) {
                image2 = image.getImage();
            }
            interfaceC3048a.mo12271u(1027466898);
            if (image2 == null) {
                productLocationMapInfoCard = productLocationMapInfoCard3;
                c2038p1 = c2038p12;
                companion = companion2;
            } else {
                Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p12, companion2, 0.33f, false, 2, null);
                c2038p1 = c2038p12;
                companion = companion2;
                productLocationMapInfoCard = productLocationMapInfoCard3;
                C18399a0.m45666b(new AbstractC62206h.Remote(image2.m120543g(), false, null, false, 14, null), modifierM7538e, null, new AbstractC62205g.FillMaxHeight(0.33f), EnumC62199a.f247576m, null, EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048a, 1597440, 0, 8100);
            }
            interfaceC3048a.mo12262r();
            C78050d.m245234d(C1998d1.m7348k(InterfaceC2035o1.m7538e(c2038p1, companion, 0.67f, false, 2, null), C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b)), productLocationMapInfoCard, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m245240a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m245234d(@NotNull final Modifier modifier, @NotNull final ProductLocationMapInfoCard mapInfoCard, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(mapInfoCard, "mapInfoCard");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1853744323);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(mapInfoCard) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1853744323, i15, -1, "com.eg.shareduicomponents.product.location.map.MapInfoCardContent (ProductLocationMapCards.kt:100)");
            }
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
            String title = mapInfoCard.getTitle();
            EGDSTypographyAttributes eGDSTypographyAttributes = new EGDSTypographyAttributes(title == null ? "" : title, null, true, null, null, 0, 58, null);
            AbstractC52077e.g gVar = AbstractC52077e.g.f208213b;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7561E = C2043r1.m7561E(C3519q2.m15206a(C2043r1.m7573h(companion2, 0.0f, 1, null), "MapPoiHeading"), null, false, 3, null);
            int i16 = EGDSTypographyAttributes.f58720g;
            C18400a1.m45685a(modifierM7561E, eGDSTypographyAttributes, gVar, interfaceC3048aMo12172C, (i16 << 3) | 6 | (AbstractC52077e.g.f208222k << 6), 0);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48517z5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
            String description = mapInfoCard.getDescription();
            C18400a1.m45685a(C3519q2.m15206a(C2043r1.m7573h(companion2, 0.0f, 1, null), "MapPoiMessage"), new EGDSTypographyAttributes(description == null ? "" : description, null, true, null, null, 0, 58, null), AbstractC52077e.p.f208300b, interfaceC3048aMo12172C, (i16 << 3) | 6 | (AbstractC52077e.p.f208309k << 6), 0);
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48112A5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
            String subTitle = mapInfoCard.getSubTitle();
            C18400a1.m45685a(C3519q2.m15206a(C2043r1.m7573h(companion2, 0.0f, 1, null), "MapPoiSubHeading"), new EGDSTypographyAttributes(subTitle == null ? "" : subTitle, null, true, null, null, 0, 58, null), AbstractC52077e.u.f208350b, interfaceC3048aMo12172C, (i16 << 3) | 6 | (AbstractC52077e.u.f208359k << 6), 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vm2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78050d.m245235e(modifier, mapInfoCard, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m245235e(Modifier modifier, ProductLocationMapInfoCard productLocationMapInfoCard, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m245234d(modifier, productLocationMapInfoCard, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m245236f(@NotNull final Modifier modifier, final List<ProductLocationMapContent.MapInfoCardsV2> list, @NotNull final String selectedFeatureId, @NotNull final DynamicMapEventMetadata eventMetadata, @NotNull final List<EgdsBasicMap.Marker> markers, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str;
        Object next;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(selectedFeatureId, "selectedFeatureId");
        Intrinsics.checkNotNullParameter(eventMetadata, "eventMetadata");
        Intrinsics.checkNotNullParameter(markers, "markers");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1823771510);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(selectedFeatureId) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(eventMetadata) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(markers) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i16 = i15;
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str = selectedFeatureId;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1823771510, i16, -1, "com.eg.shareduicomponents.product.location.map.ProductMapCard (ProductLocationMapCards.kt:41)");
            }
            List<ProductLocationMapContent.MapInfoCardsV2> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vm2.a
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C78050d.m245237g(modifier, list, selectedFeatureId, eventMetadata, markers, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(829472696);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | ((i16 & 7168) == 2048) | ((i16 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(markers);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                str = selectedFeatureId;
                a aVar = new a(tracking, eventMetadata, str, markers, null);
                interfaceC3048aMo12172C.mo12187I(aVar);
                objMo12199O = aVar;
            } else {
                str = selectedFeatureId;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(str, (Function2) objMo12199O, interfaceC3048aMo12172C, (i16 >> 6) & 14);
            ProductLocationMapInfoCard productLocationMapInfoCard = null;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    ProductLocationMapInfoCard productLocationMapInfoCard2 = ((ProductLocationMapContent.MapInfoCardsV2) next).getProductLocationMapInfoCard();
                    if (Intrinsics.m123810e(productLocationMapInfoCard2 != null ? productLocationMapInfoCard2.getId() : null, str)) {
                        break;
                    }
                }
                ProductLocationMapContent.MapInfoCardsV2 mapInfoCardsV2 = (ProductLocationMapContent.MapInfoCardsV2) next;
                if (mapInfoCardsV2 != null) {
                    productLocationMapInfoCard = mapInfoCardsV2.getProductLocationMapInfoCard();
                }
            }
            if (productLocationMapInfoCard != null) {
                C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-942700567, true, new b(productLocationMapInfoCard, productLocationMapInfoCard), interfaceC3048aMo12172C, 54), 2, null), null, null, null, null, false, false, WebSocketProtocol.PAYLOAD_SHORT, null), C3519q2.m15206a(modifier, "productMapPOI"), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            final String str2 = str;
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: vm2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78050d.m245238h(modifier, list, str2, eventMetadata, markers, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m245237g(Modifier modifier, List list, String str, DynamicMapEventMetadata dynamicMapEventMetadata, List list2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m245236f(modifier, list, str, dynamicMapEventMetadata, list2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m245238h(Modifier modifier, List list, String str, DynamicMapEventMetadata dynamicMapEventMetadata, List list2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m245236f(modifier, list, str, dynamicMapEventMetadata, list2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final boolean m245239i(@NotNull String str, @NotNull List<EgdsBasicMap.Marker> markers) {
        nn0 type;
        Object next;
        EgdsBasicMap.OnEGDSMapFeature onEGDSMapFeature;
        EgdsMapFeature egdsMapFeature;
        EgdsMapFeature egdsMapFeature2;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(markers, "markers");
        Iterator<T> it = markers.iterator();
        while (true) {
            type = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            EgdsBasicMap.OnEGDSMapFeature onEGDSMapFeature2 = ((EgdsBasicMap.Marker) next).getOnEGDSMapFeature();
            if (Intrinsics.m123810e(str, (onEGDSMapFeature2 == null || (egdsMapFeature2 = onEGDSMapFeature2.getEgdsMapFeature()) == null) ? null : egdsMapFeature2.getId())) {
                break;
            }
        }
        EgdsBasicMap.Marker marker = (EgdsBasicMap.Marker) next;
        if (marker != null && (onEGDSMapFeature = marker.getOnEGDSMapFeature()) != null && (egdsMapFeature = onEGDSMapFeature.getEgdsMapFeature()) != null) {
            type = egdsMapFeature.getType();
        }
        return type == nn0.f196485g;
    }
}
