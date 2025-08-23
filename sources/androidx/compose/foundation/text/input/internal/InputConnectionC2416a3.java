package androidx.compose.foundation.text.input.internal;

import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.PreviewableHandwritingGesture;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p031b0.C5808d;
import p031b0.C5809e;
import p166d2.C21173r;
import p500p0.C59138b;
import p562r3.C63607c;
import p562r3.C63608d;
import p724x1.C81433t0;

/* compiled from: StatelessInputConnection.android.kt */
@Metadata(m122959d1 = {"\u0000¿\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001x\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u0019\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u0014J\u001f\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001c\u0010\u0018J\u001f\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001d\u0010\u0018J\u001f\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u0018J\u000f\u0010\u001f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010\nJ\u0017\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010&\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u0011H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u0011H\u0016¢\u0006\u0004\b(\u0010'J\u0019\u0010)\u001a\u0004\u0018\u00010\u000f2\u0006\u0010%\u001a\u00020\u0011H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\b2\u0006\u0010+\u001a\u00020\u0011H\u0016¢\u0006\u0004\b,\u0010-J+\u00104\u001a\u00020\f2\u0006\u0010/\u001a\u00020.2\b\u00101\u001a\u0004\u0018\u0001002\b\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b4\u00105J!\u00109\u001a\u00020\b2\u0006\u0010/\u001a\u0002062\b\u00108\u001a\u0004\u0018\u000107H\u0016¢\u0006\u0004\b9\u0010:J!\u0010>\u001a\u00020=2\b\u0010<\u001a\u0004\u0018\u00010;2\u0006\u0010%\u001a\u00020\u0011H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020\u00112\u0006\u0010@\u001a\u00020\u0011H\u0016¢\u0006\u0004\bA\u0010BJ\u0017\u0010D\u001a\u00020\b2\u0006\u0010C\u001a\u00020\u0011H\u0016¢\u0006\u0004\bD\u0010-J\u0017\u0010F\u001a\u00020\b2\u0006\u0010E\u001a\u00020\u0011H\u0016¢\u0006\u0004\bF\u0010-J\u0019\u0010H\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010GH\u0016¢\u0006\u0004\bH\u0010IJ\u0019\u0010L\u001a\u00020\b2\b\u0010K\u001a\u0004\u0018\u00010JH\u0016¢\u0006\u0004\bL\u0010MJ\u0011\u0010O\u001a\u0004\u0018\u00010NH\u0016¢\u0006\u0004\bO\u0010PJ\u0017\u0010R\u001a\u00020\b2\u0006\u0010Q\u001a\u00020\u0011H\u0016¢\u0006\u0004\bR\u0010-J\u0017\u0010T\u001a\u00020\b2\u0006\u0010S\u001a\u00020\bH\u0016¢\u0006\u0004\bT\u0010UJ#\u0010Z\u001a\u00020\b2\b\u0010W\u001a\u0004\u0018\u00010V2\b\u0010Y\u001a\u0004\u0018\u00010XH\u0016¢\u0006\u0004\bZ\u0010[J)\u0010_\u001a\u00020\b2\u0006\u0010]\u001a\u00020\\2\u0006\u0010%\u001a\u00020\u00112\b\u0010^\u001a\u0004\u0018\u00010XH\u0016¢\u0006\u0004\b_\u0010`J(\u0010e\u001a\u00020\f2\u0017\u0010d\u001a\u0013\u0012\u0004\u0012\u00020b\u0012\u0004\u0012\u00020\f0a¢\u0006\u0002\bcH\u0002¢\u0006\u0004\be\u0010fJ\u000f\u0010g\u001a\u00020\bH\u0002¢\u0006\u0004\bg\u0010\nJ\u000f\u0010h\u001a\u00020\bH\u0002¢\u0006\u0004\bh\u0010\nJ\u0017\u0010j\u001a\u00020\f2\u0006\u0010i\u001a\u00020\u0011H\u0002¢\u0006\u0004\bj\u0010kJ\u0017\u0010m\u001a\u00020\f2\u0006\u0010l\u001a\u00020VH\u0002¢\u0006\u0004\bm\u0010nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u0016\u0010s\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR+\u0010w\u001a\u0019\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020b\u0012\u0004\u0012\u00020\f0a¢\u0006\u0002\bc0t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010vR\u0014\u0010{\u001a\u00020x8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010zR\u001a\u0010\u007f\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\f\n\u0004\b|\u0010}\u0012\u0004\b~\u0010\u000eR\u0017\u0010\u0010\u001a\u00030\u0080\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001¨\u0006\u0083\u0001"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/a3;", "Landroid/view/inputmethod/InputConnection;", "Landroidx/compose/foundation/text/input/internal/l3;", "session", "Landroid/view/inputmethod/EditorInfo;", "editorInfo", "<init>", "(Landroidx/compose/foundation/text/input/internal/l3;Landroid/view/inputmethod/EditorInfo;)V", "", "beginBatchEdit", "()Z", "endBatchEdit", "", "closeConnection", "()V", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "newCursorPosition", "commitText", "(Ljava/lang/CharSequence;I)Z", "start", "end", "setComposingRegion", "(II)Z", "setComposingText", "beforeLength", "afterLength", "deleteSurroundingTextInCodePoints", "deleteSurroundingText", "setSelection", "finishComposingText", "Landroid/view/KeyEvent;", "event", "sendKeyEvent", "(Landroid/view/KeyEvent;)Z", "maxChars", "flags", "getTextBeforeCursor", "(II)Ljava/lang/CharSequence;", "getTextAfterCursor", "getSelectedText", "(I)Ljava/lang/CharSequence;", "cursorUpdateMode", "requestCursorUpdates", "(I)Z", "Landroid/view/inputmethod/HandwritingGesture;", "gesture", "Ljava/util/concurrent/Executor;", "executor", "Ljava/util/function/IntConsumer;", "consumer", "performHandwritingGesture", "(Landroid/view/inputmethod/HandwritingGesture;Ljava/util/concurrent/Executor;Ljava/util/function/IntConsumer;)V", "Landroid/view/inputmethod/PreviewableHandwritingGesture;", "Landroid/os/CancellationSignal;", "cancellationSignal", "previewHandwritingGesture", "(Landroid/view/inputmethod/PreviewableHandwritingGesture;Landroid/os/CancellationSignal;)Z", "Landroid/view/inputmethod/ExtractedTextRequest;", ReqResponseLog.KEY_REQUEST, "Landroid/view/inputmethod/ExtractedText;", "getExtractedText", "(Landroid/view/inputmethod/ExtractedTextRequest;I)Landroid/view/inputmethod/ExtractedText;", "reqModes", "getCursorCapsMode", "(I)I", "id", "performContextMenuAction", "editorAction", "performEditorAction", "Landroid/view/inputmethod/CompletionInfo;", "commitCompletion", "(Landroid/view/inputmethod/CompletionInfo;)Z", "Landroid/view/inputmethod/CorrectionInfo;", "correctionInfo", "commitCorrection", "(Landroid/view/inputmethod/CorrectionInfo;)Z", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "states", "clearMetaKeyStates", "enabled", "reportFullscreenMode", "(Z)Z", "", "action", "Landroid/os/Bundle;", "data", "performPrivateCommand", "(Ljava/lang/String;Landroid/os/Bundle;)Z", "Landroid/view/inputmethod/InputContentInfo;", "inputContentInfo", "opts", "commitContent", "(Landroid/view/inputmethod/InputContentInfo;ILandroid/os/Bundle;)Z", "Lkotlin/Function1;", "Landroidx/compose/foundation/text/input/internal/j0;", "Lkotlin/ExtensionFunctionType;", "editCommand", PhoneLaunchActivity.TAG, "(Lkotlin/jvm/functions/Function1;)V", "g", "h", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "k", "(I)V", GrowthMobileProviderImpl.MESSAGE, "j", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/text/input/internal/l3;", "b", "I", "batchDepth", "Lp0/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lp0/b;", "editCommands", "androidx/compose/foundation/text/input/internal/a3$k", "d", "Landroidx/compose/foundation/text/input/internal/a3$k;", "terminalInputConnection", "e", "Landroid/view/inputmethod/InputConnection;", "getCommitContentDelegateInputConnection$annotations", "commitContentDelegateInputConnection", "Lb0/d;", "i", "()Lb0/d;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.input.internal.a3 */
/* loaded from: classes.dex */
public final class InputConnectionC2416a3 implements InputConnection {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2471l3 session;

    /* renamed from: b, reason: from kotlin metadata */
    public int batchDepth;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C59138b<Function1<C2458j0, Unit>> editCommands = new C59138b<>(new Function1[16], 0);

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final k terminalInputConnection;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InputConnection commitContentDelegateInputConnection;

    /* compiled from: StatelessInputConnection.android.kt */
    @Metadata(m122959d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"androidx/compose/foundation/text/input/internal/a3$a", "Lr3/c$b;", "Lr3/d;", "inputContentInfo", "", "flags", "Landroid/os/Bundle;", "opts", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lr3/d;ILandroid/os/Bundle;)Z", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.internal.a3$a */
    public static final class a implements C63607c.b {
        public a() {
        }

        @Override // p562r3.C63607c.b
        /* renamed from: a */
        public boolean mo9197a(@NotNull C63608d inputContentInfo, int flags, Bundle opts) {
            if ((flags & 1) != 0) {
                try {
                    inputContentInfo.m198059d();
                    Object objM198060e = inputContentInfo.m198060e();
                    Intrinsics.m123813h(objM198060e, "null cannot be cast to non-null type android.os.Parcelable");
                    Parcelable parcelable = (Parcelable) objM198060e;
                    opts = opts == null ? new Bundle() : new Bundle(opts);
                    opts.putParcelable("EXTRA_INPUT_CONTENT_INFO", parcelable);
                } catch (Exception e14) {
                    InputConnectionC2416a3.this.m9195j("Can't insert content from IME; requestPermission() failed, " + e14);
                    return false;
                }
            }
            return InputConnectionC2416a3.this.session.mo9227b(C2421b3.m9214c(inputContentInfo, opts));
        }
    }

    /* compiled from: StatelessInputConnection.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/j0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/input/internal/j0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.a3$b */
    public static final class b extends Lambda implements Function1<C2458j0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CharSequence f12520d;

        /* renamed from: e */
        public final /* synthetic */ int f12521e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(CharSequence charSequence, int i14) {
            super(1);
            this.f12520d = charSequence;
            this.f12521e = i14;
        }

        /* renamed from: a */
        public final void m9198a(@NotNull C2458j0 c2458j0) {
            C2453i0.m9420a(c2458j0, String.valueOf(this.f12520d), this.f12521e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C2458j0 c2458j0) {
            m9198a(c2458j0);
            return Unit.f159932a;
        }
    }

    /* compiled from: StatelessInputConnection.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/j0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/input/internal/j0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.a3$c */
    public static final class c extends Lambda implements Function1<C2458j0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f12522d;

        /* renamed from: e */
        public final /* synthetic */ int f12523e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i14, int i15) {
            super(1);
            this.f12522d = i14;
            this.f12523e = i15;
        }

        /* renamed from: a */
        public final void m9199a(@NotNull C2458j0 c2458j0) {
            C2453i0.m9422c(c2458j0, this.f12522d, this.f12523e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C2458j0 c2458j0) {
            m9199a(c2458j0);
            return Unit.f159932a;
        }
    }

    /* compiled from: StatelessInputConnection.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/j0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/input/internal/j0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.a3$d */
    public static final class d extends Lambda implements Function1<C2458j0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f12524d;

        /* renamed from: e */
        public final /* synthetic */ int f12525e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i14, int i15) {
            super(1);
            this.f12524d = i14;
            this.f12525e = i15;
        }

        /* renamed from: a */
        public final void m9200a(@NotNull C2458j0 c2458j0) {
            C2453i0.m9423d(c2458j0, this.f12524d, this.f12525e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C2458j0 c2458j0) {
            m9200a(c2458j0);
            return Unit.f159932a;
        }
    }

    /* compiled from: StatelessInputConnection.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/j0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/input/internal/j0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.input.internal.a3$e */
    public static final class e extends Lambda implements Function1<C2458j0, Unit> {
        public e() {
            super(1);
        }

        /* renamed from: a */
        public final void m9201a(@NotNull C2458j0 c2458j0) {
            C59138b c59138b = InputConnectionC2416a3.this.editCommands;
            int size = c59138b.getSize();
            if (size > 0) {
                Object[] objArrM185078p = c59138b.m185078p();
                int i14 = 0;
                do {
                    ((Function1) objArrM185078p[i14]).invoke(c2458j0);
                    i14++;
                } while (i14 < size);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C2458j0 c2458j0) {
            m9201a(c2458j0);
            return Unit.f159932a;
        }
    }

    /* compiled from: StatelessInputConnection.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/j0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/input/internal/j0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.a3$f */
    public static final class f extends Lambda implements Function1<C2458j0, Unit> {

        /* renamed from: d */
        public static final f f12527d = new f();

        public f() {
            super(1);
        }

        /* renamed from: a */
        public final void m9202a(@NotNull C2458j0 c2458j0) {
            C2453i0.m9424e(c2458j0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C2458j0 c2458j0) {
            m9202a(c2458j0);
            return Unit.f159932a;
        }
    }

    /* compiled from: StatelessInputConnection.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/j0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/input/internal/j0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.a3$g */
    public static final class g extends Lambda implements Function1<C2458j0, Unit> {
        public g() {
            super(1);
        }

        /* renamed from: a */
        public final void m9203a(@NotNull C2458j0 c2458j0) {
            c2458j0.m9461u(0, InputConnectionC2416a3.this.m9194i().length());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C2458j0 c2458j0) {
            m9203a(c2458j0);
            return Unit.f159932a;
        }
    }

    /* compiled from: StatelessInputConnection.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/j0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/input/internal/j0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.a3$h */
    public static final class h extends Lambda implements Function1<C2458j0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f12529d;

        /* renamed from: e */
        public final /* synthetic */ int f12530e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i14, int i15) {
            super(1);
            this.f12529d = i14;
            this.f12530e = i15;
        }

        /* renamed from: a */
        public final void m9204a(@NotNull C2458j0 c2458j0) {
            C2453i0.m9426g(c2458j0, this.f12529d, this.f12530e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C2458j0 c2458j0) {
            m9204a(c2458j0);
            return Unit.f159932a;
        }
    }

    /* compiled from: StatelessInputConnection.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/j0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/input/internal/j0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.a3$i */
    public static final class i extends Lambda implements Function1<C2458j0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CharSequence f12531d;

        /* renamed from: e */
        public final /* synthetic */ int f12532e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(CharSequence charSequence, int i14) {
            super(1);
            this.f12531d = charSequence;
            this.f12532e = i14;
        }

        /* renamed from: a */
        public final void m9205a(@NotNull C2458j0 c2458j0) {
            C2453i0.m9427h(c2458j0, String.valueOf(this.f12531d), this.f12532e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C2458j0 c2458j0) {
            m9205a(c2458j0);
            return Unit.f159932a;
        }
    }

    /* compiled from: StatelessInputConnection.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/j0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/input/internal/j0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.a3$j */
    public static final class j extends Lambda implements Function1<C2458j0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f12533d;

        /* renamed from: e */
        public final /* synthetic */ int f12534e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(int i14, int i15) {
            super(1);
            this.f12533d = i14;
            this.f12534e = i15;
        }

        /* renamed from: a */
        public final void m9206a(@NotNull C2458j0 c2458j0) {
            c2458j0.m9461u(this.f12533d, this.f12534e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C2458j0 c2458j0) {
            m9206a(c2458j0);
            return Unit.f159932a;
        }
    }

    /* compiled from: StatelessInputConnection.android.kt */
    @Metadata(m122959d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"androidx/compose/foundation/text/input/internal/a3$k", "Landroid/view/inputmethod/InputConnectionWrapper;", "Landroid/view/inputmethod/InputContentInfo;", "inputContentInfo", "", "flags", "Landroid/os/Bundle;", "opts", "", "commitContent", "(Landroid/view/inputmethod/InputContentInfo;ILandroid/os/Bundle;)Z", "", "action", "data", "performPrivateCommand", "(Ljava/lang/String;Landroid/os/Bundle;)Z", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.internal.a3$k */
    public static final class k extends InputConnectionWrapper {
        public k(InputConnectionC2416a3 inputConnectionC2416a3) {
            super(inputConnectionC2416a3, false);
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean commitContent(@NotNull InputContentInfo inputContentInfo, int flags, Bundle opts) {
            return false;
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean performPrivateCommand(String action, Bundle data) {
            return true;
        }
    }

    public InputConnectionC2416a3(@NotNull InterfaceC2471l3 interfaceC2471l3, @NotNull EditorInfo editorInfo) {
        this.session = interfaceC2471l3;
        k kVar = new k(this);
        this.terminalInputConnection = kVar;
        this.commitContentDelegateInputConnection = C63607c.m198054d(kVar, editorInfo, new a());
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean beginBatchEdit() {
        m9195j("beginBatchEdit()");
        return m9192g();
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean clearMetaKeyStates(int states) {
        m9195j("clearMetaKeyStates(" + states + ')');
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public void closeConnection() {
        m9195j("closeConnection()");
        this.editCommands.m185073k();
        this.batchDepth = 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCompletion(CompletionInfo text) {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("commitCompletion(");
        sb4.append((Object) (text != null ? text.getText() : null));
        sb4.append(')');
        m9195j(sb4.toString());
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitContent(@NotNull InputContentInfo inputContentInfo, int flags, Bundle opts) {
        m9195j("commitContent(" + inputContentInfo + ", " + flags + ", " + opts + ')');
        return C2437f.f12621a.m9304a(this.commitContentDelegateInputConnection, inputContentInfo, flags, opts);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCorrection(CorrectionInfo correctionInfo) {
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitText(CharSequence text, int newCursorPosition) {
        m9195j("commitText(\"" + ((Object) text) + "\", " + newCursorPosition + ')');
        m9191f(new b(text, newCursorPosition));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int beforeLength, int afterLength) {
        m9195j("deleteSurroundingText(" + beforeLength + ", " + afterLength + ')');
        m9191f(new c(beforeLength, afterLength));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int beforeLength, int afterLength) {
        m9195j("deleteSurroundingTextInCodePoints(" + beforeLength + ", " + afterLength + ')');
        m9191f(new d(beforeLength, afterLength));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean endBatchEdit() {
        m9195j("endBatchEdit()");
        return m9193h();
    }

    /* renamed from: f */
    public final void m9191f(Function1<? super C2458j0, Unit> editCommand) {
        m9192g();
        try {
            this.editCommands.m185067c(editCommand);
        } finally {
            m9193h();
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean finishComposingText() {
        m9195j("finishComposingText()");
        m9191f(f.f12527d);
        return true;
    }

    /* renamed from: g */
    public final boolean m9192g() {
        this.batchDepth++;
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public int getCursorCapsMode(int reqModes) {
        m9195j("getCursorCapsMode(" + reqModes + ')');
        return TextUtils.getCapsMode(m9194i(), C81433t0.m257765l(m9194i().getSelection()), reqModes);
    }

    @Override // android.view.inputmethod.InputConnection
    @NotNull
    public ExtractedText getExtractedText(ExtractedTextRequest request, int flags) {
        m9195j("getExtractedText(" + request + ", " + flags + ')');
        return C2421b3.m9213b(m9194i());
    }

    @Override // android.view.inputmethod.InputConnection
    public Handler getHandler() {
        m9195j("getHandler()");
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public CharSequence getSelectedText(int flags) {
        String string = C81433t0.m257761h(m9194i().getSelection()) ? null : C5809e.m26278a(m9194i()).toString();
        m9195j("getSelectedText(" + flags + "): " + ((Object) string));
        return string;
    }

    @Override // android.view.inputmethod.InputConnection
    @NotNull
    public CharSequence getTextAfterCursor(int maxChars, int flags) {
        String string = C5809e.m26279b(m9194i(), maxChars).toString();
        m9195j("getTextAfterCursor(" + maxChars + ", " + flags + "): " + string);
        return string;
    }

    @Override // android.view.inputmethod.InputConnection
    @NotNull
    public CharSequence getTextBeforeCursor(int maxChars, int flags) {
        String string = C5809e.m26280c(m9194i(), maxChars).toString();
        m9195j("getTextBeforeCursor(" + maxChars + ", " + flags + "): " + string);
        return string;
    }

    /* renamed from: h */
    public final boolean m9193h() {
        int i14 = this.batchDepth - 1;
        this.batchDepth = i14;
        if (i14 == 0 && this.editCommands.m185082t()) {
            this.session.mo9228c(new e());
            this.editCommands.m185073k();
        }
        return this.batchDepth > 0;
    }

    /* renamed from: i */
    public final C5808d m9194i() {
        return this.session.getText();
    }

    /* renamed from: k */
    public final void m9196k(int code) {
        sendKeyEvent(new KeyEvent(0, code));
        sendKeyEvent(new KeyEvent(1, code));
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performContextMenuAction(int id4) {
        m9195j("performContextMenuAction(" + id4 + ')');
        switch (id4) {
            case R.id.selectAll:
                m9191f(new g());
                break;
            case R.id.cut:
                m9196k(277);
                break;
            case R.id.copy:
                m9196k(278);
                break;
            case R.id.paste:
                m9196k(279);
                break;
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performEditorAction(int editorAction) {
        int iM62152a;
        m9195j("performEditorAction(" + editorAction + ')');
        if (editorAction != 0) {
            switch (editorAction) {
                case 2:
                    iM62152a = C21173r.INSTANCE.m62154c();
                    break;
                case 3:
                    iM62152a = C21173r.INSTANCE.m62158g();
                    break;
                case 4:
                    iM62152a = C21173r.INSTANCE.m62159h();
                    break;
                case 5:
                    iM62152a = C21173r.INSTANCE.m62155d();
                    break;
                case 6:
                    iM62152a = C21173r.INSTANCE.m62153b();
                    break;
                case 7:
                    iM62152a = C21173r.INSTANCE.m62157f();
                    break;
                default:
                    m9195j("IME sent an unrecognized editor action: " + editorAction);
                    iM62152a = C21173r.INSTANCE.m62152a();
                    break;
            }
        } else {
            iM62152a = C21173r.INSTANCE.m62152a();
        }
        this.session.mo9226a(iM62152a);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public void performHandwritingGesture(@NotNull HandwritingGesture gesture, Executor executor, IntConsumer consumer) {
        m9195j("performHandwritingGesture(" + gesture + ", " + executor + ", " + consumer + ')');
        if (Build.VERSION.SDK_INT < 34) {
            return;
        }
        C2457j.f12742a.m9439b(this.session, gesture, executor, consumer);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performPrivateCommand(String action, Bundle data) {
        m9195j("performPrivateCommand(" + action + ", " + data + ')');
        return this.commitContentDelegateInputConnection.performPrivateCommand(action, data);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean previewHandwritingGesture(@NotNull PreviewableHandwritingGesture gesture, CancellationSignal cancellationSignal) {
        m9195j("previewHandwritingGesture(" + gesture + ", " + cancellationSignal + ')');
        if (Build.VERSION.SDK_INT < 34) {
            return false;
        }
        return C2457j.f12742a.m9440d(this.session, gesture, cancellationSignal);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean reportFullscreenMode(boolean enabled) {
        m9195j("reportFullscreenMode(" + enabled + ')');
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean requestCursorUpdates(int cursorUpdateMode) {
        m9195j("requestCursorUpdates(" + cursorUpdateMode + ')');
        this.session.requestCursorUpdates(cursorUpdateMode);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(@NotNull KeyEvent event) {
        m9195j("sendKeyEvent(" + event + ')');
        this.session.sendKeyEvent(event);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingRegion(int start, int end) {
        m9195j("setComposingRegion(" + start + ", " + end + ')');
        m9191f(new h(start, end));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingText(CharSequence text, int newCursorPosition) {
        m9195j("setComposingText(\"" + ((Object) text) + "\", " + newCursorPosition + ')');
        m9191f(new i(text, newCursorPosition));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setSelection(int start, int end) {
        m9195j("setSelection(" + start + ", " + end + ')');
        m9191f(new j(start, end));
        return true;
    }

    /* renamed from: j */
    public final void m9195j(String message) {
    }
}
