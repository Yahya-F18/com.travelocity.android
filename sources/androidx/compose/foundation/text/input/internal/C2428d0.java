package androidx.compose.foundation.text.input.internal;

import android.view.inputmethod.CursorAnchorInfo;
import androidx.compose.p019ui.graphics.C3217r1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;

/* compiled from: LegacyCursorAnchorInfoBuilder.android.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/d0;", "", "<init>", "()V", "Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "builder", "Ld1/i;", "decorationBoxBounds", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/inputmethod/CursorAnchorInfo$Builder;Ld1/i;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.input.internal.d0 */
/* loaded from: classes.dex */
public final class C2428d0 {

    /* renamed from: a */
    @NotNull
    public static final C2428d0 f12577a = new C2428d0();

    @JvmStatic
    @NotNull
    /* renamed from: a */
    public static final CursorAnchorInfo.Builder m9239a(@NotNull CursorAnchorInfo.Builder builder, @NotNull C21063i decorationBoxBounds) {
        return builder.setEditorBoundsInfo(C2423c0.m9230a().setEditorBounds(C3217r1.m13553c(decorationBoxBounds)).setHandwritingBounds(C3217r1.m13553c(decorationBoxBounds)).build());
    }
}
