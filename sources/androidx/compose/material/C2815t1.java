package androidx.compose.material;

import androidx.compose.p019ui.Modifier;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.C42760i;

/* compiled from: InteractiveComponentSize.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\"&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038GX\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b\"&\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038GX\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\u0006\u0012\u0004\b\r\u0010\n\u001a\u0004\b\f\u0010\b\"\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "d", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "Ln0/u1;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/u1;", "b", "()Ln0/u1;", "getLocalMinimumInteractiveComponentEnforcement$annotations", "()V", "LocalMinimumInteractiveComponentEnforcement", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getLocalMinimumTouchTargetEnforcement$annotations", "LocalMinimumTouchTargetEnforcement", "Ll2/k;", "J", "minimumInteractiveComponentSize", "material_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.t1 */
/* loaded from: classes.dex */
public final class C2815t1 {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<Boolean> f15495a;

    /* renamed from: b */
    @NotNull
    public static final AbstractC53500u1<Boolean> f15496b;

    /* renamed from: c */
    public static final long f15497c;

    /* compiled from: InteractiveComponentSize.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.t1$a */
    public static final class a extends Lambda implements Function0<Boolean> {

        /* renamed from: d */
        public static final a f15498d = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            return Boolean.TRUE;
        }
    }

    static {
        AbstractC53500u1<Boolean> abstractC53500u1M167590f = C53482q.m167590f(a.f15498d);
        f15495a = abstractC53500u1M167590f;
        f15496b = abstractC53500u1M167590f;
        float f14 = 48;
        f15497c = C42760i.m134774b(C42759h.m134762p(f14), C42759h.m134762p(f14));
    }

    @NotNull
    /* renamed from: b */
    public static final AbstractC53500u1<Boolean> m11189b() {
        return f15495a;
    }

    @NotNull
    /* renamed from: c */
    public static final AbstractC53500u1<Boolean> m11190c() {
        return f15496b;
    }

    @NotNull
    /* renamed from: d */
    public static final Modifier m11191d(@NotNull Modifier modifier) {
        return modifier.then(MinimumInteractiveModifier.INSTANCE);
    }
}
