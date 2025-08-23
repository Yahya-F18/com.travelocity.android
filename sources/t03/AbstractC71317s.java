package t03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n03.C53530d;
import org.jetbrains.annotations.NotNull;

/* compiled from: ULResultState.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0003\u0006\t\nB\u0013\b\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\u0003\u001a\u0004\u0018\u00018\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, m122960d2 = {"Lt03/s;", "T", "", "data", "<init>", "(Ljava/lang/Object;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "()Ljava/lang/Object;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lt03/s$a;", "Lt03/s$b;", "Lt03/s$c;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: t03.s */
/* loaded from: classes3.dex */
public abstract class AbstractC71317s<T> {

    /* renamed from: a, reason: from kotlin metadata */
    public final T data;

    /* compiled from: ULResultState.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B#\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0001\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0003\u001a\u0004\u0018\u00018\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lt03/s$a;", "T", "Lt03/s;", "data", "", "", "errorList", "<init>", "(Ljava/lang/Object;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: t03.s$a, reason: from toString */
    public static final /* data */ class Error<T> extends AbstractC71317s<T> {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final T data;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<Throwable> errorList;

        public /* synthetic */ Error(Object obj, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : obj, list);
        }

        @Override // t03.AbstractC71317s
        /* renamed from: a */
        public T mo223021a() {
            return this.data;
        }

        /* renamed from: b */
        public final List<Throwable> m223022b() {
            return this.errorList;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return Intrinsics.m123810e(this.data, error.data) && Intrinsics.m123810e(this.errorList, error.errorList);
        }

        public int hashCode() {
            T t14 = this.data;
            int iHashCode = (t14 == null ? 0 : t14.hashCode()) * 31;
            List<Throwable> list = this.errorList;
            return iHashCode + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Error(data=" + this.data + ", errorList=" + this.errorList + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Error(T t14, List<? extends Throwable> list) {
            super(t14, null);
            this.data = t14;
            this.errorList = list;
        }
    }

    /* compiled from: ULResultState.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0003\u001a\u0004\u0018\u00018\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lt03/s$b;", "T", "Lt03/s;", "data", "<init>", "(Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Object;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: t03.s$b, reason: from toString */
    public static final /* data */ class Loading<T> extends AbstractC71317s<T> {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final T data;

        /* JADX WARN: Illegal instructions before constructor call */
        public Loading() {
            DefaultConstructorMarker defaultConstructorMarker = null;
            this(defaultConstructorMarker, 1, defaultConstructorMarker);
        }

        @Override // t03.AbstractC71317s
        /* renamed from: a */
        public T mo223021a() {
            return this.data;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Loading) && Intrinsics.m123810e(this.data, ((Loading) other).data);
        }

        public int hashCode() {
            T t14 = this.data;
            if (t14 == null) {
                return 0;
            }
            return t14.hashCode();
        }

        @NotNull
        public String toString() {
            return "Loading(data=" + this.data + ")";
        }

        public Loading(T t14) {
            super(t14, null);
            this.data = t14;
        }

        public /* synthetic */ Loading(Object obj, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : obj);
        }
    }

    /* compiled from: ULResultState.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0086\b\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B=\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJN\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00028\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b!\u0010\"R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0011\"\u0004\b&\u0010'R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010(\u001a\u0004\b#\u0010)\"\u0004\b*\u0010+¨\u0006,"}, m122960d2 = {"Lt03/s$c;", "T", "Lt03/s;", "data", "", "cached", "", "ttl", "", ReqResponseLog.KEY_TRACE_ID, "Ln03/d;", "successEvent", "<init>", "(Ljava/lang/Object;ZLjava/lang/Long;Ljava/lang/String;Ln03/d;)V", "b", "(Ljava/lang/Object;ZLjava/lang/Long;Ljava/lang/String;Ln03/d;)Lt03/s$c;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "d", "()Z", "Ljava/lang/Long;", "g", "()Ljava/lang/Long;", "e", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "i", "(Ljava/lang/String;)V", "Ln03/d;", "()Ln03/d;", "h", "(Ln03/d;)V", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: t03.s$c, reason: from toString */
    public static final /* data */ class Success<T> extends AbstractC71317s<T> {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final T data;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean cached;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Long ttl;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public String traceId;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public C53530d successEvent;

        public /* synthetic */ Success(Object obj, boolean z14, Long l14, String str, C53530d c53530d, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? null : l14, (i14 & 8) != 0 ? null : str, (i14 & 16) != 0 ? null : c53530d);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: c */
        public static /* synthetic */ Success m223023c(Success success, Object obj, boolean z14, Long l14, String str, C53530d c53530d, int i14, Object obj2) {
            T t14 = obj;
            if ((i14 & 1) != 0) {
                t14 = success.data;
            }
            if ((i14 & 2) != 0) {
                z14 = success.cached;
            }
            if ((i14 & 4) != 0) {
                l14 = success.ttl;
            }
            if ((i14 & 8) != 0) {
                str = success.traceId;
            }
            if ((i14 & 16) != 0) {
                c53530d = success.successEvent;
            }
            C53530d c53530d2 = c53530d;
            Long l15 = l14;
            return success.m223024b(t14, z14, l15, str, c53530d2);
        }

        @Override // t03.AbstractC71317s
        /* renamed from: a */
        public T mo223021a() {
            return this.data;
        }

        @NotNull
        /* renamed from: b */
        public final Success<T> m223024b(T data, boolean cached, Long ttl, String traceId, C53530d successEvent) {
            return new Success<>(data, cached, ttl, traceId, successEvent);
        }

        /* renamed from: d, reason: from getter */
        public final boolean getCached() {
            return this.cached;
        }

        /* renamed from: e, reason: from getter */
        public final C53530d getSuccessEvent() {
            return this.successEvent;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.m123810e(this.data, success.data) && this.cached == success.cached && Intrinsics.m123810e(this.ttl, success.ttl) && Intrinsics.m123810e(this.traceId, success.traceId) && Intrinsics.m123810e(this.successEvent, success.successEvent);
        }

        /* renamed from: f, reason: from getter */
        public final String getTraceId() {
            return this.traceId;
        }

        /* renamed from: g, reason: from getter */
        public final Long getTtl() {
            return this.ttl;
        }

        /* renamed from: h */
        public final void m223029h(C53530d c53530d) {
            this.successEvent = c53530d;
        }

        public int hashCode() {
            T t14 = this.data;
            int iHashCode = (((t14 == null ? 0 : t14.hashCode()) * 31) + Boolean.hashCode(this.cached)) * 31;
            Long l14 = this.ttl;
            int iHashCode2 = (iHashCode + (l14 == null ? 0 : l14.hashCode())) * 31;
            String str = this.traceId;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            C53530d c53530d = this.successEvent;
            return iHashCode3 + (c53530d != null ? c53530d.hashCode() : 0);
        }

        /* renamed from: i */
        public final void m223030i(String str) {
            this.traceId = str;
        }

        @NotNull
        public String toString() {
            return "Success(data=" + this.data + ", cached=" + this.cached + ", ttl=" + this.ttl + ", traceId=" + this.traceId + ", successEvent=" + this.successEvent + ")";
        }

        public Success(T t14, boolean z14, Long l14, String str, C53530d c53530d) {
            super(t14, null);
            this.data = t14;
            this.cached = z14;
            this.ttl = l14;
            this.traceId = str;
            this.successEvent = c53530d;
        }
    }

    public /* synthetic */ AbstractC71317s(Object obj, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj);
    }

    /* renamed from: a */
    public T mo223021a() {
        return this.data;
    }

    public AbstractC71317s(T t14) {
        this.data = t14;
    }
}
