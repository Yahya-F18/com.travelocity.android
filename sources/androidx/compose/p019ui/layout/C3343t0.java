package androidx.compose.p019ui.layout;

import androidx.compose.p019ui.Modifier;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: OnGloballyPositionedModifier.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/w;", "", "onGloballyPositioned", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.layout.t0 */
/* loaded from: classes.dex */
public final class C3343t0 {
    @NotNull
    /* renamed from: a */
    public static final Modifier m14150a(@NotNull Modifier modifier, @NotNull Function1<? super InterfaceC3348w, Unit> function1) {
        return modifier.then(new OnGloballyPositionedElement(function1));
    }
}
