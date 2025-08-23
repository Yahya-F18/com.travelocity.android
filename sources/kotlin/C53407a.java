package kotlin;

import android.os.Looper;
import android.util.Log;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p760y0.InterfaceC84466u;

/* compiled from: ActualAndroid.android.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a1\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\"!\u0010 \u001a\u00020\u001a8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u001b\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001d\"\u001a\u0010#\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b\u0016\u0010\"*\f\b\u0000\u0010%\"\u00020$2\u00020$¨\u0006&"}, m122960d2 = {"T", "value", "Ln0/r2;", "policy", "Ly0/u;", "d", "(Ljava/lang/Object;Ln0/r2;)Ly0/u;", "", "Ln0/f1;", "b", "(I)Ln0/f1;", "", "Ln0/g1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(J)Ln0/g1;", "", "Ln0/e1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)Ln0/e1;", "", GrowthMobileProviderImpl.MESSAGE, "", "e", "", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Ljava/lang/Throwable;)V", "Ln0/w0;", "Lkotlin/Lazy;", "getDefaultMonotonicFrameClock", "()Ln0/w0;", "getDefaultMonotonicFrameClock$annotations", "()V", "DefaultMonotonicFrameClock", "J", "()J", "MainThreadId", "", "CheckResult", "runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: n0.a */
/* loaded from: classes.dex */
public final class C53407a {

    /* renamed from: a */
    @NotNull
    public static final Lazy f214112a = LazyKt__LazyJVMKt.m122956b(a.f214114d);

    /* renamed from: b */
    public static final long f214113b;

    /* compiled from: ActualAndroid.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ln0/w0;", "g", "()Ln0/w0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: n0.a$a */
    public static final class a extends Lambda implements Function0<InterfaceC53507w0> {

        /* renamed from: d */
        public static final a f214114d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53507w0 invoke() {
            return Looper.getMainLooper() != null ? C53518z.f214300d : C53455j2.f214173d;
        }
    }

    static {
        long id4;
        try {
            id4 = Looper.getMainLooper().getThread().getId();
        } catch (Exception unused) {
            id4 = -1;
        }
        f214113b = id4;
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC53429e1 m167356a(float f14) {
        return new ParcelableSnapshotMutableFloatState(f14);
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC53434f1 m167357b(int i14) {
        return new ParcelableSnapshotMutableIntState(i14);
    }

    @NotNull
    /* renamed from: c */
    public static final InterfaceC53439g1 m167358c(long j14) {
        return new ParcelableSnapshotMutableLongState(j14);
    }

    @NotNull
    /* renamed from: d */
    public static final <T> InterfaceC84466u<T> m167359d(T t14, @NotNull InterfaceC53489r2<T> interfaceC53489r2) {
        return new ParcelableSnapshotMutableState(t14, interfaceC53489r2);
    }

    /* renamed from: e */
    public static final long m167360e() {
        return f214113b;
    }

    /* renamed from: f */
    public static final void m167361f(@NotNull String str, @NotNull Throwable th4) {
        Log.e("ComposeInternal", str, th4);
    }
}
