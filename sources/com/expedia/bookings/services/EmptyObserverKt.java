package com.expedia.bookings.services;

import com.expedia.bookings.data.EmptyResponse;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import io.reactivex.rxjava3.observers.AbstractC35180d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import ws3.InterfaceC80856x;

/* compiled from: EmptyObserver.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\r¨\u0006\u0011"}, m122960d2 = {"Lws3/x;", "Lcom/expedia/bookings/data/EmptyResponse;", "makeEmptyObserver", "()Lws3/x;", "Lio/reactivex/rxjava3/observers/d;", "makeEmptyDisposableSingleObserver", "Lio/reactivex/rxjava3/observers/d;", "getMakeEmptyDisposableSingleObserver", "()Lio/reactivex/rxjava3/observers/d;", "Lretrofit2/Callback;", "emptyResponseCallback", "Lretrofit2/Callback;", "getEmptyResponseCallback", "()Lretrofit2/Callback;", "Lokhttp3/ResponseBody;", "noOpCallback", "getNoOpCallback", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class EmptyObserverKt {

    @NotNull
    private static final AbstractC35180d<EmptyResponse> makeEmptyDisposableSingleObserver = new AbstractC35180d<EmptyResponse>() { // from class: com.expedia.bookings.services.EmptyObserverKt$makeEmptyDisposableSingleObserver$1
        @Override // ws3.InterfaceC80832a0
        public void onError(Throwable e14) {
            Intrinsics.checkNotNullParameter(e14, "e");
        }

        @Override // ws3.InterfaceC80832a0
        public void onSuccess(EmptyResponse t14) {
            Intrinsics.checkNotNullParameter(t14, "t");
        }
    };

    @NotNull
    private static final Callback<EmptyResponse> emptyResponseCallback = new Callback<EmptyResponse>() { // from class: com.expedia.bookings.services.EmptyObserverKt$emptyResponseCallback$1
        @Override // retrofit2.Callback
        public void onFailure(Call<EmptyResponse> call, Throwable t14) {
        }

        @Override // retrofit2.Callback
        public void onResponse(Call<EmptyResponse> call, Response<EmptyResponse> response) {
        }
    };

    @NotNull
    private static final Callback<ResponseBody> noOpCallback = new Callback<ResponseBody>() { // from class: com.expedia.bookings.services.EmptyObserverKt$noOpCallback$1
        @Override // retrofit2.Callback
        public void onFailure(Call<ResponseBody> call, Throwable t14) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(t14, "t");
        }

        @Override // retrofit2.Callback
        public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(response, "response");
        }
    };

    @NotNull
    public static final Callback<EmptyResponse> getEmptyResponseCallback() {
        return emptyResponseCallback;
    }

    @NotNull
    public static final AbstractC35180d<EmptyResponse> getMakeEmptyDisposableSingleObserver() {
        return makeEmptyDisposableSingleObserver;
    }

    @NotNull
    public static final Callback<ResponseBody> getNoOpCallback() {
        return noOpCallback;
    }

    @NotNull
    public static final InterfaceC80856x<EmptyResponse> makeEmptyObserver() {
        return new AbstractC35179c<EmptyResponse>() { // from class: com.expedia.bookings.services.EmptyObserverKt.makeEmptyObserver.1
            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(EmptyResponse t14) {
                Intrinsics.checkNotNullParameter(t14, "t");
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        };
    }
}
