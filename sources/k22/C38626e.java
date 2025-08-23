package k22;

import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Environment;
import android.widget.Toast;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.p063eg.shareduicomponents.common.C9064R;
import du3.C23268a;
import gu3.C30752e;
import io.ably.lib.util.AgentHeaderCreator;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import si2.C68779c;
import xv3.C84060e1;

/* compiled from: FileManagerImpl.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ*\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010(R\u0014\u0010+\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010*R \u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00170,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010-¨\u0006/"}, m122960d2 = {"Lk22/e;", "Lk22/d;", "Landroid/content/Context;", "context", "", "subdir", "Lsi2/c;", "networkMonitor", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lsi2/c;)V", "id", "Lk22/a;", "attachmentData", "authToken", "", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Lk22/a;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/net/Uri;", "fileUri", "g", "(Landroid/net/Uri;)V", "e", "()V", "Lk22/c;", "d", "(Ljava/lang/String;)Lk22/c;", "Landroid/app/DownloadManager$Request;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lk22/a;)Landroid/app/DownloadManager$Request;", "", "downloadId", "Law3/i;", "Lk22/b;", "h", "(J)Law3/i;", "b", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Ljava/lang/String;", "Lsi2/c;", "Landroid/app/DownloadManager;", "Landroid/app/DownloadManager;", "downloadManager", "", "Ljava/util/Map;", "downloadStatusMap", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: k22.e */
/* loaded from: classes19.dex */
public final class C38626e implements InterfaceC38625d {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String subdir;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C68779c networkMonitor;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final DownloadManager downloadManager;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Map<String, DownloadStatusObserver> downloadStatusMap;

    /* compiled from: FileManagerImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: k22.e$a */
    public static final class a<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ DownloadStatusObserver f149394d;

        public a(DownloadStatusObserver downloadStatusObserver) {
            this.f149394d = downloadStatusObserver;
        }

        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(AbstractC38623b abstractC38623b, Continuation<? super Unit> continuation) {
            Object objEmit = this.f149394d.m115496a().emit(abstractC38623b, continuation);
            return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
        }
    }

    /* compiled from: FileManagerImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/j;", "Lk22/b;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.filemanager.FileManagerImpl$downloadObserver$1", m123675f = "FileManagerImpl.kt", m123676l = {84, 85, 92, 104, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED, 117, 122}, m123677m = "invokeSuspend")
    /* renamed from: k22.e$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC38623b>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f149395d;

        /* renamed from: e */
        public int f149396e;

        /* renamed from: f */
        public /* synthetic */ Object f149397f;

        /* renamed from: g */
        public final /* synthetic */ long f149398g;

        /* renamed from: h */
        public final /* synthetic */ C38626e f149399h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j14, C38626e c38626e, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f149398g = j14;
            this.f149399h = c38626e;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f149398g, this.f149399h, continuation);
            bVar.f149397f = obj;
            return bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super AbstractC38623b> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Path cross not found for [B:21:0x009b, B:48:0x0134], limit reached: 45 */
        /* JADX WARN: Path cross not found for [B:33:0x00e1, B:48:0x0134], limit reached: 45 */
        /* JADX WARN: Path cross not found for [B:48:0x0134, B:21:0x009b], limit reached: 45 */
        /* JADX WARN: Removed duplicated region for block: B:19:0x008b A[PHI: r1 r5
  0x008b: PHI (r1v8 android.app.DownloadManager$Query) = 
  (r1v3 android.app.DownloadManager$Query)
  (r1v7 android.app.DownloadManager$Query)
  (r1v13 android.app.DownloadManager$Query)
 binds: [B:17:0x0087, B:10:0x003c, B:49:0x0141] A[DONT_GENERATE, DONT_INLINE]
  0x008b: PHI (r5v9 aw3.j) = (r5v4 aw3.j), (r5v8 aw3.j), (r5v10 aw3.j) binds: [B:17:0x0087, B:10:0x003c, B:49:0x0141] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:21:0x009b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0099 -> B:48:0x0134). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00df -> B:48:0x0134). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00f1 -> B:48:0x0134). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                Method dump skipped, instructions count: 344
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: k22.C38626e.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public C38626e(@NotNull Context context, @NotNull String subdir, @NotNull C68779c networkMonitor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(subdir, "subdir");
        Intrinsics.checkNotNullParameter(networkMonitor, "networkMonitor");
        this.context = context;
        this.subdir = subdir;
        this.networkMonitor = networkMonitor;
        Object systemService = context.getSystemService((Class<Object>) DownloadManager.class);
        Intrinsics.checkNotNullExpressionValue(systemService, "getSystemService(...)");
        this.downloadManager = (DownloadManager) systemService;
        this.downloadStatusMap = new LinkedHashMap();
    }

    /* renamed from: c */
    public final DownloadManager.Request m115504c(AttachmentData attachmentData) {
        if (attachmentData.getStorePubDir()) {
            DownloadManager.Request destinationInExternalPublicDir = new DownloadManager.Request(Uri.parse(attachmentData.getMediaUrl())).setMimeType(attachmentData.getMediaType()).setNotificationVisibility(1).setTitle(attachmentData.getName()).setDestinationInExternalPublicDir(String.valueOf(Environment.DIRECTORY_DOWNLOADS), AgentHeaderCreator.AGENT_DIVIDER + attachmentData.getName());
            Intrinsics.m123812g(destinationInExternalPublicDir);
            return destinationInExternalPublicDir;
        }
        DownloadManager.Request destinationInExternalFilesDir = new DownloadManager.Request(Uri.parse(attachmentData.getMediaUrl())).setMimeType(attachmentData.getMediaType()).setNotificationVisibility(1).setTitle(attachmentData.getName()).setDestinationInExternalFilesDir(this.context, String.valueOf(Environment.DIRECTORY_DOWNLOADS), AgentHeaderCreator.AGENT_DIVIDER + this.subdir + AgentHeaderCreator.AGENT_DIVIDER + attachmentData.getName());
        Intrinsics.m123812g(destinationInExternalFilesDir);
        return destinationInExternalFilesDir;
    }

    @Override // k22.InterfaceC38625d
    @NotNull
    /* renamed from: d */
    public DownloadStatusObserver mo115497d(@NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        if (this.downloadStatusMap.containsKey(id4)) {
            DownloadStatusObserver downloadStatusObserver = this.downloadStatusMap.get(id4);
            Intrinsics.m123812g(downloadStatusObserver);
            return downloadStatusObserver;
        }
        DownloadStatusObserver downloadStatusObserver2 = new DownloadStatusObserver(id4, null, 2, null);
        this.downloadStatusMap.put(id4, downloadStatusObserver2);
        return downloadStatusObserver2;
    }

    @Override // k22.InterfaceC38625d
    /* renamed from: e */
    public void mo115498e() {
        File externalFilesDir = this.context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS + AgentHeaderCreator.AGENT_DIVIDER + this.subdir);
        if (externalFilesDir != null && externalFilesDir.isDirectory() && externalFilesDir.exists()) {
            C30752e.m91803o(externalFilesDir);
        }
    }

    @Override // k22.InterfaceC38625d
    /* renamed from: f */
    public Object mo115499f(@NotNull String str, @NotNull AttachmentData attachmentData, String str2, @NotNull Continuation<? super Unit> continuation) {
        DownloadManager.Request requestM115504c = m115504c(attachmentData);
        if (str2 != null) {
            requestM115504c.addRequestHeader("x-cp-authorization", str2);
        }
        Object objCollect = m115505h(this.downloadManager.enqueue(requestM115504c)).collect(new a(mo115497d(str)), continuation);
        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
    }

    @Override // k22.InterfaceC38625d
    /* renamed from: g */
    public void mo115500g(@NotNull Uri fileUri) {
        Intrinsics.checkNotNullParameter(fileUri, "fileUri");
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setDataAndType(fileUri, this.context.getContentResolver().getType(fileUri));
        intent.addFlags(1);
        List<ResolveInfo> listQueryIntentActivities = this.context.getPackageManager().queryIntentActivities(intent, 65536);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
        if (!listQueryIntentActivities.isEmpty()) {
            this.context.startActivity(intent);
        } else {
            Context context = this.context;
            Toast.makeText(context, context.getString(C9064R.string.no_app_support), 1).show();
        }
    }

    /* renamed from: h */
    public final InterfaceC5604i<AbstractC38623b> m115505h(long downloadId) {
        return C5608k.m25663N(C5608k.m25659J(new b(downloadId, this, null)), C84060e1.m264495b());
    }
}
