package com.facebook;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.net.HttpURLConnection;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import oi3.C57569k0;
import org.jetbrains.annotations.NotNull;
import ti3.C72602a;

/* compiled from: GraphRequestAsyncTask.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 %2\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001:\u0001\u0017B\u0019\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0012\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0015\"\u00020\u0002H\u0017¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR4\u0010$\u001a\n\u0018\u00010\u001dj\u0004\u0018\u0001`\u001e2\u000e\u0010\u001f\u001a\n\u0018\u00010\u001dj\u0004\u0018\u0001`\u001e8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006&"}, m122960d2 = {"Lcom/facebook/z;", "Landroid/os/AsyncTask;", "Ljava/lang/Void;", "", "Lcom/facebook/b0;", "Ljava/net/HttpURLConnection;", "connection", "Lcom/facebook/a0;", "requests", "<init>", "(Ljava/net/HttpURLConnection;Lcom/facebook/a0;)V", "(Lcom/facebook/a0;)V", "", "toString", "()Ljava/lang/String;", "", "onPreExecute", "()V", "result", "b", "(Ljava/util/List;)V", "", Navigation.CAR_SEARCH_PARAMS, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "([Ljava/lang/Void;)Ljava/util/List;", "Ljava/net/HttpURLConnection;", "Lcom/facebook/a0;", "getRequests", "()Lcom/facebook/a0;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<set-?>", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Exception;", "getException", "()Ljava/lang/Exception;", "exception", "d", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: com.facebook.z */
/* loaded from: classes7.dex */
public class AsyncTaskC18753z extends AsyncTask<Void, Void, List<? extends C18593b0>> {

    /* renamed from: e */
    public static final String f61033e = AsyncTaskC18753z.class.getCanonicalName();

    /* renamed from: a, reason: from kotlin metadata */
    public final HttpURLConnection connection;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C18590a0 requests;

    /* renamed from: c, reason: from kotlin metadata */
    public Exception exception;

    public AsyncTaskC18753z(HttpURLConnection httpURLConnection, @NotNull C18590a0 requests) {
        Intrinsics.checkNotNullParameter(requests, "requests");
        this.connection = httpURLConnection;
        this.requests = requests;
    }

    /* renamed from: a */
    public List<C18593b0> m49459a(@NotNull Void... params) {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            if (C72602a.m228783d(this)) {
                return null;
            }
            try {
                Intrinsics.checkNotNullParameter(params, "params");
                try {
                    HttpURLConnection httpURLConnection = this.connection;
                    return httpURLConnection == null ? this.requests.m48830l() : GraphRequest.INSTANCE.m48777o(httpURLConnection, this.requests);
                } catch (Exception e14) {
                    this.exception = e14;
                    return null;
                }
            } catch (Throwable th4) {
                C72602a.m228781b(th4, this);
                return null;
            }
        } catch (Throwable th5) {
            C72602a.m228781b(th5, this);
            return null;
        }
    }

    /* renamed from: b */
    public void m49460b(@NotNull List<C18593b0> result) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            if (C72602a.m228783d(this)) {
                return;
            }
            try {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onPostExecute(result);
                Exception exc = this.exception;
                if (exc != null) {
                    C57569k0 c57569k0 = C57569k0.f228819a;
                    String str = f61033e;
                    StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
                    String str2 = String.format("onPostExecute: exception encountered during request: %s", Arrays.copyOf(new Object[]{exc.getMessage()}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "java.lang.String.format(format, *args)");
                    C57569k0.m179928e0(str, str2);
                }
            } catch (Throwable th4) {
                C72602a.m228781b(th4, this);
            }
        } catch (Throwable th5) {
            C72602a.m228781b(th5, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List, java.util.List<? extends com.facebook.b0>] */
    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ List<? extends C18593b0> doInBackground(Void[] voidArr) {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            if (C72602a.m228783d(this)) {
                return null;
            }
            try {
                this = m49459a(voidArr);
                return this;
            } catch (Throwable th4) {
                C72602a.m228781b(th4, this);
                return null;
            }
        } catch (Throwable th5) {
            C72602a.m228781b(th5, this);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onPostExecute(List<? extends C18593b0> list) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            if (C72602a.m228783d(this)) {
                return;
            }
            try {
                m49460b(list);
            } catch (Throwable th4) {
                C72602a.m228781b(th4, this);
            }
        } catch (Throwable th5) {
            C72602a.m228781b(th5, this);
        }
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            if (C72602a.m228783d(this)) {
                return;
            }
            try {
                super.onPreExecute();
                if (C18749v.m49412D()) {
                    C57569k0 c57569k0 = C57569k0.f228819a;
                    String str = f61033e;
                    StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
                    String str2 = String.format("execute async task: %s", Arrays.copyOf(new Object[]{this}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "java.lang.String.format(format, *args)");
                    C57569k0.m179928e0(str, str2);
                }
                if (this.requests.getCallbackHandler() == null) {
                    this.requests.m48825G(Thread.currentThread() instanceof HandlerThread ? new Handler() : new Handler(Looper.getMainLooper()));
                }
            } catch (Throwable th4) {
                C72602a.m228781b(th4, this);
            }
        } catch (Throwable th5) {
            C72602a.m228781b(th5, this);
        }
    }

    @NotNull
    public String toString() {
        String str = "{RequestAsyncTask:  connection: " + this.connection + ", requests: " + this.requests + "}";
        Intrinsics.checkNotNullExpressionValue(str, "StringBuilder()\n        .append(\"{RequestAsyncTask: \")\n        .append(\" connection: \")\n        .append(connection)\n        .append(\", requests: \")\n        .append(requests)\n        .append(\"}\")\n        .toString()");
        return str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AsyncTaskC18753z(@NotNull C18590a0 requests) {
        this(null, requests);
        Intrinsics.checkNotNullParameter(requests, "requests");
    }
}
