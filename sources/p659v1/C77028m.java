package p659v1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3523r1;
import androidx.compose.p019ui.platform.C3548x2;
import androidx.compose.p019ui.semantics.AppendedSemanticsElement;
import androidx.compose.p019ui.semantics.ClearAndSetSemanticsElement;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: SemanticsModifier.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a4\u0010\u000b\u001a\u00020\u0003*\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\u000b\u0010\f\u001a*\u0010\r\u001a\u00020\u0003*\u00020\u00032\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0012\u001a\u00020\b*\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\"\u001a\u0010\u0018\u001a\u00060\u0014j\u0002`\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"", "d", "()I", "Landroidx/compose/ui/Modifier;", "", "mergeDescendants", "Lkotlin/Function1;", "Lv1/w;", "", "Lkotlin/ExtensionFunctionType;", "properties", "e", "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/platform/r1;", "Lv1/k;", "semanticsConfiguration", "b", "(Landroidx/compose/ui/platform/r1;Lv1/k;)V", "Ljava/util/concurrent/atomic/AtomicInteger;", "Landroidx/compose/ui/platform/AtomicInt;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/concurrent/atomic/AtomicInteger;", "lastIdentifier", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v1.m */
/* loaded from: classes.dex */
public final class C77028m {

    /* renamed from: a */
    @NotNull
    public static AtomicInteger f312862a = new AtomicInteger(0);

    /* renamed from: b */
    public static final void m241494b(C3523r1 c3523r1, C77026k c77026k) {
        C3548x2 c3548x2M15212b = c3523r1.getProperties();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(c77026k, 10)), 16));
        for (Map.Entry<? extends C77037v<?>, ? extends Object> entry : c77026k) {
            C77037v<?> key = entry.getKey();
            Pair pairM122991a = TuplesKt.m122991a(key.getName(), entry.getValue());
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        c3548x2M15212b.m15356c("properties", linkedHashMap);
    }

    @NotNull
    /* renamed from: c */
    public static final Modifier m241495c(@NotNull Modifier modifier, @NotNull Function1<? super InterfaceC77038w, Unit> function1) {
        return modifier.then(new ClearAndSetSemanticsElement(function1));
    }

    /* renamed from: d */
    public static final int m241496d() {
        return f312862a.addAndGet(1);
    }

    @NotNull
    /* renamed from: e */
    public static final Modifier m241497e(@NotNull Modifier modifier, boolean z14, @NotNull Function1<? super InterfaceC77038w, Unit> function1) {
        return modifier.then(new AppendedSemanticsElement(z14, function1));
    }

    /* renamed from: f */
    public static /* synthetic */ Modifier m241498f(Modifier modifier, boolean z14, Function1 function1, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return m241497e(modifier, z14, function1);
    }
}
