package retrofit2;

/* loaded from: classes11.dex */
public interface Callback<T> {
    void onFailure(Call<T> call, Throwable th4);

    void onResponse(Call<T> call, Response<T> response);
}
