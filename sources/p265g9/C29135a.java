package p265g9;

import android.content.Context;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Coil.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lg9/a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lg9/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)Lg9/e;", "b", "Lg9/e;", "imageLoader", "Lg9/f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lg9/f;", "imageLoaderFactory", "coil-singleton_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: g9.a */
/* loaded from: classes12.dex */
public final class C29135a {

    /* renamed from: a */
    @NotNull
    public static final C29135a f108146a = new C29135a();

    /* renamed from: b, reason: from kotlin metadata */
    public static InterfaceC29139e imageLoader;

    /* renamed from: c, reason: from kotlin metadata */
    public static InterfaceC29140f imageLoaderFactory;

    @JvmStatic
    @NotNull
    /* renamed from: a */
    public static final InterfaceC29139e m86713a(@NotNull Context context) {
        InterfaceC29139e interfaceC29139e = imageLoader;
        return interfaceC29139e == null ? f108146a.m86714b(context) : interfaceC29139e;
    }

    /* renamed from: b */
    public final synchronized InterfaceC29139e m86714b(Context context) {
        InterfaceC29139e interfaceC29139eM86767a;
        try {
            InterfaceC29139e interfaceC29139e = imageLoader;
            if (interfaceC29139e != null) {
                return interfaceC29139e;
            }
            InterfaceC29140f interfaceC29140f = imageLoaderFactory;
            if (interfaceC29140f == null || (interfaceC29139eM86767a = interfaceC29140f.m86767a()) == null) {
                Object applicationContext = context.getApplicationContext();
                InterfaceC29140f interfaceC29140f2 = applicationContext instanceof InterfaceC29140f ? (InterfaceC29140f) applicationContext : null;
                interfaceC29139eM86767a = interfaceC29140f2 != null ? interfaceC29140f2.m86767a() : C29141g.m86768a(context);
            }
            imageLoaderFactory = null;
            imageLoader = interfaceC29139eM86767a;
            return interfaceC29139eM86767a;
        } catch (Throwable th4) {
            throw th4;
        }
    }
}
