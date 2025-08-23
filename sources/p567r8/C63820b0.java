package p567r8;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p731x8.C81815u;
import p731x8.C81818x;
import p731x8.WorkGenerationalId;

/* compiled from: StartStopToken.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u001b\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0016R \u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lr8/b0;", "", "<init>", "()V", "Lx8/m;", "id", "Lr8/a0;", "d", "(Lx8/m;)Lr8/a0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "", "workSpecId", "", "b", "(Ljava/lang/String;)Ljava/util/List;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx8/m;)Z", "Lx8/u;", "spec", "e", "(Lx8/u;)Lr8/a0;", "Ljava/lang/Object;", "lock", "", "Ljava/util/Map;", "runs", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: r8.b0 */
/* loaded from: classes12.dex */
public final class C63820b0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Object lock = new Object();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Map<WorkGenerationalId, C63818a0> runs = new LinkedHashMap();

    /* renamed from: a */
    public final boolean m198568a(@NotNull WorkGenerationalId id4) {
        boolean zContainsKey;
        Intrinsics.checkNotNullParameter(id4, "id");
        synchronized (this.lock) {
            zContainsKey = this.runs.containsKey(id4);
        }
        return zContainsKey;
    }

    @NotNull
    /* renamed from: b */
    public final List<C63818a0> m198569b(@NotNull String workSpecId) {
        List<C63818a0> listQ1;
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        synchronized (this.lock) {
            try {
                Map<WorkGenerationalId, C63818a0> map = this.runs;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<WorkGenerationalId, C63818a0> entry : map.entrySet()) {
                    if (Intrinsics.m123810e(entry.getKey().getWorkSpecId(), workSpecId)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Iterator it = linkedHashMap.keySet().iterator();
                while (it.hasNext()) {
                    this.runs.remove((WorkGenerationalId) it.next());
                }
                listQ1 = CollectionsKt.m123352q1(linkedHashMap.values());
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return listQ1;
    }

    /* renamed from: c */
    public final C63818a0 m198570c(@NotNull WorkGenerationalId id4) {
        C63818a0 c63818a0Remove;
        Intrinsics.checkNotNullParameter(id4, "id");
        synchronized (this.lock) {
            c63818a0Remove = this.runs.remove(id4);
        }
        return c63818a0Remove;
    }

    @NotNull
    /* renamed from: d */
    public final C63818a0 m198571d(@NotNull WorkGenerationalId id4) {
        C63818a0 c63818a0;
        Intrinsics.checkNotNullParameter(id4, "id");
        synchronized (this.lock) {
            try {
                Map<WorkGenerationalId, C63818a0> map = this.runs;
                C63818a0 c63818a02 = map.get(id4);
                if (c63818a02 == null) {
                    c63818a02 = new C63818a0(id4);
                    map.put(id4, c63818a02);
                }
                c63818a0 = c63818a02;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return c63818a0;
    }

    @NotNull
    /* renamed from: e */
    public final C63818a0 m198572e(@NotNull C81815u spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        return m198571d(C81818x.m259199a(spec));
    }
}
