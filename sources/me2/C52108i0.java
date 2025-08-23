package me2;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.analytics.clickstream.ClickstreamConstants;
import db3.C21571b;
import eb3.C24469a;
import java.util.ArrayList;
import java.util.List;
import kotlin.C20520z;
import kotlin.C53512x1;
import kotlin.FullScreenDialogData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me2.C52108i0;
import ne2.C54989a;
import nq1.ImageCarouselData;
import oe2.PropertyImage;
import of2.AbstractC57466a;
import p658v0.C76975c;
import pz2.InterfaceC61717d;
import sc2.C68226j0;
import tc2.C72095a;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import yc2.C85215h;
import zc2.AbstractC87103a;

/* compiled from: QuickPreviewGallery.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001ae\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\b\b\u0002\u0010\f\u001a\u00020\u00042\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0001¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "propertyId", "", "searchResultIndex", "Luz2/d;", "", "Loe2/a;", "imageListResult", "Loe2/b;", "videoResult", "footerHeight", "Lkotlin/Function0;", "", "onVideoSurfaceClick", "d", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;ILuz2/d;Luz2/d;ILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: me2.i0 */
/* loaded from: classes19.dex */
public final class C52108i0 {

    /* compiled from: QuickPreviewGallery.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: me2.i0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f208480d;

        public a(float f14) {
            this.f208480d = f14;
        }

        /* renamed from: a */
        public final void m163812a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1231006858, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.quickpreview.QuickPreviewGallery.<anonymous>.<anonymous> (QuickPreviewGallery.kt:80)");
            }
            C2049t1.m7612a(C2043r1.m7574i(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), this.f208480d), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m163812a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QuickPreviewGallery.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: me2.i0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC61717d f208481d;

        /* renamed from: e */
        public final /* synthetic */ List<ImageCarouselData> f208482e;

        /* renamed from: f */
        public final /* synthetic */ int f208483f;

        /* renamed from: g */
        public final /* synthetic */ C20520z f208484g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f208485h;

        /* compiled from: QuickPreviewGallery.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: me2.i0$b$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC61717d f208486d;

            /* renamed from: e */
            public final /* synthetic */ List<ImageCarouselData> f208487e;

            /* renamed from: f */
            public final /* synthetic */ int f208488f;

            /* renamed from: g */
            public final /* synthetic */ C20520z f208489g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC74590v f208490h;

            public a(InterfaceC61717d interfaceC61717d, List<ImageCarouselData> list, int i14, C20520z c20520z, InterfaceC74590v interfaceC74590v) {
                this.f208486d = interfaceC61717d;
                this.f208487e = list;
                this.f208488f = i14;
                this.f208489g = c20520z;
                this.f208490h = interfaceC74590v;
            }

            /* renamed from: k */
            public static final Unit m163817k(C20520z c20520z, int i14) {
                c20520z.m59847g();
                return Unit.f159932a;
            }

            /* renamed from: m */
            public static final Unit m163818m(AbstractC57466a action) {
                Intrinsics.checkNotNullParameter(action, "action");
                return Unit.f159932a;
            }

            /* renamed from: n */
            public static final Unit m163819n(int i14, InterfaceC74590v interfaceC74590v, C20520z c20520z, AbstractC87103a event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (!(event instanceof AbstractC87103a.FullscreenPageChange)) {
                    if (event instanceof AbstractC87103a.ImageDoubleTap) {
                        C72095a.f289039a.m224951b(i14).m224968d(interfaceC74590v);
                    } else if (event instanceof AbstractC87103a.ImagePinch) {
                        C72095a.f289039a.m224960k(i14).m224968d(interfaceC74590v);
                    } else if (event instanceof AbstractC87103a.a) {
                        c20520z.m59847g();
                    }
                }
                return Unit.f159932a;
            }

            /* renamed from: i */
            public final void m163820i(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(47361681, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.quickpreview.QuickPreviewGallery.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (QuickPreviewGallery.kt:104)");
                }
                if (this.f208486d.isControl()) {
                    interfaceC3048a.mo12271u(526810677);
                    Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "QuickPreviewFullScreenGallery");
                    List<ImageCarouselData> list = this.f208487e;
                    int i15 = this.f208488f;
                    interfaceC3048a.mo12271u(294101895);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f208489g);
                    final C20520z c20520z = this.f208489g;
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: me2.j0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C52108i0.b.a.m163817k(c20520z, ((Integer) obj).intValue());
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    Function1 function1 = (Function1) objMo12199O;
                    interfaceC3048a.mo12262r();
                    interfaceC3048a.mo12271u(294104574);
                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                    if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: me2.k0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C52108i0.b.a.m163818m((AbstractC57466a) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O2);
                    }
                    interfaceC3048a.mo12262r();
                    C68226j0.m214068z(modifierM15206a, null, null, list, i15, true, false, null, null, function1, null, null, (Function1) objMo12199O2, interfaceC3048a, 196614, 384, 3526);
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(527536263);
                    Modifier modifierM15206a2 = C3519q2.m15206a(Modifier.INSTANCE, "QuickPreviewDynamicImageFullScreenGallery");
                    List<ImageCarouselData> list2 = this.f208487e;
                    int i16 = this.f208488f;
                    interfaceC3048a.mo12271u(294124601);
                    boolean zMo12283y = interfaceC3048a.mo12283y(this.f208488f) | interfaceC3048a.mo12203Q(this.f208490h) | interfaceC3048a.mo12203Q(this.f208489g);
                    final int i17 = this.f208488f;
                    final InterfaceC74590v interfaceC74590v = this.f208490h;
                    final C20520z c20520z2 = this.f208489g;
                    Object objMo12199O3 = interfaceC3048a.mo12199O();
                    if (zMo12283y || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new Function1() { // from class: me2.l0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C52108i0.b.a.m163819n(i17, interfaceC74590v, c20520z2, (AbstractC87103a) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O3);
                    }
                    interfaceC3048a.mo12262r();
                    C85215h.m267842e(list2, modifierM15206a2, i16, false, false, false, null, null, null, null, (Function1) objMo12199O3, null, interfaceC3048a, 48, 0, 3064);
                    interfaceC3048a.mo12262r();
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                m163820i(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public b(InterfaceC61717d interfaceC61717d, List<ImageCarouselData> list, int i14, C20520z c20520z, InterfaceC74590v interfaceC74590v) {
            this.f208481d = interfaceC61717d;
            this.f208482e = list;
            this.f208483f = i14;
            this.f208484g = c20520z;
            this.f208485h = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m163813a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-475611368, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.quickpreview.QuickPreviewGallery.<anonymous>.<anonymous>.<anonymous>.<anonymous> (QuickPreviewGallery.kt:103)");
            }
            C24469a.m72288b(C21571b.m63344a(interfaceC3048a, 0), null, false, C76975c.m241308e(47361681, true, new a(this.f208481d, this.f208482e, this.f208483f, this.f208484g, this.f208485h), interfaceC3048a, 54), interfaceC3048a, 3072, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m163813a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0112  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m163808d(androidx.compose.p019ui.Modifier r26, @org.jetbrains.annotations.NotNull final java.lang.String r27, final int r28, @org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<? extends java.util.List<oe2.PropertyImage>> r29, @org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<oe2.PropertyVideo> r30, int r31, kotlin.jvm.functions.Function0<kotlin.Unit> r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 854
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: me2.C52108i0.m163808d(androidx.compose.ui.Modifier, java.lang.String, int, uz2.d, uz2.d, int, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m163809e() {
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m163810f(InterfaceC74590v interfaceC74590v, String str, AbstractC76863d abstractC76863d, C20520z c20520z, InterfaceC61717d interfaceC61717d, int i14) {
        List listM123527n;
        InterfaceC74590v.a.m234668b(interfaceC74590v, C54989a.f217533a.m171148a(i14, str, ClickstreamConstants.SEARCH_RESULTS_PAGE), null, 2, null);
        List list = (List) abstractC76863d.mo240752a();
        if (list != null) {
            List<PropertyImage> list2 = list;
            listM123527n = new ArrayList(C41064g.m123540y(list2, 10));
            for (PropertyImage propertyImage : list2) {
                listM123527n.add(new ImageCarouselData(propertyImage.getUrl(), propertyImage.getContentDescription(), null, null, null, null, null, null, null, null, 1020, null));
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        c20520z.m59848h(new FullScreenDialogData(null, null, null, null, null, null, C76975c.m241306c(-475611368, true, new b(interfaceC61717d, listM123527n, i14, c20520z, interfaceC74590v)), 0, null, 439, null));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m163811g(Modifier modifier, String str, int i14, AbstractC76863d abstractC76863d, AbstractC76863d abstractC76863d2, int i15, Function0 function0, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m163808d(modifier, str, i14, abstractC76863d, abstractC76863d2, i15, function0, interfaceC3048a, C53512x1.m167679a(i16 | 1), i17);
        return Unit.f159932a;
    }
}
