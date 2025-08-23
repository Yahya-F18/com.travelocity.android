package qb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.AbstractC74583o;
import vz2.AbstractC78634e;
import w12.EnumC78671a;

/* compiled from: LodgingBatchingUtil.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lqb2/a;", "", "<init>", "()V", "Ltz2/o;", "experimentProvider", "Lvz2/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltz2/o;)Lvz2/e;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qb2.a */
/* loaded from: classes19.dex */
public final class C62186a {

    /* renamed from: a */
    @NotNull
    public static final C62186a f247514a = new C62186a();

    @NotNull
    /* renamed from: a */
    public final AbstractC78634e m193760a(@NotNull AbstractC74583o experimentProvider) {
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        return experimentProvider.resolveExperiment(EnumC78671a.f322391G.getId()).getBucketValue().value() > 0 ? new AbstractC78634e.Key("default-product-details-experience-batch-key") : AbstractC78634e.b.f322201b;
    }
}
