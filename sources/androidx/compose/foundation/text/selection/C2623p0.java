package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.C2649x0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p166d2.CommitTextCommand;
import p166d2.InterfaceC21154h0;
import p166d2.InterfaceC21155i;
import p166d2.SetSelectionCommand;
import p166d2.TextFieldValue;
import p724x1.C81433t0;

/* compiled from: TextPreparedSelection.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ0\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00102\u0019\u0010\u000f\u001a\u0015\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\r0\f¢\u0006\u0002\b\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0000¢\u0006\u0004\b\u0015\u0010\u0014J\u001b\u0010\u0018\u001a\u00020\u0016*\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0011\u0010#\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\"\u0010\u001d¨\u0006$"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/p0;", "Landroidx/compose/foundation/text/selection/b;", "Ld2/q0;", "currentValue", "Ld2/h0;", "offsetMapping", "Landroidx/compose/foundation/text/x0;", "layoutResultProxy", "Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;", "state", "<init>", "(Ld2/q0;Ld2/h0;Landroidx/compose/foundation/text/x0;Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;)V", "Lkotlin/Function1;", "Ld2/i;", "Lkotlin/ExtensionFunctionType;", "or", "", "Y", "(Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "c0", "()Landroidx/compose/foundation/text/selection/p0;", "b0", "", "pagesAmount", "a0", "(Landroidx/compose/foundation/text/x0;I)I", "j", "Ld2/q0;", "getCurrentValue", "()Ld2/q0;", "k", "Landroidx/compose/foundation/text/x0;", "getLayoutResultProxy", "()Landroidx/compose/foundation/text/x0;", "Z", "value", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.selection.p0 */
/* loaded from: classes.dex */
public final class C2623p0 extends AbstractC2594b<C2623p0> {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final TextFieldValue currentValue;

    /* renamed from: k, reason: from kotlin metadata */
    public final C2649x0 layoutResultProxy;

    public C2623p0(@NotNull TextFieldValue textFieldValue, @NotNull InterfaceC21154h0 interfaceC21154h0, C2649x0 c2649x0, @NotNull TextPreparedSelectionState textPreparedSelectionState) {
        super(textFieldValue.getText(), textFieldValue.getSelection(), c2649x0 != null ? c2649x0.getValue() : null, interfaceC21154h0, textPreparedSelectionState, null);
        this.currentValue = textFieldValue;
        this.layoutResultProxy = c2649x0;
    }

    /* renamed from: Y */
    public final List<InterfaceC21155i> m10222Y(@NotNull Function1<? super C2623p0, ? extends InterfaceC21155i> or4) {
        if (!C81433t0.m257761h(getSelection())) {
            return C41063f.m123530q(new CommitTextCommand("", 0), new SetSelectionCommand(C81433t0.m257765l(getSelection()), C81433t0.m257765l(getSelection())));
        }
        InterfaceC21155i interfaceC21155iInvoke = or4.invoke(this);
        if (interfaceC21155iInvoke != null) {
            return C41062e.m123518e(interfaceC21155iInvoke);
        }
        return null;
    }

    @NotNull
    /* renamed from: Z */
    public final TextFieldValue m10223Z() {
        return TextFieldValue.m62127d(this.currentValue, getAnnotatedString(), getSelection(), null, 4, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    /* renamed from: a0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m10224a0(androidx.compose.foundation.text.C2649x0 r6, int r7) {
        /*
            r5 = this;
            androidx.compose.ui.layout.w r0 = r6.getInnerTextFieldCoordinates()
            if (r0 == 0) goto L15
            androidx.compose.ui.layout.w r1 = r6.getDecorationBoxCoordinates()
            r2 = 0
            if (r1 == 0) goto L13
            r3 = 0
            r4 = 2
            d1.i r2 = androidx.compose.p019ui.layout.InterfaceC3348w.m14154O(r1, r0, r3, r4, r2)
        L13:
            if (r2 != 0) goto L1b
        L15:
            d1.i$a r0 = p165d1.C21063i.INSTANCE
            d1.i r2 = r0.m61942a()
        L1b:
            d2.h0 r0 = r5.getOffsetMapping()
            d2.q0 r1 = r5.currentValue
            long r3 = r1.getSelection()
            int r1 = p724x1.C81433t0.m257762i(r3)
            int r0 = r0.mo9798b(r1)
            x1.o0 r1 = r6.getValue()
            d1.i r0 = r1.m257694e(r0)
            float r1 = r0.m61930o()
            float r0 = r0.m61933r()
            long r2 = r2.m61932q()
            float r2 = p165d1.C21067m.m61966g(r2)
            float r7 = (float) r7
            float r2 = r2 * r7
            float r0 = r0 + r2
            d2.h0 r5 = r5.getOffsetMapping()
            x1.o0 r6 = r6.getValue()
            long r0 = p165d1.C21062h.m61909a(r1, r0)
            int r6 = r6.m257712x(r0)
            int r5 = r5.mo9797a(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.C2623p0.m10224a0(androidx.compose.foundation.text.x0, int):int");
    }

    @NotNull
    /* renamed from: b0 */
    public final C2623p0 m10225b0() {
        C2649x0 c2649x0;
        if (m9976w().length() > 0 && (c2649x0 = this.layoutResultProxy) != null) {
            m9953T(m10224a0(c2649x0, 1));
        }
        Intrinsics.m123813h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @NotNull
    /* renamed from: c0 */
    public final C2623p0 m10226c0() {
        C2649x0 c2649x0;
        if (m9976w().length() > 0 && (c2649x0 = this.layoutResultProxy) != null) {
            m9953T(m10224a0(c2649x0, -1));
        }
        Intrinsics.m123813h(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }
}
