package uj0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import uj0.C75804b;

/* compiled from: EgPlatformUrlInfoProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R&\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00070\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m122960d2 = {"Luj0/c;", "", "", "getPath", "()Ljava/lang/String;", "path", "", "Lkotlin/Pair;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "queryParams", "navigation_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uj0.c */
/* loaded from: classes17.dex */
public interface InterfaceC75805c {

    /* compiled from: EgPlatformUrlInfoProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: uj0.c$a */
    public static final class a {
        @NotNull
        /* renamed from: a */
        public static String m237463a(@NotNull InterfaceC75805c interfaceC75805c) {
            C75804b.a aVarM237461c = new C75804b.a().m237461c(StringsKt.m130280D0(interfaceC75805c.getPath(), AgentHeaderCreator.AGENT_DIVIDER));
            Iterator<T> it = interfaceC75805c.mo237462a().iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                aVarM237461c.m237459a((String) pair.m122967a(), (String) pair.m122968b());
            }
            return aVarM237461c.m237460b().toString();
        }
    }

    @NotNull
    /* renamed from: a */
    List<Pair<String, String>> mo237462a();

    @NotNull
    String getPath();
}
