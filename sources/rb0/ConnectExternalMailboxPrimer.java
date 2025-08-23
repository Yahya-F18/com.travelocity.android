package rb0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.HttpURI;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConnectExternalMailboxPrimer.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lrb0/a;", "Lma/m0;", "", "mailboxType", "Lrb0/a$a;", "redirectUri", "<init>", "(Ljava/lang/String;Lrb0/a$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Lrb0/a$a;", "b", "()Lrb0/a$a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rb0.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class ConnectExternalMailboxPrimer implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String mailboxType;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final RedirectUri redirectUri;

    /* compiled from: ConnectExternalMailboxPrimer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrb0/a$a;", "", "", "__typename", "Lke/x1;", "httpURI", "<init>", "(Ljava/lang/String;Lke/x1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/x1;", "()Lke/x1;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rb0.a$a, reason: from toString */
    public static final /* data */ class RedirectUri {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final HttpURI httpURI;

        public RedirectUri(@NotNull String __typename, @NotNull HttpURI httpURI) {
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
            if (!(other instanceof RedirectUri)) {
                return false;
            }
            RedirectUri redirectUri = (RedirectUri) other;
            return Intrinsics.m123810e(this.__typename, redirectUri.__typename) && Intrinsics.m123810e(this.httpURI, redirectUri.httpURI);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.httpURI.hashCode();
        }

        @NotNull
        public String toString() {
            return "RedirectUri(__typename=" + this.__typename + ", httpURI=" + this.httpURI + ")";
        }
    }

    public ConnectExternalMailboxPrimer(@NotNull String mailboxType, @NotNull RedirectUri redirectUri) {
        Intrinsics.checkNotNullParameter(mailboxType, "mailboxType");
        Intrinsics.checkNotNullParameter(redirectUri, "redirectUri");
        this.mailboxType = mailboxType;
        this.redirectUri = redirectUri;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getMailboxType() {
        return this.mailboxType;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final RedirectUri getRedirectUri() {
        return this.redirectUri;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConnectExternalMailboxPrimer)) {
            return false;
        }
        ConnectExternalMailboxPrimer connectExternalMailboxPrimer = (ConnectExternalMailboxPrimer) other;
        return Intrinsics.m123810e(this.mailboxType, connectExternalMailboxPrimer.mailboxType) && Intrinsics.m123810e(this.redirectUri, connectExternalMailboxPrimer.redirectUri);
    }

    public int hashCode() {
        return (this.mailboxType.hashCode() * 31) + this.redirectUri.hashCode();
    }

    @NotNull
    public String toString() {
        return "ConnectExternalMailboxPrimer(mailboxType=" + this.mailboxType + ", redirectUri=" + this.redirectUri + ")";
    }
}
