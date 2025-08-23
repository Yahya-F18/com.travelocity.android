package zv3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84108p1;

/* compiled from: Channels.common.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a!\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\u0007\u001a\u00020\u00068\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lzv3/v;", "", "cause", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzv3/v;Ljava/lang/Throwable;)V", "", "DEFAULT_CLOSE_MESSAGE", "Ljava/lang/String;", "kotlinx-coroutines-core"}, m122961k = 5, m122962mv = {2, 0, 0}, m122964xi = 48, m122965xs = "kotlinx/coroutines/channels/ChannelsKt")
@SourceDebugExtension
/* renamed from: zv3.p */
/* loaded from: classes11.dex */
public final /* synthetic */ class C88757p {
    @PublishedApi
    /* renamed from: a */
    public static final void m278957a(@NotNull InterfaceC88763v<?> interfaceC88763v, Throwable th4) {
        if (th4 != null) {
            cancellationExceptionM264722a = th4 instanceof CancellationException ? (CancellationException) th4 : null;
            if (cancellationExceptionM264722a == null) {
                cancellationExceptionM264722a = C84108p1.m264722a("Channel was consumed, consumer had failed", th4);
            }
        }
        interfaceC88763v.mo278841d(cancellationExceptionM264722a);
    }
}
