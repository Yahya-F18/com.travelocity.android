package coil.compose;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2027m;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3186j0;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3323l;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.InterfaceC3450c3;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import coil.compose.AsyncImagePainter;
import com.expedia.bookings.launch.referral.landing.IdentifiersLandingPage;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53460k2;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p226f1.InterfaceC26244f;
import p265g9.InterfaceC29139e;
import p275h1.AbstractC31158c;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p469o9.C57178i;
import p509p9.InterfaceC59717j;
import p658v0.C76975c;

/* compiled from: SubcomposeAsyncImage.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a \u0002\u0010 \u001a\u00020\u000b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062!\b\u0002\u0010\r\u001a\u001b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b¢\u0006\u0002\b\f2!\b\u0002\u0010\u000f\u001a\u001b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b¢\u0006\u0002\b\f2!\b\u0002\u0010\u0011\u001a\u001b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b¢\u0006\u0002\b\f2\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00122\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00122\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00122\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001eH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b \u0010!\u001a¶\u0001\u0010&\u001a\u00020\u000b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"0\u00122\u0016\b\u0002\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00122\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\u0017\u0010%\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0\u0012¢\u0006\u0002\b\fH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b&\u0010'\u001a]\u0010*\u001a\u00020\u000b*\u00020\t2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010)\u001a\u00020(2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\b*\u0010+\u001a\u0083\u0001\u0010,\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0\u0012¢\u0006\u0002\b\f2\u001f\u0010\r\u001a\u001b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b¢\u0006\u0002\b\f2\u001f\u0010\u000f\u001a\u001b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b¢\u0006\u0002\b\f2\u001f\u0010\u0011\u001a\u001b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b¢\u0006\u0002\b\fH\u0003¢\u0006\u0004\b,\u0010-\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006."}, m122960d2 = {"", "model", "", "contentDescription", "Lg9/e;", "imageLoader", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function2;", "Lcoil/compose/k;", "Lcoil/compose/AsyncImagePainter$c$c;", "", "Lkotlin/ExtensionFunctionType;", IdentifiersLandingPage.TEST_TAG_LOADING, "Lcoil/compose/AsyncImagePainter$c$d;", "success", "Lcoil/compose/AsyncImagePainter$c$b;", "error", "Lkotlin/Function1;", "onLoading", "onSuccess", "onError", "Landroidx/compose/ui/c;", "alignment", "Landroidx/compose/ui/layout/l;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "Landroidx/compose/ui/graphics/u0;", "filterQuality", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;Ljava/lang/String;Lg9/e;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/c;Landroidx/compose/ui/layout/l;FLandroidx/compose/ui/graphics/j0;ILandroidx/compose/runtime/a;III)V", "Lcoil/compose/AsyncImagePainter$c;", "transform", "onState", "content", "b", "(Ljava/lang/Object;Ljava/lang/String;Lg9/e;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/c;Landroidx/compose/ui/layout/l;FLandroidx/compose/ui/graphics/j0;ILkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "Lh1/c;", PlaceTypes.PAINTER, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcoil/compose/k;Landroidx/compose/ui/Modifier;Lh1/c;Ljava/lang/String;Landroidx/compose/ui/c;Landroidx/compose/ui/layout/l;FLandroidx/compose/ui/graphics/j0;Landroidx/compose/runtime/a;II)V", "d", "(Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function4;)Lkotlin/jvm/functions/Function3;", "coil-compose-base_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: coil.compose.j */
/* loaded from: classes12.dex */
public final class C8511j {

    /* compiled from: SubcomposeAsyncImage.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: coil.compose.j$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Object f43354d;

        /* renamed from: e */
        public final /* synthetic */ String f43355e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC29139e f43356f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f43357g;

        /* renamed from: h */
        public final /* synthetic */ Function4<InterfaceC8512k, AsyncImagePainter.AbstractC8493c.Loading, InterfaceC3048a, Integer, Unit> f43358h;

        /* renamed from: i */
        public final /* synthetic */ Function4<InterfaceC8512k, AsyncImagePainter.AbstractC8493c.Success, InterfaceC3048a, Integer, Unit> f43359i;

        /* renamed from: j */
        public final /* synthetic */ Function4<InterfaceC8512k, AsyncImagePainter.AbstractC8493c.Error, InterfaceC3048a, Integer, Unit> f43360j;

        /* renamed from: k */
        public final /* synthetic */ Function1<AsyncImagePainter.AbstractC8493c.Loading, Unit> f43361k;

        /* renamed from: l */
        public final /* synthetic */ Function1<AsyncImagePainter.AbstractC8493c.Success, Unit> f43362l;

        /* renamed from: m */
        public final /* synthetic */ Function1<AsyncImagePainter.AbstractC8493c.Error, Unit> f43363m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC3070c f43364n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC3323l f43365o;

        /* renamed from: p */
        public final /* synthetic */ float f43366p;

        /* renamed from: q */
        public final /* synthetic */ C3186j0 f43367q;

        /* renamed from: r */
        public final /* synthetic */ int f43368r;

        /* renamed from: s */
        public final /* synthetic */ int f43369s;

        /* renamed from: t */
        public final /* synthetic */ int f43370t;

        /* renamed from: u */
        public final /* synthetic */ int f43371u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Object obj, String str, InterfaceC29139e interfaceC29139e, Modifier modifier, Function4<? super InterfaceC8512k, ? super AsyncImagePainter.AbstractC8493c.Loading, ? super InterfaceC3048a, ? super Integer, Unit> function4, Function4<? super InterfaceC8512k, ? super AsyncImagePainter.AbstractC8493c.Success, ? super InterfaceC3048a, ? super Integer, Unit> function42, Function4<? super InterfaceC8512k, ? super AsyncImagePainter.AbstractC8493c.Error, ? super InterfaceC3048a, ? super Integer, Unit> function43, Function1<? super AsyncImagePainter.AbstractC8493c.Loading, Unit> function1, Function1<? super AsyncImagePainter.AbstractC8493c.Success, Unit> function12, Function1<? super AsyncImagePainter.AbstractC8493c.Error, Unit> function13, InterfaceC3070c interfaceC3070c, InterfaceC3323l interfaceC3323l, float f14, C3186j0 c3186j0, int i14, int i15, int i16, int i17) {
            super(2);
            this.f43354d = obj;
            this.f43355e = str;
            this.f43356f = interfaceC29139e;
            this.f43357g = modifier;
            this.f43358h = function4;
            this.f43359i = function42;
            this.f43360j = function43;
            this.f43361k = function1;
            this.f43362l = function12;
            this.f43363m = function13;
            this.f43364n = interfaceC3070c;
            this.f43365o = interfaceC3323l;
            this.f43366p = f14;
            this.f43367q = c3186j0;
            this.f43368r = i14;
            this.f43369s = i15;
            this.f43370t = i16;
            this.f43371u = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C8511j.m34588a(this.f43354d, this.f43355e, this.f43356f, this.f43357g, this.f43358h, this.f43359i, this.f43360j, this.f43361k, this.f43362l, this.f43363m, this.f43364n, this.f43365o, this.f43366p, this.f43367q, this.f43368r, interfaceC3048a, C53512x1.m167679a(this.f43369s | 1), C53512x1.m167679a(this.f43370t), this.f43371u);
        }
    }

    /* compiled from: SubcomposeAsyncImage.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: coil.compose.j$b */
    public static final class b extends Lambda implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC59717j f43372d;

        /* renamed from: e */
        public final /* synthetic */ Function3<InterfaceC8512k, InterfaceC3048a, Integer, Unit> f43373e;

        /* renamed from: f */
        public final /* synthetic */ AsyncImagePainter f43374f;

        /* renamed from: g */
        public final /* synthetic */ String f43375g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC3070c f43376h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC3323l f43377i;

        /* renamed from: j */
        public final /* synthetic */ float f43378j;

        /* renamed from: k */
        public final /* synthetic */ C3186j0 f43379k;

        /* renamed from: l */
        public final /* synthetic */ int f43380l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC59717j interfaceC59717j, Function3<? super InterfaceC8512k, ? super InterfaceC3048a, ? super Integer, Unit> function3, AsyncImagePainter asyncImagePainter, String str, InterfaceC3070c interfaceC3070c, InterfaceC3323l interfaceC3323l, float f14, C3186j0 c3186j0, int i14) {
            super(3);
            this.f43372d = interfaceC59717j;
            this.f43373e = function3;
            this.f43374f = asyncImagePainter;
            this.f43375g = str;
            this.f43376h = interfaceC3070c;
            this.f43377i = interfaceC3323l;
            this.f43378j = f14;
            this.f43379k = c3186j0;
            this.f43380l = i14;
        }

        /* renamed from: a */
        public final void m34592a(@NotNull InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            if ((i14 & 14) == 0) {
                i15 = (interfaceC3048a.mo12268t(interfaceC2030n) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i15 & 91) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1964284792, i14, -1, "coil.compose.SubcomposeAsyncImage.<anonymous> (SubcomposeAsyncImage.kt:150)");
            }
            ((ConstraintsSizeResolver) this.f43372d).m279805setConstraintsBRTryo0(interfaceC2030n.getConstraints());
            this.f43373e.invoke(new RealSubcomposeAsyncImageScope(interfaceC2030n, this.f43374f, this.f43375g, this.f43376h, this.f43377i, this.f43378j, this.f43379k), interfaceC3048a, Integer.valueOf(this.f43380l & 112));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m34592a(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SubcomposeAsyncImage.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: coil.compose.j$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Object f43381d;

        /* renamed from: e */
        public final /* synthetic */ String f43382e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC29139e f43383f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f43384g;

        /* renamed from: h */
        public final /* synthetic */ Function1<AsyncImagePainter.AbstractC8493c, AsyncImagePainter.AbstractC8493c> f43385h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AsyncImagePainter.AbstractC8493c, Unit> f43386i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC3070c f43387j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC3323l f43388k;

        /* renamed from: l */
        public final /* synthetic */ float f43389l;

        /* renamed from: m */
        public final /* synthetic */ C3186j0 f43390m;

        /* renamed from: n */
        public final /* synthetic */ int f43391n;

        /* renamed from: o */
        public final /* synthetic */ Function3<InterfaceC8512k, InterfaceC3048a, Integer, Unit> f43392o;

        /* renamed from: p */
        public final /* synthetic */ int f43393p;

        /* renamed from: q */
        public final /* synthetic */ int f43394q;

        /* renamed from: r */
        public final /* synthetic */ int f43395r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Object obj, String str, InterfaceC29139e interfaceC29139e, Modifier modifier, Function1<? super AsyncImagePainter.AbstractC8493c, ? extends AsyncImagePainter.AbstractC8493c> function1, Function1<? super AsyncImagePainter.AbstractC8493c, Unit> function12, InterfaceC3070c interfaceC3070c, InterfaceC3323l interfaceC3323l, float f14, C3186j0 c3186j0, int i14, Function3<? super InterfaceC8512k, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i15, int i16, int i17) {
            super(2);
            this.f43381d = obj;
            this.f43382e = str;
            this.f43383f = interfaceC29139e;
            this.f43384g = modifier;
            this.f43385h = function1;
            this.f43386i = function12;
            this.f43387j = interfaceC3070c;
            this.f43388k = interfaceC3323l;
            this.f43389l = f14;
            this.f43390m = c3186j0;
            this.f43391n = i14;
            this.f43392o = function3;
            this.f43393p = i15;
            this.f43394q = i16;
            this.f43395r = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C8511j.m34589b(this.f43381d, this.f43382e, this.f43383f, this.f43384g, this.f43385h, this.f43386i, this.f43387j, this.f43388k, this.f43389l, this.f43390m, this.f43391n, this.f43392o, interfaceC3048a, C53512x1.m167679a(this.f43393p | 1), C53512x1.m167679a(this.f43394q), this.f43395r);
        }
    }

    /* compiled from: SubcomposeAsyncImage.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: coil.compose.j$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC8512k f43396d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f43397e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC31158c f43398f;

        /* renamed from: g */
        public final /* synthetic */ String f43399g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC3070c f43400h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC3323l f43401i;

        /* renamed from: j */
        public final /* synthetic */ float f43402j;

        /* renamed from: k */
        public final /* synthetic */ C3186j0 f43403k;

        /* renamed from: l */
        public final /* synthetic */ int f43404l;

        /* renamed from: m */
        public final /* synthetic */ int f43405m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC8512k interfaceC8512k, Modifier modifier, AbstractC31158c abstractC31158c, String str, InterfaceC3070c interfaceC3070c, InterfaceC3323l interfaceC3323l, float f14, C3186j0 c3186j0, int i14, int i15) {
            super(2);
            this.f43396d = interfaceC8512k;
            this.f43397e = modifier;
            this.f43398f = abstractC31158c;
            this.f43399g = str;
            this.f43400h = interfaceC3070c;
            this.f43401i = interfaceC3323l;
            this.f43402j = f14;
            this.f43403k = c3186j0;
            this.f43404l = i14;
            this.f43405m = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C8511j.m34590c(this.f43396d, this.f43397e, this.f43398f, this.f43399g, this.f43400h, this.f43401i, this.f43402j, this.f43403k, interfaceC3048a, C53512x1.m167679a(this.f43404l | 1), this.f43405m);
        }
    }

    /* compiled from: SubcomposeAsyncImage.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lcoil/compose/k;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcoil/compose/k;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: coil.compose.j$e */
    public static final class e extends Lambda implements Function3<InterfaceC8512k, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function4<InterfaceC8512k, AsyncImagePainter.AbstractC8493c.Loading, InterfaceC3048a, Integer, Unit> f43406d;

        /* renamed from: e */
        public final /* synthetic */ Function4<InterfaceC8512k, AsyncImagePainter.AbstractC8493c.Success, InterfaceC3048a, Integer, Unit> f43407e;

        /* renamed from: f */
        public final /* synthetic */ Function4<InterfaceC8512k, AsyncImagePainter.AbstractC8493c.Error, InterfaceC3048a, Integer, Unit> f43408f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(Function4<? super InterfaceC8512k, ? super AsyncImagePainter.AbstractC8493c.Loading, ? super InterfaceC3048a, ? super Integer, Unit> function4, Function4<? super InterfaceC8512k, ? super AsyncImagePainter.AbstractC8493c.Success, ? super InterfaceC3048a, ? super Integer, Unit> function42, Function4<? super InterfaceC8512k, ? super AsyncImagePainter.AbstractC8493c.Error, ? super InterfaceC3048a, ? super Integer, Unit> function43) {
            super(3);
            this.f43406d = function4;
            this.f43407e = function42;
            this.f43408f = function43;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00b7  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x00cd  */
        /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m34593a(@org.jetbrains.annotations.NotNull coil.compose.InterfaceC8512k r12, androidx.compose.runtime.InterfaceC3048a r13, int r14) {
            /*
                r11 = this;
                r2 = r14 & 14
                if (r2 != 0) goto Lf
                boolean r2 = r13.mo12268t(r12)
                if (r2 == 0) goto Lc
                r2 = 4
                goto Ld
            Lc:
                r2 = 2
            Ld:
                r2 = r2 | r14
                goto L10
            Lf:
                r2 = r14
            L10:
                r3 = r2 & 91
                r4 = 18
                if (r3 != r4) goto L21
                boolean r3 = r13.mo12229d()
                if (r3 != 0) goto L1d
                goto L21
            L1d:
                r13.mo12256p()
                return
            L21:
                boolean r3 = androidx.compose.runtime.C3049b.m12463J()
                if (r3 == 0) goto L30
                r3 = -1
                java.lang.String r4 = "coil.compose.contentOf.<anonymous> (SubcomposeAsyncImage.kt:227)"
                r5 = -1302781228(0xffffffffb25922d4, float:-1.2638981E-8)
                androidx.compose.runtime.C3049b.m12472S(r5, r2, r3, r4)
            L30:
                coil.compose.AsyncImagePainter r3 = r12.getCom.google.android.libraries.places.api.model.PlaceTypes.PAINTER java.lang.String()
                coil.compose.AsyncImagePainter$c r3 = r3.m34535y()
                boolean r4 = r3 instanceof coil.compose.AsyncImagePainter.AbstractC8493c.Loading
                r5 = 0
                r6 = 1
                if (r4 == 0) goto L5c
                r4 = -418307549(0xffffffffe7112223, float:-6.8537285E23)
                r13.mo12197N(r4)
                kotlin.jvm.functions.Function4<coil.compose.k, coil.compose.AsyncImagePainter$c$c, androidx.compose.runtime.a, java.lang.Integer, kotlin.Unit> r0 = r11.f43406d
                if (r0 == 0) goto L56
                r4 = r2 & 14
                r4 = r4 | 64
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                r0.invoke(r12, r3, r13, r4)
                kotlin.Unit r0 = kotlin.Unit.f159932a
                goto L57
            L56:
                r5 = r6
            L57:
                r13.mo12221Z()
            L5a:
                r6 = r5
                goto Lb5
            L5c:
                boolean r4 = r3 instanceof coil.compose.AsyncImagePainter.AbstractC8493c.Success
                if (r4 == 0) goto L7d
                r4 = -418307455(0xffffffffe7112281, float:-6.853796E23)
                r13.mo12197N(r4)
                kotlin.jvm.functions.Function4<coil.compose.k, coil.compose.AsyncImagePainter$c$d, androidx.compose.runtime.a, java.lang.Integer, kotlin.Unit> r0 = r11.f43407e
                if (r0 == 0) goto L78
                r4 = r2 & 14
                r4 = r4 | 64
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                r0.invoke(r12, r3, r13, r4)
                kotlin.Unit r0 = kotlin.Unit.f159932a
                goto L79
            L78:
                r5 = r6
            L79:
                r13.mo12221Z()
                goto L5a
            L7d:
                boolean r4 = r3 instanceof coil.compose.AsyncImagePainter.AbstractC8493c.Error
                if (r4 == 0) goto L9e
                r4 = -418307363(0xffffffffe71122dd, float:-6.8538625E23)
                r13.mo12197N(r4)
                kotlin.jvm.functions.Function4<coil.compose.k, coil.compose.AsyncImagePainter$c$b, androidx.compose.runtime.a, java.lang.Integer, kotlin.Unit> r0 = r11.f43408f
                if (r0 == 0) goto L99
                r4 = r2 & 14
                r4 = r4 | 64
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                r0.invoke(r12, r3, r13, r4)
                kotlin.Unit r0 = kotlin.Unit.f159932a
                goto L9a
            L99:
                r5 = r6
            L9a:
                r13.mo12221Z()
                goto L5a
            L9e:
                boolean r0 = r3 instanceof coil.compose.AsyncImagePainter.AbstractC8493c.a
                if (r0 == 0) goto Lac
                r0 = -418307275(0xffffffffe7112335, float:-6.853926E23)
                r13.mo12197N(r0)
                r13.mo12221Z()
                goto Lb5
            Lac:
                r0 = -418307215(0xffffffffe7112371, float:-6.853969E23)
                r13.mo12197N(r0)
                r13.mo12221Z()
            Lb5:
                if (r6 == 0) goto Lc7
                r9 = r2 & 14
                r10 = 127(0x7f, float:1.78E-43)
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                r7 = 0
                r0 = r12
                r8 = r13
                coil.compose.C8511j.m34590c(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            Lc7:
                boolean r0 = androidx.compose.runtime.C3049b.m12463J()
                if (r0 == 0) goto Ld0
                androidx.compose.runtime.C3049b.m12471R()
            Ld0:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: coil.compose.C8511j.e.m34593a(coil.compose.k, androidx.compose.runtime.a, int):void");
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC8512k interfaceC8512k, InterfaceC3048a interfaceC3048a, Integer num) {
            m34593a(interfaceC8512k, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: a */
    public static final void m34588a(Object obj, String str, @NotNull InterfaceC29139e interfaceC29139e, Modifier modifier, Function4<? super InterfaceC8512k, ? super AsyncImagePainter.AbstractC8493c.Loading, ? super InterfaceC3048a, ? super Integer, Unit> function4, Function4<? super InterfaceC8512k, ? super AsyncImagePainter.AbstractC8493c.Success, ? super InterfaceC3048a, ? super Integer, Unit> function42, Function4<? super InterfaceC8512k, ? super AsyncImagePainter.AbstractC8493c.Error, ? super InterfaceC3048a, ? super Integer, Unit> function43, Function1<? super AsyncImagePainter.AbstractC8493c.Loading, Unit> function1, Function1<? super AsyncImagePainter.AbstractC8493c.Success, Unit> function12, Function1<? super AsyncImagePainter.AbstractC8493c.Error, Unit> function13, InterfaceC3070c interfaceC3070c, InterfaceC3323l interfaceC3323l, float f14, C3186j0 c3186j0, int i14, InterfaceC3048a interfaceC3048a, int i15, int i16, int i17) {
        int iM77897b;
        int i18;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(934816934);
        Modifier modifier2 = (i17 & 8) != 0 ? Modifier.INSTANCE : modifier;
        Function4<? super InterfaceC8512k, ? super AsyncImagePainter.AbstractC8493c.Loading, ? super InterfaceC3048a, ? super Integer, Unit> function44 = (i17 & 16) != 0 ? null : function4;
        Function4<? super InterfaceC8512k, ? super AsyncImagePainter.AbstractC8493c.Success, ? super InterfaceC3048a, ? super Integer, Unit> function45 = (i17 & 32) != 0 ? null : function42;
        Function4<? super InterfaceC8512k, ? super AsyncImagePainter.AbstractC8493c.Error, ? super InterfaceC3048a, ? super Integer, Unit> function46 = (i17 & 64) != 0 ? null : function43;
        Function1<? super AsyncImagePainter.AbstractC8493c.Loading, Unit> function14 = (i17 & 128) != 0 ? null : function1;
        Function1<? super AsyncImagePainter.AbstractC8493c.Success, Unit> function15 = (i17 & 256) != 0 ? null : function12;
        Function1<? super AsyncImagePainter.AbstractC8493c.Error, Unit> function16 = (i17 & 512) != 0 ? null : function13;
        InterfaceC3070c interfaceC3070cM12802e = (i17 & 1024) != 0 ? InterfaceC3070c.INSTANCE.m12802e() : interfaceC3070c;
        InterfaceC3323l interfaceC3323lM14107e = (i17 & 2048) != 0 ? InterfaceC3323l.INSTANCE.m14107e() : interfaceC3323l;
        float f15 = (i17 & 4096) != 0 ? 1.0f : f14;
        C3186j0 c3186j02 = (i17 & Segment.SIZE) != 0 ? null : c3186j0;
        if ((i17 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
            iM77897b = InterfaceC26244f.INSTANCE.m77897b();
            i18 = i16 & (-57345);
        } else {
            iM77897b = i14;
            i18 = i16;
        }
        Modifier modifier3 = modifier2;
        if (C3049b.m12463J()) {
            C3049b.m12472S(934816934, i15, i18, "coil.compose.SubcomposeAsyncImage (SubcomposeAsyncImage.kt:49)");
        }
        Function1<? super AsyncImagePainter.AbstractC8493c.Loading, Unit> function17 = function14;
        Function1<AsyncImagePainter.AbstractC8493c, Unit> function1M34597d = C8513l.m34597d(function17, function15, function16);
        Function1<? super AsyncImagePainter.AbstractC8493c.Error, Unit> function18 = function16;
        InterfaceC3323l interfaceC3323l2 = interfaceC3323lM14107e;
        C3186j0 c3186j03 = c3186j02;
        int i19 = i18;
        int i24 = i19 << 18;
        int i25 = (i15 & 112) | 520 | (i15 & 7168) | (i24 & 3670016) | (i24 & 29360128) | (i24 & 234881024) | (i24 & 1879048192);
        int i26 = (i19 >> 12) & 14;
        Function4<? super InterfaceC8512k, ? super AsyncImagePainter.AbstractC8493c.Error, ? super InterfaceC3048a, ? super Integer, Unit> function47 = function46;
        Function4<? super InterfaceC8512k, ? super AsyncImagePainter.AbstractC8493c.Success, ? super InterfaceC3048a, ? super Integer, Unit> function48 = function45;
        Function1<? super AsyncImagePainter.AbstractC8493c.Success, Unit> function19 = function15;
        InterfaceC3070c interfaceC3070c2 = interfaceC3070cM12802e;
        float f16 = f15;
        Function4<? super InterfaceC8512k, ? super AsyncImagePainter.AbstractC8493c.Loading, ? super InterfaceC3048a, ? super Integer, Unit> function49 = function44;
        int i27 = iM77897b;
        m34589b(obj, str, interfaceC29139e, modifier3, null, function1M34597d, interfaceC3070c2, interfaceC3323l2, f16, c3186j03, i27, m34591d(function44, function45, function46), interfaceC3048aMo12172C, i25, i26, 16);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new a(obj, str, interfaceC29139e, modifier3, function49, function48, function47, function17, function19, function18, interfaceC3070c2, interfaceC3323l2, f16, c3186j03, i27, i15, i16, i17));
    }

    /* renamed from: b */
    public static final void m34589b(Object obj, String str, @NotNull InterfaceC29139e interfaceC29139e, Modifier modifier, Function1<? super AsyncImagePainter.AbstractC8493c, ? extends AsyncImagePainter.AbstractC8493c> function1, Function1<? super AsyncImagePainter.AbstractC8493c, Unit> function12, InterfaceC3070c interfaceC3070c, InterfaceC3323l interfaceC3323l, float f14, C3186j0 c3186j0, int i14, @NotNull Function3<? super InterfaceC8512k, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, int i15, int i16, int i17) {
        int iM77897b;
        int i18;
        Function1<? super AsyncImagePainter.AbstractC8493c, ? extends AsyncImagePainter.AbstractC8493c> function13;
        Function1<? super AsyncImagePainter.AbstractC8493c, Unit> function14;
        InterfaceC3070c interfaceC3070c2;
        Modifier modifier2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(10937794);
        Modifier modifier3 = (i17 & 8) != 0 ? Modifier.INSTANCE : modifier;
        Function1<? super AsyncImagePainter.AbstractC8493c, ? extends AsyncImagePainter.AbstractC8493c> function1M34538a = (i17 & 16) != 0 ? AsyncImagePainter.INSTANCE.m34538a() : function1;
        Function1<? super AsyncImagePainter.AbstractC8493c, Unit> function15 = (i17 & 32) != 0 ? null : function12;
        InterfaceC3070c interfaceC3070cM12802e = (i17 & 64) != 0 ? InterfaceC3070c.INSTANCE.m12802e() : interfaceC3070c;
        InterfaceC3323l interfaceC3323lM14107e = (i17 & 128) != 0 ? InterfaceC3323l.INSTANCE.m14107e() : interfaceC3323l;
        float f15 = (i17 & 256) != 0 ? 1.0f : f14;
        C3186j0 c3186j02 = (i17 & 512) != 0 ? null : c3186j0;
        if ((i17 & 1024) != 0) {
            iM77897b = InterfaceC26244f.INSTANCE.m77897b();
            i18 = i16 & (-15);
        } else {
            iM77897b = i14;
            i18 = i16;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(10937794, i15, i18, "coil.compose.SubcomposeAsyncImage (SubcomposeAsyncImage.kt:104)");
        }
        C57178i c57178iM34505g = AsyncImageKt.m34505g(C8513l.m34598e(obj, interfaceC3048aMo12172C, 8), interfaceC3323lM14107e, interfaceC3048aMo12172C, 8 | ((i15 >> 18) & 112));
        int i19 = i15 >> 6;
        int i24 = i15 >> 9;
        AsyncImagePainter asyncImagePainterM34558d = C8501a.m34558d(c57178iM34505g, interfaceC29139e, function1M34538a, function15, interfaceC3323lM14107e, iM77897b, interfaceC3048aMo12172C, (i19 & 7168) | (i19 & 896) | 72 | (i24 & 57344) | ((i18 << 15) & 458752), 0);
        InterfaceC59717j sizeResolver = c57178iM34505g.getSizeResolver();
        if (sizeResolver instanceof ConstraintsSizeResolver) {
            function13 = function1M34538a;
            function14 = function15;
            interfaceC3070c2 = interfaceC3070cM12802e;
            interfaceC3048aMo12172C.mo12197N(-247978567);
            Modifier modifier4 = modifier3;
            C2027m.m7517a(modifier4, interfaceC3070c2, true, C76975c.m241305b(interfaceC3048aMo12172C, -1964284792, true, new b(sizeResolver, function3, asyncImagePainterM34558d, str, interfaceC3070c2, interfaceC3323lM14107e, f15, c3186j02, i18)), interfaceC3048aMo12172C, (i24 & 14) | 3456 | ((i15 >> 15) & 112), 0);
            modifier2 = modifier4;
            interfaceC3048aMo12172C.mo12221Z();
        } else {
            interfaceC3048aMo12172C.mo12197N(-247979203);
            interfaceC3048aMo12172C.mo12197N(733328855);
            InterfaceC3321k0 interfaceC3321k0M7209j = BoxKt.m7209j(interfaceC3070cM12802e, true, interfaceC3048aMo12172C, (((((i24 & 14) | 384) | ((i15 >> 15) & 112)) >> 3) & 14) | 48);
            interfaceC3048aMo12172C.mo12197N(-1323940314);
            InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
            EnumC42771t enumC42771t = (EnumC42771t) interfaceC3048aMo12172C.mo12231e(C3448c1.m14932m());
            InterfaceC3450c3 interfaceC3450c3 = (InterfaceC3450c3) interfaceC3048aMo12172C.mo12231e(C3448c1.m14939t());
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            function13 = function1M34538a;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            function14 = function15;
            Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13980c = C3297c0.m13980c(modifier3);
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            interfaceC3048aMo12172C.mo12211U();
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            InterfaceC3323l interfaceC3323l2 = interfaceC3323lM14107e;
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7209j, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC42755d, companion.m14359c());
            C53451i3.m167457c(interfaceC3048aM167455a, enumC42771t, companion.m14360d());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3450c3, companion.m14364h());
            interfaceC3048aMo12172C.mo12280x();
            function3M13980c.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12197N(2058660585);
            InterfaceC3070c interfaceC3070c3 = interfaceC3070cM12802e;
            interfaceC3070c2 = interfaceC3070c3;
            interfaceC3323lM14107e = interfaceC3323l2;
            function3.invoke(new RealSubcomposeAsyncImageScope(C2024l.f10204a, asyncImagePainterM34558d, str, interfaceC3070c3, interfaceC3323l2, f15, c3186j02), interfaceC3048aMo12172C, Integer.valueOf(i18 & 112));
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12221Z();
            modifier2 = modifier3;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        int i25 = iM77897b;
        Function1<? super AsyncImagePainter.AbstractC8493c, ? extends AsyncImagePainter.AbstractC8493c> function16 = function13;
        interfaceC53450i2Mo12181F.mo12535a(new c(obj, str, interfaceC29139e, modifier2, function16, function14, interfaceC3070c2, interfaceC3323lM14107e, f15, c3186j02, i25, function3, i15, i16, i17));
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01e3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0102  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m34590c(@org.jetbrains.annotations.NotNull coil.compose.InterfaceC8512k r20, androidx.compose.p019ui.Modifier r21, p275h1.AbstractC31158c r22, java.lang.String r23, androidx.compose.p019ui.InterfaceC3070c r24, androidx.compose.p019ui.layout.InterfaceC3323l r25, float r26, androidx.compose.p019ui.graphics.C3186j0 r27, androidx.compose.runtime.InterfaceC3048a r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.compose.C8511j.m34590c(coil.compose.k, androidx.compose.ui.Modifier, h1.c, java.lang.String, androidx.compose.ui.c, androidx.compose.ui.layout.l, float, androidx.compose.ui.graphics.j0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Function3<InterfaceC8512k, InterfaceC3048a, Integer, Unit> m34591d(Function4<? super InterfaceC8512k, ? super AsyncImagePainter.AbstractC8493c.Loading, ? super InterfaceC3048a, ? super Integer, Unit> function4, Function4<? super InterfaceC8512k, ? super AsyncImagePainter.AbstractC8493c.Success, ? super InterfaceC3048a, ? super Integer, Unit> function42, Function4<? super InterfaceC8512k, ? super AsyncImagePainter.AbstractC8493c.Error, ? super InterfaceC3048a, ? super Integer, Unit> function43) {
        return (function4 == null && function42 == null && function43 == null) ? C8502b.f43302a.m34564a() : C76975c.m241306c(-1302781228, true, new e(function4, function42, function43));
    }
}
