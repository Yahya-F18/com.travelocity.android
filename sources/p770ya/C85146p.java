package p770ya;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p058c9.AbstractC7636c;
import p058c9.AbstractC7642i;
import p058c9.C7637d;
import p173d9.InterfaceC21374b;
import p173d9.InterfaceC21375c;
import p173d9.InterfaceC21376d;
import p173d9.InterfaceC21377e;
import p770ya.C85146p;

/* compiled from: JsonQueries.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0002+,B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J]\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\"\b\b\u0000\u0010\u0007*\u00020\u00062\u0006\u0010\t\u001a\u00020\b26\u0010\u000e\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0014Jc\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u001526\u0010\u000e\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0015¢\u0006\u0004\b\u0019\u0010\u001aJj\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\"\b\b\u0000\u0010\u0007*\u00020\u00062K\u0010\u000e\u001aG\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00028\u00000\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u000f¢\u0006\u0004\b!\u0010\"J\u001d\u0010$\u001a\u00020#2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b$\u0010%J\u001d\u0010&\u001a\u00020#2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b&\u0010%J\u0015\u0010'\u001a\u00020#2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020#¢\u0006\u0004\b)\u0010*¨\u0006-"}, m122960d2 = {"Lya/p;", "Lc9/i;", "Ld9/d;", "driver", "<init>", "(Ld9/d;)V", "", "T", "", Element.JSON_PROPERTY_KEY, "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "record", "mapper", "Lc9/c;", "F", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Lc9/c;", "Lya/r;", "E", "(Ljava/lang/String;)Lc9/c;", "", "J", "(Ljava/util/Collection;Lkotlin/jvm/functions/Function2;)Lc9/c;", "Lya/t;", "I", "(Ljava/util/Collection;)Lc9/c;", "Lkotlin/Function3;", "", "_id", "N", "(Lkotlin/jvm/functions/Function3;)Lc9/c;", "Lya/s;", "M", "()Lc9/c;", "", "B", "(Ljava/lang/String;Ljava/lang/String;)V", "Q", "w", "(Ljava/lang/String;)V", "z", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "apollo-normalized-cache-sqlite_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ya.p */
/* loaded from: classes12.dex */
public final class C85146p extends AbstractC7642i {

    /* compiled from: JsonQueries.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B#\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\t\u0010\nJ5\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\f\"\u0004\b\u0001\u0010\u000b2\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\f0\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0010¨\u0006\u0014"}, m122960d2 = {"Lya/p$a;", "", "T", "Lc9/c;", "", Element.JSON_PROPERTY_KEY, "Lkotlin/Function1;", "Ld9/c;", "mapper", "<init>", "(Lya/p;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "R", "Ld9/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function1;)Ld9/b;", "toString", "()Ljava/lang/String;", "b", "Ljava/lang/String;", "getKey", "apollo-normalized-cache-sqlite_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ya.p$a */
    public final class a<T> extends AbstractC7636c<T> {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final String key;

        /* renamed from: c */
        public final /* synthetic */ C85146p f350499c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull C85146p c85146p, @NotNull String key, Function1<? super InterfaceC21375c, ? extends T> mapper) {
            super(mapper);
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            this.f350499c = c85146p;
            this.key = key;
        }

        /* renamed from: e */
        public static final Unit m267701e(a aVar, InterfaceC21377e executeQuery) {
            Intrinsics.checkNotNullParameter(executeQuery, "$this$executeQuery");
            executeQuery.mo62755i(0, aVar.key);
            return Unit.f159932a;
        }

        @Override // p058c9.AbstractC7635b
        @NotNull
        /* renamed from: a */
        public <R> InterfaceC21374b<R> mo31727a(@NotNull Function1<? super InterfaceC21375c, ? extends InterfaceC21374b<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            return this.f350499c.getDriver().mo62749F(231393643, "SELECT key, record FROM records WHERE key=?", mapper, 1, new Function1() { // from class: ya.o
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C85146p.a.m267701e(this.f350497d, (InterfaceC21377e) obj);
                }
            });
        }

        @NotNull
        public String toString() {
            return "json.sq:recordForKey";
        }
    }

    /* compiled from: JsonQueries.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B)\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\n\u0010\u000bJ5\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\r\"\u0004\b\u0001\u0010\f2\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lya/p$b;", "", "T", "Lc9/c;", "", "", Element.JSON_PROPERTY_KEY, "Lkotlin/Function1;", "Ld9/c;", "mapper", "<init>", "(Lya/p;Ljava/util/Collection;Lkotlin/jvm/functions/Function1;)V", "R", "Ld9/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function1;)Ld9/b;", "toString", "()Ljava/lang/String;", "b", "Ljava/util/Collection;", "getKey", "()Ljava/util/Collection;", "apollo-normalized-cache-sqlite_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ya.p$b */
    public final class b<T> extends AbstractC7636c<T> {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final Collection<String> key;

        /* renamed from: c */
        public final /* synthetic */ C85146p f350501c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull C85146p c85146p, @NotNull Collection<String> key, Function1<? super InterfaceC21375c, ? extends T> mapper) {
            super(mapper);
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            this.f350501c = c85146p;
            this.key = key;
        }

        /* renamed from: e */
        public static final Unit m267703e(b bVar, InterfaceC21377e executeQuery) {
            Intrinsics.checkNotNullParameter(executeQuery, "$this$executeQuery");
            int i14 = 0;
            for (T t14 : bVar.key) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                executeQuery.mo62755i(i14, (String) t14);
                i14 = i15;
            }
            return Unit.f159932a;
        }

        @Override // p058c9.AbstractC7635b
        @NotNull
        /* renamed from: a */
        public <R> InterfaceC21374b<R> mo31727a(@NotNull Function1<? super InterfaceC21375c, ? extends InterfaceC21374b<R>> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            String strM31723c = this.f350501c.m31723c(this.key.size());
            return this.f350501c.getDriver().mo62749F(null, "SELECT key, record FROM records WHERE key IN " + strM31723c, mapper, this.key.size(), new Function1() { // from class: ya.q
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C85146p.b.m267703e(this.f350502d, (InterfaceC21377e) obj);
                }
            });
        }

        @NotNull
        public String toString() {
            return "json.sq:recordsForKeys";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C85146p(@NotNull InterfaceC21376d driver) {
        super(driver);
        Intrinsics.checkNotNullParameter(driver, "driver");
    }

    /* renamed from: A */
    public static final Unit m267662A(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("records");
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m267663C(String str, String str2, InterfaceC21377e execute) {
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.mo62755i(0, str);
        execute.mo62755i(1, str2);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m267664D(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("records");
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Object m267665G(Function2 function2, InterfaceC21375c cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.m123812g(string);
        String string2 = cursor.getString(1);
        Intrinsics.m123812g(string2);
        return function2.invoke(string, string2);
    }

    /* renamed from: H */
    public static final RecordForKey m267666H(String key_, String record) {
        Intrinsics.checkNotNullParameter(key_, "key_");
        Intrinsics.checkNotNullParameter(record, "record");
        return new RecordForKey(key_, record);
    }

    /* renamed from: K */
    public static final Object m267667K(Function2 function2, InterfaceC21375c cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.m123812g(string);
        String string2 = cursor.getString(1);
        Intrinsics.m123812g(string2);
        return function2.invoke(string, string2);
    }

    /* renamed from: L */
    public static final RecordsForKeys m267668L(String key_, String record) {
        Intrinsics.checkNotNullParameter(key_, "key_");
        Intrinsics.checkNotNullParameter(record, "record");
        return new RecordsForKeys(key_, record);
    }

    /* renamed from: O */
    public static final Object m267669O(Function3 function3, InterfaceC21375c cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Long l14 = cursor.getLong(0);
        Intrinsics.m123812g(l14);
        String string = cursor.getString(1);
        Intrinsics.m123812g(string);
        String string2 = cursor.getString(2);
        Intrinsics.m123812g(string2);
        return function3.invoke(l14, string, string2);
    }

    /* renamed from: P */
    public static final Records m267670P(long j14, String key, String record) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(record, "record");
        return new Records(j14, key, record);
    }

    /* renamed from: R */
    public static final Unit m267671R(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("records");
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m267672S(String str, String str2, InterfaceC21377e execute) {
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.mo62755i(0, str);
        execute.mo62755i(1, str2);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m267688x(String str, InterfaceC21377e execute) {
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.mo62755i(0, str);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m267689y(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("records");
        return Unit.f159932a;
    }

    /* renamed from: B */
    public final void m267690B(@NotNull final String key, @NotNull final String record) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(record, "record");
        getDriver().mo62751T0(-1927383395, "INSERT INTO records (key, record) VALUES (?,?)", 2, new Function1() { // from class: ya.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C85146p.m267663C(key, record, (InterfaceC21377e) obj);
            }
        });
        m31725e(-1927383395, new Function1() { // from class: ya.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C85146p.m267664D((Function1) obj);
            }
        });
    }

    @NotNull
    /* renamed from: E */
    public final AbstractC7636c<RecordForKey> m267691E(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return m267692F(key, new Function2() { // from class: ya.b
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C85146p.m267666H((String) obj, (String) obj2);
            }
        });
    }

    @NotNull
    /* renamed from: F */
    public final <T> AbstractC7636c<T> m267692F(@NotNull String key, @NotNull final Function2<? super String, ? super String, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new a(this, key, new Function1() { // from class: ya.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C85146p.m267665G(mapper, (InterfaceC21375c) obj);
            }
        });
    }

    @NotNull
    /* renamed from: I */
    public final AbstractC7636c<RecordsForKeys> m267693I(@NotNull Collection<String> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return m267694J(key, new Function2() { // from class: ya.j
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C85146p.m267668L((String) obj, (String) obj2);
            }
        });
    }

    @NotNull
    /* renamed from: J */
    public final <T> AbstractC7636c<T> m267694J(@NotNull Collection<String> key, @NotNull final Function2<? super String, ? super String, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new b(this, key, new Function1() { // from class: ya.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C85146p.m267667K(mapper, (InterfaceC21375c) obj);
            }
        });
    }

    @NotNull
    /* renamed from: M */
    public final AbstractC7636c<Records> m267695M() {
        return m267696N(new Function3() { // from class: ya.k
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C85146p.m267670P(((Long) obj).longValue(), (String) obj2, (String) obj3);
            }
        });
    }

    @NotNull
    /* renamed from: N */
    public final <T> AbstractC7636c<T> m267696N(@NotNull final Function3<? super Long, ? super String, ? super String, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return C7637d.m31732a(-2109402814, new String[]{"records"}, getDriver(), "json.sq", "selectRecords", "SELECT * FROM records", new Function1() { // from class: ya.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C85146p.m267669O(mapper, (InterfaceC21375c) obj);
            }
        });
    }

    /* renamed from: Q */
    public final void m267697Q(@NotNull final String record, @NotNull final String key) {
        Intrinsics.checkNotNullParameter(record, "record");
        Intrinsics.checkNotNullParameter(key, "key");
        getDriver().mo62751T0(-1582437203, "UPDATE records SET record=? WHERE key=?", 2, new Function1() { // from class: ya.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C85146p.m267672S(record, key, (InterfaceC21377e) obj);
            }
        });
        m31725e(-1582437203, new Function1() { // from class: ya.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C85146p.m267671R((Function1) obj);
            }
        });
    }

    /* renamed from: w */
    public final void m267698w(@NotNull final String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        getDriver().mo62751T0(-2079049329, "DELETE FROM records WHERE key=?", 1, new Function1() { // from class: ya.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C85146p.m267688x(key, (InterfaceC21377e) obj);
            }
        });
        m31725e(-2079049329, new Function1() { // from class: ya.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C85146p.m267689y((Function1) obj);
            }
        });
    }

    /* renamed from: z */
    public final void m267699z() {
        InterfaceC21376d.a.m62753a(getDriver(), 764881298, "DELETE FROM records", 0, null, 8, null);
        m31725e(764881298, new Function1() { // from class: ya.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C85146p.m267662A((Function1) obj);
            }
        });
    }
}
