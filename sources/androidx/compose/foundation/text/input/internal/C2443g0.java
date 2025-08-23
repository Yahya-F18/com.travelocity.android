package androidx.compose.foundation.text.input.internal;

import android.graphics.Matrix;
import android.os.Build;
import android.view.inputmethod.CursorAnchorInfo;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p307i2.EnumC33518i;
import p396l2.C42769r;
import p724x1.C81433t0;
import p724x1.TextLayoutResult;

/* compiled from: CursorAnchorInfoBuilder.android.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\u001ax\u0010\u0013\u001a\u00020\u0012*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\rH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a+\u0010\u0017\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a3\u0010\u001b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, m122960d2 = {"Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lx1/t0;", "selection", "composition", "Lx1/o0;", "textLayoutResult", "Landroid/graphics/Matrix;", "matrix", "Ld1/i;", "innerTextFieldBounds", "decorationBoxBounds", "", "includeInsertionMarker", "includeCharacterBounds", "includeEditorBounds", "includeLineBounds", "Landroid/view/inputmethod/CursorAnchorInfo;", "b", "(Landroid/view/inputmethod/CursorAnchorInfo$Builder;Ljava/lang/CharSequence;JLx1/t0;Lx1/o0;Landroid/graphics/Matrix;Ld1/i;Ld1/i;ZZZZ)Landroid/view/inputmethod/CursorAnchorInfo;", "", "selectionStart", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/view/inputmethod/CursorAnchorInfo$Builder;ILx1/o0;Ld1/i;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "startOffset", "endOffset", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/inputmethod/CursorAnchorInfo$Builder;IILx1/o0;Ld1/i;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.input.internal.g0 */
/* loaded from: classes.dex */
public final class C2443g0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0054  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.view.inputmethod.CursorAnchorInfo.Builder m9385a(android.view.inputmethod.CursorAnchorInfo.Builder r14, int r15, int r16, p724x1.TextLayoutResult r17, p165d1.C21063i r18) {
        /*
            r0 = r16
            r1 = r18
            int r2 = r0 - r15
            int r2 = r2 * 4
            float[] r2 = new float[r2]
            x1.k r3 = r17.getMultiParagraph()
            long r4 = p724x1.C81435u0.m257778b(r15, r16)
            r6 = 0
            r3.m257626a(r4, r2, r6)
            r8 = r15
        L17:
            if (r8 >= r0) goto L79
            int r3 = r8 - r15
            int r3 = r3 * 4
            d1.i r4 = new d1.i
            r5 = r2[r3]
            int r6 = r3 + 1
            r6 = r2[r6]
            int r7 = r3 + 2
            r7 = r2[r7]
            int r3 = r3 + 3
            r3 = r2[r3]
            r4.<init>(r5, r6, r7, r3)
            boolean r3 = r1.m61941z(r4)
            float r5 = r4.m61930o()
            float r6 = r4.m61933r()
            boolean r5 = androidx.compose.foundation.text.input.internal.C2475m2.m9551c(r1, r5, r6)
            if (r5 == 0) goto L54
            float r5 = r4.m61931p()
            float r6 = r4.m61924i()
            boolean r5 = androidx.compose.foundation.text.input.internal.C2475m2.m9551c(r1, r5, r6)
            if (r5 != 0) goto L51
            goto L54
        L51:
            r5 = r17
            goto L57
        L54:
            r3 = r3 | 2
            goto L51
        L57:
            i2.i r6 = r5.m257692c(r8)
            i2.i r7 = p307i2.EnumC33518i.Rtl
            if (r6 != r7) goto L61
            r3 = r3 | 4
        L61:
            r13 = r3
            float r9 = r4.m61930o()
            float r10 = r4.m61933r()
            float r11 = r4.m61931p()
            float r12 = r4.m61924i()
            r7 = r14
            r7.addCharacterBounds(r8, r9, r10, r11, r12, r13)
            int r8 = r8 + 1
            goto L17
        L79:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.C2443g0.m9385a(android.view.inputmethod.CursorAnchorInfo$Builder, int, int, x1.o0, d1.i):android.view.inputmethod.CursorAnchorInfo$Builder");
    }

    @NotNull
    /* renamed from: b */
    public static final CursorAnchorInfo m9386b(@NotNull CursorAnchorInfo.Builder builder, @NotNull CharSequence charSequence, long j14, C81433t0 c81433t0, @NotNull TextLayoutResult textLayoutResult, @NotNull Matrix matrix, @NotNull C21063i c21063i, @NotNull C21063i c21063i2, boolean z14, boolean z15, boolean z16, boolean z17) {
        builder.reset();
        builder.setMatrix(matrix);
        int iM257765l = C81433t0.m257765l(j14);
        builder.setSelectionRange(iM257765l, C81433t0.m257764k(j14));
        if (z14) {
            m9387c(builder, iM257765l, textLayoutResult, c21063i);
        }
        if (z15) {
            int iM257765l2 = c81433t0 != null ? C81433t0.m257765l(c81433t0.getPackedValue()) : -1;
            int iM257764k = c81433t0 != null ? C81433t0.m257764k(c81433t0.getPackedValue()) : -1;
            if (iM257765l2 >= 0 && iM257765l2 < iM257764k) {
                builder.setComposingText(iM257765l2, charSequence.subSequence(iM257765l2, iM257764k));
                m9385a(builder, iM257765l2, iM257764k, textLayoutResult, c21063i);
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
    public static final CursorAnchorInfo.Builder m9387c(CursorAnchorInfo.Builder builder, int i14, TextLayoutResult textLayoutResult, C21063i c21063i) {
        if (i14 < 0) {
            return builder;
        }
        C21063i c21063iM257694e = textLayoutResult.m257694e(i14);
        float fM123978p = C41123b.m123978p(c21063iM257694e.m61930o(), 0.0f, C42769r.m134846g(textLayoutResult.getSize()));
        boolean zM9551c = C2475m2.m9551c(c21063i, fM123978p, c21063iM257694e.m61933r());
        boolean zM9551c2 = C2475m2.m9551c(c21063i, fM123978p, c21063iM257694e.m61924i());
        boolean z14 = textLayoutResult.m257692c(i14) == EnumC33518i.Rtl;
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
