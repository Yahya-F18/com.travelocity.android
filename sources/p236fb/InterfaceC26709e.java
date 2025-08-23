package p236fb;

import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import na.C53887i;
import na.C53889k;
import org.jetbrains.annotations.NotNull;

/* compiled from: HttpInterceptor.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H¦@¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, m122960d2 = {"Lfb/e;", "", "Lna/i;", ReqResponseLog.KEY_REQUEST, "Lfb/f;", Constants.HOTEL_FILTER_CHAIN, "Lna/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lna/i;Lfb/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "dispose", "()V", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fb.e */
/* loaded from: classes12.dex */
public interface InterfaceC26709e {
    /* renamed from: a */
    Object mo79207a(@NotNull C53887i c53887i, @NotNull InterfaceC26710f interfaceC26710f, @NotNull Continuation<? super C53889k> continuation);

    default void dispose() {
    }
}
