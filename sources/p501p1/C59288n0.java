package p501p1;

import androidx.compose.p019ui.C3069b;
import androidx.compose.p019ui.CombinedModifier;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.node.ModifierNodeElement;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p500p0.C59138b;

/* compiled from: NodeChain.kt */
@Metadata(m122959d1 = {"\u00007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0001\u0012\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a+\u0010\u000b\u001a\u00020\n\"\b\b\u0000\u0010\u0007*\u00020\u0006*\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00000\u000e*\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00000\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\"\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/ui/Modifier$Element;", "prev", "next", "", "d", "(Landroidx/compose/ui/Modifier$Element;Landroidx/compose/ui/Modifier$Element;)I", "Landroidx/compose/ui/Modifier$a;", "T", "Landroidx/compose/ui/node/ModifierNodeElement;", "node", "", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/node/ModifierNodeElement;Landroidx/compose/ui/Modifier$a;)V", "Landroidx/compose/ui/Modifier;", "Lp0/b;", "result", "e", "(Landroidx/compose/ui/Modifier;Lp0/b;)Lp0/b;", "p1/n0$a", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lp1/n0$a;", "SentinelHead", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: p1.n0 */
/* loaded from: classes.dex */
public final class C59288n0 {

    /* renamed from: a */
    @NotNull
    public static final a f235582a;

    /* compiled from: NodeChain.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"p1/n0$a", "Landroidx/compose/ui/Modifier$a;", "", "toString", "()Ljava/lang/String;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: p1.n0$a */
    public static final class a extends Modifier.AbstractC3066a {
        @NotNull
        public String toString() {
            return "<Head>";
        }
    }

    /* compiled from: NodeChain.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/Modifier$Element;", ModuleResponse.JSON_PROPERTY_ELEMENT, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier$Element;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: p1.n0$b */
    public static final class b extends Lambda implements Function1<Modifier.Element, Boolean> {

        /* renamed from: d */
        public final /* synthetic */ C59138b<Modifier.Element> f235583d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C59138b<Modifier.Element> c59138b) {
            super(1);
            this.f235583d = c59138b;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull Modifier.Element element) {
            this.f235583d.m185067c(element);
            return Boolean.TRUE;
        }
    }

    static {
        a aVar = new a();
        aVar.setAggregateChildKindSet$ui_release(-1);
        f235582a = aVar;
    }

    /* renamed from: d */
    public static final int m185379d(@NotNull Modifier.Element element, @NotNull Modifier.Element element2) {
        if (Intrinsics.m123810e(element, element2)) {
            return 2;
        }
        return C3069b.m12794a(element, element2) ? 1 : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public static final C59138b<Modifier.Element> m185380e(Modifier modifier, C59138b<Modifier.Element> c59138b) {
        C59138b c59138b2 = new C59138b(new Modifier[C41123b.m123969g(c59138b.getSize(), 16)], 0);
        c59138b2.m185067c(modifier);
        b bVar = null;
        while (c59138b2.m185082t()) {
            Modifier modifier2 = (Modifier) c59138b2.m185087y(c59138b2.getSize() - 1);
            if (modifier2 instanceof CombinedModifier) {
                CombinedModifier combinedModifier = (CombinedModifier) modifier2;
                c59138b2.m185067c(combinedModifier.getInner());
                c59138b2.m185067c(combinedModifier.getOuter());
            } else if (modifier2 instanceof Modifier.Element) {
                c59138b.m185067c(modifier2);
            } else {
                if (bVar == null) {
                    bVar = new b(c59138b);
                }
                modifier2.all(bVar);
                bVar = bVar;
            }
        }
        return c59138b;
    }

    /* renamed from: f */
    public static final <T extends Modifier.AbstractC3066a> void m185381f(ModifierNodeElement<T> modifierNodeElement, Modifier.AbstractC3066a abstractC3066a) {
        Intrinsics.m123813h(abstractC3066a, "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe");
        modifierNodeElement.update(abstractC3066a);
    }
}
