package io.ably.lib.http;

import io.ably.lib.http.HttpConstants;
import io.ably.lib.http.HttpCore;
import io.ably.lib.types.AblyException;
import io.ably.lib.types.Callback;
import io.ably.lib.types.ErrorInfo;
import io.ably.lib.types.Param;
import io.ably.lib.util.Log;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Locale;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p309i4.C33623b;

/* loaded from: classes11.dex */
public class HttpScheduler implements AutoCloseable {
    protected static final String TAG = "io.ably.lib.http.HttpScheduler";
    private final CloseableExecutor executor;
    private final HttpCore httpCore;

    public class AblyRequestWithFallback<T> extends AsyncRequest<T> {
        private final String path;
        private final boolean requireAblyAuth;

        private String extendMessage(String str) {
            return Param.getFirst(this.params, "request_id") == null ? str : String.format(Locale.ROOT, "%s request_id=%s", str, Param.getFirst(this.params, "request_id"));
        }

        @Override // java.lang.Runnable
        public void run() {
            String preferredHost = HttpScheduler.this.httpCore.hosts.getPreferredHost();
            int i14 = HttpScheduler.this.httpCore.hosts.fallbackHostsRemaining(preferredHost) > 0 ? HttpScheduler.this.httpCore.options.httpMaxRetryCount : 0;
            while (!this.isCancelled) {
                try {
                    T tHttpExecuteWithRetry = httpExecuteWithRetry(preferredHost, this.path, this.requireAblyAuth);
                    this.result = tHttpExecuteWithRetry;
                    setResult(tHttpExecuteWithRetry);
                    HttpScheduler.this.httpCore.hosts.setPreferredHost(preferredHost, true);
                } catch (AblyException.HostFailedException e14) {
                    try {
                        i14--;
                        if (i14 < 0) {
                            ErrorInfo errorInfo = e14.errorInfo;
                            errorInfo.message = extendMessage(errorInfo.message);
                            setError(e14.errorInfo);
                        } else {
                            String str = HttpScheduler.TAG;
                            Log.m104744d(str, extendMessage("Connection failed to host `" + preferredHost + "`. Searching for new host..."));
                            preferredHost = HttpScheduler.this.httpCore.hosts.getFallback(preferredHost);
                            if (preferredHost == null) {
                                ErrorInfo errorInfo2 = e14.errorInfo;
                                errorInfo2.message = extendMessage(errorInfo2.message);
                                setError(e14.errorInfo);
                            } else {
                                Log.m104744d(str, extendMessage("Switched to `" + preferredHost + "`."));
                                disposeConnection();
                            }
                        }
                    } catch (Throwable th4) {
                        disposeConnection();
                        throw th4;
                    }
                } catch (AblyException e15) {
                    ErrorInfo errorInfo3 = e15.errorInfo;
                    errorInfo3.message = extendMessage(errorInfo3.message);
                    setError(e15.errorInfo);
                }
                disposeConnection();
                return;
            }
        }

        private AblyRequestWithFallback(String str, String str2, Param[] paramArr, Param[] paramArr2, HttpCore.RequestBody requestBody, HttpCore.ResponseHandler<T> responseHandler, boolean z14, Callback<T> callback) {
            super(str2, paramArr, paramArr2, requestBody, responseHandler, callback);
            this.path = str;
            this.requireAblyAuth = z14;
        }
    }

    public class AblyRequestWithRetry<T> extends AsyncRequest<T> {
        private final String host;
        private final String path;
        private final Boolean requireAblyAuth;

        @Override // java.lang.Runnable
        public void run() {
            try {
                T tHttpExecuteWithRetry = httpExecuteWithRetry(this.host, this.path, this.requireAblyAuth.booleanValue());
                this.result = tHttpExecuteWithRetry;
                setResult(tHttpExecuteWithRetry);
            } catch (AblyException e14) {
                setError(e14.errorInfo);
            } finally {
                disposeConnection();
            }
        }

        private AblyRequestWithRetry(String str, String str2, String str3, Param[] paramArr, Param[] paramArr2, HttpCore.RequestBody requestBody, HttpCore.ResponseHandler<T> responseHandler, boolean z14, Callback<T> callback) {
            super(str3, paramArr, paramArr2, requestBody, responseHandler, callback);
            this.host = str;
            this.path = str2;
            this.requireAblyAuth = Boolean.valueOf(z14);
        }
    }

    public abstract class AsyncRequest<T> implements Future<T>, Runnable {
        protected final Callback<T> callback;
        protected HttpURLConnection conn;
        protected ErrorInfo err;
        protected final Param[] headers;
        protected boolean isCancelled;
        protected boolean isDone;
        protected final String method;
        protected final Param[] params;
        protected final HttpCore.RequestBody requestBody;
        protected final HttpCore.ResponseHandler<T> responseHandler;
        protected T result;

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z14) {
            this.isCancelled = true;
            return disposeConnection();
        }

        public synchronized boolean disposeConnection() {
            boolean z14;
            HttpURLConnection httpURLConnection = this.conn;
            z14 = httpURLConnection != null;
            if (z14) {
                httpURLConnection.disconnect();
                this.conn = null;
            }
            return z14;
        }

        @Override // java.util.concurrent.Future
        public T get() throws ExecutionException, InterruptedException {
            synchronized (this) {
                while (!this.isDone) {
                    try {
                        wait();
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                if (this.err != null) {
                    throw new ExecutionException(AblyException.fromErrorInfo(this.err));
                }
            }
            return this.result;
        }

        public T httpExecuteWithRetry(URL url) throws AblyException {
            return (T) HttpScheduler.this.httpCore.httpExecuteWithRetry(url, this.method, this.headers, this.requestBody, this.responseHandler, false);
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.isCancelled;
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.isDone;
        }

        public void setError(ErrorInfo errorInfo) {
            synchronized (this) {
                this.err = errorInfo;
                this.isDone = true;
                notifyAll();
            }
            Callback<T> callback = this.callback;
            if (callback != null) {
                callback.onError(errorInfo);
            }
        }

        public void setResult(T t14) {
            synchronized (this) {
                this.result = t14;
                this.isDone = true;
                notifyAll();
            }
            Callback<T> callback = this.callback;
            if (callback != null) {
                callback.onSuccess(t14);
            }
        }

        private AsyncRequest(String str, Param[] paramArr, Param[] paramArr2, HttpCore.RequestBody requestBody, HttpCore.ResponseHandler<T> responseHandler, Callback<T> callback) {
            this.isCancelled = false;
            this.isDone = false;
            this.method = str;
            this.headers = paramArr;
            this.params = paramArr2;
            this.requestBody = requestBody;
            this.responseHandler = responseHandler;
            this.callback = callback;
        }

        public T httpExecuteWithRetry(String str, String str2, boolean z14) throws AblyException {
            return (T) HttpScheduler.this.httpCore.httpExecuteWithRetry(HttpUtils.buildURL(HttpScheduler.this.httpCore.scheme, str, HttpScheduler.this.httpCore.port, str2, this.params), this.method, this.headers, this.requestBody, this.responseHandler, z14);
        }

        @Override // java.util.concurrent.Future
        public T get(long j14, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            long millis = timeUnit.toMillis(j14);
            long jCurrentTimeMillis = System.currentTimeMillis() + millis;
            synchronized (this) {
                while (millis > 0) {
                    try {
                        wait(millis);
                        if (this.isDone) {
                            break;
                        }
                        millis = jCurrentTimeMillis - System.currentTimeMillis();
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                if (this.isDone) {
                    if (this.err != null) {
                        throw new ExecutionException(AblyException.fromErrorInfo(this.err));
                    }
                } else {
                    throw new TimeoutException();
                }
            }
            return this.result;
        }
    }

    public class UrlRequest<T> extends AsyncRequest<T> {
        private final URL url;

        @Override // java.lang.Runnable
        public void run() {
            try {
                setResult(httpExecuteWithRetry(this.url));
            } catch (AblyException e14) {
                setError(e14.errorInfo);
            } finally {
                disposeConnection();
            }
        }

        private UrlRequest(URL url, String str, Param[] paramArr, Param[] paramArr2, HttpCore.RequestBody requestBody, HttpCore.ResponseHandler<T> responseHandler, Callback<T> callback) {
            super(str, paramArr, paramArr2, requestBody, responseHandler, callback);
            this.url = url;
        }
    }

    public HttpScheduler(HttpCore httpCore, CloseableExecutor closeableExecutor) {
        this.httpCore = httpCore;
        this.executor = closeableExecutor;
    }

    public <T> Future<T> ablyHttpExecuteWithFallback(String str, String str2, Param[] paramArr, Param[] paramArr2, HttpCore.RequestBody requestBody, HttpCore.ResponseHandler<T> responseHandler, boolean z14, Callback<T> callback) {
        AblyRequestWithFallback ablyRequestWithFallback = new AblyRequestWithFallback(str, str2, paramArr, paramArr2, requestBody, responseHandler, z14, callback);
        this.executor.execute(ablyRequestWithFallback);
        return ablyRequestWithFallback;
    }

    public <T> Future<T> ablyHttpExecuteWithRetry(String str, String str2, String str3, Param[] paramArr, Param[] paramArr2, HttpCore.RequestBody requestBody, HttpCore.ResponseHandler<T> responseHandler, boolean z14, Callback<T> callback) {
        AblyRequestWithRetry ablyRequestWithRetry = new AblyRequestWithRetry(str, str2, str3, paramArr, paramArr2, requestBody, responseHandler, z14, callback);
        this.executor.execute(ablyRequestWithRetry);
        return ablyRequestWithRetry;
    }

    @Override // java.lang.AutoCloseable
    public void close() throws Exception {
        C33623b.m99792a(this.executor);
    }

    public <T> Future<T> del(String str, Param[] paramArr, Param[] paramArr2, HttpCore.ResponseHandler<T> responseHandler, boolean z14, Callback<T> callback) {
        return ablyHttpExecuteWithFallback(str, HttpConstants.Methods.DELETE, paramArr, paramArr2, null, responseHandler, z14, callback);
    }

    public <T> Future<T> exec(String str, String str2, Param[] paramArr, Param[] paramArr2, HttpCore.RequestBody requestBody, HttpCore.ResponseHandler<T> responseHandler, boolean z14, Callback<T> callback) {
        return ablyHttpExecuteWithFallback(str, str2, paramArr, paramArr2, requestBody, responseHandler, z14, callback);
    }

    public void execute(Runnable runnable) {
        this.executor.execute(runnable);
    }

    public <T> Future<T> get(String str, Param[] paramArr, Param[] paramArr2, HttpCore.ResponseHandler<T> responseHandler, boolean z14, Callback<T> callback) {
        return ablyHttpExecuteWithFallback(str, "GET", paramArr, paramArr2, null, responseHandler, z14, callback);
    }

    public <T> Future<T> httpExecute(URL url, String str, Param[] paramArr, HttpCore.RequestBody requestBody, HttpCore.ResponseHandler<T> responseHandler, Callback<T> callback) {
        UrlRequest urlRequest = new UrlRequest(url, str, paramArr, null, requestBody, responseHandler, callback);
        this.executor.execute(urlRequest);
        return urlRequest;
    }

    public <T> Future<T> patch(String str, Param[] paramArr, Param[] paramArr2, HttpCore.RequestBody requestBody, HttpCore.ResponseHandler<T> responseHandler, boolean z14, Callback<T> callback) {
        return ablyHttpExecuteWithFallback(str, "PATCH", paramArr, paramArr2, requestBody, responseHandler, z14, callback);
    }

    public <T> Future<T> post(String str, Param[] paramArr, Param[] paramArr2, HttpCore.RequestBody requestBody, HttpCore.ResponseHandler<T> responseHandler, boolean z14, Callback<T> callback) {
        return ablyHttpExecuteWithFallback(str, "POST", paramArr, paramArr2, requestBody, responseHandler, z14, callback);
    }

    public <T> Future<T> put(String str, Param[] paramArr, Param[] paramArr2, HttpCore.RequestBody requestBody, HttpCore.ResponseHandler<T> responseHandler, boolean z14, Callback<T> callback) {
        return ablyHttpExecuteWithFallback(str, "PUT", paramArr, paramArr2, requestBody, responseHandler, z14, callback);
    }
}
