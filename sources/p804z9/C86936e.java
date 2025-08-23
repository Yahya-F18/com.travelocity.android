package p804z9;

import android.graphics.Matrix;
import android.graphics.Typeface;
import androidx.compose.foundation.C1965l;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3157c;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import androidx.compose.p019ui.layout.C3313h1;
import androidx.compose.p019ui.layout.InterfaceC3323l;
import androidx.compose.runtime.InterfaceC3048a;
import com.airbnb.lottie.C8619h;
import com.airbnb.lottie.EnumC8638q0;
import com.airbnb.lottie.LottieDrawable;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Map;
import ju3.C38171b;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p165d1.C21068n;
import p226f1.InterfaceC26244f;
import p315ia.C33944h;
import p396l2.C42759h;
import p396l2.C42765n;
import p396l2.C42770s;

/* compiled from: LottieAnimation.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a¥\u0001\u0010\u001a\u001a\u00020\u00192\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00072\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0015H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001aÕ\u0001\u0010$\u001a\u00020\u00192\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u001c\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u00072\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010#\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00072\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0015H\u0007¢\u0006\u0004\b$\u0010%\u001a\"\u0010*\u001a\u00020)*\u00020&2\u0006\u0010(\u001a\u00020'H\u0082\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b*\u0010+\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006,"}, m122960d2 = {"Lcom/airbnb/lottie/h;", "composition", "Lkotlin/Function0;", "", "progress", "Landroidx/compose/ui/Modifier;", "modifier", "", "outlineMasksAndMattes", "applyOpacityToLayers", "enableMergePaths", "Lcom/airbnb/lottie/q0;", "renderMode", "maintainOriginalImageBounds", "Lz9/l;", "dynamicProperties", "Landroidx/compose/ui/c;", "alignment", "Landroidx/compose/ui/layout/l;", "contentScale", "clipToCompositionBounds", "", "", "Landroid/graphics/Typeface;", "fontMap", "", "b", "(Lcom/airbnb/lottie/h;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZZZLcom/airbnb/lottie/q0;ZLz9/l;Landroidx/compose/ui/c;Landroidx/compose/ui/layout/l;ZLjava/util/Map;Landroidx/compose/runtime/a;III)V", "isPlaying", "restartOnPlay", "Lz9/h;", "clipSpec", "speed", "", "iterations", "reverseOnRepeat", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/airbnb/lottie/h;Landroidx/compose/ui/Modifier;ZZLz9/h;FIZZZLcom/airbnb/lottie/q0;ZZLz9/l;Landroidx/compose/ui/c;Landroidx/compose/ui/layout/l;ZLjava/util/Map;Landroidx/compose/runtime/a;III)V", "Ld1/m;", "Landroidx/compose/ui/layout/h1;", "scale", "Ll2/r;", "j", "(JJ)J", "lottie-compose_release"}, m122961k = 2, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: z9.e */
/* loaded from: classes12.dex */
public final class C86936e {

    /* compiled from: LottieAnimation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: z9.e$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C8619h f359006d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Float> f359007e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f359008f;

        /* renamed from: g */
        public final /* synthetic */ boolean f359009g;

        /* renamed from: h */
        public final /* synthetic */ boolean f359010h;

        /* renamed from: i */
        public final /* synthetic */ boolean f359011i;

        /* renamed from: j */
        public final /* synthetic */ EnumC8638q0 f359012j;

        /* renamed from: k */
        public final /* synthetic */ boolean f359013k;

        /* renamed from: l */
        public final /* synthetic */ C86943l f359014l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC3070c f359015m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC3323l f359016n;

        /* renamed from: o */
        public final /* synthetic */ boolean f359017o;

        /* renamed from: p */
        public final /* synthetic */ Map<String, Typeface> f359018p;

        /* renamed from: q */
        public final /* synthetic */ int f359019q;

        /* renamed from: r */
        public final /* synthetic */ int f359020r;

        /* renamed from: s */
        public final /* synthetic */ int f359021s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C8619h c8619h, Function0<Float> function0, Modifier modifier, boolean z14, boolean z15, boolean z16, EnumC8638q0 enumC8638q0, boolean z17, C86943l c86943l, InterfaceC3070c interfaceC3070c, InterfaceC3323l interfaceC3323l, boolean z18, Map<String, ? extends Typeface> map, int i14, int i15, int i16) {
            super(2);
            this.f359006d = c8619h;
            this.f359007e = function0;
            this.f359008f = modifier;
            this.f359009g = z14;
            this.f359010h = z15;
            this.f359011i = z16;
            this.f359012j = enumC8638q0;
            this.f359013k = z17;
            this.f359014l = c86943l;
            this.f359015m = interfaceC3070c;
            this.f359016n = interfaceC3323l;
            this.f359017o = z18;
            this.f359018p = map;
            this.f359019q = i14;
            this.f359020r = i15;
            this.f359021s = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C86936e.m272834b(this.f359006d, this.f359007e, this.f359008f, this.f359009g, this.f359010h, this.f359011i, this.f359012j, this.f359013k, this.f359014l, this.f359015m, this.f359016n, this.f359017o, this.f359018p, interfaceC3048a, this.f359019q | 1, this.f359020r, this.f359021s);
        }
    }

    /* compiled from: LottieAnimation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: z9.e$b */
    public static final class b extends Lambda implements Function1<InterfaceC26244f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C8619h f359022d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC3323l f359023e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC3070c f359024f;

        /* renamed from: g */
        public final /* synthetic */ Matrix f359025g;

        /* renamed from: h */
        public final /* synthetic */ LottieDrawable f359026h;

        /* renamed from: i */
        public final /* synthetic */ boolean f359027i;

        /* renamed from: j */
        public final /* synthetic */ EnumC8638q0 f359028j;

        /* renamed from: k */
        public final /* synthetic */ Map<String, Typeface> f359029k;

        /* renamed from: l */
        public final /* synthetic */ C86943l f359030l;

        /* renamed from: m */
        public final /* synthetic */ boolean f359031m;

        /* renamed from: n */
        public final /* synthetic */ boolean f359032n;

        /* renamed from: o */
        public final /* synthetic */ boolean f359033o;

        /* renamed from: p */
        public final /* synthetic */ boolean f359034p;

        /* renamed from: q */
        public final /* synthetic */ Function0<Float> f359035q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC53449i1<C86943l> f359036r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(C8619h c8619h, InterfaceC3323l interfaceC3323l, InterfaceC3070c interfaceC3070c, Matrix matrix, LottieDrawable lottieDrawable, boolean z14, EnumC8638q0 enumC8638q0, Map<String, ? extends Typeface> map, C86943l c86943l, boolean z15, boolean z16, boolean z17, boolean z18, Function0<Float> function0, InterfaceC53449i1<C86943l> interfaceC53449i1) {
            super(1);
            this.f359022d = c8619h;
            this.f359023e = interfaceC3323l;
            this.f359024f = interfaceC3070c;
            this.f359025g = matrix;
            this.f359026h = lottieDrawable;
            this.f359027i = z14;
            this.f359028j = enumC8638q0;
            this.f359029k = map;
            this.f359030l = c86943l;
            this.f359031m = z15;
            this.f359032n = z16;
            this.f359033o = z17;
            this.f359034p = z18;
            this.f359035q = function0;
            this.f359036r = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f) {
            invoke2(interfaceC26244f);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC26244f Canvas) {
            Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
            C8619h c8619h = this.f359022d;
            InterfaceC3323l interfaceC3323l = this.f359023e;
            InterfaceC3070c interfaceC3070c = this.f359024f;
            Matrix matrix = this.f359025g;
            LottieDrawable lottieDrawable = this.f359026h;
            boolean z14 = this.f359027i;
            EnumC8638q0 enumC8638q0 = this.f359028j;
            Map<String, Typeface> map = this.f359029k;
            C86943l c86943l = this.f359030l;
            boolean z15 = this.f359031m;
            boolean z16 = this.f359032n;
            boolean z17 = this.f359033o;
            boolean z18 = this.f359034p;
            Function0<Float> function0 = this.f359035q;
            InterfaceC53449i1<C86943l> interfaceC53449i1 = this.f359036r;
            InterfaceC3162d0 interfaceC3162d0Mo77857b = Canvas.getDrawContext().mo77857b();
            long jM61976a = C21068n.m61976a(c8619h.m34848b().width(), c8619h.m34848b().height());
            long jM134851a = C42770s.m134851a(C38171b.m114355d(C21067m.m61968i(Canvas.mo77893d())), C38171b.m114355d(C21067m.m61966g(Canvas.mo77893d())));
            long jMo14102a = interfaceC3323l.mo14102a(jM61976a, Canvas.mo77893d());
            long jMo12797a = interfaceC3070c.mo12797a(C86936e.m272842j(jM61976a, jMo14102a), jM134851a, Canvas.getLayoutDirection());
            matrix.reset();
            matrix.preTranslate(C42765n.m134810j(jMo12797a), C42765n.m134811k(jMo12797a));
            matrix.preScale(C3313h1.m14067b(jMo14102a), C3313h1.m14068c(jMo14102a));
            lottieDrawable.m34831z(z14);
            lottieDrawable.m34766E0(enumC8638q0);
            lottieDrawable.m34806k0(c8619h);
            lottieDrawable.m34809n0(map);
            if (c86943l != C86936e.m272835c(interfaceC53449i1)) {
                C86943l c86943lM272835c = C86936e.m272835c(interfaceC53449i1);
                if (c86943lM272835c != null) {
                    c86943lM272835c.m272885b(lottieDrawable);
                }
                if (c86943l != null) {
                    c86943l.m272884a(lottieDrawable);
                }
                C86936e.m272836d(interfaceC53449i1, c86943l);
            }
            lottieDrawable.m34760B0(z15);
            lottieDrawable.m34804i0(z16);
            lottieDrawable.m34818s0(z17);
            lottieDrawable.m34805j0(z18);
            lottieDrawable.m34764D0(function0.invoke().floatValue());
            lottieDrawable.setBounds(0, 0, c8619h.m34848b().width(), c8619h.m34848b().height());
            lottieDrawable.m34827x(C3157c.m13233d(interfaceC3162d0Mo77857b), matrix);
        }
    }

    /* compiled from: LottieAnimation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: z9.e$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C8619h f359037d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Float> f359038e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f359039f;

        /* renamed from: g */
        public final /* synthetic */ boolean f359040g;

        /* renamed from: h */
        public final /* synthetic */ boolean f359041h;

        /* renamed from: i */
        public final /* synthetic */ boolean f359042i;

        /* renamed from: j */
        public final /* synthetic */ EnumC8638q0 f359043j;

        /* renamed from: k */
        public final /* synthetic */ boolean f359044k;

        /* renamed from: l */
        public final /* synthetic */ C86943l f359045l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC3070c f359046m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC3323l f359047n;

        /* renamed from: o */
        public final /* synthetic */ boolean f359048o;

        /* renamed from: p */
        public final /* synthetic */ Map<String, Typeface> f359049p;

        /* renamed from: q */
        public final /* synthetic */ int f359050q;

        /* renamed from: r */
        public final /* synthetic */ int f359051r;

        /* renamed from: s */
        public final /* synthetic */ int f359052s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(C8619h c8619h, Function0<Float> function0, Modifier modifier, boolean z14, boolean z15, boolean z16, EnumC8638q0 enumC8638q0, boolean z17, C86943l c86943l, InterfaceC3070c interfaceC3070c, InterfaceC3323l interfaceC3323l, boolean z18, Map<String, ? extends Typeface> map, int i14, int i15, int i16) {
            super(2);
            this.f359037d = c8619h;
            this.f359038e = function0;
            this.f359039f = modifier;
            this.f359040g = z14;
            this.f359041h = z15;
            this.f359042i = z16;
            this.f359043j = enumC8638q0;
            this.f359044k = z17;
            this.f359045l = c86943l;
            this.f359046m = interfaceC3070c;
            this.f359047n = interfaceC3323l;
            this.f359048o = z18;
            this.f359049p = map;
            this.f359050q = i14;
            this.f359051r = i15;
            this.f359052s = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C86936e.m272834b(this.f359037d, this.f359038e, this.f359039f, this.f359040g, this.f359041h, this.f359042i, this.f359043j, this.f359044k, this.f359045l, this.f359046m, this.f359047n, this.f359048o, this.f359049p, interfaceC3048a, this.f359050q | 1, this.f359051r, this.f359052s);
        }
    }

    /* compiled from: LottieAnimation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: z9.e$d */
    public static final class d extends Lambda implements Function0<Float> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC86937f f359053d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC86937f interfaceC86937f) {
            super(0);
            this.f359053d = interfaceC86937f;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Float invoke() {
            return Float.valueOf(C86936e.m272837e(this.f359053d));
        }
    }

    /* compiled from: LottieAnimation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: z9.e$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C8619h f359054d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f359055e;

        /* renamed from: f */
        public final /* synthetic */ boolean f359056f;

        /* renamed from: g */
        public final /* synthetic */ boolean f359057g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC86939h f359058h;

        /* renamed from: i */
        public final /* synthetic */ float f359059i;

        /* renamed from: j */
        public final /* synthetic */ int f359060j;

        /* renamed from: k */
        public final /* synthetic */ boolean f359061k;

        /* renamed from: l */
        public final /* synthetic */ boolean f359062l;

        /* renamed from: m */
        public final /* synthetic */ boolean f359063m;

        /* renamed from: n */
        public final /* synthetic */ EnumC8638q0 f359064n;

        /* renamed from: o */
        public final /* synthetic */ boolean f359065o;

        /* renamed from: p */
        public final /* synthetic */ boolean f359066p;

        /* renamed from: q */
        public final /* synthetic */ C86943l f359067q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC3070c f359068r;

        /* renamed from: s */
        public final /* synthetic */ InterfaceC3323l f359069s;

        /* renamed from: t */
        public final /* synthetic */ boolean f359070t;

        /* renamed from: u */
        public final /* synthetic */ Map<String, Typeface> f359071u;

        /* renamed from: v */
        public final /* synthetic */ int f359072v;

        /* renamed from: w */
        public final /* synthetic */ int f359073w;

        /* renamed from: x */
        public final /* synthetic */ int f359074x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(C8619h c8619h, Modifier modifier, boolean z14, boolean z15, AbstractC86939h abstractC86939h, float f14, int i14, boolean z16, boolean z17, boolean z18, EnumC8638q0 enumC8638q0, boolean z19, boolean z24, C86943l c86943l, InterfaceC3070c interfaceC3070c, InterfaceC3323l interfaceC3323l, boolean z25, Map<String, ? extends Typeface> map, int i15, int i16, int i17) {
            super(2);
            this.f359054d = c8619h;
            this.f359055e = modifier;
            this.f359056f = z14;
            this.f359057g = z15;
            this.f359058h = abstractC86939h;
            this.f359059i = f14;
            this.f359060j = i14;
            this.f359061k = z16;
            this.f359062l = z17;
            this.f359063m = z18;
            this.f359064n = enumC8638q0;
            this.f359065o = z19;
            this.f359066p = z24;
            this.f359067q = c86943l;
            this.f359068r = interfaceC3070c;
            this.f359069s = interfaceC3323l;
            this.f359070t = z25;
            this.f359071u = map;
            this.f359072v = i15;
            this.f359073w = i16;
            this.f359074x = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C86936e.m272833a(this.f359054d, this.f359055e, this.f359056f, this.f359057g, this.f359058h, this.f359059i, this.f359060j, this.f359061k, this.f359062l, this.f359063m, this.f359064n, this.f359065o, this.f359066p, this.f359067q, this.f359068r, this.f359069s, this.f359070t, this.f359071u, interfaceC3048a, this.f359072v | 1, this.f359073w, this.f359074x);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0199 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x019a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m272833a(com.airbnb.lottie.C8619h r27, androidx.compose.p019ui.Modifier r28, boolean r29, boolean r30, p804z9.AbstractC86939h r31, float r32, int r33, boolean r34, boolean r35, boolean r36, com.airbnb.lottie.EnumC8638q0 r37, boolean r38, boolean r39, p804z9.C86943l r40, androidx.compose.p019ui.InterfaceC3070c r41, androidx.compose.p019ui.layout.InterfaceC3323l r42, boolean r43, java.util.Map<java.lang.String, ? extends android.graphics.Typeface> r44, androidx.compose.runtime.InterfaceC3048a r45, int r46, int r47, int r48) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p804z9.C86936e.m272833a(com.airbnb.lottie.h, androidx.compose.ui.Modifier, boolean, boolean, z9.h, float, int, boolean, boolean, boolean, com.airbnb.lottie.q0, boolean, boolean, z9.l, androidx.compose.ui.c, androidx.compose.ui.layout.l, boolean, java.util.Map, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: b */
    public static final void m272834b(C8619h c8619h, @NotNull Function0<Float> progress, Modifier modifier, boolean z14, boolean z15, boolean z16, EnumC8638q0 enumC8638q0, boolean z17, C86943l c86943l, InterfaceC3070c interfaceC3070c, InterfaceC3323l interfaceC3323l, boolean z18, Map<String, ? extends Typeface> map, InterfaceC3048a interfaceC3048a, int i14, int i15, int i16) {
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(progress, "progress");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(185150686);
        Modifier modifier2 = (i16 & 4) != 0 ? Modifier.INSTANCE : modifier;
        boolean z19 = (i16 & 8) != 0 ? false : z14;
        boolean z24 = (i16 & 16) != 0 ? false : z15;
        boolean z25 = (i16 & 32) != 0 ? false : z16;
        EnumC8638q0 enumC8638q02 = (i16 & 64) != 0 ? EnumC8638q0.AUTOMATIC : enumC8638q0;
        boolean z26 = (i16 & 128) != 0 ? false : z17;
        C86943l c86943l2 = (i16 & 256) != 0 ? null : c86943l;
        InterfaceC3070c interfaceC3070cM12802e = (i16 & 512) != 0 ? InterfaceC3070c.INSTANCE.m12802e() : interfaceC3070c;
        InterfaceC3323l interfaceC3323lM14107e = (i16 & 1024) != 0 ? InterfaceC3323l.INSTANCE.m14107e() : interfaceC3323l;
        boolean z27 = (i16 & 2048) != 0 ? true : z18;
        Map<String, ? extends Typeface> map2 = (i16 & 4096) != 0 ? null : map;
        interfaceC3048aMo12172C.mo12197N(-3687241);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = new LottieDrawable();
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        interfaceC3048aMo12172C.mo12221Z();
        LottieDrawable lottieDrawable = (LottieDrawable) objMo12199O;
        interfaceC3048aMo12172C.mo12197N(-3687241);
        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new Matrix();
            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
        }
        interfaceC3048aMo12172C.mo12221Z();
        Matrix matrix = (Matrix) objMo12199O2;
        interfaceC3048aMo12172C.mo12197N(-3687241);
        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O3 == companion.m12453a()) {
            objMo12199O3 = C53513x2.m167685f(null, null, 2, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
        }
        interfaceC3048aMo12172C.mo12221Z();
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O3;
        interfaceC3048aMo12172C.mo12197N(185151463);
        if (c8619h == null || c8619h.m34850d() == 0.0f) {
            InterfaceC3070c interfaceC3070c2 = interfaceC3070cM12802e;
            InterfaceC3323l interfaceC3323l2 = interfaceC3323lM14107e;
            boolean z28 = z24;
            Map<String, ? extends Typeface> map3 = map2;
            boolean z29 = z27;
            interfaceC3048aMo12172C.mo12221Z();
            InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
            if (interfaceC53450i2Mo12181F == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC53450i2Mo12181F.mo12535a(new a(c8619h, progress, modifier2, z19, z28, z25, enumC8638q02, z26, c86943l2, interfaceC3070c2, interfaceC3323l2, z29, map3, i14, i15, i16));
            }
            BoxKt.m7200a(modifier2, interfaceC3048a2, (i14 >> 6) & 14);
            return;
        }
        interfaceC3048aMo12172C.mo12221Z();
        float fM101008e = C33944h.m101008e();
        Modifier modifierM7589x = C2043r1.m7589x(modifier2, C42759h.m134762p(c8619h.m34848b().width() / fM101008e), C42759h.m134762p(c8619h.m34848b().height() / fM101008e));
        InterfaceC3323l interfaceC3323l3 = interfaceC3323lM14107e;
        boolean z34 = z19;
        boolean z35 = z25;
        InterfaceC3070c interfaceC3070c3 = interfaceC3070cM12802e;
        C86943l c86943l3 = c86943l2;
        EnumC8638q0 enumC8638q03 = enumC8638q02;
        Map<String, ? extends Typeface> map4 = map2;
        boolean z36 = z26;
        Modifier modifier3 = modifier2;
        b bVar = new b(c8619h, interfaceC3323l3, interfaceC3070c3, matrix, lottieDrawable, z35, enumC8638q03, map4, c86943l3, z34, z24, z36, z27, progress, interfaceC53449i1);
        boolean z37 = z24;
        boolean z38 = z27;
        C1965l.m7193a(modifierM7589x, bVar, interfaceC3048aMo12172C, 0);
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 == null) {
            return;
        }
        interfaceC53450i2Mo12181F2.mo12535a(new c(c8619h, progress, modifier3, z34, z37, z35, enumC8638q03, z36, c86943l3, interfaceC3070c3, interfaceC3323l3, z38, map4, i14, i15, i16));
    }

    /* renamed from: c */
    public static final C86943l m272835c(InterfaceC53449i1<C86943l> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: d */
    public static final void m272836d(InterfaceC53449i1<C86943l> interfaceC53449i1, C86943l c86943l) {
        interfaceC53449i1.setValue(c86943l);
    }

    /* renamed from: e */
    public static final float m272837e(InterfaceC86937f interfaceC86937f) {
        return interfaceC86937f.getValue().floatValue();
    }

    /* renamed from: j */
    public static final long m272842j(long j14, long j15) {
        return C42770s.m134851a((int) (C21067m.m61968i(j14) * C3313h1.m14067b(j15)), (int) (C21067m.m61966g(j14) * C3313h1.m14068c(j15)));
    }
}
