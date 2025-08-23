package kotlin.p385io.path;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CopyActionResult.kt */
@SinceKotlin
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lkotlin/io/path/CopyActionResult;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "kotlin-stdlib-jdk7"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@ExperimentalPathApi
/* loaded from: classes11.dex */
public final class CopyActionResult {

    /* renamed from: d */
    public static final CopyActionResult f160260d = new CopyActionResult("CONTINUE", 0);

    /* renamed from: e */
    public static final CopyActionResult f160261e = new CopyActionResult("SKIP_SUBTREE", 1);

    /* renamed from: f */
    public static final CopyActionResult f160262f = new CopyActionResult("TERMINATE", 2);

    /* renamed from: g */
    public static final /* synthetic */ CopyActionResult[] f160263g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f160264h;

    static {
        CopyActionResult[] copyActionResultArrM123740a = m123740a();
        f160263g = copyActionResultArrM123740a;
        f160264h = EnumEntriesKt.m123683a(copyActionResultArrM123740a);
    }

    public CopyActionResult(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ CopyActionResult[] m123740a() {
        return new CopyActionResult[]{f160260d, f160261e, f160262f};
    }

    public static CopyActionResult valueOf(String str) {
        return (CopyActionResult) Enum.valueOf(CopyActionResult.class, str);
    }

    public static CopyActionResult[] values() {
        return (CopyActionResult[]) f160263g.clone();
    }
}
