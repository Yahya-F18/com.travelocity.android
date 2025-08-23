package fh0;

import bh0.EnumC6538k;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import dh0.Time;
import eh0.ResourceTiming;
import io.ably.lib.transport.Defaults;
import java.util.List;
import java.util.Map;
import kf0.ThreadDump;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pg0.AbstractC60023a;
import vh0.ActionEvent;
import zg0.EnumC87224c;
import zg0.EnumC87226e;
import zg0.EnumC87228g;
import zg0.EnumC87230i;
import zg0.EnumC87231j;

/* compiled from: RumRawEvent.kt */
@Metadata(m122959d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:#\u0005\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001#*+,-./0123456789:;<=>?@ABCDEFGHIJKL¨\u0006M"}, m122960d2 = {"Lfh0/e;", "", "<init>", "()V", "Ldh0/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ldh0/d;", "eventTime", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "a0", "b0", "c0", "d0", "e0", "f0", "g0", "h0", "i0", "Lfh0/e$a;", "Lfh0/e$b;", "Lfh0/e$c;", "Lfh0/e$d;", "Lfh0/e$e;", "Lfh0/e$f;", "Lfh0/e$g;", "Lfh0/e$h;", "Lfh0/e$i;", "Lfh0/e$j;", "Lfh0/e$k;", "Lfh0/e$l;", "Lfh0/e$m;", "Lfh0/e$n;", "Lfh0/e$o;", "Lfh0/e$p;", "Lfh0/e$q;", "Lfh0/e$r;", "Lfh0/e$s;", "Lfh0/e$t;", "Lfh0/e$u;", "Lfh0/e$v;", "Lfh0/e$w;", "Lfh0/e$x;", "Lfh0/e$y;", "Lfh0/e$z;", "Lfh0/e$a0;", "Lfh0/e$b0;", "Lfh0/e$c0;", "Lfh0/e$d0;", "Lfh0/e$e0;", "Lfh0/e$f0;", "Lfh0/e$g0;", "Lfh0/e$h0;", "Lfh0/e$i0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: fh0.e */
/* loaded from: classes17.dex */
public abstract class AbstractC27265e {

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0080\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001e\u001a\u0004\b!\u0010 R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$R%\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t8\u0006¢\u0006\f\n\u0004\b!\u0010%\u001a\u0004\b\u001d\u0010&R\u001a\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010'\u001a\u0004\b\u0019\u0010(¨\u0006)"}, m122960d2 = {"Lfh0/e$a0;", "Lfh0/e;", "", Element.JSON_PROPERTY_KEY, "", "statusCode", "size", "Lzg0/i;", "kind", "", "", C20314k.a.f69536h, "Ldh0/d;", "eventTime", "<init>", "(Ljava/lang/Object;Ljava/lang/Long;Ljava/lang/Long;Lzg0/i;Ljava/util/Map;Ldh0/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/Object;", "b", "Ljava/lang/Long;", PhoneLaunchActivity.TAG, "()Ljava/lang/Long;", "e", "d", "Lzg0/i;", "()Lzg0/i;", "Ljava/util/Map;", "()Ljava/util/Map;", "Ldh0/d;", "()Ldh0/d;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$a0, reason: from toString */
    public static final /* data */ class StopResource extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Object key;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Long statusCode;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Long size;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC87230i kind;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, Object> attributes;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StopResource(@NotNull Object key, Long l14, Long l15, @NotNull EnumC87230i kind, @NotNull Map<String, ? extends Object> attributes, @NotNull Time eventTime) {
            super(null);
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(attributes, "attributes");
            Intrinsics.checkNotNullParameter(eventTime, "eventTime");
            this.key = key;
            this.statusCode = l14;
            this.size = l15;
            this.kind = kind;
            this.attributes = attributes;
            this.eventTime = eventTime;
        }

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        @NotNull
        /* renamed from: b */
        public final Map<String, Object> m80866b() {
            return this.attributes;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Object getKey() {
            return this.key;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final EnumC87230i getKind() {
            return this.kind;
        }

        /* renamed from: e, reason: from getter */
        public final Long getSize() {
            return this.size;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StopResource)) {
                return false;
            }
            StopResource stopResource = (StopResource) other;
            return Intrinsics.m123810e(this.key, stopResource.key) && Intrinsics.m123810e(this.statusCode, stopResource.statusCode) && Intrinsics.m123810e(this.size, stopResource.size) && this.kind == stopResource.kind && Intrinsics.m123810e(this.attributes, stopResource.attributes) && Intrinsics.m123810e(this.eventTime, stopResource.eventTime);
        }

        /* renamed from: f, reason: from getter */
        public final Long getStatusCode() {
            return this.statusCode;
        }

        public int hashCode() {
            int iHashCode = this.key.hashCode() * 31;
            Long l14 = this.statusCode;
            int iHashCode2 = (iHashCode + (l14 == null ? 0 : l14.hashCode())) * 31;
            Long l15 = this.size;
            return ((((((iHashCode2 + (l15 != null ? l15.hashCode() : 0)) * 31) + this.kind.hashCode()) * 31) + this.attributes.hashCode()) * 31) + this.eventTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "StopResource(key=" + this.key + ", statusCode=" + this.statusCode + ", size=" + this.size + ", kind=" + this.kind + ", attributes=" + this.attributes + ", eventTime=" + this.eventTime + ")";
        }
    }

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0011\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0004R\u0017\u0010 \u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\"\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b!\u0010\u0004R\u0019\u0010#\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u0018\u0010\u0004R%\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\b0$8\u0006¢\u0006\f\n\u0004\b!\u0010%\u001a\u0004\b\u0013\u0010&R\u001a\u0010+\u001a\u00020(8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010)\u001a\u0004\b\r\u0010*¨\u0006,"}, m122960d2 = {"Lfh0/e$c0;", "Lfh0/e;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "d", "()Ljava/lang/Object;", Element.JSON_PROPERTY_KEY, "", "b", "Ljava/lang/Long;", "h", "()Ljava/lang/Long;", "statusCode", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "e", GrowthMobileProviderImpl.MESSAGE, "Lzg0/e;", "Lzg0/e;", PhoneLaunchActivity.TAG, "()Lzg0/e;", "source", "g", "stackTrace", "errorType", "", "Ljava/util/Map;", "()Ljava/util/Map;", C20314k.a.f69536h, "Ldh0/d;", "Ldh0/d;", "()Ldh0/d;", "eventTime", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$c0, reason: from toString */
    public static final /* data */ class StopResourceWithStackTrace extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Object key;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Long statusCode;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String message;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC87226e source;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String stackTrace;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final String errorType;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, Object> attributes;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        @NotNull
        /* renamed from: b */
        public final Map<String, Object> m80882b() {
            return this.attributes;
        }

        /* renamed from: c, reason: from getter */
        public final String getErrorType() {
            return this.errorType;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final Object getKey() {
            return this.key;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StopResourceWithStackTrace)) {
                return false;
            }
            StopResourceWithStackTrace stopResourceWithStackTrace = (StopResourceWithStackTrace) other;
            return Intrinsics.m123810e(this.key, stopResourceWithStackTrace.key) && Intrinsics.m123810e(this.statusCode, stopResourceWithStackTrace.statusCode) && Intrinsics.m123810e(this.message, stopResourceWithStackTrace.message) && this.source == stopResourceWithStackTrace.source && Intrinsics.m123810e(this.stackTrace, stopResourceWithStackTrace.stackTrace) && Intrinsics.m123810e(this.errorType, stopResourceWithStackTrace.errorType) && Intrinsics.m123810e(this.attributes, stopResourceWithStackTrace.attributes) && Intrinsics.m123810e(this.eventTime, stopResourceWithStackTrace.eventTime);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final EnumC87226e getSource() {
            return this.source;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String getStackTrace() {
            return this.stackTrace;
        }

        /* renamed from: h, reason: from getter */
        public final Long getStatusCode() {
            return this.statusCode;
        }

        public int hashCode() {
            int iHashCode = this.key.hashCode() * 31;
            Long l14 = this.statusCode;
            int iHashCode2 = (((((((iHashCode + (l14 == null ? 0 : l14.hashCode())) * 31) + this.message.hashCode()) * 31) + this.source.hashCode()) * 31) + this.stackTrace.hashCode()) * 31;
            String str = this.errorType;
            return ((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.attributes.hashCode()) * 31) + this.eventTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "StopResourceWithStackTrace(key=" + this.key + ", statusCode=" + this.statusCode + ", message=" + this.message + ", source=" + this.source + ", stackTrace=" + this.stackTrace + ", errorType=" + this.errorType + ", attributes=" + this.attributes + ", eventTime=" + this.eventTime + ")";
        }
    }

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0080\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lfh0/e$d0;", "Lfh0/e;", "Ldh0/d;", "eventTime", "<init>", "(Ldh0/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ldh0/d;", "()Ldh0/d;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$d0, reason: from toString */
    public static final /* data */ class StopSession extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        /* JADX WARN: Multi-variable type inference failed */
        public StopSession() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StopSession) && Intrinsics.m123810e(this.eventTime, ((StopSession) other).eventTime);
        }

        public int hashCode() {
            return this.eventTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "StopSession(eventTime=" + this.eventTime + ")";
        }

        public /* synthetic */ StopSession(Time time, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? new Time(0L, 0L, 3, null) : time);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StopSession(@NotNull Time eventTime) {
            super(null);
            Intrinsics.checkNotNullParameter(eventTime, "eventTime");
            this.eventTime = eventTime;
        }
    }

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004R\u0017\u0010\u0014\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\u00020\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0016\u001a\u0004\b\r\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lfh0/e$e;", "Lfh0/e;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "name", "Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/Object;", "value", "Ldh0/d;", "Ldh0/d;", "()Ldh0/d;", "eventTime", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$e, reason: from toString */
    public static final /* data */ class AddFeatureFlagEvaluation extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String name;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Object value;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Object getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AddFeatureFlagEvaluation)) {
                return false;
            }
            AddFeatureFlagEvaluation addFeatureFlagEvaluation = (AddFeatureFlagEvaluation) other;
            return Intrinsics.m123810e(this.name, addFeatureFlagEvaluation.name) && Intrinsics.m123810e(this.value, addFeatureFlagEvaluation.value) && Intrinsics.m123810e(this.eventTime, addFeatureFlagEvaluation.eventTime);
        }

        public int hashCode() {
            return (((this.name.hashCode() * 31) + this.value.hashCode()) * 31) + this.eventTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "AddFeatureFlagEvaluation(name=" + this.name + ", value=" + this.value + ", eventTime=" + this.eventTime + ")";
        }
    }

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0080\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R%\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0015\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lfh0/e$e0;", "Lfh0/e;", "Lfh0/h;", Element.JSON_PROPERTY_KEY, "", "", "", C20314k.a.f69536h, "Ldh0/d;", "eventTime", "<init>", "(Lfh0/h;Ljava/util/Map;Ldh0/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lfh0/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lfh0/h;", "b", "Ljava/util/Map;", "()Ljava/util/Map;", "Ldh0/d;", "()Ldh0/d;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$e0, reason: from toString */
    public static final /* data */ class StopView extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final RumScopeKey key;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, Object> attributes;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StopView(@NotNull RumScopeKey key, @NotNull Map<String, ? extends Object> attributes, @NotNull Time eventTime) {
            super(null);
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(attributes, "attributes");
            Intrinsics.checkNotNullParameter(eventTime, "eventTime");
            this.key = key;
            this.attributes = attributes;
            this.eventTime = eventTime;
        }

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        @NotNull
        /* renamed from: b */
        public final Map<String, Object> m80901b() {
            return this.attributes;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final RumScopeKey getKey() {
            return this.key;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StopView)) {
                return false;
            }
            StopView stopView = (StopView) other;
            return Intrinsics.m123810e(this.key, stopView.key) && Intrinsics.m123810e(this.attributes, stopView.attributes) && Intrinsics.m123810e(this.eventTime, stopView.eventTime);
        }

        public int hashCode() {
            return (((this.key.hashCode() * 31) + this.attributes.hashCode()) * 31) + this.eventTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "StopView(key=" + this.key + ", attributes=" + this.attributes + ", eventTime=" + this.eventTime + ")";
        }
    }

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0017\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001b\u001a\u00020\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u000e\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lfh0/e$g0;", "Lfh0/e;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lzg0/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lzg0/g;", "b", "()Lzg0/g;", "metric", "", "D", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()D", "value", "Ldh0/d;", "Ldh0/d;", "()Ldh0/d;", "eventTime", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$g0, reason: from toString */
    public static final /* data */ class UpdatePerformanceMetric extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC87228g metric;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final double value;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final EnumC87228g getMetric() {
            return this.metric;
        }

        /* renamed from: c, reason: from getter */
        public final double getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdatePerformanceMetric)) {
                return false;
            }
            UpdatePerformanceMetric updatePerformanceMetric = (UpdatePerformanceMetric) other;
            return this.metric == updatePerformanceMetric.metric && Double.compare(this.value, updatePerformanceMetric.value) == 0 && Intrinsics.m123810e(this.eventTime, updatePerformanceMetric.eventTime);
        }

        public int hashCode() {
            return (((this.metric.hashCode() * 31) + Double.hashCode(this.value)) * 31) + this.eventTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "UpdatePerformanceMetric(metric=" + this.metric + ", value=" + this.value + ", eventTime=" + this.eventTime + ")";
        }
    }

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0011\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\r\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lfh0/e$i;", "Lfh0/e;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "b", "()Z", "overwrite", "Ldh0/d;", "Ldh0/d;", "()Ldh0/d;", "eventTime", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$i, reason: from toString */
    public static final /* data */ class AddViewLoadingTime extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean overwrite;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getOverwrite() {
            return this.overwrite;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AddViewLoadingTime)) {
                return false;
            }
            AddViewLoadingTime addViewLoadingTime = (AddViewLoadingTime) other;
            return this.overwrite == addViewLoadingTime.overwrite && Intrinsics.m123810e(this.eventTime, addViewLoadingTime.eventTime);
        }

        public int hashCode() {
            return (Boolean.hashCode(this.overwrite) * 31) + this.eventTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "AddViewLoadingTime(overwrite=" + this.overwrite + ", eventTime=" + this.eventTime + ")";
        }
    }

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0080\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lfh0/e$i0;", "Lfh0/e;", "Ldh0/d;", "eventTime", "<init>", "(Ldh0/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ldh0/d;", "()Ldh0/d;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$i0, reason: from toString */
    public static final /* data */ class WebViewEvent extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        /* JADX WARN: Multi-variable type inference failed */
        public WebViewEvent() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof WebViewEvent) && Intrinsics.m123810e(this.eventTime, ((WebViewEvent) other).eventTime);
        }

        public int hashCode() {
            return this.eventTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "WebViewEvent(eventTime=" + this.eventTime + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WebViewEvent(@NotNull Time eventTime) {
            super(null);
            Intrinsics.checkNotNullParameter(eventTime, "eventTime");
            this.eventTime = eventTime;
        }

        public /* synthetic */ WebViewEvent(Time time, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? new Time(0L, 0L, 3, null) : time);
        }
    }

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lfh0/e$j;", "Lfh0/e;", "Ldh0/d;", "eventTime", "", "applicationStartupNanos", "<init>", "(Ldh0/d;J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ldh0/d;", "()Ldh0/d;", "b", "J", "()J", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$j, reason: from toString */
    public static final /* data */ class ApplicationStarted extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final long applicationStartupNanos;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ApplicationStarted(@NotNull Time eventTime, long j14) {
            super(null);
            Intrinsics.checkNotNullParameter(eventTime, "eventTime");
            this.eventTime = eventTime;
            this.applicationStartupNanos = j14;
        }

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        /* renamed from: b, reason: from getter */
        public final long getApplicationStartupNanos() {
            return this.applicationStartupNanos;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ApplicationStarted)) {
                return false;
            }
            ApplicationStarted applicationStarted = (ApplicationStarted) other;
            return Intrinsics.m123810e(this.eventTime, applicationStarted.eventTime) && this.applicationStartupNanos == applicationStarted.applicationStartupNanos;
        }

        public int hashCode() {
            return (this.eventTime.hashCode() * 31) + Long.hashCode(this.applicationStartupNanos);
        }

        @NotNull
        public String toString() {
            return "ApplicationStarted(eventTime=" + this.eventTime + ", applicationStartupNanos=" + this.applicationStartupNanos + ")";
        }
    }

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0080\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lfh0/e$m;", "Lfh0/e;", "Ldh0/d;", "eventTime", "<init>", "(Ldh0/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ldh0/d;", "()Ldh0/d;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$m, reason: from toString */
    public static final /* data */ class KeepAlive extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        /* JADX WARN: Multi-variable type inference failed */
        public KeepAlive() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof KeepAlive) && Intrinsics.m123810e(this.eventTime, ((KeepAlive) other).eventTime);
        }

        public int hashCode() {
            return this.eventTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "KeepAlive(eventTime=" + this.eventTime + ")";
        }

        public /* synthetic */ KeepAlive(Time time, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? new Time(0L, 0L, 3, null) : time);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public KeepAlive(@NotNull Time eventTime) {
            super(null);
            Intrinsics.checkNotNullParameter(eventTime, "eventTime");
            this.eventTime = eventTime;
        }
    }

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0080\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lfh0/e$p;", "Lfh0/e;", "Ldh0/d;", "eventTime", "<init>", "(Ldh0/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ldh0/d;", "()Ldh0/d;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$p, reason: from toString */
    public static final /* data */ class ResetSession extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        /* JADX WARN: Multi-variable type inference failed */
        public ResetSession() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ResetSession) && Intrinsics.m123810e(this.eventTime, ((ResetSession) other).eventTime);
        }

        public int hashCode() {
            return this.eventTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "ResetSession(eventTime=" + this.eventTime + ")";
        }

        public /* synthetic */ ResetSession(Time time, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? new Time(0L, 0L, 3, null) : time);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ResetSession(@NotNull Time eventTime) {
            super(null);
            Intrinsics.checkNotNullParameter(eventTime, "eventTime");
            this.eventTime = eventTime;
        }
    }

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0080\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lfh0/e$t;", "Lfh0/e;", "Ldh0/d;", "eventTime", "<init>", "(Ldh0/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ldh0/d;", "()Ldh0/d;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$t, reason: from toString */
    public static final /* data */ class SendCustomActionNow extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        /* JADX WARN: Multi-variable type inference failed */
        public SendCustomActionNow() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SendCustomActionNow) && Intrinsics.m123810e(this.eventTime, ((SendCustomActionNow) other).eventTime);
        }

        public int hashCode() {
            return this.eventTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "SendCustomActionNow(eventTime=" + this.eventTime + ")";
        }

        public /* synthetic */ SendCustomActionNow(Time time, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? new Time(0L, 0L, 3, null) : time);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SendCustomActionNow(@NotNull Time eventTime) {
            super(null);
            Intrinsics.checkNotNullParameter(eventTime, "eventTime");
            this.eventTime = eventTime;
        }
    }

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\u00020\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0016\u001a\u0004\b\r\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lfh0/e$u;", "Lfh0/e;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", Element.JSON_PROPERTY_KEY, "Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/Object;", "value", "Ldh0/d;", "Ldh0/d;", "()Ldh0/d;", "eventTime", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$u, reason: from toString */
    public static final /* data */ class SetInternalViewAttribute extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String key;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Object value;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* renamed from: c, reason: from getter */
        public final Object getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SetInternalViewAttribute)) {
                return false;
            }
            SetInternalViewAttribute setInternalViewAttribute = (SetInternalViewAttribute) other;
            return Intrinsics.m123810e(this.key, setInternalViewAttribute.key) && Intrinsics.m123810e(this.value, setInternalViewAttribute.value) && Intrinsics.m123810e(this.eventTime, setInternalViewAttribute.eventTime);
        }

        public int hashCode() {
            int iHashCode = this.key.hashCode() * 31;
            Object obj = this.value;
            return ((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31) + this.eventTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "SetInternalViewAttribute(key=" + this.key + ", value=" + this.value + ", eventTime=" + this.eventTime + ")";
        }
    }

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0014\b\u0080\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R%\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\t0\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010!\u001a\u0004\b\u001b\u0010\"R\u001a\u0010\f\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010#\u001a\u0004\b\u0017\u0010$¨\u0006%"}, m122960d2 = {"Lfh0/e$w;", "Lfh0/e;", "Lzg0/c;", "type", "", "name", "", "waitForStop", "", "", C20314k.a.f69536h, "Ldh0/d;", "eventTime", "<init>", "(Lzg0/c;Ljava/lang/String;ZLjava/util/Map;Ldh0/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lzg0/c;", "d", "()Lzg0/c;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "e", "()Z", "Ljava/util/Map;", "()Ljava/util/Map;", "Ldh0/d;", "()Ldh0/d;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$w, reason: from toString */
    public static final /* data */ class StartAction extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC87224c type;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String name;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean waitForStop;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, Object> attributes;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StartAction(@NotNull EnumC87224c type, @NotNull String name, boolean z14, @NotNull Map<String, ? extends Object> attributes, @NotNull Time eventTime) {
            super(null);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(attributes, "attributes");
            Intrinsics.checkNotNullParameter(eventTime, "eventTime");
            this.type = type;
            this.name = name;
            this.waitForStop = z14;
            this.attributes = attributes;
            this.eventTime = eventTime;
        }

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        @NotNull
        /* renamed from: b */
        public final Map<String, Object> m80933b() {
            return this.attributes;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final EnumC87224c getType() {
            return this.type;
        }

        /* renamed from: e, reason: from getter */
        public final boolean getWaitForStop() {
            return this.waitForStop;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StartAction)) {
                return false;
            }
            StartAction startAction = (StartAction) other;
            return this.type == startAction.type && Intrinsics.m123810e(this.name, startAction.name) && this.waitForStop == startAction.waitForStop && Intrinsics.m123810e(this.attributes, startAction.attributes) && Intrinsics.m123810e(this.eventTime, startAction.eventTime);
        }

        public int hashCode() {
            return (((((((this.type.hashCode() * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.waitForStop)) * 31) + this.attributes.hashCode()) * 31) + this.eventTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "StartAction(type=" + this.type + ", name=" + this.name + ", waitForStop=" + this.waitForStop + ", attributes=" + this.attributes + ", eventTime=" + this.eventTime + ")";
        }
    }

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0080\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJP\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001d\u001a\u0004\b\u001e\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R%\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010&\u001a\u0004\b\u0019\u0010'¨\u0006("}, m122960d2 = {"Lfh0/e$x;", "Lfh0/e;", "", Element.JSON_PROPERTY_KEY, "", "url", "Lzg0/j;", "method", "", C20314k.a.f69536h, "Ldh0/d;", "eventTime", "<init>", "(Ljava/lang/Object;Ljava/lang/String;Lzg0/j;Ljava/util/Map;Ldh0/d;)V", "b", "(Ljava/lang/Object;Ljava/lang/String;Lzg0/j;Ljava/util/Map;Ldh0/d;)Lfh0/e$x;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "e", "()Ljava/lang/Object;", "Ljava/lang/String;", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lzg0/j;", PhoneLaunchActivity.TAG, "()Lzg0/j;", "d", "Ljava/util/Map;", "()Ljava/util/Map;", "Ldh0/d;", "()Ldh0/d;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$x, reason: from toString */
    public static final /* data */ class StartResource extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Object key;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String url;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC87231j method;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, Object> attributes;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StartResource(@NotNull Object key, @NotNull String url, @NotNull EnumC87231j method, @NotNull Map<String, ? extends Object> attributes, @NotNull Time eventTime) {
            super(null);
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(attributes, "attributes");
            Intrinsics.checkNotNullParameter(eventTime, "eventTime");
            this.key = key;
            this.url = url;
            this.method = method;
            this.attributes = attributes;
            this.eventTime = eventTime;
        }

        /* renamed from: c */
        public static /* synthetic */ StartResource m80937c(StartResource startResource, Object obj, String str, EnumC87231j enumC87231j, Map map, Time time, int i14, Object obj2) {
            if ((i14 & 1) != 0) {
                obj = startResource.key;
            }
            if ((i14 & 2) != 0) {
                str = startResource.url;
            }
            if ((i14 & 4) != 0) {
                enumC87231j = startResource.method;
            }
            if ((i14 & 8) != 0) {
                map = startResource.attributes;
            }
            if ((i14 & 16) != 0) {
                time = startResource.eventTime;
            }
            Time time2 = time;
            EnumC87231j enumC87231j2 = enumC87231j;
            return startResource.m80938b(obj, str, enumC87231j2, map, time2);
        }

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        @NotNull
        /* renamed from: b */
        public final StartResource m80938b(@NotNull Object key, @NotNull String url, @NotNull EnumC87231j method, @NotNull Map<String, ? extends Object> attributes, @NotNull Time eventTime) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(attributes, "attributes");
            Intrinsics.checkNotNullParameter(eventTime, "eventTime");
            return new StartResource(key, url, method, attributes, eventTime);
        }

        @NotNull
        /* renamed from: d */
        public final Map<String, Object> m80939d() {
            return this.attributes;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final Object getKey() {
            return this.key;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StartResource)) {
                return false;
            }
            StartResource startResource = (StartResource) other;
            return Intrinsics.m123810e(this.key, startResource.key) && Intrinsics.m123810e(this.url, startResource.url) && this.method == startResource.method && Intrinsics.m123810e(this.attributes, startResource.attributes) && Intrinsics.m123810e(this.eventTime, startResource.eventTime);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final EnumC87231j getMethod() {
            return this.method;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return (((((((this.key.hashCode() * 31) + this.url.hashCode()) * 31) + this.method.hashCode()) * 31) + this.attributes.hashCode()) * 31) + this.eventTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "StartResource(key=" + this.key + ", url=" + this.url + ", method=" + this.method + ", attributes=" + this.attributes + ", eventTime=" + this.eventTime + ")";
        }
    }

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0080\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000eR%\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001eR\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u001f\u001a\u0004\b\u0016\u0010 ¨\u0006!"}, m122960d2 = {"Lfh0/e$z;", "Lfh0/e;", "Lzg0/c;", "type", "", "name", "", "", C20314k.a.f69536h, "Ldh0/d;", "eventTime", "<init>", "(Lzg0/c;Ljava/lang/String;Ljava/util/Map;Ldh0/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lzg0/c;", "d", "()Lzg0/c;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/Map;", "()Ljava/util/Map;", "Ldh0/d;", "()Ldh0/d;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$z, reason: from toString */
    public static final /* data */ class StopAction extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final EnumC87224c type;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String name;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, Object> attributes;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StopAction(EnumC87224c enumC87224c, String str, @NotNull Map<String, ? extends Object> attributes, @NotNull Time eventTime) {
            super(null);
            Intrinsics.checkNotNullParameter(attributes, "attributes");
            Intrinsics.checkNotNullParameter(eventTime, "eventTime");
            this.type = enumC87224c;
            this.name = str;
            this.attributes = attributes;
            this.eventTime = eventTime;
        }

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        @NotNull
        /* renamed from: b */
        public final Map<String, Object> m80945b() {
            return this.attributes;
        }

        /* renamed from: c, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: d, reason: from getter */
        public final EnumC87224c getType() {
            return this.type;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StopAction)) {
                return false;
            }
            StopAction stopAction = (StopAction) other;
            return this.type == stopAction.type && Intrinsics.m123810e(this.name, stopAction.name) && Intrinsics.m123810e(this.attributes, stopAction.attributes) && Intrinsics.m123810e(this.eventTime, stopAction.eventTime);
        }

        public int hashCode() {
            EnumC87224c enumC87224c = this.type;
            int iHashCode = (enumC87224c == null ? 0 : enumC87224c.hashCode()) * 31;
            String str = this.name;
            return ((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.attributes.hashCode()) * 31) + this.eventTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "StopAction(type=" + this.type + ", name=" + this.name + ", attributes=" + this.attributes + ", eventTime=" + this.eventTime + ")";
        }
    }

    public /* synthetic */ AbstractC27265e(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    /* renamed from: a */
    public abstract Time getEventTime();

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lfh0/e$a;", "Lfh0/e;", "", "viewId", "Ldh0/d;", "eventTime", "<init>", "(Ljava/lang/String;Ldh0/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldh0/d;", "()Ldh0/d;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$a, reason: from toString */
    public static final /* data */ class ActionDropped extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String viewId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        public /* synthetic */ ActionDropped(String str, Time time, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i14 & 2) != 0 ? new Time(0L, 0L, 3, null) : time);
        }

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getViewId() {
            return this.viewId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionDropped)) {
                return false;
            }
            ActionDropped actionDropped = (ActionDropped) other;
            return Intrinsics.m123810e(this.viewId, actionDropped.viewId) && Intrinsics.m123810e(this.eventTime, actionDropped.eventTime);
        }

        public int hashCode() {
            return (this.viewId.hashCode() * 31) + this.eventTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActionDropped(viewId=" + this.viewId + ", eventTime=" + this.eventTime + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ActionDropped(@NotNull String viewId, @NotNull Time eventTime) {
            super(null);
            Intrinsics.checkNotNullParameter(viewId, "viewId");
            Intrinsics.checkNotNullParameter(eventTime, "eventTime");
            this.viewId = viewId;
            this.eventTime = eventTime;
        }
    }

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0080\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b\u001a\u0010!R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\"\u001a\u0004\b\u0017\u0010#¨\u0006$"}, m122960d2 = {"Lfh0/e$b;", "Lfh0/e;", "", "viewId", "", "frustrationCount", "Lvh0/a$d;", "type", "", "eventEndTimestampInNanos", "Ldh0/d;", "eventTime", "<init>", "(Ljava/lang/String;ILvh0/a$d;JLdh0/d;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lvh0/a$d;", "d", "()Lvh0/a$d;", "J", "()J", "Ldh0/d;", "()Ldh0/d;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$b, reason: from toString */
    public static final /* data */ class ActionSent extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String viewId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int frustrationCount;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final ActionEvent.d type;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final long eventEndTimestampInNanos;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        public /* synthetic */ ActionSent(String str, int i14, ActionEvent.d dVar, long j14, Time time, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i14, dVar, j14, (i15 & 16) != 0 ? new Time(0L, 0L, 3, null) : time);
        }

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        /* renamed from: b, reason: from getter */
        public final long getEventEndTimestampInNanos() {
            return this.eventEndTimestampInNanos;
        }

        /* renamed from: c, reason: from getter */
        public final int getFrustrationCount() {
            return this.frustrationCount;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final ActionEvent.d getType() {
            return this.type;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getViewId() {
            return this.viewId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionSent)) {
                return false;
            }
            ActionSent actionSent = (ActionSent) other;
            return Intrinsics.m123810e(this.viewId, actionSent.viewId) && this.frustrationCount == actionSent.frustrationCount && this.type == actionSent.type && this.eventEndTimestampInNanos == actionSent.eventEndTimestampInNanos && Intrinsics.m123810e(this.eventTime, actionSent.eventTime);
        }

        public int hashCode() {
            return (((((((this.viewId.hashCode() * 31) + Integer.hashCode(this.frustrationCount)) * 31) + this.type.hashCode()) * 31) + Long.hashCode(this.eventEndTimestampInNanos)) * 31) + this.eventTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActionSent(viewId=" + this.viewId + ", frustrationCount=" + this.frustrationCount + ", type=" + this.type + ", eventEndTimestampInNanos=" + this.eventEndTimestampInNanos + ", eventTime=" + this.eventTime + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ActionSent(@NotNull String viewId, int i14, @NotNull ActionEvent.d type, long j14, @NotNull Time eventTime) {
            super(null);
            Intrinsics.checkNotNullParameter(viewId, "viewId");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(eventTime, "eventTime");
            this.viewId = viewId;
            this.frustrationCount = i14;
            this.type = type;
            this.eventEndTimestampInNanos = j14;
            this.eventTime = eventTime;
        }
    }

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0080\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010#\u001a\u0004\b$\u0010\u0013R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b&\u0010(\u001a\u0004\b)\u0010*R%\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00020\f8\u0006¢\u0006\f\n\u0004\b!\u0010+\u001a\u0004\b\u001f\u0010,R\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010-\u001a\u0004\b\u001b\u0010.¨\u0006/"}, m122960d2 = {"Lfh0/e$b0;", "Lfh0/e;", "", Element.JSON_PROPERTY_KEY, "", "statusCode", "", GrowthMobileProviderImpl.MESSAGE, "Lzg0/e;", "source", "", "throwable", "", C20314k.a.f69536h, "Ldh0/d;", "eventTime", "<init>", "(Ljava/lang/Object;Ljava/lang/Long;Ljava/lang/String;Lzg0/e;Ljava/lang/Throwable;Ljava/util/Map;Ldh0/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/Object;", "b", "Ljava/lang/Long;", PhoneLaunchActivity.TAG, "()Ljava/lang/Long;", "Ljava/lang/String;", "d", "Lzg0/e;", "e", "()Lzg0/e;", "Ljava/lang/Throwable;", "g", "()Ljava/lang/Throwable;", "Ljava/util/Map;", "()Ljava/util/Map;", "Ldh0/d;", "()Ldh0/d;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$b0, reason: from toString */
    public static final /* data */ class StopResourceWithError extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Object key;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Long statusCode;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String message;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC87226e source;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final Throwable throwable;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, Object> attributes;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        public /* synthetic */ StopResourceWithError(Object obj, Long l14, String str, EnumC87226e enumC87226e, Throwable th4, Map map, Time time, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, l14, str, enumC87226e, th4, map, (i14 & 64) != 0 ? new Time(0L, 0L, 3, null) : time);
        }

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        @NotNull
        /* renamed from: b */
        public final Map<String, Object> m80875b() {
            return this.attributes;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Object getKey() {
            return this.key;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final EnumC87226e getSource() {
            return this.source;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StopResourceWithError)) {
                return false;
            }
            StopResourceWithError stopResourceWithError = (StopResourceWithError) other;
            return Intrinsics.m123810e(this.key, stopResourceWithError.key) && Intrinsics.m123810e(this.statusCode, stopResourceWithError.statusCode) && Intrinsics.m123810e(this.message, stopResourceWithError.message) && this.source == stopResourceWithError.source && Intrinsics.m123810e(this.throwable, stopResourceWithError.throwable) && Intrinsics.m123810e(this.attributes, stopResourceWithError.attributes) && Intrinsics.m123810e(this.eventTime, stopResourceWithError.eventTime);
        }

        /* renamed from: f, reason: from getter */
        public final Long getStatusCode() {
            return this.statusCode;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public int hashCode() {
            int iHashCode = this.key.hashCode() * 31;
            Long l14 = this.statusCode;
            return ((((((((((iHashCode + (l14 == null ? 0 : l14.hashCode())) * 31) + this.message.hashCode()) * 31) + this.source.hashCode()) * 31) + this.throwable.hashCode()) * 31) + this.attributes.hashCode()) * 31) + this.eventTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "StopResourceWithError(key=" + this.key + ", statusCode=" + this.statusCode + ", message=" + this.message + ", source=" + this.source + ", throwable=" + this.throwable + ", attributes=" + this.attributes + ", eventTime=" + this.eventTime + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StopResourceWithError(@NotNull Object key, Long l14, @NotNull String message, @NotNull EnumC87226e source, @NotNull Throwable throwable, @NotNull Map<String, ? extends Object> attributes, @NotNull Time eventTime) {
            super(null);
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            Intrinsics.checkNotNullParameter(attributes, "attributes");
            Intrinsics.checkNotNullParameter(eventTime, "eventTime");
            this.key = key;
            this.statusCode = l14;
            this.message = message;
            this.source = source;
            this.throwable = throwable;
            this.attributes = attributes;
            this.eventTime = eventTime;
        }
    }

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lfh0/e$c;", "Lfh0/e;", "", "name", "Ldh0/d;", "eventTime", "<init>", "(Ljava/lang/String;Ldh0/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldh0/d;", "()Ldh0/d;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$c, reason: from toString */
    public static final /* data */ class AddCustomTiming extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String name;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        public /* synthetic */ AddCustomTiming(String str, Time time, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i14 & 2) != 0 ? new Time(0L, 0L, 3, null) : time);
        }

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AddCustomTiming)) {
                return false;
            }
            AddCustomTiming addCustomTiming = (AddCustomTiming) other;
            return Intrinsics.m123810e(this.name, addCustomTiming.name) && Intrinsics.m123810e(this.eventTime, addCustomTiming.eventTime);
        }

        public int hashCode() {
            return (this.name.hashCode() * 31) + this.eventTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "AddCustomTiming(name=" + this.name + ", eventTime=" + this.eventTime + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AddCustomTiming(@NotNull String name, @NotNull Time eventTime) {
            super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(eventTime, "eventTime");
            this.name = name;
            this.eventTime = eventTime;
        }
    }

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lfh0/e$f;", "Lfh0/e;", "", "", "", "featureFlags", "Ldh0/d;", "eventTime", "<init>", "(Ljava/util/Map;Ldh0/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/Map;", "b", "()Ljava/util/Map;", "Ldh0/d;", "()Ldh0/d;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$f, reason: from toString */
    public static final /* data */ class AddFeatureFlagEvaluations extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, Object> featureFlags;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        public /* synthetic */ AddFeatureFlagEvaluations(Map map, Time time, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(map, (i14 & 2) != 0 ? new Time(0L, 0L, 3, null) : time);
        }

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        @NotNull
        /* renamed from: b */
        public final Map<String, Object> m80903b() {
            return this.featureFlags;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AddFeatureFlagEvaluations)) {
                return false;
            }
            AddFeatureFlagEvaluations addFeatureFlagEvaluations = (AddFeatureFlagEvaluations) other;
            return Intrinsics.m123810e(this.featureFlags, addFeatureFlagEvaluations.featureFlags) && Intrinsics.m123810e(this.eventTime, addFeatureFlagEvaluations.eventTime);
        }

        public int hashCode() {
            return (this.featureFlags.hashCode() * 31) + this.eventTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "AddFeatureFlagEvaluations(featureFlags=" + this.featureFlags + ", eventTime=" + this.eventTime + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AddFeatureFlagEvaluations(@NotNull Map<String, ? extends Object> featureFlags, @NotNull Time eventTime) {
            super(null);
            Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
            Intrinsics.checkNotNullParameter(eventTime, "eventTime");
            this.featureFlags = featureFlags;
            this.eventTime = eventTime;
        }
    }

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lfh0/e$f0;", "Lfh0/e;", "Lpg0/a;", "event", "Ldh0/d;", "eventTime", "<init>", "(Lpg0/a;Ldh0/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lpg0/a;", "b", "()Lpg0/a;", "Ldh0/d;", "()Ldh0/d;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$f0, reason: from toString */
    public static final /* data */ class TelemetryEventWrapper extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC60023a event;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        public /* synthetic */ TelemetryEventWrapper(AbstractC60023a abstractC60023a, Time time, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(abstractC60023a, (i14 & 2) != 0 ? new Time(0L, 0L, 3, null) : time);
        }

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final AbstractC60023a getEvent() {
            return this.event;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TelemetryEventWrapper)) {
                return false;
            }
            TelemetryEventWrapper telemetryEventWrapper = (TelemetryEventWrapper) other;
            return Intrinsics.m123810e(this.event, telemetryEventWrapper.event) && Intrinsics.m123810e(this.eventTime, telemetryEventWrapper.eventTime);
        }

        public int hashCode() {
            return (this.event.hashCode() * 31) + this.eventTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "TelemetryEventWrapper(event=" + this.event + ", eventTime=" + this.eventTime + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TelemetryEventWrapper(@NotNull AbstractC60023a event, @NotNull Time eventTime) {
            super(null);
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(eventTime, "eventTime");
            this.event = event;
            this.eventTime = eventTime;
        }
    }

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0080\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0014\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lfh0/e$g;", "Lfh0/e;", "", "durationNs", "", "target", "Ldh0/d;", "eventTime", "<init>", "(JLjava/lang/String;Ldh0/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "b", "()J", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ldh0/d;", "()Ldh0/d;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$g, reason: from toString */
    public static final /* data */ class AddLongTask extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long durationNs;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String target;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        public /* synthetic */ AddLongTask(long j14, String str, Time time, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(j14, str, (i14 & 4) != 0 ? new Time(0L, 0L, 3, null) : time);
        }

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        /* renamed from: b, reason: from getter */
        public final long getDurationNs() {
            return this.durationNs;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getTarget() {
            return this.target;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AddLongTask)) {
                return false;
            }
            AddLongTask addLongTask = (AddLongTask) other;
            return this.durationNs == addLongTask.durationNs && Intrinsics.m123810e(this.target, addLongTask.target) && Intrinsics.m123810e(this.eventTime, addLongTask.eventTime);
        }

        public int hashCode() {
            return (((Long.hashCode(this.durationNs) * 31) + this.target.hashCode()) * 31) + this.eventTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "AddLongTask(durationNs=" + this.durationNs + ", target=" + this.target + ", eventTime=" + this.eventTime + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AddLongTask(long j14, @NotNull String target, @NotNull Time eventTime) {
            super(null);
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(eventTime, "eventTime");
            this.durationNs = j14;
            this.target = target;
            this.eventTime = eventTime;
        }
    }

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0080\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0014\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lfh0/e$h;", "Lfh0/e;", "", Element.JSON_PROPERTY_KEY, "Leh0/a;", "timing", "Ldh0/d;", "eventTime", "<init>", "(Ljava/lang/Object;Leh0/a;Ldh0/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "Leh0/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Leh0/a;", "Ldh0/d;", "()Ldh0/d;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$h, reason: from toString */
    public static final /* data */ class AddResourceTiming extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Object key;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ResourceTiming timing;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        public /* synthetic */ AddResourceTiming(Object obj, ResourceTiming resourceTiming, Time time, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, resourceTiming, (i14 & 4) != 0 ? new Time(0L, 0L, 3, null) : time);
        }

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Object getKey() {
            return this.key;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final ResourceTiming getTiming() {
            return this.timing;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AddResourceTiming)) {
                return false;
            }
            AddResourceTiming addResourceTiming = (AddResourceTiming) other;
            return Intrinsics.m123810e(this.key, addResourceTiming.key) && Intrinsics.m123810e(this.timing, addResourceTiming.timing) && Intrinsics.m123810e(this.eventTime, addResourceTiming.eventTime);
        }

        public int hashCode() {
            return (((this.key.hashCode() * 31) + this.timing.hashCode()) * 31) + this.eventTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "AddResourceTiming(key=" + this.key + ", timing=" + this.timing + ", eventTime=" + this.eventTime + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AddResourceTiming(@NotNull Object key, @NotNull ResourceTiming timing, @NotNull Time eventTime) {
            super(null);
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(timing, "timing");
            Intrinsics.checkNotNullParameter(eventTime, "eventTime");
            this.key = key;
            this.timing = timing;
            this.eventTime = eventTime;
        }
    }

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lfh0/e$h0;", "Lfh0/e;", "", Element.JSON_PROPERTY_KEY, "Ldh0/d;", "eventTime", "<init>", "(Ljava/lang/Object;Ldh0/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "Ldh0/d;", "()Ldh0/d;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$h0, reason: from toString */
    public static final /* data */ class WaitForResourceTiming extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Object key;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        public /* synthetic */ WaitForResourceTiming(Object obj, Time time, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, (i14 & 2) != 0 ? new Time(0L, 0L, 3, null) : time);
        }

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Object getKey() {
            return this.key;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WaitForResourceTiming)) {
                return false;
            }
            WaitForResourceTiming waitForResourceTiming = (WaitForResourceTiming) other;
            return Intrinsics.m123810e(this.key, waitForResourceTiming.key) && Intrinsics.m123810e(this.eventTime, waitForResourceTiming.eventTime);
        }

        public int hashCode() {
            return (this.key.hashCode() * 31) + this.eventTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "WaitForResourceTiming(key=" + this.key + ", eventTime=" + this.eventTime + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WaitForResourceTiming(@NotNull Object key, @NotNull Time eventTime) {
            super(null);
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(eventTime, "eventTime");
            this.key = key;
            this.eventTime = eventTime;
        }
    }

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lfh0/e$k;", "Lfh0/e;", "", "viewId", "resourceId", "Ldh0/d;", "eventTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ldh0/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ldh0/d;", "()Ldh0/d;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$k, reason: from toString */
    public static final /* data */ class ErrorDropped extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String viewId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String resourceId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        public /* synthetic */ ErrorDropped(String str, String str2, Time time, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? new Time(0L, 0L, 3, null) : time);
        }

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        /* renamed from: b, reason: from getter */
        public final String getResourceId() {
            return this.resourceId;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getViewId() {
            return this.viewId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ErrorDropped)) {
                return false;
            }
            ErrorDropped errorDropped = (ErrorDropped) other;
            return Intrinsics.m123810e(this.viewId, errorDropped.viewId) && Intrinsics.m123810e(this.resourceId, errorDropped.resourceId) && Intrinsics.m123810e(this.eventTime, errorDropped.eventTime);
        }

        public int hashCode() {
            int iHashCode = this.viewId.hashCode() * 31;
            String str = this.resourceId;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.eventTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorDropped(viewId=" + this.viewId + ", resourceId=" + this.resourceId + ", eventTime=" + this.eventTime + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ErrorDropped(@NotNull String viewId, String str, @NotNull Time eventTime) {
            super(null);
            Intrinsics.checkNotNullParameter(viewId, "viewId");
            Intrinsics.checkNotNullParameter(eventTime, "eventTime");
            this.viewId = viewId;
            this.resourceId = str;
            this.eventTime = eventTime;
        }
    }

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0080\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0018\u0010\u001bR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0015\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lfh0/e$l;", "Lfh0/e;", "", "viewId", "resourceId", "", "resourceEndTimestampInNanos", "Ldh0/d;", "eventTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ldh0/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Long;", "()Ljava/lang/Long;", "Ldh0/d;", "()Ldh0/d;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$l, reason: from toString */
    public static final /* data */ class ErrorSent extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String viewId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String resourceId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Long resourceEndTimestampInNanos;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        public /* synthetic */ ErrorSent(String str, String str2, Long l14, Time time, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : l14, (i14 & 8) != 0 ? new Time(0L, 0L, 3, null) : time);
        }

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        /* renamed from: b, reason: from getter */
        public final Long getResourceEndTimestampInNanos() {
            return this.resourceEndTimestampInNanos;
        }

        /* renamed from: c, reason: from getter */
        public final String getResourceId() {
            return this.resourceId;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getViewId() {
            return this.viewId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ErrorSent)) {
                return false;
            }
            ErrorSent errorSent = (ErrorSent) other;
            return Intrinsics.m123810e(this.viewId, errorSent.viewId) && Intrinsics.m123810e(this.resourceId, errorSent.resourceId) && Intrinsics.m123810e(this.resourceEndTimestampInNanos, errorSent.resourceEndTimestampInNanos) && Intrinsics.m123810e(this.eventTime, errorSent.eventTime);
        }

        public int hashCode() {
            int iHashCode = this.viewId.hashCode() * 31;
            String str = this.resourceId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Long l14 = this.resourceEndTimestampInNanos;
            return ((iHashCode2 + (l14 != null ? l14.hashCode() : 0)) * 31) + this.eventTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorSent(viewId=" + this.viewId + ", resourceId=" + this.resourceId + ", resourceEndTimestampInNanos=" + this.resourceEndTimestampInNanos + ", eventTime=" + this.eventTime + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ErrorSent(@NotNull String viewId, String str, Long l14, @NotNull Time eventTime) {
            super(null);
            Intrinsics.checkNotNullParameter(viewId, "viewId");
            Intrinsics.checkNotNullParameter(eventTime, "eventTime");
            this.viewId = viewId;
            this.resourceId = str;
            this.resourceEndTimestampInNanos = l14;
            this.eventTime = eventTime;
        }
    }

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0080\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lfh0/e$n;", "Lfh0/e;", "", "viewId", "", "isFrozenFrame", "Ldh0/d;", "eventTime", "<init>", "(Ljava/lang/String;ZLdh0/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "Ldh0/d;", "()Ldh0/d;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$n, reason: from toString */
    public static final /* data */ class LongTaskDropped extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String viewId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean isFrozenFrame;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        public /* synthetic */ LongTaskDropped(String str, boolean z14, Time time, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? new Time(0L, 0L, 3, null) : time);
        }

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getViewId() {
            return this.viewId;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getIsFrozenFrame() {
            return this.isFrozenFrame;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LongTaskDropped)) {
                return false;
            }
            LongTaskDropped longTaskDropped = (LongTaskDropped) other;
            return Intrinsics.m123810e(this.viewId, longTaskDropped.viewId) && this.isFrozenFrame == longTaskDropped.isFrozenFrame && Intrinsics.m123810e(this.eventTime, longTaskDropped.eventTime);
        }

        public int hashCode() {
            return (((this.viewId.hashCode() * 31) + Boolean.hashCode(this.isFrozenFrame)) * 31) + this.eventTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "LongTaskDropped(viewId=" + this.viewId + ", isFrozenFrame=" + this.isFrozenFrame + ", eventTime=" + this.eventTime + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LongTaskDropped(@NotNull String viewId, boolean z14, @NotNull Time eventTime) {
            super(null);
            Intrinsics.checkNotNullParameter(viewId, "viewId");
            Intrinsics.checkNotNullParameter(eventTime, "eventTime");
            this.viewId = viewId;
            this.isFrozenFrame = z14;
            this.eventTime = eventTime;
        }
    }

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0080\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lfh0/e$o;", "Lfh0/e;", "", "viewId", "", "isFrozenFrame", "Ldh0/d;", "eventTime", "<init>", "(Ljava/lang/String;ZLdh0/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "Ldh0/d;", "()Ldh0/d;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$o, reason: from toString */
    public static final /* data */ class LongTaskSent extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String viewId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean isFrozenFrame;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        public /* synthetic */ LongTaskSent(String str, boolean z14, Time time, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? new Time(0L, 0L, 3, null) : time);
        }

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getViewId() {
            return this.viewId;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getIsFrozenFrame() {
            return this.isFrozenFrame;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LongTaskSent)) {
                return false;
            }
            LongTaskSent longTaskSent = (LongTaskSent) other;
            return Intrinsics.m123810e(this.viewId, longTaskSent.viewId) && this.isFrozenFrame == longTaskSent.isFrozenFrame && Intrinsics.m123810e(this.eventTime, longTaskSent.eventTime);
        }

        public int hashCode() {
            return (((this.viewId.hashCode() * 31) + Boolean.hashCode(this.isFrozenFrame)) * 31) + this.eventTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "LongTaskSent(viewId=" + this.viewId + ", isFrozenFrame=" + this.isFrozenFrame + ", eventTime=" + this.eventTime + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LongTaskSent(@NotNull String viewId, boolean z14, @NotNull Time eventTime) {
            super(null);
            Intrinsics.checkNotNullParameter(viewId, "viewId");
            Intrinsics.checkNotNullParameter(eventTime, "eventTime");
            this.viewId = viewId;
            this.isFrozenFrame = z14;
            this.eventTime = eventTime;
        }
    }

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lfh0/e$q;", "Lfh0/e;", "", "viewId", "resourceId", "Ldh0/d;", "eventTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ldh0/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ldh0/d;", "()Ldh0/d;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$q, reason: from toString */
    public static final /* data */ class ResourceDropped extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String viewId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String resourceId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        public /* synthetic */ ResourceDropped(String str, String str2, Time time, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i14 & 4) != 0 ? new Time(0L, 0L, 3, null) : time);
        }

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getResourceId() {
            return this.resourceId;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getViewId() {
            return this.viewId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ResourceDropped)) {
                return false;
            }
            ResourceDropped resourceDropped = (ResourceDropped) other;
            return Intrinsics.m123810e(this.viewId, resourceDropped.viewId) && Intrinsics.m123810e(this.resourceId, resourceDropped.resourceId) && Intrinsics.m123810e(this.eventTime, resourceDropped.eventTime);
        }

        public int hashCode() {
            return (((this.viewId.hashCode() * 31) + this.resourceId.hashCode()) * 31) + this.eventTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "ResourceDropped(viewId=" + this.viewId + ", resourceId=" + this.resourceId + ", eventTime=" + this.eventTime + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ResourceDropped(@NotNull String viewId, @NotNull String resourceId, @NotNull Time eventTime) {
            super(null);
            Intrinsics.checkNotNullParameter(viewId, "viewId");
            Intrinsics.checkNotNullParameter(resourceId, "resourceId");
            Intrinsics.checkNotNullParameter(eventTime, "eventTime");
            this.viewId = viewId;
            this.resourceId = resourceId;
            this.eventTime = eventTime;
        }
    }

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0080\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0018\u0010\u001bR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0015\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lfh0/e$r;", "Lfh0/e;", "", "viewId", "resourceId", "", "resourceEndTimestampInNanos", "Ldh0/d;", "eventTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLdh0/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "J", "()J", "Ldh0/d;", "()Ldh0/d;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$r, reason: from toString */
    public static final /* data */ class ResourceSent extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String viewId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String resourceId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final long resourceEndTimestampInNanos;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        public /* synthetic */ ResourceSent(String str, String str2, long j14, Time time, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, j14, (i14 & 8) != 0 ? new Time(0L, 0L, 3, null) : time);
        }

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        /* renamed from: b, reason: from getter */
        public final long getResourceEndTimestampInNanos() {
            return this.resourceEndTimestampInNanos;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getResourceId() {
            return this.resourceId;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getViewId() {
            return this.viewId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ResourceSent)) {
                return false;
            }
            ResourceSent resourceSent = (ResourceSent) other;
            return Intrinsics.m123810e(this.viewId, resourceSent.viewId) && Intrinsics.m123810e(this.resourceId, resourceSent.resourceId) && this.resourceEndTimestampInNanos == resourceSent.resourceEndTimestampInNanos && Intrinsics.m123810e(this.eventTime, resourceSent.eventTime);
        }

        public int hashCode() {
            return (((((this.viewId.hashCode() * 31) + this.resourceId.hashCode()) * 31) + Long.hashCode(this.resourceEndTimestampInNanos)) * 31) + this.eventTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "ResourceSent(viewId=" + this.viewId + ", resourceId=" + this.resourceId + ", resourceEndTimestampInNanos=" + this.resourceEndTimestampInNanos + ", eventTime=" + this.eventTime + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ResourceSent(@NotNull String viewId, @NotNull String resourceId, long j14, @NotNull Time eventTime) {
            super(null);
            Intrinsics.checkNotNullParameter(viewId, "viewId");
            Intrinsics.checkNotNullParameter(resourceId, "resourceId");
            Intrinsics.checkNotNullParameter(eventTime, "eventTime");
            this.viewId = viewId;
            this.resourceId = resourceId;
            this.resourceEndTimestampInNanos = j14;
            this.eventTime = eventTime;
        }
    }

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lfh0/e$s;", "Lfh0/e;", "", "isAppInForeground", "Ldh0/d;", "eventTime", "<init>", "(ZLdh0/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "b", "()Z", "Ldh0/d;", "()Ldh0/d;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$s, reason: from toString */
    public static final /* data */ class SdkInit extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean isAppInForeground;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        public /* synthetic */ SdkInit(boolean z14, Time time, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(z14, (i14 & 2) != 0 ? new Time(0L, 0L, 3, null) : time);
        }

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getIsAppInForeground() {
            return this.isAppInForeground;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SdkInit)) {
                return false;
            }
            SdkInit sdkInit = (SdkInit) other;
            return this.isAppInForeground == sdkInit.isAppInForeground && Intrinsics.m123810e(this.eventTime, sdkInit.eventTime);
        }

        public int hashCode() {
            return (Boolean.hashCode(this.isAppInForeground) * 31) + this.eventTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "SdkInit(isAppInForeground=" + this.isAppInForeground + ", eventTime=" + this.eventTime + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SdkInit(boolean z14, @NotNull Time eventTime) {
            super(null);
            Intrinsics.checkNotNullParameter(eventTime, "eventTime");
            this.isAppInForeground = z14;
            this.eventTime = eventTime;
        }
    }

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lfh0/e$v;", "Lfh0/e;", "", "testId", "resultId", "Ldh0/d;", "eventTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ldh0/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ldh0/d;", "()Ldh0/d;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$v, reason: from toString */
    public static final /* data */ class SetSyntheticsTestAttribute extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String testId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String resultId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        public /* synthetic */ SetSyntheticsTestAttribute(String str, String str2, Time time, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i14 & 4) != 0 ? new Time(0L, 0L, 3, null) : time);
        }

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getResultId() {
            return this.resultId;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getTestId() {
            return this.testId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SetSyntheticsTestAttribute)) {
                return false;
            }
            SetSyntheticsTestAttribute setSyntheticsTestAttribute = (SetSyntheticsTestAttribute) other;
            return Intrinsics.m123810e(this.testId, setSyntheticsTestAttribute.testId) && Intrinsics.m123810e(this.resultId, setSyntheticsTestAttribute.resultId) && Intrinsics.m123810e(this.eventTime, setSyntheticsTestAttribute.eventTime);
        }

        public int hashCode() {
            return (((this.testId.hashCode() * 31) + this.resultId.hashCode()) * 31) + this.eventTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "SetSyntheticsTestAttribute(testId=" + this.testId + ", resultId=" + this.resultId + ", eventTime=" + this.eventTime + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SetSyntheticsTestAttribute(@NotNull String testId, @NotNull String resultId, @NotNull Time eventTime) {
            super(null);
            Intrinsics.checkNotNullParameter(testId, "testId");
            Intrinsics.checkNotNullParameter(resultId, "resultId");
            Intrinsics.checkNotNullParameter(eventTime, "eventTime");
            this.testId = testId;
            this.resultId = resultId;
            this.eventTime = eventTime;
        }
    }

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0080\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R%\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0015\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lfh0/e$y;", "Lfh0/e;", "Lfh0/h;", Element.JSON_PROPERTY_KEY, "", "", "", C20314k.a.f69536h, "Ldh0/d;", "eventTime", "<init>", "(Lfh0/h;Ljava/util/Map;Ldh0/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lfh0/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lfh0/h;", "b", "Ljava/util/Map;", "()Ljava/util/Map;", "Ldh0/d;", "()Ldh0/d;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$y, reason: from toString */
    public static final /* data */ class StartView extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final RumScopeKey key;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, Object> attributes;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        public /* synthetic */ StartView(RumScopeKey rumScopeKey, Map map, Time time, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(rumScopeKey, map, (i14 & 4) != 0 ? new Time(0L, 0L, 3, null) : time);
        }

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        @NotNull
        /* renamed from: b */
        public final Map<String, Object> m80943b() {
            return this.attributes;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final RumScopeKey getKey() {
            return this.key;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StartView)) {
                return false;
            }
            StartView startView = (StartView) other;
            return Intrinsics.m123810e(this.key, startView.key) && Intrinsics.m123810e(this.attributes, startView.attributes) && Intrinsics.m123810e(this.eventTime, startView.eventTime);
        }

        public int hashCode() {
            return (((this.key.hashCode() * 31) + this.attributes.hashCode()) * 31) + this.eventTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "StartView(key=" + this.key + ", attributes=" + this.attributes + ", eventTime=" + this.eventTime + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StartView(@NotNull RumScopeKey key, @NotNull Map<String, ? extends Object> attributes, @NotNull Time eventTime) {
            super(null);
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(attributes, "attributes");
            Intrinsics.checkNotNullParameter(eventTime, "eventTime");
            this.key = key;
            this.attributes = attributes;
            this.eventTime = eventTime;
        }
    }

    public AbstractC27265e() {
    }

    /* compiled from: RumRawEvent.kt */
    @Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\"\b\u0080\b\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b$\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b,\u0010\u001bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R%\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b8\u0006¢\u0006\f\n\u0004\b,\u00101\u001a\u0004\b%\u00102R\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b\"\u00105R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010#\u001a\u0004\b6\u0010\u001bR\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b-\u00109R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006¢\u0006\f\n\u0004\b6\u0010:\u001a\u0004\b3\u0010;R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b/\u0010<\u001a\u0004\b7\u0010=¨\u0006>"}, m122960d2 = {"Lfh0/e$d;", "Lfh0/e;", "", GrowthMobileProviderImpl.MESSAGE, "Lzg0/e;", "source", "", "throwable", "stacktrace", "", "isFatal", "", "", C20314k.a.f69536h, "Ldh0/d;", "eventTime", "type", "Lbh0/k;", "sourceType", "", "Lkf0/b;", "threads", "", "timeSinceAppStartNs", "<init>", "(Ljava/lang/String;Lzg0/e;Ljava/lang/Throwable;Ljava/lang/String;ZLjava/util/Map;Ldh0/d;Ljava/lang/String;Lbh0/k;Ljava/util/List;Ljava/lang/Long;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lzg0/e;", "d", "()Lzg0/e;", "Ljava/lang/Throwable;", "h", "()Ljava/lang/Throwable;", PhoneLaunchActivity.TAG, "e", "Z", "k", "()Z", "Ljava/util/Map;", "()Ljava/util/Map;", "g", "Ldh0/d;", "()Ldh0/d;", "j", "i", "Lbh0/k;", "()Lbh0/k;", "Ljava/util/List;", "()Ljava/util/List;", "Ljava/lang/Long;", "()Ljava/lang/Long;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.e$d, reason: from toString */
    public static final /* data */ class AddError extends AbstractC27265e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String message;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC87226e source;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Throwable throwable;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String stacktrace;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean isFatal;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, Object> attributes;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final Time eventTime;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final String type;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC6538k sourceType;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ThreadDump> threads;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        public final Long timeSinceAppStartNs;

        public /* synthetic */ AddError(String str, EnumC87226e enumC87226e, Throwable th4, String str2, boolean z14, Map map, Time time, String str3, EnumC6538k enumC6538k, List list, Long l14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, enumC87226e, th4, str2, z14, map, (i14 & 64) != 0 ? new Time(0L, 0L, 3, null) : time, (i14 & 128) != 0 ? null : str3, (i14 & 256) != 0 ? EnumC6538k.ANDROID : enumC6538k, list, (i14 & 1024) != 0 ? null : l14);
        }

        @Override // fh0.AbstractC27265e
        @NotNull
        /* renamed from: a, reason: from getter */
        public Time getEventTime() {
            return this.eventTime;
        }

        @NotNull
        /* renamed from: b */
        public final Map<String, Object> m80889b() {
            return this.attributes;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final EnumC87226e getSource() {
            return this.source;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final EnumC6538k getSourceType() {
            return this.sourceType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AddError)) {
                return false;
            }
            AddError addError = (AddError) other;
            return Intrinsics.m123810e(this.message, addError.message) && this.source == addError.source && Intrinsics.m123810e(this.throwable, addError.throwable) && Intrinsics.m123810e(this.stacktrace, addError.stacktrace) && this.isFatal == addError.isFatal && Intrinsics.m123810e(this.attributes, addError.attributes) && Intrinsics.m123810e(this.eventTime, addError.eventTime) && Intrinsics.m123810e(this.type, addError.type) && this.sourceType == addError.sourceType && Intrinsics.m123810e(this.threads, addError.threads) && Intrinsics.m123810e(this.timeSinceAppStartNs, addError.timeSinceAppStartNs);
        }

        /* renamed from: f, reason: from getter */
        public final String getStacktrace() {
            return this.stacktrace;
        }

        @NotNull
        /* renamed from: g */
        public final List<ThreadDump> m80894g() {
            return this.threads;
        }

        /* renamed from: h, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public int hashCode() {
            int iHashCode = ((this.message.hashCode() * 31) + this.source.hashCode()) * 31;
            Throwable th4 = this.throwable;
            int iHashCode2 = (iHashCode + (th4 == null ? 0 : th4.hashCode())) * 31;
            String str = this.stacktrace;
            int iHashCode3 = (((((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isFatal)) * 31) + this.attributes.hashCode()) * 31) + this.eventTime.hashCode()) * 31;
            String str2 = this.type;
            int iHashCode4 = (((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.sourceType.hashCode()) * 31) + this.threads.hashCode()) * 31;
            Long l14 = this.timeSinceAppStartNs;
            return iHashCode4 + (l14 != null ? l14.hashCode() : 0);
        }

        /* renamed from: i, reason: from getter */
        public final Long getTimeSinceAppStartNs() {
            return this.timeSinceAppStartNs;
        }

        /* renamed from: j, reason: from getter */
        public final String getType() {
            return this.type;
        }

        /* renamed from: k, reason: from getter */
        public final boolean getIsFatal() {
            return this.isFatal;
        }

        @NotNull
        public String toString() {
            return "AddError(message=" + this.message + ", source=" + this.source + ", throwable=" + this.throwable + ", stacktrace=" + this.stacktrace + ", isFatal=" + this.isFatal + ", attributes=" + this.attributes + ", eventTime=" + this.eventTime + ", type=" + this.type + ", sourceType=" + this.sourceType + ", threads=" + this.threads + ", timeSinceAppStartNs=" + this.timeSinceAppStartNs + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AddError(@NotNull String message, @NotNull EnumC87226e source, Throwable th4, String str, boolean z14, @NotNull Map<String, ? extends Object> attributes, @NotNull Time eventTime, String str2, @NotNull EnumC6538k sourceType, @NotNull List<ThreadDump> threads, Long l14) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(attributes, "attributes");
            Intrinsics.checkNotNullParameter(eventTime, "eventTime");
            Intrinsics.checkNotNullParameter(sourceType, "sourceType");
            Intrinsics.checkNotNullParameter(threads, "threads");
            this.message = message;
            this.source = source;
            this.throwable = th4;
            this.stacktrace = str;
            this.isFatal = z14;
            this.attributes = attributes;
            this.eventTime = eventTime;
            this.type = str2;
            this.sourceType = sourceType;
            this.threads = threads;
            this.timeSinceAppStartNs = l14;
        }
    }
}
