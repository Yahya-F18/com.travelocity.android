package p764y4;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84060e1;
import xv3.C84137w2;
import xv3.InterfaceC84103o0;

/* compiled from: CloseableCoroutineScope.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0004\u001a\u00020\u0000*\u00020\u0003H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Ly4/a;", "b", "()Ly4/a;", "Lxv3/o0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lxv3/o0;)Ly4/a;", "lifecycle-viewmodel_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: y4.b */
/* loaded from: classes.dex */
public final class C84773b {
    @NotNull
    /* renamed from: a */
    public static final C84772a m266794a(@NotNull InterfaceC84103o0 interfaceC84103o0) {
        Intrinsics.checkNotNullParameter(interfaceC84103o0, "<this>");
        return new C84772a(interfaceC84103o0);
    }

    @NotNull
    /* renamed from: b */
    public static final C84772a m266795b() {
        CoroutineContext coroutineContextMo264643E0;
        try {
            coroutineContextMo264643E0 = C84060e1.m264496c().mo264643E0();
        } catch (IllegalStateException unused) {
            coroutineContextMo264643E0 = EmptyCoroutineContext.f160155d;
        } catch (NotImplementedError unused2) {
            coroutineContextMo264643E0 = EmptyCoroutineContext.f160155d;
        }
        return new C84772a(coroutineContextMo264643E0.plus(C84137w2.m264752b(null, 1, null)));
    }
}
