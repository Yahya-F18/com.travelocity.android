package kotlin.p385io.path;

import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: OnErrorResult.kt */
@SinceKotlin
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lkotlin/io/path/OnErrorResult;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "kotlin-stdlib-jdk7"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@ExperimentalPathApi
/* loaded from: classes11.dex */
public final class OnErrorResult {

    /* renamed from: d */
    public static final OnErrorResult f160270d = new OnErrorResult("SKIP_SUBTREE", 0);

    /* renamed from: e */
    public static final OnErrorResult f160271e = new OnErrorResult("TERMINATE", 1);

    /* renamed from: f */
    public static final /* synthetic */ OnErrorResult[] f160272f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f160273g;

    static {
        OnErrorResult[] onErrorResultArrM123743a = m123743a();
        f160272f = onErrorResultArrM123743a;
        f160273g = EnumEntriesKt.m123683a(onErrorResultArrM123743a);
    }

    public OnErrorResult(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ OnErrorResult[] m123743a() {
        return new OnErrorResult[]{f160270d, f160271e};
    }

    public static OnErrorResult valueOf(String str) {
        return (OnErrorResult) Enum.valueOf(OnErrorResult.class, str);
    }

    public static OnErrorResult[] values() {
        return (OnErrorResult[]) f160272f.clone();
    }
}
