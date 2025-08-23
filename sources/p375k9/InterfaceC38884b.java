package p375k9;

import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import p469o9.AbstractC57179j;
import p469o9.C57178i;
import p509p9.Size;

/* compiled from: Interceptor.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001:\u0001\u0005J\u001b\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0001\u0082\u0002\n\n\u0002\b\u0019\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, m122960d2 = {"Lk9/b;", "", "Lk9/b$a;", Constants.HOTEL_FILTER_CHAIN, "Lo9/j;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lk9/b$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: k9.b */
/* loaded from: classes12.dex */
public interface InterfaceC38884b {

    /* compiled from: Interceptor.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bø\u0001\u0001\u0082\u0002\n\n\u0002\b\u0019\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, m122960d2 = {"Lk9/b$a;", "", "Lo9/i;", ReqResponseLog.KEY_REQUEST, "Lo9/j;", "b", "(Lo9/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lo9/i;", "Lp9/i;", "getSize", "()Lp9/i;", "size", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: k9.b$a */
    public interface a {
        @NotNull
        /* renamed from: a */
        C57178i getRequest();

        /* renamed from: b */
        Object mo116159b(@NotNull C57178i c57178i, @NotNull Continuation<? super AbstractC57179j> continuation);

        @NotNull
        Size getSize();
    }

    /* renamed from: a */
    Object mo31523a(@NotNull a aVar, @NotNull Continuation<? super AbstractC57179j> continuation);
}
