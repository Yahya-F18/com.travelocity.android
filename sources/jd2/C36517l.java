package jd2;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.draw.C3082j;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3199m1;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ld2.BottomSheetImageDataM2;
import ld2.LodgingCompareActionSheetItemTemplate;
import org.jetbrains.annotations.NotNull;
import p165d1.C21056b;
import p226f1.InterfaceC26244f;
import p226f1.Stroke;
import p396l2.C42759h;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: CompareCarouselM2.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B\u009f\u0001\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00140\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00142\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010 \u001a\u00020\u0018*\u00020\u00182\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u000f2\b\b\u0002\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J/\u0010&\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00062\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00140$H\u0003¢\u0006\u0004\b&\u0010'R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010)R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\t\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\n\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010.R\u0014\u0010\u000b\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010.R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00102R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00105R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00102R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00140\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010)¨\u00068"}, m122960d2 = {"Ljd2/l;", "", "Lkotlin/Function1;", "", "Lld2/b;", "fetchMediaItem", "Lld2/e;", "fetchAccessibilityData", "lodgingCompareActionSheetItemTemplate", "size", "imageHeightPx", "imageWidthPx", "", "imageBorderPx", "imageBorderRadiusPx", "Landroidx/compose/ui/graphics/Color;", "removeIconBackground", "removeIconColor", "Ll2/h;", "removeRequiredIconSize", "", "actionRemoveItem", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lld2/e;IIIFFJJFLkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/Modifier;", "modifier", "t", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", OTUXParamsKeys.OT_UX_WIDTH, "color", "", "isBorderRound", "x", "(Landroidx/compose/ui/Modifier;FJZ)Landroidx/compose/ui/Modifier;", "imageItem", "propertyAccessibilityData", "Lkotlin/Function0;", "actionRemove", "l", "(Lld2/b;Lld2/e;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lld2/e;", "d", "I", "e", PhoneLaunchActivity.TAG, "g", "F", "h", "i", "J", "j", "k", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jd2.l */
/* loaded from: classes19.dex */
public final class C36517l {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<Integer, BottomSheetImageDataM2> fetchMediaItem;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function1<Integer, LodgingCompareActionSheetItemTemplate> fetchAccessibilityData;

    /* renamed from: c, reason: from kotlin metadata */
    public final LodgingCompareActionSheetItemTemplate lodgingCompareActionSheetItemTemplate;

    /* renamed from: d, reason: from kotlin metadata */
    public final int size;

    /* renamed from: e, reason: from kotlin metadata */
    public final int imageHeightPx;

    /* renamed from: f, reason: from kotlin metadata */
    public final int imageWidthPx;

    /* renamed from: g, reason: from kotlin metadata */
    public final float imageBorderPx;

    /* renamed from: h, reason: from kotlin metadata */
    public final float imageBorderRadiusPx;

    /* renamed from: i, reason: from kotlin metadata */
    public final long removeIconBackground;

    /* renamed from: j, reason: from kotlin metadata */
    public final long removeIconColor;

    /* renamed from: k, reason: from kotlin metadata */
    public final float removeRequiredIconSize;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Function1<Integer, Unit> actionRemoveItem;

    public /* synthetic */ C36517l(Function1 function1, Function1 function12, LodgingCompareActionSheetItemTemplate lodgingCompareActionSheetItemTemplate, int i14, int i15, int i16, float f14, float f15, long j14, long j15, float f16, Function1 function13, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, function12, lodgingCompareActionSheetItemTemplate, i14, i15, i16, f14, f15, j14, j15, f16, function13);
    }

    /* renamed from: m */
    public static final Modifier m109096m(C36517l c36517l, long j14, Modifier applyWhen) {
        Intrinsics.checkNotNullParameter(applyWhen, "$this$applyWhen");
        return m109106y(c36517l, applyWhen, c36517l.imageBorderPx, j14, false, 4, null);
    }

    /* renamed from: n */
    public static final Unit m109097n(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m109098o(BottomSheetImageDataM2 bottomSheetImageDataM2, String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        if (bottomSheetImageDataM2.getInList()) {
            C77035t.m241632d0(clearAndSetSemantics, str);
            C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
        } else {
            C77035t.m241675z(clearAndSetSemantics);
        }
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m109099p(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m109100q(C36517l c36517l, BottomSheetImageDataM2 bottomSheetImageDataM2, LodgingCompareActionSheetItemTemplate lodgingCompareActionSheetItemTemplate, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        c36517l.m109108l(bottomSheetImageDataM2, lodgingCompareActionSheetItemTemplate, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m109101r() {
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Modifier m109102s(C36517l c36517l, Modifier applyWhen) {
        Intrinsics.checkNotNullParameter(applyWhen, "$this$applyWhen");
        return C3080h.m12843a(applyWhen, C2329e.m8717a(c36517l.imageBorderRadiusPx));
    }

    /* renamed from: u */
    public static final Unit m109103u(C36517l c36517l, int i14) {
        c36517l.actionRemoveItem.invoke(Integer.valueOf(i14));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m109104v(C36517l c36517l, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        c36517l.m109109t(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m109105w(int i14) {
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static /* synthetic */ Modifier m109106y(C36517l c36517l, Modifier modifier, float f14, long j14, boolean z14, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = true;
        }
        return c36517l.m109110x(modifier, f14, j14, z14);
    }

    /* renamed from: z */
    public static final Unit m109107z(boolean z14, C36517l c36517l, long j14, Stroke stroke, InterfaceC26244f drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        if (z14) {
            float f14 = c36517l.imageBorderRadiusPx;
            InterfaceC26244f.m77881P(drawBehind, j14, 0L, 0L, C21056b.m61868a(f14, f14), stroke, 0.0f, null, 0, 230, null);
        } else {
            InterfaceC26244f.m77888i1(drawBehind, j14, 0L, 0L, 0.0f, stroke, null, 0, 110, null);
        }
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0249  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m109108l(final ld2.BottomSheetImageDataM2 r33, ld2.LodgingCompareActionSheetItemTemplate r34, kotlin.jvm.functions.Function0<kotlin.Unit> r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 909
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jd2.C36517l.m109108l(ld2.b, ld2.e, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public final void m109109t(final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        final C36517l c36517l;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1582788801);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        int i18 = i16;
        if ((i18 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c36517l = this;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1582788801, i18, -1, "com.eg.shareduicomponents.lodging.propertyListing.comparable.m2.carousel.CompareCarouselM2.DrawCarousel (CompareCarouselM2.kt:90)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(modifier, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7425f(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(45875939);
            int i19 = this.size;
            for (final int i24 = 0; i24 < i19; i24++) {
                BottomSheetImageDataM2 bottomSheetImageDataM2Invoke = this.fetchMediaItem.invoke(Integer.valueOf(i24));
                LodgingCompareActionSheetItemTemplate lodgingCompareActionSheetItemTemplateInvoke = this.fetchAccessibilityData.invoke(Integer.valueOf(i24));
                interfaceC3048aMo12172C.mo12271u(45881650);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this) | interfaceC3048aMo12172C.mo12283y(i24);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: jd2.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C36517l.m109103u(this.f140034d, i24);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                m109108l(bottomSheetImageDataM2Invoke, lodgingCompareActionSheetItemTemplateInvoke, (Function0) objMo12199O, interfaceC3048aMo12172C, (i18 << 6) & 7168, 0);
            }
            c36517l = this;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jd2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36517l.m109104v(this.f140036d, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public final Modifier m109110x(Modifier modifier, float f14, final long j14, final boolean z14) {
        final Stroke stroke = new Stroke(f14, 0.0f, 0, 0, InterfaceC3199m1.INSTANCE.m13493a(new float[]{12.0f, 12.0f}, 3.0f), 14, null);
        return C3082j.m12847b(modifier, new Function1() { // from class: jd2.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C36517l.m109107z(z14, this, j14, stroke, (InterfaceC26244f) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C36517l(Function1<? super Integer, BottomSheetImageDataM2> fetchMediaItem, Function1<? super Integer, LodgingCompareActionSheetItemTemplate> fetchAccessibilityData, LodgingCompareActionSheetItemTemplate lodgingCompareActionSheetItemTemplate, int i14, int i15, int i16, float f14, float f15, long j14, long j15, float f16, Function1<? super Integer, Unit> actionRemoveItem) {
        Intrinsics.checkNotNullParameter(fetchMediaItem, "fetchMediaItem");
        Intrinsics.checkNotNullParameter(fetchAccessibilityData, "fetchAccessibilityData");
        Intrinsics.checkNotNullParameter(actionRemoveItem, "actionRemoveItem");
        this.fetchMediaItem = fetchMediaItem;
        this.fetchAccessibilityData = fetchAccessibilityData;
        this.lodgingCompareActionSheetItemTemplate = lodgingCompareActionSheetItemTemplate;
        this.size = i14;
        this.imageHeightPx = i15;
        this.imageWidthPx = i16;
        this.imageBorderPx = f14;
        this.imageBorderRadiusPx = f15;
        this.removeIconBackground = j14;
        this.removeIconColor = j15;
        this.removeRequiredIconSize = f16;
        this.actionRemoveItem = actionRemoveItem;
    }

    public /* synthetic */ C36517l(Function1 function1, Function1 function12, LodgingCompareActionSheetItemTemplate lodgingCompareActionSheetItemTemplate, int i14, int i15, int i16, float f14, float f15, long j14, long j15, float f16, Function1 function13, int i17, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, function12, lodgingCompareActionSheetItemTemplate, (i17 & 8) != 0 ? 5 : i14, (i17 & 16) != 0 ? 78 : i15, (i17 & 32) != 0 ? 62 : i16, (i17 & 64) != 0 ? 5.0f : f14, (i17 & 128) != 0 ? 8.0f : f15, (i17 & 256) != 0 ? Color.m13120n(Color.INSTANCE.m13131a(), 0.56f, 0.0f, 0.0f, 0.0f, 14, null) : j14, (i17 & 512) != 0 ? Color.INSTANCE.m13139i() : j15, (i17 & 1024) != 0 ? C42759h.m134762p(32) : f16, (i17 & 2048) != 0 ? new Function1() { // from class: jd2.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C36517l.m109105w(((Integer) obj).intValue());
            }
        } : function13, null);
    }
}
