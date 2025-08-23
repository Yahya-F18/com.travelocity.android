package wq3;

import android.content.SharedPreferences;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vq3.InterfaceC78258h;

/* compiled from: SharedPreferenceSyncResponseCache.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\f\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR$\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\t\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR$\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000f¨\u0006\u0017"}, m122960d2 = {"Lwq3/c;", "Lvq3/h;", "Landroid/content/SharedPreferences;", "sharedPreferences", "<init>", "(Landroid/content/SharedPreferences;)V", "", "clear", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/content/SharedPreferences;", "", "value", "()J", PhoneLaunchActivity.TAG, "(J)V", "currentTime", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "elapsedTime", "e", "d", "currentOffset", "kronos-android_release"}, m122961k = 1, m122962mv = {1, 4, 0})
/* renamed from: wq3.c */
/* loaded from: classes11.dex */
public final class C80255c implements InterfaceC78258h {

    /* renamed from: a, reason: from kotlin metadata */
    public final SharedPreferences sharedPreferences;

    public C80255c(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.sharedPreferences = sharedPreferences;
    }

    @Override // vq3.InterfaceC78258h
    /* renamed from: a */
    public long mo245814a() {
        return this.sharedPreferences.getLong("com.lyft.kronos.cached_current_time", 0L);
    }

    @Override // vq3.InterfaceC78258h
    /* renamed from: b */
    public void mo245815b(long j14) {
        this.sharedPreferences.edit().putLong("com.lyft.kronos.cached_elapsed_time", j14).apply();
    }

    @Override // vq3.InterfaceC78258h
    /* renamed from: c */
    public long mo245816c() {
        return this.sharedPreferences.getLong("com.lyft.kronos.cached_elapsed_time", 0L);
    }

    @Override // vq3.InterfaceC78258h
    public void clear() {
        this.sharedPreferences.edit().clear().apply();
    }

    @Override // vq3.InterfaceC78258h
    /* renamed from: d */
    public void mo245817d(long j14) {
        this.sharedPreferences.edit().putLong("com.lyft.kronos.cached_offset", j14).apply();
    }

    @Override // vq3.InterfaceC78258h
    /* renamed from: e */
    public long mo245818e() {
        return this.sharedPreferences.getLong("com.lyft.kronos.cached_offset", 0L);
    }

    @Override // vq3.InterfaceC78258h
    /* renamed from: f */
    public void mo245819f(long j14) {
        this.sharedPreferences.edit().putLong("com.lyft.kronos.cached_current_time", j14).apply();
    }
}
