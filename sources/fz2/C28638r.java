package fz2;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.text.DecimalFormat;
import k22.C38627f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p385io.CloseableKt;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import p309i4.AbstractC33622a;

/* compiled from: UriToFileConvertor.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lfz2/r;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/net/Uri;", "content", "Lokhttp3/RequestBody;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/net/Uri;)Lokhttp3/RequestBody;", "fileUri", "Lfz2/q;", "b", "(Landroid/net/Uri;)Lfz2/q;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fz2.r */
/* loaded from: classes2.dex */
public final class C28638r {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    public C28638r(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* renamed from: a */
    public final RequestBody m85303a(@NotNull Uri content) {
        Intrinsics.checkNotNullParameter(content, "content");
        ContentResolver contentResolver = this.context.getContentResolver();
        AbstractC33622a abstractC33622aM99790a = AbstractC33622a.m99790a(this.context, content);
        Intrinsics.m123812g(abstractC33622aM99790a);
        String strMo99791b = abstractC33622aM99790a.mo99791b();
        MediaType mediaType = strMo99791b != null ? MediaType.INSTANCE.parse(strMo99791b) : null;
        if (mediaType == null) {
            return null;
        }
        Intrinsics.m123812g(contentResolver);
        return new C38627f(mediaType, contentResolver, content, 0L, 8, null);
    }

    @NotNull
    /* renamed from: b */
    public final UriData m85304b(@NotNull Uri fileUri) {
        Intrinsics.checkNotNullParameter(fileUri, "fileUri");
        ContentResolver contentResolver = this.context.getContentResolver();
        Cursor cursorQuery = contentResolver.query(fileUri, null, null, null, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToFirst()) {
                    int columnIndex = cursorQuery.getColumnIndex("_display_name");
                    int columnIndex2 = cursorQuery.getColumnIndex("_size");
                    String string = cursorQuery.getString(columnIndex);
                    String str = new DecimalFormat("#.#").format(cursorQuery.getDouble(columnIndex2) / 1024);
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    double d14 = Double.parseDouble(str);
                    String type = contentResolver.getType(fileUri);
                    cursorQuery.close();
                    UriData uriData = new UriData(string, fileUri.toString(), type, Double.valueOf(d14));
                    CloseableKt.m123703a(cursorQuery, null);
                    return uriData;
                }
                cursorQuery.close();
                Unit unit = Unit.f159932a;
                CloseableKt.m123703a(cursorQuery, null);
            } finally {
            }
        }
        return new UriData(null, null, null, null, 15, null);
    }
}
