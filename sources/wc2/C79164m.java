package wc2;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nq1.ImageCarouselData;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p396l2.C42769r;
import p658v0.C76975c;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import uq1.C76216b0;
import uq1.C76224j;
import uq1.EnumC76225k;
import wc2.C79164m;
import zc2.AbstractC87103a;

/* compiled from: UniversalImage.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0082\u0002\u0010$\u001a\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00102\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u001b\b\u0002\u0010\u001c\u001a\u0015\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0019¢\u0006\u0002\b\u001b2\u001b\b\u0002\u0010\u001e\u001a\u0015\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0019¢\u0006\u0002\b\u001b2#\b\u0002\u0010#\u001a\u001d\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\u00160\u0019H\u0007¢\u0006\u0004\b$\u0010%\u001a\u009e\u0001\u0010'\u001a\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u00102\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152!\u0010#\u001a\u001d\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\u00160\u0019H\u0003¢\u0006\u0004\b'\u0010(\u001as\u0010)\u001a\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0003¢\u0006\u0004\b)\u0010*\u001a'\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020-\"\u0004\b\u0000\u0010+2\u0006\u0010,\u001a\u00028\u0000¢\u0006\u0004\b.\u0010/¨\u00062²\u0006\u000e\u0010&\u001a\u00020\u00108\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00100\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00101\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lqc3/h;", "type", "", "description", "Landroidx/compose/ui/Modifier;", "modifier", "Lqc3/g;", "size", "Lqc3/a;", ImageElement.JSON_PROPERTY_ASPECT_RATIO, "Lqc3/f;", "imageCorner", "Lqc3/c;", "contentMode", "", "crossFadeDuration", "", "shouldCache", "showFooter", "showOverlay", "zoomable", "Lkotlin/Function0;", "", "onImageLoadSuccess", "onImageLoadError", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/k;", "Lkotlin/ExtensionFunctionType;", "overlay", "Landroidx/compose/foundation/layout/q;", "footer", "Lzc2/a;", "Lkotlin/ParameterName;", "name", "event", "onEvent", "n", "(Lqc3/h;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lqc3/g;Lqc3/a;Lqc3/f;Lqc3/c;IZZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "zoomedIn", "w", "(Lqc3/h;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lqc3/g;Lqc3/a;Lqc3/f;Lqc3/c;IZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "l", "(Lqc3/h;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lqc3/g;Lqc3/a;Lqc3/f;Lqc3/c;IZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Image", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Lkotlin/Pair;", "I", "(Ljava/lang/Object;)Lkotlin/Pair;", "containerYPosition", "imageYPosition", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wc2.m */
/* loaded from: classes19.dex */
public final class C79164m {

    /* compiled from: UniversalImage.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wc2.m$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC62206h f326090d;

        /* renamed from: e */
        public final /* synthetic */ String f326091e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC62205g f326092f;

        /* renamed from: g */
        public final /* synthetic */ EnumC62199a f326093g;

        /* renamed from: h */
        public final /* synthetic */ EGDSImageRoundCorner f326094h;

        /* renamed from: i */
        public final /* synthetic */ EnumC62201c f326095i;

        /* renamed from: j */
        public final /* synthetic */ int f326096j;

        /* renamed from: k */
        public final /* synthetic */ boolean f326097k;

        /* renamed from: l */
        public final /* synthetic */ Function0<Unit> f326098l;

        /* renamed from: m */
        public final /* synthetic */ Function0<Unit> f326099m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC53449i1<Integer> f326100n;

        public a(AbstractC62206h abstractC62206h, String str, AbstractC62205g abstractC62205g, EnumC62199a enumC62199a, EGDSImageRoundCorner eGDSImageRoundCorner, EnumC62201c enumC62201c, int i14, boolean z14, Function0<Unit> function0, Function0<Unit> function02, InterfaceC53449i1<Integer> interfaceC53449i1) {
            this.f326090d = abstractC62206h;
            this.f326091e = str;
            this.f326092f = abstractC62205g;
            this.f326093g = enumC62199a;
            this.f326094h = eGDSImageRoundCorner;
            this.f326095i = enumC62201c;
            this.f326096j = i14;
            this.f326097k = z14;
            this.f326098l = function0;
            this.f326099m = function02;
            this.f326100n = interfaceC53449i1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m249566h(InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w coordinates) {
            Intrinsics.checkNotNullParameter(coordinates, "coordinates");
            if (C79164m.m249564z(interfaceC53449i1) == 0) {
                C79164m.m249530A(interfaceC53449i1, C42769r.m134845f(coordinates.mo14052b()) / 2);
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m249567g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1036687184, i14, -1, "com.eg.shareduicomponents.lodging.gallery.universal.ui.component.item.ZoomableImage.<anonymous> (UniversalImage.kt:186)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(1491750104);
            final InterfaceC53449i1<Integer> interfaceC53449i1 = this.f326100n;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: wc2.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C79164m.a.m249566h(interfaceC53449i1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C79164m.m249550l(this.f326090d, C3343t0.m14150a(companion, (Function1) objMo12199O), this.f326091e, this.f326092f, this.f326093g, this.f326094h, this.f326095i, this.f326096j, this.f326097k, this.f326098l, this.f326099m, interfaceC3048a, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m249567g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m249530A(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: B */
    public static final Unit m249531B(InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        if (m249562x(interfaceC53449i1) == 0) {
            m249563y(interfaceC53449i1, C42769r.m134845f(coordinates.mo14052b()) / 2);
        }
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final boolean m249532C(boolean z14, Function1 function1, float f14, C21061g c21061g, float f15) {
        double d14 = f14;
        if (d14 > 1.0d && !z14) {
            function1.invoke(new AbstractC87103a.ImagePinch(true));
        } else if (d14 <= 1.0d && z14) {
            function1.invoke(new AbstractC87103a.ImagePinch(false));
        }
        return f14 > 1.0f;
    }

    /* renamed from: D */
    public static final float m249533D(Function1 function1, EnumC76225k zoomLevel) {
        Intrinsics.checkNotNullParameter(zoomLevel, "zoomLevel");
        function1.invoke(new AbstractC87103a.ImageDoubleTap(zoomLevel != EnumC76225k.f309179d));
        return C76216b0.m238743j().invoke(zoomLevel).floatValue();
    }

    /* renamed from: E */
    public static final Unit m249534E(AbstractC62206h abstractC62206h, Modifier modifier, String str, AbstractC62205g abstractC62205g, EnumC62199a enumC62199a, EGDSImageRoundCorner eGDSImageRoundCorner, EnumC62201c enumC62201c, int i14, boolean z14, boolean z15, Function0 function0, Function0 function02, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m249561w(abstractC62206h, modifier, str, abstractC62205g, enumC62199a, eGDSImageRoundCorner, enumC62201c, i14, z14, z15, function0, function02, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16));
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: I */
    public static final <Image> Pair<String, String> m249538I(Image image) {
        if (!(image instanceof ImageCarouselData)) {
            return new Pair<>("", "");
        }
        ImageCarouselData imageCarouselData = (ImageCarouselData) image;
        String url = imageCarouselData.getUrl();
        if (url == null) {
            url = "";
        }
        String description = imageCarouselData.getDescription();
        return new Pair<>(url, description != null ? description : "");
    }

    /* renamed from: l */
    public static final void m249550l(final AbstractC62206h abstractC62206h, final Modifier modifier, final String str, final AbstractC62205g abstractC62205g, final EnumC62199a enumC62199a, final EGDSImageRoundCorner eGDSImageRoundCorner, final EnumC62201c enumC62201c, final int i14, final boolean z14, final Function0<Unit> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i15, final int i16) {
        int i17;
        AbstractC62205g abstractC62205g2;
        EnumC62199a enumC62199a2;
        EGDSImageRoundCorner eGDSImageRoundCorner2;
        EnumC62201c enumC62201c2;
        int i18;
        boolean z15;
        Function0<Unit> function03;
        int i19;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-722934082);
        if ((i15 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12268t(abstractC62206h) ? 4 : 2) | i15;
        } else {
            i17 = i15;
        }
        if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            abstractC62205g2 = abstractC62205g;
            i17 |= interfaceC3048aMo12172C.mo12268t(abstractC62205g2) ? 2048 : 1024;
        } else {
            abstractC62205g2 = abstractC62205g;
        }
        if ((i15 & 24576) == 0) {
            enumC62199a2 = enumC62199a;
            i17 |= interfaceC3048aMo12172C.mo12268t(enumC62199a2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            enumC62199a2 = enumC62199a;
        }
        if ((196608 & i15) == 0) {
            eGDSImageRoundCorner2 = eGDSImageRoundCorner;
            i17 |= interfaceC3048aMo12172C.mo12268t(eGDSImageRoundCorner2) ? 131072 : 65536;
        } else {
            eGDSImageRoundCorner2 = eGDSImageRoundCorner;
        }
        if ((1572864 & i15) == 0) {
            enumC62201c2 = enumC62201c;
            i17 |= interfaceC3048aMo12172C.mo12268t(enumC62201c2) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        } else {
            enumC62201c2 = enumC62201c;
        }
        if ((12582912 & i15) == 0) {
            i18 = i14;
            i17 |= interfaceC3048aMo12172C.mo12283y(i18) ? 8388608 : 4194304;
        } else {
            i18 = i14;
        }
        if ((100663296 & i15) == 0) {
            z15 = z14;
            i17 |= interfaceC3048aMo12172C.mo12274v(z15) ? 67108864 : 33554432;
        } else {
            z15 = z14;
        }
        if ((805306368 & i15) == 0) {
            function03 = function0;
            i17 |= interfaceC3048aMo12172C.mo12203Q(function03) ? 536870912 : 268435456;
        } else {
            function03 = function0;
        }
        if ((i16 & 6) == 0) {
            i19 = i16 | (interfaceC3048aMo12172C.mo12203Q(function02) ? 4 : 2);
        } else {
            i19 = i16;
        }
        if ((i17 & 306783379) == 306783378 && (i19 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-722934082, i17, i19, "com.eg.shareduicomponents.lodging.gallery.universal.ui.component.item.Image (UniversalImage.kt:221)");
            }
            int i24 = i17;
            C18399a0.m45666b(abstractC62206h, C2043r1.m7561E(Modifier.INSTANCE, null, false, 3, null).then(modifier), str, abstractC62205g2, enumC62199a2, eGDSImageRoundCorner2, enumC62201c2, i18, z15, null, function03, function02, null, interfaceC3048aMo12172C, i24 & 268435342, ((i24 >> 27) & 14) | ((i19 << 3) & 112), 4608);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wc2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79164m.m249551m(abstractC62206h, modifier, str, abstractC62205g, enumC62199a, eGDSImageRoundCorner, enumC62201c, i14, z14, function0, function02, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m249551m(AbstractC62206h abstractC62206h, Modifier modifier, String str, AbstractC62205g abstractC62205g, EnumC62199a enumC62199a, EGDSImageRoundCorner eGDSImageRoundCorner, EnumC62201c enumC62201c, int i14, boolean z14, Function0 function0, Function0 function02, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m249550l(abstractC62206h, modifier, str, abstractC62205g, enumC62199a, eGDSImageRoundCorner, enumC62201c, i14, z14, function0, function02, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0216 A[PHI: r24
  0x0216: PHI (r24v9 int) = (r24v0 int), (r24v3 int), (r24v4 int) binds: [B:175:0x0214, B:183:0x022a, B:182:0x0227] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0505  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x05b3  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x06ba  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x06d7  */
    /* JADX WARN: Removed duplicated region for block: B:333:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0120  */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.List, kotlin.jvm.internal.DefaultConstructorMarker, qc3.e] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m249552n(@org.jetbrains.annotations.NotNull final qc3.AbstractC62206h r36, @org.jetbrains.annotations.NotNull final java.lang.String r37, androidx.compose.p019ui.Modifier r38, qc3.AbstractC62205g r39, qc3.EnumC62199a r40, qc3.EGDSImageRoundCorner r41, qc3.EnumC62201c r42, int r43, boolean r44, boolean r45, boolean r46, boolean r47, kotlin.jvm.functions.Function0<kotlin.Unit> r48, kotlin.jvm.functions.Function0<kotlin.Unit> r49, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2021k, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r50, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2039q, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r51, kotlin.jvm.functions.Function1<? super zc2.AbstractC87103a, kotlin.Unit> r52, androidx.compose.runtime.InterfaceC3048a r53, final int r54, final int r55, final int r56) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1775
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wc2.C79164m.m249552n(qc3.h, java.lang.String, androidx.compose.ui.Modifier, qc3.g, qc3.a, qc3.f, qc3.c, int, boolean, boolean, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: o */
    public static final Unit m249553o() {
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m249554p(Function1 function1, InterfaceC53449i1 interfaceC53449i1) {
        function1.invoke(new AbstractC87103a.ImageTap(m249559u(interfaceC53449i1)));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m249555q(Function1 function1, InterfaceC53449i1 interfaceC53449i1, AbstractC87103a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof AbstractC87103a.ImageDoubleTap) {
            m249560v(interfaceC53449i1, ((AbstractC87103a.ImageDoubleTap) event).getZoomedIn());
            function1.invoke(event);
        } else if (event instanceof AbstractC87103a.ImagePinch) {
            m249560v(interfaceC53449i1, ((AbstractC87103a.ImagePinch) event).getZoomedIn());
            function1.invoke(event);
        } else {
            function1.invoke(event);
        }
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m249556r(AbstractC62206h abstractC62206h, String str, Modifier modifier, AbstractC62205g abstractC62205g, EnumC62199a enumC62199a, EGDSImageRoundCorner eGDSImageRoundCorner, EnumC62201c enumC62201c, int i14, boolean z14, boolean z15, boolean z16, boolean z17, Function0 function0, Function0 function02, Function3 function3, Function3 function32, Function1 function1, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) throws Resources.NotFoundException {
        m249552n(abstractC62206h, str, modifier, abstractC62205g, enumC62199a, eGDSImageRoundCorner, enumC62201c, i14, z14, z15, z16, z17, function0, function02, function3, function32, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m249557s() {
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m249558t(AbstractC87103a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final boolean m249559u(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: v */
    public static final void m249560v(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: w */
    public static final void m249561w(final AbstractC62206h abstractC62206h, final Modifier modifier, final String str, final AbstractC62205g abstractC62205g, final EnumC62199a enumC62199a, final EGDSImageRoundCorner eGDSImageRoundCorner, final EnumC62201c enumC62201c, final int i14, final boolean z14, final boolean z15, final Function0<Unit> function0, final Function0<Unit> function02, final Function1<? super AbstractC87103a, Unit> function1, InterfaceC3048a interfaceC3048a, final int i15, final int i16) {
        int i17;
        String str2;
        AbstractC62205g abstractC62205g2;
        EnumC62199a enumC62199a2;
        int i18;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1461262324);
        if ((i15 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12268t(abstractC62206h) ? 4 : 2) | i15;
        } else {
            i17 = i15;
        }
        if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            str2 = str;
            i17 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        } else {
            str2 = str;
        }
        if ((i15 & 3072) == 0) {
            abstractC62205g2 = abstractC62205g;
            i17 |= interfaceC3048aMo12172C.mo12268t(abstractC62205g2) ? 2048 : 1024;
        } else {
            abstractC62205g2 = abstractC62205g;
        }
        if ((i15 & 24576) == 0) {
            enumC62199a2 = enumC62199a;
            i17 |= interfaceC3048aMo12172C.mo12268t(enumC62199a2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            enumC62199a2 = enumC62199a;
        }
        if ((i15 & 196608) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(eGDSImageRoundCorner) ? 131072 : 65536;
        }
        if ((i15 & 1572864) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(enumC62201c) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((i15 & 12582912) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i14) ? 8388608 : 4194304;
        }
        if ((i15 & 100663296) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12274v(z14) ? 67108864 : 33554432;
        }
        if ((i15 & 805306368) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12274v(z15) ? 536870912 : 268435456;
        }
        if ((i16 & 6) == 0) {
            i18 = i16 | (interfaceC3048aMo12172C.mo12203Q(function0) ? 4 : 2);
        } else {
            i18 = i16;
        }
        if ((i16 & 48) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 32 : 16;
        }
        if ((i16 & 384) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        int i19 = i18;
        if ((i17 & 306783379) == 306783378 && (i19 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1461262324, i17, i19, "com.eg.shareduicomponents.lodging.gallery.universal.ui.component.item.ZoomableImage (UniversalImage.kt:159)");
            }
            interfaceC3048aMo12172C.mo12271u(2010341387);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(2010343211);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7561E = C2043r1.m7561E(modifier, null, false, 3, null);
            interfaceC3048aMo12172C.mo12271u(2010347921);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: wc2.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C79164m.m249531B(interfaceC53449i1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierThen = C3343t0.m14150a(modifierM7561E, (Function1) objMo12199O3).then(modifier);
            interfaceC3048aMo12172C.mo12271u(2010363926);
            int i24 = i19 & 896;
            boolean z16 = ((1879048192 & i17) == 536870912) | (i24 == 256);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function3() { // from class: wc2.j
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return Boolean.valueOf(C79164m.m249532C(z15, function1, ((Float) obj).floatValue(), (C21061g) obj2, ((Float) obj3).floatValue()));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            Function3 function3 = (Function3) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(2010355653);
            boolean z17 = i24 == 256;
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (z17 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: wc2.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Float.valueOf(C79164m.m249533D(function1, (EnumC76225k) obj));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C76224j.m238775e(modifierThen, false, 0.0f, 0.0f, 6.0f, false, false, false, false, false, false, function3, (Function1) objMo12199O5, C76975c.m241308e(-1036687184, true, new a(abstractC62206h, str2, abstractC62205g2, enumC62199a2, eGDSImageRoundCorner, enumC62201c, i14, z14, function0, function02, interfaceC53449i12), interfaceC3048aMo12172C, 54), interfaceC3048a2, 24576, 3072, 2030);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wc2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79164m.m249534E(abstractC62206h, modifier, str, abstractC62205g, enumC62199a, eGDSImageRoundCorner, enumC62201c, i14, z14, z15, function0, function02, function1, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final int m249562x(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: y */
    public static final void m249563y(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: z */
    public static final int m249564z(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }
}
