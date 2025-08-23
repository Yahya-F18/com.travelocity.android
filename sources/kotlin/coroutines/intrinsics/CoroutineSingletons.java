package kotlin.coroutines.intrinsics;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Intrinsics.kt */
@SinceKotlin
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0081\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lkotlin/coroutines/intrinsics/CoroutineSingletons;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@PublishedApi
/* loaded from: classes11.dex */
public final class CoroutineSingletons {

    /* renamed from: d */
    public static final CoroutineSingletons f160159d = new CoroutineSingletons("COROUTINE_SUSPENDED", 0);

    /* renamed from: e */
    public static final CoroutineSingletons f160160e = new CoroutineSingletons("UNDECIDED", 1);

    /* renamed from: f */
    public static final CoroutineSingletons f160161f = new CoroutineSingletons("RESUMED", 2);

    /* renamed from: g */
    public static final /* synthetic */ CoroutineSingletons[] f160162g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f160163h;

    static {
        CoroutineSingletons[] coroutineSingletonsArrM123662a = m123662a();
        f160162g = coroutineSingletonsArrM123662a;
        f160163h = EnumEntriesKt.m123683a(coroutineSingletonsArrM123662a);
    }

    public CoroutineSingletons(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ CoroutineSingletons[] m123662a() {
        return new CoroutineSingletons[]{f160159d, f160160e, f160161f};
    }

    public static CoroutineSingletons valueOf(String str) {
        return (CoroutineSingletons) Enum.valueOf(CoroutineSingletons.class, str);
    }

    public static CoroutineSingletons[] values() {
        return (CoroutineSingletons[]) f160162g.clone();
    }
}
