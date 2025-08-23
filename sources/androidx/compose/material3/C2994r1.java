package androidx.compose.material3;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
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
import p394l0.C42564y;
import p724x1.TextLayoutResult;
import p724x1.TextStyle;

/* compiled from: Text.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aÒ\u0001\u0010!\u001a\u00020\u001d2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00182\u0016\b\u0002\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001b2\b\b\u0002\u0010 \u001a\u00020\u001fH\u0007ø\u0001\u0000¢\u0006\u0004\b!\u0010\"\u001a%\u0010&\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u001f2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001d0$H\u0007¢\u0006\u0004\b&\u0010'\"\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001f0(8\u0006¢\u0006\f\n\u0004\b&\u0010)\u001a\u0004\b*\u0010+\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006-"}, m122960d2 = {"", TextNodeElement.JSON_PROPERTY_TEXT, "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/Color;", "color", "Ll2/v;", OTUXParamsKeys.OT_UX_FONT_SIZE, "Lc2/y;", "fontStyle", "Lc2/d0;", "fontWeight", "Lc2/n;", "fontFamily", "letterSpacing", "Li2/k;", "textDecoration", "Li2/j;", "textAlign", "lineHeight", "Li2/t;", HeadingElement.JSON_PROPERTY_OVERFLOW, "", "softWrap", "", "maxLines", "minLines", "Lkotlin/Function1;", "Lx1/o0;", "", "onTextLayout", "Lx1/v0;", "style", "b", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;JJLc2/y;Lc2/d0;Lc2/n;JLi2/k;Li2/j;JIZIILkotlin/jvm/functions/Function1;Lx1/v0;Landroidx/compose/runtime/a;III)V", "value", "Lkotlin/Function0;", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/v0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Ln0/u1;", "Ln0/u1;", "getLocalTextStyle", "()Ln0/u1;", "LocalTextStyle", "material3_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.r1 */
/* loaded from: classes.dex */
public final class C2994r1 {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<TextStyle> f17394a = C53482q.m167587c(C53493s2.m167633t(), a.f17395d);

    /* compiled from: Text.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lx1/v0;", "g", "()Lx1/v0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.r1$a */
    public static final class a extends Lambda implements Function0<TextStyle> {

        /* renamed from: d */
        public static final a f17395d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final TextStyle invoke() {
            return C42564y.m134148a();
        }
    }

    /* compiled from: Text.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.r1$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TextStyle f17396d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f17397e;

        /* renamed from: f */
        public final /* synthetic */ int f17398f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(TextStyle textStyle, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14) {
            super(2);
            this.f17396d = textStyle;
            this.f17397e = function2;
            this.f17398f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2994r1.m12022a(this.f17396d, this.f17397e, interfaceC3048a, C53512x1.m167679a(this.f17398f | 1));
        }
    }

    /* compiled from: Text.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.r1$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f17399d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f17400e;

        /* renamed from: f */
        public final /* synthetic */ long f17401f;

        /* renamed from: g */
        public final /* synthetic */ long f17402g;

        /* renamed from: h */
        public final /* synthetic */ C7423y f17403h;

        /* renamed from: i */
        public final /* synthetic */ FontWeight f17404i;

        /* renamed from: j */
        public final /* synthetic */ AbstractC7402n f17405j;

        /* renamed from: k */
        public final /* synthetic */ long f17406k;

        /* renamed from: l */
        public final /* synthetic */ C33520k f17407l;

        /* renamed from: m */
        public final /* synthetic */ C33519j f17408m;

        /* renamed from: n */
        public final /* synthetic */ long f17409n;

        /* renamed from: o */
        public final /* synthetic */ int f17410o;

        /* renamed from: p */
        public final /* synthetic */ boolean f17411p;

        /* renamed from: q */
        public final /* synthetic */ int f17412q;

        /* renamed from: r */
        public final /* synthetic */ int f17413r;

        /* renamed from: s */
        public final /* synthetic */ Function1<TextLayoutResult, Unit> f17414s;

        /* renamed from: t */
        public final /* synthetic */ TextStyle f17415t;

        /* renamed from: u */
        public final /* synthetic */ int f17416u;

        /* renamed from: v */
        public final /* synthetic */ int f17417v;

        /* renamed from: w */
        public final /* synthetic */ int f17418w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(String str, Modifier modifier, long j14, long j15, C7423y c7423y, FontWeight fontWeight, AbstractC7402n abstractC7402n, long j16, C33520k c33520k, C33519j c33519j, long j17, int i14, boolean z14, int i15, int i16, Function1<? super TextLayoutResult, Unit> function1, TextStyle textStyle, int i17, int i18, int i19) {
            super(2);
            this.f17399d = str;
            this.f17400e = modifier;
            this.f17401f = j14;
            this.f17402g = j15;
            this.f17403h = c7423y;
            this.f17404i = fontWeight;
            this.f17405j = abstractC7402n;
            this.f17406k = j16;
            this.f17407l = c33520k;
            this.f17408m = c33519j;
            this.f17409n = j17;
            this.f17410o = i14;
            this.f17411p = z14;
            this.f17412q = i15;
            this.f17413r = i16;
            this.f17414s = function1;
            this.f17415t = textStyle;
            this.f17416u = i17;
            this.f17417v = i18;
            this.f17418w = i19;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2994r1.m12023b(this.f17399d, this.f17400e, this.f17401f, this.f17402g, this.f17403h, this.f17404i, this.f17405j, this.f17406k, this.f17407l, this.f17408m, this.f17409n, this.f17410o, this.f17411p, this.f17412q, this.f17413r, this.f17414s, this.f17415t, interfaceC3048a, C53512x1.m167679a(this.f17416u | 1), C53512x1.m167679a(this.f17417v), this.f17418w);
        }
    }

    /* renamed from: a */
    public static final void m12022a(@NotNull TextStyle textStyle, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-460300127);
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
                C3049b.m12472S(-460300127, i15, -1, "androidx.compose.material3.ProvideTextStyle (Text.kt:346)");
            }
            AbstractC53500u1<TextStyle> abstractC53500u1 = f17394a;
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
    /* JADX WARN: Removed duplicated region for block: B:252:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:271:? A[RETURN, SYNTHETIC] */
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
    public static final void m12023b(@org.jetbrains.annotations.NotNull java.lang.String r67, androidx.compose.p019ui.Modifier r68, long r69, long r71, kotlin.C7423y r73, kotlin.FontWeight r74, kotlin.AbstractC7402n r75, long r76, p307i2.C33520k r78, p307i2.C33519j r79, long r80, int r82, boolean r83, int r84, int r85, kotlin.jvm.functions.Function1<? super p724x1.TextLayoutResult, kotlin.Unit> r86, p724x1.TextStyle r87, androidx.compose.runtime.InterfaceC3048a r88, int r89, int r90, int r91) {
        /*
            Method dump skipped, instructions count: 1058
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.C2994r1.m12023b(java.lang.String, androidx.compose.ui.Modifier, long, long, c2.y, c2.d0, c2.n, long, i2.k, i2.j, long, int, boolean, int, int, kotlin.jvm.functions.Function1, x1.v0, androidx.compose.runtime.a, int, int, int):void");
    }
}
