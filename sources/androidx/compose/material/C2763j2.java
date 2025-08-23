package androidx.compose.material;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3082j;
import androidx.compose.p019ui.graphics.C3182i0;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3352y;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ju3.C38171b;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p226f1.InterfaceC26241c;
import p226f1.InterfaceC26242d;
import p396l2.C42753b;
import p396l2.C42759h;
import p396l2.C42765n;
import p396l2.C42774w;
import p396l2.EnumC42771t;
import p437n2.C53612b;

/* compiled from: OutlinedTextField.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a¥\u0001\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0017\u001a\u00020\u0015*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001aZ\u0010!\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002ø\u0001\u0000¢\u0006\u0004\b!\u0010\"\u001aZ\u0010(\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002ø\u0001\u0000¢\u0006\u0004\b(\u0010\"\u001a\u0083\u0001\u00105\u001a\u00020\u0003*\u00020)2\u0006\u0010*\u001a\u00020\u00152\u0006\u0010+\u001a\u00020\u00152\b\u0010-\u001a\u0004\u0018\u00010,2\b\u0010.\u001a\u0004\u0018\u00010,2\u0006\u0010/\u001a\u00020,2\b\u00100\u001a\u0004\u0018\u00010,2\b\u00101\u001a\u0004\u0018\u00010,2\u0006\u00102\u001a\u00020,2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010 \u001a\u00020\f2\u0006\u00104\u001a\u0002032\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b5\u00106\u001a&\u00108\u001a\u00020\u0000*\u00020\u00002\u0006\u00107\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0000ø\u0001\u0000¢\u0006\u0004\b8\u00109\"\u0014\u0010<\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010;\"\u001a\u0010B\u001a\u00020=8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006C"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "textField", "Lkotlin/Function1;", "placeholder", PillElement.JSON_PROPERTY_LABEL, "leading", "trailing", "", "singleLine", "", "animationProgress", "Ld1/m;", "onLabelMeasured", "border", "Landroidx/compose/foundation/layout/f1;", "paddingValues", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZFLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/f1;Landroidx/compose/runtime/a;II)V", "", UrlParamsAndKeys.originKey, "k", "(II)I", "leadingPlaceableWidth", "trailingPlaceableWidth", "textFieldPlaceableWidth", "labelPlaceableWidth", "placeholderPlaceableWidth", "Ll2/b;", "constraints", "density", "h", "(IIIIIFJFLandroidx/compose/foundation/layout/f1;)I", "leadingPlaceableHeight", "trailingPlaceableHeight", "textFieldPlaceableHeight", "labelPlaceableHeight", "placeholderPlaceableHeight", "g", "Landroidx/compose/ui/layout/c1$a;", OTUXParamsKeys.OT_UX_HEIGHT, OTUXParamsKeys.OT_UX_WIDTH, "Landroidx/compose/ui/layout/c1;", "leadingPlaceable", "trailingPlaceable", "textFieldPlaceable", "labelPlaceable", "placeholderPlaceable", "borderPlaceable", "Ll2/t;", "layoutDirection", "j", "(Landroidx/compose/ui/layout/c1$a;IILandroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;FZFLl2/t;Landroidx/compose/foundation/layout/f1;)V", "labelSize", "i", "(Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/layout/f1;)Landroidx/compose/ui/Modifier;", "Ll2/h;", "F", "OutlinedTextFieldInnerPadding", "Ll2/v;", "b", "J", "getOutlinedTextFieldTopPadding", "()J", "OutlinedTextFieldTopPadding", "material_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.j2 */
/* loaded from: classes.dex */
public final class C2763j2 {

    /* renamed from: a */
    public static final float f14801a = C42759h.m134762p(4);

    /* renamed from: b */
    public static final long f14802b = C42774w.m134876f(8);

    /* compiled from: OutlinedTextField.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.j2$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f14803d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f14804e;

        /* renamed from: f */
        public final /* synthetic */ Function3<Modifier, InterfaceC3048a, Integer, Unit> f14805f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f14806g;

        /* renamed from: h */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f14807h;

        /* renamed from: i */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f14808i;

        /* renamed from: j */
        public final /* synthetic */ boolean f14809j;

        /* renamed from: k */
        public final /* synthetic */ float f14810k;

        /* renamed from: l */
        public final /* synthetic */ Function1<C21067m, Unit> f14811l;

        /* renamed from: m */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f14812m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC2006f1 f14813n;

        /* renamed from: o */
        public final /* synthetic */ int f14814o;

        /* renamed from: p */
        public final /* synthetic */ int f14815p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Modifier modifier, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function3<? super Modifier, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function2<? super InterfaceC3048a, ? super Integer, Unit> function23, Function2<? super InterfaceC3048a, ? super Integer, Unit> function24, boolean z14, float f14, Function1<? super C21067m, Unit> function1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function25, InterfaceC2006f1 interfaceC2006f1, int i14, int i15) {
            super(2);
            this.f14803d = modifier;
            this.f14804e = function2;
            this.f14805f = function3;
            this.f14806g = function22;
            this.f14807h = function23;
            this.f14808i = function24;
            this.f14809j = z14;
            this.f14810k = f14;
            this.f14811l = function1;
            this.f14812m = function25;
            this.f14813n = interfaceC2006f1;
            this.f14814o = i14;
            this.f14815p = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2763j2.m10897a(this.f14803d, this.f14804e, this.f14805f, this.f14806g, this.f14807h, this.f14808i, this.f14809j, this.f14810k, this.f14811l, this.f14812m, this.f14813n, interfaceC3048a, C53512x1.m167679a(this.f14814o | 1), C53512x1.m167679a(this.f14815p));
        }
    }

    /* compiled from: OutlinedTextField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/c;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.j2$b */
    public static final class b extends Lambda implements Function1<InterfaceC26241c, Unit> {

        /* renamed from: d */
        public final /* synthetic */ long f14816d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2006f1 f14817e;

        /* compiled from: OutlinedTextField.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.material.j2$b$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f14818a;

            static {
                int[] iArr = new int[EnumC42771t.values().length];
                try {
                    iArr[EnumC42771t.Rtl.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f14818a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j14, InterfaceC2006f1 interfaceC2006f1) {
            super(1);
            this.f14816d = j14;
            this.f14817e = interfaceC2006f1;
        }

        /* renamed from: a */
        public final void m10908a(@NotNull InterfaceC26241c interfaceC26241c) {
            float fM61968i = C21067m.m61968i(this.f14816d);
            if (fM61968i <= 0.0f) {
                interfaceC26241c.mo77875z0();
                return;
            }
            float fMo6765w1 = interfaceC26241c.mo6765w1(C2763j2.f14801a);
            float fMo6765w12 = interfaceC26241c.mo6765w1(this.f14817e.mo7410b(interfaceC26241c.getLayoutDirection())) - fMo6765w1;
            float f14 = 2;
            float fM61968i2 = fM61968i + fMo6765w12 + (fMo6765w1 * f14);
            EnumC42771t layoutDirection = interfaceC26241c.getLayoutDirection();
            int[] iArr = a.f14818a;
            float fM61968i3 = iArr[layoutDirection.ordinal()] == 1 ? C21067m.m61968i(interfaceC26241c.mo77893d()) - fM61968i2 : C41123b.m123968f(fMo6765w12, 0.0f);
            if (iArr[interfaceC26241c.getLayoutDirection().ordinal()] == 1) {
                fM61968i2 = C21067m.m61968i(interfaceC26241c.mo77893d()) - C41123b.m123968f(fMo6765w12, 0.0f);
            }
            float f15 = fM61968i2;
            float fM61966g = C21067m.m61966g(this.f14816d);
            float f16 = (-fM61966g) / f14;
            float f17 = fM61966g / f14;
            int iM13368a = C3182i0.INSTANCE.m13368a();
            InterfaceC26242d drawContext = interfaceC26241c.getDrawContext();
            long jMo77859d = drawContext.mo77859d();
            drawContext.mo77857b().mo13211v();
            try {
                drawContext.getTransform().mo77867a(fM61968i3, f16, f15, f17, iM13368a);
                interfaceC26241c.mo77875z0();
            } finally {
                drawContext.mo77857b().mo13207n();
                drawContext.mo77860e(jMo77859d);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26241c interfaceC26241c) {
            m10908a(interfaceC26241c);
            return Unit.f159932a;
        }
    }

    /* renamed from: a */
    public static final void m10897a(@NotNull Modifier modifier, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function3<? super Modifier, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function2<? super InterfaceC3048a, ? super Integer, Unit> function23, Function2<? super InterfaceC3048a, ? super Integer, Unit> function24, boolean z14, float f14, @NotNull Function1<? super C21067m, Unit> function1, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function25, @NotNull InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        int i17;
        int i18;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2049536174);
        if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function22) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function23) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function24) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12277w(f14) ? 8388608 : 4194304;
        }
        if ((100663296 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 67108864 : 33554432;
        }
        if ((805306368 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function25) ? 536870912 : 268435456;
        }
        if ((i15 & 6) == 0) {
            i17 = i15 | (interfaceC3048aMo12172C.mo12268t(interfaceC2006f1) ? 4 : 2);
        } else {
            i17 = i15;
        }
        if ((i16 & 306783379) == 306783378 && (i17 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2049536174, i16, i17, "androidx.compose.material.OutlinedTextFieldLayout (OutlinedTextField.kt:507)");
            }
            boolean z15 = ((3670016 & i16) == 1048576) | ((234881024 & i16) == 67108864) | ((29360128 & i16) == 8388608) | ((i17 & 14) == 4);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new OutlinedTextFieldMeasurePolicy(function1, z14, f14, interfaceC2006f1);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            OutlinedTextFieldMeasurePolicy outlinedTextFieldMeasurePolicy = (OutlinedTextFieldMeasurePolicy) objMo12199O;
            EnumC42771t enumC42771t = (EnumC42771t) interfaceC3048aMo12172C.mo12231e(C3448c1.m14932m());
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
            C53451i3.m167457c(interfaceC3048aM167455a, outlinedTextFieldMeasurePolicy, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            function25.invoke(interfaceC3048aMo12172C, Integer.valueOf((i16 >> 27) & 14));
            if (function23 != null) {
                interfaceC3048aMo12172C.mo12271u(-988654503);
                Modifier modifierThen = C3352y.m14165b(Modifier.INSTANCE, "Leading").then(C2832w3.m11263e());
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12802e(), false);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierThen);
                Function0<InterfaceC3377c> function0M14357a2 = companion.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion.m14362f());
                C2024l c2024l = C2024l.f10204a;
                function23.invoke(interfaceC3048aMo12172C, Integer.valueOf((i16 >> 12) & 14));
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-988413292);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (function24 != null) {
                interfaceC3048aMo12172C.mo12271u(-988370729);
                Modifier modifierThen2 = C3352y.m14165b(Modifier.INSTANCE, "Trailing").then(C2832w3.m11263e());
                InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12802e(), false);
                int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierThen2);
                Function0<InterfaceC3377c> function0M14357a3 = companion.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a3);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7207h2, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion.m14362f());
                C2024l c2024l2 = C2024l.f10204a;
                function24.invoke(interfaceC3048aMo12172C, Integer.valueOf((i16 >> 15) & 14));
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-988127596);
                interfaceC3048aMo12172C.mo12262r();
            }
            float fM7346i = C1998d1.m7346i(interfaceC2006f1, enumC42771t);
            float fM7345h = C1998d1.m7345h(interfaceC2006f1, enumC42771t);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            if (function23 != null) {
                i18 = 0;
                fM7346i = C42759h.m134762p(C41123b.m123968f(C42759h.m134762p(fM7346i - C2832w3.m11262d()), C42759h.m134762p(0)));
            } else {
                i18 = 0;
            }
            float f15 = fM7346i;
            if (function24 != null) {
                fM7345h = C42759h.m134762p(C41123b.m123968f(C42759h.m134762p(fM7345h - C2832w3.m11262d()), C42759h.m134762p(i18)));
            }
            Modifier modifierM7352o = C1998d1.m7352o(companion2, f15, 0.0f, fM7345h, 0.0f, 10, null);
            if (function3 != null) {
                interfaceC3048aMo12172C.mo12271u(-987369863);
                function3.invoke(C3352y.m14165b(companion2, "Hint").then(modifierM7352o), interfaceC3048aMo12172C, Integer.valueOf((i16 >> 3) & 112));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-987282412);
                interfaceC3048aMo12172C.mo12262r();
            }
            Modifier modifierThen3 = C3352y.m14165b(companion2, "TextField").then(modifierM7352o);
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h3 = BoxKt.m7207h(companion3.m12812o(), true);
            int iM167445a4 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048aMo12172C, modifierThen3);
            Function0<InterfaceC3377c> function0M14357a4 = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a4);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7207h3, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion.m14358b();
            if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
            }
            C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion.m14362f());
            C2024l c2024l3 = C2024l.f10204a;
            function2.invoke(interfaceC3048aMo12172C, Integer.valueOf((i16 >> 3) & 14));
            interfaceC3048aMo12172C.mo12244l();
            if (function22 != null) {
                interfaceC3048aMo12172C.mo12271u(-987052578);
                Modifier modifierM14165b = C3352y.m14165b(companion2, "Label");
                InterfaceC3321k0 interfaceC3321k0M7207h4 = BoxKt.m7207h(companion3.m12812o(), false);
                int iM167445a5 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i5 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f5 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM14165b);
                Function0<InterfaceC3377c> function0M14357a5 = companion.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a5);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a5 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC3321k0M7207h4, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC53486rMo12239i5, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b5 = companion.m14358b();
                if (interfaceC3048aM167455a5.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a5.mo12199O(), Integer.valueOf(iM167445a5))) {
                    interfaceC3048aM167455a5.mo12187I(Integer.valueOf(iM167445a5));
                    interfaceC3048aM167455a5.mo12235g(Integer.valueOf(iM167445a5), function2M14358b5);
                }
                C53451i3.m167457c(interfaceC3048aM167455a5, modifierM12883f5, companion.m14362f());
                function22.invoke(interfaceC3048aMo12172C, Integer.valueOf((i16 >> 9) & 14));
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-986969932);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(modifier, function2, function3, function22, function23, function24, z14, f14, function1, function25, interfaceC2006f1, i14, i15));
        }
    }

    /* renamed from: g */
    public static final int m10903g(int i14, int i15, int i16, int i17, int i18, float f14, long j14, float f15, InterfaceC2006f1 interfaceC2006f1) {
        int iMax = Math.max(i16, Math.max(i18, C53612b.m168074c(i17, 0, f14)));
        float top = interfaceC2006f1.getTop() * f15;
        return Math.max(C42753b.m134728m(j14), Math.max(i14, Math.max(i15, C38171b.m114355d(C53612b.m168073b(top, Math.max(top, i17 / 2.0f), f14) + iMax + (interfaceC2006f1.getBottom() * f15)))));
    }

    /* renamed from: h */
    public static final int m10904h(int i14, int i15, int i16, int i17, int i18, float f14, long j14, float f15, InterfaceC2006f1 interfaceC2006f1) {
        int iMax = i14 + Math.max(i16, Math.max(C53612b.m168074c(i17, 0, f14), i18)) + i15;
        EnumC42771t enumC42771t = EnumC42771t.Ltr;
        return Math.max(iMax, Math.max(C38171b.m114355d((i17 + (C42759h.m134762p(interfaceC2006f1.mo7410b(enumC42771t) + interfaceC2006f1.mo7411c(enumC42771t)) * f15)) * f14), C42753b.m134729n(j14)));
    }

    @NotNull
    /* renamed from: i */
    public static final Modifier m10905i(@NotNull Modifier modifier, long j14, @NotNull InterfaceC2006f1 interfaceC2006f1) {
        return C3082j.m12849d(modifier, new b(j14, interfaceC2006f1));
    }

    /* renamed from: j */
    public static final void m10906j(AbstractC3298c1.a aVar, int i14, int i15, AbstractC3298c1 abstractC3298c1, AbstractC3298c1 abstractC3298c12, AbstractC3298c1 abstractC3298c13, AbstractC3298c1 abstractC3298c14, AbstractC3298c1 abstractC3298c15, AbstractC3298c1 abstractC3298c16, float f14, boolean z14, float f15, EnumC42771t enumC42771t, InterfaceC2006f1 interfaceC2006f1) {
        int iM114355d = C38171b.m114355d(interfaceC2006f1.getTop() * f15);
        int iM114355d2 = C38171b.m114355d(C1998d1.m7346i(interfaceC2006f1, enumC42771t) * f15);
        float fM11262d = C2832w3.m11262d() * f15;
        if (abstractC3298c1 != null) {
            AbstractC3298c1.a.m14006m(aVar, abstractC3298c1, 0, InterfaceC3070c.INSTANCE.m12806i().mo12814a(abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), i14), 0.0f, 4, null);
        }
        if (abstractC3298c12 != null) {
            AbstractC3298c1.a.m14006m(aVar, abstractC3298c12, i15 - abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), InterfaceC3070c.INSTANCE.m12806i().mo12814a(abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), i14), 0.0f, 4, null);
        }
        if (abstractC3298c14 != null) {
            AbstractC3298c1.a.m14006m(aVar, abstractC3298c14, C38171b.m114355d(abstractC3298c1 == null ? 0.0f : (C2832w3.m11268j(abstractC3298c1) - fM11262d) * (1 - f14)) + iM114355d2, C53612b.m168074c(z14 ? InterfaceC3070c.INSTANCE.m12806i().mo12814a(abstractC3298c14.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), i14) : iM114355d, -(abstractC3298c14.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() / 2), f14), 0.0f, 4, null);
        }
        AbstractC3298c1.a.m14006m(aVar, abstractC3298c13, C2832w3.m11268j(abstractC3298c1), Math.max(z14 ? InterfaceC3070c.INSTANCE.m12806i().mo12814a(abstractC3298c13.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), i14) : iM114355d, C2832w3.m11267i(abstractC3298c14) / 2), 0.0f, 4, null);
        if (abstractC3298c15 != null) {
            if (z14) {
                iM114355d = InterfaceC3070c.INSTANCE.m12806i().mo12814a(abstractC3298c15.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), i14);
            }
            AbstractC3298c1.a.m14006m(aVar, abstractC3298c15, C2832w3.m11268j(abstractC3298c1), Math.max(iM114355d, C2832w3.m11267i(abstractC3298c14) / 2), 0.0f, 4, null);
        }
        AbstractC3298c1.a.m14005k(aVar, abstractC3298c16, C42765n.INSTANCE.m134818a(), 0.0f, 2, null);
    }

    /* renamed from: k */
    public static final int m10907k(int i14, int i15) {
        return i14 == Integer.MAX_VALUE ? i14 : i14 - i15;
    }
}
