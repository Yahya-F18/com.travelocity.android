package qa;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;

/* compiled from: JsonReaders.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\u0007\u001a\u00020\u0001*\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\n\u001a\b\u0018\u00010\u0006j\u0002`\t*\u00020\u0001H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\f\u001a\u00020\u0006*\u00020\u0001H\u0002¢\u0006\u0004\b\f\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lokio/BufferedSource;", "Lqa/f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lokio/BufferedSource;)Lqa/f;", "", "", "", "b", "(Ljava/util/Map;)Lqa/f;", "Lcom/apollographql/apollo/api/json/ApolloJsonElement;", "d", "(Lqa/f;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "apollo-api"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@JvmName
/* renamed from: qa.a */
/* loaded from: classes12.dex */
public final class C62139a {

    /* compiled from: JsonReaders.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qa.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f247104a;

        static {
            int[] iArr = new int[InterfaceC62144f.a.values().length];
            try {
                iArr[InterfaceC62144f.a.f247140m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InterfaceC62144f.a.f247139l.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InterfaceC62144f.a.f247138k.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InterfaceC62144f.a.f247137j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[InterfaceC62144f.a.f247136i.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[InterfaceC62144f.a.f247133f.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[InterfaceC62144f.a.f247131d.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f247104a = iArr;
        }
    }

    /* renamed from: a */
    public static final Object m193569a(InterfaceC62144f interfaceC62144f) {
        try {
            try {
                try {
                    return Integer.valueOf(interfaceC62144f.nextInt());
                } catch (Exception unused) {
                    return interfaceC62144f.nextNumber();
                }
            } catch (Exception unused2) {
                return Long.valueOf(interfaceC62144f.nextLong());
            }
        } catch (Exception unused3) {
            return Double.valueOf(interfaceC62144f.nextDouble());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: b */
    public static final InterfaceC62144f m193570b(@NotNull Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        return new C62146h(map, null, 2, 0 == true ? 1 : 0);
    }

    @NotNull
    /* renamed from: c */
    public static final InterfaceC62144f m193571c(@NotNull BufferedSource bufferedSource) {
        Intrinsics.checkNotNullParameter(bufferedSource, "<this>");
        return new C62142d(bufferedSource);
    }

    /* renamed from: d */
    public static final Object m193572d(@NotNull InterfaceC62144f interfaceC62144f) {
        Intrinsics.checkNotNullParameter(interfaceC62144f, "<this>");
        InterfaceC62144f.a peekedToken = interfaceC62144f.getPeekedToken();
        switch (a.f247104a[peekedToken.ordinal()]) {
            case 1:
                return interfaceC62144f.nextNull();
            case 2:
                return Boolean.valueOf(interfaceC62144f.nextBoolean());
            case 3:
            case 4:
                return m193569a(interfaceC62144f);
            case 5:
                return interfaceC62144f.nextString();
            case 6:
                interfaceC62144f.beginObject();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                while (interfaceC62144f.hasNext()) {
                    linkedHashMap.put(interfaceC62144f.nextName(), m193572d(interfaceC62144f));
                }
                interfaceC62144f.endObject();
                return linkedHashMap;
            case 7:
                interfaceC62144f.beginArray();
                ArrayList arrayList = new ArrayList();
                while (interfaceC62144f.hasNext()) {
                    arrayList.add(m193572d(interfaceC62144f));
                }
                interfaceC62144f.endArray();
                return arrayList;
            default:
                throw new IllegalStateException(("unknown token " + peekedToken).toString());
        }
    }
}
