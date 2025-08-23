package androidx.compose.foundation.text.input.internal;

import android.graphics.Matrix;
import android.view.inputmethod.CursorAnchorInfo;
import androidx.compose.p019ui.graphics.C3171f1;
import androidx.compose.p019ui.graphics.C3181i;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p166d2.InterfaceC21154h0;
import p166d2.TextFieldValue;
import p724x1.TextLayoutResult;

/* compiled from: LegacyCursorAnchorInfoController.android.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ=\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J5\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010\u001fR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\"R\u0014\u0010$\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010#R\u0016\u0010&\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010%R\u0016\u0010(\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010%R\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010%R\u0016\u0010\u000e\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010%R\u0016\u0010\u000f\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010%R\u0016\u0010\u0010\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010%R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00104R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001a\u0010<\u001a\u00020\u00038\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006A"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/n2;", "", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/f1;", "", "localToScreen", "Landroidx/compose/foundation/text/input/internal/i2;", "inputMethodManager", "<init>", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/input/internal/i2;)V", "", "immediate", "monitor", "includeInsertionMarker", "includeCharacterBounds", "includeEditorBounds", "includeLineBounds", "b", "(ZZZZZZ)V", "Ld2/q0;", "textFieldValue", "Ld2/h0;", "offsetMapping", "Lx1/o0;", "textLayoutResult", "Ld1/i;", "innerTextFieldBounds", "decorationBoxBounds", "d", "(Ld2/q0;Ld2/h0;Lx1/o0;Ld1/i;Ld1/i;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/jvm/functions/Function1;", "Landroidx/compose/foundation/text/input/internal/i2;", "Ljava/lang/Object;", "lock", "Z", "monitorEnabled", "e", "hasPendingImmediateRequest", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "Ld2/q0;", "k", "Lx1/o0;", "l", "Ld2/h0;", "m", "Ld1/i;", "n", "Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "o", "Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "builder", "p", "[F", "matrix", "Landroid/graphics/Matrix;", "q", "Landroid/graphics/Matrix;", "androidMatrix", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.input.internal.n2 */
/* loaded from: classes.dex */
public final class C2480n2 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<C3171f1, Unit> localToScreen;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2455i2 inputMethodManager;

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

    /* renamed from: m, reason: from kotlin metadata */
    public C21063i innerTextFieldBounds;

    /* renamed from: n, reason: from kotlin metadata */
    public C21063i decorationBoxBounds;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Object lock = new Object();

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final CursorAnchorInfo.Builder builder = new CursorAnchorInfo.Builder();

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final float[] matrix = C3171f1.m13282c(null, 1, null);

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Matrix androidMatrix = new Matrix();

    /* JADX WARN: Multi-variable type inference failed */
    public C2480n2(@NotNull Function1<? super C3171f1, Unit> function1, @NotNull InterfaceC2455i2 interfaceC2455i2) {
        this.localToScreen = function1;
        this.inputMethodManager = interfaceC2455i2;
    }

    /* renamed from: a */
    public final void m9562a() {
        synchronized (this.lock) {
            this.textFieldValue = null;
            this.offsetMapping = null;
            this.textLayoutResult = null;
            this.innerTextFieldBounds = null;
            this.decorationBoxBounds = null;
            Unit unit = Unit.f159932a;
        }
    }

    /* renamed from: b */
    public final void m9563b(boolean immediate, boolean monitor, boolean includeInsertionMarker, boolean includeCharacterBounds, boolean includeEditorBounds, boolean includeLineBounds) {
        synchronized (this.lock) {
            try {
                this.includeInsertionMarker = includeInsertionMarker;
                this.includeCharacterBounds = includeCharacterBounds;
                this.includeEditorBounds = includeEditorBounds;
                this.includeLineBounds = includeLineBounds;
                if (immediate) {
                    this.hasPendingImmediateRequest = true;
                    if (this.textFieldValue != null) {
                        m9564c();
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
    public final void m9564c() {
        if (!this.inputMethodManager.mo9429a() || this.textFieldValue == null || this.offsetMapping == null || this.textLayoutResult == null || this.innerTextFieldBounds == null || this.decorationBoxBounds == null) {
            return;
        }
        C3171f1.m13287h(this.matrix);
        this.localToScreen.invoke(C3171f1.m13280a(this.matrix));
        float[] fArr = this.matrix;
        C21063i c21063i = this.decorationBoxBounds;
        Intrinsics.m123812g(c21063i);
        float f14 = -c21063i.m61930o();
        C21063i c21063i2 = this.decorationBoxBounds;
        Intrinsics.m123812g(c21063i2);
        C3171f1.m13295p(fArr, f14, -c21063i2.m61933r(), 0.0f);
        C3181i.m13362a(this.androidMatrix, this.matrix);
        InterfaceC2455i2 interfaceC2455i2 = this.inputMethodManager;
        CursorAnchorInfo.Builder builder = this.builder;
        TextFieldValue textFieldValue = this.textFieldValue;
        Intrinsics.m123812g(textFieldValue);
        InterfaceC21154h0 interfaceC21154h0 = this.offsetMapping;
        Intrinsics.m123812g(interfaceC21154h0);
        TextLayoutResult textLayoutResult = this.textLayoutResult;
        Intrinsics.m123812g(textLayoutResult);
        Matrix matrix = this.androidMatrix;
        C21063i c21063i3 = this.innerTextFieldBounds;
        Intrinsics.m123812g(c21063i3);
        C21063i c21063i4 = this.decorationBoxBounds;
        Intrinsics.m123812g(c21063i4);
        interfaceC2455i2.updateCursorAnchorInfo(C2475m2.m9550b(builder, textFieldValue, interfaceC21154h0, textLayoutResult, matrix, c21063i3, c21063i4, this.includeInsertionMarker, this.includeCharacterBounds, this.includeEditorBounds, this.includeLineBounds));
        this.hasPendingImmediateRequest = false;
    }

    /* renamed from: d */
    public final void m9565d(@NotNull TextFieldValue textFieldValue, @NotNull InterfaceC21154h0 offsetMapping, @NotNull TextLayoutResult textLayoutResult, @NotNull C21063i innerTextFieldBounds, @NotNull C21063i decorationBoxBounds) {
        synchronized (this.lock) {
            try {
                this.textFieldValue = textFieldValue;
                this.offsetMapping = offsetMapping;
                this.textLayoutResult = textLayoutResult;
                this.innerTextFieldBounds = innerTextFieldBounds;
                this.decorationBoxBounds = decorationBoxBounds;
                if (this.hasPendingImmediateRequest || this.monitorEnabled) {
                    m9564c();
                }
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
