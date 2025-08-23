package vz2;

import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import na.C53887i;
import na.C53889k;
import org.jetbrains.annotations.NotNull;
import xv3.C84146z;
import xv3.InterfaceC84138x;

/* compiled from: PendingRequest.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\b\u0010\f\u001a\u0004\b\u0006\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lvz2/i;", "", "Lna/i;", ReqResponseLog.KEY_REQUEST, "<init>", "(Lna/i;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lna/i;", "b", "()Lna/i;", "Lxv3/x;", "Lna/k;", "Lxv3/x;", "()Lxv3/x;", "deferred", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vz2.i */
/* loaded from: classes2.dex */
public final class C78638i {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C53887i request;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84138x<C53889k> deferred;

    public C78638i(@NotNull C53887i request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.request = request;
        this.deferred = C84146z.m264773b(null, 1, null);
    }

    @NotNull
    /* renamed from: a */
    public final InterfaceC84138x<C53889k> m246964a() {
        return this.deferred;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final C53887i getRequest() {
        return this.request;
    }
}
