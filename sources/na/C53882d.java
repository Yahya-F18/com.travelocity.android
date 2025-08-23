package na;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import io.ably.lib.http.HttpConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import ma.C46466c0;
import ma.C46467d;
import ma.InterfaceC46462a1;
import ma.InterfaceC46502u0;
import na.C53882d;
import na.C53887i;
import okio.Buffer;
import okio.BufferedSink;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import p470oa.C57202a;
import p569ra.C63906a;
import qa.C62141c;
import qa.C62147i;
import qa.InterfaceC62145g;

/* compiled from: DefaultHttpRequestComposer.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\u000b\u001a\u00020\n\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lna/d;", "Lna/j;", "", "serverUrl", "<init>", "(Ljava/lang/String;)V", "Lma/u0$a;", "D", "Lma/d;", "apolloRequest", "Lna/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/d;)Lna/i;", "Ljava/lang/String;", "b", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: na.d */
/* loaded from: classes12.dex */
public final class C53882d implements InterfaceC53888j {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    @NotNull
    public static final String f215963c = "X-APOLLO-OPERATION-ID";

    /* renamed from: d */
    @NotNull
    public static final String f215964d = "X-APOLLO-OPERATION-NAME";

    /* renamed from: e */
    @NotNull
    public static final String f215965e = "Apollo-Require-Preflight";

    /* renamed from: f */
    @NotNull
    public static final String f215966f = HttpConstants.Headers.ACCEPT;

    /* renamed from: g */
    @NotNull
    public static final String f215967g = "multipart/mixed;deferSpec=20220824, application/graphql-response+json, application/json";

    /* renamed from: h */
    @NotNull
    public static final String f215968h = "multipart/mixed;subscriptionSpec=1.0, application/graphql-response+json, application/json";

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String serverUrl;

    /* compiled from: DefaultHttpRequestComposer.kt */
    @Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0007\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0005¢\u0006\u0004\b\u0007\u0010\bJA\u0010\u0013\u001a\u00020\u0012\"\b\b\u0000\u0010\n*\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0014JP\u0010\u001a\u001a\u00020\u0012\"\b\b\u0000\u0010\n*\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0017\u0010\u0019\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015¢\u0006\u0002\b\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ3\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005\"\b\b\u0000\u0010\n*\u00020\t2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c¢\u0006\u0004\b\u001e\u0010\u001fJG\u0010#\u001a\u00020\u0004\"\b\b\u0000\u0010\n*\u00020\t2\u0006\u0010 \u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u000fH\u0002¢\u0006\u0004\b#\u0010$Jf\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020&0\u0005\"\b\b\u0000\u0010\n*\u00020\t2\u0006\u0010%\u001a\u00020\u00162\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0017\u0010\u0019\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015¢\u0006\u0002\b\u0018H\u0002¢\u0006\u0004\b'\u0010(JU\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020&0\u0005\"\b\b\u0000\u0010\n*\u00020\t2\u0006\u0010%\u001a\u00020\u00162\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010!\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b)\u0010*J0\u0010,\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015¢\u0006\u0002\b\u00182\u0006\u0010+\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u000fH\u0002¢\u0006\u0004\b,\u0010-JK\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0005\"\b\b\u0000\u0010\n*\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u000fH\u0002¢\u0006\u0004\b.\u0010/¨\u00060"}, m122960d2 = {"Lna/d$a;", "", "<init>", "()V", "", "", "parameters", "e", "(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;", "Lma/u0$a;", "D", "Lma/u0;", "operation", "Lma/c0;", "customScalarAdapters", "", "autoPersistQueries", "query", "Lna/e;", "j", "(Lma/u0;Lma/c0;ZLjava/lang/String;)Lna/e;", "Lkotlin/Function1;", "Lqa/g;", "", "Lkotlin/ExtensionFunctionType;", "extensionsWriter", "i", "(Lma/u0;Lma/c0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lna/e;", "Lma/d;", "apolloRequest", "l", "(Lma/d;)Ljava/util/Map;", "serverUrl", "sendApqExtensions", "sendDocument", "h", "(Ljava/lang/String;Lma/u0;Lma/c0;ZZ)Ljava/lang/String;", "writer", "Lma/a1;", "m", "(Lqa/g;Lma/u0;Lma/c0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/Map;", "n", "(Lqa/g;Lma/u0;Lma/c0;ZLjava/lang/String;)Ljava/util/Map;", "id", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Z)Lkotlin/jvm/functions/Function1;", "k", "(Lma/u0;Lma/c0;ZZ)Ljava/util/Map;", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: na.d$a, reason: from kotlin metadata */
    public static final class Companion {

        /* compiled from: DefaultHttpRequestComposer.kt */
        @Metadata(m122959d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00078\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0010\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"na/d$a$a", "Lna/e;", "Lokio/BufferedSink;", "bufferedSink", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lokio/BufferedSink;)V", "", "Ljava/lang/String;", "getContentType", "()Ljava/lang/String;", "contentType", "", "b", "J", "()J", "contentLength", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: na.d$a$a, reason: collision with other inner class name */
        public static final class C89995a implements InterfaceC53883e {

            /* renamed from: a, reason: from kotlin metadata */
            public final String contentType = HttpConstants.ContentTypes.JSON;

            /* renamed from: b, reason: from kotlin metadata */
            public final long contentLength;

            /* renamed from: c */
            public final /* synthetic */ ByteString f215972c;

            public C89995a(ByteString byteString) {
                this.f215972c = byteString;
                this.contentLength = byteString.size();
            }

            @Override // na.InterfaceC53883e
            /* renamed from: a */
            public void mo168821a(BufferedSink bufferedSink) throws IOException {
                Intrinsics.checkNotNullParameter(bufferedSink, "bufferedSink");
                bufferedSink.write(this.f215972c);
            }

            @Override // na.InterfaceC53883e
            /* renamed from: b, reason: from getter */
            public long getContentLength() {
                return this.contentLength;
            }

            @Override // na.InterfaceC53883e
            public String getContentType() {
                return this.contentType;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: g */
        public static final Unit m168829g(boolean z14, String str, InterfaceC62145g interfaceC62145g) throws IOException {
            Intrinsics.checkNotNullParameter(interfaceC62145g, "<this>");
            if (z14) {
                interfaceC62145g.mo193593r0(GraphQLAction.JSON_PROPERTY_EXTENSIONS);
                interfaceC62145g.beginObject();
                interfaceC62145g.mo193593r0("persistedQuery");
                interfaceC62145g.beginObject();
                interfaceC62145g.mo193593r0("version").mo193578T(1);
                interfaceC62145g.mo193593r0("sha256Hash").mo193576D(str);
                interfaceC62145g.endObject();
                interfaceC62145g.endObject();
            }
            return Unit.f159932a;
        }

        @NotNull
        /* renamed from: e */
        public final String m168830e(@NotNull String str, @NotNull Map<String, String> parameters) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            StringBuilder sb4 = new StringBuilder();
            sb4.append(str);
            boolean zU = StringsKt.m130301U(str, "?", false, 2, null);
            Iterator<T> it = parameters.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (zU) {
                    sb4.append('&');
                } else {
                    sb4.append('?');
                    zU = true;
                }
                sb4.append(C57202a.m178367c((String) entry.getKey()));
                sb4.append('=');
                sb4.append(C57202a.m178367c((String) entry.getValue()));
            }
            String string = sb4.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        /* renamed from: f */
        public final Function1<InterfaceC62145g, Unit> m168831f(final String id4, final boolean sendApqExtensions) {
            return new Function1() { // from class: na.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C53882d.Companion.m168829g(sendApqExtensions, id4, (InterfaceC62145g) obj);
                }
            };
        }

        /* renamed from: h */
        public final <D extends InterfaceC46502u0.a> String m168832h(String serverUrl, InterfaceC46502u0<D> operation, C46466c0 customScalarAdapters, boolean sendApqExtensions, boolean sendDocument) {
            return m168830e(serverUrl, m168835k(operation, customScalarAdapters, sendApqExtensions, sendDocument));
        }

        @NotNull
        /* renamed from: i */
        public final <D extends InterfaceC46502u0.a> InterfaceC53883e m168833i(@NotNull InterfaceC46502u0<D> operation, @NotNull C46466c0 customScalarAdapters, String query, @NotNull Function1<? super InterfaceC62145g, Unit> extensionsWriter) throws IOException {
            Intrinsics.checkNotNullParameter(operation, "operation");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(extensionsWriter, "extensionsWriter");
            Buffer buffer = new Buffer();
            Map mapM168837m = C53882d.INSTANCE.m168837m(new C62141c(buffer, null), operation, customScalarAdapters, query, extensionsWriter);
            ByteString byteString = buffer.readByteString();
            return mapM168837m.isEmpty() ? new C89995a(byteString) : new C53891m(mapM168837m, byteString);
        }

        @Deprecated
        @NotNull
        /* renamed from: j */
        public final <D extends InterfaceC46502u0.a> InterfaceC53883e m168834j(@NotNull InterfaceC46502u0<D> operation, @NotNull C46466c0 customScalarAdapters, boolean autoPersistQueries, String query) {
            Intrinsics.checkNotNullParameter(operation, "operation");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            return m168833i(operation, customScalarAdapters, query, m168831f(operation.mo306id(), autoPersistQueries));
        }

        /* renamed from: k */
        public final <D extends InterfaceC46502u0.a> Map<String, String> m168835k(InterfaceC46502u0<D> operation, C46466c0 customScalarAdapters, boolean autoPersistQueries, boolean sendDocument) throws IOException {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(GraphQLAction.JSON_PROPERTY_OPERATION_NAME, operation.name());
            Buffer buffer = new Buffer();
            C63906a c63906a = new C63906a(new C62141c(buffer, null));
            c63906a.beginObject();
            operation.serializeVariables(c63906a, customScalarAdapters, false);
            c63906a.endObject();
            if (!c63906a.m198763c().isEmpty()) {
                throw new IllegalStateException("FileUpload and Http GET are not supported at the same time");
            }
            linkedHashMap.put(GraphQLAction.JSON_PROPERTY_VARIABLES, buffer.readUtf8());
            if (sendDocument) {
                linkedHashMap.put("query", operation.getDocument());
            }
            if (autoPersistQueries) {
                Buffer buffer2 = new Buffer();
                C62141c c62141c = new C62141c(buffer2, null);
                c62141c.beginObject();
                c62141c.mo193593r0("persistedQuery");
                c62141c.beginObject();
                c62141c.mo193593r0("version").mo193578T(1);
                c62141c.mo193593r0("sha256Hash").mo193576D(operation.mo306id());
                c62141c.endObject();
                c62141c.endObject();
                linkedHashMap.put(GraphQLAction.JSON_PROPERTY_EXTENSIONS, buffer2.readUtf8());
            }
            return linkedHashMap;
        }

        @NotNull
        /* renamed from: l */
        public final <D extends InterfaceC46502u0.a> Map<String, Object> m168836l(@NotNull C46467d<D> apolloRequest) {
            Intrinsics.checkNotNullParameter(apolloRequest, "apolloRequest");
            InterfaceC46502u0<D> interfaceC46502u0M146376g = apolloRequest.m146376g();
            Boolean sendApqExtensions = apolloRequest.getSendApqExtensions();
            boolean zBooleanValue = sendApqExtensions != null ? sendApqExtensions.booleanValue() : false;
            Boolean sendDocument = apolloRequest.getSendDocument();
            boolean zBooleanValue2 = sendDocument != null ? sendDocument.booleanValue() : true;
            C46466c0 c46466c0 = (C46466c0) apolloRequest.getExecutionContext().mo146420b(C46466c0.INSTANCE);
            if (c46466c0 == null) {
                c46466c0 = C46466c0.f186428i;
            }
            C46466c0 c46466c02 = c46466c0;
            String document = zBooleanValue2 ? interfaceC46502u0M146376g.getDocument() : null;
            C62147i c62147i = new C62147i();
            C53882d.INSTANCE.m168838n(c62147i, interfaceC46502u0M146376g, c46466c02, zBooleanValue, document);
            Object objM193626c = c62147i.m193626c();
            Intrinsics.m123813h(objM193626c, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
            return (Map) objM193626c;
        }

        /* renamed from: m */
        public final <D extends InterfaceC46502u0.a> Map<String, InterfaceC46462a1> m168837m(InterfaceC62145g writer, InterfaceC46502u0<D> operation, C46466c0 customScalarAdapters, String query, Function1<? super InterfaceC62145g, Unit> extensionsWriter) throws IOException {
            writer.beginObject();
            writer.mo193593r0(GraphQLAction.JSON_PROPERTY_OPERATION_NAME);
            writer.mo193576D(operation.name());
            writer.mo193593r0(GraphQLAction.JSON_PROPERTY_VARIABLES);
            C63906a c63906a = new C63906a(writer);
            c63906a.beginObject();
            operation.serializeVariables(c63906a, customScalarAdapters, false);
            c63906a.endObject();
            Map<String, InterfaceC46462a1> mapM198763c = c63906a.m198763c();
            if (query != null) {
                writer.mo193593r0("query");
                writer.mo193576D(query);
            }
            extensionsWriter.invoke(writer);
            writer.endObject();
            return mapM198763c;
        }

        /* renamed from: n */
        public final <D extends InterfaceC46502u0.a> Map<String, InterfaceC46462a1> m168838n(InterfaceC62145g writer, InterfaceC46502u0<D> operation, C46466c0 customScalarAdapters, boolean sendApqExtensions, String query) {
            return m168837m(writer, operation, customScalarAdapters, query, m168831f(operation.mo306id(), sendApqExtensions));
        }

        public Companion() {
        }
    }

    /* compiled from: DefaultHttpRequestComposer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: na.d$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f215973a;

        static {
            int[] iArr = new int[EnumC53886h.values().length];
            try {
                iArr[EnumC53886h.f215976d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC53886h.f215977e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f215973a = iArr;
        }
    }

    public C53882d(@NotNull String serverUrl) {
        Intrinsics.checkNotNullParameter(serverUrl, "serverUrl");
        this.serverUrl = serverUrl;
    }

    @Override // na.InterfaceC53888j
    @NotNull
    /* renamed from: a */
    public <D extends InterfaceC46502u0.a> C53887i mo168824a(@NotNull C46467d<D> apolloRequest) {
        C53887i.a aVarM168850b;
        Intrinsics.checkNotNullParameter(apolloRequest, "apolloRequest");
        InterfaceC46502u0<D> interfaceC46502u0M146376g = apolloRequest.m146376g();
        C46466c0 c46466c0 = (C46466c0) apolloRequest.getExecutionContext().mo146420b(C46466c0.INSTANCE);
        if (c46466c0 == null) {
            c46466c0 = C46466c0.f186428i;
        }
        C46466c0 c46466c02 = c46466c0;
        ArrayList arrayList = new ArrayList();
        apolloRequest.m146376g();
        arrayList.add(new HttpHeader(f215966f, f215967g));
        if (apolloRequest.m146374e() != null) {
            arrayList.addAll(apolloRequest.m146374e());
        }
        Boolean sendApqExtensions = apolloRequest.getSendApqExtensions();
        boolean zBooleanValue = sendApqExtensions != null ? sendApqExtensions.booleanValue() : false;
        Boolean sendDocument = apolloRequest.getSendDocument();
        boolean zBooleanValue2 = sendDocument != null ? sendDocument.booleanValue() : true;
        EnumC53886h httpMethod = apolloRequest.getHttpMethod();
        if (httpMethod == null) {
            httpMethod = EnumC53886h.f215977e;
        }
        int i14 = b.f215973a[httpMethod.ordinal()];
        if (i14 == 1) {
            aVarM168850b = new C53887i.a(EnumC53886h.f215976d, INSTANCE.m168832h(this.serverUrl, interfaceC46502u0M146376g, c46466c02, zBooleanValue, zBooleanValue2)).m168850b(f215965e, InterfaceC20301b.a.f69438p);
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC53883e interfaceC53883eM168834j = INSTANCE.m168834j(interfaceC46502u0M146376g, c46466c02, zBooleanValue, zBooleanValue2 ? interfaceC46502u0M146376g.getDocument() : null);
            aVarM168850b = new C53887i.a(EnumC53886h.f215977e, this.serverUrl).m168852d(interfaceC53883eM168834j);
            if (C41405k.m130413P(interfaceC53883eM168834j.getContentType(), "multipart/form-data", false, 2, null)) {
                aVarM168850b = aVarM168850b.m168850b(f215965e, InterfaceC20301b.a.f69438p);
            }
        }
        return aVarM168850b.m168851c(arrayList).m168849a(apolloRequest.getExecutionContext()).m168853e();
    }
}
