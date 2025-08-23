package uf0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import ff0.EnumC27078c;
import ff0.InterfaceC27077b;
import ff0.RawBatchEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NoOpEventBatchWriter.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Luf0/m;", "Lff0/b;", "<init>", "()V", "Lff0/f;", "event", "", "batchMetadata", "Lff0/c;", ProductTemplateFailureEventKeys.EVENT_TYPE, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lff0/f;[BLff0/c;)Z", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: uf0.m */
/* loaded from: classes17.dex */
public final class C75588m implements InterfaceC27077b {
    @Override // ff0.InterfaceC27077b
    /* renamed from: a */
    public boolean mo80390a(@NotNull RawBatchEvent event, byte[] batchMetadata, @NotNull EnumC27078c eventType) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return true;
    }
}
