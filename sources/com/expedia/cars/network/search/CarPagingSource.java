package com.expedia.cars.network.search;

import aw3.InterfaceC5604i;
import com.expedia.cars.data.ServerResponse;
import com.expedia.cars.utils.Navigation;
import com.expedia.cars.utils.ReqResponseLog;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import p401l7.AbstractC43179n0;
import p401l7.PagingState;

/* compiled from: CarPagingSource.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\u0004\b\u0001\u0010\u00032\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0004B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\n\u001a\u0004\u0018\u00010\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\bH&¢\u0006\u0004\b\n\u0010\u000bJ*\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\fH¦@¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00120\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/cars/network/search/CarPagingSource;", "", "T", "R", "Ll7/n0;", "", "<init>", "()V", "Ll7/o0;", "state", "getRefreshKey", "(Ll7/o0;)Ljava/lang/Integer;", "Ll7/n0$a;", Navigation.CAR_SEARCH_PARAMS, "Ll7/n0$b;", "load", "(Ll7/n0$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Law3/i;", "Lcom/expedia/cars/data/ServerResponse;", "getResponse", "()Law3/i;", ReqResponseLog.KEY_RESPONSE, "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class CarPagingSource<T, R> extends AbstractC43179n0<Integer, T> {
    public static final int $stable = 0;

    @Override // p401l7.AbstractC43179n0
    public abstract Integer getRefreshKey(@NotNull PagingState<Integer, T> state);

    @NotNull
    public abstract InterfaceC5604i<ServerResponse<R>> getResponse();

    @Override // p401l7.AbstractC43179n0
    public abstract Object load(@NotNull AbstractC43179n0.a<Integer> aVar, @NotNull Continuation<? super AbstractC43179n0.b<Integer, T>> continuation);
}
