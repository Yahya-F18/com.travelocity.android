package p236fb;

import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import na.C53887i;
import na.C53889k;
import org.jetbrains.annotations.NotNull;

/* compiled from: HttpInterceptor.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lfb/b;", "Lfb/f;", "", "Lfb/e;", "interceptors", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "<init>", "(Ljava/util/List;I)V", "Lna/i;", ReqResponseLog.KEY_REQUEST, "Lna/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lna/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/List;", "b", "I", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fb.b */
/* loaded from: classes12.dex */
public final class C26706b implements InterfaceC26710f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC26709e> interceptors;

    /* renamed from: b, reason: from kotlin metadata */
    public final int index;

    /* JADX WARN: Multi-variable type inference failed */
    public C26706b(@NotNull List<? extends InterfaceC26709e> interceptors, int i14) {
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        this.interceptors = interceptors;
        this.index = i14;
    }

    @Override // p236fb.InterfaceC26710f
    /* renamed from: a */
    public Object mo79203a(@NotNull C53887i c53887i, @NotNull Continuation<? super C53889k> continuation) {
        if (this.index < this.interceptors.size()) {
            return this.interceptors.get(this.index).mo79207a(c53887i, new C26706b(this.interceptors, this.index + 1), continuation);
        }
        throw new IllegalStateException("Check failed.");
    }
}
