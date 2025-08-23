package pa;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46466c0;
import ma.C46469e;
import ma.C46480j0;
import ma.DeferredFragmentIdentifier;
import ma.Error;
import ma.InterfaceC46502u0;
import org.jetbrains.annotations.NotNull;
import qa.C62139a;
import qa.InterfaceC62144f;

/* compiled from: ResponseParser.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J[\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\b\b\u0000\u0010\u0005*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u000e\u0010\f\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lpa/a;", "", "<init>", "()V", "Lma/u0$a;", "D", "Lqa/f;", "jsonReader", "Lma/u0;", "operation", "Ljava/util/UUID;", "Lcom/benasher44/uuid/Uuid;", "requestUuid", "Lma/c0;", "customScalarAdapters", "", "Lma/e0;", "deferredFragmentIds", "Lma/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/u0;Ljava/util/UUID;Lma/c0;Ljava/util/Set;)Lma/e;", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pa.a */
/* loaded from: classes12.dex */
public final class C59784a {

    /* renamed from: a */
    @NotNull
    public static final C59784a f237561a = new C59784a();

    @NotNull
    /* renamed from: a */
    public final <D extends InterfaceC46502u0.a> C46469e<D> m186925a(@NotNull InterfaceC62144f jsonReader, @NotNull InterfaceC46502u0<D> operation, UUID requestUuid, @NotNull C46466c0 customScalarAdapters, Set<DeferredFragmentIdentifier> deferredFragmentIds) throws IOException {
        InterfaceC62144f interfaceC62144f;
        C46466c0 c46466c0;
        Set<DeferredFragmentIdentifier> set;
        Intrinsics.checkNotNullParameter(jsonReader, "jsonReader");
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        jsonReader.beginObject();
        InterfaceC46502u0.a aVar = null;
        List<Error> listM186929d = null;
        Map<String, ? extends Object> map = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            int iHashCode = strNextName.hashCode();
            if (iHashCode != -1809421292) {
                if (iHashCode == -1294635157) {
                    interfaceC62144f = jsonReader;
                    c46466c0 = customScalarAdapters;
                    set = deferredFragmentIds;
                    if (strNextName.equals("errors")) {
                        listM186929d = C59785b.m186929d(interfaceC62144f);
                    }
                    jsonReader = interfaceC62144f;
                    customScalarAdapters = c46466c0;
                    deferredFragmentIds = set;
                } else if (iHashCode == 3076010 && strNextName.equals("data")) {
                    InterfaceC62144f interfaceC62144f2 = jsonReader;
                    aVar = (InterfaceC46502u0.a) C46480j0.m146433b(operation, interfaceC62144f2, customScalarAdapters, C46480j0.m146432a(operation, customScalarAdapters), deferredFragmentIds, listM186929d);
                    jsonReader = interfaceC62144f2;
                } else {
                    interfaceC62144f = jsonReader;
                    c46466c0 = customScalarAdapters;
                    set = deferredFragmentIds;
                }
                interfaceC62144f.skipValue();
                jsonReader = interfaceC62144f;
                customScalarAdapters = c46466c0;
                deferredFragmentIds = set;
            } else {
                interfaceC62144f = jsonReader;
                c46466c0 = customScalarAdapters;
                set = deferredFragmentIds;
                if (strNextName.equals(GraphQLAction.JSON_PROPERTY_EXTENSIONS)) {
                    Object objM193572d = C62139a.m193572d(interfaceC62144f);
                    map = objM193572d instanceof Map ? (Map) objM193572d : null;
                } else {
                    interfaceC62144f.skipValue();
                }
                jsonReader = interfaceC62144f;
                customScalarAdapters = c46466c0;
                deferredFragmentIds = set;
            }
        }
        jsonReader.endObject();
        if (requestUuid == null) {
            requestUuid = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(requestUuid, "randomUUID(...)");
        }
        return new C46469e.a(operation, requestUuid).m146413d(listM186929d).m146412c(aVar).m146415f(map).m146411b();
    }
}
