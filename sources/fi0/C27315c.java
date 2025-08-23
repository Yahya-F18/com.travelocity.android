package fi0;

import bf0.InterfaceC6448a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import df0.InterfaceC21725e;
import gi0.InterfaceC30146c;
import ij0.InterfaceC34718a;
import java.util.Set;
import ji0.InterfaceC36670a;
import jj0.C36705a;
import ki0.SpanEvent;
import kotlin.Metadata;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.Intrinsics;
import ng0.InterfaceC55055a;
import org.jetbrains.annotations.NotNull;

/* compiled from: OtelTraceWriter.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0000\u0018\u0000 !2\u00020\u0001:\u0001\"BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R&\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006#"}, m122960d2 = {"Lfi0/c;", "Lij0/a;", "Ldf0/e;", "sdkCore", "Lgi0/c;", "Ljj0/a;", "Lki0/a;", "ddSpanToSpanEventMapper", "Lng0/a;", "eventMapper", "Lji0/a;", "serializer", "Lbf0/a;", "internalLogger", "<init>", "(Ldf0/e;Lgi0/c;Lng0/a;Lji0/a;Lbf0/a;)V", "", "close", "()V", "d", "Ldf0/e;", "e", "Lgi0/c;", "getDdSpanToSpanEventMapper$dd_sdk_android_trace_release", "()Lgi0/c;", PhoneLaunchActivity.TAG, "Lng0/a;", "getEventMapper$dd_sdk_android_trace_release", "()Lng0/a;", "g", "Lji0/a;", "h", "Lbf0/a;", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "dd-sdk-android-trace_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: fi0.c */
/* loaded from: classes17.dex */
public final class C27315c implements InterfaceC34718a {

    /* renamed from: j */
    @NotNull
    public static final Set<Integer> f100414j = C41081x.m123634j(0, -1);

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC21725e sdkCore;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC30146c<C36705a, SpanEvent> ddSpanToSpanEventMapper;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC55055a<SpanEvent> eventMapper;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC36670a<SpanEvent> serializer;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    public C27315c(@NotNull InterfaceC21725e sdkCore, @NotNull InterfaceC30146c<C36705a, SpanEvent> ddSpanToSpanEventMapper, @NotNull InterfaceC55055a<SpanEvent> eventMapper, @NotNull InterfaceC36670a<SpanEvent> serializer, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Intrinsics.checkNotNullParameter(ddSpanToSpanEventMapper, "ddSpanToSpanEventMapper");
        Intrinsics.checkNotNullParameter(eventMapper, "eventMapper");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        this.sdkCore = sdkCore;
        this.ddSpanToSpanEventMapper = ddSpanToSpanEventMapper;
        this.eventMapper = eventMapper;
        this.serializer = serializer;
        this.internalLogger = internalLogger;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
