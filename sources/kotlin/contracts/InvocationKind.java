package kotlin.contracts;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.internal.ContractsDsl;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ContractBuilder.kt */
@SinceKotlin
@ContractsDsl
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lkotlin/contracts/InvocationKind;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@ExperimentalContracts
/* loaded from: classes11.dex */
public final class InvocationKind {

    /* renamed from: d */
    @ContractsDsl
    public static final InvocationKind f160135d = new InvocationKind("AT_MOST_ONCE", 0);

    /* renamed from: e */
    @ContractsDsl
    public static final InvocationKind f160136e = new InvocationKind("AT_LEAST_ONCE", 1);

    /* renamed from: f */
    @ContractsDsl
    public static final InvocationKind f160137f = new InvocationKind("EXACTLY_ONCE", 2);

    /* renamed from: g */
    @ContractsDsl
    public static final InvocationKind f160138g = new InvocationKind("UNKNOWN", 3);

    /* renamed from: h */
    public static final /* synthetic */ InvocationKind[] f160139h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f160140i;

    static {
        InvocationKind[] invocationKindArrM123641a = m123641a();
        f160139h = invocationKindArrM123641a;
        f160140i = EnumEntriesKt.m123683a(invocationKindArrM123641a);
    }

    public InvocationKind(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ InvocationKind[] m123641a() {
        return new InvocationKind[]{f160135d, f160136e, f160137f, f160138g};
    }

    public static InvocationKind valueOf(String str) {
        return (InvocationKind) Enum.valueOf(InvocationKind.class, str);
    }

    public static InvocationKind[] values() {
        return (InvocationKind[]) f160139h.clone();
    }
}
