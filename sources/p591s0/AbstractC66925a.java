package p591s0;

import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.Metadata;
import kotlin.collections.AbstractMutableSet;
import org.jetbrains.annotations.NotNull;

/* compiled from: PersistentHashMapBuilderContentViews.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b \u0018\u0000*\u0014\b\u0000\u0010\u0002*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0001*\u0004\b\u0001\u0010\u0003*\u0004\b\u0002\u0010\u00042\b\u0012\u0004\u0012\u00028\u00000\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\f\u001a\u00020\t2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0001H&¢\u0006\u0004\b\f\u0010\u000bJ\u0015\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\r\u0010\u000bJ#\u0010\u000e\u001a\u00020\t2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0001H&¢\u0006\u0004\b\u000e\u0010\u000b¨\u0006\u000f"}, m122960d2 = {"Ls0/a;", "", "E", "K", "V", "Lkotlin/collections/AbstractMutableSet;", "<init>", "()V", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "j", "(Ljava/util/Map$Entry;)Z", "n", "o", "p", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: s0.a */
/* loaded from: classes.dex */
public abstract class AbstractC66925a<E extends Map.Entry<? extends K, ? extends V>, K, V> extends AbstractMutableSet<E> {
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            return m209766j((Map.Entry) obj);
        }
        return false;
    }

    /* renamed from: j */
    public final boolean m209766j(@NotNull E element) {
        if ((element != null ? element : null) == null) {
            return false;
        }
        return mo209767n(element);
    }

    /* renamed from: n */
    public abstract boolean mo209767n(@NotNull Map.Entry<? extends K, ? extends V> element);

    /* renamed from: o */
    public final boolean m209768o(@NotNull E element) {
        if ((element != null ? element : null) == null) {
            return false;
        }
        return mo209769p(element);
    }

    /* renamed from: p */
    public abstract boolean mo209769p(@NotNull Map.Entry<? extends K, ? extends V> element);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof Map.Entry) {
            return m209768o((Map.Entry) obj);
        }
        return false;
    }
}
