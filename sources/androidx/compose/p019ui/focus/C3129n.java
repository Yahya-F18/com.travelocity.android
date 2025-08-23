package androidx.compose.p019ui.focus;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.FocusTargetNode;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FocusModifier.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.focus.n */
/* loaded from: classes.dex */
public final class C3129n {
    @NotNull
    /* renamed from: a */
    public static final Modifier m13031a(@NotNull Modifier modifier) {
        return modifier.then(FocusTargetNode.FocusTargetElement.INSTANCE);
    }
}
