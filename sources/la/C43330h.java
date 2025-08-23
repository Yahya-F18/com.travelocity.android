package la;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.C46467d;
import ma.InterfaceC46492p0;
import ma.InterfaceC46502u0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConflatedResponses.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a'\u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\".\u0010\r\u001a\u00020\u0002\"\b\b\u0000\u0010\u0007*\u00020\u0006*\b\u0012\u0004\u0012\u00028\u00000\b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, m122960d2 = {"T", "Lma/p0;", "", "conflateResponses", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/p0;Z)Ljava/lang/Object;", "Lma/u0$a;", "D", "Lma/d;", "b", "(Lma/d;)Z", "getConflateFetchPolicyInterceptorResponses$annotations", "(Lma/d;)V", "conflateFetchPolicyInterceptorResponses", "apollo-runtime_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: la.h */
/* loaded from: classes12.dex */
public final class C43330h {
    @Deprecated
    /* renamed from: a */
    public static final <T> T m136726a(@NotNull InterfaceC46492p0<T> interfaceC46492p0, boolean z14) {
        Intrinsics.checkNotNullParameter(interfaceC46492p0, "<this>");
        return interfaceC46492p0.mo136633a(new C43329g(z14));
    }

    /* renamed from: b */
    public static final <D extends InterfaceC46502u0.a> boolean m136727b(@NotNull C46467d<D> c46467d) {
        Intrinsics.checkNotNullParameter(c46467d, "<this>");
        C43329g c43329g = (C43329g) c46467d.getExecutionContext().mo146420b(C43329g.INSTANCE);
        if (c43329g != null) {
            return c43329g.getConflateResponses();
        }
        return false;
    }
}
