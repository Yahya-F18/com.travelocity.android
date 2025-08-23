package ss2;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.media3.datasource.InterfaceC4223a;
import androidx.media3.datasource.cache.C4228a;
import androidx.media3.datasource.cache.C4230c;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p310i5.C33655b;
import p371k5.C38703l;

/* compiled from: CacheDataSourceFactory.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lss2/a;", "", "", "cacheSize", "", "cacheDir", "<init>", "(JLjava/lang/String;)V", "Landroid/content/Context;", "context", "Landroidx/media3/datasource/a$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)Landroidx/media3/datasource/a$a;", "Landroidx/media3/datasource/cache/c;", "b", "(Landroid/content/Context;)Landroidx/media3/datasource/cache/c;", "J", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/media3/datasource/cache/c;", "simpleCache", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SuppressLint({"UnsafeOptInUsageError"})
/* renamed from: ss2.a */
/* loaded from: classes2.dex */
public final class C69656a {

    /* renamed from: a, reason: from kotlin metadata */
    public final long cacheSize;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String cacheDir;

    /* renamed from: c, reason: from kotlin metadata */
    public C4230c simpleCache;

    public C69656a(long j14, @NotNull String cacheDir) {
        Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
        this.cacheSize = j14;
        this.cacheDir = cacheDir;
    }

    @NotNull
    /* renamed from: a */
    public InterfaceC4223a.a m217516a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C4230c c4230cM217517b = m217517b(context);
        C4228a.c cVarM19511e = new C4228a.c().m19510d(c4230cM217517b).m19512f(new C69658c().m217524a(context)).m19511e(2);
        Intrinsics.checkNotNullExpressionValue(cVarM19511e, "setFlags(...)");
        return cVarM19511e;
    }

    /* renamed from: b */
    public final C4230c m217517b(Context context) {
        C33655b c33655b = new C33655b(context);
        C38703l c38703l = new C38703l(this.cacheSize);
        C4230c c4230c = this.simpleCache;
        if (c4230c != null) {
            return c4230c;
        }
        C4230c c4230c2 = new C4230c(new File(context.getFilesDir(), this.cacheDir), c38703l, c33655b);
        this.simpleCache = c4230c2;
        return c4230c2;
    }

    public /* synthetic */ C69656a(long j14, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? 209715200L : j14, str);
    }
}
