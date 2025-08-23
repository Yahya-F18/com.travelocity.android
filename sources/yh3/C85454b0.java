package yh3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlushStatistics.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\u0011\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lyh3/b0;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)V", "numEvents", "Lyh3/a0;", "b", "Lyh3/a0;", "()Lyh3/a0;", "d", "(Lyh3/a0;)V", "result", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: yh3.b0 */
/* loaded from: classes7.dex */
public final class C85454b0 {

    /* renamed from: a, reason: from kotlin metadata */
    public int numEvents;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public EnumC85452a0 result = EnumC85452a0.SUCCESS;

    /* renamed from: a, reason: from getter */
    public final int getNumEvents() {
        return this.numEvents;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC85452a0 getResult() {
        return this.result;
    }

    /* renamed from: c */
    public final void m268484c(int i14) {
        this.numEvents = i14;
    }

    /* renamed from: d */
    public final void m268485d(@NotNull EnumC85452a0 enumC85452a0) {
        Intrinsics.checkNotNullParameter(enumC85452a0, "<set-?>");
        this.result = enumC85452a0;
    }
}
