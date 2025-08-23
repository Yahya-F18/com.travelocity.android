package wq3;

import android.os.SystemClock;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import vq3.InterfaceC78252b;

/* compiled from: AndroidSystemClock.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m122960d2 = {"Lwq3/a;", "Lvq3/b;", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()J", "d", "kronos-android_release"}, m122961k = 1, m122962mv = {1, 4, 0})
/* renamed from: wq3.a */
/* loaded from: classes11.dex */
public final class C80253a implements InterfaceC78252b {
    @Override // vq3.InterfaceC78252b
    /* renamed from: c */
    public long mo245802c() {
        return System.currentTimeMillis();
    }

    @Override // vq3.InterfaceC78252b
    /* renamed from: d */
    public long mo245803d() {
        return SystemClock.elapsedRealtime();
    }
}
