package gi0;

import bf0.InterfaceC6448a;
import ci0.InterfaceC8224b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import java.util.Locale;
import ki0.SpanEvent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ng0.InterfaceC55055a;
import org.jetbrains.annotations.NotNull;

/* compiled from: SpanEventMapperWrapper.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\nB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lgi0/f;", "Lng0/a;", "Lki0/a;", "Lci0/b;", "wrappedEventMapper", "Lbf0/a;", "internalLogger", "<init>", "(Lci0/b;Lbf0/a;)V", "event", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lki0/a;)Lki0/a;", "Lci0/b;", "getWrappedEventMapper$dd_sdk_android_trace_release", "()Lci0/b;", "b", "Lbf0/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-trace_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: gi0.f */
/* loaded from: classes17.dex */
public final class C30149f implements InterfaceC55055a<SpanEvent> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8224b wrappedEventMapper;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* compiled from: SpanEventMapperWrapper.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: gi0.f$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ SpanEvent f112622d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(SpanEvent spanEvent) {
            super(0);
            this.f112622d = spanEvent;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "SpanEventMapper: the returned mapped object was not the same instance as the original object. This event will be dropped: %s", Arrays.copyOf(new Object[]{this.f112622d}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    public C30149f(@NotNull InterfaceC8224b wrappedEventMapper, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(wrappedEventMapper, "wrappedEventMapper");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        this.wrappedEventMapper = wrappedEventMapper;
        this.internalLogger = internalLogger;
    }

    @Override // ng0.InterfaceC55055a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SpanEvent map(@NotNull SpanEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        SpanEvent map = this.wrappedEventMapper.map(event);
        if (map == event) {
            return map;
        }
        InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.INFO, InterfaceC6448a.d.USER, new b(event), null, false, null, 56, null);
        return null;
    }
}
