package qa;

import com.apollographql.apollo.exception.JsonDataException;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p569ra.C63908c;
import qa.InterfaceC62144f;

/* compiled from: MapJsonReader.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0007\u0018\u0000 S2\u00020\u0001:\u0001\rB#\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ%\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u001b\u0010\u0019J\u000f\u0010\u001c\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u001c\u0010\u0019J\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\"\u0010\u0017J\u000f\u0010#\u001a\u00020\u0010H\u0016¢\u0006\u0004\b#\u0010\u0017J\u000f\u0010$\u001a\u00020\u001dH\u0016¢\u0006\u0004\b$\u0010\u001fJ\u0011\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0013H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\fH\u0016¢\u0006\u0004\b3\u0010\u000eJ\u000f\u00104\u001a\u00020\fH\u0016¢\u0006\u0004\b4\u0010\u000eJ\u001d\u00106\u001a\u00020\u00132\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\fH\u0016¢\u0006\u0004\b8\u0010\u000eJ\u0015\u00109\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0016¢\u0006\u0004\b9\u0010:R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010;\u001a\u0004\b<\u0010=R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010>R\u0016\u0010@\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010?R\u0018\u0010A\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010;R\u001e\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010CR,\u0010H\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010E0B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\"\u0010L\u001a\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010I0B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010P\u001a\u00020M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010R\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010Q¨\u0006T"}, m122960d2 = {"Lqa/h;", "Lqa/f;", "", "root", "", "pathRoot", "<init>", "(Ljava/lang/Object;Ljava/util/List;)V", "any", "Lqa/f$a;", "b", "(Ljava/lang/Object;)Lqa/f$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "l", "", "needle", "haystack", "", "g", "(Ljava/lang/String;Ljava/util/List;)I", "h", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lqa/h;", "e", "d", PhoneLaunchActivity.TAG, "", "hasNext", "()Z", CarouselElement.JSON_PROPERTY_PEEK, "()Lqa/f$a;", "nextName", "nextString", "nextBoolean", "", "nextNull", "()Ljava/lang/Void;", "", "nextDouble", "()D", "nextInt", "()I", "", "nextLong", "()J", "Lqa/e;", "nextNumber", "()Lqa/e;", "skipValue", "close", "names", "selectName", "(Ljava/util/List;)I", "rewind", "getPath", "()Ljava/util/List;", "Ljava/lang/Object;", "getRoot", "()Ljava/lang/Object;", "Ljava/util/List;", "Lqa/f$a;", "peekedToken", "peekedData", "", "[Ljava/lang/Object;", "path", "", "i", "[Ljava/util/Map;", "containerStack", "", "j", "[Ljava/util/Iterator;", "iteratorStack", "", "k", "[I", "nameIndexStack", "I", "stackSize", "m", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qa.h */
/* loaded from: classes12.dex */
public final class C62146h implements InterfaceC62144f {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d, reason: from kotlin metadata */
    public final Object root;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final List<Object> pathRoot;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public InterfaceC62144f.a peekedToken;

    /* renamed from: g, reason: from kotlin metadata */
    public Object peekedData;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public Object[] path;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public Map<String, Object>[] containerStack;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public Iterator<?>[] iteratorStack;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public int[] nameIndexStack;

    /* renamed from: l, reason: from kotlin metadata */
    public int stackSize;

    /* compiled from: MapJsonReader.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lqa/h$a;", "", "<init>", "()V", "Lqa/f;", "Lqa/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;)Lqa/h;", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qa.h$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C62146h m193623a(@NotNull InterfaceC62144f interfaceC62144f) {
            Intrinsics.checkNotNullParameter(interfaceC62144f, "<this>");
            if (interfaceC62144f instanceof C62146h) {
                return (C62146h) interfaceC62144f;
            }
            InterfaceC62144f.a peekedToken = interfaceC62144f.getPeekedToken();
            if (peekedToken == InterfaceC62144f.a.f247133f) {
                List<Object> path = interfaceC62144f.getPath();
                Object objM193572d = C62139a.m193572d(interfaceC62144f);
                Intrinsics.m123813h(objM193572d, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
                return new C62146h((Map) objM193572d, path);
            }
            throw new IllegalStateException(("Failed to buffer json reader, expected `BEGIN_OBJECT` but found `" + peekedToken + "` json token").toString());
        }

        public Companion() {
        }
    }

    /* compiled from: MapJsonReader.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qa.h$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f247155a;

        static {
            int[] iArr = new int[InterfaceC62144f.a.values().length];
            try {
                iArr[InterfaceC62144f.a.f247134g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InterfaceC62144f.a.f247132e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InterfaceC62144f.a.f247136i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InterfaceC62144f.a.f247137j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[InterfaceC62144f.a.f247138k.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f247155a = iArr;
        }
    }

    @JvmOverloads
    public C62146h(Object obj, @NotNull List<? extends Object> pathRoot) {
        Intrinsics.checkNotNullParameter(pathRoot, "pathRoot");
        this.root = obj;
        this.pathRoot = pathRoot;
        this.path = new Object[64];
        this.containerStack = new Map[64];
        this.iteratorStack = new Iterator[64];
        this.nameIndexStack = new int[64];
        this.peekedToken = m193616b(obj);
        this.peekedData = obj;
    }

    /* renamed from: h */
    private final String m193614h() {
        return CollectionsKt.m123302E0(getPath(), TypeaheadConstants.DOT_VALUE, null, null, 0, null, null, 62, null);
    }

    /* renamed from: a */
    public final void m193615a() {
        int i14 = this.stackSize;
        if (i14 == 0) {
            this.peekedToken = InterfaceC62144f.a.f247141n;
            return;
        }
        Iterator<?> it = this.iteratorStack[i14 - 1];
        Intrinsics.m123812g(it);
        Object[] objArr = this.path;
        int i15 = this.stackSize;
        if (objArr[i15 - 1] instanceof Integer) {
            int i16 = i15 - 1;
            Object obj = objArr[i15 - 1];
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Int");
            objArr[i16] = Integer.valueOf(((Integer) obj).intValue() + 1);
        }
        if (!it.hasNext()) {
            this.peekedToken = this.path[this.stackSize + (-1)] instanceof Integer ? InterfaceC62144f.a.f247132e : InterfaceC62144f.a.f247134g;
            return;
        }
        Object next = it.next();
        this.peekedData = next;
        this.peekedToken = next instanceof Map.Entry ? InterfaceC62144f.a.f247135h : m193616b(next);
    }

    /* renamed from: b */
    public final InterfaceC62144f.a m193616b(Object any) {
        return any == null ? InterfaceC62144f.a.f247140m : any instanceof List ? InterfaceC62144f.a.f247131d : any instanceof Map ? InterfaceC62144f.a.f247133f : any instanceof Integer ? InterfaceC62144f.a.f247137j : any instanceof Long ? InterfaceC62144f.a.f247138k : any instanceof Double ? InterfaceC62144f.a.f247137j : any instanceof C62143e ? InterfaceC62144f.a.f247137j : any instanceof String ? InterfaceC62144f.a.f247136i : any instanceof Boolean ? InterfaceC62144f.a.f247139l : InterfaceC62144f.a.f247142o;
    }

    @Override // qa.InterfaceC62144f
    @NotNull
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public C62146h beginArray() {
        if (getPeekedToken() != InterfaceC62144f.a.f247131d) {
            throw new JsonDataException("Expected BEGIN_ARRAY but was " + getPeekedToken() + " at path " + m193614h());
        }
        Object obj = this.peekedData;
        Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        m193622l();
        this.path[this.stackSize - 1] = -1;
        this.iteratorStack[this.stackSize - 1] = ((List) obj).iterator();
        m193615a();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // qa.InterfaceC62144f
    @NotNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public C62146h beginObject() {
        if (getPeekedToken() != InterfaceC62144f.a.f247133f) {
            throw new JsonDataException("Expected BEGIN_OBJECT but was " + getPeekedToken() + " at path " + m193614h());
        }
        m193622l();
        Map<String, Object>[] mapArr = this.containerStack;
        int i14 = this.stackSize - 1;
        Object obj = this.peekedData;
        Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
        mapArr[i14] = obj;
        rewind();
        return this;
    }

    @Override // qa.InterfaceC62144f
    @NotNull
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public C62146h endArray() {
        if (getPeekedToken() == InterfaceC62144f.a.f247132e) {
            int i14 = this.stackSize - 1;
            this.stackSize = i14;
            this.iteratorStack[i14] = null;
            this.path[i14] = null;
            m193615a();
            return this;
        }
        throw new JsonDataException("Expected END_ARRAY but was " + getPeekedToken() + " at path " + m193614h());
    }

    @Override // qa.InterfaceC62144f
    @NotNull
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public C62146h endObject() {
        int i14 = this.stackSize - 1;
        this.stackSize = i14;
        this.iteratorStack[i14] = null;
        this.path[i14] = null;
        this.containerStack[i14] = null;
        m193615a();
        return this;
    }

    /* renamed from: g */
    public final int m193621g(String needle, List<String> haystack) {
        int i14 = this.nameIndexStack[this.stackSize - 1];
        if (i14 >= haystack.size() || !Intrinsics.m123810e(haystack.get(i14), needle)) {
            int iIndexOf = haystack.indexOf(needle);
            if (iIndexOf != -1) {
                this.nameIndexStack[this.stackSize - 1] = iIndexOf + 1;
            }
            return iIndexOf;
        }
        int[] iArr = this.nameIndexStack;
        int i15 = this.stackSize;
        iArr[i15 - 1] = iArr[i15 - 1] + 1;
        return i14;
    }

    @Override // qa.InterfaceC62144f
    @NotNull
    public List<Object> getPath() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.pathRoot);
        int i14 = this.stackSize;
        for (int i15 = 0; i15 < i14; i15++) {
            Object obj = this.path[i15];
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // qa.InterfaceC62144f
    public boolean hasNext() {
        int i14 = b.f247155a[getPeekedToken().ordinal()];
        return (i14 == 1 || i14 == 2) ? false : true;
    }

    /* renamed from: l */
    public final void m193622l() {
        int i14 = this.stackSize;
        Object[] objArr = this.path;
        if (i14 == objArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            this.path = objArrCopyOf;
            Map<String, Object>[] mapArr = this.containerStack;
            Object[] objArrCopyOf2 = Arrays.copyOf(mapArr, mapArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf2, "copyOf(...)");
            this.containerStack = (Map[]) objArrCopyOf2;
            int[] iArr = this.nameIndexStack;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.nameIndexStack = iArrCopyOf;
            Iterator<?>[] itArr = this.iteratorStack;
            Object[] objArrCopyOf3 = Arrays.copyOf(itArr, itArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf3, "copyOf(...)");
            this.iteratorStack = (Iterator[]) objArrCopyOf3;
        }
        this.stackSize++;
    }

    @Override // qa.InterfaceC62144f
    public boolean nextBoolean() {
        if (getPeekedToken() == InterfaceC62144f.a.f247139l) {
            Object obj = this.peekedData;
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Boolean");
            Boolean bool = (Boolean) obj;
            bool.getClass();
            m193615a();
            return bool.booleanValue();
        }
        throw new JsonDataException("Expected BOOLEAN but was " + getPeekedToken() + " at path " + m193614h());
    }

    @Override // qa.InterfaceC62144f
    public double nextDouble() throws NumberFormatException {
        double dDoubleValue;
        int i14 = b.f247155a[getPeekedToken().ordinal()];
        if (i14 != 3 && i14 != 4 && i14 != 5) {
            throw new JsonDataException("Expected a Double but was " + getPeekedToken() + " at path " + m193614h());
        }
        Object obj = this.peekedData;
        if (obj instanceof Integer) {
            dDoubleValue = ((Number) obj).intValue();
        } else if (obj instanceof Long) {
            dDoubleValue = C63908c.m198778c(((Number) obj).longValue());
        } else if (obj instanceof Double) {
            dDoubleValue = ((Number) obj).doubleValue();
        } else if (obj instanceof String) {
            dDoubleValue = Double.parseDouble((String) obj);
        } else {
            if (!(obj instanceof C62143e)) {
                throw new IllegalStateException(("Expected a Double but got " + obj + " instead").toString());
            }
            dDoubleValue = Double.parseDouble(((C62143e) obj).getValue());
        }
        m193615a();
        return dDoubleValue;
    }

    @Override // qa.InterfaceC62144f
    public int nextInt() throws NumberFormatException {
        int iM198776a;
        int i14 = b.f247155a[getPeekedToken().ordinal()];
        if (i14 != 3 && i14 != 4 && i14 != 5) {
            throw new JsonDataException("Expected an Int but was " + getPeekedToken() + " at path " + m193614h());
        }
        Object obj = this.peekedData;
        if (obj instanceof Integer) {
            iM198776a = ((Number) obj).intValue();
        } else if (obj instanceof Long) {
            iM198776a = C63908c.m198779d(((Number) obj).longValue());
        } else if (obj instanceof Double) {
            iM198776a = C63908c.m198776a(((Number) obj).doubleValue());
        } else if (obj instanceof String) {
            iM198776a = Integer.parseInt((String) obj);
        } else {
            if (!(obj instanceof C62143e)) {
                throw new IllegalStateException(("Expected an Int but got " + obj + " instead").toString());
            }
            iM198776a = Integer.parseInt(((C62143e) obj).getValue());
        }
        m193615a();
        return iM198776a;
    }

    @Override // qa.InterfaceC62144f
    public long nextLong() throws NumberFormatException {
        long jM198777b;
        int i14 = b.f247155a[getPeekedToken().ordinal()];
        if (i14 != 3 && i14 != 4 && i14 != 5) {
            throw new JsonDataException("Expected a Long but was " + getPeekedToken() + " at path " + m193614h());
        }
        Object obj = this.peekedData;
        if (obj instanceof Integer) {
            jM198777b = ((Number) obj).intValue();
        } else if (obj instanceof Long) {
            jM198777b = ((Number) obj).longValue();
        } else if (obj instanceof Double) {
            jM198777b = C63908c.m198777b(((Number) obj).doubleValue());
        } else if (obj instanceof String) {
            jM198777b = Long.parseLong((String) obj);
        } else {
            if (!(obj instanceof C62143e)) {
                throw new IllegalStateException(("Expected Int but got " + obj + " instead").toString());
            }
            jM198777b = Long.parseLong(((C62143e) obj).getValue());
        }
        m193615a();
        return jM198777b;
    }

    @Override // qa.InterfaceC62144f
    @NotNull
    public String nextName() {
        if (getPeekedToken() != InterfaceC62144f.a.f247135h) {
            throw new JsonDataException("Expected NAME but was " + getPeekedToken() + " at path " + m193614h());
        }
        Object obj = this.peekedData;
        Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.collections.Map.Entry<kotlin.String, kotlin.Any?>");
        Map.Entry entry = (Map.Entry) obj;
        this.path[this.stackSize - 1] = entry.getKey();
        this.peekedData = entry.getValue();
        this.peekedToken = m193616b(entry.getValue());
        return (String) entry.getKey();
    }

    @Override // qa.InterfaceC62144f
    public Void nextNull() {
        if (getPeekedToken() == InterfaceC62144f.a.f247140m) {
            m193615a();
            return null;
        }
        throw new JsonDataException("Expected NULL but was " + getPeekedToken() + " at path " + m193614h());
    }

    @Override // qa.InterfaceC62144f
    @NotNull
    public C62143e nextNumber() {
        C62143e c62143e;
        int i14 = b.f247155a[getPeekedToken().ordinal()];
        if (i14 != 3 && i14 != 4 && i14 != 5) {
            throw new JsonDataException("Expected a Number but was " + getPeekedToken() + " at path " + m193614h());
        }
        Object obj = this.peekedData;
        if ((obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Double)) {
            c62143e = new C62143e(obj.toString());
        } else if (obj instanceof String) {
            c62143e = new C62143e((String) obj);
        } else {
            if (!(obj instanceof C62143e)) {
                throw new IllegalStateException(("Expected JsonNumber but got " + obj + " instead").toString());
            }
            c62143e = (C62143e) obj;
        }
        m193615a();
        return c62143e;
    }

    @Override // qa.InterfaceC62144f
    @NotNull
    public String nextString() {
        String value;
        Object obj = this.peekedData;
        if (obj instanceof Integer) {
            value = String.valueOf(((Number) obj).intValue());
        } else if (obj instanceof Long) {
            value = String.valueOf(((Number) obj).longValue());
        } else if (obj instanceof Double) {
            value = String.valueOf(((Number) obj).doubleValue());
        } else if (obj instanceof String) {
            value = (String) obj;
        } else if (obj == null) {
            value = "null";
        } else {
            if (!(obj instanceof C62143e)) {
                throw new IllegalStateException(("Expected a String but got " + obj + " instead").toString());
            }
            value = ((C62143e) obj).getValue();
        }
        m193615a();
        return value;
    }

    @Override // qa.InterfaceC62144f
    @NotNull
    /* renamed from: peek, reason: from getter */
    public InterfaceC62144f.a getPeekedToken() {
        return this.peekedToken;
    }

    @Override // qa.InterfaceC62144f
    public void rewind() {
        Map<String, Object>[] mapArr = this.containerStack;
        int i14 = this.stackSize;
        Map<String, Object> map = mapArr[i14 - 1];
        this.path[i14 - 1] = null;
        Intrinsics.m123812g(map);
        this.iteratorStack[i14 - 1] = map.entrySet().iterator();
        this.nameIndexStack[this.stackSize - 1] = 0;
        m193615a();
    }

    @Override // qa.InterfaceC62144f
    public int selectName(@NotNull List<String> names) {
        Intrinsics.checkNotNullParameter(names, "names");
        while (hasNext()) {
            int iM193621g = m193621g(nextName(), names);
            if (iM193621g != -1) {
                return iM193621g;
            }
            skipValue();
        }
        return -1;
    }

    @Override // qa.InterfaceC62144f
    public void skipValue() {
        m193615a();
    }

    public /* synthetic */ C62146h(Object obj, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i14 & 2) != 0 ? C41063f.m123527n() : list);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
