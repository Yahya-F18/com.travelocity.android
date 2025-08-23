package androidx.compose.material;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.text.C2644v;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3082j;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3352y;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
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
import p002a0.InterfaceC0016l;
import p165d1.C21062h;
import p165d1.C21067m;
import p166d2.InterfaceC21142b1;
import p166d2.TextFieldValue;
import p226f1.InterfaceC26241c;
import p226f1.InterfaceC26244f;
import p396l2.C42753b;
import p396l2.C42759h;
import p396l2.EnumC42771t;
import p724x1.TextStyle;

/* compiled from: TextField.kt */
@Metadata(m122959d1 = {"\u0000\u009a\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u0081\u0002\u0010\"\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00192\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b\"\u0010#\u001a\u0081\u0002\u0010%\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020$2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00192\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b%\u0010&\u001a\u0083\u0001\u0010.\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,H\u0001¢\u0006\u0004\b.\u0010/\u001a\u001b\u00101\u001a\u00020\u0019*\u00020\u00192\u0006\u00100\u001a\u00020\u0019H\u0002¢\u0006\u0004\b1\u00102\u001aB\u0010:\u001a\u00020\u00192\u0006\u00103\u001a\u00020\u00192\u0006\u00104\u001a\u00020\u00192\u0006\u00105\u001a\u00020\u00192\u0006\u00106\u001a\u00020\u00192\u0006\u00107\u001a\u00020\u00192\u0006\u00109\u001a\u000208H\u0002ø\u0001\u0000¢\u0006\u0004\b:\u0010;\u001aZ\u0010C\u001a\u00020\u00192\u0006\u0010<\u001a\u00020\u00192\u0006\u0010=\u001a\u00020\u00072\u0006\u0010>\u001a\u00020\u00192\u0006\u0010?\u001a\u00020\u00192\u0006\u0010@\u001a\u00020\u00192\u0006\u0010A\u001a\u00020\u00192\u0006\u00109\u001a\u0002082\u0006\u0010B\u001a\u00020*2\u0006\u0010-\u001a\u00020,H\u0002ø\u0001\u0000¢\u0006\u0004\bC\u0010D\u001a{\u0010P\u001a\u00020\u0003*\u00020E2\u0006\u0010F\u001a\u00020\u00192\u0006\u0010G\u001a\u00020\u00192\u0006\u0010I\u001a\u00020H2\b\u0010J\u001a\u0004\u0018\u00010H2\b\u0010K\u001a\u0004\u0018\u00010H2\b\u0010L\u001a\u0004\u0018\u00010H2\b\u0010M\u001a\u0004\u0018\u00010H2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010N\u001a\u00020\u00192\u0006\u0010O\u001a\u00020\u00192\u0006\u0010+\u001a\u00020*2\u0006\u0010B\u001a\u00020*H\u0002¢\u0006\u0004\bP\u0010Q\u001aa\u0010S\u001a\u00020\u0003*\u00020E2\u0006\u0010F\u001a\u00020\u00192\u0006\u0010G\u001a\u00020\u00192\u0006\u0010R\u001a\u00020H2\b\u0010K\u001a\u0004\u0018\u00010H2\b\u0010L\u001a\u0004\u0018\u00010H2\b\u0010M\u001a\u0004\u0018\u00010H2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010B\u001a\u00020*2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\bS\u0010T\u001a\u001b\u0010W\u001a\u00020\u0005*\u00020\u00052\u0006\u0010V\u001a\u00020UH\u0000¢\u0006\u0004\bW\u0010X\"\u001a\u0010]\u001a\u00020Y8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010Z\u001a\u0004\b[\u0010\\\"\u001a\u0010_\u001a\u00020Y8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010Z\u001a\u0004\b^\u0010\\\"\u001a\u0010a\u001a\u00020Y8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u0010Z\u001a\u0004\b`\u0010\\\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006b"}, m122960d2 = {"", "value", "Lkotlin/Function1;", "", "onValueChange", "Landroidx/compose/ui/Modifier;", "modifier", "", "enabled", "readOnly", "Lx1/v0;", HeadingElement.JSON_PROPERTY_TEXT_STYLE, "Lkotlin/Function0;", PillElement.JSON_PROPERTY_LABEL, "placeholder", "leadingIcon", "trailingIcon", "isError", "Ld2/b1;", "visualTransformation", "Landroidx/compose/foundation/text/x;", "keyboardOptions", "Landroidx/compose/foundation/text/v;", "keyboardActions", "singleLine", "", "maxLines", "minLines", "La0/l;", "interactionSource", "Landroidx/compose/ui/graphics/f2;", "shape", "Landroidx/compose/material/t3;", "colors", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLx1/v0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLd2/b1;Landroidx/compose/foundation/text/x;Landroidx/compose/foundation/text/v;ZIILa0/l;Landroidx/compose/ui/graphics/f2;Landroidx/compose/material/t3;Landroidx/compose/runtime/a;III)V", "Ld2/q0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ld2/q0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLx1/v0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLd2/b1;Landroidx/compose/foundation/text/x;Landroidx/compose/foundation/text/v;ZIILa0/l;Landroidx/compose/ui/graphics/f2;Landroidx/compose/material/t3;Landroidx/compose/runtime/a;III)V", "textField", "leading", "trailing", "", "animationProgress", "Landroidx/compose/foundation/layout/f1;", "paddingValues", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZFLandroidx/compose/foundation/layout/f1;Landroidx/compose/runtime/a;I)V", UrlParamsAndKeys.originKey, "q", "(II)I", "leadingWidth", "trailingWidth", "textFieldWidth", "labelWidth", "placeholderWidth", "Ll2/b;", "constraints", "j", "(IIIIIJ)I", "textFieldHeight", "hasLabel", "labelBaseline", "leadingHeight", "trailingHeight", "placeholderHeight", "density", "i", "(IZIIIIJFLandroidx/compose/foundation/layout/f1;)I", "Landroidx/compose/ui/layout/c1$a;", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "Landroidx/compose/ui/layout/c1;", "textfieldPlaceable", "labelPlaceable", "placeholderPlaceable", "leadingPlaceable", "trailingPlaceable", "labelEndPosition", "textPosition", "o", "(Landroidx/compose/ui/layout/c1$a;IILandroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;ZIIFF)V", "textPlaceable", "p", "(Landroidx/compose/ui/layout/c1$a;IILandroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;ZFLandroidx/compose/foundation/layout/f1;)V", "Landroidx/compose/foundation/j;", "indicatorBorder", "k", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/j;)Landroidx/compose/ui/Modifier;", "Ll2/h;", "F", "l", "()F", "FirstBaselineOffset", "m", "TextFieldBottomPadding", "n", "TextFieldTopPadding", "material_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.x3 */
/* loaded from: classes.dex */
public final class C2837x3 {

    /* renamed from: a */
    public static final float f15811a = C42759h.m134762p(20);

    /* renamed from: b */
    public static final float f15812b = C42759h.m134762p(10);

    /* renamed from: c */
    public static final float f15813c = C42759h.m134762p(2);

    /* compiled from: TextField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lkotlin/Function0;", "", "innerTextField", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.x3$a */
    public static final class a extends Lambda implements Function3<Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f15814d;

        /* renamed from: e */
        public final /* synthetic */ boolean f15815e;

        /* renamed from: f */
        public final /* synthetic */ boolean f15816f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC21142b1 f15817g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC0016l f15818h;

        /* renamed from: i */
        public final /* synthetic */ boolean f15819i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15820j;

        /* renamed from: k */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15821k;

        /* renamed from: l */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15822l;

        /* renamed from: m */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15823m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC3172f2 f15824n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC2817t3 f15825o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(String str, boolean z14, boolean z15, InterfaceC21142b1 interfaceC21142b1, InterfaceC0016l interfaceC0016l, boolean z16, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function2<? super InterfaceC3048a, ? super Integer, Unit> function23, Function2<? super InterfaceC3048a, ? super Integer, Unit> function24, InterfaceC3172f2 interfaceC3172f2, InterfaceC2817t3 interfaceC2817t3) {
            super(3);
            this.f15814d = str;
            this.f15815e = z14;
            this.f15816f = z15;
            this.f15817g = interfaceC21142b1;
            this.f15818h = interfaceC0016l;
            this.f15819i = z16;
            this.f15820j = function2;
            this.f15821k = function22;
            this.f15822l = function23;
            this.f15823m = function24;
            this.f15824n = interfaceC3172f2;
            this.f15825o = interfaceC2817t3;
        }

        /* renamed from: a */
        public final void m11328a(@NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            int i15;
            if ((i14 & 6) == 0) {
                interfaceC3048a2 = interfaceC3048a;
                i15 = i14 | (interfaceC3048a2.mo12203Q(function2) ? 4 : 2);
            } else {
                interfaceC3048a2 = interfaceC3048a;
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(989834338, i15, -1, "androidx.compose.material.TextField.<anonymous> (TextField.kt:213)");
            }
            C2822u3.f15624a.m11222a(this.f15814d, function2, this.f15815e, this.f15816f, this.f15817g, this.f15818h, this.f15819i, this.f15820j, this.f15821k, this.f15822l, this.f15823m, this.f15824n, this.f15825o, null, interfaceC3048a2, (i15 << 3) & 112, 24576, Segment.SIZE);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit> function2, InterfaceC3048a interfaceC3048a, Integer num) {
            m11328a(function2, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TextField.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.x3$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f15826d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f15827e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f15828f;

        /* renamed from: g */
        public final /* synthetic */ boolean f15829g;

        /* renamed from: h */
        public final /* synthetic */ boolean f15830h;

        /* renamed from: i */
        public final /* synthetic */ TextStyle f15831i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15832j;

        /* renamed from: k */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15833k;

        /* renamed from: l */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15834l;

        /* renamed from: m */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15835m;

        /* renamed from: n */
        public final /* synthetic */ boolean f15836n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC21142b1 f15837o;

        /* renamed from: p */
        public final /* synthetic */ KeyboardOptions f15838p;

        /* renamed from: q */
        public final /* synthetic */ C2644v f15839q;

        /* renamed from: r */
        public final /* synthetic */ boolean f15840r;

        /* renamed from: s */
        public final /* synthetic */ int f15841s;

        /* renamed from: t */
        public final /* synthetic */ int f15842t;

        /* renamed from: u */
        public final /* synthetic */ InterfaceC0016l f15843u;

        /* renamed from: v */
        public final /* synthetic */ InterfaceC3172f2 f15844v;

        /* renamed from: w */
        public final /* synthetic */ InterfaceC2817t3 f15845w;

        /* renamed from: x */
        public final /* synthetic */ int f15846x;

        /* renamed from: y */
        public final /* synthetic */ int f15847y;

        /* renamed from: z */
        public final /* synthetic */ int f15848z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(String str, Function1<? super String, Unit> function1, Modifier modifier, boolean z14, boolean z15, TextStyle textStyle, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function2<? super InterfaceC3048a, ? super Integer, Unit> function23, Function2<? super InterfaceC3048a, ? super Integer, Unit> function24, boolean z16, InterfaceC21142b1 interfaceC21142b1, KeyboardOptions keyboardOptions, C2644v c2644v, boolean z17, int i14, int i15, InterfaceC0016l interfaceC0016l, InterfaceC3172f2 interfaceC3172f2, InterfaceC2817t3 interfaceC2817t3, int i16, int i17, int i18) {
            super(2);
            this.f15826d = str;
            this.f15827e = function1;
            this.f15828f = modifier;
            this.f15829g = z14;
            this.f15830h = z15;
            this.f15831i = textStyle;
            this.f15832j = function2;
            this.f15833k = function22;
            this.f15834l = function23;
            this.f15835m = function24;
            this.f15836n = z16;
            this.f15837o = interfaceC21142b1;
            this.f15838p = keyboardOptions;
            this.f15839q = c2644v;
            this.f15840r = z17;
            this.f15841s = i14;
            this.f15842t = i15;
            this.f15843u = interfaceC0016l;
            this.f15844v = interfaceC3172f2;
            this.f15845w = interfaceC2817t3;
            this.f15846x = i16;
            this.f15847y = i17;
            this.f15848z = i18;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2837x3.m11312b(this.f15826d, this.f15827e, this.f15828f, this.f15829g, this.f15830h, this.f15831i, this.f15832j, this.f15833k, this.f15834l, this.f15835m, this.f15836n, this.f15837o, this.f15838p, this.f15839q, this.f15840r, this.f15841s, this.f15842t, this.f15843u, this.f15844v, this.f15845w, interfaceC3048a, C53512x1.m167679a(this.f15846x | 1), C53512x1.m167679a(this.f15847y), this.f15848z);
        }
    }

    /* compiled from: TextField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lkotlin/Function0;", "", "innerTextField", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.x3$c */
    public static final class c extends Lambda implements Function3<Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TextFieldValue f15849d;

        /* renamed from: e */
        public final /* synthetic */ boolean f15850e;

        /* renamed from: f */
        public final /* synthetic */ boolean f15851f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC21142b1 f15852g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC0016l f15853h;

        /* renamed from: i */
        public final /* synthetic */ boolean f15854i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15855j;

        /* renamed from: k */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15856k;

        /* renamed from: l */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15857l;

        /* renamed from: m */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15858m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC3172f2 f15859n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC2817t3 f15860o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(TextFieldValue textFieldValue, boolean z14, boolean z15, InterfaceC21142b1 interfaceC21142b1, InterfaceC0016l interfaceC0016l, boolean z16, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function2<? super InterfaceC3048a, ? super Integer, Unit> function23, Function2<? super InterfaceC3048a, ? super Integer, Unit> function24, InterfaceC3172f2 interfaceC3172f2, InterfaceC2817t3 interfaceC2817t3) {
            super(3);
            this.f15849d = textFieldValue;
            this.f15850e = z14;
            this.f15851f = z15;
            this.f15852g = interfaceC21142b1;
            this.f15853h = interfaceC0016l;
            this.f15854i = z16;
            this.f15855j = function2;
            this.f15856k = function22;
            this.f15857l = function23;
            this.f15858m = function24;
            this.f15859n = interfaceC3172f2;
            this.f15860o = interfaceC2817t3;
        }

        /* renamed from: a */
        public final void m11329a(@NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            int i15;
            if ((i14 & 6) == 0) {
                interfaceC3048a2 = interfaceC3048a;
                i15 = i14 | (interfaceC3048a2.mo12203Q(function2) ? 4 : 2);
            } else {
                interfaceC3048a2 = interfaceC3048a;
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-126640971, i15, -1, "androidx.compose.material.TextField.<anonymous> (TextField.kt:404)");
            }
            C2822u3.f15624a.m11222a(this.f15849d.m62133h(), function2, this.f15850e, this.f15851f, this.f15852g, this.f15853h, this.f15854i, this.f15855j, this.f15856k, this.f15857l, this.f15858m, this.f15859n, this.f15860o, null, interfaceC3048a2, (i15 << 3) & 112, 24576, Segment.SIZE);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit> function2, InterfaceC3048a interfaceC3048a, Integer num) {
            m11329a(function2, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TextField.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.x3$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TextFieldValue f15861d;

        /* renamed from: e */
        public final /* synthetic */ Function1<TextFieldValue, Unit> f15862e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f15863f;

        /* renamed from: g */
        public final /* synthetic */ boolean f15864g;

        /* renamed from: h */
        public final /* synthetic */ boolean f15865h;

        /* renamed from: i */
        public final /* synthetic */ TextStyle f15866i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15867j;

        /* renamed from: k */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15868k;

        /* renamed from: l */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15869l;

        /* renamed from: m */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15870m;

        /* renamed from: n */
        public final /* synthetic */ boolean f15871n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC21142b1 f15872o;

        /* renamed from: p */
        public final /* synthetic */ KeyboardOptions f15873p;

        /* renamed from: q */
        public final /* synthetic */ C2644v f15874q;

        /* renamed from: r */
        public final /* synthetic */ boolean f15875r;

        /* renamed from: s */
        public final /* synthetic */ int f15876s;

        /* renamed from: t */
        public final /* synthetic */ int f15877t;

        /* renamed from: u */
        public final /* synthetic */ InterfaceC0016l f15878u;

        /* renamed from: v */
        public final /* synthetic */ InterfaceC3172f2 f15879v;

        /* renamed from: w */
        public final /* synthetic */ InterfaceC2817t3 f15880w;

        /* renamed from: x */
        public final /* synthetic */ int f15881x;

        /* renamed from: y */
        public final /* synthetic */ int f15882y;

        /* renamed from: z */
        public final /* synthetic */ int f15883z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(TextFieldValue textFieldValue, Function1<? super TextFieldValue, Unit> function1, Modifier modifier, boolean z14, boolean z15, TextStyle textStyle, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function2<? super InterfaceC3048a, ? super Integer, Unit> function23, Function2<? super InterfaceC3048a, ? super Integer, Unit> function24, boolean z16, InterfaceC21142b1 interfaceC21142b1, KeyboardOptions keyboardOptions, C2644v c2644v, boolean z17, int i14, int i15, InterfaceC0016l interfaceC0016l, InterfaceC3172f2 interfaceC3172f2, InterfaceC2817t3 interfaceC2817t3, int i16, int i17, int i18) {
            super(2);
            this.f15861d = textFieldValue;
            this.f15862e = function1;
            this.f15863f = modifier;
            this.f15864g = z14;
            this.f15865h = z15;
            this.f15866i = textStyle;
            this.f15867j = function2;
            this.f15868k = function22;
            this.f15869l = function23;
            this.f15870m = function24;
            this.f15871n = z16;
            this.f15872o = interfaceC21142b1;
            this.f15873p = keyboardOptions;
            this.f15874q = c2644v;
            this.f15875r = z17;
            this.f15876s = i14;
            this.f15877t = i15;
            this.f15878u = interfaceC0016l;
            this.f15879v = interfaceC3172f2;
            this.f15880w = interfaceC2817t3;
            this.f15881x = i16;
            this.f15882y = i17;
            this.f15883z = i18;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2837x3.m11311a(this.f15861d, this.f15862e, this.f15863f, this.f15864g, this.f15865h, this.f15866i, this.f15867j, this.f15868k, this.f15869l, this.f15870m, this.f15871n, this.f15872o, this.f15873p, this.f15874q, this.f15875r, this.f15876s, this.f15877t, this.f15878u, this.f15879v, this.f15880w, interfaceC3048a, C53512x1.m167679a(this.f15881x | 1), C53512x1.m167679a(this.f15882y), this.f15883z);
        }
    }

    /* compiled from: TextField.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.x3$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f15884d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15885e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15886f;

        /* renamed from: g */
        public final /* synthetic */ Function3<Modifier, InterfaceC3048a, Integer, Unit> f15887g;

        /* renamed from: h */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15888h;

        /* renamed from: i */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15889i;

        /* renamed from: j */
        public final /* synthetic */ boolean f15890j;

        /* renamed from: k */
        public final /* synthetic */ float f15891k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC2006f1 f15892l;

        /* renamed from: m */
        public final /* synthetic */ int f15893m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(Modifier modifier, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function3<? super Modifier, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function23, Function2<? super InterfaceC3048a, ? super Integer, Unit> function24, boolean z14, float f14, InterfaceC2006f1 interfaceC2006f1, int i14) {
            super(2);
            this.f15884d = modifier;
            this.f15885e = function2;
            this.f15886f = function22;
            this.f15887g = function3;
            this.f15888h = function23;
            this.f15889i = function24;
            this.f15890j = z14;
            this.f15891k = f14;
            this.f15892l = interfaceC2006f1;
            this.f15893m = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2837x3.m11313c(this.f15884d, this.f15885e, this.f15886f, this.f15887g, this.f15888h, this.f15889i, this.f15890j, this.f15891k, this.f15892l, interfaceC3048a, C53512x1.m167679a(this.f15893m | 1));
        }
    }

    /* compiled from: TextField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/c;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.x3$f */
    public static final class f extends Lambda implements Function1<InterfaceC26241c, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f15894d;

        /* renamed from: e */
        public final /* synthetic */ BorderStroke f15895e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(float f14, BorderStroke borderStroke) {
            super(1);
            this.f15894d = f14;
            this.f15895e = borderStroke;
        }

        /* renamed from: a */
        public final void m11330a(@NotNull InterfaceC26241c interfaceC26241c) {
            interfaceC26241c.mo77875z0();
            if (C42759h.m134764r(this.f15894d, C42759h.INSTANCE.m134770a())) {
                return;
            }
            float density = this.f15894d * interfaceC26241c.getDensity();
            float fM61966g = C21067m.m61966g(interfaceC26241c.mo77893d()) - (density / 2);
            InterfaceC26244f.m77883R(interfaceC26241c, this.f15895e.getBrush(), C21062h.m61909a(0.0f, fM61966g), C21062h.m61909a(C21067m.m61968i(interfaceC26241c.mo77893d()), fM61966g), density, 0, null, 0.0f, null, 0, 496, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26241c interfaceC26241c) {
            m11330a(interfaceC26241c);
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x063e  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0666  */
    /* JADX WARN: Removed duplicated region for block: B:329:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m11311a(@org.jetbrains.annotations.NotNull p166d2.TextFieldValue r73, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super p166d2.TextFieldValue, kotlin.Unit> r74, androidx.compose.p019ui.Modifier r75, boolean r76, boolean r77, p724x1.TextStyle r78, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r79, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r80, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r81, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r82, boolean r83, p166d2.InterfaceC21142b1 r84, androidx.compose.foundation.text.KeyboardOptions r85, androidx.compose.foundation.text.C2644v r86, boolean r87, int r88, int r89, p002a0.InterfaceC0016l r90, androidx.compose.p019ui.graphics.InterfaceC3172f2 r91, androidx.compose.material.InterfaceC2817t3 r92, androidx.compose.runtime.InterfaceC3048a r93, int r94, int r95, int r96) {
        /*
            Method dump skipped, instructions count: 1662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2837x3.m11311a(d2.q0, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, boolean, x1.v0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, boolean, d2.b1, androidx.compose.foundation.text.x, androidx.compose.foundation.text.v, boolean, int, int, a0.l, androidx.compose.ui.graphics.f2, androidx.compose.material.t3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x063e  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0666  */
    /* JADX WARN: Removed duplicated region for block: B:329:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010a  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m11312b(@org.jetbrains.annotations.NotNull java.lang.String r73, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r74, androidx.compose.p019ui.Modifier r75, boolean r76, boolean r77, p724x1.TextStyle r78, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r79, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r80, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r81, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r82, boolean r83, p166d2.InterfaceC21142b1 r84, androidx.compose.foundation.text.KeyboardOptions r85, androidx.compose.foundation.text.C2644v r86, boolean r87, int r88, int r89, p002a0.InterfaceC0016l r90, androidx.compose.p019ui.graphics.InterfaceC3172f2 r91, androidx.compose.material.InterfaceC2817t3 r92, androidx.compose.runtime.InterfaceC3048a r93, int r94, int r95, int r96) {
        /*
            Method dump skipped, instructions count: 1662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2837x3.m11312b(java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, boolean, x1.v0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, boolean, d2.b1, androidx.compose.foundation.text.x, androidx.compose.foundation.text.v, boolean, int, int, a0.l, androidx.compose.ui.graphics.f2, androidx.compose.material.t3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final void m11313c(@NotNull Modifier modifier, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function3<? super Modifier, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function23, Function2<? super InterfaceC3048a, ? super Integer, Unit> function24, boolean z14, float f14, @NotNull InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2112507061);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function22) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function23) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function24) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 1048576 : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 8388608 : 4194304;
        }
        if ((100663296 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC2006f1) ? 67108864 : 33554432;
        }
        if ((38347923 & i15) == 38347922 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2112507061, i15, -1, "androidx.compose.material.TextFieldLayout (TextField.kt:488)");
            }
            boolean z15 = ((3670016 & i15) == 1048576) | ((29360128 & i15) == 8388608) | ((234881024 & i15) == 67108864);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new TextFieldMeasurePolicy(z14, f14, interfaceC2006f1);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            TextFieldMeasurePolicy textFieldMeasurePolicy = (TextFieldMeasurePolicy) objMo12199O;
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
            C53451i3.m167457c(interfaceC3048aM167455a, textFieldMeasurePolicy, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            if (function23 != null) {
                interfaceC3048aMo12172C.mo12271u(69542167);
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
                function23.invoke(interfaceC3048aMo12172C, Integer.valueOf((i15 >> 12) & 14));
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(69783378);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (function24 != null) {
                interfaceC3048aMo12172C.mo12271u(69825941);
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
                function24.invoke(interfaceC3048aMo12172C, Integer.valueOf((i15 >> 15) & 14));
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(70069074);
                interfaceC3048aMo12172C.mo12262r();
            }
            float fM7346i = C1998d1.m7346i(interfaceC2006f1, enumC42771t);
            float fM7345h = C1998d1.m7345h(interfaceC2006f1, enumC42771t);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            if (function23 != null) {
                i16 = 0;
                fM7346i = C42759h.m134762p(C41123b.m123968f(C42759h.m134762p(fM7346i - C2832w3.m11262d()), C42759h.m134762p(0)));
            } else {
                i16 = 0;
            }
            float f15 = fM7346i;
            if (function24 != null) {
                fM7345h = C42759h.m134762p(C41123b.m123968f(C42759h.m134762p(fM7345h - C2832w3.m11262d()), C42759h.m134762p(i16)));
            }
            Modifier modifierM7352o = C1998d1.m7352o(companion2, f15, 0.0f, fM7345h, 0.0f, 10, null);
            if (function3 != null) {
                interfaceC3048aMo12172C.mo12271u(70826807);
                function3.invoke(C3352y.m14165b(companion2, "Hint").then(modifierM7352o), interfaceC3048aMo12172C, Integer.valueOf((i15 >> 6) & 112));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(70914258);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (function22 != null) {
                interfaceC3048aMo12172C.mo12271u(70948761);
                Modifier modifierThen3 = C3352y.m14165b(companion2, "Label").then(modifierM7352o);
                InterfaceC3321k0 interfaceC3321k0M7207h3 = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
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
                function22.invoke(interfaceC3048aMo12172C, Integer.valueOf((i15 >> 6) & 14));
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(71034290);
                interfaceC3048aMo12172C.mo12262r();
            }
            Modifier modifierThen4 = C3352y.m14165b(companion2, "TextField").then(modifierM7352o);
            InterfaceC3321k0 interfaceC3321k0M7207h4 = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), true);
            int iM167445a5 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i5 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f5 = C3093f.m12883f(interfaceC3048aMo12172C, modifierThen4);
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
            C2024l c2024l4 = C2024l.f10204a;
            function2.invoke(interfaceC3048aMo12172C, Integer.valueOf((i15 >> 3) & 14));
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e(modifier, function2, function22, function3, function23, function24, z14, f14, interfaceC2006f1, i14));
        }
    }

    /* renamed from: i */
    public static final int m11319i(int i14, boolean z14, int i15, int i16, int i17, int i18, long j14, float f14, InterfaceC2006f1 interfaceC2006f1) {
        float f15 = f15813c * f14;
        float top = interfaceC2006f1.getTop() * f14;
        float bottom = interfaceC2006f1.getBottom() * f14;
        int iMax = Math.max(i14, i18);
        return Math.max(C38171b.m114355d(z14 ? i15 + f15 + iMax + bottom : top + iMax + bottom), Math.max(Math.max(i16, i17), C42753b.m134728m(j14)));
    }

    /* renamed from: j */
    public static final int m11320j(int i14, int i15, int i16, int i17, int i18, long j14) {
        return Math.max(i14 + Math.max(i16, Math.max(i17, i18)) + i15, C42753b.m134729n(j14));
    }

    @NotNull
    /* renamed from: k */
    public static final Modifier m11321k(@NotNull Modifier modifier, @NotNull BorderStroke borderStroke) {
        return C3082j.m12849d(modifier, new f(borderStroke.getWidth(), borderStroke));
    }

    /* renamed from: l */
    public static final float m11322l() {
        return f15811a;
    }

    /* renamed from: m */
    public static final float m11323m() {
        return f15812b;
    }

    /* renamed from: n */
    public static final float m11324n() {
        return f15813c;
    }

    /* renamed from: o */
    public static final void m11325o(AbstractC3298c1.a aVar, int i14, int i15, AbstractC3298c1 abstractC3298c1, AbstractC3298c1 abstractC3298c12, AbstractC3298c1 abstractC3298c13, AbstractC3298c1 abstractC3298c14, AbstractC3298c1 abstractC3298c15, boolean z14, int i16, int i17, float f14, float f15) {
        if (abstractC3298c14 != null) {
            AbstractC3298c1.a.m14006m(aVar, abstractC3298c14, 0, InterfaceC3070c.INSTANCE.m12806i().mo12814a(abstractC3298c14.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), i15), 0.0f, 4, null);
        }
        if (abstractC3298c15 != null) {
            AbstractC3298c1.a.m14006m(aVar, abstractC3298c15, i14 - abstractC3298c15.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), InterfaceC3070c.INSTANCE.m12806i().mo12814a(abstractC3298c15.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), i15), 0.0f, 4, null);
        }
        if (abstractC3298c12 != null) {
            AbstractC3298c1.a.m14006m(aVar, abstractC3298c12, C2832w3.m11268j(abstractC3298c14), (z14 ? InterfaceC3070c.INSTANCE.m12806i().mo12814a(abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), i15) : C38171b.m114355d(C2832w3.m11265g() * f15)) - C38171b.m114355d((r0 - i16) * f14), 0.0f, 4, null);
        }
        AbstractC3298c1.a.m14006m(aVar, abstractC3298c1, C2832w3.m11268j(abstractC3298c14), i17, 0.0f, 4, null);
        if (abstractC3298c13 != null) {
            AbstractC3298c1.a.m14006m(aVar, abstractC3298c13, C2832w3.m11268j(abstractC3298c14), i17, 0.0f, 4, null);
        }
    }

    /* renamed from: p */
    public static final void m11326p(AbstractC3298c1.a aVar, int i14, int i15, AbstractC3298c1 abstractC3298c1, AbstractC3298c1 abstractC3298c12, AbstractC3298c1 abstractC3298c13, AbstractC3298c1 abstractC3298c14, boolean z14, float f14, InterfaceC2006f1 interfaceC2006f1) {
        int iM114355d = C38171b.m114355d(interfaceC2006f1.getTop() * f14);
        if (abstractC3298c13 != null) {
            AbstractC3298c1.a.m14006m(aVar, abstractC3298c13, 0, InterfaceC3070c.INSTANCE.m12806i().mo12814a(abstractC3298c13.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), i15), 0.0f, 4, null);
        }
        if (abstractC3298c14 != null) {
            AbstractC3298c1.a.m14006m(aVar, abstractC3298c14, i14 - abstractC3298c14.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), InterfaceC3070c.INSTANCE.m12806i().mo12814a(abstractC3298c14.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), i15), 0.0f, 4, null);
        }
        AbstractC3298c1.a.m14006m(aVar, abstractC3298c1, C2832w3.m11268j(abstractC3298c13), z14 ? InterfaceC3070c.INSTANCE.m12806i().mo12814a(abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), i15) : iM114355d, 0.0f, 4, null);
        if (abstractC3298c12 != null) {
            if (z14) {
                iM114355d = InterfaceC3070c.INSTANCE.m12806i().mo12814a(abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), i15);
            }
            AbstractC3298c1.a.m14006m(aVar, abstractC3298c12, C2832w3.m11268j(abstractC3298c13), iM114355d, 0.0f, 4, null);
        }
    }

    /* renamed from: q */
    public static final int m11327q(int i14, int i15) {
        return i14 == Integer.MAX_VALUE ? i14 : i14 - i15;
    }
}
