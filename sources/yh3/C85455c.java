package yh3;

import android.preference.PreferenceManager;
import android.util.Log;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18749v;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnalyticsUserIDStore.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003R\u001c\u0010\f\u001a\n \n*\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000eR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u000bR\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lyh3/c;", "", "<init>", "()V", "", "d", "", "b", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "kotlin.jvm.PlatformType", "Ljava/lang/String;", "TAG", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "lock", "userID", "", "e", "Z", "initialized", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: yh3.c */
/* loaded from: classes7.dex */
public final class C85455c {

    /* renamed from: a */
    @NotNull
    public static final C85455c f352730a = new C85455c();

    /* renamed from: b, reason: from kotlin metadata */
    public static final String TAG = C85455c.class.getSimpleName();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();

    /* renamed from: d, reason: from kotlin metadata */
    public static String userID;

    /* renamed from: e, reason: from kotlin metadata */
    public static volatile boolean initialized;

    @JvmStatic
    /* renamed from: b */
    public static final String m268487b() {
        if (!initialized) {
            Log.w(TAG, "initStore should have been called before calling setUserID");
            f352730a.m268490c();
        }
        ReentrantReadWriteLock reentrantReadWriteLock = lock;
        reentrantReadWriteLock.readLock().lock();
        try {
            String str = userID;
            reentrantReadWriteLock.readLock().unlock();
            return str;
        } catch (Throwable th4) {
            lock.readLock().unlock();
            throw th4;
        }
    }

    @JvmStatic
    /* renamed from: d */
    public static final void m268488d() {
        if (initialized) {
            return;
        }
        C85456c0.INSTANCE.m268502b().execute(new Runnable() { // from class: yh3.b
            @Override // java.lang.Runnable
            public final void run() {
                C85455c.m268489e();
            }
        });
    }

    /* renamed from: e */
    public static final void m268489e() {
        f352730a.m268490c();
    }

    /* renamed from: c */
    public final void m268490c() {
        if (initialized) {
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = lock;
        reentrantReadWriteLock.writeLock().lock();
        try {
            if (!initialized) {
                userID = PreferenceManager.getDefaultSharedPreferences(C18749v.m49442l()).getString("com.facebook.appevents.AnalyticsUserIDStore.userID", null);
                initialized = true;
            }
            reentrantReadWriteLock.writeLock().unlock();
        } catch (Throwable th4) {
            lock.writeLock().unlock();
            throw th4;
        }
    }
}
