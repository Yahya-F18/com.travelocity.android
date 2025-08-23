package androidx.compose.foundation.text.input.internal;

import android.view.inputmethod.EditorInfo;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41081x;
import org.jetbrains.annotations.NotNull;

/* compiled from: EditorInfo.android.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/u0;", "", "<init>", "()V", "Landroid/view/inputmethod/EditorInfo;", "editorInfo", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/inputmethod/EditorInfo;)V", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.input.internal.u0 */
/* loaded from: classes.dex */
public final class C2543u0 {

    /* renamed from: a */
    @NotNull
    public static final C2543u0 f13042a = new C2543u0();

    /* renamed from: a */
    public final void m9747a(@NotNull EditorInfo editorInfo) {
        editorInfo.setSupportedHandwritingGestures(C41063f.m123530q(C2468l0.m9533a(), C2488p0.m9577a(), C2473m0.m9547a(), C2478n0.m9560a(), C2492q0.m9589a(), C2496r0.m9610a(), C2500s0.m9613a()));
        editorInfo.setSupportedHandwritingGesturePreviews(C41081x.m123634j(C2468l0.m9533a(), C2488p0.m9577a(), C2473m0.m9547a(), C2478n0.m9560a()));
    }
}
