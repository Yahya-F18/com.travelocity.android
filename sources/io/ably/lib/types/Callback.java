package io.ably.lib.types;

/* loaded from: classes11.dex */
public interface Callback<T> {

    public static abstract class Map<T, U> implements Callback<T> {
        private final Callback<U> callback;

        public Map(Callback<U> callback) {
            this.callback = callback;
        }

        public abstract U map(T t14);

        @Override // io.ably.lib.types.Callback
        public void onError(ErrorInfo errorInfo) {
            this.callback.onError(errorInfo);
        }

        @Override // io.ably.lib.types.Callback
        public void onSuccess(T t14) {
            this.callback.onSuccess(map(t14));
        }
    }

    void onError(ErrorInfo errorInfo);

    void onSuccess(T t14);
}
