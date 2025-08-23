package gi3;

import android.os.AsyncTask;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ti3.C72602a;

/* compiled from: FileDownloadTask.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u0001:\u0001\u000eB\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000e\u001a\u00020\u00042\u0016\u0010\r\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00020\f\"\u0004\u0018\u00010\u0002H\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lgi3/k;", "Landroid/os/AsyncTask;", "", "Ljava/lang/Void;", "", "uriStr", "Ljava/io/File;", "destFile", "Lgi3/k$a;", "onSuccess", "<init>", "(Ljava/lang/String;Ljava/io/File;Lgi3/k$a;)V", "", "args", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "([Ljava/lang/String;)Ljava/lang/Boolean;", "isSuccess", "", "b", "(Z)V", "Ljava/lang/String;", "Ljava/io/File;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lgi3/k$a;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: gi3.k */
/* loaded from: classes7.dex */
public final class AsyncTaskC30164k extends AsyncTask<String, Void, Boolean> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String uriStr;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final File destFile;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final a onSuccess;

    /* compiled from: FileDownloadTask.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lgi3/k$a;", "", "Ljava/io/File;", "file", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/io/File;)V", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: gi3.k$a */
    public interface a {
        /* renamed from: a */
        void mo90030a(@NotNull File file);
    }

    public AsyncTaskC30164k(@NotNull String uriStr, @NotNull File destFile, @NotNull a onSuccess) {
        Intrinsics.checkNotNullParameter(uriStr, "uriStr");
        Intrinsics.checkNotNullParameter(destFile, "destFile");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        this.uriStr = uriStr;
        this.destFile = destFile;
        this.onSuccess = onSuccess;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Boolean] */
    @NotNull
    /* renamed from: a */
    public Boolean m90028a(@NotNull String... args) {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            if (C72602a.m228783d(this)) {
                return null;
            }
            try {
                Intrinsics.checkNotNullParameter(args, "args");
                try {
                    URL url = new URL(this.uriStr);
                    int contentLength = ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection())).getContentLength();
                    DataInputStream dataInputStream = new DataInputStream(FirebasePerfUrlConnection.openStream(url));
                    byte[] bArr = new byte[contentLength];
                    dataInputStream.readFully(bArr);
                    dataInputStream.close();
                    DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(this.destFile));
                    dataOutputStream.write(bArr);
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    this = Boolean.TRUE;
                    return this;
                } catch (Exception unused) {
                    return Boolean.FALSE;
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
    public void m90029b(boolean isSuccess) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            if (!C72602a.m228783d(this) && isSuccess) {
                try {
                    this.onSuccess.mo90030a(this.destFile);
                } catch (Throwable th4) {
                    C72602a.m228781b(th4, this);
                }
            }
        } catch (Throwable th5) {
            C72602a.m228781b(th5, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Boolean] */
    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ Boolean doInBackground(String[] strArr) {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            if (C72602a.m228783d(this)) {
                return null;
            }
            try {
                this = m90028a(strArr);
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
    public /* bridge */ /* synthetic */ void onPostExecute(Boolean bool) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            if (C72602a.m228783d(this)) {
                return;
            }
            try {
                m90029b(bool.booleanValue());
            } catch (Throwable th4) {
                C72602a.m228781b(th4, this);
            }
        } catch (Throwable th5) {
            C72602a.m228781b(th5, this);
        }
    }
}
