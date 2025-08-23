package l02;

import androidx.compose.foundation.layout.C2012h;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.flights.shared.FlightsConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import hq1.C32718a;
import java.util.Iterator;
import java.util.List;
import jo.DiscoveryMediaItem;
import ke.Image;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l02.C42580b0;
import md0.EnumC46996bm;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import vq1.C78233p;

/* compiled from: DiscoveryMediaGallery.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0098\u0001\u0010\u0017\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2#\b\u0002\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u000e0\u0011H\u0001¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001a²\u0006\f\u0010\u0019\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "imageModifier", "", "Ljo/n6;", "galleryData", "Lqc3/a;", "defaultAspectRatio", "Lqc3/f;", "imageCorner", "", "singleCardIdentifier", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "Lkotlin/Function0;", "", "onImageError", "onImageLoaded", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "onImageShown", "g", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;Ljava/util/List;Lqc3/a;Lqc3/f;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", ImageElement.JSON_PROPERTY_ASPECT_RATIO, "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l02.b0 */
/* loaded from: classes19.dex */
public final class C42580b0 {

    /* compiled from: DiscoveryMediaGallery.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: l02.b0$a */
    public static final class a implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f169770d;

        /* renamed from: e */
        public final /* synthetic */ String f169771e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Integer, Unit> f169772f;

        /* renamed from: g */
        public final /* synthetic */ List<DiscoveryMediaItem> f169773g;

        /* renamed from: h */
        public final /* synthetic */ EGDSImageRoundCorner f169774h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f169775i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f169776j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53426d3<EnumC62199a> f169777k;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Modifier modifier, String str, Function1<? super Integer, Unit> function1, List<DiscoveryMediaItem> list, EGDSImageRoundCorner eGDSImageRoundCorner, Function0<Unit> function0, Function0<Unit> function02, InterfaceC53426d3<? extends EnumC62199a> interfaceC53426d3) {
            this.f169770d = modifier;
            this.f169771e = str;
            this.f169772f = function1;
            this.f169773g = list;
            this.f169774h = eGDSImageRoundCorner;
            this.f169775i = function0;
            this.f169776j = function02;
            this.f169777k = interfaceC53426d3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m134176h(Function1 function1, int i14) {
            function1.invoke(Integer.valueOf(i14));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m134177g(InterfaceC2021k DiscoveryLoopedGalleryWithImagesPrefetching, final int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            Intrinsics.checkNotNullParameter(DiscoveryLoopedGalleryWithImagesPrefetching, "$this$DiscoveryLoopedGalleryWithImagesPrefetching");
            if ((i15 & 48) == 0) {
                i16 = i15 | (interfaceC3048a.mo12283y(i14) ? 32 : 16);
            } else {
                i16 = i15;
            }
            if ((i16 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1305791244, i16, -1, "com.eg.shareduicomponents.discovery.mediaItem.DiscoveryMediaGallery.<anonymous> (DiscoveryMediaGallery.kt:67)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(this.f169770d, 0.0f, 1, null);
            String str = this.f169771e + FlightsConstants.MINUS_OPERATOR + i14;
            interfaceC3048a.mo12271u(-136328069);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f169772f) | ((i16 & 112) == 32);
            final Function1<Integer, Unit> function1 = this.f169772f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: l02.a0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C42580b0.a.m134176h(function1, i14);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM245735z = C78233p.m245735z(modifierM7573h, str, null, false, false, false, null, (Function0) objMo12199O, 62, null);
            C42598k0.m134206r(this.f169773g.get(i14), C42580b0.m134171l(this.f169777k), this.f169771e + "_" + i14, modifierM245735z, null, this.f169774h, this.f169775i, this.f169776j, false, interfaceC3048a, 0, 272);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m134177g(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:173:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0126  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m134166g(androidx.compose.p019ui.Modifier r24, androidx.compose.p019ui.Modifier r25, @org.jetbrains.annotations.NotNull final java.util.List<jo.DiscoveryMediaItem> r26, @org.jetbrains.annotations.NotNull final qc3.EnumC62199a r27, qc3.EGDSImageRoundCorner r28, @org.jetbrains.annotations.NotNull final java.lang.String r29, final java.lang.String r30, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r32, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 768
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l02.C42580b0.m134166g(androidx.compose.ui.Modifier, androidx.compose.ui.Modifier, java.util.List, qc3.a, qc3.f, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m134167h(int i14) {
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final String m134168i(List list, int i14) {
        DiscoveryMediaItem.Media media;
        DiscoveryMediaItem.OnImage onImage;
        Image image;
        DiscoveryMediaItem discoveryMediaItem = (DiscoveryMediaItem) CollectionsKt.m123365x0(list, i14);
        if (discoveryMediaItem == null || (media = discoveryMediaItem.getMedia()) == null || (onImage = media.getOnImage()) == null || (image = onImage.getImage()) == null) {
            return null;
        }
        return image.m120543g();
    }

    /* renamed from: j */
    public static final Unit m134169j(Modifier modifier, Modifier modifier2, List list, EnumC62199a enumC62199a, EGDSImageRoundCorner eGDSImageRoundCorner, String str, String str2, Function0 function0, Function0 function02, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m134166g(modifier, modifier2, list, enumC62199a, eGDSImageRoundCorner, str, str2, function0, function02, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final EnumC62199a m134170k(List list, EnumC62199a enumC62199a) {
        EnumC46996bm enumC46996bmM120540d;
        EnumC62199a enumC62199aM96930d;
        DiscoveryMediaItem.OnImage onImage;
        Image image;
        Iterator it = list.iterator();
        do {
            enumC46996bmM120540d = null;
            if (!it.hasNext()) {
                break;
            }
            DiscoveryMediaItem.Media media = ((DiscoveryMediaItem) it.next()).getMedia();
            if (media != null && (onImage = media.getOnImage()) != null && (image = onImage.getImage()) != null) {
                enumC46996bmM120540d = image.m120540d();
            }
        } while (enumC46996bmM120540d == null);
        return (enumC46996bmM120540d == null || (enumC62199aM96930d = C32718a.m96930d(enumC46996bmM120540d, enumC62199a)) == null) ? enumC62199a : enumC62199aM96930d;
    }

    /* renamed from: l */
    public static final EnumC62199a m134171l(InterfaceC53426d3<? extends EnumC62199a> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: m */
    public static final Unit m134172m(String str, List list, InterfaceC77038w clearAndSetSemantics) {
        DiscoveryMediaItem.Media media;
        DiscoveryMediaItem.OnImage onImage;
        Image image;
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        if (str == null) {
            DiscoveryMediaItem discoveryMediaItem = (DiscoveryMediaItem) CollectionsKt.firstOrNull(list);
            str = (discoveryMediaItem == null || (media = discoveryMediaItem.getMedia()) == null || (onImage = media.getOnImage()) == null || (image = onImage.getImage()) == null) ? null : image.m120541e();
        }
        if (str != null) {
            C77035t.m241632d0(clearAndSetSemantics, str);
        }
        C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241448d());
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Modifier m134173n(InterfaceC53426d3 interfaceC53426d3, Modifier conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return C2012h.m7454a(conditional, m134171l(interfaceC53426d3).getValue(), true);
    }
}
