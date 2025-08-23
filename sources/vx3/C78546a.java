package vx3;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Timber.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m122960d2 = {"Lvx3/a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "timber_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: vx3.a */
/* loaded from: classes11.dex */
public final class C78546a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: b */
    @NotNull
    public static final ArrayList<b> f321820b = new ArrayList<>();

    /* renamed from: c */
    @NotNull
    public static volatile b[] f321821c = new b[0];

    /* compiled from: Timber.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\n\u001a\u00020\t2\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0016\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00070\u0006\"\u0004\u0018\u00010\u0007H\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0010\u001a\u00020\t2\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0016\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00070\u0006\"\u0004\u0018\u00010\u0007H\u0017¢\u0006\u0004\b\u0010\u0010\u000bJ3\u0010\u0011\u001a\u00020\t2\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0016\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00070\u0006\"\u0004\u0018\u00010\u0007H\u0017¢\u0006\u0004\b\u0011\u0010\u000bJ\u0019\u0010\u0012\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0017¢\u0006\u0004\b\u0012\u0010\u000fJ3\u0010\u0013\u001a\u00020\t2\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0016\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00070\u0006\"\u0004\u0018\u00010\u0007H\u0017¢\u0006\u0004\b\u0013\u0010\u000bJ=\u0010\u0014\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0016\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00070\u0006\"\u0004\u0018\u00010\u0007H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0017¢\u0006\u0004\b\u0016\u0010\u000fJ;\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00172\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0016\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00070\u0006\"\u0004\u0018\u00010\u0007H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lvx3/a$a;", "Lvx3/a$b;", "<init>", "()V", "", GrowthMobileProviderImpl.MESSAGE, "", "", "args", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;[Ljava/lang/Object;)V", "", "t", "b", "(Ljava/lang/Throwable;)V", "g", "i", "j", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "(Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V", "d", "", "priority", "h", "(ILjava/lang/String;[Ljava/lang/Object;)V", "tag", "k", "(Ljava/lang/String;)Lvx3/a$b;", "treeArray", "[Lvx3/a$b;", "Ljava/util/ArrayList;", "trees", "Ljava/util/ArrayList;", "timber_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: vx3.a$a, reason: from kotlin metadata */
    public static final class Companion extends b {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // vx3.C78546a.b
        @JvmStatic
        /* renamed from: a */
        public void mo246636a(String message, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            for (b bVar : C78546a.f321821c) {
                bVar.mo246636a(message, Arrays.copyOf(args, args.length));
            }
        }

        @Override // vx3.C78546a.b
        @JvmStatic
        /* renamed from: b */
        public void mo246637b(Throwable t14) {
            for (b bVar : C78546a.f321821c) {
                bVar.mo246637b(t14);
            }
        }

        @Override // vx3.C78546a.b
        @JvmStatic
        /* renamed from: c */
        public void mo246638c(String message, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            for (b bVar : C78546a.f321821c) {
                bVar.mo246638c(message, Arrays.copyOf(args, args.length));
            }
        }

        @Override // vx3.C78546a.b
        @JvmStatic
        /* renamed from: d */
        public void mo246639d(Throwable t14) {
            for (b bVar : C78546a.f321821c) {
                bVar.mo246639d(t14);
            }
        }

        @Override // vx3.C78546a.b
        @JvmStatic
        /* renamed from: e */
        public void mo246640e(Throwable t14, String message, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            for (b bVar : C78546a.f321821c) {
                bVar.mo246640e(t14, message, Arrays.copyOf(args, args.length));
            }
        }

        @Override // vx3.C78546a.b
        @JvmStatic
        /* renamed from: g */
        public void mo246641g(String message, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            for (b bVar : C78546a.f321821c) {
                bVar.mo246641g(message, Arrays.copyOf(args, args.length));
            }
        }

        @Override // vx3.C78546a.b
        @JvmStatic
        /* renamed from: h */
        public void mo246642h(int priority, String message, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            for (b bVar : C78546a.f321821c) {
                bVar.mo246642h(priority, message, Arrays.copyOf(args, args.length));
            }
        }

        @Override // vx3.C78546a.b
        @JvmStatic
        /* renamed from: i */
        public void mo246643i(String message, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            for (b bVar : C78546a.f321821c) {
                bVar.mo246643i(message, Arrays.copyOf(args, args.length));
            }
        }

        @Override // vx3.C78546a.b
        @JvmStatic
        /* renamed from: j */
        public void mo246644j(Throwable t14) {
            for (b bVar : C78546a.f321821c) {
                bVar.mo246644j(t14);
            }
        }

        @JvmStatic
        @NotNull
        /* renamed from: k */
        public final b m246645k(@NotNull String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            b[] bVarArr = C78546a.f321821c;
            int length = bVarArr.length;
            int i14 = 0;
            while (i14 < length) {
                b bVar = bVarArr[i14];
                i14++;
                bVar.getExplicitTag().set(tag);
            }
            return this;
        }

        public Companion() {
        }
    }

    /* compiled from: Timber.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0016\u0010\u0007\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0006\"\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u000f\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0016\u0010\u0007\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0006\"\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u000f\u0010\nJ1\u0010\u0010\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0016\u0010\u0007\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0006\"\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0010\u0010\nJ\u0019\u0010\u0011\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u000eJ1\u0010\u0012\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0016\u0010\u0007\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0006\"\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0012\u0010\nJ;\u0010\u0013\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0016\u0010\u0007\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0006\"\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u000eJ9\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0016\u0010\u0007\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0006\"\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a8@X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lvx3/a$b;", "", "<init>", "()V", "", GrowthMobileProviderImpl.MESSAGE, "", "args", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;[Ljava/lang/Object;)V", "", "t", "b", "(Ljava/lang/Throwable;)V", "g", "i", "j", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "(Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V", "d", "", "priority", "h", "(ILjava/lang/String;[Ljava/lang/Object;)V", "Ljava/lang/ThreadLocal;", "Ljava/lang/ThreadLocal;", PhoneLaunchActivity.TAG, "()Ljava/lang/ThreadLocal;", "explicitTag", "timber_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: vx3.a$b */
    public static abstract class b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final ThreadLocal<String> explicitTag = new ThreadLocal<>();

        /* renamed from: a */
        public abstract void mo246636a(String message, @NotNull Object... args);

        /* renamed from: b */
        public abstract void mo246637b(Throwable t14);

        /* renamed from: c */
        public abstract void mo246638c(String message, @NotNull Object... args);

        /* renamed from: d */
        public abstract void mo246639d(Throwable t14);

        /* renamed from: e */
        public abstract void mo246640e(Throwable t14, String message, @NotNull Object... args);

        /* renamed from: f, reason: from getter */
        public final /* synthetic */ ThreadLocal getExplicitTag() {
            return this.explicitTag;
        }

        /* renamed from: g */
        public abstract void mo246641g(String message, @NotNull Object... args);

        /* renamed from: h */
        public abstract void mo246642h(int priority, String message, @NotNull Object... args);

        /* renamed from: i */
        public abstract void mo246643i(String message, @NotNull Object... args);

        /* renamed from: j */
        public abstract void mo246644j(Throwable t14);
    }

    @JvmStatic
    /* renamed from: b */
    public static void m246632b(String str, @NotNull Object... objArr) {
        INSTANCE.mo246636a(str, objArr);
    }

    @JvmStatic
    /* renamed from: c */
    public static void m246633c(String str, @NotNull Object... objArr) {
        INSTANCE.mo246638c(str, objArr);
    }

    @JvmStatic
    /* renamed from: d */
    public static void m246634d(Throwable th4) {
        INSTANCE.mo246639d(th4);
    }

    @JvmStatic
    /* renamed from: e */
    public static void m246635e(Throwable th4, String str, @NotNull Object... objArr) {
        INSTANCE.mo246640e(th4, str, objArr);
    }
}
