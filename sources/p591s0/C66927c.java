package p591s0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMutableMap;
import org.jetbrains.annotations.NotNull;

/* compiled from: PersistentHashMapBuilderContentIterators.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010'\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004B+\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00028\u0000\u0012\u0006\u0010\b\u001a\u00028\u0001¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00028\u00012\u0006\u0010\u000b\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\f\u0010\rR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\"\u0010\b\u001a\u00028\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls0/c;", "K", "V", "Ls0/b;", "", "Ls0/i;", "parentIterator", Element.JSON_PROPERTY_KEY, "value", "<init>", "(Ls0/i;Ljava/lang/Object;Ljava/lang/Object;)V", "newValue", "setValue", "(Ljava/lang/Object;)Ljava/lang/Object;", PhoneLaunchActivity.TAG, "Ls0/i;", "g", "Ljava/lang/Object;", "getValue", "()Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: s0.c */
/* loaded from: classes.dex */
public final class C66927c<K, V> extends C66926b<K, V> implements Map.Entry<K, V>, KMutableMap.Entry {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C66933i<K, V> parentIterator;

    /* renamed from: g, reason: from kotlin metadata */
    public V value;

    public C66927c(@NotNull C66933i<K, V> c66933i, K k14, V v14) {
        super(k14, v14);
        this.parentIterator = c66933i;
        this.value = v14;
    }

    /* renamed from: a */
    public void m209770a(V v14) {
        this.value = v14;
    }

    @Override // p591s0.C66926b, java.util.Map.Entry
    public V getValue() {
        return this.value;
    }

    @Override // p591s0.C66926b, java.util.Map.Entry
    public V setValue(V newValue) {
        V value = getValue();
        m209770a(newValue);
        this.parentIterator.m209800d(getKey(), newValue);
        return value;
    }
}
