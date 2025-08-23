package ig0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import ff0.EnumC27078c;
import ff0.RawBatchEvent;
import ig0.InterfaceC34214b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NoOpPersistenceStrategy.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lig0/a;", "Lig0/b;", "<init>", "()V", "Lff0/f;", "event", "", "batchMetadata", "Lff0/c;", ProductTemplateFailureEventKeys.EVENT_TYPE, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lff0/f;[BLff0/c;)Z", "Lig0/b$a;", PhoneLaunchActivity.TAG, "()Lig0/b$a;", "", "batchId", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)V", "d", "b", "targetStrategy", "e", "(Lig0/b;)V", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: ig0.a */
/* loaded from: classes17.dex */
public final class C34213a implements InterfaceC34214b {
    @Override // ig0.InterfaceC34214b
    /* renamed from: a */
    public boolean mo101931a(@NotNull RawBatchEvent event, byte[] batchMetadata, @NotNull EnumC27078c eventType) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return false;
    }

    @Override // ig0.InterfaceC34214b
    /* renamed from: c */
    public void mo101933c(@NotNull String batchId) {
        Intrinsics.checkNotNullParameter(batchId, "batchId");
    }

    @Override // ig0.InterfaceC34214b
    /* renamed from: d */
    public void mo101934d(@NotNull String batchId) {
        Intrinsics.checkNotNullParameter(batchId, "batchId");
    }

    @Override // ig0.InterfaceC34214b
    /* renamed from: e */
    public void mo101935e(@NotNull InterfaceC34214b targetStrategy) {
        Intrinsics.checkNotNullParameter(targetStrategy, "targetStrategy");
    }

    @Override // ig0.InterfaceC34214b
    /* renamed from: f */
    public InterfaceC34214b.a mo101936f() {
        return null;
    }

    @Override // ig0.InterfaceC34214b
    /* renamed from: b */
    public void mo101932b() {
    }
}
