package vg0;

import bi0.EnumC6596d;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pg0.EnumC60024b;

/* compiled from: TracingHeaderTypeUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004*\f\b\u0002\u0010\u0005\"\u00020\u00012\u00020\u0001¨\u0006\u0006"}, m122960d2 = {"Lbi0/d;", "Lpg0/b;", "Lcom/datadog/android/okhttp/internal/trace/InternalTracingHeaderType;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lbi0/d;)Lpg0/b;", "InternalTracingHeaderType", "dd-sdk-android-okhttp_release"}, m122961k = 2, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: vg0.a */
/* loaded from: classes17.dex */
public final class C77763a {

    /* compiled from: TracingHeaderTypeUtils.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vg0.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f317264a;

        static {
            int[] iArr = new int[EnumC6596d.values().length];
            try {
                iArr[EnumC6596d.DATADOG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6596d.B3.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6596d.B3MULTI.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC6596d.TRACECONTEXT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f317264a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final EnumC60024b m243892a(@NotNull EnumC6596d enumC6596d) {
        Intrinsics.checkNotNullParameter(enumC6596d, "<this>");
        int i14 = a.f317264a[enumC6596d.ordinal()];
        if (i14 == 1) {
            return EnumC60024b.DATADOG;
        }
        if (i14 == 2) {
            return EnumC60024b.B3;
        }
        if (i14 == 3) {
            return EnumC60024b.B3MULTI;
        }
        if (i14 == 4) {
            return EnumC60024b.TRACECONTEXT;
        }
        throw new NoWhenBranchMatchedException();
    }
}
