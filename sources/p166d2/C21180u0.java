package p166d2;

import android.graphics.Rect;
import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.p019ui.graphics.C3171f1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import ju3.C38171b;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p421m1.InterfaceC45863j0;
import p500p0.C59138b;
import p724x1.C81433t0;
import p724x1.TextLayoutResult;

/* compiled from: TextInputServiceAndroid.android.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001%B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\rJ\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015JM\u0010!\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0018\u0010\u001e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\u0004\u0012\u00020\u001d0\u001a2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001d0\u001aH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u001dH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u001dH\u0016¢\u0006\u0004\b%\u0010$J\u000f\u0010&\u001a\u00020\u001dH\u0016¢\u0006\u0004\b&\u0010$J\u000f\u0010'\u001a\u00020\u001dH\u0016¢\u0006\u0004\b'\u0010$J!\u0010*\u001a\u00020\u001d2\b\u0010(\u001a\u0004\u0018\u00010\u00162\u0006\u0010)\u001a\u00020\u0016H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020,H\u0017¢\u0006\u0004\b.\u0010/JK\u00109\u001a\u00020\u001d2\u0006\u00100\u001a\u00020\u00162\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u0002032\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u001d0\u001a2\u0006\u00107\u001a\u00020,2\u0006\u00108\u001a\u00020,H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020\u001d2\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u001dH\u0002¢\u0006\u0004\b?\u0010$J\u000f\u0010@\u001a\u00020\u001dH\u0002¢\u0006\u0004\b@\u0010$J\u0017\u0010B\u001a\u00020\u001d2\u0006\u0010A\u001a\u00020\u0013H\u0002¢\u0006\u0004\bB\u0010CR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010D\u001a\u0004\bE\u0010FR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010GR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010HR\u0016\u0010J\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010IR(\u0010\u001e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\u0004\u0012\u00020\u001d0\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010KR\"\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001d0\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010KR$\u0010P\u001a\u00020\u00162\u0006\u0010L\u001a\u00020\u00168\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b!\u0010M\u001a\u0004\bN\u0010OR\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010QR\"\u0010W\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020T0S0R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u001b\u0010]\u001a\u00020X8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u0018\u0010a\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010e\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u001a\u0010i\u001a\b\u0012\u0004\u0012\u00020;0f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010m\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010l¨\u0006n"}, m122960d2 = {"Ld2/u0;", "Ld2/l0;", "Landroid/view/View;", "view", "Lm1/j0;", "rootPositionCalculator", "Ld2/u;", "inputMethodManager", "Ljava/util/concurrent/Executor;", "inputCommandProcessorExecutor", "<init>", "(Landroid/view/View;Lm1/j0;Ld2/u;Ljava/util/concurrent/Executor;)V", "positionCalculator", "(Landroid/view/View;Lm1/j0;)V", "Landroid/view/inputmethod/EditorInfo;", "outAttrs", "Landroid/view/inputmethod/InputConnection;", "o", "(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;", "", "r", "()Z", "Ld2/q0;", "value", "Ld2/s;", "imeOptions", "Lkotlin/Function1;", "", "Ld2/i;", "", "onEditCommand", "Ld2/r;", "onImeActionPerformed", "g", "(Ld2/q0;Ld2/s;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "d", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "h", "e", "oldValue", "newValue", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ld2/q0;Ld2/q0;)V", "Ld1/i;", "rect", PhoneLaunchActivity.TAG, "(Ld1/i;)V", "textFieldValue", "Ld2/h0;", "offsetMapping", "Lx1/o0;", "textLayoutResult", "Landroidx/compose/ui/graphics/f1;", "textFieldToRootTransform", "innerTextFieldBounds", "decorationBoxBounds", "b", "(Ld2/q0;Ld2/h0;Lx1/o0;Lkotlin/jvm/functions/Function1;Ld1/i;Ld1/i;)V", "Ld2/u0$a;", "command", Defaults.ABLY_VERSION_PARAM, "(Ld2/u0$a;)V", "s", "u", "visible", "x", "(Z)V", "Landroid/view/View;", "q", "()Landroid/view/View;", "Ld2/u;", "Ljava/util/concurrent/Executor;", "Z", "editorHasFocus", "Lkotlin/jvm/functions/Function1;", "<set-?>", "Ld2/q0;", "getState$ui_release", "()Ld2/q0;", "state", "Ld2/s;", "", "Ljava/lang/ref/WeakReference;", "Ld2/m0;", "i", "Ljava/util/List;", "ics", "Landroid/view/inputmethod/BaseInputConnection;", "j", "Lkotlin/Lazy;", "p", "()Landroid/view/inputmethod/BaseInputConnection;", "baseInputConnection", "Landroid/graphics/Rect;", "k", "Landroid/graphics/Rect;", "focusedRect", "Ld2/e;", "l", "Ld2/e;", "cursorAnchorInfoController", "Lp0/b;", "m", "Lp0/b;", "textInputCommandQueue", "Ljava/lang/Runnable;", "n", "Ljava/lang/Runnable;", "frameCallback", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: d2.u0 */
/* loaded from: classes.dex */
public final class C21180u0 implements InterfaceC21162l0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final View view;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC21179u inputMethodManager;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Executor inputCommandProcessorExecutor;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean editorHasFocus;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public Function1<? super List<? extends InterfaceC21155i>, Unit> onEditCommand;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public Function1<? super C21173r, Unit> onImeActionPerformed;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public TextFieldValue state;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public ImeOptions imeOptions;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public List<WeakReference<InputConnectionC21164m0>> ics;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy baseInputConnection;

    /* renamed from: k, reason: from kotlin metadata */
    public Rect focusedRect;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C21147e cursorAnchorInfoController;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final C59138b<a> textInputCommandQueue;

    /* renamed from: n, reason: from kotlin metadata */
    public Runnable frameCallback;

    /* compiled from: TextInputServiceAndroid.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Ld2/u0$a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: d2.u0$a */
    public enum a {
        StartInput,
        StopInput,
        ShowKeyboard,
        HideKeyboard
    }

    /* compiled from: TextInputServiceAndroid.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: d2.u0$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f73010a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.StartInput.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.StopInput.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.ShowKeyboard.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.HideKeyboard.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f73010a = iArr;
        }
    }

    /* compiled from: TextInputServiceAndroid.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroid/view/inputmethod/BaseInputConnection;", "g", "()Landroid/view/inputmethod/BaseInputConnection;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: d2.u0$c */
    public static final class c extends Lambda implements Function0<BaseInputConnection> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final BaseInputConnection invoke() {
            return new BaseInputConnection(C21180u0.this.getView(), false);
        }
    }

    /* compiled from: TextInputServiceAndroid.android.kt */
    @Metadata(m122959d1 = {"\u0000;\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ?\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001c\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, m122960d2 = {"d2/u0$d", "Ld2/t;", "", "Ld2/i;", "editCommands", "", "d", "(Ljava/util/List;)V", "Ld2/r;", "imeAction", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)V", "Landroid/view/KeyEvent;", "event", "b", "(Landroid/view/KeyEvent;)V", "", "immediate", "monitor", "includeInsertionMarker", "includeCharacterBounds", "includeEditorBounds", "includeLineBounds", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ZZZZZZ)V", "Ld2/m0;", "inputConnection", "e", "(Ld2/m0;)V", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: d2.u0$d */
    public static final class d implements InterfaceC21177t {
        public d() {
        }

        @Override // p166d2.InterfaceC21177t
        /* renamed from: a */
        public void mo62180a(int imeAction) {
            C21180u0.this.onImeActionPerformed.invoke(C21173r.m62145j(imeAction));
        }

        @Override // p166d2.InterfaceC21177t
        /* renamed from: b */
        public void mo62181b(@NotNull KeyEvent event) {
            C21180u0.this.m62199p().sendKeyEvent(event);
        }

        @Override // p166d2.InterfaceC21177t
        /* renamed from: c */
        public void mo62182c(boolean immediate, boolean monitor, boolean includeInsertionMarker, boolean includeCharacterBounds, boolean includeEditorBounds, boolean includeLineBounds) {
            C21180u0.this.cursorAnchorInfoController.m62068b(immediate, monitor, includeInsertionMarker, includeCharacterBounds, includeEditorBounds, includeLineBounds);
        }

        @Override // p166d2.InterfaceC21177t
        /* renamed from: d */
        public void mo62183d(@NotNull List<? extends InterfaceC21155i> editCommands) {
            C21180u0.this.onEditCommand.invoke(editCommands);
        }

        @Override // p166d2.InterfaceC21177t
        /* renamed from: e */
        public void mo62184e(@NotNull InputConnectionC21164m0 inputConnection) {
            int size = C21180u0.this.ics.size();
            for (int i14 = 0; i14 < size; i14++) {
                if (Intrinsics.m123810e(((WeakReference) C21180u0.this.ics.get(i14)).get(), inputConnection)) {
                    C21180u0.this.ics.remove(i14);
                    return;
                }
            }
        }
    }

    public C21180u0(@NotNull View view, @NotNull InterfaceC45863j0 interfaceC45863j0, @NotNull InterfaceC21179u interfaceC21179u, @NotNull Executor executor) {
        this.view = view;
        this.inputMethodManager = interfaceC21179u;
        this.inputCommandProcessorExecutor = executor;
        this.onEditCommand = e.f73013d;
        this.onImeActionPerformed = f.f73014d;
        this.state = new TextFieldValue("", C81433t0.INSTANCE.m257772a(), (C81433t0) null, 4, (DefaultConstructorMarker) null);
        this.imeOptions = ImeOptions.INSTANCE.m62172a();
        this.ics = new ArrayList();
        this.baseInputConnection = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, new c());
        this.cursorAnchorInfoController = new C21147e(interfaceC45863j0, interfaceC21179u);
        this.textInputCommandQueue = new C59138b<>(new a[16], 0);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r3v2, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r3v3, types: [T, java.lang.Boolean] */
    /* renamed from: t */
    public static final void m62196t(a aVar, Ref.ObjectRef<Boolean> objectRef, Ref.ObjectRef<Boolean> objectRef2) {
        int i14 = b.f73010a[aVar.ordinal()];
        if (i14 == 1) {
            ?? r34 = Boolean.TRUE;
            objectRef.f160328d = r34;
            objectRef2.f160328d = r34;
        } else if (i14 == 2) {
            ?? r35 = Boolean.FALSE;
            objectRef.f160328d = r35;
            objectRef2.f160328d = r35;
        } else if ((i14 == 3 || i14 == 4) && !Intrinsics.m123810e(objectRef.f160328d, Boolean.FALSE)) {
            objectRef2.f160328d = Boolean.valueOf(aVar == a.ShowKeyboard);
        }
    }

    /* renamed from: w */
    public static final void m62197w(C21180u0 c21180u0) {
        c21180u0.frameCallback = null;
        c21180u0.m62202s();
    }

    @Override // p166d2.InterfaceC21162l0
    /* renamed from: a */
    public void mo9170a() {
        this.editorHasFocus = false;
        this.onEditCommand = g.f73015d;
        this.onImeActionPerformed = h.f73016d;
        this.focusedRect = null;
        m62204v(a.StopInput);
    }

    @Override // p166d2.InterfaceC21162l0
    /* renamed from: b */
    public void mo9171b(@NotNull TextFieldValue textFieldValue, @NotNull InterfaceC21154h0 offsetMapping, @NotNull TextLayoutResult textLayoutResult, @NotNull Function1<? super C3171f1, Unit> textFieldToRootTransform, @NotNull C21063i innerTextFieldBounds, @NotNull C21063i decorationBoxBounds) {
        this.cursorAnchorInfoController.m62070d(textFieldValue, offsetMapping, textLayoutResult, textFieldToRootTransform, innerTextFieldBounds, decorationBoxBounds);
    }

    @Override // p166d2.InterfaceC21162l0
    /* renamed from: c */
    public void mo9172c(TextFieldValue oldValue, @NotNull TextFieldValue newValue) {
        boolean z14 = (C81433t0.m257760g(this.state.getSelection(), newValue.getSelection()) && Intrinsics.m123810e(this.state.getComposition(), newValue.getComposition())) ? false : true;
        this.state = newValue;
        int size = this.ics.size();
        for (int i14 = 0; i14 < size; i14++) {
            InputConnectionC21164m0 inputConnectionC21164m0 = this.ics.get(i14).get();
            if (inputConnectionC21164m0 != null) {
                inputConnectionC21164m0.m62112f(newValue);
            }
        }
        this.cursorAnchorInfoController.m62067a();
        if (Intrinsics.m123810e(oldValue, newValue)) {
            if (z14) {
                InterfaceC21179u interfaceC21179u = this.inputMethodManager;
                int iM257765l = C81433t0.m257765l(newValue.getSelection());
                int iM257764k = C81433t0.m257764k(newValue.getSelection());
                C81433t0 composition = this.state.getComposition();
                int iM257765l2 = composition != null ? C81433t0.m257765l(composition.getPackedValue()) : -1;
                C81433t0 composition2 = this.state.getComposition();
                interfaceC21179u.mo62186b(iM257765l, iM257764k, iM257765l2, composition2 != null ? C81433t0.m257764k(composition2.getPackedValue()) : -1);
                return;
            }
            return;
        }
        if (oldValue != null && (!Intrinsics.m123810e(oldValue.m62133h(), newValue.m62133h()) || (C81433t0.m257760g(oldValue.getSelection(), newValue.getSelection()) && !Intrinsics.m123810e(oldValue.getComposition(), newValue.getComposition())))) {
            m62203u();
            return;
        }
        int size2 = this.ics.size();
        for (int i15 = 0; i15 < size2; i15++) {
            InputConnectionC21164m0 inputConnectionC21164m02 = this.ics.get(i15).get();
            if (inputConnectionC21164m02 != null) {
                inputConnectionC21164m02.m62113g(this.state, this.inputMethodManager);
            }
        }
    }

    @Override // p166d2.InterfaceC21162l0
    /* renamed from: d */
    public void mo9173d() {
        m62204v(a.StartInput);
    }

    @Override // p166d2.InterfaceC21162l0
    /* renamed from: e */
    public void mo9570e() {
        m62204v(a.HideKeyboard);
    }

    @Override // p166d2.InterfaceC21162l0
    @Deprecated
    /* renamed from: f */
    public void mo9174f(@NotNull C21063i rect) {
        Rect rect2;
        this.focusedRect = new Rect(C38171b.m114355d(rect.m61930o()), C38171b.m114355d(rect.m61933r()), C38171b.m114355d(rect.m61931p()), C38171b.m114355d(rect.m61924i()));
        if (!this.ics.isEmpty() || (rect2 = this.focusedRect) == null) {
            return;
        }
        this.view.requestRectangleOnScreen(new Rect(rect2));
    }

    @Override // p166d2.InterfaceC21162l0
    /* renamed from: g */
    public void mo9175g(@NotNull TextFieldValue value, @NotNull ImeOptions imeOptions, @NotNull Function1<? super List<? extends InterfaceC21155i>, Unit> onEditCommand, @NotNull Function1<? super C21173r, Unit> onImeActionPerformed) {
        this.editorHasFocus = true;
        this.state = value;
        this.imeOptions = imeOptions;
        this.onEditCommand = onEditCommand;
        this.onImeActionPerformed = onImeActionPerformed;
        m62204v(a.StartInput);
    }

    @Override // p166d2.InterfaceC21162l0
    /* renamed from: h */
    public void mo9571h() {
        m62204v(a.ShowKeyboard);
    }

    /* renamed from: o */
    public final InputConnection m62198o(@NotNull EditorInfo outAttrs) {
        if (!this.editorHasFocus) {
            return null;
        }
        C21186x0.m62240h(outAttrs, this.imeOptions, this.state);
        C21186x0.m62241i(outAttrs);
        InputConnectionC21164m0 inputConnectionC21164m0 = new InputConnectionC21164m0(this.state, new d(), this.imeOptions.getAutoCorrect());
        this.ics.add(new WeakReference<>(inputConnectionC21164m0));
        return inputConnectionC21164m0;
    }

    /* renamed from: p */
    public final BaseInputConnection m62199p() {
        return (BaseInputConnection) this.baseInputConnection.getValue();
    }

    @NotNull
    /* renamed from: q, reason: from getter */
    public final View getView() {
        return this.view;
    }

    /* renamed from: r, reason: from getter */
    public final boolean getEditorHasFocus() {
        return this.editorHasFocus;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: s */
    public final void m62202s() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        C59138b<a> c59138b = this.textInputCommandQueue;
        int size = c59138b.getSize();
        if (size > 0) {
            a[] aVarArrM185078p = c59138b.m185078p();
            int i14 = 0;
            do {
                m62196t(aVarArrM185078p[i14], objectRef, objectRef2);
                i14++;
            } while (i14 < size);
        }
        this.textInputCommandQueue.m185073k();
        if (Intrinsics.m123810e(objectRef.f160328d, Boolean.TRUE)) {
            m62203u();
        }
        Boolean bool = (Boolean) objectRef2.f160328d;
        if (bool != null) {
            m62205x(bool.booleanValue());
        }
        if (Intrinsics.m123810e(objectRef.f160328d, Boolean.FALSE)) {
            m62203u();
        }
    }

    /* renamed from: u */
    public final void m62203u() {
        this.inputMethodManager.mo62187c();
    }

    /* renamed from: v */
    public final void m62204v(a command) {
        this.textInputCommandQueue.m185067c(command);
        if (this.frameCallback == null) {
            Runnable runnable = new Runnable() { // from class: d2.t0
                @Override // java.lang.Runnable
                public final void run() {
                    C21180u0.m62197w(this.f72990d);
                }
            };
            this.inputCommandProcessorExecutor.execute(runnable);
            this.frameCallback = runnable;
        }
    }

    /* renamed from: x */
    public final void m62205x(boolean visible) {
        if (visible) {
            this.inputMethodManager.mo62189e();
        } else {
            this.inputMethodManager.mo62188d();
        }
    }

    public /* synthetic */ C21180u0(View view, InterfaceC45863j0 interfaceC45863j0, InterfaceC21179u interfaceC21179u, Executor executor, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, interfaceC45863j0, interfaceC21179u, (i14 & 8) != 0 ? C21186x0.m62236d(Choreographer.getInstance()) : executor);
    }

    public C21180u0(@NotNull View view, @NotNull InterfaceC45863j0 interfaceC45863j0) {
        this(view, interfaceC45863j0, new C21181v(view), null, 8, null);
    }

    /* compiled from: TextInputServiceAndroid.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "Ld2/i;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: d2.u0$e */
    public static final class e extends Lambda implements Function1<List<? extends InterfaceC21155i>, Unit> {

        /* renamed from: d */
        public static final e f73013d = new e();

        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends InterfaceC21155i> list) {
            m62208a(list);
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m62208a(@NotNull List<? extends InterfaceC21155i> list) {
        }
    }

    /* compiled from: TextInputServiceAndroid.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld2/r;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: d2.u0$f */
    public static final class f extends Lambda implements Function1<C21173r, Unit> {

        /* renamed from: d */
        public static final f f73014d = new f();

        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C21173r c21173r) {
            m62209a(c21173r.getValue());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m62209a(int i14) {
        }
    }

    /* compiled from: TextInputServiceAndroid.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "Ld2/i;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: d2.u0$g */
    public static final class g extends Lambda implements Function1<List<? extends InterfaceC21155i>, Unit> {

        /* renamed from: d */
        public static final g f73015d = new g();

        public g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends InterfaceC21155i> list) {
            m62210a(list);
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m62210a(@NotNull List<? extends InterfaceC21155i> list) {
        }
    }

    /* compiled from: TextInputServiceAndroid.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld2/r;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: d2.u0$h */
    public static final class h extends Lambda implements Function1<C21173r, Unit> {

        /* renamed from: d */
        public static final h f73016d = new h();

        public h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C21173r c21173r) {
            m62211a(c21173r.getValue());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m62211a(int i14) {
        }
    }
}
