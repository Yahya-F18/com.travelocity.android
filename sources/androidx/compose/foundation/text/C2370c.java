package androidx.compose.foundation.text;

import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.relocation.C2308d;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.foundation.text.input.internal.InterfaceC2482o;
import androidx.compose.foundation.text.input.internal.TextFieldCoreModifier;
import androidx.compose.foundation.text.input.internal.TextFieldTextLayoutModifier;
import androidx.compose.foundation.text.input.internal.TextLayoutState;
import androidx.compose.foundation.text.input.internal.TransformedTextFieldState;
import androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState;
import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.foundation.text.selection.C2592a;
import androidx.compose.foundation.text.selection.InterfaceC2618n;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.InterfaceC3438a1;
import androidx.compose.p019ui.platform.InterfaceC3528s2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import du3.C23268a;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p031b0.InterfaceC5805a;
import p031b0.InterfaceC5806b;
import p031b0.InterfaceC5807c;
import p031b0.InterfaceC5810f;
import p031b0.InterfaceC5811g;
import p166d2.InterfaceC21142b1;
import p166d2.TextFieldValue;
import p307i2.EnumC33518i;
import p367k1.InterfaceC38595a;
import p396l2.C42759h;
import p396l2.C42760i;
import p396l2.InterfaceC42755d;
import p421m1.C45869m0;
import p421m1.InterfaceC45853e0;
import p658v0.C76975c;
import p724x1.C81433t0;
import p724x1.TextLayoutResult;
import p724x1.TextStyle;

/* compiled from: BasicTextField.kt */
@Metadata(m122959d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aÝ\u0001\u0010%\u001a\u00020\u00182\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f28\b\u0002\u0010\u001a\u001a2\u0012\u0004\u0012\u00020\u0012\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0011¢\u0006\u0002\b\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\b\b\u0002\u0010$\u001a\u00020#H\u0007¢\u0006\u0004\b%\u0010&\u001aó\u0001\u0010*\u001a\u00020\u00182\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f28\b\u0002\u0010\u001a\u001a2\u0012\u0004\u0012\u00020\u0012\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0011¢\u0006\u0002\b\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\b\b\u0002\u0010$\u001a\u00020#2\b\b\u0002\u0010)\u001a\u00020\u0004H\u0001¢\u0006\u0004\b*\u0010+\u001a\u0017\u0010.\u001a\u00020\u00182\u0006\u0010-\u001a\u00020,H\u0001¢\u0006\u0004\b.\u0010/\u001a\u0017\u00100\u001a\u00020\u00182\u0006\u0010-\u001a\u00020,H\u0001¢\u0006\u0004\b0\u0010/\u001aæ\u0001\u0010?\u001a\u00020\u00182\u0006\u00102\u001a\u0002012\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u0018032\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u00106\u001a\u0002052\b\b\u0002\u00107\u001a\u00020\u00042\b\b\u0002\u00109\u001a\u0002082\b\b\u0002\u0010:\u001a\u0002082\b\b\u0002\u0010<\u001a\u00020;2\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0018032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2)\b\u0002\u0010>\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00180\u0013¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(=\u0012\u0004\u0012\u00020\u001803H\u0007¢\u0006\u0004\b?\u0010@\u001aæ\u0001\u0010B\u001a\u00020\u00182\u0006\u00102\u001a\u00020A2\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020\u0018032\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u00106\u001a\u0002052\b\b\u0002\u00107\u001a\u00020\u00042\b\b\u0002\u00109\u001a\u0002082\b\b\u0002\u0010:\u001a\u0002082\b\b\u0002\u0010<\u001a\u00020;2\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0018032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2)\b\u0002\u0010>\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00180\u0013¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(=\u0012\u0004\u0012\u00020\u001803H\u0007¢\u0006\u0004\bB\u0010C\u001aÚ\u0001\u0010D\u001a\u00020\u00182\u0006\u00102\u001a\u0002012\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u0018032\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u00106\u001a\u0002052\b\b\u0002\u00107\u001a\u00020\u00042\b\b\u0002\u00109\u001a\u0002082\b\b\u0002\u0010<\u001a\u00020;2\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0018032\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2)\b\u0002\u0010>\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00180\u0013¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(=\u0012\u0004\u0012\u00020\u001803H\u0007¢\u0006\u0004\bD\u0010E\"\u0014\u0010G\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010F\"\u0014\u0010J\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010I¨\u0006Q²\u0006\f\u0010L\u001a\u00020K8\nX\u008a\u0084\u0002²\u0006\f\u0010M\u001a\u00020K8\nX\u008a\u0084\u0002²\u0006\f\u0010N\u001a\u00020K8\nX\u008a\u0084\u0002²\u0006\u000e\u0010O\u001a\u00020A8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010P\u001a\u0002018\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/foundation/text/input/TextFieldState;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "", "enabled", "readOnly", "Lb0/a;", "inputTransformation", "Lx1/v0;", HeadingElement.JSON_PROPERTY_TEXT_STYLE, "Landroidx/compose/foundation/text/x;", "keyboardOptions", "Lb0/b;", "onKeyboardAction", "Lb0/g;", "lineLimits", "Lkotlin/Function2;", "Ll2/d;", "Lkotlin/Function0;", "Lx1/o0;", "Lkotlin/ParameterName;", "name", "getResult", "", "Lkotlin/ExtensionFunctionType;", "onTextLayout", "La0/l;", "interactionSource", "Landroidx/compose/ui/graphics/b0;", "cursorBrush", "Lb0/c;", "outputTransformation", "Lb0/f;", "decorator", "Landroidx/compose/foundation/ScrollState;", "scrollState", "b", "(Landroidx/compose/foundation/text/input/TextFieldState;Landroidx/compose/ui/Modifier;ZZLb0/a;Lx1/v0;Landroidx/compose/foundation/text/x;Lb0/b;Lb0/g;Lkotlin/jvm/functions/Function2;La0/l;Landroidx/compose/ui/graphics/b0;Lb0/c;Lb0/f;Landroidx/compose/foundation/ScrollState;Landroidx/compose/runtime/a;III)V", "Landroidx/compose/foundation/text/input/internal/o;", "codepointTransformation", "isPassword", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/input/TextFieldState;Landroidx/compose/ui/Modifier;ZZLb0/a;Lx1/v0;Landroidx/compose/foundation/text/x;Lb0/b;Lb0/g;Lkotlin/jvm/functions/Function2;La0/l;Landroidx/compose/ui/graphics/b0;Landroidx/compose/foundation/text/input/internal/o;Lb0/c;Lb0/f;Landroidx/compose/foundation/ScrollState;ZLandroidx/compose/runtime/a;III)V", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "selectionState", "j", "(Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Landroidx/compose/runtime/a;I)V", "l", "", "value", "Lkotlin/Function1;", "onValueChange", "Landroidx/compose/foundation/text/v;", "keyboardActions", "singleLine", "", "maxLines", "minLines", "Ld2/b1;", "visualTransformation", "innerTextField", "decorationBox", "d", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLx1/v0;Landroidx/compose/foundation/text/x;Landroidx/compose/foundation/text/v;ZIILd2/b1;Lkotlin/jvm/functions/Function1;La0/l;Landroidx/compose/ui/graphics/b0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "Ld2/q0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ld2/q0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLx1/v0;Landroidx/compose/foundation/text/x;Landroidx/compose/foundation/text/v;ZIILd2/b1;Lkotlin/jvm/functions/Function1;La0/l;Landroidx/compose/ui/graphics/b0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "e", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLx1/v0;Landroidx/compose/foundation/text/x;Landroidx/compose/foundation/text/v;ZILd2/b1;Lkotlin/jvm/functions/Function1;La0/l;Landroidx/compose/ui/graphics/b0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "Lb0/f;", "DefaultTextFieldDecorator", "Ll2/k;", "J", "MinTouchTargetSizeForHandles", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldHandleState;", "cursorHandleState", "startHandleState", "endHandleState", "textFieldValueState", "lastTextValue", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.c */
/* loaded from: classes.dex */
public final class C2370c {

    /* renamed from: a */
    @NotNull
    public static final InterfaceC5810f f12098a = o.f12240a;

    /* renamed from: b */
    public static final long f12099b;

    /* compiled from: BasicTextField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld2/q0;", "it", "", "invoke", "(Ld2/q0;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.c$b */
    public static final class b extends Lambda implements Function1<TextFieldValue, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TextFieldValue f12101d;

        /* renamed from: e */
        public final /* synthetic */ Function1<TextFieldValue, Unit> f12102e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(TextFieldValue textFieldValue, Function1<? super TextFieldValue, Unit> function1) {
            super(1);
            this.f12101d = textFieldValue;
            this.f12102e = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
            invoke2(textFieldValue);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull TextFieldValue textFieldValue) {
            if (Intrinsics.m123810e(this.f12101d, textFieldValue)) {
                return;
            }
            this.f12102e.invoke(textFieldValue);
        }
    }

    /* compiled from: BasicTextField.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.c$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TextFieldValue f12103d;

        /* renamed from: e */
        public final /* synthetic */ Function1<TextFieldValue, Unit> f12104e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f12105f;

        /* renamed from: g */
        public final /* synthetic */ boolean f12106g;

        /* renamed from: h */
        public final /* synthetic */ boolean f12107h;

        /* renamed from: i */
        public final /* synthetic */ TextStyle f12108i;

        /* renamed from: j */
        public final /* synthetic */ KeyboardOptions f12109j;

        /* renamed from: k */
        public final /* synthetic */ C2644v f12110k;

        /* renamed from: l */
        public final /* synthetic */ boolean f12111l;

        /* renamed from: m */
        public final /* synthetic */ int f12112m;

        /* renamed from: n */
        public final /* synthetic */ int f12113n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC21142b1 f12114o;

        /* renamed from: p */
        public final /* synthetic */ Function1<TextLayoutResult, Unit> f12115p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC0016l f12116q;

        /* renamed from: r */
        public final /* synthetic */ AbstractC3154b0 f12117r;

        /* renamed from: s */
        public final /* synthetic */ Function3<Function2<? super InterfaceC3048a, ? super Integer, Unit>, InterfaceC3048a, Integer, Unit> f12118s;

        /* renamed from: t */
        public final /* synthetic */ int f12119t;

        /* renamed from: u */
        public final /* synthetic */ int f12120u;

        /* renamed from: v */
        public final /* synthetic */ int f12121v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(TextFieldValue textFieldValue, Function1<? super TextFieldValue, Unit> function1, Modifier modifier, boolean z14, boolean z15, TextStyle textStyle, KeyboardOptions keyboardOptions, C2644v c2644v, boolean z16, int i14, int i15, InterfaceC21142b1 interfaceC21142b1, Function1<? super TextLayoutResult, Unit> function12, InterfaceC0016l interfaceC0016l, AbstractC3154b0 abstractC3154b0, Function3<? super Function2<? super InterfaceC3048a, ? super Integer, Unit>, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i16, int i17, int i18) {
            super(2);
            this.f12103d = textFieldValue;
            this.f12104e = function1;
            this.f12105f = modifier;
            this.f12106g = z14;
            this.f12107h = z15;
            this.f12108i = textStyle;
            this.f12109j = keyboardOptions;
            this.f12110k = c2644v;
            this.f12111l = z16;
            this.f12112m = i14;
            this.f12113n = i15;
            this.f12114o = interfaceC21142b1;
            this.f12115p = function12;
            this.f12116q = interfaceC0016l;
            this.f12117r = abstractC3154b0;
            this.f12118s = function3;
            this.f12119t = i16;
            this.f12120u = i17;
            this.f12121v = i18;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2370c.m8913c(this.f12103d, this.f12104e, this.f12105f, this.f12106g, this.f12107h, this.f12108i, this.f12109j, this.f12110k, this.f12111l, this.f12112m, this.f12113n, this.f12114o, this.f12115p, this.f12116q, this.f12117r, this.f12118s, interfaceC3048a, C53512x1.m167679a(this.f12119t | 1), C53512x1.m167679a(this.f12120u), this.f12121v);
        }
    }

    /* compiled from: BasicTextField.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.c$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f12123d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f12124e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f12125f;

        /* renamed from: g */
        public final /* synthetic */ boolean f12126g;

        /* renamed from: h */
        public final /* synthetic */ boolean f12127h;

        /* renamed from: i */
        public final /* synthetic */ TextStyle f12128i;

        /* renamed from: j */
        public final /* synthetic */ KeyboardOptions f12129j;

        /* renamed from: k */
        public final /* synthetic */ C2644v f12130k;

        /* renamed from: l */
        public final /* synthetic */ boolean f12131l;

        /* renamed from: m */
        public final /* synthetic */ int f12132m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC21142b1 f12133n;

        /* renamed from: o */
        public final /* synthetic */ Function1<TextLayoutResult, Unit> f12134o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC0016l f12135p;

        /* renamed from: q */
        public final /* synthetic */ AbstractC3154b0 f12136q;

        /* renamed from: r */
        public final /* synthetic */ Function3<Function2<? super InterfaceC3048a, ? super Integer, Unit>, InterfaceC3048a, Integer, Unit> f12137r;

        /* renamed from: s */
        public final /* synthetic */ int f12138s;

        /* renamed from: t */
        public final /* synthetic */ int f12139t;

        /* renamed from: u */
        public final /* synthetic */ int f12140u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(String str, Function1<? super String, Unit> function1, Modifier modifier, boolean z14, boolean z15, TextStyle textStyle, KeyboardOptions keyboardOptions, C2644v c2644v, boolean z16, int i14, InterfaceC21142b1 interfaceC21142b1, Function1<? super TextLayoutResult, Unit> function12, InterfaceC0016l interfaceC0016l, AbstractC3154b0 abstractC3154b0, Function3<? super Function2<? super InterfaceC3048a, ? super Integer, Unit>, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i15, int i16, int i17) {
            super(2);
            this.f12123d = str;
            this.f12124e = function1;
            this.f12125f = modifier;
            this.f12126g = z14;
            this.f12127h = z15;
            this.f12128i = textStyle;
            this.f12129j = keyboardOptions;
            this.f12130k = c2644v;
            this.f12131l = z16;
            this.f12132m = i14;
            this.f12133n = interfaceC21142b1;
            this.f12134o = function12;
            this.f12135p = interfaceC0016l;
            this.f12136q = abstractC3154b0;
            this.f12137r = function3;
            this.f12138s = i15;
            this.f12139t = i16;
            this.f12140u = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2370c.m8915e(this.f12123d, this.f12124e, this.f12125f, this.f12126g, this.f12127h, this.f12128i, this.f12129j, this.f12130k, this.f12131l, this.f12132m, this.f12133n, this.f12134o, this.f12135p, this.f12136q, this.f12137r, interfaceC3048a, C53512x1.m167679a(this.f12138s | 1), C53512x1.m167679a(this.f12139t), this.f12140u);
        }
    }

    /* compiled from: BasicTextField.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.c$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TextFieldState f12141d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f12142e;

        /* renamed from: f */
        public final /* synthetic */ boolean f12143f;

        /* renamed from: g */
        public final /* synthetic */ boolean f12144g;

        /* renamed from: h */
        public final /* synthetic */ TextStyle f12145h;

        /* renamed from: i */
        public final /* synthetic */ KeyboardOptions f12146i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC5811g f12147j;

        /* renamed from: k */
        public final /* synthetic */ Function2<InterfaceC42755d, Function0<TextLayoutResult>, Unit> f12148k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC0016l f12149l;

        /* renamed from: m */
        public final /* synthetic */ AbstractC3154b0 f12150m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC5810f f12151n;

        /* renamed from: o */
        public final /* synthetic */ ScrollState f12152o;

        /* renamed from: p */
        public final /* synthetic */ int f12153p;

        /* renamed from: q */
        public final /* synthetic */ int f12154q;

        /* renamed from: r */
        public final /* synthetic */ int f12155r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(TextFieldState textFieldState, Modifier modifier, boolean z14, boolean z15, InterfaceC5805a interfaceC5805a, TextStyle textStyle, KeyboardOptions keyboardOptions, InterfaceC5806b interfaceC5806b, InterfaceC5811g interfaceC5811g, Function2<? super InterfaceC42755d, ? super Function0<TextLayoutResult>, Unit> function2, InterfaceC0016l interfaceC0016l, AbstractC3154b0 abstractC3154b0, InterfaceC5807c interfaceC5807c, InterfaceC5810f interfaceC5810f, ScrollState scrollState, int i14, int i15, int i16) {
            super(2);
            this.f12141d = textFieldState;
            this.f12142e = modifier;
            this.f12143f = z14;
            this.f12144g = z15;
            this.f12145h = textStyle;
            this.f12146i = keyboardOptions;
            this.f12147j = interfaceC5811g;
            this.f12148k = function2;
            this.f12149l = interfaceC0016l;
            this.f12150m = abstractC3154b0;
            this.f12151n = interfaceC5810f;
            this.f12152o = scrollState;
            this.f12153p = i14;
            this.f12154q = i15;
            this.f12155r = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2370c.m8912b(this.f12141d, this.f12142e, this.f12143f, this.f12144g, null, this.f12145h, this.f12146i, null, this.f12147j, this.f12148k, this.f12149l, this.f12150m, null, this.f12151n, this.f12152o, interfaceC3048a, C53512x1.m167679a(this.f12153p | 1), C53512x1.m167679a(this.f12154q), this.f12155r);
        }
    }

    /* compiled from: BasicTextField.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.c$g */
    public static final class g extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ TransformedTextFieldState f12156d;

        /* renamed from: e */
        public final /* synthetic */ TextFieldSelectionState f12157e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC38595a f12158f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC3438a1 f12159g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC3528s2 f12160h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC42755d f12161i;

        /* renamed from: j */
        public final /* synthetic */ boolean f12162j;

        /* renamed from: k */
        public final /* synthetic */ boolean f12163k;

        /* renamed from: l */
        public final /* synthetic */ boolean f12164l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(TransformedTextFieldState transformedTextFieldState, InterfaceC5805a interfaceC5805a, TextFieldSelectionState textFieldSelectionState, InterfaceC38595a interfaceC38595a, InterfaceC3438a1 interfaceC3438a1, InterfaceC3528s2 interfaceC3528s2, InterfaceC42755d interfaceC42755d, boolean z14, boolean z15, boolean z16) {
            super(0);
            this.f12156d = transformedTextFieldState;
            this.f12157e = textFieldSelectionState;
            this.f12158f = interfaceC38595a;
            this.f12159g = interfaceC3438a1;
            this.f12160h = interfaceC3528s2;
            this.f12161i = interfaceC42755d;
            this.f12162j = z14;
            this.f12163k = z15;
            this.f12164l = z16;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f12156d.m9135C(null);
            this.f12157e.m9669E0(this.f12158f, this.f12159g, this.f12160h, this.f12161i, this.f12162j, this.f12163k, this.f12164l);
        }
    }

    /* compiled from: BasicTextField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.c$h */
    public static final class h extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ TextFieldSelectionState f12165d;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"androidx/compose/foundation/text/c$h$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: androidx.compose.foundation.text.c$h$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ TextFieldSelectionState f12166a;

            public a(TextFieldSelectionState textFieldSelectionState) {
                this.f12166a = textFieldSelectionState;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f12166a.m9680P();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(TextFieldSelectionState textFieldSelectionState) {
            super(1);
            this.f12165d = textFieldSelectionState;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 c53423d0) {
            return new a(this.f12165d);
        }
    }

    /* compiled from: BasicTextField.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.c$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5810f f12167d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC5811g f12168e;

        /* renamed from: f */
        public final /* synthetic */ TextLayoutState f12169f;

        /* renamed from: g */
        public final /* synthetic */ TextStyle f12170g;

        /* renamed from: h */
        public final /* synthetic */ boolean f12171h;

        /* renamed from: i */
        public final /* synthetic */ boolean f12172i;

        /* renamed from: j */
        public final /* synthetic */ boolean f12173j;

        /* renamed from: k */
        public final /* synthetic */ TransformedTextFieldState f12174k;

        /* renamed from: l */
        public final /* synthetic */ TextFieldSelectionState f12175l;

        /* renamed from: m */
        public final /* synthetic */ AbstractC3154b0 f12176m;

        /* renamed from: n */
        public final /* synthetic */ boolean f12177n;

        /* renamed from: o */
        public final /* synthetic */ boolean f12178o;

        /* renamed from: p */
        public final /* synthetic */ ScrollState f12179p;

        /* renamed from: q */
        public final /* synthetic */ EnumC1906c0 f12180q;

        /* renamed from: r */
        public final /* synthetic */ boolean f12181r;

        /* renamed from: s */
        public final /* synthetic */ Function2<InterfaceC42755d, Function0<TextLayoutResult>, Unit> f12182s;

        /* compiled from: BasicTextField.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.foundation.text.c$i$a */
        public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5811g f12183d;

            /* renamed from: e */
            public final /* synthetic */ TextLayoutState f12184e;

            /* renamed from: f */
            public final /* synthetic */ TextStyle f12185f;

            /* renamed from: g */
            public final /* synthetic */ boolean f12186g;

            /* renamed from: h */
            public final /* synthetic */ boolean f12187h;

            /* renamed from: i */
            public final /* synthetic */ boolean f12188i;

            /* renamed from: j */
            public final /* synthetic */ TransformedTextFieldState f12189j;

            /* renamed from: k */
            public final /* synthetic */ TextFieldSelectionState f12190k;

            /* renamed from: l */
            public final /* synthetic */ AbstractC3154b0 f12191l;

            /* renamed from: m */
            public final /* synthetic */ boolean f12192m;

            /* renamed from: n */
            public final /* synthetic */ boolean f12193n;

            /* renamed from: o */
            public final /* synthetic */ ScrollState f12194o;

            /* renamed from: p */
            public final /* synthetic */ EnumC1906c0 f12195p;

            /* renamed from: q */
            public final /* synthetic */ boolean f12196q;

            /* renamed from: r */
            public final /* synthetic */ Function2<InterfaceC42755d, Function0<TextLayoutResult>, Unit> f12197r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC5811g interfaceC5811g, TextLayoutState textLayoutState, TextStyle textStyle, boolean z14, boolean z15, boolean z16, TransformedTextFieldState transformedTextFieldState, TextFieldSelectionState textFieldSelectionState, AbstractC3154b0 abstractC3154b0, boolean z17, boolean z18, ScrollState scrollState, EnumC1906c0 enumC1906c0, boolean z19, Function2<? super InterfaceC42755d, ? super Function0<TextLayoutResult>, Unit> function2) {
                super(2);
                this.f12183d = interfaceC5811g;
                this.f12184e = textLayoutState;
                this.f12185f = textStyle;
                this.f12186g = z14;
                this.f12187h = z15;
                this.f12188i = z16;
                this.f12189j = transformedTextFieldState;
                this.f12190k = textFieldSelectionState;
                this.f12191l = abstractC3154b0;
                this.f12192m = z17;
                this.f12193n = z18;
                this.f12194o = scrollState;
                this.f12195p = enumC1906c0;
                this.f12196q = z19;
                this.f12197r = function2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                int minHeightInLines;
                int maxHeightInLines;
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1969169726, i14, -1, "androidx.compose.foundation.text.BasicTextField.<anonymous>.<anonymous>.<anonymous> (BasicTextField.kt:346)");
                }
                InterfaceC5811g interfaceC5811g = this.f12183d;
                if (interfaceC5811g instanceof InterfaceC5811g.MultiLine) {
                    minHeightInLines = ((InterfaceC5811g.MultiLine) interfaceC5811g).getMinHeightInLines();
                    maxHeightInLines = ((InterfaceC5811g.MultiLine) this.f12183d).getMaxHeightInLines();
                } else {
                    minHeightInLines = 1;
                    maxHeightInLines = 1;
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierThen = C3080h.m12844b(C2645v0.m10428a(C2572l.m9821a(C2043r1.m7576k(companion, this.f12184e.m9115g(), 0.0f, 2, null), this.f12185f, minHeightInLines, maxHeightInLines), this.f12185f)).then(new TextFieldCoreModifier(this.f12186g && this.f12187h, this.f12188i, this.f12184e, this.f12189j, this.f12190k, this.f12191l, this.f12192m && !this.f12193n, this.f12194o, this.f12195p));
                TextLayoutState textLayoutState = this.f12184e;
                TransformedTextFieldState transformedTextFieldState = this.f12189j;
                TextStyle textStyle = this.f12185f;
                boolean z14 = this.f12196q;
                Function2<InterfaceC42755d, Function0<TextLayoutResult>, Unit> function2 = this.f12197r;
                boolean z15 = this.f12192m;
                boolean z16 = this.f12186g;
                boolean z17 = this.f12187h;
                TextFieldSelectionState textFieldSelectionState = this.f12190k;
                boolean z18 = this.f12193n;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), true);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierThen);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2024l c2024l = C2024l.f10204a;
                BoxKt.m7200a(C2308d.m8650b(companion, textLayoutState.getBringIntoViewRequester()).then(new TextFieldTextLayoutModifier(textLayoutState, transformedTextFieldState, textStyle, z14, function2)), interfaceC3048a, 0);
                if (z15 && z16 && z17 && textFieldSelectionState.m9700j0()) {
                    interfaceC3048a.mo12271u(-1325530694);
                    C2370c.m8922l(textFieldSelectionState, interfaceC3048a, 0);
                    if (z18) {
                        interfaceC3048a.mo12271u(-1325177728);
                        interfaceC3048a.mo12262r();
                    } else {
                        interfaceC3048a.mo12271u(-1325351669);
                        C2370c.m8920j(textFieldSelectionState, interfaceC3048a, 0);
                        interfaceC3048a.mo12262r();
                    }
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(-1325155904);
                    interfaceC3048a.mo12262r();
                }
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(InterfaceC5810f interfaceC5810f, InterfaceC5811g interfaceC5811g, TextLayoutState textLayoutState, TextStyle textStyle, boolean z14, boolean z15, boolean z16, TransformedTextFieldState transformedTextFieldState, TextFieldSelectionState textFieldSelectionState, AbstractC3154b0 abstractC3154b0, boolean z17, boolean z18, ScrollState scrollState, EnumC1906c0 enumC1906c0, boolean z19, Function2<? super InterfaceC42755d, ? super Function0<TextLayoutResult>, Unit> function2) {
            super(2);
            this.f12167d = interfaceC5810f;
            this.f12168e = interfaceC5811g;
            this.f12169f = textLayoutState;
            this.f12170g = textStyle;
            this.f12171h = z14;
            this.f12172i = z15;
            this.f12173j = z16;
            this.f12174k = transformedTextFieldState;
            this.f12175l = textFieldSelectionState;
            this.f12176m = abstractC3154b0;
            this.f12177n = z17;
            this.f12178o = z18;
            this.f12179p = scrollState;
            this.f12180q = enumC1906c0;
            this.f12181r = z19;
            this.f12182s = function2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-673241599, i14, -1, "androidx.compose.foundation.text.BasicTextField.<anonymous>.<anonymous> (BasicTextField.kt:344)");
            }
            InterfaceC5810f interfaceC5810f = this.f12167d;
            if (interfaceC5810f == null) {
                interfaceC5810f = C2370c.f12098a;
            }
            interfaceC5810f.mo8934a(C76975c.m241308e(1969169726, true, new a(this.f12168e, this.f12169f, this.f12170g, this.f12171h, this.f12172i, this.f12173j, this.f12174k, this.f12175l, this.f12176m, this.f12177n, this.f12178o, this.f12179p, this.f12180q, this.f12181r, this.f12182s), interfaceC3048a, 54), interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: BasicTextField.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.c$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TextFieldState f12198d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f12199e;

        /* renamed from: f */
        public final /* synthetic */ boolean f12200f;

        /* renamed from: g */
        public final /* synthetic */ boolean f12201g;

        /* renamed from: h */
        public final /* synthetic */ TextStyle f12202h;

        /* renamed from: i */
        public final /* synthetic */ KeyboardOptions f12203i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC5811g f12204j;

        /* renamed from: k */
        public final /* synthetic */ Function2<InterfaceC42755d, Function0<TextLayoutResult>, Unit> f12205k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC0016l f12206l;

        /* renamed from: m */
        public final /* synthetic */ AbstractC3154b0 f12207m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC2482o f12208n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC5810f f12209o;

        /* renamed from: p */
        public final /* synthetic */ ScrollState f12210p;

        /* renamed from: q */
        public final /* synthetic */ boolean f12211q;

        /* renamed from: r */
        public final /* synthetic */ int f12212r;

        /* renamed from: s */
        public final /* synthetic */ int f12213s;

        /* renamed from: t */
        public final /* synthetic */ int f12214t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(TextFieldState textFieldState, Modifier modifier, boolean z14, boolean z15, InterfaceC5805a interfaceC5805a, TextStyle textStyle, KeyboardOptions keyboardOptions, InterfaceC5806b interfaceC5806b, InterfaceC5811g interfaceC5811g, Function2<? super InterfaceC42755d, ? super Function0<TextLayoutResult>, Unit> function2, InterfaceC0016l interfaceC0016l, AbstractC3154b0 abstractC3154b0, InterfaceC2482o interfaceC2482o, InterfaceC5807c interfaceC5807c, InterfaceC5810f interfaceC5810f, ScrollState scrollState, boolean z16, int i14, int i15, int i16) {
            super(2);
            this.f12198d = textFieldState;
            this.f12199e = modifier;
            this.f12200f = z14;
            this.f12201g = z15;
            this.f12202h = textStyle;
            this.f12203i = keyboardOptions;
            this.f12204j = interfaceC5811g;
            this.f12205k = function2;
            this.f12206l = interfaceC0016l;
            this.f12207m = abstractC3154b0;
            this.f12208n = interfaceC2482o;
            this.f12209o = interfaceC5810f;
            this.f12210p = scrollState;
            this.f12211q = z16;
            this.f12212r = i14;
            this.f12213s = i15;
            this.f12214t = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2370c.m8911a(this.f12198d, this.f12199e, this.f12200f, this.f12201g, null, this.f12202h, this.f12203i, null, this.f12204j, this.f12205k, this.f12206l, this.f12207m, this.f12208n, null, this.f12209o, this.f12210p, this.f12211q, interfaceC3048a, C53512x1.m167679a(this.f12212r | 1), C53512x1.m167679a(this.f12213s), this.f12214t);
        }
    }

    /* compiled from: BasicTextField.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.c$l */
    public static final class l extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ TextFieldValue f12216d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<TextFieldValue> f12217e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(TextFieldValue textFieldValue, InterfaceC53449i1<TextFieldValue> interfaceC53449i1) {
            super(0);
            this.f12216d = textFieldValue;
            this.f12217e = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (C81433t0.m257760g(this.f12216d.getSelection(), C2370c.m8916f(this.f12217e).getSelection()) && Intrinsics.m123810e(this.f12216d.getComposition(), C2370c.m8916f(this.f12217e).getComposition())) {
                return;
            }
            C2370c.m8917g(this.f12217e, this.f12216d);
        }
    }

    /* compiled from: BasicTextField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld2/q0;", "newTextFieldValueState", "", "invoke", "(Ld2/q0;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.c$m */
    public static final class m extends Lambda implements Function1<TextFieldValue, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<String, Unit> f12218d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<TextFieldValue> f12219e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<String> f12220f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public m(Function1<? super String, Unit> function1, InterfaceC53449i1<TextFieldValue> interfaceC53449i1, InterfaceC53449i1<String> interfaceC53449i12) {
            super(1);
            this.f12218d = function1;
            this.f12219e = interfaceC53449i1;
            this.f12220f = interfaceC53449i12;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
            invoke2(textFieldValue);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull TextFieldValue textFieldValue) {
            C2370c.m8917g(this.f12219e, textFieldValue);
            boolean zM123810e = Intrinsics.m123810e(C2370c.m8918h(this.f12220f), textFieldValue.m62133h());
            C2370c.m8919i(this.f12220f, textFieldValue.m62133h());
            if (zM123810e) {
                return;
            }
            this.f12218d.invoke(textFieldValue.m62133h());
        }
    }

    /* compiled from: BasicTextField.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.c$n */
    public static final class n extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f12221d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f12222e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f12223f;

        /* renamed from: g */
        public final /* synthetic */ boolean f12224g;

        /* renamed from: h */
        public final /* synthetic */ boolean f12225h;

        /* renamed from: i */
        public final /* synthetic */ TextStyle f12226i;

        /* renamed from: j */
        public final /* synthetic */ KeyboardOptions f12227j;

        /* renamed from: k */
        public final /* synthetic */ C2644v f12228k;

        /* renamed from: l */
        public final /* synthetic */ boolean f12229l;

        /* renamed from: m */
        public final /* synthetic */ int f12230m;

        /* renamed from: n */
        public final /* synthetic */ int f12231n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC21142b1 f12232o;

        /* renamed from: p */
        public final /* synthetic */ Function1<TextLayoutResult, Unit> f12233p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC0016l f12234q;

        /* renamed from: r */
        public final /* synthetic */ AbstractC3154b0 f12235r;

        /* renamed from: s */
        public final /* synthetic */ Function3<Function2<? super InterfaceC3048a, ? super Integer, Unit>, InterfaceC3048a, Integer, Unit> f12236s;

        /* renamed from: t */
        public final /* synthetic */ int f12237t;

        /* renamed from: u */
        public final /* synthetic */ int f12238u;

        /* renamed from: v */
        public final /* synthetic */ int f12239v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public n(String str, Function1<? super String, Unit> function1, Modifier modifier, boolean z14, boolean z15, TextStyle textStyle, KeyboardOptions keyboardOptions, C2644v c2644v, boolean z16, int i14, int i15, InterfaceC21142b1 interfaceC21142b1, Function1<? super TextLayoutResult, Unit> function12, InterfaceC0016l interfaceC0016l, AbstractC3154b0 abstractC3154b0, Function3<? super Function2<? super InterfaceC3048a, ? super Integer, Unit>, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i16, int i17, int i18) {
            super(2);
            this.f12221d = str;
            this.f12222e = function1;
            this.f12223f = modifier;
            this.f12224g = z14;
            this.f12225h = z15;
            this.f12226i = textStyle;
            this.f12227j = keyboardOptions;
            this.f12228k = c2644v;
            this.f12229l = z16;
            this.f12230m = i14;
            this.f12231n = i15;
            this.f12232o = interfaceC21142b1;
            this.f12233p = function12;
            this.f12234q = interfaceC0016l;
            this.f12235r = abstractC3154b0;
            this.f12236s = function3;
            this.f12237t = i16;
            this.f12238u = i17;
            this.f12239v = i18;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2370c.m8914d(this.f12221d, this.f12222e, this.f12223f, this.f12224g, this.f12225h, this.f12226i, this.f12227j, this.f12228k, this.f12229l, this.f12230m, this.f12231n, this.f12232o, this.f12233p, this.f12234q, this.f12235r, this.f12236s, interfaceC3048a, C53512x1.m167679a(this.f12237t | 1), C53512x1.m167679a(this.f12238u), this.f12239v);
        }
    }

    /* compiled from: BasicTextField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lkotlin/Function0;", "", "it", "<anonymous>", "(Lkotlin/jvm/functions/Function0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.c$o */
    public static final class o implements InterfaceC5810f {

        /* renamed from: a */
        public static final o f12240a = new o();

        /* compiled from: BasicTextField.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.text.c$o$a */
        public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: e */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f12242e;

            /* renamed from: f */
            public final /* synthetic */ int f12243f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14) {
                super(2);
                this.f12242e = function2;
                this.f12243f = i14;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                o.this.mo8934a(this.f12242e, interfaceC3048a, C53512x1.m167679a(this.f12243f | 1));
            }
        }

        @Override // p031b0.InterfaceC5810f
        /* renamed from: a */
        public final void mo8934a(@NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1669748801);
            if ((i14 & 6) == 0) {
                i15 = (interfaceC3048aMo12172C.mo12203Q(function2) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i14 & 48) == 0) {
                i15 |= interfaceC3048aMo12172C.mo12268t(this) ? 32 : 16;
            }
            if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
                interfaceC3048aMo12172C.mo12256p();
            } else {
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1669748801, i15, -1, "androidx.compose.foundation.text.DefaultTextFieldDecorator.<no name provided>.Decoration (BasicTextField.kt:487)");
                }
                function2.invoke(interfaceC3048aMo12172C, Integer.valueOf(i15 & 14));
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
            InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
            if (interfaceC53450i2Mo12181F != null) {
                interfaceC53450i2Mo12181F.mo12535a(new a(function2, i14));
            }
        }
    }

    /* compiled from: BasicTextField.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ld1/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.c$p */
    public static final class p implements InterfaceC2618n {

        /* renamed from: d */
        public final /* synthetic */ TextFieldSelectionState f12244d;

        public p(TextFieldSelectionState textFieldSelectionState) {
            this.f12244d = textFieldSelectionState;
        }

        @Override // androidx.compose.foundation.text.selection.InterfaceC2618n
        /* renamed from: a */
        public final long mo8796a() {
            return this.f12244d.m9683S(true).getPosition();
        }
    }

    /* compiled from: BasicTextField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.BasicTextFieldKt$TextFieldCursorHandle$2$1", m123675f = "BasicTextField.kt", m123676l = {430}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.c$q */
    public static final class q extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f12245d;

        /* renamed from: e */
        public /* synthetic */ Object f12246e;

        /* renamed from: f */
        public final /* synthetic */ TextFieldSelectionState f12247f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(TextFieldSelectionState textFieldSelectionState, Continuation<? super q> continuation) {
            super(2, continuation);
            this.f12247f = textFieldSelectionState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            q qVar = new q(this.f12247f, continuation);
            qVar.f12246e = obj;
            return qVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f12245d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f12246e;
                TextFieldSelectionState textFieldSelectionState = this.f12247f;
                this.f12245d = 1;
                if (textFieldSelectionState.m9671G(interfaceC45853e0, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((q) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BasicTextField.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.c$r */
    public static final class r extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TextFieldSelectionState f12248d;

        /* renamed from: e */
        public final /* synthetic */ int f12249e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(TextFieldSelectionState textFieldSelectionState, int i14) {
            super(2);
            this.f12248d = textFieldSelectionState;
            this.f12249e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2370c.m8920j(this.f12248d, interfaceC3048a, C53512x1.m167679a(this.f12249e | 1));
        }
    }

    /* compiled from: BasicTextField.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/selection/TextFieldHandleState;", "g", "()Landroidx/compose/foundation/text/input/internal/selection/TextFieldHandleState;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.c$s */
    public static final class s extends Lambda implements Function0<TextFieldHandleState> {

        /* renamed from: d */
        public final /* synthetic */ TextFieldSelectionState f12250d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(TextFieldSelectionState textFieldSelectionState) {
            super(0);
            this.f12250d = textFieldSelectionState;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final TextFieldHandleState invoke() {
            return this.f12250d.m9683S(false);
        }
    }

    /* compiled from: BasicTextField.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ld1/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.c$t */
    public static final class t implements InterfaceC2618n {

        /* renamed from: d */
        public final /* synthetic */ TextFieldSelectionState f12251d;

        public t(TextFieldSelectionState textFieldSelectionState) {
            this.f12251d = textFieldSelectionState;
        }

        @Override // androidx.compose.foundation.text.selection.InterfaceC2618n
        /* renamed from: a */
        public final long mo8796a() {
            return this.f12251d.m9691a0(true, true).getPosition();
        }
    }

    /* compiled from: BasicTextField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.BasicTextFieldKt$TextFieldSelectionHandles$2$1", m123675f = "BasicTextField.kt", m123676l = {458}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.c$u */
    public static final class u extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f12252d;

        /* renamed from: e */
        public /* synthetic */ Object f12253e;

        /* renamed from: f */
        public final /* synthetic */ TextFieldSelectionState f12254f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(TextFieldSelectionState textFieldSelectionState, Continuation<? super u> continuation) {
            super(2, continuation);
            this.f12254f = textFieldSelectionState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            u uVar = new u(this.f12254f, continuation);
            uVar.f12253e = obj;
            return uVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f12252d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f12253e;
                TextFieldSelectionState textFieldSelectionState = this.f12254f;
                this.f12252d = 1;
                if (textFieldSelectionState.m9709s0(interfaceC45853e0, true, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((u) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BasicTextField.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ld1/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.c$v */
    public static final class v implements InterfaceC2618n {

        /* renamed from: d */
        public final /* synthetic */ TextFieldSelectionState f12255d;

        public v(TextFieldSelectionState textFieldSelectionState) {
            this.f12255d = textFieldSelectionState;
        }

        @Override // androidx.compose.foundation.text.selection.InterfaceC2618n
        /* renamed from: a */
        public final long mo8796a() {
            return this.f12255d.m9691a0(false, true).getPosition();
        }
    }

    /* compiled from: BasicTextField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.BasicTextFieldKt$TextFieldSelectionHandles$4$1", m123675f = "BasicTextField.kt", m123676l = {481}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.c$w */
    public static final class w extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f12256d;

        /* renamed from: e */
        public /* synthetic */ Object f12257e;

        /* renamed from: f */
        public final /* synthetic */ TextFieldSelectionState f12258f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(TextFieldSelectionState textFieldSelectionState, Continuation<? super w> continuation) {
            super(2, continuation);
            this.f12258f = textFieldSelectionState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            w wVar = new w(this.f12258f, continuation);
            wVar.f12257e = obj;
            return wVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f12256d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f12257e;
                TextFieldSelectionState textFieldSelectionState = this.f12258f;
                this.f12256d = 1;
                if (textFieldSelectionState.m9709s0(interfaceC45853e0, false, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((w) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BasicTextField.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.c$x */
    public static final class x extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TextFieldSelectionState f12259d;

        /* renamed from: e */
        public final /* synthetic */ int f12260e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(TextFieldSelectionState textFieldSelectionState, int i14) {
            super(2);
            this.f12259d = textFieldSelectionState;
            this.f12260e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2370c.m8922l(this.f12259d, interfaceC3048a, C53512x1.m167679a(this.f12260e | 1));
        }
    }

    /* compiled from: BasicTextField.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/selection/TextFieldHandleState;", "g", "()Landroidx/compose/foundation/text/input/internal/selection/TextFieldHandleState;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.c$y */
    public static final class y extends Lambda implements Function0<TextFieldHandleState> {

        /* renamed from: d */
        public final /* synthetic */ TextFieldSelectionState f12261d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(TextFieldSelectionState textFieldSelectionState) {
            super(0);
            this.f12261d = textFieldSelectionState;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final TextFieldHandleState invoke() {
            return this.f12261d.m9691a0(false, false);
        }
    }

    /* compiled from: BasicTextField.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/selection/TextFieldHandleState;", "g", "()Landroidx/compose/foundation/text/input/internal/selection/TextFieldHandleState;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.c$z */
    public static final class z extends Lambda implements Function0<TextFieldHandleState> {

        /* renamed from: d */
        public final /* synthetic */ TextFieldSelectionState f12262d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(TextFieldSelectionState textFieldSelectionState) {
            super(0);
            this.f12262d = textFieldSelectionState;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final TextFieldHandleState invoke() {
            return this.f12262d.m9691a0(true, false);
        }
    }

    static {
        float f14 = 40;
        f12099b = C42760i.m134774b(C42759h.m134762p(f14), C42759h.m134762p(f14));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x05ef  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x05fb  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x05ff  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x062e  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x068c  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x06af  */
    /* JADX WARN: Removed duplicated region for block: B:358:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ac  */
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
    public static final void m8911a(@org.jetbrains.annotations.NotNull androidx.compose.foundation.text.input.TextFieldState r43, androidx.compose.p019ui.Modifier r44, boolean r45, boolean r46, p031b0.InterfaceC5805a r47, p724x1.TextStyle r48, androidx.compose.foundation.text.KeyboardOptions r49, p031b0.InterfaceC5806b r50, p031b0.InterfaceC5811g r51, kotlin.jvm.functions.Function2<? super p396l2.InterfaceC42755d, ? super kotlin.jvm.functions.Function0<p724x1.TextLayoutResult>, kotlin.Unit> r52, p002a0.InterfaceC0016l r53, androidx.compose.p019ui.graphics.AbstractC3154b0 r54, androidx.compose.foundation.text.input.internal.InterfaceC2482o r55, p031b0.InterfaceC5807c r56, p031b0.InterfaceC5810f r57, androidx.compose.foundation.ScrollState r58, boolean r59, androidx.compose.runtime.InterfaceC3048a r60, int r61, int r62, int r63) {
        /*
            Method dump skipped, instructions count: 1733
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.C2370c.m8911a(androidx.compose.foundation.text.input.TextFieldState, androidx.compose.ui.Modifier, boolean, boolean, b0.a, x1.v0, androidx.compose.foundation.text.x, b0.b, b0.g, kotlin.jvm.functions.Function2, a0.l, androidx.compose.ui.graphics.b0, androidx.compose.foundation.text.input.internal.o, b0.c, b0.f, androidx.compose.foundation.ScrollState, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:235:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010f  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8912b(@org.jetbrains.annotations.NotNull androidx.compose.foundation.text.input.TextFieldState r37, androidx.compose.p019ui.Modifier r38, boolean r39, boolean r40, p031b0.InterfaceC5805a r41, p724x1.TextStyle r42, androidx.compose.foundation.text.KeyboardOptions r43, p031b0.InterfaceC5806b r44, p031b0.InterfaceC5811g r45, kotlin.jvm.functions.Function2<? super p396l2.InterfaceC42755d, ? super kotlin.jvm.functions.Function0<p724x1.TextLayoutResult>, kotlin.Unit> r46, p002a0.InterfaceC0016l r47, androidx.compose.p019ui.graphics.AbstractC3154b0 r48, p031b0.InterfaceC5807c r49, p031b0.InterfaceC5810f r50, androidx.compose.foundation.ScrollState r51, androidx.compose.runtime.InterfaceC3048a r52, int r53, int r54, int r55) {
        /*
            Method dump skipped, instructions count: 850
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.C2370c.m8912b(androidx.compose.foundation.text.input.TextFieldState, androidx.compose.ui.Modifier, boolean, boolean, b0.a, x1.v0, androidx.compose.foundation.text.x, b0.b, b0.g, kotlin.jvm.functions.Function2, a0.l, androidx.compose.ui.graphics.b0, b0.c, b0.f, androidx.compose.foundation.ScrollState, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:261:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011f  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8913c(@org.jetbrains.annotations.NotNull p166d2.TextFieldValue r38, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super p166d2.TextFieldValue, kotlin.Unit> r39, androidx.compose.p019ui.Modifier r40, boolean r41, boolean r42, p724x1.TextStyle r43, androidx.compose.foundation.text.KeyboardOptions r44, androidx.compose.foundation.text.C2644v r45, boolean r46, int r47, int r48, p166d2.InterfaceC21142b1 r49, kotlin.jvm.functions.Function1<? super p724x1.TextLayoutResult, kotlin.Unit> r50, p002a0.InterfaceC0016l r51, androidx.compose.p019ui.graphics.AbstractC3154b0 r52, kotlin.jvm.functions.Function3<? super kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit>, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r53, androidx.compose.runtime.InterfaceC3048a r54, int r55, int r56, int r57) {
        /*
            Method dump skipped, instructions count: 1025
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.C2370c.m8913c(d2.q0, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, boolean, x1.v0, androidx.compose.foundation.text.x, androidx.compose.foundation.text.v, boolean, int, int, d2.b1, kotlin.jvm.functions.Function1, a0.l, androidx.compose.ui.graphics.b0, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:277:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011d  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8914d(@org.jetbrains.annotations.NotNull java.lang.String r37, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r38, androidx.compose.p019ui.Modifier r39, boolean r40, boolean r41, p724x1.TextStyle r42, androidx.compose.foundation.text.KeyboardOptions r43, androidx.compose.foundation.text.C2644v r44, boolean r45, int r46, int r47, p166d2.InterfaceC21142b1 r48, kotlin.jvm.functions.Function1<? super p724x1.TextLayoutResult, kotlin.Unit> r49, p002a0.InterfaceC0016l r50, androidx.compose.p019ui.graphics.AbstractC3154b0 r51, kotlin.jvm.functions.Function3<? super kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit>, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r52, androidx.compose.runtime.InterfaceC3048a r53, int r54, int r55, int r56) {
        /*
            Method dump skipped, instructions count: 1134
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.C2370c.m8914d(java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, boolean, x1.v0, androidx.compose.foundation.text.x, androidx.compose.foundation.text.v, boolean, int, int, d2.b1, kotlin.jvm.functions.Function1, a0.l, androidx.compose.ui.graphics.b0, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:224:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0122  */
    @kotlin.Deprecated
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final /* synthetic */ void m8915e(java.lang.String r35, kotlin.jvm.functions.Function1 r36, androidx.compose.p019ui.Modifier r37, boolean r38, boolean r39, p724x1.TextStyle r40, androidx.compose.foundation.text.KeyboardOptions r41, androidx.compose.foundation.text.C2644v r42, boolean r43, int r44, p166d2.InterfaceC21142b1 r45, kotlin.jvm.functions.Function1 r46, p002a0.InterfaceC0016l r47, androidx.compose.p019ui.graphics.AbstractC3154b0 r48, kotlin.jvm.functions.Function3 r49, androidx.compose.runtime.InterfaceC3048a r50, int r51, int r52, int r53) {
        /*
            Method dump skipped, instructions count: 822
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.C2370c.m8915e(java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, boolean, x1.v0, androidx.compose.foundation.text.x, androidx.compose.foundation.text.v, boolean, int, d2.b1, kotlin.jvm.functions.Function1, a0.l, androidx.compose.ui.graphics.b0, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: f */
    public static final TextFieldValue m8916f(InterfaceC53449i1<TextFieldValue> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: g */
    public static final void m8917g(InterfaceC53449i1<TextFieldValue> interfaceC53449i1, TextFieldValue textFieldValue) {
        interfaceC53449i1.setValue(textFieldValue);
    }

    /* renamed from: h */
    public static final String m8918h(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: i */
    public static final void m8919i(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: j */
    public static final void m8920j(@NotNull TextFieldSelectionState textFieldSelectionState, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1991581797);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(textFieldSelectionState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1991581797, i15, -1, "androidx.compose.foundation.text.TextFieldCursorHandle (BasicTextField.kt:414)");
            }
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(textFieldSelectionState);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53493s2.m167617d(new s(textFieldSelectionState));
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            if (m8921k((InterfaceC53426d3) objMo12199O).getVisible()) {
                interfaceC3048aMo12172C.mo12271u(-317096444);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(textFieldSelectionState);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new p(textFieldSelectionState);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                InterfaceC2618n interfaceC2618n = (InterfaceC2618n) objMo12199O2;
                Modifier.Companion companion = Modifier.INSTANCE;
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(textFieldSelectionState);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new q(textFieldSelectionState, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                C2364a.m8847a(interfaceC2618n, C45869m0.m144485d(companion, textFieldSelectionState, (Function2) objMo12199O3), f12099b, interfaceC3048aMo12172C, 384, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-316671682);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new r(textFieldSelectionState, i14));
        }
    }

    /* renamed from: k */
    public static final TextFieldHandleState m8921k(InterfaceC53426d3<TextFieldHandleState> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: l */
    public static final void m8922l(@NotNull TextFieldSelectionState textFieldSelectionState, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2025287684);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(textFieldSelectionState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2025287684, i15, -1, "androidx.compose.foundation.text.TextFieldSelectionHandles (BasicTextField.kt:439)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53493s2.m167617d(new z(textFieldSelectionState));
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53426d3 interfaceC53426d3 = (InterfaceC53426d3) objMo12199O;
            if (m8923m(interfaceC53426d3).getVisible()) {
                interfaceC3048aMo12172C.mo12271u(-1353974139);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(textFieldSelectionState);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new t(textFieldSelectionState);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                InterfaceC2618n interfaceC2618n = (InterfaceC2618n) objMo12199O2;
                EnumC33518i direction = m8923m(interfaceC53426d3).getDirection();
                boolean handlesCrossed = m8923m(interfaceC53426d3).getHandlesCrossed();
                Modifier.Companion companion2 = Modifier.INSTANCE;
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(textFieldSelectionState);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new u(textFieldSelectionState, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                C2592a.m9922b(interfaceC2618n, true, direction, handlesCrossed, f12099b, C45869m0.m144485d(companion2, textFieldSelectionState, (Function2) objMo12199O3), interfaceC3048aMo12172C, 24624, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1353397539);
                interfaceC3048aMo12172C.mo12262r();
            }
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = C53493s2.m167617d(new y(textFieldSelectionState));
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            InterfaceC53426d3 interfaceC53426d32 = (InterfaceC53426d3) objMo12199O4;
            if (m8924n(interfaceC53426d32).getVisible()) {
                interfaceC3048aMo12172C.mo12271u(-1353104186);
                boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(textFieldSelectionState);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q3 || objMo12199O5 == companion.m12453a()) {
                    objMo12199O5 = new v(textFieldSelectionState);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                InterfaceC2618n interfaceC2618n2 = (InterfaceC2618n) objMo12199O5;
                EnumC33518i direction2 = m8924n(interfaceC53426d32).getDirection();
                boolean handlesCrossed2 = m8924n(interfaceC53426d32).getHandlesCrossed();
                Modifier.Companion companion3 = Modifier.INSTANCE;
                boolean zMo12203Q4 = interfaceC3048aMo12172C.mo12203Q(textFieldSelectionState);
                Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q4 || objMo12199O6 == companion.m12453a()) {
                    objMo12199O6 = new w(textFieldSelectionState, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                }
                C2592a.m9922b(interfaceC2618n2, false, direction2, handlesCrossed2, f12099b, C45869m0.m144485d(companion3, textFieldSelectionState, (Function2) objMo12199O6), interfaceC3048aMo12172C, 24624, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1352528547);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new x(textFieldSelectionState, i14));
        }
    }

    /* renamed from: m */
    public static final TextFieldHandleState m8923m(InterfaceC53426d3<TextFieldHandleState> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: n */
    public static final TextFieldHandleState m8924n(InterfaceC53426d3<TextFieldHandleState> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* compiled from: BasicTextField.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.c$a */
    public static final class a extends Lambda implements Function1<TextLayoutResult, Unit> {

        /* renamed from: d */
        public static final a f12100d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
            m8930a(textLayoutResult);
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m8930a(@NotNull TextLayoutResult textLayoutResult) {
        }
    }

    /* compiled from: BasicTextField.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.c$d */
    public static final class d extends Lambda implements Function1<TextLayoutResult, Unit> {

        /* renamed from: d */
        public static final d f12122d = new d();

        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
            m8931a(textLayoutResult);
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m8931a(@NotNull TextLayoutResult textLayoutResult) {
        }
    }

    /* compiled from: BasicTextField.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.c$k */
    public static final class k extends Lambda implements Function1<TextLayoutResult, Unit> {

        /* renamed from: d */
        public static final k f12215d = new k();

        public k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
            m8933a(textLayoutResult);
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m8933a(@NotNull TextLayoutResult textLayoutResult) {
        }
    }
}
