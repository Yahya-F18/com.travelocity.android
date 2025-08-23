package com.expedia.utils;

import androidx.compose.p019ui.Modifier;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ComposeModifier.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0000\u001a\u00020\u0002¨\u0006\u0003"}, m122960d2 = {"visible", "Landroidx/compose/ui/Modifier;", "", "shopping-store_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ComposeModifierKt {
    @NotNull
    public static final Modifier visible(@NotNull Modifier modifier, boolean z14) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return z14 ? modifier : modifier.then(Invisible.INSTANCE);
    }
}
