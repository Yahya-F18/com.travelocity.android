package ly1;

import android.content.res.Configuration;
import androidx.compose.foundation.text.C2376e;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3082j;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.graphics.Shadow;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3518q1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18519d;
import com.expediagroup.egds.tokens.C18521f;
import com.expediagroup.egds.tokens.C18524i;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import db3.C21573d;
import java.util.Iterator;
import kotlin.AbstractC7402n;
import kotlin.C53480p1;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C7423y;
import kotlin.C7424z;
import kotlin.FontWeight;
import kotlin.InterfaceC53429e1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import na3.AbstractC53901a;
import na3.CarouselFreeScrollPeekStyle;
import na3.CarouselFreeScrollVisibleItemStyle;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationRecommendationImageAttribution;
import p197e2.LocaleList;
import p226f1.AbstractC26245g;
import p226f1.InterfaceC26241c;
import p307i2.C33510a;
import p307i2.C33519j;
import p307i2.C33520k;
import p307i2.C33528s;
import p307i2.LineHeightStyle;
import p307i2.TextGeometricTransform;
import p307i2.TextIndent;
import p396l2.C42759h;
import p396l2.C42774w;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import p724x1.PlatformTextStyle;
import p724x1.SpanStyle;
import p724x1.TextLayoutResult;
import p724x1.TextStyle;

/* compiled from: DestinationRecommendationImageAttribution.kt */
@Metadata(m122959d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\r\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u000f\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u000f\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u000f\u0010 \u001a\u00020\u0014H\u0001¢\u0006\u0004\b \u0010!\u001a\u000f\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b#\u0010!\u001a\u000f\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b%\u0010&\u001a?\u00103\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0007¢\u0006\u0004\b3\u00104\u001a\u000f\u00106\u001a\u000205H\u0001¢\u0006\u0004\b6\u00107¨\u0006:²\u0006\u000e\u00108\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00109\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ldn/r3;", "imageAttribution", "Landroidx/compose/ui/graphics/Color;", "color", "Lly1/m0;", "linkClickListener", "", "k", "(Ldn/r3;JLly1/m0;Landroidx/compose/runtime/a;I)V", "Lx1/v0;", HeadingElement.JSON_PROPERTY_TEXT_STYLE, "n", "(Ldn/r3;Lx1/v0;Landroidx/compose/runtime/a;I)V", "y", "(Ldn/r3;Lx1/v0;Lly1/m0;Landroidx/compose/runtime/a;I)V", "", "K", "(Ldn/r3;)Z", "I", "(JLandroidx/compose/runtime/a;I)Lx1/v0;", "", "startY", "endY", "Landroidx/compose/ui/graphics/b0;", "G", "(FF)Landroidx/compose/ui/graphics/b0;", "Lna3/d;", "D", "()Lna3/d;", "Lna3/c;", "H", "(Landroidx/compose/runtime/a;I)Lna3/c;", "E", "(Landroidx/compose/runtime/a;I)F", "Ll2/h;", "F", "Lmd3/a;", "J", "(Landroidx/compose/runtime/a;I)Lmd3/a;", "Landroidx/compose/ui/Modifier;", "modifier", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lly1/g0;", "fontSizeRange", "Lc2/d0;", "fontWeight", "Li2/j;", "textAlign", "Li2/t;", HeadingElement.JSON_PROPERTY_OVERFLOW, "q", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lly1/g0;Lc2/d0;IILandroidx/compose/runtime/a;I)V", "Lna3/a$a;", "C", "(Landroidx/compose/runtime/a;I)Lna3/a$a;", OTUXParamsKeys.OT_UX_FONT_SIZE, "readyToDraw", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ly1.n */
/* loaded from: classes18.dex */
public final class C45645n {
    /* renamed from: A */
    public static final Unit m143813A(DestinationRecommendationImageAttribution destinationRecommendationImageAttribution, TextStyle textStyle, InterfaceC45644m0 interfaceC45644m0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m143848y(destinationRecommendationImageAttribution, textStyle, interfaceC45644m0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m143814B(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: C */
    public static final AbstractC53901a.a m143815C(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-265112382);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-265112382, i14, -1, "com.eg.shareduicomponents.destination.common.getInnerPaddingStyleNewEntryPoint (DestinationRecommendationImageAttribution.kt:269)");
        }
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        AbstractC53901a.a aVar = new AbstractC53901a.a(c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48247R4(interfaceC3048a, i15), null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return aVar;
    }

    @NotNull
    /* renamed from: D */
    public static final CarouselFreeScrollVisibleItemStyle m143816D() {
        return new CarouselFreeScrollVisibleItemStyle(2, 3, 3);
    }

    /* renamed from: E */
    public static final float m143817E(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1750660197);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1750660197, i14, -1, "com.eg.shareduicomponents.destination.common.getNewEntrypointImageBackgroundScale (DestinationRecommendationImageAttribution.kt:168)");
        }
        int i15 = ((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp;
        float f14 = i15 < 600 ? 1.1f : i15 < 800 ? 1.2f : i15 < 900 ? 1.6f : 1.8f;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return f14;
    }

    /* renamed from: F */
    public static final float m143818F(InterfaceC3048a interfaceC3048a, int i14) {
        float fM134762p;
        interfaceC3048a.mo12271u(-1868583776);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1868583776, i14, -1, "com.eg.shareduicomponents.destination.common.getNewEntrypointImageCardHeight (DestinationRecommendationImageAttribution.kt:179)");
        }
        int i15 = ((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp;
        if (i15 < 400) {
            interfaceC3048a.mo12271u(-1764658223);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            fM134762p = C42759h.m134762p(c18518c.m48127C4(interfaceC3048a, i16) + c18518c.m48247R4(interfaceC3048a, i16));
            interfaceC3048a.mo12262r();
        } else if (i15 < 600) {
            interfaceC3048a.mo12271u(-1764655919);
            C18518c c18518c2 = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            fM134762p = C42759h.m134762p(c18518c2.m48151F4(interfaceC3048a, i17) + c18518c2.m48215N4(interfaceC3048a, i17));
            interfaceC3048a.mo12262r();
        } else if (i15 < 800) {
            interfaceC3048a.mo12271u(-1764653614);
            C18518c c18518c3 = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            fM134762p = C42759h.m134762p(c18518c3.m48207M4(interfaceC3048a, i18) + c18518c3.m48412m4(interfaceC3048a, i18));
            interfaceC3048a.mo12262r();
        } else if (i15 < 900) {
            interfaceC3048a.mo12271u(-1764651278);
            C18518c c18518c4 = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            fM134762p = C42759h.m134762p(c18518c4.m48207M4(interfaceC3048a, i19) + c18518c4.m48412m4(interfaceC3048a, i19));
            interfaceC3048a.mo12262r();
        } else if (i15 < 1000) {
            interfaceC3048a.mo12271u(-1764648910);
            C18518c c18518c5 = C18518c.f60317a;
            int i24 = C18518c.f60318b;
            fM134762p = C42759h.m134762p(c18518c5.m48207M4(interfaceC3048a, i24) + c18518c5.m48484v4(interfaceC3048a, i24));
            interfaceC3048a.mo12262r();
        } else if (i15 < 1100) {
            interfaceC3048a.mo12271u(-1764646542);
            C18518c c18518c6 = C18518c.f60317a;
            int i25 = C18518c.f60318b;
            fM134762p = C42759h.m134762p(c18518c6.m48207M4(interfaceC3048a, i25) + c18518c6.m48135D4(interfaceC3048a, i25));
            interfaceC3048a.mo12262r();
        } else if (i15 < 1200) {
            interfaceC3048a.mo12271u(-1764644174);
            C18518c c18518c7 = C18518c.f60317a;
            int i26 = C18518c.f60318b;
            fM134762p = C42759h.m134762p(c18518c7.m48207M4(interfaceC3048a, i26) + c18518c7.m48508y4(interfaceC3048a, i26));
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-1764642255);
            C18518c c18518c8 = C18518c.f60317a;
            int i27 = C18518c.f60318b;
            fM134762p = C42759h.m134762p(c18518c8.m48287W4(interfaceC3048a, i27) + c18518c8.m48239Q4(interfaceC3048a, i27));
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134762p;
    }

    @NotNull
    /* renamed from: G */
    public static final AbstractC3154b0 m143819G(float f14, float f15) {
        return AbstractC3154b0.Companion.m13222n(AbstractC3154b0.INSTANCE, new Pair[]{TuplesKt.m122991a(Float.valueOf(0.0f), Color.m13116j(ColorKt.Color$default(0.086f, 0.133f, 0.188f, 0.8f, null, 16, null))), TuplesKt.m122991a(Float.valueOf(1.0f), Color.m13116j(ColorKt.Color$default(0.086f, 0.133f, 0.188f, 0.0f, null, 16, null)))}, f14, f15, 0, 8, null);
    }

    @NotNull
    /* renamed from: H */
    public static final CarouselFreeScrollPeekStyle m143820H(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(810279597);
        if (C3049b.m12463J()) {
            C3049b.m12472S(810279597, i14, -1, "com.eg.shareduicomponents.destination.common.getNewEntrypointPeekStyle (DestinationRecommendationImageAttribution.kt:161)");
        }
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        CarouselFreeScrollPeekStyle carouselFreeScrollPeekStyle = new CarouselFreeScrollPeekStyle(c18518c.m48444q4(interfaceC3048a, i15), c18518c.m48444q4(interfaceC3048a, i15), c18518c.m48412m4(interfaceC3048a, i15), null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return carouselFreeScrollPeekStyle;
    }

    /* renamed from: I */
    public static final TextStyle m143821I(long j14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(573270935);
        if (C3049b.m12463J()) {
            C3049b.m12472S(573270935, i14, -1, "com.eg.shareduicomponents.destination.common.getTextStyle (DestinationRecommendationImageAttribution.kt:136)");
        }
        AbstractC7402n abstractC7402nM63398a = C21573d.m63398a();
        TextStyle textStyle = new TextStyle(j14, C18519d.f60319a.m48523e(interfaceC3048a, C18519d.f60320b), C18521f.f60322a.m48530c(interfaceC3048a, C18521f.f60323b), (C7423y) null, (C7424z) null, abstractC7402nM63398a, (String) null, 0L, (C33510a) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (C33520k) null, (Shadow) null, (AbstractC26245g) null, 0, 0, C18524i.f60328a.m48592b(interfaceC3048a, C18524i.f60329b), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (C33528s) null, 16646104, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return textStyle;
    }

    @NotNull
    /* renamed from: J */
    public static final AbstractC52073a m143822J(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-584694227);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-584694227, i14, -1, "com.eg.shareduicomponents.destination.common.getTextStyleNewEntryPointTitle (DestinationRecommendationImageAttribution.kt:208)");
        }
        AbstractC52073a fVar = ((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp < 400 ? new AbstractC52073a.f(EnumC52076d.f208149f, EnumC52075c.f208141l, 0, null, 12, null) : new AbstractC52073a.g(EnumC52076d.f208149f, EnumC52075c.f208141l, 0, null, 12, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fVar;
    }

    /* renamed from: K */
    public static final boolean m143823K(DestinationRecommendationImageAttribution destinationRecommendationImageAttribution) {
        Object next;
        Iterator<T> it = destinationRecommendationImageAttribution.m66396a().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((DestinationRecommendationImageAttribution.Content) next).getOnEGDSStandardLink() != null) {
                break;
            }
        }
        return ((DestinationRecommendationImageAttribution.Content) next) == null;
    }

    /* renamed from: k */
    public static final void m143834k(@NotNull final DestinationRecommendationImageAttribution imageAttribution, final long j14, @NotNull final InterfaceC45644m0 linkClickListener, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final DestinationRecommendationImageAttribution destinationRecommendationImageAttribution;
        final long j15;
        final InterfaceC45644m0 interfaceC45644m0;
        final int i16;
        Intrinsics.checkNotNullParameter(imageAttribution, "imageAttribution");
        Intrinsics.checkNotNullParameter(linkClickListener, "linkClickListener");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1867313412);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(imageAttribution) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(linkClickListener) : interfaceC3048aMo12172C.mo12203Q(linkClickListener) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            destinationRecommendationImageAttribution = imageAttribution;
            j15 = j14;
            interfaceC45644m0 = linkClickListener;
            i16 = i14;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1867313412, i15, -1, "com.eg.shareduicomponents.destination.common.DestinationRecommendationImageAttribution (DestinationRecommendationImageAttribution.kt:56)");
            }
            if (imageAttribution.m66396a().isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ly1.g
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C45645n.m143835l(imageAttribution, j14, linkClickListener, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            destinationRecommendationImageAttribution = imageAttribution;
            j15 = j14;
            interfaceC45644m0 = linkClickListener;
            i16 = i14;
            TextStyle textStyleM143821I = m143821I(j15, interfaceC3048aMo12172C, (i15 >> 3) & 14);
            if (m143823K(destinationRecommendationImageAttribution)) {
                interfaceC3048aMo12172C.mo12271u(-539024380);
                m143837n(destinationRecommendationImageAttribution, textStyleM143821I, interfaceC3048aMo12172C, i15 & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-538964147);
                m143848y(destinationRecommendationImageAttribution, textStyleM143821I, interfaceC45644m0, interfaceC3048aMo12172C, i15 & 910);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: ly1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45645n.m143836m(destinationRecommendationImageAttribution, j15, interfaceC45644m0, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m143835l(DestinationRecommendationImageAttribution destinationRecommendationImageAttribution, long j14, InterfaceC45644m0 interfaceC45644m0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m143834k(destinationRecommendationImageAttribution, j14, interfaceC45644m0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m143836m(DestinationRecommendationImageAttribution destinationRecommendationImageAttribution, long j14, InterfaceC45644m0 interfaceC45644m0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m143834k(destinationRecommendationImageAttribution, j14, interfaceC45644m0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m143837n(final DestinationRecommendationImageAttribution destinationRecommendationImageAttribution, TextStyle textStyle, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        final TextStyle textStyle2 = textStyle;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1678627456);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12203Q(destinationRecommendationImageAttribution) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(textStyle2) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1678627456, i15, -1, "com.eg.shareduicomponents.destination.common.PlainText (DestinationRecommendationImageAttribution.kt:70)");
            }
            StringBuilder sb4 = new StringBuilder();
            Iterator<T> it = destinationRecommendationImageAttribution.m66396a().iterator();
            while (it.hasNext()) {
                sb4.append(((DestinationRecommendationImageAttribution.Content) it.next()).getText());
            }
            String string = sb4.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "DestinationRecommendationImageAttributionPlainText");
            interfaceC3048aMo12172C.mo12271u(-971794999);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ly1.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45645n.m143838o((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(string, C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3048a2, 0, (i15 << 15) & 3670016, 65532);
            textStyle2 = textStyle;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ly1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45645n.m143839p(destinationRecommendationImageAttribution, textStyle2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m143838o(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m143839p(DestinationRecommendationImageAttribution destinationRecommendationImageAttribution, TextStyle textStyle, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m143837n(destinationRecommendationImageAttribution, textStyle, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m143840q(@NotNull final Modifier modifier, @NotNull final String text, @NotNull final FontSizeRange fontSizeRange, @NotNull final FontWeight fontWeight, final int i14, final int i15, InterfaceC3048a interfaceC3048a, final int i16) {
        int i17;
        int i18;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(fontSizeRange, "fontSizeRange");
        Intrinsics.checkNotNullParameter(fontWeight, "fontWeight");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-871460122);
        if ((i16 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(text) ? 32 : 16;
        }
        if ((i16 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(fontSizeRange) ? 256 : 128;
        }
        if ((i16 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(fontWeight) ? 2048 : 1024;
        }
        if ((i16 & 24576) == 0) {
            i18 = i14;
            i17 |= interfaceC3048aMo12172C.mo12283y(i18) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            i18 = i14;
        }
        if ((196608 & i16) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i15) ? 131072 : 65536;
        }
        if ((74899 & i17) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-871460122, i17, -1, "com.eg.shareduicomponents.destination.common.ResponsiveText (DestinationRecommendationImageAttribution.kt:235)");
            }
            interfaceC3048aMo12172C.mo12271u(-531828925);
            int i19 = i17 & 112;
            boolean z14 = i19 == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53480p1.m167583a(fontSizeRange.getMax());
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53429e1 interfaceC53429e1 = (InterfaceC53429e1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-531826164);
            boolean z15 = i19 == 32;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            final boolean zBooleanValue = ((Boolean) interfaceC3048aMo12172C.mo12231e(C3518q1.m15205a())).booleanValue();
            interfaceC3048aMo12172C.mo12271u(-531821338);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: ly1.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45645n.m143845v(interfaceC53449i1, (InterfaceC26241c) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM12849d = C3082j.m12849d(modifier, (Function1) objMo12199O3);
            long jM46863Eo = C18516a.f60310a.m46863Eo(interfaceC3048aMo12172C, C18516a.f60311b);
            long jM134875e = C42774w.m134875e(m143841r(interfaceC53429e1));
            C33519j c33519jM99518h = C33519j.m99518h(i18);
            interfaceC3048aMo12172C.mo12271u(-531812236);
            boolean zMo12274v = interfaceC3048aMo12172C.mo12274v(zBooleanValue) | interfaceC3048aMo12172C.mo12268t(interfaceC53429e1) | ((i17 & 896) == 256) | interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12274v || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new Function1() { // from class: ly1.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45645n.m143846w(zBooleanValue, fontSizeRange, interfaceC53429e1, interfaceC53449i1, (TextLayoutResult) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(text, modifierM12849d, jM46863Eo, jM134875e, null, fontWeight, null, 0L, null, c33519jM99518h, 0L, i15, false, 1, 0, (Function1) objMo12199O4, null, interfaceC3048a2, ((i17 >> 3) & 14) | (458752 & (i17 << 6)) | ((i17 << 15) & 1879048192), ((i17 >> 12) & 112) | 3072, 87504);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ly1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45645n.m143847x(modifier, text, fontSizeRange, fontWeight, i14, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final float m143841r(InterfaceC53429e1 interfaceC53429e1) {
        return interfaceC53429e1.mo12771a();
    }

    /* renamed from: s */
    public static final void m143842s(InterfaceC53429e1 interfaceC53429e1, float f14) {
        interfaceC53429e1.mo12772k(f14);
    }

    /* renamed from: t */
    public static final boolean m143843t(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: u */
    public static final void m143844u(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: v */
    public static final Unit m143845v(InterfaceC53449i1 interfaceC53449i1, InterfaceC26241c drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        if (m143843t(interfaceC53449i1)) {
            drawWithContent.mo77875z0();
        }
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m143846w(boolean z14, FontSizeRange fontSizeRange, InterfaceC53429e1 interfaceC53429e1, InterfaceC53449i1 interfaceC53449i1, TextLayoutResult layoutResult) {
        Intrinsics.checkNotNullParameter(layoutResult, "layoutResult");
        if (z14) {
            m143842s(interfaceC53429e1, C42759h.m134762p(fontSizeRange.getMin() + C42759h.m134762p(C42759h.m134762p(fontSizeRange.getMax() - fontSizeRange.getMin()) / 2)));
            m143844u(interfaceC53449i1, true);
        } else if (!layoutResult.m257695f() || m143843t(interfaceC53449i1)) {
            m143844u(interfaceC53449i1, true);
        } else {
            float fM143841r = m143841r(interfaceC53429e1) * 0.9f;
            if (fM143841r <= fontSizeRange.getMin()) {
                m143842s(interfaceC53429e1, fontSizeRange.getMin());
                m143844u(interfaceC53449i1, true);
            } else {
                m143842s(interfaceC53429e1, fM143841r);
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m143847x(Modifier modifier, String str, FontSizeRange fontSizeRange, FontWeight fontWeight, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m143840q(modifier, str, fontSizeRange, fontWeight, i14, i15, interfaceC3048a, C53512x1.m167679a(i16 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m143848y(final DestinationRecommendationImageAttribution destinationRecommendationImageAttribution, final TextStyle textStyle, final InterfaceC45644m0 interfaceC45644m0, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2121958232);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(destinationRecommendationImageAttribution) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(textStyle) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC45644m0) : interfaceC3048aMo12172C.mo12203Q(interfaceC45644m0) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2121958232, i15, -1, "com.eg.shareduicomponents.destination.common.TextWithLinks (DestinationRecommendationImageAttribution.kt:89)");
            }
            boolean z14 = false;
            C81400d.a aVar = new C81400d.a(0, 1, null);
            for (DestinationRecommendationImageAttribution.Content content : destinationRecommendationImageAttribution.m66396a()) {
                DestinationRecommendationImageAttribution.OnEGDSStandardLink onEGDSStandardLink = content.getOnEGDSStandardLink();
                if (onEGDSStandardLink == null) {
                    aVar.m257448g(content.getText());
                } else {
                    aVar.m257455n("LINK_TAG", onEGDSStandardLink.getAction().getDestinationUILinkAction().getResource().getValue());
                    int iM257456o = aVar.m257456o(new SpanStyle(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, C33520k.INSTANCE.m99541d(), null, null, null, 61439, null));
                    try {
                        aVar.m257448g(content.getText());
                        Unit unit = Unit.f159932a;
                        aVar.m257453l(iM257456o);
                        aVar.m257452k();
                    } catch (Throwable th4) {
                        aVar.m257453l(iM257456o);
                        throw th4;
                    }
                }
            }
            final C81400d c81400dM257458q = aVar.m257458q();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "DestinationRecommendationImageAttributionTextWithLinks");
            interfaceC3048aMo12172C.mo12271u(-1872913896);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function1() { // from class: ly1.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45645n.m143814B((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null);
            interfaceC3048aMo12172C.mo12271u(-1872931312);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(c81400dM257458q);
            if ((i15 & 896) == 256 || ((i15 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(interfaceC45644m0))) {
                z14 = true;
            }
            boolean z15 = z14 | zMo12268t;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ly1.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45645n.m143849z(c81400dM257458q, interfaceC45644m0, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2376e.m8965a(c81400dM257458q, modifierM241498f, textStyle, false, 0, 0, null, (Function1) objMo12199O2, interfaceC3048aMo12172C, (i15 << 3) & 896, Constants.SWIPE_MIN_DISTANCE);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ly1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45645n.m143813A(destinationRecommendationImageAttribution, textStyle, interfaceC45644m0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m143849z(C81400d c81400d, InterfaceC45644m0 interfaceC45644m0, int i14) {
        C81400d.Range range = (C81400d.Range) CollectionsKt.firstOrNull(c81400d.m257432j("LINK_TAG", i14, i14));
        if (range != null) {
            interfaceC45644m0.onLinkClicked(EnumC45615c.f183200e, (String) range.m257467g());
        }
        return Unit.f159932a;
    }
}
