package p616ta;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Collection;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NormalizedCache.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b&\u0018\u0000 \u00182\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u0003J\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0011R(\u0010\u0017\u001a\u0004\u0018\u00010\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u00008\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, m122960d2 = {"Lta/o;", "Lta/r;", "<init>", "()V", "", "Lta/s;", "records", "Lta/b;", "cacheHeaders", "", "", "g", "(Ljava/util/Collection;Lta/b;)Ljava/util/Set;", "", "e", "cache", "d", "(Lta/o;)Lta/o;", "value", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lta/o;", PhoneLaunchActivity.TAG, "()Lta/o;", "nextCache", "b", "apollo-normalized-cache-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ta.o */
/* loaded from: classes12.dex */
public abstract class AbstractC71950o implements InterfaceC71953r {

    /* renamed from: c */
    @NotNull
    public static final String f288463c = "()^$.*?+{}";

    /* renamed from: a, reason: from kotlin metadata */
    public AbstractC71950o nextCache;

    @NotNull
    /* renamed from: d */
    public final AbstractC71950o m224560d(@NotNull AbstractC71950o cache) {
        Intrinsics.checkNotNullParameter(cache, "cache");
        AbstractC71950o abstractC71950o = this;
        while (true) {
            AbstractC71950o abstractC71950o2 = abstractC71950o.nextCache;
            if (abstractC71950o2 == null) {
                abstractC71950o.nextCache = cache;
                return this;
            }
            Intrinsics.m123812g(abstractC71950o2);
            abstractC71950o = abstractC71950o2;
        }
    }

    /* renamed from: e */
    public abstract void mo224551e();

    /* renamed from: f, reason: from getter */
    public final AbstractC71950o getNextCache() {
        return this.nextCache;
    }

    @NotNull
    /* renamed from: g */
    public abstract Set<String> mo224552g(@NotNull Collection<C71954s> records, @NotNull C71937b cacheHeaders);
}
