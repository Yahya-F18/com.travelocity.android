package uz2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGResult.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0003\r\n\u0011BC\b\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0004\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\u0003\u001a\u0004\u0018\u00018\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR(\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R(\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\r\u0010\u0010\u0082\u0001\u0003\u0012\u0013\u0014¨\u0006\u0015"}, m122960d2 = {"Luz2/d;", "T", "", "data", "", "", "inputParams", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "<init>", "(Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "()Ljava/lang/Object;", "b", "Ljava/util/Map;", "getInputParams", "()Ljava/util/Map;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Luz2/d$a;", "Luz2/d$b;", "Luz2/d$c;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uz2.d */
/* loaded from: classes2.dex */
public abstract class AbstractC76863d<T> {

    /* renamed from: d */
    public static final int f311893d = 8;

    /* renamed from: a, reason: from kotlin metadata */
    public final T data;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Object> inputParams;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Object> extensions;

    public /* synthetic */ AbstractC76863d(Object obj, Map map, Map map2, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, map, map2);
    }

    /* renamed from: a */
    public T mo240752a() {
        return this.data;
    }

    @NotNull
    /* renamed from: b */
    public Map<String, Object> mo240753b() {
        return this.extensions;
    }

    /* compiled from: EGResult.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0001\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0003\u001a\u0004\u0018\u00018\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R(\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Luz2/d$b;", "T", "Luz2/d;", "data", "", "", "", "inputParams", "<init>", "(Ljava/lang/Object;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Object;", PhoneLaunchActivity.TAG, "Ljava/util/Map;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/Map;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uz2.d$b, reason: from toString */
    public static final /* data */ class Loading<T> extends AbstractC76863d<T> {

        /* renamed from: g */
        public static final int f311903g = 8;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final T data;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, Object> inputParams;

        public /* synthetic */ Loading(Object obj, Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, (i14 & 2) != 0 ? C41077t.m123590j() : map);
        }

        @Override // uz2.AbstractC76863d
        /* renamed from: a */
        public T mo240752a() {
            return this.data;
        }

        @NotNull
        /* renamed from: c */
        public Map<String, Object> m240757c() {
            return this.inputParams;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Loading)) {
                return false;
            }
            Loading loading = (Loading) other;
            return Intrinsics.m123810e(this.data, loading.data) && Intrinsics.m123810e(this.inputParams, loading.inputParams);
        }

        public int hashCode() {
            T t14 = this.data;
            return ((t14 == null ? 0 : t14.hashCode()) * 31) + this.inputParams.hashCode();
        }

        @NotNull
        public String toString() {
            return "Loading(data=" + this.data + ", inputParams=" + this.inputParams + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Loading(T t14, @NotNull Map<String, ? extends Object> inputParams) {
            super(t14, inputParams, C41077t.m123590j(), null);
            Intrinsics.checkNotNullParameter(inputParams, "inputParams");
            this.data = t14;
            this.inputParams = inputParams;
        }
    }

    public AbstractC76863d(T t14, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        this.data = t14;
        this.inputParams = map;
        this.extensions = map2;
    }

    /* compiled from: EGResult.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B[\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t¢\u0006\u0004\b\u000e\u0010\u000fBE\b\u0017\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t¢\u0006\u0004\b\u000e\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0003\u001a\u0004\u0018\u00018\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001a\u0010 R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R(\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R(\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b*\u0010(¨\u0006+"}, m122960d2 = {"Luz2/d$a;", "T", "Luz2/d;", "data", "", "throwable", "", "Luz2/b;", "errors", "", "", "", "inputParams", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "<init>", "(Ljava/lang/Object;Ljava/lang/Throwable;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;)V", "(Ljava/lang/Object;Ljava/lang/Throwable;Ljava/util/List;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Object;", PhoneLaunchActivity.TAG, "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "g", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "h", "Ljava/util/Map;", "d", "()Ljava/util/Map;", "i", "b", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uz2.d$a, reason: from toString */
    public static final /* data */ class Error<T> extends AbstractC76863d<T> {

        /* renamed from: j */
        public static final int f311897j = 8;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final T data;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final Throwable throwable;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final List<EGError> errors;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, Object> inputParams;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, Object> extensions;

        public /* synthetic */ Error(Object obj, Throwable th4, List list, Map map, Map map2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, th4, (i14 & 4) != 0 ? null : list, (i14 & 8) != 0 ? C41077t.m123590j() : map, (i14 & 16) != 0 ? C41077t.m123590j() : map2);
        }

        @Override // uz2.AbstractC76863d
        /* renamed from: a */
        public T mo240752a() {
            return this.data;
        }

        @Override // uz2.AbstractC76863d
        @NotNull
        /* renamed from: b */
        public Map<String, Object> mo240753b() {
            return this.extensions;
        }

        /* renamed from: c */
        public final List<EGError> m240754c() {
            return this.errors;
        }

        @NotNull
        /* renamed from: d */
        public Map<String, Object> m240755d() {
            return this.inputParams;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return Intrinsics.m123810e(this.data, error.data) && Intrinsics.m123810e(this.throwable, error.throwable) && Intrinsics.m123810e(this.errors, error.errors) && Intrinsics.m123810e(this.inputParams, error.inputParams) && Intrinsics.m123810e(this.extensions, error.extensions);
        }

        public int hashCode() {
            T t14 = this.data;
            int iHashCode = (((t14 == null ? 0 : t14.hashCode()) * 31) + this.throwable.hashCode()) * 31;
            List<EGError> list = this.errors;
            return ((((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + this.inputParams.hashCode()) * 31) + this.extensions.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(data=" + this.data + ", throwable=" + this.throwable + ", errors=" + this.errors + ", inputParams=" + this.inputParams + ", extensions=" + this.extensions + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(T t14, @NotNull Throwable throwable, List<EGError> list, @NotNull Map<String, ? extends Object> inputParams, @NotNull Map<String, ? extends Object> extensions) {
            super(t14, inputParams, extensions, null);
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            Intrinsics.checkNotNullParameter(inputParams, "inputParams");
            Intrinsics.checkNotNullParameter(extensions, "extensions");
            this.data = t14;
            this.throwable = throwable;
            this.errors = list;
            this.inputParams = inputParams;
            this.extensions = extensions;
        }

        public /* synthetic */ Error(Object obj, Throwable th4, List list, Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, th4, (i14 & 4) != 0 ? null : list, (i14 & 8) != 0 ? C41077t.m123590j() : map);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @Deprecated
        public Error(T t14, @NotNull Throwable throwable, List<EGError> list, @NotNull Map<String, ? extends Object> inputParams) {
            this(t14, throwable, list, inputParams, C41077t.m123590j());
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            Intrinsics.checkNotNullParameter(inputParams, "inputParams");
        }
    }

    /* compiled from: EGResult.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0017\b\u0087\b\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B[\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t¢\u0006\u0004\b\u000e\u0010\u000fBE\b\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t¢\u0006\u0004\b\u000e\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00028\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0019\u0010#R(\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R(\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b)\u0010'¨\u0006*"}, m122960d2 = {"Luz2/d$c;", "T", "Luz2/d;", "data", "", "cached", "", "Luz2/b;", "partialSuccessErrors", "", "", "", "inputParams", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "<init>", "(Ljava/lang/Object;ZLjava/util/List;Ljava/util/Map;Ljava/util/Map;)V", "(Ljava/lang/Object;ZLjava/util/List;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Object;", PhoneLaunchActivity.TAG, "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "g", "Ljava/util/List;", "()Ljava/util/List;", "h", "Ljava/util/Map;", "d", "()Ljava/util/Map;", "i", "b", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uz2.d$c, reason: from toString */
    public static final /* data */ class Success<T> extends AbstractC76863d<T> {

        /* renamed from: j */
        public static final int f311906j = 8;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final T data;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean cached;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final List<EGError> partialSuccessErrors;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, Object> inputParams;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, Object> extensions;

        public /* synthetic */ Success(Object obj, boolean z14, List list, Map map, Map map2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? null : list, (i14 & 8) != 0 ? C41077t.m123590j() : map, (i14 & 16) != 0 ? C41077t.m123590j() : map2);
        }

        @Override // uz2.AbstractC76863d
        /* renamed from: a */
        public T mo240752a() {
            return this.data;
        }

        @Override // uz2.AbstractC76863d
        @NotNull
        /* renamed from: b */
        public Map<String, Object> mo240753b() {
            return this.extensions;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getCached() {
            return this.cached;
        }

        @NotNull
        /* renamed from: d */
        public Map<String, Object> m240759d() {
            return this.inputParams;
        }

        /* renamed from: e */
        public final List<EGError> m240760e() {
            return this.partialSuccessErrors;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.m123810e(this.data, success.data) && this.cached == success.cached && Intrinsics.m123810e(this.partialSuccessErrors, success.partialSuccessErrors) && Intrinsics.m123810e(this.inputParams, success.inputParams) && Intrinsics.m123810e(this.extensions, success.extensions);
        }

        public int hashCode() {
            T t14 = this.data;
            int iHashCode = (((t14 == null ? 0 : t14.hashCode()) * 31) + Boolean.hashCode(this.cached)) * 31;
            List<EGError> list = this.partialSuccessErrors;
            return ((((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + this.inputParams.hashCode()) * 31) + this.extensions.hashCode();
        }

        @NotNull
        public String toString() {
            return "Success(data=" + this.data + ", cached=" + this.cached + ", partialSuccessErrors=" + this.partialSuccessErrors + ", inputParams=" + this.inputParams + ", extensions=" + this.extensions + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(T t14, boolean z14, List<EGError> list, @NotNull Map<String, ? extends Object> inputParams, @NotNull Map<String, ? extends Object> extensions) {
            super(t14, inputParams, extensions, null);
            Intrinsics.checkNotNullParameter(inputParams, "inputParams");
            Intrinsics.checkNotNullParameter(extensions, "extensions");
            this.data = t14;
            this.cached = z14;
            this.partialSuccessErrors = list;
            this.inputParams = inputParams;
            this.extensions = extensions;
        }

        public /* synthetic */ Success(Object obj, boolean z14, List list, Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? null : list, (i14 & 8) != 0 ? C41077t.m123590j() : map);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @Deprecated
        public Success(T t14, boolean z14, List<EGError> list, @NotNull Map<String, ? extends Object> inputParams) {
            this(t14, z14, list, inputParams, C41077t.m123590j());
            Intrinsics.checkNotNullParameter(inputParams, "inputParams");
        }
    }
}
