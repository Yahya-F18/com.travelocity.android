package ig0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import ff0.EnumC27078c;
import ff0.RawBatchEvent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PersistenceStrategy.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\bg\u0018\u00002\u00020\u0001:\u0002\t\u0014J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H'¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH'¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH'¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH'¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0010H'¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0000H&¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lig0/b;", "", "Lff0/f;", "event", "", "batchMetadata", "Lff0/c;", ProductTemplateFailureEventKeys.EVENT_TYPE, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lff0/f;[BLff0/c;)Z", "Lig0/b$a;", PhoneLaunchActivity.TAG, "()Lig0/b$a;", "", "batchId", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)V", "d", "b", "()V", "targetStrategy", "e", "(Lig0/b;)V", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: ig0.b */
/* loaded from: classes17.dex */
public interface InterfaceC34214b {

    /* compiled from: PersistenceStrategy.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m122960d2 = {"Lig0/b$a;", "", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ig0.b$a */
    public static final /* data */ class a {
    }

    /* compiled from: PersistenceStrategy.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m122960d2 = {"Lig0/b$b;", "", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ig0.b$b */
    public interface b {
    }

    /* renamed from: a */
    boolean mo101931a(@NotNull RawBatchEvent event, byte[] batchMetadata, @NotNull EnumC27078c eventType);

    /* renamed from: b */
    void mo101932b();

    /* renamed from: c */
    void mo101933c(@NotNull String batchId);

    /* renamed from: d */
    void mo101934d(@NotNull String batchId);

    /* renamed from: e */
    void mo101935e(@NotNull InterfaceC34214b targetStrategy);

    /* renamed from: f */
    a mo101936f();
}
