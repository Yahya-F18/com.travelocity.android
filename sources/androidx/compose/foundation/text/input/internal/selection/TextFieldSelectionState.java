package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.gestures.C1934q0;
import androidx.compose.foundation.gestures.InterfaceC1908d0;
import androidx.compose.foundation.text.C2567j0;
import androidx.compose.foundation.text.EnumC2569k;
import androidx.compose.foundation.text.InterfaceC2395i0;
import androidx.compose.foundation.text.input.internal.C2476m3;
import androidx.compose.foundation.text.input.internal.C2502s2;
import androidx.compose.foundation.text.input.internal.EnumC2445g2;
import androidx.compose.foundation.text.input.internal.EnumC2486o3;
import androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity;
import androidx.compose.foundation.text.input.internal.TextLayoutState;
import androidx.compose.foundation.text.input.internal.TransformedTextFieldState;
import androidx.compose.foundation.text.selection.C2597c0;
import androidx.compose.foundation.text.selection.C2603f0;
import androidx.compose.foundation.text.selection.C2609i0;
import androidx.compose.foundation.text.selection.C2635v0;
import androidx.compose.foundation.text.selection.C2639z;
import androidx.compose.foundation.text.selection.InterfaceC2599d0;
import androidx.compose.foundation.text.selection.InterfaceC2610j;
import androidx.compose.foundation.text.selection.InterfaceC2636w;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.C3550y0;
import androidx.compose.p019ui.platform.EnumC3536u2;
import androidx.compose.p019ui.platform.InterfaceC3438a1;
import androidx.compose.p019ui.platform.InterfaceC3528s2;
import aw3.C5608k;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p002a0.InterfaceC0018n;
import p031b0.C5808d;
import p031b0.C5809e;
import p049c0.C7290a;
import p049c0.C7294e;
import p049c0.InterfaceC7291b;
import p164d0.EnumC21028c;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21063i;
import p165d1.C21064j;
import p307i2.EnumC33518i;
import p367k1.C38596b;
import p367k1.InterfaceC38595a;
import p396l2.C42769r;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p421m1.InterfaceC45848c;
import p421m1.InterfaceC45853e0;
import p421m1.PointerInputChange;
import p687w.C78645f;
import p687w.C78646g;
import p722x.AbstractC81220c;
import p724x1.C81400d;
import p724x1.C81433t0;
import p724x1.C81435u0;
import p724x1.TextLayoutResult;
import p760y0.AbstractC84454k;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.EnumC84111q0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: TextFieldSelectionState.kt */
@Metadata(m122959d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0003nprB?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0014\u0010\u0017\u001a\u00020\u0016*\u00020\u0015H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018J\u001c\u0010\u001a\u001a\u00020\u0016*\u00020\u00152\u0006\u0010\u0019\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u001d\u0010\"\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\bH\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0016H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0016H\u0002¢\u0006\u0004\b&\u0010%J\u0017\u0010(\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u001fH\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0016H\u0002¢\u0006\u0004\b*\u0010%JQ\u00105\u001a\u0002042\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020-2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u00101\u001a\u0002002\b\b\u0002\u00102\u001a\u00020\b2\b\b\u0002\u00103\u001a\u00020\bH\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b5\u00106J<\u0010:\u001a\u0002042\u0006\u00107\u001a\u00020-2\u0006\u00108\u001a\u00020-2\b\u00109\u001a\u0004\u0018\u0001042\u0006\u0010\u0019\u001a\u00020\b2\u0006\u00101\u001a\u000200H\u0002ø\u0001\u0000¢\u0006\u0004\b:\u0010;J\u0017\u0010>\u001a\u00020=2\u0006\u0010<\u001a\u00020\bH\u0000¢\u0006\u0004\b>\u0010?J\r\u0010@\u001a\u00020\u001f¢\u0006\u0004\b@\u0010!JE\u0010G\u001a\u00020\u00162\u0006\u0010B\u001a\u00020A2\u0006\u0010D\u001a\u00020C2\u0006\u0010F\u001a\u00020E2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\bG\u0010HJ\u0014\u0010I\u001a\u00020\u0016*\u00020\u0015H\u0086@¢\u0006\u0004\bI\u0010\u0018J\u001c\u0010J\u001a\u00020\u0016*\u00020\u00152\u0006\u0010\u0019\u001a\u00020\bH\u0086@¢\u0006\u0004\bJ\u0010\u001bJ\u0010\u0010K\u001a\u00020\u0016H\u0086@¢\u0006\u0004\bK\u0010\u001dJ\u0015\u0010N\u001a\u00020\u00162\u0006\u0010M\u001a\u00020L¢\u0006\u0004\bN\u0010OJ\r\u0010P\u001a\u00020\u0016¢\u0006\u0004\bP\u0010%J\u0014\u0010Q\u001a\u00020\u0016*\u00020\u0015H\u0086@¢\u0006\u0004\bQ\u0010\u0018J:\u0010W\u001a\u00020\u0016*\u00020\u00152\b\u0010S\u001a\u0004\u0018\u00010R2\f\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00160T2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00160TH\u0086@¢\u0006\u0004\bW\u0010XJ\"\u0010Y\u001a\u00020\u0016*\u00020\u00152\f\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00160TH\u0086@¢\u0006\u0004\bY\u0010ZJ\u001f\u0010[\u001a\u00020=2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010<\u001a\u00020\bH\u0000¢\u0006\u0004\b[\u0010\\J \u0010`\u001a\u00020\u00162\u0006\u0010^\u001a\u00020]2\u0006\u0010_\u001a\u00020\u0011ø\u0001\u0000¢\u0006\u0004\b`\u0010aJ\r\u0010b\u001a\u00020\u0016¢\u0006\u0004\bb\u0010%J\r\u0010c\u001a\u00020\b¢\u0006\u0004\bc\u0010\u0010J\r\u0010d\u001a\u00020\u0016¢\u0006\u0004\bd\u0010%J\r\u0010e\u001a\u00020\b¢\u0006\u0004\be\u0010\u0010J\u0017\u0010g\u001a\u00020\u00162\b\b\u0002\u0010f\u001a\u00020\b¢\u0006\u0004\bg\u0010hJ\r\u0010i\u001a\u00020\b¢\u0006\u0004\bi\u0010\u0010J\r\u0010j\u001a\u00020\u0016¢\u0006\u0004\bj\u0010%J\r\u0010k\u001a\u00020\b¢\u0006\u0004\bk\u0010\u0010J\r\u0010l\u001a\u00020\u0016¢\u0006\u0004\bl\u0010%J\r\u0010m\u001a\u00020\u0016¢\u0006\u0004\bm\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010\n\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010uR\"\u0010\u000b\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010u\u001a\u0004\bx\u0010\u0010\"\u0004\by\u0010hR\u0016\u0010\f\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010uR\u0018\u0010B\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0018\u0010F\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u0019\u0010D\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R1\u0010\u0086\u0001\u001a\u00020\b2\u0007\u0010\u0081\u0001\u001a\u00020\b8F@FX\u0086\u008e\u0002¢\u0006\u0016\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0005\b\u0084\u0001\u0010\u0010\"\u0005\b\u0085\u0001\u0010hR4\u0010\u008e\u0001\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010\u0087\u0001\u0018\u00010T8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R9\u0010\u0094\u0001\u001a\u00020\u00112\u0007\u0010\u0081\u0001\u001a\u00020\u00118B@BX\u0082\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0018\n\u0006\b\u008f\u0001\u0010\u0083\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R8\u0010\u0097\u0001\u001a\u00020\u00112\u0007\u0010\u0081\u0001\u001a\u00020\u00118B@BX\u0082\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0017\n\u0006\b\u0095\u0001\u0010\u0083\u0001\u001a\u0005\bu\u0010\u0091\u0001\"\u0006\b\u0096\u0001\u0010\u0093\u0001R7\u0010\u009d\u0001\u001a\u0004\u0018\u00010]2\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010]8F@FX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\b\u0098\u0001\u0010\u0083\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R5\u0010¤\u0001\u001a\u00030\u009e\u00012\b\u0010\u0081\u0001\u001a\u00030\u009e\u00018F@FX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\b\u009f\u0001\u0010\u0083\u0001\u001a\u0006\b \u0001\u0010¡\u0001\"\u0006\b¢\u0001\u0010£\u0001R1\u0010¨\u0001\u001a\u00020\b2\u0007\u0010\u0081\u0001\u001a\u00020\b8B@BX\u0082\u008e\u0002¢\u0006\u0016\n\u0006\b¥\u0001\u0010\u0083\u0001\u001a\u0005\b¦\u0001\u0010\u0010\"\u0005\b§\u0001\u0010hR1\u0010M\u001a\u00020L2\u0007\u0010\u0081\u0001\u001a\u00020L8B@BX\u0082\u008e\u0002¢\u0006\u0017\n\u0006\b©\u0001\u0010\u0083\u0001\u001a\u0006\bª\u0001\u0010«\u0001\"\u0005\b¬\u0001\u0010OR\u001c\u0010°\u0001\u001a\u0005\u0018\u00010\u00ad\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u0018\u0010²\u0001\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b±\u0001\u0010mR\u001c\u0010¶\u0001\u001a\u0005\u0018\u00010³\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R\u001d\u0010¸\u0001\u001a\u00020\u00118BX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\b\u001a\u0006\b·\u0001\u0010\u0091\u0001R\u001a\u0010¼\u0001\u001a\u0005\u0018\u00010¹\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bº\u0001\u0010»\u0001R\u0016\u0010¾\u0001\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b½\u0001\u0010\u0010R\u001a\u0010À\u0001\u001a\u00020\u00118Fø\u0001\u0000ø\u0001\u0001¢\u0006\b\u001a\u0006\b¿\u0001\u0010\u0091\u0001\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006Á\u0001"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "textLayoutState", "Ll2/d;", "density", "", "enabled", "readOnly", "isFocused", "isPassword", "<init>", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Ll2/d;ZZZZ)V", "h0", "()Z", "Ld1/g;", "offset", "q0", "(J)Z", "Lm1/e0;", "", "J", "(Lm1/e0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isStartHandle", "L", "(Lm1/e0;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "m0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "n0", "Ld1/i;", "Q", "()Ld1/i;", "Y", "(Z)J", "k0", "()V", "p0", "contentRect", "C0", "(Ld1/i;)V", "g0", "Lb0/d;", "textFieldCharSequence", "", "startOffset", "endOffset", "Landroidx/compose/foundation/text/selection/w;", "adjustment", "allowPreviousSelectionCollapsed", "isStartOfSelection", "Lx1/t0;", "G0", "(Lb0/d;IIZLandroidx/compose/foundation/text/selection/w;ZZ)J", "rawStartOffset", "rawEndOffset", "previousSelection", "d0", "(IILx1/t0;ZLandroidx/compose/foundation/text/selection/w;)J", "includePosition", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldHandleState;", "S", "(Z)Landroidx/compose/foundation/text/input/internal/selection/TextFieldHandleState;", "T", "Lk1/a;", "hapticFeedBack", "Landroidx/compose/ui/platform/a1;", "clipboardManager", "Landroidx/compose/ui/platform/s2;", "textToolbar", "E0", "(Lk1/a;Landroidx/compose/ui/platform/a1;Landroidx/compose/ui/platform/s2;Ll2/d;ZZZ)V", "G", "s0", "l0", "Landroidx/compose/foundation/text/input/internal/selection/TextToolbarState;", "textToolbarState", "I0", "(Landroidx/compose/foundation/text/input/internal/selection/TextToolbarState;)V", "P", "O", "La0/l;", "interactionSource", "Lkotlin/Function0;", "requestFocus", "showKeyboard", "N", "(Lm1/e0;La0/l;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "D0", "(Lm1/e0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a0", "(ZZ)Landroidx/compose/foundation/text/input/internal/selection/TextFieldHandleState;", "Landroidx/compose/foundation/text/k;", "handle", "position", "F0", "(Landroidx/compose/foundation/text/k;J)V", "D", "A", "H", "z", "cancelSelection", "E", "(Z)V", "B", "o0", "C", "r0", "I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "b", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ll2/d;", "d", "Z", "e", PhoneLaunchActivity.TAG, "i0", "v0", "g", "h", "Lk1/a;", "i", "Landroidx/compose/ui/platform/s2;", "j", "Landroidx/compose/ui/platform/a1;", "<set-?>", "k", "Ln0/i1;", "j0", "w0", "isInTouchMode", "Lx/c;", "l", "Lkotlin/jvm/functions/Function0;", "getReceiveContentConfiguration", "()Lkotlin/jvm/functions/Function0;", "y0", "(Lkotlin/jvm/functions/Function0;)V", "receiveContentConfiguration", "m", "c0", "()J", "A0", "(J)V", "startTextLayoutPositionInWindow", "n", "x0", "rawHandleDragPosition", "o", "V", "()Landroidx/compose/foundation/text/k;", "u0", "(Landroidx/compose/foundation/text/k;)V", "draggingHandle", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState$a;", "p", "U", "()Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState$a;", "t0", "(Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState$a;)V", "directDragGestureInitiator", "q", "b0", "z0", "showCursorHandle", "r", "f0", "()Landroidx/compose/foundation/text/input/internal/selection/TextToolbarState;", "B0", "Landroidx/compose/foundation/text/selection/d0;", "s", "Landroidx/compose/foundation/text/selection/d0;", "previousSelectionLayout", "t", "previousRawDragOffset", "La0/n$b;", "u", "La0/n$b;", "pressInteraction", "R", "currentTextLayoutPositionInWindow", "Landroidx/compose/ui/layout/w;", "e0", "()Landroidx/compose/ui/layout/w;", "textLayoutCoordinates", "W", "editable", "X", "handleDragPosition", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class TextFieldSelectionState {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final TransformedTextFieldState textFieldState;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final TextLayoutState textLayoutState;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public InterfaceC42755d density;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean enabled;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean readOnly;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean isFocused;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean isPassword;

    /* renamed from: h, reason: from kotlin metadata */
    public InterfaceC38595a hapticFeedBack;

    /* renamed from: i, reason: from kotlin metadata */
    public InterfaceC3528s2 textToolbar;

    /* renamed from: j, reason: from kotlin metadata */
    public InterfaceC3438a1 clipboardManager;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 isInTouchMode = C53513x2.m167685f(Boolean.TRUE, null, 2, null);

    /* renamed from: l, reason: from kotlin metadata */
    public Function0<? extends AbstractC81220c> receiveContentConfiguration;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 startTextLayoutPositionInWindow;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 rawHandleDragPosition;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 draggingHandle;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 directDragGestureInitiator;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 showCursorHandle;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 textToolbarState;

    /* renamed from: s, reason: from kotlin metadata */
    public InterfaceC2599d0 previousSelectionLayout;

    /* renamed from: t, reason: from kotlin metadata */
    public int previousRawDragOffset;

    /* renamed from: u, reason: from kotlin metadata */
    public InterfaceC0018n.b pressInteraction;

    /* compiled from: TextFieldSelectionState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState$a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$a */
    public enum EnumC2507a {
        None,
        Touch,
        Mouse
    }

    /* compiled from: TextFieldSelectionState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lxv3/b2;", "<anonymous>", "(Lxv3/o0;)Lxv3/b2;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2", m123675f = "TextFieldSelectionState.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$a0 */
    public static final class C2508a0 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InterfaceC84046b2>, Object> {

        /* renamed from: d */
        public int f12890d;

        /* renamed from: e */
        public /* synthetic */ Object f12891e;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC45853e0 f12893g;

        /* renamed from: h */
        public final /* synthetic */ boolean f12894h;

        /* compiled from: TextFieldSelectionState.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$1", m123675f = "TextFieldSelectionState.kt", m123676l = {391}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$a0$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f12895d;

            /* renamed from: e */
            public final /* synthetic */ TextFieldSelectionState f12896e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC45853e0 f12897f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TextFieldSelectionState textFieldSelectionState, InterfaceC45853e0 interfaceC45853e0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f12896e = textFieldSelectionState;
                this.f12897f = interfaceC45853e0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f12896e, this.f12897f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f12895d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    TextFieldSelectionState textFieldSelectionState = this.f12896e;
                    InterfaceC45853e0 interfaceC45853e0 = this.f12897f;
                    this.f12895d = 1;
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
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: TextFieldSelectionState.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$2", m123675f = "TextFieldSelectionState.kt", m123676l = {394}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$a0$b */
        public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f12898d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC45853e0 f12899e;

            /* renamed from: f */
            public final /* synthetic */ TextFieldSelectionState f12900f;

            /* renamed from: g */
            public final /* synthetic */ boolean f12901g;

            /* compiled from: TextFieldSelectionState.kt */
            @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "it", "", "<anonymous>", "(Ld1/g;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$a0$b$a */
            public static final class a implements InterfaceC7291b {

                /* renamed from: a */
                public final /* synthetic */ TextFieldSelectionState f12902a;

                /* renamed from: b */
                public final /* synthetic */ boolean f12903b;

                public a(TextFieldSelectionState textFieldSelectionState, boolean z14) {
                    this.f12902a = textFieldSelectionState;
                    this.f12903b = z14;
                }

                @Override // p049c0.InterfaceC7291b
                /* renamed from: a */
                public final void mo9719a(long j14) {
                    this.f12902a.m9701k0();
                    TextFieldSelectionState textFieldSelectionState = this.f12902a;
                    boolean z14 = this.f12903b;
                    textFieldSelectionState.m9670F0(z14 ? EnumC2569k.SelectionStart : EnumC2569k.SelectionEnd, C2597c0.m9981a(textFieldSelectionState.m9689Y(z14)));
                }
            }

            /* compiled from: TextFieldSelectionState.kt */
            @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$a0$b$b, reason: collision with other inner class name */
            public static final class C89127b extends Lambda implements Function0<Unit> {

                /* renamed from: d */
                public final /* synthetic */ TextFieldSelectionState f12904d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89127b(TextFieldSelectionState textFieldSelectionState) {
                    super(0);
                    this.f12904d = textFieldSelectionState;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f12904d.m9666D();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(InterfaceC45853e0 interfaceC45853e0, TextFieldSelectionState textFieldSelectionState, boolean z14, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f12899e = interfaceC45853e0;
                this.f12900f = textFieldSelectionState;
                this.f12901g = z14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new b(this.f12899e, this.f12900f, this.f12901g, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f12898d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC45853e0 interfaceC45853e0 = this.f12899e;
                    a aVar = new a(this.f12900f, this.f12901g);
                    C89127b c89127b = new C89127b(this.f12900f);
                    this.f12898d = 1;
                    if (C7290a.m30709a(interfaceC45853e0, aVar, c89127b, this) == objM68194g) {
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

        /* compiled from: TextFieldSelectionState.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$3", m123675f = "TextFieldSelectionState.kt", m123676l = {412}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$a0$c */
        public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f12905d;

            /* renamed from: e */
            public final /* synthetic */ TextFieldSelectionState f12906e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC45853e0 f12907f;

            /* renamed from: g */
            public final /* synthetic */ boolean f12908g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(TextFieldSelectionState textFieldSelectionState, InterfaceC45853e0 interfaceC45853e0, boolean z14, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f12906e = textFieldSelectionState;
                this.f12907f = interfaceC45853e0;
                this.f12908g = z14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new c(this.f12906e, this.f12907f, this.f12908g, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f12905d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    TextFieldSelectionState textFieldSelectionState = this.f12906e;
                    InterfaceC45853e0 interfaceC45853e0 = this.f12907f;
                    boolean z14 = this.f12908g;
                    this.f12905d = 1;
                    if (textFieldSelectionState.m9677L(interfaceC45853e0, z14, this) == objM68194g) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2508a0(InterfaceC45853e0 interfaceC45853e0, boolean z14, Continuation<? super C2508a0> continuation) {
            super(2, continuation);
            this.f12893g = interfaceC45853e0;
            this.f12894h = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            C2508a0 c2508a0 = TextFieldSelectionState.this.new C2508a0(this.f12893g, this.f12894h, continuation);
            c2508a0.f12891e = obj;
            return c2508a0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f12890d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f12891e;
            EnumC84111q0 enumC84111q0 = EnumC84111q0.f346806g;
            C84086k.m264625d(interfaceC84103o0, null, enumC84111q0, new a(TextFieldSelectionState.this, this.f12893g, null), 1, null);
            C84086k.m264625d(interfaceC84103o0, null, enumC84111q0, new b(this.f12893g, TextFieldSelectionState.this, this.f12894h, null), 1, null);
            return C84086k.m264625d(interfaceC84103o0, null, enumC84111q0, new c(TextFieldSelectionState.this, this.f12893g, this.f12894h, null), 1, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super InterfaceC84046b2> continuation) {
            return ((C2508a0) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TextFieldSelectionState.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\"\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\"\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0013J*\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u000bH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001bR\u001c\u0010\u001e\u001a\u00020\u00078\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0014\u0010\u001d\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001f"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState$b;", "Landroidx/compose/foundation/text/selection/j;", "Lkotlin/Function0;", "", "requestFocus", "<init>", "(Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Lkotlin/jvm/functions/Function0;)V", "Ld1/g;", "downPosition", "Landroidx/compose/foundation/text/selection/w;", "adjustment", "", "d", "(JLandroidx/compose/foundation/text/selection/w;)Z", "dragPosition", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "()V", "e", "(J)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "isStartOfSelection", "Lx1/t0;", PhoneLaunchActivity.TAG, "(JLandroidx/compose/foundation/text/selection/w;Z)J", "Lkotlin/jvm/functions/Function0;", "", "I", "dragBeginOffsetInText", "J", "dragBeginPosition", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$b */
    public final class C2509b implements InterfaceC2610j {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Function0<Unit> requestFocus;

        /* renamed from: b, reason: from kotlin metadata */
        public int dragBeginOffsetInText = -1;

        /* renamed from: c, reason: from kotlin metadata */
        public long dragBeginPosition = C21061g.INSTANCE.m61907b();

        /* compiled from: TextFieldSelectionState.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$b$a */
        public static final class a extends Lambda implements Function0<String> {

            /* renamed from: d */
            public final /* synthetic */ long f12913d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j14) {
                super(0);
                this.f12913d = j14;
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "Mouse.onDrag " + ((Object) C21061g.m61903t(this.f12913d));
            }
        }

        /* compiled from: TextFieldSelectionState.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$b$b */
        public static final class b extends Lambda implements Function0<String> {

            /* renamed from: d */
            public static final b f12914d = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "Mouse.onDragDone";
            }
        }

        /* compiled from: TextFieldSelectionState.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$b$c */
        public static final class c extends Lambda implements Function0<String> {

            /* renamed from: d */
            public static final c f12915d = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "Mouse.onExtend";
            }
        }

        /* compiled from: TextFieldSelectionState.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$b$d */
        public static final class d extends Lambda implements Function0<String> {

            /* renamed from: d */
            public static final d f12916d = new d();

            public d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "Mouse.onExtendDrag";
            }
        }

        /* compiled from: TextFieldSelectionState.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$b$e */
        public static final class e extends Lambda implements Function0<String> {

            /* renamed from: d */
            public static final e f12917d = new e();

            public e() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "Mouse.onStart";
            }
        }

        public C2509b(@NotNull Function0<Unit> function0) {
            this.requestFocus = function0;
        }

        @Override // androidx.compose.foundation.text.selection.InterfaceC2610j
        /* renamed from: a */
        public boolean mo9720a(long dragPosition, @NotNull InterfaceC2636w adjustment) {
            if (!TextFieldSelectionState.this.enabled || TextFieldSelectionState.this.textFieldState.m9143l().length() == 0) {
                return false;
            }
            C7294e.m30763c(new a(dragPosition));
            m9725f(dragPosition, adjustment, false);
            return true;
        }

        @Override // androidx.compose.foundation.text.selection.InterfaceC2610j
        /* renamed from: b */
        public void mo9721b() {
            C7294e.m30763c(b.f12914d);
            TextFieldSelectionState.this.m9710t0(EnumC2507a.None);
        }

        @Override // androidx.compose.foundation.text.selection.InterfaceC2610j
        /* renamed from: c */
        public boolean mo9722c(long dragPosition) {
            C7294e.m30763c(d.f12916d);
            return true;
        }

        @Override // androidx.compose.foundation.text.selection.InterfaceC2610j
        /* renamed from: d */
        public boolean mo9723d(long downPosition, @NotNull InterfaceC2636w adjustment) {
            if (!TextFieldSelectionState.this.enabled || TextFieldSelectionState.this.textFieldState.m9143l().length() == 0) {
                return false;
            }
            C7294e.m30763c(e.f12917d);
            TextFieldSelectionState.this.m9710t0(EnumC2507a.Mouse);
            this.requestFocus.invoke();
            TextFieldSelectionState.this.previousRawDragOffset = -1;
            this.dragBeginOffsetInText = -1;
            this.dragBeginPosition = downPosition;
            this.dragBeginOffsetInText = C81433t0.m257767n(m9725f(downPosition, adjustment, true));
            return true;
        }

        @Override // androidx.compose.foundation.text.selection.InterfaceC2610j
        /* renamed from: e */
        public boolean mo9724e(long downPosition) {
            C7294e.m30763c(c.f12915d);
            return true;
        }

        /* renamed from: f */
        public final long m9725f(long dragPosition, InterfaceC2636w adjustment, boolean isStartOfSelection) {
            Integer numValueOf = Integer.valueOf(this.dragBeginOffsetInText);
            if (numValueOf.intValue() < 0) {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : TextFieldSelectionState.this.textLayoutState.m9116h(this.dragBeginPosition, false);
            int iM9116h = TextFieldSelectionState.this.textLayoutState.m9116h(dragPosition, false);
            TextFieldSelectionState textFieldSelectionState = TextFieldSelectionState.this;
            long jM9672G0 = textFieldSelectionState.m9672G0(textFieldSelectionState.textFieldState.m9143l(), iIntValue, iM9116h, false, adjustment, false, isStartOfSelection);
            if (this.dragBeginOffsetInText == -1 && !C81433t0.m257761h(jM9672G0)) {
                this.dragBeginOffsetInText = C81433t0.m257767n(jM9672G0);
            }
            if (C81433t0.m257766m(jM9672G0)) {
                jM9672G0 = C7294e.m30764d(jM9672G0);
            }
            TextFieldSelectionState.this.textFieldState.m9154y(jM9672G0);
            TextFieldSelectionState.this.m9675I0(TextToolbarState.Selection);
            return jM9672G0;
        }
    }

    /* compiled from: TextFieldSelectionState.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "()V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$b0 */
    public static final class C2510b0 extends Lambda implements Function0<Unit> {

        /* renamed from: e */
        public final /* synthetic */ TextToolbarState f12919e;

        /* renamed from: f */
        public final /* synthetic */ TextFieldSelectionState f12920f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2510b0(TextToolbarState textToolbarState, TextFieldSelectionState textFieldSelectionState) {
            super(0);
            this.f12919e = textToolbarState;
            this.f12920f = textFieldSelectionState;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TextFieldSelectionState.m9631F(this.f12920f, false, 1, null);
            TextFieldSelectionState.this.m9675I0(this.f12919e);
        }
    }

    /* compiled from: TextFieldSelectionState.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "()V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$c0 */
    public static final class C2512c0 extends Lambda implements Function0<Unit> {

        /* renamed from: e */
        public final /* synthetic */ TextToolbarState f12931e;

        /* renamed from: f */
        public final /* synthetic */ TextFieldSelectionState f12932f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2512c0(TextToolbarState textToolbarState, TextFieldSelectionState textFieldSelectionState) {
            super(0);
            this.f12931e = textToolbarState;
            this.f12932f = textFieldSelectionState;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f12932f.m9705o0();
            TextFieldSelectionState.this.m9675I0(this.f12931e);
        }
    }

    /* compiled from: TextFieldSelectionState.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$d */
    public /* synthetic */ class C2513d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f12933a;

        static {
            int[] iArr = new int[EnumC2445g2.values().length];
            try {
                iArr[EnumC2445g2.Untransformed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2445g2.Deletion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2445g2.Insertion.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC2445g2.Replacement.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f12933a = iArr;
        }
    }

    /* compiled from: TextFieldSelectionState.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "()V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$d0 */
    public static final class C2514d0 extends Lambda implements Function0<Unit> {

        /* renamed from: e */
        public final /* synthetic */ TextToolbarState f12935e;

        /* renamed from: f */
        public final /* synthetic */ TextFieldSelectionState f12936f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2514d0(TextToolbarState textToolbarState, TextFieldSelectionState textFieldSelectionState) {
            super(0);
            this.f12935e = textToolbarState;
            this.f12936f = textFieldSelectionState;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f12936f.m9673H();
            TextFieldSelectionState.this.m9675I0(this.f12935e);
        }
    }

    /* compiled from: TextFieldSelectionState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lxv3/b2;", "<anonymous>", "(Lxv3/o0;)Lxv3/b2;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2", m123675f = "TextFieldSelectionState.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$e */
    public static final class C2515e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InterfaceC84046b2>, Object> {

        /* renamed from: d */
        public int f12937d;

        /* renamed from: e */
        public /* synthetic */ Object f12938e;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC45853e0 f12940g;

        /* compiled from: TextFieldSelectionState.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$1", m123675f = "TextFieldSelectionState.kt", m123676l = {368}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$e$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f12941d;

            /* renamed from: e */
            public final /* synthetic */ TextFieldSelectionState f12942e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC45853e0 f12943f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TextFieldSelectionState textFieldSelectionState, InterfaceC45853e0 interfaceC45853e0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f12942e = textFieldSelectionState;
                this.f12943f = interfaceC45853e0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f12942e, this.f12943f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f12941d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    TextFieldSelectionState textFieldSelectionState = this.f12942e;
                    InterfaceC45853e0 interfaceC45853e0 = this.f12943f;
                    this.f12941d = 1;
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
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: TextFieldSelectionState.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$2", m123675f = "TextFieldSelectionState.kt", m123676l = {371}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$e$b */
        public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f12944d;

            /* renamed from: e */
            public final /* synthetic */ TextFieldSelectionState f12945e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC45853e0 f12946f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(TextFieldSelectionState textFieldSelectionState, InterfaceC45853e0 interfaceC45853e0, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f12945e = textFieldSelectionState;
                this.f12946f = interfaceC45853e0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new b(this.f12945e, this.f12946f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f12944d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    TextFieldSelectionState textFieldSelectionState = this.f12945e;
                    InterfaceC45853e0 interfaceC45853e0 = this.f12946f;
                    this.f12944d = 1;
                    if (textFieldSelectionState.m9676J(interfaceC45853e0, this) == objM68194g) {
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

        /* compiled from: TextFieldSelectionState.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$3", m123675f = "TextFieldSelectionState.kt", m123676l = {374}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$e$c */
        public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f12947d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC45853e0 f12948e;

            /* renamed from: f */
            public final /* synthetic */ TextFieldSelectionState f12949f;

            /* compiled from: TextFieldSelectionState.kt */
            @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$e$c$a */
            public static final class a extends Lambda implements Function1<C21061g, Unit> {

                /* renamed from: d */
                public final /* synthetic */ TextFieldSelectionState f12950d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(TextFieldSelectionState textFieldSelectionState) {
                    super(1);
                    this.f12950d = textFieldSelectionState;
                }

                /* renamed from: a */
                public final void m9727a(long j14) {
                    TextFieldSelectionState textFieldSelectionState = this.f12950d;
                    TextToolbarState textToolbarStateM9696f0 = textFieldSelectionState.m9696f0();
                    TextToolbarState textToolbarState = TextToolbarState.Cursor;
                    if (textToolbarStateM9696f0 == textToolbarState) {
                        textToolbarState = TextToolbarState.None;
                    }
                    textFieldSelectionState.m9663B0(textToolbarState);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C21061g c21061g) {
                    m9727a(c21061g.getPackedValue());
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(InterfaceC45853e0 interfaceC45853e0, TextFieldSelectionState textFieldSelectionState, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f12948e = interfaceC45853e0;
                this.f12949f = textFieldSelectionState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new c(this.f12948e, this.f12949f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f12947d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC45853e0 interfaceC45853e0 = this.f12948e;
                    a aVar = new a(this.f12949f);
                    this.f12947d = 1;
                    if (C1934q0.m7069j(interfaceC45853e0, null, null, null, aVar, this, 7, null) == objM68194g) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2515e(InterfaceC45853e0 interfaceC45853e0, Continuation<? super C2515e> continuation) {
            super(2, continuation);
            this.f12940g = interfaceC45853e0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            C2515e c2515e = TextFieldSelectionState.this.new C2515e(this.f12940g, continuation);
            c2515e.f12938e = obj;
            return c2515e;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f12937d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f12938e;
            EnumC84111q0 enumC84111q0 = EnumC84111q0.f346806g;
            C84086k.m264625d(interfaceC84103o0, null, enumC84111q0, new a(TextFieldSelectionState.this, this.f12940g, null), 1, null);
            C84086k.m264625d(interfaceC84103o0, null, enumC84111q0, new b(TextFieldSelectionState.this, this.f12940g, null), 1, null);
            return C84086k.m264625d(interfaceC84103o0, null, enumC84111q0, new c(this.f12940g, TextFieldSelectionState.this, null), 1, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super InterfaceC84046b2> continuation) {
            return ((C2515e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TextFieldSelectionState.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "()V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$e0 */
    public static final class C2516e0 extends Lambda implements Function0<Unit> {

        /* renamed from: e */
        public final /* synthetic */ TextToolbarState f12952e;

        /* renamed from: f */
        public final /* synthetic */ TextFieldSelectionState f12953f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2516e0(TextToolbarState textToolbarState, TextFieldSelectionState textFieldSelectionState) {
            super(0);
            this.f12952e = textToolbarState;
            this.f12953f = textFieldSelectionState;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f12953f.m9708r0();
            TextFieldSelectionState.this.m9675I0(this.f12952e);
        }
    }

    /* compiled from: TextFieldSelectionState.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState", m123675f = "TextFieldSelectionState.kt", m123676l = {614}, m123677m = "detectCursorHandleDragGestures")
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$f */
    public static final class C2517f extends ContinuationImpl {

        /* renamed from: d */
        public Object f12954d;

        /* renamed from: e */
        public Object f12955e;

        /* renamed from: f */
        public Object f12956f;

        /* renamed from: g */
        public /* synthetic */ Object f12957g;

        /* renamed from: i */
        public int f12959i;

        public C2517f(Continuation<? super C2517f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f12957g = obj;
            this.f12959i |= Integer.MIN_VALUE;
            return TextFieldSelectionState.this.m9676J(null, this);
        }
    }

    /* compiled from: TextFieldSelectionState.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$g */
    public static final class C2518g extends Lambda implements Function1<C21061g, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Ref.LongRef f12960d;

        /* renamed from: e */
        public final /* synthetic */ TextFieldSelectionState f12961e;

        /* renamed from: f */
        public final /* synthetic */ Ref.LongRef f12962f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2518g(Ref.LongRef longRef, TextFieldSelectionState textFieldSelectionState, Ref.LongRef longRef2) {
            super(1);
            this.f12960d = longRef;
            this.f12961e = textFieldSelectionState;
            this.f12962f = longRef2;
        }

        /* renamed from: a */
        public final void m9728a(long j14) {
            this.f12960d.f160327d = C2597c0.m9981a(this.f12961e.m9684T().m61925j());
            this.f12962f.f160327d = C21061g.INSTANCE.m61908c();
            this.f12961e.m9713w0(true);
            this.f12961e.m9701k0();
            this.f12961e.m9670F0(EnumC2569k.Cursor, this.f12960d.f160327d);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C21061g c21061g) {
            m9728a(c21061g.getPackedValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TextFieldSelectionState.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$h */
    public static final class C2519h extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Ref.LongRef f12963d;

        /* renamed from: e */
        public final /* synthetic */ Ref.LongRef f12964e;

        /* renamed from: f */
        public final /* synthetic */ TextFieldSelectionState f12965f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2519h(Ref.LongRef longRef, Ref.LongRef longRef2, TextFieldSelectionState textFieldSelectionState) {
            super(0);
            this.f12963d = longRef;
            this.f12964e = longRef2;
            this.f12965f = textFieldSelectionState;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TextFieldSelectionState.m9633K(this.f12963d, this.f12964e, this.f12965f);
        }
    }

    /* compiled from: TextFieldSelectionState.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$i */
    public static final class C2520i extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Ref.LongRef f12966d;

        /* renamed from: e */
        public final /* synthetic */ Ref.LongRef f12967e;

        /* renamed from: f */
        public final /* synthetic */ TextFieldSelectionState f12968f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2520i(Ref.LongRef longRef, Ref.LongRef longRef2, TextFieldSelectionState textFieldSelectionState) {
            super(0);
            this.f12966d = longRef;
            this.f12967e = longRef2;
            this.f12968f = textFieldSelectionState;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TextFieldSelectionState.m9633K(this.f12966d, this.f12967e, this.f12968f);
        }
    }

    /* compiled from: TextFieldSelectionState.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lm1/x;", "change", "Ld1/g;", "dragAmount", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/x;J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$j */
    public static final class C2521j extends Lambda implements Function2<PointerInputChange, C21061g, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Ref.LongRef f12969d;

        /* renamed from: e */
        public final /* synthetic */ TextFieldSelectionState f12970e;

        /* renamed from: f */
        public final /* synthetic */ Ref.LongRef f12971f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2521j(Ref.LongRef longRef, TextFieldSelectionState textFieldSelectionState, Ref.LongRef longRef2) {
            super(2);
            this.f12969d = longRef;
            this.f12970e = textFieldSelectionState;
            this.f12971f = longRef2;
        }

        /* renamed from: a */
        public final void m9729a(@NotNull PointerInputChange pointerInputChange, long j14) {
            Ref.LongRef longRef = this.f12969d;
            longRef.f160327d = C21061g.m61901r(longRef.f160327d, j14);
            this.f12970e.m9670F0(EnumC2569k.Cursor, C21061g.m61901r(this.f12971f.f160327d, this.f12969d.f160327d));
            TextFieldSelectionState textFieldSelectionState = this.f12970e;
            if (textFieldSelectionState.m9707q0(textFieldSelectionState.m9688X())) {
                pointerInputChange.m144570a();
                InterfaceC38595a interfaceC38595a = this.f12970e.hapticFeedBack;
                if (interfaceC38595a != null) {
                    interfaceC38595a.mo115458a(C38596b.INSTANCE.m115462b());
                }
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange, C21061g c21061g) {
            m9729a(pointerInputChange, c21061g.getPackedValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TextFieldSelectionState.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState", m123675f = "TextFieldSelectionState.kt", m123676l = {980}, m123677m = "detectSelectionHandleDragGestures")
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$k */
    public static final class C2522k extends ContinuationImpl {

        /* renamed from: d */
        public Object f12972d;

        /* renamed from: e */
        public Object f12973e;

        /* renamed from: f */
        public Object f12974f;

        /* renamed from: g */
        public Object f12975g;

        /* renamed from: h */
        public /* synthetic */ Object f12976h;

        /* renamed from: j */
        public int f12978j;

        public C2522k(Continuation<? super C2522k> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f12976h = obj;
            this.f12978j |= Integer.MIN_VALUE;
            return TextFieldSelectionState.this.m9677L(null, false, this);
        }
    }

    /* compiled from: TextFieldSelectionState.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$l */
    public static final class C2523l extends Lambda implements Function1<C21061g, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Ref.LongRef f12979d;

        /* renamed from: e */
        public final /* synthetic */ TextFieldSelectionState f12980e;

        /* renamed from: f */
        public final /* synthetic */ boolean f12981f;

        /* renamed from: g */
        public final /* synthetic */ EnumC2569k f12982g;

        /* renamed from: h */
        public final /* synthetic */ Ref.LongRef f12983h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2523l(Ref.LongRef longRef, TextFieldSelectionState textFieldSelectionState, boolean z14, EnumC2569k enumC2569k, Ref.LongRef longRef2) {
            super(1);
            this.f12979d = longRef;
            this.f12980e = textFieldSelectionState;
            this.f12981f = z14;
            this.f12982g = enumC2569k;
            this.f12983h = longRef2;
        }

        /* renamed from: a */
        public final void m9730a(long j14) {
            this.f12979d.f160327d = C2597c0.m9981a(this.f12980e.m9689Y(this.f12981f));
            this.f12980e.m9670F0(this.f12982g, this.f12979d.f160327d);
            this.f12983h.f160327d = C21061g.INSTANCE.m61908c();
            this.f12980e.previousRawDragOffset = -1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C21061g c21061g) {
            m9730a(c21061g.getPackedValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TextFieldSelectionState.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$m */
    public static final class C2524m extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Ref.LongRef f12984d;

        /* renamed from: e */
        public final /* synthetic */ TextFieldSelectionState f12985e;

        /* renamed from: f */
        public final /* synthetic */ Ref.LongRef f12986f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2524m(Ref.LongRef longRef, TextFieldSelectionState textFieldSelectionState, Ref.LongRef longRef2) {
            super(0);
            this.f12984d = longRef;
            this.f12985e = textFieldSelectionState;
            this.f12986f = longRef2;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TextFieldSelectionState.m9634M(this.f12984d, this.f12985e, this.f12986f);
        }
    }

    /* compiled from: TextFieldSelectionState.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$n */
    public static final class C2525n extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Ref.LongRef f12987d;

        /* renamed from: e */
        public final /* synthetic */ TextFieldSelectionState f12988e;

        /* renamed from: f */
        public final /* synthetic */ Ref.LongRef f12989f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2525n(Ref.LongRef longRef, TextFieldSelectionState textFieldSelectionState, Ref.LongRef longRef2) {
            super(0);
            this.f12987d = longRef;
            this.f12988e = textFieldSelectionState;
            this.f12989f = longRef2;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TextFieldSelectionState.m9634M(this.f12987d, this.f12988e, this.f12989f);
        }
    }

    /* compiled from: TextFieldSelectionState.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lm1/x;", "<anonymous parameter 0>", "Ld1/g;", "delta", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/x;J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$o */
    public static final class C2526o extends Lambda implements Function2<PointerInputChange, C21061g, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Ref.LongRef f12990d;

        /* renamed from: e */
        public final /* synthetic */ TextFieldSelectionState f12991e;

        /* renamed from: f */
        public final /* synthetic */ EnumC2569k f12992f;

        /* renamed from: g */
        public final /* synthetic */ Ref.LongRef f12993g;

        /* renamed from: h */
        public final /* synthetic */ boolean f12994h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2526o(Ref.LongRef longRef, TextFieldSelectionState textFieldSelectionState, EnumC2569k enumC2569k, Ref.LongRef longRef2, boolean z14) {
            super(2);
            this.f12990d = longRef;
            this.f12991e = textFieldSelectionState;
            this.f12992f = enumC2569k;
            this.f12993g = longRef2;
            this.f12994h = z14;
        }

        /* renamed from: a */
        public final void m9731a(@NotNull PointerInputChange pointerInputChange, long j14) {
            Ref.LongRef longRef = this.f12990d;
            longRef.f160327d = C21061g.m61901r(longRef.f160327d, j14);
            TextLayoutResult textLayoutResultM9114f = this.f12991e.textLayoutState.m9114f();
            if (textLayoutResultM9114f == null) {
                return;
            }
            this.f12991e.m9670F0(this.f12992f, C21061g.m61901r(this.f12993g.f160327d, this.f12990d.f160327d));
            int iM257712x = this.f12994h ? textLayoutResultM9114f.m257712x(this.f12991e.m9688X()) : C81433t0.m257767n(this.f12991e.textFieldState.m9143l().getSelection());
            int iM257762i = this.f12994h ? C81433t0.m257762i(this.f12991e.textFieldState.m9143l().getSelection()) : textLayoutResultM9114f.m257712x(this.f12991e.m9688X());
            long selection = this.f12991e.textFieldState.m9143l().getSelection();
            TextFieldSelectionState textFieldSelectionState = this.f12991e;
            long jM9632H0 = TextFieldSelectionState.m9632H0(textFieldSelectionState, textFieldSelectionState.textFieldState.m9143l(), iM257712x, iM257762i, this.f12994h, InterfaceC2636w.INSTANCE.m10342l(), false, false, 96, null);
            if (C81433t0.m257761h(selection) || !C81433t0.m257761h(jM9632H0)) {
                this.f12991e.textFieldState.m9154y(jM9632H0);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange, C21061g c21061g) {
            m9731a(pointerInputChange, c21061g.getPackedValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TextFieldSelectionState.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$p */
    public static final class C2527p extends Lambda implements Function0<String> {

        /* renamed from: e */
        public final /* synthetic */ EnumC2569k f12996e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2527p(EnumC2569k enumC2569k) {
            super(0);
            this.f12996e = enumC2569k;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Selection Handle drag cancelled for draggingHandle: " + TextFieldSelectionState.this.m9686V() + " definedOn: " + this.f12996e;
        }
    }

    /* compiled from: TextFieldSelectionState.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/gestures/d0;", "Ld1/g;", "offset", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/d0;Ld1/g;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTextFieldTapGestures$2", m123675f = "TextFieldSelectionState.kt", m123676l = {491}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$q */
    public static final class C2528q extends SuspendLambda implements Function3<InterfaceC1908d0, C21061g, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f12997d;

        /* renamed from: e */
        public /* synthetic */ Object f12998e;

        /* renamed from: f */
        public /* synthetic */ long f12999f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC0016l f13000g;

        /* renamed from: h */
        public final /* synthetic */ TextFieldSelectionState f13001h;

        /* compiled from: TextFieldSelectionState.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTextFieldTapGestures$2$1$1", m123675f = "TextFieldSelectionState.kt", m123676l = {504, 511}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$q$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f13002d;

            /* renamed from: e */
            public /* synthetic */ Object f13003e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC1908d0 f13004f;

            /* renamed from: g */
            public final /* synthetic */ TextFieldSelectionState f13005g;

            /* renamed from: h */
            public final /* synthetic */ long f13006h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC0016l f13007i;

            /* compiled from: TextFieldSelectionState.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTextFieldTapGestures$2$1$1$1", m123675f = "TextFieldSelectionState.kt", m123676l = {496, 501}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$q$a$a, reason: collision with other inner class name */
            public static final class C89128a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public Object f13008d;

                /* renamed from: e */
                public int f13009e;

                /* renamed from: f */
                public final /* synthetic */ TextFieldSelectionState f13010f;

                /* renamed from: g */
                public final /* synthetic */ long f13011g;

                /* renamed from: h */
                public final /* synthetic */ InterfaceC0016l f13012h;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89128a(TextFieldSelectionState textFieldSelectionState, long j14, InterfaceC0016l interfaceC0016l, Continuation<? super C89128a> continuation) {
                    super(2, continuation);
                    this.f13010f = textFieldSelectionState;
                    this.f13011g = j14;
                    this.f13012h = interfaceC0016l;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new C89128a(this.f13010f, this.f13011g, this.f13012h, continuation);
                }

                /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
                    /*
                        r7 = this;
                        java.lang.Object r0 = du3.C23268a.m68194g()
                        int r1 = r7.f13009e
                        r2 = 0
                        r3 = 2
                        r4 = 1
                        if (r1 == 0) goto L27
                        if (r1 == r4) goto L1f
                        if (r1 != r3) goto L17
                        java.lang.Object r0 = r7.f13008d
                        a0.n$b r0 = (p002a0.InterfaceC0018n.b) r0
                        kotlin.ResultKt.m122984b(r8)
                        goto L5f
                    L17:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L1f:
                        java.lang.Object r1 = r7.f13008d
                        androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r1 = (androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState) r1
                        kotlin.ResultKt.m122984b(r8)
                        goto L47
                    L27:
                        kotlin.ResultKt.m122984b(r8)
                        androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r8 = r7.f13010f
                        a0.n$b r8 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.m9643i(r8)
                        if (r8 == 0) goto L4a
                        a0.l r1 = r7.f13012h
                        androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r5 = r7.f13010f
                        a0.n$a r6 = new a0.n$a
                        r6.<init>(r8)
                        r7.f13008d = r5
                        r7.f13009e = r4
                        java.lang.Object r8 = r1.mo18b(r6, r7)
                        if (r8 != r0) goto L46
                        goto L5d
                    L46:
                        r1 = r5
                    L47:
                        androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.m9654t(r1, r2)
                    L4a:
                        a0.n$b r8 = new a0.n$b
                        long r4 = r7.f13011g
                        r8.<init>(r4, r2)
                        a0.l r1 = r7.f13012h
                        r7.f13008d = r8
                        r7.f13009e = r3
                        java.lang.Object r1 = r1.mo18b(r8, r7)
                        if (r1 != r0) goto L5e
                    L5d:
                        return r0
                    L5e:
                        r0 = r8
                    L5f:
                        androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r7 = r7.f13010f
                        androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.m9654t(r7, r0)
                        kotlin.Unit r7 = kotlin.Unit.f159932a
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.C2528q.a.C89128a.invokeSuspend(java.lang.Object):java.lang.Object");
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C89128a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC1908d0 interfaceC1908d0, TextFieldSelectionState textFieldSelectionState, long j14, InterfaceC0016l interfaceC0016l, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f13004f = interfaceC1908d0;
                this.f13005g = textFieldSelectionState;
                this.f13006h = j14;
                this.f13007i = interfaceC0016l;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                a aVar = new a(this.f13004f, this.f13005g, this.f13006h, this.f13007i, continuation);
                aVar.f13003e = obj;
                return aVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:20:0x0068, code lost:
            
                if (r3.mo18b(r12, r11) == r0) goto L21;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
                /*
                    r11 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r11.f13002d
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1e
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L12
                    kotlin.ResultKt.m122984b(r12)
                    goto L6b
                L12:
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                    r11.<init>(r12)
                    throw r11
                L1a:
                    kotlin.ResultKt.m122984b(r12)
                    goto L45
                L1e:
                    kotlin.ResultKt.m122984b(r12)
                    java.lang.Object r12 = r11.f13003e
                    r4 = r12
                    xv3.o0 r4 = (xv3.InterfaceC84103o0) r4
                    androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$q$a$a r5 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$q$a$a
                    androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r6 = r11.f13005g
                    long r7 = r11.f13006h
                    a0.l r9 = r11.f13007i
                    r10 = 0
                    r5.<init>(r6, r7, r9, r10)
                    r8 = 3
                    r9 = 0
                    r7 = r5
                    r5 = 0
                    r6 = 0
                    xv3.C84078i.m264603d(r4, r5, r6, r7, r8, r9)
                    androidx.compose.foundation.gestures.d0 r12 = r11.f13004f
                    r11.f13002d = r3
                    java.lang.Object r12 = r12.mo6863U0(r11)
                    if (r12 != r0) goto L45
                    goto L6a
                L45:
                    java.lang.Boolean r12 = (java.lang.Boolean) r12
                    boolean r12 = r12.booleanValue()
                    androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r1 = r11.f13005g
                    a0.n$b r1 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.m9643i(r1)
                    if (r1 == 0) goto L6b
                    a0.l r3 = r11.f13007i
                    if (r12 == 0) goto L5d
                    a0.n$c r12 = new a0.n$c
                    r12.<init>(r1)
                    goto L62
                L5d:
                    a0.n$a r12 = new a0.n$a
                    r12.<init>(r1)
                L62:
                    r11.f13002d = r2
                    java.lang.Object r12 = r3.mo18b(r12, r11)
                    if (r12 != r0) goto L6b
                L6a:
                    return r0
                L6b:
                    androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r11 = r11.f13005g
                    r12 = 0
                    androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.m9654t(r11, r12)
                    kotlin.Unit r11 = kotlin.Unit.f159932a
                    return r11
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.C2528q.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2528q(InterfaceC0016l interfaceC0016l, TextFieldSelectionState textFieldSelectionState, Continuation<? super C2528q> continuation) {
            super(3, continuation);
            this.f13000g = interfaceC0016l;
            this.f13001h = textFieldSelectionState;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC1908d0 interfaceC1908d0, C21061g c21061g, Continuation<? super Unit> continuation) {
            return m279755invoked4ec7I(interfaceC1908d0, c21061g.getPackedValue(), continuation);
        }

        /* renamed from: invoke-d-4ec7I, reason: not valid java name */
        public final Object m279755invoked4ec7I(@NotNull InterfaceC1908d0 interfaceC1908d0, long j14, Continuation<? super Unit> continuation) {
            C2528q c2528q = new C2528q(this.f13000g, this.f13001h, continuation);
            c2528q.f12998e = interfaceC1908d0;
            c2528q.f12999f = j14;
            return c2528q.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f12997d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC1908d0 interfaceC1908d0 = (InterfaceC1908d0) this.f12998e;
                long j14 = this.f12999f;
                InterfaceC0016l interfaceC0016l = this.f13000g;
                if (interfaceC0016l != null) {
                    a aVar = new a(interfaceC1908d0, this.f13001h, j14, interfaceC0016l, null);
                    this.f12997d = 1;
                    if (C84107p0.m264718e(aVar, this) == objM68194g) {
                        return objM68194g;
                    }
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }
    }

    /* compiled from: TextFieldSelectionState.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "offset", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$r */
    public static final class C2529r extends Lambda implements Function1<C21061g, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f13013d;

        /* renamed from: e */
        public final /* synthetic */ TextFieldSelectionState f13014e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f13015f;

        /* compiled from: TextFieldSelectionState.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$r$a */
        public static final class a extends Lambda implements Function0<String> {

            /* renamed from: d */
            public static final a f13016d = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "onTapTextField";
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2529r(Function0<Unit> function0, TextFieldSelectionState textFieldSelectionState, Function0<Unit> function02) {
            super(1);
            this.f13013d = function0;
            this.f13014e = textFieldSelectionState;
            this.f13015f = function02;
        }

        /* renamed from: a */
        public final void m9732a(long j14) {
            C7294e.m30763c(a.f13016d);
            this.f13013d.invoke();
            if (this.f13014e.enabled && this.f13014e.getIsFocused()) {
                if (!this.f13014e.readOnly) {
                    this.f13015f.invoke();
                    if (this.f13014e.textFieldState.m9143l().length() > 0) {
                        this.f13014e.m9717z0(true);
                    }
                }
                this.f13014e.m9675I0(TextToolbarState.None);
                long jM9110b = this.f13014e.textLayoutState.m9110b(j14);
                TextFieldSelectionState textFieldSelectionState = this.f13014e;
                textFieldSelectionState.m9707q0(C2476m3.m9554b(textFieldSelectionState.textLayoutState, jM9110b));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C21061g c21061g) {
            m9732a(c21061g.getPackedValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TextFieldSelectionState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "", "<anonymous>", "(Lm1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTouchMode$2", m123675f = "TextFieldSelectionState.kt", m123676l = {455}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$s */
    public static final class C2530s extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f13017d;

        /* renamed from: e */
        public /* synthetic */ Object f13018e;

        public C2530s(Continuation<? super C2530s> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            C2530s c2530s = TextFieldSelectionState.this.new C2530s(continuation);
            c2530s.f13018e = obj;
            return c2530s;
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        /* JADX WARN: Removed duplicated region for block: B:11:0x002f A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002d -> B:12:0x0030). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r4.f13017d
                r2 = 1
                if (r1 == 0) goto L1b
                if (r1 != r2) goto L13
                java.lang.Object r1 = r4.f13018e
                m1.c r1 = (p421m1.InterfaceC45848c) r1
                kotlin.ResultKt.m122984b(r5)
                goto L30
            L13:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1b:
                kotlin.ResultKt.m122984b(r5)
                java.lang.Object r5 = r4.f13018e
                m1.c r5 = (p421m1.InterfaceC45848c) r5
                r1 = r5
            L23:
                m1.o r5 = p421m1.EnumC45872o.Initial
                r4.f13018e = r1
                r4.f13017d = r2
                java.lang.Object r5 = r1.mo144396b0(r5, r4)
                if (r5 != r0) goto L30
                return r0
            L30:
                m1.m r5 = (p421m1.C45868m) r5
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r3 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.this
                boolean r5 = androidx.compose.foundation.text.selection.C2639z.m10381j(r5)
                r5 = r5 ^ r2
                r3.m9713w0(r5)
                goto L23
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.C2530s.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC45848c interfaceC45848c, Continuation<? super Unit> continuation) {
            return ((C2530s) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TextFieldSelectionState.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState", m123675f = "TextFieldSelectionState.kt", m123676l = {423}, m123677m = "observeChanges")
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$t */
    public static final class C2531t extends ContinuationImpl {

        /* renamed from: d */
        public Object f13020d;

        /* renamed from: e */
        public /* synthetic */ Object f13021e;

        /* renamed from: g */
        public int f13023g;

        public C2531t(Continuation<? super C2531t> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f13021e = obj;
            this.f13023g |= Integer.MIN_VALUE;
            return TextFieldSelectionState.this.m9702l0(this);
        }
    }

    /* compiled from: TextFieldSelectionState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lxv3/b2;", "<anonymous>", "(Lxv3/o0;)Lxv3/b2;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeChanges$2", m123675f = "TextFieldSelectionState.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$u */
    public static final class C2532u extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InterfaceC84046b2>, Object> {

        /* renamed from: d */
        public int f13024d;

        /* renamed from: e */
        public /* synthetic */ Object f13025e;

        /* compiled from: TextFieldSelectionState.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeChanges$2$1", m123675f = "TextFieldSelectionState.kt", m123676l = {424}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$u$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f13027d;

            /* renamed from: e */
            public final /* synthetic */ TextFieldSelectionState f13028e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TextFieldSelectionState textFieldSelectionState, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f13028e = textFieldSelectionState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f13028e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f13027d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    TextFieldSelectionState textFieldSelectionState = this.f13028e;
                    this.f13027d = 1;
                    if (textFieldSelectionState.m9703m0(this) == objM68194g) {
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
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: TextFieldSelectionState.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeChanges$2$2", m123675f = "TextFieldSelectionState.kt", m123676l = {425}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$u$b */
        public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f13029d;

            /* renamed from: e */
            public final /* synthetic */ TextFieldSelectionState f13030e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(TextFieldSelectionState textFieldSelectionState, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f13030e = textFieldSelectionState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new b(this.f13030e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f13029d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    TextFieldSelectionState textFieldSelectionState = this.f13030e;
                    this.f13029d = 1;
                    if (textFieldSelectionState.m9704n0(this) == objM68194g) {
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

        public C2532u(Continuation<? super C2532u> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            C2532u c2532u = TextFieldSelectionState.this.new C2532u(continuation);
            c2532u.f13025e = obj;
            return c2532u;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f13024d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f13025e;
            C84086k.m264625d(interfaceC84103o0, null, null, new a(TextFieldSelectionState.this, null), 3, null);
            return C84086k.m264625d(interfaceC84103o0, null, null, new b(TextFieldSelectionState.this, null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super InterfaceC84046b2> continuation) {
            return ((C2532u) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TextFieldSelectionState.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lb0/d;", "g", "()Lb0/d;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$v */
    public static final class C2533v extends Lambda implements Function0<C5808d> {
        public C2533v() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C5808d invoke() {
            return TextFieldSelectionState.this.textFieldState.m9143l();
        }
    }

    /* compiled from: TextFieldSelectionState.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$w */
    public /* synthetic */ class C2534w extends FunctionReferenceImpl implements Function2<C5808d, CharSequence, Boolean> {

        /* renamed from: d */
        public static final C2534w f13032d = new C2534w();

        public C2534w() {
            super(2, C5808d.class, "contentEquals", "contentEquals(Ljava/lang/CharSequence;)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        @NotNull
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull C5808d c5808d, @NotNull CharSequence charSequence) {
            return Boolean.valueOf(c5808d.m26269a(charSequence));
        }
    }

    /* compiled from: TextFieldSelectionState.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lb0/d;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lb0/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$x */
    public static final class C2535x<T> implements InterfaceC5606j {
        public C2535x() {
        }

        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(@NotNull C5808d c5808d, @NotNull Continuation<? super Unit> continuation) {
            TextFieldSelectionState.this.m9717z0(false);
            TextFieldSelectionState.this.m9675I0(TextToolbarState.None);
            return Unit.f159932a;
        }
    }

    /* compiled from: TextFieldSelectionState.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ld1/i;", "g", "()Ld1/i;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$y */
    public static final class C2536y extends Lambda implements Function0<C21063i> {
        public C2536y() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C21063i invoke() {
            C21063i c21063iM61939x;
            boolean zM257761h = C81433t0.m257761h(TextFieldSelectionState.this.textFieldState.m9143l().getSelection());
            if (((!zM257761h || TextFieldSelectionState.this.m9696f0() != TextToolbarState.Cursor) && (zM257761h || TextFieldSelectionState.this.m9696f0() != TextToolbarState.Selection)) || TextFieldSelectionState.this.m9686V() != null || !TextFieldSelectionState.this.m9700j0()) {
                return C21063i.INSTANCE.m61942a();
            }
            InterfaceC3348w interfaceC3348wM9695e0 = TextFieldSelectionState.this.m9695e0();
            C21063i c21063iM10135i = interfaceC3348wM9695e0 != null ? C2609i0.m10135i(interfaceC3348wM9695e0) : null;
            if (c21063iM10135i == null) {
                return C21063i.INSTANCE.m61942a();
            }
            InterfaceC3348w interfaceC3348wM9695e02 = TextFieldSelectionState.this.m9695e0();
            C21061g c21061gM61887d = interfaceC3348wM9695e02 != null ? C21061g.m61887d(interfaceC3348wM9695e02.mo14056l0(c21063iM10135i.m61935t())) : null;
            Intrinsics.m123812g(c21061gM61887d);
            C21063i c21063iM61944b = C21064j.m61944b(c21061gM61887d.getPackedValue(), c21063iM10135i.m61932q());
            C21063i c21063iM9681Q = TextFieldSelectionState.this.m9681Q();
            C21063i c21063i = c21063iM61944b.m61941z(c21063iM9681Q) ? c21063iM9681Q : null;
            return (c21063i == null || (c21063iM61939x = c21063i.m61939x(c21063iM61944b)) == null) ? C21063i.INSTANCE.m61942a() : c21063iM61939x;
        }
    }

    /* compiled from: TextFieldSelectionState.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/i;", "rect", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ld1/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$z */
    public static final class C2537z<T> implements InterfaceC5606j {
        public C2537z() {
        }

        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(@NotNull C21063i c21063i, @NotNull Continuation<? super Unit> continuation) {
            if (Intrinsics.m123810e(c21063i, C21063i.INSTANCE.m61942a())) {
                TextFieldSelectionState.this.m9697g0();
            } else {
                TextFieldSelectionState.this.m9665C0(c21063i);
            }
            return Unit.f159932a;
        }
    }

    public TextFieldSelectionState(@NotNull TransformedTextFieldState transformedTextFieldState, @NotNull TextLayoutState textLayoutState, @NotNull InterfaceC42755d interfaceC42755d, boolean z14, boolean z15, boolean z16, boolean z17) {
        this.textFieldState = transformedTextFieldState;
        this.textLayoutState = textLayoutState;
        this.density = interfaceC42755d;
        this.enabled = z14;
        this.readOnly = z15;
        this.isFocused = z16;
        this.isPassword = z17;
        C21061g.Companion companion = C21061g.INSTANCE;
        this.startTextLayoutPositionInWindow = C53513x2.m167685f(C21061g.m61887d(companion.m61907b()), null, 2, null);
        this.rawHandleDragPosition = C53513x2.m167685f(C21061g.m61887d(companion.m61907b()), null, 2, null);
        this.draggingHandle = C53513x2.m167685f(null, null, 2, null);
        this.directDragGestureInitiator = C53513x2.m167685f(EnumC2507a.None, null, 2, null);
        this.showCursorHandle = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        this.textToolbarState = C53513x2.m167685f(TextToolbarState.None, null, 2, null);
        this.previousRawDragOffset = -1;
    }

    /* renamed from: F */
    public static /* synthetic */ void m9631F(TextFieldSelectionState textFieldSelectionState, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        textFieldSelectionState.m9668E(z14);
    }

    /* renamed from: H0 */
    public static /* synthetic */ long m9632H0(TextFieldSelectionState textFieldSelectionState, C5808d c5808d, int i14, int i15, boolean z14, InterfaceC2636w interfaceC2636w, boolean z15, boolean z16, int i16, Object obj) {
        if ((i16 & 32) != 0) {
            z15 = false;
        }
        if ((i16 & 64) != 0) {
            z16 = false;
        }
        return textFieldSelectionState.m9672G0(c5808d, i14, i15, z14, interfaceC2636w, z15, z16);
    }

    /* renamed from: K */
    public static final void m9633K(Ref.LongRef longRef, Ref.LongRef longRef2, TextFieldSelectionState textFieldSelectionState) {
        if (C21062h.m61911c(longRef.f160327d)) {
            C21061g.Companion companion = C21061g.INSTANCE;
            longRef.f160327d = companion.m61907b();
            longRef2.f160327d = companion.m61907b();
            textFieldSelectionState.m9666D();
        }
    }

    /* renamed from: M */
    public static final void m9634M(Ref.LongRef longRef, TextFieldSelectionState textFieldSelectionState, Ref.LongRef longRef2) {
        if (C21062h.m61911c(longRef.f160327d)) {
            textFieldSelectionState.m9666D();
            C21061g.Companion companion = C21061g.INSTANCE;
            longRef.f160327d = companion.m61907b();
            longRef2.f160327d = companion.m61908c();
            textFieldSelectionState.previousRawDragOffset = -1;
        }
    }

    /* renamed from: A */
    public final boolean m9660A() {
        return (C81433t0.m257761h(this.textFieldState.m9143l().getSelection()) || !m9687W() || this.isPassword) ? false : true;
    }

    /* renamed from: A0 */
    public final void m9661A0(long j14) {
        this.startTextLayoutPositionInWindow.setValue(C21061g.m61887d(j14));
    }

    /* renamed from: B */
    public final boolean m9662B() {
        if (!m9687W()) {
            return false;
        }
        InterfaceC3438a1 interfaceC3438a1 = this.clipboardManager;
        if (interfaceC3438a1 != null && interfaceC3438a1.mo14888b()) {
            return true;
        }
        Function0<? extends AbstractC81220c> function0 = this.receiveContentConfiguration;
        if ((function0 != null ? function0.invoke() : null) != null) {
            InterfaceC3438a1 interfaceC3438a12 = this.clipboardManager;
            if ((interfaceC3438a12 != null ? interfaceC3438a12.mo14887a() : null) != null) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: B0 */
    public final void m9663B0(TextToolbarState textToolbarState) {
        this.textToolbarState.setValue(textToolbarState);
    }

    /* renamed from: C */
    public final boolean m9664C() {
        return C81433t0.m257763j(this.textFieldState.m9143l().getSelection()) != this.textFieldState.m9143l().length();
    }

    /* renamed from: C0 */
    public final void m9665C0(C21063i contentRect) {
        InterfaceC3528s2 interfaceC3528s2 = this.textToolbar;
        if (interfaceC3528s2 != null) {
            boolean zM9716z = m9716z();
            TextToolbarState textToolbarState = TextToolbarState.None;
            interfaceC3528s2.mo15124a(contentRect, !zM9716z ? null : new C2510b0(textToolbarState, this), !m9662B() ? null : new C2512c0(textToolbarState, this), !m9660A() ? null : new C2514d0(textToolbarState, this), m9664C() ? new C2516e0(TextToolbarState.Selection, this) : null);
        }
    }

    /* renamed from: D */
    public final void m9666D() {
        m9711u0(null);
        C21061g.Companion companion = C21061g.INSTANCE;
        m9714x0(companion.m61907b());
        m9661A0(companion.m61907b());
    }

    /* renamed from: D0 */
    public final Object m9667D0(@NotNull InterfaceC45853e0 interfaceC45853e0, @NotNull Function0<Unit> function0, @NotNull Continuation<? super Unit> continuation) {
        Object objM10385n = C2639z.m10385n(interfaceC45853e0, new C2509b(function0), new C2511c(function0), continuation);
        return objM10385n == C23268a.m68194g() ? objM10385n : Unit.f159932a;
    }

    /* renamed from: E */
    public final void m9668E(boolean cancelSelection) {
        C5808d c5808dM9143l = this.textFieldState.m9143l();
        if (C81433t0.m257761h(c5808dM9143l.getSelection())) {
            return;
        }
        InterfaceC3438a1 interfaceC3438a1 = this.clipboardManager;
        if (interfaceC3438a1 != null) {
            interfaceC3438a1.mo14889c(new C81400d(C5809e.m26278a(c5808dM9143l).toString(), null, null, 6, null));
        }
        if (cancelSelection) {
            this.textFieldState.m9137f();
        }
    }

    /* renamed from: E0 */
    public final void m9669E0(@NotNull InterfaceC38595a hapticFeedBack, @NotNull InterfaceC3438a1 clipboardManager, @NotNull InterfaceC3528s2 textToolbar, @NotNull InterfaceC42755d density, boolean enabled, boolean readOnly, boolean isPassword) {
        if (!enabled) {
            m9697g0();
        }
        this.hapticFeedBack = hapticFeedBack;
        this.clipboardManager = clipboardManager;
        this.textToolbar = textToolbar;
        this.density = density;
        this.enabled = enabled;
        this.readOnly = readOnly;
        this.isPassword = isPassword;
    }

    /* renamed from: F0 */
    public final void m9670F0(@NotNull EnumC2569k handle, long position) {
        m9711u0(handle);
        m9714x0(position);
    }

    /* renamed from: G */
    public final Object m9671G(@NotNull InterfaceC45853e0 interfaceC45853e0, @NotNull Continuation<? super Unit> continuation) {
        Object objM264718e = C84107p0.m264718e(new C2515e(interfaceC45853e0, null), continuation);
        return objM264718e == C23268a.m68194g() ? objM264718e : Unit.f159932a;
    }

    /* renamed from: G0 */
    public final long m9672G0(C5808d textFieldCharSequence, int startOffset, int endOffset, boolean isStartHandle, InterfaceC2636w adjustment, boolean allowPreviousSelectionCollapsed, boolean isStartOfSelection) {
        InterfaceC38595a interfaceC38595a;
        C81433t0 c81433t0M257755b = C81433t0.m257755b(textFieldCharSequence.getSelection());
        long packedValue = c81433t0M257755b.getPackedValue();
        if (isStartOfSelection || (!allowPreviousSelectionCollapsed && C81433t0.m257761h(packedValue))) {
            c81433t0M257755b = null;
        }
        long jM9694d0 = m9694d0(startOffset, endOffset, c81433t0M257755b, isStartHandle, adjustment);
        if (!C81433t0.m257760g(jM9694d0, textFieldCharSequence.getSelection())) {
            boolean z14 = C81433t0.m257766m(jM9694d0) != C81433t0.m257766m(textFieldCharSequence.getSelection()) && C81433t0.m257760g(C81435u0.m257778b(C81433t0.m257762i(jM9694d0), C81433t0.m257767n(jM9694d0)), textFieldCharSequence.getSelection());
            if (m9700j0() && !z14 && (interfaceC38595a = this.hapticFeedBack) != null) {
                interfaceC38595a.mo115458a(C38596b.INSTANCE.m115462b());
            }
        }
        return jM9694d0;
    }

    /* renamed from: H */
    public final void m9673H() {
        C5808d c5808dM9143l = this.textFieldState.m9143l();
        if (C81433t0.m257761h(c5808dM9143l.getSelection())) {
            return;
        }
        InterfaceC3438a1 interfaceC3438a1 = this.clipboardManager;
        if (interfaceC3438a1 != null) {
            interfaceC3438a1.mo14889c(new C81400d(C5809e.m26278a(c5808dM9143l).toString(), null, null, 6, null));
        }
        this.textFieldState.m9139h();
    }

    /* renamed from: I */
    public final void m9674I() {
        if (!C81433t0.m257761h(this.textFieldState.m9143l().getSelection())) {
            this.textFieldState.m9136e();
        }
        m9717z0(false);
        m9675I0(TextToolbarState.None);
    }

    /* renamed from: I0 */
    public final void m9675I0(@NotNull TextToolbarState textToolbarState) {
        m9663B0(textToolbarState);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m9676J(p421m1.InterfaceC45853e0 r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r10 instanceof androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.C2517f
            if (r0 == 0) goto L14
            r0 = r10
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$f r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.C2517f) r0
            int r1 = r0.f12959i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f12959i = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$f r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$f
            r0.<init>(r10)
            goto L12
        L1a:
            java.lang.Object r10 = r6.f12957g
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r6.f12959i
            r2 = 1
            if (r1 == 0) goto L43
            if (r1 != r2) goto L3b
            java.lang.Object r8 = r6.f12956f
            kotlin.jvm.internal.Ref$LongRef r8 = (kotlin.jvm.internal.Ref.LongRef) r8
            java.lang.Object r9 = r6.f12955e
            kotlin.jvm.internal.Ref$LongRef r9 = (kotlin.jvm.internal.Ref.LongRef) r9
            java.lang.Object r0 = r6.f12954d
            r1 = r0
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r1 = (androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState) r1
            kotlin.ResultKt.m122984b(r10)     // Catch: java.lang.Throwable -> L38
            goto L86
        L38:
            r0 = move-exception
            r10 = r0
            goto L93
        L3b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L43:
            kotlin.ResultKt.m122984b(r10)
            kotlin.jvm.internal.Ref$LongRef r10 = new kotlin.jvm.internal.Ref$LongRef
            r10.<init>()
            d1.g$a r1 = p165d1.C21061g.INSTANCE
            long r3 = r1.m61907b()
            r10.f160327d = r3
            kotlin.jvm.internal.Ref$LongRef r7 = new kotlin.jvm.internal.Ref$LongRef
            r7.<init>()
            long r3 = r1.m61907b()
            r7.f160327d = r3
            r1 = r2
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$g r2 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$g     // Catch: java.lang.Throwable -> L8c
            r2.<init>(r10, r8, r7)     // Catch: java.lang.Throwable -> L8c
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$h r3 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$h     // Catch: java.lang.Throwable -> L8c
            r3.<init>(r10, r7, r8)     // Catch: java.lang.Throwable -> L8c
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$i r4 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$i     // Catch: java.lang.Throwable -> L8c
            r4.<init>(r10, r7, r8)     // Catch: java.lang.Throwable -> L8c
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$j r5 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$j     // Catch: java.lang.Throwable -> L8c
            r5.<init>(r7, r8, r10)     // Catch: java.lang.Throwable -> L8c
            r6.f12954d = r8     // Catch: java.lang.Throwable -> L8c
            r6.f12955e = r10     // Catch: java.lang.Throwable -> L8c
            r6.f12956f = r7     // Catch: java.lang.Throwable -> L8c
            r6.f12959i = r1     // Catch: java.lang.Throwable -> L8c
            r1 = r9
            java.lang.Object r9 = androidx.compose.foundation.gestures.C1931p.m6984f(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L8c
            if (r9 != r0) goto L83
            return r0
        L83:
            r1 = r8
            r9 = r10
            r8 = r7
        L86:
            m9633K(r9, r8, r1)
            kotlin.Unit r8 = kotlin.Unit.f159932a
            return r8
        L8c:
            r0 = move-exception
            r9 = r0
            r1 = r10
            r10 = r9
            r9 = r1
            r1 = r8
            r8 = r7
        L93:
            m9633K(r9, r8, r1)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.m9676J(m1.e0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m9677L(p421m1.InterfaceC45853e0 r15, boolean r16, kotlin.coroutines.Continuation<? super kotlin.Unit> r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.m9677L(m1.e0, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: N */
    public final Object m9678N(@NotNull InterfaceC45853e0 interfaceC45853e0, InterfaceC0016l interfaceC0016l, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function02, @NotNull Continuation<? super Unit> continuation) {
        Object objM7067h = C1934q0.m7067h(interfaceC45853e0, new C2528q(interfaceC0016l, this, null), new C2529r(function0, this, function02), continuation);
        return objM7067h == C23268a.m68194g() ? objM7067h : Unit.f159932a;
    }

    /* renamed from: O */
    public final Object m9679O(@NotNull InterfaceC45853e0 interfaceC45853e0, @NotNull Continuation<? super Unit> continuation) {
        Object objMo6756F0 = interfaceC45853e0.mo6756F0(new C2530s(null), continuation);
        return objMo6756F0 == C23268a.m68194g() ? objMo6756F0 : Unit.f159932a;
    }

    /* renamed from: P */
    public final void m9680P() {
        m9697g0();
        this.textToolbar = null;
        this.clipboardManager = null;
        this.hapticFeedBack = null;
    }

    /* renamed from: Q */
    public final C21063i m9681Q() {
        float fM61897n;
        C21063i c21063iM257694e;
        C21063i c21063iM257694e2;
        C5808d c5808dM9143l = this.textFieldState.m9143l();
        if (C81433t0.m257761h(c5808dM9143l.getSelection())) {
            C21063i c21063iM9684T = m9684T();
            InterfaceC3348w interfaceC3348wM9695e0 = m9695e0();
            return C21064j.m61944b(interfaceC3348wM9695e0 != null ? interfaceC3348wM9695e0.mo14056l0(c21063iM9684T.m61935t()) : C21061g.INSTANCE.m61908c(), c21063iM9684T.m61932q());
        }
        InterfaceC3348w interfaceC3348wM9695e02 = m9695e0();
        long jMo14056l0 = interfaceC3348wM9695e02 != null ? interfaceC3348wM9695e02.mo14056l0(m9689Y(true)) : C21061g.INSTANCE.m61908c();
        InterfaceC3348w interfaceC3348wM9695e03 = m9695e0();
        long jMo14056l02 = interfaceC3348wM9695e03 != null ? interfaceC3348wM9695e03.mo14056l0(m9689Y(false)) : C21061g.INSTANCE.m61908c();
        InterfaceC3348w interfaceC3348wM9695e04 = m9695e0();
        float fM61897n2 = 0.0f;
        if (interfaceC3348wM9695e04 != null) {
            TextLayoutResult textLayoutResultM9114f = this.textLayoutState.m9114f();
            fM61897n = C21061g.m61897n(interfaceC3348wM9695e04.mo14056l0(C21062h.m61909a(0.0f, (textLayoutResultM9114f == null || (c21063iM257694e2 = textLayoutResultM9114f.m257694e(C81433t0.m257767n(c5808dM9143l.getSelection()))) == null) ? 0.0f : c21063iM257694e2.m61933r())));
        } else {
            fM61897n = 0.0f;
        }
        InterfaceC3348w interfaceC3348wM9695e05 = m9695e0();
        if (interfaceC3348wM9695e05 != null) {
            TextLayoutResult textLayoutResultM9114f2 = this.textLayoutState.m9114f();
            fM61897n2 = C21061g.m61897n(interfaceC3348wM9695e05.mo14056l0(C21062h.m61909a(0.0f, (textLayoutResultM9114f2 == null || (c21063iM257694e = textLayoutResultM9114f2.m257694e(C81433t0.m257762i(c5808dM9143l.getSelection()))) == null) ? 0.0f : c21063iM257694e.m61933r())));
        }
        return new C21063i(Math.min(C21061g.m61896m(jMo14056l0), C21061g.m61896m(jMo14056l02)), Math.min(fM61897n, fM61897n2), Math.max(C21061g.m61896m(jMo14056l0), C21061g.m61896m(jMo14056l02)), Math.max(C21061g.m61897n(jMo14056l0), C21061g.m61897n(jMo14056l02)));
    }

    /* renamed from: R */
    public final long m9682R() {
        InterfaceC3348w interfaceC3348wM9695e0 = m9695e0();
        return interfaceC3348wM9695e0 != null ? C3350x.m14162g(interfaceC3348wM9695e0) : C21061g.INSTANCE.m61907b();
    }

    @NotNull
    /* renamed from: S */
    public final TextFieldHandleState m9683S(boolean includePosition) {
        C5808d c5808dM9143l = this.textFieldState.m9143l();
        boolean zM9692b0 = m9692b0();
        boolean z14 = m9685U() == EnumC2507a.None;
        EnumC2569k enumC2569kM9686V = m9686V();
        if (zM9692b0 && z14 && C81433t0.m257761h(c5808dM9143l.getSelection()) && c5808dM9143l.m26276h() && c5808dM9143l.length() > 0 && (enumC2569kM9686V == EnumC2569k.Cursor || m9698h0())) {
            return new TextFieldHandleState(true, includePosition ? m9684T().m61925j() : C21061g.INSTANCE.m61907b(), EnumC33518i.Ltr, false, null);
        }
        return TextFieldHandleState.INSTANCE.m9623a();
    }

    @NotNull
    /* renamed from: T */
    public final C21063i m9684T() {
        TextLayoutResult textLayoutResultM9114f = this.textLayoutState.m9114f();
        if (textLayoutResultM9114f == null) {
            return C21063i.INSTANCE.m61942a();
        }
        C5808d c5808dM9143l = this.textFieldState.m9143l();
        if (!C81433t0.m257761h(c5808dM9143l.getSelection())) {
            return C21063i.INSTANCE.m61942a();
        }
        C21063i c21063iM257694e = textLayoutResultM9114f.m257694e(C81433t0.m257767n(c5808dM9143l.getSelection()));
        float fMo6765w1 = this.density.mo6765w1(C2567j0.m9794b());
        float fM61930o = textLayoutResultM9114f.getLayoutInput().getLayoutDirection() == EnumC42771t.Ltr ? c21063iM257694e.m61930o() + (fMo6765w1 / 2) : c21063iM257694e.m61931p() - (fMo6765w1 / 2);
        float f14 = fMo6765w1 / 2;
        float fM123968f = C41123b.m123968f(C41123b.m123973k(fM61930o, C42769r.m134846g(textLayoutResultM9114f.getSize()) - f14), f14);
        return new C21063i(fM123968f - f14, c21063iM257694e.m61933r(), fM123968f + f14, c21063iM257694e.m61924i());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: U */
    public final EnumC2507a m9685U() {
        return (EnumC2507a) this.directDragGestureInitiator.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: V */
    public final EnumC2569k m9686V() {
        return (EnumC2569k) this.draggingHandle.getValue();
    }

    /* renamed from: W */
    public final boolean m9687W() {
        return this.enabled && !this.readOnly;
    }

    /* renamed from: X */
    public final long m9688X() {
        return C21062h.m61912d(m9690Z()) ? C21061g.INSTANCE.m61907b() : C21062h.m61912d(m9693c0()) ? C2476m3.m9554b(this.textLayoutState, m9690Z()) : C21061g.m61901r(m9690Z(), C21061g.m61900q(m9693c0(), m9682R()));
    }

    /* renamed from: Y */
    public final long m9689Y(boolean isStartHandle) {
        TextLayoutResult textLayoutResultM9114f = this.textLayoutState.m9114f();
        if (textLayoutResultM9114f == null) {
            return C21061g.INSTANCE.m61908c();
        }
        long selection = this.textFieldState.m9143l().getSelection();
        return C2635v0.m10330b(textLayoutResultM9114f, isStartHandle ? C81433t0.m257767n(selection) : C81433t0.m257762i(selection), isStartHandle, C81433t0.m257766m(selection));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: Z */
    public final long m9690Z() {
        return ((C21061g) this.rawHandleDragPosition.getValue()).getPackedValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: a0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState m9691a0(boolean r14, boolean r15) {
        /*
            r13 = this;
            if (r14 == 0) goto L5
            androidx.compose.foundation.text.k r0 = androidx.compose.foundation.text.EnumC2569k.SelectionStart
            goto L7
        L5:
            androidx.compose.foundation.text.k r0 = androidx.compose.foundation.text.EnumC2569k.SelectionEnd
        L7:
            androidx.compose.foundation.text.input.internal.TextLayoutState r1 = r13.textLayoutState
            x1.o0 r1 = r1.m9114f()
            if (r1 != 0) goto L16
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState$a r13 = androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState.INSTANCE
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r13 = r13.m9623a()
            return r13
        L16:
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r2 = r13.textFieldState
            b0.d r2 = r2.m9143l()
            long r2 = r2.getSelection()
            boolean r4 = p724x1.C81433t0.m257761h(r2)
            if (r4 == 0) goto L2d
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState$a r13 = androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState.INSTANCE
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r13 = r13.m9623a()
            return r13
        L2d:
            long r4 = r13.m9689Y(r14)
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$a r6 = r13.m9685U()
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$a r7 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.EnumC2507a.None
            r8 = 1
            r9 = 0
            if (r6 != r7) goto L57
            androidx.compose.foundation.text.k r6 = r13.m9686V()
            if (r6 == r0) goto L55
            androidx.compose.ui.layout.w r0 = r13.m9695e0()
            if (r0 == 0) goto L52
            d1.i r0 = androidx.compose.foundation.text.selection.C2609i0.m10135i(r0)
            if (r0 == 0) goto L52
            boolean r0 = androidx.compose.foundation.text.selection.C2609i0.m10130d(r0, r4)
            goto L53
        L52:
            r0 = r9
        L53:
            if (r0 == 0) goto L57
        L55:
            r0 = r8
            goto L58
        L57:
            r0 = r9
        L58:
            if (r0 != 0) goto L61
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState$a r13 = androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState.INSTANCE
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r13 = r13.m9623a()
            return r13
        L61:
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r13.textFieldState
            b0.d r0 = r0.m9143l()
            boolean r0 = r0.m26276h()
            if (r0 != 0) goto L74
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState$a r13 = androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState.INSTANCE
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r13 = r13.m9623a()
            return r13
        L74:
            if (r14 == 0) goto L7b
            int r14 = p724x1.C81433t0.m257767n(r2)
            goto L84
        L7b:
            int r14 = p724x1.C81433t0.m257762i(r2)
            int r14 = r14 - r8
            int r14 = java.lang.Math.max(r14, r9)
        L84:
            i2.i r10 = r1.m257692c(r14)
            boolean r11 = p724x1.C81433t0.m257766m(r2)
            if (r15 == 0) goto La0
            androidx.compose.ui.layout.w r13 = r13.m9695e0()
            if (r13 == 0) goto L9e
            d1.i r13 = androidx.compose.foundation.text.selection.C2609i0.m10135i(r13)
            if (r13 == 0) goto L9e
            long r4 = androidx.compose.foundation.text.input.internal.C2476m3.m9553a(r4, r13)
        L9e:
            r8 = r4
            goto La7
        La0:
            d1.g$a r13 = p165d1.C21061g.INSTANCE
            long r4 = r13.m61907b()
            goto L9e
        La7:
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r6 = new androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState
            r7 = 1
            r12 = 0
            r6.<init>(r7, r8, r10, r11, r12)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.m9691a0(boolean, boolean):androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b0 */
    public final boolean m9692b0() {
        return ((Boolean) this.showCursorHandle.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c0 */
    public final long m9693c0() {
        return ((C21061g) this.startTextLayoutPositionInWindow.getValue()).getPackedValue();
    }

    /* renamed from: d0 */
    public final long m9694d0(int rawStartOffset, int rawEndOffset, C81433t0 previousSelection, boolean isStartHandle, InterfaceC2636w adjustment) {
        TextLayoutResult textLayoutResultM9114f = this.textLayoutState.m9114f();
        if (textLayoutResultM9114f == null) {
            return C81433t0.INSTANCE.m257772a();
        }
        if (previousSelection == null && Intrinsics.m123810e(adjustment, InterfaceC2636w.INSTANCE.m10341k())) {
            return C81435u0.m257778b(rawStartOffset, rawEndOffset);
        }
        InterfaceC2599d0 interfaceC2599d0M10016c = C2603f0.m10016c(textLayoutResultM9114f, rawStartOffset, rawEndOffset, this.previousRawDragOffset, previousSelection != null ? previousSelection.getPackedValue() : C81433t0.INSTANCE.m257772a(), previousSelection == null, isStartHandle);
        if (previousSelection != null && !interfaceC2599d0M10016c.mo9995e(this.previousSelectionLayout)) {
            return previousSelection.getPackedValue();
        }
        long jM10233g = adjustment.mo10307a(interfaceC2599d0M10016c).m10233g();
        this.previousSelectionLayout = interfaceC2599d0M10016c;
        this.previousRawDragOffset = isStartHandle ? rawStartOffset : rawEndOffset;
        return jM10233g;
    }

    /* renamed from: e0 */
    public final InterfaceC3348w m9695e0() {
        InterfaceC3348w interfaceC3348wM9117j = this.textLayoutState.m9117j();
        if (interfaceC3348wM9117j == null || !interfaceC3348wM9117j.isAttached()) {
            return null;
        }
        return interfaceC3348wM9117j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f0 */
    public final TextToolbarState m9696f0() {
        return (TextToolbarState) this.textToolbarState.getValue();
    }

    /* renamed from: g0 */
    public final void m9697g0() {
        InterfaceC3528s2 interfaceC3528s2;
        InterfaceC3528s2 interfaceC3528s22 = this.textToolbar;
        if ((interfaceC3528s22 != null ? interfaceC3528s22.getStatus() : null) != EnumC3536u2.Shown || (interfaceC3528s2 = this.textToolbar) == null) {
            return;
        }
        interfaceC3528s2.mo15125b();
    }

    /* renamed from: h0 */
    public final boolean m9698h0() {
        C21063i c21063iM10135i;
        AbstractC84454k.Companion companion = AbstractC84454k.INSTANCE;
        AbstractC84454k abstractC84454kM265768d = companion.m265768d();
        Function1<Object, Unit> function1Mo265717h = abstractC84454kM265768d != null ? abstractC84454kM265768d.mo265717h() : null;
        AbstractC84454k abstractC84454kM265770f = companion.m265770f(abstractC84454kM265768d);
        try {
            long jM61925j = m9684T().m61925j();
            companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
            InterfaceC3348w interfaceC3348wM9695e0 = m9695e0();
            if (interfaceC3348wM9695e0 == null || (c21063iM10135i = C2609i0.m10135i(interfaceC3348wM9695e0)) == null) {
                return false;
            }
            return C2609i0.m10130d(c21063iM10135i, jM61925j);
        } catch (Throwable th4) {
            companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
            throw th4;
        }
    }

    /* renamed from: i0, reason: from getter */
    public final boolean getIsFocused() {
        return this.isFocused;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j0 */
    public final boolean m9700j0() {
        return ((Boolean) this.isInTouchMode.getValue()).booleanValue();
    }

    /* renamed from: k0 */
    public final void m9701k0() {
        m9661A0(m9682R());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: l0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m9702l0(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.C2531t
            if (r0 == 0) goto L13
            r0 = r6
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$t r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.C2531t) r0
            int r1 = r0.f13023g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f13023g = r1
            goto L18
        L13:
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$t r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$t
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f13021e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f13023g
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 != r4) goto L30
            java.lang.Object r5 = r0.f13020d
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r5 = (androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState) r5
            kotlin.ResultKt.m122984b(r6)     // Catch: java.lang.Throwable -> L2e
            goto L4c
        L2e:
            r6 = move-exception
            goto L5d
        L30:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L38:
            kotlin.ResultKt.m122984b(r6)
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$u r6 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$u     // Catch: java.lang.Throwable -> L2e
            r2 = 0
            r6.<init>(r2)     // Catch: java.lang.Throwable -> L2e
            r0.f13020d = r5     // Catch: java.lang.Throwable -> L2e
            r0.f13023g = r4     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r6 = xv3.C84107p0.m264718e(r6, r0)     // Catch: java.lang.Throwable -> L2e
            if (r6 != r1) goto L4c
            return r1
        L4c:
            r5.m9717z0(r3)
            androidx.compose.foundation.text.input.internal.selection.TextToolbarState r6 = r5.m9696f0()
            androidx.compose.foundation.text.input.internal.selection.TextToolbarState r0 = androidx.compose.foundation.text.input.internal.selection.TextToolbarState.None
            if (r6 == r0) goto L5a
            r5.m9697g0()
        L5a:
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        L5d:
            r5.m9717z0(r3)
            androidx.compose.foundation.text.input.internal.selection.TextToolbarState r0 = r5.m9696f0()
            androidx.compose.foundation.text.input.internal.selection.TextToolbarState r1 = androidx.compose.foundation.text.input.internal.selection.TextToolbarState.None
            if (r0 == r1) goto L6b
            r5.m9697g0()
        L6b:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.m9702l0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: m0 */
    public final Object m9703m0(Continuation<? super Unit> continuation) {
        Object objCollect = C5608k.m25710w(C5608k.m25708u(C53493s2.m167632s(new C2533v()), C2534w.f13032d), 1).collect(new C2535x(), continuation);
        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
    }

    /* renamed from: n0 */
    public final Object m9704n0(Continuation<? super Unit> continuation) {
        Object objCollect = C53493s2.m167632s(new C2536y()).collect(new C2537z(), continuation);
        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
    }

    /* renamed from: o0 */
    public final void m9705o0() {
        AbstractC81220c abstractC81220cInvoke;
        C3550y0 c3550y0Mo14887a;
        C3550y0 clipEntry;
        String strM246991b;
        Function0<? extends AbstractC81220c> function0 = this.receiveContentConfiguration;
        if (function0 == null || (abstractC81220cInvoke = function0.invoke()) == null) {
            m9706p0();
            return;
        }
        InterfaceC3438a1 interfaceC3438a1 = this.clipboardManager;
        if (interfaceC3438a1 == null || (c3550y0Mo14887a = interfaceC3438a1.mo14887a()) == null) {
            m9706p0();
            return;
        }
        C78645f c78645fMo106038a = abstractC81220cInvoke.getReceiveContentListener().mo106038a(new C78645f(c3550y0Mo14887a, c3550y0Mo14887a.m15371b(), C78645f.a.INSTANCE.m246987a(), null, 8, null));
        if (c78645fMo106038a == null || (clipEntry = c78645fMo106038a.getClipEntry()) == null || (strM246991b = C78646g.m246991b(clipEntry)) == null) {
            return;
        }
        TransformedTextFieldState.m9131u(this.textFieldState, strM246991b, false, EnumC21028c.NeverMerge, 2, null);
    }

    /* renamed from: p0 */
    public final void m9706p0() {
        C81400d text;
        String str;
        InterfaceC3438a1 interfaceC3438a1 = this.clipboardManager;
        if (interfaceC3438a1 == null || (text = interfaceC3438a1.getText()) == null || (str = text.getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String()) == null) {
            return;
        }
        TransformedTextFieldState.m9131u(this.textFieldState, str, false, EnumC21028c.NeverMerge, 2, null);
    }

    /* renamed from: q0 */
    public final boolean m9707q0(long offset) {
        int iM257712x;
        int iM257767n;
        TextLayoutResult textLayoutResultM9114f = this.textLayoutState.m9114f();
        if (textLayoutResultM9114f == null || (iM257712x = textLayoutResultM9114f.m257712x(offset)) == -1) {
            return false;
        }
        TransformedTextFieldState transformedTextFieldState = this.textFieldState;
        long jM9145n = transformedTextFieldState.m9145n(iM257712x);
        long jM9147p = transformedTextFieldState.m9147p(jM9145n);
        int i14 = C2513d.f12933a[((C81433t0.m257761h(jM9145n) && C81433t0.m257761h(jM9147p)) ? EnumC2445g2.Untransformed : (C81433t0.m257761h(jM9145n) || C81433t0.m257761h(jM9147p)) ? (!C81433t0.m257761h(jM9145n) || C81433t0.m257761h(jM9147p)) ? EnumC2445g2.Deletion : EnumC2445g2.Insertion : EnumC2445g2.Replacement).ordinal()];
        SelectionWedgeAffinity selectionWedgeAffinity = null;
        if (i14 == 1 || i14 == 2) {
            iM257767n = C81433t0.m257767n(jM9145n);
        } else if (i14 == 3) {
            selectionWedgeAffinity = C2502s2.m9616b(offset, textLayoutResultM9114f.m257694e(C81433t0.m257767n(jM9147p)), textLayoutResultM9114f.m257694e(C81433t0.m257762i(jM9147p))) < 0 ? new SelectionWedgeAffinity(EnumC2486o3.Start) : new SelectionWedgeAffinity(EnumC2486o3.End);
            iM257767n = C81433t0.m257767n(jM9145n);
        } else {
            if (i14 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            iM257767n = C2502s2.m9616b(offset, textLayoutResultM9114f.m257694e(C81433t0.m257767n(jM9147p)), textLayoutResultM9114f.m257694e(C81433t0.m257762i(jM9147p))) < 0 ? C81433t0.m257767n(jM9145n) : C81433t0.m257762i(jM9145n);
        }
        long jM257777a = C81435u0.m257777a(iM257767n);
        if (C81433t0.m257760g(jM257777a, this.textFieldState.m9142k().getSelection()) && (selectionWedgeAffinity == null || Intrinsics.m123810e(selectionWedgeAffinity, this.textFieldState.m9141j()))) {
            return false;
        }
        this.textFieldState.m9155z(jM257777a);
        if (selectionWedgeAffinity != null) {
            this.textFieldState.m9133A(selectionWedgeAffinity);
        }
        return true;
    }

    /* renamed from: r0 */
    public final void m9708r0() {
        this.textFieldState.m9153x();
    }

    /* renamed from: s0 */
    public final Object m9709s0(@NotNull InterfaceC45853e0 interfaceC45853e0, boolean z14, @NotNull Continuation<? super Unit> continuation) {
        Object objM264718e = C84107p0.m264718e(new C2508a0(interfaceC45853e0, z14, null), continuation);
        return objM264718e == C23268a.m68194g() ? objM264718e : Unit.f159932a;
    }

    /* renamed from: t0 */
    public final void m9710t0(@NotNull EnumC2507a enumC2507a) {
        this.directDragGestureInitiator.setValue(enumC2507a);
    }

    /* renamed from: u0 */
    public final void m9711u0(EnumC2569k enumC2569k) {
        this.draggingHandle.setValue(enumC2569k);
    }

    /* renamed from: v0 */
    public final void m9712v0(boolean z14) {
        this.isFocused = z14;
    }

    /* renamed from: w0 */
    public final void m9713w0(boolean z14) {
        this.isInTouchMode.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: x0 */
    public final void m9714x0(long j14) {
        this.rawHandleDragPosition.setValue(C21061g.m61887d(j14));
    }

    /* renamed from: y0 */
    public final void m9715y0(Function0<? extends AbstractC81220c> function0) {
        this.receiveContentConfiguration = function0;
    }

    /* renamed from: z */
    public final boolean m9716z() {
        return (C81433t0.m257761h(this.textFieldState.m9143l().getSelection()) || this.isPassword) ? false : true;
    }

    /* renamed from: z0 */
    public final void m9717z0(boolean z14) {
        this.showCursorHandle.setValue(Boolean.valueOf(z14));
    }

    /* compiled from: TextFieldSelectionState.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\nJ\u001a\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\nJ\u000f\u0010\u0013\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0013\u0010\fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016R\u001c\u0010\u0019\u001a\u00020\u00078\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018R\u001c\u0010\u001a\u001a\u00020\u00078\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001c\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001e"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState$c;", "Landroidx/compose/foundation/text/i0;", "Lkotlin/Function0;", "", "requestFocus", "<init>", "(Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Lkotlin/jvm/functions/Function0;)V", "Ld1/g;", "point", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V", "d", "()V", "onStop", "onCancel", "startPoint", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "delta", "b", "e", "Lkotlin/jvm/functions/Function0;", "", "I", "dragBeginOffsetInText", "J", "dragBeginPosition", "dragTotalDistance", "Landroidx/compose/foundation/text/k;", "Landroidx/compose/foundation/text/k;", "actingHandle", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$c */
    public final class C2511c implements InterfaceC2395i0 {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Function0<Unit> requestFocus;

        /* renamed from: b, reason: from kotlin metadata */
        public int dragBeginOffsetInText = -1;

        /* renamed from: c, reason: from kotlin metadata */
        public long dragBeginPosition;

        /* renamed from: d, reason: from kotlin metadata */
        public long dragTotalDistance;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public EnumC2569k actingHandle;

        /* compiled from: TextFieldSelectionState.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$c$a */
        public static final class a extends Lambda implements Function0<String> {

            /* renamed from: d */
            public final /* synthetic */ long f12927d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j14) {
                super(0);
                this.f12927d = j14;
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "Touch.onDrag at " + ((Object) C21061g.m61903t(this.f12927d));
            }
        }

        /* compiled from: TextFieldSelectionState.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$c$b */
        public static final class b extends Lambda implements Function0<String> {

            /* renamed from: d */
            public static final b f12928d = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "Touch.onDragStop";
            }
        }

        /* compiled from: TextFieldSelectionState.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$c$c */
        public static final class c extends Lambda implements Function0<String> {

            /* renamed from: d */
            public final /* synthetic */ long f12929d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(long j14) {
                super(0);
                this.f12929d = j14;
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "Touch.onDragStart after longPress at " + ((Object) C21061g.m61903t(this.f12929d));
            }
        }

        public C2511c(@NotNull Function0<Unit> function0) {
            this.requestFocus = function0;
            C21061g.Companion companion = C21061g.INSTANCE;
            this.dragBeginPosition = companion.m61907b();
            this.dragTotalDistance = companion.m61908c();
            this.actingHandle = EnumC2569k.SelectionEnd;
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        /* renamed from: b */
        public void mo9035b(long delta) {
            int iIntValue;
            int iM9116h;
            InterfaceC2636w interfaceC2636wM10345o;
            if (!TextFieldSelectionState.this.enabled || TextFieldSelectionState.this.textFieldState.m9143l().length() == 0) {
                return;
            }
            long jM61901r = C21061g.m61901r(this.dragTotalDistance, delta);
            this.dragTotalDistance = jM61901r;
            long jM61901r2 = C21061g.m61901r(this.dragBeginPosition, jM61901r);
            C7294e.m30763c(new a(jM61901r2));
            if (this.dragBeginOffsetInText >= 0 || TextFieldSelectionState.this.textLayoutState.m9118k(jM61901r2)) {
                Integer numValueOf = Integer.valueOf(this.dragBeginOffsetInText);
                if (numValueOf.intValue() < 0) {
                    numValueOf = null;
                }
                iIntValue = numValueOf != null ? numValueOf.intValue() : TextFieldSelectionState.this.textLayoutState.m9116h(this.dragBeginPosition, false);
                iM9116h = TextFieldSelectionState.this.textLayoutState.m9116h(jM61901r2, false);
                if (this.dragBeginOffsetInText < 0 && iIntValue == iM9116h) {
                    return;
                }
                interfaceC2636wM10345o = InterfaceC2636w.INSTANCE.m10345o();
                TextFieldSelectionState.this.m9675I0(TextToolbarState.Selection);
            } else {
                iIntValue = TextLayoutState.m9109i(TextFieldSelectionState.this.textLayoutState, this.dragBeginPosition, false, 2, null);
                iM9116h = TextLayoutState.m9109i(TextFieldSelectionState.this.textLayoutState, jM61901r2, false, 2, null);
                interfaceC2636wM10345o = iIntValue == iM9116h ? InterfaceC2636w.INSTANCE.m10343m() : InterfaceC2636w.INSTANCE.m10345o();
            }
            int i14 = iIntValue;
            int i15 = iM9116h;
            InterfaceC2636w interfaceC2636w = interfaceC2636wM10345o;
            long selection = TextFieldSelectionState.this.textFieldState.m9143l().getSelection();
            TextFieldSelectionState textFieldSelectionState = TextFieldSelectionState.this;
            long jM9632H0 = TextFieldSelectionState.m9632H0(textFieldSelectionState, textFieldSelectionState.textFieldState.m9143l(), i14, i15, false, interfaceC2636w, false, false, 64, null);
            if (this.dragBeginOffsetInText == -1 && !C81433t0.m257761h(jM9632H0)) {
                this.dragBeginOffsetInText = C81433t0.m257767n(jM9632H0);
            }
            if (C81433t0.m257766m(jM9632H0)) {
                jM9632H0 = C7294e.m30764d(jM9632H0);
            }
            if (!C81433t0.m257760g(jM9632H0, selection)) {
                EnumC2569k enumC2569k = (C81433t0.m257767n(jM9632H0) == C81433t0.m257767n(selection) || C81433t0.m257762i(jM9632H0) != C81433t0.m257762i(selection)) ? ((C81433t0.m257767n(jM9632H0) != C81433t0.m257767n(selection) || C81433t0.m257762i(jM9632H0) == C81433t0.m257762i(selection)) && ((float) (C81433t0.m257767n(jM9632H0) + C81433t0.m257762i(jM9632H0))) / 2.0f <= ((float) (C81433t0.m257767n(selection) + C81433t0.m257762i(selection))) / 2.0f) ? EnumC2569k.SelectionStart : EnumC2569k.SelectionEnd : EnumC2569k.SelectionStart;
                this.actingHandle = enumC2569k;
            }
            if (C81433t0.m257761h(selection) || !C81433t0.m257761h(jM9632H0)) {
                TextFieldSelectionState.this.textFieldState.m9154y(jM9632H0);
            }
            TextFieldSelectionState.this.m9670F0(this.actingHandle, jM61901r2);
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        /* renamed from: c */
        public void mo9036c(long startPoint) {
            if (TextFieldSelectionState.this.enabled) {
                C7294e.m30763c(new c(startPoint));
                TextFieldSelectionState.this.m9670F0(this.actingHandle, startPoint);
                TextFieldSelectionState.this.m9717z0(false);
                TextFieldSelectionState.this.m9710t0(EnumC2507a.Touch);
                this.dragBeginPosition = startPoint;
                this.dragTotalDistance = C21061g.INSTANCE.m61908c();
                TextFieldSelectionState.this.previousRawDragOffset = -1;
                if (TextFieldSelectionState.this.textLayoutState.m9118k(startPoint)) {
                    if (TextFieldSelectionState.this.textFieldState.m9143l().length() == 0) {
                        return;
                    }
                    int iM9109i = TextLayoutState.m9109i(TextFieldSelectionState.this.textLayoutState, startPoint, false, 2, null);
                    long jM9632H0 = TextFieldSelectionState.m9632H0(TextFieldSelectionState.this, new C5808d(TextFieldSelectionState.this.textFieldState.m9143l(), C81433t0.INSTANCE.m257772a(), null, null, 12, null), iM9109i, iM9109i, false, InterfaceC2636w.INSTANCE.m10345o(), false, false, 96, null);
                    TextFieldSelectionState.this.textFieldState.m9154y(jM9632H0);
                    TextFieldSelectionState.this.m9675I0(TextToolbarState.Selection);
                    this.dragBeginOffsetInText = C81433t0.m257767n(jM9632H0);
                    return;
                }
                int iM9109i2 = TextLayoutState.m9109i(TextFieldSelectionState.this.textLayoutState, startPoint, false, 2, null);
                InterfaceC38595a interfaceC38595a = TextFieldSelectionState.this.hapticFeedBack;
                if (interfaceC38595a != null) {
                    interfaceC38595a.mo115458a(C38596b.INSTANCE.m115462b());
                }
                TextFieldSelectionState.this.textFieldState.m9148q(iM9109i2);
                TextFieldSelectionState.this.m9717z0(true);
                TextFieldSelectionState.this.m9675I0(TextToolbarState.Cursor);
            }
        }

        /* renamed from: e */
        public final void m9726e() {
            if (C21062h.m61911c(this.dragBeginPosition)) {
                C7294e.m30763c(b.f12928d);
                TextFieldSelectionState.this.m9666D();
                this.dragBeginOffsetInText = -1;
                C21061g.Companion companion = C21061g.INSTANCE;
                this.dragBeginPosition = companion.m61907b();
                this.dragTotalDistance = companion.m61908c();
                TextFieldSelectionState.this.previousRawDragOffset = -1;
                TextFieldSelectionState.this.m9710t0(EnumC2507a.None);
                this.requestFocus.invoke();
            }
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        public void onCancel() {
            m9726e();
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        public void onStop() {
            m9726e();
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        /* renamed from: d */
        public void mo9037d() {
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        /* renamed from: a */
        public void mo9034a(long point) {
        }
    }
}
