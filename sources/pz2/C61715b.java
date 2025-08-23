package pz2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pz2.InterfaceC61717d;

/* compiled from: ExperimentProviderProxy.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u000b\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0005R\"\u0010\u0012\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u0006\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lpz2/b;", "Lpz2/d;", "", "id", "<init>", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getExperimentId", "()Ljava/lang/String;", "setExperimentId", "experimentId", "Lpz2/i;", "b", "Lpz2/i;", "()Lpz2/i;", "setBucketValue", "(Lpz2/i;)V", "bucketValue", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pz2.b */
/* loaded from: classes2.dex */
public final class C61715b implements InterfaceC61717d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public String experimentId;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public EnumC61722i bucketValue;

    public C61715b(@NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        this.experimentId = id4;
        this.bucketValue = EnumC61722i.f245439f;
    }

    @Override // pz2.InterfaceC61717d
    @NotNull
    /* renamed from: a, reason: from getter */
    public EnumC61722i getBucketValue() {
        return this.bucketValue;
    }

    @Override // pz2.InterfaceC61717d
    @NotNull
    public String getExperimentId() {
        return this.experimentId;
    }

    @Override // pz2.InterfaceC61717d
    public boolean isControl() {
        return InterfaceC61717d.a.m192510a(this);
    }

    @Override // pz2.InterfaceC61717d
    public boolean isVariant1() {
        return InterfaceC61717d.a.m192512c(this);
    }

    @Override // pz2.InterfaceC61717d
    public boolean isVariant2() {
        return InterfaceC61717d.a.m192513d(this);
    }

    @Override // pz2.InterfaceC61717d
    public boolean isVariant3() {
        return InterfaceC61717d.a.m192514e(this);
    }
}
