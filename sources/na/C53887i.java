package na;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46484l0;
import org.jetbrains.annotations.NotNull;

/* compiled from: Http.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001:\u0001\u0012B9\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001a\u001a\u0004\b\u0016\u0010\u001bR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001c\u001a\u0004\b\u0012\u0010\u001dR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lna/i;", "", "Lna/h;", "method", "", "url", "", "Lna/f;", "headers", "Lna/e;", "body", "Lma/l0;", "executionContext", "<init>", "(Lna/h;Ljava/lang/String;Ljava/util/List;Lna/e;Lma/l0;)V", "Lna/i$a;", "e", "(Lna/h;Ljava/lang/String;)Lna/i$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lna/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lna/h;", "b", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "Ljava/util/List;", "()Ljava/util/List;", "Lna/e;", "()Lna/e;", "Lma/l0;", "getExecutionContext", "()Lma/l0;", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: na.i */
/* loaded from: classes12.dex */
public final class C53887i {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EnumC53886h method;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String url;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final List<HttpHeader> headers;

    /* renamed from: d, reason: from kotlin metadata */
    public final InterfaceC53883e body;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC46484l0 executionContext;

    /* compiled from: Http.kt */
    @Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0013\u001a\u00020\u00002\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u0019\u001a\u00020\u00002\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0019\u0010\u0014J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001eR\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010!R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\"¨\u0006#"}, m122960d2 = {"Lna/i$a;", "", "Lna/h;", "method", "", "url", "<init>", "(Lna/h;Ljava/lang/String;)V", "Lna/e;", "body", "d", "(Lna/e;)Lna/i$a;", "name", "value", "b", "(Ljava/lang/String;Ljava/lang/String;)Lna/i$a;", "", "Lna/f;", "headers", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;)Lna/i$a;", "Lma/l0;", "executionContext", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/l0;)Lna/i$a;", PhoneLaunchActivity.TAG, "Lna/i;", "e", "()Lna/i;", "Lna/h;", "Ljava/lang/String;", "Lna/e;", "", "Ljava/util/List;", "Lma/l0;", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: na.i$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final EnumC53886h method;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final String url;

        /* renamed from: c, reason: from kotlin metadata */
        public InterfaceC53883e body;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final List<HttpHeader> headers;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public InterfaceC46484l0 executionContext;

        public a(@NotNull EnumC53886h method, @NotNull String url) {
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(url, "url");
            this.method = method;
            this.url = url;
            this.headers = new ArrayList();
            this.executionContext = InterfaceC46484l0.f186507b;
        }

        @NotNull
        /* renamed from: a */
        public final a m168849a(@NotNull InterfaceC46484l0 executionContext) {
            Intrinsics.checkNotNullParameter(executionContext, "executionContext");
            this.executionContext = this.executionContext.mo146421c(executionContext);
            return this;
        }

        @NotNull
        /* renamed from: b */
        public final a m168850b(@NotNull String name, @NotNull String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            this.headers.add(new HttpHeader(name, value));
            return this;
        }

        @NotNull
        /* renamed from: c */
        public final a m168851c(@NotNull List<HttpHeader> headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.headers.addAll(headers);
            return this;
        }

        @NotNull
        /* renamed from: d */
        public final a m168852d(@NotNull InterfaceC53883e body) {
            Intrinsics.checkNotNullParameter(body, "body");
            this.body = body;
            return this;
        }

        @NotNull
        /* renamed from: e */
        public final C53887i m168853e() {
            return new C53887i(this.method, this.url, this.headers, this.body, this.executionContext, null);
        }

        @NotNull
        /* renamed from: f */
        public final a m168854f(@NotNull List<HttpHeader> headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.headers.clear();
            this.headers.addAll(headers);
            return this;
        }
    }

    public /* synthetic */ C53887i(EnumC53886h enumC53886h, String str, List list, InterfaceC53883e interfaceC53883e, InterfaceC46484l0 interfaceC46484l0, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC53886h, str, list, interfaceC53883e, interfaceC46484l0);
    }

    /* renamed from: f */
    public static /* synthetic */ a m168843f(C53887i c53887i, EnumC53886h enumC53886h, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            enumC53886h = c53887i.method;
        }
        if ((i14 & 2) != 0) {
            str = c53887i.url;
        }
        return c53887i.m168848e(enumC53886h, str);
    }

    /* renamed from: a, reason: from getter */
    public final InterfaceC53883e getBody() {
        return this.body;
    }

    @NotNull
    /* renamed from: b */
    public final List<HttpHeader> m168845b() {
        return this.headers;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC53886h getMethod() {
        return this.method;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @JvmOverloads
    @NotNull
    /* renamed from: e */
    public final a m168848e(@NotNull EnumC53886h method, @NotNull String url) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(url, "url");
        a aVar = new a(method, url);
        InterfaceC53883e interfaceC53883e = this.body;
        if (interfaceC53883e != null) {
            aVar.m168852d(interfaceC53883e);
        }
        aVar.m168851c(this.headers);
        aVar.m168849a(this.executionContext);
        return aVar;
    }

    public C53887i(EnumC53886h enumC53886h, String str, List<HttpHeader> list, InterfaceC53883e interfaceC53883e, InterfaceC46484l0 interfaceC46484l0) {
        this.method = enumC53886h;
        this.url = str;
        this.headers = list;
        this.body = interfaceC53883e;
        this.executionContext = interfaceC46484l0;
    }
}
