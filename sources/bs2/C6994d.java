package bs2;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.AbstractC7318s;
import com.expediagroup.egds.tokens.C18518c;
import fs2.C27985h;
import java.util.List;
import jo.DiscoveryContainer;
import jo.DiscoveryItemsGroup;
import js2.AbstractC37958f;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m02.C45775k2;
import md0.nh0;
import p02.DiscoveryModuleProperties;
import sy.EgdsExpandoCardFragment;
import uz2.AbstractC76863d;
import x20.MultiListingAdQuery;
import z20.MultiListingAdCarousel;
import zz1.DiscoveryCardsProperties;

/* compiled from: MultiListingAdContainer.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aa\u0010\u000f\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00070\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Luz2/d;", "Lx20/f$d;", "result", "Lzz1/w;", "cardsProperties", "Lkotlin/Function1;", "Lc02/s;", "", "discoveryInteraction", "Ljs2/f;", "sponsoredContentAction", "Landroidx/compose/ui/Modifier;", "modifier", "Lp02/c;", "moduleProperties", "d", "(Luz2/d;Lzz1/w;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lp02/c;Landroidx/compose/runtime/a;II)V", "sponsored-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bs2.d */
/* loaded from: classes2.dex */
public final class C6994d {

    /* compiled from: MultiListingAdContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bs2.d$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DiscoveryCardsProperties f36525d;

        public a(DiscoveryCardsProperties discoveryCardsProperties) {
            this.f36525d = discoveryCardsProperties;
        }

        /* renamed from: a */
        public final void m29826a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(615281709, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.multiListing.MultiListingAdContainer.<anonymous> (MultiListingAdContainer.kt:42)");
            }
            nh0 contentSize = this.f36525d.getContentSize();
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C45775k2.m144181b(contentSize, C1998d1.m7342e(c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15), 0.0f, c18518c.m48144E5(interfaceC3048a, i15), 4, null), null, null, interfaceC3048a, 0, 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m29826a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: MultiListingAdContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bs2.d$b */
    public static final class b implements Function3<MultiListingAdQuery.MultiListingAd, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f36526d;

        /* renamed from: e */
        public final /* synthetic */ DiscoveryCardsProperties f36527e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC7318s, Unit> f36528f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC37958f, Unit> f36529g;

        /* renamed from: h */
        public final /* synthetic */ DiscoveryModuleProperties f36530h;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, DiscoveryCardsProperties discoveryCardsProperties, Function1<? super AbstractC7318s, Unit> function1, Function1<? super AbstractC37958f, Unit> function12, DiscoveryModuleProperties discoveryModuleProperties) {
            this.f36526d = modifier;
            this.f36527e = discoveryCardsProperties;
            this.f36528f = function1;
            this.f36529g = function12;
            this.f36530h = discoveryModuleProperties;
        }

        /* renamed from: a */
        public final void m29827a(MultiListingAdQuery.MultiListingAd data, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            DiscoveryItemsGroup.Container container;
            DiscoveryItemsGroup.OnDiscoveryContainer onDiscoveryContainer;
            DiscoveryContainer discoveryContainer;
            DiscoveryContainer.Wrapper wrapper;
            float fM48461s5;
            List<DiscoveryItemsGroup.Card> listM112619c;
            Intrinsics.checkNotNullParameter(data, "data");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1485870081, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.multiListing.MultiListingAdContainer.<anonymous> (MultiListingAdContainer.kt:52)");
            }
            MultiListingAdCarousel.BrandDiscoveryProperties brandDiscoveryProperties = data.getMultiListingAdCarousel().getBrandDiscoveryProperties();
            EgdsExpandoCardFragment egdsExpandoCardFragment = null;
            DiscoveryItemsGroup discoveryItemsGroup = brandDiscoveryProperties != null ? brandDiscoveryProperties.getDiscoveryItemsGroup() : null;
            Modifier modifierM7351n = this.f36526d;
            interfaceC3048a.mo12271u(379911139);
            if (modifierM7351n == null) {
                Modifier modifierM7560D = C2043r1.m7560D(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), InterfaceC3070c.INSTANCE.m12806i(), true);
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                float fM48144E5 = c18518c.m48144E5(interfaceC3048a, i15);
                float fM48144E52 = c18518c.m48144E5(interfaceC3048a, i15);
                float fM48144E53 = c18518c.m48144E5(interfaceC3048a, i15);
                if (discoveryItemsGroup == null || (listM112619c = discoveryItemsGroup.m112619c()) == null || listM112619c.size() != 1) {
                    interfaceC3048a.mo12271u(379925222);
                    fM48461s5 = c18518c.m48461s5(interfaceC3048a, i15);
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(379923622);
                    fM48461s5 = c18518c.m48144E5(interfaceC3048a, i15);
                    interfaceC3048a.mo12262r();
                }
                modifierM7351n = C1998d1.m7351n(modifierM7560D, fM48144E5, fM48144E52, fM48461s5, fM48144E53);
            }
            Modifier modifier = modifierM7351n;
            interfaceC3048a.mo12262r();
            if (discoveryItemsGroup != null && (container = discoveryItemsGroup.getContainer()) != null && (onDiscoveryContainer = container.getOnDiscoveryContainer()) != null && (discoveryContainer = onDiscoveryContainer.getDiscoveryContainer()) != null && (wrapper = discoveryContainer.getWrapper()) != null) {
                egdsExpandoCardFragment = wrapper.getEgdsExpandoCardFragment();
            }
            C27985h.m83364s(0, this.f36527e, data, "SponsoredContentMultiListingAd", this.f36528f, this.f36529g, modifier, this.f36530h, egdsExpandoCardFragment, interfaceC3048a, (DiscoveryCardsProperties.f368057o << 3) | 3078 | ((i14 << 6) & 896) | (DiscoveryModuleProperties.f235206h << 21), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(MultiListingAdQuery.MultiListingAd multiListingAd, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m29827a(multiListingAd, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x015c  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m29822d(@org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<x20.MultiListingAdQuery.Data> r22, @org.jetbrains.annotations.NotNull final zz1.DiscoveryCardsProperties r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super c02.AbstractC7318s, kotlin.Unit> r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super js2.AbstractC37958f, kotlin.Unit> r25, final androidx.compose.p019ui.Modifier r26, p02.DiscoveryModuleProperties r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bs2.C6994d.m29822d(uz2.d, zz1.w, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, p02.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final MultiListingAdQuery.MultiListingAd m29823e(AbstractC76863d.Success DiscoveryEGResultHandler) {
        Intrinsics.checkNotNullParameter(DiscoveryEGResultHandler, "$this$DiscoveryEGResultHandler");
        return ((MultiListingAdQuery.Data) DiscoveryEGResultHandler.mo240752a()).getSponsoredContent().getMultiListingAd();
    }

    /* renamed from: f */
    public static final List m29824f(MultiListingAdQuery.MultiListingAd DiscoveryEGResultHandler) {
        DiscoveryItemsGroup discoveryItemsGroup;
        Intrinsics.checkNotNullParameter(DiscoveryEGResultHandler, "$this$DiscoveryEGResultHandler");
        MultiListingAdCarousel.BrandDiscoveryProperties brandDiscoveryProperties = DiscoveryEGResultHandler.getMultiListingAdCarousel().getBrandDiscoveryProperties();
        List<DiscoveryItemsGroup.Card> listM112619c = (brandDiscoveryProperties == null || (discoveryItemsGroup = brandDiscoveryProperties.getDiscoveryItemsGroup()) == null) ? null : discoveryItemsGroup.m112619c();
        return listM112619c == null ? C41063f.m123527n() : listM112619c;
    }

    /* renamed from: g */
    public static final Unit m29825g(AbstractC76863d abstractC76863d, DiscoveryCardsProperties discoveryCardsProperties, Function1 function1, Function1 function12, Modifier modifier, DiscoveryModuleProperties discoveryModuleProperties, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m29822d(abstractC76863d, discoveryCardsProperties, function1, function12, modifier, discoveryModuleProperties, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
