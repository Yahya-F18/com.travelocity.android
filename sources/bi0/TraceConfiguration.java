package bi0;

import ci0.C8223a;
import ci0.InterfaceC8224b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TraceConfiguration.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0012B#\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lbi0/c;", "", "", "customEndpointUrl", "Lci0/b;", "eventMapper", "", "networkInfoEnabled", "<init>", "(Ljava/lang/String;Lci0/b;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lci0/b;", "()Lci0/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "()Z", "dd-sdk-android-trace_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: bi0.c, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class TraceConfiguration {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String customEndpointUrl;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC8224b eventMapper;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean networkInfoEnabled;

    /* compiled from: TraceConfiguration.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\bR\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lbi0/c$a;", "", "<init>", "()V", "Lbi0/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lbi0/c;", "", "Ljava/lang/String;", "customEndpointUrl", "Lci0/b;", "b", "Lci0/b;", "spanEventMapper", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "networkInfoEnabled", "dd-sdk-android-trace_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: bi0.c$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        public String customEndpointUrl;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public InterfaceC8224b spanEventMapper = new C8223a();

        /* renamed from: c, reason: from kotlin metadata */
        public boolean networkInfoEnabled = true;

        @NotNull
        /* renamed from: a */
        public final TraceConfiguration m28657a() {
            return new TraceConfiguration(this.customEndpointUrl, this.spanEventMapper, this.networkInfoEnabled);
        }
    }

    public TraceConfiguration(String str, @NotNull InterfaceC8224b eventMapper, boolean z14) {
        Intrinsics.checkNotNullParameter(eventMapper, "eventMapper");
        this.customEndpointUrl = str;
        this.eventMapper = eventMapper;
        this.networkInfoEnabled = z14;
    }

    /* renamed from: a, reason: from getter */
    public final String getCustomEndpointUrl() {
        return this.customEndpointUrl;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final InterfaceC8224b getEventMapper() {
        return this.eventMapper;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getNetworkInfoEnabled() {
        return this.networkInfoEnabled;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TraceConfiguration)) {
            return false;
        }
        TraceConfiguration traceConfiguration = (TraceConfiguration) other;
        return Intrinsics.m123810e(this.customEndpointUrl, traceConfiguration.customEndpointUrl) && Intrinsics.m123810e(this.eventMapper, traceConfiguration.eventMapper) && this.networkInfoEnabled == traceConfiguration.networkInfoEnabled;
    }

    public int hashCode() {
        String str = this.customEndpointUrl;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.eventMapper.hashCode()) * 31) + Boolean.hashCode(this.networkInfoEnabled);
    }

    @NotNull
    public String toString() {
        return "TraceConfiguration(customEndpointUrl=" + this.customEndpointUrl + ", eventMapper=" + this.eventMapper + ", networkInfoEnabled=" + this.networkInfoEnabled + ")";
    }
}
