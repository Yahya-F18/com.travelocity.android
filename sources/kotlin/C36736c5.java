package kotlin;

import ak1.InterfaceC1248d;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.lazy.grid.C2099c;
import androidx.compose.foundation.lazy.grid.C2108g0;
import androidx.compose.foundation.lazy.grid.InterfaceC2100c0;
import androidx.compose.foundation.lazy.grid.InterfaceC2119o;
import androidx.compose.foundation.lazy.grid.InterfaceC2121q;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bd3.AbstractC6422c;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.C18472z;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18522g;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import gd3.EGDSIconSpotlightAttributes;
import ge.EgdsHeading;
import ge.EgdsStandardMessagingCard;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.Image;
import kotlin.C36736c5;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesTravelerCollectionDetailsRequestInput;
import md0.ContextInput;
import md0.um0;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import ok1.C57833a;
import p176dc.AffiliateTravelerShopQuery;
import p237fc.AffiliatesViewTravelerCollectionAction;
import p237fc.EGDSImageCardFragment;
import p237fc.SuccessResponse;
import p275h1.AbstractC31158c;
import p307i2.C33519j;
import p378kc.AffiliatesAnalyticEvent;
import p378kc.AffiliatesInteractionAnalyticEvent;
import p378kc.AffiliatesNavigateAction;
import p396l2.C42759h;
import p396l2.C42769r;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import pc3.EnumC59868b;
import pc3.EnumC59869c;
import pk1.C60483r;
import pz2.InterfaceC61717d;
import qc3.AbstractC62206h;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62202d;
import qc3.EnumC62203e;
import qq1.C62931l;
import rz2.C66892f0;
import rz2.C66903q;
import sj1.C68884w2;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uk1.C75879b;
import uk1.InterfaceC75880c;
import xa3.C81911b;

/* compiled from: AffiliatesTravelerShopCollections.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a3\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\f\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0019\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a5\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00102\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a1\u0010#\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010\u0003H\u0003¢\u0006\u0004\b#\u0010$\u001a'\u0010%\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0003¢\u0006\u0004\b%\u0010&\u001a\u001f\u0010)\u001a\u00020\u00072\u0006\u0010(\u001a\u00020'2\u0006\u0010 \u001a\u00020\nH\u0003¢\u0006\u0004\b)\u0010*¨\u0006,²\u0006\u000e\u0010\u000f\u001a\u00020\n8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010+\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ldc/a$a;", "data", "", "", "filteredCollectionIds", "", "isFiltered", "", "C", "(Ldc/a$a;Ljava/util/List;ZLandroidx/compose/runtime/a;II)V", "", "size", "V", "(Ljava/lang/Integer;)I", "maxHeight", "travelInspirationCardHeight", "Landroidx/compose/ui/Modifier;", "W", "(IILandroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "Lfc/b6$g;", "collectionsSection", "J", "(Lfc/b6$g;Landroidx/compose/runtime/a;I)V", "Lfc/b6$a0;", "seeMoreTravelShopsCard", "modifier", "Lkotlin/Function1;", "onHeightCalculated", "M", "(Lfc/b6$a0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lfc/b6$f;", "collection", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "collectionHandle", "creatorHandle", "q", "(Lfc/b6$f;ILjava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "x", "(Landroidx/compose/ui/Modifier;ILfc/b6$f;Landroidx/compose/runtime/a;I)V", "Lfc/t5;", "imageFragment", "A", "(Lfc/t5;ILandroidx/compose/runtime/a;I)V", "showCollectionDetails", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jj1.c5 */
/* loaded from: classes18.dex */
public final class C36736c5 {

    /* compiled from: AffiliatesTravelerShopCollections.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jj1.c5$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f141156d;

        /* renamed from: e */
        public final /* synthetic */ String f141157e;

        /* renamed from: f */
        public final /* synthetic */ SuccessResponse.Collection f141158f;

        /* renamed from: g */
        public final /* synthetic */ int f141159g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f141160h;

        public a(String str, String str2, SuccessResponse.Collection collection, int i14, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f141156d = str;
            this.f141157e = str2;
            this.f141158f = collection;
            this.f141159g = i14;
            this.f141160h = interfaceC53449i1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m110003h(InterfaceC53449i1 interfaceC53449i1) {
            C36736c5.m109994s(interfaceC53449i1, false);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m110004g(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1678618564, i14, -1, "com.eg.shareduicomponents.affiliate.CollectionCard.<anonymous>.<anonymous> (AffiliatesTravelerShopCollections.kt:354)");
            }
            interfaceC3048a.mo12271u(952738687);
            if (this.f141156d != null && C36736c5.m109993r(this.f141160h)) {
                ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048a, 0);
                AffiliatesClientContextInput affiliatesClientContextInputM110173d = C36771f4.f141304a.m110173d();
                AffiliatesTravelerCollectionDetailsRequestInput affiliatesTravelerCollectionDetailsRequestInput = new AffiliatesTravelerCollectionDetailsRequestInput(this.f141157e, this.f141156d);
                interfaceC3048a.mo12271u(952753070);
                final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f141160h;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: jj1.b5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C36736c5.a.m110003h(interfaceC53449i1);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C68884w2.m215245b(contextInputM209675E, affiliatesClientContextInputM110173d, affiliatesTravelerCollectionDetailsRequestInput, null, null, null, false, null, null, null, (Function0) objMo12199O, interfaceC3048a, 0, 6, 1016);
            }
            interfaceC3048a.mo12262r();
            C36736c5.m109953A(this.f141158f.getCard().getEGDSImageCardFragment(), this.f141159g, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m110004g(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliatesTravelerShopCollections.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jj1.c5$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSImageCardFragment f141161d;

        /* renamed from: e */
        public final /* synthetic */ int f141162e;

        public b(EGDSImageCardFragment eGDSImageCardFragment, int i14) {
            this.f141161d = eGDSImageCardFragment;
            this.f141162e = i14;
        }

        /* renamed from: a */
        public final void m110005a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1473901803, i14, -1, "com.eg.shareduicomponents.affiliate.CollectionImage.<anonymous> (AffiliatesTravelerShopCollections.kt:438)");
            }
            EGDSImageCardFragment.Image image = this.f141161d.getImage();
            Image image2 = image != null ? image.getImage() : null;
            String strM120541e = image2 != null ? image2.m120541e() : null;
            String str = strM120541e == null ? "" : strM120541e;
            String strM120543g = image2 != null ? image2.m120543g() : null;
            C18399a0.m45666b(new AbstractC62206h.Remote(strM120543g == null ? "" : strM120543g, false, null, false, 14, null), C2043r1.m7574i(C3519q2.m15206a(Modifier.INSTANCE, "collectionCardImage_" + this.f141162e), C42759h.m134762p(PhoneLaunchActivity.RequestCodeConstants.LOYALTY_HISTORY_REQUEST_CODE)), str, null, null, new EGDSImageRoundCorner(EnumC62203e.f247605f, C41062e.m123518e(EnumC62202d.f247593d)), null, 0, false, null, null, null, null, interfaceC3048a, 196608, 0, 8152);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m110005a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliatesTravelerShopCollections.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jj1.c5$c */
    public static final class c implements Function3<InterfaceC2119o, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<SuccessResponse.Collection> f141163d;

        /* renamed from: e */
        public final /* synthetic */ int f141164e;

        /* renamed from: f */
        public final /* synthetic */ SuccessResponse.Collection f141165f;

        /* renamed from: g */
        public final /* synthetic */ String f141166g;

        public c(List<SuccessResponse.Collection> list, int i14, SuccessResponse.Collection collection, String str) {
            this.f141163d = list;
            this.f141164e = i14;
            this.f141165f = collection;
            this.f141166g = str;
        }

        /* renamed from: a */
        public final void m110006a(InterfaceC2119o item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1379415592, i14, -1, "com.eg.shareduicomponents.affiliate.CollectionsSection.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AffiliatesTravelerShopCollections.kt:147)");
            }
            SuccessResponse.Collection collection = (SuccessResponse.Collection) CollectionsKt.m123365x0(this.f141163d, this.f141164e);
            String collectionHandle = collection != null ? collection.getCollectionHandle() : null;
            if (collectionHandle != null) {
                C36736c5.m109992q(this.f141165f, this.f141164e, collectionHandle, this.f141166g, interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2119o interfaceC2119o, InterfaceC3048a interfaceC3048a, Integer num) {
            m110006a(interfaceC2119o, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliatesTravelerShopCollections.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jj1.c5$d */
    public static final class d implements Function3<InterfaceC2119o, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ SuccessResponse.SeeMoreTravelShopsCard f141167d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Integer> f141168e;

        public d(SuccessResponse.SeeMoreTravelShopsCard seeMoreTravelShopsCard, InterfaceC53449i1<Integer> interfaceC53449i1) {
            this.f141167d = seeMoreTravelShopsCard;
            this.f141168e = interfaceC53449i1;
        }

        /* renamed from: h */
        public static final Unit m110008h(InterfaceC53449i1 interfaceC53449i1, int i14) {
            C36736c5.m109961I(interfaceC53449i1, i14);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m110009g(InterfaceC2119o item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1858581139, i14, -1, "com.eg.shareduicomponents.affiliate.CollectionsSection.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AffiliatesTravelerShopCollections.kt:159)");
            }
            SuccessResponse.SeeMoreTravelShopsCard seeMoreTravelShopsCard = this.f141167d;
            if (seeMoreTravelShopsCard != null) {
                final InterfaceC53449i1<Integer> interfaceC53449i1 = this.f141168e;
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "TravelInspirationCard");
                interfaceC3048a.mo12271u(-267505662);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: jj1.d5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C36736c5.d.m110008h(interfaceC53449i1, ((Integer) obj).intValue());
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C36736c5.m109965M(seeMoreTravelShopsCard, modifierM15206a, (Function1) objMo12199O, interfaceC3048a, 432, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2119o interfaceC2119o, InterfaceC3048a interfaceC3048a, Integer num) {
            m110009g(interfaceC2119o, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliatesTravelerShopCollections.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jj1.c5$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Integer, Unit> f141169d;

        /* renamed from: e */
        public final /* synthetic */ EgdsStandardMessagingCard f141170e;

        /* JADX WARN: Multi-variable type inference failed */
        public e(Function1<? super Integer, Unit> function1, EgdsStandardMessagingCard egdsStandardMessagingCard) {
            this.f141169d = function1;
            this.f141170e = egdsStandardMessagingCard;
        }

        /* renamed from: i */
        public static final Unit m110012i(Function1 function1, InterfaceC3348w coordinates) {
            Intrinsics.checkNotNullParameter(coordinates, "coordinates");
            function1.invoke(Integer.valueOf(C42769r.m134845f(coordinates.mo14052b())));
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m110013k(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241675z(semantics);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m110014h(InterfaceC3048a interfaceC3048a, int i14) throws NoSuchFieldException {
            int i15;
            InterfaceC3048a interfaceC3048a2;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(966385361, i14, -1, "com.eg.shareduicomponents.affiliate.TravelInspirationCard.<anonymous> (AffiliatesTravelerShopCollections.kt:256)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-720824728);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f141169d);
            final Function1<Integer, Unit> function1 = this.f141169d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: jj1.e5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C36736c5.e.m110012i(function1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(companion, (Function1) objMo12199O);
            EgdsStandardMessagingCard egdsStandardMessagingCard = this.f141170e;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM14150a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            Modifier modifierMo7508d = C2024l.f10204a.mo7508d(companion, companion2.m12802e());
            InterfaceC3070c.c cVarM12806i = companion2.m12806i();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierMo7508d);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            EgdsStandardMessagingCard.Graphic graphic = egdsStandardMessagingCard.getGraphic();
            EgdsStandardMessagingCard.OnIcon onIcon = graphic != null ? graphic.getOnIcon() : null;
            interfaceC3048a.mo12271u(416468575);
            if (onIcon != null) {
                Integer numM188948j = C60483r.m188948j(onIcon.getIcon().getToken());
                interfaceC3048a.mo12271u(416470342);
                if (numM188948j != null) {
                    int iIntValue = numM188948j.intValue();
                    Modifier modifierMo7513c = c2038p1.mo7513c(companion, companion2.m12806i());
                    InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
                    int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
                    InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
                    Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, modifierMo7513c);
                    Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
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
                    C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a, companion3.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
                    if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                        interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                        interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
                    C2044s c2044s = C2044s.f10280a;
                    C18472z.m46564b(new EGDSIconSpotlightAttributes(iIntValue, false, null, EnumC59868b.f237987i, 6, null), C1998d1.m7352o(companion, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 0.0f, 11, null), interfaceC3048a, 0, 0);
                    interfaceC3048a.mo12244l();
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null);
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM7352o = C1998d1.m7352o(modifierM7538e, 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048a, i16), 0.0f, 11, null);
                interfaceC3048a.mo12271u(-1371932560);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: jj1.f5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C36736c5.e.m110013k((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM241498f = C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O2, 1, null);
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
                int iM167445a4 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048a, modifierM241498f);
                Function0<InterfaceC3377c> function0M14357a4 = companion3.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a4);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7539a2, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion3.m14358b();
                if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                    interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                    interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
                }
                C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion3.m14362f());
                C2044s c2044s2 = C2044s.f10280a;
                String heading = egdsStandardMessagingCard.getHeading();
                interfaceC3048a.mo12271u(-1731610003);
                if (heading == null) {
                    i15 = 0;
                    interfaceC3048a2 = interfaceC3048a;
                } else {
                    i15 = 0;
                    C18465v0.m46468a(heading, new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 60);
                    interfaceC3048a2 = interfaceC3048a;
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
                C18465v0.m46468a(egdsStandardMessagingCard.getMessage(), new AbstractC52073a.b(EnumC52076d.f208148e, null, 0, null, 14, null), C1998d1.m7352o(companion, 0.0f, c18518c.m48517z5(interfaceC3048a2, i16), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048a, AbstractC52073a.b.f208126f << 3, 56);
                interfaceC3048a.mo12244l();
                Modifier modifierMo7513c2 = c2038p1.mo7513c(companion, companion2.m12806i());
                InterfaceC3321k0 interfaceC3321k0M7539a3 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, i15);
                int iM167445a5 = C53447i.m167445a(interfaceC3048a, i15);
                InterfaceC53486r interfaceC53486rMo12239i5 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f5 = C3093f.m12883f(interfaceC3048a, modifierMo7513c2);
                Function0<InterfaceC3377c> function0M14357a5 = companion3.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a5);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a5 = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC3321k0M7539a3, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC53486rMo12239i5, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b5 = companion3.m14358b();
                if (interfaceC3048aM167455a5.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a5.mo12199O(), Integer.valueOf(iM167445a5))) {
                    interfaceC3048aM167455a5.mo12187I(Integer.valueOf(iM167445a5));
                    interfaceC3048aM167455a5.mo12235g(Integer.valueOf(iM167445a5), function2M14358b5);
                }
                C53451i3.m167457c(interfaceC3048aM167455a5, modifierM12883f5, companion3.m14362f());
                EgdsStandardMessagingCard.RightIcon rightIcon = egdsStandardMessagingCard.getRightIcon();
                interfaceC3048a.mo12271u(-1731575996);
                if (rightIcon != null) {
                    Integer numM188948j2 = C60483r.m188948j(rightIcon.getIcon().getToken());
                    interfaceC3048a.mo12271u(-1731571411);
                    if (numM188948j2 != null) {
                        C18470y.m46503d(numM188948j2.intValue(), EnumC59867a.f237977h, null, null, C18516a.f60310a.m47391Z6(interfaceC3048a, C18516a.f60311b), interfaceC3048a, 48, 12);
                        Unit unit3 = Unit.f159932a;
                    }
                    interfaceC3048a.mo12262r();
                    Unit unit4 = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12244l();
                Unit unit5 = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws NoSuchFieldException {
            m110014h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m109953A(final EGDSImageCardFragment eGDSImageCardFragment, final int i14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(379870301);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(eGDSImageCardFragment) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(379870301, i16, -1, "com.eg.shareduicomponents.affiliate.CollectionImage (AffiliatesTravelerShopCollections.kt:430)");
            }
            C81911b.m259384a(AbstractC6422c.c.f33429a, C3080h.m12843a(C2043r1.m7571f(C3519q2.m15206a(Modifier.INSTANCE, "collectionScrim_" + i14), 0.0f, 1, null), C2329e.m8720d(C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b))), C76975c.m241308e(-1473901803, true, new b(eGDSImageCardFragment, i14), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, AbstractC6422c.c.f33430b | 384, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.l4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36736c5.m109954B(eGDSImageCardFragment, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m109954B(EGDSImageCardFragment eGDSImageCardFragment, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m109953A(eGDSImageCardFragment, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0194  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m109955C(@org.jetbrains.annotations.NotNull final p176dc.AffiliateTravelerShopQuery.AffiliatesTravelerShopDetails r35, java.util.List<java.lang.String> r36, boolean r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39, final int r40) {
        /*
            Method dump skipped, instructions count: 731
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C36736c5.m109955C(dc.a$a, java.util.List, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: D */
    public static final Unit m109956D(List list, InterfaceC61717d interfaceC61717d, int i14, Ref.BooleanRef booleanRef, String str, SuccessResponse.SeeMoreTravelShopsCard seeMoreTravelShopsCard, InterfaceC53449i1 interfaceC53449i1, InterfaceC2100c0 interfaceC2100c0) {
        InterfaceC2100c0 LazyVerticalGrid = interfaceC2100c0;
        Intrinsics.checkNotNullParameter(LazyVerticalGrid, "$this$LazyVerticalGrid");
        int i15 = 0;
        for (Object obj : list) {
            int i16 = i15 + 1;
            if (i15 < 0) {
                C41063f.m123537x();
            }
            int i17 = (i15 / 2) + 1;
            InterfaceC2100c0.m7824c(LazyVerticalGrid, null, null, null, C76975c.m241306c(1379415592, true, new c(list, i15, (SuccessResponse.Collection) obj, str)), 7, null);
            if (interfaceC61717d.isVariant1() && i17 == i14 && !booleanRef.f160321d && (i16 > list.size() - 1 || (i16 / 2) + 1 > i17)) {
                booleanRef.f160321d = true;
                InterfaceC2100c0.m7824c(interfaceC2100c0, null, new Function1() { // from class: jj1.v4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C36736c5.m109957E((InterfaceC2121q) obj2);
                    }
                }, null, C76975c.m241306c(-1858581139, true, new d(seeMoreTravelShopsCard, interfaceC53449i1)), 5, null);
            }
            LazyVerticalGrid = interfaceC2100c0;
            i15 = i16;
        }
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final C2099c m109957E(InterfaceC2121q item) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        return C2099c.m7817a(C2108g0.m7849a(2));
    }

    /* renamed from: F */
    public static final Unit m109958F(InterfaceC53449i1 interfaceC53449i1, int i14) {
        m109961I(interfaceC53449i1, i14);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m109959G(AffiliateTravelerShopQuery.AffiliatesTravelerShopDetails affiliatesTravelerShopDetails, List list, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m109955C(affiliatesTravelerShopDetails, list, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final int m109960H(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: I */
    public static final void m109961I(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: J */
    public static final void m109962J(final SuccessResponse.CollectionsSection collectionsSection, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String title;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2011652976);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(collectionsSection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2011652976, i15, -1, "com.eg.shareduicomponents.affiliate.DisplayCollectionsTitle (AffiliatesTravelerShopCollections.kt:209)");
            }
            if (collectionsSection == null || (title = collectionsSection.getTitle()) == null) {
                title = "";
            }
            EgdsHeading egdsHeading = new EgdsHeading(title, um0.f202305l);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "collectionsTitle");
            interfaceC3048aMo12172C.mo12271u(1356575049);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(collectionsSection);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: jj1.w4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C36736c5.m109963K(collectionsSection, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C62931l.m195906b(C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), egdsHeading, null, null, 0, interfaceC3048aMo12172C, 0, 28);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.x4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36736c5.m109964L(collectionsSection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final Unit m109963K(SuccessResponse.CollectionsSection collectionsSection, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String titleHeadingAccessibilityLabel = collectionsSection != null ? collectionsSection.getTitleHeadingAccessibilityLabel() : null;
        if (titleHeadingAccessibilityLabel == null) {
            titleHeadingAccessibilityLabel = "";
        }
        C77035t.m241632d0(semantics, titleHeadingAccessibilityLabel);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m109964L(SuccessResponse.CollectionsSection collectionsSection, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m109962J(collectionsSection, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m109965M(@org.jetbrains.annotations.NotNull final p237fc.SuccessResponse.SeeMoreTravelShopsCard r22, androidx.compose.p019ui.Modifier r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C36736c5.m109965M(fc.b6$a0, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: N */
    public static final Unit m109966N(EgdsStandardMessagingCard egdsStandardMessagingCard, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        C77035t.m241632d0(semantics, egdsStandardMessagingCard.getHeading() + egdsStandardMessagingCard.getMessage());
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m109967O(InterfaceC1248d interfaceC1248d, SuccessResponse.SeeMoreTravelShopsCard seeMoreTravelShopsCard, InterfaceC75880c interfaceC75880c) {
        List<AffiliatesNavigateAction.Analytic> listM117574a;
        interfaceC1248d.mo3800a(seeMoreTravelShopsCard.getAction().getAffiliatesNavigateAction());
        AffiliatesNavigateAction affiliatesNavigateAction = seeMoreTravelShopsCard.getAction().getAffiliatesNavigateAction();
        ArrayList arrayList = null;
        if (affiliatesNavigateAction != null && (listM117574a = affiliatesNavigateAction.m117574a()) != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = listM117574a.iterator();
            while (it.hasNext()) {
                AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent = ((AffiliatesNavigateAction.Analytic) it.next()).getAffiliatesInteractionAnalyticEvent();
                AffiliatesAnalyticEvent affiliatesAnalyticEventM180933j = affiliatesInteractionAnalyticEvent != null ? C57833a.m180933j(affiliatesInteractionAnalyticEvent) : null;
                if (affiliatesAnalyticEventM180933j != null) {
                    arrayList2.add(affiliatesAnalyticEventM180933j);
                }
            }
            arrayList = arrayList2;
        }
        interfaceC75880c.mo237696a(arrayList);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m109968P(SuccessResponse.SeeMoreTravelShopsCard seeMoreTravelShopsCard, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m109965M(seeMoreTravelShopsCard, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final int m109974V(Integer num) {
        if (num == null) {
            return 0;
        }
        if (num.intValue() <= 0) {
            num = null;
        }
        if (num == null) {
            return 0;
        }
        int iCeil = (int) Math.ceil(num.intValue() / 2.0d);
        return (iCeil * PhoneLaunchActivity.RequestCodeConstants.LEARN_MORE_ABOUT_LOYALTY_REQUEST_CODE) + (iCeil * 16);
    }

    /* renamed from: W */
    public static final Modifier m109975W(int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        interfaceC3048a.mo12271u(-1989816469);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1989816469, i16, -1, "com.eg.shareduicomponents.affiliate.calculateModifier (AffiliatesTravelerShopCollections.kt:194)");
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        C18518c c18518c = C18518c.f60317a;
        int i17 = C18518c.f60318b;
        Modifier modifierThen = C2043r1.m7573h(C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048a, i17), 0.0f, c18518c.m48144E5(interfaceC3048a, i17), C42759h.m134762p(C42759h.m134762p(c18518c.m48509y5(interfaceC3048a, i17) + c18518c.m48112A5(interfaceC3048a, i17)) + c18518c.m48469t5(interfaceC3048a, i17)), 2, null), 0.0f, 1, null).then(i14 == 0 ? C2043r1.m7569d(companion, 0.0f, 1, null) : C2043r1.m7574i(companion, C42759h.m134762p(i14 + i15)));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierThen;
    }

    /* renamed from: q */
    public static final void m109992q(SuccessResponse.Collection collection, int i14, final String str, final String str2, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        String str3;
        final SuccessResponse.Collection collection2 = collection;
        final int i17 = i14;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-285395452);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(collection2) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i17) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            str3 = str2;
            i16 |= interfaceC3048aMo12172C.mo12268t(str3) ? 2048 : 1024;
        } else {
            str3 = str2;
        }
        int i18 = i16;
        if ((i18 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-285395452, i18, -1, "com.eg.shareduicomponents.affiliate.CollectionCard (AffiliatesTravelerShopCollections.kt:331)");
            }
            interfaceC3048aMo12172C.mo12271u(356288561);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion2, 0.0f, 1, null);
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier modifierM15206a = C3519q2.m15206a(companion2, "collectionCard_" + i17);
            C18518c c18518c = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            Modifier modifierM6777c = C1882e.m6777c(C2043r1.m7574i(modifierM15206a, C42759h.m134762p(c18518c.m48255S4(interfaceC3048aMo12172C, i19) - c18518c.m48476u4(interfaceC3048aMo12172C, i19))), C18516a.f60310a.m47433am(interfaceC3048aMo12172C, C18516a.f60311b), C2329e.m8720d(c18518c.m48215N4(interfaceC3048aMo12172C, i19)));
            interfaceC3048aMo12172C.mo12271u(193806354);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(collection2);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: jj1.m4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C36736c5.m109995t(collection2, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM6777c, false, (Function1) objMo12199O2, 1, null);
            interfaceC3048aMo12172C.mo12271u(193810495);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(collection2) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: jj1.n4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C36736c5.m109996u(collection2, interfaceC53449i1, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            a aVar = new a(str3, str, collection2, i14, interfaceC53449i1);
            collection2 = collection2;
            i17 = i14;
            C18436j.m46020j(false, modifierM241498f, (Function0) objMo12199O3, null, null, false, false, false, null, null, C76975c.m241308e(-1678618564, true, aVar, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6, 6, 1016);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            m109999x(C2066z0.m7643d(c2024l.mo7508d(companion2, companion3.m12811n()), C42759h.m134762p(-c18518c.m48120B5(interfaceC3048aMo12172C, i19)), c18518c.m48120B5(interfaceC3048aMo12172C, i19)), i17, collection2, interfaceC3048aMo12172C, (i18 & 112) | ((i18 << 6) & 896));
            String title = collection2.getCard().getEGDSImageCardFragment().getTitle();
            interfaceC3048aMo12172C.mo12271u(193848751);
            if (title != null) {
                AbstractC52073a.d dVar = new AbstractC52073a.d(EnumC52076d.f208150g, EnumC52075c.f208141l, C33519j.INSTANCE.m99528d(), null, 8, null);
                Modifier modifierM7643d = C2066z0.m7643d(c2024l.mo7508d(C2043r1.m7557A(C3519q2.m15206a(companion2, "collectionTitle_" + i17), C42759h.m134762p(141)), companion3.m12801d()), c18518c.m48120B5(interfaceC3048aMo12172C, i19), C42759h.m134762p(-c18518c.m48120B5(interfaceC3048aMo12172C, i19)));
                interfaceC3048aMo12172C.mo12271u(952784642);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: jj1.o4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C36736c5.m109997v((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(title, dVar, C77028m.m241498f(modifierM7643d, false, (Function1) objMo12199O4, 1, null), 0, 3, null, interfaceC3048aMo12172C, (AbstractC52073a.d.f208128f << 3) | 24576, 40);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.p4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36736c5.m109998w(collection2, i17, str, str2, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final boolean m109993r(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: s */
    public static final void m109994s(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: t */
    public static final Unit m109995t(SuccessResponse.Collection collection, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibilityLabel = collection.getAccessibilityLabel();
        if (accessibilityLabel == null) {
            accessibilityLabel = "";
        }
        C77035t.m241632d0(semantics, accessibilityLabel);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m109996u(SuccessResponse.Collection collection, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v) {
        m109994s(interfaceC53449i1, true);
        AffiliatesViewTravelerCollectionAction affiliatesViewTravelerCollectionAction = collection.getCardLinkAction().getAffiliatesViewTravelerCollectionAction();
        if (affiliatesViewTravelerCollectionAction != null) {
            C75879b.m237763V1(interfaceC74590v, affiliatesViewTravelerCollectionAction, "Travel Shop");
        }
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m109997v(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m109998w(SuccessResponse.Collection collection, int i14, String str, String str2, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m109992q(collection, i14, str, str2, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m109999x(final Modifier modifier, final int i14, final SuccessResponse.Collection collection, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1377493530);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(collection) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1377493530, i16, -1, "com.eg.shareduicomponents.affiliate.CollectionCount (AffiliatesTravelerShopCollections.kt:398)");
            }
            C2008g c2008g = C2008g.f10113a;
            float fM48517z5 = C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7435p(fM48517z5, companion.m12808k()), companion.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
            AbstractC31158c abstractC31158cM48571s = C18522g.f60324a.m48571s(interfaceC3048aMo12172C, C18522g.f60325b);
            EnumC59867a enumC59867a = EnumC59867a.f237975f;
            EnumC59869c enumC59869c = C2654u.m10476a(interfaceC3048aMo12172C, 0) ? EnumC59869c.f237994e : EnumC59869c.f237997h;
            Modifier.Companion companion3 = Modifier.INSTANCE;
            C18470y.m46501b(abstractC31158cM48571s, enumC59867a, C3519q2.m15206a(companion3, "collectionIcon_" + i14), null, enumC59869c, interfaceC3048aMo12172C, 48, 8);
            String text = collection.getItemCount().getText().getText();
            AbstractC52073a.c cVar = new AbstractC52073a.c(EnumC52076d.f208149f, EnumC52075c.f208141l, 0, null, 12, null);
            Modifier modifierM15206a = C3519q2.m15206a(companion3, "collectionCount_" + i14);
            interfaceC3048aMo12172C.mo12271u(-1393387548);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: jj1.q4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C36736c5.m110000y((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(text, cVar, C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.r4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36736c5.m110001z(modifier, i14, collection, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m110000y(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m110001z(Modifier modifier, int i14, SuccessResponse.Collection collection, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m109999x(modifier, i14, collection, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }
}
