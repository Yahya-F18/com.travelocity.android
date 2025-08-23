package p278h4;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p278h4.AbstractC31320d;

/* compiled from: Preferences.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B-\b\u0000\u0012\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\fJ&\u0010\u0010\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u00040\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J,\u0010\u0016\u001a\u00020\n\"\u0004\b\u0000\u0010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0015\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u0018\u001a\u00020\n2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0018\u0010\u0017J)\u0010\u001c\u001a\u00020\n2\u001a\u0010\u001b\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u001a0\u0019\"\u0006\u0012\u0002\b\u00030\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u001e\u0010\u0011J\r\u0010\u001f\u001a\u00020\n¢\u0006\u0004\b\u001f\u0010\fJ\u001a\u0010!\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u0004H\u0096\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(R*\u0010\u0005\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010)\u001a\u0004\b*\u0010\u0014R\u0014\u0010-\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010,¨\u0006."}, m122960d2 = {"Lh4/a;", "Lh4/d;", "", "Lh4/d$a;", "", "preferencesMap", "", "startFrozen", "<init>", "(Ljava/util/Map;Z)V", "", "e", "()V", "g", "T", Element.JSON_PROPERTY_KEY, "b", "(Lh4/d$a;)Ljava/lang/Object;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/Map;", "value", "j", "(Lh4/d$a;Ljava/lang/Object;)V", "k", "", "Lh4/d$b;", "pairs", "h", "([Lh4/d$b;)V", "i", PhoneLaunchActivity.TAG, "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/Map;", "getPreferencesMap$datastore_preferences_core", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "frozen", "datastore-preferences-core"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: h4.a */
/* loaded from: classes.dex */
public final class C31317a extends AbstractC31320d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<AbstractC31320d.a<?>, Object> preferencesMap;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean frozen;

    /* compiled from: Preferences.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010'\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0016\u0010\u0003\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "Lh4/d$a;", "", "entry", "", "<anonymous>", "(Ljava/util/Map$Entry;)Ljava/lang/CharSequence;"}, m122961k = 3, m122962mv = {1, 5, 1})
    /* renamed from: h4.a$a */
    public static final class a extends Lambda implements Function1<Map.Entry<AbstractC31320d.a<?>, Object>, CharSequence> {

        /* renamed from: d */
        public static final a f117297d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(@NotNull Map.Entry<AbstractC31320d.a<?>, Object> entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            return "  " + entry.getKey().getName() + " = " + entry.getValue();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C31317a() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    @Override // p278h4.AbstractC31320d
    @NotNull
    /* renamed from: a */
    public Map<AbstractC31320d.a<?>, Object> mo93310a() {
        Map<AbstractC31320d.a<?>, Object> mapUnmodifiableMap = Collections.unmodifiableMap(this.preferencesMap);
        Intrinsics.checkNotNullExpressionValue(mapUnmodifiableMap, "unmodifiableMap(preferencesMap)");
        return mapUnmodifiableMap;
    }

    @Override // p278h4.AbstractC31320d
    /* renamed from: b */
    public <T> T mo93311b(@NotNull AbstractC31320d.a<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) this.preferencesMap.get(key);
    }

    /* renamed from: e */
    public final void m93312e() {
        if (this.frozen.get()) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
        }
    }

    public boolean equals(Object other) {
        if (other instanceof C31317a) {
            return Intrinsics.m123810e(this.preferencesMap, ((C31317a) other).preferencesMap);
        }
        return false;
    }

    /* renamed from: f */
    public final void m93313f() {
        m93312e();
        this.preferencesMap.clear();
    }

    /* renamed from: g */
    public final void m93314g() {
        this.frozen.set(true);
    }

    /* renamed from: h */
    public final void m93315h(@NotNull AbstractC31320d.b<?>... pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        m93312e();
        for (AbstractC31320d.b<?> bVar : pairs) {
            m93318k(bVar.m93325a(), bVar.m93326b());
        }
    }

    public int hashCode() {
        return this.preferencesMap.hashCode();
    }

    /* renamed from: i */
    public final <T> T m93316i(@NotNull AbstractC31320d.a<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        m93312e();
        return (T) this.preferencesMap.remove(key);
    }

    /* renamed from: j */
    public final <T> void m93317j(@NotNull AbstractC31320d.a<T> key, T value) {
        Intrinsics.checkNotNullParameter(key, "key");
        m93318k(key, value);
    }

    /* renamed from: k */
    public final void m93318k(@NotNull AbstractC31320d.a<?> key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        m93312e();
        if (value == null) {
            m93316i(key);
            return;
        }
        if (!(value instanceof Set)) {
            this.preferencesMap.put(key, value);
            return;
        }
        Map<AbstractC31320d.a<?>, Object> map = this.preferencesMap;
        Set setUnmodifiableSet = Collections.unmodifiableSet(CollectionsKt.m123362v1((Iterable) value));
        Intrinsics.checkNotNullExpressionValue(setUnmodifiableSet, "unmodifiableSet(value.toSet())");
        map.put(key, setUnmodifiableSet);
    }

    @NotNull
    public String toString() {
        return CollectionsKt.m123302E0(this.preferencesMap.entrySet(), ",\n", "{\n", "\n}", 0, null, a.f117297d, 24, null);
    }

    public /* synthetic */ C31317a(Map map, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new LinkedHashMap() : map, (i14 & 2) != 0 ? true : z14);
    }

    public C31317a(@NotNull Map<AbstractC31320d.a<?>, Object> preferencesMap, boolean z14) {
        Intrinsics.checkNotNullParameter(preferencesMap, "preferencesMap");
        this.preferencesMap = preferencesMap;
        this.frozen = new AtomicBoolean(z14);
    }
}
