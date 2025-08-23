package ma;

import au3.C5427b;
import com.apollographql.apollo.exception.ApolloException;
import com.apollographql.apollo.exception.ApolloNetworkException;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46469e;
import ma.InterfaceC46502u0;
import org.jetbrains.annotations.NotNull;
import pa.C59784a;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: Operations.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001a5\u0010\b\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001aM\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a_\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0010\b\u0002\u0010\u0014\u001a\n\u0018\u00010\u0012j\u0004\u0018\u0001`\u00132\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0019\u001a\u00020\u0018*\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a=\u0010\u001c\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00028\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a_\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\n2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0010\b\u0002\u0010\u0014\u001a\n\u0018\u00010\u0012j\u0004\u0018\u0001`\u00132\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0007¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lma/u0$a;", "D", "Lma/u0;", "Lqa/g;", "jsonWriter", "Lma/c0;", "customScalarAdapters", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/u0;Lqa/g;Lma/c0;)V", "Lqa/f;", "jsonReader", "", "Lma/e0;", "deferredFragmentIdentifiers", "Lma/e;", "e", "(Lma/u0;Lqa/f;Lma/c0;Ljava/util/Set;)Lma/e;", "Ljava/util/UUID;", "Lcom/benasher44/uuid/Uuid;", "requestUuid", "g", "(Lma/u0;Lqa/f;Ljava/util/UUID;Lma/c0;Ljava/util/Set;)Lma/e;", "", "Lcom/apollographql/apollo/exception/ApolloException;", "k", "(Ljava/lang/Throwable;)Lcom/apollographql/apollo/exception/ApolloException;", "data", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lma/u0;Lqa/g;Lma/u0$a;Lma/c0;)V", "operation", "i", "(Lqa/f;Lma/u0;Ljava/util/UUID;Lma/c0;Ljava/util/Set;)Lma/e;", "apollo-api"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@JvmName
@SourceDebugExtension
/* renamed from: ma.v0 */
/* loaded from: classes12.dex */
public final class C46504v0 {
    @JvmOverloads
    /* renamed from: a */
    public static final <D extends InterfaceC46502u0.a> void m146503a(@NotNull InterfaceC46502u0<D> interfaceC46502u0, @NotNull InterfaceC62145g jsonWriter, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(interfaceC46502u0, "<this>");
        Intrinsics.checkNotNullParameter(jsonWriter, "jsonWriter");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        jsonWriter.beginObject();
        jsonWriter.mo193593r0(GraphQLAction.JSON_PROPERTY_OPERATION_NAME);
        jsonWriter.mo193576D(interfaceC46502u0.name());
        jsonWriter.mo193593r0(GraphQLAction.JSON_PROPERTY_VARIABLES);
        jsonWriter.beginObject();
        interfaceC46502u0.serializeVariables(jsonWriter, customScalarAdapters, false);
        jsonWriter.endObject();
        jsonWriter.mo193593r0("query");
        jsonWriter.mo193576D(interfaceC46502u0.getDocument());
        jsonWriter.endObject();
    }

    /* renamed from: b */
    public static /* synthetic */ void m146504b(InterfaceC46502u0 interfaceC46502u0, InterfaceC62145g interfaceC62145g, C46466c0 c46466c0, int i14, Object obj) throws IOException {
        if ((i14 & 2) != 0) {
            c46466c0 = C46466c0.f186428i;
        }
        m146503a(interfaceC46502u0, interfaceC62145g, c46466c0);
    }

    @JvmOverloads
    /* renamed from: c */
    public static final <D extends InterfaceC46502u0.a> void m146505c(@NotNull InterfaceC46502u0<D> interfaceC46502u0, @NotNull InterfaceC62145g jsonWriter, @NotNull D data, @NotNull C46466c0 customScalarAdapters) throws Throwable {
        Intrinsics.checkNotNullParameter(interfaceC46502u0, "<this>");
        Intrinsics.checkNotNullParameter(jsonWriter, "jsonWriter");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        try {
            jsonWriter.beginObject();
            jsonWriter.mo193593r0("data");
            interfaceC46502u0.adapter().toJson(jsonWriter, customScalarAdapters, data);
            jsonWriter.endObject();
            Unit unit = Unit.f159932a;
            try {
                jsonWriter.close();
                th = null;
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            try {
                jsonWriter.close();
            } catch (Throwable th6) {
                C5427b.m25156a(th, th6);
            }
        }
        if (th != null) {
            throw th;
        }
    }

    /* renamed from: d */
    public static /* synthetic */ void m146506d(InterfaceC46502u0 interfaceC46502u0, InterfaceC62145g interfaceC62145g, InterfaceC46502u0.a aVar, C46466c0 c46466c0, int i14, Object obj) throws Throwable {
        if ((i14 & 4) != 0) {
            c46466c0 = C46466c0.f186428i;
        }
        m146505c(interfaceC46502u0, interfaceC62145g, aVar, c46466c0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0036 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    @kotlin.Deprecated
    @kotlin.jvm.JvmOverloads
    @org.jetbrains.annotations.NotNull
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <D extends ma.InterfaceC46502u0.a> ma.C46469e<D> m146507e(@org.jetbrains.annotations.NotNull ma.InterfaceC46502u0<D> r9, @org.jetbrains.annotations.NotNull qa.InterfaceC62144f r10, @org.jetbrains.annotations.NotNull ma.C46466c0 r11, java.util.Set<ma.DeferredFragmentIdentifier> r12) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "jsonReader"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "customScalarAdapters"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            r1 = 0
            pa.a r2 = pa.C59784a.f237561a     // Catch: java.lang.Throwable -> L28
            r5 = 0
            r4 = r9
            r3 = r10
            r6 = r11
            r7 = r12
            ma.e r9 = r2.m186925a(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L25
            r3.close()     // Catch: java.lang.Throwable -> L1f
            goto L21
        L1f:
            r0 = move-exception
            r1 = r0
        L21:
            r8 = r1
            r1 = r9
            r9 = r8
            goto L34
        L25:
            r0 = move-exception
        L26:
            r9 = r0
            goto L2b
        L28:
            r0 = move-exception
            r3 = r10
            goto L26
        L2b:
            r3.close()     // Catch: java.lang.Throwable -> L2f
            goto L34
        L2f:
            r0 = move-exception
            r10 = r0
            au3.C5427b.m25156a(r9, r10)
        L34:
            if (r9 != 0) goto L37
            return r1
        L37:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ma.C46504v0.m146507e(ma.u0, qa.f, ma.c0, java.util.Set):ma.e");
    }

    /* renamed from: f */
    public static /* synthetic */ C46469e m146508f(InterfaceC46502u0 interfaceC46502u0, InterfaceC62144f interfaceC62144f, C46466c0 c46466c0, Set set, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            c46466c0 = C46466c0.f186428i;
        }
        if ((i14 & 4) != 0) {
            set = null;
        }
        return m146507e(interfaceC46502u0, interfaceC62144f, c46466c0, set);
    }

    @JvmOverloads
    @NotNull
    /* renamed from: g */
    public static final <D extends InterfaceC46502u0.a> C46469e<D> m146509g(@NotNull InterfaceC46502u0<D> interfaceC46502u0, @NotNull InterfaceC62144f jsonReader, UUID uuid, @NotNull C46466c0 customScalarAdapters, Set<DeferredFragmentIdentifier> set) {
        InterfaceC46502u0<D> interfaceC46502u02;
        UUID uuid2;
        UUID uuidRandomUUID;
        Intrinsics.checkNotNullParameter(interfaceC46502u0, "<this>");
        Intrinsics.checkNotNullParameter(jsonReader, "jsonReader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        try {
            interfaceC46502u02 = interfaceC46502u0;
            uuid2 = uuid;
            try {
                return C59784a.f237561a.m186925a(jsonReader, interfaceC46502u02, uuid2, customScalarAdapters, set);
            } catch (Throwable th4) {
                th = th4;
                Throwable th5 = th;
                if (uuid2 == null) {
                    uuidRandomUUID = UUID.randomUUID();
                    Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
                } else {
                    uuidRandomUUID = uuid2;
                }
                return new C46469e.a(interfaceC46502u02, uuidRandomUUID).m146414e(m146513k(th5)).m146416g(true).m146411b();
            }
        } catch (Throwable th6) {
            th = th6;
            interfaceC46502u02 = interfaceC46502u0;
            uuid2 = uuid;
        }
    }

    /* renamed from: h */
    public static /* synthetic */ C46469e m146510h(InterfaceC46502u0 interfaceC46502u0, InterfaceC62144f interfaceC62144f, UUID uuid, C46466c0 c46466c0, Set set, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            uuid = null;
        }
        if ((i14 & 4) != 0) {
            c46466c0 = C46466c0.f186428i;
        }
        if ((i14 & 8) != 0) {
            set = null;
        }
        return m146509g(interfaceC46502u0, interfaceC62144f, uuid, c46466c0, set);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0082 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0083  */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v9 */
    @org.jetbrains.annotations.NotNull
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <D extends ma.InterfaceC46502u0.a> ma.C46469e<D> m146511i(@org.jetbrains.annotations.NotNull qa.InterfaceC62144f r9, @org.jetbrains.annotations.NotNull ma.InterfaceC46502u0<D> r10, java.util.UUID r11, @org.jetbrains.annotations.NotNull ma.C46466c0 r12, java.util.Set<ma.DeferredFragmentIdentifier> r13) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "operation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "customScalarAdapters"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            r1 = 0
            pa.a r2 = pa.C59784a.f237561a     // Catch: java.lang.Throwable -> L42
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r7 = r13
            ma.e r9 = r2.m186925a(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L3f
            qa.f$a r10 = r3.getPeekedToken()     // Catch: java.lang.Throwable -> L3f
            qa.f$a r11 = qa.InterfaceC62144f.a.f247141n     // Catch: java.lang.Throwable -> L3f
            if (r10 != r11) goto L24
            goto L6d
        L24:
            com.apollographql.apollo.exception.JsonDataException r9 = new com.apollographql.apollo.exception.JsonDataException     // Catch: java.lang.Throwable -> L3f
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3f
            r10.<init>()     // Catch: java.lang.Throwable -> L3f
            java.lang.String r11 = "Expected END_DOCUMENT but was "
            r10.append(r11)     // Catch: java.lang.Throwable -> L3f
            qa.f$a r11 = r3.getPeekedToken()     // Catch: java.lang.Throwable -> L3f
            r10.append(r11)     // Catch: java.lang.Throwable -> L3f
            java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> L3f
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L3f
            throw r9     // Catch: java.lang.Throwable -> L3f
        L3f:
            r0 = move-exception
        L40:
            r9 = r0
            goto L47
        L42:
            r0 = move-exception
            r3 = r9
            r4 = r10
            r5 = r11
            goto L40
        L47:
            if (r5 != 0) goto L56
            java.util.UUID r11 = java.util.UUID.randomUUID()     // Catch: java.lang.Throwable -> L53
            java.lang.String r10 = "randomUUID(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r10)     // Catch: java.lang.Throwable -> L53
            goto L57
        L53:
            r0 = move-exception
            r9 = r0
            goto L77
        L56:
            r11 = r5
        L57:
            ma.e$a r10 = new ma.e$a     // Catch: java.lang.Throwable -> L53
            r10.<init>(r4, r11)     // Catch: java.lang.Throwable -> L53
            com.apollographql.apollo.exception.ApolloException r9 = m146513k(r9)     // Catch: java.lang.Throwable -> L53
            ma.e$a r9 = r10.m146414e(r9)     // Catch: java.lang.Throwable -> L53
            r10 = 1
            ma.e$a r9 = r9.m146416g(r10)     // Catch: java.lang.Throwable -> L53
            ma.e r9 = r9.m146411b()     // Catch: java.lang.Throwable -> L53
        L6d:
            r3.close()     // Catch: java.lang.Throwable -> L71
            goto L73
        L71:
            r0 = move-exception
            r1 = r0
        L73:
            r8 = r1
            r1 = r9
            r9 = r8
            goto L80
        L77:
            r3.close()     // Catch: java.lang.Throwable -> L7b
            goto L80
        L7b:
            r0 = move-exception
            r10 = r0
            au3.C5427b.m25156a(r9, r10)
        L80:
            if (r9 != 0) goto L83
            return r1
        L83:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ma.C46504v0.m146511i(qa.f, ma.u0, java.util.UUID, ma.c0, java.util.Set):ma.e");
    }

    /* renamed from: j */
    public static /* synthetic */ C46469e m146512j(InterfaceC62144f interfaceC62144f, InterfaceC46502u0 interfaceC46502u0, UUID uuid, C46466c0 c46466c0, Set set, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            uuid = null;
        }
        if ((i14 & 4) != 0) {
            c46466c0 = C46466c0.f186428i;
        }
        if ((i14 & 8) != 0) {
            set = null;
        }
        return m146511i(interfaceC62144f, interfaceC46502u0, uuid, c46466c0, set);
    }

    /* renamed from: k */
    public static final ApolloException m146513k(Throwable th4) {
        return th4 instanceof ApolloException ? (ApolloException) th4 : new ApolloNetworkException("Error while reading JSON response", th4);
    }
}
