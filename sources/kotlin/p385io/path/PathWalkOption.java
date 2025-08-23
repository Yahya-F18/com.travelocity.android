package kotlin.p385io.path;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PathWalkOption.kt */
@SinceKotlin
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lkotlin/io/path/PathWalkOption;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "kotlin-stdlib-jdk7"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@ExperimentalPathApi
/* loaded from: classes11.dex */
public final class PathWalkOption {

    /* renamed from: d */
    public static final PathWalkOption f160292d = new PathWalkOption("INCLUDE_DIRECTORIES", 0);

    /* renamed from: e */
    public static final PathWalkOption f160293e = new PathWalkOption("BREADTH_FIRST", 1);

    /* renamed from: f */
    public static final PathWalkOption f160294f = new PathWalkOption("FOLLOW_LINKS", 2);

    /* renamed from: g */
    public static final /* synthetic */ PathWalkOption[] f160295g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f160296h;

    static {
        PathWalkOption[] pathWalkOptionArrM123758a = m123758a();
        f160295g = pathWalkOptionArrM123758a;
        f160296h = EnumEntriesKt.m123683a(pathWalkOptionArrM123758a);
    }

    public PathWalkOption(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ PathWalkOption[] m123758a() {
        return new PathWalkOption[]{f160292d, f160293e, f160294f};
    }

    public static PathWalkOption valueOf(String str) {
        return (PathWalkOption) Enum.valueOf(PathWalkOption.class, str);
    }

    public static PathWalkOption[] values() {
        return (PathWalkOption[]) f160295g.clone();
    }
}
