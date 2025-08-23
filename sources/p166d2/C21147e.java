package p166d2;

import android.graphics.Matrix;
import android.view.inputmethod.CursorAnchorInfo;
import androidx.compose.p019ui.graphics.C3171f1;
import androidx.compose.p019ui.graphics.C3181i;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p421m1.InterfaceC45863j0;
import p724x1.TextLayoutResult;

/* compiled from: CursorAnchorInfoController.android.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J=\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011JI\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000f0\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u000f¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\"\u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010$R\u0014\u0010&\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010%R\u0016\u0010(\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010'R\u0016\u0010*\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010'R\u0016\u0010\f\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010'R\u0016\u0010\r\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010'R\u0016\u0010\u000e\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010'R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\"\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000f0\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001a\u0010@\u001a\u00020\u00198\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010C\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006E"}, m122960d2 = {"Ld2/e;", "", "Lm1/j0;", "rootPositionCalculator", "Ld2/u;", "inputMethodManager", "<init>", "(Lm1/j0;Ld2/u;)V", "", "immediate", "monitor", "includeInsertionMarker", "includeCharacterBounds", "includeEditorBounds", "includeLineBounds", "", "b", "(ZZZZZZ)V", "Ld2/q0;", "textFieldValue", "Ld2/h0;", "offsetMapping", "Lx1/o0;", "textLayoutResult", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/f1;", "textFieldToRootTransform", "Ld1/i;", "innerTextFieldBounds", "decorationBoxBounds", "d", "(Ld2/q0;Ld2/h0;Lx1/o0;Lkotlin/jvm/functions/Function1;Ld1/i;Ld1/i;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lm1/j0;", "Ld2/u;", "Ljava/lang/Object;", "lock", "Z", "monitorEnabled", "e", "hasPendingImmediateRequest", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "Ld2/q0;", "k", "Lx1/o0;", "l", "Ld2/h0;", "m", "Lkotlin/jvm/functions/Function1;", "n", "Ld1/i;", "o", "Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "p", "Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "builder", "q", "[F", "matrix", "Landroid/graphics/Matrix;", "r", "Landroid/graphics/Matrix;", "androidMatrix", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: d2.e */
/* loaded from: classes.dex */
public final class C21147e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC45863j0 rootPositionCalculator;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC21179u inputMethodManager;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean monitorEnabled;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean hasPendingImmediateRequest;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean includeInsertionMarker;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean includeCharacterBounds;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean includeEditorBounds;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean includeLineBounds;

    /* renamed from: j, reason: from kotlin metadata */
    public TextFieldValue textFieldValue;

    /* renamed from: k, reason: from kotlin metadata */
    public TextLayoutResult textLayoutResult;

    /* renamed from: l, reason: from kotlin metadata */
    public InterfaceC21154h0 offsetMapping;

    /* renamed from: n, reason: from kotlin metadata */
    public C21063i innerTextFieldBounds;

    /* renamed from: o, reason: from kotlin metadata */
    public C21063i decorationBoxBounds;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Object lock = new Object();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public Function1<? super C3171f1, Unit> textFieldToRootTransform = b.f72918d;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final CursorAnchorInfo.Builder builder = new CursorAnchorInfo.Builder();

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final float[] matrix = C3171f1.m13282c(null, 1, null);

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Matrix androidMatrix = new Matrix();

    public C21147e(@NotNull InterfaceC45863j0 interfaceC45863j0, @NotNull InterfaceC21179u interfaceC21179u) {
        this.rootPositionCalculator = interfaceC45863j0;
        this.inputMethodManager = interfaceC21179u;
    }

    /* renamed from: a */
    public final void m62067a() {
        synchronized (this.lock) {
            this.textFieldValue = null;
            this.offsetMapping = null;
            this.textLayoutResult = null;
            this.textFieldToRootTransform = a.f72917d;
            this.innerTextFieldBounds = null;
            this.decorationBoxBounds = null;
            Unit unit = Unit.f159932a;
        }
    }

    /* renamed from: b */
    public final void m62068b(boolean immediate, boolean monitor, boolean includeInsertionMarker, boolean includeCharacterBounds, boolean includeEditorBounds, boolean includeLineBounds) {
        synchronized (this.lock) {
            try {
                this.includeInsertionMarker = includeInsertionMarker;
                this.includeCharacterBounds = includeCharacterBounds;
                this.includeEditorBounds = includeEditorBounds;
                this.includeLineBounds = includeLineBounds;
                if (immediate) {
                    this.hasPendingImmediateRequest = true;
                    if (this.textFieldValue != null) {
                        m62069c();
                    }
                }
                this.monitorEnabled = monitor;
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: c */
    public final void m62069c() {
        if (this.inputMethodManager.mo62185a()) {
            this.textFieldToRootTransform.invoke(C3171f1.m13280a(this.matrix));
            this.rootPositionCalculator.mo14768f(this.matrix);
            C3181i.m13362a(this.androidMatrix, this.matrix);
            InterfaceC21179u interfaceC21179u = this.inputMethodManager;
            CursorAnchorInfo.Builder builder = this.builder;
            TextFieldValue textFieldValue = this.textFieldValue;
            Intrinsics.m123812g(textFieldValue);
            InterfaceC21154h0 interfaceC21154h0 = this.offsetMapping;
            Intrinsics.m123812g(interfaceC21154h0);
            TextLayoutResult textLayoutResult = this.textLayoutResult;
            Intrinsics.m123812g(textLayoutResult);
            Matrix matrix = this.androidMatrix;
            C21063i c21063i = this.innerTextFieldBounds;
            Intrinsics.m123812g(c21063i);
            C21063i c21063i2 = this.decorationBoxBounds;
            Intrinsics.m123812g(c21063i2);
            interfaceC21179u.updateCursorAnchorInfo(C21145d.m62063b(builder, textFieldValue, interfaceC21154h0, textLayoutResult, matrix, c21063i, c21063i2, this.includeInsertionMarker, this.includeCharacterBounds, this.includeEditorBounds, this.includeLineBounds));
            this.hasPendingImmediateRequest = false;
        }
    }

    /* renamed from: d */
    public final void m62070d(@NotNull TextFieldValue textFieldValue, @NotNull InterfaceC21154h0 offsetMapping, @NotNull TextLayoutResult textLayoutResult, @NotNull Function1<? super C3171f1, Unit> textFieldToRootTransform, @NotNull C21063i innerTextFieldBounds, @NotNull C21063i decorationBoxBounds) {
        synchronized (this.lock) {
            try {
                this.textFieldValue = textFieldValue;
                this.offsetMapping = offsetMapping;
                this.textLayoutResult = textLayoutResult;
                this.textFieldToRootTransform = textFieldToRootTransform;
                this.innerTextFieldBounds = innerTextFieldBounds;
                this.decorationBoxBounds = decorationBoxBounds;
                if (this.hasPendingImmediateRequest || this.monitorEnabled) {
                    m62069c();
                }
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* compiled from: CursorAnchorInfoController.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/graphics/f1;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "([F)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: d2.e$a */
    public static final class a extends Lambda implements Function1<C3171f1, Unit> {

        /* renamed from: d */
        public static final a f72917d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3171f1 c3171f1) {
            m62071a(c3171f1.getValues());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m62071a(@NotNull float[] fArr) {
        }
    }

    /* compiled from: CursorAnchorInfoController.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/graphics/f1;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "([F)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: d2.e$b */
    public static final class b extends Lambda implements Function1<C3171f1, Unit> {

        /* renamed from: d */
        public static final b f72918d = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3171f1 c3171f1) {
            m62072a(c3171f1.getValues());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m62072a(@NotNull float[] fArr) {
        }
    }
}
