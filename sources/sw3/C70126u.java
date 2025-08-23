package sw3;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tw3.C74338j0;
import uw3.AbstractC76757e;
import uw3.C76759g;

/* compiled from: Json.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lsw3/u;", "Lsw3/b;", "Lsw3/g;", "configuration", "Luw3/e;", "module", "<init>", "(Lsw3/g;Luw3/e;)V", "", "h", "()V", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sw3.u */
/* loaded from: classes11.dex */
public final class C70126u extends AbstractC70099b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C70126u(@NotNull JsonConfiguration configuration, @NotNull AbstractC76757e module) {
        super(configuration, module, null);
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(module, "module");
        m218834h();
    }

    /* renamed from: h */
    public final void m218834h() {
        if (Intrinsics.m123810e(getSerializersModule(), C76759g.m240498a())) {
            return;
        }
        getSerializersModule().mo240485a(new C74338j0(getConfiguration().getUseArrayPolymorphism(), getConfiguration().getClassDiscriminator()));
    }
}
