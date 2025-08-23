package androidx.compose.p019ui.draw;

import androidx.compose.p019ui.Modifier;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import p226f1.InterfaceC26241c;
import p226f1.InterfaceC26244f;

/* compiled from: DrawModifier.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a*\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a*\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0001¢\u0006\u0002\b\u0004¢\u0006\u0004\b\u000b\u0010\u0007\u001a&\u0010\r\u001a\u00020\f2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0001¢\u0006\u0002\b\u0004¢\u0006\u0004\b\r\u0010\u000e\u001a*\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u0004¢\u0006\u0004\b\u0010\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Lkotlin/Function1;", "Lf1/f;", "", "Lkotlin/ExtensionFunctionType;", "onDraw", "b", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/draw/g;", "Landroidx/compose/ui/draw/k;", "onBuildDrawCache", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/ui/draw/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/draw/e;", "Lf1/c;", "d", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.draw.j */
/* loaded from: classes.dex */
public final class C3082j {
    @NotNull
    /* renamed from: a */
    public static final InterfaceC3077e m12846a(@NotNull Function1<? super C3079g, C3083k> function1) {
        return new C3078f(new C3079g(), function1);
    }

    @NotNull
    /* renamed from: b */
    public static final Modifier m12847b(@NotNull Modifier modifier, @NotNull Function1<? super InterfaceC26244f, Unit> function1) {
        return modifier.then(new DrawBehindElement(function1));
    }

    @NotNull
    /* renamed from: c */
    public static final Modifier m12848c(@NotNull Modifier modifier, @NotNull Function1<? super C3079g, C3083k> function1) {
        return modifier.then(new DrawWithCacheElement(function1));
    }

    @NotNull
    /* renamed from: d */
    public static final Modifier m12849d(@NotNull Modifier modifier, @NotNull Function1<? super InterfaceC26241c, Unit> function1) {
        return modifier.then(new DrawWithContentElement(function1));
    }
}
