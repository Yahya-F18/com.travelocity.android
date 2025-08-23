package k22;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import au3.C5427b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: FileManager.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013J*\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lk22/d;", "", "", "id", "Lk22/a;", "attachmentData", "authToken", "", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Lk22/a;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/net/Uri;", "fileUri", "g", "(Landroid/net/Uri;)V", "e", "()V", "Lk22/c;", "d", "(Ljava/lang/String;)Lk22/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k22.d */
/* loaded from: classes19.dex */
public interface InterfaceC38625d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f149388a;

    /* compiled from: FileManager.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lk22/d$a;", "", "<init>", "()V", "Landroid/net/Uri;", "uri", "Landroid/content/ContentResolver;", "contentResolver", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/net/Uri;Landroid/content/ContentResolver;)Ljava/lang/String;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: k22.d$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f149388a = new Companion();

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r9v10 */
        /* JADX WARN: Type inference failed for: r9v11 */
        /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r9v6 */
        /* renamed from: a */
        public final String m115501a(@NotNull Uri uri, @NotNull ContentResolver contentResolver) {
            ?? r94;
            int columnIndex;
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
            Cursor cursorQuery = contentResolver.query(uri, null, null, null, null);
            String str = null;
            if (cursorQuery == null) {
                return null;
            }
            try {
                String string = (!cursorQuery.moveToFirst() || (columnIndex = cursorQuery.getColumnIndex("_display_name")) == -1) ? null : cursorQuery.getString(columnIndex);
                try {
                    cursorQuery.close();
                } catch (Throwable th4) {
                    str = th4;
                }
                String str2 = string;
                r94 = str;
                str = str2;
            } catch (Throwable th5) {
                Throwable th6 = th5;
                try {
                    cursorQuery.close();
                    r94 = th6;
                } catch (Throwable th7) {
                    C5427b.m25156a(th6, th7);
                    r94 = th6;
                }
            }
            if (r94 == 0) {
                return str;
            }
            throw r94;
        }
    }

    @NotNull
    /* renamed from: d */
    DownloadStatusObserver mo115497d(@NotNull String id4);

    /* renamed from: e */
    void mo115498e();

    /* renamed from: f */
    Object mo115499f(@NotNull String str, @NotNull AttachmentData attachmentData, String str2, @NotNull Continuation<? super Unit> continuation);

    /* renamed from: g */
    void mo115500g(@NotNull Uri fileUri);
}
