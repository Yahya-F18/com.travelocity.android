package kotlin.test;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import java.util.ServiceLoader;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AsserterLookup.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\"\"\u0010\u0005\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, m122960d2 = {"", "Lkotlin/test/AsserterContributor;", "kotlin.jvm.PlatformType", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "contributors", "kotlin-test"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class AsserterLookupKt {

    /* renamed from: a */
    @NotNull
    public static final List<AsserterContributor> f164300a;

    static {
        ServiceLoader serviceLoaderLoad = ServiceLoader.load(AsserterContributor.class);
        Intrinsics.checkNotNullExpressionValue(serviceLoaderLoad, "load(...)");
        f164300a = CollectionsKt.m123352q1(serviceLoaderLoad);
    }
}
