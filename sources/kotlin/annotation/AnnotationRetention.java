package kotlin.annotation;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Annotations.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lkotlin/annotation/AnnotationRetention;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class AnnotationRetention {

    /* renamed from: d */
    public static final AnnotationRetention f159936d = new AnnotationRetention("SOURCE", 0);

    /* renamed from: e */
    public static final AnnotationRetention f159937e = new AnnotationRetention("BINARY", 1);

    /* renamed from: f */
    public static final AnnotationRetention f159938f = new AnnotationRetention("RUNTIME", 2);

    /* renamed from: g */
    public static final /* synthetic */ AnnotationRetention[] f159939g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f159940h;

    static {
        AnnotationRetention[] annotationRetentionArrM123090a = m123090a();
        f159939g = annotationRetentionArrM123090a;
        f159940h = EnumEntriesKt.m123683a(annotationRetentionArrM123090a);
    }

    public AnnotationRetention(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ AnnotationRetention[] m123090a() {
        return new AnnotationRetention[]{f159936d, f159937e, f159938f};
    }

    public static AnnotationRetention valueOf(String str) {
        return (AnnotationRetention) Enum.valueOf(AnnotationRetention.class, str);
    }

    public static AnnotationRetention[] values() {
        return (AnnotationRetention[]) f159939g.clone();
    }
}
