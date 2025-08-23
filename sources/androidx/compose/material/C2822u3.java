package androidx.compose.material;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.shape.AbstractC2325a;
import androidx.compose.foundation.shape.CornerSizeKt;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.p019ui.platform.C3513p1;
import androidx.compose.p019ui.platform.C3523r1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0014j;
import p166d2.InterfaceC21142b1;
import p396l2.C42759h;

/* compiled from: TextFieldDefaults.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JJ\u0010\u000f\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J:\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0011\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\f2\b\b\u0002\u0010\u0013\u001a\u00020\f2\b\b\u0002\u0010\u0014\u001a\u00020\fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J:\u0010\u0018\u001a\u00020\u00152\b\b\u0002\u0010\u0011\u001a\u00020\f2\b\b\u0002\u0010\u0013\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\f2\b\b\u0002\u0010\u0014\u001a\u00020\fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0017Jä\u0001\u0010/\u001a\u00020\n2\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u00192\b\b\u0002\u0010\u001d\u001a\u00020\u00192\b\b\u0002\u0010\u001e\u001a\u00020\u00192\b\b\u0002\u0010\u001f\u001a\u00020\u00192\b\b\u0002\u0010 \u001a\u00020\u00192\b\b\u0002\u0010!\u001a\u00020\u00192\b\b\u0002\u0010\"\u001a\u00020\u00192\b\b\u0002\u0010#\u001a\u00020\u00192\b\b\u0002\u0010$\u001a\u00020\u00192\b\b\u0002\u0010%\u001a\u00020\u00192\b\b\u0002\u0010&\u001a\u00020\u00192\b\b\u0002\u0010'\u001a\u00020\u00192\b\b\u0002\u0010(\u001a\u00020\u00192\b\b\u0002\u0010)\u001a\u00020\u00192\b\b\u0002\u0010*\u001a\u00020\u00192\b\b\u0002\u0010+\u001a\u00020\u00192\b\b\u0002\u0010,\u001a\u00020\u00192\b\b\u0002\u0010-\u001a\u00020\u00192\b\b\u0002\u0010.\u001a\u00020\u0019H\u0007ø\u0001\u0000¢\u0006\u0004\b/\u00100Jµ\u0001\u0010@\u001a\u0002042\u0006\u00102\u001a\u0002012\f\u00105\u001a\b\u0012\u0004\u0012\u000204032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u00052\u0006\u00108\u001a\u0002072\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u0010\b\u0002\u00109\u001a\n\u0012\u0004\u0012\u000204\u0018\u0001032\u0010\b\u0002\u0010:\u001a\n\u0012\u0004\u0012\u000204\u0018\u0001032\u0010\b\u0002\u0010;\u001a\n\u0012\u0004\u0012\u000204\u0018\u0001032\u0010\b\u0002\u0010<\u001a\n\u0012\u0004\u0012\u000204\u0018\u0001032\b\b\u0002\u0010>\u001a\u00020=2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010?\u001a\u00020\u0015H\u0007¢\u0006\u0004\b@\u0010AR\u001d\u0010E\u001a\u00020\f8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bB\u0010DR\u001d\u0010G\u001a\u00020\f8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bF\u0010C\u001a\u0004\bF\u0010DR\u001d\u0010J\u001a\u00020\f8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bH\u0010C\u001a\u0004\bI\u0010DR\u001d\u0010L\u001a\u00020\f8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000f\u0010C\u001a\u0004\bK\u0010DR\u0011\u0010N\u001a\u00020=8G¢\u0006\u0006\u001a\u0004\bH\u0010M\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006O"}, m122960d2 = {"Landroidx/compose/material/u3;", "", "<init>", "()V", "Landroidx/compose/ui/Modifier;", "", "enabled", "isError", "La0/j;", "interactionSource", "Landroidx/compose/material/t3;", "colors", "Ll2/h;", "focusedIndicatorLineThickness", "unfocusedIndicatorLineThickness", "e", "(Landroidx/compose/ui/Modifier;ZZLa0/j;Landroidx/compose/material/t3;FF)Landroidx/compose/ui/Modifier;", "start", "end", "top", "bottom", "Landroidx/compose/foundation/layout/f1;", "h", "(FFFF)Landroidx/compose/foundation/layout/f1;", "j", "Landroidx/compose/ui/graphics/Color;", OTUXParamsKeys.OT_UX_TEXT_COLOR, "disabledTextColor", "backgroundColor", "cursorColor", "errorCursorColor", "focusedIndicatorColor", "unfocusedIndicatorColor", "disabledIndicatorColor", "errorIndicatorColor", "leadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "trailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "placeholderColor", "disabledPlaceholderColor", "g", "(JJJJJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/a;IIII)Landroidx/compose/material/t3;", "", "value", "Lkotlin/Function0;", "", "innerTextField", "singleLine", "Ld2/b1;", "visualTransformation", PillElement.JSON_PROPERTY_LABEL, "placeholder", "leadingIcon", "trailingIcon", "Landroidx/compose/ui/graphics/f2;", "shape", "contentPadding", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLd2/b1;La0/j;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/f2;Landroidx/compose/material/t3;Landroidx/compose/foundation/layout/f1;Landroidx/compose/runtime/a;III)V", "b", "F", "()F", "MinHeight", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "MinWidth", "d", "getUnfocusedBorderThickness-D9Ej5fM", "UnfocusedBorderThickness", "getFocusedBorderThickness-D9Ej5fM", "FocusedBorderThickness", "(Landroidx/compose/runtime/a;I)Landroidx/compose/ui/graphics/f2;", "TextFieldShape", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.u3 */
/* loaded from: classes.dex */
public final class C2822u3 {

    /* renamed from: a */
    @NotNull
    public static final C2822u3 f15624a = new C2822u3();

    /* renamed from: b, reason: from kotlin metadata */
    public static final float MinHeight = C42759h.m134762p(56);

    /* renamed from: c, reason: from kotlin metadata */
    public static final float MinWidth = C42759h.m134762p(280);

    /* renamed from: d, reason: from kotlin metadata */
    public static final float UnfocusedBorderThickness = C42759h.m134762p(1);

    /* renamed from: e, reason: from kotlin metadata */
    public static final float FocusedBorderThickness = C42759h.m134762p(2);

    /* compiled from: TextFieldDefaults.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.u3$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ String f15630e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15631f;

        /* renamed from: g */
        public final /* synthetic */ boolean f15632g;

        /* renamed from: h */
        public final /* synthetic */ boolean f15633h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC21142b1 f15634i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC0014j f15635j;

        /* renamed from: k */
        public final /* synthetic */ boolean f15636k;

        /* renamed from: l */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15637l;

        /* renamed from: m */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15638m;

        /* renamed from: n */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15639n;

        /* renamed from: o */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15640o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC3172f2 f15641p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC2817t3 f15642q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC2006f1 f15643r;

        /* renamed from: s */
        public final /* synthetic */ int f15644s;

        /* renamed from: t */
        public final /* synthetic */ int f15645t;

        /* renamed from: u */
        public final /* synthetic */ int f15646u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(String str, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, boolean z14, boolean z15, InterfaceC21142b1 interfaceC21142b1, InterfaceC0014j interfaceC0014j, boolean z16, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function2<? super InterfaceC3048a, ? super Integer, Unit> function23, Function2<? super InterfaceC3048a, ? super Integer, Unit> function24, Function2<? super InterfaceC3048a, ? super Integer, Unit> function25, InterfaceC3172f2 interfaceC3172f2, InterfaceC2817t3 interfaceC2817t3, InterfaceC2006f1 interfaceC2006f1, int i14, int i15, int i16) {
            super(2);
            this.f15630e = str;
            this.f15631f = function2;
            this.f15632g = z14;
            this.f15633h = z15;
            this.f15634i = interfaceC21142b1;
            this.f15635j = interfaceC0014j;
            this.f15636k = z16;
            this.f15637l = function22;
            this.f15638m = function23;
            this.f15639n = function24;
            this.f15640o = function25;
            this.f15641p = interfaceC3172f2;
            this.f15642q = interfaceC2817t3;
            this.f15643r = interfaceC2006f1;
            this.f15644s = i14;
            this.f15645t = i15;
            this.f15646u = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2822u3.this.m11222a(this.f15630e, this.f15631f, this.f15632g, this.f15633h, this.f15634i, this.f15635j, this.f15636k, this.f15637l, this.f15638m, this.f15639n, this.f15640o, this.f15641p, this.f15642q, this.f15643r, interfaceC3048a, C53512x1.m167679a(this.f15644s | 1), C53512x1.m167679a(this.f15645t), this.f15646u);
        }
    }

    /* compiled from: TextFieldDefaults.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.u3$b */
    public static final class b extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ boolean f15647d;

        /* renamed from: e */
        public final /* synthetic */ boolean f15648e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC0014j f15649f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC2817t3 f15650g;

        /* renamed from: h */
        public final /* synthetic */ float f15651h;

        /* renamed from: i */
        public final /* synthetic */ float f15652i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z14, boolean z15, InterfaceC0014j interfaceC0014j, InterfaceC2817t3 interfaceC2817t3, float f14, float f15) {
            super(3);
            this.f15647d = z14;
            this.f15648e = z15;
            this.f15649f = interfaceC0014j;
            this.f15650g = interfaceC2817t3;
            this.f15651h = f14;
            this.f15652i = f15;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m11230a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(1398930845);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1398930845, i14, -1, "androidx.compose.material.TextFieldDefaults.indicatorLine.<anonymous> (TextFieldDefaults.kt:299)");
            }
            Modifier modifierM11321k = C2837x3.m11321k(Modifier.INSTANCE, (BorderStroke) C2827v3.m11237b(this.f15647d, this.f15648e, this.f15649f, this.f15650g, this.f15651h, this.f15652i, interfaceC3048a, 0).getValue());
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM11321k;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m11230a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.u3$c */
    public static final class c extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f15653d;

        /* renamed from: e */
        public final /* synthetic */ boolean f15654e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC0014j f15655f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC2817t3 f15656g;

        /* renamed from: h */
        public final /* synthetic */ float f15657h;

        /* renamed from: i */
        public final /* synthetic */ float f15658i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z14, boolean z15, InterfaceC0014j interfaceC0014j, InterfaceC2817t3 interfaceC2817t3, float f14, float f15) {
            super(1);
            this.f15653d = z14;
            this.f15654e = z15;
            this.f15655f = interfaceC0014j;
            this.f15656g = interfaceC2817t3;
            this.f15657h = f14;
            this.f15658i = f15;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("indicatorLine");
            c3523r1.getProperties().m15356c("enabled", Boolean.valueOf(this.f15653d));
            c3523r1.getProperties().m15356c("isError", Boolean.valueOf(this.f15654e));
            c3523r1.getProperties().m15356c("interactionSource", this.f15655f);
            c3523r1.getProperties().m15356c("colors", this.f15656g);
            c3523r1.getProperties().m15356c("focusedIndicatorLineThickness", C42759h.m134760k(this.f15657h));
            c3523r1.getProperties().m15356c("unfocusedIndicatorLineThickness", C42759h.m134760k(this.f15658i));
        }
    }

    /* renamed from: f */
    public static /* synthetic */ Modifier m11219f(C2822u3 c2822u3, Modifier modifier, boolean z14, boolean z15, InterfaceC0014j interfaceC0014j, InterfaceC2817t3 interfaceC2817t3, float f14, float f15, int i14, Object obj) {
        if ((i14 & 16) != 0) {
            f14 = FocusedBorderThickness;
        }
        return c2822u3.m11226e(modifier, z14, z15, interfaceC0014j, interfaceC2817t3, f14, (i14 & 32) != 0 ? UnfocusedBorderThickness : f15);
    }

    /* renamed from: i */
    public static /* synthetic */ InterfaceC2006f1 m11220i(C2822u3 c2822u3, float f14, float f15, float f16, float f17, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = C2832w3.m11265g();
        }
        if ((i14 & 2) != 0) {
            f15 = C2832w3.m11265g();
        }
        if ((i14 & 4) != 0) {
            f16 = C2837x3.m11322l();
        }
        if ((i14 & 8) != 0) {
            f17 = C2837x3.m11323m();
        }
        return c2822u3.m11228h(f14, f15, f16, f17);
    }

    /* renamed from: k */
    public static /* synthetic */ InterfaceC2006f1 m11221k(C2822u3 c2822u3, float f14, float f15, float f16, float f17, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = C2832w3.m11265g();
        }
        if ((i14 & 2) != 0) {
            f15 = C2832w3.m11265g();
        }
        if ((i14 & 4) != 0) {
            f16 = C2832w3.m11265g();
        }
        if ((i14 & 8) != 0) {
            f17 = C2832w3.m11265g();
        }
        return c2822u3.m11229j(f14, f15, f16, f17);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:229:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0124  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m11222a(@org.jetbrains.annotations.NotNull java.lang.String r62, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r63, boolean r64, boolean r65, @org.jetbrains.annotations.NotNull p166d2.InterfaceC21142b1 r66, @org.jetbrains.annotations.NotNull p002a0.InterfaceC0014j r67, boolean r68, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r69, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r70, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r71, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r72, androidx.compose.p019ui.graphics.InterfaceC3172f2 r73, androidx.compose.material.InterfaceC2817t3 r74, androidx.compose.foundation.layout.InterfaceC2006f1 r75, androidx.compose.runtime.InterfaceC3048a r76, int r77, int r78, int r79) {
        /*
            Method dump skipped, instructions count: 1030
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2822u3.m11222a(java.lang.String, kotlin.jvm.functions.Function2, boolean, boolean, d2.b1, a0.j, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.ui.graphics.f2, androidx.compose.material.t3, androidx.compose.foundation.layout.f1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: b */
    public final float m11223b() {
        return MinHeight;
    }

    /* renamed from: c */
    public final float m11224c() {
        return MinWidth;
    }

    @JvmName
    @NotNull
    /* renamed from: d */
    public final InterfaceC3172f2 m11225d(InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1117199624, i14, -1, "androidx.compose.material.TextFieldDefaults.<get-TextFieldShape> (TextFieldDefaults.kt:233)");
        }
        AbstractC2325a abstractC2325aM8708d = AbstractC2325a.m8708d(C2835x1.f15803a.m11306b(interfaceC3048a, 6).getSmall(), null, null, CornerSizeKt.m8706d(), CornerSizeKt.m8706d(), 3, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return abstractC2325aM8708d;
    }

    @NotNull
    /* renamed from: e */
    public final Modifier m11226e(@NotNull Modifier modifier, boolean z14, boolean z15, @NotNull InterfaceC0014j interfaceC0014j, @NotNull InterfaceC2817t3 interfaceC2817t3, float f14, float f15) {
        boolean z16;
        boolean z17;
        InterfaceC0014j interfaceC0014j2;
        InterfaceC2817t3 interfaceC2817t32;
        float f16;
        float f17;
        Function1 function1M15202a;
        if (C3513p1.m15203b()) {
            z16 = z14;
            z17 = z15;
            interfaceC0014j2 = interfaceC0014j;
            interfaceC2817t32 = interfaceC2817t3;
            f16 = f14;
            f17 = f15;
            function1M15202a = new c(z16, z17, interfaceC0014j2, interfaceC2817t32, f16, f17);
        } else {
            z16 = z14;
            z17 = z15;
            interfaceC0014j2 = interfaceC0014j;
            interfaceC2817t32 = interfaceC2817t3;
            f16 = f14;
            f17 = f15;
            function1M15202a = C3513p1.m15202a();
        }
        float f18 = f17;
        float f19 = f16;
        InterfaceC2817t3 interfaceC2817t33 = interfaceC2817t32;
        InterfaceC0014j interfaceC0014j3 = interfaceC0014j2;
        return C3093f.m12879b(modifier, function1M15202a, new b(z16, z17, interfaceC0014j3, interfaceC2817t33, f19, f18));
    }

    @NotNull
    /* renamed from: g */
    public final InterfaceC2817t3 m11227g(long j14, long j15, long j16, long j17, long j18, long j19, long j24, long j25, long j26, long j27, long j28, long j29, long j34, long j35, long j36, long j37, long j38, long j39, long j44, long j45, long j46, InterfaceC3048a interfaceC3048a, int i14, int i15, int i16, int i17) {
        long j47;
        long jM13120n;
        long j48;
        long jM13120n2;
        long j49;
        long jM13120n3;
        long j54;
        long jM13120n4;
        long j55;
        long jM13120n5 = (i17 & 1) != 0 ? Color.m13120n(((Color) interfaceC3048a.mo12231e(C2746h0.m10846a())).getValue(), ((Number) interfaceC3048a.mo12231e(C2741g0.m10829a())).floatValue(), 0.0f, 0.0f, 0.0f, 14, null) : j14;
        long jM13120n6 = (i17 & 2) != 0 ? Color.m13120n(jM13120n5, C2736f0.f14579a.m10792b(interfaceC3048a, 6), 0.0f, 0.0f, 0.0f, 14, null) : j15;
        long jM13120n7 = (i17 & 4) != 0 ? Color.m13120n(C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11283i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null) : j16;
        long jM11284j = (i17 & 8) != 0 ? C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11284j() : j17;
        long jM11278d = (i17 & 16) != 0 ? C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11278d() : j18;
        long jM13120n8 = (i17 & 32) != 0 ? Color.m13120n(C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11284j(), C2736f0.f14579a.m10793c(interfaceC3048a, 6), 0.0f, 0.0f, 0.0f, 14, null) : j19;
        long jM13120n9 = (i17 & 64) != 0 ? Color.m13120n(C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11283i(), 0.42f, 0.0f, 0.0f, 0.0f, 14, null) : j24;
        if ((i17 & 128) != 0) {
            long j56 = jM13120n9;
            jM13120n = Color.m13120n(j56, C2736f0.f14579a.m10792b(interfaceC3048a, 6), 0.0f, 0.0f, 0.0f, 14, null);
            j47 = j56;
        } else {
            j47 = jM13120n9;
            jM13120n = j25;
        }
        long jM11278d2 = (i17 & 256) != 0 ? C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11278d() : j26;
        long jM13120n10 = (i17 & 512) != 0 ? Color.m13120n(C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11283i(), 0.54f, 0.0f, 0.0f, 0.0f, 14, null) : j27;
        if ((i17 & 1024) != 0) {
            long j57 = jM13120n10;
            jM13120n2 = Color.m13120n(j57, C2736f0.f14579a.m10792b(interfaceC3048a, 6), 0.0f, 0.0f, 0.0f, 14, null);
            j48 = j57;
        } else {
            j48 = jM13120n10;
            jM13120n2 = j28;
        }
        long j58 = (i17 & 2048) != 0 ? j48 : j29;
        long jM13120n11 = (i17 & 4096) != 0 ? Color.m13120n(C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11283i(), 0.54f, 0.0f, 0.0f, 0.0f, 14, null) : j34;
        if ((i17 & Segment.SIZE) != 0) {
            long j59 = jM13120n11;
            jM13120n3 = Color.m13120n(j59, C2736f0.f14579a.m10792b(interfaceC3048a, 6), 0.0f, 0.0f, 0.0f, 14, null);
            j49 = j59;
        } else {
            j49 = jM13120n11;
            jM13120n3 = j35;
        }
        long jM11278d3 = (i17 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11278d() : j36;
        long jM13120n12 = (32768 & i17) != 0 ? Color.m13120n(C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11284j(), C2736f0.f14579a.m10793c(interfaceC3048a, 6), 0.0f, 0.0f, 0.0f, 14, null) : j37;
        long jM13120n13 = (65536 & i17) != 0 ? Color.m13120n(C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11283i(), C2736f0.f14579a.m10794d(interfaceC3048a, 6), 0.0f, 0.0f, 0.0f, 14, null) : j38;
        if ((131072 & i17) != 0) {
            long j64 = jM13120n13;
            jM13120n4 = Color.m13120n(j64, C2736f0.f14579a.m10792b(interfaceC3048a, 6), 0.0f, 0.0f, 0.0f, 14, null);
            j54 = j64;
        } else {
            j54 = jM13120n13;
            jM13120n4 = j39;
        }
        long jM11278d4 = (262144 & i17) != 0 ? C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11278d() : j44;
        long jM13120n14 = (524288 & i17) != 0 ? Color.m13120n(C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11283i(), C2736f0.f14579a.m10794d(interfaceC3048a, 6), 0.0f, 0.0f, 0.0f, 14, null) : j45;
        long jM13120n15 = (i17 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? Color.m13120n(jM13120n14, C2736f0.f14579a.m10792b(interfaceC3048a, 6), 0.0f, 0.0f, 0.0f, 14, null) : j46;
        if (C3049b.m12463J()) {
            j55 = jM13120n15;
            C3049b.m12472S(231892599, i14, i15, "androidx.compose.material.TextFieldDefaults.textFieldColors (TextFieldDefaults.kt:422)");
        } else {
            j55 = jM13120n15;
        }
        C2796q0 c2796q0 = new C2796q0(jM13120n5, jM13120n6, jM11284j, jM11278d, jM13120n8, j47, jM11278d2, jM13120n, j48, jM13120n2, j58, j49, jM13120n3, jM11278d3, jM13120n7, jM13120n12, j54, jM13120n4, jM11278d4, jM13120n14, j55, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c2796q0;
    }

    @NotNull
    /* renamed from: h */
    public final InterfaceC2006f1 m11228h(float start, float end, float top, float bottom) {
        return C1998d1.m7341d(start, top, end, bottom);
    }

    @NotNull
    /* renamed from: j */
    public final InterfaceC2006f1 m11229j(float start, float top, float end, float bottom) {
        return C1998d1.m7341d(start, top, end, bottom);
    }
}
