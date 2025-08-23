package xv3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import dw3.C23605a;
import dw3.C23606b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CoroutineStart.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J[\u0010\u000e\u001a\u00020\r\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u00052'\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006¢\u0006\u0002\b\t2\u0006\u0010\u000b\u001a\u00028\u00002\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007H\u0087\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0015\u001a\u00020\u00108FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001a"}, m122960d2 = {"Lxv3/q0;", "", "<init>", "(Ljava/lang/String;I)V", "R", "T", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "receiver", "completion", "", "b", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V", "", "i", "()Z", "isLazy$annotations", "()V", "isLazy", "d", "e", PhoneLaunchActivity.TAG, "g", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xv3.q0 */
/* loaded from: classes11.dex */
public final class EnumC84111q0 {

    /* renamed from: d */
    public static final EnumC84111q0 f346803d = new EnumC84111q0(OneKeyLoyaltyFragment.DEFAULT, 0);

    /* renamed from: e */
    public static final EnumC84111q0 f346804e = new EnumC84111q0("LAZY", 1);

    /* renamed from: f */
    public static final EnumC84111q0 f346805f = new EnumC84111q0("ATOMIC", 2);

    /* renamed from: g */
    public static final EnumC84111q0 f346806g = new EnumC84111q0("UNDISPATCHED", 3);

    /* renamed from: h */
    public static final /* synthetic */ EnumC84111q0[] f346807h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f346808i;

    /* compiled from: CoroutineStart.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xv3.q0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f346809a;

        static {
            int[] iArr = new int[EnumC84111q0.values().length];
            try {
                iArr[EnumC84111q0.f346803d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC84111q0.f346805f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC84111q0.f346806g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC84111q0.f346804e.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f346809a = iArr;
        }
    }

    static {
        EnumC84111q0[] enumC84111q0ArrM264723a = m264723a();
        f346807h = enumC84111q0ArrM264723a;
        f346808i = EnumEntriesKt.m123683a(enumC84111q0ArrM264723a);
    }

    public EnumC84111q0(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC84111q0[] m264723a() {
        return new EnumC84111q0[]{f346803d, f346804e, f346805f, f346806g};
    }

    public static EnumC84111q0 valueOf(String str) {
        return (EnumC84111q0) Enum.valueOf(EnumC84111q0.class, str);
    }

    public static EnumC84111q0[] values() {
        return (EnumC84111q0[]) f346807h.clone();
    }

    /* renamed from: b */
    public final <R, T> void m264724b(@NotNull Function2<? super R, ? super Continuation<? super T>, ? extends Object> block, R receiver, @NotNull Continuation<? super T> completion) {
        int i14 = a.f346809a[ordinal()];
        if (i14 == 1) {
            C23605a.m69406d(block, receiver, completion);
            return;
        }
        if (i14 == 2) {
            ContinuationKt.m123654b(block, receiver, completion);
        } else if (i14 == 3) {
            C23606b.m69407a(block, receiver, completion);
        } else if (i14 != 4) {
            throw new NoWhenBranchMatchedException();
        }
    }

    /* renamed from: i */
    public final boolean m264725i() {
        return this == f346804e;
    }
}
