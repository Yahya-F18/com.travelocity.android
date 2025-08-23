package androidx.compose.foundation.text.input.internal;

import android.os.CancellationSignal;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import androidx.compose.foundation.text.C2649x0;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.foundation.text.selection.C2625q0;
import androidx.compose.p019ui.graphics.C3217r1;
import androidx.compose.p019ui.platform.InterfaceC3450c3;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import p031b0.C5812h;
import p164d0.EnumC21028c;
import p166d2.CommitTextCommand;
import p166d2.DeleteSurroundingTextCommand;
import p166d2.InterfaceC21155i;
import p166d2.SetSelectionCommand;
import p724x1.C81400d;
import p724x1.C81409h0;
import p724x1.C81433t0;
import p724x1.C81435u0;
import p724x1.InterfaceC81417l0;
import p724x1.TextLayoutInput;
import p724x1.TextLayoutResult;

/* compiled from: HandwritingGesture.android.kt */
@Metadata(m122959d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\r\u001a\u00020\f*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0010\u001a\u00020\t*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0012\u001a\u00020\f*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0015\u001a\u00020\t*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0017\u001a\u00020\f*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001a\u001a\u00020\t*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001c\u001a\u00020\f*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010!\u001a\u00020\t*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u001e2\u0006\u0010\b\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0003¢\u0006\u0004\b!\u0010\"J-\u0010$\u001a\u00020\t*\u00020\u00042\u0006\u0010\u0006\u001a\u00020#2\u0006\u0010\b\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0003¢\u0006\u0004\b$\u0010%J-\u0010'\u001a\u00020\t*\u00020\u00042\u0006\u0010\u0006\u001a\u00020&2\u0006\u0010\b\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0003¢\u0006\u0004\b'\u0010(J&\u0010-\u001a\u00020\f*\u00020\u00042\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0003ø\u0001\u0000¢\u0006\u0004\b-\u0010.J\u001b\u00100\u001a\u00020\t*\u00020\u00042\u0006\u0010\u0006\u001a\u00020/H\u0003¢\u0006\u0004\b0\u00101J&\u00105\u001a\u00020\f*\u00020\u00042\u0006\u00102\u001a\u00020)2\u0006\u00104\u001a\u000203H\u0002ø\u0001\u0000¢\u0006\u0004\b5\u00106J9\u0010=\u001a\u00020\t*\u0002072\u0006\u0010\u0006\u001a\u00020\u00052\b\u00109\u001a\u0004\u0018\u0001082\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\f0:H\u0003¢\u0006\u0004\b=\u0010>J%\u0010@\u001a\u00020\f*\u0002072\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010?\u001a\u0004\u0018\u000108H\u0003¢\u0006\u0004\b@\u0010AJ7\u0010D\u001a\u00020\t*\u0002072\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010C\u001a\u00020B2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\f0:H\u0003¢\u0006\u0004\bD\u0010EJ%\u0010F\u001a\u00020\f*\u0002072\u0006\u0010\u0006\u001a\u00020\u000f2\b\u0010?\u001a\u0004\u0018\u000108H\u0003¢\u0006\u0004\bF\u0010GJ9\u0010H\u001a\u00020\t*\u0002072\u0006\u0010\u0006\u001a\u00020\u00142\b\u00109\u001a\u0004\u0018\u0001082\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\f0:H\u0003¢\u0006\u0004\bH\u0010IJ%\u0010J\u001a\u00020\f*\u0002072\u0006\u0010\u0006\u001a\u00020\u00142\b\u0010?\u001a\u0004\u0018\u000108H\u0003¢\u0006\u0004\bJ\u0010KJ7\u0010L\u001a\u00020\t*\u0002072\u0006\u0010\u0006\u001a\u00020\u00192\u0006\u0010C\u001a\u00020B2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\f0:H\u0003¢\u0006\u0004\bL\u0010MJ%\u0010N\u001a\u00020\f*\u0002072\u0006\u0010\u0006\u001a\u00020\u00192\b\u0010?\u001a\u0004\u0018\u000108H\u0003¢\u0006\u0004\bN\u0010OJA\u0010P\u001a\u00020\t*\u0002072\u0006\u0010\u0006\u001a\u00020\u001e2\u0006\u0010C\u001a\u00020B2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\f0:H\u0003¢\u0006\u0004\bP\u0010QJ9\u0010R\u001a\u00020\t*\u0002072\u0006\u0010\u0006\u001a\u00020#2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\f0:H\u0003¢\u0006\u0004\bR\u0010SJA\u0010T\u001a\u00020\t*\u0002072\u0006\u0010\u0006\u001a\u00020&2\u0006\u0010C\u001a\u00020B2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\f0:H\u0003¢\u0006\u0004\bT\u0010UJ3\u0010X\u001a\u00020\f2\u0006\u0010V\u001a\u00020\t2\u0006\u0010C\u001a\u00020W2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\f0:H\u0003¢\u0006\u0004\bX\u0010YJ8\u0010Z\u001a\u00020\f2\u0006\u00102\u001a\u00020)2\b\u00109\u001a\u0004\u0018\u0001082\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\f0:H\u0003ø\u0001\u0000¢\u0006\u0004\bZ\u0010[J>\u0010\\\u001a\u00020\f2\u0006\u00102\u001a\u00020)2\u0006\u0010C\u001a\u00020B2\u0006\u0010,\u001a\u00020+2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\f0:H\u0003ø\u0001\u0000¢\u0006\u0004\b\\\u0010]J+\u0010^\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020/2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\f0:H\u0003¢\u0006\u0004\b^\u0010_J\u0019\u0010a\u001a\u00020`*\u00020\tH\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\ba\u0010bJ-\u0010d\u001a\u00020\t*\u00020\u00042\u0006\u0010c\u001a\u00020/2\u0006\u0010\b\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0001¢\u0006\u0004\bd\u0010eJ-\u0010i\u001a\u00020+*\u00020\u00042\u0006\u0010c\u001a\u00020f2\u0006\u0010\b\u001a\u00020\u00072\b\u0010h\u001a\u0004\u0018\u00010gH\u0001¢\u0006\u0004\bi\u0010jJC\u0010k\u001a\u00020\t*\u0002072\u0006\u0010\u0006\u001a\u00020/2\b\u0010?\u001a\u0004\u0018\u0001082\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\f0:H\u0001¢\u0006\u0004\bk\u0010lJ/\u0010m\u001a\u00020+*\u0002072\u0006\u0010\u0006\u001a\u00020f2\b\u0010?\u001a\u0004\u0018\u0001082\b\u0010h\u001a\u0004\u0018\u00010gH\u0001¢\u0006\u0004\bm\u0010n\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006o"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/e2;", "", "<init>", "()V", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "Landroid/view/inputmethod/SelectGesture;", "gesture", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "layoutState", "", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroid/view/inputmethod/SelectGesture;Landroidx/compose/foundation/text/input/internal/TextLayoutState;)I", "", "I", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroid/view/inputmethod/SelectGesture;Landroidx/compose/foundation/text/input/internal/TextLayoutState;)V", "Landroid/view/inputmethod/DeleteGesture;", "g", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroid/view/inputmethod/DeleteGesture;Landroidx/compose/foundation/text/input/internal/TextLayoutState;)I", "A", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroid/view/inputmethod/DeleteGesture;Landroidx/compose/foundation/text/input/internal/TextLayoutState;)V", "Landroid/view/inputmethod/SelectRangeGesture;", "x", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroid/view/inputmethod/SelectRangeGesture;Landroidx/compose/foundation/text/input/internal/TextLayoutState;)I", "K", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroid/view/inputmethod/SelectRangeGesture;Landroidx/compose/foundation/text/input/internal/TextLayoutState;)V", "Landroid/view/inputmethod/DeleteRangeGesture;", "i", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroid/view/inputmethod/DeleteRangeGesture;Landroidx/compose/foundation/text/input/internal/TextLayoutState;)I", "C", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroid/view/inputmethod/DeleteRangeGesture;Landroidx/compose/foundation/text/input/internal/TextLayoutState;)V", "Landroid/view/inputmethod/JoinOrSplitGesture;", "Landroidx/compose/ui/platform/c3;", "viewConfiguration", "r", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroid/view/inputmethod/JoinOrSplitGesture;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/ui/platform/c3;)I", "Landroid/view/inputmethod/InsertGesture;", "o", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroid/view/inputmethod/InsertGesture;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/ui/platform/c3;)I", "Landroid/view/inputmethod/RemoveSpaceGesture;", "t", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroid/view/inputmethod/RemoveSpaceGesture;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/ui/platform/c3;)I", "Lx1/t0;", "rangeInTransformedText", "", "adjustRange", "j", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;JZ)V", "Landroid/view/inputmethod/HandwritingGesture;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroid/view/inputmethod/HandwritingGesture;)I", "range", "Lb0/h;", "type", "e", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;JI)V", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "Landroidx/compose/foundation/text/selection/q0;", "textSelectionManager", "Lkotlin/Function1;", "Ld2/i;", "editCommandConsumer", "u", "(Landroidx/compose/foundation/text/LegacyTextFieldState;Landroid/view/inputmethod/SelectGesture;Landroidx/compose/foundation/text/selection/q0;Lkotlin/jvm/functions/Function1;)I", "textFieldSelectionManager", "H", "(Landroidx/compose/foundation/text/LegacyTextFieldState;Landroid/view/inputmethod/SelectGesture;Landroidx/compose/foundation/text/selection/q0;)V", "Lx1/d;", TextNodeElement.JSON_PROPERTY_TEXT, PhoneLaunchActivity.TAG, "(Landroidx/compose/foundation/text/LegacyTextFieldState;Landroid/view/inputmethod/DeleteGesture;Lx1/d;Lkotlin/jvm/functions/Function1;)I", "z", "(Landroidx/compose/foundation/text/LegacyTextFieldState;Landroid/view/inputmethod/DeleteGesture;Landroidx/compose/foundation/text/selection/q0;)V", "w", "(Landroidx/compose/foundation/text/LegacyTextFieldState;Landroid/view/inputmethod/SelectRangeGesture;Landroidx/compose/foundation/text/selection/q0;Lkotlin/jvm/functions/Function1;)I", "J", "(Landroidx/compose/foundation/text/LegacyTextFieldState;Landroid/view/inputmethod/SelectRangeGesture;Landroidx/compose/foundation/text/selection/q0;)V", "h", "(Landroidx/compose/foundation/text/LegacyTextFieldState;Landroid/view/inputmethod/DeleteRangeGesture;Lx1/d;Lkotlin/jvm/functions/Function1;)I", "B", "(Landroidx/compose/foundation/text/LegacyTextFieldState;Landroid/view/inputmethod/DeleteRangeGesture;Landroidx/compose/foundation/text/selection/q0;)V", "q", "(Landroidx/compose/foundation/text/LegacyTextFieldState;Landroid/view/inputmethod/JoinOrSplitGesture;Lx1/d;Landroidx/compose/ui/platform/c3;Lkotlin/jvm/functions/Function1;)I", "n", "(Landroidx/compose/foundation/text/LegacyTextFieldState;Landroid/view/inputmethod/InsertGesture;Landroidx/compose/ui/platform/c3;Lkotlin/jvm/functions/Function1;)I", "s", "(Landroidx/compose/foundation/text/LegacyTextFieldState;Landroid/view/inputmethod/RemoveSpaceGesture;Lx1/d;Landroidx/compose/ui/platform/c3;Lkotlin/jvm/functions/Function1;)I", "offset", "", "p", "(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V", "y", "(JLandroidx/compose/foundation/text/selection/q0;Lkotlin/jvm/functions/Function1;)V", "k", "(JLx1/d;ZLkotlin/jvm/functions/Function1;)V", "d", "(Landroid/view/inputmethod/HandwritingGesture;Lkotlin/jvm/functions/Function1;)I", "Lx1/h0;", "L", "(I)I", "handwritingGesture", "m", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroid/view/inputmethod/HandwritingGesture;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/ui/platform/c3;)I", "Landroid/view/inputmethod/PreviewableHandwritingGesture;", "Landroid/os/CancellationSignal;", "cancellationSignal", "E", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroid/view/inputmethod/PreviewableHandwritingGesture;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroid/os/CancellationSignal;)Z", "l", "(Landroidx/compose/foundation/text/LegacyTextFieldState;Landroid/view/inputmethod/HandwritingGesture;Landroidx/compose/foundation/text/selection/q0;Landroidx/compose/ui/platform/c3;Lkotlin/jvm/functions/Function1;)I", "D", "(Landroidx/compose/foundation/text/LegacyTextFieldState;Landroid/view/inputmethod/PreviewableHandwritingGesture;Landroidx/compose/foundation/text/selection/q0;Landroid/os/CancellationSignal;)Z", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.input.internal.e2 */
/* loaded from: classes.dex */
public final class C2435e2 {

    /* renamed from: a */
    @NotNull
    public static final C2435e2 f12614a = new C2435e2();

    /* compiled from: HandwritingGesture.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lkotlin/text/MatchResult;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/text/MatchResult;)Ljava/lang/CharSequence;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.e2$a */
    public static final class a extends Lambda implements Function1<MatchResult, CharSequence> {

        /* renamed from: d */
        public final /* synthetic */ Ref.IntRef f12615d;

        /* renamed from: e */
        public final /* synthetic */ Ref.IntRef f12616e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ref.IntRef intRef, Ref.IntRef intRef2) {
            super(1);
            this.f12615d = intRef;
            this.f12616e = intRef2;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(@NotNull MatchResult matchResult) {
            Ref.IntRef intRef = this.f12615d;
            if (intRef.f160326d == -1) {
                intRef.f160326d = matchResult.mo130234d().getFirst();
            }
            this.f12616e.f160326d = matchResult.mo130234d().getLast() + 1;
            return "";
        }
    }

    /* compiled from: HandwritingGesture.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lkotlin/text/MatchResult;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/text/MatchResult;)Ljava/lang/CharSequence;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.e2$b */
    public static final class b extends Lambda implements Function1<MatchResult, CharSequence> {

        /* renamed from: d */
        public final /* synthetic */ Ref.IntRef f12617d;

        /* renamed from: e */
        public final /* synthetic */ Ref.IntRef f12618e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref.IntRef intRef, Ref.IntRef intRef2) {
            super(1);
            this.f12617d = intRef;
            this.f12618e = intRef2;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(@NotNull MatchResult matchResult) {
            Ref.IntRef intRef = this.f12617d;
            if (intRef.f160326d == -1) {
                intRef.f160326d = matchResult.mo130234d().getFirst();
            }
            this.f12618e.f160326d = matchResult.mo130234d().getLast() + 1;
            return "";
        }
    }

    /* renamed from: A */
    private final void m9262A(TransformedTextFieldState transformedTextFieldState, DeleteGesture deleteGesture, TextLayoutState textLayoutState) {
        m9297e(transformedTextFieldState, C2440f2.m9335w(textLayoutState, C3217r1.m13556f(deleteGesture.getDeletionArea()), m9271L(deleteGesture.getGranularity()), InterfaceC81417l0.INSTANCE.m257666h()), C5812h.INSTANCE.m26293a());
    }

    /* renamed from: B */
    private final void m9263B(LegacyTextFieldState legacyTextFieldState, DeleteRangeGesture deleteRangeGesture, C2625q0 c2625q0) {
        if (c2625q0 != null) {
            c2625q0.m10278X(C2440f2.m9336x(legacyTextFieldState, C3217r1.m13556f(deleteRangeGesture.getDeletionStartArea()), C3217r1.m13556f(deleteRangeGesture.getDeletionEndArea()), m9271L(deleteRangeGesture.getGranularity()), InterfaceC81417l0.INSTANCE.m257666h()));
        }
    }

    /* renamed from: C */
    private final void m9264C(TransformedTextFieldState transformedTextFieldState, DeleteRangeGesture deleteRangeGesture, TextLayoutState textLayoutState) {
        m9297e(transformedTextFieldState, C2440f2.m9337y(textLayoutState, C3217r1.m13556f(deleteRangeGesture.getDeletionStartArea()), C3217r1.m13556f(deleteRangeGesture.getDeletionEndArea()), m9271L(deleteRangeGesture.getGranularity()), InterfaceC81417l0.INSTANCE.m257666h()), C5812h.INSTANCE.m26293a());
    }

    /* renamed from: F */
    public static final void m9265F(TransformedTextFieldState transformedTextFieldState) {
        TextFieldState textFieldState = transformedTextFieldState.textFieldState;
        TransformedTextFieldState.m9128b(transformedTextFieldState);
        EnumC21028c enumC21028c = EnumC21028c.MergeIfPossible;
        textFieldState.getMainBuffer().getChangeTracker().m9537e();
        textFieldState.getMainBuffer().m9442b();
        textFieldState.m9043e(null, true, enumC21028c);
    }

    /* renamed from: G */
    public static final void m9266G(C2625q0 c2625q0) {
        if (c2625q0 != null) {
            c2625q0.m10294n();
        }
    }

    /* renamed from: H */
    private final void m9267H(LegacyTextFieldState legacyTextFieldState, SelectGesture selectGesture, C2625q0 c2625q0) {
        if (c2625q0 != null) {
            c2625q0.m10287g0(C2440f2.m9334v(legacyTextFieldState, C3217r1.m13556f(selectGesture.getSelectionArea()), m9271L(selectGesture.getGranularity()), InterfaceC81417l0.INSTANCE.m257666h()));
        }
    }

    /* renamed from: I */
    private final void m9268I(TransformedTextFieldState transformedTextFieldState, SelectGesture selectGesture, TextLayoutState textLayoutState) {
        m9297e(transformedTextFieldState, C2440f2.m9335w(textLayoutState, C3217r1.m13556f(selectGesture.getSelectionArea()), m9271L(selectGesture.getGranularity()), InterfaceC81417l0.INSTANCE.m257666h()), C5812h.INSTANCE.m26294b());
    }

    /* renamed from: J */
    private final void m9269J(LegacyTextFieldState legacyTextFieldState, SelectRangeGesture selectRangeGesture, C2625q0 c2625q0) {
        if (c2625q0 != null) {
            c2625q0.m10287g0(C2440f2.m9336x(legacyTextFieldState, C3217r1.m13556f(selectRangeGesture.getSelectionStartArea()), C3217r1.m13556f(selectRangeGesture.getSelectionEndArea()), m9271L(selectRangeGesture.getGranularity()), InterfaceC81417l0.INSTANCE.m257666h()));
        }
    }

    /* renamed from: K */
    private final void m9270K(TransformedTextFieldState transformedTextFieldState, SelectRangeGesture selectRangeGesture, TextLayoutState textLayoutState) {
        m9297e(transformedTextFieldState, C2440f2.m9337y(textLayoutState, C3217r1.m13556f(selectRangeGesture.getSelectionStartArea()), C3217r1.m13556f(selectRangeGesture.getSelectionEndArea()), m9271L(selectRangeGesture.getGranularity()), InterfaceC81417l0.INSTANCE.m257666h()), C5812h.INSTANCE.m26294b());
    }

    /* renamed from: L */
    private final int m9271L(int i14) {
        return i14 != 1 ? i14 != 2 ? C81409h0.INSTANCE.m257609a() : C81409h0.INSTANCE.m257609a() : C81409h0.INSTANCE.m257610b();
    }

    /* renamed from: c */
    private final int m9274c(TransformedTextFieldState transformedTextFieldState, HandwritingGesture handwritingGesture) {
        TextFieldState textFieldState = transformedTextFieldState.textFieldState;
        TransformedTextFieldState.m9128b(transformedTextFieldState);
        EnumC21028c enumC21028c = EnumC21028c.MergeIfPossible;
        textFieldState.getMainBuffer().getChangeTracker().m9537e();
        textFieldState.getMainBuffer().m9442b();
        textFieldState.m9043e(null, true, enumC21028c);
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        TransformedTextFieldState.m9131u(transformedTextFieldState, fallbackText, true, null, 4, null);
        return 5;
    }

    /* renamed from: d */
    private final int m9275d(HandwritingGesture gesture, Function1<? super InterfaceC21155i, Unit> editCommandConsumer) {
        String fallbackText = gesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        editCommandConsumer.invoke(new CommitTextCommand(fallbackText, 1));
        return 5;
    }

    /* renamed from: f */
    private final int m9276f(LegacyTextFieldState legacyTextFieldState, DeleteGesture deleteGesture, C81400d c81400d, Function1<? super InterfaceC21155i, Unit> function1) {
        int iM9271L = m9271L(deleteGesture.getGranularity());
        long jM9334v = C2440f2.m9334v(legacyTextFieldState, C3217r1.m13556f(deleteGesture.getDeletionArea()), iM9271L, InterfaceC81417l0.INSTANCE.m257666h());
        if (C81433t0.m257761h(jM9334v)) {
            return f12614a.m9275d(C2564z1.m9791a(deleteGesture), function1);
        }
        m9281k(jM9334v, c81400d, C81409h0.m257608d(iM9271L, C81409h0.INSTANCE.m257610b()), function1);
        return 1;
    }

    /* renamed from: g */
    private final int m9277g(TransformedTextFieldState transformedTextFieldState, DeleteGesture deleteGesture, TextLayoutState textLayoutState) {
        int iM9271L = m9271L(deleteGesture.getGranularity());
        long jM9335w = C2440f2.m9335w(textLayoutState, C3217r1.m13556f(deleteGesture.getDeletionArea()), iM9271L, InterfaceC81417l0.INSTANCE.m257666h());
        if (C81433t0.m257761h(jM9335w)) {
            return f12614a.m9274c(transformedTextFieldState, C2564z1.m9791a(deleteGesture));
        }
        m9280j(transformedTextFieldState, jM9335w, C81409h0.m257608d(iM9271L, C81409h0.INSTANCE.m257610b()));
        return 1;
    }

    /* renamed from: h */
    private final int m9278h(LegacyTextFieldState legacyTextFieldState, DeleteRangeGesture deleteRangeGesture, C81400d c81400d, Function1<? super InterfaceC21155i, Unit> function1) {
        int iM9271L = m9271L(deleteRangeGesture.getGranularity());
        long jM9336x = C2440f2.m9336x(legacyTextFieldState, C3217r1.m13556f(deleteRangeGesture.getDeletionStartArea()), C3217r1.m13556f(deleteRangeGesture.getDeletionEndArea()), iM9271L, InterfaceC81417l0.INSTANCE.m257666h());
        if (C81433t0.m257761h(jM9336x)) {
            return f12614a.m9275d(C2564z1.m9791a(deleteRangeGesture), function1);
        }
        m9281k(jM9336x, c81400d, C81409h0.m257608d(iM9271L, C81409h0.INSTANCE.m257610b()), function1);
        return 1;
    }

    /* renamed from: i */
    private final int m9279i(TransformedTextFieldState transformedTextFieldState, DeleteRangeGesture deleteRangeGesture, TextLayoutState textLayoutState) {
        int iM9271L = m9271L(deleteRangeGesture.getGranularity());
        long jM9337y = C2440f2.m9337y(textLayoutState, C3217r1.m13556f(deleteRangeGesture.getDeletionStartArea()), C3217r1.m13556f(deleteRangeGesture.getDeletionEndArea()), iM9271L, InterfaceC81417l0.INSTANCE.m257666h());
        if (C81433t0.m257761h(jM9337y)) {
            return f12614a.m9274c(transformedTextFieldState, C2564z1.m9791a(deleteRangeGesture));
        }
        m9280j(transformedTextFieldState, jM9337y, C81409h0.m257608d(iM9271L, C81409h0.INSTANCE.m257610b()));
        return 1;
    }

    /* renamed from: j */
    private final void m9280j(TransformedTextFieldState transformedTextFieldState, long j14, boolean z14) {
        if (z14) {
            j14 = C2440f2.m9325m(j14, transformedTextFieldState.m9143l());
        }
        TransformedTextFieldState.m9132w(transformedTextFieldState, "", j14, null, false, 12, null);
    }

    /* renamed from: k */
    private final void m9281k(long range, C81400d text, boolean adjustRange, Function1<? super InterfaceC21155i, Unit> editCommandConsumer) {
        if (adjustRange) {
            range = C2440f2.m9325m(range, text);
        }
        editCommandConsumer.invoke(C2440f2.m9326n(new SetSelectionCommand(C81433t0.m257762i(range), C81433t0.m257762i(range)), new DeleteSurroundingTextCommand(C81433t0.m257763j(range), 0)));
    }

    /* renamed from: n */
    private final int m9282n(LegacyTextFieldState legacyTextFieldState, InsertGesture insertGesture, InterfaceC3450c3 interfaceC3450c3, Function1<? super InterfaceC21155i, Unit> function1) {
        C2649x0 c2649x0M8825j;
        TextLayoutResult value;
        if (interfaceC3450c3 == null) {
            return m9275d(C2564z1.m9791a(insertGesture), function1);
        }
        int iM9329q = C2440f2.m9329q(legacyTextFieldState, C2440f2.m9312F(insertGesture.getInsertionPoint()), interfaceC3450c3);
        if (iM9329q == -1 || !((c2649x0M8825j = legacyTextFieldState.m8825j()) == null || (value = c2649x0M8825j.getValue()) == null || !C2440f2.m9338z(value, iM9329q))) {
            return m9275d(C2564z1.m9791a(insertGesture), function1);
        }
        m9284p(iM9329q, insertGesture.getTextToInsert(), function1);
        return 1;
    }

    /* renamed from: o */
    private final int m9283o(TransformedTextFieldState transformedTextFieldState, InsertGesture insertGesture, TextLayoutState textLayoutState, InterfaceC3450c3 interfaceC3450c3) {
        int iM9330r = C2440f2.m9330r(textLayoutState, C2440f2.m9312F(insertGesture.getInsertionPoint()), interfaceC3450c3);
        if (iM9330r == -1) {
            return m9274c(transformedTextFieldState, C2564z1.m9791a(insertGesture));
        }
        TransformedTextFieldState.m9132w(transformedTextFieldState, insertGesture.getTextToInsert(), C81435u0.m257777a(iM9330r), null, false, 12, null);
        return 1;
    }

    /* renamed from: p */
    private final void m9284p(int offset, String text, Function1<? super InterfaceC21155i, Unit> editCommandConsumer) {
        editCommandConsumer.invoke(C2440f2.m9326n(new SetSelectionCommand(offset, offset), new CommitTextCommand(text, 1)));
    }

    /* renamed from: q */
    private final int m9285q(LegacyTextFieldState legacyTextFieldState, JoinOrSplitGesture joinOrSplitGesture, C81400d c81400d, InterfaceC3450c3 interfaceC3450c3, Function1<? super InterfaceC21155i, Unit> function1) {
        C2649x0 c2649x0M8825j;
        TextLayoutResult value;
        if (interfaceC3450c3 == null) {
            return m9275d(C2564z1.m9791a(joinOrSplitGesture), function1);
        }
        int iM9329q = C2440f2.m9329q(legacyTextFieldState, C2440f2.m9312F(joinOrSplitGesture.getJoinOrSplitPoint()), interfaceC3450c3);
        if (iM9329q == -1 || !((c2649x0M8825j = legacyTextFieldState.m8825j()) == null || (value = c2649x0M8825j.getValue()) == null || !C2440f2.m9338z(value, iM9329q))) {
            return m9275d(C2564z1.m9791a(joinOrSplitGesture), function1);
        }
        long jM9311E = C2440f2.m9311E(c81400d, iM9329q);
        if (C81433t0.m257761h(jM9311E)) {
            m9284p(C81433t0.m257767n(jM9311E), " ", function1);
        } else {
            m9281k(jM9311E, c81400d, false, function1);
        }
        return 1;
    }

    /* renamed from: r */
    private final int m9286r(TransformedTextFieldState transformedTextFieldState, JoinOrSplitGesture joinOrSplitGesture, TextLayoutState textLayoutState, InterfaceC3450c3 interfaceC3450c3) {
        TextLayoutResult textLayoutResultM9114f;
        if (transformedTextFieldState.m9140i() != transformedTextFieldState.m9142k()) {
            return 3;
        }
        int iM9330r = C2440f2.m9330r(textLayoutState, C2440f2.m9312F(joinOrSplitGesture.getJoinOrSplitPoint()), interfaceC3450c3);
        if (iM9330r == -1 || ((textLayoutResultM9114f = textLayoutState.m9114f()) != null && C2440f2.m9338z(textLayoutResultM9114f, iM9330r))) {
            return m9274c(transformedTextFieldState, C2564z1.m9791a(joinOrSplitGesture));
        }
        long jM9311E = C2440f2.m9311E(transformedTextFieldState.m9143l(), iM9330r);
        if (C81433t0.m257761h(jM9311E)) {
            TransformedTextFieldState.m9132w(transformedTextFieldState, " ", jM9311E, null, false, 12, null);
        } else {
            m9280j(transformedTextFieldState, jM9311E, false);
        }
        return 1;
    }

    /* renamed from: s */
    private final int m9287s(LegacyTextFieldState legacyTextFieldState, RemoveSpaceGesture removeSpaceGesture, C81400d c81400d, InterfaceC3450c3 interfaceC3450c3, Function1<? super InterfaceC21155i, Unit> function1) {
        C2649x0 c2649x0M8825j = legacyTextFieldState.m8825j();
        long jM9332t = C2440f2.m9332t(c2649x0M8825j != null ? c2649x0M8825j.getValue() : null, C2440f2.m9312F(removeSpaceGesture.getStartPoint()), C2440f2.m9312F(removeSpaceGesture.getEndPoint()), legacyTextFieldState.m8824i(), interfaceC3450c3);
        if (C81433t0.m257761h(jM9332t)) {
            return f12614a.m9275d(C2564z1.m9791a(removeSpaceGesture), function1);
        }
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.f160326d = -1;
        Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.f160326d = -1;
        String strM130254i = new Regex("\\s+").m130254i(C81435u0.m257781e(c81400d, jM9332t), new b(intRef, intRef2));
        if (intRef.f160326d == -1 || intRef2.f160326d == -1) {
            return m9275d(C2564z1.m9791a(removeSpaceGesture), function1);
        }
        int iM257767n = C81433t0.m257767n(jM9332t) + intRef.f160326d;
        int iM257767n2 = C81433t0.m257767n(jM9332t) + intRef2.f160326d;
        String strSubstring = strM130254i.substring(intRef.f160326d, strM130254i.length() - (C81433t0.m257763j(jM9332t) - intRef2.f160326d));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        function1.invoke(C2440f2.m9326n(new SetSelectionCommand(iM257767n, iM257767n2), new CommitTextCommand(strSubstring, 1)));
        return 1;
    }

    /* renamed from: t */
    private final int m9288t(TransformedTextFieldState transformedTextFieldState, RemoveSpaceGesture removeSpaceGesture, TextLayoutState textLayoutState, InterfaceC3450c3 interfaceC3450c3) {
        long jM9332t = C2440f2.m9332t(textLayoutState.m9114f(), C2440f2.m9312F(removeSpaceGesture.getStartPoint()), C2440f2.m9312F(removeSpaceGesture.getEndPoint()), textLayoutState.m9117j(), interfaceC3450c3);
        if (C81433t0.m257761h(jM9332t)) {
            return f12614a.m9274c(transformedTextFieldState, C2564z1.m9791a(removeSpaceGesture));
        }
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.f160326d = -1;
        Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.f160326d = -1;
        String strM130254i = new Regex("\\s+").m130254i(C81435u0.m257781e(transformedTextFieldState.m9143l(), jM9332t), new a(intRef, intRef2));
        if (intRef.f160326d == -1 || intRef2.f160326d == -1) {
            return m9274c(transformedTextFieldState, C2564z1.m9791a(removeSpaceGesture));
        }
        long jM257778b = C81435u0.m257778b(C81433t0.m257767n(jM9332t) + intRef.f160326d, C81433t0.m257767n(jM9332t) + intRef2.f160326d);
        String strSubstring = strM130254i.substring(intRef.f160326d, strM130254i.length() - (C81433t0.m257763j(jM9332t) - intRef2.f160326d));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        TransformedTextFieldState.m9132w(transformedTextFieldState, strSubstring, jM257778b, null, false, 12, null);
        return 1;
    }

    /* renamed from: u */
    private final int m9289u(LegacyTextFieldState legacyTextFieldState, SelectGesture selectGesture, C2625q0 c2625q0, Function1<? super InterfaceC21155i, Unit> function1) {
        long jM9334v = C2440f2.m9334v(legacyTextFieldState, C3217r1.m13556f(selectGesture.getSelectionArea()), m9271L(selectGesture.getGranularity()), InterfaceC81417l0.INSTANCE.m257666h());
        if (C81433t0.m257761h(jM9334v)) {
            return f12614a.m9275d(C2564z1.m9791a(selectGesture), function1);
        }
        m9293y(jM9334v, c2625q0, function1);
        return 1;
    }

    /* renamed from: v */
    private final int m9290v(TransformedTextFieldState transformedTextFieldState, SelectGesture selectGesture, TextLayoutState textLayoutState) {
        long jM9335w = C2440f2.m9335w(textLayoutState, C3217r1.m13556f(selectGesture.getSelectionArea()), m9271L(selectGesture.getGranularity()), InterfaceC81417l0.INSTANCE.m257666h());
        if (C81433t0.m257761h(jM9335w)) {
            return f12614a.m9274c(transformedTextFieldState, C2564z1.m9791a(selectGesture));
        }
        transformedTextFieldState.m9154y(jM9335w);
        return 1;
    }

    /* renamed from: w */
    private final int m9291w(LegacyTextFieldState legacyTextFieldState, SelectRangeGesture selectRangeGesture, C2625q0 c2625q0, Function1<? super InterfaceC21155i, Unit> function1) {
        long jM9336x = C2440f2.m9336x(legacyTextFieldState, C3217r1.m13556f(selectRangeGesture.getSelectionStartArea()), C3217r1.m13556f(selectRangeGesture.getSelectionEndArea()), m9271L(selectRangeGesture.getGranularity()), InterfaceC81417l0.INSTANCE.m257666h());
        if (C81433t0.m257761h(jM9336x)) {
            return f12614a.m9275d(C2564z1.m9791a(selectRangeGesture), function1);
        }
        m9293y(jM9336x, c2625q0, function1);
        return 1;
    }

    /* renamed from: x */
    private final int m9292x(TransformedTextFieldState transformedTextFieldState, SelectRangeGesture selectRangeGesture, TextLayoutState textLayoutState) {
        long jM9337y = C2440f2.m9337y(textLayoutState, C3217r1.m13556f(selectRangeGesture.getSelectionStartArea()), C3217r1.m13556f(selectRangeGesture.getSelectionEndArea()), m9271L(selectRangeGesture.getGranularity()), InterfaceC81417l0.INSTANCE.m257666h());
        if (C81433t0.m257761h(jM9337y)) {
            return f12614a.m9274c(transformedTextFieldState, C2564z1.m9791a(selectRangeGesture));
        }
        transformedTextFieldState.m9154y(jM9337y);
        return 1;
    }

    /* renamed from: y */
    private final void m9293y(long range, C2625q0 textSelectionManager, Function1<? super InterfaceC21155i, Unit> editCommandConsumer) {
        editCommandConsumer.invoke(new SetSelectionCommand(C81433t0.m257767n(range), C81433t0.m257762i(range)));
        if (textSelectionManager != null) {
            textSelectionManager.m10301v(true);
        }
    }

    /* renamed from: z */
    private final void m9294z(LegacyTextFieldState legacyTextFieldState, DeleteGesture deleteGesture, C2625q0 c2625q0) {
        if (c2625q0 != null) {
            c2625q0.m10278X(C2440f2.m9334v(legacyTextFieldState, C3217r1.m13556f(deleteGesture.getDeletionArea()), m9271L(deleteGesture.getGranularity()), InterfaceC81417l0.INSTANCE.m257666h()));
        }
    }

    /* renamed from: D */
    public final boolean m9295D(@NotNull LegacyTextFieldState legacyTextFieldState, @NotNull PreviewableHandwritingGesture previewableHandwritingGesture, final C2625q0 c2625q0, CancellationSignal cancellationSignal) {
        TextLayoutResult value;
        TextLayoutInput layoutInput;
        C81400d untransformedText = legacyTextFieldState.getUntransformedText();
        if (untransformedText == null) {
            return false;
        }
        C2649x0 c2649x0M8825j = legacyTextFieldState.m8825j();
        if (!Intrinsics.m123810e(untransformedText, (c2649x0M8825j == null || (value = c2649x0M8825j.getValue()) == null || (layoutInput = value.getLayoutInput()) == null) ? null : layoutInput.getText())) {
            return false;
        }
        if (C2415a2.m9186a(previewableHandwritingGesture)) {
            m9267H(legacyTextFieldState, C2420b2.m9211a(previewableHandwritingGesture), c2625q0);
        } else if (C2559y0.m9786a(previewableHandwritingGesture)) {
            m9294z(legacyTextFieldState, C2563z0.m9790a(previewableHandwritingGesture), c2625q0);
        } else if (C2414a1.m9185a(previewableHandwritingGesture)) {
            m9269J(legacyTextFieldState, C2419b1.m9210a(previewableHandwritingGesture), c2625q0);
        } else {
            if (!C2424c1.m9231a(previewableHandwritingGesture)) {
                return false;
            }
            m9263B(legacyTextFieldState, C2429d1.m9240a(previewableHandwritingGesture), c2625q0);
        }
        if (cancellationSignal == null) {
            return true;
        }
        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: androidx.compose.foundation.text.input.internal.c2
            @Override // android.os.CancellationSignal.OnCancelListener
            public final void onCancel() {
                C2435e2.m9266G(c2625q0);
            }
        });
        return true;
    }

    /* renamed from: E */
    public final boolean m9296E(@NotNull final TransformedTextFieldState transformedTextFieldState, @NotNull PreviewableHandwritingGesture previewableHandwritingGesture, @NotNull TextLayoutState textLayoutState, CancellationSignal cancellationSignal) {
        if (C2415a2.m9186a(previewableHandwritingGesture)) {
            m9268I(transformedTextFieldState, C2420b2.m9211a(previewableHandwritingGesture), textLayoutState);
        } else if (C2559y0.m9786a(previewableHandwritingGesture)) {
            m9262A(transformedTextFieldState, C2563z0.m9790a(previewableHandwritingGesture), textLayoutState);
        } else if (C2414a1.m9185a(previewableHandwritingGesture)) {
            m9270K(transformedTextFieldState, C2419b1.m9210a(previewableHandwritingGesture), textLayoutState);
        } else {
            if (!C2424c1.m9231a(previewableHandwritingGesture)) {
                return false;
            }
            m9264C(transformedTextFieldState, C2429d1.m9240a(previewableHandwritingGesture), textLayoutState);
        }
        if (cancellationSignal == null) {
            return true;
        }
        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: androidx.compose.foundation.text.input.internal.d2
            @Override // android.os.CancellationSignal.OnCancelListener
            public final void onCancel() {
                C2435e2.m9265F(transformedTextFieldState);
            }
        });
        return true;
    }

    /* renamed from: e */
    public final void m9297e(TransformedTextFieldState transformedTextFieldState, long j14, int i14) {
        if (!C81433t0.m257761h(j14)) {
            transformedTextFieldState.m9144m(i14, j14);
            return;
        }
        TextFieldState textFieldState = transformedTextFieldState.textFieldState;
        TransformedTextFieldState.m9128b(transformedTextFieldState);
        EnumC21028c enumC21028c = EnumC21028c.MergeIfPossible;
        textFieldState.getMainBuffer().getChangeTracker().m9537e();
        textFieldState.getMainBuffer().m9442b();
        textFieldState.m9043e(null, true, enumC21028c);
    }

    /* renamed from: l */
    public final int m9298l(@NotNull LegacyTextFieldState legacyTextFieldState, @NotNull HandwritingGesture handwritingGesture, C2625q0 c2625q0, InterfaceC3450c3 interfaceC3450c3, @NotNull Function1<? super InterfaceC21155i, Unit> function1) {
        TextLayoutResult value;
        TextLayoutInput layoutInput;
        C81400d untransformedText = legacyTextFieldState.getUntransformedText();
        if (untransformedText == null) {
            return 3;
        }
        C2649x0 c2649x0M8825j = legacyTextFieldState.m8825j();
        if (!Intrinsics.m123810e(untransformedText, (c2649x0M8825j == null || (value = c2649x0M8825j.getValue()) == null || (layoutInput = value.getLayoutInput()) == null) ? null : layoutInput.getText())) {
            return 3;
        }
        if (C2415a2.m9186a(handwritingGesture)) {
            return m9289u(legacyTextFieldState, C2420b2.m9211a(handwritingGesture), c2625q0, function1);
        }
        if (C2559y0.m9786a(handwritingGesture)) {
            return m9276f(legacyTextFieldState, C2563z0.m9790a(handwritingGesture), untransformedText, function1);
        }
        if (C2414a1.m9185a(handwritingGesture)) {
            return m9291w(legacyTextFieldState, C2419b1.m9210a(handwritingGesture), c2625q0, function1);
        }
        if (C2424c1.m9231a(handwritingGesture)) {
            return m9278h(legacyTextFieldState, C2429d1.m9240a(handwritingGesture), untransformedText, function1);
        }
        if (C2469l1.m9534a(handwritingGesture)) {
            return m9285q(legacyTextFieldState, C2474m1.m9548a(handwritingGesture), untransformedText, interfaceC3450c3, function1);
        }
        if (C2444g1.m9388a(handwritingGesture)) {
            return m9282n(legacyTextFieldState, C2449h1.m9411a(handwritingGesture), interfaceC3450c3, function1);
        }
        if (C2459j1.m9464a(handwritingGesture)) {
            return m9287s(legacyTextFieldState, C2464k1.m9521a(handwritingGesture), untransformedText, interfaceC3450c3, function1);
        }
        return 2;
    }

    /* renamed from: m */
    public final int m9299m(@NotNull TransformedTextFieldState transformedTextFieldState, @NotNull HandwritingGesture handwritingGesture, @NotNull TextLayoutState textLayoutState, InterfaceC3450c3 interfaceC3450c3) {
        if (C2415a2.m9186a(handwritingGesture)) {
            return m9290v(transformedTextFieldState, C2420b2.m9211a(handwritingGesture), textLayoutState);
        }
        if (C2559y0.m9786a(handwritingGesture)) {
            return m9277g(transformedTextFieldState, C2563z0.m9790a(handwritingGesture), textLayoutState);
        }
        if (C2414a1.m9185a(handwritingGesture)) {
            return m9292x(transformedTextFieldState, C2419b1.m9210a(handwritingGesture), textLayoutState);
        }
        if (C2424c1.m9231a(handwritingGesture)) {
            return m9279i(transformedTextFieldState, C2429d1.m9240a(handwritingGesture), textLayoutState);
        }
        if (C2469l1.m9534a(handwritingGesture)) {
            return m9286r(transformedTextFieldState, C2474m1.m9548a(handwritingGesture), textLayoutState, interfaceC3450c3);
        }
        if (C2444g1.m9388a(handwritingGesture)) {
            return m9283o(transformedTextFieldState, C2449h1.m9411a(handwritingGesture), textLayoutState, interfaceC3450c3);
        }
        if (C2459j1.m9464a(handwritingGesture)) {
            return m9288t(transformedTextFieldState, C2464k1.m9521a(handwritingGesture), textLayoutState, interfaceC3450c3);
        }
        return 2;
    }
}
