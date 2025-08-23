package androidx.compose.p019ui.focus;

import androidx.compose.p019ui.Modifier;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FocusRequesterModifier.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/focus/y;", "focusRequester", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/focus/y;)Landroidx/compose/ui/Modifier;", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.focus.z */
/* loaded from: classes.dex */
public final class C3144z {
    @NotNull
    /* renamed from: a */
    public static final Modifier m13102a(@NotNull Modifier modifier, @NotNull C3143y c3143y) {
        return modifier.then(new FocusRequesterElement(c3143y));
    }
}
