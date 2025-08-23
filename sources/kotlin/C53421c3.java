package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.ArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Stack.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\u000e\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0011J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0004J\u0013\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0018j\b\u0012\u0004\u0012\u00028\u0000`\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001aR\u0011\u0010\u001e\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Ln0/c3;", "T", "", "<init>", "()V", "value", "", "h", "(Ljava/lang/Object;)Z", "g", "()Ljava/lang/Object;", "e", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, PhoneLaunchActivity.TAG, "(I)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "d", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "", "i", "()[Ljava/lang/Object;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "backing", "b", "()I", "size", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: n0.c3 */
/* loaded from: classes.dex */
public final class C53421c3<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<T> backing = new ArrayList<>();

    /* renamed from: a */
    public final void m167386a() {
        this.backing.clear();
    }

    /* renamed from: b */
    public final int m167387b() {
        return this.backing.size();
    }

    /* renamed from: c */
    public final boolean m167388c() {
        return this.backing.isEmpty();
    }

    /* renamed from: d */
    public final boolean m167389d() {
        return !m167388c();
    }

    /* renamed from: e */
    public final T m167390e() {
        return this.backing.get(m167387b() - 1);
    }

    /* renamed from: f */
    public final T m167391f(int index) {
        return this.backing.get(index);
    }

    /* renamed from: g */
    public final T m167392g() {
        return this.backing.remove(m167387b() - 1);
    }

    /* renamed from: h */
    public final boolean m167393h(T value) {
        return this.backing.add(value);
    }

    @NotNull
    /* renamed from: i */
    public final T[] m167394i() {
        int size = this.backing.size();
        T[] tArr = (T[]) new Object[size];
        for (int i14 = 0; i14 < size; i14++) {
            tArr[i14] = this.backing.get(i14);
        }
        return tArr;
    }
}
