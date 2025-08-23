package p731x8;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: WorkTagDao.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0010\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0003"}, m122960d2 = {"Lx8/z;", "", "Lx8/y;", "workTag", "", "e", "(Lx8/y;)V", "", "id", "b", "(Ljava/lang/String;)V", "", "d", "(Ljava/lang/String;)Ljava/util/List;", "", C20314k.a.f69535g, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/util/Set;)V", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x8.z */
/* loaded from: classes12.dex */
public interface InterfaceC81820z {

    /* compiled from: WorkTagDao.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: x8.z$a */
    public static final class a {
        @Deprecated
        /* renamed from: a */
        public static void m259203a(@NotNull InterfaceC81820z interfaceC81820z, @NotNull String id4, @NotNull Set<String> tags) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(tags, "tags");
            InterfaceC81820z.super.mo259081c(id4, tags);
        }
    }

    /* renamed from: b */
    void mo259080b(@NotNull String id4);

    /* renamed from: c */
    default void mo259081c(@NotNull String id4, @NotNull Set<String> tags) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(tags, "tags");
        Iterator<T> it = tags.iterator();
        while (it.hasNext()) {
            mo259083e(new C81819y((String) it.next(), id4));
        }
    }

    @NotNull
    /* renamed from: d */
    List<String> mo259082d(@NotNull String id4);

    /* renamed from: e */
    void mo259083e(@NotNull C81819y workTag);
}
