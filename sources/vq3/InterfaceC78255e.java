package vq3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Clock.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, m122960d2 = {"Lvq3/e;", "Lvq3/b;", "Lvq3/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lvq3/f;", "", "b", "()V", "shutdown", "kronos-java"}, m122961k = 1, m122962mv = {1, 4, 0})
/* renamed from: vq3.e */
/* loaded from: classes11.dex */
public interface InterfaceC78255e extends InterfaceC78252b {

    /* compiled from: Clock.kt */
    @Metadata(m122958bv = {1, 0, 3}, m122961k = 3, m122962mv = {1, 4, 0})
    /* renamed from: vq3.e$a */
    public static final class a {
        /* renamed from: a */
        public static long m245812a(@NotNull InterfaceC78255e interfaceC78255e) {
            return interfaceC78255e.mo245810a().getPosixTimeMs();
        }
    }

    @NotNull
    /* renamed from: a */
    KronosTime mo245810a();

    /* renamed from: b */
    void mo245811b();

    void shutdown();
}
