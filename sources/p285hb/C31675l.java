package p285hb;

import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.C46467d;
import ma.InterfaceC46502u0;
import ma.InterfaceC46502u0.a;
import org.jetbrains.annotations.NotNull;

/* compiled from: WsMessage.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lhb/l;", "Lma/u0$a;", "D", "Lhb/a;", "Lma/d;", ReqResponseLog.KEY_REQUEST, "<init>", "(Lma/d;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/d;", "()Lma/d;", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hb.l */
/* loaded from: classes12.dex */
public final class C31675l<D extends InterfaceC46502u0.a> implements InterfaceC31664a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C46467d<D> request;

    public C31675l(@NotNull C46467d<D> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.request = request;
    }

    @NotNull
    /* renamed from: a */
    public final C46467d<D> m94081a() {
        return this.request;
    }
}
