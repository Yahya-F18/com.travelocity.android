package hz2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeepLinkScheme.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m122960d2 = {"Lhz2/c;", "", "<init>", "()V", "Lmd0/u40;", "context", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/u40;)Ljava/lang/String;", "", "", "b", "Ljava/util/Map;", "schemes", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hz2.c */
/* loaded from: classes2.dex */
public final class C33414c {

    /* renamed from: a */
    @NotNull
    public static final C33414c f126050a = new C33414c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Map<Integer, String> schemes = C41077t.m123594n(new Pair(1, "expda"), new Pair(70801, "carrentalsapp"), new Pair(70301, "hptk"), new Pair(70472, "bukr"), new Pair(300000001, "hotelsapp"), new Pair(1140, "hotwireapp"), new Pair(70150, "ltmn"), new Pair(70465, "mret"), new Pair(70201, "obtz"), new Pair(80001, "tvly"), new Pair(9001001, "vrboapp"), new Pair(70125, "wotf"));

    /* renamed from: c */
    public static final int f126052c = 8;

    /* renamed from: a */
    public final String m99016a(@NotNull ContextInput context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return schemes.get(Integer.valueOf(context.getSiteId()));
    }
}
