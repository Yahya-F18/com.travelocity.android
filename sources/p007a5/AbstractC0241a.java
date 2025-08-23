package p007a5;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.SystemClock;
import android.text.format.DateUtils;
import androidx.annotation.NonNull;
import androidx.core.os.OperationCanceledException;
import com.expedia.flights.shared.FlightsConstants;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* compiled from: AsyncTaskLoader.java */
/* renamed from: a5.a */
/* loaded from: classes.dex */
public abstract class AbstractC0241a<D> extends C0242b<D> {
    private static final boolean DEBUG = false;
    private static final String TAG = "AsyncTaskLoader";
    private volatile AbstractC0241a<D>.a mCancellingTask;
    private Executor mExecutor;
    private Handler mHandler;
    private long mLastLoadCompleteTime;
    private volatile AbstractC0241a<D>.a mTask;
    private long mUpdateThrottle;

    /* compiled from: AsyncTaskLoader.java */
    /* renamed from: a5.a$a */
    public final class a extends AbstractC0243c<D> implements Runnable {

        /* renamed from: i */
        public boolean f1132i;

        public a() {
        }

        @Override // p007a5.AbstractC0243c
        /* renamed from: b */
        public D mo706b() {
            try {
                return (D) AbstractC0241a.this.onLoadInBackground();
            } catch (OperationCanceledException e14) {
                if (this.m714f()) {
                    return null;
                }
                throw e14;
            }
        }

        @Override // p007a5.AbstractC0243c
        /* renamed from: g */
        public void mo707g(D d14) {
            AbstractC0241a.this.dispatchOnCancelled(this, d14);
        }

        @Override // p007a5.AbstractC0243c
        /* renamed from: h */
        public void mo708h(D d14) {
            AbstractC0241a.this.dispatchOnLoadComplete(this, d14);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1132i = false;
            AbstractC0241a.this.executePendingTask();
        }
    }

    public AbstractC0241a(@NonNull Context context) {
        super(context);
        this.mLastLoadCompleteTime = -10000L;
    }

    public void dispatchOnCancelled(AbstractC0241a<D>.a aVar, D d14) {
        onCanceled(d14);
        if (this.mCancellingTask == aVar) {
            rollbackContentChanged();
            this.mLastLoadCompleteTime = SystemClock.uptimeMillis();
            this.mCancellingTask = null;
            deliverCancellation();
            executePendingTask();
        }
    }

    public void dispatchOnLoadComplete(AbstractC0241a<D>.a aVar, D d14) {
        if (this.mTask != aVar) {
            dispatchOnCancelled(aVar, d14);
            return;
        }
        if (isAbandoned()) {
            onCanceled(d14);
            return;
        }
        commitContentChanged();
        this.mLastLoadCompleteTime = SystemClock.uptimeMillis();
        this.mTask = null;
        deliverResult(d14);
    }

    @Override // p007a5.C0242b
    @Deprecated
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2;
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (this.mTask != null) {
            printWriter.print(str);
            printWriter.print("mTask=");
            printWriter.print(this.mTask);
            printWriter.print(" waiting=");
            printWriter.println(this.mTask.f1132i);
        }
        if (this.mCancellingTask != null) {
            printWriter.print(str);
            printWriter.print("mCancellingTask=");
            printWriter.print(this.mCancellingTask);
            printWriter.print(" waiting=");
            printWriter.println(this.mCancellingTask.f1132i);
        }
        if (this.mUpdateThrottle != 0) {
            printWriter.print(str);
            printWriter.print("mUpdateThrottle=");
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            printWriter.print(DateUtils.formatElapsedTime(timeUnit.toSeconds(this.mUpdateThrottle)));
            printWriter.print(" mLastLoadCompleteTime=");
            if (this.mLastLoadCompleteTime == -10000) {
                str2 = "--";
            } else {
                str2 = FlightsConstants.MINUS_OPERATOR + DateUtils.formatElapsedTime(timeUnit.toSeconds(SystemClock.uptimeMillis() - this.mLastLoadCompleteTime));
            }
            printWriter.print(str2);
            printWriter.println();
        }
    }

    public void executePendingTask() {
        if (this.mCancellingTask != null || this.mTask == null) {
            return;
        }
        if (this.mTask.f1132i) {
            this.mTask.f1132i = false;
            this.mHandler.removeCallbacks(this.mTask);
        }
        if (this.mUpdateThrottle > 0 && SystemClock.uptimeMillis() < this.mLastLoadCompleteTime + this.mUpdateThrottle) {
            this.mTask.f1132i = true;
            this.mHandler.postAtTime(this.mTask, this.mLastLoadCompleteTime + this.mUpdateThrottle);
        } else {
            if (this.mExecutor == null) {
                this.mExecutor = getExecutor();
            }
            this.mTask.m712c(this.mExecutor);
        }
    }

    @NonNull
    public Executor getExecutor() {
        return AsyncTask.THREAD_POOL_EXECUTOR;
    }

    public boolean isLoadInBackgroundCanceled() {
        return this.mCancellingTask != null;
    }

    public abstract D loadInBackground();

    @Override // p007a5.C0242b
    public boolean onCancelLoad() {
        if (this.mTask == null) {
            return false;
        }
        if (!isStarted()) {
            onContentChanged();
        }
        if (this.mCancellingTask != null) {
            if (this.mTask.f1132i) {
                this.mTask.f1132i = false;
                this.mHandler.removeCallbacks(this.mTask);
            }
            this.mTask = null;
            return false;
        }
        if (this.mTask.f1132i) {
            this.mTask.f1132i = false;
            this.mHandler.removeCallbacks(this.mTask);
            this.mTask = null;
            return false;
        }
        boolean zM711a = this.mTask.m711a(false);
        if (zM711a) {
            this.mCancellingTask = this.mTask;
            cancelLoadInBackground();
        }
        this.mTask = null;
        return zM711a;
    }

    @Override // p007a5.C0242b
    public void onForceLoad() {
        super.onForceLoad();
        cancelLoad();
        this.mTask = new a();
        executePendingTask();
    }

    public D onLoadInBackground() {
        return loadInBackground();
    }

    public void setUpdateThrottle(long j14) {
        this.mUpdateThrottle = j14;
        if (j14 != 0) {
            this.mHandler = new Handler();
        }
    }

    public void cancelLoadInBackground() {
    }

    public void onCanceled(D d14) {
    }
}
