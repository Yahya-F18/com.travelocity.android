package p731x8;

import android.net.Uri;
import android.os.Build;
import androidx.work.C4898e;
import androidx.work.C4903g0;
import androidx.work.EnumC4890a;
import androidx.work.EnumC4891a0;
import androidx.work.EnumC4958w;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20316m;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p385io.CloseableKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: WorkTypeConverters.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\"\u001a\u00020!2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0007¢\u0006\u0004\b\"\u0010#J\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010$\u001a\u00020!H\u0007¢\u0006\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Lx8/b0;", "", "<init>", "()V", "Landroidx/work/g0$c;", "state", "", "j", "(Landroidx/work/g0$c;)I", "value", PhoneLaunchActivity.TAG, "(I)Landroidx/work/g0$c;", "Landroidx/work/a;", "backoffPolicy", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/work/a;)I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)Landroidx/work/a;", "Landroidx/work/w;", "networkType", "g", "(Landroidx/work/w;)I", "d", "(I)Landroidx/work/w;", "Landroidx/work/a0;", "policy", "h", "(Landroidx/work/a0;)I", "e", "(I)Landroidx/work/a0;", "", "Landroidx/work/e$c;", C20316m.f69555g, "", "i", "(Ljava/util/Set;)[B", "bytes", "b", "([B)Ljava/util/Set;", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: x8.b0 */
/* loaded from: classes12.dex */
public final class C81796b0 {

    /* renamed from: a */
    @NotNull
    public static final C81796b0 f338255a = new C81796b0();

    /* compiled from: WorkTypeConverters.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: x8.b0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f338256a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f338257b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f338258c;

        /* renamed from: d */
        public static final /* synthetic */ int[] f338259d;

        static {
            int[] iArr = new int[C4903g0.c.values().length];
            try {
                iArr[C4903g0.c.ENQUEUED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C4903g0.c.RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C4903g0.c.SUCCEEDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C4903g0.c.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[C4903g0.c.BLOCKED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[C4903g0.c.CANCELLED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f338256a = iArr;
            int[] iArr2 = new int[EnumC4890a.values().length];
            try {
                iArr2[EnumC4890a.EXPONENTIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC4890a.LINEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            f338257b = iArr2;
            int[] iArr3 = new int[EnumC4958w.values().length];
            try {
                iArr3[EnumC4958w.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[EnumC4958w.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[EnumC4958w.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[EnumC4958w.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[EnumC4958w.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            f338258c = iArr3;
            int[] iArr4 = new int[EnumC4891a0.values().length];
            try {
                iArr4[EnumC4891a0.RUN_AS_NON_EXPEDITED_WORK_REQUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr4[EnumC4891a0.DROP_WORK_REQUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            f338259d = iArr4;
        }
    }

    @JvmStatic
    /* renamed from: a */
    public static final int m259089a(@NotNull EnumC4890a backoffPolicy) {
        Intrinsics.checkNotNullParameter(backoffPolicy, "backoffPolicy");
        int i14 = a.f338257b[backoffPolicy.ordinal()];
        if (i14 == 1) {
            return 0;
        }
        if (i14 == 2) {
            return 1;
        }
        throw new NoWhenBranchMatchedException();
    }

    @JvmStatic
    @NotNull
    /* renamed from: b */
    public static final Set<C4898e.c> m259090b(@NotNull byte[] bytes) {
        ObjectInputStream objectInputStream;
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (bytes.length == 0) {
            return linkedHashSet;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        try {
            try {
                objectInputStream = new ObjectInputStream(byteArrayInputStream);
            } catch (IOException e14) {
                e14.printStackTrace();
            }
            try {
                int i14 = objectInputStream.readInt();
                for (int i15 = 0; i15 < i14; i15++) {
                    Uri uri = Uri.parse(objectInputStream.readUTF());
                    boolean z14 = objectInputStream.readBoolean();
                    Intrinsics.checkNotNullExpressionValue(uri, "uri");
                    linkedHashSet.add(new C4898e.c(uri, z14));
                }
                Unit unit = Unit.f159932a;
                CloseableKt.m123703a(objectInputStream, null);
                Unit unit2 = Unit.f159932a;
                CloseableKt.m123703a(byteArrayInputStream, null);
                return linkedHashSet;
            } finally {
            }
        } finally {
        }
    }

    @JvmStatic
    @NotNull
    /* renamed from: c */
    public static final EnumC4890a m259091c(int value) {
        if (value == 0) {
            return EnumC4890a.EXPONENTIAL;
        }
        if (value == 1) {
            return EnumC4890a.LINEAR;
        }
        throw new IllegalArgumentException("Could not convert " + value + " to BackoffPolicy");
    }

    @JvmStatic
    @NotNull
    /* renamed from: d */
    public static final EnumC4958w m259092d(int value) {
        if (value == 0) {
            return EnumC4958w.NOT_REQUIRED;
        }
        if (value == 1) {
            return EnumC4958w.CONNECTED;
        }
        if (value == 2) {
            return EnumC4958w.UNMETERED;
        }
        if (value == 3) {
            return EnumC4958w.NOT_ROAMING;
        }
        if (value == 4) {
            return EnumC4958w.METERED;
        }
        if (Build.VERSION.SDK_INT >= 30 && value == 5) {
            return EnumC4958w.TEMPORARILY_UNMETERED;
        }
        throw new IllegalArgumentException("Could not convert " + value + " to NetworkType");
    }

    @JvmStatic
    @NotNull
    /* renamed from: e */
    public static final EnumC4891a0 m259093e(int value) {
        if (value == 0) {
            return EnumC4891a0.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        }
        if (value == 1) {
            return EnumC4891a0.DROP_WORK_REQUEST;
        }
        throw new IllegalArgumentException("Could not convert " + value + " to OutOfQuotaPolicy");
    }

    @JvmStatic
    @NotNull
    /* renamed from: f */
    public static final C4903g0.c m259094f(int value) {
        if (value == 0) {
            return C4903g0.c.ENQUEUED;
        }
        if (value == 1) {
            return C4903g0.c.RUNNING;
        }
        if (value == 2) {
            return C4903g0.c.SUCCEEDED;
        }
        if (value == 3) {
            return C4903g0.c.FAILED;
        }
        if (value == 4) {
            return C4903g0.c.BLOCKED;
        }
        if (value == 5) {
            return C4903g0.c.CANCELLED;
        }
        throw new IllegalArgumentException("Could not convert " + value + " to State");
    }

    @JvmStatic
    /* renamed from: g */
    public static final int m259095g(@NotNull EnumC4958w networkType) {
        Intrinsics.checkNotNullParameter(networkType, "networkType");
        int i14 = a.f338258c[networkType.ordinal()];
        if (i14 == 1) {
            return 0;
        }
        if (i14 == 2) {
            return 1;
        }
        if (i14 == 3) {
            return 2;
        }
        if (i14 == 4) {
            return 3;
        }
        if (i14 == 5) {
            return 4;
        }
        if (Build.VERSION.SDK_INT >= 30 && networkType == EnumC4958w.TEMPORARILY_UNMETERED) {
            return 5;
        }
        throw new IllegalArgumentException("Could not convert " + networkType + " to int");
    }

    @JvmStatic
    /* renamed from: h */
    public static final int m259096h(@NotNull EnumC4891a0 policy) {
        Intrinsics.checkNotNullParameter(policy, "policy");
        int i14 = a.f338259d[policy.ordinal()];
        if (i14 == 1) {
            return 0;
        }
        if (i14 == 2) {
            return 1;
        }
        throw new NoWhenBranchMatchedException();
    }

    @JvmStatic
    @NotNull
    /* renamed from: i */
    public static final byte[] m259097i(@NotNull Set<C4898e.c> triggers) {
        Intrinsics.checkNotNullParameter(triggers, "triggers");
        if (triggers.isEmpty()) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeInt(triggers.size());
                for (C4898e.c cVar : triggers) {
                    objectOutputStream.writeUTF(cVar.getUri().toString());
                    objectOutputStream.writeBoolean(cVar.getIsTriggeredForDescendants());
                }
                Unit unit = Unit.f159932a;
                CloseableKt.m123703a(objectOutputStream, null);
                CloseableKt.m123703a(byteArrayOutputStream, null);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "outputStream.toByteArray()");
                return byteArray;
            } finally {
            }
        } finally {
        }
    }

    @JvmStatic
    /* renamed from: j */
    public static final int m259098j(@NotNull C4903g0.c state) {
        Intrinsics.checkNotNullParameter(state, "state");
        switch (a.f338256a[state.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
