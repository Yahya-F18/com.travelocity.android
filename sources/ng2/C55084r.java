package ng2;

import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.C1995c2;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5625s0;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.shareduicomponents.common.C9064R;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import du3.C23268a;
import ig2.C34337j7;
import ig2.C34504y6;
import ig2.EnumC34258d0;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C20520z;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.FullScreenDialogData;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kq1.C41550c;
import nd3.EnumC54971t;
import ng2.C55084r;
import nq1.CarouselImageTrackingData;
import nq1.ImageCarouselData;
import o93.C57201c;
import of2.AbstractC57466a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p396l2.C42769r;
import p607t1.C71323b;
import p607t1.C71330i;
import p658v0.C76975c;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qg2.C62336l;
import qr1.C62959d;
import r93.AbstractC63904f;
import r93.EnumC63903e;
import rf2.AbstractC65360e0;
import s72.C68042r;
import sc2.C68226j0;
import sy.PropertyUnit;
import tz2.InterfaceC74590v;
import vc2.C77628d;
import vc2.GalleryTriggerData;
import vc2.PropertyGalleryAnalyticsData;
import vc2.PropertyGalleryData;
import vj0.InterfaceC77835d;
import vq1.C78228k;
import wh2.C79482l;
import xv3.InterfaceC84103o0;

/* compiled from: OffersDetailScreenContent.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aà\u0001\u0010!\u001a\u00020\u00192\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u000e2\b\b\u0002\u0010\u0014\u001a\u00020\u00132!\u0010\u001a\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00190\u00152\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00190\u00152\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00190\u00152\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00190\u001fH\u0001¢\u0006\u0004\b!\u0010\"\u001a1\u0010&\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'\u001aG\u0010,\u001a\u00020\u00192\b\b\u0002\u0010)\u001a\u00020(2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00190\u001fH\u0001¢\u0006\u0004\b,\u0010-¨\u00064²\u0006\u000e\u0010.\u001a\u00020\u00138\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010/\u001a\u00020\u00138\n@\nX\u008a\u008e\u0002²\u0006\u0010\u00100\u001a\u0004\u0018\u00010\u00138\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00101\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\f\u00103\u001a\u0002028\nX\u008a\u0084\u0002"}, m122960d2 = {"Lig2/j7;", "viewModel", "", "roomOptionsOnTop", "Lqg2/l;", "stickyBarVM", "Landroidx/compose/foundation/ScrollState;", "scrollState", "Lig2/d0;", "detailDialogState", "isLoyaltyActive", "isCompactRoomCard", "isTabletMode", "isRoomsAndRates", "", "buttonLabel", "Lng2/a;", "offerDetailsManager", "propertyId", "", "cardIndex", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "onGalleryImageChange", "Lrf2/e0;", "interaction", "Lig2/x6;", "reserveButtonHandler", "Lkotlin/Function0;", "reserveDismissDialog", "p", "(Lig2/j7;ZLqg2/l;Landroidx/compose/foundation/ScrollState;Lig2/d0;ZZZZLjava/lang/String;Lng2/a;Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "isCompactCard", "Landroidx/compose/ui/layout/w;", "coordinates", "U", "(ZLqg2/l;Landroidx/compose/foundation/ScrollState;Landroidx/compose/ui/layout/w;)V", "Landroidx/compose/ui/Modifier;", "modifier", "toolbarTitle", DialogElement.JSON_PROPERTY_CLOSE_ACTION, "J", "(Landroidx/compose/ui/Modifier;ZLjava/lang/String;Landroidx/compose/foundation/ScrollState;Lng2/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "previousIndex", "currentIndex", "carouselHeight", "shouldShowToolbar", "Lr93/f;", "toolbarType", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ng2.r */
/* loaded from: classes19.dex */
public final class C55084r {

    /* compiled from: OffersDetailScreenContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ng2.r$a */
    public static final class a implements Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ImageCarouselData> f217970d;

        /* renamed from: e */
        public final /* synthetic */ C34337j7 f217971e;

        /* renamed from: f */
        public final /* synthetic */ Function2<Integer, Boolean, Unit> f217972f;

        /* renamed from: g */
        public final /* synthetic */ PagerState f217973g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<ImageCarouselData> list, C34337j7 c34337j7, Function2<? super Integer, ? super Boolean, Unit> function2, PagerState pagerState) {
            this.f217970d = list;
            this.f217971e = c34337j7;
            this.f217972f = function2;
            this.f217973g = pagerState;
        }

        /* renamed from: h */
        public static final Unit m171377h(Function2 function2, PagerState pagerState) {
            function2.invoke(Integer.valueOf(pagerState.getCurrentPage()), Boolean.FALSE);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m171378g(InterfaceC2021k SharedUiCarousel, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(SharedUiCarousel, "$this$SharedUiCarousel");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(SharedUiCarousel) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1793273575, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.offerdetails.OffersDetailScreenContent.<anonymous>.<anonymous>.<anonymous> (OffersDetailScreenContent.kt:369)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierMo7508d = SharedUiCarousel.mo7508d(C1998d1.m7352o(companion, 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048a, i15), c18518c.m48112A5(interfaceC3048a, i15), 3, null), InterfaceC3070c.INSTANCE.m12800c());
            Integer numValueOf = Integer.valueOf(this.f217970d.size());
            GalleryTriggerData dialogTriggerData = C77628d.m243530c(this.f217971e, 0, 1, null).getDialogTriggerData();
            C62959d iconData = dialogTriggerData != null ? dialogTriggerData.getIconData() : null;
            interfaceC3048a.mo12271u(760309343);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f217972f) | interfaceC3048a.mo12268t(this.f217973g);
            final Function2<Integer, Boolean, Unit> function2 = this.f217972f;
            final PagerState pagerState = this.f217973g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ng2.q
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C55084r.a.m171377h(function2, pagerState);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C41550c.m130925c(modifierMo7508d, numValueOf, iconData, (Function0) objMo12199O, interfaceC3048a, C62959d.f251130g << 6, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m171378g(interfaceC2021k, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OffersDetailScreenContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ng2.r$b */
    public static final class b implements Function3<Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ImageCarouselData> f217974d;

        /* renamed from: e */
        public final /* synthetic */ EnumC62199a f217975e;

        public b(List<ImageCarouselData> list, EnumC62199a enumC62199a) {
            this.f217974d = list;
            this.f217975e = enumC62199a;
        }

        /* renamed from: a */
        public final void m171379a(int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            if ((i15 & 6) == 0) {
                i16 = i15 | (interfaceC3048a.mo12283y(i14) ? 4 : 2);
            } else {
                i16 = i15;
            }
            if ((i16 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(823406936, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.offerdetails.OffersDetailScreenContent.<anonymous>.<anonymous>.<anonymous> (OffersDetailScreenContent.kt:382)");
            }
            List<ImageCarouselData> list = this.f217974d;
            EnumC62199a enumC62199a = this.f217975e;
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            Modifier modifierMo7548c = C2044s.f10280a.mo7548c(companion, companion2.m12804g());
            ImageCarouselData imageCarouselData = (ImageCarouselData) CollectionsKt.m123365x0(list, i14);
            String url = imageCarouselData != null ? imageCarouselData.getUrl() : null;
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(url == null ? "" : url, false, null, false, 14, null);
            ImageCarouselData imageCarouselData2 = (ImageCarouselData) CollectionsKt.m123365x0(list, i14);
            String description = imageCarouselData2 != null ? imageCarouselData2.getDescription() : null;
            C18399a0.m45666b(remote, modifierMo7548c, description == null ? "" : description, null, enumC62199a, null, null, 0, false, null, null, null, null, interfaceC3048a, 0, 0, 8168);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m171379a(num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OffersDetailScreenContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ng2.r$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C34337j7 f217976d;

        /* renamed from: e */
        public final /* synthetic */ int f217977e;

        /* renamed from: f */
        public final /* synthetic */ boolean f217978f;

        /* renamed from: g */
        public final /* synthetic */ C20520z f217979g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Integer> f217980h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74590v f217981i;

        /* renamed from: j */
        public final /* synthetic */ int f217982j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53434f1 f217983k;

        /* renamed from: l */
        public final /* synthetic */ String f217984l;

        public c(C34337j7 c34337j7, int i14, boolean z14, C20520z c20520z, InterfaceC53449i1<Integer> interfaceC53449i1, InterfaceC74590v interfaceC74590v, int i15, InterfaceC53434f1 interfaceC53434f1, String str) {
            this.f217976d = c34337j7;
            this.f217977e = i14;
            this.f217978f = z14;
            this.f217979g = c20520z;
            this.f217980h = interfaceC53449i1;
            this.f217981i = interfaceC74590v;
            this.f217982j = i15;
            this.f217983k = interfaceC53434f1;
            this.f217984l = str;
        }

        /* renamed from: i */
        public static final Unit m171382i(C20520z c20520z, PropertyGalleryData propertyGalleryData, InterfaceC74590v interfaceC74590v, int i14, InterfaceC53449i1 interfaceC53449i1, int i15) {
            ImageCarouselData imageCarouselData;
            c20520z.m59847g();
            List<ImageCarouselData> listM243525g = propertyGalleryData.m243525g();
            int size = listM243525g != null ? listM243525g.size() : 0;
            int iM171335G = C55084r.m171335G(interfaceC53449i1);
            List<ImageCarouselData> listM243525g2 = propertyGalleryData.m243525g();
            String imageId = (listM243525g2 == null || (imageCarouselData = (ImageCarouselData) CollectionsKt.m123365x0(listM243525g2, C55084r.m171335G(interfaceC53449i1))) == null) ? null : imageCarouselData.getImageId();
            if (imageId == null) {
                imageId = "";
            }
            C34504y6.m102772n(interfaceC74590v, size, "PDP_ROOM_INFO", iM171335G, imageId, null, i14, 16, null);
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m171383k(PropertyGalleryData propertyGalleryData, C34337j7 c34337j7, InterfaceC74590v interfaceC74590v, int i14, String str, InterfaceC53449i1 interfaceC53449i1, InterfaceC53434f1 interfaceC53434f1, AbstractC57466a it) {
            ImageCarouselData imageCarouselData;
            String id4;
            InterfaceC53434f1 interfaceC53434f12;
            ImageCarouselData imageCarouselData2;
            String id5;
            Intrinsics.checkNotNullParameter(it, "it");
            String trackingId = null;
            if (it instanceof AbstractC57466a.a) {
                AbstractC57466a.a aVar = (AbstractC57466a.a) it;
                if (C55084r.m171335G(interfaceC53449i1) != aVar.getIndex()) {
                    interfaceC53434f12 = interfaceC53434f1;
                    C55084r.m171373x(interfaceC53434f12, C55084r.m171335G(interfaceC53449i1));
                    C55084r.m171336H(interfaceC53449i1, aVar.getIndex());
                } else {
                    interfaceC53434f12 = interfaceC53434f1;
                }
                List<ImageCarouselData> listM243525g = propertyGalleryData.m243525g();
                int size = listM243525g != null ? listM243525g.size() : 0;
                PropertyUnit propertyUnitM102221p = c34337j7.m102221p();
                Integer intOrNull = (propertyUnitM102221p == null || (id5 = propertyUnitM102221p.getId()) == null) ? null : StringsKt.toIntOrNull(id5);
                int index = aVar.getIndex();
                List<ImageCarouselData> listM243525g2 = propertyGalleryData.m243525g();
                if (listM243525g2 != null && (imageCarouselData2 = (ImageCarouselData) CollectionsKt.m123365x0(listM243525g2, C55084r.m171372w(interfaceC53434f12))) != null) {
                    trackingId = imageCarouselData2.getTrackingId();
                }
                C34504y6.m102777s(interfaceC74590v, size, "FULL_SCREEN_IMAGE_GALLERY", index, trackingId == null ? "" : trackingId, intOrNull, i14, (576 & 64) != 0 ? "Product Details" : null, str, aVar.getSwipeDirection(), (576 & 512) != 0 ? "rooms_and_rates" : null);
            } else if (it instanceof AbstractC57466a.b) {
                List<ImageCarouselData> listM243525g3 = propertyGalleryData.m243525g();
                int size2 = listM243525g3 != null ? listM243525g3.size() : 0;
                PropertyUnit propertyUnitM102221p2 = c34337j7.m102221p();
                Integer intOrNull2 = (propertyUnitM102221p2 == null || (id4 = propertyUnitM102221p2.getId()) == null) ? null : StringsKt.toIntOrNull(id4);
                AbstractC57466a.b bVar = (AbstractC57466a.b) it;
                int index2 = bVar.getIndex();
                List<ImageCarouselData> listM243525g4 = propertyGalleryData.m243525g();
                if (listM243525g4 != null && (imageCarouselData = (ImageCarouselData) CollectionsKt.m123365x0(listM243525g4, bVar.getIndex())) != null) {
                    trackingId = imageCarouselData.getTrackingId();
                }
                C34504y6.m102775q(interfaceC74590v, size2, "FULL_SCREEN_IMAGE_GALLERY", index2, trackingId == null ? "" : trackingId, (272 & 16) != 0 ? "Product Details" : null, str, intOrNull2, i14, (272 & 256) != 0 ? "rooms_and_rates" : null);
            }
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m171384h(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1351338878, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.offerdetails.OffersDetailScreenContent.<anonymous>.<anonymous>.<anonymous> (OffersDetailScreenContent.kt:264)");
            }
            final PropertyGalleryData propertyGalleryDataM243530c = C77628d.m243530c(this.f217976d, 0, 1, null);
            List<ImageCarouselData> listM243525g = propertyGalleryDataM243530c.m243525g();
            int i15 = this.f217977e;
            boolean z14 = this.f217978f;
            interfaceC3048a.mo12271u(760139491);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f217979g) | interfaceC3048a.mo12203Q(propertyGalleryDataM243530c) | interfaceC3048a.mo12268t(this.f217980h) | interfaceC3048a.mo12203Q(this.f217981i) | interfaceC3048a.mo12283y(this.f217982j);
            final C20520z c20520z = this.f217979g;
            final InterfaceC74590v interfaceC74590v = this.f217981i;
            final int i16 = this.f217982j;
            final InterfaceC53449i1<Integer> interfaceC53449i1 = this.f217980h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ng2.s
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C55084r.c.m171382i(c20520z, propertyGalleryDataM243530c, interfaceC74590v, i16, interfaceC53449i1, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(760161527);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f217980h) | interfaceC3048a.mo12268t(this.f217983k) | interfaceC3048a.mo12203Q(propertyGalleryDataM243530c) | interfaceC3048a.mo12203Q(this.f217976d) | interfaceC3048a.mo12203Q(this.f217981i) | interfaceC3048a.mo12283y(this.f217982j) | interfaceC3048a.mo12268t(this.f217984l);
            final C34337j7 c34337j7 = this.f217976d;
            final InterfaceC74590v interfaceC74590v2 = this.f217981i;
            final int i17 = this.f217982j;
            final String str = this.f217984l;
            final InterfaceC53449i1<Integer> interfaceC53449i12 = this.f217980h;
            final InterfaceC53434f1 interfaceC53434f1 = this.f217983k;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                Object obj = new Function1() { // from class: ng2.t
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C55084r.c.m171383k(propertyGalleryDataM243530c, c34337j7, interfaceC74590v2, i17, str, interfaceC53449i12, interfaceC53434f1, (AbstractC57466a) obj2);
                    }
                };
                interfaceC3048a.mo12187I(obj);
                objMo12199O2 = obj;
            }
            interfaceC3048a.mo12262r();
            C68226j0.m214068z(null, null, null, listM243525g, i15, true, z14, null, null, function1, null, null, (Function1) objMo12199O2, interfaceC3048a, 196608, 0, 3463);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m171384h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OffersDetailScreenContent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.offerdetails.OffersDetailScreenContentKt$OffersDetailsToolbarOverlay$1$1", m123675f = "OffersDetailScreenContent.kt", m123676l = {584}, m123677m = "invokeSuspend")
    /* renamed from: ng2.r$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f217985d;

        /* renamed from: e */
        public final /* synthetic */ C55066a f217986e;

        /* renamed from: f */
        public final /* synthetic */ ScrollState f217987f;

        /* renamed from: g */
        public final /* synthetic */ float f217988g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f217989h;

        /* compiled from: OffersDetailScreenContent.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lng2/u;", "configState", "", "<anonymous>", "(Lng2/u;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.offerdetails.OffersDetailScreenContentKt$OffersDetailsToolbarOverlay$1$1$1", m123675f = "OffersDetailScreenContent.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: ng2.r$d$a */
        public static final class a extends SuspendLambda implements Function2<PropertyOffersConfigState, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f217990d;

            /* renamed from: e */
            public /* synthetic */ Object f217991e;

            /* renamed from: f */
            public final /* synthetic */ ScrollState f217992f;

            /* renamed from: g */
            public final /* synthetic */ float f217993g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f217994h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ScrollState scrollState, float f14, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f217992f = scrollState;
                this.f217993g = f14;
                this.f217994h = interfaceC53449i1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f217992f, this.f217993g, this.f217994h, continuation);
                aVar.f217991e = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f217990d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                C55084r.m171340L(this.f217994h, ((float) this.f217992f.m6678j()) > ((float) ((PropertyOffersConfigState) this.f217991e).getImageCarouselHeight()) * this.f217993g);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(PropertyOffersConfigState propertyOffersConfigState, Continuation<? super Unit> continuation) {
                return ((a) create(propertyOffersConfigState, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C55066a c55066a, ScrollState scrollState, float f14, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f217986e = c55066a;
            this.f217987f = scrollState;
            this.f217988g = f14;
            this.f217989h = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f217986e, this.f217987f, this.f217988g, this.f217989h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f217985d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<PropertyOffersConfigState> interfaceC5625s0M171311a = this.f217986e.m171311a();
                a aVar = new a(this.f217987f, this.f217988g, this.f217989h, null);
                this.f217985d = 1;
                if (C5608k.m25696k(interfaceC5625s0M171311a, aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: OffersDetailScreenContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ng2.r$e */
    public static final class e implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public static final e f217995d = new e();

        /* renamed from: a */
        public final Modifier m171386a(Modifier composedConditional, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composedConditional, "$this$composedConditional");
            interfaceC3048a.mo12271u(533760981);
            if (C3049b.m12463J()) {
                C3049b.m12472S(533760981, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.offerdetails.OffersDetailsToolbarOverlay.<anonymous> (OffersDetailScreenContent.kt:592)");
            }
            Modifier modifierM6778d = C1882e.m6778d(composedConditional, C71323b.m223039a(C18515R.color.dialog__full_screen__default__background_color, interfaceC3048a, 0), null, 2, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM6778d;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m171386a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: OffersDetailScreenContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ng2.r$f */
    public static final class f implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public static final f f217996d = new f();

        /* renamed from: a */
        public final Modifier m171387a(Modifier composedConditional, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composedConditional, "$this$composedConditional");
            interfaceC3048a.mo12271u(1737730192);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1737730192, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.offerdetails.OffersDetailsToolbarOverlay.<anonymous> (OffersDetailScreenContent.kt:596)");
            }
            Modifier modifierM7352o = C1998d1.m7352o(composedConditional, 0.0f, C18518c.f60317a.m48279V4(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM7352o;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m171387a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* renamed from: A */
    public static final Unit m171329A(ScrollState scrollState, InterfaceC53449i1 interfaceC53449i1, C55066a c55066a, InterfaceC3247z0 graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.mo13165e(scrollState.m6678j() * 0.85f);
        if (m171337I(interfaceC53449i1) != null) {
            graphicsLayer.mo13162c(1.0f - (scrollState.m6678j() / (r0.intValue() * 0.85f)));
            c55066a.m171312b(m171337I(interfaceC53449i1));
        }
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m171330B(Function2 function2, PagerState pagerState) {
        function2.invoke(Integer.valueOf(pagerState.getCurrentPage()), Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m171331C(C55066a c55066a, boolean z14, C62336l c62336l, ScrollState scrollState, InterfaceC3348w coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        c55066a.m171314d(C21061g.m61897n(C3350x.m14161f(coordinates)));
        c55066a.m171313c(C42769r.m134845f(coordinates.mo14052b()));
        m171349U(z14, c62336l, scrollState, coordinates);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m171332D(C55066a c55066a, boolean z14, C62336l c62336l, ScrollState scrollState, InterfaceC3348w coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        int iM134845f = C42769r.m134845f(coordinates.mo14052b());
        c55066a.m171314d(C21061g.m61897n(C3350x.m14161f(coordinates)));
        c55066a.m171313c(iM134845f);
        m171349U(z14, c62336l, scrollState, coordinates);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m171333E(C79482l c79482l, InterfaceC77835d interfaceC77835d) {
        c79482l.m250638d(interfaceC77835d);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m171334F(C34337j7 c34337j7, boolean z14, C62336l c62336l, ScrollState scrollState, EnumC34258d0 enumC34258d0, boolean z15, boolean z16, boolean z17, boolean z18, String str, C55066a c55066a, String str2, int i14, Function1 function1, Function1 function12, Function1 function13, Function0 function0, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m171365p(c34337j7, z14, c62336l, scrollState, enumC34258d0, z15, z16, z17, z18, str, c55066a, str2, i14, function1, function12, function13, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final int m171335G(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: H */
    public static final void m171336H(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: I */
    public static final Integer m171337I(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: J */
    public static final void m171338J(Modifier modifier, final boolean z14, @NotNull final String toolbarTitle, @NotNull final ScrollState scrollState, @NotNull final C55066a offerDetailsManager, @NotNull final Function0<Unit> closeAction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        ScrollState scrollState2;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
        Intrinsics.checkNotNullParameter(scrollState, "scrollState");
        Intrinsics.checkNotNullParameter(offerDetailsManager, "offerDetailsManager");
        Intrinsics.checkNotNullParameter(closeAction, "closeAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2108366787);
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
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(toolbarTitle) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(scrollState) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(offerDetailsManager) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 32) != 0) {
            i16 |= 196608;
        } else if ((i14 & 196608) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(closeAction) ? 131072 : 65536;
        }
        int i18 = i16;
        if ((74899 & i18) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2108366787, i18, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.offerdetails.OffersDetailsToolbarOverlay (OffersDetailScreenContent.kt:566)");
            }
            interfaceC3048aMo12172C.mo12271u(1486208159);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1486210677);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53493s2.m167617d(new Function0() { // from class: ng2.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C55084r.m171341M(interfaceC53449i1);
                    }
                });
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53426d3 interfaceC53426d3 = (InterfaceC53426d3) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1486221272);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(offerDetailsManager) | ((i18 & 7168) == 2048);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                d dVar = new d(offerDetailsManager, scrollState, 0.9f, interfaceC53449i1, null);
                scrollState2 = scrollState;
                interfaceC3048aMo12172C.mo12187I(dVar);
                objMo12199O3 = dVar;
            } else {
                scrollState2 = scrollState;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(scrollState2, (Function2) objMo12199O3, interfaceC3048aMo12172C, (i18 >> 9) & 14);
            modifier3 = modifier4;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C57201c.m178344b(m171342N(interfaceC53426d3), EnumC54971t.f217476f, C3519q2.m15206a(C78228k.m245698a(C1995c2.m7305c(C78228k.m245698a(modifier4, m171339K(interfaceC53449i1), e.f217995d)), z14, f.f217996d), "AppShellOfferDetailsToolbarOverlay"), closeAction, toolbarTitle, null, null, false, C71330i.m223057b(C9064R.string.close_dialog, interfaceC3048aMo12172C, 0), null, null, null, null, interfaceC3048a2, AbstractC63904f.f254818c | 48 | ((i18 >> 6) & 7168) | (57344 & (i18 << 6)), 0, 7904);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ng2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55084r.m171343O(modifier3, z14, toolbarTitle, scrollState, offerDetailsManager, closeAction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final boolean m171339K(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: L */
    public static final void m171340L(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: M */
    public static final AbstractC63904f m171341M(InterfaceC53449i1 interfaceC53449i1) {
        return m171339K(interfaceC53449i1) ? new AbstractC63904f.a(EnumC63903e.f254813e) : new AbstractC63904f.c(EnumC63903e.f254813e);
    }

    /* renamed from: N */
    public static final AbstractC63904f m171342N(InterfaceC53426d3<? extends AbstractC63904f> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: O */
    public static final Unit m171343O(Modifier modifier, boolean z14, String str, ScrollState scrollState, C55066a c55066a, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m171338J(modifier, z14, str, scrollState, c55066a, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final void m171349U(boolean z14, C62336l c62336l, ScrollState scrollState, InterfaceC3348w interfaceC3348w) {
        if (!z14 || c62336l == null) {
            return;
        }
        c62336l.m194252v3(scrollState.m6678j(), C3350x.m14161f(interfaceC3348w));
        c62336l.m194251u3(C3350x.m14158c(interfaceC3348w));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x05bf  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x05f0  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x060a  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x064e  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x066b  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0671  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0685  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x069e  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x06ca  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0751  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x075d  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0761  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x078e  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x07ba  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x07c5  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x082a  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0836  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x083a  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0867  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0889  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x08a0  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x08b5  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x0950  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x096b  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x09bc  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x09f7  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0a49  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x0a4f  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x0a72  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x0a78  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0a88  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0b23  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x0b41  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x0b44  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x0bcc  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x0bde  */
    /* JADX WARN: Removed duplicated region for block: B:502:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0152  */
    /* JADX WARN: Type inference failed for: r12v2, types: [androidx.compose.runtime.a] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r15v4, types: [com.expediagroup.egds.tokens.c] */
    /* JADX WARN: Type inference failed for: r19v15 */
    /* JADX WARN: Type inference failed for: r19v16, types: [int] */
    /* JADX WARN: Type inference failed for: r19v28 */
    /* JADX WARN: Type inference failed for: r4v105, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v92, types: [com.expediagroup.egds.tokens.c] */
    /* JADX WARN: Type inference failed for: r7v36, types: [cq1.z, java.lang.Object] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m171365p(@org.jetbrains.annotations.NotNull final ig2.C34337j7 r46, boolean r47, qg2.C62336l r48, @org.jetbrains.annotations.NotNull final androidx.compose.foundation.ScrollState r49, @org.jetbrains.annotations.NotNull final ig2.EnumC34258d0 r50, final boolean r51, boolean r52, final boolean r53, final boolean r54, java.lang.String r55, @org.jetbrains.annotations.NotNull final ng2.C55066a r56, @org.jetbrains.annotations.NotNull final java.lang.String r57, int r58, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r59, kotlin.jvm.functions.Function1<? super rf2.AbstractC65360e0, kotlin.Unit> r60, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ig2.AbstractC34493x6, kotlin.Unit> r61, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r62, androidx.compose.runtime.InterfaceC3048a r63, final int r64, final int r65, final int r66) {
        /*
            Method dump skipped, instructions count: 3080
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ng2.C55084r.m171365p(ig2.j7, boolean, qg2.l, androidx.compose.foundation.ScrollState, ig2.d0, boolean, boolean, boolean, boolean, java.lang.String, ng2.a, java.lang.String, int, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m171366q(AbstractC65360e0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m171367r(InterfaceC53449i1<Integer> interfaceC53449i1, Integer num) {
        interfaceC53449i1.setValue(num);
    }

    /* renamed from: s */
    public static final Unit m171368s(Function1 function1, C34337j7 c34337j7, InterfaceC74590v interfaceC74590v, int i14, String str, Function1 function12, InterfaceC53449i1 interfaceC53449i1, InterfaceC53434f1 interfaceC53434f1, int i15) {
        InterfaceC53434f1 interfaceC53434f12;
        PropertyGalleryAnalyticsData propertyGalleryAnalyticsData;
        PropertyGalleryData propertyGalleryData;
        ImageCarouselData imageCarouselData;
        String id4;
        String id5;
        ImageCarouselData imageCarouselData2;
        ClientSideAnalytics analytics;
        if (m171335G(interfaceC53449i1) != i15) {
            interfaceC53434f12 = interfaceC53434f1;
            m171373x(interfaceC53434f12, m171335G(interfaceC53449i1));
            m171336H(interfaceC53449i1, i15);
            function1.invoke(Integer.valueOf(m171335G(interfaceC53449i1)));
        } else {
            interfaceC53434f12 = interfaceC53434f1;
        }
        String trackingId = null;
        PropertyGalleryData propertyGalleryDataM243530c = C77628d.m243530c(c34337j7, 0, 1, null);
        List<ImageCarouselData> listM243525g = propertyGalleryDataM243530c.m243525g();
        ImageCarouselData imageCarouselData3 = listM243525g != null ? (ImageCarouselData) CollectionsKt.m123365x0(listM243525g, i15) : null;
        List<CarouselImageTrackingData> listM243520b = propertyGalleryDataM243530c.m243520b();
        CarouselImageTrackingData carouselImageTrackingData = listM243520b != null ? (CarouselImageTrackingData) CollectionsKt.m123365x0(listM243520b, i15) : null;
        boolean z14 = i15 > m171372w(interfaceC53434f12);
        ClientSideAnalytics analytics2 = imageCarouselData3 != null ? imageCarouselData3.getAnalytics() : null;
        String strM243528a = C77628d.m243528a(propertyGalleryDataM243530c, analytics2 != null ? analytics2.getReferrerId() : null, "MediaGallery", "click" + (z14 ? "Right" : "Left") + TypeaheadConstants.DOT_VALUE + i15);
        String propertyId = propertyGalleryDataM243530c.getPropertyId();
        String linkName = (imageCarouselData3 == null || (analytics = imageCarouselData3.getAnalytics()) == null) ? null : analytics.getLinkName();
        List<ImageCarouselData> listM243525g2 = propertyGalleryDataM243530c.m243525g();
        PropertyGalleryAnalyticsData propertyGalleryAnalyticsData2 = new PropertyGalleryAnalyticsData(strM243528a, propertyId, linkName, Integer.valueOf(i15), listM243525g2 != null ? Integer.valueOf(listM243525g2.size()) : null, null, carouselImageTrackingData, PropertyGalleryAnalyticsData.a.f316618t, 32, null);
        if (m171372w(interfaceC53434f12) != -1) {
            List<ImageCarouselData> listM243525g3 = propertyGalleryDataM243530c.m243525g();
            int size = listM243525g3 != null ? listM243525g3.size() : 0;
            List<ImageCarouselData> listM243525g4 = propertyGalleryDataM243530c.m243525g();
            String trackingId2 = (listM243525g4 == null || (imageCarouselData2 = (ImageCarouselData) CollectionsKt.m123365x0(listM243525g4, m171372w(interfaceC53434f12))) == null) ? null : imageCarouselData2.getTrackingId();
            if (trackingId2 == null) {
                trackingId2 = "";
            }
            PropertyUnit propertyUnitM102221p = c34337j7.m102221p();
            propertyGalleryAnalyticsData = propertyGalleryAnalyticsData2;
            propertyGalleryData = propertyGalleryDataM243530c;
            C34504y6.m102777s(interfaceC74590v, size, "PDP_ROOM_INFO", i15, trackingId2, (propertyUnitM102221p == null || (id5 = propertyUnitM102221p.getId()) == null) ? null : StringsKt.toIntOrNull(id5), i14, (576 & 64) != 0 ? "Product Details" : null, str, z14 ? "right" : "left", (576 & 512) != 0 ? "rooms_and_rates" : null);
        } else {
            propertyGalleryAnalyticsData = propertyGalleryAnalyticsData2;
            propertyGalleryData = propertyGalleryDataM243530c;
        }
        function12.invoke(new AbstractC65360e0.p(propertyGalleryAnalyticsData));
        List<ImageCarouselData> listM243525g5 = propertyGalleryData.m243525g();
        int size2 = listM243525g5 != null ? listM243525g5.size() : 0;
        PropertyUnit propertyUnitM102221p2 = c34337j7.m102221p();
        Integer intOrNull = (propertyUnitM102221p2 == null || (id4 = propertyUnitM102221p2.getId()) == null) ? null : StringsKt.toIntOrNull(id4);
        List<ImageCarouselData> listM243525g6 = propertyGalleryData.m243525g();
        if (listM243525g6 != null && (imageCarouselData = (ImageCarouselData) CollectionsKt.m123365x0(listM243525g6, i15)) != null) {
            trackingId = imageCarouselData.getTrackingId();
        }
        C34504y6.m102775q(interfaceC74590v, size2, "PDP_ROOM_INFO", i15, trackingId == null ? "" : trackingId, (272 & 16) != 0 ? "Product Details" : null, str, intOrNull, i14, (272 & 256) != 0 ? "rooms_and_rates" : null);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m171369t(C34337j7 c34337j7, Function1 function1, InterfaceC74590v interfaceC74590v, String str, int i14, int i15, boolean z14) {
        ImageCarouselData imageCarouselData;
        String id4;
        ImageCarouselData imageCarouselData2;
        String id5;
        String trackingId = null;
        PropertyGalleryData propertyGalleryDataM243530c = C77628d.m243530c(c34337j7, 0, 1, null);
        List<ImageCarouselData> listM243525g = propertyGalleryDataM243530c.m243525g();
        ImageCarouselData imageCarouselData3 = listM243525g != null ? (ImageCarouselData) CollectionsKt.m123365x0(listM243525g, i15) : null;
        PropertyGalleryAnalyticsData.a aVar = z14 ? PropertyGalleryAnalyticsData.a.f316616r : PropertyGalleryAnalyticsData.a.f316617s;
        ClientSideAnalytics analytics = imageCarouselData3 != null ? imageCarouselData3.getAnalytics() : null;
        String strM243528a = C77628d.m243528a(propertyGalleryDataM243530c, analytics != null ? analytics.getReferrerId() : null, z14 ? "MediaGallery" : "MediaGalleryTrigger", String.valueOf(i15));
        String propertyId = propertyGalleryDataM243530c.getPropertyId();
        String linkName = analytics != null ? analytics.getLinkName() : null;
        List<CarouselImageTrackingData> listM243520b = propertyGalleryDataM243530c.m243520b();
        CarouselImageTrackingData carouselImageTrackingData = listM243520b != null ? (CarouselImageTrackingData) CollectionsKt.m123365x0(listM243520b, i15) : null;
        List<ImageCarouselData> listM243525g2 = propertyGalleryDataM243530c.m243525g();
        function1.invoke(new AbstractC65360e0.o(new PropertyGalleryAnalyticsData(strM243528a, propertyId, linkName, Integer.valueOf(i15), listM243525g2 != null ? Integer.valueOf(listM243525g2.size()) : null, null, carouselImageTrackingData, aVar, 32, null)));
        if (z14) {
            PropertyUnit propertyUnitM102221p = c34337j7.m102221p();
            Integer intOrNull = (propertyUnitM102221p == null || (id5 = propertyUnitM102221p.getId()) == null) ? null : StringsKt.toIntOrNull(id5);
            List<ImageCarouselData> listM243525g3 = propertyGalleryDataM243530c.m243525g();
            int size = listM243525g3 != null ? listM243525g3.size() : 0;
            List<ImageCarouselData> listM243525g4 = propertyGalleryDataM243530c.m243525g();
            if (listM243525g4 != null && (imageCarouselData2 = (ImageCarouselData) CollectionsKt.m123365x0(listM243525g4, i15)) != null) {
                trackingId = imageCarouselData2.getTrackingId();
            }
            C34504y6.m102779u(interfaceC74590v, size, "PDP_ROOM_INFO", i15, trackingId == null ? "" : trackingId, str, intOrNull, i14, (384 & 128) != 0 ? "Product Details" : null, (384 & 256) != 0 ? "rooms_and_rates" : null);
        } else {
            PropertyUnit propertyUnitM102221p2 = c34337j7.m102221p();
            Integer intOrNull2 = (propertyUnitM102221p2 == null || (id4 = propertyUnitM102221p2.getId()) == null) ? null : StringsKt.toIntOrNull(id4);
            List<ImageCarouselData> listM243525g5 = propertyGalleryDataM243530c.m243525g();
            if (listM243525g5 != null && (imageCarouselData = (ImageCarouselData) CollectionsKt.m123365x0(listM243525g5, i15)) != null) {
                trackingId = imageCarouselData.getTrackingId();
            }
            String str2 = trackingId == null ? "" : trackingId;
            List<ImageCarouselData> listM243525g6 = propertyGalleryDataM243530c.m243525g();
            C34504y6.m102773o(interfaceC74590v, listM243525g6 != null ? listM243525g6.size() : 0, "PDP_ROOM_INFO", i15, str2, (272 & 16) != 0 ? "Product Details" : null, str, intOrNull2, i14, (272 & 256) != 0 ? "rooms_and_rates" : null);
        }
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m171370u(Function2 function2, C20520z c20520z, final C34337j7 c34337j7, final InterfaceC74590v interfaceC74590v, boolean z14, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC53434f1 interfaceC53434f1, String str, int i15, boolean z15) {
        function2.invoke(Integer.valueOf(i15), Boolean.valueOf(z15));
        c20520z.m59848h(new FullScreenDialogData(null, null, null, null, null, new Function0() { // from class: ng2.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C55084r.m171371v(c34337j7, interfaceC74590v);
            }
        }, C76975c.m241306c(1351338878, true, new c(c34337j7, i15, z14, c20520z, interfaceC53449i1, interfaceC74590v, i14, interfaceC53434f1, str)), 0, null, 407, null));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m171371v(C34337j7 c34337j7, InterfaceC74590v interfaceC74590v) {
        GalleryTriggerData dialogToolbarData = C77628d.m243530c(c34337j7, 0, 1, null).getDialogToolbarData();
        C68042r.m213549l(interfaceC74590v, dialogToolbarData != null ? dialogToolbarData.getAnalytics() : null);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final int m171372w(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: x */
    public static final void m171373x(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: y */
    public static final int m171374y(List list) {
        return list.size();
    }

    /* renamed from: z */
    public static final Unit m171375z(InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        m171367r(interfaceC53449i1, Integer.valueOf(C42769r.m134845f(coordinates.mo14052b())));
        return Unit.f159932a;
    }
}
