package cy2;

import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gy2.C31093a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74589u;

/* compiled from: ChatBotConfigViewModelFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\t*\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcy2/b;", "Landroidx/lifecycle/g1$d;", "Ltz2/u;", "telemetry", "Lgy2/a;", "vacExperienceApiProxy", "<init>", "(Ltz2/u;Lgy2/a;)V", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "b", "Ltz2/u;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lgy2/a;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cy2.b */
/* loaded from: classes2.dex */
public final class C20971b extends C4095g1.d {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74589u telemetry;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C31093a vacExperienceApiProxy;

    public C20971b(@NotNull InterfaceC74589u telemetry, @NotNull C31093a vacExperienceApiProxy) {
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        Intrinsics.checkNotNullParameter(vacExperienceApiProxy, "vacExperienceApiProxy");
        this.telemetry = telemetry;
        this.vacExperienceApiProxy = vacExperienceApiProxy;
    }

    @Override // androidx.view.C4095g1.d, androidx.view.C4095g1.c
    @NotNull
    public <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new C20970a(this.telemetry, this.vacExperienceApiProxy);
    }
}
