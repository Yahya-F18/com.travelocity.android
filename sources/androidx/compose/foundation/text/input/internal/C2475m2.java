package androidx.compose.foundation.text.input.internal;

import android.graphics.Matrix;
import android.os.Build;
import android.view.inputmethod.CursorAnchorInfo;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p166d2.InterfaceC21154h0;
import p166d2.TextFieldValue;
import p307i2.EnumC33518i;
import p396l2.C42769r;
import p724x1.C81433t0;
import p724x1.TextLayoutResult;

/* compiled from: LegacyCursorAnchorInfoBuilder.android.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0005\u001ak\u0010\u0012\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a3\u0010\u0016\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a;\u0010\u001a\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a#\u0010\u001f\u001a\u00020\f*\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH\u0000¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "Ld2/q0;", "textFieldValue", "Ld2/h0;", "offsetMapping", "Lx1/o0;", "textLayoutResult", "Landroid/graphics/Matrix;", "matrix", "Ld1/i;", "innerTextFieldBounds", "decorationBoxBounds", "", "includeInsertionMarker", "includeCharacterBounds", "includeEditorBounds", "includeLineBounds", "Landroid/view/inputmethod/CursorAnchorInfo;", "b", "(Landroid/view/inputmethod/CursorAnchorInfo$Builder;Ld2/q0;Ld2/h0;Lx1/o0;Landroid/graphics/Matrix;Ld1/i;Ld1/i;ZZZZ)Landroid/view/inputmethod/CursorAnchorInfo;", "", "selectionStart", "d", "(Landroid/view/inputmethod/CursorAnchorInfo$Builder;ILd2/h0;Lx1/o0;Ld1/i;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "startOffset", "endOffset", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/inputmethod/CursorAnchorInfo$Builder;IILd2/h0;Lx1/o0;Ld1/i;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "", "x", "y", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ld1/i;FF)Z", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.input.internal.m2 */
/* loaded from: classes.dex */
public final class C2475m2 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0064  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.view.inputmethod.CursorAnchorInfo.Builder m9549a(android.view.inputmethod.CursorAnchorInfo.Builder r17, int r18, int r19, p166d2.InterfaceC21154h0 r20, p724x1.TextLayoutResult r21, p165d1.C21063i r22) {
        /*
            r0 = r19
            r1 = r20
            r2 = r18
            r3 = r22
            int r4 = r1.mo9798b(r2)
            int r5 = r1.mo9798b(r0)
            int r6 = r5 - r4
            int r6 = r6 * 4
            float[] r6 = new float[r6]
            x1.k r7 = r21.getMultiParagraph()
            long r8 = p724x1.C81435u0.m257778b(r4, r5)
            r5 = 0
            r7.m257626a(r8, r6, r5)
            r11 = r2
        L23:
            if (r11 >= r0) goto L8b
            int r2 = r1.mo9798b(r11)
            int r5 = r2 - r4
            int r5 = r5 * 4
            d1.i r7 = new d1.i
            r8 = r6[r5]
            int r9 = r5 + 1
            r9 = r6[r9]
            int r10 = r5 + 2
            r10 = r6[r10]
            int r5 = r5 + 3
            r5 = r6[r5]
            r7.<init>(r8, r9, r10, r5)
            boolean r5 = r3.m61941z(r7)
            float r8 = r7.m61930o()
            float r9 = r7.m61933r()
            boolean r8 = m9551c(r3, r8, r9)
            if (r8 == 0) goto L64
            float r8 = r7.m61931p()
            float r9 = r7.m61924i()
            boolean r8 = m9551c(r3, r8, r9)
            if (r8 != 0) goto L61
            goto L64
        L61:
            r8 = r21
            goto L67
        L64:
            r5 = r5 | 2
            goto L61
        L67:
            i2.i r2 = r8.m257692c(r2)
            i2.i r9 = p307i2.EnumC33518i.Rtl
            if (r2 != r9) goto L71
            r5 = r5 | 4
        L71:
            r16 = r5
            float r12 = r7.m61930o()
            float r13 = r7.m61933r()
            float r14 = r7.m61931p()
            float r15 = r7.m61924i()
            r10 = r17
            r10.addCharacterBounds(r11, r12, r13, r14, r15, r16)
            int r11 = r11 + 1
            goto L23
        L8b:
            return r17
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.C2475m2.m9549a(android.view.inputmethod.CursorAnchorInfo$Builder, int, int, d2.h0, x1.o0, d1.i):android.view.inputmethod.CursorAnchorInfo$Builder");
    }

    @NotNull
    /* renamed from: b */
    public static final CursorAnchorInfo m9550b(@NotNull CursorAnchorInfo.Builder builder, @NotNull TextFieldValue textFieldValue, @NotNull InterfaceC21154h0 interfaceC21154h0, @NotNull TextLayoutResult textLayoutResult, @NotNull Matrix matrix, @NotNull C21063i c21063i, @NotNull C21063i c21063i2, boolean z14, boolean z15, boolean z16, boolean z17) {
        builder.reset();
        builder.setMatrix(matrix);
        int iM257765l = C81433t0.m257765l(textFieldValue.getSelection());
        builder.setSelectionRange(iM257765l, C81433t0.m257764k(textFieldValue.getSelection()));
        if (z14) {
            m9552d(builder, iM257765l, interfaceC21154h0, textLayoutResult, c21063i);
        }
        if (z15) {
            C81433t0 composition = textFieldValue.getComposition();
            int iM257765l2 = composition != null ? C81433t0.m257765l(composition.getPackedValue()) : -1;
            C81433t0 composition2 = textFieldValue.getComposition();
            int iM257764k = composition2 != null ? C81433t0.m257764k(composition2.getPackedValue()) : -1;
            if (iM257765l2 >= 0 && iM257765l2 < iM257764k) {
                builder.setComposingText(iM257765l2, textFieldValue.m62133h().subSequence(iM257765l2, iM257764k));
                m9549a(builder, iM257765l2, iM257764k, interfaceC21154h0, textLayoutResult, c21063i);
            }
        }
        int i14 = Build.VERSION.SDK_INT;
        if (i14 >= 33 && z16) {
            C2428d0.m9239a(builder, c21063i2);
        }
        if (i14 >= 34 && z17) {
            C2438f0.m9305a(builder, textLayoutResult, c21063i);
        }
        return builder.build();
    }

    /* renamed from: c */
    public static final boolean m9551c(@NotNull C21063i c21063i, float f14, float f15) {
        float fM61930o = c21063i.m61930o();
        if (f14 > c21063i.m61931p() || fM61930o > f14) {
            return false;
        }
        return f15 <= c21063i.m61924i() && c21063i.m61933r() <= f15;
    }

    /* renamed from: d */
    public static final CursorAnchorInfo.Builder m9552d(CursorAnchorInfo.Builder builder, int i14, InterfaceC21154h0 interfaceC21154h0, TextLayoutResult textLayoutResult, C21063i c21063i) {
        if (i14 < 0) {
            return builder;
        }
        int iMo9798b = interfaceC21154h0.mo9798b(i14);
        C21063i c21063iM257694e = textLayoutResult.m257694e(iMo9798b);
        float fM123978p = C41123b.m123978p(c21063iM257694e.m61930o(), 0.0f, C42769r.m134846g(textLayoutResult.getSize()));
        boolean zM9551c = m9551c(c21063i, fM123978p, c21063iM257694e.m61933r());
        boolean zM9551c2 = m9551c(c21063i, fM123978p, c21063iM257694e.m61924i());
        boolean z14 = textLayoutResult.m257692c(iMo9798b) == EnumC33518i.Rtl;
        int i15 = (zM9551c || zM9551c2) ? 1 : 0;
        if (!zM9551c || !zM9551c2) {
            i15 |= 2;
        }
        if (z14) {
            i15 |= 4;
        }
        builder.setInsertionMarkerLocation(fM123978p, c21063iM257694e.m61933r(), c21063iM257694e.m61924i(), c21063iM257694e.m61924i(), i15);
        return builder;
    }
}
