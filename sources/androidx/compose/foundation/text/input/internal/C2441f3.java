package androidx.compose.foundation.text.input.internal;

import android.view.KeyEvent;
import androidx.compose.foundation.text.EnumC2569k;
import androidx.compose.foundation.text.InterfaceC2642u;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.handwriting.C2391d;
import androidx.compose.foundation.text.handwriting.C2393f;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.foundation.text.input.internal.selection.TextToolbarState;
import androidx.compose.p019ui.focus.C3106b0;
import androidx.compose.p019ui.focus.C3111e;
import androidx.compose.p019ui.focus.InterfaceC3104a0;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.p019ui.focus.InterfaceC3115g;
import androidx.compose.p019ui.focus.InterfaceC3127m;
import androidx.compose.p019ui.input.key.InterfaceC3257g;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.modifier.InterfaceC3362g;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3459e2;
import androidx.compose.p019ui.platform.C3550y0;
import androidx.compose.p019ui.platform.C3554z0;
import androidx.compose.p019ui.platform.InterfaceC3450c3;
import androidx.compose.p019ui.platform.InterfaceC3454d2;
import androidx.compose.p019ui.platform.InterfaceC3469g2;
import androidx.compose.p019ui.platform.InterfaceC3485j3;
import androidx.compose.p019ui.platform.InterfaceC3514p2;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.List;
import java.util.Set;
import kotlin.KotlinNothingValueException;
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
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.C0010f;
import p002a0.C0011g;
import p002a0.InterfaceC0016l;
import p031b0.C5808d;
import p031b0.InterfaceC5805a;
import p031b0.InterfaceC5806b;
import p050c1.C7329b;
import p050c1.InterfaceC7331d;
import p164d0.EnumC21028c;
import p165d1.C21061g;
import p166d2.C21173r;
import p166d2.C21187y;
import p166d2.ImeOptions;
import p421m1.C45868m;
import p421m1.C45869m0;
import p421m1.EnumC45872o;
import p421m1.InterfaceC45853e0;
import p421m1.InterfaceC45873o0;
import p501p1.AbstractC59275j;
import p501p1.C59263f;
import p501p1.C59271h1;
import p501p1.C59301t0;
import p501p1.InterfaceC59256c1;
import p501p1.InterfaceC59260e;
import p501p1.InterfaceC59268g1;
import p501p1.InterfaceC59294q;
import p501p1.InterfaceC59299s0;
import p501p1.InterfaceC59306w;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p687w.C78645f;
import p687w.C78646g;
import p687w.InterfaceC78643d;
import p687w.MediaType;
import p722x.AbstractC81220c;
import p722x.C81218a;
import p722x.C81221d;
import p724x1.C81400d;
import p724x1.C81433t0;
import p724x1.C81435u0;
import p724x1.TextLayoutResult;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.EnumC84111q0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;
import zv3.EnumC88742a;

/* compiled from: TextFieldDecoratorModifier.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r*\u0002\u0096\u0001\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\fB[\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0017\u001a\u00020\u0015\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\u0006\u0010\u001c\u001a\u00020\u0015\u0012\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020!2\u0006\u0010$\u001a\u00020\u0015H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020!H\u0002¢\u0006\u0004\b'\u0010#J\u000f\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020!H\u0002¢\u0006\u0004\b+\u0010#J\u001a\u0010.\u001a\u00020!2\u0006\u0010-\u001a\u00020,H\u0002ø\u0001\u0000¢\u0006\u0004\b.\u0010/Ja\u00100\u001a\u00020!2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b0\u0010 J\u0013\u00102\u001a\u00020!*\u000201H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020!2\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020!H\u0016¢\u0006\u0004\b8\u0010#J\u000f\u00109\u001a\u00020!H\u0016¢\u0006\u0004\b9\u0010#J\u0017\u0010<\u001a\u00020!2\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J*\u0010D\u001a\u00020!2\u0006\u0010?\u001a\u00020>2\u0006\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020BH\u0016ø\u0001\u0000¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020!H\u0016¢\u0006\u0004\bF\u0010#J\u001a\u0010I\u001a\u00020\u00152\u0006\u0010H\u001a\u00020GH\u0016ø\u0001\u0000¢\u0006\u0004\bI\u0010JJ\u001a\u0010K\u001a\u00020\u00152\u0006\u0010H\u001a\u00020GH\u0016ø\u0001\u0000¢\u0006\u0004\bK\u0010JJ\u000f\u0010L\u001a\u00020!H\u0016¢\u0006\u0004\bL\u0010#R\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010I\u001a\u0004\b`\u0010a\"\u0004\bb\u0010&R\"\u0010\u0017\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010I\u001a\u0004\bd\u0010a\"\u0004\be\u0010&R\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010I\u001a\u0004\bg\u0010a\"\u0004\bh\u0010&R\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\u001e\u0010r\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0014\u0010v\u001a\u00020s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u0014\u0010z\u001a\u00020w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0018\u0010~\u001a\u0004\u0018\u00010{8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u0017\u0010\u0082\u0001\u001a\u00020\u007f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R)\u0010\u0019\u001a\u00020\u00182\u0007\u0010\u0083\u0001\u001a\u00020\u00188\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0018\u0010\u0089\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010IR\u001c\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001c\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0018\u0010\u0095\u0001\u001a\u00030\u0092\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0018\u0010\u0099\u0001\u001a\u00030\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001c\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u0090\u0001R!\u0010 \u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u009d\u00010\u009c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0016\u0010¢\u0001\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¡\u0001\u0010aR\u001f\u0010¥\u0001\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010o8BX\u0082\u0004¢\u0006\b\u001a\u0006\b£\u0001\u0010¤\u0001R\u0016\u0010§\u0001\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¦\u0001\u0010aR\u0016\u0010©\u0001\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¨\u0001\u0010a\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006ª\u0001"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/f3;", "Lp1/j;", "Landroidx/compose/ui/platform/d2;", "Lp1/g1;", "Landroidx/compose/ui/focus/a0;", "Landroidx/compose/ui/focus/g;", "Lp1/q;", "Lp1/c1;", "Landroidx/compose/ui/input/key/g;", "Lp1/e;", "Landroidx/compose/ui/modifier/g;", "Lp1/s0;", "Lp1/w;", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "textFieldSelectionState", "Lb0/a;", "filter", "", "enabled", "readOnly", "Landroidx/compose/foundation/text/x;", "keyboardOptions", "Lb0/b;", "keyboardActionHandler", "singleLine", "La0/l;", "interactionSource", "<init>", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Lb0/a;ZZLandroidx/compose/foundation/text/x;Lb0/b;ZLa0/l;)V", "", "f2", "()V", "fromTap", "i2", "(Z)V", "S1", "Landroidx/compose/ui/platform/p2;", "h2", "()Landroidx/compose/ui/platform/p2;", "T1", "Ld2/r;", "imeAction", "g2", "(I)V", "j2", "Lv1/w;", "applySemantics", "(Lv1/w;)V", "Landroidx/compose/ui/focus/f0;", "focusState", "onFocusEvent", "(Landroidx/compose/ui/focus/f0;)V", "onAttach", "onDetach", "Landroidx/compose/ui/layout/w;", "coordinates", "onGloballyPositioned", "(Landroidx/compose/ui/layout/w;)V", "Lm1/m;", "pointerEvent", "Lm1/o;", "pass", "Ll2/r;", "bounds", "R0", "(Lm1/m;Lm1/o;J)V", "m0", "Landroidx/compose/ui/input/key/c;", "event", "Z", "(Landroid/view/KeyEvent;)Z", "l1", "P0", "d", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "c2", "()Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "setTextFieldState", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;)V", "e", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_DROP_OFF_DATE_FORMAT_2, "()Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "setTextLayoutState", "(Landroidx/compose/foundation/text/input/internal/TextLayoutState;)V", PhoneLaunchActivity.TAG, "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "b2", "()Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "setTextFieldSelectionState", "(Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;)V", "g", "V1", "()Z", "setEnabled", "h", "Y1", "setReadOnly", "i", "Z1", "setSingleLine", "j", "La0/l;", "W1", "()La0/l;", "setInteractionSource", "(La0/l;)V", "Law3/d0;", "k", "Law3/d0;", "backingStylusHandwritingTrigger", "Lm1/o0;", "l", "Lm1/o0;", "pointerInputNode", "Landroidx/compose/foundation/text/handwriting/d;", "m", "Landroidx/compose/foundation/text/handwriting/d;", "stylusHandwritingNode", "La0/f;", "n", "La0/f;", "dragEnterEvent", "Lc1/d;", "o", "Lc1/d;", "dragAndDropNode", "<set-?>", "p", "Landroidx/compose/foundation/text/x;", "X1", "()Landroidx/compose/foundation/text/x;", "q", "isElementFocused", "Landroidx/compose/ui/platform/j3;", "r", "Landroidx/compose/ui/platform/j3;", "windowInfo", "Lxv3/b2;", "s", "Lxv3/b2;", "observeChangesJob", "Landroidx/compose/foundation/text/input/internal/h3;", "t", "Landroidx/compose/foundation/text/input/internal/h3;", "textFieldKeyEventHandler", "androidx/compose/foundation/text/input/internal/f3$r", "u", "Landroidx/compose/foundation/text/input/internal/f3$r;", "keyboardActionScope", Defaults.ABLY_VERSION_PARAM, "inputSessionJob", "Lkotlin/Function0;", "Lx/c;", "w", "Lkotlin/jvm/functions/Function0;", "receiveContentConfigurationProvider", "U1", "editable", "a2", "()Law3/d0;", "stylusHandwritingTrigger", "getShouldMergeDescendantSemantics", "shouldMergeDescendantSemantics", "e2", "isFocused", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.input.internal.f3 */
/* loaded from: classes.dex */
public final class C2441f3 extends AbstractC59275j implements InterfaceC3454d2, InterfaceC59268g1, InterfaceC3104a0, InterfaceC3115g, InterfaceC59294q, InterfaceC59256c1, InterfaceC3257g, InterfaceC59260e, InterfaceC3362g, InterfaceC59299s0, InterfaceC59306w {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public TransformedTextFieldState textFieldState;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public TextLayoutState textLayoutState;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public TextFieldSelectionState textFieldSelectionState;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean enabled;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean readOnly;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean singleLine;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public InterfaceC0016l interactionSource;

    /* renamed from: k, reason: from kotlin metadata */
    public InterfaceC5595d0<Unit> backingStylusHandwritingTrigger;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final C2391d stylusHandwritingNode;

    /* renamed from: n, reason: from kotlin metadata */
    public C0010f dragEnterEvent;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public KeyboardOptions keyboardOptions;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean isElementFocused;

    /* renamed from: r, reason: from kotlin metadata */
    public InterfaceC3485j3 windowInfo;

    /* renamed from: s, reason: from kotlin metadata */
    public InterfaceC84046b2 observeChangesJob;

    /* renamed from: v, reason: from kotlin metadata */
    public InterfaceC84046b2 inputSessionJob;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC45873o0 pointerInputNode = (InterfaceC45873o0) delegate(C45869m0.m144482a(new v(null)));

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7331d dragAndDropNode = (InterfaceC7331d) delegate(C2446g3.m9391b(new k(), new l(), new m(), null, new n(), new o(), null, new p(), new q(), 72, null));

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final AbstractC2451h3 textFieldKeyEventHandler = C2456i3.m9434b();

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final r keyboardActionScope = new r();

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final Function0<AbstractC81220c> receiveContentConfigurationProvider = new w();

    /* compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.internal.f3$a */
    public static final class a extends Lambda implements Function0<Boolean> {
        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            C2441f3.this.getTextFieldSelectionState().m9705o0();
            return Boolean.TRUE;
        }
    }

    /* compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "Lx1/o0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.input.internal.f3$b */
    public static final class b extends Lambda implements Function1<List<TextLayoutResult>, Boolean> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull List<TextLayoutResult> list) {
            TextLayoutResult textLayoutResultM9114f = C2441f3.this.getTextLayoutState().m9114f();
            return Boolean.valueOf(textLayoutResultM9114f != null ? list.add(textLayoutResultM9114f) : false);
        }
    }

    /* compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lx1/d;", "newText", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/d;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.f3$c */
    public static final class c extends Lambda implements Function1<C81400d, Boolean> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull C81400d c81400d) {
            if (!C2441f3.this.m9354U1()) {
                return Boolean.FALSE;
            }
            C2441f3.this.getTextFieldState().m9150s(c81400d);
            return Boolean.TRUE;
        }
    }

    /* compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lx1/d;", "newText", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/d;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.f3$d */
    public static final class d extends Lambda implements Function1<C81400d, Boolean> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull C81400d c81400d) {
            if (!C2441f3.this.m9354U1()) {
                return Boolean.FALSE;
            }
            TransformedTextFieldState.m9131u(C2441f3.this.getTextFieldState(), c81400d, true, null, 4, null);
            return Boolean.TRUE;
        }
    }

    /* compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "start", "end", "", "relativeToOriginal", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IIZ)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.f3$e */
    public static final class e extends Lambda implements Function3<Integer, Integer, Boolean, Boolean> {
        public e() {
            super(3);
        }

        @NotNull
        /* renamed from: a */
        public final Boolean m9372a(int i14, int i15, boolean z14) {
            C5808d c5808dM9142k = z14 ? C2441f3.this.getTextFieldState().m9142k() : C2441f3.this.getTextFieldState().m9143l();
            long selection = c5808dM9142k.getSelection();
            if (!C2441f3.this.getEnabled() || Math.min(i14, i15) < 0 || Math.max(i14, i15) > c5808dM9142k.length()) {
                return Boolean.FALSE;
            }
            if (i14 == C81433t0.m257767n(selection) && i15 == C81433t0.m257762i(selection)) {
                return Boolean.TRUE;
            }
            long jM257778b = C81435u0.m257778b(i14, i15);
            if (z14 || i14 == i15) {
                C2441f3.this.getTextFieldSelectionState().m9675I0(TextToolbarState.None);
            } else {
                C2441f3.this.getTextFieldSelectionState().m9675I0(TextToolbarState.Selection);
            }
            if (z14) {
                C2441f3.this.getTextFieldState().m9155z(jM257778b);
            } else {
                C2441f3.this.getTextFieldState().m9154y(jM257778b);
            }
            return Boolean.TRUE;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Boolean invoke(Integer num, Integer num2, Boolean bool) {
            return m9372a(num.intValue(), num2.intValue(), bool.booleanValue());
        }
    }

    /* compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.internal.f3$f */
    public static final class f extends Lambda implements Function0<Boolean> {

        /* renamed from: e */
        public final /* synthetic */ int f12650e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i14) {
            super(0);
            this.f12650e = i14;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            C2441f3.this.m9365g2(this.f12650e);
            return Boolean.TRUE;
        }
    }

    /* compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.internal.f3$g */
    public static final class g extends Lambda implements Function0<Boolean> {
        public g() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            if (!C2441f3.this.m9351e2()) {
                C3106b0.m12932c(C2441f3.this);
            } else if (!C2441f3.this.getReadOnly()) {
                C2441f3.this.m9366h2().mo14994a();
            }
            return Boolean.TRUE;
        }
    }

    /* compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.internal.f3$h */
    public static final class h extends Lambda implements Function0<Boolean> {
        public h() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            if (!C2441f3.this.m9351e2()) {
                C3106b0.m12932c(C2441f3.this);
            }
            C2441f3.this.getTextFieldSelectionState().m9675I0(TextToolbarState.Selection);
            return Boolean.TRUE;
        }
    }

    /* compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.internal.f3$i */
    public static final class i extends Lambda implements Function0<Boolean> {
        public i() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            TextFieldSelectionState.m9631F(C2441f3.this.getTextFieldSelectionState(), false, 1, null);
            return Boolean.TRUE;
        }
    }

    /* compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.internal.f3$j */
    public static final class j extends Lambda implements Function0<Boolean> {
        public j() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            C2441f3.this.getTextFieldSelectionState().m9673H();
            return Boolean.TRUE;
        }
    }

    /* compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "Lw/a;", "g", "()Ljava/util/Set;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.f3$k */
    public static final class k extends Lambda implements Function0<Set<? extends MediaType>> {
        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Set<MediaType> invoke() {
            return C81221d.m256782b(C2441f3.this) != null ? C2436e3.f12620b : C2436e3.f12619a;
        }
    }

    /* compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Landroidx/compose/ui/platform/y0;", "clipEntry", "Landroidx/compose/ui/platform/z0;", "clipMetadata", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/platform/y0;Landroidx/compose/ui/platform/z0;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.input.internal.f3$l */
    public static final class l extends Lambda implements Function2<C3550y0, C3554z0, Boolean> {
        public l() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull C3550y0 c3550y0, @NotNull C3554z0 c3554z0) {
            C3550y0 clipEntry;
            C2441f3.this.m9353T1();
            C2441f3.this.getTextFieldSelectionState().m9666D();
            String strM246991b = C78646g.m246991b(c3550y0);
            AbstractC81220c abstractC81220cM256782b = C81221d.m256782b(C2441f3.this);
            if (abstractC81220cM256782b != null) {
                C78645f c78645fMo106038a = abstractC81220cM256782b.getReceiveContentListener().mo106038a(new C78645f(c3550y0, c3554z0, C78645f.a.INSTANCE.m246988b(), null, 8, null));
                strM246991b = (c78645fMo106038a == null || (clipEntry = c78645fMo106038a.getClipEntry()) == null) ? null : C78646g.m246991b(clipEntry);
            }
            String str = strM246991b;
            if (str != null) {
                TransformedTextFieldState.m9131u(C2441f3.this.getTextFieldState(), str, false, null, 6, null);
            }
            return Boolean.TRUE;
        }
    }

    /* compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lc1/b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc1/b;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.f3$m */
    public static final class m extends Lambda implements Function1<C7329b, Unit> {
        public m() {
            super(1);
        }

        /* renamed from: a */
        public final void m9375a(@NotNull C7329b c7329b) {
            if (C81221d.m256782b(C2441f3.this) != null) {
                C81218a.m256774b(C2441f3.this, c7329b);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C7329b c7329b) {
            m9375a(c7329b);
            return Unit.f159932a;
        }
    }

    /* compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lc1/b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc1/b;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.f3$n */
    public static final class n extends Lambda implements Function1<C7329b, Unit> {
        public n() {
            super(1);
        }

        /* renamed from: a */
        public final void m9376a(@NotNull C7329b c7329b) {
            InterfaceC78643d receiveContentListener;
            C2441f3 c2441f3 = C2441f3.this;
            C0010f c0010f = new C0010f();
            C2441f3.this.getInteractionSource().mo17a(c0010f);
            c2441f3.dragEnterEvent = c0010f;
            AbstractC81220c abstractC81220cM256782b = C81221d.m256782b(C2441f3.this);
            if (abstractC81220cM256782b == null || (receiveContentListener = abstractC81220cM256782b.getReceiveContentListener()) == null) {
                return;
            }
            receiveContentListener.mo246972b();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C7329b c7329b) {
            m9376a(c7329b);
            return Unit.f159932a;
        }
    }

    /* compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "position", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.f3$o */
    public static final class o extends Lambda implements Function1<C21061g, Unit> {
        public o() {
            super(1);
        }

        /* renamed from: a */
        public final void m9377a(long j14) {
            long jM9556d = C2476m3.m9556d(C2441f3.this.getTextLayoutState(), j14);
            C2441f3.this.getTextFieldState().m9154y(C81435u0.m257777a(TextLayoutState.m9109i(C2441f3.this.getTextLayoutState(), jM9556d, false, 2, null)));
            C2441f3.this.getTextFieldSelectionState().m9670F0(EnumC2569k.Cursor, jM9556d);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C21061g c21061g) {
            m9377a(c21061g.getPackedValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lc1/b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc1/b;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.f3$p */
    public static final class p extends Lambda implements Function1<C7329b, Unit> {
        public p() {
            super(1);
        }

        /* renamed from: a */
        public final void m9378a(@NotNull C7329b c7329b) {
            InterfaceC78643d receiveContentListener;
            C2441f3.this.m9353T1();
            C2441f3.this.getTextFieldSelectionState().m9666D();
            AbstractC81220c abstractC81220cM256782b = C81221d.m256782b(C2441f3.this);
            if (abstractC81220cM256782b == null || (receiveContentListener = abstractC81220cM256782b.getReceiveContentListener()) == null) {
                return;
            }
            receiveContentListener.mo246975e();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C7329b c7329b) {
            m9378a(c7329b);
            return Unit.f159932a;
        }
    }

    /* compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lc1/b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc1/b;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.f3$q */
    public static final class q extends Lambda implements Function1<C7329b, Unit> {
        public q() {
            super(1);
        }

        /* renamed from: a */
        public final void m9379a(@NotNull C7329b c7329b) {
            C2441f3.this.m9353T1();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C7329b c7329b) {
            m9379a(c7329b);
            return Unit.f159932a;
        }
    }

    /* compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, m122960d2 = {"androidx/compose/foundation/text/input/internal/f3$r", "Landroidx/compose/foundation/text/u;", "Ld2/r;", "imeAction", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)V", "Landroidx/compose/ui/focus/m;", "b", "()Landroidx/compose/ui/focus/m;", "focusManager", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.internal.f3$r */
    public static final class r implements InterfaceC2642u {
        public r() {
        }

        /* renamed from: b */
        private final InterfaceC3127m m9380b() {
            return (InterfaceC3127m) C59263f.m185257a(C2441f3.this, C3448c1.m14927h());
        }

        /* renamed from: a */
        public void m9381a(int imeAction) {
            C21173r.Companion companion = C21173r.INSTANCE;
            if (C21173r.m62148m(imeAction, companion.m62155d())) {
                m9380b().mo12894i(C3111e.INSTANCE.m12961e());
            } else if (C21173r.m62148m(imeAction, companion.m62157f())) {
                m9380b().mo12894i(C3111e.INSTANCE.m12962f());
            } else if (C21173r.m62148m(imeAction, companion.m62153b())) {
                C2441f3.this.m9366h2().mo14995b();
            }
        }
    }

    /* compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$onFocusChange$1", m123675f = "TextFieldDecoratorModifier.kt", m123676l = {634}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.text.input.internal.f3$s */
    public static final class s extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f12663d;

        public s(Continuation<? super s> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C2441f3.this.new s(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f12663d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                TextFieldSelectionState textFieldSelectionState = C2441f3.this.getTextFieldSelectionState();
                this.f12663d = 1;
                if (textFieldSelectionState.m9702l0(this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((s) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.internal.f3$t */
    public static final class t extends Lambda implements Function0<Unit> {
        public t() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C2441f3 c2441f3 = C2441f3.this;
            c2441f3.m9365g2(c2441f3.getKeyboardOptions().m10440f());
        }
    }

    /* compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.internal.f3$u */
    public static final class u extends Lambda implements Function0<Unit> {
        public u() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C2441f3 c2441f3 = C2441f3.this;
            c2441f3.windowInfo = (InterfaceC3485j3) C59263f.m185257a(c2441f3, C3448c1.m14940u());
            C2441f3.this.m9364f2();
        }
    }

    /* compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1", m123675f = "TextFieldDecoratorModifier.kt", m123676l = {201}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.text.input.internal.f3$v */
    public static final class v extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f12667d;

        /* renamed from: e */
        public /* synthetic */ Object f12668e;

        /* compiled from: TextFieldDecoratorModifier.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1$1", m123675f = "TextFieldDecoratorModifier.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.text.input.internal.f3$v$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f12670d;

            /* renamed from: e */
            public /* synthetic */ Object f12671e;

            /* renamed from: f */
            public final /* synthetic */ C2441f3 f12672f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC45853e0 f12673g;

            /* compiled from: TextFieldDecoratorModifier.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1$1$1$1", m123675f = "TextFieldDecoratorModifier.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_BACKWARD_COMPATIBILITY}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.foundation.text.input.internal.f3$v$a$a, reason: collision with other inner class name */
            public static final class C89122a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f12674d;

                /* renamed from: e */
                public final /* synthetic */ TextFieldSelectionState f12675e;

                /* renamed from: f */
                public final /* synthetic */ InterfaceC45853e0 f12676f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89122a(TextFieldSelectionState textFieldSelectionState, InterfaceC45853e0 interfaceC45853e0, Continuation<? super C89122a> continuation) {
                    super(2, continuation);
                    this.f12675e = textFieldSelectionState;
                    this.f12676f = interfaceC45853e0;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new C89122a(this.f12675e, this.f12676f, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f12674d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        TextFieldSelectionState textFieldSelectionState = this.f12675e;
                        InterfaceC45853e0 interfaceC45853e0 = this.f12676f;
                        this.f12674d = 1;
                        if (textFieldSelectionState.m9679O(interfaceC45853e0, this) == objM68194g) {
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
                public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C89122a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* compiled from: TextFieldDecoratorModifier.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1$1$1$2", m123675f = "TextFieldDecoratorModifier.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_NEW_GROUP_ADDED}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.foundation.text.input.internal.f3$v$a$b */
            public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f12677d;

                /* renamed from: e */
                public final /* synthetic */ C2441f3 f12678e;

                /* renamed from: f */
                public final /* synthetic */ TextFieldSelectionState f12679f;

                /* renamed from: g */
                public final /* synthetic */ InterfaceC45853e0 f12680g;

                /* renamed from: h */
                public final /* synthetic */ Function0<Unit> f12681h;

                /* compiled from: TextFieldDecoratorModifier.kt */
                @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
                /* renamed from: androidx.compose.foundation.text.input.internal.f3$v$a$b$a, reason: collision with other inner class name */
                public static final class C89123a extends Lambda implements Function0<Unit> {

                    /* renamed from: d */
                    public final /* synthetic */ C2441f3 f12682d;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C89123a(C2441f3 c2441f3) {
                        super(0);
                        this.f12682d = c2441f3;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f159932a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        if (this.f12682d.inputSessionJob != null) {
                            this.f12682d.m9366h2().mo14994a();
                        } else {
                            this.f12682d.m9367i2(true);
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(C2441f3 c2441f3, TextFieldSelectionState textFieldSelectionState, InterfaceC45853e0 interfaceC45853e0, Function0<Unit> function0, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f12678e = c2441f3;
                    this.f12679f = textFieldSelectionState;
                    this.f12680g = interfaceC45853e0;
                    this.f12681h = function0;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new b(this.f12678e, this.f12679f, this.f12680g, this.f12681h, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f12677d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC0016l interactionSource = this.f12678e.getInteractionSource();
                        TextFieldSelectionState textFieldSelectionState = this.f12679f;
                        InterfaceC45853e0 interfaceC45853e0 = this.f12680g;
                        Function0<Unit> function0 = this.f12681h;
                        C89123a c89123a = new C89123a(this.f12678e);
                        this.f12677d = 1;
                        if (textFieldSelectionState.m9678N(interfaceC45853e0, interactionSource, function0, c89123a, this) == objM68194g) {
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
                public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* compiled from: TextFieldDecoratorModifier.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1$1$1$3", m123675f = "TextFieldDecoratorModifier.kt", m123676l = {225}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.foundation.text.input.internal.f3$v$a$c */
            public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f12683d;

                /* renamed from: e */
                public final /* synthetic */ TextFieldSelectionState f12684e;

                /* renamed from: f */
                public final /* synthetic */ InterfaceC45853e0 f12685f;

                /* renamed from: g */
                public final /* synthetic */ Function0<Unit> f12686g;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(TextFieldSelectionState textFieldSelectionState, InterfaceC45853e0 interfaceC45853e0, Function0<Unit> function0, Continuation<? super c> continuation) {
                    super(2, continuation);
                    this.f12684e = textFieldSelectionState;
                    this.f12685f = interfaceC45853e0;
                    this.f12686g = function0;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new c(this.f12684e, this.f12685f, this.f12686g, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f12683d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        TextFieldSelectionState textFieldSelectionState = this.f12684e;
                        InterfaceC45853e0 interfaceC45853e0 = this.f12685f;
                        Function0<Unit> function0 = this.f12686g;
                        this.f12683d = 1;
                        if (textFieldSelectionState.m9667D0(interfaceC45853e0, function0, this) == objM68194g) {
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
                public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* compiled from: TextFieldDecoratorModifier.kt */
            @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            /* renamed from: androidx.compose.foundation.text.input.internal.f3$v$a$d */
            public static final class d extends Lambda implements Function0<Unit> {

                /* renamed from: d */
                public final /* synthetic */ TextFieldSelectionState f12687d;

                /* renamed from: e */
                public final /* synthetic */ C2441f3 f12688e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public d(TextFieldSelectionState textFieldSelectionState, C2441f3 c2441f3) {
                    super(0);
                    this.f12687d = textFieldSelectionState;
                    this.f12688e = c2441f3;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    if (this.f12687d.getIsFocused()) {
                        return;
                    }
                    C3106b0.m12932c(this.f12688e);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2441f3 c2441f3, InterfaceC45853e0 interfaceC45853e0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f12672f = c2441f3;
                this.f12673g = interfaceC45853e0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                a aVar = new a(this.f12672f, this.f12673g, continuation);
                aVar.f12671e = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                C23268a.m68194g();
                if (this.f12670d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f12671e;
                TextFieldSelectionState textFieldSelectionState = this.f12672f.getTextFieldSelectionState();
                C2441f3 c2441f3 = this.f12672f;
                InterfaceC45853e0 interfaceC45853e0 = this.f12673g;
                d dVar = new d(textFieldSelectionState, c2441f3);
                EnumC84111q0 enumC84111q0 = EnumC84111q0.f346806g;
                C84086k.m264625d(interfaceC84103o0, null, enumC84111q0, new C89122a(textFieldSelectionState, interfaceC45853e0, null), 1, null);
                C84086k.m264625d(interfaceC84103o0, null, enumC84111q0, new b(c2441f3, textFieldSelectionState, interfaceC45853e0, dVar, null), 1, null);
                C84086k.m264625d(interfaceC84103o0, null, enumC84111q0, new c(textFieldSelectionState, interfaceC45853e0, dVar, null), 1, null);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public v(Continuation<? super v> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            v vVar = C2441f3.this.new v(continuation);
            vVar.f12668e = obj;
            return vVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f12667d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                a aVar = new a(C2441f3.this, (InterfaceC45853e0) this.f12668e, null);
                this.f12667d = 1;
                if (C84107p0.m264718e(aVar, this) == objM68194g) {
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
            return ((v) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lx/c;", "g", "()Lx/c;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.f3$w */
    public static final class w extends Lambda implements Function0<AbstractC81220c> {
        public w() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final AbstractC81220c invoke() {
            return C81221d.m256782b(C2441f3.this);
        }
    }

    /* compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1", m123675f = "TextFieldDecoratorModifier.kt", m123676l = {707}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.text.input.internal.f3$x */
    public static final class x extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f12690d;

        /* renamed from: f */
        public final /* synthetic */ AbstractC81220c f12692f;

        /* compiled from: TextFieldDecoratorModifier.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/g2;", "", "<anonymous>", "(Landroidx/compose/ui/platform/g2;)Ljava/lang/Void;"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1$1", m123675f = "TextFieldDecoratorModifier.kt", m123676l = {708}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.text.input.internal.f3$x$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC3469g2, Continuation<?>, Object> {

            /* renamed from: d */
            public int f12693d;

            /* renamed from: e */
            public /* synthetic */ Object f12694e;

            /* renamed from: f */
            public final /* synthetic */ C2441f3 f12695f;

            /* renamed from: g */
            public final /* synthetic */ AbstractC81220c f12696g;

            /* compiled from: TextFieldDecoratorModifier.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            /* renamed from: androidx.compose.foundation.text.input.internal.f3$x$a$a, reason: collision with other inner class name */
            public /* synthetic */ class C89124a extends FunctionReferenceImpl implements Function1<C21173r, Unit> {
                public C89124a(Object obj) {
                    super(1, obj, C2441f3.class, "onImeActionPerformed", "onImeActionPerformed-KlQnJC8(I)V", 0);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C21173r c21173r) {
                    m9384r(c21173r.getValue());
                    return Unit.f159932a;
                }

                /* renamed from: r */
                public final void m9384r(int i14) {
                    ((C2441f3) this.receiver).m9365g2(i14);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2441f3 c2441f3, AbstractC81220c abstractC81220c, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f12695f = c2441f3;
                this.f12696g = abstractC81220c;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                a aVar = new a(this.f12695f, this.f12696g, continuation);
                aVar.f12694e = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f12693d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC3469g2 interfaceC3469g2 = (InterfaceC3469g2) this.f12694e;
                    TransformedTextFieldState textFieldState = this.f12695f.getTextFieldState();
                    TextLayoutState textLayoutState = this.f12695f.getTextLayoutState();
                    ImeOptions imeOptionsM10445k = this.f12695f.getKeyboardOptions().m10445k(this.f12695f.getSingleLine());
                    AbstractC81220c abstractC81220c = this.f12696g;
                    C89124a c89124a = new C89124a(this.f12695f);
                    InterfaceC5595d0 interfaceC5595d0M9360a2 = this.f12695f.m9360a2();
                    InterfaceC3450c3 interfaceC3450c3 = (InterfaceC3450c3) C59263f.m185257a(this.f12695f, C3448c1.m14939t());
                    this.f12693d = 1;
                    if (C2422c.m9219e(interfaceC3469g2, textFieldState, textLayoutState, imeOptionsM10445k, abstractC81220c, c89124a, interfaceC5595d0M9360a2, interfaceC3450c3, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                throw new KotlinNothingValueException();
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull InterfaceC3469g2 interfaceC3469g2, Continuation<?> continuation) {
                return ((a) create(interfaceC3469g2, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(AbstractC81220c abstractC81220c, Continuation<? super x> continuation) {
            super(2, continuation);
            this.f12692f = abstractC81220c;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C2441f3.this.new x(this.f12692f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f12690d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2441f3 c2441f3 = C2441f3.this;
                a aVar = new a(c2441f3, this.f12692f, null);
                this.f12690d = 1;
                if (C3459e2.m14997b(c2441f3, aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((x) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.internal.f3$y */
    public static final class y extends Lambda implements Function0<Boolean> {

        /* renamed from: e */
        public final /* synthetic */ KeyboardOptions f12698e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(KeyboardOptions keyboardOptions) {
            super(0);
            this.f12698e = keyboardOptions;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            InterfaceC5595d0 interfaceC5595d0M9360a2;
            if (!C2441f3.this.m9351e2()) {
                C3106b0.m12932c(C2441f3.this);
            }
            int keyboardType = this.f12698e.getKeyboardType();
            C21187y.Companion companion = C21187y.INSTANCE;
            if (!C21187y.m62255n(keyboardType, companion.m62264f()) && !C21187y.m62255n(this.f12698e.getKeyboardType(), companion.m62263e()) && (interfaceC5595d0M9360a2 = C2441f3.this.m9360a2()) != null) {
                interfaceC5595d0M9360a2.mo25601h(Unit.f159932a);
            }
            return Boolean.TRUE;
        }
    }

    public C2441f3(@NotNull TransformedTextFieldState transformedTextFieldState, @NotNull TextLayoutState textLayoutState, @NotNull TextFieldSelectionState textFieldSelectionState, InterfaceC5805a interfaceC5805a, boolean z14, boolean z15, @NotNull KeyboardOptions keyboardOptions, InterfaceC5806b interfaceC5806b, boolean z16, @NotNull InterfaceC0016l interfaceC0016l) {
        this.textFieldState = transformedTextFieldState;
        this.textLayoutState = textLayoutState;
        this.textFieldSelectionState = textFieldSelectionState;
        this.enabled = z14;
        this.readOnly = z15;
        this.singleLine = z16;
        this.interactionSource = interfaceC0016l;
        this.stylusHandwritingNode = (C2391d) delegate(new C2391d(new y(keyboardOptions)));
        this.keyboardOptions = keyboardOptions.m10436b(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e2 */
    public final boolean m9351e2() {
        InterfaceC3485j3 interfaceC3485j3 = this.windowInfo;
        return this.isElementFocused && (interfaceC3485j3 != null && interfaceC3485j3.mo15097a());
    }

    @Override // p501p1.InterfaceC59299s0
    /* renamed from: P0 */
    public void mo6781P0() {
        C59301t0.m185447a(this, new u());
    }

    @Override // p501p1.InterfaceC59256c1
    /* renamed from: R0 */
    public void mo6698R0(@NotNull C45868m pointerEvent, @NotNull EnumC45872o pass, long bounds) {
        this.stylusHandwritingNode.mo6698R0(pointerEvent, pass, bounds);
        this.pointerInputNode.mo6698R0(pointerEvent, pass, bounds);
    }

    /* renamed from: S1 */
    public final void m9352S1() {
        InterfaceC84046b2 interfaceC84046b2 = this.inputSessionJob;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        this.inputSessionJob = null;
        InterfaceC5595d0<Unit> interfaceC5595d0M9360a2 = m9360a2();
        if (interfaceC5595d0M9360a2 != null) {
            interfaceC5595d0M9360a2.mo25600g();
        }
    }

    /* renamed from: T1 */
    public final void m9353T1() {
        C0010f c0010f = this.dragEnterEvent;
        if (c0010f != null) {
            this.interactionSource.mo17a(new C0011g(c0010f));
            this.dragEnterEvent = null;
        }
    }

    /* renamed from: U1 */
    public final boolean m9354U1() {
        return this.enabled && !this.readOnly;
    }

    /* renamed from: V1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    /* renamed from: W1, reason: from getter */
    public final InterfaceC0016l getInteractionSource() {
        return this.interactionSource;
    }

    @NotNull
    /* renamed from: X1, reason: from getter */
    public final KeyboardOptions getKeyboardOptions() {
        return this.keyboardOptions;
    }

    /* renamed from: Y1, reason: from getter */
    public final boolean getReadOnly() {
        return this.readOnly;
    }

    @Override // androidx.compose.p019ui.input.key.InterfaceC3257g
    /* renamed from: Z */
    public boolean mo6707Z(@NotNull KeyEvent event) {
        return this.textFieldKeyEventHandler.mo9208c(event, this.textFieldState, this.textFieldSelectionState, (InterfaceC3127m) C59263f.m185257a(this, C3448c1.m14927h()), m9366h2());
    }

    /* renamed from: Z1, reason: from getter */
    public final boolean getSingleLine() {
        return this.singleLine;
    }

    /* renamed from: a2 */
    public final InterfaceC5595d0<Unit> m9360a2() {
        InterfaceC5595d0<Unit> interfaceC5595d0 = this.backingStylusHandwritingTrigger;
        if (interfaceC5595d0 != null) {
            return interfaceC5595d0;
        }
        if (!C2393f.m9032a()) {
            return null;
        }
        InterfaceC5595d0<Unit> interfaceC5595d0M25715b = C5609k0.m25715b(1, 0, EnumC88742a.f367006f, 2, null);
        this.backingStylusHandwritingTrigger = interfaceC5595d0M25715b;
        return interfaceC5595d0M25715b;
    }

    @Override // p501p1.InterfaceC59268g1
    public void applySemantics(@NotNull InterfaceC77038w interfaceC77038w) {
        C5808d c5808dM9140i = this.textFieldState.m9140i();
        long selection = c5808dM9140i.getSelection();
        C77035t.m241638g0(interfaceC77038w, new C81400d(c5808dM9140i.toString(), null, null, 6, null));
        C77035t.m241674y0(interfaceC77038w, selection);
        if (!this.enabled) {
            C77035t.m241647l(interfaceC77038w);
        }
        C77035t.m241636f0(interfaceC77038w, m9354U1());
        C77035t.m241665u(interfaceC77038w, null, new b(), 1, null);
        if (m9354U1()) {
            C77035t.m241672x0(interfaceC77038w, null, new c(), 1, null);
            C77035t.m241673y(interfaceC77038w, null, new d(), 1, null);
        }
        C77035t.m241660r0(interfaceC77038w, null, new e(), 1, null);
        int iM10440f = this.keyboardOptions.m10440f();
        C77035t.m241597D(interfaceC77038w, iM10440f, null, new f(iM10440f), 2, null);
        C77035t.m241593B(interfaceC77038w, null, new g(), 1, null);
        C77035t.m241601F(interfaceC77038w, null, new h(), 1, null);
        if (!C81433t0.m257761h(selection)) {
            C77035t.m241639h(interfaceC77038w, null, new i(), 1, null);
            if (this.enabled && !this.readOnly) {
                C77035t.m241643j(interfaceC77038w, null, new j(), 1, null);
            }
        }
        if (m9354U1()) {
            C77035t.m241615Q(interfaceC77038w, null, new a(), 1, null);
        }
    }

    @NotNull
    /* renamed from: b2, reason: from getter */
    public final TextFieldSelectionState getTextFieldSelectionState() {
        return this.textFieldSelectionState;
    }

    @NotNull
    /* renamed from: c2, reason: from getter */
    public final TransformedTextFieldState getTextFieldState() {
        return this.textFieldState;
    }

    @NotNull
    /* renamed from: d2, reason: from getter */
    public final TextLayoutState getTextLayoutState() {
        return this.textLayoutState;
    }

    /* renamed from: f2 */
    public final void m9364f2() {
        this.textFieldSelectionState.m9712v0(m9351e2());
        if (m9351e2() && this.observeChangesJob == null) {
            this.observeChangesJob = C84086k.m264625d(getCoroutineScope(), null, null, new s(null), 3, null);
        } else {
            if (m9351e2()) {
                return;
            }
            InterfaceC84046b2 interfaceC84046b2 = this.observeChangesJob;
            if (interfaceC84046b2 != null) {
                InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
            }
            this.observeChangesJob = null;
        }
    }

    /* renamed from: g2 */
    public final void m9365g2(int imeAction) {
        C21173r.Companion companion = C21173r.INSTANCE;
        if (!C21173r.m62148m(imeAction, companion.m62156e())) {
            C21173r.m62148m(imeAction, companion.m62152a());
        }
        this.keyboardActionScope.m9381a(imeAction);
    }

    @Override // p501p1.InterfaceC59268g1
    /* renamed from: getShouldMergeDescendantSemantics */
    public boolean getMergeDescendants() {
        return true;
    }

    /* renamed from: h2 */
    public final InterfaceC3514p2 m9366h2() {
        InterfaceC3514p2 interfaceC3514p2 = (InterfaceC3514p2) C59263f.m185257a(this, C3448c1.m14936q());
        if (interfaceC3514p2 != null) {
            return interfaceC3514p2;
        }
        throw new IllegalStateException("No software keyboard controller");
    }

    /* renamed from: i2 */
    public final void m9367i2(boolean fromTap) {
        if (fromTap || this.keyboardOptions.m10443i()) {
            this.inputSessionJob = C84086k.m264625d(getCoroutineScope(), null, null, new x(C81221d.m256782b(this), null), 3, null);
        }
    }

    /* renamed from: j2 */
    public final void m9368j2(@NotNull TransformedTextFieldState textFieldState, @NotNull TextLayoutState textLayoutState, @NotNull TextFieldSelectionState textFieldSelectionState, InterfaceC5805a filter, boolean enabled, boolean readOnly, @NotNull KeyboardOptions keyboardOptions, InterfaceC5806b keyboardActionHandler, boolean singleLine, @NotNull InterfaceC0016l interactionSource) {
        boolean z14 = this.enabled;
        boolean z15 = z14 && !this.readOnly;
        boolean z16 = enabled && !readOnly;
        TransformedTextFieldState transformedTextFieldState = this.textFieldState;
        KeyboardOptions keyboardOptions2 = this.keyboardOptions;
        TextFieldSelectionState textFieldSelectionState2 = this.textFieldSelectionState;
        InterfaceC0016l interfaceC0016l = this.interactionSource;
        this.textFieldState = textFieldState;
        this.textLayoutState = textLayoutState;
        this.textFieldSelectionState = textFieldSelectionState;
        this.enabled = enabled;
        this.readOnly = readOnly;
        this.keyboardOptions = keyboardOptions.m10436b(filter != null ? filter.m26268b() : null);
        this.singleLine = singleLine;
        this.interactionSource = interactionSource;
        if (z16 != z15 || !Intrinsics.m123810e(textFieldState, transformedTextFieldState) || !Intrinsics.m123810e(this.keyboardOptions, keyboardOptions2)) {
            if (z16 && m9351e2()) {
                m9367i2(false);
            } else if (!z16) {
                m9352S1();
            }
        }
        if (z14 != enabled) {
            C59271h1.m185274b(this);
        }
        if (!Intrinsics.m123810e(textFieldSelectionState, textFieldSelectionState2)) {
            this.pointerInputNode.mo144500Y0();
            this.stylusHandwritingNode.m9029Y0();
            if (getIsAttached()) {
                textFieldSelectionState.m9715y0(this.receiveContentConfigurationProvider);
            }
        }
        if (Intrinsics.m123810e(interactionSource, interfaceC0016l)) {
            return;
        }
        this.pointerInputNode.mo144500Y0();
        this.stylusHandwritingNode.m9029Y0();
    }

    @Override // androidx.compose.p019ui.input.key.InterfaceC3257g
    /* renamed from: l1 */
    public boolean mo6709l1(@NotNull KeyEvent event) {
        return this.textFieldKeyEventHandler.mo9207b(event, this.textFieldState, this.textLayoutState, this.textFieldSelectionState, this.enabled && !this.readOnly, this.singleLine, new t());
    }

    @Override // p501p1.InterfaceC59256c1
    /* renamed from: m0 */
    public void mo6710m0() {
        this.stylusHandwritingNode.mo6710m0();
        this.pointerInputNode.mo6710m0();
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onAttach() {
        mo6781P0();
        this.textFieldSelectionState.m9715y0(this.receiveContentConfigurationProvider);
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onDetach() {
        m9352S1();
        this.textFieldSelectionState.m9715y0(null);
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3115g
    public void onFocusEvent(@NotNull InterfaceC3114f0 focusState) {
        if (this.isElementFocused == focusState.mo12972a()) {
            return;
        }
        this.isElementFocused = focusState.mo12972a();
        m9364f2();
        if (!focusState.mo12972a()) {
            m9352S1();
            TransformedTextFieldState transformedTextFieldState = this.textFieldState;
            TextFieldState textFieldState = transformedTextFieldState.textFieldState;
            TransformedTextFieldState.m9128b(transformedTextFieldState);
            EnumC21028c enumC21028c = EnumC21028c.MergeIfPossible;
            textFieldState.getMainBuffer().getChangeTracker().m9537e();
            C2453i0.m9424e(textFieldState.getMainBuffer());
            textFieldState.m9043e(null, true, enumC21028c);
            this.textFieldState.m9137f();
        } else if (m9354U1()) {
            m9367i2(false);
        }
        this.stylusHandwritingNode.onFocusEvent(focusState);
    }

    @Override // p501p1.InterfaceC59294q
    public void onGloballyPositioned(@NotNull InterfaceC3348w coordinates) {
        this.textLayoutState.m9121n(coordinates);
    }
}
