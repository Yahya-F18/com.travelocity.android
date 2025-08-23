package io.ably.lib.http;

import io.ably.lib.types.AblyException;
import io.ably.lib.types.Callback;
import io.ably.lib.types.ErrorInfo;

/* loaded from: classes11.dex */
public class Http implements AutoCloseable {
    private final AsyncHttpScheduler asyncHttp;
    private final SyncHttpScheduler syncHttp;

    public interface Execute<Result> {
        void execute(HttpScheduler httpScheduler, Callback<Result> callback) throws AblyException;
    }

    public class Request<Result> {
        private final Execute<Result> execute;

        public Request(Execute<Result> execute) {
            this.execute = execute;
        }

        public void async(Callback<Result> callback) {
            try {
                this.execute.execute(Http.this.asyncHttp, callback);
            } catch (AblyException e14) {
                callback.onError(e14.errorInfo);
            }
        }

        public Result sync() throws AblyException {
            final SyncExecuteResult syncExecuteResult = new SyncExecuteResult();
            this.execute.execute(Http.this.syncHttp, new Callback<Result>() { // from class: io.ably.lib.http.Http.Request.1
                @Override // io.ably.lib.types.Callback
                public void onError(ErrorInfo errorInfo) {
                    syncExecuteResult.error = errorInfo;
                }

                @Override // io.ably.lib.types.Callback
                public void onSuccess(Result result) {
                    syncExecuteResult.f133613ok = result;
                }
            });
            ErrorInfo errorInfo = syncExecuteResult.error;
            if (errorInfo == null) {
                return syncExecuteResult.f133613ok;
            }
            throw AblyException.fromErrorInfo(errorInfo);
        }
    }

    public static class SyncExecuteResult<Result> {
        public ErrorInfo error;

        /* renamed from: ok */
        public Result f133613ok;

        private SyncExecuteResult() {
            this.f133613ok = null;
            this.error = null;
        }
    }

    public Http(AsyncHttpScheduler asyncHttpScheduler, SyncHttpScheduler syncHttpScheduler) {
        this.asyncHttp = asyncHttpScheduler;
        this.syncHttp = syncHttpScheduler;
    }

    @Override // java.lang.AutoCloseable
    public void close() throws Exception {
        this.asyncHttp.close();
    }

    public <Result> Request<Result> failedRequest(final AblyException ablyException) {
        return new Request<>(new Execute<Result>() { // from class: io.ably.lib.http.Http.1
            @Override // io.ably.lib.http.Http.Execute
            public void execute(HttpScheduler httpScheduler, final Callback<Result> callback) throws AblyException {
                httpScheduler.execute(new Runnable() { // from class: io.ably.lib.http.Http.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        callback.onError(ablyException.errorInfo);
                    }
                });
            }
        });
    }

    public <Result> Request<Result> request(Execute<Result> execute) {
        return new Request<>(execute);
    }
}
