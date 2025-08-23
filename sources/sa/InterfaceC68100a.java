package sa;

import aw3.InterfaceC5605i0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.AbstractSet;
import kotlin.collections.C41081x;
import kotlin.coroutines.Continuation;
import kotlin.reflect.KClass;
import ma.C46466c0;
import ma.InterfaceC46502u0;
import org.jetbrains.annotations.NotNull;
import p616ta.C71937b;
import p616ta.C71954s;

/* compiled from: ApolloStore.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 &2\u00020\u0001:\u0001&J;\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJT\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\f\u001a\u00028\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\rH¦@¢\u0006\u0004\b\u0011\u0010\u0012JV\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\f\u001a\u00028\u00002\n\u0010\u0015\u001a\u00060\u0013j\u0002`\u00142\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\rH¦@¢\u0006\u0004\b\u0016\u0010\u0017J,\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\n\u0010\u0015\u001a\u00060\u0013j\u0002`\u00142\b\b\u0002\u0010\u000e\u001a\u00020\rH¦@¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\rH&¢\u0006\u0004\b\u001a\u0010\u001bJC\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001e0\u001d\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u001c\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u001f\u0010 J\u001e\u0010#\u001a\u00020\"2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH¦@¢\u0006\u0004\b#\u0010$J+\u0010&\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030%\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001e0\u001d0\u001dH&¢\u0006\u0004\b&\u0010'R \u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0(8&X¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006,À\u0006\u0001"}, m122960d2 = {"Lsa/a;", "", "Lma/u0$a;", "D", "Lma/u0;", "operation", "Lma/c0;", "customScalarAdapters", "Lta/b;", "cacheHeaders", "e", "(Lma/u0;Lma/c0;Lta/b;)Lma/u0$a;", "operationData", "", "publish", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lma/u0;Lma/u0$a;Lma/c0;Lta/b;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/UUID;", "Lcom/benasher44/uuid/Uuid;", "mutationId", "b", "(Lma/u0;Lma/u0$a;Ljava/util/UUID;Lma/c0;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "(Ljava/util/UUID;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAll", "()Z", "data", "", "Lta/s;", "g", "(Lma/u0;Lma/u0$a;Lma/c0;)Ljava/util/Map;", C20312i.a.f69511n, "", PhoneLaunchActivity.TAG, "(Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/reflect/KClass;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/Map;", "Law3/i0;", "d", "()Law3/i0;", "changedKeys", "apollo-normalized-cache"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sa.a */
/* loaded from: classes12.dex */
public interface InterfaceC68100a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f272393a;

    /* compiled from: ApolloStore.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lsa/a$a;", "", "<init>", "()V", "Lkotlin/collections/AbstractSet;", "", "b", "Lkotlin/collections/AbstractSet;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkotlin/collections/AbstractSet;", "ALL_KEYS", "apollo-normalized-cache"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sa.a$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f272393a = new Companion();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final AbstractSet<String> ALL_KEYS = new C90117a();

        /* compiled from: ApolloStore.kt */
        @Metadata(m122959d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0011\u001a\u00020\u000b8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\r¨\u0006\u0012"}, m122960d2 = {"sa/a$a$a", "Lkotlin/collections/AbstractSet;", "", "", "iterator", "()Ljava/util/Iterator;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "e", "I", "getSize", "size", "apollo-normalized-cache"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: sa.a$a$a, reason: collision with other inner class name */
        public static final class C90117a extends AbstractSet<String> {

            /* renamed from: e, reason: from kotlin metadata */
            public final int size;

            /* renamed from: b */
            public /* bridge */ boolean m213759b(String str) {
                return super.contains(str);
            }

            @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
            public final /* bridge */ boolean contains(Object obj) {
                if (obj instanceof String) {
                    return m213759b((String) obj);
                }
                return false;
            }

            @Override // kotlin.collections.AbstractSet, java.util.Collection, java.util.Set
            public boolean equals(Object other) {
                return other == this;
            }

            @Override // kotlin.collections.AbstractCollection
            public int getSize() {
                return this.size;
            }

            @Override // kotlin.collections.AbstractSet, java.util.Collection, java.util.Set
            public int hashCode() {
                return 0;
            }

            @Override // kotlin.collections.AbstractSet, kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable
            public Iterator<String> iterator() {
                return C41081x.m123629e().iterator();
            }
        }

        @NotNull
        /* renamed from: a */
        public final AbstractSet<String> m213758a() {
            return ALL_KEYS;
        }
    }

    @NotNull
    /* renamed from: a */
    Map<KClass<?>, Map<String, C71954s>> mo213750a();

    /* renamed from: b */
    <D extends InterfaceC46502u0.a> Object mo213751b(@NotNull InterfaceC46502u0<D> interfaceC46502u0, @NotNull D d14, @NotNull UUID uuid, @NotNull C46466c0 c46466c0, boolean z14, @NotNull Continuation<? super Set<String>> continuation);

    /* renamed from: c */
    <D extends InterfaceC46502u0.a> Object mo213752c(@NotNull InterfaceC46502u0<D> interfaceC46502u0, @NotNull D d14, @NotNull C46466c0 c46466c0, @NotNull C71937b c71937b, boolean z14, @NotNull Continuation<? super Set<String>> continuation);

    boolean clearAll();

    @NotNull
    /* renamed from: d */
    InterfaceC5605i0<Set<String>> mo213753d();

    @NotNull
    /* renamed from: e */
    <D extends InterfaceC46502u0.a> D mo213754e(@NotNull InterfaceC46502u0<D> operation, @NotNull C46466c0 customScalarAdapters, @NotNull C71937b cacheHeaders);

    /* renamed from: f */
    Object mo213755f(@NotNull Set<String> set, @NotNull Continuation<? super Unit> continuation);

    @NotNull
    /* renamed from: g */
    <D extends InterfaceC46502u0.a> Map<String, C71954s> mo213756g(@NotNull InterfaceC46502u0<D> operation, @NotNull D data, @NotNull C46466c0 customScalarAdapters);

    /* renamed from: h */
    Object mo213757h(@NotNull UUID uuid, boolean z14, @NotNull Continuation<? super Set<String>> continuation);
}
