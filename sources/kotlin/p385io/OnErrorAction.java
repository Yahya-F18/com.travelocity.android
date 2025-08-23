package kotlin.p385io;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Utils.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lkotlin/io/OnErrorAction;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class OnErrorAction {

    /* renamed from: d */
    public static final OnErrorAction f160238d = new OnErrorAction("SKIP", 0);

    /* renamed from: e */
    public static final OnErrorAction f160239e = new OnErrorAction("TERMINATE", 1);

    /* renamed from: f */
    public static final /* synthetic */ OnErrorAction[] f160240f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f160241g;

    static {
        OnErrorAction[] onErrorActionArrM123719a = m123719a();
        f160240f = onErrorActionArrM123719a;
        f160241g = EnumEntriesKt.m123683a(onErrorActionArrM123719a);
    }

    public OnErrorAction(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ OnErrorAction[] m123719a() {
        return new OnErrorAction[]{f160238d, f160239e};
    }

    public static OnErrorAction valueOf(String str) {
        return (OnErrorAction) Enum.valueOf(OnErrorAction.class, str);
    }

    public static OnErrorAction[] values() {
        return (OnErrorAction[]) f160240f.clone();
    }
}
