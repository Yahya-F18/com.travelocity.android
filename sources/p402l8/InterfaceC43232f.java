package p402l8;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.layout.adapter.sidecar.C4883b;
import aw3.InterfaceC5604i;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p339j8.C36229d;
import p428m8.InterfaceC46403a;
import p443n8.C53841a;

/* compiled from: WindowInfoTracker.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \n2\u00020\u0001:\u0001\nJ\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, m122960d2 = {"Ll8/f;", "", "Landroid/content/Context;", "context", "Law3/i;", "Ll8/k;", "b", "(Landroid/content/Context;)Law3/i;", "Landroid/app/Activity;", "activity", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/app/Activity;)Law3/i;", "window_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l8.f */
/* loaded from: classes12.dex */
public interface InterfaceC43232f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f172841a;

    /* compiled from: WindowInfoTracker.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR#\u0010\u0015\u001a\u0004\u0018\u00010\u00118@X\u0080\u0084\u0002¢\u0006\u0012\n\u0004\b\u0007\u0010\u0012\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u000e\u0010\u0013R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Ll8/f$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ll8/f;", "d", "(Landroid/content/Context;)Ll8/f;", "", "b", "Z", "DEBUG", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "TAG", "Lm8/a;", "Lkotlin/Lazy;", "()Lm8/a;", "getExtensionBackend$window_release$annotations", "extensionBackend", "Ll8/g;", "e", "Ll8/g;", "decorator", "window_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l8.f$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: b, reason: from kotlin metadata */
        public static final boolean DEBUG = false;

        /* renamed from: a */
        public static final /* synthetic */ Companion f172841a = new Companion();

        /* renamed from: c, reason: from kotlin metadata */
        public static final String TAG = Reflection.m123839c(InterfaceC43232f.class).mo123794y();

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final Lazy<InterfaceC46403a> extensionBackend = LazyKt__LazyJVMKt.m122956b(C89930a.f172846d);

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static InterfaceC43233g decorator = C43228b.f172812a;

        /* compiled from: WindowInfoTracker.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lm8/a;", "g", "()Lm8/a;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: l8.f$a$a, reason: collision with other inner class name */
        public static final class C89930a extends Lambda implements Function0<InterfaceC46403a> {

            /* renamed from: d */
            public static final C89930a f172846d = new C89930a();

            public C89930a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final InterfaceC46403a invoke() {
                WindowLayoutComponent windowLayoutComponentM136429g;
                try {
                    ClassLoader loader = InterfaceC43232f.class.getClassLoader();
                    C43231e c43231e = loader != null ? new C43231e(loader, new C36229d(loader)) : null;
                    if (c43231e == null || (windowLayoutComponentM136429g = c43231e.m136429g()) == null) {
                        return null;
                    }
                    C53841a.Companion companion = C53841a.INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(loader, "loader");
                    return companion.m168741a(windowLayoutComponentM136429g, new C36229d(loader));
                } catch (Throwable unused) {
                    if (Companion.DEBUG) {
                        Log.d(Companion.TAG, "Failed to load WindowExtensions");
                    }
                    return null;
                }
            }
        }

        /* renamed from: c */
        public final InterfaceC46403a m136442c() {
            return extensionBackend.getValue();
        }

        @JvmStatic
        @JvmName
        @NotNull
        /* renamed from: d */
        public final InterfaceC43232f m136443d(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            InterfaceC46403a interfaceC46403aM136442c = m136442c();
            if (interfaceC46403aM136442c == null) {
                interfaceC46403aM136442c = C4883b.INSTANCE.m23299a(context);
            }
            return decorator.mo136414a(new C43235i(C43240n.f172870b, interfaceC46403aM136442c));
        }
    }

    @NotNull
    /* renamed from: a */
    InterfaceC5604i<C43237k> mo136438a(@NotNull Activity activity);

    @NotNull
    /* renamed from: b */
    default InterfaceC5604i<C43237k> mo136439b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activity = context instanceof Activity ? (Activity) context : null;
        InterfaceC5604i<C43237k> interfaceC5604iMo136438a = activity != null ? mo136438a(activity) : null;
        if (interfaceC5604iMo136438a != null) {
            return interfaceC5604iMo136438a;
        }
        throw new NotImplementedError("Must override windowLayoutInfo(context) and provide an implementation.");
    }
}
