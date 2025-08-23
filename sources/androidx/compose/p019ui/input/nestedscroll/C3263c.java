package androidx.compose.p019ui.input.nestedscroll;

import androidx.compose.p019ui.Modifier;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: NestedScrollModifier.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/input/nestedscroll/a;", "connection", "Landroidx/compose/ui/input/nestedscroll/b;", "dispatcher", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/ui/input/nestedscroll/b;)Landroidx/compose/ui/Modifier;", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.input.nestedscroll.c */
/* loaded from: classes.dex */
public final class C3263c {
    @NotNull
    /* renamed from: a */
    public static final Modifier m13849a(@NotNull Modifier modifier, @NotNull InterfaceC3261a interfaceC3261a, C3262b c3262b) {
        return modifier.then(new NestedScrollElement(interfaceC3261a, c3262b));
    }

    /* renamed from: b */
    public static /* synthetic */ Modifier m13850b(Modifier modifier, InterfaceC3261a interfaceC3261a, C3262b c3262b, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            c3262b = null;
        }
        return m13849a(modifier, interfaceC3261a, c3262b);
    }
}
