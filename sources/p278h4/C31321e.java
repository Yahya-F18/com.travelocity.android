package p278h4;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p278h4.AbstractC31320d;

/* compiled from: PreferencesFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a+\u0010\u0007\u001a\u00020\u00062\u001a\u0010\u0005\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\"\u0006\u0012\u0002\b\u00030\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lh4/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lh4/d;", "", "Lh4/d$b;", "pairs", "Lh4/a;", "b", "([Lh4/d$b;)Lh4/a;", "datastore-preferences-core"}, m122961k = 2, m122962mv = {1, 5, 1}, m122964xi = 48)
@JvmName
/* renamed from: h4.e */
/* loaded from: classes.dex */
public final class C31321e {
    @JvmName
    @NotNull
    /* renamed from: a */
    public static final AbstractC31320d m93327a() {
        return new C31317a(null, true, 1, null);
    }

    @JvmName
    @NotNull
    /* renamed from: b */
    public static final C31317a m93328b(@NotNull AbstractC31320d.b<?>... pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        C31317a c31317a = new C31317a(null, false, 1, null);
        c31317a.m93315h((AbstractC31320d.b[]) Arrays.copyOf(pairs, pairs.length));
        return c31317a;
    }
}
