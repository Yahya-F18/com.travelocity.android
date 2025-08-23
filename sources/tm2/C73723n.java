package tm2;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.foundation.pager.C2275a0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsCardCarouselItem;
import ge.EgdsImageCard;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.List;
import ke.Image;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma3.C46541d;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52075c;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p214em.ShoppingProductHeader;
import p658v0.C76975c;
import pk.ProductLocationImagesSection;
import pk.ProductLocationLandmarksContent;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import sl2.C69291v1;

/* compiled from: LandmarksContentDialog.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aC\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\f\u0010\r\u001aC\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000e\u0010\r\u001a5\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0013\u001a\u00020\u000b2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a'\u0010\u0018\u001a\u00020\u000b2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00042\u0006\u0010\u0017\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001aC\u0010\u001c\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\tH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a1\u0010!\u001a\u00020\u000b2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u00042\u0006\u0010\u0017\u001a\u00020\t2\b\b\u0002\u0010 \u001a\u00020\tH\u0003¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lpk/a0;", "data", "", "Lpk/a$b;", "contents", "Lpk/o;", "productLocationImagesSection", "", "isTabletMode", "", "k", "(Landroidx/compose/ui/Modifier;Lpk/a0;Ljava/util/List;Lpk/o;ZLandroidx/compose/runtime/a;II)V", Defaults.ABLY_VERSION_PARAM, "t", "(Landroidx/compose/ui/Modifier;Lpk/a0;Lpk/o;ZLandroidx/compose/runtime/a;II)V", "Lpk/a0$c;", "landmarkItems", "m", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "", "editorial", "isNativePLVCEnabled", "z", "(Ljava/util/List;ZLandroidx/compose/runtime/a;I)V", "Lem/b3;", "headerData", "r", "(Lpk/o;Lem/b3;Ljava/util/List;ZZLandroidx/compose/runtime/a;I)V", "Lpk/a0$d;", "landmarks", "addSpacing", "p", "(Ljava/util/List;ZZLandroidx/compose/runtime/a;II)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tm2.n */
/* loaded from: classes2.dex */
public final class C73723n {

    /* compiled from: LandmarksContentDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm2.n$a */
    public static final class a implements Function3<Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ProductLocationLandmarksContent.Item> f297892d;

        /* compiled from: LandmarksContentDialog.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: tm2.n$a$a, reason: collision with other inner class name */
        public static final class C90159a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Image f297893d;

            public C90159a(Image image) {
                this.f297893d = image;
            }

            /* renamed from: a */
            public final void m232416a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-28422364, i14, -1, "com.eg.shareduicomponents.product.location.ProductLocationLandmarksCarousel.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LandmarksContentDialog.kt:186)");
                }
                InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
                InterfaceC3070c interfaceC3070cM12799b = companion.m12799b();
                Image image = this.f297893d;
                Modifier.Companion companion2 = Modifier.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12799b, false);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion2);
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
                C18465v0.m46468a(image.m120541e(), new AbstractC52073a.c(null, EnumC52075c.f208141l, 0, null, 13, null), C2024l.f10204a.mo7508d(C2066z0.m7644e(companion2, 0.0f, C18518c.f60317a.m48152F5(interfaceC3048a, C18518c.f60318b), 1, null), companion.m12799b()), 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 56);
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m232416a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(List<ProductLocationLandmarksContent.Item> list) {
            this.f297892d = list;
        }

        /* renamed from: a */
        public final void m232415a(int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            EgdsCardCarouselItem egdsCardCarouselItem;
            EgdsCardCarouselItem.Card card;
            EgdsImageCard egdsImageCard;
            EgdsImageCard.Image image;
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
                C3049b.m12472S(1544652470, i16, -1, "com.eg.shareduicomponents.product.location.ProductLocationLandmarksCarousel.<anonymous>.<anonymous> (LandmarksContentDialog.kt:174)");
            }
            ProductLocationLandmarksContent.OnEGDSCardCarouselItem onEGDSCardCarouselItem = this.f297892d.get(i14).getOnEGDSCardCarouselItem();
            Image image2 = (onEGDSCardCarouselItem == null || (egdsCardCarouselItem = onEGDSCardCarouselItem.getEgdsCardCarouselItem()) == null || (card = egdsCardCarouselItem.getCard()) == null || (egdsImageCard = card.getEgdsImageCard()) == null || (image = egdsImageCard.getImage()) == null) ? null : image.getImage();
            if (image2 != null) {
                C18399a0.m45666b(new AbstractC62206h.Remote(image2.m120543g(), false, null, false, 14, null), C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), image2.m120541e(), new AbstractC62205g.FillMaxWidth(0.0f, 1, null), EnumC62199a.f247569f, null, EnumC62201c.f247586d, 0, false, null, null, null, C76975c.m241308e(-28422364, true, new C90159a(image2), interfaceC3048a, 54), interfaceC3048a, 1597488, 384, 4000);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m232415a(num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m232388A(List list, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m232414z(list, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m232399k(androidx.compose.p019ui.Modifier r12, @org.jetbrains.annotations.NotNull final pk.ProductLocationLandmarksContent r13, final java.util.List<pk.ProductLocation.Content> r14, final pk.ProductLocationImagesSection r15, final boolean r16, androidx.compose.runtime.InterfaceC3048a r17, final int r18, final int r19) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tm2.C73723n.m232399k(androidx.compose.ui.Modifier, pk.a0, java.util.List, pk.o, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m232400l(Modifier modifier, ProductLocationLandmarksContent productLocationLandmarksContent, List list, ProductLocationImagesSection productLocationImagesSection, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m232399k(modifier, productLocationLandmarksContent, list, productLocationImagesSection, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m232401m(final List<ProductLocationLandmarksContent.Item> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1354792393);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1354792393, i15, -1, "com.eg.shareduicomponents.product.location.ProductLocationLandmarksCarousel (LandmarksContentDialog.kt:164)");
            }
            if (list != null) {
                Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
                interfaceC3048aMo12172C.mo12271u(-37295846);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(list);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: tm2.i
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Integer.valueOf(C73723n.m232402n(list));
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C46541d.m146633a(modifierM7573h, C2275a0.m8532k(0, 0.0f, (Function0) objMo12199O, interfaceC3048aMo12172C, 6, 2), null, false, false, false, false, null, null, null, C76975c.m241308e(1544652470, true, new a(list), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6, 6, 1020);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tm2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73723n.m232403o(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final int m232402n(List list) {
        return list.size();
    }

    /* renamed from: o */
    public static final Unit m232403o(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m232401m(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m232404p(final java.util.List<pk.ProductLocationLandmarksContent.Landmark> r17, final boolean r18, boolean r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tm2.C73723n.m232404p(java.util.List, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m232405q(List list, boolean z14, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m232404p(list, z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m232406r(final ProductLocationImagesSection productLocationImagesSection, final ShoppingProductHeader shoppingProductHeader, final List<String> list, final boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean z16;
        float fM48144E5;
        boolean z17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1048621102);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(productLocationImagesSection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(shoppingProductHeader) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            z16 = z14;
            i15 |= interfaceC3048aMo12172C.mo12274v(z16) ? 2048 : 1024;
        } else {
            z16 = z14;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z17 = z15;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1048621102, i15, -1, "com.eg.shareduicomponents.product.location.ProductLocationLandmarksCommonHeader (LandmarksContentDialog.kt:244)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            if (z15) {
                interfaceC3048aMo12172C.mo12271u(280751442);
                fM48144E5 = C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b);
            } else {
                interfaceC3048aMo12172C.mo12271u(280752274);
                fM48144E5 = C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i16 = i15 >> 3;
            C73753x.m232484f(productLocationImagesSection, C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, fM48144E5, 7, null), z16, z15, interfaceC3048aMo12172C, (i16 & 7168) | (i15 & 14) | (i16 & 896), 0);
            z17 = z15;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "landmarksContentTitle");
            AbstractC52077e.g gVar = AbstractC52077e.g.f208213b;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            C69291v1.m216454a0(modifierM15206a, shoppingProductHeader, gVar, z17 ? companion2.m12806i() : companion2.m12809l(), interfaceC3048aMo12172C, (AbstractC52077e.g.f208222k << 6) | (i15 & 112) | 6, 0);
            m232414z(list, z17, interfaceC3048aMo12172C, ((i15 >> 9) & 112) | ((i15 >> 6) & 14));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final boolean z18 = z17;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tm2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73723n.m232407s(productLocationImagesSection, shoppingProductHeader, list, z14, z18, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m232407s(ProductLocationImagesSection productLocationImagesSection, ShoppingProductHeader shoppingProductHeader, List list, boolean z14, boolean z15, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m232406r(productLocationImagesSection, shoppingProductHeader, list, z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01f5  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m232408t(androidx.compose.p019ui.Modifier r17, final pk.ProductLocationLandmarksContent r18, final pk.ProductLocationImagesSection r19, boolean r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 577
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tm2.C73723n.m232408t(androidx.compose.ui.Modifier, pk.a0, pk.o, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: u */
    public static final Unit m232409u(Modifier modifier, ProductLocationLandmarksContent productLocationLandmarksContent, ProductLocationImagesSection productLocationImagesSection, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m232408t(modifier, productLocationLandmarksContent, productLocationImagesSection, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b1  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m232410v(androidx.compose.p019ui.Modifier r24, final pk.ProductLocationLandmarksContent r25, final java.util.List<pk.ProductLocation.Content> r26, final pk.ProductLocationImagesSection r27, final boolean r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 888
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tm2.C73723n.m232410v(androidx.compose.ui.Modifier, pk.a0, java.util.List, pk.o, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w */
    public static final Unit m232411w(Modifier modifier, ProductLocationLandmarksContent productLocationLandmarksContent, List list, ProductLocationImagesSection productLocationImagesSection, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m232410v(modifier, productLocationLandmarksContent, list, productLocationImagesSection, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m232412x(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m232413y(Modifier modifier, ProductLocationLandmarksContent productLocationLandmarksContent, List list, ProductLocationImagesSection productLocationImagesSection, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m232410v(modifier, productLocationLandmarksContent, list, productLocationImagesSection, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m232414z(final List<String> list, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        float fM48183J4;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(353564440);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(353564440, i15, -1, "com.eg.shareduicomponents.product.location.ProductLocationLandmarksEditorial (LandmarksContentDialog.kt:211)");
            }
            if (list != null) {
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48143E4(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), 0.0f, 1, null), "landmarksContentEditorial");
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
                interfaceC3048aMo12172C.mo12271u(688431830);
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    C18465v0.m46468a((String) it.next(), new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier.Companion companion2 = Modifier.INSTANCE;
                if (z14) {
                    interfaceC3048aMo12172C.mo12271u(688443069);
                    fM48183J4 = C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b);
                } else {
                    interfaceC3048aMo12172C.mo12271u(688443900);
                    fM48183J4 = C18518c.f60317a.m48183J4(interfaceC3048aMo12172C, C18518c.f60318b);
                }
                interfaceC3048aMo12172C.mo12262r();
                C2049t1.m7612a(C2043r1.m7574i(companion2, fM48183J4), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tm2.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73723n.m232388A(list, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
