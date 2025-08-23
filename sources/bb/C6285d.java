package bb;

import aw3.InterfaceC5604i;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.C46467d;
import ma.C46469e;
import ma.InterfaceC46502u0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ApolloInterceptor.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\r\"\b\b\u0000\u0010\n*\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lbb/d;", "Lbb/b;", "", "Lbb/a;", "interceptors", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "<init>", "(Ljava/util/List;I)V", "Lma/u0$a;", "D", "Lma/d;", ReqResponseLog.KEY_REQUEST, "Law3/i;", "Lma/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/d;)Law3/i;", "Ljava/util/List;", "b", "I", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bb.d */
/* loaded from: classes12.dex */
public final class C6285d implements InterfaceC6283b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC6282a> interceptors;

    /* renamed from: b, reason: from kotlin metadata */
    public final int index;

    /* JADX WARN: Multi-variable type inference failed */
    public C6285d(@NotNull List<? extends InterfaceC6282a> interceptors, int i14) {
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        this.interceptors = interceptors;
        this.index = i14;
    }

    @Override // bb.InterfaceC6283b
    @NotNull
    /* renamed from: a */
    public <D extends InterfaceC46502u0.a> InterfaceC5604i<C46469e<D>> mo27580a(@NotNull C46467d<D> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (this.index < this.interceptors.size()) {
            return this.interceptors.get(this.index).intercept(request, new C6285d(this.interceptors, this.index + 1));
        }
        throw new IllegalStateException("Check failed.");
    }
}
