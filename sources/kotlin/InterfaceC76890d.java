package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC76942q;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Animation.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004J\u0017\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00028\u00012\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00058fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001bÀ\u0006\u0003"}, m122960d2 = {"Lv/d;", "T", "Lv/q;", "V", "", "", "playTimeNanos", "e", "(J)Ljava/lang/Object;", "g", "(J)Lv/q;", "", "b", "(J)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()J", "durationNanos", "Lv/z1;", "d", "()Lv/z1;", "typeConverter", PhoneLaunchActivity.TAG, "()Ljava/lang/Object;", "targetValue", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "isInfinite", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v.d */
/* loaded from: classes.dex */
public interface InterfaceC76890d<T, V extends AbstractC76942q> {
    /* renamed from: a */
    boolean mo240909a();

    /* renamed from: b */
    default boolean m240910b(long playTimeNanos) {
        return playTimeNanos >= mo240911c();
    }

    /* renamed from: c */
    long mo240911c();

    @NotNull
    /* renamed from: d */
    InterfaceC76972z1<T, V> mo240912d();

    /* renamed from: e */
    T mo240913e(long playTimeNanos);

    /* renamed from: f */
    T mo240914f();

    @NotNull
    /* renamed from: g */
    V mo240915g(long playTimeNanos);
}
