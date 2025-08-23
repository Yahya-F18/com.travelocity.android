package p501p1;

import androidx.compose.p019ui.Modifier;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ObserverModifierNode.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a-\u0010\u0006\u001a\u00020\u0004\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001*\u00028\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Landroidx/compose/ui/Modifier$a;", "Lp1/s0;", "T", "Lkotlin/Function0;", "", "block", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier$a;Lkotlin/jvm/functions/Function0;)V", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: p1.t0 */
/* loaded from: classes.dex */
public final class C59301t0 {
    /* renamed from: a */
    public static final <T extends Modifier.AbstractC3066a & InterfaceC59299s0> void m185447a(@NotNull T t14, @NotNull Function0<Unit> function0) {
        C59303u0 ownerScope = t14.getOwnerScope();
        if (ownerScope == null) {
            ownerScope = new C59303u0(t14);
            t14.setOwnerScope$ui_release(ownerScope);
        }
        C59269h.m185272n(t14).getSnapshotObserver().m185483i(ownerScope, C59303u0.INSTANCE.m185462a(), function0);
    }
}
