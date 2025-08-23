package ie;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.HttpURI;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: AutoSuggestInfo.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0018\u001cB3\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\rR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0016\u0010!¨\u0006\""}, m122960d2 = {"Lie/a;", "Lma/m0;", "", "Lie/a$a;", "autoSuggestKeyValuePair", "", "header", "payload", "Lie/a$b;", "uri", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lie/a$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "Lie/a$b;", "()Lie/a$b;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ie.a, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AutoSuggestInfo implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<AutoSuggestKeyValuePair> autoSuggestKeyValuePair;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String header;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String payload;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Uri uri;

    /* compiled from: AutoSuggestInfo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lie/a$a;", "", "", "__typename", "Lie/e;", "autoSuggestKeyValuePair", "<init>", "(Ljava/lang/String;Lie/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lie/e;", "()Lie/e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ie.a$a, reason: from toString */
    public static final /* data */ class AutoSuggestKeyValuePair {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ie.AutoSuggestKeyValuePair autoSuggestKeyValuePair;

        public AutoSuggestKeyValuePair(@NotNull String __typename, @NotNull ie.AutoSuggestKeyValuePair autoSuggestKeyValuePair) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(autoSuggestKeyValuePair, "autoSuggestKeyValuePair");
            this.__typename = __typename;
            this.autoSuggestKeyValuePair = autoSuggestKeyValuePair;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ie.AutoSuggestKeyValuePair getAutoSuggestKeyValuePair() {
            return this.autoSuggestKeyValuePair;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AutoSuggestKeyValuePair)) {
                return false;
            }
            AutoSuggestKeyValuePair autoSuggestKeyValuePair = (AutoSuggestKeyValuePair) other;
            return Intrinsics.m123810e(this.__typename, autoSuggestKeyValuePair.__typename) && Intrinsics.m123810e(this.autoSuggestKeyValuePair, autoSuggestKeyValuePair.autoSuggestKeyValuePair);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.autoSuggestKeyValuePair.hashCode();
        }

        @NotNull
        public String toString() {
            return "AutoSuggestKeyValuePair(__typename=" + this.__typename + ", autoSuggestKeyValuePair=" + this.autoSuggestKeyValuePair + ")";
        }
    }

    /* compiled from: AutoSuggestInfo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lie/a$b;", "", "", "__typename", "Lke/x1;", "httpURI", "<init>", "(Ljava/lang/String;Lke/x1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/x1;", "()Lke/x1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ie.a$b, reason: from toString */
    public static final /* data */ class Uri {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final HttpURI httpURI;

        public Uri(@NotNull String __typename, @NotNull HttpURI httpURI) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(httpURI, "httpURI");
            this.__typename = __typename;
            this.httpURI = httpURI;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final HttpURI getHttpURI() {
            return this.httpURI;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Uri)) {
                return false;
            }
            Uri uri = (Uri) other;
            return Intrinsics.m123810e(this.__typename, uri.__typename) && Intrinsics.m123810e(this.httpURI, uri.httpURI);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.httpURI.hashCode();
        }

        @NotNull
        public String toString() {
            return "Uri(__typename=" + this.__typename + ", httpURI=" + this.httpURI + ")";
        }
    }

    public AutoSuggestInfo(List<AutoSuggestKeyValuePair> list, String str, String str2, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.autoSuggestKeyValuePair = list;
        this.header = str;
        this.payload = str2;
        this.uri = uri;
    }

    /* renamed from: a */
    public final List<AutoSuggestKeyValuePair> m101550a() {
        return this.autoSuggestKeyValuePair;
    }

    /* renamed from: b, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* renamed from: c, reason: from getter */
    public final String getPayload() {
        return this.payload;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Uri getUri() {
        return this.uri;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutoSuggestInfo)) {
            return false;
        }
        AutoSuggestInfo autoSuggestInfo = (AutoSuggestInfo) other;
        return Intrinsics.m123810e(this.autoSuggestKeyValuePair, autoSuggestInfo.autoSuggestKeyValuePair) && Intrinsics.m123810e(this.header, autoSuggestInfo.header) && Intrinsics.m123810e(this.payload, autoSuggestInfo.payload) && Intrinsics.m123810e(this.uri, autoSuggestInfo.uri);
    }

    public int hashCode() {
        List<AutoSuggestKeyValuePair> list = this.autoSuggestKeyValuePair;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.header;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.payload;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.uri.hashCode();
    }

    @NotNull
    public String toString() {
        return "AutoSuggestInfo(autoSuggestKeyValuePair=" + this.autoSuggestKeyValuePair + ", header=" + this.header + ", payload=" + this.payload + ", uri=" + this.uri + ")";
    }
}
