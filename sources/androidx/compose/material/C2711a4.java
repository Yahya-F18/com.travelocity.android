package androidx.compose.material;

import androidx.compose.foundation.text.C2574m;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.InterfaceC3202n0;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.Map;
import kotlin.AbstractC53500u1;
import kotlin.AbstractC7402n;
import kotlin.C53482q;
import kotlin.C53493s2;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C7423y;
import kotlin.FontWeight;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p307i2.C33520k;
import p724x1.C81400d;
import p724x1.TextLayoutResult;
import p724x1.TextStyle;

/* compiled from: Text.kt */
@Metadata(m122959d1 = {"\u0000\u0084\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aÒ\u0001\u0010!\u001a\u00020\u001d2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00182\u0016\b\u0002\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001b2\b\b\u0002\u0010 \u001a\u00020\u001fH\u0007ø\u0001\u0000¢\u0006\u0004\b!\u0010\"\u001aÆ\u0001\u0010#\u001a\u00020\u001d2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001b2\b\b\u0002\u0010 \u001a\u00020\u001fH\u0007ø\u0001\u0000¢\u0006\u0004\b#\u0010$\u001aæ\u0001\u0010)\u001a\u00020\u001d2\u0006\u0010\u0001\u001a\u00020%2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00182\u0014\b\u0002\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020'0&2\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001b2\b\b\u0002\u0010 \u001a\u00020\u001fH\u0007ø\u0001\u0000¢\u0006\u0004\b)\u0010*\u001a%\u0010.\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u001f2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001d0,H\u0007¢\u0006\u0004\b.\u0010/\"\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020\u001f008\u0006¢\u0006\f\n\u0004\b.\u00101\u001a\u0004\b2\u00103\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00065"}, m122960d2 = {"", TextNodeElement.JSON_PROPERTY_TEXT, "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/Color;", "color", "Ll2/v;", OTUXParamsKeys.OT_UX_FONT_SIZE, "Lc2/y;", "fontStyle", "Lc2/d0;", "fontWeight", "Lc2/n;", "fontFamily", "letterSpacing", "Li2/k;", "textDecoration", "Li2/j;", "textAlign", "lineHeight", "Li2/t;", HeadingElement.JSON_PROPERTY_OVERFLOW, "", "softWrap", "", "maxLines", "minLines", "Lkotlin/Function1;", "Lx1/o0;", "", "onTextLayout", "Lx1/v0;", "style", "b", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;JJLc2/y;Lc2/d0;Lc2/n;JLi2/k;Li2/j;JIZIILkotlin/jvm/functions/Function1;Lx1/v0;Landroidx/compose/runtime/a;III)V", "d", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;JJLc2/y;Lc2/d0;Lc2/n;JLi2/k;Li2/j;JIZILkotlin/jvm/functions/Function1;Lx1/v0;Landroidx/compose/runtime/a;III)V", "Lx1/d;", "", "Landroidx/compose/foundation/text/m;", "inlineContent", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lx1/d;Landroidx/compose/ui/Modifier;JJLc2/y;Lc2/d0;Lc2/n;JLi2/k;Li2/j;JIZIILjava/util/Map;Lkotlin/jvm/functions/Function1;Lx1/v0;Landroidx/compose/runtime/a;III)V", "value", "Lkotlin/Function0;", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/v0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Ln0/u1;", "Ln0/u1;", "e", "()Ln0/u1;", "LocalTextStyle", "material_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.a4 */
/* loaded from: classes.dex */
public final class C2711a4 {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<TextStyle> f14024a = C53482q.m167587c(C53493s2.m167633t(), a.f14025d);

    /* compiled from: Text.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lx1/v0;", "g", "()Lx1/v0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.a4$a */
    public static final class a extends Lambda implements Function0<TextStyle> {

        /* renamed from: d */
        public static final a f14025d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final TextStyle invoke() {
            return C2729d4.m10760b();
        }
    }

    /* compiled from: Text.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.a4$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TextStyle f14026d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f14027e;

        /* renamed from: f */
        public final /* synthetic */ int f14028f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(TextStyle textStyle, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14) {
            super(2);
            this.f14026d = textStyle;
            this.f14027e = function2;
            this.f14028f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2711a4.m10602a(this.f14026d, this.f14027e, interfaceC3048a, C53512x1.m167679a(this.f14028f | 1));
        }
    }

    /* compiled from: Text.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.a4$c */
    public static final class c implements InterfaceC3202n0 {

        /* renamed from: a */
        public final /* synthetic */ long f14029a;

        public c(long j14) {
            this.f14029a = j14;
        }

        @Override // androidx.compose.p019ui.graphics.InterfaceC3202n0
        /* renamed from: a */
        public final long mo10608a() {
            return this.f14029a;
        }
    }

    /* compiled from: Text.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.a4$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f14030d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f14031e;

        /* renamed from: f */
        public final /* synthetic */ long f14032f;

        /* renamed from: g */
        public final /* synthetic */ long f14033g;

        /* renamed from: h */
        public final /* synthetic */ C7423y f14034h;

        /* renamed from: i */
        public final /* synthetic */ FontWeight f14035i;

        /* renamed from: j */
        public final /* synthetic */ AbstractC7402n f14036j;

        /* renamed from: k */
        public final /* synthetic */ long f14037k;

        /* renamed from: l */
        public final /* synthetic */ C33520k f14038l;

        /* renamed from: m */
        public final /* synthetic */ C33519j f14039m;

        /* renamed from: n */
        public final /* synthetic */ long f14040n;

        /* renamed from: o */
        public final /* synthetic */ int f14041o;

        /* renamed from: p */
        public final /* synthetic */ boolean f14042p;

        /* renamed from: q */
        public final /* synthetic */ int f14043q;

        /* renamed from: r */
        public final /* synthetic */ int f14044r;

        /* renamed from: s */
        public final /* synthetic */ Function1<TextLayoutResult, Unit> f14045s;

        /* renamed from: t */
        public final /* synthetic */ TextStyle f14046t;

        /* renamed from: u */
        public final /* synthetic */ int f14047u;

        /* renamed from: v */
        public final /* synthetic */ int f14048v;

        /* renamed from: w */
        public final /* synthetic */ int f14049w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(String str, Modifier modifier, long j14, long j15, C7423y c7423y, FontWeight fontWeight, AbstractC7402n abstractC7402n, long j16, C33520k c33520k, C33519j c33519j, long j17, int i14, boolean z14, int i15, int i16, Function1<? super TextLayoutResult, Unit> function1, TextStyle textStyle, int i17, int i18, int i19) {
            super(2);
            this.f14030d = str;
            this.f14031e = modifier;
            this.f14032f = j14;
            this.f14033g = j15;
            this.f14034h = c7423y;
            this.f14035i = fontWeight;
            this.f14036j = abstractC7402n;
            this.f14037k = j16;
            this.f14038l = c33520k;
            this.f14039m = c33519j;
            this.f14040n = j17;
            this.f14041o = i14;
            this.f14042p = z14;
            this.f14043q = i15;
            this.f14044r = i16;
            this.f14045s = function1;
            this.f14046t = textStyle;
            this.f14047u = i17;
            this.f14048v = i18;
            this.f14049w = i19;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2711a4.m10603b(this.f14030d, this.f14031e, this.f14032f, this.f14033g, this.f14034h, this.f14035i, this.f14036j, this.f14037k, this.f14038l, this.f14039m, this.f14040n, this.f14041o, this.f14042p, this.f14043q, this.f14044r, this.f14045s, this.f14046t, interfaceC3048a, C53512x1.m167679a(this.f14047u | 1), C53512x1.m167679a(this.f14048v), this.f14049w);
        }
    }

    /* compiled from: Text.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.a4$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f14051d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f14052e;

        /* renamed from: f */
        public final /* synthetic */ long f14053f;

        /* renamed from: g */
        public final /* synthetic */ long f14054g;

        /* renamed from: h */
        public final /* synthetic */ C7423y f14055h;

        /* renamed from: i */
        public final /* synthetic */ FontWeight f14056i;

        /* renamed from: j */
        public final /* synthetic */ AbstractC7402n f14057j;

        /* renamed from: k */
        public final /* synthetic */ long f14058k;

        /* renamed from: l */
        public final /* synthetic */ C33520k f14059l;

        /* renamed from: m */
        public final /* synthetic */ C33519j f14060m;

        /* renamed from: n */
        public final /* synthetic */ long f14061n;

        /* renamed from: o */
        public final /* synthetic */ int f14062o;

        /* renamed from: p */
        public final /* synthetic */ boolean f14063p;

        /* renamed from: q */
        public final /* synthetic */ int f14064q;

        /* renamed from: r */
        public final /* synthetic */ Function1<TextLayoutResult, Unit> f14065r;

        /* renamed from: s */
        public final /* synthetic */ TextStyle f14066s;

        /* renamed from: t */
        public final /* synthetic */ int f14067t;

        /* renamed from: u */
        public final /* synthetic */ int f14068u;

        /* renamed from: v */
        public final /* synthetic */ int f14069v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(String str, Modifier modifier, long j14, long j15, C7423y c7423y, FontWeight fontWeight, AbstractC7402n abstractC7402n, long j16, C33520k c33520k, C33519j c33519j, long j17, int i14, boolean z14, int i15, Function1<? super TextLayoutResult, Unit> function1, TextStyle textStyle, int i16, int i17, int i18) {
            super(2);
            this.f14051d = str;
            this.f14052e = modifier;
            this.f14053f = j14;
            this.f14054g = j15;
            this.f14055h = c7423y;
            this.f14056i = fontWeight;
            this.f14057j = abstractC7402n;
            this.f14058k = j16;
            this.f14059l = c33520k;
            this.f14060m = c33519j;
            this.f14061n = j17;
            this.f14062o = i14;
            this.f14063p = z14;
            this.f14064q = i15;
            this.f14065r = function1;
            this.f14066s = textStyle;
            this.f14067t = i16;
            this.f14068u = i17;
            this.f14069v = i18;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2711a4.m10605d(this.f14051d, this.f14052e, this.f14053f, this.f14054g, this.f14055h, this.f14056i, this.f14057j, this.f14058k, this.f14059l, this.f14060m, this.f14061n, this.f14062o, this.f14063p, this.f14064q, this.f14065r, this.f14066s, interfaceC3048a, C53512x1.m167679a(this.f14067t | 1), C53512x1.m167679a(this.f14068u), this.f14069v);
        }
    }

    /* compiled from: Text.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.a4$h */
    public static final class h implements InterfaceC3202n0 {

        /* renamed from: a */
        public final /* synthetic */ long f14071a;

        public h(long j14) {
            this.f14071a = j14;
        }

        @Override // androidx.compose.p019ui.graphics.InterfaceC3202n0
        /* renamed from: a */
        public final long mo10608a() {
            return this.f14071a;
        }
    }

    /* compiled from: Text.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.a4$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C81400d f14072d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f14073e;

        /* renamed from: f */
        public final /* synthetic */ long f14074f;

        /* renamed from: g */
        public final /* synthetic */ long f14075g;

        /* renamed from: h */
        public final /* synthetic */ C7423y f14076h;

        /* renamed from: i */
        public final /* synthetic */ FontWeight f14077i;

        /* renamed from: j */
        public final /* synthetic */ AbstractC7402n f14078j;

        /* renamed from: k */
        public final /* synthetic */ long f14079k;

        /* renamed from: l */
        public final /* synthetic */ C33520k f14080l;

        /* renamed from: m */
        public final /* synthetic */ C33519j f14081m;

        /* renamed from: n */
        public final /* synthetic */ long f14082n;

        /* renamed from: o */
        public final /* synthetic */ int f14083o;

        /* renamed from: p */
        public final /* synthetic */ boolean f14084p;

        /* renamed from: q */
        public final /* synthetic */ int f14085q;

        /* renamed from: r */
        public final /* synthetic */ int f14086r;

        /* renamed from: s */
        public final /* synthetic */ Map<String, C2574m> f14087s;

        /* renamed from: t */
        public final /* synthetic */ Function1<TextLayoutResult, Unit> f14088t;

        /* renamed from: u */
        public final /* synthetic */ TextStyle f14089u;

        /* renamed from: v */
        public final /* synthetic */ int f14090v;

        /* renamed from: w */
        public final /* synthetic */ int f14091w;

        /* renamed from: x */
        public final /* synthetic */ int f14092x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(C81400d c81400d, Modifier modifier, long j14, long j15, C7423y c7423y, FontWeight fontWeight, AbstractC7402n abstractC7402n, long j16, C33520k c33520k, C33519j c33519j, long j17, int i14, boolean z14, int i15, int i16, Map<String, C2574m> map, Function1<? super TextLayoutResult, Unit> function1, TextStyle textStyle, int i17, int i18, int i19) {
            super(2);
            this.f14072d = c81400d;
            this.f14073e = modifier;
            this.f14074f = j14;
            this.f14075g = j15;
            this.f14076h = c7423y;
            this.f14077i = fontWeight;
            this.f14078j = abstractC7402n;
            this.f14079k = j16;
            this.f14080l = c33520k;
            this.f14081m = c33519j;
            this.f14082n = j17;
            this.f14083o = i14;
            this.f14084p = z14;
            this.f14085q = i15;
            this.f14086r = i16;
            this.f14087s = map;
            this.f14088t = function1;
            this.f14089u = textStyle;
            this.f14090v = i17;
            this.f14091w = i18;
            this.f14092x = i19;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2711a4.m10604c(this.f14072d, this.f14073e, this.f14074f, this.f14075g, this.f14076h, this.f14077i, this.f14078j, this.f14079k, this.f14080l, this.f14081m, this.f14082n, this.f14083o, this.f14084p, this.f14085q, this.f14086r, this.f14087s, this.f14088t, this.f14089u, interfaceC3048a, C53512x1.m167679a(this.f14090v | 1), C53512x1.m167679a(this.f14091w), this.f14092x);
        }
    }

    /* renamed from: a */
    public static final void m10602a(@NotNull TextStyle textStyle, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1772272796);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(textStyle) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1772272796, i15, -1, "androidx.compose.material.ProvideTextStyle (Text.kt:396)");
            }
            AbstractC53500u1<TextStyle> abstractC53500u1 = f14024a;
            C53482q.m167585a(abstractC53500u1.m167645d(((TextStyle) interfaceC3048aMo12172C.mo12231e(abstractC53500u1)).m257807K(textStyle)), function2, interfaceC3048aMo12172C, (i15 & 112) | C53504v1.f214261i);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(textStyle, function2, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:274:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0118  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m10603b(@org.jetbrains.annotations.NotNull java.lang.String r67, androidx.compose.p019ui.Modifier r68, long r69, long r71, kotlin.C7423y r73, kotlin.FontWeight r74, kotlin.AbstractC7402n r75, long r76, p307i2.C33520k r78, p307i2.C33519j r79, long r80, int r82, boolean r83, int r84, int r85, kotlin.jvm.functions.Function1<? super p724x1.TextLayoutResult, kotlin.Unit> r86, p724x1.TextStyle r87, androidx.compose.runtime.InterfaceC3048a r88, int r89, int r90, int r91) {
        /*
            Method dump skipped, instructions count: 1108
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2711a4.m10603b(java.lang.String, androidx.compose.ui.Modifier, long, long, c2.y, c2.d0, c2.n, long, i2.k, i2.j, long, int, boolean, int, int, kotlin.jvm.functions.Function1, x1.v0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:283:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012c  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m10604c(@org.jetbrains.annotations.NotNull p724x1.C81400d r60, androidx.compose.p019ui.Modifier r61, long r62, long r64, kotlin.C7423y r66, kotlin.FontWeight r67, kotlin.AbstractC7402n r68, long r69, p307i2.C33520k r71, p307i2.C33519j r72, long r73, int r75, boolean r76, int r77, int r78, java.util.Map<java.lang.String, androidx.compose.foundation.text.C2574m> r79, kotlin.jvm.functions.Function1<? super p724x1.TextLayoutResult, kotlin.Unit> r80, p724x1.TextStyle r81, androidx.compose.runtime.InterfaceC3048a r82, int r83, int r84, int r85) {
        /*
            Method dump skipped, instructions count: 1181
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2711a4.m10604c(x1.d, androidx.compose.ui.Modifier, long, long, c2.y, c2.d0, c2.n, long, i2.k, i2.j, long, int, boolean, int, int, java.util.Map, kotlin.jvm.functions.Function1, x1.v0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:243:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0118  */
    @kotlin.Deprecated
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final /* synthetic */ void m10605d(java.lang.String r42, androidx.compose.p019ui.Modifier r43, long r44, long r46, kotlin.C7423y r48, kotlin.FontWeight r49, kotlin.AbstractC7402n r50, long r51, p307i2.C33520k r53, p307i2.C33519j r54, long r55, int r57, boolean r58, int r59, kotlin.jvm.functions.Function1 r60, p724x1.TextStyle r61, androidx.compose.runtime.InterfaceC3048a r62, int r63, int r64, int r65) {
        /*
            Method dump skipped, instructions count: 907
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2711a4.m10605d(java.lang.String, androidx.compose.ui.Modifier, long, long, c2.y, c2.d0, c2.n, long, i2.k, i2.j, long, int, boolean, int, kotlin.jvm.functions.Function1, x1.v0, androidx.compose.runtime.a, int, int, int):void");
    }

    @NotNull
    /* renamed from: e */
    public static final AbstractC53500u1<TextStyle> m10606e() {
        return f14024a;
    }

    /* compiled from: Text.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.a4$e */
    public static final class e extends Lambda implements Function1<TextLayoutResult, Unit> {

        /* renamed from: d */
        public static final e f14050d = new e();

        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
            m10609a(textLayoutResult);
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m10609a(@NotNull TextLayoutResult textLayoutResult) {
        }
    }

    /* compiled from: Text.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.a4$g */
    public static final class g extends Lambda implements Function1<TextLayoutResult, Unit> {

        /* renamed from: d */
        public static final g f14070d = new g();

        public g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
            m10610a(textLayoutResult);
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m10610a(@NotNull TextLayoutResult textLayoutResult) {
        }
    }
}
